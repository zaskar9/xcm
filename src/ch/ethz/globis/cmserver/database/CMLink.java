/*
 * @(#)CMLink.java	1.0   01/01/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

import org.jdom.Element;
import ch.ethz.globis.cmserver.util.BuildParameters;
import org.xdatabase.om.workspace.OMSInstance;
import org.sigtec.util.Log;

/**
 * Class <code>CMLink</code> is the implementation of type 'cmlink' of the underlying
 * CMServer database. A CMLink component is an object connecting a given ressource to
 * an CMUrl. This concept allows to store each url only once in the system while still
 * being able to link various objects to the same target.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 */

public class CMLink extends CMComponent {

//
// OMS/Java Specific Implementation.
//

   /**
    * Sets the resource of this link. The resource is the object the link is linking to
    * an url. A resource can be any cmcomponent in the CMServer database, but it is
    * probably most sensible to use text and picture objects.
    * @param resource      resource of this link
    */
   public synchronized void setResource(CMComponent resource) {
      this.setAttributeValue("resource", resource, false);
   }

   /**
    * Returns the resource this link is linking to an url. Any cmcomponent can act as
    * resource for a link.
    * @return     resource of this link
    */
   public synchronized CMComponent getResource() {
      return (CMComponent)this.getAttributeValue("resource", false);
   }

   /**
    * Sets the target for this link. The target of a link is the url the link is pointing
    * to. A target has to be a cmurl object of the CMServer database. This restriction
    * is useful when thinking about thinks as url checkers.
    * @param target     target of this link
    */
   public synchronized void setTarget(CMUrl target) {
      this.setAttributeValue("target", target, false);
   }

   /**
    * Returns the target of this link. The target is a cmurl object containing the url
    * the link is pointing to.
    * @return     target of this link
    */
   public synchronized CMUrl getTarget() {
      return (CMUrl)this.getAttributeValue("target", false);
   }

}