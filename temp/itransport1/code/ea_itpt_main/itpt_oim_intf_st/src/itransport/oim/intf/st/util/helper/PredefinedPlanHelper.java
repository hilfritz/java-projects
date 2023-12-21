package itransport.oim.intf.st.util.helper;

import itransport.ActionPlan_ST;
import itransport.RemoteCtrlData_ST;
import itransport.T_CMD;
import itransport.T_SCN;
import itransport.oim.intf.st.util.Constant;
import itransportITPMS.AVMSMsgPageData;
import itransportITPMS.AVMSMsgPageDataSeqHelper;
import itransportITPMS.ActionPlanData;
import itransportITPMS.EVMSMsgPageData;
import itransportITPMS.EVMSMsgPageDataSeqHelper;
import itransportITPMS.PPCmdData;
import itransportITPMS.PredefPlanData;
import itransportITPMS.RemoteCtrlData;
import itransportITPMS.TMDMsgPageData;
import itransportITPMS.TMDMsgPageDataSeqHelper;
import itransportITPMS.cvAVMS_SetDimLvl;
import itransportITPMS.cvAVMS_SetDimLvlHelper;
import itransportITPMS.cvEVMS_SetDimLvl;
import itransportITPMS.cvEVMS_SetDimLvlHelper;
import itransportITPMS.cvLUS_SetDimLvl;
import itransportITPMS.cvLUS_SetDimLvlHelper;
import itransportITPMS.cvTSS_SetDimLvl;
import itransportITPMS.cvTSS_SetDimLvlHelper;
import itransportITPMS.cvRBBI_PlayMsg;
import itransportITPMS.cvRBBI_PlayMsgSeqHelper;
import itransportITPMS.cvRBIW_PlayMsg;
import itransportITPMS.cvRBIW_PlayMsgSeqHelper;
import itransportITPMS.cvRBIS_PlayMsg;
import itransportITPMS.cvRBIS_PlayMsgSeqHelper;
import itransportITPMS.cvTMD_SetDimLvl;
import itransportITPMS.cvTMD_SetDimLvlHelper;

import javax.management.InvalidAttributeValueException;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company:
 * </p>
 * 
 * @author not attributable
 * @version 1.0
 */

public class PredefinedPlanHelper {
	private static Logger log = Logger.getLogger(PredefinedPlanHelper.class);

	public PredefinedPlanHelper() {
	}

	/**
	 * Convert T_CMD[] to PredefPlanData, it will be used when calling OS_PP_Insert();
	 * 
	 * @param FireMode
	 * @param DeactivationFlag
	 * @param InhibitionState
	 * @param ppName
	 * @param cmdseq
	 * @return
	 * @throws InvalidAttributeValueException
	 */
	public static PredefPlanData convertT_CMD2PredefPlanData(final int FireMode, final int DeactivationFlag,
			final int InhibitionState, final String ppName, final T_CMD[] cmdseq) throws InvalidAttributeValueException {
		final PredefPlanData ppData = new PredefPlanData();
		ppData.fireMode = (short) FireMode;
		ppData.deactivation = (short) DeactivationFlag;
		ppData.inhibition = (short) InhibitionState;
		ppData.ppDesc = ppName;
		ppData.ppType = Constant.PREDEF_PLAN_TYPE_ST;
		if (cmdseq != null && cmdseq.length > 0) {
			ppData.ppID = cmdseq[0].SCNID;
		}

		final PPCmdData[] ppCmdList = new PPCmdData[cmdseq.length];

		for (int index = 0; index < cmdseq.length; index++) {
			final PPCmdData pp = new PPCmdData();
			pp.cmdID = index + 1;
			pp.sysID = " ";

			final String equipmentId = cmdseq[index].equipmentid;
			final String classId = EquipControlHelper.getClassID(equipmentId);
			final String ctrlCode = cmdseq[index].AttrCode;
			final String ctrlValue = cmdseq[index].AttrValue;
			final RemoteCtrlData rcData = EquipControlHelper.createRemoteCtrlData(classId, equipmentId, ctrlCode,
					ctrlValue);

			pp.ctrl = rcData;
			ppCmdList[index] = pp;
		}
		ppData.cmdList = ppCmdList;
		return ppData;
	}

	/**
	 * Convert T_CMD[] to PredefPlanData, it will be used when calling OS_PP_Update();
	 * 
	 * @param ppID
	 * @param FireMode
	 * @param DeactivationFlag
	 * @param InhibitionState
	 * @param ppName
	 * @param cmdseq
	 * @return
	 * @throws InvalidAttributeValueException
	 */
	public static PredefPlanData convert2PredefPlanData(final int ppID, final int FireMode, final int DeactivationFlag,
			final int InhibitionState, final String ppName, final T_CMD[] cmdseq) throws InvalidAttributeValueException {
		final PredefPlanData ppData = new PredefPlanData();
		ppData.fireMode = (short) FireMode;
		ppData.deactivation = (short) DeactivationFlag;
		ppData.inhibition = (short) InhibitionState;
		ppData.ppDesc = ppName;
		ppData.ppType = Constant.PREDEF_PLAN_TYPE_ST;

		ppData.ppID = ppID;

		final PPCmdData[] ppCmdList = new PPCmdData[cmdseq.length];

		for (int index = 0; index < cmdseq.length; index++) {
			final PPCmdData pp = new PPCmdData();
			pp.cmdID = index + 1;
			pp.sysID = " ";

			final String equipmentId = cmdseq[index].equipmentid;
			final String classId = EquipControlHelper.getClassID(equipmentId);
			final String ctrlCode = cmdseq[index].AttrCode;
			final String ctrlValue = cmdseq[index].AttrValue;
			final RemoteCtrlData rcData = EquipControlHelper.createRemoteCtrlData(classId, equipmentId, ctrlCode,
					ctrlValue);

			pp.ctrl = rcData;
			ppCmdList[index] = pp;
		}
		ppData.cmdList = ppCmdList;

		return ppData;
	}

	/**
	 * To convert PredefPlanData to T_SCN, it is called by process_PP_GetList()
	 * 
	 * @param pp
	 *            Predefined Data, data format between Interface and ST
	 * @return data structure between Interface and OIE
	 */
	public static T_SCN convertPredefPlanData2T_SCN(final PredefPlanData pp) {
		final int ppid = pp.ppID;
		final T_SCN tData = new T_SCN();
		tData.SCNID = ppid;
		tData.Description = pp.ppDesc;
		tData.Inhibition = pp.inhibition;
		tData.Fire = pp.fireMode;
		tData.Deactivation = pp.deactivation;

		final PPCmdData[] cmdList = pp.cmdList;
		final T_CMD[] tList = new T_CMD[cmdList.length];

		for (int i = 0; i < cmdList.length; i++) {
			final T_CMD cmd = new T_CMD();
			final RemoteCtrlData rcData = cmdList[i].ctrl;
			cmd.SCNID = ppid;
			cmd.equipmentid = rcData.equipID;
			cmd.AttrCode = rcData.cmdCode;
			try{
				final String value = convert2String(rcData.cmdValue, rcData.equipID, rcData.cmdCode);
			

				if (value != null) {
					cmd.AttrValue = value;
					tList[i] = cmd;
				} else {
					log.debug("[PredefinedPlanHelper] convert(PredefPlanData)," + "Control Value is null. cmdCode: "
							+ rcData.cmdCode + ",value: " + value);
				}
			}
			catch(final InvalidAttributeValueException e)
			{log.error("[PredefinedPlanHelper ActionPlan_ST convert() exception!", e);}
		}

		tData.CmdList = tList;
		return tData;
	}

	public static ActionPlan_ST convert(final ActionPlanData apData) {
		final ActionPlan_ST act = new ActionPlan_ST();
		act.stIncidentID = apData.stIncidentID;
		act.PlanID = apData.planID;
		final RemoteCtrlData[] rcList = apData.cmdList;
		final RemoteCtrlData_ST[] acList = new RemoteCtrlData_ST[rcList.length];

		for (int i = 0; i < acList.length; i++) {
			final RemoteCtrlData_ST rc = new RemoteCtrlData_ST();
			rc.equipID = rcList[i].equipID;
			rc.equipType = rcList[i].equipType;
			rc.cmdCode = rcList[i].cmdCode;
			try
			{
			rc.cmdValue = convert2String(rcList[i].cmdValue, rcList[i].equipID, rcList[i].cmdCode);
			}
			catch(final InvalidAttributeValueException e)
			{log.error("[PredefinedPlanHelper ActionPlan_ST convert() exception!", e);}
			acList[i] = rc;
		}
		act.cmdlist = acList;
		return act;
	}

	/**
	 * Convert Control Value to a String. A String format will be used in between Interface and OIE.
	 * 
	 * @param any
	 *            CORBA object which is control value
	 * @param equipID
	 *            equipment ID
	 * @param cmdCode
	 *            Command Code
	 * @return a formatted string control value
	 */
	private static String convert2String(final org.omg.CORBA.Any any, final String equipID, final String cmdCode) throws InvalidAttributeValueException{

		if (log.isDebugEnabled()) {
			log.debug("convert2String :\n\tany:" + any + "\n\tequipID:" + equipID + "\n\tcmdCode:" + cmdCode);
		}

		final StringBuffer ctrlValue = new StringBuffer();
		final String equipType = EquipControlHelper.getEquipType(equipID);

		// AVMS
		if (Constant.PREFIX_AVMS.equals(equipType)) {
			if (Constant.CC_DISP_AH_MSG.equals(cmdCode)) {
				final String msgPagesString = convertAVMSMsgPageData2String(AVMSMsgPageDataSeqHelper.extract(any));
				ctrlValue.append(msgPagesString);
			} else if (Constant.CC_SET_DIM_LVL.equals(cmdCode)) {
				final cvAVMS_SetDimLvl dim = cvAVMS_SetDimLvlHelper.extract(any);
				ctrlValue.append(dim.dimLevel + Constant.CMD_VALUE_SEPERATOR + dim.dimMode);
			}
		}
		// EVMS
		else if (Constant.PREFIX_EVMS.equals(equipType)) {
			if (Constant.CC_DISP_AH_MSG.equals(cmdCode)) {
				final String msgPagesString = convertEVMSMsgPageData2String(EVMSMsgPageDataSeqHelper.extract(any));
				ctrlValue.append(msgPagesString);
			} else if (Constant.CC_SET_DIM_LVL.equals(cmdCode)) {
				final cvEVMS_SetDimLvl dim = cvEVMS_SetDimLvlHelper.extract(any);
				ctrlValue.append(dim.dimLevel + Constant.CMD_VALUE_SEPERATOR + dim.dimMode);
			}
		}
		// TMD
		else if (Constant.PREFIX_TMD.equals(equipType)) {
			if (Constant.CC_DISP_AH_MSG.equals(cmdCode)) {
				final String msgPagesString = convertTMDMsgPageData2String(TMDMsgPageDataSeqHelper.extract(any));
				ctrlValue.append(msgPagesString);
			} else if (Constant.CC_SET_DIM_LVL.equals(cmdCode)) {
				final cvTMD_SetDimLvl dim = cvTMD_SetDimLvlHelper.extract(any);
				ctrlValue.append(dim.dimLevel + Constant.CMD_VALUE_SEPERATOR + dim.dimMode);
			}
		}
		// LUS
		else if (Constant.PREFIX_LUS.equals(equipType)) {
			if (Constant.CC_DISP_ASP.equals(cmdCode)) {
				ctrlValue.append(any.extract_short());
			} else if (Constant.CC_SET_DIM_LVL.equals(cmdCode)) {
				final cvLUS_SetDimLvl dim = cvLUS_SetDimLvlHelper.extract(any);
				ctrlValue.append(dim.dimLevel + Constant.CMD_VALUE_SEPERATOR + dim.dimMode);
			}
		}
		
		// Zhenbiao added for SGT RBIS
		else if (Constant.PREFIX_RBBI.equals(equipType)&&(Constant.getTunnelID(equipID).equals(Constant.Tunnel.SGT.getID()))) {
			if (Constant.CC_PLY_MSG.equals(cmdCode)) {
				final cvRBIS_PlayMsg[] rbbi_ply = cvRBIS_PlayMsgSeqHelper.extract(any);
				ctrlValue.append(rbbi_ply[0].msgs[0].msgID + Constant.CMD_VALUE_SEPERATOR + rbbi_ply[0].loopInterval);
			} else if (Constant.CC_STOP_PLAY.equals(cmdCode)) {
				final cvRBIS_PlayMsg[] rbbi_stop = cvRBIS_PlayMsgSeqHelper.extract(any);
				ctrlValue.append(rbbi_stop[0].msgs[0].msgID);
			}
		}
		// RBBI
		else if (Constant.PREFIX_RBBI.equals(equipType)) {
			if (Constant.CC_PLY_MSG.equals(cmdCode)) {
				final cvRBBI_PlayMsg[] rbbi_ply = cvRBBI_PlayMsgSeqHelper.extract(any);
				ctrlValue.append(rbbi_ply[0].msgs[0].msgID + Constant.CMD_VALUE_SEPERATOR + rbbi_ply[0].loopInterval);
			} else if (Constant.CC_STOP_PLAY.equals(cmdCode)) {
				final cvRBBI_PlayMsg[] rbbi_stop = cvRBBI_PlayMsgSeqHelper.extract(any);
				ctrlValue.append(rbbi_stop[0].msgs[0].msgID);
			}
		}
		// RBIW
		else if (Constant.PREFIX_RBIW.equals(equipType)) {
			if (Constant.CC_PLY_MSG.equals(cmdCode)) {
				final cvRBIW_PlayMsg[] rbbi_ply = cvRBIW_PlayMsgSeqHelper.extract(any);
				ctrlValue.append(rbbi_ply[0].msgs[0].msgID + Constant.CMD_VALUE_SEPERATOR + rbbi_ply[0].loopInterval);
			} else if (Constant.CC_STOP_PLAY.equals(cmdCode)) {
				final cvRBIW_PlayMsg[] rbbi_stop = cvRBIW_PlayMsgSeqHelper.extract(any);
				ctrlValue.append(rbbi_stop[0].msgs[0].msgID);
			}
		}
		
		// TSS
		else if ((Constant.PREFIX_TSS.equals(equipType))&&(Constant.getTunnelID(equipID)=="SGT")) {
			if (Constant.CC_DISP_ASP.equals(cmdCode)) {
				ctrlValue.append(any.extract_short());
			} else if (Constant.CC_SET_DIM_LVL.equals(cmdCode)) {
				final cvTSS_SetDimLvl dim = cvTSS_SetDimLvlHelper.extract(any);
				ctrlValue.append(dim.dimLevel + Constant.CMD_VALUE_SEPERATOR + dim.dimMode);
			}
		}
		// RBIW
		else if (Constant.PREFIX_DLY.equals(equipType)) {
			ctrlValue.append(any.extract_short());
		}
		// PLC Controlled Equipment where status value is a String format [000000]...
		else {
			ctrlValue.append(any.extract_string());
		}
		return ctrlValue.toString();
	}

	private static String convertTMDMsgPageData2String(final TMDMsgPageData[] pageData) {
		final StringBuffer vms = new StringBuffer();
		final StringBuffer msgType = new StringBuffer();
		final StringBuffer msg = new StringBuffer();
		final StringBuffer flash = new StringBuffer();

		for (int i = 0; i < pageData.length; i++) { // 10 pages
			if (i == 0) {
				msgType.append(pageData[i].msgType);
				msg.append(pageData[i].msg);
				if (pageData[i].flashing) {
					flash.append("1");
				} else {
					flash.append("0");
				}
			} else {
				msgType.append(Constant.MESSAGE_PAGE_SEPERATOR + pageData[i].msgType);
				msg.append(Constant.MESSAGE_PAGE_SEPERATOR + pageData[i].msg);
				if (pageData[i].flashing) {
					flash.append(Constant.MESSAGE_PAGE_SEPERATOR + "1");
				} else {
					flash.append(Constant.MESSAGE_PAGE_SEPERATOR + "0");
				}
			}
		}

		vms.append(msgType + Constant.CMD_VALUE_SEPERATOR);
		vms.append(msg + Constant.CMD_VALUE_SEPERATOR);
		vms.append(flash);

		return vms.toString();
	}

	private static String convertAVMSMsgPageData2String(final AVMSMsgPageData[] pageData) {
		final StringBuffer vms = new StringBuffer();
		final StringBuffer msgType = new StringBuffer();
		final StringBuffer msg = new StringBuffer();
		final StringBuffer flash = new StringBuffer();

		for (int i = 0; i < pageData.length; i++) { // 10 pages
			if (i == 0) {
				msgType.append(pageData[i].msgType);
				msg.append(pageData[i].msg);
				if (pageData[i].flashing) {
					flash.append("1");
				} else {
					flash.append("0");
				}
			} else {
				msgType.append(Constant.MESSAGE_PAGE_SEPERATOR + pageData[i].msgType);
				msg.append(Constant.MESSAGE_PAGE_SEPERATOR + pageData[i].msg);
				if (pageData[i].flashing) {
					flash.append(Constant.MESSAGE_PAGE_SEPERATOR + "1");
				} else {
					flash.append(Constant.MESSAGE_PAGE_SEPERATOR + "0");
				}
			}
		}
		vms.append(msgType + Constant.CMD_VALUE_SEPERATOR);
		vms.append(msg + Constant.CMD_VALUE_SEPERATOR);
		vms.append(flash);

		return vms.toString();

	}

	private static String convertEVMSMsgPageData2String(final EVMSMsgPageData[] pageData) {
		final StringBuffer vms = new StringBuffer();
		final StringBuffer msgType = new StringBuffer();
		final StringBuffer msg = new StringBuffer();
		final StringBuffer flash = new StringBuffer();

		for (int i = 0; i < pageData.length; i++) { // 10 pages
			if (i == 0) {
				msgType.append(pageData[i].msgType);
				msg.append(pageData[i].msg);
				if (pageData[i].flashing) {
					flash.append("1");
				} else {
					flash.append("0");
				}
			} else {
				msgType.append(Constant.MESSAGE_PAGE_SEPERATOR + pageData[i].msgType);
				msg.append(Constant.MESSAGE_PAGE_SEPERATOR + pageData[i].msg);
				if (pageData[i].flashing) {
					flash.append(Constant.MESSAGE_PAGE_SEPERATOR + "1");
				} else {
					flash.append(Constant.MESSAGE_PAGE_SEPERATOR + "0");
				}
			}
		}
		vms.append(msgType + Constant.CMD_VALUE_SEPERATOR);
		vms.append(msg + Constant.CMD_VALUE_SEPERATOR);
		vms.append(flash);

		return vms.toString();

	}

}