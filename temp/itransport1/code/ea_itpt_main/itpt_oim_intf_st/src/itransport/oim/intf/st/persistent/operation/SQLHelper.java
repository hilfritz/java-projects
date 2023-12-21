package itransport.oim.intf.st.persistent.operation;

import itransport.ST_VMS_Type;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Huang Bo
 * @version 1.0
 */

public class SQLHelper {

	static String DATA_TEMP = "";
	final static String ST_EQT_MAPPING_QUERY_SQL = "SELECT * FROM DBO.ST_EQUIP_MAPPING ";
	final static String MAPPING_UPDATE_QUERY_SQL = "SELECT * FROM DBO.MAPPING_UPDATE WHERE TABLE_NAME = ";
	final static String EXP_CODE_QUERY_SQL = "SELECT EWAY_CODE FROM DBO.EWAY_CONFIG WHERE EWAY_NAME = ";
	final static String EXIT_NAME_QUERY_SQL = "SELECT SLIP_DESC FROM DBO.EWAY_LAYOUT WHERE OBJ_ID = ";
	final static String ROAD_NAME_QUERY_SQL = "SELECT EWAY_NAME FROM DBO.EWAY_CONFIG WHERE EWAY_CODE = ";

	final static String ST_EQUIP_MAPPING_SQL = "'ST_EQUIP_MAPPING'";

	public static String getST_EQT_MAPPING_QUERY_SQL() {
		return ST_EQT_MAPPING_QUERY_SQL;
	}

	public static String getMAPPING_UPDATE_QUERY_SQL() {
		return MAPPING_UPDATE_QUERY_SQL + ST_EQUIP_MAPPING_SQL;
	}

	public static String getEXP_CODE_QUERY_SQL(final String roadName) {
		return EXP_CODE_QUERY_SQL + "'" + roadName + "'";
	}

	public static String getEXIT_ENTRY_NAME_QUERY_SQL(final String localDetail) {
		return EXIT_NAME_QUERY_SQL + "'" + localDetail + "'";
	}

	public static String getROAD_NAME_QUERY_SQL(final long exCode) {
		return ROAD_NAME_QUERY_SQL + exCode;
	}

	static String getVMS_Library_SQL(ST_VMS_Type vmsType) {
		return "INSERT INTO DBO." + vmsType.toString() + "_LIBRARY(" + vmsType.toString()
				+ "_SEQ_NO,EXPRESSWAY_CODE, CATEGORY_LABEL, INHIBITION, PAGE_FLAG,"
				+ "PAGE_MSG,FLASH_MODE) VALUES(?,?,?,?,?,?,?)";

	}

	static String getVMS_Library_DELETE_SQL(ST_VMS_Type vmsType) {
		return "DELETE FROM DBO." + vmsType.toString() + "_LIBRARY WHERE "
				+ "EXPRESSWAY_CODE = ? AND CATEGORY_LABEL = ?";
	}

}