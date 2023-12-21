<?xml version="1.0"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:fo="http://www.w3.org/1999/XSL/Format" >
<xsl:output method="text" omit-xml-declaration="yes" indent="no"/>
<xsl:template match="/">TRNCHNG_APPL_NBR,APPLCNT_NAME,APPLCNT_DESGN,APPLCNT_TEL_NBR,APPLCNT_PAGER_NBR,SVC_DEPT_NAME,CONT_NAME,CONT_TEL_NBR,OPENING_DESC,ROAD_NAME,LOC_DESC,EST_START_DATE,EST_END_DATE
<xsl:for-each select="//ltaInternalList/LTAInternal">
<xsl:value-of select="concat(TRNCHNG_APPL_NBR,',',APPLCNT_NAME,',',APPLCNT_DESGN,',',APPLCNT_TEL_NBR,',',APPLCNT_PAGER_NBR,',',SVC_DEPT_NAME,',',CONT_NAME,',',CONT_TEL_NBR,',',OPENING_DESC,',',ROAD_NAME,',',LOC_DESC,',',EST_START_DATE,',',EST_END_DATE)"/>
<xsl:text>&#xa;</xsl:text>
</xsl:for-each>
</xsl:template>
</xsl:stylesheet>