/*
 * @(#)SiteExporter.java	1.0   04/26/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.export;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Iterator;
import javax.swing.event.EventListenerList;
import org.xdatabase.om.OMAssociation;
import org.xdatabase.om.OMCollection;
import ch.ethz.globis.cmserver.database.CMComponent;
import ch.ethz.globis.cmserver.database.CMContainer;
import ch.ethz.globis.cmserver.database.CMDBNames;
import ch.ethz.globis.cmserver.database.CMPageContext;
import ch.ethz.globis.cmserver.database.CMDBProxy;
import ch.ethz.globis.cmserver.database.CMDBUtils;
import ch.ethz.globis.cmserver.database.CMDirectory;
import ch.ethz.globis.cmserver.engine.PageBuilder;
import ch.ethz.globis.cmserver.event.UpdateEvent;
import ch.ethz.globis.cmserver.event.UpdateListener;
import ch.ethz.globis.cmserver.exception.EngineException;
import ch.ethz.globis.cmserver.util.HelperFunctions;
import ch.ethz.globis.cmserver.util.LanguageRegion;
import ch.ethz.globis.cmserver.util.PropertyNames;
import ch.ethz.globis.cmserver.util.ServerProperties;

/**
 * Class <code>SiteExporter</code> provides functionality to export a cmserver database
 * into the file system.
 *
 * @author  Michael Grossniklaus <grossniklaus@inf.ethz.ch>
 * @version 1.0, 04/26/01
 * @since   CMServer1.1
 */

public class SiteExporter {

   private File               rootDir;
   private CMDBProxy          dbProxy;
   private int                outMime;
   private LanguageRegion     desiredLanguage, defaultLanguage;
   private EventListenerList  listeners = new EventListenerList();

   public SiteExporter(CMDBProxy dbProxy, File rootDir) {
      this.dbProxy = dbProxy;
      this.rootDir = rootDir;
   }

   public void setDBProxy(CMDBProxy dbProxy) {
      this.dbProxy = dbProxy;
   }

   public CMDBProxy getDBProxy() {
      return this.dbProxy;
   }

   public void setRootDir(File rootDir) {
      this.rootDir = rootDir;
   }

   public File getRootDir() {
      return this.rootDir;
   }

   public void setOutMime(int outMime) {
      this.outMime = outMime;
   }

   public int getOutMime() {
      return this.outMime;
   }

   public void setDesiredLanguage(LanguageRegion desiredLanguage) {
      this.desiredLanguage = desiredLanguage;
   }

   public LanguageRegion getDesiredLanguage() {
      return this.desiredLanguage;
   }

   public void setDefaultLanguage(LanguageRegion defaultLanguage) {
      this.defaultLanguage = defaultLanguage;
   }

   public LanguageRegion getDefaultLanguage() {
      return this.defaultLanguage;
   }

   public void export()
   throws EngineException {
      String rootName = ServerProperties.getProperty(PropertyNames.DOCUMENTROOT);
      OMCollection cmdirectories = CMDBProxy.getDBProxy().getWorkspace().getCollection(CMDBNames.COLLECTION_CMDIRECTORIES);
      CMDirectory root = CMDirectory.lookupDirectory(rootName, cmdirectories);
      PageBuilder builder = new PageBuilder(outMime, false, defaultLanguage, desiredLanguage);
      HelperFunctions.setDynamic(false);
      try {
         exportDirectory(builder, rootDir, root, null);
      } catch (IOException e) {
         throw new EngineException("IO Exception in Export", e);
      }
   }

//
// Support and Helper Methods
//

   private void exportDirectory(PageBuilder builder, File currentDirFile, CMDirectory currentDir, CMDirectory parentDir)
   throws EngineException, IOException {
      OMAssociation containsDocuments = CMDBProxy.getDBProxy().getWorkspace().getAssociation(CMDBNames.ASSOCIATION_CONTAINSDOCUMENTS);
      OMCollection pages = containsDocuments.dr(currentDir).range();
      for (Iterator iterator = pages.instances(); iterator.hasNext(); ) {
         CMContainer page = (CMContainer)iterator.next();
         File pageFile = new File(currentDirFile, page.getName());
         pageFile.createNewFile();
         FileOutputStream outStream = new FileOutputStream(pageFile);
         PrintWriter outWriter = new PrintWriter(outStream);
         CMPageContext pageCtx = new CMPageContext(page, currentDir, parentDir);
         builder.render(outWriter, pageCtx);
         outStream.flush();
         outStream.close();
      }
      OMAssociation hasSubdirectories = CMDBProxy.getDBProxy().getWorkspace().getAssociation(CMDBNames.ASSOCIATION_HASSUBDIRECTORIES);
      OMCollection directories = hasSubdirectories.dr(currentDir).range();
      for (Iterator iterator = directories.instances(); iterator.hasNext(); ) {
         CMDirectory subDir= (CMDirectory)iterator.next();
         File subDirFile = new File(currentDirFile, subDir.getName());
         subDirFile.mkdirs();
         exportDirectory(builder, subDirFile, subDir, currentDir);
      }
   }

//
// Update Listener Management
//

   public void addUpdateListener(UpdateListener l) {
      listeners.add(UpdateListener.class, l);
   }

   public void removeUpdateListener(UpdateListener l) {
      listeners.remove(UpdateListener.class, l);
   }

   protected void fireValueUpdated(UpdateEvent event) {
      Object[] listenerList = listeners.getListenerList();
      for (int i = listenerList.length - 2; i >= 0; i -= 2) {
         if (listenerList[i] == UpdateListener.class) {
            if (event == null) {
               event = new UpdateEvent(this, null);
            }
            ((UpdateListener)listenerList[i+1]).valueUpdated(event);
         }
      }
   }

}