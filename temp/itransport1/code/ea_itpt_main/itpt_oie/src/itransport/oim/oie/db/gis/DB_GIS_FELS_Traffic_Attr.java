package itransport.oim.oie.db.gis;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import itransport.oim.oie.db.ope.DB_ZoneEquip;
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

public class DB_GIS_FELS_Traffic_Attr {
	public static byte getZoneID(String equipment_id) throws SQLException {
		final String sql = "SELECT DISTINCT ZONE_ID FROM gisdbo.GIS_FELS_TRAFFIC_ATTR WHERE EQT_ID LIKE ?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setString(1, equipment_id + "%");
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
