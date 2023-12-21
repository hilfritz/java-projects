<?xml version="1.0"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:fo="http://www.w3.org/1999/XSL/Format" >
<xsl:output method="text" omit-xml-declaration="yes" indent="no"/>
<xsl:template match="/">TRNCHNG_APPL_NBR,LOCATN_NBR,EMERG_IND,SVC_DEPT_NAME,BUSINESS_NAME,OPENING_DESC,APPLCNT_NAME,APPLCNT_DESGN,DIV_NAME,RECD_DATE,APPRV_DATE,APPRV_OFF_REM,APPL_STATUS,PE_REGR_NBR,COVER_DEPTH_IND,SITE_SUP_NAME,LOC_DESC,EST_START_DATE,EST_END_DATE,ROAD_NAME,APPLCNT_TEL_NBR,APPLCNT_TEL_EXTEN,APPLCNT_PAGER_NBR,APPLCNT_FAX_NBR
<xsl:for-each select="//krdlTrenchList/KRDLTrenchModel">
<xsl:value-of select="concat(TRNCHNG_APPL_NBR,',',LOCATN_NBR,',',EMERG_IND,',',SVC_DEPT_NAME,',',BUSINESS_NAME,',',OPENING_DESC,',',APPLCNT_NAME,',',APPLCNT_DESGN,',',DIV_NAME,',',RECD_DATE,',',APPRV_DATE,',',APPRV_OFF_REM,',',APPL_STATUS,',',PE_REGR_NBR,',',COVER_DEPTH_IND,',',SITE_SUP_NAME,',',LOC_DESC,',',EST_START_DATE,',',EST_END_DATE,',',ROAD_NAME,',',APPLCNT_TEL_NBR,',',APPLCNT_TEL_EXTEN,',',APPLCNT_PAGER_NBR,',',APPLCNT_FAX_NBR)"/>
<xsl:text>&#xa;</xsl:text>
</xsl:for-each>
</xsl:template>
</xsl:stylesheet>