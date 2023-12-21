package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.TreeMap;

import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>Title: OIEngine Framework</p>
 * <p>Description: Draft of OIEngine Framework, implementation of OIEngine</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET</p>
 * @author: Wang Dong Yun
 * @version 1.0, 10 Jun 2003
 */

import itransport.utils.DB_Connection;

public class DB_ZoneDEM {
	private static TreeMap<Integer, Byte> nodeZoneIDMap_ = new TreeMap<Integer, Byte>();

	public static byte getZoneID(int startNode) {
		byte zoneId = DB_ZoneEquip.INVALIDATE_ZONE_ID; // cannot be found
		Byte ID = nodeZoneIDMap_.get(new Integer(startNode));
		if (ID == null) { // cannot get zone id from the list
			zoneId = getZoneID_internal(startNode);
		} else {
			zoneId = ID.byteValue();
		}
		return zoneId;
	}

	private static byte getZoneID_internal(int startNode) {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		byte zone_id = DB_ZoneEquip.INVALIDATE_ZONE_ID;
		final String sql = "SELECT zone_id FROM gisdbo.gis_carriageway WHERE fnode=? or tnode=?";

		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, startNode);
			pstmt.setInt(2, startNode);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				zone_id = rs.getByte(1);
				nodeZoneIDMap_.put(new Integer(startNode), new Byte(zone_id));
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return zone_id;
	}

	public static boolean init() {
		return true;
	}

}
