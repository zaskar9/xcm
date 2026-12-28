/*
 * @(#)XSLStylesheet.java	1.0   01/01/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.stylesheet;

import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Vector;

import org.jdom.Attribute;
import org.jdom.Document;
import org.jdom.Element;
import org.jdom.Namespace;

import ch.ethz.globis.cmserver.util.HelperFunctions;
import ch.ethz.globis.cmserver.util.PropertyNames;
import ch.ethz.globis.cmserver.util.ServerProperties;
import ch.ethz.globis.cmserver.util.XMLElementer;
import ch.ethz.globis.cmserver.util.XMLTagnames;
import ch.ethz.globis.cmserver.exception.EngineException;

/**
 * Class <code>XSLStylesheet</code> provides methods for building an XSLT stylesheet in
 * parallel with the generation of the XML document. When creating a new stylesheet a
 * mode can be specified controlling whether the root transformation should trigger
 * the display or the modify templates.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 */

public class XSLStylesheet {

   private Hashtable templates;
   private Hashtable matches;
   private Document stylesheet;

   /**
    * Creates an new stylesheet object for the markup given as parameter. In doing so
    * the global XSL tags for output, generic stylesheet inclusion and useful variables
    * are generated. Then the default transformation, matching the root of the XML
    * document is generated and included in the stylesheet.
    * @param markup     desired target markup of this stylesheet
    */
   public XSLStylesheet(String markup) {
      this.templates = new Hashtable();
      this.matches = new Hashtable();
      this.stylesheet = createStylesheet(markup);
   }

   /**
    * Adds a template given as string to this stylesheet. In doing so the string is
    * parsed and converted into an XML element. The id of the template has to be given
    * to this method as well to eliminate the possibility of duplicate inclusion of
    * a single template.
    * @param template      template to include in stylesheet
    * @param templateID    id of this template
    */
   public void addTemplate(String id, String match, String data) {
      Element template = (Element)templates.get(id);
      if (template == null) {
         // template unknown -> parse and create template
         Namespace ns = stylesheet.getRootElement().getNamespace();
         Vector elements = XMLElementer.parseElements(data, XMLTagnames.ATTRIBUTE_XSLNAMESPACE,
               XMLTagnames.VALUE_XSLNAMESPACE);
         for(int i = 0; i < elements.size(); i++) {
            template = (Element)elements.elementAt(i);
            // check if it is a template element
            if (template.getName().equalsIgnoreCase(XMLTagnames.ELEMENT_XSLTEMPLATE)) {
               // convention: only the first template found is processed, the rest is just included
               if (i < 1) {
                  // set the namespace
                  template.setNamespace(ns);
                  // add templates
                  templates.put(id, template);
                  // process match clause
                  Attribute matchAttribute = template.getAttribute(XMLTagnames.ATTRIBUTE_XSLMATCH);
                  String matchClause = (matchAttribute != null) ? matchAttribute.getValue() : "";
                  if (matchClause.length() > 0) {
                     // match clause exists -> insert match
                     insertMatch(id, matchClause);
                  }
                  insertMatch(id, match);
               } else {
                  stylesheet.getRootElement().addContent(template);
               }
            }
         }
      } else {
         insertMatch(id, match);
      }
   }

   private void insertMatch(String id, String match) {
      HashSet matchset = (HashSet)matches.get(id);
      if (matchset == null) {
         matchset = new HashSet();
         matches.put(id, matchset);
      }
      matchset.add(match);
   }

   public Document getStylesheet() {
      for (Enumeration e = templates.keys(); e.hasMoreElements(); ) {
         Object key = e.nextElement();
         Element template = (Element)templates.get(key);
         HashSet matchset = (HashSet)matches.get(key);
         String matchClause = "";
         for (Iterator i = matchset.iterator(); i.hasNext(); ) {
            String match = (String)i.next();
            matchClause = (matchClause.length() > 0) ? matchClause + " | " + match : match;
         }
         if (matchClause.length() > 0) {
            template.setAttribute(XMLTagnames.ATTRIBUTE_XSLMATCH, matchClause);
         }
         template.detach();
         stylesheet.getRootElement().addContent(template);
      }
      return stylesheet;
   }

   /**
    * Utility method that generates an XSL variable element with the given name and value.
    * @param name       name of the variable
    * @param value      initial value of the variable
    */
   private Element createVariable(String name, String value) {
      Namespace xslNS = Namespace.getNamespace(XMLTagnames.ATTRIBUTE_XSLNAMESPACE,XMLTagnames.VALUE_XSLNAMESPACE);
      Element variable = new Element(XMLTagnames.ELEMENT_XSLVARIABLE,xslNS);
      variable.setAttribute(new Attribute(XMLTagnames.ATTRIBUTE_XSLNAME,name));
      variable.addContent(value);
      return variable;
   }

   private Document createStylesheet(String markup) {
      Document document = new Document(new Element(XMLTagnames.ELEMENT_XSLSTYLESHEET));
      String stylesheetpath;
      try {
         stylesheetpath = ServerProperties.getProperty(PropertyNames.STYLESHEETPATH);
      } catch (EngineException e) {
         stylesheetpath = ServerProperties.STYLESHEETPATH;
      }
      Namespace xslNS = Namespace.getNamespace(XMLTagnames.ATTRIBUTE_XSLNAMESPACE,
            XMLTagnames.VALUE_XSLNAMESPACE);
      document.setRootElement(new Element(XMLTagnames.ELEMENT_XSLSTYLESHEET, xslNS));
      document.getRootElement().setAttribute(new Attribute(XMLTagnames.ATTRIBUTE_XSLVERSION,
            XMLTagnames.VALUE_XSLVERSION));

      // include the generic stylesheet
      try {
         String genXSL = ServerProperties.getProperty(PropertyNames.STYLESHEET_PREFIX + markup
            + PropertyNames.STYLESHEET_GENERIC);
         if (genXSL != null) {
            String port = ServerProperties.getProperty(PropertyNames.SERVERPORT);
            String genXSLurl = HelperFunctions.getPath(stylesheetpath, genXSL, Integer.parseInt(port));
            Element xslimport = new Element(XMLTagnames.ELEMENT_XSLIMPORT,xslNS);
            xslimport.setAttribute(new Attribute(XMLTagnames.ATTRIBUTE_XSLHREF,genXSLurl));
            document.getRootElement().addContent(xslimport);
         }
      } catch (EngineException e) {
         System.out.println("No generic stylesheet found! Check server properties...");
      }

      // element to specifiy the output method
      Element output = new Element(XMLTagnames.ELEMENT_XSLOUTPUT,xslNS);
      /*
         output.addAttribute(XMLTagnames.ATTRIBUTE_XSLMETHOD,markup);
      */
      output.setAttribute(new Attribute(XMLTagnames.ATTRIBUTE_XSLOMITDECL,
            XMLTagnames.VALUE_XSLYES));
      output.setAttribute(new Attribute(XMLTagnames.ATTRIBUTE_XSLINDENT,
            XMLTagnames.VALUE_XSLYES));
      /*
         String encoding = SystemSetup.getProperty(PropertyNames.STYLESHEET_PREFIX + markup
               + PropertyNames.STYLESHEET_ENCODING);
         if (encoding != null) {
            output.setAttribute(new Attribute(XMLTagnames.ATTRIBUTE_XSLENCODING,encoding));
         }
         String doctypePublic = ServerProperties.getProperty(PropertyNames.STYLESHEET_PREFIX
               + markup + PropertyNames.STYLESHEET_DOCTYPE_PUBLIC);
         if (doctypePublic != null) {
            output.setAttribute(new Attribute(XMLTagnames.ATTRIBUTE_XSLDTPUBLIC,doctypePublic));
         }
         String doctypeSystem = ServerProperties.getProperty(PropertyNames.STYLESHEET_PREFIX
               + markup + PropertyNames.STYLESHEET_DOCTYPE_SYSTEM);
         if (doctypeSystem != null) {
            output.setAttribute(new Attribute(XMLTagnames.ATTRIBUTE_XSLDTSYSTEM,doctypeSystem));
         }
      */
      document.getRootElement().addContent(output);

      // include some useful global variables
      Date timestamp = new Date();
      document.getRootElement().addContent(createVariable("timestamp",timestamp.toString()));

      int serverport;
      try {
         serverport = Integer.parseInt(ServerProperties.getProperty(PropertyNames.SERVERPORT));
      } catch (EngineException e) {
         serverport = 80;
      }

      String picturepath;
      try {
         picturepath =
            HelperFunctions.getPath(ServerProperties.getProperty(PropertyNames.PICTUREPATH), "",
                  serverport);
      } catch (EngineException e) {
         picturepath = ServerProperties.PICTUREPATH;
      }
      document.getRootElement().addContent(createVariable("picturepath", picturepath));
      String xslpath = HelperFunctions.getPath(stylesheetpath, "", serverport);
      document.getRootElement().addContent(createVariable("stylesheetpath", xslpath));

      // element to start the transformation process at the root of the document
      // <xsl:template match="/">
      //    <xsl:apply-templates select="/webelement" />
      // </xsl:template>
      Element xslRoot = new Element(XMLTagnames.ELEMENT_XSLTEMPLATE,xslNS);
      xslRoot.setAttribute(new Attribute(XMLTagnames.ATTRIBUTE_XSLMATCH,"/"));
      Element applyRoot = new Element(XMLTagnames.ELEMENT_XSLAPPLYTEMPLATES,xslNS);
      // applyRoot.setAttribute(new Attribute(XMLTagnames.ATTRIBUTE_XSLSELECT,
      //       "/" + XMLTagnames.ELEMENT_WEBOBJECT));
      xslRoot.addContent(applyRoot);
      document.getRootElement().addContent(xslRoot);
      return document;
   }

}