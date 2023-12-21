package itransport.oim.glideintf;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

import org.apache.log4j.Logger;

import SCATS.SiteLayoutArmStructSeqHolder;
import SCATS.SiteLayoutDetectorStructSeqHolder;
import SCATS.SiteLayoutStreetStructSeqHolder;
import SCATS.SiteSSStruct;
import itransport.utils.DB_Connection;
import oracle.sql.ARRAY;
import oracle.sql.ArrayDescriptor;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Gets SiteLayout data from Scats and saves in to Database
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

public class GlideDBSiteLayout {

	private static String arms_insert = "insert into DBO.SITE_ARM_CONFIG (SITE_ID,ARM_NO,STREET_NAME_IDX,"
			+ "ARM_ANGLE,LANE_CONFIG,LANE_ARROWS,NEXT_SITE_ID) VALUES (?,?,?,?,?,?,?)";
	private static String arms_update = "update DBO.SITE_ARM_CONFIG set STREET_NAME_IDX = ?, "
			+ "ARM_ANGLE = ?,LANE_CONFIG=?,LANE_ARROWS=?,NEXT_SITE_ID=?  where SITE_ID = ? AND ARM_NO=?";

	private static String groups_insert = "insert into DBO.SITE_SIGNAL_GRP_CONFIG (SITE_ID,SIGNAL_GRP_NO,DIR_TYPE,ENTRY_ARM_NO,EXIT_ARM_NO) VALUES (?,?,?,?,?)";

	/*
	 * private static String groups_update =
	 * "update dbo.SITE_SIGNAL_GRP_CONFIG set DIR_TYPE = ?, " +
	 * "EXIT_ARM_NO=? where SITE_ID = ? AND SIGNAL_GRP_NO=? AND ENTRY_ARM_NO = ?";
	 */
	private static String groups_delete = "delete from DBO.SITE_SIGNAL_GRP_CONFIG where SITE_ID = ?";

//	private static String phases_insert = "insert into DBO.SITE_PHASE_CONFIG (SITE_ID,PHASE_NAME,SIGNAL_GRP_NO_LIST) VALUES (?,?,?)";
//	private static String phases_update = "update DBO.SITE_PHASE_CONFIG set SIGNAL_GRP_NO_LIST=? where SITE_ID=? AND PHASE_NAME=?";

	private static String street_insert = "insert into DBO.SITE_STREET_CONFIG (SITE_ID,IDX,STREET_NAME) VALUES (?,?,?)";
	private static String street_update = "update DBO.SITE_STREET_CONFIG set STREET_NAME = ? "
			+ " where SITE_ID = ? AND IDX=?";

	private static String detector_insert = "insert into DBO.SITE_DETECTOR_CONFIG (SITE_ID,DETECTOR_NO,ARM_NO,LANE_NO,DETECTOR_POSITION) VALUES (?,?,?,?,?)";
	private static String detector_update = "update DBO.SITE_DETECTOR_CONFIG set ARM_NO = ?, "
			+ "LANE_NO = ?,DETECTOR_POSITION=? where SITE_ID = ? AND DETECTOR_NO=?";

	private static Logger _log = Logger.getLogger(GlideDBSiteLayout.class);
	private static Vector<String> locationVect;
	private static Hashtable<String, String> stHash;

	// private static Hashtable _regionDetails;--cg
	private static Hashtable<Integer, String> _siteIdXYCoordTable;
	private static Hashtable<Integer, SiteLayoutStreetStructSeqHolder> _streetIndexNameTable;
	private static Hashtable<Integer, SiteLayoutArmStructSeqHolder> _siteLayoutArmTable;
	private static Hashtable<Integer, SiteLayoutDetectorStructSeqHolder> _siteArmDetTable;

	public GlideDBSiteLayout() {
	}

	/**
	 * Initialises GlideDBSiteLayout class
	 */
	public static void init() {
		Connection _conn = null;
//		Connection _fbconn = null;

		try {
			_siteIdXYCoordTable = new Hashtable<Integer, String>();
			_siteLayoutArmTable = new Hashtable<Integer, SiteLayoutArmStructSeqHolder>();
			_streetIndexNameTable = new Hashtable<Integer, SiteLayoutStreetStructSeqHolder>();
			_siteArmDetTable = new Hashtable<Integer, SiteLayoutDetectorStructSeqHolder>();

			_conn = DB_Connection.getOperationConnection(false);
//			_fbconn = DB_Connection.getFallbackConnection(false);
			updateSiteLayoutDetails(_conn, null);

			DB_Connection.commit(_conn);
//			DB_Connection.commit(_fbconn);
		} catch (Exception e) {
			_log.error("GlideDBSiteLayout():", e);

		} finally {
			DB_Connection.close(_conn);
//			DB_Connection.close(_fbconn);
		}
	}

	/**
	 * Updates all regions sitelayout details
	 */
	public static void updateSiteLayoutDetails(Connection _conn, Connection _fbconn) {

		Hashtable<String, SCATS.SiteSSStruct[]> _regionDetails = GlideDBRegionDetails.getRegionDetails();
		// for each siteId, get all layouts
		Enumeration<String> enume = _regionDetails.keys();
		while (enume.hasMoreElements()) {
			String region = enume.nextElement();
			handleRegionSiteLayoutDetails(_conn, _fbconn, _regionDetails, region);
		}
	}

	/**
	 * Handles sitelayout details of specific region
	 * 
	 * @param region
	 */
	public static void handleRegionSiteLayoutDetails(Connection _conn, Connection _fbconn,
			Hashtable<String, SCATS.SiteSSStruct[]> _regionDetails, String region) {
		SiteSSStruct[] regionSites = _regionDetails.get(region);
		// site by site
		if (regionSites != null) {
			for (int i = 0; i < regionSites.length; i++) {
				int siteId = regionSites[i].siteId;
				processSiteLayout(_conn, _fbconn, region, siteId);
			}
		}
	}

	/**
	 * Gets sitelayout details of specific site from scats
	 * 
	 * @param siteId
	 */
	public static void processSiteLayout(Connection _conn, Connection _fbconn, String region, int siteId) {
		// If the connection is down during weekly config, stop calling functions
		if (!CorbaClientScats.isReady()) {
			return;
		}
		_log.info("Getting SITE_ARM,SIGNAL_GROUP,SITE_PHASE,SITE_STREET," + "SITE_DETECTOR Configurations for SiteId:"
				+ siteId + " In Region: " + region + " From SCATS");

		SCATS.SiteLayoutArmStructSeqHolder arms = new SCATS.SiteLayoutArmStructSeqHolder();
		SCATS.SiteLayoutDetectorStructSeqHolder detectors = new SCATS.SiteLayoutDetectorStructSeqHolder();
		SCATS.SiteLayoutSigGrpStructSeqHolder sigGrps = new SCATS.SiteLayoutSigGrpStructSeqHolder();
		SCATS.SiteLayoutPhaseStructSeqHolder phases = new SCATS.SiteLayoutPhaseStructSeqHolder();
		SCATS.SiteLayoutStreetStructSeqHolder streets = new SCATS.SiteLayoutStreetStructSeqHolder();
		// SCATS.SiteLayoutLocationStructHolder location = new
		// SCATS.SiteLayoutLocationStructHolder();
		SCATS.SiteLayoutCoordinatesStructHolder layout = new SCATS.SiteLayoutCoordinatesStructHolder();

		// SiteLayoutArms
		try {
			int armsResult = CorbaClientScats.getSiteLayoutArms(siteId, arms);
			if (armsResult == GlobalVars.SUCCESS) {
				// platform database
				saveSiteLayoutArms(_conn, siteId, arms, _conn);
				// fallback database
//				saveSiteLayoutArms(_conn, siteId, arms, _fbconn);
				_siteLayoutArmTable.put(new Integer(siteId), arms);
			} else {
				_log.info("No SiteLayoutArms for this Site From SCATS");
			}
		} catch (Exception e) {
			_log.error("Error in Getting SiteLayoutArms From Scats:", e);
		}

		// SiteLayoutDetector
		try {
			int detResult = CorbaClientScats.getSiteLayoutDetector(siteId, detectors);
			if (detResult == GlobalVars.SUCCESS) {
				saveSiteLayoutDetector(_conn, siteId, detectors);
				_siteArmDetTable.put(new Integer(siteId), detectors);
			} else {
				_log.info("MapMatching SiteId :" + siteId + ", No Detectors From Scats");
			}
		} catch (Exception e) {
			_log.error("Error in Getting SiteLayoutDetectors From Scats:", e);

		}

		// SiteLayoutSignalGroups
		try {
			int sgResult = CorbaClientScats.getSiteLayoutSignalGroups(siteId, sigGrps);
			if (sgResult == GlobalVars.SUCCESS) {
				saveSiteLayoutSignalGroups(_conn, siteId, sigGrps);
			} else {
				_log.info("No SiteLayoutignalGroups for this Site From SCATS");
			}
		} catch (Exception e) {
			_log.error("Error in Getting SiteLayoutSigGrps From Scats:", e);
		}

		// SiteLayoutPhases
		try {
			int phResult = CorbaClientScats.getSiteLayoutPhases(siteId, phases);
			if (phResult == GlobalVars.SUCCESS) {
				saveSiteLayoutPhases(_conn, siteId, phases);
			} else {
				_log.info("No SiteLayoutPhases for this Site From SCATS");
			}
		} catch (Exception e) {
			_log.error("Error in Getting SiteLayoutPhases From Scats:", e);
		}

		// SiteLayoutStreets
		try {
			int stResult = CorbaClientScats.getSiteLayoutStreets(siteId, streets);
			if (stResult == GlobalVars.SUCCESS) {
				saveSiteLayoutStreets(_conn, siteId, streets);
				_streetIndexNameTable.put(new Integer(siteId), streets);
			} else {
				_log.info("No SiteLayoutStreets for this Site From SCATS");
			}
		} catch (Exception e) {
			_log.error("Error in Getting SiteLayoutStreets From Scats:", e);
		}

		// SiteLayoutLocation
		/*
		 * try { int layoutLocation =
		 * GlideScatsConnector.getSiteLayoutLocation(siteId,location); if
		 * (layoutLocation == GlideVariables.SUCCESS) { //
		 * saveSiteLayoutLocation(siteId, location); } else
		 * GlideVariables.printMsg("No SiteLayoutLocations for this Site From SCATS"); }
		 * catch (Exception e) {
		 * GlideVariables.printMsg("Error in Getting SiteLayoutLocation From Scats:" +
		 * e.toString()); }
		 */

		// SiteLayoutCoordinates
		try {
			int siteLayout = CorbaClientScats.getSiteLayoutCoordinates(siteId, layout);
			if (siteLayout == GlobalVars.SUCCESS) {
				String XY = layout.value.coordX + "_" + layout.value.coordY;
				_siteIdXYCoordTable.put(new Integer(siteId), XY);
			} else {
				_log.info("MapMatching SiteId :" + siteId + ", No SiteLayoutCoordinates From SCATS");
			}
		} catch (Exception e) {
			_log.error("Error in Getting SiteLayoutLocation From Scats:", e);
		}
	}

	/**
	 * Updates sitelayoutarms in the database of specific site or inserts new
	 * records in to database for that site if cannot update
	 * 
	 * @param siteId
	 * @param arms
	 * @param conn
	 */
	public static void saveSiteLayoutArms(Connection _conn, int siteId, SCATS.SiteLayoutArmStructSeqHolder arms,
			Connection conn) {
		PreparedStatement pstmt = null;
		PreparedStatement pstmt1 = null;
		int result = 0;
		String str = "";
		try {
			pstmt = _conn.prepareStatement(arms_update);
			pstmt1 = _conn.prepareStatement(arms_insert);

			for (int j = 0; j < arms.value.length; j++) {
				str = "Updated";
				pstmt.setShort(1, arms.value[j].streetIdx);
				pstmt.setShort(2, arms.value[j].angle);
				pstmt.setShort(3, arms.value[j].laneConfig);
				pstmt.setInt(4, arms.value[j].laneArrows);
				pstmt.setShort(5, arms.value[j].nextSite);
				pstmt.setInt(6, siteId);
				pstmt.setShort(7, arms.value[j].armNo);
				result = pstmt.executeUpdate();
				if (result < 1) {
					pstmt1.setInt(1, siteId);
					pstmt1.setShort(2, arms.value[j].armNo);
					pstmt1.setShort(3, arms.value[j].streetIdx);
					pstmt1.setShort(4, arms.value[j].angle);
					pstmt1.setShort(5, arms.value[j].laneConfig);
					pstmt1.setInt(6, arms.value[j].laneArrows);
					pstmt1.setShort(7, arms.value[j].nextSite);
					pstmt1.executeUpdate();
					str = "Inserted";
				}
				_log.info(str + " SiteLayoutArms For Site " + siteId + " and Arm :" + arms.value[j].armNo
						+ " into DBO.SITE_ARM_CONFIG");
			}
		} catch (Exception ee) {
			_log.error("Could not Save SiteLayoutArms ", ee);
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(pstmt1);
		}
	}

	/**
	 * Deletes sitelayoutsignalgroups of specific site and inserts new records for
	 * deleted site
	 * 
	 * @param siteId
	 * @param sigGrps
	 */
	public static void saveSiteLayoutSignalGroups(Connection _conn, int siteId,
			SCATS.SiteLayoutSigGrpStructSeqHolder sigGrps) {
		PreparedStatement pstmt = null;
		PreparedStatement pstmt1 = null;
		String str = "";
		try {
			// delete the total record for the site, and insert one by one
			pstmt = _conn.prepareStatement(groups_delete);
			pstmt.setInt(1, siteId);
			pstmt.executeUpdate();
			_log.info("Deleted Records from DBO.SITE_SIGNAL_GRP_CONFIG For Site :" + siteId);
			pstmt1 = _conn.prepareStatement(groups_insert);

			for (int j = 0; j < sigGrps.value.length; j++) {
				int dir_type = sigGrps.value[j].grpDirnType / 256;
				// int EntPlusExit = sigGrps.value[j].grpDirnType-(dir_type*256);
				int EntPlusExit = sigGrps.value[j].grpDirnType % 256;
				int exit = 0;
				int ent = 0;
				if (EntPlusExit >= 16) {
					exit = EntPlusExit / 16;
					ent = EntPlusExit % 16;
				} else {
					ent = EntPlusExit;
				}
				int i = 1;
				pstmt1.setInt(i++, siteId);
				pstmt1.setString(i++, sigGrps.value[j].sigGrpNo);
				pstmt1.setShort(i++, (short) dir_type);
				pstmt1.setShort(i++, (short) ent);
				pstmt1.setShort(i++, (short) exit);
				pstmt1.executeUpdate();
				str = "Inserted";
				_log.info(str + " SiteLayoutSignalGroups For Site :" + siteId + " and " + "SigGroup :"
						+ sigGrps.value[j].sigGrpNo + " into DBO.SITE_SIGNAL_GRP_CONFIG");
			} // for
		} catch (Exception ee) {
			_log.error("Could not Save SiteLayoutignalGroups ", ee);
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(pstmt1);
		}
	}

	/**
	 * Updates sitelayoutphases in the database of specific site or Inserts new
	 * records for that site if cannot update
	 * 
	 * @param siteId
	 * @param phases
	 */
	public static void saveSiteLayoutPhases(Connection _conn, int siteId, SCATS.SiteLayoutPhaseStructSeqHolder phases) {
		PreparedStatement pstmt = null;
		PreparedStatement pstmt1 = null;
		int result = 0;
		String str = "";
		try {
			pstmt1 = _conn.prepareStatement(
					"insert into DBO.SITE_PHASE_CONFIG (SITE_ID,PHASE_NAME,SIGNAL_GRP_NO_LIST) VALUES (?,?,?)");
			pstmt = _conn.prepareStatement(
					"update DBO.SITE_PHASE_CONFIG set SIGNAL_GRP_NO_LIST=? where SITE_ID=? AND PHASE_NAME=?");

			for (int j = 0; j < phases.value.length; j++) {
				short[] sgnArray = new short[phases.value[j].sigGrpNos.length];
				for (int i = 0; i < phases.value[j].sigGrpNos.length; i++) {
					sgnArray[i] = phases.value[j].sigGrpNos[i];
				}
				ArrayDescriptor desc = ArrayDescriptor.createDescriptor("DBO.SIGNAL_TBL",
						DB_Connection.getPhysicalConnection(_conn));
				ARRAY newArray = new ARRAY(desc, DB_Connection.getPhysicalConnection(_conn), sgnArray);
				str = "Updated";
				pstmt.setArray(1, newArray);
				pstmt.setInt(2, siteId);
				pstmt.setString(3, phases.value[j].phaseName);
				result = pstmt.executeUpdate();
				if (result < 1) {
					pstmt1.setInt(1, siteId);
					// Note :phase_name followed by empty string is coming from scats
					pstmt1.setString(2, phases.value[j].phaseName);
					pstmt1.setArray(3, newArray);
					pstmt1.executeUpdate();
					str = "Inserted";
				}
				_log.info(str + " SiteLayoutPhases For Site " + siteId + " and " + " Phase : "
						+ phases.value[j].phaseName + "into DBO.SITE_PHASE_CONFIG");
			}
		} catch (Exception ee) {
			_log.error("Could not Save SiteLayoutPhases ", ee);
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(pstmt1);
		}
	}

	/**
	 * Updates sitelayout streets in the database for specific site or Inserts new
	 * records for that site if cannot update
	 * 
	 * @param siteId
	 * @param streets
	 */
	public static void saveSiteLayoutStreets(Connection _conn, int siteId,
			SCATS.SiteLayoutStreetStructSeqHolder streets) {
		stHash = new Hashtable<String, String>();
		PreparedStatement pstmt = null;
		PreparedStatement pstmt1 = null;
		int result = 0;
		String str = "";
		try {
			pstmt = _conn.prepareStatement(street_update);
			pstmt1 = _conn.prepareStatement(street_insert);

			for (int i = 0; i < streets.value.length; i++) {
				str = "Updated";
				stHash.put(String.valueOf(streets.value[i].index), streets.value[i].streetName);
				pstmt.setString(1, streets.value[i].streetName);
				pstmt.setInt(2, siteId);
				pstmt.setShort(3, streets.value[i].index);
				result = pstmt.executeUpdate();
				if (result < 1) {
					pstmt1.setInt(1, siteId);
					pstmt1.setShort(2, streets.value[i].index);
					pstmt1.setString(3, streets.value[i].streetName);
					pstmt1.executeUpdate();
					str = "Inserted";
				}
				_log.info(str + " SiteLayoutStreets For Site" + siteId + " and IDX " + streets.value[i].index
						+ " into DBO.SITE_STREET_CONFIG");
			}
		} catch (Exception ee) {
			_log.error("Could not Save SiteLayoutStreets ", ee);
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(pstmt1);
		}
	}

	/**
	 * Updates sitelayout detectors in the database for specific site or Inserts new
	 * records for that site if cannot update
	 * 
	 * @param siteId
	 * @param detectors
	 */
	public static void saveSiteLayoutDetector(Connection _conn, int siteId,
			SCATS.SiteLayoutDetectorStructSeqHolder detectors) {
		PreparedStatement pstmt = null;
		PreparedStatement pstmt1 = null;
		int result = 0;
		String str = "";
		try {
			pstmt = _conn.prepareStatement(detector_update);
			pstmt1 = _conn.prepareStatement(detector_insert);

			for (int j = 0; j < detectors.value.length; j++) {
				int i = 1;
				str = "Updated";
				short arm_no = detectors.value[j].armNo;
				short det_no = detectors.value[j].detNo;
				pstmt.setShort(i++, arm_no);
				pstmt.setShort(i++, detectors.value[j].laneNo);
				pstmt.setShort(i++, detectors.value[j].detPos);
				pstmt.setInt(i++, siteId);
				pstmt.setShort(i++, det_no);

				result = pstmt.executeUpdate();
				if (result < 1) {
					i = 1;
					pstmt1.setInt(i++, siteId);
					pstmt1.setShort(i++, detectors.value[j].detNo);
					pstmt1.setShort(i++, detectors.value[j].armNo);
					pstmt1.setShort(i++, detectors.value[j].laneNo);
					pstmt1.setShort(i++, detectors.value[j].detPos);
					pstmt1.executeUpdate();
					str = "Inserted";
				}
				_log.info(str + " SiteLayoutDetectors For Site" + siteId + " and " + "DetNo :"
						+ detectors.value[j].detNo + " into DBO.SITE_DETECTOR_CONFIG");
			}
		} catch (Exception ee) {
			_log.error("Could not Save SiteLayoutDetectors ", ee);
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(pstmt1);
		}
	}

	// Might be needed in future
	public static void saveSiteLayoutLocation(short siteId, SCATS.SiteLayoutLocationStructHolder location) {
		// save the values in to vector
		locationVect = new Vector<String>();
		locationVect.addElement(String.valueOf(siteId));
		locationVect.addElement(location.value.suburb);
		locationVect.addElement(location.value.division);
		locationVect.addElement(location.value.mapRef);
	}

	/**
	 * Returns SiteId and XY coordinates relation buffer
	 * 
	 * @return
	 */
	public static Hashtable<Integer, String> getSiteIdXYTable() {
		return _siteIdXYCoordTable;
	}

	/**
	 * Returns SiteId and SiteLayoutStreetStruct relation buffer
	 * 
	 * @return
	 */
	public static Hashtable<Integer, SiteLayoutStreetStructSeqHolder> getStreetIndexNameTable() {
		return _streetIndexNameTable;
	}

	/**
	 * Returns SiteId and SiteLayoutArmStruct relation buffer
	 * 
	 * @return
	 */
	public static Hashtable<Integer, SiteLayoutArmStructSeqHolder> getSiteLayoutArmTable() {
		return _siteLayoutArmTable;
	}

	/**
	 * Returns SiteId and SiteLayoutDetectorStruct relation buffer
	 * 
	 * @return
	 */
	public static Hashtable<Integer, SiteLayoutDetectorStructSeqHolder> getSiteArmDetTable() {
		return _siteArmDetTable;
	}

}
