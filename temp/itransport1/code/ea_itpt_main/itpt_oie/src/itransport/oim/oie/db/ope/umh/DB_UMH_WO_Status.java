package itransport.oim.oie.db.ope.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import itransport.UMH_WO_Status;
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
 * Copyright: Copyright (c) 2004
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class DB_UMH_WO_Status {
	public static UMH_WO_Status[] getAll() throws SQLException {
		final String sql = "SELECT STATUS,DESCRIPTION FROM dbo.UMH_WO_STATUS";
		List<UMH_WO_Status> list = new LinkedList<UMH_WO_Status>();

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				UMH_WO_Status ret = new UMH_WO_Status();
				ret.Status_Code = GlobalVars.ChangeNull(rs.getString("STATUS"));
				ret.desc = GlobalVars.ChangeNull(rs.getString("DESCRIPTION"));
				list.add(ret);
			}
			return list.toArray(new UMH_WO_Status[0]);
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
