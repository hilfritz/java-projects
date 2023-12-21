package itransport.oim.oie.db.gis;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import itransport.JEyeCamInfoStruct;
import itransport.oim.oie.db.ope.DB_ZoneEquip;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class is used specifically for JEye alarm to get zone ID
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

public class DB_GIS_JEyePtzAttr {

	/**
	 * get Zone ID of a JEYE eqt ID. The Encoder ID share same record as camera, so
	 * we change encoder ID to camera ID, otherwise it cannot be found in the table
	 * 
	 * @param eqt_id String
	 * @return byte
	 */
	public static byte getZoneID(String eqt_id) {
		if (eqt_id.startsWith("JE_ENU_")) {
			eqt_id = "JE_CAM_" + eqt_id.substring(7);
		}

		if (eqt_id.startsWith("JE_CAM_")) {
			try {
				return getZoneID_Internal(eqt_id);
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
				return DB_ZoneEquip.INVALIDATE_ZONE_ID;
			}
		} else
			return DB_ZoneEquip.CTRL_ROOM_ZONE_ID;
	}

	private static byte getZoneID_Internal(String eqt_id) throws SQLException {
		final String sql = "SELECT ZONE_ID FROM gisdbo.GIS_JE_PTZ_ATTR WHERE CAMERA_ID=?";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setString(1, eqt_id);

			rs = st.executeQuery();
			if (rs.next()) {
				byte zone_id = rs.getByte("ZONE_ID");
				return zone_id;
			} else
				throw new SQLException("Zone ID Not Found For Eqt ID=" + eqt_id);
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	public static itransport.JEyeCamInfoStruct[] getAll() throws SQLException {
		final String sql = "SELECT CAMERA_ID,JE_PTZ_DESC,LOC_DESC,ATC_ID, ZONE_ID FROM gisdbo.GIS_JE_PTZ_ATTR";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<JEyeCamInfoStruct> list = new LinkedList<JEyeCamInfoStruct>();
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				JEyeCamInfoStruct ret = new JEyeCamInfoStruct();
				ret.EQT_ID = GlobalVars.ChangeNull(rs.getString("CAMERA_ID"));
				ret.EQT_NAME = GlobalVars.ChangeNull(rs.getString("JE_PTZ_DESC"));
				ret.LOC_DESC = GlobalVars.ChangeNull(rs.getString("LOC_DESC"));

				ret.ATC_ID = GlobalVars.ChangeNull(rs.getString("ATC_ID"));
				ret.ZONE_ID = rs.getByte("ZONE_ID");

				list.add(ret);
			} // while(rs.next())
			return list.toArray(new JEyeCamInfoStruct[0]);
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}
}
