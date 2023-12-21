<?xml version="1.0"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:fo="http://www.w3.org/1999/XSL/Format" >
<xsl:variable name="sQuotes">"</xsl:variable>
<xsl:variable name="sComma">,</xsl:variable>
<xsl:variable name="VQuotes">""</xsl:variable>
<xsl:variable name="INTERNAL_FLAG_VALUE">ITPT2_INTERNAL_FLAG</xsl:variable>
<xsl:output method="text" omit-xml-declaration="yes" indent="no"/>
<xsl:template match="/">COORDINATE_ID,EVENT_LOG_SHEET,COORDINATE_SEQ_NO,X,Y,LENGTH
<xsl:for-each select="//ROAD_REAL_TIME_INCIDENT_COORD_header/ROAD_REAL_TIME_INCIDENT_COORD">
	<xsl:variable name="cCOORDINATE_ID">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="COORDINATE_ID" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cEVENT_LOG_SHEET">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="EVENT_LOG_SHEET" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cCOORDINATE_SEQ_NO">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="COORDINATE_SEQ_NO" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cX">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="X" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cY">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="Y" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cLENGTH">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="LENGTH" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:value-of
		select="concat(
$sQuotes, $INTERNAL_FLAG_VALUE, $sQuotes, $sComma, 
$cCOORDINATE_ID, $sComma, 
$cEVENT_LOG_SHEET, $sComma, 
$cCOORDINATE_SEQ_NO, $sComma, 
$cX, $sComma, 
$cY, $sComma, 
$cLENGTH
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