package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET</p>
 * @author: Wang Dong Yun
 * @version 1.0, 10 Jun 2003
 */

import itransport.utils.DB_Connection;

public class DB_ZoneTSM {
	private static Logger log = Logger.getLogger(DB_ZoneTSM.class);
	private static HashMap<Integer, Byte> _ht = new HashMap<Integer, Byte>();

	public static boolean init() {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			log.info("Retrieve data from DB table: gisdbo.GIS_GLIDE_SITE a, gisdbo.GIS_INTERSECTION ");
			conn = DB_Connection.getOperationConnection();
			final String query = "select a.CTRLBOX_ID,b.ZONE_ID from gisdbo.GIS_GLIDE_SITE a, gisdbo.GIS_INTERSECTION b where a.NODE_ID=b.NODE_ID";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				_ht.put(new Integer(rs.getInt(1)), new Byte(rs.getByte(2)));
			}
			log.info("Successfully retrieve data from DB table: gisdbo.GIS_GLIDE_SITE a, gisdbo.GIS_INTERSECTION ");
			return true;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(rs);
			DB_Connection.close(conn);
		}
	}

	public static byte getZoneID(int signalID) {
		Byte zoneId = _ht.get(new Integer(signalID));
		if (zoneId != null) {
			return zoneId.byteValue();
		} else {
			log.error("Zone ID not Found for Signal ID=" + signalID);
			return DB_ZoneEquip.INVALIDATE_ZONE_ID; // return a invalid zone id
		}
	}

}
