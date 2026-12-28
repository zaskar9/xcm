/*
 * @(#)CMPageContext.java	1.0   01/01/14
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

/**
 * Class <code>CMPageContext</code> is a tuple representing a CMPage object, the current
 * directory and the according parent directory as a CMDirectory objects. This is
 * necessary since a page can be contained in more than one directory, so this context
 * object is required for each user agent request.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/14
 * @since   CMServer1.0
 */

public class CMPageContext {

   protected CMContainer page;
   protected CMDirectory parent;
   protected CMDirectory current;

   /**
    * Creates a page-context object encapsulating the context of the given page in terms
    * of its current directory and that directories parent directory.
    * @param page       page whose content is represented
    * @param current    current directory of that page
    * @param parent     parent directory of the current directory
    */
   public CMPageContext(CMContainer page, CMDirectory current, CMDirectory parent) {
      this.page = page;
      this.current = current;
      this.parent = parent;
   }

   /**
    * Sets the page attribute of this page-context object.
    * @param page    page whose content is represented
    */
   public void setPage(CMContainer page) {
      this.page = page;
   }

   /**
    * Returns the page whose content is represented by this page-context atttribute.
    * @return     page whose content is represented
    */
   public CMContainer getPage() {
      return this.page;
   }

   /**
    * Sets the current directory in which the represented page can be found.
    * @param      current directory of the represented page
    */
   public void setCurrent(CMDirectory current) {
      this.current = current;
   }

   /**
    * Returns the current directory of the represented page.
    * @return     current directory
    */
   public CMDirectory getCurrent() {
      return this.current;
   }

   /**
    * Sets the parent directory of the current directory in which the represented page
    * can be found.
    * @param parent     parent directory of the current directory
    */
   public void setParent(CMDirectory parent) {
      this.parent = parent;
   }

   /**
    * Returns the parent directory of the current directory.
    * @return     parent directory of the current directory
    */
   public CMDirectory getParent() {
      return this.parent;
   }

}