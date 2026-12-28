/*
 * @(#)WMLTemplate.java	1.0   01/01/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

/**
 * Class <code>WMLTemplate</code> is the implementation of type 'wmltemplate' of the
 * underlying CMServer database. WMLTemplate objects are used to represent XSLT rules
 * producing WML output.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 */

public class WMLTemplate extends CMTemplate {

//
// OMS/Java Specific Implemenation.
//

   /**
    * Sets the template for this wml-template object. The template is a string containing
    * a valid XSL transformation. The validity of the XSLT is never checked in the
    * CMServer application, so if there is any mistake, it will occure in the XSLT
    * processor.
    * @param template      XSLT template for this object
    */
   public synchronized void setTemplate(String template) {
      this.setAttributeValue("template", template, false);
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