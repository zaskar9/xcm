/*
 * @(#)CMComponent.java	1.0   01/01/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

import ch.ethz.globis.cmserver.util.BuildParameters;
import ch.ethz.globis.cmserver.util.HelperFunctions;
import ch.ethz.globis.cmserver.util.OMSPolymorphism;
import ch.ethz.globis.cmserver.util.XMLExportable;
import ch.ethz.globis.cmserver.util.XMLTagnames;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import org.xdatabase.om.OMAssociation;
import org.xdatabase.om.OMBaseTypeObject;
import org.xdatabase.om.OMCollection;
import org.xdatabase.om.OMInstance;
import org.xdatabase.om.OMIterator;
import org.xdatabase.om.OMType;
import org.xdatabase.om.OMWorkspace;
import org.xdatabase.om.workspace.OMSAttribute;
import org.xdatabase.om.workspace.OMSAssociation;
import org.xdatabase.om.workspace.OMSCollection;
import org.xdatabase.om.workspace.OMSInstance;
import org.xdatabase.om.workspace.OMList;
import org.xdatabase.om.workspace.OMSMethod;
import org.xdatabase.om.workspace.OMSObject;
import org.xdatabase.om.workspace.OMSWorkspace;
import org.jdom.Attribute;
import org.jdom.Document;
import org.jdom.Element;
import org.jdom.Namespace;
import org.jdom.Text;
import org.sigtec.util.Log;

/**
 * Class <code>CMComponent</code> is the implementation of type 'cmcomponent' of the
 * underlying CMServer database. CMComponent is the superclass common to all objects
 * that can be included on a webpage. It figures as the component part in the
 * component/container pattern together with CMContainer.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 * @see     CMContainer
 */

public class CMComponent extends OMSInstance implements XMLExportable {

   protected List specialContent = null;
   protected String stamp = "";

//
// OMS/Java Specific Implementation.
//

   /**
    * Sets the name of a cmcomponent. This method is only important for the OMS/Java
    * framework to set the initial value for this field. It is not recommmended to
    * update the name of a cmcomponent as it can serve as a human readable identifier.
    * @param name    name of the cmcomponent
    */
   public synchronized void setName(String name) {
      this.setAttributeValue("name", name, false);
   }

   /**
    * Returns the name of a cmcomponent. The name of a component should be thought of as
    * a human readable unique identifier for a component. Names are used for instance to
    * reference component from within mixed content. Although the name can be used as
    * identifier its uniqueness is never checked and therefore it should not be
    * confused with the object id of OMS/Java
    * @return     name of the cmcomponent
    */
   public synchronized String getName() {
      return (String)this.getAttributeValue("name", false);
   }

   /**
    * Sets the description of a cmcomponent. The description is a string describing the
    * purpose or functionality of a given component. It is never used in the CMServer
    * application, but has proven to be useful to distinguish objects in the underlying
    * database or in future user interfaces.
    * @param description      a description for this cmcomponent
    */
   public synchronized void setDescription(String description) {
      this.setAttributeValue("description", description, false);
   }

   /**
    * Returns the description of a cmcomponent. This string can contain useful information
    * about a component or its functionality. For use in future graphical user interfaces
    * or the distinguish objects from one another.
    * @return     a description of this cmcomponent
    */
   public synchronized String getDescription() {
      return (String)this.getAttributeValue("description", false);
   }

//
// Management of content.
//

   /**
    * Return the content associated with this object. To specify what kind of content, the
    * name of an association of the underlying database has to be given. Then the method
    * will select the appropriate content object, based on the given parameters, such as
    * language, etc.
    * @param association   name of the association linking this component to content
    * @param parameters    parameter object containig information about the current request
    * @return              content object matching the parameters best
    */
   protected CMContent getContent(String association, BuildParameters parameters) {
      OMAssociation hasContent = getWorkspace().getAssociation(association);
      OMAssociation inLanguage =
            getWorkspace().getAssociation(CMDBNames.ASSOCIATION_INLANGUAGE);
      OMCollection contents = hasContent.dr(this).range();
      inLanguage = inLanguage.dr(contents);
      CMLanguage best = CMDBUtils.getBestLanguage(inLanguage.range(),
            parameters.getDesiredLanguage(), parameters.getDefaultLanguage());
      if (best != null) {
         OMInstance instance = inLanguage.rr(best).domain().getFirstInstance();
         if (instance != null) {
            return (CMContent)OMSPolymorphism.getLeafInstance(instance);
         }
      }
      return null;
   }

   /**
    * Sets the special content for this cmcomponent. When parsing mixed content, references
    * to other cmcomponents can be encountered. Normally these references occur as empty
    * tag, but it is also possible that they contain further text and other tags. In this
    * case that data is appended to the component as special content temporarily.
    * @param content    special content containig text data and tags
    */
   protected void setSpecialContent(List content) {
      this.specialContent = content;
   }

   /**
    * Resets the special content. Special content is used to temporarily overwrite the
    * real content of an object. For instance in links one can override the resource
    * object with special content. After rendering such an object the special content is
    * always discarded and set to null.
    */
   protected void resetSpecialContent() {
      this.specialContent = null;
   }

   /**
    * Returns a collection of workflow states. Each cmcomponent in the system can be in
    * a so called workflow state. This state can be used to determine if a given object
    * should appear on a website or if it is still in the stage of development or design.
    * @return     all workflow states of this cmcomponent.
    */
   protected OMCollection getWorkflowstates() {
      OMAssociation hasstate =
            getWorkspace().getAssociation(CMDBNames.ASSOCIATION_HASSTATE);
      return hasstate.dr(this).range();
   }

   /**
    * Returns a collection of gatekeepers associated with this component. A gatekeeper
    * object is an object, that decides for any given component if it should be contained
    * in a webpage. This decision can be done based on dates, conditions or workflow
    * states.
    * @return     all gatekeepers associated with this cmcomponent
    */
   protected OMCollection getGatekeepers() {
      OMAssociation passesgate =
            getWorkspace().getAssociation(CMDBNames.ASSOCIATION_PASSESGATE);
      return passesgate.dr(this).range();
   }

   /**
    * Using gatekeepers, this methods returns true iff this cmcomponent is to be included
    * on a webpage. To this end it checks the component against all gatekeepers associated
    * with this object. If at least one gatekeeper decides not to include the object, the
    * method will return false.
    * @return     true if the object is to be published online, false otherwise
    */
   protected boolean isValid() {
      OMCollection gatekeepers = getGatekeepers();
      boolean valid = true;
      for (Iterator i = gatekeepers.instances(); i.hasNext(); ) {
         OMSInstance instance = (OMSInstance)i.next();
         CMGatekeeper gatekeeper =
               (CMGatekeeper)OMSPolymorphism.getLeafInstance(instance);
         valid = valid && gatekeeper.passesGate(this).booleanValue();
      }
      return valid;
   }

   /**
    * This method is used by the CMServer system to update the objects of the database.
    * Although this method has the same name as a well known method of the OMS/Java
    * framework it is not an overwriting but rather an overloading. To update CMServer
    * objects it is also necessary to update the associated content objects. Therefore
    * it is important to always know about the current parameters of the request in
    * order to retrieve the correct objects to update.
    * @param attribute     name of attribute to update
    * @param value         new value of the given attribute
    * @param parameters    parameters of the current request
    */
   public synchronized void setAttributeValue(String attribute, Object value,
         BuildParameters parameters) {
      if (attribute.equals(XMLTagnames.VALUE_TITLE)) {
         CMContent cmcontent =
               getContent(CMDBNames.ASSOCIATION_HASTITLECONTENT,parameters);
         if (cmcontent != null) {
            cmcontent.setAttributeValue(attribute, value);
         }
      } else {
         super.setAttributeValue(attribute, value);
      }
   }

//
// Generation of XML.
//

   public Element publish(BuildParameters parameters) {
      return this.toXMLElement(this, true, parameters);
   }

   public Element getXMLElement(BuildParameters parameters) {
      return this.toXMLElement(this, false, parameters);
   }

   public CMTemplate getXSLTemplate(CMComponent context, BuildParameters parameters) {
      CMTemplate cmtemplate = getXSLTemplates(this);
      CMTemplate template = null;
      if (context != null) {
         template = getXSLTemplates(context, this);
      }
      cmtemplate = (template != null) ? template : cmtemplate;
      if (cmtemplate != null && !parameters.getModify()) {
         String templatetype = CMDBUtils.getTypeString(parameters.getDesiredMarkup());
         return (CMTemplate)getWorkspace().getInstance(cmtemplate.getBaseObject(),
               getWorkspace().getType(templatetype));
      }
      return null;
   }

   /**
    * Returns the cmcomponent as an XML element. During the conversion the parameters
    * of the current request are taken into account. The produced XML document contains
    * also the cmcontent objects associated with this component. Therefore the separation
    * of content and component is not visible in the XML document and thus hidden from
    * the user.
    * @param parameters    parameters of the current request
    * @return              this component as XML element
    */
   protected Element toXMLElement(CMComponent context, boolean addTemplates,
         BuildParameters parameters) {
      if (isValid()) {
         // System.out.println("converting \""+this.getBaseObject().getOID()
         //      + "\" of type "+this.getInstanceType().getInstanceName()+".");
         stamp = parameters.getStamp();
         Element element = new Element(XMLTagnames.ELEMENT_WEBOBJECT);
         element.setAttribute(XMLTagnames.ATTRIBUTE_STAMP, this.getStamp());
         element.setAttribute(XMLTagnames.ATTRIBUTE_OID, this.getBaseObject().getOID());
         element.setAttribute(XMLTagnames.ATTRIBUTE_TYPE,
               this.getInstanceType().getInstanceName());
         element.setAttribute(XMLTagnames.ATTRIBUTE_NAME, this.getName());
         // attributes
         addAttributes(element, addTemplates, parameters);
         // include the content attributes
         addContents(element, addTemplates, parameters);
         // include the special content
         addSpecialContent(element, addTemplates, parameters);
         // insert template if necessary
         if (addTemplates) {
            CMTemplate cmtemplate = this.getXSLTemplate(context, parameters);
            insertXSLTemplate(cmtemplate, parameters);
         }
         return element;
      } else {
         return null;
      }
   }

   protected Element toXMLSummary(CMComponent context, boolean addTemplates,
         BuildParameters parameters) {
      if (isValid()) {
         stamp = parameters.getStamp();
         Element element = new Element(XMLTagnames.ELEMENT_WEBOBJECT);
         element.setAttribute(XMLTagnames.ATTRIBUTE_STAMP, this.getStamp());
         element.setAttribute(XMLTagnames.ATTRIBUTE_OID, this.getBaseObject().getOID());
         element.setAttribute(XMLTagnames.ATTRIBUTE_TYPE,
               this.getInstanceType().getInstanceName());
         element.setAttribute(XMLTagnames.ATTRIBUTE_NAME, this.getName());
         addContents(element, addTemplates, parameters);
         return element;
      } else {
         return null;
      }
   }

   /**
    * Returns a collection of XSL templates stored in the CMServer database for the given
    * component. To do so, this method uses the association for default templates. When
    * interested in container-context sensitive templates use the implementation with two
    * parameters.
    * @param component     component to retrive templates for
    * @return              collection of matching templates
    */
   protected CMTemplate getXSLTemplates(CMComponent component) {
      OMAssociation defaultStyle =
            getWorkspace().getAssociation(CMDBNames.ASSOCIATION_HASDEFAULTSTYLE);
      return (CMTemplate)defaultStyle.dr(component).range().getFirstInstance();
   }

   /**
    * Returns a collection of XSL templates stored in the CMServer database for the given
    * container and component. Specifying the container allows this method to retrive
    * container-context sensitive templates. When looking for default templates use the
    * implementation with only one parameter.
    * @param container     container defining the context for the templates
    * @param component     component to retrieve templates for
    * @return              collection of matching templates
    */
   protected CMTemplate getXSLTemplates(CMComponent container, CMComponent component) {
      OMAssociation hasComponents = (OMSAssociation)getWorkspace().getAssociation(
            CMDBNames.ASSOCIATION_HASCOMPONENTS).dr(container).rr(component);
      return (CMTemplate)getWorkspace().getAssociation(CMDBNames.ASSOCIATION_HASSTYLE).dr(
            hasComponents).range().getFirstInstance();
   }

   protected void insertXSLTemplate(CMTemplate cmtemplate, BuildParameters parameters) {
      if (cmtemplate != null) {
         parameters.getStylesheet().addTemplate(cmtemplate.getBaseObject().getOID(),
               createMatchClause(this.getStamp()), cmtemplate.getTemplate());
      }
   }

   protected String getStamp() {
      return this.stamp;
   }

   protected String createMatchClause(String stamp) {
      return XMLTagnames.ELEMENT_WEBOBJECT + "[@" + XMLTagnames.ATTRIBUTE_STAMP + "='"
            + stamp + "']";
   }

//
// Rendering of standard OMS/Java objects in XML.
//

   /**
    * Renders a given OMSAttribute as XML element taking the given parameters into account.
    * This process is in accordance to the DTD specified for OMS.
    * @param attribute     attribute to render
    * @param parameters    parameters of the request
    * @return              XML representation of the attribute
    */
   protected Element attribute(OMSAttribute attribute, BuildParameters parameters) {
      Element element = new Element(XMLTagnames.ELEMENT_ATTRIBUTE);
      element.setAttribute(new Attribute(XMLTagnames.ATTRIBUTE_NAME, attribute.getName()));
      return element;
   }

   /**
    * Renders a given OMSCollection as XML element taking the given parameters into
    * account. This process is in accordance to the DTD specified for OMS.
    * @param collection    collection to render
    * @param parameters    parameters of the request
    * @return              XML representation of the collection
    */
   protected Element collection(OMSCollection collection, boolean addTemplates,
         BuildParameters parameters) {
      Element element = new Element(XMLTagnames.ELEMENT_COLLECTION);
      element.setAttribute(new Attribute(XMLTagnames.ATTRIBUTE_OID,collection.getOID()));
      // element.setAttribute(new Attribute(XMLTagnames.ATTRIBUTE_NAME, collection.getInstanceName()));
      element.setAttribute(new Attribute(XMLTagnames.ATTRIBUTE_MEMBERTYPE,
            collection.getMemberType().getInstanceName()));
      addMembers(collection, element, addTemplates, parameters);
      return element;
   }

   /**
    * Renders a value element for a given OMSAttribute taking the given parameters into
    * account. This process is in accordance to the DTD specified for OMS.
    * @param attribute     attribute in question
    * @param parameters    parameters of the request
    * @return              XML representation of the value
    */
   protected Element value(OMSAttribute attribute, boolean addTemplates,
         BuildParameters parameters) {
      Object value = this.getAttributeValue(attribute.getName());
      if (value == null) {
         return null;
      } else if (value instanceof OMSCollection) {
         return collection((OMSCollection)value, addTemplates, parameters);
      } else if (value instanceof OMSInstance) {
         if (value instanceof CMComponent) {
            CMComponent cmcomponent =
                  (CMComponent)OMSPolymorphism.getLeafInstance((OMSInstance)value);
            if (cmcomponent != null) {
               Element result = cmcomponent.toXMLElement(this, addTemplates, parameters);
               return result;
            } else {
               return null;
            }
         }
         return oid((OMSInstance)value,parameters);
      } else if (getWorkspace().isBaseType(attribute.getType())) {
         return basetype(value, attribute.getType().getInstanceName(), parameters);
      }
      return new Element(XMLTagnames.ELEMENT_ERROR);
   }

   /**
    * Renders a given OMInstance as oid element taking the given parameters into
    * account. This process is in accordance to the DTD specified for OMS.
    * @param instance      instance to render
    * @param parameters    parameters of the request
    * @return              oid element of the instance
    */
   protected Element oid(OMInstance instance, BuildParameters parameters) {
      Element element = new Element(XMLTagnames.ELEMENT_OID_UNI);
      Object instanceName = instance.getInstanceName();
      if (instanceName != null) {
         element.setAttribute(new Attribute(XMLTagnames.ATTRIBUTE_NAME,
               instance.getInstanceName()));
      }
      element.setAttribute(new Attribute(XMLTagnames.ATTRIBUTE_TYPE,
            this.getInstanceType().getInstanceName()));
      element.addContent(instance.getOID());
      return element;
   }

   /**
    * Renders a given value as a basetype XML element taking the given parameters into
    * account. This process is in accordance to the DTD specified for OMS.
    * @param value         value to render
    * @param type          name of the type of the value
    * @param parameters    parameters of the request
    * @return              basetype element of the instance
    */
   protected Element basetype(Object value, String type, BuildParameters parameters) {
      Element element = new Element(type);
      element.addContent((value != null) ? value.toString() : XMLTagnames.VALUE_NULL);
      return element;
   }

   /**
    * Renders a given method input as a input XML element taking the given parameters into
    * account. This process is in accordance to the DTD specified for OMS.
    * @param value         value to render
    * @param parameters    parameters of the request
    * @return              input element of the instance
    */
   protected Element input(String value) {
      Element element = new Element(XMLTagnames.ELEMENT_INPUT);
      element.addContent(new Element(value));
      return element;
   }

   /**
    * Renders a given method output as a input XML element taking the given parameters
    * into account. This process is in accordance to the DTD specified for OMS.
    * @param value         value to render
    * @param parameters    parameters of the request
    * @return              output element of the instance
    */
   protected Element output(String value) {
      Element element = new Element(XMLTagnames.ELEMENT_OUTPUT);
      element.addContent(new Element(value));
      return element;
   }

//
// Support and Helper Methods
//

   /**
    * Iterates through all attributes of this component and adds them to the given
    * element. During this process the parameters of the current request are taken into
    * account.
    * @param element       element to add attributes to
    * @param parameters    parameters of the request
    */
   protected void addAttributes(Element element, boolean addTemplates,
         BuildParameters parameters) {
      for(Iterator iterator = this.getWorkspace().getAttributes(this.getInstanceType());
            iterator.hasNext(); ) {
         OMSAttribute omsAttribute = (OMSAttribute)iterator.next();
         Element value = value(omsAttribute, addTemplates, parameters);
         if (value != null) {
            Element attribute = attribute(omsAttribute, parameters);
            attribute.addContent(value);
            element.addContent(attribute);
         }
      }
   }

   /**
    * Appends the title content which is common to all cmcomponents to the given element.
    * During this process the parameters of the current request are taken into account.
    * @param element       element to add the title content element to
    * @param parameters    parameters of the request
    */
   protected void addContents(Element element, boolean addTemplates,
         BuildParameters parameters) {
      CMContent cmcontent = getContent(CMDBNames.ASSOCIATION_HASTITLECONTENT, parameters);
      if (cmcontent != null) {
         cmcontent.appendXMLElements(element, parameters);
      }
   }

   /**
    * Appends a special content element to the given element if special content is present
    * in this element. During this process the parameters of the current request are taken
    * into account.
    * @param element       element to add the special content element to
    * @param parameters    parameters of the request
    */
   protected void addSpecialContent(Element element, boolean addTemplates,
         BuildParameters parameters) {
      if (specialContent != null) {
         Element attribute = HelperFunctions.createElement(XMLTagnames.ELEMENT_ATTRIBUTE,
               XMLTagnames.ATTRIBUTE_NAME, XMLTagnames.VALUE_SPECIAL);
         Element mixed = new Element(XMLTagnames.ELEMENT_MIXED);
         try {
            mixed.setContent(specialContent);
         } catch (Exception e) { }
         attribute.addContent(mixed);
         element.addContent(attribute);
      }
   }

   /**
    * Iterates over all members of a given collection and adds them to the given element.
    * During this process the parameters of the current request are taken into account.
    * @param collection    collection to add members of
    * @param element       element to add members to
    * @param parameters    parameters of the request
    */
   protected void addMembers(OMSCollection collection, Element element,
         boolean addTemplates, BuildParameters parameters) {
      OMType membertype = collection.getMemberType();
      for (Iterator iterator = collection.instances(); iterator.hasNext(); ) {
         if (getWorkspace().isBaseType(membertype)) {
            element.addContent(basetype(iterator.next(),membertype.getInstanceName(),
                  parameters));
         } else {
            OMInstance instance = (OMInstance)iterator.next();
            if (instance instanceof CMComponent) {
               CMComponent component =
                     (CMComponent)OMSPolymorphism.getLeafInstance(instance);
               if (component == null) {
                  System.out.println("OMSPolymorphism failed "
                        + ((CMComponent)instance).getName());
               }
               element.addContent(component.toXMLElement(this, addTemplates, parameters));
            } else {
               element.addContent(oid(instance,parameters));
            }
         }
      }
   }

   /**
    * Iterates over all inputs of a given method and adds them to the given element.
    * During this process the parameters of the current request are taken into account.
    * @param method        method to add inputs of
    * @param element       element to add inputs to
    * @param parameters    parameters of the request
    */
   protected void addInputs(OMSMethod method, Element element, BuildParameters parameters) {

      for(Iterator i = method.getParameterTypes(); i.hasNext(); ) {
         element.addContent(input((String)i.next()));
      }
   }

   /**
    * Iterates over all outputs of a given method and adds them to the given element.
    * During this process the parameters of the current request are taken into account.
    * @param method        method to add outputs of
    * @param element       element to add oututs to
    * @param parameters    parameters of the request
    */
   protected void addOutput(OMSMethod method, Element element, BuildParameters parameters) {
      String type = method.getReturnType().getInstanceName();
      if (type != null) {
         element.addContent(output(type));
      }
   }

}