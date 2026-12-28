/*
 * @(#)CMDBUtils.java	1.0   01/01/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

import java.lang.Class;
import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.Vector;
import ch.ethz.globis.cmserver.util.BuildParameters;
import ch.ethz.globis.cmserver.util.HelperFunctions;
import ch.ethz.globis.cmserver.util.LanguageRegion;
import ch.ethz.globis.cmserver.util.OMSPolymorphism;
import ch.ethz.globis.cmserver.util.PropertyNames;
import ch.ethz.globis.cmserver.util.ServerProperties;
import ch.ethz.globis.cmserver.exception.EngineException;
import org.xdatabase.om.OMAssociation;
import org.xdatabase.om.OMCollection;
import org.xdatabase.om.OMInstance;
import org.xdatabase.om.OMIterator;
import org.xdatabase.om.OMObject;
import org.xdatabase.om.OMType;
import org.xdatabase.om.OMWorkspace;
import org.xdatabase.om.workspace.OMSAssociation;
import org.xdatabase.om.workspace.OMSAttribute;
import org.xdatabase.om.workspace.OMSInstance;
import org.xdatabase.om.workspace.OMSWorkspace;
import org.sigtec.util.MIME;
import org.sigtec.util.Log;

/**
 * Class <code>CMDBUtils</code> contains useful functions to access the CMServer
 * database. It is used to navigate on associations common to multiple object types in
 * a unified way. It provides methods for handling of templates, languages and content
 * objects.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 */

public class CMDBUtils {

   /**
    * This method is used to convert a value given as a string to the type expected by
    * the OMS/Java system. To do so the Java Reflection API is used. This method is
    * applied to all values when the browser sends an update request to the server. This
    * rather unelegant procedure has to be used since all type information is lost on the
    * client side.
    * @param attribute     attribute containing information about the expected type
    * @param value         value as string
    * @return              value as object of the type expected by the attribute
    */
   public static Object ensureType(OMSAttribute attribute, String value) {
      Object result = null;
      try {
         Class jClass = Class.forName(CMDBProxy.getDBProxy().getWorkspace().getJavaClass(
               attribute.getType()));
         if (jClass.getName().equals("java.lang.String")) {
            result = value;
         } else {
               Class[] classes = new Class[] { Class.forName("java.lang.String") };
               Constructor jConstructor = jClass.getConstructor(classes);
               result = jConstructor.newInstance(new Object[] { value });
         }
      } catch (Exception e) {
         Log.printInformation("Value "+value+" is not valid for "+attribute.getName());
      }
      return result;
   }

   /**
    * Retrieves an attribute referenced by name in the given instance. This is a pure
    * utility method that is used in many places.
    * @param instance      instance to retrieve attribute in
    * @param name          attribute name
    * @return              attribute matching the name
    */
   public static OMSAttribute getAttribute(OMInstance instance, String name) {
      OMType type = instance.getInstanceType();
      for (Iterator iterator = type.getAttributes(); iterator.hasNext(); ) {
         OMSAttribute attribute = (OMSAttribute)iterator.next();
         if (attribute.getName().equals(name)) {
            return attribute;
         }
      }
      return null;
   }

   /**
    * Returns the best language match for a given collection of languages, a desired
    * language and a default language. Languages are specified as a LanguageRegion which
    * is a tuple of a language and a country or region. When matching an available
    * language against a desired one, the method fisrt tries to find an exact match and if
    * not successful tries to find a language, that at least matches the language part of
    * the LanguageRegion. When this fails to, it tries to return the object in the servers
    * default language which normally should always be possible.
    * @param languages           available languages
    * @param desiredLanguage     desired language as LanguageRegion
    * @param defaultLangugae     default language as LanguageRegion
    * @return                    best matching language, null if nothing is found
    */
   public static CMLanguage getBestLanguage(OMCollection languages, LanguageRegion desiredLanguage,
         LanguageRegion defaultLanguage) {
      CMLanguage weakLanguage = null;
      CMLanguage backup = null;
      CMLanguage weakBackup = null;
      for (Iterator iterator = languages.instances(); iterator.hasNext(); ) {
         Object object = iterator.next();
         if (object instanceof CMLanguage && object != null) {
            CMLanguage language = (CMLanguage)object;
            if (language.getLanguageRegion().match(desiredLanguage, true)) {
               return language;
            } else if (language.getLanguageRegion().match(desiredLanguage, false)) {
               weakLanguage = language;
            } else if (language.getLanguageRegion().match(defaultLanguage, true)) {
               backup = language;
            } else if (language.getLanguageRegion().match(defaultLanguage, false)) {
               weakBackup = language;
            }
         }
      }
      return (weakLanguage != null) ? weakLanguage : ((backup != null) ? backup : weakBackup);
   }

   /**
    * Searches and looks up a given path with a parameterized separator character. If a
    * corresponding page is found a so call page-context is returned. A page context
    * contains the page object, the directory the page is located in and the parent
    * directory of this page. As a page can be located in more than one directory this
    * context information is needed. When no matching page is found the method returns
    * null.
    * @param path          path to the page to lookup
    * @param separator     path separator to use
    * @return              context of the page if it exists, null if nothing is found
    */
   public static CMPageContext lookupPage(OMWorkspace ws, String path, char separator) {
      OMCollection cmdirectories = ws.getCollection(CMDBNames.COLLECTION_CMDIRECTORIES);
      Vector tokens = HelperFunctions.splitString(path, separator);
      CMDirectory[] dirs = new CMDirectory[tokens.size()+1];
      String document = "";
      int i = 0;
      try {
         String root = ServerProperties.getProperty(PropertyNames.DOCUMENTROOT);
         document = ServerProperties.getProperty(PropertyNames.DEFAULTDOCUMENT);
         dirs[i] = CMDirectory.lookupDirectory(root, cmdirectories);
      } catch (EngineException e) {
         dirs[i] = CMDirectory.getSingleRoot(cmdirectories);
      }
      while (i < tokens.size() && dirs[i] != null) {
         OMCollection subdirectories = dirs[i].getSubdirectories();
         dirs[i+1] = CMDirectory.lookupDirectory(tokens.elementAt(i).toString(), subdirectories);
         i++;
      }
      if (dirs[i] != null) {
         CMDirectory parent = (i > 0) ? dirs[i-1] : dirs[0];
         if (document.equals("")) {
            return new CMPageContext((CMContainer)dirs[i].getPages().getFirstInstance(), dirs[i], parent);
         } else {
            return new CMPageContext(dirs[i].getPage(document), dirs[i], parent);
         }
      } else if (i > 0) {
         CMDirectory parent = (i > 1) ? dirs[i-2] : dirs[0];
         return new CMPageContext(dirs[i-1].getPage(tokens.elementAt(i-1).toString()),
               dirs[i-1], parent);
      } else {
         return null;
      }
   }

   /**
    * Utility method to convert an OMS/Java collection into a vector. This method is
    * used in various algorithms where it is necessary to manipulate the contents of
    * a collection as vector.
    * @param collection    OMS/Java collection to transform into a vector
    * @return              resulting vector containing the elements of the collection
    */
   public static Vector vectorizeCollection(OMCollection collection) {
      Vector v = new Vector();
      for (OMIterator i = collection.instances(); i.hasNext(); ) {
         v.addElement(i.nextInstance());
      }
      return v;
   }

   /**
    * Returns the name of the type representing a template of a given MIME type in the
    * CMServer database. The integer value given to this method should correspond to a
    * value used in the class sigtec.util.MIME.
    * @param mimetype      denoting a MIME type in accordance to sigtec.util.MIME
    * @return              name of the according type of templates in the database
    */
   public static String getTypeString(int mimetype) {
      switch (mimetype) {
         case MIME.HTML: return CMDBNames.TYPE_HTMLTEMPLATE;
         case MIME.WML: return CMDBNames.TYPE_WMLTEMPLATE;
      }
      return CMDBNames.TYPE_HTMLTEMPLATE;
   }

   public static int getMimeType(String template) {
      if (template.equals(CMDBNames.TYPE_HTMLTEMPLATE)) {
         return MIME.HTML;
      } else if (template.equals(CMDBNames.TYPE_WMLTEMPLATE)) {
         return MIME.WML;
      } else {
         return MIME.HTML;
      }
   }

}