/*
 * @(#)BuildParameters.java	1.0   01/01/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.util;

import ch.ethz.globis.cmserver.database.CMPageContext;
import ch.ethz.globis.cmserver.stylesheet.XSLStylesheet;

/**
 * Class <code>BuildParameters</code> defines a parameter object. This object is passed
 * to all components during generation of the XML document and the XSLT stylesheet to
 * account for special configurations requested by the user agent or the user.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 */

public class BuildParameters {

   protected CMPageContext pagecontext;
   protected LanguageRegion desiredLanguage;
   protected LanguageRegion defaultLanguage;
   protected int desiredMarkup;
   protected XSLStylesheet stylesheet;
   protected boolean modify;
   protected int counter = 0;

   /**
    * Creates a build-parameters object with the given language region as default
    * language. The desired language and the desired markup are initialized to null
    * and 0 repectively.
    * @param defaultLanguage     default language of this build parameters object
    */
   public BuildParameters(LanguageRegion defaultLanguage) {
      this.desiredLanguage = null;
      this.defaultLanguage = defaultLanguage;
      this.desiredMarkup = 0;
      this.counter = 0;
   }

   /**
    * Sets the page context for this build parameters object.
    * @param pagecontext      page context of this build parameters object
    */
   public void setPageContext(CMPageContext pagecontext) {
      this.pagecontext = pagecontext;
   }

   /**
    * Returns the page context of this build parameters object.
    * @return     page context of this build parameters object
    */
   public CMPageContext getPageContext() {
      return this.pagecontext;
   }

   /**
    * Sets the desired language for this build paramteres object. The desired language
    * is the language specified by the user agent when sending the request to the server.
    * @param desiredLanguage     desired language of the user agent
    */
   public void setDesiredLanguage(LanguageRegion desiredLanguage) {
      this.desiredLanguage = desiredLanguage;
   }

   /**
    * Returns the desired language specified by the user agent when sending the request.
    * @return     desired language of the user agent
    */
   public LanguageRegion getDesiredLanguage() {
      return this.desiredLanguage;
   }

   /**
    * Sets the default language for this build parameters object. The default language
    * is the language specified as the default language for this website.
    * @param defaultLanguage     default language of this website
    */
   public void setDefaultLanguage(LanguageRegion defaultLanguage) {
      this.defaultLanguage = defaultLanguage;
   }

   /**
    * Returns the default language of this website contained in this build parameters
    * object.
    * @return     default language of this website
    */
   public LanguageRegion getDefaultLanguage() {
      return this.defaultLanguage;
   }

   /**
    * Sets the desired markup for this build parameters object. This value is usually
    * extracte from the request the user agent sends to the server. The value should
    * be a constant from sigtec.util.MIME.
    * @param desiredMarkup    markup desired by the user agent
    */
   public void setDesiredMarkup(int desiredMarkup) {
      this.desiredMarkup = desiredMarkup;
   }

   /**
    * Returns the desired markup of the user agent as an integer constant. This constant
    * should be accordance to the values used in sigtec.util.MIME.
    * @return     markup desired by the user agent
    */
   public int getDesiredMarkup() {
      return this.desiredMarkup;
   }

   /**
    * Sets the stylesheet for the current request. This parameter is used by the CMServer
    * application to add templates to the stylesheet, while building the XML output
    * document.
    * @param stylesheet    stylesheet to be used for the current request
    */
   public void setStylesheet(XSLStylesheet stylesheet) {
      this.stylesheet = stylesheet;
   }

   /**
    * Returns the stylesheet for the current request, including all templates of the
    * objects included in the XML document.
    * @return     stylesheet of the current request
    */
   public XSLStylesheet getStylesheet() {
      return this.stylesheet;
   }

   /**
    * Sets the modify flag for the parameters of the current request. This indicates to
    * the CMServer application that the page should be rendered for modification, rather
    * than for publishing.
    * @param modify     true if the page is to be modified, false otherwise
    */
   public void setModify(boolean modify) {
      this.modify = modify;
   }

   /**
    * Returns the status of the modify flag of the current request. When set to true
    * the CMServer application will render the page for modification.
    * @return     true if the page is rendered for modification, false otherwise
    */
   public boolean getModify() {
      return this.modify;
   }

   public String getStamp() {
      return "we" + String.valueOf(counter++);
   }

}