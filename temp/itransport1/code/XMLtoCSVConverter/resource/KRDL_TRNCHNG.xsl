<?xml version="1.0"?>
<xsl:stylesheet version="2.0"
	xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
	xmlns:fo="http://www.w3.org/1999/XSL/Format">
<xsl:variable name="sQuotes">"</xsl:variable>
<xsl:variable name="sComma">,</xsl:variable>
<xsl:variable name="VQuotes">""</xsl:variable>
<xsl:variable name="INTERNAL_FLAG_VALUE">ITPT2_INTERNAL_FLAG</xsl:variable>
<xsl:output method="text" omit-xml-declaration="yes" indent="no"/>
<xsl:template match="/">INTERNAL_FLAG,TRNCHNG_APPL_NBR,LOCATN_NBR,EMERG_IND,SVC_DEPT_NAME,BUSINESS_NAME,OPENING_DESC,APPLCNT_NAME,APPLCNT_DESGN,DIV_NAME,RECD_DATE,APPRV_DATE,APPRV_OFF_REM,APPL_STATUS,PE_REGR_NBR,COVER_DEPTH_IND,SITE_SUP_NAME,LOC_DESC,EST_START_DATE,EST_END_DATE,ROAD_NAME,APPLCNT_TEL_NBR,APPLCNT_TEL_EXTEN,APPLCNT_PAGER_NBR,APPLCNT_FAX_NBR
<xsl:for-each select="//krdlTrenchList/KRDLTrenchModel">
	<xsl:variable name="cTRNCHNG_APPL_NBR">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="TRNCHNG_APPL_NBR" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cLOCATN_NBR">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="LOCATN_NBR" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cEMERG_IND">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="EMERG_IND" />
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
	<xsl:variable name="cBUSINESS_NAME">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="BUSINESS_NAME" />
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
	<xsl:variable name="cDIV_NAME">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="DIV_NAME" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cRECD_DATE">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="RECD_DATE" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cAPPRV_DATE">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="APPRV_DATE" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cAPPRV_OFF_REM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="APPRV_OFF_REM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cAPPL_STATUS">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="APPL_STATUS" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cPE_REGR_NBR">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="PE_REGR_NBR" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cCOVER_DEPTH_IND">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="COVER_DEPTH_IND" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cSITE_SUP_NAME">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="SITE_SUP_NAME" />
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
	<xsl:variable name="cROAD_NAME">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="ROAD_NAME" />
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
	<xsl:variable name="cAPPLCNT_TEL_EXTEN">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="APPLCNT_TEL_EXTEN" />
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
	<xsl:variable name="cAPPLCNT_FAX_NBR">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="APPLCNT_FAX_NBR" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>

	<xsl:value-of
		select="concat(
$sQuotes, $INTERNAL_FLAG_VALUE, $sQuotes, $sComma, 
$sQuotes, $cTRNCHNG_APPL_NBR, $sQuotes, $sComma, 
$sQuotes, $cLOCATN_NBR, $sQuotes, $sComma, 
$sQuotes, $cEMERG_IND, $sQuotes, $sComma, 
$sQuotes, $cSVC_DEPT_NAME, $sQuotes, $sComma, 
$sQuotes, $cBUSINESS_NAME, $sQuotes, $sComma, 
$sQuotes, $cOPENING_DESC, $sQuotes, $sComma, 
$sQuotes, $cAPPLCNT_NAME, $sQuotes, $sComma, 
$sQuotes, $cAPPLCNT_DESGN, $sQuotes, $sComma, 
$sQuotes, $cDIV_NAME, $sQuotes, $sComma, 
$sQuotes, $cRECD_DATE, $sQuotes, $sComma, 
$sQuotes, $cAPPRV_DATE, $sQuotes, $sComma, 
$sQuotes, $cAPPRV_OFF_REM, $sQuotes, $sComma, 
$sQuotes, $cAPPL_STATUS, $sQuotes, $sComma, 
$sQuotes, $cPE_REGR_NBR, $sQuotes, $sComma, 
$sQuotes, $cCOVER_DEPTH_IND, $sQuotes, $sComma, 
$sQuotes, $cSITE_SUP_NAME, $sQuotes, $sComma, 
$sQuotes, $cLOC_DESC, $sQuotes, $sComma, 
$sQuotes, $cEST_START_DATE, $sQuotes, $sComma, 
$sQuotes, $cEST_END_DATE, $sQuotes, $sComma, 
$sQuotes, $cROAD_NAME, $sQuotes, $sComma, 
$sQuotes, $cAPPLCNT_TEL_NBR, $sQuotes, $sComma, 
$cAPPLCNT_TEL_EXTEN, $sComma, 
$sQuotes, $cAPPLCNT_PAGER_NBR, $sQuotes, $sComma, 
$sQuotes, $cAPPLCNT_FAX_NBR, $sQuotes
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