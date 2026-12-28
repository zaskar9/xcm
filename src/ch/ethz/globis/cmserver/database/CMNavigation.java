/*
 * @(#)CMContainer.java	1.0   01/01/05
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

import java.util.Iterator;
import org.jdom.Attribute;
import org.jdom.Element;
import org.xdatabase.om.OMCollection;
import ch.ethz.globis.cmserver.util.BuildParameters;
import ch.ethz.globis.cmserver.util.PropertyNames;
import ch.ethz.globis.cmserver.util.ServerProperties;
import ch.ethz.globis.cmserver.util.XMLTagnames;
import ch.ethz.globis.cmserver.exception.EngineException;

/**
 * Class <code>CMNavigation</code> is the implementation of type 'cmnavigation' of the
 * underlying CMServer database. A CMNavigation object can be placed on a page to
 * display an overview over the directories or areas of the site.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/05
 * @since   CMServer1.0
 */

public class CMNavigation extends CMComponent {

//
// OMS/Java Specific Implementation.
//

   /**
    * Sets the context sensitivity for this navigation object. If this value equals true
    * the representation of the navigation will be dependant on the page currently
    * displayed. If it's false the navigation will always include the top directories
    * only.
    * @param content    set true the navigation will behave context sensitively
    */
   public synchronized void setContext(Boolean context) {
      this.setAttributeValue("context", context, false);
   }

   /**
    * Queries the current statuts of this navigation's context sensitivity. True if the
    * navigation changes according the displayed pages, false otherwise.
    * @return     status of this navigation's context sensitivity
    */
   public synchronized Boolean getContext() {
      return (Boolean)this.getAttributeValue("context", false);
   }

//
// Generation of XML.
//

   /**
    * Generates an XML representation of the current navigation. According to the status
    * of this components context sensitivity the navigation will include only the top
    * level directories or the directories as the level of the current page. To allow
    * parameterized generation of the XML output document the parameters of the current
    * request are passed to this method.
    * @param parameters    parameters of the current request
    * @return              XML representation of this navigation
    */
   public Element toXMLElement(CMComponent context, boolean addTemplates,
         BuildParameters parameters) {
      CMDirectory parent;
      CMDirectory current;
      Element element = super.toXMLElement(context, addTemplates, parameters);
      Element components = new Element(XMLTagnames.ELEMENT_COMPONENTS);
      // check for context sensitivity
      if (getContext().booleanValue() && parameters.getPageContext() != null) {
         parent = parameters.getPageContext().getParent();
         current = parameters.getPageContext().getCurrent();
      } else {
         OMCollection dirs = getWorkspace().getCollection(CMDBNames.COLLECTION_CMDIRECTORIES);
         try {
            String root = ServerProperties.getProperty(PropertyNames.DOCUMENTROOT);
            parent = CMDirectory.lookupDirectory(root, dirs);
         } catch (EngineException e) {
            // single root structure is assumed
            parent = CMDirectory.getSingleRoot(dirs);
         }
         current = parent;
      }
      // include the parent directory of the current page if possible
      if (parent != null) {
         components.addContent(parent.toXMLElement(context, addTemplates, parameters));
      }
      // include all subdirectory of the current directory
      if (current != null) {
         OMCollection directories = current.getSubdirectories();
         for (Iterator i = directories.instances(); i.hasNext(); ) {
            CMDirectory dir = (CMDirectory)i.next();
            components.addContent(dir.toXMLElement(context, addTemplates, parameters));
         }
      }
      element.addContent(components);
      return element;
   }

}