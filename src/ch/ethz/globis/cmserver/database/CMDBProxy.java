/*
 * @(#)CMDBProxy.java	1.0   01/01/02
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

import java.io.File;
import java.util.Iterator;
import java.util.Vector;
import ch.ethz.globis.cmserver.util.BuildParameters;
import ch.ethz.globis.cmserver.util.DMLJunkFilter;
import ch.ethz.globis.cmserver.util.OMSPolymorphism;
import ch.ethz.globis.cmserver.util.PropertyNames;
import ch.ethz.globis.cmserver.util.ServerProperties;
import ch.ethz.globis.cmserver.util.XMLTagnames;
import ch.ethz.globis.cmserver.exception.EngineException;
import org.xdatabase.db.DBConnection;
import org.xdatabase.om.OMInstance;
import org.xdatabase.om.OMObject;
import org.xdatabase.om.OMWorkspace;
import org.xdatabase.om.workspace.OMSAttribute;
import org.xdatabase.om.workspace.OMSConnection;
import org.xdatabase.om.workspace.OMSDBConnection;
import org.xdatabase.om.workspace.OMSDBObjectManager;
import org.xdatabase.om.workspace.OMSInstance;
import org.xdatabase.om.workspace.OMSFactory;
import org.xdatabase.om.workspace.OMSObjectManager;

/**
 * Class <code>CMDBProxy</code> is a singleton controlling all access to the CMServer
 * database in a controlled and well-defined way. This class is an effort to account
 * for OMS/Java's lack of concurrency control.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/02
 * @since   CMServer1.0
 */

public class CMDBProxy {

   private static CMDBProxy dbProxy = null;
   private static OMWorkspace workspace = null;
   private static String pathPrefix;

   /**
    * Private constructor of the class CMDBProxy. This class is implementing the
    * singleton pattern therfore access to the constructor is limited to this class
    * only. The singleton pattern ensures that there is only one instance of this class
    * at any given time.
    */
   private CMDBProxy() {
      try {
         pathPrefix = ServerProperties.getProperty(PropertyNames.APPDIRECTORY) + File.separator;
      } catch (Exception e) {
         pathPrefix = "";
      }
      initDatabase();
   }

   /**
    * Returns a proxy to the CMServer database. As this proxy is a singleton access can
    * be serialized over this proxy and mutual exclusion can be guaranteed. If the
    * singleton has not yet been instanciated this method will create a new instance of
    * the proxy using the private constructor of this class.
    * @return        proxy to the database
    */
   public static CMDBProxy getDBProxy() {
      if (dbProxy == null) {
         dbProxy = new CMDBProxy();
      }
      return dbProxy;
   }

   /**
    * Returns a proxy to the CMServer database. If the variable reload is set to true,
    * the database will be reloaded. If the singleton has not yet been instanciated the
    * method will create a new instance using the private constructor of this class. This
    * method is useful, when the content of the database changes and the server cannot be
    * restarted.
    * @param reload     true if the database should be reloaded, false otherwise
    * @return           proxy to the database
    */
   public static CMDBProxy getDBProxy(boolean reload) {
      if (dbProxy != null && reload) {
         initDatabase();
      } else {
         dbProxy = new CMDBProxy();
      }
      return dbProxy;
   }

   /**
    * Returns the workspace of the current database. Using the workspace all operations
    * can be performed on the database.
    * @return     workspace of the current database
    */
   public OMWorkspace getWorkspace() {
      return this.workspace;
   }

   /**
    * Updates the object referenced by its alias. The values that need to be updated are
    * given as a vector of tuples of attribute names and values. To select the right
    * objects to update within the database, the parameters of the current request are
    * passed to this method.
    * @param alias         alias of the object to update
    * @param updates       attribute name and value tuples
    * @param parameters    parameters of the current request
    */
   public void updateObject(String alias, Vector updates, BuildParameters parameters) {
      OMObject object = getWorkspace().getObject(alias);
      if (object != null) {
         Iterator instances = object.getInstances();
         if (instances.hasNext()) {
            OMInstance instance = OMSPolymorphism.getLeafInstance((OMInstance)instances.next());
            for (int i = 0; i < updates.size(); i++) {
               CMDBUpdate update = (CMDBUpdate)updates.elementAt(i);
               OMSAttribute attribute = CMDBUtils.getAttribute(instance, update.getAttribute());
               Object value;
               if (attribute != null) {
                  value = CMDBUtils.ensureType(attribute, update.getValue());
               } else {
                  value = update.getValue();
               }
               if (instance instanceof CMComponent) {
                  ((CMComponent)instance).setAttributeValue(update.getAttribute(), value, parameters);
               } else {
                  instance.setAttributeValue(update.getAttribute(), value);
               }
            }
         }
      }
   }

   private static void initDatabase() {
      String load;
      try {
         load = ServerProperties.getProperty(PropertyNames.LOAD);
      } catch (EngineException e) {
         load = ServerProperties.LOAD;
      }
      if (load.equals("dump")) {
         workspace = createWorkspace(false);
      } else {
         workspace = createWorkspace(true);
         loadDML(workspace);
      }
      System.gc();
      System.out.println("Database loaded successfully...");
   }

   /**
    * Loads and initializes the database. First the schema of the database is loaded as
    * a ddl file, then the data is imported from a dml file.
    */
   private static void loadDML(OMWorkspace workspace) {
      String ddlFile;
      String dmlFile;
      try {
         ddlFile = pathPrefix + ServerProperties.getProperty(PropertyNames.SCHEMA);
         dmlFile = pathPrefix + ServerProperties.getProperty(PropertyNames.DATA);
      } catch (EngineException e) {
         ddlFile = ServerProperties.SCHEMA;
         dmlFile = ServerProperties.DATA;
      }
      File f = new File(ddlFile);
      System.out.println("Loading Schema from "+f.getAbsolutePath()+"...");
      workspace.loadSchema(ddlFile);
      System.out.println("Cleaning Schema...");
      DMLJunkFilter filter = new DMLJunkFilter(dmlFile);
      filter.clean();
      System.out.println("Loading Data "+dmlFile+"...");
      workspace.importData(dmlFile);
   }

   private static OMWorkspace createWorkspace(boolean create) {
      String dumpFile;
      try {
         dumpFile = pathPrefix + ServerProperties.getProperty(PropertyNames.DUMP);
      } catch (EngineException e) {
         dumpFile = ServerProperties.DUMP;
      }
      OMSDBConnection omsDBConn = new OMSDBConnection("org.xdatabase.db.dbs.DBSConnection");
      omsDBConn.setDBName(dumpFile);
      omsDBConn.setDBMode(DBConnection.OpenExclusive);
      OMSObjectManager objManager = new OMSObjectManager(new OMSDBObjectManager(omsDBConn),
            omsDBConn, null);
      OMSFactory wsFactory = new OMSFactory(objManager);
      return wsFactory.createWorkspace(create);
   }

}