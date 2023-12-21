package itransport.oim.intf.st.util;

import itransport.ActionPlan_ST;
import itransport.RemoteCtrlData_ST;
import itransport.T_CMD;
import itransport.T_ELS;
import itransport.T_ST_VMS;
import itransport.oim.intf.st.buffer.STEquipMappingManager;
import itransport.utils.StringUtil;
import itransportITPMS.ActionPlanData;
import itransportITPMS.EquipStatusData;
import itransportITPMS.IncidentData;
import itransportITPMS.LabelData;
import itransportITPMS.PlantReadingData;
import itransportITPMS.PredefPlanData;
import itransportITPMS.ReadingAlarmData;
import itransportITPMS.RemoteCtrlData;
import itransportITPMS.TechAlarmData;
import itransportITPMS.TrafficAlertData;
import itransportITPMS.TrafficMeasureData;
import itransportITPMS.VMSMsgData;

/**
 * <p>
 * Title: Recorder
 * </p>
 * <p>
 * Description: Format the logging and display parameter's content
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Huang Bo
 * @version 1.0
 */

public class Recorder {

	private Recorder() {
	}

	/**
	 * This method is used to format login parameters message when login system
	 * 
	 * @param user
	 *            username for login
	 * @param password
	 *            passworf for login
	 * @return a formated message (in one line) to be logged and displayed
	 */
	public static String getRecord(final String user, final String password) {
		final StringBuffer buffer = new StringBuffer("Parameters passed in : userName=");
		buffer.append(user);
		buffer.append(", password=");
		buffer.append(password);
		return buffer.toString();
	}

	/**
	 * This method formats the IR details passed in and going to convert to T_ELS format
	 * 
	 * @param sessionID
	 *            Client session ID
	 * @param incidentData
	 *            IR data passed from and to Stub with data type "IncidentData"
	 * @return a one line string shows the details of IR passed in from Stub
	 */
	public static String getIRecord(final int sessionID, final IncidentData incidentData) {
		final StringBuffer buffer = new StringBuffer("Session ID: =");
		buffer.append(sessionID);
		buffer.append(",(IncidentData) = ");
		buffer.append(incidentData);
		return buffer.toString();
	}

	public static String getIRecord(final T_ELS ir) {
		final StringBuffer buffer = new StringBuffer("(T_ELS) = ");
		// buffer.append(StringUtil.convertTo1Line(ir.toString()));
		buffer.append(ir);
		return buffer.toString();
	}

	/**
	 * Format the log and display message of remoter control
	 * 
	 * @param rcList
	 *            A integer array stored the list of remote control command
	 * @return one line message of remote control list
	 */
	public static String getRemoteControlRecord(final String execID, final String[] equipID, final String[] cmdCode,
			final String[] cv) {
		final StringBuffer buffer = new StringBuffer("Remote Control:  (" + execID + ") ");
		if (equipID != null) {
			for (int i = 0; i < equipID.length; i++) {
				buffer.append("{" + equipID[i]);
				buffer.append("|" + cmdCode[i]);
				buffer.append("|" + cv[i] + "}");
			}
		}
		return buffer.toString();
	}

	public static String getRemoteControlRecord(final String execID, final RemoteCtrlData[] list) {
		final StringBuffer buffer = new StringBuffer("Remote Control:  (" + execID + ") ");
		if (list != null) {
			for (int i = 0; i < list.length; i++) {
				RemoteCtrlData data = new RemoteCtrlData();
				data = list[i];
				buffer.append(data).append(",");
			}
		}
		return buffer.toString();
	}

	public static String getRemoteControlResRecord(final int[] res) {
		final StringBuffer buffer = new StringBuffer("{");
		if (res != null) {
			for (int i = 0; i < res.length; i++) {
				if (i == res.length - 1) {
					buffer.append(res[i] + "}");
				} else {
					buffer.append(res[i] + ",");
				}
			}
		}
		return buffer.toString();
	}

	/**
	 * format the message details of a technical alarm
	 * 
	 * @param alarm
	 *            a Technical alarm, data type is TechAlarmData
	 * @return one line string of a technical alarm
	 */
	public static String getTechAlarmSendingRecord(final TechAlarmData alarm) {
		final StringBuffer buffer = new StringBuffer("Technical Alarm: < ");
		if (alarm != null) {
			buffer.append(alarm.equipID + "|");
			buffer.append(alarm.alarmCode + "|");
			buffer.append(alarm.detTime + "|");
			buffer.append(alarm.failureClass + "|");
			buffer.append(alarm.status + ">");
		}
		return buffer.toString();
	}

	public static String getTechAlarm_pending(final TechAlarmData[] alarmList) {
		final StringBuffer buffer = new StringBuffer("Technical Alarms: < ");
		if (alarmList != null) {
			for (int i = 0; i < alarmList.length; i++) {
				final TechAlarmData alarm = alarmList[i];
				buffer.append("(" + i + 1 + ")" + alarm.equipID + "|");
				buffer.append(alarm.alarmCode + "|");
				buffer.append(alarm.detTime + "|");
				buffer.append(alarm.failureClass + "|");
				if (i == (alarmList.length - 1)) {
					buffer.append(alarm.status + ">");
				} else {
					buffer.append(alarm.status + ",");
				}
			}
		}
		return buffer.toString();
	}

	public static String getAlarmAckRecord(final String equipmentID, final String failureClass, final String alarmCode) {

		final StringBuffer buffer = new StringBuffer("Technical Alarm: < ");
		buffer.append(equipmentID + "|");
		buffer.append(failureClass + "|");
		buffer.append(alarmCode + ">");
		return buffer.toString();
	}

	/**
	 * format the message details of a Reading alarm
	 * 
	 * @param alarm
	 *            a Reading alarm, data type is ReadingAlarmData
	 * @return one line string of a Reading alarm
	 */
	public static String getReadingAlarmSendingRecord(final ReadingAlarmData alarm) {
		return alarm.toString();
		/*
		 * final StringBuffer buffer = new StringBuffer("Reading Alarm: < "); buffer.append(alarm.equipID+"|");
		 * buffer.append(alarm.alarmCode+"|"); buffer.append(alarm.detTime+"|"); buffer.append(alarm.failureClass+"|");
		 * buffer.append(alarm.status+">"); return buffer.toString();
		 */
	}

	public static String getReadingAlarm_pending(final ReadingAlarmData[] alarmList) {
		final StringBuffer buffer = new StringBuffer("Reading Alarms: < ");
		if (alarmList != null) {
			for (int i = 0; i < alarmList.length; i++) {
				final ReadingAlarmData alarm = alarmList[i];
				buffer.append("(" + i + 1 + ")" + alarm.equipID + "|");
				buffer.append(alarm.alarmCode + "|");
				buffer.append(alarm.detTime + "|");
				buffer.append(alarm.failureClass + "|");
				if (i == (alarmList.length - 1)) {
					buffer.append(alarm.status + ">");
				} else {
					buffer.append(alarm.status + ",");
				}
			}
		}
		return buffer.toString();
	}

	public static String getTrafficDataRecord(final TrafficMeasureData[] list) {
		final StringBuffer buffer = new StringBuffer("Traffic data: < ");
		if (list != null) {
			for (int i = 0; i < list.length; i++) {
				final TrafficMeasureData data = list[i];
				buffer.append(data.toString());

				if (i == (list.length - 1)) {
					buffer.append(">");
				} else {
					buffer.append(",");
				}
			}
		}
		return buffer.toString();

	}

	/**
	 * format the message details of a traffic alert
	 * 
	 * @param alert
	 *            a traffic alert with data type TrafficAlertData
	 * @return one line string of a traffic alert
	 */
	public static String getTrafficAlertRecord(final TrafficAlertData alert) {
		final StringBuffer buffer = new StringBuffer("Traffic Alert: < ");
		buffer.append(alert);
		return buffer.toString();
	}

	public static String getTrafficAlert_pending(final TrafficAlertData[] alarmList) {
		final StringBuffer buffer = new StringBuffer("Traffic Alerts: < ");
		if (alarmList != null) {
			for (int i = 0; i < alarmList.length; i++) {
				final TrafficAlertData alert = alarmList[i];
				buffer.append(alert.equipID + "|");
				buffer.append(alert.alertID + "|");
				buffer.append(alert.detTime + "|");
				buffer.append(alert.incidentType + "|");
				if (i == (alarmList.length - 1)) {
					buffer.append(alert.laneAffected + ">");
				} else {
					buffer.append(alert.laneAffected + ",");
				}
			}
		}
		return buffer.toString();
	}

	public static String getPlantReadingRecord(final PlantReadingData reading) {
		final StringBuffer buffer = new StringBuffer("Plant Reading: < ");
		if (reading != null) {
			buffer.append(reading.equipID + "|");
			buffer.append(reading.equipType + "|");
			buffer.append(reading.detTime + "|");
			buffer.append(reading.readingCode + "|");
			buffer.append(reading.readingValue.toString());
		}
		buffer.append(">");
		return buffer.toString();
	}

	public static String getEquipStatusRecord(final EquipStatusData status) {
		final StringBuffer buffer = new StringBuffer("Equip Status: < ");
		if (status != null) {
			buffer.append(status.equipID + "|");
			buffer.append(status.equipType + "|");
			buffer.append(status.statusCode + "|");
			buffer.append(status.detTime + "|");
			buffer.append(status.statusValue.toString());
		}
		buffer.append(">");
		return buffer.toString();
	}

	public static String getEquipStatusRecord_init(final EquipStatusData[] statusList) {
		final StringBuffer buffer = new StringBuffer("Equip Status (Initialization): < ");
		if (statusList != null) {
			for (int i = 0; i < statusList.length; i++) {
				final EquipStatusData status = statusList[i];
				buffer.append(status.toString());
			}
		}

		return buffer.toString();
	}

	public static String getMappingRecord(final STEquipMappingManager manager) {
		final StringBuffer buffer = new StringBuffer("Equip Mapping: < ");
		buffer.append("DET_00_20601-" + STEquipMappingManager.getInstance().getLinkID("DET_00_20601") + ">");
		buffer.append("< DET_00_20602-" + STEquipMappingManager.getInstance().getLinkID("DET_00_20602") + ">");
		buffer.append("< DET_00_20603-" + STEquipMappingManager.getInstance().getLinkID("DET_00_20603") + ">");
		buffer.append("< DET_00_20604-" + STEquipMappingManager.getInstance().getLinkID("DET_00_20604") + ">");
		buffer.append("< DET_00_20605-" + STEquipMappingManager.getInstance().getLinkID("DET_00_20605") + ">");
		return buffer.toString();
	}

	public static String getIR_Label_Record(final short labelCategory, final LabelData[] labelData) {
		final StringBuffer buffer = new StringBuffer("IR Labels: < ");
		buffer.append("Category:" + labelCategory + " |");
		if (labelData != null) {
			for (int i = 0; i < labelData.length; i++) {
				final LabelData label = labelData[i];
				buffer.append(label.labeID + "|");
				buffer.append(label.labelDesc + "|");
				if (i == (labelData.length - 1)) {
					buffer.append(label.displaySeq + ">");
				} else {
					buffer.append(label.displaySeq + ",");
				}
			}
		}
		return buffer.toString();
	}

	public static String getActionPlanRecord(final ActionPlanData ap) {
		final StringBuffer buffer = new StringBuffer("Action Plan: < ");
		buffer.append(ap.planID + ",");
		buffer.append(ap.stIncidentID);
		final RemoteCtrlData[] datalist = ap.cmdList;
		if (ap != null) {
			for (int i = 0; i < datalist.length; i++) {
				final RemoteCtrlData data = datalist[i];
				buffer.append(" (" + data.equipID + "|");
				buffer.append(data.equipType);
				buffer.append(data.cmdCode);
				buffer.append(data.cmdValue.toString() + ")");
			}
		}
		buffer.append(" >");
		return buffer.toString();
	}

	public static String getPredefinedPlanInsert(final int FireMode, final int DeactivationFlag,
			final int InhibitionState, final String ppName, final T_CMD[] cmdseq) {
		final StringBuffer buffer = new StringBuffer("Plan: < ");
		buffer.append("FireMode:" + FireMode + ",");
		buffer.append("DeactivationFlag:" + DeactivationFlag + ",");
		buffer.append("InhibitionState:" + InhibitionState + ",");
		buffer.append("ppName:" + ppName + "");
		if (cmdseq != null) {
			for (int i = 0; i < cmdseq.length; i++) {
				final T_CMD data = cmdseq[i];
				buffer.append(" (" + data.equipmentid + "|");
				buffer.append(data.SCNID);
				buffer.append(data.AttrCode);
				buffer.append(data.AttrValue);
				buffer.append(data.Confirm);
				buffer.append(data.Delay + ")");
			}
		}
		buffer.append(" >");
		return buffer.toString();
	}

	public static String getPredefinedPlanUpdate(final int ppId, final int FireMode, final int DeactivationFlag,
			final int InhibitionState, final String ppName, final T_CMD[] cmdseq) {
		final StringBuffer buffer = new StringBuffer("Plan: < ");
		buffer.append("ID:" + ppId + ",");
		buffer.append("FireMode:" + FireMode + ",");
		buffer.append("DeactivationFlag:" + DeactivationFlag + ",");
		buffer.append("InhibitionState:" + InhibitionState + ",");
		buffer.append("ppName:" + ppName + "");
		if (cmdseq != null) {
			for (int i = 0; i < cmdseq.length; i++) {
				final T_CMD data = cmdseq[i];
				buffer.append(" (" + data.equipmentid + "|");
				buffer.append(data.SCNID);
				buffer.append(data.AttrCode);
				buffer.append(data.AttrValue);
				buffer.append(data.Confirm);
				buffer.append(data.Delay + ")");
			}
		}
		buffer.append(" >");
		return buffer.toString();
	}

	public static String getActionPlanRecord(final ActionPlan_ST ap) {
		final StringBuffer buffer = new StringBuffer("Action Plan: < ");
		buffer.append(ap.PlanID + ",");
		buffer.append(ap.stIncidentID);
		final RemoteCtrlData_ST[] datalist = ap.cmdlist;
		if (datalist != null) {
			for (int i = 0; i < datalist.length; i++) {
				final RemoteCtrlData_ST data = datalist[i];
				buffer.append(" (" + data.equipID + "|");
				buffer.append(data.equipType + "|");
				buffer.append(data.cmdCode + "|");
				buffer.append(data.cmdValue + ")");
			}
		}
		buffer.append(" >");
		return buffer.toString();
	}

	public static String getVMSLibraryF2P(final VMSMsgData[] list) {
		final StringBuffer buffer = new StringBuffer("VMS Library: ");
		if (list != null) {
			for (int i = 0; i < list.length; i++) {
				buffer.append("<");
				buffer.append(list[i]).append(",");
				if (i == list.length - 1) {
					buffer.append(">");
				} else {
					buffer.append("> ,");
				}
			}
		}
		return buffer.toString();
	}

	public static String getVMSLibrary(final T_ST_VMS[] list) {
		final StringBuffer buffer = new StringBuffer("VMS Library: ");
		if (list != null) {
			for (int i = 0; i < list.length; i++) {
				buffer.append("<");
				buffer.append(list[i].toString());
				if (i == list.length - 1) {
					buffer.append(">");
				} else {
					buffer.append("> ,");
				}
			}
		}
		return buffer.toString();
	}

	public static String getIncidentList(final IncidentData[] list) {
		final StringBuffer buffer = new StringBuffer("IncidentData: =");
		if (list != null) {
			for (int i = 0; i < list.length; i++) {
				buffer.append("<");
				buffer.append(StringUtil.convertTo1Line(list[i].toString()));
				if (i == list.length - 1) {
					buffer.append(">");
				} else {
					buffer.append("> ,");
				}
			}
		}
		return buffer.toString();

	}

	public static String getPastTrafficData(final TrafficMeasureData[] list) {
		final StringBuffer buffer = new StringBuffer("Past Traffic Data: ");
		if (list != null) {
			for (int i = 0; i < list.length; i++) {
				buffer.append("<");
				final TrafficMeasureData data = list[i];
				buffer.append(data.toString());
				if (i == list.length - 1) {
					buffer.append(">");
				} else {
					buffer.append("> ,");
				}
			}
		}
		return buffer.toString();
	}

	public static String getPastPlantReading(final PlantReadingData[] list) {
		final StringBuffer buffer = new StringBuffer("Plant Reading: ");
		if (list != null) {
			for (int i = 0; i < list.length; i++) {
				buffer.append("<");
				final PlantReadingData data = list[i];
				buffer.append(data.toString());
				if (i == list.length - 1) {
					buffer.append(">");
				} else {
					buffer.append("> ,");
				}
			}
		}
		return buffer.toString();
	}

	public static String getPPListRecord(final PredefPlanData[] list) {
		final StringBuffer buffer = new StringBuffer("Plan: ");

		if (list != null) {
			for (int i = 0; i < list.length; i++) {
				buffer.append("<");
				final PredefPlanData data = list[i];
				buffer.append(data.toString());

				if (i == list.length - 1) {
					buffer.append(">");
				} else {
					buffer.append("> ,");
				}
			}
		}
		return buffer.toString();
	}

}