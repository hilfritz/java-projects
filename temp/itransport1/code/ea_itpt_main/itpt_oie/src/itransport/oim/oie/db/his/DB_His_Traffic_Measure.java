package itransport.oim.oie.db.his;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.EMASLaneTrafficMeasure;
import itransport.EMASTrafficMeasure;
import itransport.oim.oie.util.Configs;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class DB_His_Traffic_Measure {
	private static Logger log = Logger.getLogger(DB_His_Traffic_Measure.class);
	private static int DATE_THRESHOLD = 7;

	public static long getLastestEmasDate() throws SQLException {
		return getLastestDate("dbo.HIST_EMAS_TRAFFIC_MEASURE");
	}

	public static long getLastestEmasLaneDate(int measureType) throws SQLException {
		return getLastestDate("dbo.HIST_EMAS_LANE_TRAFFIC_MEASURE", measureType);
	}

	public static long getLastestEADate() throws SQLException {
		return getLastestDate("dbo.HIST_EAC_TRAFFIC_MEASURE");
	}

	private static long getLastestDate(String tableName) throws SQLException {
		final String sql = "SELECT max(DATE_TIME) FROM " + tableName + " WHERE DATE_TIME<=?";
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			ps = conn.prepareStatement(sql);
			ps.setTimestamp(1, new java.sql.Timestamp(System.currentTimeMillis()));
			log.info("Retrieve data from DB table: "+tableName);
			ps.setQueryTimeout(Configs.getHistTrafficMeasureEaTimeout());
			rs = ps.executeQuery();
			if (rs.next()) {
				java.sql.Timestamp dt = rs.getTimestamp(1);
				if (dt != null) {

					// //////////////version 6.14 ///// add one minute ////////
					long t = dt.getTime();
					long m = 1 * 60 * 1000;
					java.sql.Timestamp newdt = new java.sql.Timestamp(t + m);
					// ///////////////////////////////////////////////////

					log.debug("DB_His_Traffic_Measure.getLastestDate + 1 Minute =" + newdt.toString());
					return newdt.getTime();
				}
			}
			log.info("Successfully retrieve data from DB table: "+tableName);
			return System.currentTimeMillis();
		} catch (SQLException e) {
			log.error("Table have error" +tableName + " Error message: " + e.getMessage());
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	private static long getLastestDate(String tableName, int measureType) throws SQLException {
		// final String sql = "SELECT max(DATE_TIME) FROM " + tableName
		// + " WHERE DATE_TIME<=? AND MEASURE_TYPE = ?";
		final String sql = "SELECT max(DATE_TIME) FROM " + tableName + " WHERE DATE_TIME > SYSDATE-" + DATE_THRESHOLD
				+ " AND DATE_TIME<=? AND MEASURE_TYPE = ?"; // Faster
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			ps = conn.prepareStatement(sql);
			ps.setTimestamp(1, new java.sql.Timestamp(System.currentTimeMillis()));
			ps.setInt(2, measureType);
			rs = ps.executeQuery();
			if (rs.next()) {
				java.sql.Timestamp dt = rs.getTimestamp(1);
				if (dt != null) {

					// //////////////version 6.14 ///// add one minute ////////
					long t = dt.getTime();
					long m = 1 * 60 * 1000;
					java.sql.Timestamp newdt = new java.sql.Timestamp(t + m);
					// ///////////////////////////////////////////////////

					log.debug("DB_His_Traffic_Measure.getLastestDate + 1 Minute =" + newdt.toString());
					return newdt.getTime();
				}
			}
			// return System.currentTimeMillis();
			// Not found
			Calendar cal = Calendar.getInstance();
			cal.add(Calendar.DATE, -DATE_THRESHOLD);
			return cal.getTime().getTime();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	public static void saveBatch(itransportEA.EATrafficMeasure[] tmList) throws SQLException {
		log.debug("DB_His_Traffic_Measure saveEATrafficMeasure START. size=" + tmList.length);
		final String sql = "INSERT INTO dbo.HIST_EAC_TRAFFIC_MEASURE(EQUIP_ID, DATE_TIME, LANE_ID, LANE_TYPE, MEASURE_TYPE, VOL, OCC, SPEED,"
				+ "HEADWAY,CLASS1, CLASS2, CLASS3, CLASS4, CLASS5) values " + "(?,?,?,?, ?,?,?,?, ?,?,?, ?,?,?)";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);

			for (itransportEA.EATrafficMeasure tm : tmList) {
				int i = 1;
				st.setString(i++, tm.equipID);
				st.setTimestamp(i++, new Timestamp(tm.detTime));
				st.setShort(i++, tm.laneID);
				st.setShort(i++, tm.laneType);
				st.setShort(i++, tm.measureType);
				st.setInt(i++, tm.volume);
				st.setShort(i++, tm.averageOccupancy);
				st.setFloat(i++, tm.averageSpeed);
				st.setFloat(i++, tm.averageHeadway);
				st.setInt(i++, tm.classCount1);
				st.setInt(i++, tm.classCount2);
				st.setInt(i++, tm.classCount3);
				st.setInt(i++, tm.classCount4);
				st.setInt(i++, tm.classCount5);

				st.addBatch();
			}
			st.executeBatch();
			DB_Connection.commit(con);

			log.debug("DB_His_Traffic_Measure saveEATrafficMeasure END. size=" + tmList.length);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(st);
			DB_Connection.close(rs);
			DB_Connection.close(con);
		}

	}

	public static void save(itransport.EMASTrafficMeasure tm) throws SQLException {
		final String sql = "INSERT INTO dbo.HIST_EMAS_TRAFFIC_MEASURE(LINK_ID,DATE_TIME,VOL,  OCC,SPEED,HEADWAY,  DELAY,VEH_LENGTH,FLOW1,  FLOW2,FLOW3,FLOW4,  FLOW5) VALUES (?,?,?,  ?,?,?,  ?,?,?,  ?,?,?, ?)";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setInt(i++, tm.LinkId);
			st.setTimestamp(i++, new Timestamp(tm.dateTime));
			st.setShort(i++, tm.FlowForAllVehicles);

			st.setFloat(i++, tm.AverageOccupancyRate);
			st.setShort(i++, tm.AverageSpeed);
			st.setShort(i++, tm.AverageHeadway);

			st.setShort(i++, tm.AverageDelay);
			st.setShort(i++, tm.AverageVehicleLength);
			st.setShort(i++, tm.FlowOfClass1Vehicle);

			st.setShort(i++, tm.FlowOfClass2Vehicle);
			st.setShort(i++, tm.FlowOfClass3Vehicle);
			st.setShort(i++, tm.FlowOfClass4Vehicle);

			st.setShort(i++, tm.FlowOfClass5Vehicle);
			st.executeUpdate();
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(st);
			DB_Connection.close(rs);
			DB_Connection.close(con);
		}
	}

	// version 6.15 set to manual commit mode
	public static void saveBatch(List<EMASTrafficMeasure> list) throws SQLException {
		final String sql = "INSERT INTO dbo.HIST_EMAS_TRAFFIC_MEASURE(LINK_ID,DATE_TIME,VOL,  OCC,SPEED,HEADWAY,  DELAY,VEH_LENGTH,FLOW1,  FLOW2,FLOW3,FLOW4,  FLOW5) VALUES (?,?,?,  ?,?,?,  ?,?,?,  ?,?,?, ?)";
		Connection conn = null;
		PreparedStatement st = null;
		try {
			// conn = DB_Connection.getHistoryConnection();
			conn = DB_Connection.getHistoryConnection(false);
			st = conn.prepareStatement(sql);
			Iterator<EMASTrafficMeasure> it = list.iterator();
			while (it.hasNext()) {
				EMASTrafficMeasure tm = it.next();
				int i = 1;
				st.setInt(i++, tm.LinkId);
				st.setTimestamp(i++, new Timestamp(tm.dateTime));
				st.setShort(i++, tm.FlowForAllVehicles);

				st.setFloat(i++, tm.AverageOccupancyRate);
				st.setShort(i++, tm.AverageSpeed);
				st.setShort(i++, tm.AverageHeadway);

				st.setShort(i++, tm.AverageDelay);
				st.setShort(i++, tm.AverageVehicleLength);
				st.setShort(i++, tm.FlowOfClass1Vehicle);

				st.setShort(i++, tm.FlowOfClass2Vehicle);
				st.setShort(i++, tm.FlowOfClass3Vehicle);
				st.setShort(i++, tm.FlowOfClass4Vehicle);

				st.setShort(i++, tm.FlowOfClass5Vehicle);

				st.addBatch();
			}
			st.executeBatch();
			DB_Connection.commit(conn);

		} // try
		catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(st);
			DB_Connection.close(conn);
		}
	}

	public static void saveBatch(itransport.TCSTrafficMeasure[] trafficMeasures) throws SQLException {
		log.debug("DB_His_Traffic_Measure saveTCSTrafficMeasure START. size=" + trafficMeasures.length);
		final String sql = "INSERT INTO dbo.HIST_TCS_TRAFFIC_MEASURE(EQUIP_ID, DATE_TIME, DIR, LANE_ID, VOL, OCC, SPEED, "
				+ "HEADWAY, CLASS1, CLASS2, CLASS3, CLASS4, CLASS5, MEASURE_TYPE) values "
				+ "(?,?,?,?, ?,?,?,?, ?,?,?,?, ?,?)";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);

			for (itransport.TCSTrafficMeasure tm : trafficMeasures) {
				int i = 1;
				st.setString(i++, tm.equipID);
				st.setTimestamp(i++, new Timestamp(tm.dateTime));
				st.setShort(i++, tm.dir);
				st.setShort(i++, tm.laneID);
				st.setInt(i++, tm.volume);
				st.setShort(i++, tm.averageOccupancy);
				st.setFloat(i++, tm.averageSpeed);
				st.setFloat(i++, tm.averageHeadway);
				st.setInt(i++, tm.classCount1);
				st.setInt(i++, tm.classCount2);
				st.setInt(i++, tm.classCount3);
				st.setInt(i++, tm.classCount4);
				st.setInt(i++, tm.classCount5);
				st.setShort(i++, tm.measureType);

				st.addBatch();
			}
			st.executeBatch();
			DB_Connection.commit(con);

			log.debug("DB_His_Traffic_Measure saveTCSTrafficMeasure END. size=" + trafficMeasures.length);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(st);
			DB_Connection.close(rs);
			DB_Connection.close(con);
		}

	}

	public static void save(itransport.EMASLaneTrafficMeasure tm, int measureType) throws SQLException {
		final String sql = "INSERT INTO dbo.HIST_EMAS_LANE_TRAFFIC_MEASURE(LINK_ID,DATE_TIME,MEASURE_TYPE,  LANE,VOL,OCC,  SPEED,HEADWAY,DELAY,  VEH_LENGTH,FLOW1,FLOW2,  FLOW3,FLOW4,FLOW5) VALUES (?,?,?,  ?,?,?,  ?,?,?,  ?,?,?,  ?,?,?)";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setInt(i++, tm.LinkId);
			st.setTimestamp(i++, new Timestamp(tm.dateTime));
			st.setInt(i++, measureType);

			st.setShort(i++, tm.laneID);
			st.setShort(i++, tm.FlowForAllVehicles);
			st.setFloat(i++, tm.AverageOccupancyRate);

			st.setShort(i++, tm.AverageSpeed);
			st.setShort(i++, tm.AverageHeadway);
			st.setShort(i++, tm.AverageDelay);

			st.setShort(i++, tm.AverageVehicleLength);
			st.setShort(i++, tm.FlowOfClass1Vehicle);
			st.setShort(i++, tm.FlowOfClass2Vehicle);

			st.setShort(i++, tm.FlowOfClass3Vehicle);
			st.setShort(i++, tm.FlowOfClass4Vehicle);
			st.setShort(i++, tm.FlowOfClass5Vehicle);

			st.executeUpdate();
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(st);
			DB_Connection.close(rs);
			DB_Connection.close(con);
		}
	}

	public static void saveBatch(List<EMASLaneTrafficMeasure> list, int measureType) throws SQLException {
		final String sql = "INSERT INTO dbo.HIST_EMAS_LANE_TRAFFIC_MEASURE(LINK_ID,DATE_TIME,MEASURE_TYPE,  LANE,VOL,OCC,  SPEED,HEADWAY,DELAY,  VEH_LENGTH,FLOW1,FLOW2,  FLOW3,FLOW4,FLOW5) VALUES (?,?,?,  ?,?,?,  ?,?,?,  ?,?,?,  ?,?,?)";
		Connection conn = null;
		PreparedStatement st = null;
		try {
			// conn = DB_Connection.getHistoryConnection();
			conn = DB_Connection.getHistoryConnection(false);
			st = conn.prepareStatement(sql);
			Iterator<EMASLaneTrafficMeasure> it = list.iterator();
			while (it.hasNext()) {
				EMASLaneTrafficMeasure tm = it.next();
				int i = 1;
				st.setInt(i++, tm.LinkId);
				st.setTimestamp(i++, new Timestamp(tm.dateTime));
				st.setInt(i++, measureType);

				st.setShort(i++, tm.laneID);
				st.setShort(i++, tm.FlowForAllVehicles);
				st.setFloat(i++, tm.AverageOccupancyRate);

				st.setShort(i++, tm.AverageSpeed);
				st.setShort(i++, tm.AverageHeadway);
				st.setShort(i++, tm.AverageDelay);

				st.setShort(i++, tm.AverageVehicleLength);
				st.setShort(i++, tm.FlowOfClass1Vehicle);
				st.setShort(i++, tm.FlowOfClass2Vehicle);

				st.setShort(i++, tm.FlowOfClass3Vehicle);
				st.setShort(i++, tm.FlowOfClass4Vehicle);
				st.setShort(i++, tm.FlowOfClass5Vehicle);

				st.addBatch();
			}
			st.executeBatch();
			DB_Connection.commit(conn);

		} // try
		catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(st);
			DB_Connection.close(conn);
		}
	}

}
