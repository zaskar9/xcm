/*
 * @(#)CMServlet.java	1.0   04/25/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.servlet;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Locale;
import java.util.Properties;
import java.util.Vector;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import ch.ethz.globis.cmserver.database.CMDBUpdate;
import ch.ethz.globis.cmserver.database.CMDBProxy;
import ch.ethz.globis.cmserver.engine.PageBuilder;
import ch.ethz.globis.cmserver.exception.EngineException;
import ch.ethz.globis.cmserver.stylesheet.XSLStylesheet;
import ch.ethz.globis.cmserver.util.BuildParameters;
import ch.ethz.globis.cmserver.util.HelperFunctions;
import ch.ethz.globis.cmserver.util.LanguageRegion;
import ch.ethz.globis.cmserver.util.PropertyNames;
import ch.ethz.globis.cmserver.util.ServerProperties;
import ch.ethz.globis.cmserver.util.XMLTagnames;
import ch.ethz.globis.cmserver.util.XSLParameter;
import org.xml.sax.SAXException;
import org.sigtec.http.UserAgent;
import org.sigtec.util.Log;
import org.sigtec.util.MIME;

/**
 * Class <code>CMServlet</code> is responsible for handling incoming request from user
 * agents. Upon receiving a request is starts to build an XML representation of the
 * required page object. Parallel to this an XSLT stylesheet is generated which will then
 * be used to transform the XML representation into the user agent's markup language.
 *
 * @author  Michael Grossniklaus <grossniklaus@inf.ethz.ch>
 * @version 1.0, 01/01/01
 * @version 1.1, 04/25/01
 * @since   CMServer1.0
 */

public class CMServlet extends HttpServlet {

   private static String userAgentID = "user-agent";
   private static int access = 0;


   private String defaultLanguage;
   private String xsldirectory;
   private String pReload;
   private String pModify;
   private String pUpdate;
   private String pPage;
   private String pXml;
   private String pXsl;
   private int mimetype;
   private int checkpoint;
   private boolean modify;
   private PageBuilder builder;

   /**
    * Initializes the servlet before its initial execution.
    * @param config     servlet configuration
    */
   public void init(ServletConfig config)
   throws ServletException {
      super.init(config);
      try {
         String configPath = getServletContext().getRealPath(ServerProperties.PROPERIES_FILE);
         System.out.println("Trying "+configPath);
         ServerProperties.setConfigFile(configPath);
         defaultLanguage = ServerProperties.getProperty(PropertyNames.DEFAULTLANGUAGE);
         xsldirectory = ServerProperties.getProperty(PropertyNames.STYLESHEETPATH);
         checkpoint = (new Integer(ServerProperties.getProperty(PropertyNames.CHECKPOINT))).intValue();
      } catch (EngineException e) {
         defaultLanguage = ServerProperties.DEFAULTLANGUAGE;
         xsldirectory = ServerProperties.STYLESHEETPATH;
         checkpoint = (new Integer(ServerProperties.CHECKPOINT)).intValue();;
      }
   }

   public void destroy() {
      CMDBProxy.getDBProxy().getWorkspace().commit();
      CMDBProxy.getDBProxy().getWorkspace().close();
   }

   /**
    * Handles a GET request sent to the servlet by the user agent.
    * @param request       http request
    * @param response      http response
    */
   public void doGet(HttpServletRequest request, HttpServletResponse response)
   throws ServletException, IOException {

      System.out.println("Browser: "+request.getHeader(userAgentID));

      access++;
      if (access > checkpoint) {
         CMDBProxy.getDBProxy().getWorkspace().commit();
         access = 0;
      }

      // determine the desired locale/language of the user agent
      Locale loc = request.getLocale();
      String language = loc.getLanguage();
      String country = loc.getCountry();

      // get the request parameters
      try {
         pReload = request.getParameter(ServerProperties.getProperty(PropertyNames.RELOAD));
         pModify = request.getParameter(ServerProperties.getProperty(PropertyNames.MODIFY));
         pUpdate = request.getParameter(ServerProperties.getProperty(PropertyNames.UPDATE));
         pPage = request.getParameter(ServerProperties.getProperty(PropertyNames.PAGE));
         pXml = request.getParameter(ServerProperties.getProperty(PropertyNames.XML));
         pXsl = request.getParameter(ServerProperties.getProperty(PropertyNames.XSL));
      } catch (EngineException e) {
         pReload = request.getParameter(ServerProperties.RELOAD);
         pModify = request.getParameter(ServerProperties.MODIFY);
         pUpdate = request.getParameter(ServerProperties.UPDATE);
         pPage = request.getParameter(ServerProperties.PAGE);
         pXml = request.getParameter(ServerProperties.XML);
         pXsl = request.getParameter(ServerProperties.XSL);
      }

      // determine appropriate ContentType (XHTML, WML, ...)
      UserAgent.setMimeType("MSIE", MIME.HTML);
      mimetype = UserAgent.getMimeType(request.getHeader(userAgentID));

      // set the variable that determines whether the page will be rendered for modification
      modify = (pModify != null && pModify.equals("true"));

      // initialize the database if necessary or requested
      if (pReload != null && pReload.equals("true")) {
         CMDBProxy.getDBProxy(true);
      }

      if (pXml != null && pXml.equals("true")) {
         mimetype = MIME.XML;
      }

      if (pXsl != null && pXsl.equals("true")) {
         mimetype = MIME.XSL;
      }

      // construct a new pagebuilder engine
      builder = new PageBuilder(mimetype, modify, new LanguageRegion(defaultLanguage), new LanguageRegion(language,country));
      builder.setXSLParameter(new XSLParameter("target-url", this.getCurrentURL(pPage)));

      // if necessary update the database
      if (pUpdate == null || pUpdate.equals("false")) {
         // set up a writer to output the response
         PrintWriter out = response.getWriter();
         if (mimetype != MIME.XSL) {
            response.setContentType(MIME.toString(mimetype));
         } else {
            response.setContentType("text/xml");
         }
         if (!modify) {
            builder.render(out, pPage);
         } else {
            String filename;
            try {
               String property = PropertyNames.STYLESHEET_PREFIX + HelperFunctions.getMarkupType(mimetype) + PropertyNames.STYLESHEET_UPDATE;
               filename = ServerProperties.getProperty(property);
               String file = getServletContext().getRealPath(xsldirectory+filename);
               builder.render(out, pPage, file);
            } catch (EngineException e) {
               System.out.println("Stylesheet for updating not found! Check server properties...");
            }
         }
         // flush and close the output writer
         out.flush();
         out.close();
      } else {
         System.out.println("Updating the DB...");
         updateDatabase(request, builder.getBuildParameters());
         String redirectPath = getCurrentURL(pPage);
         response.sendRedirect(redirectPath);
      }
   }

   /**
    * Handles a POST request sent to the servlet by the user agent.
    * @param request       http request
    * @param response      http response
    */
   public void doPost(HttpServletRequest request, HttpServletResponse response)
   throws ServletException, IOException {
      doGet(request, response);
   }

   /**
    * Updates the database based on the update request sent by the user agent.
    * @param request       http request
    * @param parameters    parameters of the current request
    */
   private void updateDatabase(HttpServletRequest request, BuildParameters parameters) {
      Hashtable dbObjects = new Hashtable();
      for (Enumeration pNames = request.getParameterNames(); pNames.hasMoreElements(); ) {
         String name = pNames.nextElement().toString();
         int pos = name.indexOf(XMLTagnames.UPDATE_DELIMETER);
         if (pos > 0) {
            String id = name.substring(0, pos);
            String attribute = name.substring(pos+1, name.length());
            String value = request.getParameter(name);
            Vector updates;
            if (dbObjects.containsKey(id)) {
               updates = (Vector)dbObjects.get(id);
            } else {
               updates = new Vector();
               dbObjects.put(id, updates);
            }
            updates.addElement(new CMDBUpdate(attribute,value));
         }
      }
      for (Enumeration keys = dbObjects.keys(); keys.hasMoreElements(); ) {
         String key = keys.nextElement().toString();
         Vector v = (Vector)dbObjects.get(key);
         CMDBProxy.getDBProxy().updateObject(key, v, parameters);
      }
   }

   private String getCurrentURL(String pPage) {
      try {
         String res = ServerProperties.getProperty(PropertyNames.SERVLETPATH);
         res += HelperFunctions.getPathPrefix();
         res += pPage;
         return HelperFunctions.getPath(res, "",
               Integer.parseInt(ServerProperties.getProperty(PropertyNames.SERVERPORT)));
      } catch (EngineException e) {
         return "";
      }
   }

}