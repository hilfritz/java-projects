package itransport.oim.oie.db.gis;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import itransport.oim.oie.db.ope.DB_ZoneEquip;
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

public class DB_GIS_VMS_Attr {

	public static String[] getAllEquipID() {
		// to get all equipment id which are operable
		final String sql = "SELECT EQT_ID FROM gisdbo.gis_vms_attr WHERE STATUS='2' OR STATUS='4'";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<String> list = new LinkedList<String>();
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);

			rs = st.executeQuery();
			while (rs.next()) {
				String equip_id = GlobalVars.ChangeNull(rs.getString("EQT_ID"));
				if (equip_id != null) {
					list.add(equip_id);
				}
			} // while(rs.next())
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
		return list.toArray(new String[0]);
	}

	public static byte getZoneID(String equipement_id) throws SQLException {
		final String sql = "SELECT ZONE_ID FROM gisdbo.GIS_VMS_ATTR WHERE EQT_ID=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setString(1, equipement_id);
			rs = st.executeQuery();
			if (rs.next()) {
				return rs.getByte("ZONE_ID");
			} // if(rs.next())
			else {
				return DB_ZoneEquip.INVALIDATE_ZONE_ID;
			}
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	/**
	 * 
	 * @return version 6.12 get all Tun VMS Equip ID
	 */
	public static String[] getTunnelEquipID() {
		// to get all equipment id
		final String sql = "SELECT EQT_ID FROM gisdbo.gis_tun_vms_attr ";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<String> list = new LinkedList<String>();
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);

			rs = st.executeQuery();
			while (rs.next()) {
				String equip_id = GlobalVars.ChangeNull(rs.getString("EQT_ID"));
				if (equip_id != null) {
					list.add(equip_id);
				}
			} // while(rs.next())
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
		return list.toArray(new String[0]);
	}

	// /////////////////////////////////////ver ERS ////////////////////////////
	public static byte getERSZoneID(String equipement_id) throws SQLException {
		final String sql = "SELECT ZONE_ID FROM gisdbo.gis_ers_attr WHERE EQT_ID=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setString(1, equipement_id);
			rs = st.executeQuery();
			if (rs.next()) {
				return rs.getByte("ZONE_ID");
			} // if(rs.next())
			else {
				return DB_ZoneEquip.INVALIDATE_ZONE_ID;
			}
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
