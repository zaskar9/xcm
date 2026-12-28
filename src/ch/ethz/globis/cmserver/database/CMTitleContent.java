/*
 * @(#)CMTitleContent.java	1.0   01/01/01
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
import ch.ethz.globis.cmserver.util.XMLTagnames;

/**
 * Class <code>CMTitleContent</code> is the implementation of type 'cmtitlecontent' of
 * the underlying CMServer database. It is used to represent the language-dependant
 * part of the title attribute common to all objects of type 'cmobject'.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 */

public class CMTitleContent extends CMContent {

//
// OMS/Java Specific Implementation.
//

   /**
    * Sets the title in this title content object. This should be a pure character string
    * containg no tags or markup.
    * @param title      title represented by this content object
    */
   public void setTitle(String title) {
      this.setAttributeValue("title", title, false);
   }

   /**
    * Returns the title represented by this title object. This is normally a pure string
    * of characters containing on tags or markup.
    */
   public String getTitle() {
      return (String)this.getAttributeValue("title", false);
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
      Element attribute = HelperFunctions.createElement(XMLTagnames.ELEMENT_ATTRIBUTE,XMLTagnames.ATTRIBUTE_NAME,XMLTagnames.VALUE_TITLE);
      Element title = new Element(XMLTagnames.ELEMENT_STRING);
      title.addContent(getTitle());
      attribute.addContent(title);
      element.addContent(attribute);
   }

}