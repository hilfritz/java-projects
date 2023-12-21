package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import itransport.IR_Main;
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

public class DB_Eway_Ptz_Viewing_Config {

	public static TrafficAlertCamInfo getOne(IR_Main ir_main) throws SQLException {
		// in table EWAY_PTZ_VIEWING_CONFIG, the eway seperated as sections,
		// each of them saved as one record
		// for dir==1, end km>start km, for dir==2, start km>end km

		// sql for dir==1 (from km mark==0 --->max)
		final String sql1 = "SELECT CAM_ID,PRESET_ID FROM dbo.EWAY_PTZ_VIEWING_CONFIG "
				+ "WHERE EWAY_CODE=? AND EWAY_DIR=1 AND (?>START_KM AND ?<END_KM)";
		// sql for dir==2 (from km mark==max --->0)
		final String sql2 = "SELECT CAM_ID,PRESET_ID FROM dbo.EWAY_PTZ_VIEWING_CONFIG "
				+ "WHERE EWAY_CODE=? AND EWAY_DIR=2 AND (?>END_KM AND ?<START_KM)";

		TrafficAlertCamInfo ret = null;

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		// look up eway code from road name
		int eway_code = DB_ExpWay_Code.getCode(ir_main.ROAD_NAME);
		if (eway_code == DB_ExpWay_Code.INVALIDE_EWAY_CODE) {
			return null;
		}

		try {
			con = DB_Connection.getOperationConnection();
			if (ir_main.DIR == 1) {
				st = con.prepareStatement(sql1);
			} else if (ir_main.DIR == 2) {
				st = con.prepareStatement(sql2);
			} else {
				throw new SQLException("Invalide Direction Value (Must be 1 Or 2) of IR ID=" + ir_main.IR_ID);
			}

			st.setInt(1, eway_code);
			st.setFloat(2, ir_main.DN_POINT); // dn_point is the start point if
												// an IR
			st.setFloat(3, ir_main.DN_POINT);

			rs = st.executeQuery();
			if (rs.next()) {
				ret = new TrafficAlertCamInfo();
				ret.setCameraID(GlobalVars.ChangeNull(rs.getString("CAM_ID")));
				ret.setPresetID(rs.getShort("PRESET_ID"));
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
