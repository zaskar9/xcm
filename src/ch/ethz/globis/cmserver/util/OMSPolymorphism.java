/*
 * @(#)OMSPolymorphism.java	1.0   01/01/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.util;

import java.util.Iterator;
import java.util.Vector;
import org.xdatabase.om.OMInstance;
import org.xdatabase.om.OMType;
import org.sigtec.util.Log;
import ch.ethz.globis.cmserver.database.CMComponent;

/**
 * Class <code>OMSPolymorphism</code> is necessary to enable polymorphistic references
 * to objects in the CMComponent hierarchy.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 */

public class OMSPolymorphism {

   /**
    * Returns the most specific instance of a given instance. This is computed by taking
    * all type the given instance can have and then looking for a leaf type in the
    * inheritance graph. If there is only one such type the instance is converted to this
    * type and returned. If multiple types are found, that fulfill the condition then the
    * method relies on the given preferred type. If the preferred type is not among the
    * possible types the method will return null, otherwise the object will be converted
    * to the preferred type.
    * @param instance      instance to convert to most specific type
    * @param preferred     preferred type, when multiple types are most specific
    * @return              instance converted to most specific type
    */
   public static OMInstance getLeafInstance(OMInstance instance, OMType preferred) {
      Vector leafTypes = getLeafTypes(instance);
      if (leafTypes.size() == 1) {
         OMType leafType = (OMType)leafTypes.elementAt(0);
         if (preferred == null || leafType.equals(preferred)) {
            return instance.getWorkspace().getInstance(instance.getBaseObject(), leafType);
         }
      } else if (leafTypes.size() > 1) {
         for (int i = 0; i < leafTypes.size(); i++) {
            OMType type = (OMType)leafTypes.elementAt(i);
            if (preferred != null && preferred.equals(type)) {
               return instance.getWorkspace().getInstance(instance, preferred);
            }
         }
      }
      return null;
   }

   /**
    * Returns the given instance converted to the most specific type of this instance.
    * To use this method there should be only one such type. If there is more than one
    * most specrific subtype the method will return null.
    * @param instance      instance to convert to most specific type
    * @return              instance converted to most specific type
    */
   public static OMInstance getLeafInstance(OMInstance instance) {
      return getLeafInstance(instance, null);
   }

   /**
    * Returns the leaf types of the given instance. The leaf types are those types among
    * all possible types of this instance, that are at the base of the inheritance graph.
    * @param instance      instance to retrieve leaf types for
    * @return              a vector of all leaf types
    */
   public static Vector getLeafTypes(OMInstance instance) {
      Vector typeVector = new Vector();
      Vector result = new Vector();
      Iterator types = instance.getWorkspace().getTypes(instance.getBaseObject());
      while (types.hasNext()) {
         OMType type = (OMType)types.next();
         typeVector.addElement(type);
      }
//      System.out.println("Checking "+typeVector.size()+" Types...");
      for (int i = 0; i < typeVector.size(); i++) {
         OMType aType = (OMType)typeVector.elementAt(i);
         boolean childType = true;
         for (int j = 0; j < typeVector.size(); j++) {
            OMType bType = (OMType)typeVector.elementAt(j);
            if (i != j) {
//               System.out.print("\t...checking if supertype("+bType.getInstanceName()+", "+aType.getInstanceName()+") -> ");
               boolean isSuperType = instance.getWorkspace().isSuperType(bType, aType);
//               System.out.println(isSuperType);
               childType = (childType && isSuperType);
            }
         }
         if (childType) {
            result.addElement(aType);
         }
      }
      return result;
   }

}