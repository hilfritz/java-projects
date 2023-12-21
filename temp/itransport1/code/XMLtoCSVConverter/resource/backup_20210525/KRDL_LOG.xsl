<?xml version="1.0"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:fo="http://www.w3.org/1999/XSL/Format" >
<xsl:output method="text" omit-xml-declaration="yes" indent="no"/>
<xsl:template match="/">SNO,LAST_TRN_DATE,NUM_REC,METHOD
<xsl:for-each select="//krdlLogList/KRDLLogModel">
<xsl:value-of select="concat(SNO,',',LAST_TRN_DATE,',',NUM_REC,',',METHOD)"/>
<xsl:text>&#xa;</xsl:text>
</xsl:for-each>
</xsl:template>
</xsl:stylesheet>