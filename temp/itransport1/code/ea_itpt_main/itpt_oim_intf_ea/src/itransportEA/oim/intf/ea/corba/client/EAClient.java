package itransportEA.oim.intf.ea.corba.client;

import java.util.Date;

import org.apache.log4j.Logger;
import org.omg.CORBA.StringHolder;

import itransportEA.CMSInfoDataHolder;
import itransportEA.EquipStatusData;
import itransportEA.EquipStatusDataSeqHolder;
import itransportEA.FusedLinkSpeedData;
import itransportEA.GLIDEDetVolumeData;
import itransportEA.IncidentData;
import itransportEA.IncidentDataHolder;
import itransportEA.LabelData;
import itransportEA.PredefPlanData;
import itransportEA.PredefPlanDataSeqHolder;
import itransportEA.RemoteCtrlData;
import itransportEA.SMStruct;
import itransportEA.SitePhaseStatusStruct;
import itransportEA.SitePlanStatusStruct;
import itransportEA.SplitPlanStruct;
import itransportEA.TravelTimeData;
import itransportEA.VMSMsgData;
import itransportEA.VMSMsgDataHolder;
import itransportEA.VMSMsgDataSeqHolder;
import itransportEA.itransport_EA_Interface;
import itransportEA.oim.intf.ea.util.Constant;
import itransportEA.oim.intf.ea.util.EAProperties;
import itransportEA.oim.intf.ea.util.Recorder;
import itransportEA.oim.intf.ea.util.ServiceLocator;

/**
 * <p>
 * Title: EAITClient
 * </p>
 * <p>
 * Description: Interface client, communicate with the server on the Stub
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010
 * </p>
 * <p>
 * Company: Steria Asia Pte Ltd
 * </p>
 * 
 * @author Rong Ji Lim
 * @version 1.0
 */

public class EAClient {
	/**
	 * Interface client session id which is assigned by Stub
	 */
	private static int sessionID = -1;
	private final ServiceLocator locator = ServiceLocator.getInstance();
	private static Logger logger = Logger.getLogger(EAClient.class);

	/**
	 * Interface client try to login server which is on the Stub
	 * 
	 * @return 0: Success 1: Fail
	 */
	public synchronized int login() {
		try {
			String userName = EAProperties.getEAInterfaceUserName();
			String password = EAProperties.getEAInterfacePassword();

			logger.info("IT_EA_login() starting... " + Recorder.getRecord(userName, password));

			locator.clear();

			// Login
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			sessionID = object.ITPT_EA_Login(userName, password);

			// Send Control Mode
			logger.info("IT_EA_Ctrl_Mode(sessionID:" + sessionID + ", ctrlMode:" + EAProperties.getRunningMode() + ")");
			if (object.ITPT_EA_Ctrl_Mode(sessionID, EAProperties.getRunningMode()) == Constant.SUCCESS) {
				logger.info("IT_EA_login() finished!(sessionID:" + sessionID + ", ctrlMode:"
						+ EAProperties.getRunningMode() + ")");
				return Constant.SUCCESS;
			} else {
				logout();
			}

		} catch (Exception ex) {
			resetSessionID();
			logger.error("IT_EA_login() Failed", ex);
		}
		return Constant.FAILURE;
	}

	/**
	 * Interface client try to logout from EA server
	 */
	public synchronized void logout() {
		try {
			logger.info("IT_EA_Logout() starting...");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			if (sessionID == -1) {
				logger.warn("IT_EA_Logout() failed, Invalid Session ID!");
			} else {
				object.ITPT_EA_Logout(sessionID);
				logger.info("IT_EA_Logout() done!(sessionID:" + sessionID + ")");

			}
		} catch (Exception ex) {
			logger.error("IT_EA_Logout() failed", ex);
		}
		resetSessionID();
	}

	/**
	 * 
	 * @return
	 */
	public int ping() {
		int result = Constant.FAILURE;
		try {

			if (!isConnected()) {
				if (login() == Constant.FAILURE) {
					logger.info("IT_EA_Ping() skipped, not connected");
					return Constant.FAILURE;
				}
			}

			logger.info("IT_EA_Ping() starting...! Session ID: " + sessionID + "");

			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			result = object.ITPT_EA_Ping(EAClient.sessionID);

			logger.info("IT_EA_Ping() finished! <" + result + ">");

		} catch (Exception ex) {
			logger.error("IT_EA_Ping() error!", ex);
		}

		if (result != Constant.SUCCESS) {
			if (isConnected())
				logout();
		}
		return result;
	}

	/**
	 * reset the client session ID. After logout successfully, the previous session
	 * ID should be destroyed
	 */
	public synchronized void resetSessionID() {
		sessionID = -1;
	}

	/**
	 * Send an IR data to Stub
	 * 
	 * @param _ir IncidentData
	 * @return incidentID
	 */
	public int send_Incident_Record(IncidentDataHolder _ir) {
		try {
			logger.info("IT_EA_IR() starting...  <Session ID: " + sessionID + ">");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_IR(sessionID, _ir);

			logger.info("IT_EA_IR() done! (" + result + ") - " + Recorder.getIRecord(sessionID, _ir.value));
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_IR() failed!", ex);
			return Constant.IR_FAILURE;
		}
	}

	/**
	 * Send an IR finished information to Stub
	 * 
	 * @param eaIncidentID int
	 * @return 0: success
	 */
	public int send_IR_Finished(int eaIncidentID) {
		try {
			logger.info("IT_EA_IR_Finished() starting... <eaIncidentID: " + eaIncidentID + ", Session ID: " + sessionID
					+ ">");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_IR_Finished(sessionID, eaIncidentID);
			logger.info("IT_EA_IR_Finished() finished! (" + result + ")");
			return result;
		} catch (Exception ex) {
			logger.error("send_IR_Finished() failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * to get IR list only used in fallback control mode
	 * 
	 * @return Hashtable
	 */
	public int send_IR_Get_List(itransportEA.IncidentDataSeqHolder irList) {

		try {
			logger.info("IT_EA_IR_GetList() starting...  <Session ID: " + sessionID + ">");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_IR_GetList(sessionID, irList);
			logger.info("IT_EA_IR_GetList() finished! (" + result + ")");

			if (logger.isDebugEnabled()) {
				IncidentData[] datas = irList.value;
				if (datas != null) {
					for (IncidentData data : datas) {
						logger.debug("IncidentData:" + data);
					}
				}
			}
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_IR_GetList() failed!", ex);
			return Constant.FAILURE;
		}
	}

	public int send_Equipment_Status_Poll(String systemID, String equipmentID, EquipStatusDataSeqHolder status) {
		try {
			logger.info("IT_EA_Equip_Status_Poll() starting... <System ID: " + systemID + ", equipmentID: "
					+ equipmentID + ", Session ID: " + sessionID + ">");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();

			int result = object.ITPT_EA_Equip_Status_Poll(sessionID, systemID, equipmentID, status);

			logger.info("IT_EA_Equip_Status_Poll() finished! (" + result + ")");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_Equip_Status_Poll() failed!", ex);
			return Constant.FAILURE;
		}
	}

	public int send_Equipment_StatusAll_Poll(String systemID, itransportEA.EquipStatusDataSeqHolder statusList) {

		try {
			logger.info("IT_EA_Equip_StatusAll_Poll() starting... <System ID: " + systemID + ", Session ID: "
					+ sessionID + ">");

			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_Equip_StatusAll_Poll(sessionID, systemID, statusList);

			if (logger.isInfoEnabled()) {
				if (statusList.value != null) {
					logger.info("Status received for " + statusList.value.length + " equipments...");
					for (EquipStatusData data : statusList.value) {
						logger.info("equipID: " + data.equipID + " - statusCode: " + data.statusCode
								+ " - statusValue: " + data.statusValue + " - detTime: " + data.detTime);
					}
				}
			}

			logger.info("IT_EA_Equip_StatusAll_Poll() finished! (" + result + ")");
			return result;

		} catch (Exception ex) {
			logger.error("IT_EA_Equip_StatusAll_Poll() failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * 
	 * @param systemID
	 * @param execID
	 * @param cmdID
	 * @param rcData
	 * @return
	 */
	public int send_Remote_Control(String systemID, String execID, String cmdID, RemoteCtrlData rcData) {

		try {
			logger.info("IT_EA_RemoteControl() starting... " + Recorder.getRemoteControlRecord(systemID, rcData));
			itransport_EA_Interface object = locator.getItransport_EA_Interface();

			int result = object.ITPT_EA_RemoteControl(sessionID, systemID, execID, cmdID, rcData);

			logger.info("IT_EA_RemoteControl() done! (" + result + ")");
			return result;

		} catch (Exception ex) {
			logger.error("IT_EA_RemoteControl() failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * insert a predefined plan
	 * 
	 * @param pp the predefined plan
	 * @return result and predefined value
	 */
	public int send_PP_Insert(PredefPlanData pp, org.omg.CORBA.IntHolder eaPlanID) {

		try {
			logger.info("IT_EA_PP_Insert() starting...  <Session ID: " + sessionID + ">");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();

			int result = object.ITPT_EA_PP_Insert(sessionID, pp, eaPlanID);
			logger.info("IT_EA_PP_Insert() finished! " + "(Plan ID: " + eaPlanID.value + ")  <" + result + ">");
			return result;

		} catch (Exception ex) {
			logger.error("IT_EA_PP_Insert() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * 
	 * @param planID
	 * @param pp
	 * @return
	 */
	public int send_PP_Update(PredefPlanData pp) {
		try {
			logger.info("IT_EA_PP_Update() starting...  <Session ID: " + sessionID + ">");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_PP_Update(sessionID, pp);
			logger.info("IT_EA_PP_Update() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_PP_Update() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * delete a predefined plan
	 * 
	 * @param eaPlanID int
	 * @return 0 : Success
	 */

	public int send_PP_Delete(int eaPlanID) {
		try {
			logger.info("IT_EA_PP_Delete() starting...  <Session ID: " + sessionID + ">");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_PP_Delete(sessionID, eaPlanID);
			logger.info("IT_EA_PP_Delete() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_PP_Delete() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	public int send_PP_GetList(PredefPlanDataSeqHolder ppList) {
		try {
			logger.info("IT_EA_PP_GetList() starting...  <Session ID: " + sessionID + ">");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_PP_GetList(sessionID, ppList);
			logger.info("IT_EA_PP_GetList() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_PP_GetList() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	public int send_VMSCate_Insert(short categoryID, String categoryName) {
		try {
			logger.info("IT_EA_VMSCate_Insert() starting...  <Session ID: " + sessionID + ">");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_VMSCate_Insert(sessionID, categoryID, categoryName);
			logger.info("ITPT_ST_VMSCate_Insert() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_VMSCate_Insert() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	public int send_VMSCate_Update(short categoryID, String categoryName) {
		try {
			logger.info("IT_EA_VMSCate_Update() starting...  <Session ID: " + sessionID + ">");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_VMSCate_Update(sessionID, categoryID, categoryName);
			logger.info("IT_EA_VMSCate_Update() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_VMSCate_Update() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	public int send_VMSCate_Delete(short categoryID) {
		try {
			logger.info("IT_EA_VMSCate_Delete() starting...  <Session ID: " + sessionID + ">");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_VMSCate_Delete(sessionID, categoryID);
			logger.info("IT_EA_VMSCate_Delete() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_VMSCate_Delete() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	public int send_VMSLibrary_Get(short categoryID, String equipType, String ewayCode, VMSMsgDataSeqHolder holder) {
		try {
			logger.info("IT_EA_VMSLibrary_Get() starting...  <Session ID: " + sessionID + ">");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_VMSLibrary_Get(sessionID, categoryID, equipType, ewayCode, holder);
			logger.info("IT_EA_VMSLibrary_Get() done! <" + result);
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_VMSLibrary_Get() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	public int send_VMSLibrary_Set(short categoryID, String equipType, String corridorCode, VMSMsgData[] msgList) {
		try {
			logger.info(
					"IT_EA_VMSLibrary_Set() starting! [" + msgList.length + "] " + Recorder.getVMSLibraryF2P(msgList));
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_VMSLibrary_Set(sessionID, categoryID, equipType, corridorCode, msgList);
			logger.info("IT_EA_VMSLibrary_Set() done!<" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_VMSLibrary_Set) Failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Send an VMSMessage_GET to Stub
	 * 
	 * @param equipType
	 * @return equipmentId
	 */
	public int send_VMSMessage_Get(String equipType, String equipmentId, VMSMsgDataHolder data) {
		try {
			logger.info("IT_EA_VMSMessage_Get() starting...  <Session ID: " + sessionID + ">");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_VMSMessage_Get(sessionID, equipType, equipmentId, data);
			logger.info("IT_EA_VMSMessage_Get() done! (" + result + ") - "
					+ Recorder.getVMSMessageRecord(sessionID, data.value));
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_VMSMessage_Get() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	public int send_VMSLibrary_GetUpdate(String equipType, Date startTime, Date endTime, VMSMsgDataSeqHolder holder) {
		try {
			logger.info("IT_EA_VMSLibrary_GetUpdate() starting...  <Session ID: " + sessionID + ">");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_VMSLibrary_GetUpdate(sessionID, equipType, startTime.getTime(),
					endTime.getTime(), holder);
			logger.info("IT_EA_VMSLibrary_GetUpdate() finished! (" + result + ") \n"
					+ Recorder.getVMSLibraryF2P(holder.value));
			return result;

		} catch (Exception ex) {
			logger.error("IT_EA_VMSLibrary_GetUpdate() failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * send to set tagging mode of equipment
	 * 
	 * @param equipmentID String
	 * @param mode        new tagging mode
	 * @return 0: success
	 */
	public int send_Tagging_Control(String equipmentID, short mode) {
		try {
			logger.info("IT_EA_Tagging() starting...  <Session ID: " + sessionID + ">");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_Tagging(sessionID, equipmentID, mode);
			logger.info("IT_EA_Tagging() finished (" + result + ")");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_Tagging() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * acknowlege a traffic alert
	 * 
	 * @param alertID String
	 * @return 0: success
	 */
	public int send_Traffic_Alert_Ack(String alertID, short status) {
		try {
			logger.info("IT_EA_Alert_Ack() starting...  <Session ID: " + sessionID + ">");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_Traffic_Alert_Ack(sessionID, alertID, status);
			logger.info("IT_EA_Alert_Ack() finished!<" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_Alert_Ack() failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * acknowlege a Technical alarm
	 * 
	 * @param equipmentID  String, ID equipment which the alarm refer
	 * @param failureClass String
	 * @param alarmCode    the alarm code to identify the type of alarm
	 * @return 0: success
	 */
	public int send_Technical_Alarm_Ack(String systemID, String alarmId) {
		try {
			logger.info("IT_EA_Tech_Alarm_Ack() starting...  <Session ID: " + sessionID + ">");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_Tech_Alarm_Ack(sessionID, systemID, alarmId);
			logger.info("IT_EA_Tech_Alarm_Ack() finished! (" + result + ")");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_Tech_Alarm_Ack() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Upadte all labels of a particaular configurable IR label category
	 * 
	 * @param labelCategory Category of IR label
	 * @param labelData     the whole sequence og label under category
	 * @return 0: success
	 */
	public int send_IR_Label_Update(short labelCategory, LabelData[] labelData) {
		try {
			logger.info("IT_EA_IR_Label_Update() starting...  <Session ID: " + sessionID + ">");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_IR_Label_Update(sessionID, labelCategory, labelData);
			logger.info("IT_EA_IR_Label_Update() finished!<" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_IR_Label_Update() failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Sending of System Setting of EA
	 * 
	 * @Param configParamName
	 * @Param configParamValue
	 * @return 0: success
	 */

	public int send_System_Setting_Set(String configParamName, String configParamValue) {
		try {
			logger.info("IT_EA_SystemSettings_Set() starting ");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_SystemSettings_Set(sessionID, configParamName, configParamValue);
			logger.info("IT_EA_SystemSettings_Set() finished!");
			return result;

		} catch (Exception ex) {
			logger.error("IT_EA_SystemSettings_Set() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Getting of System Setting of EA
	 * 
	 * @Param configParamName
	 * @Param configParamValue
	 * @return 0: success
	 */

	public int send_System_Setting_Get(String configParamName, StringHolder configParamValue) {
		try {
			logger.info("IT_EA_SystemSettings_Get() starting ");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_SystemSettings_Get(sessionID, configParamName, configParamValue);
			logger.info("IT_EA_SystemSettings_Get() finished!");
			return result;

		} catch (Exception ex) {
			logger.error("IT_EA_SystemSettings_Get() Failed!", ex);
			configParamValue.value = "";
			return Constant.FAILURE;
		}
	}

	/**
	 * Getting of carpark information of a specific carpark
	 * 
	 * @Param carparkId
	 * @return 0: success
	 */

	public int send_PGSCarparkData_Get(String carparkId, CMSInfoDataHolder carparkInfo) {
		try {
			logger.info("ITPT_PGSCarparkData_Get() starting ");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_PGSCarparkData_Get(sessionID, carparkId, carparkInfo);
			logger.info("IT_EA_PGSCarparkData_Get() finished!");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_PGSCarparkData_Get() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Trigger of request for incident alert image snapshot from EMAS Arterial
	 * 
	 * @Param alertId
	 * @return 0: success
	 */

	public int send_AlertSnapshot_Get(String alertId) {
		try {
			logger.info("ITPT_AlertSnapshot_Get() starting ");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_AlertSnapshot_Get(sessionID, alertId);
			logger.info("IT_EA_AlertSnapshot_Get() finished!");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_AlertSnapshot_Get() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Send the fused link speed to EMAS Arterial.
	 * 
	 * @Param fusedLinkSpeedDataList
	 * @return 0: success
	 */

	public int send_FusedLinkSpeed_Set(FusedLinkSpeedData[] fusedLinkSpeedDataList) {
		try {
			logger.info("IT_EA_FusedLinkSpeed_Set() starting ");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_FusedLinkSpeed_Set(sessionID, fusedLinkSpeedDataList);
			logger.info("IT_EA_FusedLinkSpeed_Set() finished!");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_FusedLinkSpeed_Set() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Send the fused link speed to EMAS Arterial.
	 * 
	 * @Param irList
	 * @return 0: success
	 */

	public int send_IR_SetList(IncidentData[] irList) {
		try {
			logger.info("IT_EA_IR_SetList() starting ");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_IR_SetList(sessionID, irList);
			logger.info("IT_EA_IR_SetList() finished! irList=" + irList.length);
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_IR_SetList() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Forward relevant travel time from EMAS at 5 minutes interval to EMAS
	 * Arterial.
	 * 
	 * @Param travelTimeDataList
	 * @return 0: success
	 */
	public int send_TravelTime_Update(TravelTimeData[] travelTimeDataList) {
		try {
			logger.info("IT_EA_TravelTime_Update() starting. travelTimeDataList=" + travelTimeDataList.length);
			if (logger.isDebugEnabled()) {
				for (int i = 0; i < travelTimeDataList.length; i++) {
					logger.debug("TravelTimeData=" + travelTimeDataList[i].toString());
				}

			}
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_TravelTime_Update(sessionID, travelTimeDataList);
			logger.info("IT_EA_TravelTime_Update() finished!result=" + result);
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_TravelTime_Update() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Forward the complete set of GLIDE static site split plan to EMAS Arterial
	 * 
	 * @Param splitPlanStructList
	 * @return 0: success
	 */
	public int send_SitePlan_Set(SplitPlanStruct[] splitPlanStructList) {
		try {
			logger.info("IT_EA_SitePlan_Set() starting ");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_SitePlan_Set(sessionID, splitPlanStructList);
			logger.info("IT_EA_SitePlan_Set() finished!");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_SitePlan_Set() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Forward the changes to GLIDE phase time to EMAS Arterial.
	 * 
	 * @Param sitePlanStatusStructList
	 * @return 0: success
	 */
	public int send_SitePlan_Change(SitePlanStatusStruct[] sitePlanStatusStructList) {
		try {
			logger.info("IT_EA_SitePlan_Change() starting ");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_SitePlan_Change(sessionID, sitePlanStatusStructList);
			logger.info("IT_EA_SitePlan_Change() finished!");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_SitePlan_Change() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Forward the changes to GLIDE site split plan to EMAS Arterial.
	 * 
	 * @Param sitePlanStatusStructList
	 * @return 0: success
	 */

	public int send_PhaseTime_Changes(SitePhaseStatusStruct[] sitePhaseStatusStruct) {
		try {
			logger.info("IT_EA_PhaseTime_Changes() starting ");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_PhaseTime_Changes(sessionID, sitePhaseStatusStruct);
			logger.info("IT_EA_PhaseTime_Changes() finished!");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_PhaseTime_Changes() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Forward the changes to GLIDE site split plan to EMAS Arterial.
	 * 
	 * @Param sitePlanStatusStructList
	 * @return 0: success
	 */
	public int send_CycleTime_Set(SMStruct[] sMStructList) {
		try {
			logger.info("IT_EA_CycleTime_Set() starting ");

			if (logger.isDebugEnabled()) {
				for (int i = 0; i < sMStructList.length; i++) {
					logger.debug("Cycle time=" + sMStructList[i].toString());
				}
			}

			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_CycleTime_Set(sessionID, sMStructList);
			logger.info("IT_EA_CycleTime_Set() finished! =" + sMStructList.length);
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_CycleTime_Set() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Forward the changes to GLIDE site split plan to EMAS Arterial.
	 * 
	 * @Param sitePlanStatusStructList
	 * @return 0: success
	 */

	public int send_GLIDEDet_Volume_Set(GLIDEDetVolumeData[] glideDetVolumeList) {
		try {
			logger.info("IT_EA_GLIDEDet_Volume_Set() starting. glideDetVolumeList=" + glideDetVolumeList.length);

			if (logger.isDebugEnabled()) {
				for (int i = 0; i < glideDetVolumeList.length; i++) {
					logger.debug("data=" + glideDetVolumeList[i].toString());
				}
			}

			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_GLIDEDet_Volume_Set(sessionID, glideDetVolumeList);
			logger.info("IT_EA_GLIDEDet_Volume_Set() finished!. result=" + result);
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_GLIDEDet_Volume_Set() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * To request for past technical alarms
	 * 
	 * @return 0: success
	 */
	public int send_PastTechAlarm_Get(java.lang.String systemID, long startTime, long endTime,
			itransportEA.TechAlarmDataSeqHolder alarmList) {
		try {
			logger.info("IT_EA_PastTechAlarm_Get() starting ");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_PastTechAlarm_Get(sessionID, systemID, startTime, endTime, alarmList);
			logger.info(
					"IT_EA_PastTechAlarm_Get() finished! result= " + result + ", alarmList=" + alarmList.value.length);

			// print out result to log
			if (logger.isDebugEnabled()) {
				String temp = "";
				for (int i = 0; i < alarmList.value.length; i++) {
					temp = temp + alarmList.value[i].toString() + "\n";
				}
				logger.debug("IT_EA_PastTechAlarm_Get() result:\n" + temp);
			}
			logger.info("IT_EA_PastTechAlarm_Get() finished!");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_PastTechAlarm_Get() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * To request for past traffice alert
	 * 
	 * @return 0: success
	 */

	public int send_PastTrafficAlert_Get(long startTime, long endTime,
			itransportEA.TrafficAlertDataSeqHolder alertList) {
		try {
			logger.info("IT_EA_PastTrafficAlert_Get() starting ");

			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_PastTrafficAlert_Get(sessionID, startTime, endTime, alertList);

			logger.info("IT_EA_PastTrafficAlert_Get() finished! result=" + result + ", alertList="
					+ alertList.value.length);

			// print out result to log
			if (logger.isDebugEnabled()) {
				String temp = "";
				for (int i = 0; i < alertList.value.length; i++) {
					temp = temp + alertList.value[i].toString() + "\n";
				}
				logger.debug("IT_EA_PastTrafficAlert_Get() result :\n" + temp);
			}
			logger.info("IT_EA_PastTrafficAlert_Get() finished!");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_PastTrafficAlert_Get() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Configure the default VMS message for a VMS
	 * 
	 * @return 0: success
	 */

	public int send_DefaultVMSMessage(String equipmentId, VMSMsgData data) {
		try {
			logger.info("IT_EA_DefaultVMSMessage() starting ");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_DefaultVMSMessage(sessionID, equipmentId, data);
			logger.info("IT_EA_DefaultVMSMessage() finished!");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_DefaultVMSMessage() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	/**
	 * Inform EMAS Arterial to shutdown its system due to UPS failure.
	 * 
	 * @return 0: success
	 */

	public int send_Shutdown_Signal() {
		try {
			logger.info("IT_EA_Shutdown_Signal() starting ");
			long shutdownDateTime = System.currentTimeMillis();
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_Shutdown_Signal(sessionID, shutdownDateTime, Constant.SHUTDOWN_STATUS);
			logger.info("IT_EA_Shutdown_Signal() finished!");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_Shutdown_Signal() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	public int send_PastTravelTime_Get(long startTime, long endTime, itransportEA.TravelTimeDataSeqHolder ttList) {
		try {
			logger.info("IT_EA_PastTravelTime_Get() starting ");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_PastTravelTime_Get(sessionID, startTime, endTime, ttList);

			if (logger.isDebugEnabled()) {
				String temp = "";
				if (ttList.value != null) {
					for (int i = 0; i < ttList.value.length; i++)
						temp = temp + ttList.value[i].toString() + "\n";
				}
				logger.debug("IT_EA_PastTravelTime_Get() Result: \n" + temp);
			}
			logger.info("IT_EA_PastTravelTime_Get() finished!");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_PastTravelTime_Get() Failed!", ex);
			return Constant.FAILURE;
		}

	}

	public int send_TravelTime_Get(itransportEA.TravelTimeDataSeqHolder ttList) {
		try {
			logger.info("IT_EA_TravelTime_Get() starting ");
			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_TravelTime_Get(sessionID, ttList);

			if (logger.isDebugEnabled()) {
				String temp = "";
				if (ttList.value != null) {
					for (int i = 0; i < ttList.value.length; i++)
						temp = temp + ttList.value[i].toString() + "\n";
				}
				logger.debug("IT_EA_TravelTime_Get() Result: \n" + temp);
			}

			logger.info("IT_EA_TravelTime_Get() finished!");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_TravelTime_Get() Failed!", ex);
			return Constant.FAILURE;
		}

	}

	public int send_PGSPastCarparkData_Get(long startTime, long endTime) {
		try {
			logger.info("IT_EA_PGSPastCarparkData_Get(" + sessionID + "," + startTime + "," + endTime + ") starting ");

			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_PGSPastCarparkData_Get(sessionID, startTime, endTime);

			logger.info("IT_EA_PGSPastCarparkData_Get() finished!");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_PGSPastCarparkData_Get() Failed!", ex);
			return Constant.FAILURE;
		}

	}

	public int send_PastTrafficMeasure_Get(long startTime, long endTime) {
		try {
			logger.info("IT_EA_PastTrafficMeasure_Get(" + sessionID + "," + startTime + "," + endTime + ") starting ");

			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_PastTrafficMeasure_Get(sessionID, startTime, endTime);

			logger.info("IT_EA_PastTrafficMeasure_Get() finished!");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_PastTrafficMeasure_Get() Failed!", ex);
			return Constant.FAILURE;
		}

	}

	public int send_VMSDisplayAll_Poll(String systemID, itransportEA.VMSMsgDataSeqHolder msgList) {
		try {
			logger.info("IT_EA_VMSDisplayAll_Poll(" + systemID + ") starting ");

			itransport_EA_Interface object = locator.getItransport_EA_Interface();
			int result = object.ITPT_EA_VMSDisplayAll_Poll(sessionID, systemID, msgList);

			if (logger.isDebugEnabled()) {
				for (itransportEA.VMSMsgData data : msgList.value) {
					logger.debug(data.toString());
				}
			}

			logger.info("IT_EA_VMSDisplayAll_Poll() finished!");
			return result;
		} catch (Exception ex) {
			logger.error("IT_EA_VMSDisplayAll_Poll() Failed!", ex);
			return Constant.FAILURE;
		}
	}

	public boolean isConnected() {
		return (sessionID != -1);
	}
}
