/*
 * @(#)CMLanguage.java	1.0   01/01/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

import ch.ethz.globis.cmserver.util.LanguageRegion;
import org.xdatabase.om.workspace.OMSInstance;

/**
 * Class <code>CMLanguage</code> is the implementation of type 'cmlanguage' of the
 * underlying CMServer database. CMLanguage objects are used to model a language of
 * a content object. Such a language has two components, a name and an id. The name can
 * be any string describing this language or region. The id should be of the form used
 * by user agents to request a desired content (language[_region]).
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 */

public class CMLanguage extends OMSInstance {

   protected LanguageRegion languageRegion;

//
// OMS/Java Specific Implementation.
//

   /**
    * Sets the name of the language. This is a string containing the name and is used
    * to distinguish language objects. It has also a descriptive character and should
    * give as many information as possible on a given language.
    * @param name    name of this language
    */
   public synchronized void setName(String name) {
      this.setAttributeValue("name", name, false);
   }

   /**
    * Returns the name of this language. The name of a language is a sufficently precise
    * description of the language and the country where it is spoken.
    * @return     name of this language
    */
   public synchronized String getName() {
      return (String)this.getAttributeValue("name", false);
   }

   /**
    * Sets the id of this language. The id is a string consisting normally of two letters
    * identifying the language according to the ISO naming convention. This can be
    * followed by an underscore and two more letters giving information about the region
    * or country where this language is spoken.
    * @param id      id of this language compliant to the described rules
    */
   public synchronized void setId(String id) {
      this.setAttributeValue("id", id, false);
      this.languageRegion = new LanguageRegion(id);
   }

   /**
    * Returns the id of this language. This method is rarely used as it delivers the id
    * in an unparsed format. It is better to use the method <code>getLanguageRegion</code>
    * which provides easy access to both the language and the country the language is
    * spoken in.
    * @return     id of this language as string
    */
   public synchronized String getId() {
      return (String)this.getAttributeValue("id", false);
   }

//
// Support and Helper Methods.
//

   /**
    * Returns the id of this language as a LanguageRegion object. Use of this method
    * should be preferred over the method <code>getId</code> which merly delivers a
    * string representation of the id.
    * @return     id of this language as LanguageRegion object
    */
   public LanguageRegion getLanguageRegion() {
      if (languageRegion == null) {
         languageRegion = new LanguageRegion(this.getId());
      }
      return this.languageRegion;
   }

}