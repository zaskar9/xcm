/*
 * @(#)CMDBUpdate.java	1.0   01/01/02
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

/**
 * Class <code>CMDBUpdate</code> is used to encapsulate one database update tuple. This
 * mechanism is used during an update request from an user agent.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/02
 * @since   CMServer1.0
 */

public class CMDBUpdate {

   private String attribute;
   private String value;

   /**
    * Creates an update tuple consisting of an attribute and value pair. Such update
    * objets are used, during an update request from the user agent.
    */
   public CMDBUpdate(String attribute, String value) {
      this.attribute = attribute;
      this.value = value;
   }

   /**
    * Returns the attribute name of this update tuple.
    * @return     attribute name
    */
   public String getAttribute() {
      return this.attribute;
   }

   /**
    * Sets the attribute name for this update tuple.
    * @param attribute     attribute name
    */
   public void setAttribute(String attribute) {
      this.attribute = attribute;
   }

   /**
    * Returns the value as a string of this update tuple.
    * @return     value
    */
   public String getValue() {
      return this.value;
   }

   /**
    * Sets the value as a string of this update tuple.
    * @param value      value
    */
   public void setValue(String value) {
      this.value = value;
   }

}