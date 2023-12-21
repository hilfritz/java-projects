package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import itransport.oim.oie.util.ErrorHandling;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class is used to see if the DB is still alive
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

public class DB_Client {

	public static boolean ping() {
		final String sql = "SELECT zone_id from dbo.Zone WHERE zone_id=1";
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				rs.getInt(1);
			}
			return true;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}
//	@Deprecated
//	public static boolean ping_FB() {
//		final String sql = "SELECT count(*) from dbo.IR";
//		Connection conn = null;
//		PreparedStatement pstmt = null;
//		try {
//			conn = DB_Connection.getFallbackConnection();
//			pstmt = conn.prepareStatement(sql);
//			pstmt.executeQuery();
//			return true;
//		} catch (SQLException e) {
//			ErrorHandling.DBError_FB(e);
//			return false;
//		} finally {
//			DB_Connection.close(pstmt);
//			DB_Connection.close(conn);
//		}
//		return false;
//	}

	private DB_Client() {
	}

}
