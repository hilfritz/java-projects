package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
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
 * @version 1.0, newly added for RT Attribute Handling. Sep. 13, 2003
 */

public class DB_Strategy_Class_Attr {
	public static void update(String eqt_id, byte sac) throws SQLException {
		final String sql = "UPDATE dbo.STRATEGY_CLASS_ATTR SET SAC=? WHERE EQT_ID=?";
		Connection con = null;
		PreparedStatement st = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setByte(i++, sac);
			st.setString(i++, eqt_id);
			st.executeUpdate();
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
		}
	}

	private DB_Strategy_Class_Attr() {
	}
}
