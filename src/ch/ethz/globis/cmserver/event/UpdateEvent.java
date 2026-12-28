/*
 * @(#)UpdateEvent.java	1.0   04/26/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.event;

import java.util.EventObject;

/**
 *
 * @author  Michael Grossniklaus <grossniklaus@inf.ethz.ch>
 * @version 1.0, 04/26/01
 * @since   CMServer1.1
 */

public class UpdateEvent extends EventObject {

   private Object newValue;

   public UpdateEvent(Object source, Object newValue) {
      super(source);
      this.newValue = newValue;
   }

   public Object getNewValue() {
      return this.newValue;
   }

}