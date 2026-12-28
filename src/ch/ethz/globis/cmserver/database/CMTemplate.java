/*
 * @(#)CMTemplate.java	1.0   01/01/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

import org.xdatabase.om.workspace.OMSInstance;

/**
 * Class <code>CMTemplate</code> is the implementation of type 'cmtemplate' of the
 * underlying CMServer database. CMTemplate object represent the common superclass for
 * all template objects used to build XSLT stylesheets. A template contains one or more
 * XSLT rules.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 * @modified Patrick Buechler
 */

public class CMTemplate extends OMSInstance {

//
// OMS/Java Specific Implementation.
//

   /**
    * Sets the name of this templates. The name is used as a more human readable object
    * identifier distinguishing one template from another. Therfore it should not be set
    * by user classes and use of this method should be restricted to the OMS/Java
    * framework only.
    * @param name    name of this template
    */
   public synchronized void setName(String name) {
      this.setAttributeValue("name", name, false);
   }

   /**
    * Returns the name of this template. Names are used as human readble object
    * identifiers allowing to distinguish the various templates.
    * @return     name of this template
    */
   public synchronized String getName() {
      return (String)this.getAttributeValue("name", false);
   }

//
// Support and Helper Methods.
//

   public synchronized void setTemplate(String template) {
   }
   
   public synchronized void setLayoutTemplate(String template) {
   }

   /**
    * Returns the template as a string. As there can be no templates of type cmtemplate
    * in the CMServer database, this method just return the empty string.
    * @return     template stored in this object (always empty)
    */
   public synchronized String getTemplate() {
      return "";
   }
   
    /**
    * Returns the layoutTemplate stored in this cmtemplate object. This is a string
    * containing an XML Element
    * @return     XML Element containing laoyut-information for this object
    */
   public synchronized String getLayoutTemplate() {
      return (String)this.getAttributeValue("layoutTemplate", false);
   }

}