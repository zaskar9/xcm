/*
 * @(#)ServerProperties.java	1.0   01/01/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.util;

import java.io.FileInputStream;
import java.io.File;
import java.util.Properties;
import ch.ethz.globis.cmserver.exception.EngineException;
import ch.ethz.globis.cmserver.util.PropertyNames;

/**
 * Class <code>ServerProperties</code> is used to store all user configurable variables
 * in a central an easy to access way. The class provides a static method accessible
 * from all other classes.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 */
public class ServerProperties {

   public static final String PROPERIES_FILE = "conf/server.properties";
   public static final String WORKSPACE = "CMServer";
   public static final String LOAD = "dml";
   public static final String DUMP = "cmserver.dump";
   public static final String SCHEMA = "cmserver.ddl";
   public static final String DATA = "cmserver.dml";
   public static final String CHECKPOINT = "25";
   public static final String SERVERPROTOCOL = "http";
   public static final String SERVERNAME = "localhost";
   public static final String SERVLETNAME = "webengine";
   public static final String SERVLETPATH = "/cmserver/servlet/";
   public static final String PICTUREPATH = "pictures/";
   public static final String STYLESHEETPATH = "stylesheet/";
   public static final String RELOAD = "reload";
   public static final String MODIFY = "modify";
   public static final String UPDATE = "update";
   public static final String PAGE = "page";
   public static final String XML = "xml";
   public static final String XSL = "xsl";
   public static final String DOCUMENTROOT = "root";
   public static final String DEFAULTDOCUMENT = "index.html";
   public static final String DEFAULTLANGUAGE = "en";

   public static final String STYLESHEET_PREFIX = "cmserver.stylesheet.";
   public static final String STYLESHEET_UPDATE = ".update";
   public static final String STYLESHEET_GENERIC = ".generic";
   public static final String STYLESHEET_ENCODING = ".encoding";
   public static final String STYLESHEET_DOCTYPE_PUBLIC = ".doctype-public";
   public static final String STYLESHEET_DOCTYPE_SYSTEM = ".doctype-system";


   private static Properties properties;
   private static String configuration = "";
   private static boolean reload = false;

   /**
    * Sets the path of the config file from where to retrieve the configuration of this
    * server instance. When setting the config file the relaod flag is set to true to
    * indicate a necessary reload.
    * @param configfile    path to the config file.
    */
   public static void setConfigFile(String configfile) {
      configuration = configfile;
      reload = true;
   }

   /**
    * Returns a property referenced by the given name. If the properties file is not yet
    * loaded it will be loaded before accessing the property. If the reload flag
    * indicates that the properties file needs to be reloaded it is reloaded as well.
    * @param name    name of the property to retrieve
    */
   public static String getProperty(String name) throws EngineException {
      if (properties == null) {
         properties = new Properties();
         reload = true;
      }
      if (reload && configuration.length() > 0) {
         try {
            File f = new File(configuration);
            FileInputStream stream = new FileInputStream(f);
            System.out.println("Loading "+configuration);
            properties.load(stream);
            System.out.println("Properties loaded.");
            properties.setProperty(PropertyNames.APPDIRECTORY, f.getParentFile().getParent());
            reload = false;
         } catch (Exception e) {
            throw new EngineException(e.getMessage());
         }
      }
      String result = properties.getProperty(name);
      if (result == null) {
         throw new EngineException("Property "+name+" not found");
      }
      return result;
   }

}