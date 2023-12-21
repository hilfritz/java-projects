package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import itransport.oim.oie.alert.TrafficAlertCamInfo;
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

public class DB_Junc_Ptz_Viewing_Config {
	public static TrafficAlertCamInfo getOne(int link_id) throws SQLException {
		final String sql = "SELECT CAM_ID,PRESET_ID FROM dbo.JUNC_PTZ_VIEWING_CONFIG WHERE LINK_ID=?";

		TrafficAlertCamInfo ret = null;

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setInt(1, link_id);
			rs = st.executeQuery();
			if (rs.next()) {
				String cam_id = GlobalVars.ChangeNull(rs.getString("CAM_ID"));
				short preset_id = rs.getShort("PRESET_ID");
				ret = new TrafficAlertCamInfo(cam_id, preset_id);
			} // if(rs.next())
			return ret;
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
