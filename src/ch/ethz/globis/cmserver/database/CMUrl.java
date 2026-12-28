/*
 * @(#)CMUrl.java	1.0   01/01/02
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

import ch.ethz.globis.cmserver.util.HelperFunctions;
import ch.ethz.globis.cmserver.util.PropertyNames;
import ch.ethz.globis.cmserver.util.ServerProperties;

/**
 * Class <code>CMUrl</code> is the implementation of type 'cmurl' of the underlying
 * CMServer database. A CMUrl objects represents an url pointing to another page on this
 * server or to a remote location on another web server.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/02
 * @since   CMServer1.0
 */

public class CMUrl extends CMComponent {

//
// OMS/Java Specific Implementation.
//

   /**
    * Sets the reference for this cmurl object. The reference is a string containing the
    * URL this object is pointing to.
    * @param reference     URL this object is representing
    */
   public synchronized void setReference(String reference) {
      this.setAttributeValue("reference", reference, false);
   }

   /**
    * Returns the reference of this cmurl object. The reference is a string containing the
    * URL this object is prepresenting.
    * @return     refrence stored in this object
    */
   public synchronized String getReference() {
      String reference = (String)this.getAttributeValue("reference", false);
      String prefix = "";
      String result = "";
      if (this.getInternal() != null && this.getInternal().booleanValue()) {
         prefix = HelperFunctions.getPathPrefix();
      }
      if (reference != null) {
         result = prefix + reference;
      }
      return result;
   }

   /**
    * Sets the valid attribute of this object. The valid attribute gives information
    * about the current validity of the URL stored in this object. This feature is not
    * used at the current stage but should be used in the future for link checking and
    * similar functions.
    * @param valid      validity of the reference stored in this object
    */
   public synchronized void setValid(Boolean valid) {
      this.setAttributeValue("valid", valid, false);
   }

   /**
    * Returns information about the validity of the reference stored in this cmurl
    * object.
    * @return     validity of the reference stored in this object
    */
   public synchronized Boolean getValid() {
      return (Boolean)this.getAttributeValue("valid", false);
   }

   /**
    * Sets the internal attribute of this object. This attribute contains information
    * about the scope of this cmurl object. If it is set to true, the link points to a
    * page on the CMServer system. If it is set to false the link points to any website
    * on the internet.
    * @param internal      value of the internal attribute
    */
   public synchronized void setInternal(Boolean internal) {
      this.setAttributeValue("internal", internal, false);
   }

   /**
    * Returns the current value of the internal attribute.
    * @return     value of the internal attribute
    */
   public synchronized Boolean getInternal() {
      return (Boolean)this.getAttributeValue("internal", false);
   }

}