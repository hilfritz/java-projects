package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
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

public class DB_TEM_Status {
	private static Logger log = Logger.getLogger(DB_TEM_Status.class);
	private static int IPMODE = 0;
	private static int EAID = 0;
	private static int AAID = 0;

	public static int getIPMODE() {
		return IPMODE;
	}

	public static int getEAID() {
		return EAID;
	}

	public static int getAAID() {
		return AAID;
	}

	public static void refresh() {
		final String sql = "SELECT * FROM dbo.TEM_STATUS";
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			conn = DB_Connection.getOperationConnection();
			ps = conn.prepareStatement(sql);
			rs = ps.executeQuery();
			while (rs.next()) {
				String func = GlobalVars.ChangeNull(rs.getString("FUNC_NAME"));
				int status = rs.getInt("STATUS");

				if (func.equalsIgnoreCase("IPMODE")) {
					IPMODE = status;
				} else if (func.equalsIgnoreCase("EAID")) {
					EAID = status;
				} else if (func.equalsIgnoreCase("AAID")) {
					AAID = status;
				} else {
					log.debug("DB_IFM_Status.refresh(), Warning, Unknown Function Name=" + func);
				}
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}
}
