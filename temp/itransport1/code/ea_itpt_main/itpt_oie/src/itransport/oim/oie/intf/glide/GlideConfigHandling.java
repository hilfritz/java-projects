package itransport.oim.oie.intf.glide;

import org.apache.log4j.Logger;

import itransport.CyclePlanStruct;
import itransport.LinkPlanStruct;
import itransport.SSOffsetPlanStruct;
import itransport.SiteOffsetPlanStruct;
import itransport.SiteSplitPlanStruct;
import itransport.oim.oie.db.ope.DB_Site_Plan_Status;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class is to read GLIDE configuration from DB for IW
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author not attributable
 * @version 1.0, 10 Jun 2003
 */

public class GlideConfigHandling {
	private static Logger log = Logger.getLogger(GlideConfigHandling.class);

	public static SiteSplitPlanStruct getSiteSplitPlans(short siteID) {
		log.debug("GlideConfigHandling.getSiteSplitPlans() START");
		SiteSplitPlanStruct returnStruct = null;
		try {
			returnStruct = DB_Site_Plan_Status.getSplitPlans(siteID);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("GlideConfigHandling.getSiteSplitPlans() END");
		return returnStruct;
	} // end getSiteSplitPlans()

	public static SiteOffsetPlanStruct[] getSiteOffsetPlans(short siteID) {
		log.debug("GlideConfigHandling.getSiteOffsetPlans() START");
		SiteOffsetPlanStruct[] returnStruct = null;
		try {
			returnStruct = DB_Site_Plan_Status.getOffsetPlans(siteID);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("GlideConfigHandling.getSiteOffsetPlans() END");
		return returnStruct;
	} // end getSiteOffsetPlans()

	public static SSOffsetPlanStruct[] getSSOffsetPlans(String region, short ssNo) {
		log.debug("GlideConfigHandling.getSSOffsetPlans() START");
		SSOffsetPlanStruct[] returnStruct = null;
		try {
			returnStruct = DB_Site_Plan_Status.getSSOffsetPlans(region, ssNo);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("GlideConfigHandling.getSSOffsetPlans() END");
		return returnStruct;
	} // end getSSOffsetPlans()

	public static LinkPlanStruct[] getLinkPlans(String region, short ssNo) {
		log.debug("GlideConfigHandling.getLinkPlans() START");
		LinkPlanStruct[] returnStruct = null;
		try {
			returnStruct = DB_Site_Plan_Status.getLinkPlans(region, ssNo);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("GlideConfigHandling.getLinkPlans() END");
		return returnStruct;
	} // end getLinkPlans

	public static CyclePlanStruct[] getCyclePlans(String region, short ssNo) {
		log.debug("GlideConfigHandling.getCyclePlans() START");
		CyclePlanStruct[] returnStruct = null;
		try {
			returnStruct = DB_Site_Plan_Status.getCyclePlans(region, ssNo);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("GlideConfigHandling.getCyclePlans() END");
		return returnStruct;
	} // end getLinkPlans

	public GlideConfigHandling() {
	}

}
