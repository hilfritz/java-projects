package itransportEA.oim.intf.ea.util;

import itransport.utils.StringUtil;
import itransportEA.AdjustedSpeedData;
import itransportEA.AlertSnapshotData;
import itransportEA.CMSInfoData;
import itransportEA.EquipStatusData;
import itransportEA.IncidentData;
import itransportEA.LOSData;
import itransportEA.RemoteCtrlData;
import itransportEA.TechAlarmData;
import itransportEA.TrafficAlertData;
import itransportEA.TrafficMeasureData;
import itransportEA.VMSMsgData;

/**
 * <p>
 * Title: Recorder
 * </p>
 * <p>
 * Description: Format the logging and display parameter's content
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

public class Recorder {

	private Recorder() {
	}

	/**
	 * This method is used to format login parameters message when login system
	 * 
	 * @param user     username for login
	 * @param password passworf for login
	 * @return a formated message (in one line) to be logged and displayed
	 */
	public static String getRecord(String user, String password) {
		final StringBuffer buffer = new StringBuffer("Parameters passed in : userName=");
		buffer.append(user);
		buffer.append(", password=");
		buffer.append(password);
		return buffer.toString();
	}

	/**
	 * This method formats the IR details passed in and going to convert to T_ELS
	 * format
	 * 
	 * @param sessionID    Client session ID
	 * @param incidentData IR data passed from and to Stub with data type
	 *                     "IncidentData"
	 * @return a one line string shows the details of IR passed in from Stub
	 */
	public static String getIRecord(int sessionID, IncidentData incidentData) {
		final StringBuffer buffer = new StringBuffer("Session ID: =");
		buffer.append(sessionID);
		buffer.append(",(IncidentData) = ");
		buffer.append(incidentData.toString());
		return buffer.toString();
	}

	public static String getIncidentList(IncidentData[] list) {
		final StringBuffer buffer = new StringBuffer("IncidentData: =");
		for (int i = 0; i < list.length; i++) {
			buffer.append("<");
			buffer.append(StringUtil.convertTo1Line(list[i].toString()));
			if (i == list.length - 1)
				buffer.append(">");
			else
				buffer.append("> ,");
		}
		return buffer.toString();

	}

	public static String getEquipStatusRecord_init(EquipStatusData[] statusList) {
		final StringBuffer buffer = new StringBuffer("Equip Status (Initialization): < ");
		for (int i = 0; i < statusList.length; i++) {
			EquipStatusData status = statusList[i];
			buffer.append(status.toString());
		}

		return buffer.toString();
	}

	public static String getRemoteControlRecord(String execID, RemoteCtrlData data) {
		final StringBuffer buffer = new StringBuffer("Remote Control:  (" + execID + ") ");
		buffer.append(data.toString());
		return buffer.toString();
	}

	public static String getPeriodTask(Object key) {
		int index = Integer.parseInt(key.toString());
		String taskName = "";
		switch (index) {
		case Constant.PING_EA_PERIOD_TASK:
			taskName = "< EA Ping >";
			break;
		case Constant.PING_OIE_PERIOD_TASK:
			taskName = "< OIE Ping >";
			break;
		case Constant.NAMING_SERVICE_PERIOD_TASK:
			taskName = "< Name Server WatchDog >";
			break;
		case Constant.EA_STATUS_POLL_PERIOD_TASK:
			taskName = "< EA Status Poll All >";
			break;
		case Constant.EA_TRAVEL_TIME_UPDATE_TASK:
			taskName = "< EA TRAVEL TIME timer >";
			break;
		}
		return taskName;
	}

	public static String getTrafficDataRecord(TrafficMeasureData[] list) {
		final StringBuffer buffer = new StringBuffer("Traffic data: < ");
		for (int i = 0; i < list.length; i++) {
			TrafficMeasureData data = list[i];
			buffer.append(data.toString());

			if (i == (list.length - 1))
				buffer.append(">");
			else
				buffer.append(",");
		}
		return buffer.toString();

	}

	public static String getVMSMessageRecord(int sessionID, VMSMsgData data) {
		final StringBuffer buffer = new StringBuffer("VMS Message (" + sessionID + "): =");
		buffer.append(data.toString());
		return buffer.toString();
	}

	/**
	 * format the message details of a traffic alert
	 * 
	 * @param alert a traffic alert with data type TrafficAlertData
	 * @return one line string of a traffic alert
	 */
	public static String getTrafficAlertRecord(TrafficAlertData alert) {
		final StringBuffer buffer = new StringBuffer("Traffic Alert: < ");
		buffer.append(alert.toString());
		buffer.append(alert.laneAffected + ">");
		return buffer.toString();
	}

	public static String getVMSLibraryF2P(VMSMsgData[] list) {
		final StringBuffer buffer = new StringBuffer("VMS Library: ");
		for (int i = 0; i < list.length; i++) {
			buffer.append("<");
			buffer.append(list[i].toString());
			if (i == list.length - 1)
				buffer.append(">");
			else
				buffer.append("> ,");
		}
		return buffer.toString();
	}

	public static String getEquipStatusRecord(EquipStatusData status) {
		final StringBuffer buffer = new StringBuffer("Equip Status: < ");
		buffer.append(status.equipID + "|");
		buffer.append(status.equipType + "|");
		buffer.append(status.statusCode + "|");
		buffer.append(status.detTime + "|");
		buffer.append(status.statusValue + ">");
		return buffer.toString();
	}

	/**
	 * format the message details of a technical alarm
	 * 
	 * @param alarm a Technical alarm, data type is TechAlarmData
	 * @return one line string of a technical alarm
	 */
	public static String getTechAlarmSendingRecord(TechAlarmData alarm) {
		final StringBuffer buffer = new StringBuffer("Technical Alarm: < ");
		buffer.append(alarm.equipID + "|");
		buffer.append(alarm.alarmCode + "|");
		buffer.append(alarm.detTime + "|");
		buffer.append(alarm.failureClass + "|");
		buffer.append(alarm.status + ">");
		return buffer.toString();
	}

	public static String getTechAlarm_pending(TechAlarmData[] alarmList) {
		final StringBuffer buffer = new StringBuffer("Technical Alarms: < ");
		for (int i = 0; i < alarmList.length; i++) {
			TechAlarmData alarm = alarmList[i];
			buffer.append(alarm.equipID + "|");
			buffer.append(alarm.alarmCode + "|");
			buffer.append(alarm.detTime + "|");
			buffer.append(alarm.failureClass + "|");
			if (i == (alarmList.length - 1))
				buffer.append(alarm.status + ">");
			else
				buffer.append(alarm.status + ",");
		}
		return buffer.toString();
	}

	/**
	 * format the message details of a traffic alert
	 * 
	 * @param alert a traffic alert with data type TrafficAlertData
	 * @return one line string of a traffic alert
	 */
	public static String getTrafficAlertRecord(TrafficAlertData[] alert) {
		final StringBuffer buffer = new StringBuffer("Traffic Alert: ");
		for (TrafficAlertData data : alert) {
			buffer.append("<");
			buffer.append(data.toString());
			buffer.append(data.laneAffected + ">");
		}
		return buffer.toString();
	}

	public static String getCMSInfoData(CMSInfoData[] cmsInfoData) {
		final StringBuffer buffer = new StringBuffer("CMSInfoData: ");
		for (CMSInfoData data : cmsInfoData) {
			buffer.append("<");
			buffer.append(data.toString());
			buffer.append(">");
		}
		return buffer.toString();
	}

	public static String getLOSData(LOSData[] losDataList) {
		final StringBuffer buffer = new StringBuffer("LosDataList :");
		for (LOSData data : losDataList) {
			buffer.append("<");
			buffer.append(data.toString());
			buffer.append(">");
		}
		return buffer.toString();
	}

	public static String getAdjustedSpeedData(AdjustedSpeedData[] adjustedSpeedData) {
		final StringBuffer buffer = new StringBuffer("AdjustedSpeedData :");
		for (AdjustedSpeedData data : adjustedSpeedData) {
			buffer.append("<");
			buffer.append(data.toString());
			buffer.append(">");
		}
		return buffer.toString();
	}

	public static String getAlertSnapshotData(AlertSnapshotData alertSnapshotData) {
		final StringBuffer buffer = new StringBuffer("AlertSnapshotData :");

		buffer.append("<");
		buffer.append(alertSnapshotData.alertID);
		buffer.append("{");
		for (int i = 0; i < alertSnapshotData.snapshotFile.length; i++) {
			buffer.append(alertSnapshotData.snapshotFile[i]);
			if (i < alertSnapshotData.snapshotFile.length - 1) {
				buffer.append(",");
			}
		}
		buffer.append("}");
		buffer.append(">");

		return buffer.toString();
	}

}