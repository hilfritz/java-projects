package itransport.oim.oie.util.logging;

import itransport.FaxIrItemStruct;
import itransport.IR_Label_Struct;
import itransport.ITSPicCodeStruct;
import itransport.IWFuncConfigStruct;
import itransport.IWUserConfigStruct;
import itransport.IWUserProfileConfigStruct;
import itransport.IrAccidentTypeStruct;
import itransport.IrBrkdnTypeStruct;
import itransport.IrDangerTypeStruct;
import itransport.IrObstacleTypeStruct;
import itransport.IrOpinionStruct;
import itransport.IrPartnerTypeStruct;
import itransport.IrPlantFailureStruct;
import itransport.IrRdwkTypeStruct;
import itransport.IrRoadStateStruct;
import itransport.IrSourceStruct;
import itransport.IrTowingTypeStruct;
import itransport.IrTpClearanceStruct;
import itransport.IrTrafficStateStruct;
import itransport.IrVehCateStruct;
import itransport.IrVisibilityStruct;
import itransport.IrWeatherDetailStruct;
import itransport.IrWeatherEventStruct;
import itransport.PPCmdStruct;
import itransport.PhaseSplitDetailStruct;
import itransport.PicCodeStruct;
import itransport.PrdPlanHeaderStruct;
import itransport.PrdPlanStruct;
import itransport.RGMappingStruct;
import itransport.RecipientGroupStruct;
import itransport.RecipientStruct;
import itransport.ResponsePrdPlanStruct;
import itransport.SchedulePrdPlanStruct;
import itransport.SiteSplitPlanStruct;
import itransport.SplitPlanStruct;
import itransport.TTDThresholdStruct;
import itransport.TTThresholdStruct;
import itransport.T_CVMS;
import itransport.T_RVMS;
import itransport.T_ST_VMS;
import itransport.T_TED;
import itransport.T_TEP;
import itransport.T_TIC;
import itransport.T_TID;
import itransport.T_TIP;
import itransport.T_TMD;
import itransport.T_TSP;
import itransport.T_TTD;
import itransport.T_TTP;
import itransport.T_VMS1;
import itransport.T_VMS2;
import itransport.oim.oie.iw.UserProfile;

/**
 * <p>
 * Title: LogString
 * </p>
 * <p>
 * Description: Converts IDL data types into suitable strings for logging
 * purposes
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

public class LogString {

	private static final String LOG_START = "[";
	private static final String LOG_END = "]";
	private static final String LOG_DELIMETER = "|";

	public static String toString(byte[] byteArray) {
		StringBuffer sZoneID = new StringBuffer();
		for (int i = 0; i < byteArray.length; i++) {
			sZoneID.append((new Short(byteArray[i])).toString());
		}
		return sZoneID.toString();
	}

	public static String toString(T_CVMS data) {

		return LOG_START + data.seq_No + LOG_DELIMETER + data.eac_code + LOG_DELIMETER + data.category_label
				+ LOG_DELIMETER + data.Inhibition + LOG_DELIMETER + data.Line1 + LOG_DELIMETER + data.Line2
				+ LOG_DELIMETER + data.Line3 + LOG_DELIMETER + data.Line4 + LOG_DELIMETER + data.Line5 + LOG_DELIMETER
				+ data.Line6 + LOG_DELIMETER + data.PicCode1 + LOG_DELIMETER + data.PicCode2 + LOG_DELIMETER
				+ data.PicCode3 + LOG_DELIMETER + data.PicCode4 + LOG_DELIMETER + data.PicCode5 + LOG_DELIMETER
				+ data.Flashing + LOG_DELIMETER + data.DisplayMode + LOG_DELIMETER + data.ToggleMode + LOG_END;
	}

	public static String toString(T_RVMS data) {

		return LOG_START + data.seq_No + LOG_DELIMETER + data.eac_code + LOG_DELIMETER + data.category_label
				+ LOG_DELIMETER + data.Inhibition + LOG_DELIMETER + data.Line1 + LOG_DELIMETER + data.Line2
				+ LOG_DELIMETER + data.Line3 + LOG_DELIMETER + data.Line4 + LOG_DELIMETER + data.Line5 + LOG_DELIMETER
				+ data.Line6 + LOG_DELIMETER + data.PicCode1 + LOG_DELIMETER + data.PicCode2 + LOG_DELIMETER
				+ data.PicCode3 + LOG_DELIMETER + data.PicCode4 + LOG_DELIMETER + data.PicCode5 + LOG_DELIMETER
				+ data.Flashing + LOG_DELIMETER + data.DisplayMode + LOG_DELIMETER + data.ToggleMode + LOG_END;
	}

	public static String toString(T_VMS1 data) {

		return LOG_START + data.seq_No + LOG_DELIMETER + data.area_code + LOG_DELIMETER + data.category_label
				+ LOG_DELIMETER + data.Inhibition + LOG_DELIMETER + data.Line1 + LOG_DELIMETER + data.Line2
				+ LOG_DELIMETER + data.Line3 + LOG_DELIMETER + data.Line4 + LOG_DELIMETER + data.Line5 + LOG_DELIMETER
				+ data.Line6 + LOG_DELIMETER + LOG_END;
	}

	public static String toString(T_VMS2 data) {

		return LOG_START + data.seq_No + LOG_DELIMETER + data.area_code + LOG_DELIMETER + data.category_label
				+ LOG_DELIMETER + data.Inhibition + LOG_DELIMETER + data.Line1 + LOG_DELIMETER + data.Line2
				+ LOG_DELIMETER + data.Line3 + LOG_DELIMETER + LOG_DELIMETER + LOG_END;
	}

	public static String toString(FaxIrItemStruct data) {
		return LOG_START + data.IR_FIELD + LOG_DELIMETER + data.FIELD_DESC + LOG_DELIMETER + data.DISP_SEQ + LOG_END;
	}

	// added for KPE, Sep. 08, 2005, Chen Gang
	public static String toString(IrPlantFailureStruct data) {
		return LOG_START + data.Failure_TYPE_ID + LOG_DELIMETER + data.TYPE_DESC + LOG_END;
	}

	// added for KPE, Sep. 08, 2005, End

	public static String toString(IrAccidentTypeStruct data) {
		return LOG_START + data.ACC_TYPE_ID + LOG_DELIMETER + data.ACC_TYPE_DESC + LOG_DELIMETER + data.DISP_SEQ
				+ LOG_END;
	}

	public static String toString(IrDangerTypeStruct data) {
		return LOG_START + data.DANGER_TYPE_ID + LOG_DELIMETER + data.DANGER_TYPE_DESC + LOG_DELIMETER + data.DISP_SEQ
				+ LOG_END;
	}

	public static String toString(IrPartnerTypeStruct data) {
		return LOG_START + data.PARTNER_TYPE_ID + data.PARTNER_TYPE_DESC + data.DISP_SEQ + LOG_END;
	}

	public static String toString(IrRdwkTypeStruct data) {
		return LOG_START + data.RDWK_TYPE_ID + LOG_DELIMETER + data.RDWK_TYPE_DESC + LOG_DELIMETER + data.DISP_SEQ
				+ LOG_END;
	}

	public static String toString(IrRoadStateStruct data) {
		return LOG_START + data.ROAD_STATE_ID + LOG_DELIMETER + data.ROAD_STATE_DESC + LOG_DELIMETER + data.DISP_SEQ
				+ LOG_END;
	}

	public static String toString(IrSourceStruct data) {
		return LOG_START + data.SOURCE_ID + LOG_DELIMETER + data.SOURCE_DESC + LOG_DELIMETER + data.DISP_SEQ + LOG_END;
	}

	public static String toString(IrTowingTypeStruct data) {
		return LOG_START + data.TOWING_TYPE_ID + LOG_DELIMETER + data.TOWING_TYPE_DESC + LOG_DELIMETER + data.DISP_SEQ
				+ LOG_END;
	}

	public static String toString(IrTpClearanceStruct data) {
		return LOG_START + data.TP_CLEARANCE_ID + LOG_DELIMETER + data.TP_CLEARANCE_DESC + LOG_DELIMETER + data.DISP_SEQ
				+ LOG_END;
	}

	public static String toString(IrObstacleTypeStruct data) {
		return LOG_START + data.OBSTACLE_TYPE_ID + LOG_DELIMETER + data.OBSTACLE_TYPE_DESC + LOG_DELIMETER
				+ data.DISP_SEQ + LOG_END;
	}

	public static String toString(IrTrafficStateStruct data) {
		return LOG_START + data.TRAFFIC_STATE_ID + LOG_DELIMETER + data.TRAFFIC_STATE_DESC + LOG_DELIMETER
				+ data.DISP_SEQ + LOG_END;
	}

	public static String toString(IrBrkdnTypeStruct data) {
		return LOG_START + data.BREAKDOWN_TYPE_ID + LOG_DELIMETER + data.BREAKDOWN_TYPE_DESC + LOG_DELIMETER
				+ data.DISP_SEQ + LOG_END;
	}

	public static String toString(IrVisibilityStruct data) {
		return LOG_START + data.VISIBILITY_ID + LOG_DELIMETER + data.VISIBILITY_DESC + LOG_DELIMETER + data.DISP_SEQ
				+ LOG_END;
	}

	public static String toString(IrOpinionStruct data) {
		return LOG_START + data.OPINION_ID + LOG_DELIMETER + data.OPINION_DESC + LOG_DELIMETER + data.DISP_SEQ
				+ LOG_END;
	}

	public static String toString(IrWeatherEventStruct data) {
		return LOG_START + data.WEATHER_EVENT_ID + LOG_DELIMETER + data.WEATHER_EVENT_DESC + LOG_DELIMETER
				+ data.DISP_SEQ + LOG_END;
	}

	public static String toString(IrWeatherDetailStruct data) {
		return LOG_START + data.WEATHER_DETAIL_ID + LOG_DELIMETER + data.WEATHER_DETAIL_DESC + LOG_DELIMETER
				+ data.WEATHER_EVENT_ID + LOG_DELIMETER + data.DISP_SEQ + LOG_END;
	}

	public static String toString(IrVehCateStruct data) {
		return LOG_START + data.VEH_CATE_ID + LOG_DELIMETER + data.VEH_CATE_DESC + LOG_DELIMETER + data.TOW_FLAG
				+ LOG_DELIMETER + data.DISP_SEQ + LOG_END;
	}

	public static String toString(IR_Label_Struct data) {
		return LOG_START + data.label_id + LOG_DELIMETER + data.label_pos + LOG_DELIMETER + data.label_desc + LOG_END;
	}

	public static String toString(RGMappingStruct data) {
		return LOG_START + data.GROUP_ID + LOG_DELIMETER + data.RECIPIENT_NAME + LOG_END;
	}

	public static String toString(TTThresholdStruct data) {
		return LOG_START + data.DESTINATION + LOG_DELIMETER + data.THRESHOLD + LOG_END;
	}

	public static String toString(TTDThresholdStruct data) {
		String logString = "";

		for (int i = 0; i < data.TTT_LIST.length; i++) {
			logString += toString(data.TTT_LIST[i]);

		}
		return LOG_START + data.EQT_ID + LOG_DELIMETER + data.LOC_DESC + LOG_DELIMETER + logString + LOG_END;
	}

	public static String toString(UserProfile data) {
		String logString = "";
		byte[] zoneID = data.getZoneID();
		for (int i = 0; i < zoneID.length; i++) {
			logString += new Short(zoneID[i]);
		}
		return LOG_START + data.getUserID() + LOG_DELIMETER + data.getProfileID() + LOG_DELIMETER + logString
				+ LOG_DELIMETER + data.getIwID() + LOG_DELIMETER + data.getProfileDescription() + LOG_DELIMETER
				+ data.isTraining() + LOG_END;
	}

	public static String toString(IWUserConfigStruct data) {
		return LOG_START + data.USER_ID + LOG_DELIMETER + data.USER_NAME + LOG_DELIMETER + data.USER_DESC
				+ LOG_DELIMETER + data.PROFILE_ID + LOG_DELIMETER + data.LAST_PWD_DATE + LOG_DELIMETER + data.PASSWORD
				+ LOG_END;
	}

	public static String toString(IWFuncConfigStruct data) {
		return LOG_START + data.FUNC_ID + LOG_DELIMETER + data.FUNC_DESC + LOG_END;
	}

	public static String toString(IWUserProfileConfigStruct data) {
		String logString = "";
		for (int i = 0; i < data.FUNC_LIST.length; i++) {
			logString += toString(data.FUNC_LIST[i]);
		}
		return LOG_START + data.PROFILE_ID + LOG_DELIMETER + data.PROFILE_DESC + LOG_DELIMETER + data.TRAINING_FLAG
				+ LOG_DELIMETER + data.CONTROL_MODE + LOG_DELIMETER + logString + LOG_END;
	}

	public static String toString(T_TID[] list) {
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < list.length; i++) {
			sb.append(toString(list[i]));
		}
		return sb.toString();
	}

	public static String toString(T_TED[] list) {
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < list.length; i++) {
			sb.append(toString(list[i]));
		}
		return sb.toString();
	}

	public static String toString(T_TMD[] list) {
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < list.length; i++) {
			sb.append(toString(list[i]));
		}
		return sb.toString();
	}

	public static String toString(T_TTD[] list) {
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < list.length; i++) {
			sb.append(toString(list[i]));
		}
		return sb.toString();
	}

	public static String toString(T_TIP[] list) {
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < list.length; i++) {
			sb.append(toString(list[i]));
		}
		return sb.toString();
	}

	public static String toString(T_TEP[] list) {
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < list.length; i++) {
			sb.append(toString(list[i]));
		}
		return sb.toString();
	}

	public static String toString(T_TTP[] list) {
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < list.length; i++) {
			sb.append(toString(list[i]));
		}
		return sb.toString();
	}

	public static String toString(T_TSP[] list) {
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < list.length; i++) {
			sb.append(toString(list[i]));
		}
		return sb.toString();
	}

	public static String toString(T_TIC[] list) {
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < list.length; i++) {
			sb.append(toString(list[i]));
		}
		return sb.toString();
	}

	public static String toString(T_ST_VMS[] list) {
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < list.length; i++) {
			sb.append(toString(list[i]));
		}
		return sb.toString();
	}

	public static String toString(T_TID data) {
		return LOG_START + data.category_label + LOG_DELIMETER + data.expway_code + LOG_DELIMETER + data.Flashing
				+ LOG_DELIMETER + data.GraphicCode + LOG_DELIMETER + data.Inhibition + LOG_DELIMETER + data.Line1
				+ LOG_DELIMETER + data.Line1A + LOG_DELIMETER + data.Line2 + LOG_DELIMETER + data.Line2A + LOG_DELIMETER
				+ data.seq_No + LOG_END;
	}

	public static String toString(T_TED data) {
		return LOG_START + data.category_label + LOG_DELIMETER + data.expway_code + LOG_DELIMETER + data.Inhibition
				+ LOG_DELIMETER + data.Line1 + LOG_DELIMETER + data.Line1A + LOG_DELIMETER + data.Line2 + LOG_DELIMETER
				+ data.Line2A + LOG_DELIMETER + data.Line3 + LOG_DELIMETER + data.Line3A + LOG_DELIMETER + data.seq_No
				+ LOG_END;
	}

	public static String toString(T_TMD data) {
		return LOG_START + data.category_label + LOG_DELIMETER + data.expway_code + LOG_DELIMETER + data.Flashing
				+ LOG_DELIMETER + data.GraphicCode + LOG_DELIMETER + data.Inhibition + LOG_DELIMETER + data.Line1
				+ LOG_DELIMETER + data.Line1A + LOG_DELIMETER + data.Line2 + LOG_DELIMETER + data.Line2A + LOG_DELIMETER
				+ data.seq_No + LOG_END;
	}

	public static String toString(T_TTD data) {
		return LOG_START + data.category_label + LOG_DELIMETER + data.expway_code + LOG_DELIMETER + data.Inhibition
				+ LOG_DELIMETER + data.Line1 + LOG_DELIMETER + data.Line1A + LOG_DELIMETER + data.Line1B + LOG_DELIMETER
				+ data.seq_No + LOG_END;
	}

	public static String toString(RecipientStruct data) {
		return LOG_START + data.NAME + LOG_DELIMETER + data.SALUTATION + LOG_DELIMETER + data.DESIGNATION
				+ LOG_DELIMETER + data.ORGANIZATION + LOG_DELIMETER + data.FAX_NO + LOG_DELIMETER + data.HANDPHONE
				+ LOG_DELIMETER + data.PGR_NO + LOG_DELIMETER + data.PHONE_NO + LOG_END;
	}

	public static String toString(RecipientGroupStruct data) {
		return LOG_START + data.GROUP_ID + LOG_DELIMETER + data.GROUP_DESC + LOG_END;
	}

	public static String toString(PicCodeStruct data) {
		return LOG_START + data.CODE_ID + LOG_DELIMETER + data.DESCRIPTION + LOG_DELIMETER + data.PIC_FILE_NAME
				+ LOG_END;
	}

	public static String toString(ITSPicCodeStruct data) {
		return LOG_START + data.CODE_ID + LOG_DELIMETER + data.DESCRIPTION + LOG_DELIMETER + data.PIC_FILE_NAME
				+ data.ITS_ID + LOG_END;
	}

	public static String toString(ResponsePrdPlanStruct data) {
		return LOG_START + data.RES_ID + LOG_DELIMETER + data.PP_ID + LOG_DELIMETER + data.EQT_ID + LOG_DELIMETER
				+ data.ATTR_NAME + LOG_DELIMETER + data.ATTR_VALUE + LOG_END;
	}

	public static String toString(PhaseSplitDetailStruct data) {
		return LOG_START + data.phaseId + LOG_DELIMETER + data.splitVal + LOG_DELIMETER + data.nextPhase + LOG_DELIMETER
				+ data.features + LOG_END;
	}

	public static String toString(SplitPlanStruct data) {
		String logString = "";
		for (int i = 0; i < data.phaseSeq.length; i++) {
			logString += toString(data.phaseSeq[i]);
		}
		return LOG_START + data.planNo + LOG_DELIMETER + data.flags + LOG_DELIMETER + logString + LOG_END;
	}

	public static String toString(SiteSplitPlanStruct data) {
		String logString = "";
		for (int i = 0; i < data.planSeq.length; i++) {
			logString += toString(data.planSeq[i]);
		}
		return LOG_START + data.siteNo + LOG_DELIMETER + data.allowLateDemands + LOG_DELIMETER + data.dcl
				+ LOG_DELIMETER + data.lateDemandThreshold + LOG_DELIMETER + logString + LOG_END;
	}

	public static String toString(PrdPlanHeaderStruct data) {
		return LOG_START + data.PP_ID + LOG_DELIMETER + data.PP_TYPE + LOG_DELIMETER + data.PP + LOG_DELIMETER
				+ data.INHIBITION + LOG_DELIMETER + data.DEACTIVATION + LOG_DELIMETER + data.EXTERNAL_ID + LOG_DELIMETER
				+ data.FIRE_MODE + LOG_END;
	}

	public static String toString(PPCmdStruct data) {
		return LOG_START + data.CMD_ID + LOG_DELIMETER + data.CMD_PARA + LOG_DELIMETER + data.SYS_ID + LOG_DELIMETER
				+ data.CONFIRM + LOG_DELIMETER + data.CTRL_TYPE + LOG_DELIMETER + data.EQT_SITE_ID + LOG_END;
	}

	public static String toString(PPCmdStruct[] data) {
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < data.length; i++) {
			sb.append(toString(data[i]));
		}
		return sb.toString();
	}

	public static String toString(PrdPlanStruct data) {
		return LOG_START + toString(data.PP_HEADER) + toString(data.PP_CMD_LIST) + LOG_END;
	}

	public static String toString(SchedulePrdPlanStruct data) {
		return LOG_START + data.SCHEDULE_ID + LOG_DELIMETER + data.SCHEDULE_DATE + LOG_DELIMETER + data.PP_ID
				+ LOG_DELIMETER + data.FREQUENCY + LOG_DELIMETER + data.FREQUENCY_TYPE + LOG_END;
	}

	public static String toString(T_ST_VMS data) {
		return LOG_START + data.Category_Label + LOG_DELIMETER + data.Expway_Code + LOG_DELIMETER + LOG_DELIMETER
				+ data.Inhibition + LOG_DELIMETER + data.Page_Flag + LOG_DELIMETER + data.Page_Msg + LOG_DELIMETER
				+ data.Flash_Mode + LOG_DELIMETER + data.Seq_No + LOG_END;
	}

	public static String toString(T_TSP data) {

		return LOG_START + data.seq_No + LOG_DELIMETER + data.eway_code + LOG_DELIMETER + data.category_label
				+ LOG_DELIMETER + data.Inhibition + LOG_DELIMETER + data.Line1 + LOG_DELIMETER + data.Line2
				+ LOG_DELIMETER + data.Line3 + LOG_DELIMETER + data.Line4 + LOG_DELIMETER + data.Line5 + LOG_DELIMETER
				+ data.Line6 + LOG_DELIMETER + data.PicCode1 + LOG_DELIMETER + data.PicCode2 + LOG_DELIMETER
				+ data.PicCode3 + LOG_DELIMETER + data.PicCode4 + LOG_DELIMETER + data.PicCode5 + LOG_DELIMETER
				+ data.Flashing + LOG_DELIMETER + data.DisplayMode + LOG_DELIMETER + data.ToggleMode + LOG_END;
	}

	public static String toString(T_TEP data) {

		return LOG_START + data.seq_No + LOG_DELIMETER + data.eway_code + LOG_DELIMETER + data.category_label
				+ LOG_DELIMETER + data.Inhibition + LOG_DELIMETER + data.Line1 + LOG_DELIMETER + data.Line2
				+ LOG_DELIMETER + data.Line3 + LOG_DELIMETER + data.Line4 + LOG_DELIMETER + data.Line5 + LOG_DELIMETER
				+ data.Line6 + LOG_DELIMETER + data.PicCode1 + LOG_DELIMETER + data.PicCode2 + LOG_DELIMETER
				+ data.PicCode3 + LOG_DELIMETER + data.PicCode4 + LOG_DELIMETER + data.PicCode5 + LOG_DELIMETER
				+ data.Flashing + LOG_DELIMETER + data.DisplayMode + LOG_DELIMETER + data.ToggleMode + LOG_END;
	}

	public static String toString(T_TIP data) {

		return LOG_START + data.seq_No + LOG_DELIMETER + data.eway_code + LOG_DELIMETER + data.category_label
				+ LOG_DELIMETER + data.Inhibition + LOG_DELIMETER + data.Line1 + LOG_DELIMETER + data.Line2
				+ LOG_DELIMETER + data.Line3 + LOG_DELIMETER + data.Line4 + LOG_DELIMETER + data.Line5 + LOG_DELIMETER
				+ data.Line6 + LOG_DELIMETER + data.PicCode1 + LOG_DELIMETER + data.PicCode2 + LOG_DELIMETER
				+ data.PicCode3 + LOG_DELIMETER + data.PicCode4 + LOG_DELIMETER + data.PicCode5 + LOG_DELIMETER
				+ data.Flashing + LOG_DELIMETER + data.DisplayMode + LOG_DELIMETER + data.ToggleMode + LOG_END;
	}

	public static String toString(T_TTP data) {

		return LOG_START + data.seq_No + LOG_DELIMETER + data.eway_code + LOG_DELIMETER + data.category_label
				+ LOG_DELIMETER + data.Inhibition + LOG_DELIMETER + data.Line1 + LOG_DELIMETER + data.Line2
				+ LOG_DELIMETER + data.Line3 + LOG_DELIMETER + data.Line4 + LOG_DELIMETER + data.Line5 + LOG_DELIMETER
				+ data.Line6 + LOG_DELIMETER + data.PicCode1 + LOG_DELIMETER + data.PicCode2 + LOG_DELIMETER
				+ data.PicCode3 + LOG_DELIMETER + data.PicCode4 + LOG_DELIMETER + data.PicCode5 + LOG_DELIMETER
				+ data.Flashing + LOG_DELIMETER + data.DisplayMode + LOG_DELIMETER + data.ToggleMode + LOG_END;
	}

	public static String toString(T_TIC data) {

		return LOG_START + data.seq_No + LOG_DELIMETER + data.eway_code + LOG_DELIMETER + data.category_label
				+ LOG_DELIMETER + data.Inhibition + LOG_DELIMETER + data.Line1 + LOG_DELIMETER + data.Line2
				+ LOG_DELIMETER + data.Line3 + LOG_DELIMETER + data.Line4 + LOG_DELIMETER + data.Line5 + LOG_DELIMETER
				+ data.Line6 + LOG_DELIMETER + data.PicCode1 + LOG_DELIMETER + data.PicCode2 + LOG_DELIMETER
				+ data.PicCode3 + LOG_DELIMETER + data.PicCode4 + LOG_DELIMETER + data.PicCode5 + LOG_DELIMETER
				+ data.Flashing + LOG_DELIMETER + data.DisplayMode + LOG_DELIMETER + data.ToggleMode + LOG_END;
	}

	public LogString() {
	}

	// public static void main(String args[]) {
	// byte[] byteArray = new byte[2];
	// byteArray[0] = (byte) 1;
	// byteArray[1] = (byte) 2;
	// System.out.println(toString(byteArray));
	// }

}
