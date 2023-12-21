package itransport.oim.oie.ir;

import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;
import org.omg.CORBA.Any;

import itransport.IR_Label;
import itransport.IR_Label_Struct;
import itransport.IrAccidentTypeStruct;
import itransport.IrAccidentTypeStructSeqHelper;
import itransport.IrBrkdnTypeStruct;
import itransport.IrBrkdnTypeStructSeqHelper;
import itransport.IrDangerTypeStruct;
import itransport.IrDangerTypeStructSeqHelper;
import itransport.IrDirStruct;
import itransport.IrDirStructSeqHelper;
import itransport.IrEntranceStruct;
import itransport.IrEntranceStructSeqHelper;
import itransport.IrExitStruct;
import itransport.IrExitStructSeqHelper;
import itransport.IrLabelGeneralStruct;
import itransport.IrLaneBlkStruct;
import itransport.IrLaneBlkStructSeqHelper;
import itransport.IrLocCodeStruct;
import itransport.IrLocCodeStructSeqHelper;
import itransport.IrLocTypeStruct;
import itransport.IrLocTypeStructSeqHelper;
import itransport.IrMiscSituationStruct;
import itransport.IrMiscSituationStructSeqHelper;
import itransport.IrObstacleTypeStruct;
import itransport.IrObstacleTypeStructSeqHelper;
import itransport.IrOpinionStruct;
import itransport.IrOpinionStructSeqHelper;
import itransport.IrPartnerTypeStruct;
import itransport.IrPartnerTypeStructSeqHelper;
import itransport.IrPlantFailureStruct;
import itransport.IrPlantFailureStructSeqHelper;
import itransport.IrRdwkTypeStruct;
import itransport.IrRdwkTypeStructSeqHelper;
import itransport.IrRoadStateStruct;
import itransport.IrRoadStateStructSeqHelper;
import itransport.IrSourceStruct;
import itransport.IrSourceStructSeqHelper;
import itransport.IrTemApStatusStruct;
import itransport.IrTemApStatusStructSeqHelper;
import itransport.IrTowingTypeStruct;
import itransport.IrTowingTypeStructSeqHelper;
import itransport.IrTpClearanceStruct;
import itransport.IrTpClearanceStructSeqHelper;
import itransport.IrTrafficStateStruct;
import itransport.IrTrafficStateStructSeqHelper;
import itransport.IrTypeStruct;
import itransport.IrTypeStructSeqHelper;
import itransport.IrVehCateStruct;
import itransport.IrVehCateStructSeqHelper;
import itransport.IrVeriStateStruct;
import itransport.IrVeriStateStructSeqHelper;
import itransport.IrVisibilityStruct;
import itransport.IrVisibilityStructSeqHelper;
import itransport.IrWeatherDetailStruct;
import itransport.IrWeatherDetailStructSeqHelper;
import itransport.IrWeatherEventStruct;
import itransport.IrWeatherEventStructSeqHelper;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.corba.client.CorbaClientEMAS2;
import itransport.oim.oie.corba.client.CorbaClientKPE;
import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.ope.DB_IR_Label;
import itransport.oim.oie.iw.UserLogHandling;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.logging.LogString;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransportEA.LabelData;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Code of this class is striped from IRHandling, which is too big
 * now so I spin IR label configureation code into this new class
 * </p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class IRLabelHandling {
	private static Logger log = Logger.getLogger(IRLabelHandling.class);

	public static org.omg.CORBA.Any getConfigIRLabelData(IR_Label lbl_type) {
		log.debug("IRHandling.getConfigIRLabelData() START, lable type=" + lbl_type.toString());
		Any returnStruct = GlobalVars.createCorbaAny();
		int n = lbl_type.value();
		try {
			switch (n) {
			case IR_Label._ir_type: {
				IrTypeStruct[] struct = DB_IR_Label.getConfigIRType();
				IrTypeStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_dir: {
				IrDirStruct[] struct = DB_IR_Label.getConfigIRDir();
				IrDirStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_loc_type: {
				IrLocTypeStruct[] struct = DB_IR_Label.getConfigIRLocType();
				IrLocTypeStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_loc_code: {
				IrLocCodeStruct[] struct = DB_IR_Label.getConfigIRLocCode();
				IrLocCodeStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_veri_state: {
				IrVeriStateStruct[] struct = DB_IR_Label.getConfigIRVeriState();
				IrVeriStateStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_lane_blk: {
				IrLaneBlkStruct[] struct = DB_IR_Label.getConfigIRLaneBlk();
				IrLaneBlkStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_source: {
				IrSourceStruct[] struct = DB_IR_Label.getConfigIRSource();
				IrSourceStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_acc_type: {
				IrAccidentTypeStruct[] struct = DB_IR_Label.getConfigIRAccidentType();
				IrAccidentTypeStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_road_state: {
				IrRoadStateStruct[] struct = DB_IR_Label.getConfigIRRoadState();
				IrRoadStateStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_towing_type: {
				IrTowingTypeStruct[] struct = DB_IR_Label.getConfigIRTowingType();
				IrTowingTypeStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_danger_type: {
				IrDangerTypeStruct[] struct = DB_IR_Label.getConfigIRDangerType();
				IrDangerTypeStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_partner_type: {
				IrPartnerTypeStruct[] struct = DB_IR_Label.getConfigIRPartnerType();
				IrPartnerTypeStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_rdwk_type: {
				IrRdwkTypeStruct[] struct = DB_IR_Label.getConfigIRRdwkType();
				IrRdwkTypeStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_tp_clearance: {
				IrTpClearanceStruct[] struct = DB_IR_Label.getConfigIRTPClearance();
				IrTpClearanceStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_obstacle_type: {
				IrObstacleTypeStruct[] struct = DB_IR_Label.getConfigIRObstacleType();
				IrObstacleTypeStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_traffic_state: {
				IrTrafficStateStruct[] struct = DB_IR_Label.getConfigIRTrafficState();
				IrTrafficStateStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_brkdn_type: {
				IrBrkdnTypeStruct[] struct = DB_IR_Label.getConfigIRBrkdnType();
				IrBrkdnTypeStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_visibility: {
				IrVisibilityStruct[] struct = DB_IR_Label.getConfigIRVisibility();
				IrVisibilityStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_opinion: {
				IrOpinionStruct[] struct = DB_IR_Label.getConfigIROpinion();
				IrOpinionStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_weather_event: {
				IrWeatherEventStruct[] struct = DB_IR_Label.getConfigIRWeatherEvent();
				IrWeatherEventStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_weather_detail: {
				IrWeatherDetailStruct[] struct = DB_IR_Label.getConfigIRWeatherDetail();
				// for (int i = 0; i < struct.length; i++) {
				// struct[i].WEATHER_DETAIL_ID -= struct[i].WEATHER_EVENT_ID *
				// 20;
				// }
				IrWeatherDetailStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_tem_ap_status: {
				IrTemApStatusStruct[] struct = DB_IR_Label.getConfigIRTEMAPStatus();
				if (struct == null) {
					struct = new IrTemApStatusStruct[0];
				}
				// IrIfmApStatusStruct[] struct = new IrIfmApStatusStruct[0];
				IrTemApStatusStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_veh_cate: {
				IrVehCateStruct[] struct = DB_IR_Label.getConfigIRVehCate();
				// structList[i].TOW_FLAG;
				// 1--towing, 2--towed, 3--both
				// 1 and 3-->send to emas wtih els_lbl_type=11
				// 2 and 3-->send to emas with els_lbl_type=10

				IrVehCateStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_ent: {
				IrEntranceStruct[] struct = DB_IR_Label.getConfigIREntrance();
				IrEntranceStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			case IR_Label._ir_exit: {
				IrExitStruct[] struct = DB_IR_Label.getConfigIRExit();
				IrExitStructSeqHelper.insert(returnStruct, struct);
				break;
			}

			// added for KPE, Sep. 05, 2005, Chen Gang
			case IR_Label._ir_plant_failure: {
				IrPlantFailureStruct[] struct = DB_IR_Label.getConfigIRPlantFailure();
				IrPlantFailureStructSeqHelper.insert(returnStruct, struct);
				break;
			}
			// added for KPE, Sep. 05, 2005, end

			case IR_Label._ir_misc_situation: {
				IrMiscSituationStruct[] struct = DB_IR_Label.getConfigIRMiscSituation();
				IrMiscSituationStructSeqHelper.insert(returnStruct, struct);
				break;
			}

			default: {
				// not found - do nothing.
				Exception e = new Exception(
						"Undefined label type for getConfigIRLabelData(), Label Type=" + lbl_type.toString());
				ErrorHandling.MiscError(e);
			}
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("IRHandling.getConfigIRLabelData() END");
		return returnStruct;
	} // end getConfigIRLabelData()

	public static int setConfigIRLabelData(String userID, IR_Label lbl_type, Any anyStructList) {
		if (!CorbaClientEMAS2.isConnectionOK()) {
			log.error("Problem connecting to EMAS database. Aborting operation.");
			return GlobalVars.RETURN_FAILED; // to indicate error in number
												// of items updated.
		}

		if (!SystemStatusHandling.isKPEStatusGood()) {
			log.error("KPE Or KPE Interface Not Ready, Aborting operation.");
			return GlobalVars.RETURN_FAILED; // to indicate error in
												// number of items
												// updated.
		}

		if (!SystemStatusHandling.isSTStatusGood()) {
			log.error("ST Or ST Interface Not Ready, Aborting operation.");
			return GlobalVars.RETURN_FAILED; // to indicate error in
												// number of items
												// updated.
		}

		if (!SystemStatusHandling.isEAStatusGood()) {
			log.error("EA Or EA Interface Not Ready, Aborting operation.");
			return GlobalVars.RETURN_FAILED; // to indicate error in
												// number of items
												// updated.
		}

		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userID);
		if (user_profile == null) {
			log.error("Profile Not Found for User ID=" + userID);
			return GlobalVars.RETURN_FAILED;
		}

		log.debug("IRHandling.setConfigIRLabelData() START");
		int n = lbl_type.value();
		try {
			switch (n) {
			case IR_Label._ir_type: {
				log.debug("setConfigIRLabelData(): Label type ir_type is not configurable.");
				break;
			}
			case IR_Label._ir_dir: {
				log.debug("setConfigIRLabelData(): Label type ir_dir is not configurable.");
				break;
			}
			case IR_Label._ir_loc_type: {
				log.debug("setConfigIRLabelData(): Label type ir_loc_type is not configurable.");
				break;
			}
			case IR_Label._ir_loc_code: {
				log.debug("setConfigIRLabelData(): Label type ir_loc_code is not configurable.");
				break;
			}
			case IR_Label._ir_veri_state: {
				log.debug("setConfigIRLabelData(): Label type ir_veri_state is not configurable.");
				break;
			}
			case IR_Label._ir_lane_blk: {
				log.debug("setConfigIRLabelData(): Label type ir_lane_blk is not configurable.");
				break;
			}
			case IR_Label._ir_source: {
				// els_lbl_type=7;
				return IR_Source(user_profile, lbl_type, anyStructList);
			}
			case IR_Label._ir_acc_type: {
				// els_lbl_type=8;
				return IR_AccType(user_profile, lbl_type, anyStructList);
			}
			case IR_Label._ir_road_state: {
				// els_lbl_type=9;
				return IR_RoadState(user_profile, lbl_type, anyStructList);
			}
			case IR_Label._ir_towing_type: {
				// els_lbl_type=13;
				return IR_TowingType(user_profile, lbl_type, anyStructList);
			}
			case IR_Label._ir_danger_type: {
				// els_lbl_type=16;
				return IR_DangerType(user_profile, lbl_type, anyStructList);
			}
			case IR_Label._ir_partner_type: {
				// els_lbl_type=6;
				return IR_PartnerType(user_profile, lbl_type, anyStructList);
			}
			case IR_Label._ir_rdwk_type: {
				// els_lbl_type=14;
				return IR_RoadworkType(user_profile, lbl_type, anyStructList);
			}
			case IR_Label._ir_tp_clearance: {
				log.debug("setConfigIRLabelData(): Label type _ir_tp_clearance is not configurable.");
				// //Extract data
				// IrTpClearanceStruct[] structList =
				// IrTpClearanceStructSeqHelper.
				// extract(
				// anyStructList);
				// //Write to Database
				// count = DB_IR.setConfigIRTPClearance(structList);
				// //Prepare data for logging
				// labelName = "ir_tp_clearance";
				// for (int i = 0; i < structList.length; i++) {
				// logString += LogString.toString(structList[i]);
				// }
				// //prepare struct for CCMs
				// IrTpClearanceStructSeqHelper.insert(struct.LABELS,
				// structList);
				// //prepare seq for EMAS
				// seq = new IR_Label_Struct[structList.length];
				// for (int i = 0; i < structList.length; i++) {
				// seq[i] = new IR_Label_Struct(structList[i].TP_CLEARANCE_ID,
				// structList[i].DISP_SEQ,
				// structList[i].TP_CLEARANCE_DESC);
				// }
				break;
			}
			case IR_Label._ir_obstacle_type: {
				// els_lbl_type=17;
				return IR_ObstableType(user_profile, lbl_type, anyStructList);
			}
			case IR_Label._ir_traffic_state: {
				// els_lbl_type=18;
				return IR_TrafficState(user_profile, lbl_type, anyStructList);
			}
			case IR_Label._ir_brkdn_type: {
				// els_lbl_type=15;
				return IR_BreakdownType(user_profile, lbl_type, anyStructList);
			}
			case IR_Label._ir_visibility: {
				// els_lbl_type=22;
				return IR_Visibility(user_profile, lbl_type, anyStructList);
			}
			case IR_Label._ir_opinion: {
				// els_lbl_type=21;
				return IR_Opinion(user_profile, lbl_type, anyStructList);
			}
			case IR_Label._ir_weather_event: {
				// els_lbl_type=19;
				return IR_WeatherEvent(user_profile, lbl_type, anyStructList);
			}
			case IR_Label._ir_weather_detail: {
				// els_lbl_type=20;
				return IR_WeatherDetail(user_profile, lbl_type, anyStructList);
			}
			case IR_Label._ir_tem_ap_status: {
				log.debug("setConfigIRLabelData(): Label type ir_ifm_ap_status is not configurable.");
				break;
			}
			case IR_Label._ir_veh_cate: {
				return IR_VehCate(user_profile, lbl_type, anyStructList);
			}
			case IR_Label._ir_ent: {
				log.debug("setConfigIRLabelData(): Label type ir_ent is not configurable.");
				break;
			}
			case IR_Label._ir_exit: {
				log.debug("setConfigIRLabelData(): Label type ir_exit is not configurable.");
				break;
			}

			// added for KPE, Sep. 05, 2005, Chen Gang
			case IR_Label._ir_plant_failure: {
				return IR_KPE_PlantFailure(user_profile, lbl_type, anyStructList);
			}
			// added for KPE, Sep. 05, 2005, end

			case IR_Label._ir_misc_situation: {
				log.debug("setConfigIRLabelData(): Label type ir_misc_situation is not configurable.");
				break;
			}

			default: {
				// not found - do nothing.
				Exception e = new Exception(
						"Undefined label type for setConfigIRLabelData(), Label Type=" + lbl_type.toString());
				ErrorHandling.MiscError(e);
				return GlobalVars.RETURN_FAILED;
			}
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		return GlobalVars.RETURN_FAILED;
	} // end setConfigIRLabelData()

	private static int IR_AccType(UserProfile user_profile, IR_Label lbl_type, Any anyStructList) throws SQLException {
		// variables for informing other CCMs via CorbaEventChannel
		IrLabelGeneralStruct struct = new IrLabelGeneralStruct();
		struct.LABEL_TYPE = lbl_type;
		struct.LABELS = GlobalVars.createCorbaAny();

		int els_lbl_type = 8;

		// Extract data
		IrAccidentTypeStruct[] structList = IrAccidentTypeStructSeqHelper.extract(anyStructList);
		for (int i = 0; i < structList.length; i++) {
			log.debug(structList[i].toString());

			// Write to Database
		}
		int count = DB_IR_Label.setConfigIRAccidentType(structList);

		if (count > 0) { // if at least an activity was registered
			// Signal other CCMs
			IrAccidentTypeStructSeqHelper.insert(struct.LABELS, structList);
			informIW(struct);

			// Sync with EMAS Database
			IR_Label_Struct[] seq = new IR_Label_Struct[structList.length];
			for (int i = 0; i < structList.length; i++) {
				seq[i] = new IR_Label_Struct(structList[i].ACC_TYPE_ID, structList[i].DISP_SEQ,
						structList[i].ACC_TYPE_DESC);
			}

			if (GlobalVars.RETURN_SUCCESS != CorbaClientEMAS2.OE_UpdateList_IR_Label(els_lbl_type, seq)) {
				logEMAS2Error(user_profile, lbl_type, seq);
				// Prepare data for logging
			}
			updateEA((short) els_lbl_type, structList);// added for KPE
			updateKPE((short) els_lbl_type, structList);// added for KPE
			updateST((short) els_lbl_type, structList); // for ST

			String labelName = "ir_acc_type";
			String logString = "";
			for (int i = 0; i < structList.length; i++) {
				logString += LogString.toString(structList[i]);
			}
			DB_His_Log.logOPECmd(user_profile, "IR_LABEL_U", labelName, logString);
		}
		return count;
	}

	private static int IR_RoadState(UserProfile user_profile, IR_Label lbl_type, Any anyStructList)
			throws SQLException {
		// variables for informing other CCMs via CorbaEventChannel
		IrLabelGeneralStruct struct = new IrLabelGeneralStruct();
		struct.LABEL_TYPE = lbl_type;
		struct.LABELS = GlobalVars.createCorbaAny();

		int els_lbl_type = 9;

		// Extract data
		IrRoadStateStruct[] structList = IrRoadStateStructSeqHelper.extract(anyStructList);
		for (int i = 0; i < structList.length; i++) {
			log.debug(structList[i].toString());

			// Write to Database
		}
		int count = DB_IR_Label.setConfigIRRoadState(structList);

		if (count > 0) { // if at least an activity was registered
			// prepare struct for CCMs
			IrRoadStateStructSeqHelper.insert(struct.LABELS, structList);
			informIW(struct);

			// prepare seq for EMAS
			IR_Label_Struct[] seq = new IR_Label_Struct[structList.length];
			for (int i = 0; i < structList.length; i++) {
				seq[i] = new IR_Label_Struct(structList[i].ROAD_STATE_ID, structList[i].DISP_SEQ,
						structList[i].ROAD_STATE_DESC);
			}

			if (GlobalVars.RETURN_SUCCESS != CorbaClientEMAS2.OE_UpdateList_IR_Label(els_lbl_type, seq)) {
				logEMAS2Error(user_profile, lbl_type, seq);
				// Prepare data for logging
			}
			updateEA((short) els_lbl_type, structList);// added for KPE
			updateKPE((short) els_lbl_type, structList);// added for KPE
			updateST((short) els_lbl_type, structList); // for ST

			String labelName = "ir_road_state";
			String logString = "";
			for (int i = 0; i < structList.length; i++) {
				logString += LogString.toString(structList[i]);
			}
			DB_His_Log.logOPECmd(user_profile, "IR_LABEL_U", labelName, logString);
		}
		return count;
	}

	private static int IR_TowingType(UserProfile user_profile, IR_Label lbl_type, Any anyStructList)
			throws SQLException {
		// variables for informing other CCMs via CorbaEventChannel
		IrLabelGeneralStruct struct = new IrLabelGeneralStruct();
		struct.LABEL_TYPE = lbl_type;
		struct.LABELS = GlobalVars.createCorbaAny();

		int els_lbl_type = 13;

		// Extract data
		IrTowingTypeStruct[] structList = IrTowingTypeStructSeqHelper.extract(anyStructList);
		for (int i = 0; i < structList.length; i++) {
			log.debug(structList[i].toString());

			// Write to Database
		}
		int count = DB_IR_Label.setConfigIRTowingType(structList);

		if (count > 0) { // if at least an activity was registered
			// prepare struct for CCMs
			IrTowingTypeStructSeqHelper.insert(struct.LABELS, structList);
			informIW(struct);

			// prepare seq for EMAS
			IR_Label_Struct[] seq = new IR_Label_Struct[structList.length];
			for (int i = 0; i < structList.length; i++) {
				seq[i] = new IR_Label_Struct(structList[i].TOWING_TYPE_ID, structList[i].DISP_SEQ,
						structList[i].TOWING_TYPE_DESC);
			}

			if (GlobalVars.RETURN_SUCCESS != CorbaClientEMAS2.OE_UpdateList_IR_Label(els_lbl_type, seq)) {
				logEMAS2Error(user_profile, lbl_type, seq);
				// Prepare data for logging
			}

			updateEA((short) els_lbl_type, structList);
			updateKPE((short) els_lbl_type, structList);// added for KPE
			updateST((short) els_lbl_type, structList); // for ST

			String labelName = "ir_towing_type";
			String logString = "";
			for (int i = 0; i < structList.length; i++) {
				logString += LogString.toString(structList[i]);
			}
			DB_His_Log.logOPECmd(user_profile, "IR_LABEL_U", labelName, logString);
		}
		return count;
	}

	private static int IR_DangerType(UserProfile user_profile, IR_Label lbl_type, Any anyStructList)
			throws SQLException {
		// variables for informing other CCMs via CorbaEventChannel
		IrLabelGeneralStruct struct = new IrLabelGeneralStruct();
		struct.LABEL_TYPE = lbl_type;
		struct.LABELS = GlobalVars.createCorbaAny();

		int els_lbl_type = 16;

		// Extract data
		IrDangerTypeStruct[] structList = IrDangerTypeStructSeqHelper.extract(anyStructList);
		for (int i = 0; i < structList.length; i++) {
			log.debug(structList[i].toString());

			// Write to Database
		}
		int count = DB_IR_Label.setConfigIRDangerType(structList);

		if (count > 0) { // if at least an activity was registered
			// prepare struct for CCMs
			IrDangerTypeStructSeqHelper.insert(struct.LABELS, structList);
			informIW(struct);

			// prepare seq for EMAS
			IR_Label_Struct[] seq = new IR_Label_Struct[structList.length];
			for (int i = 0; i < structList.length; i++) {
				seq[i] = new IR_Label_Struct(structList[i].DANGER_TYPE_ID, structList[i].DISP_SEQ,
						structList[i].DANGER_TYPE_DESC);
			}

			if (GlobalVars.RETURN_SUCCESS != CorbaClientEMAS2.OE_UpdateList_IR_Label(els_lbl_type, seq)) {
				logEMAS2Error(user_profile, lbl_type, seq);
				// Prepare data for logging
			}

			updateEA((short) els_lbl_type, structList);
			updateKPE((short) els_lbl_type, structList);// added for KPE
			updateST((short) els_lbl_type, structList); // for ST

			String labelName = "ir_danger_type";
			String logString = "";
			for (int i = 0; i < structList.length; i++) {
				logString += LogString.toString(structList[i]);
			}
			DB_His_Log.logOPECmd(user_profile, "IR_LABEL_U", labelName, logString);
		}
		return count;
	}

	private static int IR_PartnerType(UserProfile user_profile, IR_Label lbl_type, Any anyStructList)
			throws SQLException {
		// variables for informing other CCMs via CorbaEventChannel
		IrLabelGeneralStruct struct = new IrLabelGeneralStruct();
		struct.LABEL_TYPE = lbl_type;
		struct.LABELS = GlobalVars.createCorbaAny();

		int els_lbl_type = 6;

		// Extract data
		IrPartnerTypeStruct[] structList = IrPartnerTypeStructSeqHelper.extract(anyStructList);
		for (int i = 0; i < structList.length; i++) {
			log.debug(structList[i].toString());

			// Write to Database
		}
		int count = DB_IR_Label.setConfigIRPartnerType(structList);

		if (count > 0) { // if at least an activity was registered
			// prepare struct for CCMs
			IrPartnerTypeStructSeqHelper.insert(struct.LABELS, structList);
			informIW(struct);

			// prepare seq for EMAS
			IR_Label_Struct[] seq = new IR_Label_Struct[structList.length];
			for (int i = 0; i < structList.length; i++) {
				seq[i] = new IR_Label_Struct(structList[i].PARTNER_TYPE_ID, structList[i].DISP_SEQ,
						structList[i].PARTNER_TYPE_DESC);
			}

			if (GlobalVars.RETURN_SUCCESS != CorbaClientEMAS2.OE_UpdateList_IR_Label(els_lbl_type, seq)) {
				logEMAS2Error(user_profile, lbl_type, seq);
			}

			updateEA((short) els_lbl_type, structList);
			updateKPE((short) els_lbl_type, structList);// added for KPE
			updateST((short) els_lbl_type, structList); // for ST

			// Prepare data for logging
			String labelName = "ir_partner_type";
			String logString = "";
			for (int i = 0; i < structList.length; i++) {
				logString += LogString.toString(structList[i]);
			}
			DB_His_Log.logOPECmd(user_profile, "IR_LABEL_U", labelName, logString);
		}
		return count;
	}

	private static int IR_RoadworkType(UserProfile user_profile, IR_Label lbl_type, Any anyStructList)
			throws SQLException {
		// variables for informing other CCMs via CorbaEventChannel
		IrLabelGeneralStruct struct = new IrLabelGeneralStruct();
		struct.LABEL_TYPE = lbl_type;
		struct.LABELS = GlobalVars.createCorbaAny();

		int els_lbl_type = 14;

		// Extract data
		IrRdwkTypeStruct[] structList = IrRdwkTypeStructSeqHelper.extract(anyStructList);
		for (int i = 0; i < structList.length; i++) {
			log.debug(structList[i].toString());

			// Write to Database
		}
		int count = DB_IR_Label.setConfigIRRdwkType(structList);

		if (count > 0) { // if at least an activity was registered
			// prepare struct for CCMs
			IrRdwkTypeStructSeqHelper.insert(struct.LABELS, structList);
			informIW(struct);

			// prepare seq for EMAS
			IR_Label_Struct[] seq = new IR_Label_Struct[structList.length];
			for (int i = 0; i < structList.length; i++) {
				seq[i] = new IR_Label_Struct(structList[i].RDWK_TYPE_ID, structList[i].DISP_SEQ,
						structList[i].RDWK_TYPE_DESC);
			}

			if (GlobalVars.RETURN_SUCCESS != CorbaClientEMAS2.OE_UpdateList_IR_Label(els_lbl_type, seq)) {
				logEMAS2Error(user_profile, lbl_type, seq);
				// Prepare data for logging
			}

			updateEA((short) els_lbl_type, structList);
			updateKPE((short) els_lbl_type, structList);// added for KPE
			updateST((short) els_lbl_type, structList); // for ST

			String labelName = "ir_rdwk_type";
			String logString = "";
			for (int i = 0; i < structList.length; i++) {
				logString += LogString.toString(structList[i]);
			}
			DB_His_Log.logOPECmd(user_profile, "IR_LABEL_U", labelName, logString);
		}
		return count;
	}

	private static int IR_ObstableType(UserProfile user_profile, IR_Label lbl_type, Any anyStructList)
			throws SQLException {
		// variables for informing other CCMs via CorbaEventChannel
		IrLabelGeneralStruct struct = new IrLabelGeneralStruct();
		struct.LABEL_TYPE = lbl_type;
		struct.LABELS = GlobalVars.createCorbaAny();

		int els_lbl_type = 17;

		// Extract data
		IrObstacleTypeStruct[] structList = IrObstacleTypeStructSeqHelper.extract(anyStructList);
		for (int i = 0; i < structList.length; i++) {
			log.debug(structList[i].toString());

			// Write to Database
		}
		int count = DB_IR_Label.setConfigIRObstacleType(structList);

		if (count > 0) { // if at least an activity was registered
			IrObstacleTypeStructSeqHelper.insert(struct.LABELS, structList);
			informIW(struct);

			// prepare seq for EMAS
			IR_Label_Struct[] seq = new IR_Label_Struct[structList.length];
			for (int i = 0; i < structList.length; i++) {
				seq[i] = new IR_Label_Struct(structList[i].OBSTACLE_TYPE_ID, structList[i].DISP_SEQ,
						structList[i].OBSTACLE_TYPE_DESC);
			}
			if (GlobalVars.RETURN_SUCCESS != CorbaClientEMAS2.OE_UpdateList_IR_Label(els_lbl_type, seq)) {
				logEMAS2Error(user_profile, lbl_type, seq);
				// Prepare data for logging
			}

			updateEA((short) els_lbl_type, structList);
			updateKPE((short) els_lbl_type, structList);// added for KPE
			updateST((short) els_lbl_type, structList); // for ST

			String labelName = "ir_obstacle_type";
			String logString = "";
			for (int i = 0; i < structList.length; i++) {
				logString += LogString.toString(structList[i]);
				// prepare struct for CCMs
			}
			DB_His_Log.logOPECmd(user_profile, "IR_LABEL_U", labelName, logString);
		}
		return count;
	}

	private static int IR_TrafficState(UserProfile user_profile, IR_Label lbl_type, Any anyStructList)
			throws SQLException {
		// variables for informing other CCMs via CorbaEventChannel
		IrLabelGeneralStruct struct = new IrLabelGeneralStruct();
		struct.LABEL_TYPE = lbl_type;
		struct.LABELS = GlobalVars.createCorbaAny();

		int els_lbl_type = 18;

		// Extract data
		IrTrafficStateStruct[] structList = IrTrafficStateStructSeqHelper.extract(anyStructList);
		for (int i = 0; i < structList.length; i++) {
			log.debug(structList[i].toString());

			// Write to Database
		}
		int count = DB_IR_Label.setConfigIRTrafficState(structList);

		if (count > 0) { // if at least an activity was registered
			IrTrafficStateStructSeqHelper.insert(struct.LABELS, structList);
			informIW(struct);

			// prepare seq for EMAS
			IR_Label_Struct[] seq = new IR_Label_Struct[structList.length];
			for (int i = 0; i < structList.length; i++) {
				seq[i] = new IR_Label_Struct(structList[i].TRAFFIC_STATE_ID, structList[i].DISP_SEQ,
						structList[i].TRAFFIC_STATE_DESC);
			}

			if (GlobalVars.RETURN_SUCCESS != CorbaClientEMAS2.OE_UpdateList_IR_Label(els_lbl_type, seq)) {
				logEMAS2Error(user_profile, lbl_type, seq);
				// Prepare data for logging
			}

			updateEA((short) els_lbl_type, structList);
			updateKPE((short) els_lbl_type, structList);// added for KPE
			updateST((short) els_lbl_type, structList); // for ST

			String labelName = "ir_traffic_state";
			String logString = "";
			for (int i = 0; i < structList.length; i++) {
				logString += LogString.toString(structList[i]);
				// prepare struct for CCMs
			}
			DB_His_Log.logOPECmd(user_profile, "IR_LABEL_U", labelName, logString);
		}
		return count;
	}

	private static int IR_BreakdownType(UserProfile user_profile, IR_Label lbl_type, Any anyStructList)
			throws SQLException {
		// variables for informing other CCMs via CorbaEventChannel
		IrLabelGeneralStruct struct = new IrLabelGeneralStruct();
		struct.LABEL_TYPE = lbl_type;
		struct.LABELS = GlobalVars.createCorbaAny();

		int els_lbl_type = 15;
		// Extract data
		IrBrkdnTypeStruct[] structList = IrBrkdnTypeStructSeqHelper.extract(anyStructList);
		for (int i = 0; i < structList.length; i++) {
			log.debug(structList[i].toString());

			// Write to Database
		}
		int count = DB_IR_Label.setConfigIRBrkdnType(structList);

		if (count > 0) { // if at least an activity was registered
			IrBrkdnTypeStructSeqHelper.insert(struct.LABELS, structList);
			informIW(struct);

			// prepare seq for EMAS
			IR_Label_Struct[] seq = new IR_Label_Struct[structList.length];
			for (int i = 0; i < structList.length; i++) {
				seq[i] = new IR_Label_Struct(structList[i].BREAKDOWN_TYPE_ID, structList[i].DISP_SEQ,
						structList[i].BREAKDOWN_TYPE_DESC);
			}

			if (GlobalVars.RETURN_SUCCESS != CorbaClientEMAS2.OE_UpdateList_IR_Label(els_lbl_type, seq)) {
				logEMAS2Error(user_profile, lbl_type, seq);
				// Prepare data for logging
			}

			updateEA((short) els_lbl_type, structList);
			updateKPE((short) els_lbl_type, structList);// added for KPE
			updateST((short) els_lbl_type, structList); // for ST

			String labelName = "ir_brkdn_type";
			String logString = "";
			for (int i = 0; i < structList.length; i++) {
				logString += LogString.toString(structList[i]);
				// prepare struct for CCMs
			}
			DB_His_Log.logOPECmd(user_profile, "IR_LABEL_U", labelName, logString);
		}
		return count;
	}

	private static int IR_Visibility(UserProfile user_profile, IR_Label lbl_type, Any anyStructList)
			throws SQLException {
		// variables for informing other CCMs via CorbaEventChannel
		IrLabelGeneralStruct struct = new IrLabelGeneralStruct();
		struct.LABEL_TYPE = lbl_type;
		struct.LABELS = GlobalVars.createCorbaAny();

		int els_lbl_type = 22;

		// Extract data
		IrVisibilityStruct[] structList = IrVisibilityStructSeqHelper.extract(anyStructList);
		for (int i = 0; i < structList.length; i++) {
			log.debug(structList[i].toString());

			// Write to Database
		}
		int count = DB_IR_Label.setConfigIRVisibility(structList);
		if (count > 0) { // if at least an activity was registered
			IrVisibilityStructSeqHelper.insert(struct.LABELS, structList);
			informIW(struct);

			// prepare seq for EMAS
			IR_Label_Struct[] seq = new IR_Label_Struct[structList.length];
			for (int i = 0; i < structList.length; i++) {
				seq[i] = new IR_Label_Struct(structList[i].VISIBILITY_ID, structList[i].DISP_SEQ,
						structList[i].VISIBILITY_DESC);
			}

			if (GlobalVars.RETURN_SUCCESS != CorbaClientEMAS2.OE_UpdateList_IR_Label(els_lbl_type, seq)) {
				logEMAS2Error(user_profile, lbl_type, seq);
				// Prepare data for logging
			}

			updateEA((short) els_lbl_type, structList);
			updateKPE((short) els_lbl_type, structList);// added for KPE
			updateST((short) els_lbl_type, structList); // for ST

			String labelName = "ir_visibility";
			String logString = "";
			for (int i = 0; i < structList.length; i++) {
				logString += LogString.toString(structList[i]);
				// prepare struct for CCMs
			}
			DB_His_Log.logOPECmd(user_profile, "IR_LABEL_U", labelName, logString);
		}
		return count;
	}

	private static int IR_Opinion(UserProfile user_profile, IR_Label lbl_type, Any anyStructList) throws SQLException {
		// variables for informing other CCMs via CorbaEventChannel
		IrLabelGeneralStruct struct = new IrLabelGeneralStruct();
		struct.LABEL_TYPE = lbl_type;
		struct.LABELS = GlobalVars.createCorbaAny();

		int els_lbl_type = 21;

		// Extract data
		IrOpinionStruct[] structList = IrOpinionStructSeqHelper.extract(anyStructList);
		for (int i = 0; i < structList.length; i++) {
			log.debug(structList[i].toString());

			// Write to Database
		}
		int count = DB_IR_Label.setConfigIROpinion(structList);

		if (count > 0) { // if at least an activity was registered
			IrOpinionStructSeqHelper.insert(struct.LABELS, structList);
			informIW(struct);

			// prepare seq for EMAS
			IR_Label_Struct[] seq = new IR_Label_Struct[structList.length];
			for (int i = 0; i < structList.length; i++) {
				seq[i] = new IR_Label_Struct(structList[i].OPINION_ID, structList[i].DISP_SEQ,
						structList[i].OPINION_DESC);
			}

			if (GlobalVars.RETURN_SUCCESS != CorbaClientEMAS2.OE_UpdateList_IR_Label(els_lbl_type, seq)) {
				logEMAS2Error(user_profile, lbl_type, seq);
				// Prepare data for logging
			}

			updateEA((short) els_lbl_type, structList);
			updateKPE((short) els_lbl_type, structList);// added for KPE
			updateST((short) els_lbl_type, structList); // for ST

			String labelName = "ir_opinion";
			String logString = "";
			for (int i = 0; i < structList.length; i++) {
				logString += LogString.toString(structList[i]);
				// prepare struct for CCMs
			}
			DB_His_Log.logOPECmd(user_profile, "IR_LABEL_U", labelName, logString);
		}
		return count;
	}

	private static int IR_WeatherEvent(UserProfile user_profile, IR_Label lbl_type, Any anyStructList)
			throws SQLException {
		// variables for informing other CCMs via CorbaEventChannel
		IrLabelGeneralStruct struct = new IrLabelGeneralStruct();
		struct.LABEL_TYPE = lbl_type;
		struct.LABELS = GlobalVars.createCorbaAny();

		int els_lbl_type = 19;

		// Extract data
		IrWeatherEventStruct[] structList = IrWeatherEventStructSeqHelper.extract(anyStructList);

		// Write to Database
		int count = DB_IR_Label.setConfigIRWeatherEvent(structList);

		if (count > 0) { // if at least an activity was registered
			IrWeatherEventStructSeqHelper.insert(struct.LABELS, structList);
			informIW(struct);

			// prepare seq for EMAS
			IR_Label_Struct[] seq = new IR_Label_Struct[structList.length];
			for (int i = 0; i < structList.length; i++) {
				seq[i] = new IR_Label_Struct(structList[i].WEATHER_EVENT_ID, structList[i].DISP_SEQ,
						structList[i].WEATHER_EVENT_DESC);
			}

			if (GlobalVars.RETURN_SUCCESS != CorbaClientEMAS2.OE_UpdateList_IR_Label(els_lbl_type, seq)) {
				logEMAS2Error(user_profile, lbl_type, seq);
				// Prepare data for logging
			}

			updateEA((short) els_lbl_type, structList);
			updateKPE((short) els_lbl_type, structList);// added for KPE
			updateST((short) els_lbl_type, structList); // for ST

			String labelName = "ir_weather_event";
			String logString = "";
			for (int i = 0; i < structList.length; i++) {
				logString += LogString.toString(structList[i]);
				// prepare struct for CCMs
			}
			DB_His_Log.logOPECmd(user_profile, "IR_LABEL_U", labelName, logString);
		}
		return count;
	}

	private static int IR_WeatherDetail(UserProfile user_profile, IR_Label lbl_type, Any anyStructList)
			throws SQLException {
		// variables for informing other CCMs via CorbaEventChannel
		IrLabelGeneralStruct struct = new IrLabelGeneralStruct();
		struct.LABEL_TYPE = lbl_type;
		struct.LABELS = GlobalVars.createCorbaAny();

		int els_lbl_type = 20;

		// Extract data
		IrWeatherDetailStruct[] structList = IrWeatherDetailStructSeqHelper.extract(anyStructList);

		// Write to Database
		int count = DB_IR_Label.setConfigIRWeatherDetail(structList);
		if (count > 0) { // if at least an activity was registered
			IrWeatherDetailStructSeqHelper.insert(struct.LABELS, structList);
			informIW(struct);

			// prepare seq for EMAS
			IR_Label_Struct[] seq = new IR_Label_Struct[structList.length];
			for (int i = 0; i < structList.length; i++) {
				seq[i] = new IR_Label_Struct(
						(short) (structList[i].WEATHER_DETAIL_ID + structList[i].WEATHER_EVENT_ID * 20),
						structList[i].DISP_SEQ, structList[i].WEATHER_DETAIL_DESC);
			}

			if (GlobalVars.RETURN_SUCCESS != CorbaClientEMAS2.OE_UpdateList_IR_Label(els_lbl_type, seq)) {
				logEMAS2Error(user_profile, lbl_type, seq);
				// Prepare data for logging
			}

			updateEA((short) els_lbl_type, structList);
			updateKPE((short) els_lbl_type, structList);// added for KPE
			updateST((short) els_lbl_type, structList); // for ST

			String labelName = "ir_weather_detail";
			String logString = "";
			for (int i = 0; i < structList.length; i++) {
				logString += LogString.toString(structList[i]);
				// prepare struct for CCMs
			}
			DB_His_Log.logOPECmd(user_profile, "IR_LABEL_U", labelName, logString);
		}
		return count;
	}

	private static int IR_VehCate(UserProfile user_profile, IR_Label lbl_type, Any anyStructList) throws SQLException {
		// variables for informing other CCMs via CorbaEventChannel
		IrLabelGeneralStruct struct = new IrLabelGeneralStruct();
		struct.LABEL_TYPE = lbl_type;
		struct.LABELS = GlobalVars.createCorbaAny();

		// Extract data
		IrVehCateStruct[] structList = IrVehCateStructSeqHelper.extract(anyStructList);
		log.debug("IRHandling.IR_VehCate");
		for (int i = 0; i < structList.length; i++) {
			log.debug(structList[i].toString());

			// Write to Database
		}
		int count = DB_IR_Label.setConfigIRVehCate(structList);

		if (count > 0) { // if at least an activity was registered
			// prepare struct for CCMs
			IrVehCateStructSeqHelper.insert(struct.LABELS, structList);
			informIW(struct);

			// special for Vehicle category: if tow_flag==1 (towing) and 3
			// (both), call emas with
			// els_lbl_type=11, for tow_flag==2 (towed) and 3 (both), call emas
			// with els_lbl_type=10

			int els_lbl_type13 = 11;
			int els_lbl_type23 = 10;

			List<IrVehCateStruct> list13 = new LinkedList<IrVehCateStruct>();
			List<IrVehCateStruct> list23 = new LinkedList<IrVehCateStruct>();

			// split sequence into 2 sequence, one is towing, other towed
			for (int i = 0; i < structList.length; i++) {
				if (structList[i].TOW_FLAG == 1 || structList[i].TOW_FLAG == 3) {
					list13.add(structList[i]);
				}
				if (structList[i].TOW_FLAG == 2 || structList[i].TOW_FLAG == 3) {
					list23.add(structList[i]);
				}
			}

			IrVehCateStruct[] structList13 = list13.toArray(new IrVehCateStruct[0]);
			IrVehCateStruct[] structList23 = list23.toArray(new IrVehCateStruct[0]);

			// prepare seq for EMAS
			IR_Label_Struct[] seq13 = new IR_Label_Struct[structList13.length];
			for (int i = 0; i < structList13.length; i++) {
				seq13[i] = new IR_Label_Struct(structList13[i].VEH_CATE_ID, structList13[i].DISP_SEQ,
						structList13[i].VEH_CATE_DESC);
			}

			IR_Label_Struct[] seq23 = new IR_Label_Struct[structList23.length];
			for (int i = 0; i < structList23.length; i++) {
				seq23[i] = new IR_Label_Struct(structList23[i].VEH_CATE_ID, structList23[i].DISP_SEQ,
						structList23[i].VEH_CATE_DESC);
			}

			if (GlobalVars.RETURN_SUCCESS != CorbaClientEMAS2.OE_UpdateList_IR_Label(els_lbl_type13, seq13)) {
				logEMAS2Error(user_profile, lbl_type, seq13);
			}
			if (GlobalVars.RETURN_SUCCESS != CorbaClientEMAS2.OE_UpdateList_IR_Label(els_lbl_type23, seq23)) {
				logEMAS2Error(user_profile, lbl_type, seq23);
				// Prepare data for logging
			}

			String labelName = "ir_veh_cate";
			String logString = "";
			for (int i = 0; i < structList.length; i++) {
				logString += LogString.toString(structList[i]);
			}
			DB_His_Log.logOPECmd(user_profile, "IR_LABEL_U", labelName, logString);
		}
		return count;
	}

	private static int IR_Source(UserProfile user_profile, IR_Label lbl_type, Any anyStructList) throws SQLException {
		// variables for informing other CCMs via CorbaEventChannel
		IrLabelGeneralStruct struct = new IrLabelGeneralStruct();
		struct.LABEL_TYPE = lbl_type;
		struct.LABELS = GlobalVars.createCorbaAny();

		int els_lbl_type = 7;

		// Extract data
		IrSourceStruct[] structList = IrSourceStructSeqHelper.extract(anyStructList);
		for (int i = 0; i < structList.length; i++) {
			log.debug(structList[i].toString());
			// 1-- Write to Database
		}
		int count = DB_IR_Label.setConfigIRSource(structList);

		if (count > 0) { // if at least an activity was registered
			// 2-- Signal other CCMs
			IrSourceStructSeqHelper.insert(struct.LABELS, structList);
			informIW(struct);

			// 3-- Sync with EMAS Database
			IR_Label_Struct[] seq = new IR_Label_Struct[structList.length];
			for (int i = 0; i < structList.length; i++) {
				seq[i] = new IR_Label_Struct(structList[i].SOURCE_ID, structList[i].DISP_SEQ,
						structList[i].SOURCE_DESC);
			}
			if (CorbaClientEMAS2.OE_UpdateList_IR_Label(els_lbl_type, seq) != GlobalVars.RETURN_SUCCESS) {
				logEMAS2Error(user_profile, lbl_type, seq);
				// 4-- log user activity
			}

			updateEA((short) els_lbl_type, structList);
			updateKPE((short) els_lbl_type, structList);// added for KPE
			updateST((short) els_lbl_type, structList); // for ST

			String labelName = "ir_source";
			String logString = "";
			for (int i = 0; i < structList.length; i++) {
				logString += LogString.toString(structList[i]);

			}
			DB_His_Log.logOPECmd(user_profile, "IR_LABEL_U", labelName, logString);
		}
		return count;
	}

	private static void logEMAS2Error(UserProfile user_profile, IR_Label lbl_type, IR_Label_Struct[] seq) {
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < seq.length; i++) {
			sb.append(LogString.toString(seq[i]));

		}
		ErrorHandling.EMAS_DBSync_Error(user_profile, "OE_UpdateList_IR_Label(" + lbl_type.value() + ")",
				sb.toString());
	}

	private static void informIW(IrLabelGeneralStruct struct) {
		CorbaEventChannel.sendToAllCCM_IRLabelUpdate(struct);
	}

	// added for KPE, Sep. 05, 2005, Chen Gang
	private static int IR_KPE_PlantFailure(UserProfile user_profile, IR_Label lbl_type, Any anyStructList)
			throws SQLException {
		// variables for informing other CCMs via CorbaEventChannel
		IrLabelGeneralStruct struct = new IrLabelGeneralStruct();
		struct.LABEL_TYPE = lbl_type;
		struct.LABELS = GlobalVars.createCorbaAny();

		int els_lbl_type = 23; // for save to EMAS db

		// Extract data
		IrPlantFailureStruct[] structList = IrPlantFailureStructSeqHelper.extract(anyStructList);
		for (int i = 0; i < structList.length; i++) {
			log.debug(structList[i].toString());
		}

		// 1-- Write to Database
		int count = DB_IR_Label.setConfigIRPlantFailure(structList);

		if (count > 0) { // if at least an activity was registered
			// 2-- Signal other CCMs
			IrPlantFailureStructSeqHelper.insert(struct.LABELS, structList);
			informIW(struct);

			// 3-- Sync with EMAS Database
			IR_Label_Struct[] seq = new IR_Label_Struct[structList.length];
			for (int i = 0; i < structList.length; i++) {
				seq[i] = new IR_Label_Struct(structList[i].Failure_TYPE_ID, (short) 1, structList[i].TYPE_DESC);
			}
			if (CorbaClientEMAS2.OE_UpdateList_IR_Label(els_lbl_type, seq) != GlobalVars.RETURN_SUCCESS) {
				logEMAS2Error(user_profile, lbl_type, seq);
			}

			updateEA((short) els_lbl_type, structList);
			updateKPE((short) els_lbl_type, structList);// added for KPE
			updateST((short) els_lbl_type, structList); // for ST

			// 4-- log user activity
			String labelName = "ir_plantfailure";
			String logString = "";
			for (int i = 0; i < structList.length; i++) {
				logString += LogString.toString(structList[i]);
			}
			DB_His_Log.logOPECmd(user_profile, "IR_LABEL_U", labelName, logString);
		}
		return count;
	}

	private static void updateEA(short labelCate, IrAccidentTypeStruct[] seq) {
		LabelData[] labelDataList = toEAData(seq);
		CorbaClientEA.OI_EA_IR_Label_Update(labelCate, labelDataList);
	}

	private static LabelData[] toEAData(IrAccidentTypeStruct[] seq) {
		LabelData[] ret = new LabelData[seq.length];
		for (int i = 0; i < seq.length; ++i) {
			ret[i] = new LabelData(seq[i].ACC_TYPE_ID, seq[i].ACC_TYPE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static LabelData[] toEAData(IrBrkdnTypeStruct[] seq) {
		LabelData[] ret = new LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new LabelData(seq[i].BREAKDOWN_TYPE_ID, seq[i].BREAKDOWN_TYPE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateEA(short lableCate, IrBrkdnTypeStruct[] seq) {
		LabelData[] data = toEAData(seq);
		CorbaClientEA.OI_EA_IR_Label_Update(lableCate, data);
	}

	private static LabelData[] toEAData(IrDangerTypeStruct[] seq) {
		LabelData[] ret = new LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new LabelData(seq[i].DANGER_TYPE_ID, seq[i].DANGER_TYPE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateEA(short lableCate, IrDangerTypeStruct[] seq) {
		LabelData[] data = toEAData(seq);
		CorbaClientEA.OI_EA_IR_Label_Update(lableCate, data);
	}

	private static LabelData[] toEAData(IrPlantFailureStruct[] seq) {
		LabelData[] ret = new LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new LabelData(seq[i].Failure_TYPE_ID, seq[i].TYPE_DESC, (short) 1);
		}
		return ret;
	}

	private static void updateEA(short lableCate, IrPlantFailureStruct[] seq) {
		LabelData[] data = toEAData(seq);
		CorbaClientEA.OI_EA_IR_Label_Update(lableCate, data);
	}

	private static LabelData[] toEAData(IrObstacleTypeStruct[] seq) {
		LabelData[] ret = new LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new LabelData(seq[i].OBSTACLE_TYPE_ID, seq[i].OBSTACLE_TYPE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateEA(short lableCate, IrObstacleTypeStruct[] seq) {
		LabelData[] data = toEAData(seq);
		CorbaClientEA.OI_EA_IR_Label_Update(lableCate, data);
	}

	private static LabelData[] toEAData(IrOpinionStruct[] seq) {
		LabelData[] ret = new LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new LabelData(seq[i].OPINION_ID, seq[i].OPINION_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateEA(short lableCate, IrOpinionStruct[] seq) {
		LabelData[] data = toEAData(seq);
		CorbaClientEA.OI_EA_IR_Label_Update(lableCate, data);
	}

	private static LabelData[] toEAData(IrPartnerTypeStruct[] seq) {
		LabelData[] ret = new LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new LabelData(seq[i].PARTNER_TYPE_ID, seq[i].PARTNER_TYPE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateEA(short lableCate, IrPartnerTypeStruct[] seq) {
		LabelData[] data = toEAData(seq);
		CorbaClientEA.OI_EA_IR_Label_Update(lableCate, data);
	}

	private static LabelData[] toEAData(IrRoadStateStruct[] seq) {
		LabelData[] ret = new LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new LabelData(seq[i].ROAD_STATE_ID, seq[i].ROAD_STATE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateEA(short lableCate, IrRoadStateStruct[] seq) {
		LabelData[] data = toEAData(seq);
		CorbaClientEA.OI_EA_IR_Label_Update(lableCate, data);
	}

	private static LabelData[] toEAData(IrRdwkTypeStruct[] seq) {
		LabelData[] ret = new LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new LabelData(seq[i].RDWK_TYPE_ID, seq[i].RDWK_TYPE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateEA(short lableCate, IrRdwkTypeStruct[] seq) {
		LabelData[] data = toEAData(seq);
		CorbaClientEA.OI_EA_IR_Label_Update(lableCate, data);
	}

	private static LabelData[] toEAData(IrSourceStruct[] seq) {
		LabelData[] ret = new LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new LabelData(seq[i].SOURCE_ID, seq[i].SOURCE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateEA(short lableCate, IrSourceStruct[] seq) {
		LabelData[] data = toEAData(seq);
		CorbaClientEA.OI_EA_IR_Label_Update(lableCate, data);
	}

	private static LabelData[] toEAData(IrTowingTypeStruct[] seq) {
		LabelData[] ret = new LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new LabelData(seq[i].TOWING_TYPE_ID, seq[i].TOWING_TYPE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateEA(short lableCate, IrTowingTypeStruct[] seq) {
		LabelData[] data = toEAData(seq);
		CorbaClientEA.OI_EA_IR_Label_Update(lableCate, data);
	}

	private static LabelData[] toEAData(IrTrafficStateStruct[] seq) {
		LabelData[] ret = new LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new LabelData(seq[i].TRAFFIC_STATE_ID, seq[i].TRAFFIC_STATE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateEA(short lableCate, IrTrafficStateStruct[] seq) {
		LabelData[] data = toEAData(seq);
		CorbaClientEA.OI_EA_IR_Label_Update(lableCate, data);
	}

	private static LabelData[] toEAData(IrVisibilityStruct[] seq) {
		LabelData[] ret = new LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new LabelData(seq[i].VISIBILITY_ID, seq[i].VISIBILITY_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateEA(short lableCate, IrVisibilityStruct[] seq) {
		LabelData[] data = toEAData(seq);
		CorbaClientEA.OI_EA_IR_Label_Update(lableCate, data);
	}

	private static LabelData[] toEAData(IrWeatherDetailStruct[] seq) {
		LabelData[] ret = new LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new LabelData((short) (seq[i].WEATHER_EVENT_ID * 10 + seq[i].WEATHER_DETAIL_ID),
					seq[i].WEATHER_DETAIL_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateEA(short lableCate, IrWeatherDetailStruct[] seq) {
		LabelData[] data = toEAData(seq);
		CorbaClientEA.OI_EA_IR_Label_Update(lableCate, data);
	}

	private static LabelData[] toEAData(IrWeatherEventStruct[] seq) {
		LabelData[] ret = new LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new LabelData(seq[i].WEATHER_EVENT_ID, seq[i].WEATHER_EVENT_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateEA(short lableCate, IrWeatherEventStruct[] seq) {
		LabelData[] data = toEAData(seq);
		CorbaClientEA.OI_EA_IR_Label_Update(lableCate, data);
	}

	// added for KPE, Sep. 08, 2005, Chen Gang
	private static ITransportKPE.LabelData[] toKPEData(IrAccidentTypeStruct[] seq) {
		ITransportKPE.LabelData[] ret = new ITransportKPE.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new ITransportKPE.LabelData(seq[i].ACC_TYPE_ID, seq[i].ACC_TYPE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateKPE(short lableCate, IrAccidentTypeStruct[] seq) {
		ITransportKPE.LabelData[] data = toKPEData(seq);
		CorbaClientKPE.OK_Update_Label_Config(lableCate, data);
	}

	private static ITransportKPE.LabelData[] toKPEData(IrBrkdnTypeStruct[] seq) {
		ITransportKPE.LabelData[] ret = new ITransportKPE.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new ITransportKPE.LabelData(seq[i].BREAKDOWN_TYPE_ID, seq[i].BREAKDOWN_TYPE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateKPE(short lableCate, IrBrkdnTypeStruct[] seq) {
		ITransportKPE.LabelData[] data = toKPEData(seq);
		CorbaClientKPE.OK_Update_Label_Config(lableCate, data);
	}

	private static ITransportKPE.LabelData[] toKPEData(IrDangerTypeStruct[] seq) {
		ITransportKPE.LabelData[] ret = new ITransportKPE.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new ITransportKPE.LabelData(seq[i].DANGER_TYPE_ID, seq[i].DANGER_TYPE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateKPE(short lableCate, IrDangerTypeStruct[] seq) {
		ITransportKPE.LabelData[] data = toKPEData(seq);
		CorbaClientKPE.OK_Update_Label_Config(lableCate, data);
	}

	private static ITransportKPE.LabelData[] toKPEData(IrPlantFailureStruct[] seq) {
		ITransportKPE.LabelData[] ret = new ITransportKPE.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new ITransportKPE.LabelData(seq[i].Failure_TYPE_ID, seq[i].TYPE_DESC, (short) 1);
		}
		return ret;
	}

	private static void updateKPE(short lableCate, IrPlantFailureStruct[] seq) {
		ITransportKPE.LabelData[] data = toKPEData(seq);
		CorbaClientKPE.OK_Update_Label_Config(lableCate, data);
	}

	private static ITransportKPE.LabelData[] toKPEData(IrObstacleTypeStruct[] seq) {
		ITransportKPE.LabelData[] ret = new ITransportKPE.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new ITransportKPE.LabelData(seq[i].OBSTACLE_TYPE_ID, seq[i].OBSTACLE_TYPE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateKPE(short lableCate, IrObstacleTypeStruct[] seq) {
		ITransportKPE.LabelData[] data = toKPEData(seq);
		CorbaClientKPE.OK_Update_Label_Config(lableCate, data);
	}

	private static ITransportKPE.LabelData[] toKPEData(IrOpinionStruct[] seq) {
		ITransportKPE.LabelData[] ret = new ITransportKPE.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new ITransportKPE.LabelData(seq[i].OPINION_ID, seq[i].OPINION_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateKPE(short lableCate, IrOpinionStruct[] seq) {
		ITransportKPE.LabelData[] data = toKPEData(seq);
		CorbaClientKPE.OK_Update_Label_Config(lableCate, data);
	}

	private static ITransportKPE.LabelData[] toKPEData(IrPartnerTypeStruct[] seq) {
		ITransportKPE.LabelData[] ret = new ITransportKPE.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new ITransportKPE.LabelData(seq[i].PARTNER_TYPE_ID, seq[i].PARTNER_TYPE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateKPE(short lableCate, IrPartnerTypeStruct[] seq) {
		ITransportKPE.LabelData[] data = toKPEData(seq);
		CorbaClientKPE.OK_Update_Label_Config(lableCate, data);
	}

	private static ITransportKPE.LabelData[] toKPEData(IrRoadStateStruct[] seq) {
		ITransportKPE.LabelData[] ret = new ITransportKPE.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new ITransportKPE.LabelData(seq[i].ROAD_STATE_ID, seq[i].ROAD_STATE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateKPE(short lableCate, IrRoadStateStruct[] seq) {
		ITransportKPE.LabelData[] data = toKPEData(seq);
		CorbaClientKPE.OK_Update_Label_Config(lableCate, data);
	}

	private static ITransportKPE.LabelData[] toKPEData(IrRdwkTypeStruct[] seq) {
		ITransportKPE.LabelData[] ret = new ITransportKPE.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new ITransportKPE.LabelData(seq[i].RDWK_TYPE_ID, seq[i].RDWK_TYPE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateKPE(short lableCate, IrRdwkTypeStruct[] seq) {
		ITransportKPE.LabelData[] data = toKPEData(seq);
		CorbaClientKPE.OK_Update_Label_Config(lableCate, data);
	}

	private static ITransportKPE.LabelData[] toKPEData(IrSourceStruct[] seq) {
		ITransportKPE.LabelData[] ret = new ITransportKPE.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new ITransportKPE.LabelData(seq[i].SOURCE_ID, seq[i].SOURCE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateKPE(short lableCate, IrSourceStruct[] seq) {
		ITransportKPE.LabelData[] data = toKPEData(seq);
		CorbaClientKPE.OK_Update_Label_Config(lableCate, data);
	}

	private static ITransportKPE.LabelData[] toKPEData(IrTowingTypeStruct[] seq) {
		ITransportKPE.LabelData[] ret = new ITransportKPE.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new ITransportKPE.LabelData(seq[i].TOWING_TYPE_ID, seq[i].TOWING_TYPE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateKPE(short lableCate, IrTowingTypeStruct[] seq) {
		ITransportKPE.LabelData[] data = toKPEData(seq);
		CorbaClientKPE.OK_Update_Label_Config(lableCate, data);
	}

	private static ITransportKPE.LabelData[] toKPEData(IrTrafficStateStruct[] seq) {
		ITransportKPE.LabelData[] ret = new ITransportKPE.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new ITransportKPE.LabelData(seq[i].TRAFFIC_STATE_ID, seq[i].TRAFFIC_STATE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateKPE(short lableCate, IrTrafficStateStruct[] seq) {
		ITransportKPE.LabelData[] data = toKPEData(seq);
		CorbaClientKPE.OK_Update_Label_Config(lableCate, data);
	}

	private static ITransportKPE.LabelData[] toKPEData(IrVisibilityStruct[] seq) {
		ITransportKPE.LabelData[] ret = new ITransportKPE.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new ITransportKPE.LabelData(seq[i].VISIBILITY_ID, seq[i].VISIBILITY_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateKPE(short lableCate, IrVisibilityStruct[] seq) {
		ITransportKPE.LabelData[] data = toKPEData(seq);
		CorbaClientKPE.OK_Update_Label_Config(lableCate, data);
	}

	private static ITransportKPE.LabelData[] toKPEData(IrWeatherDetailStruct[] seq) {
		ITransportKPE.LabelData[] ret = new ITransportKPE.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new ITransportKPE.LabelData((short) (seq[i].WEATHER_EVENT_ID * 10 + seq[i].WEATHER_DETAIL_ID),
					seq[i].WEATHER_DETAIL_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateKPE(short lableCate, IrWeatherDetailStruct[] seq) {
		ITransportKPE.LabelData[] data = toKPEData(seq);
		CorbaClientKPE.OK_Update_Label_Config(lableCate, data);
	}

	private static ITransportKPE.LabelData[] toKPEData(IrWeatherEventStruct[] seq) {
		ITransportKPE.LabelData[] ret = new ITransportKPE.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new ITransportKPE.LabelData(seq[i].WEATHER_EVENT_ID, seq[i].WEATHER_EVENT_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateKPE(short lableCate, IrWeatherEventStruct[] seq) {
		ITransportKPE.LabelData[] data = toKPEData(seq);
		CorbaClientKPE.OK_Update_Label_Config(lableCate, data);
	}

	// ///////////
	// added for Short Tunnel, Dec 2006, Yang xiaobo
	private static itransportITPMS.LabelData[] toSTData(IrAccidentTypeStruct[] seq) {
		itransportITPMS.LabelData[] ret = new itransportITPMS.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new itransportITPMS.LabelData(seq[i].ACC_TYPE_ID, seq[i].ACC_TYPE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateST(short lableCate, IrAccidentTypeStruct[] seq) {
		itransportITPMS.LabelData[] data = toSTData(seq);
		CorbaClientST.OS_IR_Label_Update(lableCate, data);
	}

	private static itransportITPMS.LabelData[] toSTData(IrBrkdnTypeStruct[] seq) {
		itransportITPMS.LabelData[] ret = new itransportITPMS.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new itransportITPMS.LabelData(seq[i].BREAKDOWN_TYPE_ID, seq[i].BREAKDOWN_TYPE_DESC,
					seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateST(short lableCate, IrBrkdnTypeStruct[] seq) {
		itransportITPMS.LabelData[] data = toSTData(seq);
		CorbaClientST.OS_IR_Label_Update(lableCate, data);
	}

	private static itransportITPMS.LabelData[] toSTData(IrDangerTypeStruct[] seq) {
		itransportITPMS.LabelData[] ret = new itransportITPMS.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new itransportITPMS.LabelData(seq[i].DANGER_TYPE_ID, seq[i].DANGER_TYPE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateST(short lableCate, IrDangerTypeStruct[] seq) {
		itransportITPMS.LabelData[] data = toSTData(seq);
		CorbaClientST.OS_IR_Label_Update(lableCate, data);
	}

	private static itransportITPMS.LabelData[] toSTData(IrPlantFailureStruct[] seq) {
		itransportITPMS.LabelData[] ret = new itransportITPMS.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new itransportITPMS.LabelData(seq[i].Failure_TYPE_ID, seq[i].TYPE_DESC, (short) 1);
		}
		return ret;
	}

	private static void updateST(short lableCate, IrPlantFailureStruct[] seq) {
		itransportITPMS.LabelData[] data = toSTData(seq);
		CorbaClientST.OS_IR_Label_Update(lableCate, data);
	}

	private static itransportITPMS.LabelData[] toSTData(IrObstacleTypeStruct[] seq) {
		itransportITPMS.LabelData[] ret = new itransportITPMS.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new itransportITPMS.LabelData(seq[i].OBSTACLE_TYPE_ID, seq[i].OBSTACLE_TYPE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateST(short lableCate, IrObstacleTypeStruct[] seq) {
		itransportITPMS.LabelData[] data = toSTData(seq);
		CorbaClientST.OS_IR_Label_Update(lableCate, data);
	}

	private static itransportITPMS.LabelData[] toSTData(IrOpinionStruct[] seq) {
		itransportITPMS.LabelData[] ret = new itransportITPMS.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new itransportITPMS.LabelData(seq[i].OPINION_ID, seq[i].OPINION_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateST(short lableCate, IrOpinionStruct[] seq) {
		itransportITPMS.LabelData[] data = toSTData(seq);
		CorbaClientST.OS_IR_Label_Update(lableCate, data);
	}

	private static itransportITPMS.LabelData[] toSTData(IrPartnerTypeStruct[] seq) {
		itransportITPMS.LabelData[] ret = new itransportITPMS.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new itransportITPMS.LabelData(seq[i].PARTNER_TYPE_ID, seq[i].PARTNER_TYPE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateST(short lableCate, IrPartnerTypeStruct[] seq) {
		itransportITPMS.LabelData[] data = toSTData(seq);
		CorbaClientST.OS_IR_Label_Update(lableCate, data);
	}

	private static itransportITPMS.LabelData[] toSTData(IrRoadStateStruct[] seq) {
		itransportITPMS.LabelData[] ret = new itransportITPMS.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new itransportITPMS.LabelData(seq[i].ROAD_STATE_ID, seq[i].ROAD_STATE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateST(short lableCate, IrRoadStateStruct[] seq) {
		itransportITPMS.LabelData[] data = toSTData(seq);
		CorbaClientST.OS_IR_Label_Update(lableCate, data);
	}

	private static itransportITPMS.LabelData[] toSTData(IrRdwkTypeStruct[] seq) {
		itransportITPMS.LabelData[] ret = new itransportITPMS.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new itransportITPMS.LabelData(seq[i].RDWK_TYPE_ID, seq[i].RDWK_TYPE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateST(short lableCate, IrRdwkTypeStruct[] seq) {
		itransportITPMS.LabelData[] data = toSTData(seq);
		CorbaClientST.OS_IR_Label_Update(lableCate, data);
	}

	private static itransportITPMS.LabelData[] toSTData(IrSourceStruct[] seq) {
		itransportITPMS.LabelData[] ret = new itransportITPMS.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new itransportITPMS.LabelData(seq[i].SOURCE_ID, seq[i].SOURCE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateST(short lableCate, IrSourceStruct[] seq) {
		itransportITPMS.LabelData[] data = toSTData(seq);
		CorbaClientST.OS_IR_Label_Update(lableCate, data);
	}

	private static itransportITPMS.LabelData[] toSTData(IrTowingTypeStruct[] seq) {
		itransportITPMS.LabelData[] ret = new itransportITPMS.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new itransportITPMS.LabelData(seq[i].TOWING_TYPE_ID, seq[i].TOWING_TYPE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateST(short lableCate, IrTowingTypeStruct[] seq) {
		itransportITPMS.LabelData[] data = toSTData(seq);
		CorbaClientST.OS_IR_Label_Update(lableCate, data);
	}

	private static itransportITPMS.LabelData[] toSTData(IrTrafficStateStruct[] seq) {
		itransportITPMS.LabelData[] ret = new itransportITPMS.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new itransportITPMS.LabelData(seq[i].TRAFFIC_STATE_ID, seq[i].TRAFFIC_STATE_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateST(short lableCate, IrTrafficStateStruct[] seq) {
		itransportITPMS.LabelData[] data = toSTData(seq);
		CorbaClientST.OS_IR_Label_Update(lableCate, data);
	}

	private static itransportITPMS.LabelData[] toSTData(IrVisibilityStruct[] seq) {
		itransportITPMS.LabelData[] ret = new itransportITPMS.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new itransportITPMS.LabelData(seq[i].VISIBILITY_ID, seq[i].VISIBILITY_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateST(short lableCate, IrVisibilityStruct[] seq) {
		itransportITPMS.LabelData[] data = toSTData(seq);
		CorbaClientST.OS_IR_Label_Update(lableCate, data);
	}

	private static itransportITPMS.LabelData[] toSTData(IrWeatherDetailStruct[] seq) {
		itransportITPMS.LabelData[] ret = new itransportITPMS.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new itransportITPMS.LabelData((short) (seq[i].WEATHER_EVENT_ID * 10 + seq[i].WEATHER_DETAIL_ID),
					seq[i].WEATHER_DETAIL_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateST(short lableCate, IrWeatherDetailStruct[] seq) {
		itransportITPMS.LabelData[] data = toSTData(seq);
		CorbaClientST.OS_IR_Label_Update(lableCate, data);
	}

	private static itransportITPMS.LabelData[] toSTData(IrWeatherEventStruct[] seq) {
		itransportITPMS.LabelData[] ret = new itransportITPMS.LabelData[seq.length];
		for (int i = 0; i < seq.length; i++) {
			ret[i] = new itransportITPMS.LabelData(seq[i].WEATHER_EVENT_ID, seq[i].WEATHER_EVENT_DESC, seq[i].DISP_SEQ);
		}
		return ret;
	}

	private static void updateST(short lableCate, IrWeatherEventStruct[] seq) {
		itransportITPMS.LabelData[] data = toSTData(seq);
		CorbaClientST.OS_IR_Label_Update(lableCate, data);
	}

}
