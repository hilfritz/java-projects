package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import itransport.oim.oie.util.ErrorHandling;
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

public class DB_IR_Failed_ID {

	public static void deleteOld() {
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("DELETE dbo.IR_Failed_ID where IR_ID not in (select IR_ID from IR)");
			pstmt.executeUpdate();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static List<Integer> getAll() throws SQLException {
		// get all ir id from current db
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String query = "SELECT IR_ID FROM dbo.IR_Failed_ID";
		List<Integer> list = new LinkedList<Integer>();
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				list.add(new Integer(rs.getInt(1)));
			}
			return list;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void delete(int ir_id) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("DELETE FROM dbo.IR_Failed_ID WHERE IR_ID=?");
			pstmt.setInt(1, ir_id);
			pstmt.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(conn);
			DB_Connection.close(pstmt);
		}
	}

	public static void save(int ir_id) throws SQLException {
		PreparedStatement pst = null;
		Connection conn = null;

		final String sql = "INSERT INTO dbo.IR_Failed_ID values(?)";

		try {
			conn = DB_Connection.getOperationConnection();
			pst = conn.prepareStatement(sql);
			pst.setInt(1, ir_id);
			pst.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(conn);
			DB_Connection.close(pst);
		}
	}

}
