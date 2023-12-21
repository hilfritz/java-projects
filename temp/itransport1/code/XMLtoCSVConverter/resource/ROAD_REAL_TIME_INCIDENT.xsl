<?xml version="1.0"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:fo="http://www.w3.org/1999/XSL/Format" >
<xsl:variable name="sQuotes">"</xsl:variable>
<xsl:variable name="sComma">,</xsl:variable>
<xsl:variable name="VQuotes">""</xsl:variable>
<xsl:variable name="INTERNAL_FLAG_VALUE">ITPT2_INTERNAL_FLAG</xsl:variable>
<xsl:output method="text" omit-xml-declaration="yes" indent="no"/>
<xsl:template match="/">EVENT_LOG_SHEET,STATE,ROAD_NAME,SUB_TYPE,START_TIME,END_TIME,DIR,WORK_PERMIT_NO,SVC_DEPT,SVC_SUPERVISOR,SVC_SUPERVISOR_NO,LANE_CLOSURE,COORDINATE_ID,COMMENTS
<xsl:for-each select="//ROAD_REAL_TIME_INCIDENT">
	<xsl:variable name="cEVENT_LOG_SHEET">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="EVENT_LOG_SHEET" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cSTATE">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="STATE" />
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
	<xsl:variable name="cSUB_TYPE">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="SUB_TYPE" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cSTART_TIME">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="START_TIME" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cEND_TIME">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="END_TIME" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cDIR">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="DIR" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cWORK_PERMIT_NO">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="WORK_PERMIT_NO" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cSVC_DEPT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="SVC_DEPT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cSVC_SUPERVISOR">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="SVC_SUPERVISOR" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cSVC_SUPERVISOR_NO">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="SVC_SUPERVISOR_NO" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cLANE_CLOSURE">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="LANE_CLOSURE" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cCOORDINATE_ID">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="COORDINATE_ID" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cCOMMENTS">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="COMMENTS" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:value-of
		select="concat(
$sQuotes, $INTERNAL_FLAG_VALUE, $sQuotes, $sComma, 
$cEVENT_LOG_SHEET, $sComma, 
$cSTATE, $sComma, 
$sQuotes, $cROAD_NAME, $sQuotes, $sComma, 
$cSUB_TYPE, $sComma, 
$sQuotes, $cSTART_TIME, $sQuotes, $sComma, 
$sQuotes, $cEND_TIME, $sQuotes, $sComma, 
$cDIR, $sComma, 
$sQuotes, $cWORK_PERMIT_NO, $sQuotes, $sComma, 
$sQuotes, $cSVC_DEPT, $sQuotes, $sComma, 
$sQuotes, $cSVC_SUPERVISOR, $sQuotes, $sComma, 
$sQuotes, $cSVC_SUPERVISOR_NO, $sQuotes, $sComma, 
$sQuotes, $cLANE_CLOSURE, $sQuotes, $sComma, 
$cCOORDINATE_ID, $sComma, 
$sQuotes, $cCOMMENTS, $sQuotes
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