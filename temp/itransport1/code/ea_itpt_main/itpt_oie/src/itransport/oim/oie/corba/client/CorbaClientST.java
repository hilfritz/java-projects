package itransport.oim.oie.corba.client;

import org.apache.log4j.Logger;
import org.omg.CORBA.StringHolder;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;

import itransport.ST_VMS_Type;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.util.sys.System_ID;
import itransport.oim.stintf.corba.OI_ST_Interface;
import itransport.oim.stintf.corba.OI_ST_InterfaceHelper;
import itransportITPMS.LabelData;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: This is the CORBA client of ST interface.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003-2005
 * </p>
 * <p>
 * Company: STEE-InfoComm
 * </p>
 * 
 * @author Yang xiaobo
 * @version 1.0, 01 August 2006
 */

public class CorbaClientST {
	private static OI_ST_Interface _intf = null;
	private static boolean _ready = false;

	private static Logger log = Logger.getLogger(CorbaClientST.class);

	public static boolean isReady() {
		return _ready;
	}

	public static void setReady(boolean ready) {
		_ready = ready;
	}

	public static boolean init() {
		String fullname = null;
		try {
			NamingContextExt context = GlobalVars.getNamingContext();

			// we can also resolve the name in one step:
			fullname = Configs.getProjectContextName() + "/" + Configs.getSTContextName() + "/"
					+ Configs.getOI_STInterfaceName();
			log.info("Init CorbaClientST, fullname=" + fullname);

			NameComponent[] ns_fullname = context.to_name(fullname);
			org.omg.CORBA.Object obj = context.resolve(ns_fullname);

			_intf = OI_ST_InterfaceHelper.narrow(obj);
			_intf.OS_Ping();
			_ready = true;
			log.info("Init CorbaClientST success:" + fullname);
		} catch (Exception e) {
			_ready = false;
			ErrorHandling.CorbaClientInitError(System_ID.ST_INTERFACE, "Init CorbaClientST Failed, Try Again");
		}
		return _ready;
	}

	public static int OS_Ping() {
		if (!_ready) {
			log.error("OS_Ping(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			// from the return value we know if Short Tunnel is down
			int stlink = _intf.OS_Ping();
			log.debug("OS_Ping(), ret=" + stlink);

			if (stlink == GlobalVars.RETURN_SUCCESS) { // st interface link is
														// ok
				if (SystemStatusHandling.ST_Linkup()) {
					log.debug("OS_Ping(), ret=" + stlink + ", ST Linkup");

				}
				return GlobalVars.RETURN_SUCCESS;
			} else {
				if (SystemStatusHandling.ST_Linkdown()) {
					log.warn("OS_Ping(), ret=" + stlink + ", ST Down");
				}
				return GlobalVars.RETURN_FAILED;
			}
		} catch (Exception e) {
			ErrorHandling.STCorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static void OS_ShutDown() {
		log.info("OS_ShutDown() Start");
		// to shut down Short Tunnel Interface

		try {
			_intf.OS_ShutDown();
			log.info("OS_ShutDown() End");
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
		}
	}

	public static int OS_IR(itransport.T_ELS ir) {
		log.info("OS_IR(), ELSID=" + ir.ELSID + ", IR_ID=" + ir.IR_ID);
		if (!_ready) {
			log.error("OS_IR(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_IR(ir); // ret should be the ITPMS ID of IR
			// return logError("OS_IR", ret);
			if (ret <= 0) {
				log.warn("OS_IR() Error, ret=" + ret);
			} else {
				log.info("OS_IR() End, ret=" + ret);
			}
			return ret;

		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
		}
		return GlobalVars.RETURN_FAILED;

	}

	public static int OS_AP_Request(int stIncidentID, itransport.ActionPlan_STHolder ap) {

		log.info("OS_AP_Request(), stIncidentID=" + stIncidentID);
		if (!_ready) {
			log.error("OS_AP_Request(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_AP_Request(stIncidentID, ap);
			log.info("OS_AP_Request(), ap.PlanID=" + ap.value.PlanID);
			return logError("OS_AP_Request", ret);
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
		}
		return GlobalVars.RETURN_FAILED;

	}

	public static int OS_IR_Finished(int stIncidentID) {

		log.info("OS_IR_Finished(), stIncidentID=" + stIncidentID);
		if (!_ready) {
			log.error("OS_IR_Finished(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_IR_Finished(stIncidentID);
			return logError("OS_IR_Finished", ret);
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
		}
		return GlobalVars.RETURN_FAILED;

	}

	public static int OS_IR_GetList(itransport.T_ELS_SeqHolder T_ELS_Sequence) {

		log.info("OS_IR_GetList()");
		if (!_ready) {
			log.error("OS_IR_GetList(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_IR_GetList(T_ELS_Sequence);
			log.info("OS_IR_GetList(), T_ELS_Sequence.length=" + T_ELS_Sequence.value.length);
			return logError("OS_IR_GetList", ret);
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
		}
		return GlobalVars.RETURN_FAILED;

	}

	public static int OS_Remote_Control(String execID, String[] equipIDList, String[] cmdCodeList,
			String[] ctrlValueList, itransportITPMS.longSeqHolder retList) {

		log.info("OS_Remote_Control(), Command ID=" + execID + ", equipIDList.length=" + equipIDList.length
				+ ", cmdCodeList.length=" + cmdCodeList.length + ", ctrlValueList.length=" + ctrlValueList.length);
		if (!_ready) {
			log.error("OS_Remote_Control(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_Remote_Control(execID, equipIDList, cmdCodeList, ctrlValueList, retList);
			log.info("OS_Remote_Control() retList.length=" + retList.value.length);
			return logError("OS_Remote_Control", ret);
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
		}
		return GlobalVars.RETURN_FAILED;

	}

	public static int OS_PP_Insert(int FireMode, int DeactivationFlag, int InhibitionState, java.lang.String PPName,
			itransport.T_CMD[] cmdseq) {

		org.omg.CORBA.IntHolder stPPID = new org.omg.CORBA.IntHolder();
		log.info("OS_PP_Insert(), FireMode=" + FireMode + ", Deactive=" + DeactivationFlag + ", Inhibit="
				+ InhibitionState + ", PP Name=" + PPName + ", cmdseq=" + cmdseq.length);
		if (!_ready) {
			log.error("OS_PP_Insert(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_PP_Insert(FireMode, DeactivationFlag, InhibitionState, PPName, cmdseq, stPPID);

			// stPPID is PP id (>0) or oracle error code (<=0)

			if (ret == GlobalVars.RETURN_FAILED) {
				log.info("OS_PP_Insert Error, PP ID=" + stPPID.value);
				return GlobalVars.RETURN_FAILED;
			} else {
				log.info("OS_PP_Insert, PP ID=" + stPPID.value);
			}

			return stPPID.value;
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OS_PP_Update(int stPPID, int FireMode, int DeactivationFlag, int InhibitionState,
			java.lang.String PPName, itransport.T_CMD[] cmdseq) {
		log.info("OS_PP_Update(), FireMode=" + FireMode + ", Deactive=" + DeactivationFlag + ", Inhibit="
				+ InhibitionState + ", PP Name=" + PPName + ", cmdseq=" + cmdseq.length);
		if (!_ready) {
			log.error("OS_PP_Update(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_PP_Update(stPPID, FireMode, DeactivationFlag, InhibitionState, PPName, cmdseq);
			return logError("OS_PP_Update()", ret);
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OS_PP_Delete(int stPPID) {
		log.info("OS_PP_Delete(), stPPID=" + stPPID);
		if (!_ready) {
			log.error("OS_PP_Delete(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_PP_Delete(stPPID);
			return logError("OS_PP_Delete()", ret);
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OS_PP_GetList(itransport.T_SCN_SeqHolder scn_result) {
		log.info("OS_PP_GetList()");
		if (!_ready) {
			log.error("OS_PP_GetList(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_PP_GetList(scn_result);
			log.info("OS_PP_GetList(), scn_result.length=" + scn_result.value.length);
			return logError("OS_PP_GetList", ret);
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OS_VMSCate_Insert(short CategoryLabel, java.lang.String CategoryName) {
		log.info("OS_VMSCate_Insert(), Cat Label=" + CategoryLabel + ", Cate Name=" + CategoryName);
		if (!_ready) {
			log.error("OS_VMSCate_Insert(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_VMSCate_Insert(CategoryLabel, CategoryName);
			return logError("OS_VMSCate_Insert", ret);
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OS_VMSCate_Update(short CategoryLabel, java.lang.String CategoryName) {
		log.info("OS_VMSCate_Update(), Cat Label=" + CategoryLabel + ", Cate Name=" + CategoryName);
		if (!_ready) {
			log.error("OS_VMSCate_Update(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_VMSCate_Update(CategoryLabel, CategoryName);
			return logError("OS_VMSCate_Update", ret);
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OS_VMSCate_Delete(short CategoryLabel) {
		log.info("OS_VMSCate_Delete(), Cat Label=" + CategoryLabel);
		if (!_ready) {
			log.error("OS_VMSCate_Delete(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_VMSCate_Delete(CategoryLabel);
			return logError("OS_VMSCate_Delete", ret);
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OS_VMSLibrary_Update(ST_VMS_Type vmsType, short categoryID, short ewayCode,
			itransport.T_ST_VMS[] vmsSeq) {
		log.info("OS_VMSLibrary_Update(), Eway Code=" + ewayCode + ", Category ID=" + categoryID + ", vmsType="
				+ vmsType + ", vmsSeq.length=" + vmsSeq.length);
		if (!_ready) {
			log.error("OS_VMSLibrary_Update(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_VMSLibrary_Update(vmsType, categoryID, ewayCode, vmsSeq);
			return logError("OS_VMSLibrary_Update", ret);
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
		}
		return GlobalVars.RETURN_FAILED;

	}

	public static int OS_VMSLibrary_Get(ST_VMS_Type vmsType, short categoryID, short ewayCode,
			itransport.T_ST_VMS_SeqHolder vms_result) {
		log.info("OS_VMSLibrary_Get(), Eway Code=" + ewayCode + ", Category ID=" + categoryID + ", vmsType=" + vmsType);
		if (!_ready) {
			log.error("OS_VMSLibrary_Get(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_VMSLibrary_Get(vmsType, categoryID, ewayCode, vms_result);
			log.info("OS_VMSLibrary_Get(), vms_result.length=" + vms_result.value.length);
			return logError("OS_VMSLibrary_Get", ret);
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OS_VMSlibrary_GetUpdate_F2P() {

		log.info("OS_VMSlibrary_GetUpdate_F2P()");
		if (!_ready) {
			log.error("OS_VMSlibrary_GetUpdate_F2P(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_VMSlibrary_GetUpdate_F2P();
			return logError("OS_VMSlibrary_GetUpdate_F2P", ret);
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
		}
		return GlobalVars.RETURN_FAILED;

	}

	public static int OS_Tagging(String equipmentID, String mode) {
		log.info("OS_Tagging(), equipmentID=" + equipmentID + ", mode=" + mode);
		if (!_ready) {
			log.error("OS_Tagging(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_Tagging(equipmentID, mode);
			return logError("OS_Tagging", ret);
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
		}
		return GlobalVars.RETURN_FAILED;

	}

	public static int OS_Traffic_Alert_Ack(String alertID) {

		log.info("OS_Tech_Alert_Ack(), alertID=" + alertID);
		if (!_ready) {
			log.error("OS_Tech_Alert_Ack(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			int ret = _intf.OS_Traffic_Alert_Ack(alertID);
			return logError("OS_Tech_Alert_Ack", ret);
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OS_Tech_Alarm_Ack(String equipmentID, String failureClass, String alarmCode) {
		log.info("OS_Tech_Alarm_Ack(), equipmentID=" + equipmentID + ", failureClass=" + failureClass + ", alarmCode="
				+ alarmCode);
		if (!_ready) {
			log.error("OS_Tech_Alarm_Ack(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_Tech_Alarm_Ack(equipmentID, failureClass, alarmCode);
			return logError("OS_Tech_Alarm_Ack", ret);
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
		}
		return GlobalVars.RETURN_FAILED;

	}

	public static int OS_Reading_Alarm_Ack(String equipmentID, String failureClass, String alarmCode) {

		log.info("OS_Reading_Alarm_Ack() Start, equipmentID=" + equipmentID + ", failureClass=" + failureClass
				+ ", alarmCode=" + alarmCode);
		if (!_ready) {
			log.error("OS_Reading_Alarm_Ack(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			int ret = _intf.OS_Reading_Alarm_Ack(equipmentID, failureClass, alarmCode);
			log.info("OS_Reading_Alarm_Ack() End, ret=" + equipmentID);
			return ret;

		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}

	}

	public static int OS_IR_Label_Update(short labelCategory, LabelData[] data) {
		log.info("OS_IR_Label_Update() Start, Category=" + labelCategory + ", Data Len=" + data.length);
		if (!_ready) {
			log.error("OS_IR_Label_Update(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_IR_Label_Update(labelCategory, data);
			log.info("OS_IR_Label_Update() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}

	}

	public static int OS_LoadBitMap(ST_VMS_Type vmsType, short slotID, byte[] bitMap) {
		log.info("OS_LoadBitMap() Start, SlotID =" + slotID + ", Data Len=" + bitMap.length);
		if (!_ready) {
			log.error("OS_LoadBitMap(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_LoadBitMap(vmsType, slotID, bitMap);
			log.info("OS_LoadBitMap() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}

	}

	public static int OS_SystemSettings_Get(String settingName, StringHolder settingValue) {
		log.info("OS_SystemSettings_Get() Start, settingName=" + settingName);
		if (!_ready) {
			log.error("OS_SystemSettings_Get(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_SystemSettings_Get(settingName, settingValue);
			log.info("OS_SystemSettings_Get() ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}

	}

	public static int OS_SystemSettings_Set(String settingName, String settingValue) {
		log.info("OS_SystemSettings_Set() Start, settingName=" + settingName + ", settingValue=" + settingValue);
		if (!_ready) {
			log.error("OS_SystemSettings_Set(), CorbaClientST not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OS_SystemSettings_Set(settingName, settingValue);
			log.info("OS_SystemSettings_Set() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.STCorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}

	}

	public static int logError(String name, int ret) {
		if (ret != 0) {
			String msg = name + "() Failed, ret=" + ret;
			log.error(msg);
			return GlobalVars.RETURN_FAILED;
		} else {
			String msg = name + "() End, ret=" + ret;
			log.info(msg);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

}
