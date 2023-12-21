<?xml version="1.0"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:fo="http://www.w3.org/1999/XSL/Format" >
<xsl:variable name="sQuotes">"</xsl:variable>
<xsl:variable name="sComma">,</xsl:variable>
<xsl:variable name="VQuotes">""</xsl:variable>
<xsl:variable name="INTERNAL_FLAG_VALUE">ITPT2_INTERNAL_FLAG</xsl:variable>
<xsl:output method="text" omit-xml-declaration="yes" indent="no"/>
<xsl:template match="/">JOB_NUM,PWAS_APP_REF_NUM,APP_ID_NUM,APP_DT,APP_ST_CD,UPD_DTTM,PBLIC_USR_NAM,BIZ_TEL_NUM,BIZ_HP_NUM,EMAIL_ADDR_TXT,SVC_DEPT_NAM,NUM_RD_CNT,UTLTY_LGTH_CNT,CNTRT_NAM,FIRM_NAM,EMAIL_ADDR_TXT,SUP_NUM,BIZ_TEL_NUM,BIZ_HP_NUM,RD_NAM,RD_LOC_FR_TXT,RD_LOC_TO_TXT,EST_CMNCE_DT,EST_CMPL_DT,WRK_DESC_TXT,RD_NAM,RD_LOC_FR_TXT,RD_LOC_TO_TXT,EST_CMNCE_DT,EST_CMPL_DT,EXCVAT_LOC_OTH_CD,EST_CMNCE_DT,EST_CMPL_DT,APPR_EST_CMNCE_DT,APPR_EST_CMPL_DT,ACTL_CMNCE_DT,ACTL_CMPL_DT,ATT_NUM,FILE_NAM
<xsl:for-each select="//VIEW_JOB_DETL_List/VIEW_JOB_DETL">
	<xsl:variable name="cJOB_NUM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="JOB_NUM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cPWAS_APP_REF_NUM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="PWAS_APP_REF_NUM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cAPP_ID_NUM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="APP_ID_NUM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cAPP_DT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="APP_DT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cAPP_ST_CD">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="APP_ST_CD" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cUPD_DTTM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="UPD_DTTM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cPBLIC_USR_NAM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="PBLIC_USR_NAM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cBIZ_TEL_NUM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="BIZ_TEL_NUM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cBIZ_HP_NUM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="BIZ_HP_NUM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cEMAIL_ADDR_TXT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="EMAIL_ADDR_TXT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cSVC_DEPT_NAM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="SVC_DEPT_NAM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cNUM_RD_CNT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="NUM_RD_CNT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cUTLTY_LGTH_CNT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="UTLTY_LGTH_CNT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cCNTRT_NAM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="CNTRT_NAM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cFIRM_NAM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="FIRM_NAM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cEMAIL_ADDR_TXT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="EMAIL_ADDR_TXT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cSUP_NUM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="SUP_NUM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cBIZ_TEL_NUM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="BIZ_TEL_NUM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cBIZ_HP_NUM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="BIZ_HP_NUM" />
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
	<xsl:variable name="cRD_LOC_FR_TXT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="RD_LOC_FR_TXT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cRD_LOC_TO_TXT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="RD_LOC_TO_TXT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cEST_CMNCE_DT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="EST_CMNCE_DT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cEST_CMPL_DT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="EST_CMPL_DT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cWRK_DESC_TXT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="WRK_DESC_TXT" />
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
	<xsl:variable name="cRD_LOC_FR_TXT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="RD_LOC_FR_TXT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cRD_LOC_TO_TXT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="RD_LOC_TO_TXT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cEST_CMNCE_DT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="EST_CMNCE_DT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cEST_CMPL_DT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="EST_CMPL_DT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cEXCVAT_LOC_OTH_CD">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="EXCVAT_LOC_OTH_CD" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cEST_CMNCE_DT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="EST_CMNCE_DT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cEST_CMPL_DT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="EST_CMPL_DT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cAPPR_EST_CMNCE_DT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="APPR_EST_CMNCE_DT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cAPPR_EST_CMPL_DT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="APPR_EST_CMPL_DT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cACTL_CMNCE_DT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="ACTL_CMNCE_DT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cACTL_CMPL_DT">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="ACTL_CMPL_DT" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cATT_NUM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="ATT_NUM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:variable name="cFILE_NAM">
		<xsl:call-template name="string-replace-all">
			<xsl:with-param name="text" select="FILE_NAM" />
			<xsl:with-param name="replace" select="$sQuotes" />
			<xsl:with-param name="by" select="$VQuotes" />
		</xsl:call-template>
	</xsl:variable>
	<xsl:value-of
		select="concat(
$sQuotes, $INTERNAL_FLAG_VALUE, $sQuotes, $sComma, 
$sQuotes, $cJOB_NUM, $sQuotes, $sComma, 
$sQuotes, $cPWAS_APP_REF_NUM, $sQuotes, $sComma, 
$sQuotes, $cAPP_ID_NUM, $sQuotes, $sComma, 
$sQuotes, $cAPP_DT, $sQuotes, $sComma, 
$sQuotes, $cAPP_ST_CD, $sQuotes, $sComma, 
$sQuotes, $cUPD_DTTM, $sQuotes, $sComma, 
$sQuotes, $cPBLIC_USR_NAM, $sQuotes, $sComma, 
$sQuotes, $cBIZ_TEL_NUM, $sQuotes, $sComma, 
$sQuotes, $cBIZ_HP_NUM, $sQuotes, $sComma, 
$sQuotes, $cEMAIL_ADDR_TXT, $sQuotes, $sComma, 
$sQuotes, $cSVC_DEPT_NAM, $sQuotes, $sComma, 
$cNUM_RD_CNT, $sComma, 
$cUTLTY_LGTH_CNT, $sComma, 
$sQuotes, $cCNTRT_NAM, $sQuotes, $sComma, 
$sQuotes, $cFIRM_NAM, $sQuotes, $sComma, 
$sQuotes, $cEMAIL_ADDR_TXT, $sQuotes, $sComma, 
$cSUP_NUM, $sComma, 
$sQuotes, $cBIZ_TEL_NUM, $sQuotes, $sComma, 
$sQuotes, $cBIZ_HP_NUM, $sQuotes, $sComma, 
$sQuotes, $cRD_NAM, $sQuotes, $sComma, 
$sQuotes, $cRD_LOC_FR_TXT, $sQuotes, $sComma, 
$sQuotes, $cRD_LOC_TO_TXT, $sQuotes, $sComma, 
$sQuotes, $cEST_CMNCE_DT, $sQuotes, $sComma, 
$sQuotes, $cEST_CMPL_DT, $sQuotes, $sComma, 
$sQuotes, $cWRK_DESC_TXT, $sQuotes, $sComma, 
$sQuotes, $cRD_NAM, $sQuotes, $sComma, 
$sQuotes, $cRD_LOC_FR_TXT, $sQuotes, $sComma, 
$sQuotes, $cRD_LOC_TO_TXT, $sQuotes, $sComma, 
$sQuotes, $cEST_CMNCE_DT, $sQuotes, $sComma, 
$sQuotes, $cEST_CMPL_DT, $sQuotes, $sComma, 
$sQuotes, $cEXCVAT_LOC_OTH_CD, $sQuotes, $sComma, 
$sQuotes, $cEST_CMNCE_DT, $sQuotes, $sComma, 
$sQuotes, $cEST_CMPL_DT, $sQuotes, $sComma, 
$sQuotes, $cAPPR_EST_CMNCE_DT, $sQuotes, $sComma, 
$sQuotes, $cAPPR_EST_CMPL_DT, $sQuotes, $sComma, 
$sQuotes, $cACTL_CMNCE_DT, $sQuotes, $sComma, 
$sQuotes, $cACTL_CMPL_DT, $sQuotes, $sComma, 
$cATT_NUM, $sComma, 
$sQuotes, $cFILE_NAM, $sQuotes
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