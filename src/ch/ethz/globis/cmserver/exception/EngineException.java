/*
 * @(#)EngineException.java	1.0   04/26/01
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
 * @version 1.0, 04/26/01
 * @since   CMServer1.1
 */

public class EngineException extends Exception {

   private Exception trigger;

   public EngineException(String message) {
      this(message, null);
   }

   public EngineException(String message, Exception trigger) {
      super(message);
      this.trigger = trigger;
   }

   public Exception getTrigger() {
      return this.trigger;
   }

}