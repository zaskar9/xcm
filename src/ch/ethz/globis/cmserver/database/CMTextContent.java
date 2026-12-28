/*
 * @(#)CMTextContent.java	1.0   01/01/01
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
import ch.ethz.globis.cmserver.util.HelperFunctions;
import ch.ethz.globis.cmserver.util.XMLElementer;
import ch.ethz.globis.cmserver.util.XMLTagnames;

/**
 * Class <code>CMTextContent</code> is the implementation of type 'cmtextcontent' of the
 * underlying CMServer database. CMTextContent objects represent the language-dependant
 * part of objects of type CMText.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 */

public class CMTextContent extends CMContent {

//
// OMS/Java Specific Implementation.
//

   /**
    * Sets the content of this text content object. This can be a string containing
    * only text. If it contains tags and markup those will be ignored by the CMServer
    * system.
    * @param content    content of this text content object
    */
   public synchronized void setContent(String content) {
      this.setAttributeValue("content", content, false);
   }

   /**
    * Returns the content stored in this text content object. The content is a string
    * containing text. If the string contains markup or tags they should be ignored.
    * @return     content of this text content object
    */
   public synchronized String getContent() {
      return (String)this.getAttributeValue("content", false);
   }

//
// Generation of XML.
//

   /**
    * Appends this content object to the XML representation of the cmtext object given
    * as XML element. To allow parameterized creation of the output document the
    * parameters of the current request are passed to this method.
    * @param element       element to append content to
    * @param parameters    parameters of the current request
    */
   public void appendXMLElements(Element element, BuildParameters parameters) {
      Element attribute = HelperFunctions.createElement(XMLTagnames.ELEMENT_ATTRIBUTE,XMLTagnames.ATTRIBUTE_NAME,XMLTagnames.VALUE_CONTENT);
      Element string = new Element(XMLTagnames.ELEMENT_STRING);
      string.setText(getContent());
      attribute.addContent(string);
      element.addContent(attribute);
   }

}