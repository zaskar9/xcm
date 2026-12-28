/*
 * @(#)XMLTagnames.java	1.0   01/01/01
 *
 * Copyright 2000-2001 ETH Zurich.
 *
 * Licensed under the MIT License. See the LICENSE file for details.
 * SPDX-License-Identifier: MIT
 *
 */

package ch.ethz.globis.cmserver.util;

/**
 * Class <code>XMLTagnames</code> contains all used tag names as string constants. It
 * is used by any class constructing or analyzing XML objects and thereby avoids
 * tedious debugging and string values scattered all over the project.
 *
 * @author  Michael Grossniklaus <michael@vis.ethz.ch>
 * @version 1.0, 01/01/01
 * @since   CMServer1.0
 */

public class XMLTagnames {

   // element tags from Beat's dtd
   public static final String ELEMENT_OMS = "oms";
   public static final String ELEMENT_WORKSPACE = "workspace";
   public static final String ELEMENT_OBJECT = "object";
   public static final String ELEMENT_INSTANCE = "instance";
   public static final String ELEMENT_DRESSEDWITH = "dressedWith";
   // public static final String ELEMENT_ATTRIBUTE = "attribute";
   public static final String ELEMENT_METHOD = "method";
   public static final String ELEMENT_INPUT = "input";
   public static final String ELEMENT_OUTPUT = "output";
   public static final String ELEMENT_RESULT = "result";
   public static final String ELEMENT_LINK = "link";
   public static final String ELEMENT_COLLECTION = "collection";
   public static final String ELEMENT_ASSOCIATION = "association";
   public static final String ELEMENT_MEMBER_UNI = "elem";
   public static final String ELEMENT_MEMBER_BIN = "assoc";
   public static final String ELEMENT_DOMAIN = "domain";
   public static final String ELEMENT_RANGE = "range";
   public static final String ELEMENT_OID_UNI = "oid";
   public static final String ELEMENT_OID_BIN = "binoid";
   public static final String ELEMENT_INTEGER = "integer";
   public static final String ELEMENT_REAL = "real";
   public static final String ELEMENT_BOOLEAN = "boolean";
   public static final String ELEMENT_STRING = "string";
   // public static final String ELEMENT_TEXT = "text";
   public static final String ELEMENT_DATE = "date";
   public static final String ELEMENT_URL = "url";
   public static final String ELEMENT_MIME = "mime";
   public static final String ELEMENT_PHOTOFILE = "photofile";

   // attribute names from Beat's dtd
   public static final String ATTRIBUTE_NAME = "name";
   public static final String ATTRIBUTE_ID = "id";
   public static final String ATTRIBUTE_OID = "oid";
   public static final String ATTRIBUTE_TYPE = "type";
   public static final String ATTRIBUTE_INV = "inv";
   public static final String ATTRIBUTE_MEMBERTYPE = "membertype";
   public static final String ATTRIBUTE_LABEL = "label";
   public static final String ATTRIBUTE_FROM = "from";
   public static final String ATTRIBUTE_TO = "to";
   public static final String ATTRIBUTE_DOMAIN_MAX = "domainMax";
   public static final String ATTRIBUTE_DOMAIN_MIN = "domainMin";
   public static final String ATTRIBUTE_RANGE_MAX = "rangeMax";
   public static final String ATTRIBUTE_RANGE_MIN = "rangeMin";

   // values from Beat's dts
   public static final String VALUE_NULL = "null";
   public static final String VALUE_TRUE = "true";
   public static final String VALUE_FALSE = "false";

   // renamed elements for cmserver
   public static final String ELEMENT_WEBOBJECT = "webobject";
   public static final String ELEMENT_ATTRIBUTE = "property";
   public static final String ELEMENT_TEXT = "string";
   public static final String ELEMENT_MIXED = "mixed";
   public static final String ATTRIBUTE_FUNCTION = "function";
   public static final String ATTRIBUTE_STAMP = "stamp";

   // element to indicate an error
   public static final String ELEMENT_ERROR = "error";

   // element to list the components of a container object
   public static final String ELEMENT_COMPONENTS = "components";

   // attribute/value names for cmcontent elements
   public static final String VALUE_CONTENT = "content";
   public static final String VALUE_SPECIAL = "special";
   public static final String VALUE_IMAGE = "image";
   public static final String VALUE_ALTERNATE = "alternate";
   public static final String VALUE_TITLE = "title";
   public static final String VALUE_PATH = "path";

   // xsl tagnames
   public static final String ELEMENT_XSLSTYLESHEET = "stylesheet";
   public static final String ELEMENT_XSLTEMPLATE = "template";
   public static final String ELEMENT_XSLOUTPUT = "output";
   public static final String ELEMENT_XSLIMPORT = "import";
   public static final String ELEMENT_XSLVARIABLE = "variable";
   public static final String ELEMENT_XSLAPPLYTEMPLATES = "apply-templates";
   public static final String ATTRIBUTE_XSLVERSION = "version";
   public static final String ATTRIBUTE_XSLNAMESPACE = "xsl";
   public static final String ATTRIBUTE_XSLMATCH = "match";
   public static final String ATTRIBUTE_XSLSELECT = "select";
   public static final String ATTRIBUTE_XSLMODE = "mode";
   public static final String ATTRIBUTE_XSLMETHOD = "method";
   public static final String ATTRIBUTE_XSLOMITDECL = "omit-xml-declaration";
   public static final String ATTRIBUTE_XSLINDENT = "indent";
   public static final String ATTRIBUTE_XSLHREF = "href";
   public static final String ATTRIBUTE_XSLNAME = "name";
   public static final String ATTRIBUTE_XSLENCODING = "encoding";
   public static final String ATTRIBUTE_XSLDTPUBLIC = "doctype-public";
   public static final String ATTRIBUTE_XSLDTSYSTEM = "doctype-system";
   public static final String VALUE_XSLNAMESPACE = "http://www.w3.org/1999/XSL/Transform";
   public static final String VALUE_XSLVERSION = "1.0";
   public static final String VALUE_XSLYES = "yes";

   public static final String UPDATE_DELIMETER = "@";

}