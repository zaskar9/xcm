/*
 * @(#)GlobISCourse.java	1.0   02/09/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.globisweb;

import java.util.Iterator;
import org.jdom.Element;
import org.xdatabase.om.basetype.OMDate;
import org.xdatabase.om.OMType;
import org.xdatabase.om.OMCollection;
import org.xdatabase.om.OMAssociation;
import org.xdatabase.om.workspace.OMSCollection;
import ch.ethz.globis.cmserver.database.CMComponent;
import ch.ethz.globis.cmserver.database.CMDBNames;
import ch.ethz.globis.cmserver.database.CMDBProxy;
import ch.ethz.globis.cmserver.database.CMLink;
import ch.ethz.globis.cmserver.database.CMText;
import ch.ethz.globis.cmserver.util.BuildParameters;
import ch.ethz.globis.cmserver.util.OMSPolymorphism;
import ch.ethz.globis.cmserver.util.XMLTagnames;

/**
 * Class <code>GlobISCourse</code> is the implementation of type 'globiscourse'
 * of the underlying database. An object of type GlobISCourse represents a course
 * taught by the Global Information Systems Group (GlobIS) at ETH Zurich.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 02/09/01
 */

public class GlobISCourse extends CMComponent {

   public Element toXMLElement(CMComponent context, boolean addTemplates,
         BuildParameters parameters) {
      Element element = super.toXMLElement(context, addTemplates, parameters);
      Element components = new Element(XMLTagnames.ELEMENT_COMPONENTS);
      OMAssociation consistsOf = CMDBProxy.getDBProxy().getWorkspace().getAssociation("consistsOf");
      OMCollection lectures = consistsOf.dr(this).range();
      for (Iterator i = lectures.instances(); i.hasNext(); ) {
         GlobISLecture lecture = (GlobISLecture)i.next();
         if (lecture != null) {
            components.addContent(lecture.getXMLElement(parameters));
         }
      }
      element.addContent(components);
      return element;
   }

}