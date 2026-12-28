/*
 * @(#)XMLExportable.java	1.0   01/01/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.util;

import org.jdom.Element;
import ch.ethz.globis.cmserver.database.CMComponent;
import ch.ethz.globis.cmserver.database.CMTemplate;

/**
 * Interface <code>XMLExportable</code> defines the methods that database objects have
 * to implement to be exportable as an XML element.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 */

public interface XMLExportable {

   /**
    * Returns the element implementing this interface as an XML element representing all
    * data and type information.
    * @param parameters    parameters of the current request
    * @return              XML elemnent representing this object
    */
   public Element getXMLElement(BuildParameters parameters);

   public CMTemplate getXSLTemplate(CMComponent context, BuildParameters parameters);

   public Element publish(BuildParameters parameters);

}