package itransport.oim.glideintf;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

import org.apache.log4j.Logger;

import SCATS.SiteSSStruct;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Gets Stored Plans from Scats and saves in to Database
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

public class GlideDBStoredPlan {

	private static String insert_split_plan = "insert into DBO.SITE_SPLIT_PLAN (SITE_ID,SPLIT_PLAN_NO,FLAGS,"
			+ "DCL,LATE_DEMAND_THRESHOLD,PHASE_ID,SPLIT_VAL,FEATURES,NEXT_PHASE,ALLOW_LATE_DEMANDS) VALUES (?,?,?,?,?,?,?,?,?,?)";

	/*
	 * private static String update_split_plan =
	 * "update DBO.SITE_SPLIT_PLAN set FLAGS = ?, DCL=?, LATE_DEMAND_THRESHOLD=?, "
	 * +
	 * "SPLIT_VAL=?,FEATURES=?,NEXT_PHASE=?, ALLOW_LATE_DEMANDS=?  where SITE_ID = ? AND SPLIT_PLAN_NO=? AND PHASE_ID = ?"
	 * ;
	 */
	private static String delete_split_plans = "delete from DBO.SITE_SPLIT_PLAN where SITE_ID = ?";

	private static String insert_offset_plan = "insert into DBO.SITE_OFFSET_PLAN (SITE_ID,PLAN_NO,LCL_OFFSET,HCL_OFFSET,SLAVE_INTERSECTION,COORDINATED_PHASE,MASTER_INT_NUM,SLAVE_OFFSET,MASTER_PHASE) VALUES (?,?,?,?,?,?,?,?,?)";

	/*
	 * private static String update_offset_plan =
	 * "update DBO.SITE_OFFSET_PLAN set LCL_OFFSET = ?, HCL_OFFSET=?,SLAVE_INTERSECTION = ?, "
	 * +
	 * "COORDINATED_PHASE=?,MASTER_INT_NUM=?,SLAVE_OFFSET=?,MASTER_PHASE=?  where SITE_ID = ? AND PLAN_NO=?"
	 * ;
	 */
	private static String delete_offset_plans = "delete from DBO.SITE_OFFSET_PLAN where SITE_ID = ?";

	private static String insert_site_intergreen = "insert into DBO.SITE_PHASE_INTERGREEN (SITE_ID,PHASE_NAME,INTERGREEN_TIME) VALUES (?,?,?)";
	private static String update_site_intergreen = "update DBO.SITE_PHASE_INTERGREEN set INTERGREEN_TIME= ? where SITE_ID = ? AND PHASE_NAME = ? ";

	private static String insert_ss_link_plan = "insert into DBO.SS_LINK_PLAN (REGION_NAME,SS_NO,PLAN_NO,LCL,"
			+ "HCL,SITE_ID,PHASE_ID) VALUES (?,?,?,?,?,?,?)";

	/*
	 * private static String update_ss_link_plan =
	 * "update DBO.SS_LINK_PLAN set  LCL=?, " +
	 * "HCL = ?,SITE_ID=?,PHASE_ID=? where REGION_NAME=? AND SS_NO=? AND PLAN_NO=?";
	 */
	private static String delete_ss_link_plans = "delete from DBO.SS_LINK_PLAN where REGION_NAME=? AND SS_NO=?";

	private static String insert_ss_offset_plan = "insert into DBO.SS_OFFSET_PLAN (REGION_NAME,SS_NO,PLAN_NO,LCL_OFFSET,HCL_OFFSET) VALUES (?,?,?,?,?)";

	/*
	 * private static String update_ss_offset_plan =
	 * "update DBO.SS_OFFSET_PLAN set LCL_OFFSET=?, " +
	 * "HCL_OFFSET = ? where REGION_NAME = ? AND SS_NO = ? AND PLAN_NO=?";
	 */
	private static String delete_ss_offset_plans = "delete from DBO.SS_OFFSET_PLAN where REGION_NAME=? AND SS_NO=?";

	private static String insert_ss_cycle_plan = "insert into DBO.SS_CYCLE_PLAN (REGION,SS_NO,CYCLE_PLAN_NO,CYCLE_LENGTH) VALUES (?,?,?,?)";

	/*
	 * private static String update_ss_cycle_plan =
	 * "update DBO.SS_CYCLE_PLAN set CYCLE_LENGTH=? where REGION = ? AND SS_NO = ? AND CYCLE_PLAN_NO=?"
	 * ;
	 */
	private static String delete_ss_cycle_plans = "delete from DBO.SS_CYCLE_PLAN where REGION=? AND SS_NO=?";

	private static String insert_ss_cycle_plan_misc = "insert into DBO.SS_CYCLE_TIME_CONFIG (REGION,SS_NO,MIN_CT,ALT_MIN1,"
			+ "ALT_MIN2,STRETCH_CT,MAX_CT,MAX_CTDS,STRETCH_CTDS) VALUES (?,?,?,?,?,?,?,?,?)";

	/*
	 * private static String update_ss_cycle_plan_misc =
	 * "update DBO.SS_CYCLE_TIME_CONFIG set MIN_CT=?, ALT_MIN1=?, ALT_MIN2=?,"+
	 * "STRETCH_CT=?, MAX_CT=?, MAX_CTDS=?, STRETCH_CTDS=? "+
	 * "where REGION = ? AND SS_NO = ? ";
	 */
	private static String delete_ss_cycle_plan_misc = "delete from DBO.SS_CYCLE_TIME_CONFIG where REGION=? AND SS_NO=?";

//  private static Hashtable _regionDetails;
	private static Vector<String> _subSysVector;
	private static Logger _log = Logger.getLogger(GlideDBStoredPlan.class);
	private static boolean _fortnight;

	public GlideDBStoredPlan() {
	}

	/**
	 * Initialises GlideDBStoredPlan buffer
	 */
	public static void init(boolean fortnight) {
		_fortnight = fortnight;
		Connection _opeconn = null;
//		Connection _fbconn = null;
		try {
			_subSysVector = new Vector<String>();

			_opeconn = DB_Connection.getOperationConnection(false);
//			_fbconn = DB_Connection.getFallbackConnection(false);

			updateStoredPlans(_opeconn, null);

			DB_Connection.commit(_opeconn);
//			DB_Connection.commit(_fbconn);

			// Inform OIE that Site Split Plans is updated
			CorbaClientOIE.GO_SiteSplitPlansUpdated();
		} catch (Exception e) {
			_log.error(e);

		} finally {
			DB_Connection.close(_opeconn);
//			DB_Connection.close(_fbconn);
		}
	}

	/**
	 * Updates stored plans of all regions
	 */
	public static void updateStoredPlans(Connection _opeconn, Connection _fbconn) {
		// get region details from the buffer
		Hashtable<String, SCATS.SiteSSStruct[]> _regionDetails = GlideDBRegionDetails.getRegionDetails();
		// for each siteId/ss, all plans to be retrieved and saved into database
		Enumeration<String> enume = _regionDetails.keys();
		while (enume.hasMoreElements()) {
			String region = enume.nextElement();
			handleRegionStoredPlans(_opeconn, _fbconn, _regionDetails, region);
		}
	}

	/**
	 * Handles stored plans of specific region
	 * 
	 * @param region
	 */
	public static void handleRegionStoredPlans(Connection _opeconn, Connection _fbconn,
			Hashtable<String, SCATS.SiteSSStruct[]> _regionDetails, String region) {
		// get the database connection once for each region and commit all operations
		// sleep (configurable interval) before calling another region stored plans
		// required by LTA (Richards and Chua) 25/03/04, Save stored plans in to
		// fallback database in platform mode every fortnight--required by LTA
		// told by SJ --- 17/05
		try {
			_log.info("Waiting Before Calling :" + region + " Stored Plans...");
			Thread.sleep(Configs.WaitForRegionStoredPlans() * 1000);
		} catch (Exception e) {
			_log.error(e);
		}

		SiteSSStruct[] regionSites = _regionDetails.get(region);
		if (regionSites != null) {
			for (int i = 0; i < regionSites.length; i++) {
				int siteId = regionSites[i].siteId;
				short ssNo = regionSites[i].ssNo;
				processStoredPlans(_opeconn, _fbconn, region, ssNo, siteId);
			}
		}

		// clear subsystem buffer
		_subSysVector.removeAllElements();
	}

	/**
	 * Gets site specific and subsystem specific stored plans of region
	 * 
	 * @param region
	 * @param ssNo
	 * @param siteId
	 */
	public static void processStoredPlans(Connection _opeconn, Connection _fbconn, String region, short ssNo,
			int siteId) {

		// If the connection is down during weekly config, stop calling functions
		if (!CorbaClientScats.isReady()) {
			return;
		}
		// sleep (configurable interval) before calling another Site stored plans
		// required by LTA (Chua) 25/03/04
		try {
			Thread.sleep(Configs.WaitForSiteStoredPlans() * 1000);
		} catch (Exception e) {
			_log.error(e);
		}

		_log.info("Getting SiteSplitPlans,SiteOffsetPlans" + "for SiteId:" + siteId
				+ ",SSLinkPlans,SSOffsetPlans SSCyclePlans for SubSys :" + ssNo + " In Region: " + region
				+ " From Scats");

		SCATS.SiteSplitPlanStructHolder splitPlans = new SCATS.SiteSplitPlanStructHolder();
		SCATS.SiteOffsetPlanStructSeqHolder offsetPlans = new SCATS.SiteOffsetPlanStructSeqHolder();
		SCATS.InterGreenPhaseStructSeqHolder greenTime = new SCATS.InterGreenPhaseStructSeqHolder();

		// SiteSplitPlans
		int splitPlan = CorbaClientScats.getSiteSplitPlans(siteId, splitPlans);
		if (splitPlan == GlobalVars.SUCCESS) {
			saveSiteSplitPlans(siteId, splitPlans, _opeconn);
			if (_fortnight) {
//        _log.info("FallBack DataBase");
//        saveSiteSplitPlans(siteId, splitPlans, _fbconn);
			}
		} else {
			_log.warn("No SiteSplitPlans for Site: " + siteId);
		}

		// SiteOffsetPlans
		int offsetPlan = CorbaClientScats.getSiteOffsetPlans(siteId, offsetPlans);
		if (offsetPlan == GlobalVars.SUCCESS) {
			saveSiteOffsetPlans(siteId, offsetPlans, _opeconn);
			if (_fortnight) {
//        _log.info("FallBack DataBase");
//        saveSiteOffsetPlans(siteId, offsetPlans, _fbconn);
			}
		} else {
			_log.warn("No SiteOffsetPlans for Site: " + siteId);
		}

		// SiteIntergreen Time only in PlatForm Mode and pf database only
		if (Configs.getRunningMode() == GlobalVars.PLATFORM_MODE) {
			int green = CorbaClientScats.getSiteInterGreenTime(siteId, greenTime);
			if (green == GlobalVars.SUCCESS) {
				saveSiteInterGreenTime(_opeconn, siteId, greenTime);
			} else {
				_log.warn("No InterGreenTime for Site: " + siteId);
			}
		}

		// as same SubSystem will be more than once check whether it is alreay used
		if (!_subSysVector.contains(String.valueOf(ssNo))) {

			// add that ss in to the vector
			_subSysVector.addElement(String.valueOf(ssNo));
			SCATS.LinkPlanStructSeqHolder linkPlans = new SCATS.LinkPlanStructSeqHolder();
			SCATS.SSOffsetPlanStructSeqHolder ssOffPlans = new SCATS.SSOffsetPlanStructSeqHolder();
			SCATS.SSCyclePlanStructHolder ssCPlans = new SCATS.SSCyclePlanStructHolder();

			// SSLinkPlans
			int linkPlan = CorbaClientScats.getSSLinkPlans(region, ssNo, linkPlans);
			if (linkPlan == GlobalVars.SUCCESS) {
				saveSSLinkPlans(region, ssNo, linkPlans, _opeconn);
				if (_fortnight) {
//          _log.info("FallBack DataBase");
//          saveSSLinkPlans(region, ssNo, linkPlans, _fbconn);
				}
			} else {
				_log.warn("No SSLinkPlans for SubSys: " + ssNo);
			}

			// SSOffsetPlans
			int ssoffset = CorbaClientScats.getSSOffsetPlans(region, ssNo, ssOffPlans);
			if (ssoffset == GlobalVars.SUCCESS) {
				saveSSOffsetPlans(region, ssNo, ssOffPlans, _opeconn);
				if (_fortnight) {
//          _log.info("FallBack DataBase");
//          saveSSOffsetPlans(region, ssNo, ssOffPlans, _fbconn);
				}
			} else {
				_log.warn("No SSOffsetPlans for SubSys: " + ssNo);
			}

			// SSCylcePlans
			int cycleplan = CorbaClientScats.getSSCyclePlans(region, ssNo, ssCPlans);
			if (cycleplan == GlobalVars.SUCCESS) {
				saveSSCyclePlans(region, ssNo, ssCPlans, _opeconn);
				if (_fortnight) {
//          _log.info("FallBack DataBase");
//          saveSSCyclePlans(region, ssNo, ssCPlans, _fbconn);
				}
			} else {
				_log.warn("No SSCyclePlans for SubSys: " + ssNo);
			}
		}
	}

	/**
	 * Inserts new splitplans of specified site
	 * 
	 * @param siteId
	 * @param plans
	 */
	public static void saveSiteSplitPlans(int siteId, SCATS.SiteSplitPlanStructHolder plans, Connection conn) {
		// delete plans of this site before insert(Advised by SJ 12/02&nomore update)
		boolean deleted = deleteSplitPlans(siteId, conn);
		if (deleted) {
			PreparedStatement pstmt = null;
			try {
				pstmt = conn.prepareStatement(insert_split_plan);
				for (int j = 0; j < plans.value.planSeq.length; j++) {
					// newly added constraint as per SJ, discard plan 0 record
					if (plans.value.planSeq[j].planNo != 0) {
						for (int k = 0; k < plans.value.planSeq[j].phaseSeq.length; k++) {
							int i = 1;
							pstmt.setInt(i++, siteId);
							pstmt.setShort(i++, plans.value.planSeq[j].planNo);
							pstmt.setShort(i++, plans.value.planSeq[j].flags);
							pstmt.setShort(i++, plans.value.dcl);
							pstmt.setShort(i++, plans.value.lateDemandThreshold);
							pstmt.setString(i++, String.valueOf(plans.value.planSeq[j].phaseSeq[k].phaseId));
							pstmt.setShort(i++, plans.value.planSeq[j].phaseSeq[k].splitVal);
							pstmt.setShort(i++, plans.value.planSeq[j].phaseSeq[k].features);
							pstmt.setString(i++, String.valueOf(plans.value.planSeq[j].phaseSeq[k].nextPhase));
							pstmt.setShort(i++, plans.value.allowLateDemands);
							pstmt.executeUpdate();
							_log.info("Inserted Plan No : " + plans.value.planSeq[j].planNo + " PhaseId :"
									+ plans.value.planSeq[j].phaseSeq[k].phaseId + " For Site" + siteId
									+ " into  DBO.SITE_SPLIT_PLAN");
						} // inner for
					} // PLAN 0 record discarded
				} // outer for
			} catch (Exception ee) {
				_log.error("Could not Save SplitPlans", ee);
			} finally {
				DB_Connection.close(pstmt);
			}
		}
	}

	/**
	 * Deletes split plans for the specified site
	 * 
	 * @param siteId
	 * @return
	 */
	public static boolean deleteSplitPlans(int siteId, Connection conn) {

		boolean deleted = false;
		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement(delete_split_plans);
			pstmt.setInt(1, siteId);
			pstmt.executeUpdate();
			deleted = true;
		} catch (Exception e) {
			deleted = false;
			_log.error(e);
		} finally {
			DB_Connection.close(pstmt);
		}
		return deleted;

	}

	/**
	 * Inserts new offsetplans for the specified site
	 * 
	 * @param siteId
	 * @param plans
	 */
	public static void saveSiteOffsetPlans(int siteId, SCATS.SiteOffsetPlanStructSeqHolder plans, Connection conn) {
		// delete plans of this site before insert(Advised by SJ 12/02&nomore update)
		boolean deleted = deleteOffsetPlans(siteId, conn);
		if (deleted) {
			PreparedStatement pstmt = null;
			try {
				pstmt = conn.prepareStatement(insert_offset_plan);
				for (int j = 0; j < plans.value.length; j++) {
					int i = 1;
					pstmt.setInt(i++, siteId);
					pstmt.setShort(i++, plans.value[j].planNo);
					pstmt.setShort(i++, plans.value[j].lclOffset);
					pstmt.setShort(i++, plans.value[j].hclOffset);
					pstmt.setByte(i++, plans.value[j].slaveIntersection);
					pstmt.setString(i++, String.valueOf(plans.value[j].coordinatedPhase));
					pstmt.setInt(i++, plans.value[j].masterSiteId);
					pstmt.setShort(i++, plans.value[j].slaveOffset);
					pstmt.setString(i++, String.valueOf(plans.value[j].masterPhase));
					pstmt.executeUpdate();
					_log.info("Inserted Plan No : " + plans.value[j].planNo + " For Site" + siteId
							+ " into DBO.SITE_OFFSET_PLAN");
				}
			} catch (Exception ee) {
				_log.error(ee);
			} finally {
				DB_Connection.close(pstmt);
			}
		}
	}

	/**
	 * Deletes offset plans for the specified site
	 * 
	 * @param siteId
	 * @return
	 */
	public static boolean deleteOffsetPlans(int siteId, Connection conn) {

		boolean deleted = false;
		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement(delete_offset_plans);
			pstmt.setInt(1, siteId);
			pstmt.executeUpdate();
			deleted = true;
		} catch (Exception e) {
			deleted = false;
			_log.error(e);
		} finally {
			DB_Connection.close(pstmt);
		}
		return deleted;
	}

	/**
	 * Updates SiteInterGreenTime for the specified site in the database or Inserts
	 * new records for this site if cannot update
	 * 
	 * @param siteId
	 * @param greenTime
	 */
	public static void saveSiteInterGreenTime(Connection _opeconn, int siteId,
			SCATS.InterGreenPhaseStructSeqHolder greenTime) {
		PreparedStatement pstmt = null;
		PreparedStatement pstmt1 = null;
		int result = 0;
		String str = "";
		try {
			pstmt = _opeconn.prepareStatement(update_site_intergreen);
			pstmt1 = _opeconn.prepareStatement(insert_site_intergreen);

			for (int j = 0; j < greenTime.value.length; j++) {
				int i = 1;
				str = "Updated";
				short green_time = greenTime.value[j].interGreenTime;
				byte phase = greenTime.value[j].phase;
				pstmt.setShort(i++, green_time);
				pstmt.setInt(i++, siteId);
				pstmt.setByte(i++, phase);
				result = pstmt.executeUpdate();
				if (result < 1) {
					i = 1;
					pstmt1.setInt(i++, siteId);
					pstmt1.setByte(i++, phase);
					pstmt1.setShort(i++, green_time);
					pstmt1.executeUpdate();
					str = "Inserted";
				}
				_log.info(str + " InterGreenTime : " + green_time + " For Site" + siteId + " and Phase :" + phase
						+ "into DBO.SITE_PHASE_INTERGREEN");
			}
		} catch (Exception ee) {
			_log.error(ee);
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(pstmt1);
		}
	}

	/**
	 * Inserts new sslinkplans for the specified region and subsystem
	 * 
	 * @param region
	 * @param ssNo
	 * @param plans
	 */
	public static void saveSSLinkPlans(String region, short ssNo, SCATS.LinkPlanStructSeqHolder plans,
			Connection conn) {
		// delete plans of this region and ss before insert(Advised by SJ 12/02&nomore
		// update)
		boolean deleted = deleteSSLinkPlans(region, ssNo, conn);
		if (deleted) {
			PreparedStatement pstmt = null;
			try {
				pstmt = conn.prepareStatement(insert_ss_link_plan);
				for (int j = 0; j < plans.value.length; j++) {
					int i = 1;
					pstmt.setString(i++, region);
					pstmt.setShort(i++, ssNo);
					pstmt.setShort(i++, plans.value[j].PlanNo);
					pstmt.setShort(i++, plans.value[j].lcl);
					pstmt.setShort(i++, plans.value[j].hcl);
					pstmt.setInt(i++, plans.value[j].siteId);
					pstmt.setString(i++, String.valueOf(plans.value[j].phaseId));
					pstmt.executeUpdate();
					_log.info("Inserted Plan No : " + plans.value[j].PlanNo + "SubSys" + ssNo + "Region :" + region
							+ " into DBO.SS_LINK_PLAN");
				}
			} catch (Exception ee) {
				_log.error(ee);
			} finally {
				DB_Connection.close(pstmt);
			}
		}
	}

	/**
	 * Deletes sslinkplans for the specified region and subsystem
	 * 
	 * @param region
	 * @param ssno
	 * @return
	 */
	public static boolean deleteSSLinkPlans(String region, short ssno, Connection conn) {

		boolean deleted = false;
		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement(delete_ss_link_plans);
			pstmt.setString(1, region);
			pstmt.setShort(2, ssno);
			pstmt.executeUpdate();
			deleted = true;
		} catch (Exception e) {
			deleted = false;
			_log.error("Could not delete LinkPlans For Region :" + region + " and SS :" + ssno, e);
		} finally {
			DB_Connection.close(pstmt);
		}
		return deleted;
	}

	/**
	 * Inserts new ssoffsetplans for the specified region and subsystem
	 * 
	 * @param region
	 * @param ssNo
	 * @param plans
	 */
	public static void saveSSOffsetPlans(String region, short ssNo, SCATS.SSOffsetPlanStructSeqHolder plans,
			Connection conn) {
		// delete plans of this region and ss before insert(Advised by SJ 12/02&nomore
		// update)
		boolean deleted = deleteSSOffsetPlans(region, ssNo, conn);
		if (deleted) {
			PreparedStatement pstmt = null;
			try {
				pstmt = conn.prepareStatement(insert_ss_offset_plan);
				for (int j = 0; j < plans.value.length; j++) {
					int i = 1;
					pstmt.setString(i++, region);
					pstmt.setShort(i++, ssNo);
					pstmt.setShort(i++, plans.value[j].planNo);
					pstmt.setShort(i++, plans.value[j].lclOffset);
					pstmt.setShort(i++, plans.value[j].hclOffset);
					pstmt.executeUpdate();
					_log.info("Inserted Plan No : " + plans.value[j].planNo + "SubSys: " + ssNo + " Region: " + region
							+ " into DBO.SS_OFFSET_PLAN");
				} // for
			} catch (Exception ee) {
				_log.error(ee);
			} finally {
				DB_Connection.close(pstmt);
			}
		}
	}

	/**
	 * Deletes ssoffsetplans for the specified region and subsystem
	 * 
	 * @param region
	 * @param ssno
	 * @return
	 */
	public static boolean deleteSSOffsetPlans(String region, short ssno, Connection conn) {

		boolean deleted = false;
		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement(delete_ss_offset_plans);
			pstmt.setString(1, region.trim());
			pstmt.setShort(2, ssno);
			pstmt.executeUpdate();
			deleted = true;
		} catch (Exception e) {
			deleted = false;
			_log.error("Could not delete SSOffsetPlans For Region :" + region + " and SS :" + ssno, e);
		} finally {
			DB_Connection.close(pstmt);
		}
		return deleted;
	}

	/**
	 * Inserts new sscycleplans for the specified region and subsystem
	 * 
	 * @param region
	 * @param ssNo
	 * @param plans
	 */
	public static void saveSSCyclePlans(String region, short ssNo, SCATS.SSCyclePlanStructHolder plans,
			Connection conn) {
		// delete plans of this region and ss before insert(Advised by SJ 12/02&nomore
		// update)
		boolean delSSCP = deleteSSCyclePlans(region, ssNo, conn);
		boolean delCTC = deleteCycleTimeConfig(region, ssNo, conn);
		if (delSSCP && delCTC) {
			PreparedStatement pstmt1 = null;
			PreparedStatement pstmt2 = null;
			// save in to config table first
			try {
				pstmt1 = conn.prepareStatement(insert_ss_cycle_plan_misc);
				int k = 1;
				pstmt1.setString(k++, region);
				pstmt1.setShort(k++, ssNo);
				pstmt1.setShort(k++, plans.value.minCT);
				pstmt1.setShort(k++, plans.value.altMin1);
				pstmt1.setShort(k++, plans.value.altMin2);
				pstmt1.setShort(k++, plans.value.stretchCT);
				pstmt1.setShort(k++, plans.value.maxCT);
				pstmt1.setShort(k++, plans.value.maxCTDS);
				pstmt1.setShort(k++, plans.value.stretchCTDS);
				pstmt1.executeUpdate();
				_log.info("Inserted Cycle Times into DBO.SS_CYCLE_TIME_CONFIG");
			} catch (Exception ee) {
				_log.error(ee);
			} finally {
				DB_Connection.close(pstmt1);
			}

			// save all plans in to vector first
			Vector<String> cycle_plans = new Vector<String>();
			cycle_plans.addElement(String.valueOf(plans.value.plan1CT));
			cycle_plans.addElement(String.valueOf(plans.value.plan2CT));
			cycle_plans.addElement(String.valueOf(plans.value.plan3CT));
			cycle_plans.addElement(String.valueOf(plans.value.plan4CT));
			cycle_plans.addElement(String.valueOf(plans.value.plan5CT));
			cycle_plans.addElement(String.valueOf(plans.value.plan6CT));
			cycle_plans.addElement(String.valueOf(plans.value.plan7CT));
			cycle_plans.addElement(String.valueOf(plans.value.plan8CT));
			cycle_plans.addElement(String.valueOf(plans.value.plan9CT));
			cycle_plans.addElement(String.valueOf(plans.value.plan10CT));
			cycle_plans.addElement(String.valueOf(plans.value.plan11CT));
			cycle_plans.addElement(String.valueOf(plans.value.plan12CT));
			cycle_plans.addElement(String.valueOf(plans.value.plan13CT));
			cycle_plans.addElement(String.valueOf(plans.value.plan14CT));
			cycle_plans.addElement(String.valueOf(plans.value.plan15CT));
			cycle_plans.addElement(String.valueOf(plans.value.plan16CT));

			try {
				pstmt2 = conn.prepareStatement(insert_ss_cycle_plan);
				short j = 0;
				int size = cycle_plans.size();
				for (int i = 0; i < size; i++) {
					++j;
					short ctime = (short) Integer.parseInt(cycle_plans.elementAt(i));
					pstmt2.setString(1, region);
					pstmt2.setShort(2, ssNo);
					pstmt2.setShort(3, j);
					pstmt2.setShort(4, ctime);
					pstmt2.executeUpdate();
					_log.info("Inserted CyclePlans " + j + " and CycleTimes into DBO.SS_CYCLE_PLAN");
				}
			} catch (Exception ee) {
				_log.error(ee);
			} finally {
				DB_Connection.close(pstmt2);
			}
		}
	}

	/**
	 * Delete sscycleplans for the specified region and subsystem
	 * 
	 * @param region
	 * @param ssno
	 * @return
	 */
	public static boolean deleteSSCyclePlans(String region, short ssno, Connection conn) {

		boolean deleted = false;
		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement(delete_ss_cycle_plans);
			pstmt.setString(1, region);
			pstmt.setShort(2, ssno);
			pstmt.executeUpdate();
			deleted = true;
		} catch (Exception e) {
			deleted = false;
			_log.error("Could not delete SSCyclePlans For Region :" + region + " and SS :" + ssno, e);
		} finally {
			DB_Connection.close(pstmt);
		}
		return deleted;
	}

	/**
	 * Delete cycletimeconfig for the specified region and subsystem
	 * 
	 * @param region
	 * @param ssno
	 * @return
	 */
	public static boolean deleteCycleTimeConfig(String region, short ssno, Connection conn) {

		boolean deleted = false;
		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement(delete_ss_cycle_plan_misc);
			pstmt.setString(1, region);
			pstmt.setShort(2, ssno);
			pstmt.executeUpdate();
			deleted = true;
		} catch (Exception e) {
			deleted = false;
			_log.error("Could not delete SSOffsetPlans For Region :" + region + " and SS :" + ssno, e);
		} finally {
			DB_Connection.close(pstmt);
		}
		return deleted;
	}
}
