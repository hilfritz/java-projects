<?xml version="1.0"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:fo="http://www.w3.org/1999/XSL/Format" >
<xsl:output method="text" omit-xml-declaration="yes" indent="no"/>
<xsl:template match="/">RD_NUM,EXPRSWY_ALLW_NUM,ALLW_STR_TM,ALLW_END_TM,DAY_WK_CD,ACTIVE_IND,DEACTV_DT,EXPRSWY_DIRCTN_CD,TM_IND,SVC_DEPT_NUM,RD_NAM,DAY_WK_DESC
<xsl:for-each select="//expresswayWorkAllowancesList/expresswayWorkAllowancesModel">
<xsl:value-of select="concat(RD_NUM,',',EXPRSWY_ALLW_NUM,',',ALLW_STR_TM,',',ALLW_END_TM,',',DAY_WK_CD,',',ACTIVE_IND,',',DEACTV_DT,',',EXPRSWY_DIRCTN_CD,',',TM_IND,',',SVC_DEPT_NUM,',',RD_NAM,',',DAY_WK_DESC)"/>
<xsl:text>&#xa;</xsl:text>
</xsl:for-each>
</xsl:template>
</xsl:stylesheet>