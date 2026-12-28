/*
 * @(#)CMDBNames.java	1.0   01/01/02
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.database;

/**
 * Interface <code>CMDBNames</code> contains all names used in the CMServer database
 * schema. All classes engaged in database querying implement this interface to have
 * a single point of defining this names.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/02
 * @since   CMServer1.0
 */

public class CMDBNames {

//
// Schema Names.
//

   public static final String SCHEMA_CMSERVER = "CMServer";

//
// Type Names.
//

   public static final String TYPE_STRING = "string";
   public static final String TYPE_TEXT = "string";
   public static final String TYPE_URL = "url";
   public static final String TYPE_INTEGER = "integer";
   public static final String TYPE_CMDIRECTORY = "cmdirectory";
   public static final String TYPE_CMCOMPONENT = "cmcomponent";
   public static final String TYPE_CMURL = "cmurl";
   public static final String TYPE_CMPICTURE = "cmpicture";
   public static final String TYPE_CMLINK = "cmlink";
   public static final String TYPE_CMCONTAINER = "cmcontainer";
   public static final String TYPE_CMTEXT = "cmtext";
   public static final String TYPE_CMTEMPLATE = "cmtemplate";
   public static final String TYPE_WMLTEMPLATE = "wmltemplate";
   public static final String TYPE_HTMLTEMPLATE = "htmltemplate";
   public static final String TYPE_CMLANGUAGE = "cmlanguage";
   public static final String TYPE_CMCONTENT = "cmcontent";
   public static final String TYPE_CMPICTURECONTENT = "cmpicturecontent";
   public static final String TYPE_CMTEXTCONTENT = "cmtextcontent";
   public static final String TYPE_CMTITLECONTENT = "cmtitlecontent";
   public static final String TYPE_CMWORKFLOWSTATE = "cmworkflowstate";
   public static final String TYPE_CMGATEKEEPER = "cmgatekeeper";
   public static final String TYPE_CMPAGE = "cmpage";
   public static final String TYPE_CMMIXED = "cmmixed";

//
// Collection Names.
//

   public static final String COLLECTION_CMCOLLECTIONS = "CMCollections";
   public static final String COLLECTION_CMCOMPONENTS = "CMComponents";
   public static final String COLLECTION_CMCONTAINERS = "CMContainers";
   public static final String COLLECTION_CMCONTENTS = "CMContents";
   public static final String COLLECTION_CMDIRECTORIES = "CMDirectories";
   public static final String COLLECTION_CMCMGATEKEEPERS = "CMGatekeepers";
   public static final String COLLECTION_CMLANGUAGES = "CMLanguages";
   public static final String COLLECTION_CMLINKS = "CMLinks";
   public static final String COLLECTION_CMMIXEDCONTENTS = "CMMixedContents";
   public static final String COLLECTION_CMMIXEDS = "CMMixeds";
   public static final String COLLECTION_CMNAVIGATION = "CMNavigation";
   public static final String COLLECTION_CMPAGES = "CMPages";
   public static final String COLLECTION_CMPICTURECONTENTS = "CMPictureContents";
   public static final String COLLECTION_CMPICTURES = "CMPictures";
   public static final String COLLECTION_CMSITEMAP = "CMSitemap";
   public static final String COLLECTION_CMTEMPLATES = "CMTemplates";
   public static final String COLLECTION_CMTEXTCONTENTS = "CMTextContents";
   public static final String COLLECTION_CMTEXTS = "CMTexts";
   public static final String COLLECTION_CMTITLECONTENTS = "CMTitleContents";
   public static final String COLLECTION_CMURLS = "CMUrls";
   public static final String COLLECTION_CMWORKFLOWSTATE = "CMWorkflowState";
   public static final String COLLECTION_HTMLTEMPLATES = "HTMLTemplates";
   public static final String COLLECTION_WMLTEMPLATES = "WMLTemplates";

//
// Association Names.
//

   public static final String ASSOCIATION_CONTAINSDOCUMENTS = "containsDocuments";
   public static final String ASSOCIATION_HASCOMPONENTS = "hasComponents";
   public static final String ASSOCIATION_HASCONTENT = "hasContent";
   public static final String ASSOCIATION_HASMIXEDCONTENT = "hasMixedContent";
   public static final String ASSOCIATION_HASTITLECONTENT = "hasTitleContent";
   public static final String ASSOCIATION_HASTEXTCONTENT = "hasTextContent";
   public static final String ASSOCIATION_HASPICTURECONTENT = "hasPictureContent";
   public static final String ASSOCIATION_HASDEFAULTSTYLE = "hasDefaultStyle";
   public static final String ASSOCIATION_HASSTATE = "hasState";
   public static final String ASSOCIATION_HASSTYLE = "hasStyle";
   public static final String ASSOCIATION_HASSUBDIRECTORIES = "hasSubdirectories";
   public static final String ASSOCIATION_INLANGUAGE = "inLanguage";
   public static final String ASSOCIATION_NEXTSTATES = "nextStates";
   public static final String ASSOCIATION_PASSESGATE = "passesGate";

}