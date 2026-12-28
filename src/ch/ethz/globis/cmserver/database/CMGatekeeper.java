/*
 * @(#)CMGatekeeper.java	1.0   01/01/01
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
 * Class <code>CMGatekeeper</code> is the implementation of type 'cmgatekeeper' of the
 * underlying CMServer database. Objects of type CMGatekeeper are used in the process of
 * object validation to determine if a given object should be included in the XML
 * output.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 */

public class CMGatekeeper extends OMSInstance {

//
// OMS/Java Specific Implementation.
//

   /**
    * Sets the name for this gatekeeper object. The name can be though of as a more
    * human readable unique object identifier. Therfore it should not be used by any
    * user classes but by the OMS/Java system only.
    * @param name    name of this gatekeeper
    */
   public synchronized void setName(String name) {
      this.setAttributeValue("name", name, false);
   }

   /**
    * Returns the name of this gatekeeper. The name is a more human readable object
    * identifier and can be used to reference objects within the CMServer framework.
    * @return     name of this gatekeeper
    */
   public synchronized String getName() {
      return (String)this.getAttributeValue("name", false);
   }

   /**
    * Sets the description of a gatekeeper. The description is a string describing the
    * purpose or functionality of a given gatekeeper. It is never used in the CMServer
    * application, but has proven to be useful to distinguish objects in the underlying
    * database or in future user interfaces.
    * @param description      a description for this gatekeeper
    */
   public synchronized void setDescription(String description) {
      this.setAttributeValue("description", description, false);
   }

   /**
    * Returns the description of a gatekeeper. This string can contain useful information
    * about a gatekeeper or its functionality. For use in future graphical user interfaces
    * or the distinguish objects from one another.
    * @return     a description of this gatekeeper
    */
   public synchronized String getDescription() {
      return (String)this.getAttributeValue("description", false);
   }

//
// Object Checking and Validation.
//

   /**
    * This method is called by the CMServer application to check whether a given
    * component should be included in the XML output document. This default
    * implementation allows all components to be rendered on a website. Depending on its
    * functionality a refined gatekeeper should redefine this method to do some more
    * elaborate checking and object validation.
    * @param cmcomponent      component to check and validate
    * @return                 true if the component is valid, false otherwise
    */
   public synchronized Boolean passesGate(CMComponent cmcomponent) {
      return new Boolean(true);
   }

}