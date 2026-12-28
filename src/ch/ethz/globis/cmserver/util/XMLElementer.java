/*
 * @(#)XMLElementer.java	1.0   01/01/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.util;

import java.io.StringReader;
import java.util.List;
import java.util.Vector;
import org.jdom.Document;
import org.jdom.Element;
import org.jdom.JDOMException;
import org.jdom.input.SAXBuilder;
import org.sigtec.util.Log;

/**
 * Class <code>XMLElementer</code> provides functionality for parsing a string containig
 * XML data into a JDOM representation. This is used when generating the XSLT stylesheet
 * from the database or when parsing the language-dependant content of CMText objects.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 */

public class XMLElementer {

   /**
    * Parses a string containing mixed content as text and markup and returns a list of
    * parsed XML elements. The namespace prefix and uri can be set to indicate whether
    * the parsed elements will contain namespaces.
    * @param content    string containing mixed content
    * @param prefix     namespace prefix
    * @param uri        uri of the given namespace
    * @result           parsed content
    */
   public static Element createMixedContentElement(String name, String content) {
      // add an additional root element to the data, in order to satify the parser.
      content = "<"+name+">"+content+"</"+name+">";
      SAXBuilder parser = new SAXBuilder();
      StringReader reader = new StringReader(content);
      try {
         Document doc = parser.build(reader);
         Element res = doc.getRootElement();
         res.detach();
         return res;
      } catch (JDOMException e) {
         Log.printException("XMLElementer","createMixedContentElement",e);
         return null;
      }
   }

   /**
    * Parses a string containing markuped text and returns a vector of XML elements. The
    * namespace prefix and uri can be set to indicate whether the parsed elements will
    * contain namespaces.
    * @param content       string containing markuped text
    * @param prefix        namespace prefix
    * @param uri           uri of the given namespace
    * @return              vector of XML elements
    */
   public static Vector parseElements(String content, String prefix, String uri) {
      content = "<root xmlns:"+prefix+"=\""+uri+"\">"+content+"</root>";
      SAXBuilder parser = new SAXBuilder();
      StringReader reader = new StringReader(content);
      try {
         Document doc = parser.build(reader);
         List elementList = doc.getRootElement().getContent();
         Vector elements = new Vector();
         for (int i = 0; i < elementList.size(); i++) {
            Object object = elementList.get(i);
            if (object instanceof Element) {
               ((Element)object).detach();
               elements.addElement(object);
            }
         }
         return elements;
      } catch (JDOMException e) {
         Log.printException("XMLElementer","parseElements",e);
         return null;
      }
   }

}