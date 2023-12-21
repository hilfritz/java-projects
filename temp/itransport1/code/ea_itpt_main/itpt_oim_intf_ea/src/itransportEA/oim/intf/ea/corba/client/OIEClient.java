package itransportEA.oim.intf.ea.corba.client;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.EA_OI_Interface;
import itransportEA.AdjustedSpeedData;
import itransportEA.AlertSnapshotData;
import itransportEA.CMSInfoData;
import itransportEA.EATrafficMeasure;
import itransportEA.EquipStatusData;
import itransportEA.LOSData;
import itransportEA.TechAlarmData;
import itransportEA.Tech_Alarm_EA;
import itransportEA.TrafficAlertData;
import itransportEA.Traffic_Alert_EA;
import itransportEA.TravelTimeData;
import itransportEA.VMSMsgData;
import itransportEA.oim.intf.ea.util.Constant;
import itransportEA.oim.intf.ea.util.ServiceLocator;
import itransportEA.oim.intf.ea.util.helper.DataHelper;

/**
 * <p>Title: OIEITClient</p>
 * <p>Description: OIE Interface client, communicate with the server on the Stub</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company: Steria Asia Pte Ltd</p>
 * @author Rong Ji Lim
 * @version 1.0
 */

/*************************
 * Code Change History ***********************
 *********************************************************************/
public class OIEClient {

	private ServiceLocator locator = ServiceLocator.getInstance();

	private static Logger logger = Logger.getLogger(OIEClient.class);

	private static boolean connected = false;

	public boolean isConnected() {
		return connected;
	}

	public int ping() {

		try {
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			logger.info("IT_OI_Ping() starting...");
			if (!isConnected()) {
				locator.clear();
			}
			int result = object.EA_OI_Ping();
			connected = true;
			logger.info("IT_OI_Ping() done! (" + result + ")");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_Ping() failed! OIE-IT link down!", ex);
			connected = false;
			return Constant.FAILURE;
		}
	}

	/**
	 * Inform OIE the link betweeb Stub and Interface has already down
	 * 
	 * @return 0 : success
	 */
	public int send_LinkDown() {
		try {
			logger.info("IT_OI_LinkDown() starting...");
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_LinkDown();
			logger.info("IT_OI_LinkDown() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_LinkDown() Failed", ex);
			return Constant.FAILURE;
		}
	}

	public int send_LinkUp() {
		try {
			logger.info("IT_OI_LinkUp() starting...");
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_LinkUp();
			logger.info("IT_OI_LinkUp() done! <" + result + ">");
			return result;

		} catch (Exception ex) {
			logger.error("IT_OI_LinkUp() Failed", ex);
			return Constant.FAILURE;
		}
	}

	public int send_PastTrafficMeasure_Set(EATrafficMeasure[] tlist) {
		try {
			logger.info("IT_OI_PastTrafficMeasure_Set() starting...");
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_PastTrafficMeasure_Set(tlist);
			logger.info("IT_OI_PastTrafficMeasure_Set() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_PastTrafficMeasure_Set() failed!", ex);
			return Constant.FAILURE;
		}

	}

	public int send_PastTrafficMeasure_Start(int numOfDetectors) {
		try {
			logger.info("IT_OI_PastTrafficMeasure_Start() starting...");
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_PastTrafficMeasure_Start(numOfDetectors);
			logger.info("IT_OI_PastTrafficMeasure_Start() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_PastTrafficMeasure_Start() failed!", ex);
			return Constant.FAILURE;
		}

	}

	public int send_PastTrafficMeasure_End() {
		try {
			logger.info("IT_OI_PastTrafficMeasure_End() starting...");
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_PastTrafficMeasure_End();
			logger.info("IT_OI_PastTrafficMeasure_End() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_PastTrafficMeasure_End() failed!", ex);
			return Constant.FAILURE;
		}

	}

	public int send_Traffic_Measure(EATrafficMeasure[] tlist) {
		try {
			logger.info("IT_OI_Traffice_Measure() starting...");
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_Traffic_Measure(tlist);
			logger.info("IT_OI_Traffic_Measure() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_Traffic_Measure() failed!", ex);
			return Constant.FAILURE;
		}

	}

	public int send_PGSPastCarparkData_Set(CMSInfoData[] carparkInfoList) {
		try {
			logger.info("IT_OI_PGSPastCarparkData_Set() starting...");
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_PGSCarparkData_Set(carparkInfoList);
			logger.info("IT_OI_PGSPastCarparkData_Set() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_PGSPastCarparkData_Set() failed!", ex);
			return Constant.FAILURE;
		}

	}

	public int send_AlertSnapshot(String alertId, AlertSnapshotData snapShotData) {
		try {
			logger.info("IT_OI_AlertSnapshot() starting...");

			if (logger.isDebugEnabled())
				logger.debug("IT_OI_Alert Snapshot Data : \n" + snapShotData.toString());
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_AlertSnapshot(alertId, snapShotData);
			logger.info("IT_OI_AlertSnapshot() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_AlertSnapshot() failed!", ex);
			return Constant.FAILURE;
		}

	}

	public int send_PGSPastCarparkData_End() {
		try {
			logger.info("IT_OI_PGSPastCarparkData_End() starting...");
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_PGSPastCarparkData_End();
			logger.info("IT_OI_PGSPastCarparkData_End() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_PGSPastCarparkData_End() failed!", ex);
			return Constant.FAILURE;
		}

	}

	public int send_PGSPastCarparkData_Start(int numOfCarpark) {
		try {
			logger.info("IT_OI_PGSPastCarparkData_Start() starting...");
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_PGSPastCarparkData_Start(numOfCarpark);
			logger.info("IT_OI_PGSPastCarparkData_Start() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_PGSPastCarparkData_Start() failed!", ex);
			return Constant.FAILURE;
		}

	}

	public int send_AdjustedSpeed_Set(AdjustedSpeedData[] adjustedSpeedDataList) {
		try {
			logger.info("IT_OI_AdjustedSpeed_Set() starting...");
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_AdjustedSpeed_Set(adjustedSpeedDataList);
			logger.info("IT_OI_AdjustedSpeed_Set() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_AdjustedSpeed_Set() failed!", ex);
			return Constant.FAILURE;
		}

	}

	public int send_LOS_Set(LOSData[] losDataList) {
		try {
			logger.info("IT_OI_LOS_Set() starting...");
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_LOS_Set(losDataList);
			logger.info("IT_OI_LOS_Set() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_LOS_Set() failed!", ex);
			return Constant.FAILURE;
		}

	}

	public int send_PGSCarparkData_Set(CMSInfoData[] cmsInfoDataList) {
		try {
			logger.info("IT_OI_PGSCarparkData_Set() starting...");
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_PGSCarparkData_Set(cmsInfoDataList);
			logger.info("IT_OI_PGSCarparkData_Set() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_PGSCarparkData_Set() failed!", ex);
			return Constant.FAILURE;
		}

	}

	public int send_TravelTime_Update(TravelTimeData[] ttList) {
		try {
			logger.info("IT_OI_TravelTime_Update() starting...");
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_TravelTime_Update(ttList);
			logger.info("IT_OI_TravelTime_Update() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_TravelTime_Update() failed!", ex);
			return Constant.FAILURE;
		}

	}

	public int send_RemoteCtrl_Resp(String execID, String cmdID, int execStatus) {
		try {
			logger.info("IT_OI_RemoteCtrl_Resp() starting...");
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_RemoteCtrl_Resp(execID, cmdID, execStatus);
			logger.info("IT_OI_RemoteCtrl_Resp() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_RemoteCtrl_Resp() failed!", ex);
			return Constant.FAILURE;
		}

	}

	public int send_End_Of_InitialSending() {
		try {
			logger.info("IT_OI_End_Of_InitialSending() starting...");
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_End_Of_InitialSending();
			logger.info("IT_OI_End_Of_InitialSending() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_End_Of_InitialSending() failed!", ex);
			return Constant.FAILURE;
		}

	}

	public int send_VMSMessage_InitialAll(String systemID, VMSMsgData[] vmsMsgData) {
		try {
			logger.info("IT_OI_VMSMessage_InitialAll() starting...");
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();

			int result = object.EA_OI_VMSMessage_InitialAll(systemID, vmsMsgData);
			logger.info("IT_OI_VMSMessage_InitialAll() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_VMSMessage_InitialAll() failed!", ex);
			return Constant.FAILURE;
		}
	}

	public int send_VMSMessage_Update(String equipType, String equipmentId, VMSMsgData vmsMsgData) {
		try {
			logger.info("IT_OI_VMSMessage_Update() starting...");
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_VMSMessage_Update(equipType, equipmentId, vmsMsgData);
			logger.info("IT_OI_VMSMessage_Update() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_VMSMessage_InitialAll() failed!", ex);
			return Constant.FAILURE;
		}
	}

	public int send_Traffic_Alert(Traffic_Alert_EA alert) {
		try {
			logger.info("IT_OI_Traffic_Alert() starting...");
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_Traffic_Alert(alert);
			logger.info("IT_OI_Traffic_Alert() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_Traffic_Alert() failed!", ex);
			return Constant.FAILURE;
		}
	}

	public int send_TrafficAlert_Pending(TrafficAlertData[] alertList) {
		try {
			logger.info("IT_OI_Traffic_Alert_Pending() starting...");
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_TrafficAlert_Pending(alertList);
			logger.info("Traffic_Alert_Pending() done! <" + result + ">");
			return result;

		} catch (Exception ex) {
			logger.error("Traffic_Alert_Pending() failed!", ex);
			return Constant.FAILURE;
		}
	}

	public int send_Tech_Alarm(TechAlarmData[] alarmList) {
		try {
			logger.info("Tech_Alarm() starting...");
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			Tech_Alarm_EA[] aList = new Tech_Alarm_EA[alarmList.length];

			for (int i = 0; i < aList.length; i++) {
				aList[i] = DataHelper.Tech_Alarm_Data(alarmList[i]);
			}

			int result = object.EA_OI_Tech_Alarm(aList);
			logger.info("IT_OI_Tech_Alarm() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_Tech_Alarm() failed!", ex);
			return Constant.FAILURE;
		}
	}

	public int send_Tech_Alarm_Pending(TechAlarmData[] alarmList) {
		try {
			logger.info("IT_OI_Tech_Alarm_Pending() starting... alarm list size = " + alarmList.length);
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			Tech_Alarm_EA[] aList = new Tech_Alarm_EA[alarmList.length];

			for (int i = 0; i < aList.length; i++) {
				aList[i] = DataHelper.Tech_Alarm_Data(alarmList[i]);
			}

			int result = object.EA_OI_TechAlarm_Pending(aList);
			logger.info("IT_OI_Tech_Alarm_Pending() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_Tech_Alarm_Pending() failed!", ex);
			return Constant.FAILURE;
		}

	}

	public int send_Equip_Status_InitialAll(String systemID, EquipStatusData[] status) {
		try {
			logger.info("IT_OI_Equip_Status_InitialAll() starting...");
			// Send to OIE

			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_Equip_Status_InitialAll(systemID, status);
			logger.info("IT_OI_Equip_Status_InitialAll() done! <" + result + ">");
			return result;
		} catch (Exception ex) {
			logger.error("IT_OI_Equip_Status_InitialAll() failed!", ex);
			return Constant.FAILURE;
		}
	}

	public int send_Equip_Status(String classID, EquipStatusData[] status) {
		try {
			logger.info("IT_OI_Equip_Status() starting...");
			// Send to OIE
			EA_OI_Interface object = locator.getEA_OIE_Interface();
			int result = object.EA_OI_Equip_Status(classID, status);
			logger.info("IT_OI_Equip_Status() done! <" + result + ">");
			return result;

		} catch (Exception ex) {
			logger.error("IT_OI_Equip_Status() failed!", ex);
			return Constant.FAILURE;
		}

	}

}