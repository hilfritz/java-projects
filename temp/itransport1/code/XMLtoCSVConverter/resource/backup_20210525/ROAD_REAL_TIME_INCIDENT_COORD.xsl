<?xml version="1.0"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:fo="http://www.w3.org/1999/XSL/Format" >
<xsl:output method="text" omit-xml-declaration="yes" indent="no"/>
<xsl:template match="/">COORDINATE_ID,EVENT_LOG_SHEET,COORDINATE_SEQ_NO,X,Y,LENGTH
<xsl:for-each select="//ROAD_REAL_TIME_INCIDENT_COORD_header/ROAD_REAL_TIME_INCIDENT_COORD">
<xsl:value-of select="concat(COORDINATE_ID,',',EVENT_LOG_SHEET,',',COORDINATE_SEQ_NO,',',X,',',Y,',',LENGTH)"/>
<xsl:text>&#xa;</xsl:text>
</xsl:for-each>
</xsl:template>
</xsl:stylesheet>