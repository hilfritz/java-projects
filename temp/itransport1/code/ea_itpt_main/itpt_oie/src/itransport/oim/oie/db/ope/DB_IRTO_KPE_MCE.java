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
 * Title: This table persistant the buffer IR2KPE, which holds all IR sent to
 * KPE
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003-2005
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class DB_IRTO_KPE_MCE {

	public static void save(int ir_id) {
		String sql = "INSERT INTO dbo.IRTO_KPE_MCE(IR_ID) VALUES (?)";
		Connection con = null;
		PreparedStatement st = null;

		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);

			int i = 1;
			st.setInt(i++, ir_id);
			st.executeUpdate();
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
		}
	}

	public static void delete(int ir_id) {
		String sql = "DELETE FROM dbo.IRTO_KPE_MCE WHERE IR_ID = ?";
		Connection con = null;
		PreparedStatement st = null;

		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);

			int i = 1;
			st.setInt(i++, ir_id);
			st.executeUpdate();
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
		}
	}

	public static Integer[] getAll() {
		String sql = "SELECT IR_ID FROM dbo.IRTO_KPE_MCE";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<Integer> list = new LinkedList<Integer>();
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);

			rs = st.executeQuery();
			while (rs.next()) {
				list.add(new Integer(rs.getInt("IR_ID")));
			}
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
		return list.toArray(new Integer[0]);
	}
}
