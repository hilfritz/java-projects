<?xml version="1.0"?>
<xsl:stylesheet version="1.0"
	xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
	xmlns:fo="http://www.w3.org/1999/XSL/Format">
<xsl:variable name="sQuotes">"</xsl:variable>
<xsl:variable name="sComma">,</xsl:variable>
<xsl:variable name="VQuotes">""</xsl:variable>
<xsl:variable name="INTERNAL_FLAG_VALUE">ITPT2_INTERNAL_FLAG</xsl:variable>
<xsl:output method="text" omit-xml-declaration="yes" indent="no"/>
<xsl:template match="/">RD_NUM,EXPRSWY_ALLW_NUM,ALLW_STR_TM,ALLW_END_TM,DAY_WK_CD,ACTIVE_IND,DEACTV_DT,EXPRSWY_DIRCTN_CD,EXPRSWY_DIRCTN_DESC,TM_IND,SVC_DEPT_NUM,RD_NAM,DAY_WK_DESC
<xsl:for-each select="//expresswayWorkAllowancesList/expresswayWorkAllowancesModel">
	<xsl:variable name="cRD_NUM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="RD_NUM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cEXPRSWY_ALLW_NUM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="EXPRSWY_ALLW_NUM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cALLW_STR_TM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="ALLW_STR_TM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cALLW_END_TM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="ALLW_END_TM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cDAY_WK_CD">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="DAY_WK_CD" />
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
	<xsl:variable name="cDEACTV_DT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="DEACTV_DT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cEXPRSWY_DIRCTN_CD">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="EXPRSWY_DIRCTN_CD" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cEXPRSWY_DIRCTN_DESC">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="EXPRSWY_DIRCTN_DESC" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cTM_IND">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="TM_IND" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cSVC_DEPT_NUM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="SVC_DEPT_NUM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cRD_NAM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="RD_NAM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cDAY_WK_DESC">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="DAY_WK_DESC" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:value-of
		select="concat(
$sQuotes, $INTERNAL_FLAG_VALUE, $sQuotes, $sComma, 
$cRD_NUM, $sComma, 
$cEXPRSWY_ALLW_NUM, $sComma, 
$sQuotes, $cALLW_STR_TM, $sQuotes, $sComma, 
$sQuotes, $cALLW_END_TM, $sQuotes, $sComma, 
$sQuotes, $cDAY_WK_CD, $sQuotes, $sComma, 
$cACTIVE_IND, $sComma, 
$sQuotes, $cDEACTV_DT, $sQuotes, $sComma, 
$sQuotes, $cEXPRSWY_DIRCTN_CD, $sQuotes, $sComma, 
$sQuotes, $cEXPRSWY_DIRCTN_DESC, $sQuotes, $sComma, 
$sQuotes, $cTM_IND, $sQuotes, $sComma, 
$cSVC_DEPT_NUM, $sComma, 
$sQuotes, $cRD_NAM, $sQuotes, $sComma, 
$sQuotes, $cDAY_WK_DESC, $sQuotes
)" />
	<xsl:if test="not(position() = last())">
		<xsl:text>&#xa;</xsl:text>
	</xsl:if>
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