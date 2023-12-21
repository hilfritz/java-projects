package itransport.oim.oie.db.his;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Iterator;

import org.apache.log4j.Logger;

import itransport.PMCS;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: This class is used to write PMCS measure to table
 * HIST_PMCS_MEASURE
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author: Wang DongYun
 * @version 1.0, 10 Jun 2003
 */

public class DB_His_PMCS_Measure {
	private static Logger log = Logger.getLogger(DB_His_PMCS_Measure.class);

	public static long getLastestDate() throws SQLException {
		final String sql = "SELECT max(DATE_TIME) FROM dbo.HIST_PMCS_MEASURE WHERE DATE_TIME<=?";
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			ps = conn.prepareStatement(sql);
			ps.setTimestamp(1, new java.sql.Timestamp(System.currentTimeMillis()));
			// ps.setDate(1, new
			// java.sql.Date(System.currentTimeMillis()));//wrong
			rs = ps.executeQuery();
			if (rs.next()) {
				java.sql.Timestamp dt = rs.getTimestamp(1);
				// java.sql.Date dt = rs.getDate(1);//wrong
				if (dt != null) {
					log.debug("DB_His_PMCS_Measure.getLastestDate=" + dt.toString());
					return dt.getTime();
				}
			}
			return 0;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	public static void save(long DetectDate, String EquipmentId, short MeasureTypeCode, float Measure)
			throws SQLException {
		final String sql = "INSERT INTO dbo.HIST_PMCS_MEASURE (EQUIP_ID,"
				+ "DATE_TIME,MEASURE_CODE,MEASURE) values (?,?,?,?)";
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(sql);
			int i = 1;
			pstmt.setString(i++, EquipmentId);
			pstmt.setTimestamp(i++, new Timestamp(DetectDate));
			pstmt.setShort(i++, MeasureTypeCode);
			pstmt.setFloat(i++, Measure);
			pstmt.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void saveBatch(java.util.List<PMCS> list) throws SQLException {
		final String sql = "INSERT INTO dbo.HIST_PMCS_MEASURE (EQUIP_ID,"
				+ "DATE_TIME,MEASURE_CODE,MEASURE) values (?,?,?,?)";
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			ps = conn.prepareStatement(sql);
			Iterator<PMCS> it = list.iterator();
			while (it.hasNext()) {
				PMCS data = it.next();
				int i = 1;
				ps.setString(i++, data.equipmentId);
				ps.setTimestamp(i++, new Timestamp(data.PMCSDT));
				ps.setShort(i++, data.PMCSType);
				ps.setFloat(i++, data.PMCSValue);
				ps.addBatch();
			}
			ps.executeBatch();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(ps);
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
//			DB_His_PMCS_Measure.save(System.currentTimeMillis(), "test",
//					(short) 0, 4.5f);
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//	}
}
