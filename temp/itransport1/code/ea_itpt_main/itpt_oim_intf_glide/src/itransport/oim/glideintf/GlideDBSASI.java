package itransport.oim.glideintf;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Gets SA/SI details from Scats and saves in to database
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

public class GlideDBSASI {

	private static String insert_sasi_det_mapping = "insert into DBO.SASI_DET_MAPPING (REGION_NAME,SA_NO,SI_NO,SITE_SEQ,"
			+ "SITE_ID,DET_ID,LINK_ID) VALUES (?,?,?,?,?,?,?)";

	private static String update_sasi_det_mapping = "update DBO.SASI_DET_MAPPING set REGION_NAME = ?,SA_NO=?,SI_NO=?,SITE_SEQ=?,LINK_ID=?  "
			+ "where SITE_ID = ? AND DET_ID=?";
	private static String del_extra_det = "delete from DBO.SASI_DET_MAPPING where REGION_NAME = ? AND SA_NO=? AND DET_ID = ?";

	// private static Map _detMap;--cg
	private static Hashtable<Integer, Integer> _sasiTable;

	// private static Hashtable _regionDetails;--cg
	private static Logger _log = Logger.getLogger(GlideDBSASI.class);
	private static Vector<String> _delDetVect;

	public GlideDBSASI() {
	}

	/**
	 * Initialising GlideDBSASI class
	 */
	public static void init() {
		Map<String, ArrayList<Integer>> _detMap = null;
		Connection _opeconn = null;
//		Connection _fbconn = null;
		try {
			_sasiTable = new Hashtable<Integer, Integer>();
			_detMap = GlideInterfaceBuffer.getDetMap();
			_delDetVect = new Vector<String>();

			// get ope & fb db connections
			_opeconn = DB_Connection.getOperationConnection(false);
//			_fbconn = DB_Connection.getFallbackConnection(false);

			updateSASIDetails(_opeconn, null, _detMap);

			try {
				handleExtraDetectors(_opeconn, null, _detMap);
			} catch (Exception e) {
				_log.error(e);
			}

			DB_Connection.commit(_opeconn);
//			DB_Connection.commit(_fbconn);

		} catch (Exception e) {
			_log.error("GlideDBSASI.init():", e);
		} finally {
			DB_Connection.close(_opeconn);
//			DB_Connection.close(_fbconn);
		}
	}

	/**
	 * Updates SASI details for all regions
	 */
	public static void updateSASIDetails(Connection _opeconn, Connection _fbconn,
			Map<String, ArrayList<Integer>> _detMap) {

		Hashtable<String, SCATS.SiteSSStruct[]> _regionDetails = GlideDBRegionDetails.getRegionDetails();
		Enumeration<String> enume = _regionDetails.keys();
		while (enume.hasMoreElements()) {
			String region = enume.nextElement();
			handleRegionSaSiDetails(_opeconn, _fbconn, _detMap, region);
		}
	}

	/**
	 * Handles SASI details of each region
	 * 
	 * @param region
	 */
	public static void handleRegionSaSiDetails(Connection _opeconn, Connection _fbconn,
			Map<String, ArrayList<Integer>> _detMap, String region) {

		SCATS.SASIStructSeqHolder saDefs = new SCATS.SASIStructSeqHolder();
		int sa = CorbaClientScats.getRegionSAs(region, saDefs);
		if (sa == GlobalVars.SUCCESS) {
			bufferSAData(region, saDefs);
			SCATS.SIDetStructSeqHolder siDefs = new SCATS.SIDetStructSeqHolder();
			int si = CorbaClientScats.getRegionSIs(region, siDefs);
			if (si == GlobalVars.SUCCESS) {
				// save data in to both Platform Database and FallBack Database
				saveSIData(_opeconn, _detMap, region, siDefs, _opeconn, "PlatForm");
//				saveSIData(_opeconn, _detMap, region, siDefs, _fbconn, "FallBack");
			}
		}
	}

	/**
	 * Saves SA details in to buffer
	 * 
	 * @param region
	 * @param saDefs
	 */
	public static void bufferSAData(String region, SCATS.SASIStructSeqHolder saDefs) {

		_log.info("Total SA's For Region " + region + ": " + saDefs.value.length);
		for (int i = 0; i < saDefs.value.length; i++) {
			// save sa/si relation for region, considering si will be unique(will not
			// be same in same region and some si's are having more than one sa but
			// it is refering to same detectors and siteid, it doesn't matter as long
			// as it refers to same siteid and detectors
			short sa_no = saDefs.value[i].saNo;
			short si_no = saDefs.value[i].siNo;
			// if sa or si is 0, this record has no meaning, discard it & write to log
			if (sa_no > 0 && si_no > 0) {
				_sasiTable.put(new Integer(si_no), new Integer(sa_no));
				_log.info("SA <--> SI From Scats, SI: " + si_no + ", SA: " + sa_no);
			} else {
				_log.info("InValid SA/SI From Scats , SI: " + si_no + ", SA: " + sa_no);
			}
		}
	}

	/**
	 * Saves SASI details in to database
	 * 
	 * @param region
	 * @param siDefs
	 * @param conn
	 */
	public static void saveSIData(Connection _opeconn, Map<String, ArrayList<Integer>> _detMap, String region,
			SCATS.SIDetStructSeqHolder siDefs, Connection conn, String mode) {

		PreparedStatement pstmt = null;
		PreparedStatement pstmt1 = null;
		int result = 0;
		String str = "";
		try {
			pstmt = conn.prepareStatement(update_sasi_det_mapping);
			pstmt1 = conn.prepareStatement(insert_sasi_det_mapping);
			for (int j = 0; j < siDefs.value.length; j++) {
				short seq = 1;
				Integer sano = new Integer(0);
				short sa_no = 0;
				short si_no = siDefs.value[j].siNo;
				if (_sasiTable.containsKey(new Integer(si_no))) {
					sano = (_sasiTable.get(new Integer(si_no)));
				}
				if (sano != null) {
					sa_no = (short) sano.intValue();
					// site_id
				}
				int site_id = siDefs.value[j].siteId;
				if (site_id != 0) {
					int bitMask = siDefs.value[j].detMask;
					_log.info("SI: " + si_no + " SA: " + sa_no + " SiteId: " + site_id + "  DetMask: " + bitMask);
					String mask = getBitMask(bitMask);
					_log.info("\t Detectors Exists at: " + mask + ", for SiteId: " + site_id);
					int length = mask.length();
					// keep region and sa relation in vector,later to delete extra detectors
					if (mode.equals("PlatForm")) {
						String key = region + "_" + sa_no;
						if (!_delDetVect.contains(key)) {
							_delDetVect.addElement(key);
						}
					}
					for (int k = 0; k < length; ++k) {
						int detNo = k + 1;
						int position1 = length - k;
						int position2 = length - (detNo);
						if (!mask.substring(position2, position1).equals("0")) {
							result = 0;
							str = "Updated";
							int link_id = 0;
							short det_no = (short) detNo;
							// to avoid duplicate effort
							if (mode.equals("PlatForm")) {
								updateDetBuffer(_detMap, region, sa_no, det_no);
							}
							pstmt.setString(1, region);
							pstmt.setShort(2, sa_no);
							pstmt.setShort(3, si_no);
							// needs to settle what is site_seq
							pstmt.setShort(4, seq);
							// get the link_id from Glide_Arm_Link
							short arm_id = getArmId(_opeconn, site_id, det_no);
							_log.info("\t Arm from SITE_DETECTOR_CONFIG For Site: " + site_id + ", Det: " + det_no
									+ " is: " + arm_id);
							link_id = getLinkId(_opeconn, site_id, arm_id);
							_log.info("\t LinkId from Glide_Arm_Link For Site: " + site_id + ", Arm: " + arm_id
									+ " ,Det: " + det_no + " is: " + link_id);
							pstmt.setInt(5, link_id);
							pstmt.setInt(6, site_id);
							pstmt.setShort(7, det_no);
							result = pstmt.executeUpdate();
							if (result < 1) {
								pstmt1.setString(1, region);
								pstmt1.setShort(2, sa_no);
								pstmt1.setShort(3, si_no);
								pstmt1.setShort(4, seq);
								pstmt1.setInt(5, site_id);
								pstmt1.setShort(6, det_no);
								pstmt1.setInt(7, link_id);
								pstmt1.executeUpdate();
								str = "Inserted";
							}
							_log.info("\t " + str + " Region: " + region + " SA_NO: " + sa_no + " SI_NO: " + si_no
									+ " SiteId: " + site_id + " DetNo: " + det_no + " LinkId: " + link_id + "in " + mode
									+ " SASI_DET_MAPPING");
						}
					}
				} else {
					_log.info("Invalid siteId " + site_id + " From Scats for SI: " + si_no + " , SA: " + sa_no);
				}
			}
		} catch (Exception ee) {
			_log.error("Error in Inserting " + mode + " SASI_DET_MAPPING ", ee);
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(pstmt1);
		}
	}

	/**
	 * Returns bitmask of detectors
	 * 
	 * @param bitMask
	 * @return
	 */
	public static String getBitMask(int bitMask) {

		String mask = "";
		mask = Integer.toBinaryString(bitMask);
		int length = mask.length();
		if (length > 32) {
			mask = mask.substring(length - 32);
		}
		return mask;
	}

	/**
	 * Gets armid for corresponding site and detector from database
	 * 
	 * @param siteId
	 * @param detNo
	 * @return
	 */
	public static short getArmId(Connection _opeconn, int siteId, short detNo) {

		PreparedStatement pst = null;
		ResultSet rs = null;
		String sql = "SELECT ARM_NO FROM DBO.SITE_DETECTOR_CONFIG WHERE SITE_ID=? AND  DETECTOR_NO=?";
		try {
			pst = _opeconn.prepareStatement(sql);
			pst.setInt(1, siteId);
			pst.setShort(2, detNo);
			rs = pst.executeQuery();
			if (rs.next()) {
				return rs.getShort("ARM_NO");
			} else {
				_log.info("\t MapMatching at SiteId: " + siteId + ", ArmId does not exist for this DetNo:" + detNo);
				return 0;
			}
		} // try
		catch (SQLException e) {
			_log.error("\t Error in getting ArmId: ", e);
			return 0;
		} finally {
			DB_Connection.close(pst);
			DB_Connection.close(rs);
		}
	}

	/**
	 * Gets linkid for corresponding siteId and armId from database
	 * 
	 * @param siteId
	 * @param armNo
	 * @return
	 */
	public static int getLinkId(Connection _opeconn, int siteId, short armNo) {

		PreparedStatement pst = null;
		ResultSet rs = null;
		String sql = "SELECT LINK_ID FROM DBO.GLIDE_ARM_LINK WHERE SITE_ID=? AND ARM_ID=?";
		try {
			pst = _opeconn.prepareStatement(sql);
			pst.setInt(1, siteId);
			pst.setShort(2, armNo);
			rs = pst.executeQuery();
			if (rs.next()) {
				return rs.getInt("LINK_ID");
			} else {
				_log.info("\t LinkId Does not Exist for SiteId: " + siteId + " for Arm: " + armNo);
				return 0;
			}
		} // try
		catch (SQLException e) {
			_log.error("\t Error in getting LinkId: ", e);
			return 0;
		} finally {
			DB_Connection.close(pst);
			DB_Connection.close(rs);
		}
	}

	/**
	 * Updates Buffer by deleting detector records which are received from scats,
	 * 
	 * @param region
	 * @param sa
	 * @param det
	 */
	public static void updateDetBuffer(Map<String, ArrayList<Integer>> _detMap, String region, short sa, short det) {
		String key = region + "_" + sa;
		if (_detMap.containsKey(key)) {
			ArrayList<Integer> detList = _detMap.get(key);
			detList.remove(new Integer(det));
		}
	}

	/**
	 * Handles Extra Detectors present in DBO.SASI_DET_MAPPING table
	 */
	public static void handleExtraDetectors(Connection _opeconn, Connection _fbconn,
			Map<String, ArrayList<Integer>> _detMap) {
		int size = _delDetVect.size();
		for (int i = 0; i < size; i++) {
			String key = _delDetVect.elementAt(i);
			if (_detMap.containsKey(key)) {
				ArrayList<Integer> detList = _detMap.get(key);
				if (detList.size() > 0) {
					Iterator<Integer> iterator = detList.iterator();
					while (iterator.hasNext()) {
						Integer det = iterator.next();
						delExtraDet(_opeconn, _fbconn, key, det.intValue());
					}
				}
			}
		}
	}

	/**
	 * Calls For deleting Extra Records From Both Platform and FallBack databases,
	 * it is needed to maintain SASI_DET_MAPPING table uptodate, as Det mapping to
	 * SI may change
	 * 
	 * @param key
	 * @param det
	 */
	public static void delExtraDet(Connection _opeconn, Connection _fbconn, String key, int det) {
		StringTokenizer token = new StringTokenizer(key, "_");
		String region = token.nextToken();
		short sa = (short) Integer.parseInt(token.nextToken());
		// delete extra records from both platform and fallback databases
		try {
			delExtraDet(region, sa, det, _opeconn, "PlatForm");
		} catch (Exception e) {
			_log.info("Error in Deleting Extra Records: " + e.toString());
		}
		// delete extra records from both platform and fallback databases
//		try {
//			delExtraDet(region, sa, det, _fbconn, "FallBack");
//		} catch (Exception e) {
//			_log.info("Error in Deleting Extra Records: " + e.toString());
//		}
	}

	/**
	 * Deletes Extra Records From DB.SASI_DET_MAPPING table
	 * 
	 * @param region
	 * @param sa
	 * @param det
	 * @param conn
	 * @param mode
	 */
	public static void delExtraDet(String region, short sa, int det, Connection conn, String mode) {
		PreparedStatement pstmt = null;
		// if there are extra sites in any of table delete them
		try {
			pstmt = conn.prepareStatement(del_extra_det);
			pstmt.setString(1, region);
			pstmt.setShort(2, sa);
			pstmt.setShort(3, (short) det);
			pstmt.executeUpdate();
			_log.info("Deleted Extra Record For Region:" + region + ", SA: " + sa + ", Det: " + det + " from " + mode
					+ " DBO.SASI_DET_MAPPING");
		} catch (Exception e) {
			_log.error("Could not Delete Extra Det: " + det + "from DBO.SASI_DET_MAPPING  due to ", e);
		} finally {
			DB_Connection.close(pstmt);
		}
	}
}
