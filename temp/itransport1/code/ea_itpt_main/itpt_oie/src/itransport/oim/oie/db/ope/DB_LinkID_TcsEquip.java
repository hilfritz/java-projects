package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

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
 * Company: Steria
 * </p>
 * 
 * @author ST
 * @version 1.0, 13 October 2010
 */
public class DB_LinkID_TcsEquip {
	private static Logger log = Logger.getLogger(DB_LinkID_TcsEquip.class);
	static private Map<String, Integer> eqtLinkMap = new HashMap<String, Integer>();
	static private int INVALIDATE_LINKID = -1;

	public synchronized static int getLinkID(String station_id, short dir) {
		Integer temp = eqtLinkMap.get(station_id + ":" + dir);
		if (temp == null) {
			log.warn("Link ID not Found for Station ID=" + station_id + ", dir=" + dir);
			return INVALIDATE_LINKID;
		} else {
			return temp.intValue();
		}
	}

	public synchronized static void init() {
		final String sql = "select EQUIP_ID,DIR,LINK_ID from dbo.TCS_EQUIP_MAPPING";
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			log.info("Retrieve data from DB table: dbo.TCS_EQUIP_MAPPING");
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				String eid = rs.getString("EQUIP_ID");
				short dir = rs.getShort("DIR");
				int lid = rs.getInt("LINK_ID");
				eqtLinkMap.put(eid + ":" + dir, new Integer(lid));
			}
			log.info("Successfully retrieve data from DB table: dbo.TCS_EQUIP_MAPPING");
		} catch (SQLException e) {
			log.error("Fatal error, DB_TCSEquip_Mapping.init() failed, program exit:", e);
			System.exit(0);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

}
