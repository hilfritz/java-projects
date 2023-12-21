package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.EmasEqtLinkMappingStruct;
import itransport.oim.oie.util.GlobalVars;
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
public class DB_LinkID_EMASEquip {
	private static Logger log = Logger.getLogger(DB_LinkID_EMASEquip.class);
	static private Map<String, Integer> _map = new HashMap<String, Integer>();
	static private int INVALIDATE_LINKID = -1;

	public synchronized static int getLinkID(String station_id) {
		Integer temp = _map.get(station_id);
		if (temp == null) {
			log.warn("Link ID not Found for Station ID=" + station_id);
			return INVALIDATE_LINKID;
		} else {
			return temp.intValue();
		}
	}

	public synchronized static void re_init(EmasEqtLinkMappingStruct[] data) {
		_map.clear();
		for (int i = 0; i < data.length; i++) {
			_map.put(data[i].EQT_ID, new Integer(data[i].LINK_ID));
		}
	}

	public synchronized static void init() {
		final String sql = "select EQUIP_ID,LINK_ID from dbo.EMAS_EQUIP_MAPPING";
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				String eid = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				int lid = rs.getInt("LINK_ID");
				_map.put(eid, new Integer(lid));
			}
		} catch (SQLException e) {
			log.debug("Fatal error, DB_EMASEquip_Mapping.init() failed, program exit:" + e.getMessage());
			log.warn(e);
			System.exit(0);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	// public static void print() {
	// Enumeration enum = _ht.keys();
	// while (enum.hasMoreElements()) {
	// String key = (String) enum.nextElement();
	// System.out.println("key=" + key + ",value=" + _ht.get(key));
	// }
	// }

}
