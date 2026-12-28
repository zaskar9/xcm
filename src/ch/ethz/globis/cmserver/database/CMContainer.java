/*
 * @(#)CMContainer.java	1.0   01/01/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

import java.util.Iterator;
import java.util.Vector;
import org.jdom.Attribute;
import org.jdom.Element;
import ch.ethz.globis.cmserver.util.OMSPolymorphism;
import ch.ethz.globis.cmserver.util.BuildParameters;
import ch.ethz.globis.cmserver.util.XMLElementer;
import ch.ethz.globis.cmserver.util.XMLTagnames;
import org.xdatabase.om.OMAssociation;
import org.xdatabase.om.OMBinType;
import org.xdatabase.om.OMCollection;
import org.xdatabase.om.OMIterator;
import org.xdatabase.om.OMInstance;
import org.xdatabase.om.OMObject;
import org.xdatabase.om.OMType;
import org.xdatabase.om.workspace.OMSInstance;
import org.sigtec.util.Log;

/**
 * Class <code>CMContainer</code> is the implementation of type 'cmcontainer' of the
 * underlying CMServer database. A CMContainer object is used to introduce a
 * component/container hierarchy making it possible to construct complex page objects
 * by composing multiple layers of objects together.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 */

public class CMContainer extends CMComponent {

//
// OMS/Java Specific Implementation.
//

   /**
    * Sets the order within this container. The order is a collection of type ranking and
    * when rendering a container its components are rendered in the manner they are
    * inluded in the order collection.
    * @param order      ranking of cmcomponents
    */
   public synchronized void setOrder(OMCollection order) {
      this.setAttributeValue("order", order, false);
   }

   /**
    * Returns the order of components within this container. The order is a collection of
    * type ranking with membertype cmcomponent. Not all components of a container have
    * to be included in the order collection.
    * @return     ranking of cmcomponents
    */
   public synchronized OMCollection getOrder() {
      return (OMCollection)this.getAttributeValue("order", false);
   }

   public synchronized void setFunction(String function) {
      this.setAttributeValue("function", function, false);
   }

   public synchronized String getFunction() {
      return (String)this.getAttributeValue("function", false);
   }

//
// Support and Helper Methods
//

   /**
    * Adds a component to this container. This method is not used at this stage of
    * development of the CMServer system. When building websites by means of a graphical
    * user interface in futur this method will become important.
    * @param component     component to add to this container
    */
   public synchronized boolean add(CMComponent component) {
      OMAssociation components = getWorkspace().getAssociation(CMDBNames.ASSOCIATION_HASCOMPONENTS);
      return components.add(this, component);
   }

   public synchronized boolean remove(CMComponent component) {
      OMAssociation components = getWorkspace().getAssociation(CMDBNames.ASSOCIATION_HASCOMPONENTS);
      return components.remove(this, component);
   }

   /**
    * Returns all components contained in this container. The components are returned in
    * no particular order. To gain information about the order refer to the order
    * property.
    * @return     components in this container
    */
   public synchronized OMCollection getComponents() {
      OMAssociation components = getWorkspace().getAssociation(CMDBNames.ASSOCIATION_HASCOMPONENTS);
      return components.dr(this).range();
   }

//
// Generation of XML
//

   /**
    * Returns this container in XML representation. In doing all components contained in
    * this container are added as children. Again the parameters of the current request
    * are passed along to allow parameterized building of the XML document.
    * @param parameters    parameters of the current request
    * @return              XML element representing this container
    */
   public Element toXMLElement(CMComponent context, boolean addTemplates, BuildParameters parameters) {
      Element element = super.toXMLElement(context, addTemplates, parameters);
      if (this.getFunction() != null) {
         element.setAttribute(new Attribute(XMLTagnames.ATTRIBUTE_FUNCTION, this.getFunction()));
      }
      addChildren(element, addTemplates, parameters);
      return element;
   }

   /**
    * Adds the components contained in this container as children to the given element. If
    * an order attribute is present the children are added in respect to that ranking. If
    * not or if not all components are contained in the ranking the children are added in
    * arbitrary way. The passed parameters object controls the parametrized building of
    * the XML document.
    * @param element       element to add children to
    * @param parameters    parameters of the current request
    */
   protected void addChildren(Element element, boolean addTemplates, BuildParameters parameters) {
      if (element != null) {
         // get all components of this container
         Vector webelements = CMDBUtils.vectorizeCollection(getComponents());
         // iterate through the components
         if(webelements.size() > 0) {
            Element children = new Element(XMLTagnames.ELEMENT_COMPONENTS);
            element.addContent(children);
            // first we add the elements for which the order is specified
            OMCollection order = getOrder();
            // System.out.println("Order Membertype: "+order.getMemberType().getInstanceName());
            for (OMIterator i = order.instances(); i.hasNext(); ) {
               OMInstance inst = i.nextInstance();
               // System.out.println("OMObject "+inst.getInstanceType().getInstanceName());
               OMSInstance instance = (OMSInstance)removeElement(inst, webelements);
               if (instance != null) {
                  // System.out.println("Adding with order...");
                  addChild(instance, children, addTemplates, parameters);
               } else {
                  Log.printInformation("CMContainer ("+this.getAttributeValue("name")+"): a component "
                     + "specified in the order property was not found in the container");
               }
            }
            // then we add the elements remaining in the vector webelements, i.e. those
            // without an order entry
            for (int i = 0; i < webelements.size(); i++) {
               // System.out.println("Adding without order...");
               OMSInstance instance = (OMSInstance)webelements.elementAt(i);
               addChild(instance, children, addTemplates, parameters);

            }
         }
      }
   }

   /**
    * Adds one child which is given as instance to the given element. Before adding it
    * the methods tries to find the most specific component using the OMSPolymorphism
    * mechanism. When a component is found it is appended to the element an the
    * appropriate template is added to the stylesheet.
    * @param instance         child to add
    * @param element          element to add child to
    * @param parameters       parameters of the current request
    */
   private void addChild(OMSInstance instance, Element element, boolean addTemplates, BuildParameters parameters) {
      // as there is no support for automatic polymorphism, we have to find the
      // most specific instance of the object ourselves.
      CMComponent cmcomponent = (CMComponent)OMSPolymorphism.getLeafInstance(instance);
      // render the the subcomponents in XML
      Element child = cmcomponent.toXMLElement(this, addTemplates, parameters);
      // cmcomponent.insertXSLTemplate(parameters);
      if (child != null) {
         element.addContent(child);
      }
   }

   /**
    * Searches and removes a given object from a give vector. If the object is not
    * contained inside the vector the method returns null.
    * @param component     object to search and remove
    * @param v             vector to search the object in
    */
   private Object removeElement(Object component, Vector v) {
      for (int i = 0; i < v.size(); i++) {
         Object object = v.elementAt(i);
         if (object.equals(component)) {
            v.removeElementAt(i);
            return object;
         }
      }
      return null;
   }

}