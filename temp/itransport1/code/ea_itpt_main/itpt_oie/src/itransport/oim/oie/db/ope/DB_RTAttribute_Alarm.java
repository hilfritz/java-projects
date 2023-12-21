package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import itransport.oim.oie.util.ErrorHandling;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: When some tech alarm comes from EMAS or cleared by IWs, should
 * rt attribute be updated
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

public class DB_RTAttribute_Alarm {
	public static boolean updateTable(String sql, int alarm_value, String equipId) {
		Connection conn = null;
		PreparedStatement ps = null;
		boolean flag = false;
		try {
			conn = DB_Connection.getOperationConnection();
			ps = conn.prepareStatement(sql);
			ps.setInt(1, alarm_value);
			ps.setString(2, equipId);
			ps.executeUpdate();
			flag = true;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
		return flag;
	}

	public DB_RTAttribute_Alarm() {
	}

}