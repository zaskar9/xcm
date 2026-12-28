<?xml version="1.0" encoding="UTF-8" ?> 
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">

	<xsl:output method="html" omit-xml-declaration="yes" indent="yes" />

	<xsl:template match="/webobject">
		<html>
			<head>
				<title>Generated Page by CMS-GENERIC-HTML.XSL</title>
				<style type="text/css">
					<xsl:comment>
						td.name { background-color: #dddddd; width: 20% } 
						td.content { background-color: #eeeeee } 
					//</xsl:comment> 
				</style>
        		<table width="100%" border="0" cellpadding="3" cellspacing="3" align="center">
        			<tr>
        				<td class="name">oid</td>
        				<td class="content"><xsl:value-of select="@oid" /></td>
        			</tr>
        			<tr>
        				<td class="name">type</td>
        				<td class="content"><xsl:value-of select="@type" /></td>
        			</tr>
        			<xsl:for-each select="property">
        				<tr>
        					<td class="name"><xsl:value-of select="@name" /></td>
        					<td class="content"><xsl:apply-templates /></td>
        				</tr>
        			</xsl:for-each>
        			<tr>
        				<td class="name">components</td>
        				<td class="content"><xsl:apply-templates select="components" /></td>
        			</tr>
        		</table>
			</head>
			<body>
			</body>
		</html>
	</xsl:template>

	<xsl:template match="webobject">
		<table width="100%" border="0" cellpadding="3" cellspacing="3" align="center">
			<tr>
				<td class="name">oid</td>
				<td class="content"><xsl:value-of select="@oid" /></td>
			</tr>
			<tr>
				<td class="name">type</td>
				<td class="content"><xsl:value-of select="@type" /></td>
			</tr>
			<xsl:for-each select="property">
				<tr>
					<td class="name"><xsl:value-of select="@name" /></td>
					<td class="content"><xsl:apply-templates /></td>
				</tr>
			</xsl:for-each>
			<tr>
				<td class="name">components</td>
				<td class="content"><xsl:apply-templates select="components" /></td>
			</tr>
		</table>
	</xsl:template>

	<xsl:template match="collection">
		<table width="100%" border="0" cellpadding="3" cellspacing="3" align="center">
			<tr>
				<td class="name">oid</td>
				<td class="content"><xsl:value-of select="@oid" /></td>
			</tr>
			<tr>
				<td class="name">membertype</td>
				<td class="content"><xsl:value-of select="@membertype" /></td>
			</tr>
			<tr>
				<td class="name">webobjects</td>
				<td class="content">
					<xsl:for-each select="oid">
						<xsl:value-of select="@name" /><br />
					</xsl:for-each>
				</td>
			</tr>
		</table>
	</xsl:template>

	<xsl:template match="bold">
		<b><xsl:apply-templates /></b>
	</xsl:template>

	<xsl:template match="italic">
		<i><xsl:apply-templates /></i>
	</xsl:template>

	<xsl:template match="underline">
		<u><xsl:apply-templates /></u>
	</xsl:template>

	<xsl:template match="linebreak">
		<br />
	</xsl:template>

	<xsl:template match="table">
		<table border="0" cellpadding="3" cellspacing="3">
			<xsl:apply-templates />
		</table>
	</xsl:template>

	<xsl:template match="row">
		<tr><xsl:apply-templates /></tr>
	</xsl:template>

	<xsl:template match="cell">
		<td><xsl:apply-templates /></td>
	</xsl:template>

	<xsl:template match="title">
		<xsl:choose>
			<xsl:when test="@level=1">
				<h1><xsl:apply-templates /></h1>
			</xsl:when>
			<xsl:otherwise>
				<xsl:choose>
					<xsl:when test="@level=2">
						<h2><xsl:apply-templates /></h2>
					</xsl:when>
					<xsl:otherwise>
						<xsl:choose>
							<xsl:when test="@level=3">
								<h3><xsl:apply-templates /></h3>
							</xsl:when>
							<xsl:otherwise>
								<p><xsl:apply-templates /></p>
							</xsl:otherwise>
						</xsl:choose>
					</xsl:otherwise>
				</xsl:choose>
			</xsl:otherwise>
		</xsl:choose>
	</xsl:template>

</xsl:stylesheet>