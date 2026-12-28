/*
 * @(#)HelperFunctions.java	1.0   01/01/04
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.util;

import java.net.URL;
import java.util.Vector;
import org.jdom.Attribute;
import org.jdom.Element;
import org.sigtec.util.MIME;
import ch.ethz.globis.cmserver.exception.EngineException;

/**
 * Class <code>HelperFuncs</code> contains useful functions needed by the cmserver
 * package to manipulate and process objects.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/04
 * @since   CMServer1.0
 */

public class HelperFunctions {

   private static boolean dynamic = true;

   /**
    * Splits a given string an places the individual tokens in a vector. The separator
    * char, which should be used to split the string can be passed to the method as well.
    * @param s             string to split
    * @param separator     char delimiting the tokens in the string
    * @return              vector of tokens
    */
   public static Vector splitString(String s, char separator) {
      Vector result = new Vector();
      int start = 0;
      int stop = s.length();
      do {
         stop = s.indexOf(separator, start);
         stop = (stop < 0) ? s.length() : stop;
         if (start < stop) {
            result.addElement(s.substring(start, stop));
         }
         start = stop + 1;
      } while (stop != s.length());
      return result;
   }

   /**
    * Creates an XML element with the given name and an attribute with the given value.
    * This is a pure utility method to facilitate this often used step.
    * @param name          name of the new element
    * @param attribute     name of the first attribute of the element
    * @param value         value of the first attribute of the element
    * @return              XML element
    */
   public static Element createElement(String name, String attribute, String value) {
      Element element = new Element(name);
      element.setAttribute(new Attribute(attribute,value));
      return element;
   }

   /**
    * Returns the so-called path prefix. This is the servlet name combined with the page
    * page parameter. This prefix has to be prependend to any internal reference or path
    * in order for the CMServer system to find the appropriate ressource.
    * @return     path prefix string
    */
   public static String getPathPrefix() {
      if (dynamic) {
         try {
            String prefix = ServerProperties.getProperty(PropertyNames.SERVLETNAME) + "?";
            return prefix + ServerProperties.getProperty(PropertyNames.PAGE) + "=";
         } catch (EngineException e) {
            String prefix = ServerProperties.SERVLETNAME + "?";
            return prefix + ServerProperties.PAGE + "=";
         }
      } else {
         return getPath("/");
      }
   }

   /**
    * Returns the complete path for a given subpath and a given file. This means that the
    * name of the server is prepeded to the given path in order to construct a complete
    * url.
    * @param path       subpath string
    * @param file       file name
    * @return           complete url as string
    */
   public static String getPath(String path, String file) {
      return getPath(path, file, 80);
   }

   public static String getPath(String path, String file, int port) {
      try {
         String protocol = ServerProperties.getProperty(PropertyNames.SERVERPROTOCOL);
         String servername = ServerProperties.getProperty(PropertyNames.SERVERNAME);
         URL url = new URL(protocol, servername, port, path+file);
         return url.toString();
      } catch (Exception e) {
         return file;
      }
   }

   /**
    * Returns the complete path for a given subpath. This method is analogous to the
    * method <code>getPath(String path, String file)</code> but uses the empty string
    * as file name.
    * @param path    subpath string
    * @return        complete url as string
    */
   public static String getPath(String path) {
      return getPath(path, "");
   }

   /**
    * Returns a string denoting a MIME type for the XSL stylesheets for a given MIME type
    * constant given as integer value. This value should be in accordance with the values
    * specified in sigtec.util.MIME.
    * @param mimetype      MIME type constant
    * @return              string representing mime MIME
    */
   public static String getMarkupType(int mimetype) {
      switch (mimetype) {
         case MIME.HTML: return "html";
         case MIME.WML: return "wml";
      }
      return "html";
   }

   public static void setDynamic(boolean d) {
      dynamic = d;
   }

   public static boolean getDynamic() {
      return dynamic;
   }

}