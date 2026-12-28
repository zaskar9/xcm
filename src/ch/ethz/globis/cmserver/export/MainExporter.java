/*
 * @(#)MainExporter.java	1.0   04/26/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.export;

import java.io.File;
import ch.ethz.globis.cmserver.database.CMDBProxy;
import ch.ethz.globis.cmserver.exception.EngineException;
import ch.ethz.globis.cmserver.util.LanguageRegion;
import ch.ethz.globis.cmserver.util.PropertyNames;
import ch.ethz.globis.cmserver.util.ServerProperties;
import org.sigtec.util.MIME;

/**
 *
 * @author  Michael Grossniklaus <grossniklaus@inf.ethz.ch>
 * @version 1.0, 04/26/01
 * @since   CMServer1.1
 */

public class MainExporter {

   private LanguageRegion  defaultLanguage, desiredLanguage;
   private int             outMime;

   private static SiteExporter exporter;

   public MainExporter() {
      // temp
      String path = "c:/develop/server/"+ServerProperties.PROPERIES_FILE;

      ServerProperties.setConfigFile(path);
      this.defaultLanguage = null;
      try {
         this.defaultLanguage = new LanguageRegion(ServerProperties.getProperty(PropertyNames.DEFAULTLANGUAGE));
      } catch (EngineException e) {
         this.defaultLanguage = new LanguageRegion(ServerProperties.DEFAULTLANGUAGE);
      }

      this.desiredLanguage = new LanguageRegion("en","gb");
      this.outMime = MIME.HTML;

      // temp
      File outDir = new File("C:/TEMP");
      outDir.mkdir();

      exporter = new SiteExporter(CMDBProxy.getDBProxy(), outDir);
      exporter.setDefaultLanguage(defaultLanguage);
      exporter.setDesiredLanguage(desiredLanguage);
      exporter.setOutMime(outMime);
   }

   public static void main(String[] args) {
      MainExporter mainExporter = new MainExporter();
      try {
         exporter.export();
      } catch (EngineException e) {
         System.out.println("Exception during Export "+e.getMessage()+" triggered by "+e.getTrigger().toString());
         e.printStackTrace();
      }
      System.out.println("Exporting done.");
   }
}