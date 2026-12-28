/*
 * @(#)CMWorkflowState.java	1.0   01/01/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

/**
 * Class <code>CMWorkflowState</code> is the implementation of type 'cmworkflowstate'
 * of the underlying database. CMWorkflowState objects are used to model business
 * workflow each object can pass.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 */

import org.xdatabase.om.workspace.OMSInstance;

public class CMWorkflowstate extends OMSInstance {

//
// OMS/Java Specific Implemtation.
//

   /**
    * Sets the name of the workflow state. This is a string containing the name and is
    * used to distinguish workflow state objects. The name should be one word only.
    * @param name    name of this workflow state
    */
   public synchronized void setName(String name) {
      this.setAttributeValue("name", name, false);
   }

   /**
    * Returns the name of this workflow state. The name of a workflow state is usually
    * one word that can be used to identify the workflow state.
    * @return     name of this workflow state
    */
   public synchronized String getName() {
      return (String)this.getAttributeValue("name", false);
   }

   /**
    * Sets the description of this workflow state. The description is a string describing
    * the purpose of a given workflow state. It is never used in the CMServer application,
    * but has proven to be useful to distinguish objects in the underlying database or in
    * future user interfaces.
    * @param description      a description for this workflow state
    */
   public synchronized void setDescription(String description) {
      this.setAttributeValue("description", description, false);
   }

   /**
    * Returns the description of this workflow state. This string can contain useful
    * information about a cworkflow state. For use in future graphical user interfaces
    * or the distinguish objects from one another.
    * @return     a description of this workflow state
    */
   public synchronized String getDescription() {
      return (String)this.getAttributeValue("description", false);
   }

}