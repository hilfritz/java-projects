package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import itransport.Eway_Config_VMS_Lib;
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

public class DB_Eway_Config_VMS_Lib {

	public static Eway_Config_VMS_Lib[] readAll() throws SQLException {
		final String sql = "SELECT EWAY_CODE,EWAY_LAB FROM dbo.EWAY_CONFIG_FOR_VMS_LIB";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<Eway_Config_VMS_Lib> list = new LinkedList<Eway_Config_VMS_Lib>();
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				Eway_Config_VMS_Lib config = new Eway_Config_VMS_Lib();
				config.eway_code = rs.getInt("EWAY_CODE");
				config.eway_lab = GlobalVars.ChangeNull(rs.getString("EWAY_LAB"));
				list.add(config);
			}
			return list.toArray(new Eway_Config_VMS_Lib[0]);
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(st);
			DB_Connection.close(rs);
			DB_Connection.close(con);
		}
	}
}
