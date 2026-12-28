/*
 * @(#)CMPicture.java	1.0   01/01/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

import org.jdom.Element;
import ch.ethz.globis.cmserver.util.BuildParameters;
import ch.ethz.globis.cmserver.util.OMSPolymorphism;
import ch.ethz.globis.cmserver.util.XMLTagnames;
import org.xdatabase.om.workspace.OMSInstance;
import org.sigtec.util.Log;

/**
 * Class <code>CMPicture</code> is the implementation of type 'cmpicture' of the
 * underlying CMServer database. Objects of type CMPicture are used to model pictures
 * contained in a webpage. The language-dependant part of these objects is stored in
 * objects of type CMPictureContent.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 * @see     CMPictureContent
 */

public class CMPicture extends CMComponent {

//
// OMS/Java Specific Implementation.
//

   /**
    * Sets the border attribute for this picture. The border attribute can be used to
    * decide whether an image should be rendered with or without a border.
    * @param border     number denoting the width of the border
    */
   public synchronized void setBorder(Integer border) {
      this.setAttributeValue("border", border, false);
   }

   /**
    * Returns the current width of the border that should be rendered around the picture.
    * If there should be no border at all the method will return 0.
    * @return     width of the border of this picture
    */
   public synchronized Integer getBorder() {
      return (Integer)this.getAttributeValue("border", false);
   }

   /**
    * Sets the preferred with of the picture. This information can be used to render the
    * picture at this width if the targeted user agent allows such modification of
    * content on the fly.
    * @param width      preferred width of this picture, -1 if it should not be resized
    */
   public synchronized void setWidth(Integer width) {
      this.setAttributeValue("width", width, false);
   }

   /**
    * Returns the preferred width of this picture component, or -1 if the picture should
    * not be resized. This information can be used to instruct the user agent to modify
    * the image accordingly.
    * @return     preferred width of the picture
    */
   public synchronized Integer getWidth() {
      return (Integer)this.getAttributeValue("width", false);
   }

   /**
    * Sets the preferred height of the picture. This information can be used to render the
    * picture at this height if the targeted user agent allows such modification of
    * content on the fly.
    * @param height     preferred height of this picture, -1 if it should not be resized
    */
   public synchronized void setHeight(Integer height) {
      this.setAttributeValue("height", height, false);
   }

   /**
    * Returns the preferred height of this picture component, or -1 if the picture should
    * not be resized. This information can be used to instruct the user agent to modify
    * the image accordingly.
    * @return     preferred height of the picture
    */
   public synchronized Integer getHeight() {
      return (Integer)this.getAttributeValue("height", false);
   }

//
// Overwritten Methods Inherited from CMComponent.
//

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
   public synchronized void setAttributeValue(String attribute, Object value, BuildParameters parameters) {
      if (attribute.equals(XMLTagnames.VALUE_IMAGE) || attribute.equals(XMLTagnames.VALUE_ALTERNATE)) {
         CMContent cmcontent = getContent(CMDBNames.ASSOCIATION_HASPICTURECONTENT,parameters);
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

   /**
    * Add the content objects associated with this picture component to the given
    * XML element. To allow parameterized building of the XML output document the
    * parameters of the current request have also to be passed to this method.
    * @param element       XML element to add content objects to
    * @param parameters    parameters of the current request
    */
   protected void addContents(Element element, boolean addTemplates, BuildParameters parameters) {
      // first add the usual contents
      super.addContents(element, addTemplates, parameters);
      // now add the special attribute content
      CMContent cmcontent = getContent(CMDBNames.ASSOCIATION_HASPICTURECONTENT, parameters);
      if (cmcontent != null) {
         cmcontent.appendXMLElements(element,parameters);
      } else {
         System.out.println("No content found for: "+this.getName());
      }
   }

}