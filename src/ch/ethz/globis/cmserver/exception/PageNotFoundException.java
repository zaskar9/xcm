/*
 * @(#)PageNotFoundException.java	1.0   05/04/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.exception;

/**
 *
 * @author  Michael Grossniklaus <grossniklaus@inf.ethz.ch>
 * @version 1.0, 05/04/01
 * @since   CMServer1.1
 */

public class PageNotFoundException extends Exception {

   private String pageName;

   public PageNotFoundException(String pageName) {
      this.pageName = pageName;
   }

   public String getPageName() {
      return this.pageName;
   }

}