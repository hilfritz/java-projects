package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.ErrorHandling;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Draft of OIEngine Framework, implementation of OIEngine
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */

public class DB_ZoneSite {
	private static Logger log = Logger.getLogger(DB_ZoneSite.class);
	private static HashMap<String, Byte> _ht = new HashMap<String, Byte>();

	public synchronized static boolean init() {
		_ht.clear();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			log.info("Retrieve data from DB table: gisdbo.GIS_GLIDE_SITE and gisdbo.GIS_INTERSECTION");
			conn = DB_Connection.getOperationConnection();
			final String query = "select a.SITE_ID,b.ZONE_ID from gisdbo.GIS_GLIDE_SITE a, gisdbo.GIS_INTERSECTION b where a.NODE_ID=b.NODE_ID";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				int SITE_ID = rs.getInt(1);
				byte ZONE_ID = rs.getByte(2);
				_ht.put(String.valueOf(SITE_ID), new Byte(ZONE_ID));
			}
			log.info("Successfully retrieve data from DB table: gisdbo.GIS_GLIDE_SITE and gisdbo.GIS_INTERSECTION");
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

	public synchronized static byte getZoneID(int siteID) {
		Byte temp = _ht.get(String.valueOf(siteID));
		if (temp != null) {
			return temp.byteValue();
		} else {
			log.warn("Zone ID not Found for Site ID=" + siteID);
			return DB_ZoneEquip.INVALIDATE_ZONE_ID; // return a invalid zone id
		}
	}
}
