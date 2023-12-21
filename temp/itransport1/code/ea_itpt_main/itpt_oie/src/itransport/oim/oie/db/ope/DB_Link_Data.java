package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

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

public class DB_Link_Data {
	public static boolean save(itransport.EMASTrafficMeasure[] data) {
		final String insert_stmt = "INSERT INTO dbo.LINK_DATA (link_id,speed,vol,los) VALUES (?,?,?,?)";
		Connection conn = null;
		PreparedStatement ps = null;

		try {
			conn = DB_Connection.getOperationConnection(false);
			ps = conn.prepareStatement(insert_stmt);
			for (int i = 0; i < data.length; i++) {
				ps.setInt(1, data[i].LinkId);
				ps.setInt(2, data[i].AverageSpeed);
				ps.setInt(3, data[i].FlowForAllVehicles);
				ps.setString(4, " ");
				ps.addBatch();
			}
			ps.executeBatch();
			DB_Connection.commit(conn);
			return true;
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			ErrorHandling.DBError(e);
			return false;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	public static boolean save(itransport.STTrafficMeasure[] data) {
		final String insert_stmt = "INSERT INTO dbo.LINK_DATA (link_id,speed,vol,los) VALUES (?,?,?,?)";
		Connection conn = null;
		PreparedStatement ps = null;

		try {
			conn = DB_Connection.getOperationConnection(false);
			ps = conn.prepareStatement(insert_stmt);
			for (int i = 0; i < data.length; i++) {
				ps.setInt(1, data[i].LinkId);
				ps.setInt(2, data[i].averageSpeed);
				ps.setInt(3, data[i].totalVolumn);
				ps.setString(4, " ");
				ps.addBatch();
			}
			ps.executeBatch();
			DB_Connection.commit(conn);
			return true;
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			ErrorHandling.DBError(e);
			return false;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	public static boolean save(itransport.ea.EATrafficMeasure[] data) {
		final String insert_stmt = "INSERT INTO dbo.LINK_DATA (link_id,speed,vol,los) VALUES (?,?,?,?)";
		Connection conn = null;
		PreparedStatement ps = null;

		try {
			conn = DB_Connection.getOperationConnection(false);
			ps = conn.prepareStatement(insert_stmt);
			for (int i = 0; i < data.length; i++) {
				ps.setInt(1, data[i].linkId);
				ps.setInt(2, Math.round(data[i].averageSpeed));
				ps.setInt(3, data[i].volume);
				ps.setString(4, " ");
				ps.addBatch();
			}
			ps.executeBatch();
			DB_Connection.commit(conn);
			return true;
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			ErrorHandling.DBError(e);
			return false;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	public static boolean truncate() {
		Connection conn = null;
		final String sql = "TRUNCATE TABLE dbo.LINK_DATA";
		Statement st = null;
		try {
			conn = DB_Connection.getOperationConnection();
			st = conn.createStatement();
			st.execute(sql);
			return true;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		} finally {
			DB_Connection.close(st);
			DB_Connection.close(conn);
		}
	}

	private DB_Link_Data() {
	}

}
