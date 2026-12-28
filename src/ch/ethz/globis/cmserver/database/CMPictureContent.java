/*
 * @(#)CMPictureContent.java	1.0   01/01/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

import java.net.URL;
import org.jdom.Element;
import ch.ethz.globis.cmserver.util.BuildParameters;
import ch.ethz.globis.cmserver.util.HelperFunctions;
import ch.ethz.globis.cmserver.util.PropertyNames;
import ch.ethz.globis.cmserver.util.ServerProperties;
import ch.ethz.globis.cmserver.util.XMLTagnames;
import ch.ethz.globis.cmserver.exception.EngineException;

/**
 * Class <code>CMPictureContent</code> is the implementation of type 'cmpicturecontent'
 * of the underlying CMServer database. Objects of type CMPictureContent contain the
 * language dependant part of an object of type CMPicture. This enables the system to
 * manage various images for different languages.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 */

public class CMPictureContent extends CMContent {

//
// OMS/Java Specific Implementation.
//

   /**
    * Sets the name and the path of this image. This can be either done relative to the
    * servlet or absolute from a given picture path.
    * @param image      path and image name
    */
   public synchronized void setImage(String image) {
      this.setAttributeValue("image", image, false);
   }

   /**
    * Returns the name and the path of this image as a string.
    * @return     name and path of this image
    */
   public synchronized String getImage() {
      return this.getAttributeValue("image", false).toString();
   }

   /**
    * Sets an alternate textual representation of this object in case the targeted user
    * agent is not capable of displaying picture information.
    * @param alternate     alternate representation of this picture
    */
   public synchronized void setAlternate(String alternate) {
      this.setAttributeValue("alternate", alternate, false);
   }

   /**
    * Returns the alternate representation of this picture content to be used for user
    * agent that can display textual content only.
    * @return     alternate representation of this picture
    */
   public synchronized String getAlternate() {
      return this.getAttributeValue("alternate", false).toString();
   }

   /**
    * Sets the status of the given path to either relative to the servlet or not. If a
    * path is set to be relative it will not be modified by server engine and rendered
    * as is into the output document. This option has also to be set to true if a picture
    * on another webserver is to be referenced. If the path is not relative the picture
    * is assumed to be in a subdirectory of the directory specified by the picture path
    * environment setting in cmserver.properties.
    * @param relative      true if the path is relative to the servlet, false otherwise
    */
   public synchronized void setRelative(Boolean relative) {
      this.setAttributeValue("relative", relative, false);
   }

   /**
    * Returns true if the path is relative to the servlet or if the picture is on another
    * webserver. If it returns false the picture is assumed to be in a subdirectory of
    * the directory specified by the picture path environment setting in then
    * cmserver.properties file.
    * @return     true if the path is relative to the servlet, false otherwise
    */
   public synchronized Boolean getRelative() {
      return (Boolean)this.getAttributeValue("relative", false);
   }

//
// Generation of XML.
//

   /**
    * Appends this content object to the XML representation of the cmpicture object given
    * as XML element. To allow parameterized creation of the output document the
    * parameters of the current request are passed to this method.
    * @param element       element to append content to
    * @param parameters    parameters of the current request
    */
   public void appendXMLElements(Element element, BuildParameters parameters) {
      // image
      Element attribute = HelperFunctions.createElement(XMLTagnames.ELEMENT_ATTRIBUTE,XMLTagnames.ATTRIBUTE_NAME,XMLTagnames.VALUE_IMAGE);
      Element image = new Element(XMLTagnames.ELEMENT_STRING);
      if (getRelative().booleanValue() || parameters.getModify()) {
         image.addContent(getImage());
      } else {
         image.addContent(getPath(getImage()));
      }
      attribute.addContent(image);
      element.addContent(attribute);
      // alternate
      attribute = HelperFunctions.createElement(XMLTagnames.ELEMENT_ATTRIBUTE,XMLTagnames.ATTRIBUTE_NAME,XMLTagnames.VALUE_ALTERNATE);
      Element alternate = new Element(XMLTagnames.ELEMENT_STRING);
      alternate.addContent(getAlternate());
      attribute.addContent(alternate);
      element.addContent(attribute);
   }

   /**
    * Returns the full path of a given file if it is located in the directory specified
    * by the picture path environment setting in the cmserver.properties file.
    * @param file    file name
    * @return        full path of the specified file
    */
   private String getPath(String file) {
      try {
         String path = ServerProperties.getProperty(PropertyNames.PICTUREPATH);
         String port = ServerProperties.getProperty(PropertyNames.SERVERPORT);
         return HelperFunctions.getPath(path, file,Integer.parseInt(port));
      } catch (EngineException e) {
         return file;
      }
   }
}