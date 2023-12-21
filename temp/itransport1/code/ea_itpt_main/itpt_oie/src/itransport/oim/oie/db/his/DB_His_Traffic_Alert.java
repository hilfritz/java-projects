package itransport.oim.oie.db.his;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.Traffic_Alert;
import itransport.Traffic_Alert_EMAS;
import itransport.Traffic_Alert_EMASHelper;
import itransport.Traffic_Alert_GLIDE;
import itransport.Traffic_Alert_GLIDEHelper;
import itransport.Traffic_Alert_Inference;
import itransport.Traffic_Alert_InferenceHelper;
import itransport.Traffic_Alert_ST;
import itransport.Traffic_Alert_STHelper;
import itransport.oim.oie.alert.Traffic_Alert_Base;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Draft of OIEngine Framework, implementation of OIEngine
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author: Wang Dong Yun
 * @version 1.0, 10 Jun 2003
 */

public class DB_His_Traffic_Alert {
	private static Logger log = Logger.getLogger(DB_His_Traffic_Alert.class);

	public static void save(Traffic_Alert_GLIDE trafficAlert) throws SQLException {
		final String glide_alert_query = "INSERT INTO dbo.HIST_GLIDE_TRAFFIC_ALERT (" + "ALERT_ID,LINK_ID,ZONE_ID,"
				+ "DATE_TIME,ACK_TIME,REGION_NAME," + "SS_NO,SA_NO,SITE_ID," + "DIR,user_id,DURATION,"
				+ "MINUTES_FLAG,ROAD_NAME,QUALIF) " + " values (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?)";

		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			conn.setAutoCommit(false);
			pstmt = conn.prepareStatement(glide_alert_query);
			int i = 1;

			pstmt.setString(i++, trafficAlert.alert_id);
			pstmt.setInt(i++, trafficAlert.link_id);
			pstmt.setByte(i++, trafficAlert.zoneId);

			pstmt.setTimestamp(i++, new Timestamp(trafficAlert.detectDate));
			pstmt.setTimestamp(i++, new Timestamp(trafficAlert.ackDate));
			pstmt.setString(i++, trafficAlert.region_Name);

			pstmt.setShort(i++, trafficAlert.ss_No);
			pstmt.setShort(i++, trafficAlert.sa_No);
			pstmt.setInt(i++, trafficAlert.site_Id);

			pstmt.setString(i++, new Character(trafficAlert.dir).toString());
			pstmt.setString(i++, trafficAlert.userId);
			pstmt.setShort(i++, trafficAlert.duration);

			pstmt.setString(i++, trafficAlert.minutes_Flag);
			pstmt.setString(i++, trafficAlert.roadname);
			pstmt.setString(i++, "" + trafficAlert.qualif);

			pstmt.executeUpdate();
			conn.commit();
			pstmt.close();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void save(Traffic_Alert_EMAS alert) throws SQLException {
		final String emas_alert_query = "INSERT INTO dbo.HIST_EMAS_TRAFFIC_ALERT (" + "ALERT_ID,ZONE_ID,EQUIP_ID,"
				+ "DATE_TIME,ACK_TIME,ALERT_CODE," + "ALERT_DESC,user_id,QUALIF," + "ROAD_NAME,KM) "
				+ " values (?,?,?, ?,?,?, ?,?,?, ?,?)";

		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			conn.setAutoCommit(false);
			pstmt = conn.prepareStatement(emas_alert_query);
			int i = 1;
			// ALERT_ID,ZONE_ID,DATE_TIME,ACK_TIME,ROAD_NAME,EWAY_FLAG,S_NODE_ID,E_NODE_ID,"+
			// "DIR,user_id,DURATION
			pstmt.setString(i++, alert.alert_id);
			pstmt.setInt(i++, alert.zoneId);
			pstmt.setString(i++, alert.equipmentId);

			pstmt.setTimestamp(i++, new Timestamp(alert.detectDate));
			pstmt.setTimestamp(i++, new Timestamp(alert.ackDate));
			pstmt.setString(i++, alert.alertCode);

			pstmt.setString(i++, alert.alertDescription);
			pstmt.setString(i++, alert.userId);
			pstmt.setString(i++, String.valueOf(alert.qualif));

			pstmt.setString(i++, alert.roadname);
			pstmt.setFloat(i++, alert.km_mark);

			pstmt.executeUpdate();
			conn.commit();
			pstmt.close();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void save(itransport.Traffic_Alert_EA alert, String userID) throws SQLException {
		final String alert_query = "INSERT INTO dbo.HIST_EAC_TRAFFIC_ALERT (" + "ALERT_ID,ZONE_ID,EQUIP_ID,"
				+ "DATE_TIME,ACK_TIME,ALERT_CODE," + "ALERT_DESC,user_id,QUALIF," + "ROAD_NAME,KM,"
				+ "LANES_AFFECTED, INCIDENT_TYPE) " + " values (?,?,?, ?,?,?, ?,?,?, ?,?, ?,?)";

		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			conn.setAutoCommit(false);
			pstmt = conn.prepareStatement(alert_query);
			int i = 1;
			// ALERT_ID,ZONE_ID,DATE_TIME,ACK_TIME,ROAD_NAME,EWAY_FLAG,S_NODE_ID,E_NODE_ID,"+
			// "DIR,user_id,DURATION
			pstmt.setString(i++, alert.alertID);
			pstmt.setInt(i++, alert.zoneId);
			pstmt.setString(i++, alert.equipID);

			pstmt.setTimestamp(i++, new Timestamp(alert.detTime));
			pstmt.setTimestamp(i++, new Timestamp(alert.ackTime));
			pstmt.setString(i++, alert.incidentType);

			pstmt.setString(i++, GlobalVars.getEATrafficAlertDescription(alert.incidentType));
			pstmt.setString(i++, userID);
			pstmt.setString(i++, String.valueOf(alert.qualif));

			pstmt.setString(i++, alert.roadname);
			pstmt.setFloat(i++, alert.kmMark);

			pstmt.setShort(i++, alert.laneAffected);
			pstmt.setString(i++, alert.incidentType);

			pstmt.executeUpdate();
			conn.commit();
			pstmt.close();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void save(Traffic_Alert_Inference alert) throws SQLException {
		final String ifm_alert_query = "INSERT INTO dbo.HIST_TRAFFIC_ALERT (" + "ALERT_ID,ZONE_ID,DATE_TIME, "
				+ "ACK_TIME,EWAY_FLAG,S_NODE_ID, " + "E_NODE_ID,user_id,DURATION, " + "ROAD_NAME,SEGMENT_ID,QUALIF, "
				+ "START_KM,END_KM,DIR) " + "values (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?)";

		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			conn.setAutoCommit(false);
			pstmt = conn.prepareStatement(ifm_alert_query);
			int i = 1;
			// ALERT_ID,ZONE_ID,DATE_TIME,ACK_TIME,ROAD_NAME,EWAY_FLAG,S_NODE_ID,E_NODE_ID,"+
			// "DIR,user_id,DURATION

			pstmt.setString(i++, alert.alert_id);
			pstmt.setInt(i++, alert.zoneId);
			pstmt.setTimestamp(i++, new Timestamp(alert.detectDate));

			pstmt.setTimestamp(i++, new Timestamp(alert.ackDate));
			pstmt.setBoolean(i++, alert.eway_Flag);
			pstmt.setInt(i++, alert.startPoint);

			pstmt.setInt(i++, alert.endPoint);
			pstmt.setString(i++, alert.userId);
			pstmt.setInt(i++, alert.duration);

			pstmt.setString(i++, alert.roadname);
			pstmt.setInt(i++, alert.segment_id);
			pstmt.setString(i++, "" + alert.qualif);

			pstmt.setFloat(i++, alert.start_km_mark);
			pstmt.setFloat(i++, alert.end_km_mark);
			pstmt.setShort(i++, alert.eway_dir);

			pstmt.executeUpdate();
			conn.commit();
			pstmt.close();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void save(Traffic_Alert_ST alert) throws SQLException {
		final String st_alert_query = "INSERT INTO dbo.HIST_ST_TRAFFIC_ALERT (" + "ALERT_ID,ZONE_ID,EQUIP_ID,"
				+ "DATE_TIME,ACK_TIME," + "ALERT_CODE, LANE_AFFECTED, USER_ID, QUALIF, " + "ROAD_NAME, KM, ALERT_DESC) "
				+ " values (?,?,?, ?,?,?, ?,?,?,?, ?,?)";

		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			conn.setAutoCommit(false);
			pstmt = conn.prepareStatement(st_alert_query);
			int i = 1;
			// ALERT_ID,ZONE_ID,DATE_TIME,ACK_TIME,ROAD_NAME,EWAY_FLAG,S_NODE_ID,E_NODE_ID,"+
			// "DIR,user_id,DURATION
			pstmt.setString(i++, alert.alert_id);
			pstmt.setInt(i++, alert.zoneId);
			pstmt.setString(i++, alert.equipmentId);

			pstmt.setTimestamp(i++, new Timestamp(alert.detectDate));
			pstmt.setTimestamp(i++, new Timestamp(alert.ackDate));

			pstmt.setString(i++, alert.alertCode);

			pstmt.setInt(i++, Integer.parseInt(alert.laneAffected.trim()));

			pstmt.setString(i++, alert.userId);
			pstmt.setString(i++, String.valueOf(alert.qualif));

			pstmt.setString(i++, alert.roadName);
			pstmt.setFloat(i++, alert.km_mark);

			pstmt.setString(i++, alert.alertDescription);

			pstmt.executeUpdate();
			conn.commit();
			pstmt.close();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static Traffic_Alert[] getHistTrafficAlertEA(long startDate, long endDate) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Traffic_Alert[] returnStruct = null;
		Date start = new Date(startDate);
		Date end = new Date(endDate);
		log.debug("DB_His_Traffic_Alert.getHistTrafficAlertEA() START=" + start + ", end =" + end);

		String query;
		query = "select * from dbo.HIST_EAC_TRAFFIC_ALERT " + "where DATE_TIME > ? and DATE_TIME < ? ";

		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			Vector<Traffic_Alert> vtr = new Vector<Traffic_Alert>();

			rs = pstmt.executeQuery();
			while (rs.next()) {
				itransport.Traffic_Alert_EA data = new itransport.Traffic_Alert_EA();
				data.alertID = GlobalVars.ChangeNull(rs.getString("ALERT_ID"));
				data.incidentType = GlobalVars.ChangeNull(rs.getString("INCIDENT_TYPE"));
				data.zoneId = rs.getByte("ZONE_ID");
				data.equipID = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				data.detTime = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();
				data.ackTime = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();

				String temp = GlobalVars.ChangeNull(rs.getString("QUALIF"));
				if (temp != null) {
					data.qualif = temp.toCharArray()[0];
				} else {
					data.qualif = ' ';
				}

				data.roadname = GlobalVars.ChangeNull(rs.getString("ROAD_NAME"));
				data.kmMark = rs.getFloat("KM");

				Traffic_Alert alert = new Traffic_Alert();
				alert.class_id = Traffic_Alert_Base.ALERT_TYPE_EA;
				alert.traffic_alert_value = GlobalVars.createCorbaAny();
				itransport.Traffic_Alert_EAHelper.insert(alert.traffic_alert_value, data);
				vtr.add(alert);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new itransport.Traffic_Alert[0]);
			} else {
				returnStruct = new itransport.Traffic_Alert[0];
			}
			log.debug("DB_His_Traffic_Alert.getHistTrafficAlertEA() END. list size=" + returnStruct.length);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getHistTrafficAlertEA

	public static Traffic_Alert[] getHistTrafficAlertEMAS(String source, long startDate, long endDate)
			throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Traffic_Alert[] returnStruct = null;
		log.debug("DB_His_Traffic_Alert.getHistTrafficAlertEMAS() START");

		String query;
		if (source.equals(Traffic_Alert_Base.ORIGIN_EMAS_SOS)) {
			query = "select * from dbo.HIST_EMAS_TRAFFIC_ALERT "
					+ "where ALERT_CODE='tar' and DATE_TIME > ? and DATE_TIME < ? ";
		} else if (source.equals(Traffic_Alert_Base.ORIGIN_EMAS_DET)) {
			query = "select * from dbo.HIST_EMAS_TRAFFIC_ALERT "
					+ "where (ALERT_ID LIKE '%_%dtt_%' OR ALERT_ID LIKE '%_%det_%') and (DATE_TIME > ? and DATE_TIME < ? )";
		} else if (source.equals(Traffic_Alert_Base.ORIGIN_EMAS_CLAID)) {
			query = "select * from dbo.HIST_EMAS_TRAFFIC_ALERT "
					+ "where ALERT_CODE='tap' and DATE_TIME > ? and DATE_TIME < ? ";
		} else {
			log.debug("Unknown source in DB_His_Traffic_Alert.getHistTrafficAlertEMAS() :" + source);
			return null;
		}

		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			Vector<Traffic_Alert> vtr = new Vector<Traffic_Alert>();

			rs = pstmt.executeQuery();
			while (rs.next()) {
				Traffic_Alert_EMAS data = new Traffic_Alert_EMAS();
				data.alert_id = GlobalVars.ChangeNull(rs.getString("ALERT_ID"));
				data.zoneId = rs.getByte("ZONE_ID");
				data.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));

				data.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();
				data.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				data.alertCode = GlobalVars.ChangeNull(rs.getString("ALERT_CODE"));

				data.alertDescription = GlobalVars.ChangeNull(rs.getString("ALERT_DESC"));
				data.userId = GlobalVars.ChangeNull(rs.getString("user_id"));
				String temp = GlobalVars.ChangeNull(rs.getString("QUALIF"));
				if (temp != null) {
					data.qualif = temp.toCharArray()[0];
				} else {
					data.qualif = ' ';
				}

				data.roadname = GlobalVars.ChangeNull(rs.getString("ROAD_NAME"));
				data.km_mark = rs.getFloat("KM");

				Traffic_Alert alert = new Traffic_Alert();
				alert.class_id = Traffic_Alert_Base.ALERT_TYPE_EMAS;
				alert.traffic_alert_value = GlobalVars.createCorbaAny();
				Traffic_Alert_EMASHelper.insert(alert.traffic_alert_value, data);
				vtr.add(alert);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new Traffic_Alert[0]);
			} else {
				returnStruct = new Traffic_Alert[0];
			}
			log.debug("DB_His_Traffic_Alert.getHistTrafficAlertEMAS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getHistTrafficAlertEMAS

	public static Traffic_Alert[] getHistTrafficAlertGLIDE(long startDate, long endDate) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Traffic_Alert[] returnStruct = null;
		log.debug("DB_His_Traffic_Alert.getHistTrafficAlertGLIDE() START");

		final String query = "select * from dbo.HIST_GLIDE_TRAFFIC_ALERT " + "where DATE_TIME > ? and DATE_TIME < ? ";

		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			Vector<Traffic_Alert> vtr = new Vector<Traffic_Alert>();

			rs = pstmt.executeQuery();
			while (rs.next()) {
				Traffic_Alert_GLIDE data = new Traffic_Alert_GLIDE();
				data.alert_id = GlobalVars.ChangeNull(rs.getString("ALERT_ID"));
				data.link_id = rs.getInt("LINK_ID");
				data.zoneId = rs.getByte("ZONE_ID");

				data.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();
				data.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				data.region_Name = GlobalVars.ChangeNull(rs.getString("REGION_NAME"));

				data.sa_No = rs.getShort("SA_NO");
				data.ss_No = rs.getShort("SS_NO");
				data.site_Id = rs.getShort("SITE_ID");

				String tempDir = GlobalVars.ChangeNull(rs.getString("DIR"));
				data.dir = (tempDir.length() == 0 ? ' ' : tempDir.charAt(0));
				data.userId = GlobalVars.ChangeNull(rs.getString("user_id"));
				data.duration = rs.getShort("DURATION");

				data.minutes_Flag = GlobalVars.ChangeNull(rs.getString("MINUTES_FLAG"));

				data.minutes_Flag = GlobalVars.ChangeNull(rs.getString("MINUTES_FLAG"));
				data.roadname = GlobalVars.ChangeNull(rs.getString("ROAD_NAME"));
				String temp = GlobalVars.ChangeNull(rs.getString("QUALIF"));
				data.qualif = temp.length() == 0 ? ' ' : temp.charAt(0);

				Traffic_Alert alert = new Traffic_Alert();
				alert.class_id = Traffic_Alert_Base.ALERT_TYPE_GLIDE;
				alert.traffic_alert_value = GlobalVars.createCorbaAny();
				Traffic_Alert_GLIDEHelper.insert(alert.traffic_alert_value, data);
				vtr.add(alert);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new Traffic_Alert[0]);
			} else {
				returnStruct = new Traffic_Alert[0];
			}
			log.debug("DB_His_Traffic_Alert.getHistTrafficAlertGLIDE() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getHistTrafficAlertGLIDE

	public static Traffic_Alert[] getHistTrafficAlertInference(long startDate, long endDate) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Traffic_Alert[] returnStruct = null;
		log.debug("DB_His_Traffic_Alert.getHistTrafficAlertInference() START");

		final String query = "select * from dbo.HIST_TRAFFIC_ALERT " + "where DATE_TIME > ? and DATE_TIME < ? ";

		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			Vector<Traffic_Alert> vtr = new Vector<Traffic_Alert>();

			rs = pstmt.executeQuery();
			while (rs.next()) {
				Traffic_Alert_Inference data = new Traffic_Alert_Inference();
				data.alert_id = GlobalVars.ChangeNull(rs.getString("ALERT_ID"));
				data.zoneId = rs.getByte("ZONE_ID");
				data.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();

				data.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				data.eway_Flag = rs.getBoolean("EWAY_FLAG");
				data.startPoint = rs.getInt("S_NODE_ID");

				data.endPoint = rs.getInt("E_NODE_ID");
				data.userId = GlobalVars.ChangeNull(rs.getString("user_id"));
				data.duration = rs.getShort("DURATION");

				data.roadname = GlobalVars.ChangeNull(rs.getString("ROAD_NAME"));
				data.segment_id = rs.getInt("SEGMENT_ID");
				String temp = GlobalVars.ChangeNull(rs.getString("QUALIF"));
				data.qualif = temp.length() == 0 ? ' ' : temp.charAt(0);

				data.start_km_mark = rs.getFloat("START_KM");
				data.end_km_mark = rs.getFloat("END_KM");
				data.eway_dir = rs.getShort("DIR");

				Traffic_Alert alert = new Traffic_Alert();
				alert.class_id = Traffic_Alert_Base.ALERT_TYPE_Inference;
				alert.traffic_alert_value = GlobalVars.createCorbaAny();
				Traffic_Alert_InferenceHelper.insert(alert.traffic_alert_value, data);
				vtr.add(alert);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new Traffic_Alert[0]);
			} else {
				returnStruct = new Traffic_Alert[0];
			}
			log.debug("DB_His_Traffic_Alert.getHistTrafficAlertInference() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getHistTrafficAlertInference

	public static Traffic_Alert[] getHistTrafficAlertST(String source, long startDate, long endDate)
			throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Traffic_Alert[] returnStruct = null;
		log.debug("DB_His_Traffic_Alert.getHistTrafficAlertST() START");

		String query = "select * from dbo.HIST_ST_TRAFFIC_ALERT " + "where (DATE_TIME > ? and DATE_TIME < ? )";

		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			Vector<Traffic_Alert> vtr = new Vector<Traffic_Alert>();

			rs = pstmt.executeQuery();
			while (rs.next()) {
				Traffic_Alert_ST data = new Traffic_Alert_ST();
				data.alert_id = GlobalVars.ChangeNull(rs.getString("ALERT_ID"));
				data.zoneId = rs.getByte("ZONE_ID");
				data.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));

				data.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();
				data.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				data.alertCode = GlobalVars.ChangeNull(rs.getString("ALERT_CODE"));

				data.alertDescription = GlobalVars.ChangeNull(rs.getString("ALERT_DESC"));

				data.userId = GlobalVars.ChangeNull(rs.getString("user_id"));
				String temp = GlobalVars.ChangeNull(rs.getString("QUALIF"));
				if (temp != null) {
					data.qualif = temp.toCharArray()[0];
				} else {
					data.qualif = ' ';
				}

				data.roadName = GlobalVars.ChangeNull(rs.getString("ROAD_NAME"));
				data.km_mark = rs.getFloat("KM");

				Traffic_Alert alert = new Traffic_Alert();
				alert.class_id = Traffic_Alert_Base.ALERT_TYPE_ST;
				alert.traffic_alert_value = GlobalVars.createCorbaAny();
				Traffic_Alert_STHelper.insert(alert.traffic_alert_value, data);
				vtr.add(alert);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new Traffic_Alert[0]);
			} else {
				returnStruct = new Traffic_Alert[0];
			}
			log.debug("DB_His_Traffic_Alert.getHistTrafficAlertST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getHistTrafficAlertST

	// public static void main(String[] args) throws Exception {
	// String propertiesFile = args[0];
	// if (!Configs.loadProperties(propertiesFile)) { // properties must be
	// // loaded before doing
	// // anything
	// System.out.println("Load properties file " + propertiesFile
	// + " failed");
	// System.exit(0);
	// }
	// // init database connection before any database operation
	// GlobalVars.initDBPools();
	// // DB_His_Traffic_Alert.save(new
	// //
	// Traffic_Alert_EMAS("1","WDY",System.currentTimeMillis(),0,System.currentTimeMillis(),"eqp-1","0","dau","0"));
	// // DB_His_Traffic_Alert.save(new
	// //
	// Traffic_Alert_GLIDE("2","WDY",System.currentTimeMillis(),(byte)0,System.currentTimeMillis(),"RC1",(short)1,(short)2,(short)11,(short)1,(short)3,"S",111));
	// Traffic_Alert_Inference aid = new Traffic_Alert_Inference("3", "WDY",
	// System.currentTimeMillis(), (byte) 0,
	// System.currentTimeMillis(), 11, 22, false, 3, "road name", 1,
	// 'f', (float) 1.1, (float) 1.2, "s desc", "e desc", (short) 1);
	//
	// try {
	// DB_His_Traffic_Alert.save(aid);
	// } catch (SQLException ex) {
	// ex.printStackTrace();
	// }
	//
	// }
}
