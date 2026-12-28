/*
 * @(#)CMSitemap.java	1.0   01/01/15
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
import ch.ethz.globis.cmserver.util.HelperFunctions;
import ch.ethz.globis.cmserver.util.PropertyNames;
import ch.ethz.globis.cmserver.util.ServerProperties;
import ch.ethz.globis.cmserver.util.XMLTagnames;
import ch.ethz.globis.cmserver.exception.EngineException;
import org.xdatabase.om.OMCollection;

/**
 * Class <code>CMSitemap</code> is the implemenatation of type 'cmsitemap' of the
 * underlying CMServer database. A CMSitemap object is capable of displaying an
 * overview over the structure of a website on a single page with links to all
 * subpages.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/15
 * @since   CMServer1.0
 */

public class CMSitemap extends CMComponent {

//
// OMS/Java Specific Implementation.
//

   /**
    * Sets the status of whether pages should be included in the sitemap. Normally a
    * sitemap lists all directories and their subdirectories. If this value is set to
    * true pages too will be included in the sitemap.
    * @param includepages     true if pages are to be included, false otherwise
    */
   public synchronized void setIncludepages(Boolean includepages) {
      this.setAttributeValue("includepages", includepages, false);
   }

   /**
    * Returns the current status of whether pages are included in this sitemap or not.
    * True is returned if the pages are included, false if they are not included.
    * @return     true if pages are included, false otherwise
    */
   public synchronized Boolean getIncludepages() {
      return (Boolean)this.getAttributeValue("includepages", false);
   }

//
// Generation of XML.
//

   /**
    * Generates an XML representation of the current sitemap. According to whether pages
    * should be included or not the sitemap will be rendered to contain both directories
    * and pages or direcories only. To allow parameterized generation of the XML output
    * document the parameters of the current request are passed to this method.
    * @param parameters    parameters of the current request
    * @return              XML representation of this navigation
    */
   protected Element toXMLElement(CMComponent context, boolean addTemplates, BuildParameters parameters) {
      Element element = super.toXMLElement(context, addTemplates, parameters);
      Element components = new Element(XMLTagnames.ELEMENT_COMPONENTS);
      OMCollection directories = getWorkspace().getCollection(CMDBNames.COLLECTION_CMDIRECTORIES);
      CMDirectory current;
      try {
         String root = ServerProperties.getProperty(PropertyNames.DOCUMENTROOT);
         current = CMDirectory.lookupDirectory(root, directories);
      } catch (EngineException e) {
         // single root structure is assumed
         current = CMDirectory.getSingleRoot(directories);
      }
      components.addContent(renderDirectory(current, "", addTemplates, parameters));
      element.addContent(components);
      return element;
   }

   /**
    * Renders a given directory component a XML element. To allow parameterized generation
    * of the XML output document the current parameters of the request are passed to this
    * method.
    * @param directory        directory to render as XML element.
    * @param currentpath      path to the current directory from the root of the website
    * @param parameters       parameters of the current request
    * @return                 XML representation of the given directory
    */
   protected Element renderDirectory(CMDirectory directory, String currentpath,
         boolean addTemplates, BuildParameters parameters) {
      Element element = directory.toXMLElement(this, addTemplates, parameters);
      // directory.insertXSLTemplate(parameters);
      Element components = new Element(XMLTagnames.ELEMENT_COMPONENTS);
      // first add the pages in the current directory
      if (getIncludepages().booleanValue()) {
         OMCollection pages = directory.getPages();
         for (Iterator i = pages.instances(); i.hasNext(); ) {
            components.addContent(renderPage((CMContainer)i.next(), currentpath,
                  addTemplates, parameters));
         }
      }
      // then add the subdirectories of the current directory
      OMCollection subdirs = directory.getSubdirectories();
      for (Iterator i = subdirs.instances(); i.hasNext(); ) {
         CMDirectory current = (CMDirectory)i.next();
         components.addContent(renderDirectory(current, currentpath+current.getName()+"/",
               addTemplates, parameters));
      }
      element.addContent(components);
      return element;
   }

   /**
    * Renders a single page in a directory. This method is only called if pages are to be
    * included in the sitemap. To produce a short representation of the page an not the
    * entire page the method <code>toXMLSummary</code> is called instead of the method
    * <code>toXMLElement</code> normally used.
    * @param page             page to procduce an XML representation for
    * @param currentpath      current path to this page
    * @param parameters       parameters of the current request
    * @return                 XML representation of the given page
    */
   protected Element renderPage(CMContainer page, String currentpath, boolean addTemplates, BuildParameters parameters) {
      Element element = page.toXMLSummary(this, addTemplates, parameters);
      Element attribute = HelperFunctions.createElement(XMLTagnames.ELEMENT_ATTRIBUTE,
            XMLTagnames.ATTRIBUTE_NAME, XMLTagnames.VALUE_PATH);
      Element string = new Element(XMLTagnames.ELEMENT_STRING);
      string.addContent(HelperFunctions.getPathPrefix()+currentpath+page.getName());
      attribute.addContent(string);
      element.addContent(attribute);
      return element;
   }

}