/*
 * @(#)CMGatekeeper.java	1.0   01/01/17
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

import java.util.Iterator;
import org.xdatabase.om.OMCollection;

/**
 * Class <code>CMWorkflowGatekeeper</code> is the implementation of type
 * 'cmworkflowgatekeeper' of the underlying CMServer database. Objects of type
 * CMWorkflowGatekeeper are used in the process of object validation to determine if a
 * given object should be included in the XML output.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/17
 * @since   CMServer1.0
 */

public class CMWorkflowGatekeeper extends CMGatekeeper {

//
// OMS/Java Specific Implementation.
//

   /**
    * Sets the owner attribute of this gatekeeper object. This collection tells the
    * system what workflow states are visible to the owner of an object.
    * @parem owner      collection of workflow states
    */
   public synchronized void setOwner(OMCollection owner) {
      this.setAttributeValue("owner", owner, false);
   }

   /**
    * Returns a collection of workflow states that are visible to the owner of a given
    * object.
    * @return     collection of workflow states
    */
   public synchronized OMCollection getOwner() {
      return (OMCollection)this.getAttributeValue("owner", false);
   }

   /**
    * Sets the supervisor attribute of this gatekeeper object. This collection tells the
    * system what workflow states are visible to the supervisor of the owner of an object.
    * @parem owner      collection of workflow states
    */
   public synchronized void setSupervisor(OMCollection supervisor) {
      this.setAttributeValue("supervisor", supervisor, false);
   }

   /**
    * Returns a collection of workflow states that are visible to the supervisor of the
    * owner of a given object.
    * @return     collection of workflow states
    */
   public synchronized OMCollection getSupervisor() {
      return (OMCollection)this.getAttributeValue("supervisor", false);
   }

   /**
    * Sets the browser attribute of this gatekeeper object. This collection tells the
    * system what workflow states are visible to the browser.
    * @parem owner      collection of workflow states
    */
   public synchronized void setBrowser(OMCollection browser) {
      this.setAttributeValue("browser", browser, false);
   }

   /**
    * Returns a collection of workflow states that are visible to the browser.
    * @return     collection of workflow states
    */
   public synchronized OMCollection getBrowser() {
      return (OMCollection)this.getAttributeValue("browser", false);
   }

//
// Object Checking and Validation.
//

   /**
    * This method is called by the CMServer application to check whether a given
    * component should be included in the XML output document. This implementation
    * allows only components that should be displayed to the browser to be rendered
    * on the website.
    * @param cmcomponent      component to check and validate
    * @return                 true if the component is valid, false otherwise
    */
   public synchronized Boolean passesGate(CMComponent cmcomponent) {
      OMCollection workflowstates = cmcomponent.getWorkflowstates();
      boolean valid = false;
      for (Iterator i = workflowstates.instances(); i.hasNext(); ) {
         valid = valid || getBrowser().contains(i.next());
      }
      return new Boolean(valid);
   }

}