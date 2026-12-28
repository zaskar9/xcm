/*
 * @(#)CMText.java	1.0   01/01/01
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
import ch.ethz.globis.cmserver.util.XMLTagnames;

/**
 * Class <code>CMText</code> is the implementation of type 'cmtext' of the underlying
 * CMServer database. An object of type CMText is used to model a text object on a
 * web page.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 */

public class CMText extends CMComponent {

//
// Overwritten Methods inherited from CMComponent.
//

   /**
    * Sets the attribute given by its name to the value given as object. To select the
    * right object to update a set of parameters of the current request is passed to
    * this method. This method also take care to update the content object associated
    * with this text content object using the appropriate association of the database.
    * @param attribute     name of the attribute to update
    * @param value         new value for the given attribute
    * @param parameters    parameters of the current request
    */
   public synchronized void setAttributeValue(String attribute, Object value, BuildParameters parameters) {
      if (attribute.equals(XMLTagnames.VALUE_CONTENT)) {
         CMContent cmcontent = getContent(CMDBNames.ASSOCIATION_HASTEXTCONTENT,parameters);
         if (cmcontent != null) {
            cmcontent.setAttributeValue(attribute, value);
         }
      } else {
         super.setAttributeValue(attribute, value, parameters);
      }
   }

//
// Generation of XML.
//

   /**
    * Add the content objects associated with this text content component to the given
    * XML element. To allow parameterized building of the XML output document the
    * parameters of the current request have also to be passed to this method.
    * @param element       XML element to add content objects to
    * @param parameters    parameters of the current request
    */
   protected void addContents(Element element, boolean addTemplates, BuildParameters parameters) {
      // first add the usual contents
      super.addContents(element, addTemplates, parameters);
      // get the cmcontent representing the text
      CMContent cmcontent = getContent(CMDBNames.ASSOCIATION_HASTEXTCONTENT,parameters);
      if (cmcontent != null) {
         cmcontent.appendXMLElements(element,parameters);
      }
   }

}