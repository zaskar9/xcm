/*
 * @(#)CMMixedContent.java	1.0   01/01/10
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

import java.util.List;
import org.jdom.Element;
import ch.ethz.globis.cmserver.util.BuildParameters;
import ch.ethz.globis.cmserver.util.HelperFunctions;
import ch.ethz.globis.cmserver.util.XMLElementer;
import ch.ethz.globis.cmserver.util.XMLTagnames;
import org.xdatabase.om.OMCollection;

/**
 * Class <code>CMMixedContent</code> is the implementation of type 'cmmixedcontent' of the
 * underlying CMServer database. CMMixedContent objects represent the language-dependant
 * part of objects of type CMMixed.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/10
 * @since   CMServer1.0
 */

public class CMMixedContent extends CMContent {

//
// OMS/Java Specific Implementation.
//

   /**
    * Sets the content of this mixed content object. This can be a string containing
    * tags and markup, which are later parsed and resolved.
    * @param content    content of this mixed content object
    */
   public synchronized void setContent(String content) {
      this.setAttributeValue("content", content, false);
   }

   /**
    * Returns the content stored in this mixed content object. The content is a string
    * containing text and markup as well. To parse the markup further steps have to be
    * applied to this string.
    * @return     content of this mixed content object
    */
   public synchronized String getContent() {
      return (String)this.getAttributeValue("content", false);
   }

   /**
    * Sets the keywords of this content as a collection of strings. This attribute is not
    * yet used in the CMServer framework, but one can imagine that this information
    * could be helpful to support search engines in the future.
    * @param keywords      collection of keywords as strings
    */
   public synchronized void setKeywords(OMCollection keywords) {
      this.setAttributeValue("keywords", keywords, false);
   }

   /**
    * Returns the collection of keywords for this content. Each member of the collection
    * is a string representing one keyword.
    * @return     collection of keywords as strings
    */
   public synchronized OMCollection getKeywords() {
      return (OMCollection)this.getAttributeValue("keywords", false);
   }

//
// Generation of XML.
//

   /**
    * Appends this content object to the XML representation of the cmmixed object given
    * as XML element. To allow parameterized creation of the output document the
    * parameters of the current request are passed to this method. When delivering the
    * content for publishing the mixed content stored in this element is parsed prior
    * to inclusion in the XML document. If the request is to modify the content, then
    * referenced objects are not inlined but passed on as tags and markup.
    * @param element       element to append content to
    * @param parameters    parameters of the current request
    */
   public void appendXMLElements(Element element, BuildParameters parameters) {
      Element attribute = HelperFunctions.createElement(XMLTagnames.ELEMENT_ATTRIBUTE,XMLTagnames.ATTRIBUTE_NAME,XMLTagnames.VALUE_CONTENT);
      Element mixed;
      if (parameters.getModify()) {
         mixed = new Element(XMLTagnames.ELEMENT_MIXED);
         mixed.setText(getContent());
      } else {
         mixed = XMLElementer.createMixedContentElement(XMLTagnames.ELEMENT_MIXED, getContent());
      }
      attribute.addContent(mixed);
      element.addContent(attribute);
   }

}