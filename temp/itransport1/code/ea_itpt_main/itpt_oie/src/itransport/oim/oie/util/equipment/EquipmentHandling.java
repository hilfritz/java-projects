package itransport.oim.oie.util.equipment;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

import org.apache.log4j.Logger;
import org.omg.CORBA.Any;

import itransport.*;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.his.DB_His_CMS_Info;
import itransport.oim.oie.db.ope.DB_Ctrl_RT_Pending;
import itransport.oim.oie.db.ope.DB_EAC_Sys_Health_Mapping;
import itransport.oim.oie.db.ope.DB_EAEquipment;
import itransport.oim.oie.db.ope.DB_Equipment;
import itransport.oim.oie.db.ope.DB_Health_Status;
import itransport.oim.oie.db.ope.DB_ItptEquipment;
import itransport.oim.oie.intf.ea.EAVMSMsgHandling;
import itransport.oim.oie.intf.ea.EA_Equip_Status_Buffer;
import itransport.oim.oie.intf.emas.EMAS_VMS_Handling;
import itransport.oim.oie.rtattr.RTAttributeMonitoringData;
import itransport.oim.oie.rtattr.RTAttribute_OPE_Buffer;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.TaggingHandling;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.vms.EaVmsHandling;
import itransport.oim.oie.vms.VmsHandling;
import itransportEA.CMSInfoData;
import itransportEA.EquipStatusData;
import itransportEA.VMSMsgData;

/**
 * <p>
 * Title: EquipmentHandling
 * </p>
 * <p>
 * Description: Handles Equipment & Map requests
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew Keong
 * @version 1.0, 10 Jun 2003 Modified by Chen Gang, added getTaggedEqtList() and
 *          replaced all hardcoded number with constants defined in class
 *          TaggingHandling--Mar. 03, 2004
 */

public class EquipmentHandling {
	private static Logger log = Logger.getLogger(EquipmentHandling.class);

	public static final String RVMS_STATUS_CODE_VMS = "rvmsMsg";
	public static final String RVMS_STATUS_CODE_STATUS = "vmsStat";
	public static final String RVMS_STATUS_CODE_DIM_MODE = "dimMode";
	public static final String RVMS_STATUS_CODE_DIM_LEVEL = "dimLevel";

	public static final String CVMS_STATUS_CODE_VMS = "cvmsMsg";
	public static final String CVMS_STATUS_CODE_STATUS = "vmsStat";
	public static final String CVMS_STATUS_CODE_DIM_MODE = "dimMode";
	public static final String CVMS_STATUS_CODE_DIM_LEVEL = "dimLevel";

	public static final String VMS1_STATUS_CODE_VMS = "vms1DispMsg";
	public static final String VMS1_STATUS_CODE_STATUS = "vms1Stat";
	public static final String VMS1_STATUS_CODE_DIM_MODE = "dimMode";
	public static final String VMS1_STATUS_CODE_BRIGHT_LEVEL = "brightLevel";

	public static final String VMS2_STATUS_CODE_VMS = "vms2DispMsg";
	public static final String VMS2_STATUS_CODE_STATUS = "vms2Stat";
	public static final String VMS2_STATUS_CODE_DIM_MODE = "dimMode";
	public static final String VMS2_STATUS_CODE_BRIGHT_LEVEL = "brightLevel";

	// private static EA_Equip_Status_Buffer _buffer = new
	// EA_Equip_Status_Buffer();

	/**
	 * Gets the tagging status from TaggingHandling
	 * 
	 * @param equipID The Equipment ID
	 * @return Short value of 1, 2 or 3
	 */
	// private static short getTagging(String equipID) {
	// Equip_Tagging data=TaggingHandling.getTag(equipID);
	// return data.tagging;
	// } // end getTagging()

	// getTaggedEqtList to get all tagged status list with their id and
	// name--Added by Chen Gang, Mar. 03, 2004
	public static EMASEqtInfoStruct[] getTaggedEqtList() {
		String[] tagged_eqt__id_list = TaggingHandling.getTaggedEqtIDList();
		List<EMASEqtInfoStruct> list = new LinkedList<EMASEqtInfoStruct>();
		for (int i = 0; i < tagged_eqt__id_list.length; i++) {
			try {
				log.debug("getTaggedEqtList: " + tagged_eqt__id_list[i]);

				EMASEqtInfoStruct info = null;

				String classIDEA = EquipmentClassifier.getClassID_EA(tagged_eqt__id_list[i]);
				String tableNameEA = EquipmentClassifier.getTableNameFromClassID_EA(classIDEA);

				log.debug("classIDEA: " + classIDEA + "--tableNameEA: " + tableNameEA);

				String classIDST = EquipmentClassifier.getClassID_ST(tagged_eqt__id_list[i]);
				String tableNameST = EquipmentClassifier.getTableNameFromClassID_ST(classIDST);

				log.debug("classIDST: " + classIDST + "--tableNameST: " + tableNameST);

				String classIDEMAS = EquipmentClassifier.getClassID(tagged_eqt__id_list[i]);
				String tableNameEMAS = EquipmentClassifier.getTableNameFromClassID(classIDEMAS);

				log.debug("classIDEMAS: " + classIDEMAS + "--tableNameEMAS: " + tableNameEMAS);

				if (tableNameEA != "") {
					info = DB_Equipment.getEqtInfo(tagged_eqt__id_list[i], tableNameEA);
				} else if (tableNameST != "") {
					info = DB_Equipment.getEqtInfo(tagged_eqt__id_list[i], tableNameST);
				} else if (tableNameEMAS != "") {
					info = DB_Equipment.getEqtInfo(tagged_eqt__id_list[i], tableNameEMAS);
				}

				if (info != null) {
					list.add(info);
				}

			} catch (SQLException e) {
				ErrorHandling.DBError(e);
			} // try
		} // for
		return list.toArray(new EMASEqtInfoStruct[0]);
	}

	// all if.. else in next function seems useless at all--commented by Chen
	// Gang, Mar. 03, 2004
	public static EMASEqtInfoStruct[] getEqtList(String classID) {
		log.debug("EquipmentHandling.getEqtList(" + classID + ") START");
		EMASEqtInfoStruct[] returnStruct = null;

		try {

			if (classID.equals(EquipmentClassifier.EQT_TYPE_TTD)) { // TTD
				log.debug("  ClassID [" + classID + "]is <TTD>");
				returnStruct = DB_Equipment.getEqtList(EquipmentClassifier.EQT_TYPE_TTD_EWAY);
			} else if (classID.equals("FLS") || classID.equals("MAT") || classID.equals("MAC") || classID.equals("IMS")
					|| classID.equals("EFW")) {
				String[] eqt = DB_Health_Status.getEqtID(classID.toLowerCase());
				returnStruct = new EMASEqtInfoStruct[eqt.length];
				for (int i = 0; i < eqt.length; i++) {
					returnStruct[i] = new EMASEqtInfoStruct(eqt[i], "", (short) 0, "", (byte) 0, (byte) 0, (float) 0.0,
							(byte) 0); // zone id
				}
			} else {
				returnStruct = DB_Equipment.getEqtList(classID);
			}

		} catch (Exception e) {
			ErrorHandling.DBError(e);
			returnStruct = null;
		}
		log.debug("EquipmentHandling.getEqtList(" + classID + ") END; list length = " + returnStruct.length);
		return returnStruct;
	}

	public static EAEqt_Status[] getStatusList() {
		log.debug("EquipmentHandling.getStatusList from buffer...");
		return EA_Equip_Status_Buffer.getStatusList();
	}

	/**
	 * For IW Equipment Control Page
	 * 
	 * @param classID
	 * @return
	 */
	public static EAEqtInfoStruct[] getEAEqtList(String classID) {
		log.debug("EquipmentHandling.getEAEqtList(" + classID + ") START");
		EAEqtInfoStruct[] returnStruct = null;

		try {
			if (classID.equals(EquipmentClassifier.EA_EQT_TYPE_CVMS)
					|| classID.equals(EquipmentClassifier.EA_EQT_TYPE_RVMS)) {
				log.debug("  ClassID [" + classID + "]");
				returnStruct = DB_EAEquipment.getEAEqptList(classID);
			} else if (EquipmentClassifier.isEAEquipment(classID)) {
				returnStruct = DB_EAEquipment.getOtherEAEquipment(classID);
			} else {
				log.debug("  ClassID [" + classID + "]is not defined EA Equipment List");
			}

			if (returnStruct != null) {
				log.debug("EquipmentHandling.getEAEqtList size(" + returnStruct.length + ") END");
			}

		} catch (Exception e) {
			ErrorHandling.DBError(e);
			returnStruct = null;
		}
		log.debug("EquipmentHandling.getEAEqtList(" + classID + ") END");
		return returnStruct;
	}

	/**
	 * For IW Equipment Control Page
	 * 
	 * @param classID
	 * @return
	 */
	public static PGSEqtInfoStruct[] getPGSEqtList(String classID) {
		log.debug("EquipmentHandling.getPGSEqtList(" + classID + ") START");
		PGSEqtInfoStruct[] returnStruct = null;

		try {
			if (classID.equals(EquipmentClassifier.PGS_EQT_TYPE_VMS1)
					|| classID.equals(EquipmentClassifier.PGS_EQT_TYPE_VMS2)) {
				returnStruct = DB_EAEquipment.getPGSEqptList(classID);
			} else if (EquipmentClassifier.isPGSEquipment(classID)) {
				returnStruct = DB_EAEquipment.getOtherPGSEquipment(classID);
			} else {
				log.debug("  ClassID [" + classID + "]is not defined PGS Equipment List");
			}

		} catch (Exception e) {
			ErrorHandling.DBError(e);
			returnStruct = null;
		}
		log.debug("EquipmentHandling.getPGSEqtList(" + classID + ") END");
		return returnStruct;
	}

	// public static Any getEqtList_EA(String equipID) {
	//
	// log.debug("EquipmentHandling.getEqtList_EA(" + equipID + ") START");
	// Any returnStruct = GlobalVars.createCorbaAny();
	// String classID = EquipmentClassifier.getClassID_EA(equipID);
	//
	//
	// if(EquipmentClassifier.isEAVMSEquipment(classID) ||
	// EquipmentClassifier.isPGSVMSEquipment(classID))
	// {
	// log.debug("EquipmentHandling.getEqtList_EA getVMS Equipment.(" + equipID
	// + ") Requesting VMS Message");
	// itransportEA.VMSMsgDataHolder msg = new itransportEA.VMSMsgDataHolder();
	// CorbaClientEA.OI_EA_VMSMessage_Get(classID, equipID, msg);
	// log.debug("EquipmentHandling.getEqtList_EA getVMS Equipment =" +
	// returnStruct.toString());
	// returnStruct = convertVMSMessage(classID, equipID, msg.value);
	// if(returnStruct!=null)
	// log.debug(returnStruct.toString());
	// }
	//
	//
	// itransportEA.EquipStatusDataSeqHolder statusList = new
	// itransportEA.EquipStatusDataSeqHolder();
	// CorbaClientEA.OI_EA_Equip_Status_Poll(GlobalVars.ITS_EA,
	// equipID,statusList);
	// log.debug("EquipmentHandling.getEqtList_EA getVMS Equipment =" +
	// returnStruct.toString());
	// returnStruct = processEqtStatus_EA(statusList.value);
	// log.debug("EquipmentHandling.getEqtList_EA END. Status = "
	// +returnStruct.toString() );
	//
	// return returnStruct;
	// }

	public static void processVMSMessageUpdate(VMSMsgData[] vmsMsgDataList) {
		log.debug("EquipmentHandling.processVMSMessageUpdate START " + vmsMsgDataList.length);

		Vector<String> vtr_cvms = new Vector<String>();
		Vector<String> vtr_rvms = new Vector<String>();
		Vector<String> vtr_vms1 = new Vector<String>();
		Vector<String> vtr_vms2 = new Vector<String>();

		long dateTime = new Date().getTime();
		ArrayList<FgVmsBitmap> bitmaps = new ArrayList<FgVmsBitmap>();

		for (VMSMsgData data : vmsMsgDataList) {

			log.debug(
					"EquipmentHandling.processVMSMessageUpdate. Type: " + data.equipType + ", equipID=" + data.equipID);

			FgVmsBitmap bitmap = new FgVmsBitmap();
			bitmap.dateTime = dateTime;
			bitmap.systemId = "EA";
			bitmap.roadName = EaVmsHandling.getVmsRoadName(data.equipID);
			bitmap.equipId = data.equipID;

			EAVMSMsgHandling.convertVMSMessage(data.equipType, data.equipID, data, bitmap);

			bitmaps.add(bitmap);

			if (EquipmentClassifier.isRVMSEquipment(data.equipID))
				vtr_rvms.add(data.equipID);
			if (EquipmentClassifier.isCVMSEquipment(data.equipID))
				vtr_cvms.add(data.equipID);
			if (EquipmentClassifier.isVMS1Equipment(data.equipID))
				vtr_vms1.add(data.equipID);
			if (EquipmentClassifier.isVMS2Equipment(data.equipID))
				vtr_vms2.add(data.equipID);
		}

		VmsHandling.sendVmsBitmapsToDEM(bitmaps);

		if (vtr_rvms.size() > 0) {
			RVMS_Detail[] rvms_list = new RVMS_Detail[vtr_rvms.size()];

			log.debug("EquipmentHandling.processVMSMessageUpdate RVMS list=" + vtr_rvms.size());
			for (int i = 0; i < vtr_rvms.size(); i++) {

				rvms_list[i] = new RVMS_Detail();
				rvms_list[i].equipId = vtr_rvms.get(i);

				RVMS_Status status = EA_Equip_Status_Buffer.getRVMSStatus(vtr_rvms.get(i));
				rvms_list[i].message = status;

				if (rvms_list[i].message == null) {
					log.debug("EquipmentHandling.processVMSMessageUpdate RVMS ERROR. Item [" + i + "]is null");
				}
			}
			CorbaEventChannel.sendEA_RVMS_MsgUpdate(rvms_list);
		}

		if (vtr_cvms.size() > 0) {
			CVMS_Detail[] cvms_list = new CVMS_Detail[vtr_cvms.size()];

			log.debug("EquipmentHandling.processVMSMessageUpdate CVMS list=" + vtr_cvms.size());
			for (int i = 0; i < vtr_cvms.size(); i++) {

				cvms_list[i] = new CVMS_Detail();
				cvms_list[i].equipId = vtr_cvms.get(i);

				CVMS_Status status = EA_Equip_Status_Buffer.getCVMSStatus(vtr_cvms.get(i));
				cvms_list[i].message = status;

				if (cvms_list[i].message == null) {
					log.debug("EquipmentHandling.processVMSMessageUpdate CVMS ERROR. Item [" + i + "]is null");
				}
			}
			CorbaEventChannel.sendEA_CVMS_MsgUpdate(cvms_list);
		}

		if (vtr_vms1.size() > 0) {
			VMS1_Detail[] vms1_list = new VMS1_Detail[vtr_vms1.size()];

			log.debug("EquipmentHandling.processVMSMessageUpdate VMS1 list=" + vtr_vms1.size());
			for (int i = 0; i < vtr_vms1.size(); i++) {

				vms1_list[i] = new VMS1_Detail();
				vms1_list[i].equipId = vtr_vms1.get(i);

				VMS1_Status status = EA_Equip_Status_Buffer.getVMS1Status(vtr_vms1.get(i));
				vms1_list[i].message = status;

				if (vms1_list[i].message == null) {
					log.debug("EquipmentHandling.processVMSMessageUpdate VMS1 ERROR. Item [" + i + "]is null");
				}
			}
			CorbaEventChannel.sendEA_VMS1_MsgUpdate(vms1_list);
		}

		if (vtr_vms2.size() > 0) {
			VMS2_Detail[] vms2_list = new VMS2_Detail[vtr_vms2.size()];

			log.debug("EquipmentHandling.processVMSMessageUpdate VMS2 list=" + vtr_vms2.size());
			for (int i = 0; i < vtr_vms2.size(); i++) {

				vms2_list[i] = new VMS2_Detail();
				vms2_list[i].equipId = vtr_vms2.get(i);

				VMS2_Status status = EA_Equip_Status_Buffer.getVMS2Status(vtr_vms2.get(i));
				vms2_list[i].message = status;

				if (vms2_list[i].message == null) {
					log.debug("EquipmentHandling.processVMSMessageUpdate VMS2 ERROR. Item [" + i + "]is null");
				}
			}
			CorbaEventChannel.sendEA_VMS2_MsgUpdate(vms2_list);
		}

		// if(vtr_cvms.size()>0)
		// {
		// CVMS_Status[] cvms_list = new CVMS_Status[vtr_cvms.size()];
		//
		// log.debug("EquipmentHandling.processVMSMessageUpdate CVMS list=" +
		// vtr_cvms.size());
		// for(int i=0; i<vtr_cvms.size(); i++)
		// {
		// cvms_list[i] =
		// EA_Equip_Status_Buffer.getCVMSStatus((String)vtr_cvms.get(i));
		//
		// if(cvms_list[i]==null)
		// {
		// log.debug("EquipmentHandling.processVMSMessageUpdate CVMS ERROR. Item ["
		// +i+"]is null");
		// }
		// }
		// }
		//
		// if(vtr_rvms.size()>0)
		// {
		// RVMS_Status[] rvms_list = new RVMS_Status[vtr_rvms.size()];
		//
		// log.debug("EquipmentHandling.processVMSMessageUpdate RVMS list=" +
		// vtr_rvms.size());
		// for(int i=0; i<vtr_rvms.size(); i++)
		// {
		// rvms_list[i] =
		// EA_Equip_Status_Buffer.getRVMSStatus((String)vtr_rvms.get(i));
		//
		// if(rvms_list[i]==null)
		// {
		// log.debug("EquipmentHandling.processVMSMessageUpdate ERROR. Item ["
		// +i+"]is null");
		// }
		// }
		// }
		log.debug("EquipmentHandling.processVMSMessageUpdate END");
	}

	// public static void sendVMSMessageToIWList(String equipType, String
	// equipmentID)
	// {
	// log.debug("EquipmentHandling.sendVMSMessageToIW START,equipmentID =" +
	// equipmentID + ", equipType=" +equipType);
	// if(equipType.equals("CVMS"))
	// {
	// CVMS_Detail[] list = new CVMS_Status[1];
	// list[0] = EA_Equip_Status_Buffer.getCVMSStatus(equipmentID);
	//
	// if(list[0]!=null)
	// CorbaEventChannel.sendEA_CVMS_MsgUpdate(list);
	// else
	// log.debug("EquipmentHandling.sendVMSMessageToIW: No CVMS Message found");
	// }
	// else if(equipType.equals("RVMS"))
	// {
	// RVMS_Status[] list = new RVMS_Status[1];
	// list[0] = EA_Equip_Status_Buffer.getRVMSStatus(equipmentID);
	//
	// if(list[0]!=null)
	// CorbaEventChannel.sendEA_RVMS_MsgUpdate(list);
	// else
	// log.debug("EquipmentHandling.sendVMSMessageToIW: No RVMS Message found");
	// }
	// else if(equipType.equals("VMS1"))
	// {
	// VMS1_Status[] list = new VMS1_Status[1];
	// list[0] = EA_Equip_Status_Buffer.getVMS1Status(equipmentID);
	//
	// if(list[0]!=null)
	// CorbaEventChannel.sendEA_VMS1_MsgUpdate(list);
	// else
	// log.debug("EquipmentHandling.sendVMSMessageToIW: No VMS1 Message found");
	// }
	// else if(equipType.equals("VMS2"))
	// {
	// VMS2_Status[] list = new VMS2_Status[1];
	// list[0] = EA_Equip_Status_Buffer.getVMS2Status(equipmentID);
	//
	// if(list[0]!=null)
	// CorbaEventChannel.sendEA_VMS2_MsgUpdate(list);
	// else
	// log.debug("EquipmentHandling.sendVMSMessageToIW: No VMS2 Message found");
	// }
	// }

	public static void sendVMSMessageToIW(String equipType, String equipmentID) {
		log.debug(
				"EquipmentHandling.sendVMSMessageToIW START,equipmentID =" + equipmentID + ", equipType=" + equipType);
		if (equipType.equals("CVMS")) {
			CVMS_Detail[] list = new CVMS_Detail[1];
			list[0] = new CVMS_Detail();

			list[0].equipId = equipmentID;
			CVMS_Status status = EA_Equip_Status_Buffer.getCVMSStatus(equipmentID);
			list[0].message = status;

			if (list[0] != null)
				CorbaEventChannel.sendEA_CVMS_MsgUpdate(list);
			else
				log.debug("EquipmentHandling.sendVMSMessageToIW: No CVMS Message found");
		} else if (equipType.equals("RVMS")) {
			RVMS_Detail[] list = new RVMS_Detail[1];
			list[0] = new RVMS_Detail();

			list[0].equipId = equipmentID;
			RVMS_Status status = EA_Equip_Status_Buffer.getRVMSStatus(equipmentID);
			list[0].message = status;

			if (list[0] != null)
				CorbaEventChannel.sendEA_RVMS_MsgUpdate(list);
			else
				log.debug("EquipmentHandling.sendVMSMessageToIW: No RVMS Message found");
		} else if (equipType.equals("VMS1")) {
			VMS1_Detail[] list = new VMS1_Detail[1];
			list[0] = new VMS1_Detail();

			list[0].equipId = equipmentID;
			VMS1_Status status = EA_Equip_Status_Buffer.getVMS1Status(equipmentID);
			list[0].message = status;

			if (list[0] != null)
				CorbaEventChannel.sendEA_VMS1_MsgUpdate(list);
			else
				log.debug("EquipmentHandling.sendVMSMessageToIW: No VMS1 Message found");
		} else if (equipType.equals("VMS2")) {
			VMS2_Detail[] list = new VMS2_Detail[1];
			list[0] = new VMS2_Detail();

			list[0].equipId = equipmentID;
			VMS2_Status status = EA_Equip_Status_Buffer.getVMS2Status(equipmentID);
			list[0].message = status;

			if (list[0] != null)
				CorbaEventChannel.sendEA_VMS2_MsgUpdate(list);
			else
				log.debug("EquipmentHandling.sendVMSMessageToIW: No VMS2 Message found");
		}
	}

	public static EMASEqtInfoStruct[] getEqtList_ST(String classID) {
		log.debug("EquipmentHandling.getSTEqtList(" + classID + ") START");
		EMASEqtInfoStruct[] returnStruct = null;

		try {
			returnStruct = DB_Equipment.getEqtList_ST(classID);

		} catch (Exception e) {
			ErrorHandling.DBError(e);
			returnStruct = null;
		}
		log.debug("EquipmentHandling.getEqtList_ST(" + classID + ") END");
		return returnStruct;
	}

	private static boolean isJEyeEquipment(String equipID) {
		// eg for jeye equipment id: avptz_103456
		return (equipID.startsWith("avptz_10") && equipID.length() == 12);
	}

	private static boolean isKPEEquipment(String equipID) {
		// eg for kpe equipment id
		return equipID.startsWith("CCTC_");
	}

	private static PTZ_Status getJEyeLockStatus(String equipID) {
		// read from table ptz_camera_locking
		try {
			PTZ_Status ret = DB_Equipment.getJEyeLockStatus(equipID);
			return ret;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return null;
		}
	}

	// end--------------new added by Chen Gang, Oct. 31, 2003

	// added for KPE Sep. 30, 2005, Chen Gang
	private static PTZ_Status getKPEStatus(String equipID) {
		try {
			PTZ_Status ret = DB_Equipment.getKPEStatus(equipID);
			return ret;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return null;
		}
	}

	// added for KPE Sep. 30, 2005, End

	public static Any getEqtStatus(String equipID) {
		log.debug("EquipmentHandling.getEqtStatus() START");
		Any returnStruct = GlobalVars.createCorbaAny();

		// new added by Chen Gang for JEye equipment, Oct. 31, 2003
		if (isJEyeEquipment(equipID)) {
			PTZ_Status ret = getJEyeLockStatus(equipID);
			if (ret != null) {
				PTZ_StatusHelper.insert(returnStruct, ret);
			}
			return returnStruct;
		}
		// end----new added by Chen Gang, Oct. 31, 2003
		// added for KPE, Sep. 30, 2005, Chen Gang
		else if (isKPEEquipment(equipID)) {
			PTZ_Status ret = getKPEStatus(equipID);
			if (ret != null) {
				PTZ_StatusHelper.insert(returnStruct, ret);
			}
			return returnStruct;
		}
		// added for KPE, Sep. 30, 2005, End

		String classID = EquipmentClassifier.getClassID(equipID);
		try {
			if (classID.equals(EquipmentClassifier.EQT_TYPE_SOS)) { // SOS
				SOS_Status struct = DB_Equipment.getStatusSOS(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				SOS_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_VMS)) { // TID
				TID_Status struct = DB_Equipment.getStatusTID(equipID);
				// new added two lines
				if (struct.stat.equals("4")) {
					struct.stat = "2";
				}
				TID_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_ASI)) { // TSD
				TSD_Status struct = DB_Equipment.getStatusTSD(equipID);
				if (struct.stat.equals("4")) {
					struct.stat = "2";
				}
				TSD_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_TTD)) { // TTD
				TTD_Status struct = DB_Equipment.getStatusTTD(equipID);
				// new added two lines
				if (struct.stat.equals("4")) {
					struct.stat = "2";
				}
				TTD_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_TED)) { // TED
				TED_Status struct = DB_Equipment.getStatusTED(equipID);
				// new added two lines
				if (struct.stat.equals("4")) {
					struct.stat = "2";
				}
				TED_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_TMD)) { // TMD
				TMD_Status struct = DB_Equipment.getStatusTMD(equipID);
				// new added two lines
				if (struct.stat.equals("4")) {
					struct.stat = "2";
				}
				TMD_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_FIR)) { // FIR--Added
																			// Feb.
																			// 28,
																			// 2004,
																			// CG
				FireAlarmSys_Status struct = DB_Equipment.getStatusFIR(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				FireAlarmSys_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_COM)) { // COM--Added
																			// Feb.
																			// 28,
																			// 2004,
																			// CG
				PmcsComms_Status struct = DB_Equipment.getStatusCOM(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				PmcsComms_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_LUS)) { // LUS
				LUS_Status struct = DB_Equipment.getStatusLUS(equipID);
				LUS_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_WCS)) { // WCS
				WCS_Status struct = DB_Equipment.getStatusWCS(equipID);
				WCS_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_VTR)) { // VTR
				VTR_Status struct = DB_Equipment.getStatusVTR(equipID);
				VTR_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_DET)) { // DET
				DET_Status struct = DB_Equipment.getStatusDET(equipID);
				DET_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_PTZ)) { // PTZ
				PTZ_Status struct = DB_Equipment.getStatusPTZ(equipID);
				PTZ_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_WEB)) { // PTZ
				PTZ_Status struct = DB_Equipment.getStatusPTZ(equipID);
				PTZ_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_TMS)) { // TMS
				TMS_Status struct = DB_Equipment.getStatusTMS(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				TMS_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_DWS)) { // DWS
				DWS_Status struct = DB_Equipment.getStatusDWS(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				DWS_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_CLS)) { // CLS
				CLS_Status struct = DB_Equipment.getStatusCLS(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				CLS_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_TMP)) { // TMP
				TMP_Status struct = DB_Equipment.getStatusTMP(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				TMP_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_DWP)) { // DWP
				DWP_Status struct = DB_Equipment.getStatusDWP(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				DWP_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_CLP)) { // CLP
				CLP_Status struct = DB_Equipment.getStatusCLP(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				CLP_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_JFA)) { // JFA
				JFA_Status struct = DB_Equipment.getStatusJFA(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				JFA_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_TSF)) { // TSF
				TSF_Status struct = DB_Equipment.getStatusTSF(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				TSF_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_TBF)) { // TBF
				TBF_Status struct = DB_Equipment.getStatusTBF(equipID);
				TBF_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_VIS)) { // VIS
				VIS_Status struct = DB_Equipment.getStatusVIS(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				VIS_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_ANE)) { // ANE
				ANE_Status struct = DB_Equipment.getStatusANE(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				ANE_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_COE)) { // COE
				COE_Status struct = DB_Equipment.getStatusCOE(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				COE_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_COT)) { // COT
				COT_Status struct = DB_Equipment.getStatusCOT(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				COT_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_AIR)) { // AIR
				AIR_Status struct = DB_Equipment.getStatusAIR(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				AIR_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_RTP)) { // RTP
				RTP_Status struct = DB_Equipment.getStatusRTP(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				RTP_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_FPP)) { // FPP
				FPP_Status struct = DB_Equipment.getStatusFPP(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				FPP_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_FPE)) { // FPE
				FPE_Status struct = DB_Equipment.getStatusFPE(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				FPE_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_PHO)) { // PHO
				PHO_Status struct = DB_Equipment.getStatusPHO(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				PHO_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_BSW)) { // BSW
				BSW_Status struct = DB_Equipment.getStatusBSW(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				BSW_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_BLG)) { // BLG
				BLG_Status struct = DB_Equipment.getStatusBLG(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				BLG_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_LPA)) { // LPA
				LPA_Status struct = DB_Equipment.getStatusLPA(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				LPA_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_LLN)) { // LLN
				LLN_Status struct = DB_Equipment.getStatusLLN(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				LLN_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_LLS)) { // LLS
				LLS_Status struct = DB_Equipment.getStatusLLS(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				LLS_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_LSW)) { // LSW
				LSW_Status struct = DB_Equipment.getStatusLSW(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				LSW_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_VDO)) { // VDO
				VDO_Status struct = DB_Equipment.getStatusVDO(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				VDO_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_PDO)) { // PDO
				PDO_Status struct = DB_Equipment.getStatusPDO(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				PDO_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_BRE)) { // BRE
				BRE_Status struct = DB_Equipment.getStatusBRE(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				BRE_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_STA)) { // STA
				STA_Status struct = DB_Equipment.getStatusSTA(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				STA_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_PFA)) { // PFA
				PFA_Status struct = DB_Equipment.getStatusPFA(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				PFA_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_NFA)) { // NFA
				NFA_Status struct = DB_Equipment.getStatusNFA(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				NFA_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_HIV)) { // HIV
				HIV_Status struct = DB_Equipment.getStatusHIV(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				HIV_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_HIC)) { // HIC
				HIC_Status struct = DB_Equipment.getStatusHIC(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				HIC_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_HIP)) { // HIP
				HIP_Status struct = DB_Equipment.getStatusHIP(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				HIP_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_HVB)) { // HVB
				HVB_Status struct = DB_Equipment.getStatusHVB(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				HVB_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_HVO)) { // HVO
				HVO_Status struct = DB_Equipment.getStatusHVO(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				HVO_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_HIO)) { // HIO
				HIO_Status struct = DB_Equipment.getStatusHIO(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				HIO_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_HVF)) { // HVF
				HVF_Status struct = DB_Equipment.getStatusHVF(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				HVF_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_HVM)) { // HVM
				HVM_Status struct = DB_Equipment.getStatusHVM(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				HVM_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_HVP)) { // HVP
				HVP_Status struct = DB_Equipment.getStatusHVP(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				HVP_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_LMI)) { // LMI
				LMI_Status struct = DB_Equipment.getStatusLMI(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				LMI_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_LMO)) { // LMO
				LMO_Status struct = DB_Equipment.getStatusLMO(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				LMO_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_UVR)) { // UVR
				UVR_Status struct = DB_Equipment.getStatusUVR(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				UVR_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_DCP)) { // DCP
				DCP_Status struct = DB_Equipment.getStatusDCP(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				DCP_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_GEN)) { // GEN
				GEN_Status struct = DB_Equipment.getStatusGEN(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				GEN_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_ATS)) { // ATS
				ATS_Status struct = DB_Equipment.getStatusATS(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				ATS_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_MTS)) { // MTS
				MTS_Status struct = DB_Equipment.getStatusMTS(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				MTS_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_EPO)) { // EPO
				EPO_Status struct = DB_Equipment.getStatusEPO(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				EPO_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_UPS)) { // UPS
				UPS_Status struct = DB_Equipment.getStatusUPS(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				UPS_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_UNB)) { // UNB
				UNB_Status struct = DB_Equipment.getStatusUNB(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				UNB_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_UMB)) { // UMB
				UMB_Status struct = DB_Equipment.getStatusUMB(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				UMB_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_UPV)) { // UPV
				UPV_Status struct = DB_Equipment.getStatusUPV(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				UPV_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_ANN)) { // ANN
				ANN_Status struct = DB_Equipment.getStatusANN(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				ANN_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_EPU)) { // EPU
				EPU_Status struct = DB_Equipment.getStatusEPU(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				EPU_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_BCP)) { // BCP
				BCP_Status struct = DB_Equipment.getStatusBCP(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				BCP_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_STG)) { // STG
				StrategyClass_Status struct = DB_Equipment.getStatusStrategyClass(equipID);
				StrategyClass_StatusHelper.insert(returnStruct, struct);
			}
			// WSJ - removed by user 20030813
			// else if (classID.equals(EquipmentClassifier.EQT_TYPE_SLS)) { //
			// SLS
			// SLS_Status struct = DB_Equipment.getStatusSLS(equipID);
			// struct.Tagging = getTagging(equipID);
			// SLS_StatusHelper.insert(returnStruct, struct);
			// }
			else if (classID.equals(EquipmentClassifier.EQT_TYPE_MON)) { // MON
				VideoMonitor_Status struct = DB_Equipment.getStatusMON(equipID);
				VideoMonitor_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_ESP)) { // ESP
				ESP_Status struct = DB_Equipment.getStatusESP(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				ESP_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_PET)) { // PET
				PET_Status struct = DB_Equipment.getStatusPET(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				PET_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_PEW)) { // PEW
				PEW_Status struct = DB_Equipment.getStatusPEW(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				PEW_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_PAV)) { // PAV
				PAV_Status struct = DB_Equipment.getStatusPAV(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				PAV_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_LSC)) { // LSC
				LSC_Status struct = DB_Equipment.getStatusLSC(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				LSC_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_PNW)) { // PNW
				PNW_Status struct = DB_Equipment.getStatusPNW(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				PNW_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_CUP)) { // CUP
				CUP_Status struct = DB_Equipment.getStatusCUP(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				CUP_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_TIO)) { // TIO
				TIO_Status struct = DB_Equipment.getStatusTIO(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				TIO_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_BIO)) { // BIO
				BIO_Status struct = DB_Equipment.getStatusBIO(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				BIO_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_NIO)) { // NIO
				NIO_Status struct = DB_Equipment.getStatusNIO(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				NIO_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_PCC)) { // PCC
				PCC_Status struct = DB_Equipment.getStatusPCC(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				PCC_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_ILF)) { // ILF
				ILF_Status struct = DB_Equipment.getStatusILF(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				ILF_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_CAS)) { // CAS
				CAS_Status struct = DB_Equipment.getStatusCAS(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				CAS_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_EPI)) { // EPI
				EPI_Status struct = DB_Equipment.getStatusEPI(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				EPI_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_FCT)) { // FCT
				FCT_Status struct = DB_Equipment.getStatusFCT(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				FCT_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_TTP)
					|| classID.equals(EquipmentClassifier.EQT_TYPE_TEP)
					|| classID.equals(EquipmentClassifier.EQT_TYPE_TIP)
					|| classID.equals(EquipmentClassifier.EQT_TYPE_TSP)
					|| classID.equals(EquipmentClassifier.EQT_TYPE_TIC)) {
				EMAS_VMS_Detail struct = EMAS_VMS_Handling.getVmsDetail(equipID);
				EMAS_VMS_DetailHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_MTT)) { // MTT
				MTT_Status struct = DB_Equipment.getStatusMTT(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				MTT_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_ATT)) { // ATT
				ATT_Status struct = DB_Equipment.getStatusATT(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				ATT_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_HBC)) { // HBC
				HBC_Status struct = DB_Equipment.getStatusHBC(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				HBC_StatusHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.EQT_TYPE_HBD)) { // HBD
				HBD_Status struct = DB_Equipment.getStatusHBD(equipID);
				struct.Tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				HBD_StatusHelper.insert(returnStruct, struct);
			}
			// 2011-02-23 MTAN STERIA to avoid case of NULL POINTER EXCEPTION
			// when equipID is null;
			else if (equipID != null && equipID.length() > 0) {

				classID = EquipmentClassifier.getClassID_EA(equipID);
				log.debug("EquipmentHandling.getEqtStatus() Get EA CLASS ID = " + classID);

				if (EquipmentClassifier.isEAEquipment(classID)) {
					log.debug("EquipmentHandling.getEqtStatus() It is a EA Equipment = " + equipID + ", for EquipID="
							+ equipID);
					if (classID.equals(EquipmentClassifier.EA_EQT_TYPE_CVMS)) {
						CVMS_Status struct = EA_Equip_Status_Buffer.getCVMSStatus(equipID);
						CVMS_StatusHelper.insert(returnStruct, struct);
						log.debug(struct.toString());
					} else if (classID.equals(EquipmentClassifier.EA_EQT_TYPE_RVMS)) {
						RVMS_Status struct = EA_Equip_Status_Buffer.getRVMSStatus(equipID);
						RVMS_StatusHelper.insert(returnStruct, struct);
						log.debug(struct.toString());
					} else {
						EAEqt_Status struct = EA_Equip_Status_Buffer.get(equipID);
						EAEqt_StatusHelper.insert(returnStruct, struct);
						log.debug(struct.toString());
					}
				} else if (EquipmentClassifier.isPGSEquipment(classID)) {
					log.debug("EquipmentHandling.getEqtStatus() It is a PGS Equipment = " + classID + ", for EquipID="
							+ equipID);
					if (classID.equals(EquipmentClassifier.PGS_EQT_TYPE_VMS1)) {
						VMS1_Status struct = EA_Equip_Status_Buffer.getVMS1Status(equipID);
						VMS1_StatusHelper.insert(returnStruct, struct);
						log.debug(struct.toString());
					} else if (classID.equals(EquipmentClassifier.PGS_EQT_TYPE_VMS2)) {
						VMS2_Status struct = EA_Equip_Status_Buffer.getVMS2Status(equipID);
						VMS2_StatusHelper.insert(returnStruct, struct);
						log.debug(struct.toString());
					} else {
						EAEqt_Status struct = EA_Equip_Status_Buffer.get(equipID);
						EAEqt_StatusHelper.insert(returnStruct, struct);
						log.debug(struct.toString());
					}

				} else {
					// not found - do nothing.
					log.warn("Undefined equipment class type for getEqtStatus():" + equipID);
					returnStruct = null;
				}

			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			returnStruct = null;
		}
		log.debug("EquipmentHandling.getEqtStatus() END");
		return returnStruct;
	} // end getEqtStatus()

	public static Any getEqtStatus_ST(String equipID) {
		log.debug("EquipmentHandling.getEqtStatus_ST() START");
		Any returnStruct = GlobalVars.createCorbaAny();

		String hasTechAlarm = "0";

		if (TechAlarmHandling.hasSTAlarm(equipID)) {
			hasTechAlarm = "1";
		} else {
			hasTechAlarm = "0";
		}

		String classID = EquipmentClassifier.getClassID_ST(equipID);
		try {
			if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_ACM)) {

				ACM_Status_ST struct = DB_Equipment.getStatusACM_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				struct.alarm = hasTechAlarm;

				ACM_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_IAS)) {

				IAS_Status_ST struct = DB_Equipment.getStatusIAS_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				struct.alarm = hasTechAlarm;

				IAS_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_ITDR)
					|| classID.equals(EquipmentClassifier.ST_EQT_TYPE_ELDR)
					|| classID.equals(EquipmentClassifier.ST_EQT_TYPE_FEDR)
					|| classID.equals(EquipmentClassifier.ST_EQT_TYPE_DOR)
					|| classID.equals(EquipmentClassifier.ST_EQT_TYPE_DDR)) {

				DOR_Status_ST struct = DB_Equipment.getStatusDOR_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				struct.alarm = hasTechAlarm;

				DOR_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_FAF)) {

				FAF_Status_ST struct = DB_Equipment.getStatusFAF_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				struct.alarm = hasTechAlarm;

				FAF_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_BEA)) {

				BEA_Status_ST struct = DB_Equipment.getStatusBEA_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				BEA_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_CB)) {

				CB_Status_ST struct = DB_Equipment.getStatusCB_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				struct.alarm = hasTechAlarm;

				CB_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_TLS)) {
				TLS_Status_ST struct = DB_Equipment.getStatusTLS_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				struct.alarm = hasTechAlarm;

				TLS_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_AVMS)
					|| classID.equals(EquipmentClassifier.ST_EQT_TYPE_EVMS)
					|| classID.equals(EquipmentClassifier.ST_EQT_TYPE_TMD)
					|| classID.equals(EquipmentClassifier.ST_EQT_TYPE_TSD)) {
				VMS_Status_ST struct = DB_Equipment.getStatusVMS_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				struct.alarm = hasTechAlarm;

				VMS_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_GEN)
					|| classID.equals(EquipmentClassifier.ST_EQT_TYPE_GNR)) {
				GEN_Status_ST struct = DB_Equipment.getStatusGEN_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				struct.alarm = hasTechAlarm;

				GEN_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_JFN)) {
				JFN_Status_ST struct = DB_Equipment.getStatusJFN_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				struct.alarm = hasTechAlarm;

				JFN_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_JFNG)) {
				JFN_Status_ST struct = DB_Equipment.getStatusJFN_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				struct.alarm = hasTechAlarm;

				JFN_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_LUS)) {
				LUS_Status_ST struct = DB_Equipment.getStatusLUS_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				struct.alarm = hasTechAlarm;

				LUS_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_NES)) {
				NES_Status_ST struct = DB_Equipment.getStatusNES_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				struct.alarm = hasTechAlarm;

				NES_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_NLTS)) {
				NLT_Status_ST struct = DB_Equipment.getStatusNLT_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				struct.alarm = hasTechAlarm;

				NLT_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_LSC)) {
				LSC_Status_ST struct = DB_Equipment.getStatusLSC_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				LSC_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_MVF)) {
				MVF_Status_ST struct = DB_Equipment.getStatusMVF_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				MVF_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_TLC)) {
				TLC_Status_ST struct = DB_Equipment.getStatusTLC_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				TLC_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_FOP)) {
				FOP_Status_ST struct = DB_Equipment.getStatusFOP_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				FOP_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_DSV)) {
				DSV_Status_ST struct = DB_Equipment.getStatusDSV_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				DSV_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_TS)) {
				TS_Status_ST struct = DB_Equipment.getStatusTS_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				TS_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_PTZ)) {
				PTZ_Status_ST struct = DB_Equipment.getStatusPTZ_ST(equipID);
				// struct.alarm = hasTechAlarm;

				PTZ_Status_STHelper.insert(returnStruct, struct);

			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_RBBI)
					|| classID.equals(EquipmentClassifier.ST_EQT_TYPE_RBIW)) {
				RBBI_Status_ST struct = DB_Equipment.getStatusRBBI_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				struct.alarm = hasTechAlarm;

				RBBI_Status_STHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_STE)) {
				STE_Status_ST struct = DB_Equipment.getStatusSTE_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				STE_Status_STHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_EDR)) {
				EDR_Status_ST struct = DB_Equipment.getStatusEDR_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				EDR_Status_STHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_WWCP)) {
				WWCP_Status_ST struct = DB_Equipment.getStatusWWCP_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				WWCP_Status_STHelper.insert(returnStruct, struct);
			} else if (classID.equals(EquipmentClassifier.ST_EQT_TYPE_CAL)) {
				CAL_Status_ST struct = DB_Equipment.getStatusCAL_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;

				CAL_Status_STHelper.insert(returnStruct, struct);
			}
			// ////////////// Others, not controlable equiptment //////////
			else {
				OTHERS_Status_ST struct = DB_Equipment.getStatusOTHERS_ST(equipID);
				struct.tagging = TaggingHandling.getTag(equipID).tagging;
				struct.comments = TaggingHandling.getTag(equipID).comments;
				struct.alarm = hasTechAlarm;

				OTHERS_Status_STHelper.insert(returnStruct, struct);
			}

		} catch (Exception e) {
			ErrorHandling.DBError(e);
			returnStruct = null;
		}
		log.debug("EquipmentHandling.getEqtStatus_ST() END");
		return returnStruct;
	} // end getEqtStatus_ST()

	public static RBBI_Message_Struct[] getRBBIMessageList(short zone_id) {
		try {
			RBBI_Message_Struct[] ret = DB_Equipment.getRBBIMessageList(zone_id);
			return ret;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return null;
		}
	}

	// /////////////////////////////// ver ERS
	// ////////////////////////////////////
	public static int ERS_Eqt_Refresh(String eqt_id) {
		// inform all IWs
		CorbaEventChannel.notifyERSEquip_Refresh(eqt_id);
		return GlobalVars.RETURN_SUCCESS;
	}

	/* ver 6.30 - RT monitoring */
	public static int GetNoRTStatus(EMAS_NoRT_StructSeqHolder statusList) {
		log.debug("EquipmentHandling.GetNoRTStatus() Start");
		statusList.value = DB_Ctrl_RT_Pending.readAllFromDB();
		if (statusList.value != null)
			log.debug("EquipmentHandling.GetNoRTStatus() End, Data Len=" + statusList.value.length);
		else {
			log.debug("EquipmentHandling.GetNoRTStatus() End, Data = null");
			statusList.value = new EMAS_NoRT_Struct[0];
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	/* ver 6.30 - RT monitoring */
	// ver 6.31 change attrCode ro ctrl_code
	public static int HandleNoRTAck(String EquipmentId, String attrCode) {
		log.debug("EquipmentHandling.HandleNoRTAck() Start, EquipmentId=" + EquipmentId + ", ctrl_code=" + attrCode);
		try {
			// 1. find data from current DB
			RTAttributeMonitoringData[] _struct = DB_Ctrl_RT_Pending.get(EquipmentId, attrCode);

			if (_struct.length > 0) {
				// 2. delete from current DB
				DB_Ctrl_RT_Pending.deleteByCtrlCode(EquipmentId, _struct[0].ctrl_code);
				// 3. inform IWs to refresh
				CorbaEventChannel.sendNoRTAttrToAllCCM();
				// 4. save it to historical DB
				DB_Ctrl_RT_Pending.saveHIST(_struct[0]);
			}

		} catch (SQLException e) {
			log.error(e);
		}
		log.debug("EquipmentHandling.HandleNoRTAck() End");

		return GlobalVars.RETURN_SUCCESS;
	}

	public static Any processEqtStatus_EA(EquipStatusData[] dataList) {
		log.debug("EquipmentHandling.processEqtStatus_EA_List() Start");
		Any returnStruct = GlobalVars.createCorbaAny();

		try {

			if (dataList == null) {
				log.debug("EquipmentHandling.processEqtStatus_EA_List() datalist is null");
				return returnStruct;
			}

			log.debug("EquipmentHandling.processEqtStatus_EA_List(). Set to DB  = " + dataList.length);
			DB_Equipment.setEAEquipStatusList(dataList);

			log.debug("EquipmentHandling.processEqtStatus_EA_List()  = " + dataList.length);
			for (EquipStatusData data : dataList) {
				returnStruct = processEqtStatus_EA(data);
			}

		} catch (Exception e) {
			log.error("Error", e);
		}
		log.debug("EquipmentHandling.processEqtStatus_EA_List() End");
		return returnStruct;
	}

	public static Any processEqtStatus_EA(itransportEA.EquipStatusData data) {
		log.debug("EquipmentHandling.processEqtStatus_EA() Data Process Start =" + data.toString());
		Any returnStruct = GlobalVars.createCorbaAny();

		if (!DB_EAEquipment.isValidEquipment(data.equipID)) {
			log.error("EquipmentHandling.processEqtStatus_EA. not a valid Equipment=" + data.equipID);
			return returnStruct;
		}

		try {

			if (data.equipType.equals(EquipmentClassifier.EA_EQT_TYPE_CVMS)) {
				log.debug("EquipmentHandling.processEqtStatus_EA() CVMS = [");
				CVMS_Status status = new CVMS_Status();
				if (data.statusCode.equals(CVMS_STATUS_CODE_STATUS)) {
					status.vmsStat = (short) data.statusValue;
					status.tagging = TaggingHandling.getTag(data.equipID).tagging;
					updateEAStatus(data);
				} else if (data.statusCode.equals(CVMS_STATUS_CODE_DIM_LEVEL)) {
					status.dimLvl = (short) data.statusValue;
				} else if (data.statusCode.equals(CVMS_STATUS_CODE_DIM_MODE)) {
					status.dimMode = (short) data.statusValue;
				}

				CVMS_Status status_buffer = EA_Equip_Status_Buffer.saveCVMSStatus(data.equipID, data.statusCode,
						status);
				CVMS_StatusHelper.insert(returnStruct, status_buffer);
				log.debug(status_buffer.toString() + "]");

			} else if (data.equipType.equals(EquipmentClassifier.EA_EQT_TYPE_RVMS)) {

				RVMS_Status status = new RVMS_Status();
				if (data.statusCode.equals(RVMS_STATUS_CODE_STATUS)) {
					status.vmsStat = (short) data.statusValue;
					status.tagging = TaggingHandling.getTag(data.equipID).tagging;
					updateEAStatus(data);

				} else if (data.statusCode.equals(RVMS_STATUS_CODE_DIM_LEVEL)) {
					status.dimLvl = (short) data.statusValue;
				} else if (data.statusCode.equals(RVMS_STATUS_CODE_DIM_MODE)) {
					status.dimMode = (short) data.statusValue;
				}

				RVMS_Status status_buffer = EA_Equip_Status_Buffer.saveRVMSStatus(data.equipID, data.statusCode,
						status);

				RVMS_StatusHelper.insert(returnStruct, status_buffer);

				log.debug("EquipmentHandling.processEqtStatus_EA() RVMS4 = " + status_buffer.toString() + "]");

			} else if (data.equipType.equals(EquipmentClassifier.PGS_EQT_TYPE_VMS1)) {
				log.debug("EquipmentHandling.processEqtStatus_EA() VMS1 = [");
				VMS1_Status status = new VMS1_Status();

				if (data.statusCode.equals(VMS1_STATUS_CODE_STATUS)) {
					status.vmsStat = (short) data.statusValue;
					updateEAStatus(data);
				} else if (data.statusCode.equals(VMS1_STATUS_CODE_BRIGHT_LEVEL)) {
					status.brightLvl = (short) data.statusValue;
				} else if (data.statusCode.equals(VMS1_STATUS_CODE_DIM_MODE)) {
					status.dimMode = (short) data.statusValue;
				}

				VMS1_Status status_buffer = EA_Equip_Status_Buffer.saveVMS1Status(data.equipID, data.statusCode,
						status);
				VMS1_StatusHelper.insert(returnStruct, status_buffer);
				log.debug(status_buffer.toString() + "]");
			} else if (data.equipType.equals(EquipmentClassifier.PGS_EQT_TYPE_VMS2)) {
				log.debug("EquipmentHandling.processEqtStatus_EA() VMS2 = [");
				VMS2_Status status = new VMS2_Status();

				if (data.statusCode.equals(VMS2_STATUS_CODE_STATUS)) {
					status.vmsStat = (short) data.statusValue;
					updateEAStatus(data);
				} else if (data.statusCode.equals(VMS2_STATUS_CODE_BRIGHT_LEVEL)) {
					status.brightLvl = (short) data.statusValue;
				} else if (data.statusCode.equals(VMS2_STATUS_CODE_DIM_MODE)) {
					status.dimMode = (short) data.statusValue;
				}

				VMS2_Status status_buffer = EA_Equip_Status_Buffer.saveVMS2Status(data.equipID, data.statusCode,
						status);
				VMS2_StatusHelper.insert(returnStruct, status_buffer);
				log.debug(status_buffer.toString() + "]");

			} else {
				// Update PGS Link status for link recovery
				checkEASystemStatus(data);
				updateEAStatus(data);

			}

		} catch (Exception e) {
			log.error(e);
		}

		return returnStruct;

	}

	public static void checkEASystemStatus(itransportEA.EquipStatusData data) {

		log.debug("EquipmentHandling.checkEASystemStatus: data " + data);

		String conn_id = DB_EAC_Sys_Health_Mapping.getConnId(data.equipID);

		if (conn_id != null) {
			if (data.statusValue == 2) {
				SystemStatusHandling.EA_SubSystem_Linkup(conn_id, new Date());
			} else {
				SystemStatusHandling.EA_SubSystem_LinkDown(conn_id, new Date());
			}
		}
	}

	private static void updateEAStatus(itransportEA.EquipStatusData data) {
		try {

			EAEqt_Status struct = new EAEqt_Status();
			struct.status = (short) data.statusValue;
			struct.detectTime = data.detTime;
			struct.equipID = data.equipID;
			struct.tagging = TaggingHandling.getTag(data.equipID).tagging;
			EA_Equip_Status_Buffer.save(struct);

			// Save to RTAttributeBuffer for IP Implementation
			RTAttribute_OPE_Buffer.addOpeStatus(data.equipID, String.valueOf(data.statusValue));

		} catch (Exception e) {
			log.error(e);
		}

	}

	public static int processEqtStatusByClassID(String classID, itransportEA.EquipStatusDataSeqHolder statusList) {
		if (EquipmentClassifier.isEAEquipment(classID)) {
			processEqtStatus_EA(statusList.value);
			return GlobalVars.RETURN_SUCCESS;
		} else {
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int processEqtStatusBySystemID(String systemID, itransportEA.EquipStatusDataSeqHolder statusList) {
		if (systemID.equals("EA")) {
			processEqtStatus_EA(statusList.value);
			return GlobalVars.RETURN_SUCCESS;
		} else {
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static void processCMSInfo(CMSInfoData[] carparkInfoList) {
		try {
			for (CMSInfoData data : carparkInfoList) {
				DB_His_CMS_Info.save(data.cmsID, data.capacity, data.avaiLots, data.detTime);
				log.debug("EquipmentHandling.processCMSInfo:" + data.toString());
			}
		} catch (Exception e) {
			log.error(e);
		}
	}

	public static void update(itransportEA.LOSData[] losDataList) {
		try {
			DB_Equipment.update(losDataList);
		} catch (Exception e) {
			log.error(e);
		}
	}

	public EquipmentHandling() {
	}

	/**
	 * For IW Equipment Control Page
	 * 
	 * @param classID
	 * @return
	 */
	public static ItptEqtInfoStruct[] getItptEqtList(String equipmentType) {
		log.debug("EquipmentHandling.getItptEqtList(" + equipmentType + ") START");
		ItptEqtInfoStruct[] returnStruct = null;

		try {

			ItptEqtInfoStruct[] list = DB_ItptEquipment.getItptEquipmentList();
			ArrayList<ItptEqtInfoStruct> aList = new ArrayList<ItptEqtInfoStruct>();

			for (ItptEqtInfoStruct info : list) {
				if (info.eqpt_type.equalsIgnoreCase(equipmentType)) {
					aList.add(info);
				}
			}

			returnStruct = aList.toArray(new ItptEqtInfoStruct[0]);

			log.debug("EquipmentHandling.getEAEqtList size(" + returnStruct.length + ") END");

		} catch (Exception e) {
			ErrorHandling.DBError(e);
			returnStruct = null;
		}
		log.debug("EquipmentHandling.getEAEqtList(" + equipmentType + ") END");
		return returnStruct;
	}

}
