/*
 * @(#)DMLJunkFilter.java	1.0   02/13/10
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.util;

import java.io.LineNumberReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.RandomAccessFile;
import java.util.Vector;
import org.sigtec.util.Log;

/**
 * Class <code>DMLJunkFilter</code> filters the DML file before passing it to the
 * OMS/Java DML Parser.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 02/13/10
 * @since   CMServer1.0
 */

public class DMLJunkFilter {

   public String file;

   public DMLJunkFilter(String file) {
      this.file = file;
   }

   public void clean() {
      try{
         RandomAccessFile f = new RandomAccessFile(file, "r");
         Vector v = new Vector();
         String s;
         s = f.readLine();
         while (s != null) {
            v.addElement(s);
            s = f.readLine();
         }
         f.close();

         FileWriter fwriter = new FileWriter(file, false);
         BufferedWriter out = new BufferedWriter(fwriter);
         for (int i = 0; i < v.size(); i++) {
            s = (String)v.elementAt(i);
            if (!s.startsWith("omsbug")) {
               out.write(s,0,s.length());
               out.newLine();
            } else {
               // Log.printInformation("Skipped Line: "+i);
            }
         }
         out.close();
         fwriter.close();
      } catch (Exception e) {
         Log.printException("DMLJunkFilter", "clean", e);
      }
   }

}