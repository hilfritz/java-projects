package itransport.oim.intf.st.persistent.history;

import itransport.oim.intf.st.util.Constant;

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

	final static String TRAFFIC_MEASURE_SQL = "INSERT INTO DBO.HIST_ST_TRAFFIC_MEASURE("
			+ "LINK_ID, DATE_TIME, LANE_ID, SPEED, VOLUME, OCCUPANCY, HEADWAY, FLOW1,"
			+ "FLOW2, FLOW3, FLOW4, FLOW5, INTERVAL) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)";

	final static String EQUIP_STATUS_SQL = "INSERT INTO DBO.HIST_ST_ATTRIBUTE("
			+ "EQUIP_ID, DATE_TIME, ATTRIBUTE_TYPE, ATTRIBUTE, TUNNEL_ID) VALUES(?,?,?,?,?)";

	final static String PLANT_READING_SQL = "INSERT INTO DBO.HIST_ST_PLANT_READING("
			+ "EQUIP_ID, DATE_TIME, MEASURE_CODE, MEASURE, TUNNEL_ID) VALUES(?,?,?,?,?)";

	final static String PAST_TRAFFIC_MEASURE_SQL = "SELECT MAX(DATE_TIME) FROM DBO.HIST_ST_TRAFFIC_MEASURE WHERE DATE_TIME <= ?";
	final static String PAST_EQUIP_STATUS_SQL = "SELECT MAX(DATE_TIME) FROM DBO.HIST_ST_ATTRIBUTE WHERE DATE_TIME <= ? AND TUNNEL_ID=?";
	final static String PAST_PLANT_READING_SQL = "SELECT MAX(DATE_TIME) FROM DBO.HIST_ST_PLANT_READING WHERE DATE_TIME <= ? AND TUNNEL_ID=?";

	public static String getUPDATE_TIME_QUERY_SQL(final int action) {
		switch (action) {
		case Constant.PAST_TRAFFIC_MEASURE:
			return PAST_TRAFFIC_MEASURE_SQL;
		case Constant.PAST_EQUIP_STATUS:
			return PAST_EQUIP_STATUS_SQL;
		case Constant.PAST_PLANT_READING:
			return PAST_PLANT_READING_SQL;
		default:
			return "";
		}
	}

	static String getTRAFFIC_MEASURE_SQL() {
		return TRAFFIC_MEASURE_SQL;
	}

	static String getEQUIP_STATUS_SQL() {
		return EQUIP_STATUS_SQL;
	}

	static String getPLANT_READING_SQL() {
		return PLANT_READING_SQL;
	}

}