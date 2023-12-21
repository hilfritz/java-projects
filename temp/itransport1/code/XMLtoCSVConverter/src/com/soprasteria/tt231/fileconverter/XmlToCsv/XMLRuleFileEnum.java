package com.soprasteria.tt231.fileconverter.XmlToCsv;

public enum XMLRuleFileEnum {
	KRDL_TRNCHNG						("KRDL_TRNCHNG","KRDL_TRNCHNG.xsl"),
	KRDL_LOG							("KRDL_LOG","KRDL_LOG.xsl"),
	LTA_INTERNAL						("LTA_INTERNAL","LTA_INTERNAL.xsl"),
	ROAD_REAL_TIME_INCIDENT_COORD		("ROAD_REAL_TIME_INCIDENT_COORD","ROAD_REAL_TIME_INCIDENT_COORD.xsl"),
	ROAD_REAL_TIME_INCIDENT				("ROAD_REAL_TIME_INCIDENT","ROAD_REAL_TIME_INCIDENT.xsl"),
	VIEW_JOB_DETL						("VIEW_JOB_DETL","VIEW_JOB_DETL.xsl"),
	ROAD_DETAILS						("ROAD_DETAILS","ROAD_DETAILS.xsl"),
	MAINTAIN_ROAD_RESTRICTION			("MAINTAIN_ROAD_RESTRICTION","MAINTAIN_ROAD_RESTRICTION.xsl"),
	EXPRSWY_WRK_ALLW					("EXPRSWY_WRK_ALLW","EXPRSWY_WRK_ALLW.xsl");
	
	private String fileNamePrefix = "";
	private String XMLRuleFile = "";
	private XMLRuleFileEnum(String fileNamePrefix, String xMLRuleFile) {
		this.fileNamePrefix = fileNamePrefix;
		XMLRuleFile = xMLRuleFile;
	}
	public String getFileNamePrefix() {
		return fileNamePrefix;
	}
	public void setFileNamePrefix(String fileNamePrefix) {
		this.fileNamePrefix = fileNamePrefix;
	}
	public String getXMLRuleFile() {
		return XMLRuleFile;
	}
	public void setXMLRuleFile(String xMLRuleFile) {
		XMLRuleFile = xMLRuleFile;
	}
	
	public static XMLRuleFileEnum getEnumByFileName(String fileName) {
		if(fileName.startsWith(KRDL_TRNCHNG.fileNamePrefix)) {
			return KRDL_TRNCHNG;
		}
		if(fileName.startsWith(KRDL_LOG.fileNamePrefix)) {
			return KRDL_LOG;
		}
		if(fileName.startsWith(LTA_INTERNAL.fileNamePrefix)) {
			return LTA_INTERNAL;
		}
		if(fileName.startsWith(ROAD_REAL_TIME_INCIDENT_COORD.fileNamePrefix)) {
			return ROAD_REAL_TIME_INCIDENT_COORD;
		}
		if(fileName.startsWith(ROAD_REAL_TIME_INCIDENT.fileNamePrefix)) {
			return ROAD_REAL_TIME_INCIDENT;
		}
		if(fileName.startsWith(VIEW_JOB_DETL.fileNamePrefix)) {
			return VIEW_JOB_DETL;
		}
		if(fileName.startsWith(ROAD_DETAILS.fileNamePrefix)) {
			return ROAD_DETAILS;
		}
		if(fileName.startsWith(MAINTAIN_ROAD_RESTRICTION.fileNamePrefix)) {
			return MAINTAIN_ROAD_RESTRICTION;
		}
		if(fileName.startsWith(EXPRSWY_WRK_ALLW.fileNamePrefix)) {
			return EXPRSWY_WRK_ALLW;
		}
		return null;
	}
}
