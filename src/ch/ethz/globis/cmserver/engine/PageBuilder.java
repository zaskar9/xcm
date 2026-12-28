/*
 * @(#)PageBuilder.java	1.0   04/26/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.engine;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.StringReader;
import java.util.Vector;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.Source;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamSource;
import javax.xml.transform.stream.StreamResult;
import org.jdom.Document;
import org.jdom.JDOMException;
import org.jdom.input.DOMBuilder;
import org.jdom.output.DOMOutputter;
import org.jdom.output.XMLOutputter;
import org.sigtec.util.Log;
import org.sigtec.util.MIME;
import ch.ethz.globis.cmserver.database.CMComponent;
import ch.ethz.globis.cmserver.database.CMDBProxy;
import ch.ethz.globis.cmserver.database.CMDBUtils;
import ch.ethz.globis.cmserver.database.CMPageContext;
import ch.ethz.globis.cmserver.database.CMPageContext;
import ch.ethz.globis.cmserver.exception.PageNotFoundException;
import ch.ethz.globis.cmserver.stylesheet.XSLStylesheet;
import ch.ethz.globis.cmserver.util.BuildParameters;
import ch.ethz.globis.cmserver.util.HelperFunctions;
import ch.ethz.globis.cmserver.util.LanguageRegion;
import ch.ethz.globis.cmserver.util.XSLParameter;
import org.apache.xalan.processor.TransformerFactoryImpl;

/**
 *
 * @author  Michael Grossniklaus <grossniklaus@inf.ethz.ch>
 * @version 1.0, 04/26/01
 * @since   CMServer1.1
 */

public class PageBuilder {

   private int                outMime;
   private boolean            modify;
   private LanguageRegion     defaultLanguage;
   private LanguageRegion     desiredLanguage;
   private BuildParameters    buildParameters;
   private Vector             xslParameters;
   private XMLOutputter       xmlOutputter = new XMLOutputter();
   private DOMOutputter       domOutputter = new DOMOutputter();
   private TransformerFactory tFactory;

   private static long        tTotal = 0;
   private static int         counter = 0;
   private static int         tMax, tMin, tNow;

   public PageBuilder(int outMime, boolean modify, LanguageRegion defaultLanguage, LanguageRegion desiredLanguage) {
      this.outMime = outMime;
      this.modify = modify;
      this.defaultLanguage = defaultLanguage;
      this.desiredLanguage = desiredLanguage;
      xslParameters = new Vector();
      buildParameters = new BuildParameters(defaultLanguage);
      buildParameters.setDesiredMarkup(outMime);
      buildParameters.setModify(modify);
      buildParameters.setDesiredLanguage(desiredLanguage);
      tFactory = TransformerFactory.newInstance();
   }

   public BuildParameters getBuildParameters() {
      return this.buildParameters;
   }

   public void setXSLParameter(XSLParameter xslParameter) {
      this.xslParameters.addElement(xslParameter);
   }

   public void resetXSLParameters() {
      this.xslParameters.removeAllElements();
   }

   public void render(PrintWriter outWriter, String pageName) {
      render(outWriter, pageName, null);
   }

   public void render(PrintWriter outWriter, CMPageContext pageCtx) {
      render(outWriter, pageCtx, null);
   }

   public void render(PrintWriter outWriter, String pageName, String xslFile) {
      try {
         CMPageContext pageCtx = retrievePage(pageName);
         render(outWriter, pageCtx, xslFile);
      } catch(PageNotFoundException e) {
         System.out.println("FileNotFoundException: "+e.getMessage());
      }
   }

   public void render(PrintWriter outWriter, CMPageContext pageCtx, String xslFile) {
      DOMOutputter domOutputter = new DOMOutputter();
      XMLOutputter xmlOutputter = new XMLOutputter();
      Source xslSource;
      try {
         // Set the Page Context
         buildParameters.setPageContext(pageCtx);
         // Initialize the dynamic Stylesheet
         XSLStylesheet xsl = new XSLStylesheet(HelperFunctions.getMarkupType(outMime));
         buildParameters.setStylesheet((XSLStylesheet)xsl);
         // Build the Page
         Document doc = buildPage(pageCtx.getPage(), buildParameters);
         Source xmlSource = new DOMSource(domOutputter.output(doc));
         if (xslFile != null) {
            xslSource = new StreamSource(xslFile);
         } else {
            org.w3c.dom.Document xercesDoc = domOutputter.output(xsl.getStylesheet());
            xslSource = new DOMSource(xercesDoc);
         }
         if (outMime == MIME.XML) {
            xmlOutputter.output(doc, outWriter);
         } else if (outMime == MIME.XSL) {
            xmlOutputter.output(xsl.getStylesheet(), outWriter);
         } else {
            process(outWriter, xmlSource, xslSource);
         }
      } catch(IOException e) {
         System.out.println("IOException\n"+e.getMessage());
      } catch(JDOMException e) {
         System.out.println("JDOMException\n"+e.getMessage());
      }
   }

   private void process(PrintWriter outWriter, Source xmlSource, Source xslSource) {
      try {
         StreamResult xslResult = new StreamResult(outWriter);
         Transformer transformer = tFactory.newTransformer(xslSource);
         setParameters(transformer);
         transformer.transform(xmlSource, xslResult);
      } catch(TransformerException e) {
         System.out.println("TransformerException\n"+e.getMessageAndLocation());
      }
   }

   private CMPageContext retrievePage(String pageName)
   throws PageNotFoundException {
      CMPageContext pagecontext =
            CMDBUtils.lookupPage(CMDBProxy.getDBProxy().getWorkspace(), pageName, '/');
      if (pagecontext == null) {
         throw new PageNotFoundException(pageName);
      }
      return pagecontext;
   }

   private BuildParameters getTestParameters() {
      LanguageRegion defaultLanguage = new LanguageRegion("en_us");
      BuildParameters buildparams = new BuildParameters(defaultLanguage);
      buildparams.setDesiredMarkup(org.sigtec.util.MIME.HTML);
      buildparams.setModify(false);
      buildparams.setDesiredLanguage(defaultLanguage);
      return buildparams;
   }


   private Document buildPage(CMComponent page, BuildParameters parameters) {
      long start = System.currentTimeMillis();
      Document doc = new Document(page.publish(parameters));
      // Document doc = new Document(page.getXMLElement(getTestParameters()));
      long stop = System.currentTimeMillis();
      tNow = (int)(stop-start);
      System.out.print("page build time: "+tNow+" ms");
      tMax = (tNow > tMax) ? tNow : tMax;
      if (counter < 1) {
         tMin = tNow;
      } else {
         tMin = (tNow < tMin) ? tNow : tMin;
      }
      counter++; tTotal += tNow;
      System.out.println(" [min="+tMin+",avg="+tTotal/counter+",max="+tMax+"]");
      return doc;
   }

   private void setParameters(Transformer transformer) {
      for (int i = 0; i < this.xslParameters.size(); i++) {
         XSLParameter xslParameter = (XSLParameter)this.xslParameters.elementAt(i);
         transformer.setParameter(xslParameter.getName(),xslParameter.getValue());
      }
   }
}