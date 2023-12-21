<?xml version="1.0"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:fo="http://www.w3.org/1999/XSL/Format" >
<xsl:output method="text" omit-xml-declaration="yes" indent="no"/>
<xsl:template match="/">EVENT_LOG_SHEET,STATE,ROAD_NAME,SUB_TYPE,START_TIME,END_TIME,DIR,WORK_PERMIT_NO,SVC_DEPT,SVC_SUPERVISOR,SVC_SUPERVISOR_NO,LANE_CLOSURE,COORDINATE_ID,COMMENTS
<xsl:for-each select="//ROAD_REAL_TIME_INCIDENT">
<xsl:value-of select="concat(EVENT_LOG_SHEET,',',STATE,',',ROAD_NAME,',',SUB_TYPE,',',START_TIME,',',END_TIME,',',DIR,',',WORK_PERMIT_NO,',',SVC_DEPT,',',SVC_SUPERVISOR,',',SVC_SUPERVISOR_NO,',',LANE_CLOSURE,',',COORDINATE_ID,',',COMMENTS)"/>
<xsl:text>&#xa;</xsl:text>
</xsl:for-each>
</xsl:template>
</xsl:stylesheet>