package itransport.oim.oie.db.ope.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import itransport.UMH_WO_Hierarchy;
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

public class DB_UMH_WO_Hierarchy {

	public static UMH_WO_Hierarchy[] getAll() throws SQLException {
		final String sql = "SELECT HIERARCHY_ID,WORK_ORDER_TYPE FROM dbo.UMH_WO_HIERARCHY";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<UMH_WO_Hierarchy> list = new LinkedList<UMH_WO_Hierarchy>();
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				UMH_WO_Hierarchy ret = new UMH_WO_Hierarchy();
				ret.hierarchy_id = rs.getInt("HIERARCHY_ID");
				ret.work_order_type = GlobalVars.ChangeNull(rs.getString("WORK_ORDER_TYPE"));
				list.add(ret);
			} // if(rs.next())
			return list.toArray(new UMH_WO_Hierarchy[0]);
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
