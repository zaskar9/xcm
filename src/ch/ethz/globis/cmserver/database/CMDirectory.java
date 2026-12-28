/*
 * @(#)CMDirectory.java	1.0   01/01/02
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
import ch.ethz.globis.cmserver.util.BuildParameters;
import ch.ethz.globis.cmserver.util.HelperFunctions;
import ch.ethz.globis.cmserver.util.OMSPolymorphism;
import ch.ethz.globis.cmserver.util.PropertyNames;
import ch.ethz.globis.cmserver.util.ServerProperties;
import ch.ethz.globis.cmserver.util.XMLTagnames;
import ch.ethz.globis.cmserver.exception.EngineException;
import org.xdatabase.om.OMAssociation;
import org.xdatabase.om.OMCollection;
import org.xdatabase.om.OMInstance;
import org.xdatabase.om.OMIterator;
import org.xdatabase.om.OMObject;
import org.xdatabase.om.OMWorkspace;
import org.xdatabase.om.workspace.OMSInstance;

/**
 * Class <code>CMDirectory</code> is the implementation of type 'cmdirectory' of the
 * underlying CMServer database. CMDirectory objects represent the virtual directory
 * structure of the web server. When retrieving a page the main servlet will navigate
 * through this structure.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/02
 * @since   CMServer1.0
 */

public class CMDirectory extends CMComponent {

//
// OMS/Java Specific Implementation.
//

   /**
    * Marks this directory as the root directory of the website. This is an important
    * fact to know, when trying to resolve a given path.
    * @param root    true if the directory should be the root directory, false otherwise
    */
   public synchronized void setRoot(Boolean root) {
      this.setAttributeValue("root", root, false);
   }

   /**
    * Returns true if the directory is the root directory of the website, false otherwise.
    * @return     true if this is the root of the website, false otherwise
    */
   public synchronized Boolean getRoot() {
      return (Boolean)this.getAttributeValue("root", false);
   }

//
// Support and Helper Methods.
//

   /**
    * Searches and returns a page given by its name within this directory. If no matching
    * page can be found, the method returns null. Note, this method does not search the
    * subdirectories of the current directory.
    * @param name    name of the directory to find
    * @return        directory object if search successful, null otherwise
    */
   public CMContainer getPage(String name) {
      OMCollection pages = getPages();
      for (Iterator i = pages.instances(); i.hasNext(); ) {
         CMContainer page = (CMContainer)i.next();
         if (page.getName().equals(name)) {
            return page;
         }
      }
      return null;
   }

   /**
    * Returns a collection of all pages in this directory. To produce this result, the
    * association linking directories to pages in the database is used.
    * @return     collection of all pages in the current directory
    */
   public OMCollection getPages() {
      OMAssociation documents =
            getWorkspace().getAssociation(CMDBNames.ASSOCIATION_CONTAINSDOCUMENTS);
      return documents.dr(this).range();
   }

   /**
    * Returns a collection of all subdirectories of the current directory. To compute
    * this collection the association linking directories to subdirectories in the
    * database is used.
    * @return     collection of all subdirectories of this directory
    */
   public OMCollection getSubdirectories() {
      OMAssociation hasSubdirectories =
            getWorkspace().getAssociation(CMDBNames.ASSOCIATION_HASSUBDIRECTORIES);
      return hasSubdirectories.dr(this).range();
   }

   /**
    * Returns a string representing the absolute path to this directory from the root
    * directory. As path separator the "/" character is used as it is custom on web
    * servers. At the end the so-called path prefix is added, which contains the servlet
    * name plus the page parameter. With this extension the path can be used as a relative
    * reference on the web server.
    * @return     path to this directory including servlet name and page parameter
    */
   public String getPath() {
      String root;
      String path = new String();
      try {
         root = ServerProperties.getProperty(PropertyNames.DOCUMENTROOT);
      } catch (EngineException e) {
         // single root structure is assumed
         root = ServerProperties.DOCUMENTROOT;
      }
      OMAssociation hasSubdirectories =
            getWorkspace().getAssociation(CMDBNames.ASSOCIATION_HASSUBDIRECTORIES);
      CMDirectory current = this;
      while (current != null && !current.getName().equals(root) && !current.getRoot().booleanValue()) {
         path = current.getName() + "/" + path;
         current = (CMDirectory)hasSubdirectories.rr(current).domain().getFirstInstance();
      }
      return HelperFunctions.getPathPrefix()+path;
   }

//
// Static methods
//

   /**
    * Looks up and returns the directory with the specified name, if it can be found
    * in the given collection of directories.
    * @param name             name of the directory
    * @param directories      collection of directories to search in
    * @return                 matching directory, null if nothing is found
    */
   public static CMDirectory lookupDirectory(String name, OMCollection directories) {
      for (OMIterator i = directories.instances(); i.hasNext(); ) {
         CMDirectory directory = (CMDirectory)i.nextInstance();
         if (directory != null) {
            if (name.equals(directory.getName())) {
               return directory;
            }
         }
      }
      return null;
   }

   public static CMDirectory getSingleRoot(OMCollection directories) {
      for (OMIterator i = directories.instances(); i.hasNext(); ) {
         CMDirectory directory = (CMDirectory)i.nextInstance();
         if (directory != null && directory.getRoot().booleanValue()) {
            return directory;
         }
      }
      return null;
   }

//
// Generation of XML.
//

   /**
    * Returns the XML representation of this directory as an element. To allow
    * parameterized building of the XML document, the parameters of the current request
    * are passed to this method. This method overrides the method of the super class to
    * add some specific children to the element.
    * @param parameters    parameters of the current request
    * @return              XML representation of this directory
    */
   protected Element toXMLElement(CMComponent context, boolean addTemplates,
         BuildParameters parameters) {
      Element element = super.toXMLElement(context, addTemplates, parameters);
      Element attribute = HelperFunctions.createElement(XMLTagnames.ELEMENT_ATTRIBUTE,
            XMLTagnames.ATTRIBUTE_NAME,XMLTagnames.VALUE_PATH);
      Element path = new Element(XMLTagnames.ELEMENT_STRING);
      path.addContent(getPath());
      attribute.addContent(path);
      element.addContent(attribute);
      return element;
   }

}