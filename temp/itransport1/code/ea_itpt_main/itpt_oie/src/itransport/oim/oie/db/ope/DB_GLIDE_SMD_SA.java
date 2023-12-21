package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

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
 * @author not attributable
 * @version 1.0
 */

public class DB_GLIDE_SMD_SA {

	public static void insertSMD(long date, String regionName, byte ss_no, byte sp_no, byte lp_no, short cycle_time)
			throws SQLException {
		final String sql = "INSERT INTO dbo.HIST_GLIDE_SMD (" + "date_time,region_name,ss_no,"
				+ "sp_no,lp_no,cl) VALUES (?,?,?, ?,?,?)";

		PreparedStatement ps = null;
		Connection conn = null;

		try {
			conn = DB_Connection.getHistoryConnection();
			ps = conn.prepareStatement(sql);

			ps.setTimestamp(1, new Timestamp(date));
			ps.setString(2, regionName);
			ps.setInt(3, ss_no);

			ps.setInt(4, sp_no);
			ps.setInt(5, lp_no);
			ps.setInt(6, cycle_time);

			ps.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	public static void insertSA(long date, String region_name, itransport.LinkSAVStruct[] data) throws SQLException {
		final String sql = "INSERT INTO dbo.HIST_GLIDE_SA_DATA (" + "date_time,region_name,link_id,"
				+ "sa_no,sa_v) VALUES (?,?,?, ?,?)";

		PreparedStatement ps = null;
		Connection conn = null;

		try {
			conn = DB_Connection.getHistoryConnection(false);
			ps = conn.prepareStatement(sql);

			// ((OraclePreparedStatement)ps).setExecuteBatch(data.length);

			for (int i = 0; i < data.length; i++) {
				ps.setTimestamp(1, new Timestamp(date));
				ps.setString(2, region_name);
				ps.setInt(3, data[i].linkId);

				ps.setByte(4, data[i].saNo);
				ps.setInt(5, data[i].saLevelV);

				ps.addBatch();
				// ps.executeUpdate();
			}
			ps.executeBatch();
			// ((OraclePreparedStatement)ps).sendBatch();
			conn.commit();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(ps);
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
	}

}
