<?xml version="1.0" encoding="UTF-8" ?> 
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">

	<xsl:output method="html" omit-xml-declaration="yes" indent="yes" />

	<xsl:param name="target-url" />

	<xsl:template match="/webobject[@type='cmcontainer']" priority="1">
		<html>
			<head>
				<title><xsl:value-of select="property[@name='title']/string" /></title>
				<style type="text/css">
					<xsl:comment>
						h1 { color: #000077; font-family: Helvetica, Verdana, Arial; font-size: 20pt; 
							font-style: normal; font-weight: bold; text-indent: 0; word-spacing: 0; 
							text-align: Left; margin-left: 0; margin-right: 0; margin-top: 18; margin-bottom: 9 } 
						h2 { color: #000077; font-family: Helvetica, Verdana, Arial; font-size: 16pt; 
							font-style: normal; font-weight: bold; text-indent: 0; word-spacing: 0; 
							text-align: Left; margin-left: 0; margin-right: 0; margin-top: 9; margin-bottom: 6 } 
						h3 { color: #000077; font-family: Helvetica, Verdana, Arial; font-size: 12pt; 
							font-style: normal; font-weight: bold; text-indent: 0; word-spacing: 0; text-align: Left; 
							margin-left: 0; margin-right: 0; margin-top: 6; margin-bottom: 3 } 
						p { text-align: Justify; margin-left: 0; margin-right: 0; margin-top: 3; margin-bottom: 3 } 
					//</xsl:comment> 
				</style>
				<meta http-equiv="pragma" content="no-cache" />
  			</head>
			<body bgcolor="#FFFFFF">
				<form method="post">
					<xsl:attribute name="action">
						<xsl:value-of select="$target-url" />
					</xsl:attribute>
					<input type="hidden" name="update" value="true" /> 
					<table bgcolor="#CCCCCC" width="100%" border="0" cellpadding="3" cellspacing="3" align="center">
					<tr>
						<td>
							<h2><xsl:value-of select="property[@name='name']" /></h2>
							Page Title<br />
							<input type="text" size="90">
								<xsl:attribute name="name">
									<xsl:value-of select="@oid" /><xsl:text>@title</xsl:text>
								</xsl:attribute>
								<xsl:attribute name="value">
									<xsl:value-of select="property[@name='title']" /> 
								</xsl:attribute>
							</input>
						</td>
					</tr>
	 				<xsl:for-each select="components/webobject">
						<tr>
							<td>
								<xsl:apply-templates select="." />
							</td>
						</tr>
						<tr height="2" />
					</xsl:for-each>
					</table>
					<br />
					<div align="center">
						<input type="submit" value="Apply" /> 
						<input type="reset" value="Reset" /> 
					</div>
					<br /> 
  				</form>
  			</body>
  		</html>
	</xsl:template>

	<xsl:template match="webobject[@type='cmpicture']">
		<table bgcolor="#AAAAAA" width="100%" border="0" cellpadding="3" cellspacing="3" align="center">
		<tr>
			<td>
				<h2><xsl:value-of select="property[@name='name']/string" /></h2>
				Image Source<br /> 
				<input type="text" size="90">
					<xsl:attribute name="name">
						<xsl:value-of select="@oid" /><xsl:text>@image</xsl:text> 
					</xsl:attribute>
					<xsl:attribute name="value">
						<xsl:value-of select="property[@name='image']/string" />
					</xsl:attribute>
				</input>
				<br />
				Image Border<br />
				<input type="text" size="90">
					<xsl:attribute name="name">
						<xsl:value-of select="@oid" /><xsl:text>@border</xsl:text> 
  					</xsl:attribute>
					<xsl:attribute name="value">
						<xsl:value-of select="property[@name='border']/integer" /> 
					</xsl:attribute>
				</input>
				<br />
				Image Width<br />
				<input type="text" size="90">
					<xsl:attribute name="name">
						<xsl:value-of select="@oid" /><xsl:text>@width</xsl:text> 
  					</xsl:attribute>
					<xsl:attribute name="value">
						<xsl:value-of select="property[@name='width']/integer" /> 
					</xsl:attribute>
				</input>
				<br />
				Image Height<br />
				<input type="text" size="90">
					<xsl:attribute name="name">
						<xsl:value-of select="@oid" /><xsl:text>@height</xsl:text> 
  					</xsl:attribute>
					<xsl:attribute name="value">
						<xsl:value-of select="property[@name='height']/integer" /> 
					</xsl:attribute>
				</input>
				<br />
				Alternate Text<br /> 
				<input type="text" size="90">
					<xsl:attribute name="name">
						<xsl:value-of select="@oid" /><xsl:text>@alternate</xsl:text> 
					</xsl:attribute>
					<xsl:attribute name="value">
						<xsl:value-of select="property[@name='alternate']/string" /> 
					</xsl:attribute>
				</input>
  				<br />
  			</td>
		</tr>
		</table>
	</xsl:template>

	<xsl:template match="webobject[@type='cmurl']" >
		<table bgcolor="#AAAAAA" width="100%" border="0" cellpadding="3" cellspacing="3" align="center">
		<tr>
			<td>
				<h2><xsl:value-of select="property[@name='name']/string" /></h2>
				Reference<br /> 
				<input type="text" size="90">
					<xsl:attribute name="name">
						<xsl:value-of select="@oid" /><xsl:text>@reference</xsl:text> 
					</xsl:attribute>
					<xsl:attribute name="value">
						<xsl:value-of select="property[@name='reference']/string" />
					</xsl:attribute>
				</input>
				<br />
			</td>
		</tr>
		</table>
	</xsl:template>

	<xsl:template match="webobject[@type='cmlink']" >
		<table bgcolor="#BBBBBB" width="100%" border="0" cellpadding="3" cellspacing="3" align="center">
		<tr>
			<td>
				<h2><xsl:value-of select="property[@name='name']/string" /></h2>
			</td>
		</tr>
		<tr height="2" />
		<tr>
			<td>
				<xsl:apply-templates select="property[@name='resource']" />
			</td>
		</tr>
		<tr height="2" />
		<tr>
			<td>
				<xsl:apply-templates select="property[@name='target']" />
			</td>
		</tr>
		</table>
	</xsl:template>

	<xsl:template match="webobject[@type='cmcontainer']">
		<table bgcolor="#CCCCCC" width="100%" border="0" cellpadding="3" cellspacing="3" align="center">
		<tr>
			<td>
				<h2><xsl:value-of select="property[@name='name']" /></h2>
				Collection Title<br /> 
				<input type="text" name="title" size="90">
					<xsl:attribute name="name">
						<xsl:value-of select="@oid" /><xsl:text>@title</xsl:text> 
					</xsl:attribute>
					<xsl:attribute name="value">
						<xsl:value-of select="property[@name='title']/string" /> 
					</xsl:attribute>
				</input>
				<br />
			</td>
		</tr>
		<xsl:for-each select="components/webobject">
			<tr>
				<td>
					<xsl:apply-templates select="." />
				</td>
			</tr>
			<tr height="2" />
		</xsl:for-each>
		</table>
	</xsl:template>

	<xsl:template match="webobject[@type='cmmixed']">
		<table bgcolor="#AAAAAA" width="100%" border="0" cellpadding="3" cellspacing="3" align="center">
		<tr>
			<td>
				<h2><xsl:value-of select="property[@name='name']/string" /></h2>
  				Mixed Title<br /> 
				<input type="text" size="90">
					<xsl:attribute name="name">
						<xsl:value-of select="@oid" /><xsl:text>@title</xsl:text> 
					</xsl:attribute>
					<xsl:attribute name="value">
						<xsl:value-of select="property[@name='title']/string" /> 
					</xsl:attribute>
				</input>
				<br />
				Mixed Content<br /> 
				<textarea rows="18" cols="69">
					<xsl:attribute name="name">
						<xsl:value-of select="@oid" /><xsl:text>@content</xsl:text> 
					</xsl:attribute>
					<xsl:apply-templates select="property[@name='content']" /> 
				</textarea>
				<br />
			</td>
		</tr>
		</table>
	</xsl:template>

	<xsl:template match="webobject[@type='cmtext']">
		<table bgcolor="#AAAAAA" width="100%" border="0" cellpadding="3" cellspacing="3" align="center">
		<tr>
			<td>
				<h2><xsl:value-of select="property[@name='name']/string" /></h2>
  				Text Title<br /> 
				<input type="text" size="90">
					<xsl:attribute name="name">
						<xsl:value-of select="@oid" /><xsl:text>@title</xsl:text> 
					</xsl:attribute>
					<xsl:attribute name="value">
						<xsl:value-of select="property[@name='title']/string" /> 
					</xsl:attribute>
				</input>
				<br />
				Text Content<br /> 
				<input type="text" size="90">
					<xsl:attribute name="name">
						<xsl:value-of select="@oid" /><xsl:text>@content</xsl:text> 
					</xsl:attribute>
					<xsl:attribute name="value">
						<xsl:apply-templates select="property[@name='content']" /> 
					</xsl:attribute>
				</input>
				<br /> 
			</td>
		</tr>
		</table>
	</xsl:template>

	<xsl:template match="webobject">
	</xsl:template>

</xsl:stylesheet>