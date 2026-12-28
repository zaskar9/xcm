/*
 * @(#)HTMLTemplate.java	1.0   01/01/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

/**
 * Class <code>HTMLTemplate</code> is the implementation of type 'htmltemplate' of the
 * underlying CMServer database. HTMLTemplate objects are used to represent XSLT rules
 * producing HTML output. When the XSL-GUI is used this class also holds the XML-ELement which is needed
 * to create the HTML-template.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 * @modified Patrick Buechler 
 */

public class HTMLTemplate extends CMTemplate {

//
// OMS/Java Specific Implemenation.
//

   /**
    * Sets the template for this html-template object. The template is a string containing
    * a valid XSL transformation. The validity of the XSLT is never checked in the
    * CMServer application, so if there is any mistake, it will occure in the XSLT
    * processor.
    * @param template      XSLT template for this object
    */
   public synchronized void setTemplate(String template) {
      this.setAttributeValue("template", template, false);
   }
   
    /**
    * Sets the layoutTemplate for this html-template object. With the help of this layoutTemplate it is possible to generate
    * the HTML-template represented by this class. The template is a string containing
    * a valid XML element. The validity of the XML is never checked in the
    * CMServer application, so if there is any mistake, it will occure in the XSLT
    * processor.
    * @param layoutTemplate      XML-Element to create the template for this object
    */
   public synchronized void setLayoutTemplate(String layoutTemplate) {
      this.setAttributeValue("layoutTemplate", layoutTemplate, false);
   }

   /**
    * Returns the template stored in this html-template object. This is a string
    * containing XSL transformation.
    * @return     XSLT template for this object
    */
   public synchronized String getTemplate() {
      return (String)this.getAttributeValue("template", false);
   }
   
}