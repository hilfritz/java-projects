package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.LinkedList;
import java.util.List;

/**
 * <p>Title: </p>
 * <p>Description: This class is used to save traffic alert into operation database
 * TRAFFIC_ALERT table.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0, 10 Jun 2003
 */

import itransport.Traffic_Alert_EMAS;
import itransport.Traffic_Alert_GLIDE;
import itransport.Traffic_Alert_Inference;
import itransport.Traffic_Alert_ST;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

public class DB_Traffic_Alert {

	public static void save(Traffic_Alert_GLIDE trafficAlert) throws SQLException {
		final String alertInsert = "insert into dbo.TRAFFIC_ALERT (" + "ALERT_ID,ALERT_SOURCE,ZONE_ID,"
				+ "LINK_ID,DATE_TIME,EWAY_FLAG," + "S_NODE_ID,E_NODE_ID,EQUIP_ID," + "ALERT_CODE,ALERT_DESC,QUALIF,"
				+ "REGION_NAME,SS_NO,SA_NO," + "SITE_ID,DIR,DURATION," + "MINUTES_FLAG,ROAD_NAME,SEGMENT_ID,"
				+ "user_id,ACK_TIME,START_KM,"
				+ "END_KM) values (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ? )";

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			int i = 1;
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(alertInsert);

			pstmt.setString(i++, trafficAlert.alert_id);
			pstmt.setString(i++, Tech_Alarm_Base.ORIGIN_GLIDE);
			pstmt.setByte(i++, trafficAlert.zoneId);

			pstmt.setInt(i++, trafficAlert.link_id);
			pstmt.setTimestamp(i++, new Timestamp(trafficAlert.detectDate));
			pstmt.setInt(i++, 0); // eway_flag

			pstmt.setInt(i++, 0); // s_node_id
			pstmt.setInt(i++, 0); // e_node_id
			pstmt.setString(i++, ""); // equip_id

			pstmt.setString(i++, ""); // alert_code
			pstmt.setString(i++, ""); // alert desc
			pstmt.setString(i++, ""); // qualif

			pstmt.setString(i++, trafficAlert.region_Name);
			pstmt.setShort(i++, trafficAlert.ss_No);
			pstmt.setShort(i++, trafficAlert.sa_No);

			pstmt.setInt(i++, trafficAlert.site_Id);
			pstmt.setString(i++, new Character(trafficAlert.dir).toString());
			pstmt.setShort(i++, trafficAlert.duration);

			pstmt.setString(i++, trafficAlert.minutes_Flag);
			pstmt.setString(i++, trafficAlert.roadname);
			pstmt.setInt(i++, 0); // segment_id

			pstmt.setString(i++, trafficAlert.userId);
			pstmt.setTimestamp(i++, new Timestamp(trafficAlert.ackDate));
			pstmt.setFloat(i++, 0); // start km

			pstmt.setFloat(i++, 0); // end km

			pstmt.executeUpdate();
			// conn.commit();
		} catch (SQLException e) {
			// DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void save(Traffic_Alert_EMAS trafficAlert) throws SQLException {
		final String alertInsert = "insert into dbo.TRAFFIC_ALERT (" + "ALERT_ID,ALERT_SOURCE,ZONE_ID,"
				+ "LINK_ID,DATE_TIME,EWAY_FLAG," + "S_NODE_ID,E_NODE_ID,EQUIP_ID," + "ALERT_CODE,ALERT_DESC,QUALIF,"
				+ "REGION_NAME,SS_NO,SA_NO," + "SITE_ID,DIR,DURATION," + "MINUTES_FLAG,ROAD_NAME,SEGMENT_ID,"
				+ "user_id,ACK_TIME,START_KM,"
				+ "END_KM) values (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ? )";

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			int i = 1;
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(alertInsert);

			pstmt.setString(i++, trafficAlert.alert_id);
			pstmt.setString(i++, Tech_Alarm_Base.ORIGIN_EMAS);
			pstmt.setByte(i++, trafficAlert.zoneId);

			pstmt.setInt(i++, 0); // link_id
			pstmt.setTimestamp(i++, new Timestamp(trafficAlert.detectDate));
			pstmt.setInt(i++, 1); // eway_flag

			pstmt.setInt(i++, 0); // s_node_id
			pstmt.setInt(i++, 0); // e_node_id
			pstmt.setString(i++, trafficAlert.equipmentId); // equip_id

			pstmt.setString(i++, trafficAlert.alertCode); // alert_code
			pstmt.setString(i++, trafficAlert.alertDescription); // alert desc
			pstmt.setString(i++, String.valueOf(trafficAlert.qualif)); // qualif

			pstmt.setString(i++, ""); // region_name
			pstmt.setShort(i++, (short) 0); // ss_no
			pstmt.setShort(i++, (short) 0); // sa_no

			pstmt.setShort(i++, (short) 0); // site_id
			pstmt.setShort(i++, (short) 0); // dir
			pstmt.setShort(i++, (short) 0); // duration

			pstmt.setString(i++, ""); // minutes_flag
			pstmt.setString(i++, GlobalVars.ChangeNull(trafficAlert.roadname));
			pstmt.setInt(i++, 0); // segment_id

			pstmt.setString(i++, trafficAlert.userId);
			pstmt.setTimestamp(i++, new Timestamp(trafficAlert.ackDate));
			pstmt.setFloat(i++, 0); // start km

			pstmt.setFloat(i++, 0); // end km

			pstmt.executeUpdate();
			// conn.commit();
		} catch (SQLException e) {
			// DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void save(itransport.Traffic_Alert_EA trafficAlert) throws SQLException {
		final String alertInsert = "insert into dbo.TRAFFIC_ALERT (" + "ALERT_ID,ALERT_SOURCE,ZONE_ID,"
				+ "LINK_ID,DATE_TIME,EWAY_FLAG," + "S_NODE_ID,E_NODE_ID,EQUIP_ID," + "ALERT_CODE,ALERT_DESC,QUALIF,"
				+ "REGION_NAME,SS_NO,SA_NO," + "SITE_ID,DIR,DURATION," + "MINUTES_FLAG,ROAD_NAME,SEGMENT_ID,"
				+ "user_id,ACK_TIME,START_KM,"
				+ "END_KM) values (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ? )";

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			int i = 1;
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(alertInsert);

			pstmt.setString(i++, trafficAlert.alertID);
			pstmt.setString(i++, Tech_Alarm_Base.ORIGIN_EA);
			pstmt.setByte(i++, trafficAlert.zoneId);

			pstmt.setInt(i++, DB_LinkID_EAEquip.getLinkID(trafficAlert.equipID)); // link_id
			pstmt.setTimestamp(i++, new Timestamp(trafficAlert.detTime));
			pstmt.setInt(i++, 0); // eway_flag

			pstmt.setInt(i++, 0); // s_node_id
			pstmt.setInt(i++, 0); // e_node_id
			pstmt.setString(i++, trafficAlert.equipID); // equip_id

			pstmt.setString(i++, trafficAlert.incidentType); // alert_code
			pstmt.setString(i++, GlobalVars.getEATrafficAlertDescription(trafficAlert.incidentType)); // alert
																										// desc
			pstmt.setString(i++, String.valueOf(trafficAlert.qualif)); // qualif

			pstmt.setString(i++, ""); // region_name
			pstmt.setShort(i++, (short) 0); // ss_no
			pstmt.setShort(i++, (short) 0); // sa_no

			pstmt.setShort(i++, (short) 0); // site_id
			pstmt.setShort(i++, (short) 0); // dir
			pstmt.setShort(i++, (short) 0); // duration

			pstmt.setString(i++, ""); // minutes_flag

			if (trafficAlert.roadname == null || trafficAlert.roadname.length() == 0) {
				pstmt.setString(i++, "NA");
			} else {
				pstmt.setString(i++, trafficAlert.roadname);
			}
			pstmt.setInt(i++, 0); // segment_id

			pstmt.setString(i++, "");
			pstmt.setTimestamp(i++, new Timestamp(trafficAlert.ackTime));
			pstmt.setFloat(i++, 0); // start km

			pstmt.setFloat(i++, 0); // end km

			pstmt.executeUpdate();
			// conn.commit();
		} catch (SQLException e) {
			// DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void save(Traffic_Alert_Inference trafficAlert) throws SQLException {
		final String alertInsert = "insert into dbo.TRAFFIC_ALERT (" + "ALERT_ID,ALERT_SOURCE,ZONE_ID,"
				+ "LINK_ID,DATE_TIME,EWAY_FLAG," + "S_NODE_ID,E_NODE_ID,EQUIP_ID," + "ALERT_CODE,ALERT_DESC,QUALIF,"
				+ "REGION_NAME,SS_NO,SA_NO," + "SITE_ID,DIR,DURATION," + "MINUTES_FLAG,ROAD_NAME,SEGMENT_ID,"
				+ "user_id,ACK_TIME,START_KM,"
				+ "END_KM) values (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ? )";

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			int i = 1;
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(alertInsert);

			pstmt.setString(i++, trafficAlert.alert_id);
			pstmt.setString(i++, Tech_Alarm_Base.ORIGIN_INFERENCE);
			pstmt.setByte(i++, trafficAlert.zoneId);

			pstmt.setInt(i++, 0); // link_id
			pstmt.setTimestamp(i++, new Timestamp(trafficAlert.detectDate));
			pstmt.setBoolean(i++, trafficAlert.eway_Flag); // eway_flag

			pstmt.setInt(i++, trafficAlert.startPoint); // s_node_id
			pstmt.setInt(i++, trafficAlert.endPoint); // e_node_id
			pstmt.setString(i++, ""); // equip_id

			pstmt.setInt(i++, 0); // alert_code
			pstmt.setString(i++, ""); // alert desc
			pstmt.setString(i++, trafficAlert.qualif + ""); // qualif

			pstmt.setString(i++, ""); // region_name
			pstmt.setShort(i++, (short) 0); // ss_no
			pstmt.setShort(i++, (short) 0); // sa_no

			pstmt.setShort(i++, (short) 0); // site_id
			pstmt.setShort(i++, trafficAlert.eway_dir); // dir
			pstmt.setInt(i++, trafficAlert.duration);

			pstmt.setString(i++, ""); // mintes_flag
			pstmt.setString(i++, trafficAlert.roadname);
			pstmt.setInt(i++, trafficAlert.segment_id);

			pstmt.setString(i++, trafficAlert.userId);
			pstmt.setTimestamp(i++, new Timestamp(trafficAlert.ackDate));
			pstmt.setFloat(i++, trafficAlert.start_km_mark); // start km

			pstmt.setFloat(i++, trafficAlert.end_km_mark); // end km

			pstmt.executeUpdate();
			// conn.commit();
		} catch (SQLException e) {
			// DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void save(Traffic_Alert_ST trafficAlert) throws SQLException {
		final String alertInsert = "insert into dbo.TRAFFIC_ALERT (" + "ALERT_ID,ALERT_SOURCE,ZONE_ID,"
				+ "LINK_ID,DATE_TIME,EWAY_FLAG," + "S_NODE_ID,E_NODE_ID,EQUIP_ID," + "ALERT_CODE,ALERT_DESC,QUALIF,"
				+ "REGION_NAME,SS_NO,SA_NO," + "SITE_ID,DIR,DURATION," + "MINUTES_FLAG,ROAD_NAME,SEGMENT_ID,"
				+ "user_id,ACK_TIME,START_KM,"
				+ "END_KM) values (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ? )";

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			int i = 1;
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(alertInsert);

			pstmt.setString(i++, trafficAlert.alert_id);
			pstmt.setString(i++, Tech_Alarm_Base.ORIGIN_ST);
			pstmt.setByte(i++, trafficAlert.zoneId);

			pstmt.setInt(i++, 0); // link_id
			pstmt.setTimestamp(i++, new Timestamp(trafficAlert.detectDate));
			pstmt.setInt(i++, 1); // eway_flag

			pstmt.setInt(i++, 0); // s_node_id
			pstmt.setInt(i++, 0); // e_node_id
			pstmt.setString(i++, trafficAlert.equipmentId); // equip_id

			pstmt.setString(i++, ""); // alert_code
			pstmt.setString(i++, trafficAlert.alertDescription); // alert desc
			pstmt.setString(i++, String.valueOf(trafficAlert.qualif)); // qualif

			pstmt.setString(i++, ""); // region_name
			pstmt.setShort(i++, (short) 0); // ss_no
			pstmt.setShort(i++, (short) 0); // sa_no

			pstmt.setShort(i++, (short) 0); // site_id
			pstmt.setShort(i++, (short) 0); // dir
			pstmt.setShort(i++, (short) 0); // duration

			pstmt.setString(i++, ""); // minutes_flag
			pstmt.setString(i++, trafficAlert.roadName);
			pstmt.setInt(i++, 0); // segment_id

			pstmt.setString(i++, trafficAlert.userId);
			pstmt.setTimestamp(i++, new Timestamp(trafficAlert.ackDate));
			pstmt.setFloat(i++, 0); // start km

			pstmt.setFloat(i++, 0); // end km

			pstmt.executeUpdate();
			// conn.commit();
		} catch (SQLException e) {
			// DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static Traffic_Alert_Inference[] getAllAID() throws SQLException {
		final String sql = "SELECT ALERT_ID,ALERT_SOURCE,ZONE_ID," + "LINK_ID,DATE_TIME,EWAY_FLAG,"
				+ "S_NODE_ID,E_NODE_ID,EQUIP_ID," + "ALERT_CODE,ALERT_DESC,QUALIF," + "REGION_NAME,SS_NO,SA_NO,"
				+ "SITE_ID,DIR,DURATION," + "MINUTES_FLAG,ROAD_NAME,SEGMENT_ID," + "user_id,ACK_TIME,START_KM,"
				+ "END_KM FROM dbo.TRAFFIC_ALERT WHERE ALERT_SOURCE=?";

		PreparedStatement ps = null;
		Connection conn = null;
		ResultSet rs = null;

		try {
			conn = DB_Connection.getOperationConnection();
			ps = conn.prepareStatement(sql);
			ps.setString(1, Tech_Alarm_Base.ORIGIN_INFERENCE);
			rs = ps.executeQuery();
			List<Traffic_Alert_Inference> list = new LinkedList<Traffic_Alert_Inference>();

			while (rs.next()) {
				Traffic_Alert_Inference alert = new Traffic_Alert_Inference();
				alert.alert_id = GlobalVars.ChangeNull(rs.getString("ALERT_ID"));
				alert.zoneId = rs.getByte("ZONE_ID");

				// link_id no use
				alert.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();
				alert.eway_Flag = rs.getBoolean("EWAY_FLAG");

				alert.startPoint = rs.getInt("S_NODE_ID");
				alert.endPoint = rs.getInt("E_NODE_ID");
				// equip_id nouse

				// alert_code nouse
				// alert desc nouse
				String temp = GlobalVars.ChangeNull(rs.getString("QUALIF"));// qualif
				if (temp != null && temp.length() >= 1)
					alert.qualif = temp.charAt(0);
				else
					alert.qualif = ' ';

				// region_name
				// ss_no
				// sa_no

				// site_id
				alert.eway_dir = rs.getShort("DIR");
				alert.duration = rs.getInt("DURATION");

				// mintes_flag
				alert.roadname = GlobalVars.ChangeNull(rs.getString("ROAD_NAME"));
				alert.segment_id = rs.getInt("SEGMENT_ID");

				alert.userId = GlobalVars.ChangeNull(rs.getString("user_id"));
				alert.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				alert.start_km_mark = rs.getFloat("START_KM"); // start km

				alert.end_km_mark = rs.getFloat("END_KM"); // end km

				list.add(alert);
			} // while
			return list.toArray(new Traffic_Alert_Inference[0]);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	public static void delete(Traffic_Alert_EMAS alert) throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("delete from dbo.TRAFFIC_ALERT where ALERT_ID=?");
			pstmt.setString(1, alert.alert_id);
			pstmt.executeUpdate();
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void delete(itransport.Traffic_Alert_EA alert) throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("delete from dbo.TRAFFIC_ALERT where ALERT_ID=?");
			pstmt.setString(1, alert.alertID);
			pstmt.executeUpdate();
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void delete(Traffic_Alert_ST alert) throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("delete from dbo.TRAFFIC_ALERT where ALERT_ID=?");
			pstmt.setString(1, alert.alert_id);
			pstmt.executeUpdate();
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void deleteAllEMAS() throws SQLException {
		deleteAll(Tech_Alarm_Base.ORIGIN_EMAS);
	}

	public static void deleteAllGLIDE() throws SQLException {
		deleteAll(Tech_Alarm_Base.ORIGIN_GLIDE);
	}

	public static void deleteAllST() throws SQLException {
		deleteAll(Tech_Alarm_Base.ORIGIN_ST);
	}

	public static void deleteAllEA() throws SQLException {
		deleteAll(Tech_Alarm_Base.ORIGIN_EA);
	}

	// public static void deleteAllAID() throws SQLException {
	// deleteAll(Tech_Alarm_Base.ORIGIN_INFERENCE);
	// }

	private static void deleteAll(String origin) throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			int i = 1;
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("delete from dbo.TRAFFIC_ALERT where ALERT_SOURCE=?");
			pstmt.setString(i++, origin);
			pstmt.executeUpdate();
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void delete(Traffic_Alert_GLIDE alert) throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("delete from dbo.TRAFFIC_ALERT where ALERT_ID=?");
			pstmt.setString(1, alert.alert_id);
			pstmt.executeUpdate();
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void delete(Traffic_Alert_Inference alert) throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("delete from dbo.TRAFFIC_ALERT where ALERT_ID=?");
			pstmt.setString(1, alert.alert_id);
			pstmt.executeUpdate();
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

//	public static void main(String[] args) throws Exception {
//		String propertiesFile = args[0];
//		try {
//			if (!Configs.loadProperties(propertiesFile)) { // properties must be
//															// loaded before
//															// doing anything
//				System.out.println("Load properties file " + propertiesFile
//						+ " failed");
//				System.exit(0);
//			}
//			// init database connection before any database operation
//			GlobalVars.initDBPools();
//			Traffic_Alert_Inference[] temp = getAllAID();
//			for (int i = 0; i < temp.length; i++)
//				System.out.println(temp[i].toString());
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//	}
}
