package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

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

public class DB_Mapping_Update {
	public static java.util.Date getUpdateTime(String table_name) throws SQLException {
		final String sql = "SELECT UPDATE_DATE FROM dbo.MAPPING_UPDATE WHERE TABLE_NAME=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setString(1, table_name);
			rs = st.executeQuery();
			if (rs.next()) {
				return rs.getTimestamp("UPDATE_DATE");
			} // if(rs.next())
			else {
				throw new SQLException("No Record Found For Table=" + table_name);
			}
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}
}
