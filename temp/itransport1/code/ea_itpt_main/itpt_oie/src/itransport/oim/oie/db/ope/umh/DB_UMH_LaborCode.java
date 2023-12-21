package itransport.oim.oie.db.ope.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import itransport.UMH_LaborCode;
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

public class DB_UMH_LaborCode {

	public static UMH_LaborCode[] getAll() throws SQLException {
		final String sql = "SELECT LABOR_CODE,NAME FROM dbo.UMH_LABORCODE";
		List<UMH_LaborCode> list = new LinkedList<UMH_LaborCode>();

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				UMH_LaborCode ret = new UMH_LaborCode();
				ret.Labor_Code = GlobalVars.ChangeNull(rs.getString("LABOR_CODE"));
				ret.Name = GlobalVars.ChangeNull(rs.getString("NAME"));
				list.add(ret);
			}
			return list.toArray(new UMH_LaborCode[0]);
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
