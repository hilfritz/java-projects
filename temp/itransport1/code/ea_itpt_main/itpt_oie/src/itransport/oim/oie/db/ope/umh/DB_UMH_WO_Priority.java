package itransport.oim.oie.db.ope.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import itransport.UMH_WO_Priority;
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
 * @author not attributable
 * @version 1.0
 */

public class DB_UMH_WO_Priority {
	public static UMH_WO_Priority[] getAll() throws SQLException {
		final String sql = "SELECT PRIORITY_CODE,PRIORITY_DESC FROM dbo.UMH_WO_PRIORITY";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<UMH_WO_Priority> list = new LinkedList<UMH_WO_Priority>();
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				UMH_WO_Priority ret = new UMH_WO_Priority();
				ret.priority_code = rs.getInt(1);
				ret.desc = GlobalVars.ChangeNull(rs.getString(2));
				list.add(ret);
			} // if(rs.next())
			return list.toArray(new UMH_WO_Priority[0]);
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
