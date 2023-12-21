package itransport.oim.oie.db.gis;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import itransport.KPECamInfoStruct;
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

public class DB_GIS_KPE_CCTC {

	public static KPECamInfoStruct[] readAll() throws SQLException {
		final String sql = "SELECT EQT_ID,LOC_DESC,ADDRESS FROM gisdbo.GIS_KPE_TUN_CCTC";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<KPECamInfoStruct> list = new LinkedList<KPECamInfoStruct>();
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();

			while (rs.next()) {
				KPECamInfoStruct info = new KPECamInfoStruct();
				info.LOC_DESC = GlobalVars.ChangeNull(rs.getString("LOC_DESC"));
				info.EQT_ID = GlobalVars.ChangeNull(rs.getString("EQT_ID"));
				info.ADDRESS = GlobalVars.ChangeNull(rs.getString("ADDRESS"));
				list.add(info);
			}
			return list.toArray(new KPECamInfoStruct[0]);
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
