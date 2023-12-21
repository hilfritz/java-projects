package itransport.oim.glideintf;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Loads the data in to Buffer for SMD,UCD and MapMatching
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author Ravi
 * @version 1.0, 23 Jun 2003
 */

public class GlideInterfaceBuffer {

	private static Vector<String> _spsSiteIdBuffer;
	private static Map<String, ArrayList<Integer>> _detMap;
	private static Map<String, ArrayList<Integer>> _linkMap;
	private static Hashtable<String, Integer> _detLinkIdTable;
	private static Hashtable<Integer, Integer> _linkIdAngle;
	private static Hashtable<String, Integer> _siteArmLink;
	private static Hashtable<String, Integer> _armIdAngle;
	private static Logger _log = Logger.getLogger(GlideInterfaceBuffer.class);

	public GlideInterfaceBuffer() {
	}

	/**
	 * Initialising GlideIntefaceBuffer class
	 */
	public static void init() {
		_log.info("Loading Interface Buffer...");
		// buffer SPSSiteIds to insert new Sites into SPS table both in PF&FB
		try {
			bufferSPStatusSiteIds();
		} catch (Exception e) {
			_log.error("Error in Updating SPSSites Buffer:", e);
		}
		// buffer linkIds, detIds for Region&SA and detLink Relation both in PF&FB
		try {
			bufferDetLinks();
		} catch (Exception e) {
			_log.error("Error in Updating DetLinks Buffer:", e);
		}
		// buffer LinkIdAngle for UCD and SiteArm&ArmAngle for MapMatching
		try {
			bufferLinkIdAngle();
		} catch (Exception e) {
			_log.error("Error in Updating LinkIdAngle Buffer:", e);
		}
		_log.info("Interface Buffer Loaded");
	}

	/**
	 * Buffer SiteId's From SitePlanStatus to facilitate insertion of new sites in
	 * to the SITE_PLAN_STATUS table will be used in GlideDBRegionDetails class
	 */
	public static void bufferSPStatusSiteIds() {
		if (_spsSiteIdBuffer != null) {
			_spsSiteIdBuffer.clear();
			_spsSiteIdBuffer = null;
		}
		_spsSiteIdBuffer = new Vector<String>();
		String query = "SELECT SITE_ID FROM DBO.SITE_PLAN_STATUS";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection(false);
			st = con.prepareStatement(query);
			rs = st.executeQuery();
			while (rs.next()) {
				short site_id = rs.getShort("SITE_ID");
				_spsSiteIdBuffer.addElement(String.valueOf(site_id));
			}
		} catch (Exception e) {
			_log.error(e);
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	/**
	 * Retruns SiteIds from SITE_PLAN_STATUS table
	 * 
	 * @return
	 */
	public static Vector<String> getSPSSiteIdBuffer() {
		return _spsSiteIdBuffer;
	}

	/**
	 * Buffers Relation between region+sa to linkId and region+sa+det to linkId
	 * These buffered data will be used for SMD,UCD and for MapMatching
	 */
	public synchronized static void bufferDetLinks() {
		if (_linkMap != null) {
			_linkMap.clear();
			_linkMap = null;
		}
		_linkMap = new HashMap<String, ArrayList<Integer>>();

		if (_detMap != null) {
			_detMap.clear();
			_detMap = null;
		}
		_detMap = new HashMap<String, ArrayList<Integer>>();

		if (_detLinkIdTable != null) {
			_detLinkIdTable.clear();
			_detLinkIdTable = null;
		}
		_detLinkIdTable = new Hashtable<String, Integer>();

		// put all record into buffer (region name +"_"+sa no as key)there maybe more
		// than 1 link_id for a given key & more than 1 det_id so we use a map of
		// ArrayList
		String query = "SELECT * FROM DBO.SASI_DET_MAPPING Order by REGION_NAME,SA_NO,DET_ID";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection(false);
			st = con.prepareStatement(query);
			rs = st.executeQuery();
			while (rs.next()) {
				String region_name = rs.getString("REGION_NAME");
				short sa_no = rs.getShort("SA_NO");
				int link_id = rs.getInt("LINK_ID");
				byte det_id = rs.getByte("DET_ID");
				String key = region_name + "_" + sa_no;
				String key1 = region_name + "_" + sa_no + "_" + det_id;

				ArrayList<Integer> linkList = _linkMap.get(key);
				if (linkList != null) {
					linkList.add(new Integer(link_id));
				} else { // a new key
					linkList = new ArrayList<Integer>();
					linkList.add(new Integer(link_id));
					_linkMap.put(key, linkList);
				}

				ArrayList<Integer> detList = _detMap.get(key);
				if (detList != null) {
					detList.add(new Integer(det_id));
				} else { // a new key
					detList = new ArrayList<Integer>();
					detList.add(new Integer(det_id));
					_detMap.put(key, detList);
				}

				if (!_detLinkIdTable.containsKey(key1)) {
					_detLinkIdTable.put(key1, new Integer(link_id));
				}
			} // while(rs.next())

		} // try
		catch (SQLException e) {
			_log.error(e);
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	/**
	 * Rreturns LinkIds for a given Region and SA
	 * 
	 * @param region_name
	 * @param sa_no
	 * @return
	 */
	public synchronized static Integer[] getLinkIds(String region_name, int sa_no) {
		String key = region_name + "_" + sa_no;
		ArrayList<Integer> list = null;
		if (_linkMap.size() > 0) {
			list = _linkMap.get(key);
		}
		if (list != null) {
			return list.toArray(new Integer[0]);
		} else {
			return new Integer[0];
		}
	}

	/**
	 * Returns Detectors for a given Region and SA
	 * 
	 * @param region_name
	 * @param sa_no
	 * @return
	 */
	public synchronized static Integer[] getDetIds(String region_name, short sa_no) {
		String key = region_name + "_" + sa_no;
		ArrayList<Integer> list = _detMap.get(key);
		if (list != null) {
			return list.toArray(new Integer[0]);
		} else {
			return new Integer[0];
		}
	}

	/**
	 * Returns LinkId for a given Region,SA and Detector
	 * 
	 * @param region_name
	 * @param sa_no
	 * @param det_id
	 * @return
	 */
	public static int getDetLinkId(String region_name, short sa_no, byte det_id) {
		// System.out.println("Size of DetLinkIdTable :"+_detLinkIdTable.size());
		String key = region_name + "_" + sa_no + "_" + det_id;
		Integer detLinkId = _detLinkIdTable.get(key);
		if (detLinkId != null) {
			return detLinkId.intValue();
		} else {
			_log.warn("It Doesn't contains detLinkIdKey");
			return 0;
		}
	}

	/**
	 * Buffers Relation between LinkId and ArmAngle, will be used in UCD
	 */
	public static void bufferLinkIdAngle() {
		// get the arm angle
		Hashtable<String, Integer> armIdAngle = getArmIdAngle();
		_linkIdAngle = new Hashtable<Integer, Integer>();
		_siteArmLink = new Hashtable<String, Integer>();
		String query = "SELECT * FROM DBO.GLIDE_ARM_LINK";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection(false);
			st = con.prepareStatement(query);
			rs = st.executeQuery();
			while (rs.next()) {
				short site_id = rs.getShort("SITE_ID");
				short arm_no = rs.getShort("ARM_ID");
				int link_id = rs.getInt("LINK_ID");
				String key = site_id + "_" + arm_no;
				// System.out.println("Inserting Key :"+key);
				if (!_siteArmLink.containsKey(key)) {
					_siteArmLink.put(key, new Integer(link_id));
				}
				if (armIdAngle.containsKey(key)) {
					_linkIdAngle.put(new Integer(link_id), armIdAngle.get(key));
				}
			} // while(rs.next())
		} // try
		catch (SQLException e) {
			_log.error(e);
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	/**
	 * Returns all ArmAngle and siteId+ArmNo relation
	 * 
	 * @return
	 */
	public static Hashtable<String, Integer> getArmIdAngle() {
		_armIdAngle = new Hashtable<String, Integer>();
		String query = "SELECT * FROM DBO.SITE_ARM_CONFIG";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection(false);
			st = con.prepareStatement(query);
			rs = st.executeQuery();
			while (rs.next()) {
				short site_id = rs.getShort("SITE_ID");
				short arm_no = rs.getShort("ARM_NO");
				short arm_angle = rs.getShort("ARM_ANGLE");
				String key = site_id + "_" + arm_no;
				// System.out.println("Inserting Key :"+key);
				if (!_armIdAngle.containsKey(key)) {
					_armIdAngle.put(key, new Integer(arm_angle));
				}
			} // while(rs.next())
		} // try
		catch (SQLException e) {
			_log.error(e);
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
		return _armIdAngle;
	}

	/**
	 * Returns LinkId and ArmAngle relation buffer
	 * 
	 * @return
	 */
	public static Hashtable<Integer, Integer> getLinkIdAngleTable() {
		return _linkIdAngle;
	}

	/**
	 * To Check in MapMatching whether SiteArm Relation Already Exists
	 * 
	 * @param key
	 * @return
	 */
	public static boolean isSiteArmExists(String key) {
		return _siteArmLink.containsKey(key);
	}

	/**
	 * To Check wheterh the ArmAngle is changed, if changed then map the arm to link
	 * This is to avoid over writing of Manual Matching and re-doing of MapMathcing
	 * of those already exists
	 * 
	 * @param key
	 * @param newAngle
	 * @return
	 */
	public static boolean isAngleChanged(String key, short newAngle) {
		boolean change = false;
		Integer angle = _armIdAngle.get(key);
		short oldAngle = (short) angle.intValue();
		if (oldAngle != newAngle) {
			change = true;
		}
		return change;
	}

	public static Map<String, ArrayList<Integer>> getDetMap() {
		return _detMap;
	}

}
