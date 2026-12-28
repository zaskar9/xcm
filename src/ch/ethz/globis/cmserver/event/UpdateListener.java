/*
 * @(#)UpdateListener.java	1.0   04/26/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.event;

import java.util.EventListener;

/**
 * Interface <code>UpdateListener</code> has to be implemented by all clients that want
 * to listen for update events.
 *
 * @author  Michael Grossniklaus <grossniklaus@inf.ethz.ch>
 * @version 1.0, 04/26/01
 * @since   CMServer1.1
 */

public interface UpdateListener extends EventListener {

   public void valueUpdated(UpdateEvent updateEvent);

}