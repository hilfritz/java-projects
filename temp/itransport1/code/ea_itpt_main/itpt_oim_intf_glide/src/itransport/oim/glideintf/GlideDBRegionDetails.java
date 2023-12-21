package itransport.oim.glideintf;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Hashtable;
import java.util.Vector;

import org.apache.log4j.Logger;
import org.omg.CORBA.ShortHolder;

import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Reads Region Details, Updates Database and keeps in buffer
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

public class GlideDBRegionDetails {

	private static String insert_region = "insert into DBO.REGION (SS_NO,REGION_NAME,SITE_ID) VALUES (?,?,?)";
	private static String update_region = "update DBO.REGION set SS_NO = ?, " + "REGION_NAME = ?  where SITE_ID = ?";
	private static String insert_sps = "insert into dbo.SITE_PLAN_STATUS (SITE_ID,SPLIT_PLAN_NO,OFFSET_PLAN_NO,"
			+ "LINK_PLAN_NO,CYCLE_TIME,CTL_MODE,SP_LOCKED,OP_LOCKED,SS_LOCKS,PT_A,PT_B,PT_C,"
			+ "PT_D,PT_E,PT_F,PT_G) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	private static Hashtable<String, SCATS.SiteSSStruct[]> _regionDetails = new Hashtable<String, SCATS.SiteSSStruct[]>();

	private static Hashtable<String, String> _regionMap = new Hashtable<String, String>(); /*
																							 * ver 6.10 region no and
																							 * name mapping table
																							 */

	private static Vector<String> _delFromTables = new Vector<String>();
	private static Vector<String> _delFromFBTables = new Vector<String>();
	static {
		_delFromTables.addElement("DBO.REGION");
		_delFromTables.addElement("DBO.SITE_ARM_CONFIG");
		_delFromTables.addElement("DBO.SITE_SIGNAL_GRP_CONFIG");
		_delFromTables.addElement("DBO.SITE_STREET_CONFIG");
		_delFromTables.addElement("DBO.SITE_PHASE_CONFIG");
		_delFromTables.addElement("DBO.SITE_DETECTOR_CONFIG");
		_delFromTables.addElement("DBO.SITE_SPLIT_PLAN");
		_delFromTables.addElement("DBO.SITE_OFFSET_PLAN");
		_delFromTables.addElement("DBO.SITE_PHASE_INTERGREEN");
		_delFromTables.addElement("DBO.SITE_INVENTORY");
		_delFromTables.addElement("DBO.SITE_PLAN_STATUS");
		_delFromTables.addElement("DBO.GLIDE_ARM_LINK");
		_delFromTables.addElement("DBO.SASI_DET_MAPPING");
		_delFromTables.addElement("GISDBO.GIS_GLIDE_SITE");

		_delFromFBTables.addElement("DBO.SITE_ARM_CONFIG");
		_delFromFBTables.addElement("DBO.SASI_DET_MAPPING");
		_delFromFBTables.addElement("DBO.SITE_INVENTORY");
		_delFromFBTables.addElement("DBO.SITE_PLAN_STATUS");

		_delFromFBTables.addElement("DBO.REGION");
		_delFromFBTables.addElement("DBO.SITE_DETECTOR_CONFIG");
		_delFromFBTables.addElement("DBO.SITE_OFFSET_PLAN");
		_delFromFBTables.addElement("DBO.SITE_SPLIT_PLAN");
		_delFromFBTables.addElement("GISDBO.GIS_GLIDE_SITE");
	}

	private static Logger _log = Logger.getLogger(GlideDBRegionDetails.class);

	public GlideDBRegionDetails() {
	}

	/**
	 * Initialised DBRegionDetails class
	 */
	public static void init() {
		// do initial task
		Connection conn = null;
//		Connection fbconn = null;
		try {
			Hashtable<String, SCATS.SiteSSStruct[]> regionDetails = new Hashtable<String, SCATS.SiteSSStruct[]>();
			Hashtable<String, String> regionMap = new Hashtable<String, String>();

			conn = DB_Connection.getOperationConnection(false);
//			fbconn = DB_Connection.getFallbackConnection(false);

			SCATS.StringSeqHolder regionNames = new SCATS.StringSeqHolder();
			short regList = CorbaClientScats.getRegionList(regionNames);
			if (regList == GlobalVars.SUCCESS) {
				for (String region : regionNames.value) {

					ShortHolder regionNo = new ShortHolder();
					ShortHolder scatsVersion = new ShortHolder();
					ShortHolder licenceOptions = new ShortHolder();
					org.omg.CORBA.StringHolder ipAddress = new org.omg.CORBA.StringHolder();
					org.omg.CORBA.IntHolder ipPort = new org.omg.CORBA.IntHolder();
					SCATS.SiteSSStructSeqHolder sites = new SCATS.SiteSSStructSeqHolder();
					// get each region details
					short regDetails = CorbaClientScats.getRegionDetails(region, regionNo, scatsVersion, licenceOptions,
							ipAddress, ipPort, sites);
					if (regDetails == GlobalVars.SUCCESS) {
						// master region details buffer, will be used by many classes
						regionDetails.put(region, sites.value);

						/* ver 6.10 region name and no mapping table */
						regionMap.put(Short.toString(regionNo.value), region);

						// create siteIdVector for each region separately
						Vector<String> siteIdVect = new Vector<String>();

						// save site by site to database
						for (SCATS.SiteSSStruct site : sites.value) {
							siteIdVect.addElement(String.valueOf(site.siteId));
							saveRegionDetails(conn, region, site.siteId, site.ssNo);
							updateSitePlanStatus(conn, site.siteId);
						}
						// update sites in all database tables of this region, in platform mode
						if (Configs.getRunningMode() == GlobalVars.PLATFORM_MODE) {
							try {
								updateAllTables(conn, null, siteIdVect, region);
							} catch (Exception e) {
								_log.error(e);
							}
						}
					}

				}
			}

			DB_Connection.commit(conn);
//			DB_Connection.commit(fbconn);

			_regionDetails = regionDetails;
			_regionMap = regionMap;

		} catch (Exception e) {
			_log.error("GlideDBRegionDetails.init():", e);
		} finally {
			DB_Connection.close(conn);
//			DB_Connection.close(fbconn);
		}
	}

	/**
	 * Saves region details in to database
	 * 
	 * @param reg_name
	 * @param site_id
	 * @param ss_no
	 */
	public static void saveRegionDetails(Connection conn, String reg_name, int site_id, short ss_no) {
		PreparedStatement pstmt = null;
		String str = "Updated";
		try {
			pstmt = conn.prepareStatement(update_region);
			// add siteIds in to vector
			int col = 1;
			pstmt.setInt(col++, ss_no);
			pstmt.setString(col++, reg_name);
			pstmt.setInt(col++, site_id);
			int result = pstmt.executeUpdate();
			if (result < 1) {
				pstmt = conn.prepareStatement(insert_region);
				pstmt.setInt(1, ss_no);
				pstmt.setString(2, reg_name);
				pstmt.setInt(3, site_id);
				pstmt.executeUpdate();
				str = "Inserted";
			}
			_log.info(str + " Region: " + reg_name + ", Site: " + site_id + ", SS: " + ss_no + " in to DBO.REGION");
		} catch (Exception ee) {
			_log.error("Could not insert ", ee);
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	/**
	 * Update site_plans_status table with new sites for oiengine
	 * 
	 * @param siteId
	 */
	public static void updateSitePlanStatus(Connection conn, int siteId) {

		if (!GlideInterfaceBuffer.getSPSSiteIdBuffer().contains(String.valueOf(siteId))) {
			PreparedStatement pstmt = null;
			try {
				pstmt = conn.prepareStatement(insert_sps);
				int col = 1;
				pstmt.setInt(col++, siteId);
				pstmt.setInt(col++, 0);
				pstmt.setInt(col++, 0);
				pstmt.setInt(col++, 0);
				pstmt.setInt(col++, 0);
				pstmt.setInt(col++, 0);
				pstmt.setInt(col++, 0);
				pstmt.setInt(col++, 0);
				pstmt.setInt(col++, 0);
				pstmt.setInt(col++, -1);
				pstmt.setInt(col++, -1);
				pstmt.setInt(col++, -1);
				pstmt.setInt(col++, -1);
				pstmt.setInt(col++, -1);
				pstmt.setInt(col++, -1);
				pstmt.setInt(col++, -1);
				pstmt.executeUpdate();
				_log.info("Inserted SiteId :" + siteId + " into SITE_PLAN_STATUS");
			} catch (Exception ee) {
				_log.error("Could not insert ", ee);
			} finally {
				DB_Connection.close(pstmt);
			}
		}
	}

	public static void updateAllTables(Connection conn, Connection fbconn, Vector<String> _siteIdVect, String region) {
		// get sites to be deleted from master table REGION
		Vector<String> deleteSites = null;
		try {
			deleteSites = getExtraSitesFromRegion(conn, _siteIdVect, region);
		} catch (Exception e) {
			_log.error(e);
		}
		if (deleteSites.size() > 0) {
			// delete extra sites & its corresponding records from master table first
			try {
				delFromAllTabels(deleteSites, _delFromTables, conn);
			} catch (Exception e) {
				_log.error(e);
			}
			// delete from fallback database tables
//			try {
//				delFromAllTabels(deleteSites, _delFromFBTables, fbconn);
//			} catch (Exception e) {
//				_log.error(e);
//			}
		}
	}

	/**
	 * Get the extra sites from master table Region
	 * 
	 * @param region
	 * @return
	 */
	public static Vector<String> getExtraSitesFromRegion(Connection conn, Vector<String> _siteIdVect, String region) {

		Vector<String> _extraSites = new Vector<String>();
		String query = "select SITE_ID from DBO.REGION where REGION_NAME='" + region + "'";
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		short site_id = 0;
		try {
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			while (rs.next()) { // siteId found
				site_id = rs.getShort("SITE_ID");
				// check in the vector whethere it exists
				if (!_siteIdVect.contains(String.valueOf(site_id))) {
					// save all siteIds which are extra and delete them later
					_extraSites.addElement(String.valueOf(site_id));
				}
			} // rs
		} catch (Exception ee) {
			_log.error(ee);
			return _extraSites;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
		}
		return _extraSites;
	}

	/**
	 * Deletes extra sites from required tables of Platform and Fallback database
	 * 
	 * @param extra
	 * @param delFromTables
	 * @param conn
	 */
	public static void delFromAllTabels(Vector<String> extra, Vector<String> delFromTables, Connection conn) {
		// get one by one table
		for (int k = 0; k < delFromTables.size(); k++) {
			String table = delFromTables.elementAt(k);
			String delete = "delete from " + table + " where SITE_ID = ?";
			PreparedStatement pstmt = null;
			// if there are extra sites in any of table delete them
			try {
				pstmt = conn.prepareStatement(delete);
				for (int i = 0; i < extra.size(); i++) {
					int result = 0;
					short site_id = (short) Integer.parseInt(extra.elementAt(i));
					pstmt.setShort(1, site_id);
					result = pstmt.executeUpdate();
					if (result > 0) {
						_log.info("Deleted Site :" + site_id + " from table :" + table);
					}
				}
			} catch (Exception e) {
				_log.error("Could not Delete Site from table :" + table + " due to ", e);
			} finally {
				DB_Connection.close(pstmt);
			}
		} // tables for
	}

	/**
	 * Return region details buffer
	 * 
	 * @return
	 */
	public static Hashtable<String, SCATS.SiteSSStruct[]> getRegionDetails() {
		return _regionDetails;
	}

	/**
	 * ver 6.10
	 * 
	 * @return
	 */
	public static Hashtable<String, String> getRegionMap() {
		return _regionMap;
	}

	// For EA
	// returns string[2] - string[0]=region , string[1]=site id
	public static String[] getRegionNameSSNo(int site_id) {
		String[] result = new String[0];

		for (String region : _regionDetails.keySet()) {
			SCATS.SiteSSStruct[] sites = _regionDetails.get(region);

			for (SCATS.SiteSSStruct ssStruct : sites) {
				if (ssStruct.siteId == site_id) {
					result = new String[2];
					result[0] = region;
					result[1] = String.valueOf(ssStruct.ssNo);// region name + "_" + ssNo
				}
			}
		}

		return result;
	}

}
