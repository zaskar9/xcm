/*
 * @(#)CMContent.java	1.0   01/01/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

import java.util.Iterator;
import org.jdom.Element;
import ch.ethz.globis.cmserver.util.BuildParameters;
import ch.ethz.globis.cmserver.util.XMLTagnames;
import org.xdatabase.om.workspace.OMSInstance;

/**
 * Class <code>CMContent</code> is the implementation of type 'cmcontent' of the
 * underlying CMServer database. CMContent objects are used as a commmon superclass
 * of all content objects modelling the language-dependent parts of objects of type
 * CMObject.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 */

public class CMContent extends OMSInstance {

//
// OMS/Java Specific Implementation.
//

   /**
    * Sets the MIME type for this content object. MIME types are used during when
    * building the XML document to select the best content for a given platform.
    * @param mimetype      MIME type of this content object
    */
   public synchronized void setMimetype(String mimetype) {
      this.setAttributeValue("mimetype", mimetype, false);
   }

   /**
    * Returns the MIME type of this object. A MIME type is a string consisting of the
    * application domain and the format of the content, for instance image/gif.
    * @return     MIME type of this content component
    */
   public synchronized String getMimetype() {
      return (String)this.getAttributeValue("mimetype", false);
   }

//
// Generation of XML.
//

   /**
    * This method is called by the cmcomponent object to append the content object to
    * its representation as XML element. This approach has the advantage, that the
    * content objects themselves can decide how to be rendered as XML. To allow
    * parameterized building of the XML document a set of parameters of the current
    * request is passed to this method. As there are no CMContent objects in the system
    * the method implementation is left blank at this level.
    * @param element       XML representation of the cmcomponent to add content to
    * @param parameters    parameters of the current request
    */
   public void appendXMLElements(Element element, BuildParameters parameters) {
   }

}