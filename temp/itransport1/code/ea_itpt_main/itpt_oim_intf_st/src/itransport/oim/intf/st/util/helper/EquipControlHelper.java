package itransport.oim.intf.st.util.helper;

import itransport.oim.intf.st.util.Constant;
import itransport.oim.intf.st.util.CorbaUtil;
import itransport.oim.intf.st.util.STProperties;
import itransport.oim.intf.st.util.STUtil;
import itransport.utils.StringUtil;
import itransportITPMS.AVMSMsgPageData;
import itransportITPMS.AVMSMsgPageDataSeqHelper;
import itransportITPMS.EVMSMsgPageData;
import itransportITPMS.EVMSMsgPageDataSeqHelper;
import itransportITPMS.RemoteCtrlData;
import itransportITPMS.TMDMsgPageData;
import itransportITPMS.TMDMsgPageDataSeqHelper;
import itransportITPMS.cvAVMS_DispText;
import itransportITPMS.cvAVMS_DispTextHelper;
import itransportITPMS.cvAVMS_LoadGraphic;
import itransportITPMS.cvAVMS_LoadGraphicHelper;
import itransportITPMS.cvAVMS_SetDimLvl;
import itransportITPMS.cvAVMS_SetDimLvlHelper;
import itransportITPMS.cvEVMS_DispText;
import itransportITPMS.cvEVMS_DispTextHelper;
import itransportITPMS.cvEVMS_LoadGraphic;
import itransportITPMS.cvEVMS_LoadGraphicHelper;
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
import itransportITPMS.cvTMD_DispText;
import itransportITPMS.cvTMD_DispTextHelper;
import itransportITPMS.cvTMD_LoadGraphic;
import itransportITPMS.cvTMD_LoadGraphicHelper;
import itransportITPMS.cvTMD_SetDimLvl;
import itransportITPMS.cvTMD_SetDimLvlHelper;
import itransportITPMS.stRBBI_CurrMsg;
import itransportITPMS.stRBIW_CurrMsg;
import itransportITPMS.stRBIS_CurrMsg;

import javax.management.InvalidAttributeValueException;

import org.apache.log4j.Logger;

/*********************************
 * Code Change History **************************** 11-DEC: Class is used for process the conversion of Equipment
 * control command 15-DEC: getRBBI2String() format RBBI to a String to save into HIS database. the Stirng format is:
 * {[equipType],[equipID],[cmdCode]|[msgID],[title],[descText],[zone],[filename]/...} 15-DEC: getCV_VMS_AH() to convert
 * VMS(AVMS/TMD) from a String to VMS struvture. the String passed in is: {
 * [msgType/],[GraphicCode|line1|line2|line3/],flashMode,duration/...} 19-DEC: convert2PLCID() to convert classID(from
 * OIE) to classID(ST) OIE's classID is equipType
 **********************************************************************************/

public class EquipControlHelper {
	private static Logger log = Logger.getLogger(EquipControlHelper.class);

	public EquipControlHelper() {
	}

	public static String getEquipType(String equipID) {
		equipID = equipID.trim();
		final int index = equipID.indexOf(Constant.EQUIP_ID_SEPERATOR);
		if (index > 0) {
			return equipID.substring(0, index).trim();
		}
		return equipID;
	}

	/**
	 * Create a remote control to download pictograms
	 * 
	 * @param equipType
	 * @param equipID
	 * @param slotID
	 * @param bitmap
	 * @return RemoteCtrlData
	 */
	public static RemoteCtrlData createRemoteCtrlData(final String equipType, final String equipID, final int slotID,
			final byte[] bitmap) {

		final String cmdCode = Constant.CC_DOWN_GPR_MSG;

		final RemoteCtrlData rcData = new RemoteCtrlData();
		rcData.equipType = equipType;
		rcData.equipID = equipID;
		rcData.cmdCode = cmdCode;
		rcData.cmdValue = CorbaUtil.create_any();

		if (equipType.equals(Constant.PREFIX_TMD)) {
			final cvTMD_LoadGraphic tmd = new cvTMD_LoadGraphic();
			tmd.slotID = (short) slotID;
			tmd.bitmap = DataHelper.convert2Byte(bitmap);
			cvTMD_LoadGraphicHelper.insert(rcData.cmdValue, tmd);

		} else if (equipType.equals(Constant.PREFIX_AVMS)) {
			final cvAVMS_LoadGraphic avms = new cvAVMS_LoadGraphic();
			avms.slotID = (short) slotID;
			avms.bitmap = DataHelper.convert2Byte(bitmap);
			cvAVMS_LoadGraphicHelper.insert(rcData.cmdValue, avms);

		} else if (equipType.equals(Constant.PREFIX_EVMS)) {
			final cvEVMS_LoadGraphic evms = new cvEVMS_LoadGraphic();
			evms.slotID = (short) slotID;
			evms.bitmap = DataHelper.convert2Byte(bitmap);
			cvEVMS_LoadGraphicHelper.insert(rcData.cmdValue, evms);
		}
		return rcData;
	}

	/**
	 * Create a remote control for ANY action EXCEPT the download of pictograms
	 * 
	 * @param classID
	 * @param equipID
	 * @param cmdCode
	 * @param ctrlValue
	 * @return RemoteCtrlData
	 * @throws InvalidAttributeValueException
	 */
	public static RemoteCtrlData createRemoteCtrlData(final String classID, final String equipID, final String cmdCode,
			final String ctrlValue) throws InvalidAttributeValueException {

		if (log.isDebugEnabled()) {
			log.debug("Converting to RemoteCtrlData :\n\tclassID=" + classID + "\n\tequipID=" + equipID
					+ "\n\tcmdCode=" + cmdCode + "\n\tctrlValue=" + ctrlValue);
		}

		final RemoteCtrlData rcData = new RemoteCtrlData();

		rcData.equipID = EquipControlHelper.getReadingEquipID(cmdCode, equipID);
		rcData.equipType = getEquipType(equipID);
		rcData.cmdCode = cmdCode;
		final String[] cvList = StringUtil.split(ctrlValue, Constant.CMD_VALUE_SEPERATOR);

		// AVMS
		if (Constant.PREFIX_AVMS.equals(classID)) {
			if (Constant.CC_DISP_TXT_MSG.equals(cmdCode)) {
				rcData.cmdValue = getCV_AVMS_DispText(cvList);

			} else if (Constant.CC_DISP_AH_MSG.equals(cmdCode)) {
				rcData.cmdValue = getCV_AVMSMsgPageDataSeq(cvList);

			} else if (Constant.CC_SET_DIM_LVL.equals(cmdCode)) {
				rcData.cmdValue = getCV_AVMS_SetDimLvl(cvList);
			}
		}
		// EVMS
		else if (Constant.PREFIX_EVMS.equals(classID)) {
			if (Constant.CC_DISP_TXT_MSG.equals(cmdCode)) {
				rcData.cmdValue = getCV_EVMS_DispText(cvList);

			} else if (Constant.CC_DISP_AH_MSG.equals(cmdCode)) {
				rcData.cmdValue = getCV_EVMSMsgPageDataSeq(cvList);

			} else if (Constant.CC_SET_DIM_LVL.equals(cmdCode)) {
				rcData.cmdValue = getCV_EVMS_SetDimLvl(cvList);
			}
		}
		// TMD
		else if (Constant.PREFIX_TMD.equals(classID)) {
			if (Constant.CC_DISP_TXT_MSG.equals(cmdCode)) {
				rcData.cmdValue = getCV_TMD_DispText(cvList);

			} else if (Constant.CC_DISP_AH_MSG.equals(cmdCode)) {
				rcData.cmdValue = getCV_TMDMsgPageDataSeq(cvList);

			} else if (Constant.CC_SET_DIM_LVL.equals(cmdCode)) {
				rcData.cmdValue = getCV_TMD_SetDimLvl(cvList);
			}
		}
		// LUS
		else if (Constant.PREFIX_LUS.equals(classID)) {
			if (Constant.CC_DISP_ASP.equals(cmdCode)) {
				final short lus_dis = Short.parseShort(cvList[0]);
				final org.omg.CORBA.Any ctrl_value = CorbaUtil.create_any();
				ctrl_value.insert_short(lus_dis);
				rcData.cmdValue = ctrl_value;

			} else if (Constant.CC_SET_DIM_LVL.equals(cmdCode)) {
				rcData.cmdValue = getCV_LUS_SetDimLvl(cvList);
			}
		}
		//SGT TS
		else if((Constant.PREFIX_TSS.equals(classID))&&(Constant.getTunnelID(equipID).equals(Constant.Tunnel.SGT.getID()))) {
			if (Constant.CC_DISP_ASP.equals(cmdCode)) {
				final short ts_dis = Short.parseShort(cvList[0]);
				final org.omg.CORBA.Any ctrl_value = CorbaUtil.create_any();
				ctrl_value.insert_short(ts_dis);
				rcData.cmdValue = ctrl_value;

			} else if (Constant.CC_SET_DIM_LVL.equals(cmdCode)) {
				rcData.cmdValue = getCV_TS_SetDimLvl(cvList);
			}
		}
		//SGT IASC
		else if((Constant.PREFIX_IASC.equals(classID))&&(Constant.getTunnelID(equipID).equals(Constant.Tunnel.SGT.getID()))) {
			if (Constant.CC_SET_DIS_ALM.equals(cmdCode)) {
				final org.omg.CORBA.Any iasc_value = CorbaUtil.create_any();
				iasc_value.insert_short(Short.parseShort(cvList[0]));
				rcData.cmdValue = iasc_value;
			}
		}
		//Zhenbiao added for SGT RBIS
		else if (Constant.PREFIX_RBBI.equals(classID)&&(Constant.getTunnelID(equipID).equals(Constant.Tunnel.SGT.getID()))) {
			if (Constant.CC_PLY_MSG.equals(cmdCode)) {
				rcData.cmdValue = getCV_RBIS(cvList);
			} else if (Constant.CC_STOP_PLAY.equals(cmdCode)) {
				rcData.cmdValue = getCV_RBIS(cvList);
			}
		}
		// RBBI
		else if (Constant.PREFIX_RBBI.equals(classID)) {
			if (Constant.CC_PLY_MSG.equals(cmdCode)) {
				rcData.cmdValue = getCV_RBBI(cvList);
			} else if (Constant.CC_STOP_PLAY.equals(cmdCode)) {
				rcData.cmdValue = getCV_RBBI(cvList);
			}
		}
		// RBIW
		else if (Constant.PREFIX_RBIW.equals(classID)) {
			if (Constant.CC_PLY_MSG.equals(cmdCode)) {
				rcData.cmdValue = getCV_RBIW(cvList);
			} else if (Constant.CC_STOP_PLAY.equals(cmdCode)) {
				rcData.cmdValue = getCV_RBIW(cvList);
			}
		}
		// DLY
		else if (Constant.PREFIX_DLY.equals(classID)) {
			final org.omg.CORBA.Any dly_value = CorbaUtil.create_any();
			dly_value.insert_short(Short.parseShort(cvList[0]));
			rcData.cmdValue = dly_value;
		}
		// PLC Controlled Equipment where status value is a String format [000000]...
		else {
			rcData.cmdValue = getCV_PLC(classID, cmdCode, Constant.getTunnelID(equipID), cvList);
		}

		if (log.isDebugEnabled()) {
			log.debug("RemoteCtrlData created : " + rcData.toString());
		}
		return rcData;
	}

	private static org.omg.CORBA.Any getCV_TMD_DispText(final String[] cvList) {
		org.omg.CORBA.Any ctrl_value = CorbaUtil.create_any();

		final cvTMD_DispText txt_value = new cvTMD_DispText();
		txt_value.line1 = cvList[1];
		txt_value.line2 = cvList[2];
		txt_value.line3 = cvList[3];
		cvTMD_DispTextHelper.insert(ctrl_value, txt_value);

		return ctrl_value;
	}

	private static org.omg.CORBA.Any getCV_TMD_SetDimLvl(final String[] cvList) {
		org.omg.CORBA.Any ctrl_value = CorbaUtil.create_any();

		final cvTMD_SetDimLvl dim_value = new cvTMD_SetDimLvl();
		if (cvList[0].equalsIgnoreCase("0")) {
			dim_value.dimLevel = 0;
			final String mode = "A";
			final byte[] b = mode.getBytes();
			dim_value.dimMode = b[0];
		} else {
			dim_value.dimLevel = Short.parseShort(cvList[0]);
			final String mode = "M";
			final byte[] b = mode.getBytes();
			dim_value.dimMode = b[0];
		}
		cvTMD_SetDimLvlHelper.insert(ctrl_value, dim_value);
		return ctrl_value;
	}

	private static org.omg.CORBA.Any getCV_AVMS_DispText(final String[] cvList) {
		org.omg.CORBA.Any ctrl_value = CorbaUtil.create_any();

		final cvAVMS_DispText txt_value = new cvAVMS_DispText();
		txt_value.line1 = cvList[1];
		txt_value.line2 = cvList[2];
		txt_value.line3 = cvList[3];
		cvAVMS_DispTextHelper.insert(ctrl_value, txt_value);

		return ctrl_value;
	}

	private static org.omg.CORBA.Any getCV_AVMS_SetDimLvl(final String[] cvList) {
		org.omg.CORBA.Any ctrl_value = CorbaUtil.create_any();

		final cvAVMS_SetDimLvl dim_value = new cvAVMS_SetDimLvl();
		if (cvList[0].equalsIgnoreCase("0")) {
			dim_value.dimLevel = 0;
			final String mode = "A";
			final byte[] b = mode.getBytes();
			dim_value.dimMode = b[0];
		} else {
			dim_value.dimLevel = Short.parseShort(cvList[0]);
			final String mode = "M";
			final byte[] b = mode.getBytes();
			dim_value.dimMode = b[0];
		}
		cvAVMS_SetDimLvlHelper.insert(ctrl_value, dim_value);

		return ctrl_value;
	}

	private static org.omg.CORBA.Any getCV_EVMS_DispText(final String[] cvList) {
		org.omg.CORBA.Any ctrl_value = CorbaUtil.create_any();

		final cvEVMS_DispText txt_value = new cvEVMS_DispText();
		txt_value.line1 = cvList[1];
		txt_value.line2 = cvList[2];
		txt_value.line3 = cvList[3];
		cvEVMS_DispTextHelper.insert(ctrl_value, txt_value);

		return ctrl_value;
	}

	private static org.omg.CORBA.Any getCV_EVMS_SetDimLvl(final String[] cvList) {
		org.omg.CORBA.Any ctrl_value = CorbaUtil.create_any();
		final cvEVMS_SetDimLvl dim_value = new cvEVMS_SetDimLvl();
		if (cvList[0].equalsIgnoreCase("0")) {
			dim_value.dimLevel = 0;
			final String mode = "A";
			final byte[] b = mode.getBytes();
			dim_value.dimMode = b[0];
		} else {
			dim_value.dimLevel = Short.parseShort(cvList[0]);
			final String mode = "M";
			final byte[] b = mode.getBytes();
			dim_value.dimMode = b[0];
		}
		cvEVMS_SetDimLvlHelper.insert(ctrl_value, dim_value);
		return ctrl_value;
	}

	private static org.omg.CORBA.Any getCV_LUS_SetDimLvl(final String[] cvList) {
		org.omg.CORBA.Any ctrl_value = CorbaUtil.create_any();
		final cvLUS_SetDimLvl dim_value = new cvLUS_SetDimLvl();
		if (cvList[0].equalsIgnoreCase("0")) {
			dim_value.dimLevel = 0;
			final String mode = "A";
			final byte[] b = mode.getBytes();
			dim_value.dimMode = b[0];
		} else {
			dim_value.dimLevel = Short.parseShort(cvList[0]);
			final String mode = "M";
			final byte[] b = mode.getBytes();
			dim_value.dimMode = b[0];
		}
		cvLUS_SetDimLvlHelper.insert(ctrl_value, dim_value);
		return ctrl_value;
	}
	
	//Zhenbiao added for SGT TS
	private static org.omg.CORBA.Any getCV_TS_SetDimLvl(final String[] cvList) {
		org.omg.CORBA.Any ctrl_value = CorbaUtil.create_any();
		final cvTSS_SetDimLvl dim_value = new cvTSS_SetDimLvl();
		if (cvList[0].equalsIgnoreCase("0")) {
			dim_value.dimLevel = 0;
			final String mode = "A";
			final byte[] b = mode.getBytes();
			dim_value.dimMode = b[0];
		} else {
			dim_value.dimLevel = Short.parseShort(cvList[0]);
			final String mode = "M";
			final byte[] b = mode.getBytes();
			dim_value.dimMode = b[0];
		}
		cvTSS_SetDimLvlHelper.insert(ctrl_value, dim_value);
		return ctrl_value;
	}

	private static org.omg.CORBA.Any getCV_AVMSMsgPageDataSeq(final String[] msgContent) {

		// msgContent [0:types][1:msgs][2:flashs]
		if (msgContent.length == 3) {
			final String[] msgTypes = msgContent[0].split(Constant.MESSAGE_PAGE_SEPERATOR);
			final String[] msgs = msgContent[1].split(Constant.MESSAGE_PAGE_SEPERATOR);
			final String[] flashs = msgContent[2].split(Constant.MESSAGE_PAGE_SEPERATOR);

			if (msgTypes.length == msgs.length && msgTypes.length == flashs.length) {
				AVMSMsgPageData[] pages = new AVMSMsgPageData[msgTypes.length];
				for (int i = 0; i < msgTypes.length; i++) {
					final AVMSMsgPageData pageData = new AVMSMsgPageData();
					pageData.msgType = msgTypes[i];
					pageData.msg = msgs[i];
					if ("0".equals(flashs[i])) {
						pageData.flashing = false;
					} else {
						pageData.flashing = true;
					}
					pageData.duration = STProperties.getVMSDuration();
					pages[i] = pageData;
				}
				final org.omg.CORBA.Any ctrl_value = CorbaUtil.create_any();
				AVMSMsgPageDataSeqHelper.insert(ctrl_value, pages);
				return ctrl_value;
			}
		}
		return null;
	}

	private static org.omg.CORBA.Any getCV_EVMSMsgPageDataSeq(final String[] msgContent) {

		// msgContent [0:types][1:msgs][2:flashs]
		if (msgContent.length == 3) {
			final String[] msgTypes = msgContent[0].split(Constant.MESSAGE_PAGE_SEPERATOR);
			final String[] msgs = msgContent[1].split(Constant.MESSAGE_PAGE_SEPERATOR);
			final String[] flashs = msgContent[2].split(Constant.MESSAGE_PAGE_SEPERATOR);

			if (msgTypes.length == msgs.length && msgTypes.length == flashs.length) {
				EVMSMsgPageData[] pages = new EVMSMsgPageData[msgTypes.length];
				for (int i = 0; i < msgTypes.length; i++) {
					final EVMSMsgPageData pageData = new EVMSMsgPageData();
					pageData.msgType = msgTypes[i];
					pageData.msg = msgs[i];
					if ("0".equals(flashs[i])) {
						pageData.flashing = false;
					} else {
						pageData.flashing = true;
					}
					pageData.duration = STProperties.getVMSDuration();
					pages[i] = pageData;
				}
				final org.omg.CORBA.Any ctrl_value = CorbaUtil.create_any();
				EVMSMsgPageDataSeqHelper.insert(ctrl_value, pages);
				return ctrl_value;
			}
		}
		return null;
	}

	private static org.omg.CORBA.Any getCV_TMDMsgPageDataSeq(final String[] msgContent) {

		// msgContent [0:types][1:msgs][2:flashs]
		if (msgContent.length == 3) {
			final String[] msgTypes = msgContent[0].split(Constant.MESSAGE_PAGE_SEPERATOR);
			final String[] msgs = msgContent[1].split(Constant.MESSAGE_PAGE_SEPERATOR);
			final String[] flashs = msgContent[2].split(Constant.MESSAGE_PAGE_SEPERATOR);

			if (msgTypes.length == msgs.length && msgTypes.length == flashs.length) {
				TMDMsgPageData[] pages = new TMDMsgPageData[msgTypes.length];
				for (int i = 0; i < msgTypes.length; i++) {
					final TMDMsgPageData pageData = new TMDMsgPageData();
					pageData.msgType = msgTypes[i];
					pageData.msg = msgs[i];
					if ("0".equals(flashs[i])) {
						pageData.flashing = false;
					} else {
						pageData.flashing = true;
					}
					pageData.duration = STProperties.getVMSDuration();
					pages[i] = pageData;
				}
				final org.omg.CORBA.Any ctrl_value = CorbaUtil.create_any();
				TMDMsgPageDataSeqHelper.insert(ctrl_value, pages);
				return ctrl_value;
			}
		}
		return null;
	}

	/**
	 * There are 4 channels, Format:MsgID,LoopInterval
	 * 
	 * @param list
	 * @return
	 */
	private static org.omg.CORBA.Any getCV_RBBI(final String[] list) {
		org.omg.CORBA.Any ctrl_value = CorbaUtil.create_any();
		final cvRBBI_PlayMsg rbbi = new cvRBBI_PlayMsg();

		final stRBBI_CurrMsg[] curList = new stRBBI_CurrMsg[4];
		try {
			final short msgID = Short.parseShort(list[0]);
			short loopInterval;
			if (list.length == 1)// Stop
			{
				loopInterval = 0;
			} else {
				loopInterval = Short.parseShort(list[1]);
			}

			final stRBBI_CurrMsg msg_1 = new stRBBI_CurrMsg();
			final stRBBI_CurrMsg msg_2 = new stRBBI_CurrMsg();
			final stRBBI_CurrMsg msg_3 = new stRBBI_CurrMsg();
			final stRBBI_CurrMsg msg_4 = new stRBBI_CurrMsg();

			msg_1.msgID = msgID;
			msg_1.channel = 1;
			msg_2.msgID = (short) (msgID + 1);
			msg_2.channel = 2;
			msg_3.msgID = (short) (msgID + 2);
			msg_3.channel = 3;
			msg_4.msgID = (short) (msgID + 3);
			msg_4.channel = 4;

			curList[0] = msg_1;
			curList[1] = msg_2;
			curList[2] = msg_3;
			curList[3] = msg_4;

			rbbi.msgs = curList;
			if (loopInterval > 0) {
				rbbi.loopMsg = 1;
			} else {
				rbbi.loopMsg = 0;
			}
			rbbi.loopInterval = loopInterval;
		} catch (final NumberFormatException e) {
			log.error("[EquipControlHelper] getCV_RBBI() exception!", e);
			ctrl_value = null;
		}

		final cvRBBI_PlayMsg[] rList = new cvRBBI_PlayMsg[1];
		rList[0] = rbbi;
		cvRBBI_PlayMsgSeqHelper.insert(ctrl_value, rList);

		return ctrl_value;
	}

	private static org.omg.CORBA.Any getCV_RBIW(final String[] list) {
		org.omg.CORBA.Any ctrl_value = CorbaUtil.create_any();
		final cvRBIW_PlayMsg rbbi = new cvRBIW_PlayMsg();

		final stRBIW_CurrMsg[] curList = new stRBIW_CurrMsg[1];
		try {

			final stRBIW_CurrMsg msg = new stRBIW_CurrMsg();

			msg.msgID = Short.parseShort(list[0]);
			msg.channel = Short.parseShort(list[1]);
			short loopInterval = 0;
			if (list.length == 3) {
				loopInterval = Short.parseShort(list[2]);
			}

			curList[0] = msg;

			rbbi.msgs = curList;
			if (loopInterval == 1) {
				rbbi.loopMsg = 1;
			} else {
				rbbi.loopMsg = 0;
			}
			rbbi.loopInterval = 0; //always be 0 for SGT and WVT
		} catch (final NumberFormatException e) {
			log.error("[EquipControlHelper] getCV_RBIW() exception!", e);
			ctrl_value = null;
		}

		final cvRBIW_PlayMsg[] rList = new cvRBIW_PlayMsg[1];
		rList[0] = rbbi;
		cvRBIW_PlayMsgSeqHelper.insert(ctrl_value, rList);

		return ctrl_value;
	}
	
	private static org.omg.CORBA.Any getCV_RBIS(final String[] list) {
		org.omg.CORBA.Any ctrl_value = CorbaUtil.create_any();
		final cvRBIS_PlayMsg rbbi = new cvRBIS_PlayMsg();

		final stRBIS_CurrMsg[] curList = new stRBIS_CurrMsg[1];
		try {

			final stRBIS_CurrMsg msg = new stRBIS_CurrMsg();

			msg.msgID = Short.parseShort(list[0]);
			msg.channel = Short.parseShort(list[1]);
			short loopInterval = 0;
			if (list.length == 3) {
				loopInterval = Short.parseShort(list[2]);
			}

			curList[0] = msg;

			rbbi.msgs = curList;
			if (loopInterval == 1) {
				rbbi.loopMsg = 1;
			} else {
				rbbi.loopMsg = 0;
			}
			rbbi.loopInterval = 0; //always 0 for SGT and WVT
		} catch (final NumberFormatException e) {
			log.error("[EquipControlHelper] getCV_RBIW() exception!", e);
			ctrl_value = null;
		}

		final cvRBIS_PlayMsg[] rList = new cvRBIS_PlayMsg[1];
		rList[0] = rbbi;
		cvRBIS_PlayMsgSeqHelper.insert(ctrl_value, rList);

		return ctrl_value;
	}

	/**
	 * To return a class ID for equipment there are no difference between ClassID and equipID
	 * 
	 * @param equipID
	 * @return
	 */
	public static String getClassID(final String equipID) {
		return equipID.split(Constant.EQUIP_ID_SEPERATOR)[0];
	}

	public static String getReadingEquipID(final String cmdCode, String equipID) {
		if (cmdCode.equalsIgnoreCase(Constant.CC_RES_CONT_RH) || cmdCode.equalsIgnoreCase(Constant.CC_RES_MAINT_RH)) {
			final String[] array = StringUtil.split(equipID, Constant.EQUIP_ID_SEPERATOR);
			equipID = array[0] + "H" + Constant.EQUIP_ID_SEPERATOR + array[1] + Constant.EQUIP_ID_SEPERATOR + array[2];
		}
		return equipID;
	}

	private static org.omg.CORBA.Any getCV_PLC(final String classID, final String command, final String tunnelID,
			final String[] cvList) {
		log.debug("Converting to binary string : " + classID + "," + command + "," + tunnelID + "," + cvList[0]);
		final org.omg.CORBA.Any ctrl_value = CorbaUtil.create_any();
		final int value = Integer.parseInt(cvList[0].toString());
		final String val = STUtil.convert2PLCValue(value,
				STProperties.getPLCControlValueType(classID, command, tunnelID));
		ctrl_value.insert_string(val);
		return ctrl_value;
	}
}