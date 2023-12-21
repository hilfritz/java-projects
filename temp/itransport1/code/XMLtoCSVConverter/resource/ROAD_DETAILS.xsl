<?xml version="1.0"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:fo="http://www.w3.org/1999/XSL/Format" >
<xsl:variable name="sQuotes">"</xsl:variable>
<xsl:variable name="sComma">,</xsl:variable>
<xsl:variable name="VQuotes">""</xsl:variable>
<xsl:variable name="INTERNAL_FLAG_VALUE">ITPT2_INTERNAL_FLAG</xsl:variable>
<xsl:output method="text" omit-xml-declaration="yes" indent="no"/>
<xsl:template match="/">RD_NAM,RD_CD,RD_CATG_CD,EXPRSWY_IND,CRT_USRID_NUM,EXPRSWY_MAIN_RD_IND,ZONE_CATG_CD,ACTIVE_IND
<xsl:for-each select="//roadDetailList/roadDetailModel">
	<xsl:variable name="cRD_NAM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="RD_NAM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cRD_CD">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="RD_CD" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cRD_CATG_CD">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="RD_CATG_CD" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cEXPRSWY_IND">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="EXPRSWY_IND" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cCRT_USRID_NUM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="CRT_USRID_NUM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cEXPRSWY_MAIN_RD_IND">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="EXPRSWY_MAIN_RD_IND" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cZONE_CATG_CD">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="ZONE_CATG_CD" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cACTIVE_IND">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="ACTIVE_IND" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:value-of
		select="concat(
$sQuotes, $INTERNAL_FLAG_VALUE, $sQuotes, $sComma, 
$sQuotes, $cRD_NAM, $sQuotes, $sComma, 
$sQuotes, $cRD_CD, $sQuotes, $sComma, 
$sQuotes, $cRD_CATG_CD, $sQuotes, $sComma, 
$sQuotes, $cEXPRSWY_IND, $sQuotes, $sComma, 
$sQuotes, $cCRT_USRID_NUM, $sQuotes, $sComma, 
$sQuotes, $cEXPRSWY_MAIN_RD_IND, $sQuotes, $sComma, 
$sQuotes, $cZONE_CATG_CD, $sQuotes, $sComma, 
$cACTIVE_IND
)" />
<xsl:if test="not(position() = last())"><xsl:text>&#xa;</xsl:text></xsl:if>
</xsl:for-each>
</xsl:template>
<xsl:template name="string-replace-all">
	<xsl:param name="text" />
	<xsl:param name="replace" />
	<xsl:param name="by" />
	<xsl:choose>
		<xsl:when test="contains($text, $replace)">
			<xsl:value-of select="substring-before($text,$replace)" />
			<xsl:value-of select="$by" />
			<xsl:call-template name="string-replace-all">
				<xsl:with-param name="text"
					select="substring-after($text,$replace)" />
				<xsl:with-param name="replace" select="$replace" />
				<xsl:with-param name="by" select="$by" />
			</xsl:call-template>
		</xsl:when>
		<xsl:otherwise>
			<xsl:value-of select="$text" />
		</xsl:otherwise>
	</xsl:choose>
</xsl:template>
</xsl:stylesheet>