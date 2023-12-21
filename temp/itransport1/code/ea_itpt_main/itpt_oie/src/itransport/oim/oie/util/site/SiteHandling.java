package itransport.oim.oie.util.site;

import org.apache.log4j.Logger;

import itransport.SitePlan_Status;
import itransport.oim.oie.db.ope.DB_Site_Plan_Status;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title: SiteHandling
 * </p>
 * <p>
 * Description: handles all Site related requests
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew Keong
 * @version 1.0, 10 Jun 2003
 */

public class SiteHandling {
	private static Logger log = Logger.getLogger(SiteHandling.class);

	public static boolean isStretchPhase(int siteId, String phaseId) {
		try {
			SitePhaseTime_Item[] result = getSitePhaseTime(siteId);
			for (SitePhaseTime_Item item : result) {
				if (item.phaseID.equals(phaseId)) {
					return item.phaseTime == 0;
				}
			}
		} catch (Exception ex) {
			log.error("Error in isStretchPhase for siteId=" + siteId + ", phaseId=" + phaseId, ex);
		}

		return false;
	}

	public static SitePhaseTime_Item[] getSitePhaseTime(int siteID) {
		log.debug("SiteHandling.getSitePhaseTime() START");
		SitePhaseTime_Item[] returnStruct = null;
		try {
			returnStruct = DB_Site_Plan_Status.getSitePhaseTime(siteID);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("SiteHandling.getSitePhaseTime() END");
		return returnStruct;
	} // end getSitePhaseTime()

	public static SitePlan_Status getSitePlanStatus(int site_id) {
		log.debug("SiteHandling.getSitePlanStatus() START");
		SitePlan_Status returnStruct = null;
		try {
			returnStruct = DB_Site_Plan_Status.readSitePlanStatus(site_id);
		} catch (Exception ex) {
			ErrorHandling.DBError(ex);
		}
		log.debug("SiteHandling.getSitePlanStatus() END");
		return returnStruct;
	} // end getSitePlanStatus()

	public static String getSiteInventory(int siteID) {
		log.debug("SiteHandling.getSiteInventory() START");
		String returnVal = null;
		// now fallback and platform is in the same way, Feb. 23, 2004. CG
		// if (GlobalVars.isPlatformMode()) {// PLATFORM MODE
		try {
			returnVal = DB_Site_Plan_Status.getSiteInventory(siteID);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		// }
		// else if (GlobalVars.isFallbackMode()) {// FALLBACK MODE
		// org.omg.CORBA.StringHolder holder = new org.omg.CORBA.StringHolder();
		// int ret = CorbaClientGLIDE.OG_Get_SiteInventory( (short) siteID,
		// holder);
		// if (ret >= 0) {
		// returnVal = holder.value;
		// }
		// else
		// returnVal = null;
		// }
		log.debug("SiteHandling.getSiteInventory() END");
		return returnVal;
	} // end getSiteInventory()

	public SiteHandling() {
	}

}
