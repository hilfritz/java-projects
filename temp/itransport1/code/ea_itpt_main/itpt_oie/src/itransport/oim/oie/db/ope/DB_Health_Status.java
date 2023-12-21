package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.oim.oie.db.his.DB_His_Emas_Pmcs_Rt_Attr;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.System_ID;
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
 * @author: Wang Dongyun
 * @version 1.0, 10 Jun 2003
 */

public class DB_Health_Status {
	private static Logger log = Logger.getLogger(DB_Health_Status.class);
	public final static short STATUS_GOOD = 0;
	public final static short STATUS_BAD = 1;

	/** Save system status to DB */
	// public static boolean saveTo_GIS_SYS_HEALTH_CONN(long detectionTime,
	// short status, String equipmentId) throws
	// SQLException {
	// return saveTo_GIS_SYS_HEALTH_CONN(detectionTime, status, equipmentId);
	// }

//	public static Timestamp getOIEUpTime_Fallback() throws SQLException {
//		Connection conn = null;
//		try {
//			conn = DB_Connection.getFallbackConnection();
//			return getOIEUpTime(conn);
//		} catch (SQLException e) {
//			throw e;
//		} finally {
//			DB_Connection.close(conn);
//		}
//	}

	public static Timestamp getOIEUpTime_Platform() throws SQLException {
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			return getOIEUpTime(conn);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(conn);
		}
	}

	private static Timestamp getOIEUpTime(Connection conn) throws SQLException {
		String system_id = System_ID.OI_ENGINE;
		final String query = "select DATE_TIME from gisdbo.GIS_SYS_HEALTH_CONN where CONN_ID=? and STATUS=?";

		PreparedStatement ps = null;
		ResultSet rsinfo = null;
		Timestamp downTime = null;
		try {
			ps = conn.prepareStatement(query);
			ps.setString(1, system_id);
			ps.setString(2, Short.toString(STATUS_GOOD));
			rsinfo = ps.executeQuery();
			if (rsinfo.next()) {
				downTime = rsinfo.getTimestamp(1);
				if (downTime != null) {
					return downTime;
				}
			}
			throw new SQLException("Date Time Not Found For System ID=" + system_id);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rsinfo);
			DB_Connection.close(ps);
		}
	}

	public static Timestamp getConnDownTime(String equipmentId) {
		final String query = "select DATE_TIME from gisdbo.GIS_SYS_HEALTH_CONN where CONN_ID=? and STATUS='1'";

		PreparedStatement ps = null;
		Connection conn = null;
		ResultSet rsinfo = null;
		Timestamp downTime = null;
		try {
			conn = DB_Connection.getOperationConnection();
			ps = conn.prepareStatement(query);
			ps.setString(1, equipmentId);
			rsinfo = ps.executeQuery();
			if (rsinfo.next()) {
				downTime = GlobalVars.ChangeNull(rsinfo.getTimestamp(1));
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rsinfo);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
		return downTime;
	}

	private static void updateGIS_SYS_HEALTH_CONN(long detectionTime, short status, String equipmentId) {
		final String uquery = "update gisdbo.GIS_SYS_HEALTH_CONN set DATE_TIME=?, STATUS=? where CONN_ID=?";
		// update GIS_SYS_HEALTH_CONN

		Connection conn = null;
		PreparedStatement ps = null;
		try {
			conn = DB_Connection.getOperationConnection();
			ps = conn.prepareStatement(uquery);
			ps.setTimestamp(1, new Timestamp(detectionTime));
			ps.setString(2, Short.toString(status));
			ps.setString(3, equipmentId);
			ps.executeUpdate();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	private static void updateGIS_SYS_HEALTH_CONN(short status, String equipmentId) {
		final String uquery = "update gisdbo.GIS_SYS_HEALTH_CONN set STATUS=? where CONN_ID=?";
		// update GIS_SYS_HEALTH_CONN

		Connection conn = null;
		PreparedStatement ps = null;
		try {
			conn = DB_Connection.getOperationConnection();
			ps = conn.prepareStatement(uquery);
			ps.setString(1, Short.toString(status));
			ps.setString(2, equipmentId);
			ps.executeUpdate();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	// Update historical health status
	public static boolean saveTo_GIS_SYS_HEALTH_CONN(long detectionTime, short status, String equipmentId)
			throws SQLException {
		final String iquery = "insert into dbo.HIST_HEALTH_STATUS (SYS_ID,DOWN_TIME,UP_TIME) values (?,?,?)";
		Connection histConn = null;
		PreparedStatement ps = null;
		Timestamp downTime = null;

		boolean flag = false;
		if (status == STATUS_GOOD) { // need to write to historical database
			// get the down time first
			downTime = getConnDownTime(equipmentId);
		}
		updateGIS_SYS_HEALTH_CONN(detectionTime, status, equipmentId);

//		if (GlobalVars.isFallbackMode()) {
//			return true;
//		}

		if (status == STATUS_GOOD && downTime != null) { // need to write to
															// historical
															// database
			try {
				histConn = DB_Connection.getHistoryConnection();
				ps = histConn.prepareStatement(iquery);
				ps.setString(1, equipmentId);
				ps.setTimestamp(2, downTime);
				ps.setTimestamp(3, new Timestamp(detectionTime));
				ps.executeUpdate();
				flag = true;
			} catch (SQLException e) {
				flag = false;
				throw e;
			} finally {
				DB_Connection.close(ps);
				DB_Connection.close(histConn);
			}
		}
		return flag;
	}

	// Only used by OIE to update its own status
	public static boolean saveTo_GIS_SYS_HEALTH_CONN(short status, String equipmentId) throws SQLException {
		final String iquery = "insert into dbo.HIST_HEALTH_STATUS (SYS_ID,DOWN_TIME,UP_TIME) values (?,?,?)";
		Connection histConn = null;
		PreparedStatement ps = null;
		Timestamp downTime = null;

		boolean flag = false;
		if (status == STATUS_GOOD) { // need to write to historical database
			// get the down time first
			downTime = getConnDownTime(equipmentId);
		}
		updateGIS_SYS_HEALTH_CONN(status, equipmentId);

//		if (GlobalVars.isFallbackMode()) {
//			return true;
//		}

		if (status == STATUS_GOOD && downTime != null) { // need to write to
															// historical
															// database
			try {
				histConn = DB_Connection.getHistoryConnection();
				ps = histConn.prepareStatement(iquery);
				ps.setString(1, equipmentId);
				ps.setTimestamp(2, downTime);
				ps.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
				ps.executeUpdate();
				flag = true;
			} catch (SQLException e) {
				flag = false;
				throw e;
			} finally {
				DB_Connection.close(ps);
				DB_Connection.close(histConn);
			}
		}
		return flag;
	}

	private static Timestamp getNodeDownTime(long detectionTime, String equipmentId) {
		final String query = "select DATE_TIME from gisdbo.GIS_SYS_HEALTH_NODE where SYS_ID=? and STATUS='1'";
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rsinfo = null;
		Timestamp downTime = null;
		try {
			conn = DB_Connection.getOperationConnection();
			ps = conn.prepareStatement(query);
			ps.setString(1, equipmentId);
			rsinfo = ps.executeQuery();
			if (rsinfo.next()) {
				downTime = GlobalVars.ChangeNull(rsinfo.getTimestamp(1));
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rsinfo);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
		return downTime;
	}

	public static int getDownNodesCount() {
		// return the number of node which is down
		final String uquery = "select count(*) from gisdbo.GIS_SYS_HEALTH_NODE where STATUS='1'";
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		int count = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			ps = conn.prepareStatement(uquery);
			rs = ps.executeQuery();
			if (rs.next()) {
				count = rs.getInt(1);
			}
			return count;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return count;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	public static int getDownCommCount() {
		final String query = "select count(*) from gisdbo.GIS_SYS_HEALTH_CONN where STATUS='1'";
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rsinfo = null;
		int count = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			ps = conn.prepareStatement(query);
			rsinfo = ps.executeQuery();
			if (rsinfo.next()) {
				count = rsinfo.getInt(1);
			}
			return count;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return count;
		} finally {
			DB_Connection.close(rsinfo);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	public static int getStatus(String conn_id) throws SQLException {
		final String query = "Select STATUS from gisdbo.GIS_SYS_HEALTH_CONN where CONN_ID=?";
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rsinfo = null;
		try {
			conn = DB_Connection.getOperationConnection();
			ps = conn.prepareStatement(query);
			ps.setString(1, conn_id);

			rsinfo = ps.executeQuery();
			if (rsinfo.next()) {
				return rsinfo.getInt(1);
			} else {
				throw new SQLException("No Status Found for Conn ID=" + conn_id);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rsinfo);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	/** Save system status to DB */
	private static void updateGIS_SYS_HEALTH_NODE(long detectionTime, short status, String equipmentId) {
		final String uquery = "update gisdbo.GIS_SYS_HEALTH_NODE set DATE_TIME=?, STATUS=? where SYS_ID=?";

		Connection conn = null;
		PreparedStatement ps = null;

		try {
			// update GIS_SYS_HEALTH_NODE
			conn = DB_Connection.getOperationConnection();
			ps = conn.prepareStatement(uquery);
			ps.setTimestamp(1, new Timestamp(detectionTime));
			ps.setString(2, Short.toString(status));
			ps.setString(3, equipmentId);
			ps.executeUpdate();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	// Update of historical database
	public static boolean saveTo_GIS_SYS_HEALTH_NODE(long detectionTime, short status, String equipmentId) {
		final String iquery = "insert into dbo.HIST_HEALTH_STATUS (SYS_ID,DOWN_TIME,UP_TIME) values (?,?,?)";
		Connection histConn = null;
		PreparedStatement ps = null;
		Timestamp downTime = null;
		boolean flag = false;

		if (status == STATUS_GOOD) { // need to write to historical database
			// get the down time first
			downTime = getNodeDownTime(detectionTime, equipmentId);
		}

		updateGIS_SYS_HEALTH_NODE(detectionTime, status, equipmentId);

		if (status == STATUS_GOOD && downTime != null) { // neet to write to
															// historical
															// database
			try {
				histConn = DB_Connection.getHistoryConnection();
				ps = histConn.prepareStatement(iquery);
				ps.setString(1, equipmentId);
				ps.setTimestamp(2, downTime);
				ps.setTimestamp(3, new Timestamp(detectionTime));
				ps.executeUpdate();
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
			} finally {
				DB_Connection.close(ps);
				DB_Connection.close(histConn);
			}
		}
		flag = true;
		return flag;
	}

	// added by chen gang, Mar. 26, 2004, to set all emas equipment down
	public static void setEMASEquipDown() {
		final String sqlConn1 = "UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?,STATUS=? WHERE CONN_ID like 'ccfls_%'";
		final String sqlConn2 = "UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?,STATUS=? WHERE CONN_ID like 'pc%'";
		final String sqlConn3 = "UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?,STATUS=? WHERE CONN_ID like 'avmat_%'";
		// String sqlConn4 =
		// "UPDATE gisdbo.GIS_SYS_HEALTH_CONN SET DATE_TIME=?,STATUS=? WHERE
		// CONN_ID='avmat_cc1'";

		final String sqlNode1 = "UPDATE gisdbo.GIS_SYS_HEALTH_NODE SET DATE_TIME=?,STATUS=? WHERE SYS_ID like 'ccmac_%'";
		final String sqlNode2 = "UPDATE gisdbo.GIS_SYS_HEALTH_NODE SET DATE_TIME=?,STATUS=? WHERE SYS_ID like 'cchor_%'";
		final String sqlNode3 = "UPDATE gisdbo.GIS_SYS_HEALTH_NODE SET DATE_TIME=?,STATUS=? WHERE SYS_ID like 'ccapp_%'";
		final String sqlNode4 = "UPDATE gisdbo.GIS_SYS_HEALTH_NODE SET DATE_TIME=?,STATUS=? WHERE SYS_ID like 'cctac_%'";

		setDBStatusToDown(sqlConn1);
		setDBStatusToDown(sqlConn2);
		setDBStatusToDown(sqlConn3);
		// setDBStatusToDown(sqlConn4);

		setDBStatusToDown(sqlNode1);
		setDBStatusToDown(sqlNode2);
		setDBStatusToDown(sqlNode3);
		setDBStatusToDown(sqlNode4);
	}

	// ST oct 2010: added for EA
	public static void setEAEquipDown() {
		final String sqlNode1 = "UPDATE gisdbo.GIS_SYS_HEALTH_NODE SET DATE_TIME=?,STATUS=? WHERE SYS_ID like '%EA%'";

		setDBStatusToDown(sqlNode1);
	}

	private static void setDBStatusToDown(String sql) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			log.info("Retrieve data from DB table: "+sql);
			conn = DB_Connection.getOperationConnection();
			ps = conn.prepareStatement(sql);
			int i = 1;
			ps.setTimestamp(i++, new Timestamp(System.currentTimeMillis()));
			ps.setString(i++, Short.toString(STATUS_BAD));
			ps.executeUpdate();
			log.info("Successfully retrieve data from DB table: "+sql);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	/**
	 * added April 14, 2005, Chen Gang
	 * 
	 * @param class_id String
	 * @throws SQLException
	 * @return String[]
	 */
	public static String[] getEqtID(String class_id) throws SQLException {
		final String query = "Select CONN_ID from gisdbo.GIS_SYS_HEALTH_CONN where substr(CONN_ID,3,3)=?";
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<String> list = new LinkedList<String>();
		try {
			conn = DB_Connection.getOperationConnection();
			ps = conn.prepareStatement(query);
			ps.setString(1, class_id);

			rs = ps.executeQuery();
			while (rs.next()) {
				list.add(rs.getString(1));
			}
			return list.toArray(new String[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	// select a.conn_id, a.status from gisdbo.gis_sys_health_conn a,
	// eac_sys_health_mapping b where a.CONN_ID = b.CONN_ID
	public static HashMap<String, String> getEASubsystemStatus() throws SQLException {
		final String query = "select a.conn_id, a.status from gisdbo.gis_sys_health_conn a, "
				+ "eac_sys_health_mapping b where a.CONN_ID = b.CONN_ID";
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		HashMap<String, String> map = new HashMap<String, String>();
		try {
			conn = DB_Connection.getOperationConnection();
			ps = conn.prepareStatement(query);

			rs = ps.executeQuery();
			while (rs.next()) {
				map.put(rs.getString(1), rs.getString(2));
			}
			return map;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}
}
