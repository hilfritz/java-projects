package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.omg.CORBA.IntHolder;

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

public class DB_IWPwdPolicy {

	public static void read(IntHolder expiry_period, IntHolder grace_period, IntHolder retry_count)
			throws SQLException {
		final String sql = "SELECT EXPIRY_PERIOD,GRACE_PERIOD,RETRY_COUNT FROM dbo.IWUSER_PWD_POLICY";
		Connection conn = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pst = conn.prepareStatement(sql);
			rs = pst.executeQuery();
			if (rs.next()) {
				expiry_period.value = rs.getInt("EXPIRY_PERIOD");
				grace_period.value = rs.getInt("GRACE_PERIOD");
				retry_count.value = rs.getInt("RETRY_COUNT");
			} else {
				expiry_period.value = -1;
				grace_period.value = -1;
				retry_count.value = -1;
				throw new SQLException("No Data Found In Table dbo.IWUSER_PWD_POLICY");
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(conn);
		}
	}

	public static void write(int expiry_period, int grace_period, int retry_count) throws SQLException {
		final String sql = "UPDATE dbo.IWUSER_PWD_POLICY SET EXPIRY_PERIOD=?,GRACE_PERIOD=?,RETRY_COUNT=?";
		Connection conn = null;
		PreparedStatement pst = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pst = conn.prepareStatement(sql);
			int i = 1;
			pst.setInt(i++, expiry_period);
			pst.setInt(i++, grace_period);
			pst.setInt(i++, retry_count);
			pst.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pst);
			DB_Connection.close(conn);
		}
	}
}
