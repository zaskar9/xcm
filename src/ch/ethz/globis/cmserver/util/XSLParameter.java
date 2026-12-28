/*
 * @(#)XSLParameter.java	1.0   05/10/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.util;

public class XSLParameter {

   private String name;
   private Object value;

   public XSLParameter(String name, Object value) {
      this.name = name;
      this.value = value;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getName() {
      return this.name;
   }

   public void setValue(Object value) {
      this.value = value;
   }

   public Object getValue() {
      return this.value;
   }
}