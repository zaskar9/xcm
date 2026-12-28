/*
 * @(#)LanguageRegion.java	1.0   01/01/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.util;

/**
 * Class <code>LanguageRegion</code> is used to model the concept of a certain locale.
 * Such a locale consists of a language and a country. This is useful for situations
 * when a language cannot be attributed to one single country, i.e. French which is
 * spoken in France, Canada and parts of Africa. On the other hand there are countries
 * with more than one language, i.e. Switzerland. To account for this a region is
 * always a tuple of a language and a country.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 */

public class LanguageRegion {

   protected String language;
   protected String country;

   /**
    * Creates a language region object with the given language and the given country as
    * initial values.
    * @param language      identifier of the language
    * @param country       identifier of the country
    */
   public LanguageRegion(String language, String country) {
      this.language = language;
      this.country = country;
   }

   /**
    * Creates a language region object based on the given language id. The id is the
    * string the server gets from the user agent. This id is converted internally to
    * a language and a country.
    * @param id      local request string obtained from the user agent
    */
   public LanguageRegion(String id) {
      this.language = getLanguage(id);
      this.country = getLanguage(id);
   }

   /**
    * Sets the identifier for the language. The identifier of a language is usually a
    * two-letter string.
    * @param language      identifier of the language
    */
   public void setLanguage(String language) {
      this.language = language;
   }

   /**
    * Returns the identifier for the language.
    * @return     identifier of the language
    */
   public String getLanguage() {
      return this.language;
   }

   /**
    * Sets the identifier for the country. The identifier of a country is usually a
    * two-letter string.
    * @param country      identifier of the country
    */
   public void setCountry(String country) {
      this.country = country;
   }

   /**
    * Returns the identifier for the country.
    * @return     identifier of the country
    */
   public String getCountry() {
      return this.country;
   }

   /**
    * Returns the name of this language region. This is the same string as the user agent
    * originally sent to the server.
    * @return     name of this language region
    */
   public String getName() {
      return language + (country.length() == 0 ? country : "_" + country);
   }

   /**
    * Matches this language region against the given one. Returns true if the language
    * regions match, false otherwise. The parameter strict can be used to influence the
    * way in which the matching is calculated. If it is set to false, only the language
    * parts of the language regions are compared, but not the country values.
    * @param langReg    language region to compare with this one
    * @param strict     indicates whether the matching should be strict or not
    * @return           true if the language regions match, false otherwise
    */
   public boolean match(LanguageRegion langReg, boolean strict) {
      return (language.equals(langReg.getLanguage()) && country.equals(langReg.getCountry()))
         || (!strict && language.equals(langReg.getLanguage()));
   }

   /**
    * Matches this language region against one given by the identifier of the language
    * and the identifier of the country. Returns true if the two match this language
    * region and false otherwise.
    */
   public boolean match(String language, String country) {
      return this.language.equals(language) && this.country.equals(country);
   }

   /**
    * Matches this language region against the given identifier of a language. Returns
    * true if they are the same and false otherwise.
    */
   public boolean match(String language) {
      return this.language.equals(language);
   }

   /**
    * Returns the language part of the given identifier.
    * @param id      locale identifier
    * @return        language part of the identifier
    */
   private String getLanguage(String id) {
      int pos = id.indexOf("_");
      return (pos < 0) ? id : id.substring(0,pos);
   }

   /**
    * Returns the country part of the given identifier.
    * @param id      locale identifier
    * @return        language part of the identifier
    */
   private String getCountry(String id) {
      int pos = id.indexOf("_");
      return (pos < 0) ? "" : id.substring(pos+1);
   }

}