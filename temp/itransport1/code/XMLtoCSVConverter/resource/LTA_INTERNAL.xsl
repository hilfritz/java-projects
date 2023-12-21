<?xml version="1.0"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:fo="http://www.w3.org/1999/XSL/Format" >
<xsl:variable name="sQuotes">"</xsl:variable>
<xsl:variable name="sComma">,</xsl:variable>
<xsl:variable name="VQuotes">""</xsl:variable>
<xsl:variable name="INTERNAL_FLAG_VALUE">ITPT2_INTERNAL_FLAG</xsl:variable>
<xsl:output method="text" omit-xml-declaration="yes" indent="no"/>
<xsl:template match="/">TRNCHNG_APPL_NBR,APPLCNT_NAME,APPLCNT_DESGN,APPLCNT_TEL_NBR,APPLCNT_PAGER_NBR,SVC_DEPT_NAME,CONT_NAME,CONT_TEL_NBR,OPENING_DESC,ROAD_NAME,LOC_DESC,EST_START_DATE,EST_END_DATE
<xsl:for-each select="//ltaInternalList/LTAInternal">
	<xsl:variable name="cTRNCHNG_APPL_NBR">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="TRNCHNG_APPL_NBR" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cAPPLCNT_NAME">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="APPLCNT_NAME" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cAPPLCNT_DESGN">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="APPLCNT_DESGN" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cAPPLCNT_TEL_NBR">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="APPLCNT_TEL_NBR" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cAPPLCNT_PAGER_NBR">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="APPLCNT_PAGER_NBR" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cSVC_DEPT_NAME">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="SVC_DEPT_NAME" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cCONT_NAME">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="CONT_NAME" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cCONT_TEL_NBR">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="CONT_TEL_NBR" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cOPENING_DESC">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="OPENING_DESC" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cROAD_NAME">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="ROAD_NAME" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cLOC_DESC">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="LOC_DESC" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cEST_START_DATE">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="EST_START_DATE" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cEST_END_DATE">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="EST_END_DATE" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:value-of
		select="concat(
$sQuotes, $INTERNAL_FLAG_VALUE, $sQuotes, $sComma, 
$sQuotes, $cTRNCHNG_APPL_NBR, $sQuotes, $sComma, 
$sQuotes, $cAPPLCNT_NAME, $sQuotes, $sComma, 
$sQuotes, $cAPPLCNT_DESGN, $sQuotes, $sComma, 
$sQuotes, $cAPPLCNT_TEL_NBR, $sQuotes, $sComma, 
$sQuotes, $cAPPLCNT_PAGER_NBR, $sQuotes, $sComma, 
$sQuotes, $cSVC_DEPT_NAME, $sQuotes, $sComma, 
$sQuotes, $cCONT_NAME, $sQuotes, $sComma, 
$sQuotes, $cCONT_TEL_NBR, $sQuotes, $sComma, 
$sQuotes, $cOPENING_DESC, $sQuotes, $sComma, 
$sQuotes, $cROAD_NAME, $sQuotes, $sComma, 
$sQuotes, $cLOC_DESC, $sQuotes, $sComma, 
$sQuotes, $cEST_START_DATE, $sQuotes, $sComma, 
$sQuotes, $cEST_END_DATE, $sQuotes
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