package itransportEA.oim.intf.ea.function;

import org.apache.log4j.Logger;

import itransportEA.AdjustedSpeedData;
import itransportEA.AlertSnapshotData;
import itransportEA.CMSInfoData;
import itransportEA.EquipStatusData;
import itransportEA.LOSData;
import itransportEA.TechAlarmData;
import itransportEA.TrafficAlertData;
import itransportEA.TrafficMeasureData;
import itransportEA.Traffic_Alert_EA;
import itransportEA.TravelTimeData;
import itransportEA.VMSMsgData;
import itransportEA.oim.intf.ea.corba.client.OIEClient;
import itransportEA.oim.intf.ea.util.BeanFactory;
import itransportEA.oim.intf.ea.util.Constant;
import itransportEA.oim.intf.ea.util.EAUtil;
import itransportEA.oim.intf.ea.util.helper.DataHelper;

/**
 * <p>
 * Title: ExternalProcessor
 * </p>
 * <p>
 * Description:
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

public class ExternalProcessor {

	private OIEClient client = BeanFactory.getOIEITClient();
	private static Logger logger = Logger.getLogger(ExternalProcessor.class);

	public int process_Equip_Status_All(String systemID, EquipStatusData[] statusList) {
		try {
			return client.send_Equip_Status_InitialAll(systemID, statusList);

		} catch (Exception e) {
			logger.error("process_Equip_Status_All() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}
	}

	public int process_Traffic_Measure(TrafficMeasureData[] tmList) {
		try {
			itransportEA.EATrafficMeasure[] tlist = new itransportEA.EATrafficMeasure[tmList.length];
			for (int i = 0; i < tmList.length; i++) {
				itransportEA.EATrafficMeasure ea = DataHelper.EA_Traffic_Measure_Data(tmList[i]);
				tlist[i] = ea;
			}
			int result = client.send_Traffic_Measure(tlist);
			return EAUtil.convertReply2EA(result);

		} catch (Exception e) {
			logger.error("process_Traffic_Measure() failed!", e);
			return Constant.FAILURE_SYSTEM; //
		}
	}

	public int process_Traffic_Alert(TrafficAlertData taData) {
		try {
			Traffic_Alert_EA alert = DataHelper.Traffic_Alert_ST_Data(taData);
			return client.send_Traffic_Alert(alert);

		} catch (Exception e) {
			logger.error("process_Traffic_Alert() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}
	}

	public int process_Equip_Status(String classID, EquipStatusData[] status) {
		try {
			return client.send_Equip_Status(classID, status);

		} catch (Exception e) {
			logger.error("process_Equip_Status() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}

	}

	public int process_VMSMessage_InitialAll(String systemID, VMSMsgData[] vmsMsgData) {
		return client.send_VMSMessage_InitialAll(systemID, vmsMsgData);
	}

	public int process_VMSMessage_Update(String equipType, String equipmentId, VMSMsgData vmsMsgData) {
		try {
			int result = client.send_VMSMessage_Update(equipType, equipmentId, vmsMsgData);
			return result;
		} catch (Exception e) {
			logger.error("process_VMSMessage_Update() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}
	}

	public int process_Tech_Alarm_Pending(TechAlarmData[] alarmList) {
		try {
			int result = client.send_Tech_Alarm_Pending(alarmList);
			return result;
		} catch (Exception e) {
			logger.error("process_Tech_Alarm_Pending() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}
	}

	public int process_TrafficAlert_Pending(TrafficAlertData[] alertList) {

		try {
			int result = client.send_TrafficAlert_Pending(alertList);
			return result;
		} catch (Exception e) {
			logger.error("process_End_Of_InitialSending() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}
	}

	public int process_Equip_Status_InitialAll(String systemID, EquipStatusData[] status) {

		try {
			int result = client.send_Equip_Status_InitialAll(systemID, status);
			return result;
		} catch (Exception e) {
			logger.error("process_Equip_Status_InitialAll() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}
	}

	public int process_Tech_Alarm(TechAlarmData[] alarmList) {
		try {
			int result = client.send_Tech_Alarm(alarmList);
			return result;
		} catch (Exception e) {
			logger.error("process_Tech_Alarm() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}
	}

	public int process_End_Of_InitialSending() {

		try {
			int result = client.send_End_Of_InitialSending();
			return result;
		} catch (Exception e) {
			logger.error("process_End_Of_InitialSending() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}
	}

	public int process_RemoteCtrl_Resp(String execID, String cmdID, int execStatus) {

		try {
			int result = client.send_RemoteCtrl_Resp(execID, cmdID, execStatus);
			return result;
		} catch (Exception e) {
			logger.error("process_RemoteCtrl_Resp() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}
	}

	public int process_TravelTime_Update(TravelTimeData[] ttList) {
		try {
			return client.send_TravelTime_Update(ttList);
		} catch (Exception e) {
			logger.error("process_TravelTime_Update() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}
	}

	public int process_PGSCarparkData_Set(CMSInfoData[] cmsInfoDataList) {
		try {
			int result = client.send_PGSCarparkData_Set(cmsInfoDataList);
			return result;
		} catch (Exception e) {
			logger.error("process_PGSCarparkData_Set() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}
	}

	public int process_LOS_Set(LOSData[] losDataList) {
		try {
			int result = client.send_LOS_Set(losDataList);
			return result;
		} catch (Exception e) {
			logger.error("process_LOS_Set() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}
	}

	public int process_AdjustedSpeed_Set(AdjustedSpeedData[] adjustedSpeedDataList) {
		try {
			int result = client.send_AdjustedSpeed_Set(adjustedSpeedDataList);
			return result;
		} catch (Exception e) {
			logger.error("process_AdjustedSpeed_Set() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}
	}

	public int process_PGSPastCarparkData_Start(int numOfCarpark) {
		try {
			int result = client.send_PGSPastCarparkData_Start(numOfCarpark);
			return result;
		} catch (Exception e) {
			logger.error("process_PGSPastCarparkData_Start() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}
	}

	public int process_PGSPastCarparkData_End() {
		try {
			int result = client.send_PGSPastCarparkData_End();
			return result;
		} catch (Exception e) {
			logger.error("process_PGSPastCarparkData_End() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}
	}

	public int process_AlertSnapshot(String alertID, AlertSnapshotData snapshot) {

		try {
			int result = client.send_AlertSnapshot(alertID, snapshot);
			return result;
		} catch (Exception e) {
			logger.error("process_AlertSnapshot() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}
	}

	public int process_PGSPastCarparkData_Set(CMSInfoData[] carparkInfoList) {

		try {
			int result = client.send_PGSPastCarparkData_Set(carparkInfoList);
			return result;
		} catch (Exception e) {
			logger.error("process_PGSPastCarparkData_Set() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}

	}

	public int process_PastTrafficMeasure_Start(int numOfDetectors) {
		try {
			int result = client.send_PastTrafficMeasure_Start(numOfDetectors);
			return result;
		} catch (Exception e) {
			logger.error("process_PastTrafficMeasure_Start() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}
	}

	public int process_PastTrafficMeasure_End() {
		try {
			int result = client.send_PastTrafficMeasure_End();
			return result;
		} catch (Exception e) {
			logger.error("process_PastTrafficMeasure_End() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}
	}

	public int process_PastTrafficMeasure_Set(TrafficMeasureData[] tmList) {

		try {
			itransportEA.EATrafficMeasure[] tlist = new itransportEA.EATrafficMeasure[tmList.length];
			for (int i = 0; i < tmList.length; i++) {
				itransportEA.EATrafficMeasure ea = DataHelper.EA_Traffic_Measure_Data(tmList[i]);
				tlist[i] = ea;
			}

			int result = client.send_PastTrafficMeasure_Set(tlist);
			return result;
		} catch (Exception e) {
			logger.error("process_PastTrafficMeasure_Set() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}
	}

}