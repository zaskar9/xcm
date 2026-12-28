/*
 * @(#)CMMixed.java	1.0   01/01/10
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import org.jdom.Attribute;
import org.jdom.Element;
import org.jdom.Document;
import org.jdom.JDOMException;
import org.jdom.Text;
import ch.ethz.globis.cmserver.util.OMSPolymorphism;
import ch.ethz.globis.cmserver.util.BuildParameters;
import ch.ethz.globis.cmserver.util.XMLTagnames;
import org.xdatabase.om.OMAssociation;
import org.xdatabase.om.OMCollection;
import org.xdatabase.om.workspace.OMSInstance;
import org.xdatabase.om.workspace.OMSAttribute;
import org.sigtec.util.Log;

/**
 * Class <code>CMMixed</code> is the implementation of type 'cmmixed' of the underlying
 * CMServer database. An object of type CMMixed is used to model a text object on a
 * web page.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/10
 * @since   CMServer1.0
 */

public class CMMixed extends CMContainer {

//
// Overwritten Methods inherited from CMContainer.
//

   /**
    * Sets the attribute given by its name to the value given as object. To select the
    * right object to update a set of parameters of the current request is passed to
    * this method. This method also take care to update the content object associated
    * with this mixed content object using the appropriate association of the database.
    * @param attribute     name of the attribute to update
    * @param value         new value for the given attribute
    * @param parameters    parameters of the current request
    */
   public synchronized void setAttributeValue(String attribute, Object value, BuildParameters parameters) {
      if (attribute.equals(XMLTagnames.VALUE_CONTENT)) {
         CMContent cmcontent = getContent(CMDBNames.ASSOCIATION_HASMIXEDCONTENT,parameters);
         if (cmcontent != null) {
            cmcontent.setAttributeValue(attribute, value);
         }
      } else {
         super.setAttributeValue(attribute, value, parameters);
      }
   }

//
// Generation of XML.
//

   /**
    * Add the content objects associated with this mixed content component to the given
    * XML element. To allow parameterized building of the XML output document the
    * parameters of the current request have also to be passed to this method.
    * @param element       XML element to add content objects to
    * @param parameters    parameters of the current request
    */
   protected void addContents(Element element, boolean addTemplates, BuildParameters parameters) {
      // first add the usual contents
      super.addContents(element, addTemplates, parameters);
      // get the cmcontent representing the text
      CMContent cmcontent = getContent(CMDBNames.ASSOCIATION_HASMIXEDCONTENT,parameters);
      if (cmcontent != null) {
         cmcontent.appendXMLElements(element, parameters);
         // inline the referenced objects
         Element content = findElement(element.getChildren(), XMLTagnames.ATTRIBUTE_NAME, XMLTagnames.VALUE_CONTENT);
         if (content != null) {
            Element mixed = content.getChild(XMLTagnames.ELEMENT_MIXED);
            if (mixed != null) {
               List mixedcontent = mixed.getContent();
               OMCollection components = getComponents();
               List list = inlineObjects(mixedcontent, components, addTemplates, parameters);
               if (list != null) {
                  mixed.setContent(list);
               }
            }
         }
      }
   }

   /**
    * Adds the children of a container to the XML representation of the component. In the
    * case of a mixed content component this is not necessary, as the children are
    * inlined as mixed content and do not need to be listed separately.
    * @param element       XML element to add children to
    * @param parameters    parameters of the given request
    */
   protected void addChildren(Element element, BuildParameters parameters) {
      // we are not really interested in the component tag for this container, as we
      // inline the contained object into the content attribute as mixed content.
   }

//
// Support and Helper Methods.
//

   /**
    * Inlines all objects referenced from a mixed content list, if they are members of
    * the given components collection. If a reference to such an object is found in the
    * mixed content the reference is replaced by the full version of the object. The new
    * list of mixed content is returned at the end of the process.
    * @param mixedcontent     original list of mixed content
    * @param components       all components contained in the container
    * @param parameters       parameters of the current request
    * @return                 new list of mixed content with objects inlined
    */
   private List inlineObjects(List mixedcontent, OMCollection components, boolean addTemplates,
         BuildParameters parameters) {
      Vector result = new Vector();
      if (mixedcontent != null) {
         for (int i = 0; i < mixedcontent.size(); i++) {
            Object object = mixedcontent.get(i);
            if (object instanceof Element) {
               // found an element within the text. replace it with the object it is
               // referencing
               Element objElement = (Element)object;
               if (objElement.getName().equals(XMLTagnames.ELEMENT_WEBOBJECT)) {
                  CMComponent cmcomponent = getReferencedObject(objElement,components);
                  if (cmcomponent != null) {
                     cmcomponent = (CMComponent)OMSPolymorphism.getLeafInstance(cmcomponent);
                     cmcomponent.setSpecialContent(inlineObjects(objElement.getContent(),
                           components, addTemplates, parameters));
                     result.addElement(cmcomponent.toXMLElement(this, addTemplates, parameters));
                  }
               } else {
                  result.addElement(object);
               }
            } else {
               // found something else or unknown. simply append it to the result.
               result.addElement(object);
            }
         }
      }
      if (result.size() > 0) {
         for (int i = 0; i < result.size(); i++) {
            Object o = result.get(i);
            if (o instanceof Element) {
               ((Element)o).detach();
            } else if (o instanceof Text) {
               ((Text)o).detach();
            }
         }
         return result;
      } else {
         return null;
      }
   }

   private Element findElement(List list, String attribute, String value) {
      for (int i = 0; i < list.size(); i++) {
         Object o = list.get(i);
         if (o instanceof Element) {
            Element e = (Element)o;
            if (e.getAttributeValue(attribute).equals(value)) {
               return e;
            }
         }
      }
      return null;
   }

   /**
    * Retrieves a cmcomponent object referenced as attribute in the given XML element
    * among the components given as collection to the method. To reference components
    * from a mixed content context any attribute of the component can be used as long
    * as it uniquely identifies the component among the components contained in the
    * cmmixed container component. If a matching component is found in the collection it
    * is returned, if not the method returns null.
    * @param element       XML element referencing a cmcomponent object
    * @param components    set of possible components to be referenced
    * @return              matching component, null if no match can be found
    */
   private CMComponent getReferencedObject(Element element, OMCollection components) {
      List attributes = element.getAttributes();
      for (Iterator iterator = components.instances(); iterator.hasNext(); ) {
         CMComponent component = (CMComponent)iterator.next();
         boolean found = true;
         for (int i = 0; i < attributes.size(); i++) {
            Attribute attribute = (Attribute)attributes.get(i);
            Object value = component.getAttributeValue(attribute.getName());
            if (value != null) {
               String svalue = value.toString();
               if (!attribute.getValue().equals(svalue)) {
                  found = false;
               }
            }
         }
         if (found) {
            return component;
         }
      }
      return null;
   }

}