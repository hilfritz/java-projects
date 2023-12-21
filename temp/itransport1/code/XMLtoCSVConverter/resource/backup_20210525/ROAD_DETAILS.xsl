<?xml version="1.0"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:fo="http://www.w3.org/1999/XSL/Format" >
<xsl:output method="text" omit-xml-declaration="yes" indent="no"/>
<xsl:template match="/">RD_NAM,RD_CD,RD_CATG_CD,EXPRSWY_IND,CRT_USRID_NUM,EXPRSWY_MAIN_RD_IND,ZONE_CATG_CD,ACTIVE_IND
<xsl:for-each select="//roadDetailList/roadDetailModel">
<xsl:value-of select="concat(RD_NAM,',',RD_CD,',',RD_CATG_CD,',',EXPRSWY_IND,',',CRT_USRID_NUM,',',EXPRSWY_MAIN_RD_IND,',',ZONE_CATG_CD,',',ACTIVE_IND)"/>
<xsl:text>&#xa;</xsl:text>
</xsl:for-each>
</xsl:template>
</xsl:stylesheet>