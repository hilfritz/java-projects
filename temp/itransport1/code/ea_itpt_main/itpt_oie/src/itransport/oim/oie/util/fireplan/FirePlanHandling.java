package itransport.oim.oie.util.fireplan;

import org.apache.log4j.Logger;

import itransport.FireAreaPlanMapping;
import itransport.PrdPlanStruct;
import itransport.T_SCN;
import itransport.T_SCN_SeqHolder;
import itransport.oim.oie.corba.client.CorbaClientEMAS2;
import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.db.ope.DB_FireArea_Config;
import itransport.oim.oie.db.ope.DB_FireArea_Config_Item;
import itransport.oim.oie.db.ope.DB_Predefined_Plan;
import itransport.oim.oie.pp.PPHandling;
import itransport.oim.oie.pp.PP_Item;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: FireHandling
 * </p>
 * <p>
 * Description: Handles Fire related requests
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

public class FirePlanHandling {
	private static Logger log = Logger.getLogger(FirePlanHandling.class);

	public static FireAreaPlanMapping[] getFireAreaPlanMapping() {
		log.debug("FireHandling.getFireAreaPlanMapping() START");
		FireAreaPlanMapping[] returnStruct = null;
		try {
			returnStruct = DB_FireArea_Config.getFireAreaPlanMapping();
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("FireHandling.getFireAreaPlanMapping() END");
		return returnStruct;
	} // end getFireAreaPlanMapping()

	public static String[] getFireAreaList() {
		log.debug("FireHandling.getFireAreaList() START");
		String[] returnStruct = null;
		try {
			returnStruct = DB_FireArea_Config.getFireAreaList();
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("FireHandling.getFireAreaList() END");
		return returnStruct;
	} // end getFireAreaList()

	/**
	 * modified by Chen Gang, Jan. 20, 2005. Bug fixed for fallback mode
	 * 
	 * @param fire_area_id    short
	 * @param activation_flag short
	 * @throws Exception
	 * @return PrdPlanStruct[]
	 */
	public static PrdPlanStruct[] getFirePlan(short fire_area_id, short activation_flag) throws Exception {
		if (GlobalVars.isPlatformMode()) {
			return getFirePlan_Platform(fire_area_id, activation_flag);
		} else { // isFallbackMode
			return getFirePlan_Fallback(fire_area_id, activation_flag);
		}
	}

	/**
	 * Yang xiaobo,
	 * 
	 * @param fire_area_id    short
	 * @param activation_flag short
	 * @throws Exception
	 * @return PrdPlanStruct[]
	 */
	public static PrdPlanStruct[] getFirePlan_ST(short fire_area_id, short activation_flag) throws Exception {
		if (GlobalVars.isPlatformMode()) {
			return getFirePlan_Platform_ST(fire_area_id, activation_flag);
		} else { // isFallbackMode
			return getFirePlan_Fallback_ST(fire_area_id, activation_flag);
		}
	}

	private static PrdPlanStruct[] getFirePlan_Platform(short fire_area_id, short activation_flag) {
		PrdPlanStruct[] structList = null;
		DB_FireArea_Config_Item item = null;
		log.debug("FireHandling.getFirePlan_Platform() START");

		try {
			// first get fire area config
			item = DB_FireArea_Config.getOne(fire_area_id);
			if (item == null) {
				Exception e = new Exception("No Fire Area Config Found for Fire Area=" + fire_area_id);
				ErrorHandling.MiscError(e);
				return new PrdPlanStruct[0];
			}

			// then to find corresponding PP for this area
			if (activation_flag == 1) { // activate plan
				PrdPlanStruct[] ret = new PrdPlanStruct[2];
				ret[0] = DB_Predefined_Plan.getPrdPlanByPP(item._fire_plant_plan);
				ret[1] = DB_Predefined_Plan.getPrdPlanByPP(item._traffic_fire_plan);
				structList = ret;
			} else if (activation_flag == 0) { // deactivate plan
				PrdPlanStruct[] ret = new PrdPlanStruct[4];
				ret[0] = DB_Predefined_Plan.getPrdPlanByPP(item._deact_vd_plan);
				ret[1] = DB_Predefined_Plan.getPrdPlanByPP(item._deact_pd_plan);
				ret[2] = DB_Predefined_Plan.getPrdPlanByPP(item._deact_emd_plan);
				ret[3] = DB_Predefined_Plan.getPrdPlanByPP(item._deact_vent_plan);
				structList = ret;
			} else {
				Exception e = new Exception("Invalid activation flag:" + activation_flag);
				ErrorHandling.MiscError(e);
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("FireHandling.getFirePlan_Platform() END");

		return structList;
	} // end getFirePlan()

	private static PrdPlanStruct[] getFirePlan_Platform_ST(short fire_area_id, short activation_flag) {
		PrdPlanStruct[] structList = null;
		DB_FireArea_Config_Item item = null;
		log.debug("FireHandling.getFirePlan_Platform_ST() START");

		try {
			// first get fire area config
			item = DB_FireArea_Config.getOne(fire_area_id);
			if (item == null) {
				Exception e = new Exception("No Fire Area Config Found for Fire Area=" + fire_area_id);
				ErrorHandling.MiscError(e);
				return new PrdPlanStruct[0];
			}

			// then to find corresponding PP for this area
			if (activation_flag == 1) { // activate plan
				PrdPlanStruct[] ret = new PrdPlanStruct[1];
				ret[0] = DB_Predefined_Plan.getPrdPlanByPP(item._fire_plant_plan);
				// ret[1] =
				// DB_Predefined_Plan.getPrdPlanByPP(item._traffic_fire_plan);
				structList = ret;
			} else if (activation_flag == 0) { // deactivate plan
				PrdPlanStruct[] ret = new PrdPlanStruct[1];
				ret[0] = DB_Predefined_Plan.getPrdPlanByPP(item._deact_vd_plan);
				// ret[1] =
				// DB_Predefined_Plan.getPrdPlanByPP(item._deact_pd_plan);
				// ret[2] =
				// DB_Predefined_Plan.getPrdPlanByPP(item._deact_emd_plan);
				// ret[3] =
				// DB_Predefined_Plan.getPrdPlanByPP(item._deact_vent_plan);
				structList = ret;
			} else {
				Exception e = new Exception("Invalid activation flag:" + activation_flag);
				ErrorHandling.MiscError(e);
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("FireHandling.getFirePlan_Platform_ST() END");

		return structList;
	} // end getFirePlan_Platform_ST()

	private static PrdPlanStruct[] getFirePlan_Fallback(short fire_area_id, short activation_flag) throws Exception {
		log.debug("FireHandling.getFirePlan_Fallback() START");

		// first get fire area config
		DB_FireArea_Config_Item item = DB_FireArea_Config.getOne(fire_area_id);
		if (item == null) {
			Exception e = new Exception("No Fire Area Config Found for Fire Area=" + fire_area_id);
			throw e;
		}

		// then to find corresponding PP for this area
		T_SCN_SeqHolder seq = new T_SCN_SeqHolder();

		int retValue = CorbaClientEMAS2.OE_GetSenario(PP_Item.FIRE_MODE_YES, activation_flag, seq);

		if (retValue == GlobalVars.RETURN_SUCCESS) {

			for (int i = 0; i < seq.value.length; i++) { // todo: remove after
															// debug
				log.debug(seq.value[i].toString());
			}

			if (activation_flag == 1) { // activate plan
				PrdPlanStruct[] ret = new PrdPlanStruct[2];
				ret[0] = findPrdPlanByPP(item._fire_plant_plan, seq.value);
				ret[1] = findPrdPlanByPP(item._traffic_fire_plan, seq.value);

				// April 20, 2005, add into PP buffer, so next time we can find
				// this PP when IW activates one of these PPs
				PPHandling.addToPPBuffer_FB(ret[0]);
				PPHandling.addToPPBuffer_FB(ret[1]);
				// end April 20, 2005, Chen Gang
				return ret;
			} else if (activation_flag == 0) { // deactivate plan
				PrdPlanStruct[] ret = new PrdPlanStruct[4];
				ret[0] = findPrdPlanByPP(item._deact_vd_plan, seq.value);
				ret[1] = findPrdPlanByPP(item._deact_pd_plan, seq.value);
				ret[2] = findPrdPlanByPP(item._deact_emd_plan, seq.value);
				ret[3] = findPrdPlanByPP(item._deact_vent_plan, seq.value);

				// end April 20, 2005, add into PP buffer, so next time we can
				// find this PP when IW activates one of these PPs
				PPHandling.addToPPBuffer_FB(ret[0]);
				PPHandling.addToPPBuffer_FB(ret[1]);
				PPHandling.addToPPBuffer_FB(ret[2]);
				PPHandling.addToPPBuffer_FB(ret[3]);
				// end April 20, 2005, Chen Gang
				return ret;
			} else {
				Exception e = new Exception("Invalid activation flag:" + activation_flag);
				throw e;
			}
		} else {

			Exception e = new Exception("FireHandling.getFirePlan_Fallback() Call OE_GetSenario Failed");
			throw e;
		}

	} // end getFirePlan()

	private static PrdPlanStruct[] getFirePlan_Fallback_ST(short fire_area_id, short activation_flag) throws Exception {
		log.debug("FireHandling.getFirePlan_Fallback_ST() START");

		// first get fire area config
		DB_FireArea_Config_Item item = DB_FireArea_Config.getOne(fire_area_id);
		if (item == null) {
			Exception e = new Exception("No Fire Area Config Found for Fire Area=" + fire_area_id);
			throw e;
		}

		// then to find corresponding PP for this area
		T_SCN_SeqHolder seq = new T_SCN_SeqHolder();

		int retValue = CorbaClientST.OS_PP_GetList(seq);

		if (retValue == GlobalVars.RETURN_SUCCESS) {

			for (int i = 0; i < seq.value.length; i++) { // todo: remove after
															// debug
				log.debug(seq.value[i].toString());
			}

			if (activation_flag == 1) { // activate plan
				PrdPlanStruct[] ret = new PrdPlanStruct[1];
				ret[0] = findPrdPlanByPP_ST(item._fire_plant_plan, seq.value);
				// ret[1] = findPrdPlanByPP_ST(item._traffic_fire_plan,
				// seq.value);

				// April 20, 2005, add into PP buffer, so next time we can find
				// this PP when IW activates one of these PPs
				PPHandling.addToPPBuffer_FB(ret[0]);
				// PPHandling.addToPPBuffer_FB(ret[1]);
				// end April 20, 2005, Chen Gang
				return ret;
			} else if (activation_flag == 0) { // deactivate plan
				PrdPlanStruct[] ret = new PrdPlanStruct[1];
				ret[0] = findPrdPlanByPP_ST(item._deact_vd_plan, seq.value);
				// ret[1] = findPrdPlanByPP_ST(item._deact_pd_plan, seq.value);
				// ret[2] = findPrdPlanByPP_ST(item._deact_emd_plan, seq.value);
				// ret[3] = findPrdPlanByPP_ST(item._deact_vent_plan,
				// seq.value);

				// end April 20, 2005, add into PP buffer, so next time we can
				// find this PP when IW activates one of these PPs
				PPHandling.addToPPBuffer_FB(ret[0]);
				// PPHandling.addToPPBuffer_FB(ret[1]);
				// PPHandling.addToPPBuffer_FB(ret[2]);
				// PPHandling.addToPPBuffer_FB(ret[3]);
				// end April 20, 2005, Chen Gang
				return ret;
			} else {
				Exception e = new Exception("Invalid activation flag:" + activation_flag);
				throw e;
			}
		} else {

			Exception e = new Exception("FireHandling.getFirePlan_Fallback_ST() Call OS_PP_GetList Failed");
			throw e;
		}

	} // end

	private static PrdPlanStruct findPrdPlanByPP(String planDesc, T_SCN[] scn) throws Exception {
		if (planDesc != null) {
			for (int i = 0; i < scn.length; i++) {
				if (planDesc.trim().equalsIgnoreCase(scn[i].Description.trim())) {
					return PPHandling.createPrdPlan(scn[i]);
				}
			}
		}
		throw new Exception("No Scenario Found For PP Desc=" + planDesc);
	}

	private static PrdPlanStruct findPrdPlanByPP_ST(String planDesc, T_SCN[] scn) throws Exception {
		if (planDesc != null) {
			for (int i = 0; i < scn.length; i++) {
				if (planDesc.trim().equalsIgnoreCase(scn[i].Description.trim())) {
					return PPHandling.createPrdPlanST(scn[i]);
				}
			}
		}
		throw new Exception("No Scenario Found For PP Desc=" + planDesc);
	}

}
