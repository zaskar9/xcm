<?xml version="1.0" encoding="UTF-8" ?>

<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">

<xsl:import href="http://localhost/stylesheet/cms-generic-html.xsl" />
<xsl:output omit-xml-declaration="yes" indent="yes" encoding="UTF-8" doctype-public="-//W3C//DTD XHTML 1.0 Transitional//EN" doctype-system="http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd" /> 

<xsl:variable name="timestamp">Sat Feb 10 15:08:46 GMT+01:00 2001</xsl:variable> 
<xsl:variable name="picturepath">http://localhost/pictures/</xsl:variable> 
<xsl:variable name="stylesheetpath">http://localhost/stylesheet/</xsl:variable> 

<xsl:template match="/">
	<xsl:apply-templates select="/webobject" /> 
</xsl:template>

<!-- template for the toplevel container -->
<xsl:template match="/webobject[@type='cmcontainer' and @function='page']">
	<html>
		<head>
			<title>
				<xsl:choose>
					<xsl:when test="property[@name='title']/string">
						GlobIS - <xsl:value-of select="property[@name='title']/string" />
					</xsl:when>
					<xsl:otherwise>
						GlobIS
					</xsl:otherwise>
				</xsl:choose>
			</title>
			<link rel="stylesheet">
				<xsl:attribute name="href"><xsl:value-of select="$stylesheetpath" />globisweb.css</xsl:attribute>
			</link>
		</head>
		<body>
		<center>
		<table width="720" cellpadding="0" cellspacing="0" border="0">
			<tr>
				<td width="720" height="1">
	  				<img width="720" height="1" border="0">
						<xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute>
					</img>
				</td>
			</tr>
			<tr valign="top">
				<td align="left"><xsl:apply-templates select="components/webobject[@name='GlobISLogo']" /></td>
			</tr>
			<tr>
				<td class="frame">
					<h3 class="frame" align="right">
						<xsl:apply-templates select="components/webobject[@name='GlobISSlogan']" />
					</h3>
				</td>
			</tr>
		</table>
		<table width="720" cellpadding="0" cellspacing="0" border="0">
			<tr>
				<td width="720" height="1" colspan="3">
	  				<img width="720" height="1" border="0">
						<xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute>
					</img>
				</td>
			</tr>
			<tr height="10">
	  			<td height="10" colspan="3">
  					<img width="1" height="10" border="0">
						<xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute>
					</img>
  				</td>
			</tr>
			<tr>
				<td valign="top"><xsl:apply-templates select="components/webobject[@type='cmnavigation']" /></td>
   				<td width="10" height="1">
					<img width="10" height="1" border="0">
						<xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute>
					</img>
				</td>
				<td valign="top"><xsl:apply-templates select="components/webobject[@type='cmcontainer']" /></td>
			</tr>
		</table>
		</center>
		</body>
	</html>
</xsl:template>

<!-- template for a picture object -->
<xsl:template match="webobject[@type='cmpicture']">
	<img>
		<xsl:attribute name="src"><xsl:value-of select="property[@name='image']" /></xsl:attribute>
		<xsl:if test="property[@name='border']">
			<xsl:attribute name="border"><xsl:value-of select="property[@name='border']" /></xsl:attribute>
		</xsl:if>
		<xsl:if test="property[@name='width']">
			<xsl:attribute name="width"><xsl:value-of select="property[@name='width']" /></xsl:attribute>
		</xsl:if>
		<xsl:if test="property[@name='height']">
			<xsl:attribute name="width"><xsl:value-of select="property[@name='height']" /></xsl:attribute>
		</xsl:if>
		<xsl:if test="property[@name='alternate']">
			<xsl:attribute name="alt"><xsl:value-of select="property[@name='alternate']" /></xsl:attribute>
		</xsl:if>
	</img>
</xsl:template>

<!-- template for a navigation object -->
<xsl:template match="webobject[@type='cmnavigation']">
	<table width="220" border="0" cellpadding="0" cellspacing="0">
		<xsl:comment>spacer row</xsl:comment>
		<tr>
  			<td width="1" height="1">
  				<img width="1" height="1" border="0">
					<xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute>
				</img>
  			</td>
  			<td width="5" height="1">
  				<img width="5" height="1" border="0">
					<xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute>
				</img>
  			</td>
  			<td width="208" height="1">
  				<img width="208" height="1" border="0">
					<xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute>
				</img>
  			</td>
  			<td width="5" height="1">
  				<img width="5" height="1" border="0">
					<xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute>
				</img>
  			</td>
  			<td width="1" height="1">
  				<img width="1" height="1" border="0">
					<xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute>
				</img>
  			</td>
		</tr>
		<tr>
			<td class="frame" colspan="5" align="left">
				<h3 class="frame"><xsl:value-of select="property[@name='title']" /></h3>
			</td>
		</tr>
		<tr>
			<td class="frame" width="1">
  				<img width="1" height="1" border="0">
					<xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute>
				</img>
			</td>
			<td class="content" width="5">
  				<img width="5" height="1" border="0">
					<xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute>
				</img>
			</td>
			<td class="content" width="208">
				<xsl:apply-templates select="components" mode="link" />
			</td>
			<td class="content" width="5">
  				<img width="5" height="1" border="0">
					<xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute>
				</img>
			</td>
			<td class="frame" width="1">
  				<img width="1" height="1" border="0">
					<xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute>
				</img>
			</td>
		</tr>
		<tr>
			<td class="frame" height="1" colspan="5">
  				<img width="1" height="1" border="0">
					<xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute>
				</img>
			</td>
		</tr>
	</table>
</xsl:template>

<!-- template for a directory to be rendered as a link -->
<xsl:template match="webobject[@type='cmdirectory']" mode="link">
	<table width="100%" border="0" cellpadding="0" cellspacing="0">
	<tr>
		<td>
			<a>
				<xsl:attribute name="href">
					<xsl:value-of select="property[@name='path']/string" />
				</xsl:attribute>
				<xsl:value-of select="property[@name='title']/string" />
			</a>
		</td>
	</tr>
	<xsl:if test="components">
		<tr>
			<td>
				<table border="0" cellpadding="2" cellspacing="1">
				<tr>
           		<td/>
           		<td><xsl:apply-templates select="components" mode="link" /></td>
        		</tr>
        		</table>
        	</td>
		</tr>
	</xsl:if>
	</table>
</xsl:template>

<!-- template fot a text component -->
<xsl:template match="webobject[@type='cmtext']" >
	<xsl:if test="property[@name='title']">
		<h2><xsl:value-of select="property[@name='title']/string" /></h2>
	</xsl:if>
	<xsl:value-of select="property[@name='content']/string" />
</xsl:template>

<!-- template to render a mixed component as a box -->
<xsl:template match="webobject[@type='cmmixed']">
	<table width="490" border="0" cellpadding="0" cellspacing="0">
		<xsl:comment>spacer row</xsl:comment>
		<tr height="5">
  			<td width="1" height="5">
  				<img width="1" height="5" border="0">
					<xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute>
				</img>
  			</td>
  			<td width="5" height="5">
  				<img width="5" height="5" border="0">
					<xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute>
				</img>
  			</td>
  			<td width="478" height="1">
  				<img width="478" height="5" border="0">
					<xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute>
				</img>
  			</td>
  			<td width="5" height="5">
  				<img width="5" height="1" border="0">
					<xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute>
				</img>
  			</td>
  			<td width="1" height="5">
  				<img width="1" height="1" border="0">
					<xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute>
				</img>
  			</td>
		</tr>
		<xsl:comment>title</xsl:comment>
		<tr>
			<td class="frame" colspan="5" align="left"><h2 class="frame"><xsl:value-of select="property[@name='title']" /></h2></td>
		</tr>
		<xsl:comment>content</xsl:comment>
		<tr>
			<td width="1" class="frame">
  				<img width="1" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
  			</td>
			<td width="5" class="content">
  				<img width="5" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
  			</td>
			<td width="478" class="content">
				<p><xsl:apply-templates select="property[@name='content']/mixed" /></p>
			</td>
			<td width="5" class="content">
  				<img width="5" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
  			</td>
			<td width="1" class="frame">
  				<img width="1" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
  			</td>
		</tr>
		<tr>
			<td height="1" class="frame" colspan="5">
  				<img width="1" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
  			</td>
		</tr>
	</table>
</xsl:template>

<!-- template for to render a collection as a list -->
<xsl:template match="webobject[@type='cmcontainer' and @function='collection']" >
	<table width="490" border="0" cellpadding="0" cellspacing="0">
		<tr>
			<td width="490" height="1" colspan="5">
  				<img width="490" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
  			</td>
		</tr>
		<tr>
			<td width="490" class="frame">
				<h1 class="frame"><xsl:apply-templates select="property[@name='title']/string" /></h1>
			</td>
		</tr>
		<tr width="490" height="10">
  			<td height="10" colspan="3">
				<img width="490" height="10" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
			</td>
		</tr>
		<tr width="490" class="content">
			<td>
				<xsl:apply-templates select="components" />
			</td>
		</tr>
   </table>
</xsl:template>

<!-- template for a link component -->
<xsl:template match="webobject[@type='cmlink']">
	<a name="{property[@name='name']/string}">
		<xsl:attribute name="href">
			<xsl:apply-templates select="property[@name='target']" />
		</xsl:attribute>
		<xsl:choose>
		<xsl:when test="property[@name='special']">
			<xsl:apply-templates select="property[@name='special']/mixed" />
		</xsl:when>
		<xsl:otherwise>
			<xsl:choose>
				<xsl:when test="property[@name='resource']">
					<xsl:apply-templates select="property[@name='resource']" />
				</xsl:when>
				<xsl:otherwise>
					<xsl:apply-templates select="property[@name='target']" />
				</xsl:otherwise>
			</xsl:choose>
		</xsl:otherwise>
		</xsl:choose>
	</a>
</xsl:template>

<!-- template for a url component -->
<xsl:template match="webobject[@type='cmurl']">
	<xsl:value-of select="property[@name='reference']/string" />
</xsl:template>

<!-- template for a globisevent component -->
<xsl:template match="webobject[@type='globisevent']">
	<table width="490" border="0" cellpadding="0" cellspacing="0">
		<xsl:comment>spacer row</xsl:comment>
		<tr height="5">
  			<td width="1" height="1">
  				<img width="1" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
  			</td>
  			<td width="5" height="1">
  				<img width="5" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
  			</td>
  			<td width="478" height="1">
  				<img width="478" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
  			</td>
  			<td width="5" height="1">
  				<img width="5" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
  			</td>
  			<td width="1" height="1">
  				<img width="1" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
  			</td>
		</tr>
		<xsl:comment>space before frame</xsl:comment>
		<tr>
  			<td width="1" height="5">
  				<img width="1" height="5" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
  			</td>
		</tr>
		<xsl:comment>title</xsl:comment>
		<tr>
			<td class="frame" colspan="5" align="left"><h2 class="frame"><xsl:value-of select="property[@name='title']" /></h2></td>
		</tr>
		<xsl:comment>mixed content</xsl:comment>
		<tr>
			<td width="1" height="1" class="frame">
  				<img width="1" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
			</td>
			<td width="5" height="1" class="content">
  				<img width="5" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
			</td>
			<td width="478" height="1" class="content">
				<p>
					<xsl:apply-templates select="property[@name='event']/webobject[@type='cmmixed']/property[@name='content']/mixed" />
				</p>
				<p>
					<xsl:for-each select="property[@name='links']/collection/webobject">
						<xsl:apply-templates select="." /><br/>
					</xsl:for-each>
				</p>
			</td>
			<td width="5" height="1" class="content">
  				<img width="5" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
			</td>
			<td width="1" height="1" class="frame">
  				<img width="1" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
			</td>
		</tr>
		<tr>
			<td width="1" height="1" class="frame" colspan="5">
  				<img width="1" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
			</td>
		</tr>
	</table>
</xsl:template>

<!-- template for to render a collection as a table of with three -->
<xsl:template match="webobject[@type='cmcontainer' and @function='collection']" >
	<xsl:variable name="cols">3</xsl:variable>
	<table>
		<xsl:for-each select="components/webobject[position() mod $cols = 1]">
			<tr>
				<xsl:for-each select=".|following-sibling::webobject[position() &lt; $cols]">
					<td width="{100 div $cols}%" align="center" valign="top"><xsl:apply-templates select="." /></td>
				</xsl:for-each>
			</tr>
		</xsl:for-each>
	</table>
</xsl:template>

<!-- template for a summary of a globisperson -->
<xsl:template match="webobject[@type='globisperson']">
	<div align="center">
		<img width="100" height="135">
			<xsl:attribute name="src"><xsl:value-of select="property[@name='picture']/webobject/property[@name='image']" /></xsl:attribute>
			<xsl:if test="property[@name='picture']/webobject/property[@name='border']">
				<xsl:attribute name="border"><xsl:value-of select="property[@name='picture']/webobject/property[@name='border']" /></xsl:attribute>
			</xsl:if>
			<xsl:if test="property[@name='picture']/webobject/property[@name='alternate']">
				<xsl:attribute name="alt"><xsl:value-of select="property[@name='picture']/webobject/property[@name='alternate']" /></xsl:attribute>
			</xsl:if>
		</img>
		<br/>
		<h3><xsl:value-of select="property[@name='title']" /></h3>
	</div>
</xsl:template>

<!-- template to render a globisperson in full detail -->
<xsl:template match="webobject[@type='globisperson']">
	<table width="100%" border="0" cellpadding="0" cellspacing="0">
		<tr>
			<td>
				<xsl:apply-templates select="property[@name='address']/webobject" />
				<xsl:if test="property[@name='mail']/string">
					<p>email: 
						<a>
							<xsl:attribute name="href">
								mailto:<xsl:value-of select="property[@name='mail']/string" />
							</xsl:attribute>
							<xsl:value-of select="property[@name='mail']/string" />
						</a>
					</p>
				</xsl:if>
				<xsl:if test="property[@name='www']/webobject">
					<p>www:
						<xsl:apply-templates select="property[@name='www']/webobject" />
					</p>
				</xsl:if>
			</td>
			<td>
         	<img align="right">
         		<xsl:attribute name="src"><xsl:value-of select="property[@name='picture']/webobject/property[@name='image']" /></xsl:attribute>
         		<xsl:if test="property[@name='picture']/webobject/property[@name='border']">
         			<xsl:attribute name="border"><xsl:value-of select="property[@name='picture']/webobject/property[@name='border']" /></xsl:attribute>
         		</xsl:if>
         		<xsl:if test="property[@name='picture']/webobject/property[@name='alternate']">
         			<xsl:attribute name="alt"><xsl:value-of select="property[@name='picture']/webobject/property[@name='alternate']" /></xsl:attribute>
         		</xsl:if>
         	</img>
			</td>
		</tr>
		<tr>
			<td colspan="2">
				<xsl:apply-templates select="property[@name='cv']/webobject" />
			</td>
		</tr>
		<tr>
			<td colspan="2">
				<xsl:apply-templates select="property[@name='background']/webobject" />
			</td>
		</tr>
	</table>
</xsl:template>

<!-- template to render a cmmixed component as a simple text -->
<xsl:template match="webobject[@type='cmmixed']">
	<h2><xsl:value-of select="property[@name='title']/string" /></h2>
	<p><xsl:apply-templates select="property[@name='content']/mixed" /></p>
</xsl:template>

<!-- template to render the summary of a globis course component -->
<xsl:template match="webobject[@type='globiscourse']">
	<table width="100%" border="0" cellpadding="0" cellspacing="0">
		<xsl:comment>spacer row</xsl:comment>
		<tr height="5">
  			<td width="1" height="1">
  				<img width="1" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
  			</td>
  			<td width="5" height="1">
  				<img width="5" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
  			</td>
  			<td height="1">
  				<img height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
  			</td>
  			<td width="5" height="1">
  				<img width="5" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
  			</td>
  			<td width="1" height="1">
  				<img width="1" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
  			</td>
		</tr>
		<xsl:comment>space before frame</xsl:comment>
		<tr>
  			<td width="1" height="5">
  				<img width="1" height="5" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
  			</td>
		</tr>
		<xsl:comment>title</xsl:comment>
		<tr>
			<td class="frame" colspan="5" align="left"><h2 class="frame"><xsl:value-of select="property[@name='title']" /></h2></td>
		</tr>
		<xsl:comment>content</xsl:comment>
		<tr>
			<td width="1" height="1" class="frame">
  				<img width="1" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
			</td>
			<td width="5" height="1" class="content">
  				<img width="5" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
			</td>
			<td width="478" height="1" class="content">
				<p><xsl:apply-templates select="property[@name='course']/webobject/property[@name='content']" /></p>
         	<p>
         		<xsl:for-each select="property[@name='links']/collection/webobject">
         			<xsl:apply-templates select="." />
         			<xsl:if test="position() != last()">
         				<xsl:text> : </xsl:text>
         			</xsl:if>
         		</xsl:for-each>
         	</p>
			</td>
			<td width="5" height="1" class="content">
  				<img width="5" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
			</td>
			<td width="1" height="1" class="frame">
  				<img width="1" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
			</td>
		</tr>
		<tr>
			<td width="1" height="1" class="frame" colspan="5">
  				<img width="1" height="1" border="0"><xsl:attribute name="src"><xsl:value-of select="$picturepath" />spacer.gif</xsl:attribute></img>
			</td>
		</tr>
	</table>
</xsl:template>

<!-- template to render the schedule of a course -->
<xsl:template match="webobject[@type='globiscourse']">
	<table width="100%" border="1" cellpadding="3" cellspacing="3">
		<tr>
			<th>Week</th>
			<th>Date</th>
			<th>Lecture</th>
			<th>Handout</th>
		</tr>
		<xsl:for-each select="components/webobject[@type='globislecture']">
			<xsl:sort select="property[@name='date']/date" order="ascending" />
			<tr>
				<td><xsl:value-of select="property[@name='week']/string" /></td>
				<td><xsl:value-of select="property[@name='date']/date" /></td>
				<td><xsl:apply-templates select="property[@name='lecture']/webobject" /></td>
				<td><xsl:apply-templates select="property[@name='handout']/webobject" /></td>
			</tr>	
		</xsl:for-each>
	</table>
</xsl:template>

</xsl:stylesheet>