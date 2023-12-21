package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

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

public class DB_LinkID_Glide {
	private static Logger log = Logger.getLogger(DB_LinkID_Glide.class);
	public final static int INVALIDATE_LINK_ID = 0; // -1;
	private static Map<String, Integer> _map = new HashMap<String, Integer>();

	private static Set<String> _duplicated_detID = new HashSet<String>(); // key:
	// siteID+"_"+detID

	// GLIDE_LINK_MAPPING table: store GLIDE site ID, i-transport node ID
	// and its corresponding detector ID and link ID
	// The table is removed. Instead, read (join table) from
	// Site_Detector_Config and
	// Glide_Arm_Link to get the mapping between (site_id,detector_id) and
	// link_id
	// Update Nov. 12, 2003: Read from s single table: SASI_Det_Mapping

	public synchronized static boolean init_map() {
		log.info("DB_LinkID_Glide.init_map() start");
		_map.clear();
		// read table into a HashMap, siteID+"_"+ detID as key, link id as value
		// final String sql = "SELECT s.Site_ID,s.Detector_NO, g.Link_ID " +
		// "FROM dbo.Site_Detector_Config s INNER JOIN dbo.Glide_Arm_Link g " +
		// "ON s.Arm_NO=g.Arm_ID and s.Site_ID=g.Site_ID";

		// //Oct. 30,2003. Now it can be got from a single table
		// String sql="SELECT Site_ID,Det_ID,Link_ID From dbo.SASI_Det_Mapping";

		// Aug. 05, 2004, revert to original code
		final String sql = "SELECT s.Site_ID,s.Detector_NO, g.Link_ID "
				+ "FROM dbo.Site_Detector_Config s INNER JOIN dbo.Glide_Arm_Link g "
				+ "ON s.Arm_NO=g.Arm_ID and s.Site_ID=g.Site_ID";

		PreparedStatement st = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			st = conn.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				// site id and det id are numbers, but we can get them as
				// strings
				int site_id = rs.getInt(1);
				byte det_id = rs.getByte(2);
				String key = makeKey(site_id, det_id);
				int link_id = rs.getInt(3);
				_map.put(key, new Integer(link_id));
			}
			log.info("DB_LinkID_Glide.init_map() success");
			return true;
		} catch (SQLException e) {
			ErrorHandling.DBError("DB_LinkID_Glide.init_map() failed", e);
			return false;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(conn);
		}
	}

	public synchronized static boolean init() {
		return init_map() && init_set();
	}

	public synchronized static boolean init_set() {
		log.info("DB_LinkID_Glide.init_set() start");
		_duplicated_detID.clear();

		final String sql = "select site_id, arm_no,lane_no,min(detector_no)" + " from dbo.site_detector_config "
				+ " where detector_position<>4 " + " and (site_id,arm_no,lane_no) in "
				+ " (select site_id, arm_no,lane_no " + " from dbo.site_detector_config "
				+ " where detector_position<32 " + " group by site_id,arm_no,lane_no " + " having count(detector_no)>1 "
				+ " )  group by site_id,arm_no,lane_no";

		PreparedStatement st = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			st = conn.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				// site id and det id are numbers, but we can get them as
				// strings
				int site_id = rs.getInt(1);
				byte det_id = rs.getByte(4);

				String key = makeKey(site_id, det_id);
				_duplicated_detID.add(key);
			}
			log.info("DB_LinkID_Glide.init_set() success");
			return true;
		} catch (SQLException e) {
			ErrorHandling.DBError("DB_LinkID_Glide.init_set() failed", e);
			return false;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(conn);
		}
	}

	public synchronized static int getLinkID(int siteID, byte detID) {
		// return link id of the site id and det id
		String key = makeKey(siteID, detID);
		Integer ret = _map.get(key);
		if (ret == null) {
			log.warn("Link ID Not Found For Site ID=" + siteID + ",Detector ID=" + detID);
			return INVALIDATE_LINK_ID;
		} else {
			return ret.intValue();
		}
	}

	public static boolean isDuplicate(int siteID, byte detID) {
		String key = makeKey(siteID, detID);
		return _duplicated_detID.contains(key);
	}

	private static String makeKey(int siteID, byte detID) {
		return siteID + "_" + detID;
	}
}
