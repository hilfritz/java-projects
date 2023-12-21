package itransport.oim.intf.st.corba.server;

import itransport.Reading_Alarm_ST;
import itransport.Tech_Alarm_ST;
import itransport.Traffic_Alert_ST;
import itransport.oim.intf.st.schedule.TunnelLinkRecoveryTask;
import itransport.oim.intf.st.util.BeanFactory;
import itransport.oim.intf.st.util.Constant;
import itransport.oim.intf.st.util.Constant.Tunnel;
import itransport.oim.intf.st.util.EquipStatusTask;
import itransport.oim.intf.st.util.Recorder;
import itransport.oim.intf.st.util.STUtil;
import itransport.oim.intf.st.util.helper.DataHelper;
import itransport.oim.intf.st.util.helper.EquipStatusHelper;
import itransport.oim.intf.st.util.helper.PlantReadingFilter;
import itransport.utils.run.Runn;
import itransportITPMS.AVMSMsgPageDataSeqHelper;
import itransportITPMS.AuthenticationFailedException;
import itransportITPMS.EVMSMsgPageDataSeqHelper;
import itransportITPMS.EquipStatusData;
import itransportITPMS.ITPMS_itransport_InterfacePOA;
import itransportITPMS.InvalidSessionIdException;
import itransportITPMS.PlantReadingData;
import itransportITPMS.ReadingAlarmData;
import itransportITPMS.TMDMsgPageDataSeqHelper;
import itransportITPMS.TechAlarmData;
import itransportITPMS.TrafficAlertData;
import itransportITPMS.TrafficMeasureData;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Huang Bo
 * @version 1.0
 */

public class STServer extends ITPMS_itransport_InterfacePOA {

	private static Logger log = Logger.getLogger(STServer.class);

	/**
	 * 
	 * @param userName
	 * @param password
	 * @param startDT
	 * @param endDT
	 * @return Unique Session ID
	 * @throws AuthenticationFailedException
	 */
	@Override
	public int ST_ITPT_Login(final String userName, final String password, final long startDT, final long endDT)
			throws AuthenticationFailedException {
		STUtil.STAccessDenied();

		try {
			log.info("ST_ITPT_Login() starting... " + Recorder.getRecord(userName, password));
			int _sessionID = BeanFactory.getSecurityManager().login(userName, password);
			if (_sessionID == Constant.FAILURE) {
				throw new AuthenticationFailedException();
			}
			STUtil.setSTtoIT_Link_Status(true);
			log.info("ST_ITPT_Login() done! (Session ID:" + _sessionID + ")");
			return _sessionID;

		} catch (AuthenticationFailedException ex) {
			log.error("ST_ITPT_Login() Fail. throw AuthenticationFailedException", ex);
			throw ex;

		} catch (final Exception ex) {
			log.error("ST_ITPT_Login() Failed", ex);
			return Constant.FAILURE_SYSTEM;
		}

	}

	@Override
	public int ST_ITPT_Logout(final int sessionID) throws InvalidSessionIdException {
		STUtil.STAccessDenied();
		if (!BeanFactory.getSecurityManager().isValidSession(sessionID)) {
			throw new InvalidSessionIdException();
		}

		try {
			log.info("ST_ITPT_Logout() starting... (Session ID:" + sessionID + ")");
			BeanFactory.getSecurityManager().logout(sessionID);
			STUtil.setSTtoIT_Link_Status(false);
			log.info("ST_ITPT_Logout() done! ");
			return Constant.SUCCESS;

		} catch (final Exception ex) {
			log.error("ST_ITPT_Logout() failed", ex);
			return Constant.FAILURE_SYSTEM;
		} finally {
		}
	}

	/**
	 * 
	 * @param sessionID
	 * @return
	 * @throws InvalidSessionIdException
	 */
	@Override
	public int ST_ITPT_Ping(final int sessionID) throws InvalidSessionIdException {
		STUtil.STAccessDenied(); // link down
		if (!BeanFactory.getSecurityManager().isValidSession(sessionID)) {
			throw new InvalidSessionIdException();
		}

		try {
			log.info("ST_ITPT_Ping() starting...");
			STUtil.setSTtoIT_Link_Status(true);
			return Constant.SUCCESS;

		} catch (final Exception ex) {
			STUtil.setSTtoIT_Link_Status(false);
			log.error("ST_ITPT_Logout() failed", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	@Override
	public int ST_ITPT_Traffic_Measure(final int sessionID, final TrafficMeasureData[] tmList)
			throws InvalidSessionIdException {
		STUtil.STAccessDenied();
		if (!BeanFactory.getSecurityManager().isValidSession(sessionID)) {
			throw new InvalidSessionIdException();
		}

		int result = Constant.FAILURE;
		try {
			log.info("ST_ITPT_Traffic_Measure() starting..." + Recorder.getTrafficDataRecord(tmList));
			if (tmList.length > 0) {
				// Send 1min data to OIE
				result = BeanFactory.getOIEITClient().send_Traffic_Measure(
						DataHelper.ST_Traffic_Measure_DataList(tmList));
				// Save 1min data in history database
				BeanFactory.getDBProcesser().saveHIST(tmList, Constant.INTERVAL_ONE_MIN);
			}

			log.info("ST_ITPT_Traffic_Measure() done! (" + result + ")");
			return STUtil.convertReply2ST(result);
		} catch (final Exception ex) {
			log.error("ST_ITPT_Traffic_Measure() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	@Override
	public int ST_ITPT_Traffic_Measure_5min(int sessionID, TrafficMeasureData[] tmList)
			throws InvalidSessionIdException {
		STUtil.STAccessDenied();
		if (!BeanFactory.getSecurityManager().isValidSession(sessionID)) {
			throw new InvalidSessionIdException();
		}

		try {
			log.info("ST_ITPT_Traffic_Measure_5min() starting..." + Recorder.getTrafficDataRecord(tmList));
			if (tmList.length > 0) {
				// 5min data are only to be store in history database. Theses data must not be sent to OIE
				BeanFactory.getDBProcesser().saveHIST(tmList, Constant.INTERVAL_FIVE_MIN);
			}

			log.info("ST_ITPT_Traffic_Measure_5min() done! (" + Constant.SUCCESS + ")");
			return Constant.SUCCESS;
		} catch (final Exception ex) {
			log.error("ST_ITPT_Traffic_Measure_5min() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	@Override
	public int ST_ITPT_Traffic_Alert(final int sessionID, final TrafficAlertData alert)
			throws InvalidSessionIdException {
		STUtil.STAccessDenied();
		if (!BeanFactory.getSecurityManager().isValidSession(sessionID)) {
			throw new InvalidSessionIdException();
		}

		try {
			log.info("ST_ITPT_Traffic_Alert() starting..." + Recorder.getTrafficAlertRecord(alert));
			final Traffic_Alert_ST alert_st = DataHelper.Traffic_Alert_ST_Data(alert);
			if (log.isDebugEnabled()) {
				log.debug("Generated:" + alert_st.toString());
			}
			int result = BeanFactory.getOIEITClient().send_Traffic_Alert(alert_st);
			log.info("ST_ITPT_Traffic_Alert() done! (" + result + ")");
			return result;
		} catch (final Exception ex) {
			log.error("ST_ITPT_Traffic_Alert() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	@Override
	public int ST_ITPT_Equip_Status(final int sessionID, final String classID, final EquipStatusData status)
			throws InvalidSessionIdException {
		STUtil.STAccessDenied();
		if (!BeanFactory.getSecurityManager().isValidSession(sessionID)) {
			throw new InvalidSessionIdException();
		}

		try {
			log.info("ST_ITPT_Equip_Status() starting..." + Recorder.getEquipStatusRecord(status));

			final int result = process_Equip_Status_Update(status);
			if (result == Constant.SUCCESS) {
				BeanFactory.getDBProcesser().saveHIST(status); // Save into History database
				EquipStatusTask.addEquipment(status.equipID);
			}

			log.info("ST_ITPT_Equip_Status() done! (" + status.equipID + "|" + status.statusCode + ") <" + result
					+ "> ");
			return result;
		} catch (final Exception ex) {
			log.error("ST_ITPT_Equip_Status() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	private int process_Equip_Status_Update(final EquipStatusData statusData) {
		try {

			// Update GIS
			if (Constant.FAILURE_DATA_FORMAT == BeanFactory.getDBProcesser().updateEquipStatusDataGIS(statusData)) {
				return Constant.FAILURE_DATA_FORMAT;
			}

			// Send infos to OIE for VMS status update
			String msg2oie = null;
			if (Constant.PREFIX_AVMS.equals(statusData.equipType)
					&& Constant.STATUS_GET_DISP_MSG.equals(statusData.statusCode)) {
				msg2oie = EquipStatusHelper.formatVMSMsgPageDataForOIE(AVMSMsgPageDataSeqHelper
						.extract(statusData.statusValue));

			} else if (Constant.PREFIX_EVMS.equals(statusData.equipType)
					&& Constant.STATUS_GET_DISP_MSG.equals(statusData.statusCode)) {
				msg2oie = EquipStatusHelper.formatVMSMsgPageDataForOIE(EVMSMsgPageDataSeqHelper
						.extract(statusData.statusValue));

			} else if (Constant.PREFIX_TMD.equals(statusData.equipType)
					&& Constant.STATUS_GET_DISP_MSG.equals(statusData.statusCode)) {
				msg2oie = EquipStatusHelper.formatVMSMsgPageDataForOIE(TMDMsgPageDataSeqHelper
						.extract(statusData.statusValue));
			}

			if (msg2oie != null) {
				final int result = BeanFactory.getOIEITClient().send_VMS_Message_Status(statusData.equipID, msg2oie);
				return STUtil.convertReply2ST(result);

			} else {
				return Constant.SUCCESS;
			}

		} catch (final Exception e) {
			log.error("process_Equip_Status_Update_GIS() failed!", e);
			return Constant.FAILURE_SYSTEM;
		}
	}

	/**
	 * to receive a techincal alarm from ST
	 * 
	 * @param sessionID
	 *            unique ID
	 * @param alarm
	 *            TechAlarmData
	 * @return 0: Success 1: Fail
	 * @throws InvalidSessionIdException
	 */
	@Override
	public int ST_ITPT_Tech_Alarm(final int sessionID, final TechAlarmData alarm) throws InvalidSessionIdException {
		STUtil.STAccessDenied();
		if (!BeanFactory.getSecurityManager().isValidSession(sessionID)) {
			throw new InvalidSessionIdException();
		}

		try {
			log.info("ST_ITPT_Tech_Alarm() starting... " + Recorder.getTechAlarmSendingRecord(alarm));
			final Tech_Alarm_ST alarm_st = DataHelper.Tech_Alarm_ST_Data(alarm);
			int result = BeanFactory.getOIEITClient().send_Technical_Alarm(alarm_st);
			log.info("ST_ITPT_Tech_Alarm() done! <" + result + ">");
			return result;
		} catch (final Exception ex) {
			log.error("ST_ITPT_Tech_Alarm() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	@Override
	public int ST_ITPT_Reading_Alarm(final int sessionID, final ReadingAlarmData alarm)
			throws InvalidSessionIdException {
		STUtil.STAccessDenied();
		if (!BeanFactory.getSecurityManager().isValidSession(sessionID)) {
			throw new InvalidSessionIdException();
		}

		try {
			log.info("ST_ITPT_Reading_Alarm() starting..." + Recorder.getReadingAlarmSendingRecord(alarm));
			final Reading_Alarm_ST alarm_st = DataHelper.Reading_Alarm_ST_Data(alarm);
			int result = BeanFactory.getOIEITClient().send_Reading_Alarm(alarm_st);
			log.info("ST_ITPT_Reading_Alarm() done! <" + result + ">");
			return result;

		} catch (final Exception ex) {
			log.error("ST_ITPT_Reading_Alarm() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	@Override
	public int ST_ITPT_Plant_Reading(final int sessionID, final PlantReadingData reading)
			throws InvalidSessionIdException {
		STUtil.STAccessDenied();
		if (!BeanFactory.getSecurityManager().isValidSession(sessionID)) {
			throw new InvalidSessionIdException();
		}

		try {
			log.info("ST_ITPT_Plant_Reading() starting..." + Recorder.getPlantReadingRecord(reading));
			if (reading.equipType.equals(null) || reading.readingCode.equals(null)) {
				log.error("ST_ITPT_Plant_Reading() error! - " + reading);
				return Constant.FAILURE_DATA_FORMAT;
			}

			final int filter = PlantReadingFilter.passThreshold(reading);
			if (filter != 0) {
				// filter == 1 need update to GIS db but not for history db
				// filter == 2 update to both GIS db and history db
				final int saveResult = BeanFactory.getDBProcesser().updatePlantReadingDataGIS(reading);
				if (filter == 2) {
					BeanFactory.getDBProcesser().saveHIST(reading);
				}
				// 2. inform OIE refresh GIS
				if (saveResult == Constant.SUCCESS) {
					EquipStatusTask.addEquipment(reading.equipID);
				} else {
					log.info("ST_ITPT_Plant_Reading() Update DB Error!");
					return Constant.FAILURE_SYSTEM;
				}
			}
			log.debug("ST_ITPT_Plant_Reading() Value within threshold, don't need to update DB!");
			return Constant.SUCCESS;

		} catch (final Exception ex) {
			log.error("ST_ITPT_Plant_Reading() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	/**
	 * To receive a list of all pending open technical alarms from ST.
	 * 
	 * @param sessionID
	 * @param alarmList
	 *            all open pending technical alarms
	 * @return 0: Success 1: Fail
	 * @throws InvalidSessionIdException
	 */
	@Override
	public int ST_ITPT_TechAlarm_Pending(final int sessionID, final TechAlarmData[] alarmList)
			throws InvalidSessionIdException {
		STUtil.STAccessDenied();
		if (!BeanFactory.getSecurityManager().isValidSession(sessionID)) {
			throw new InvalidSessionIdException();
		}

		try {
			log.info("ST_ITPT_TechAlarm_Pending() starting..." + Recorder.getTechAlarm_pending(alarmList));
			final Tech_Alarm_ST[] list = new Tech_Alarm_ST[alarmList.length];
			for (int i = 0; i < alarmList.length; i++) {
				final TechAlarmData alarm = alarmList[i];
				list[i] = DataHelper.Tech_Alarm_ST_Data(alarm);
			}
			final int result = BeanFactory.getOIEITClient().send_Tech_Alarm_Pending(list);
			log.info("ST_ITPT_TechAlarm_Pending() done! (" + result + ")");
			return STUtil.convertReply2ST(result);

		} catch (final Exception ex) {
			log.error("ST_ITPT_TechAlarm_Pending() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	/**
	 * To receive a list of all pending open reading alarms from ST.
	 * 
	 * @param sessionID
	 * @param alarmList
	 * @return 0: Success 1: Fail
	 * @throws InvalidSessionIdException
	 */
	@Override
	public int ST_ITPT_ReadingAlarm_Pending(final int sessionID, final ReadingAlarmData[] alarmList)
			throws InvalidSessionIdException {
		STUtil.STAccessDenied();
		if (!BeanFactory.getSecurityManager().isValidSession(sessionID)) {
			throw new InvalidSessionIdException();
		}

		try {
			log.info("ST_ITPT_ReadingAlarm_Pending() starting..." + Recorder.getReadingAlarm_pending(alarmList));
			final Reading_Alarm_ST[] list = new Reading_Alarm_ST[alarmList.length];
			for (int i = 0; i < alarmList.length; i++) {
				final ReadingAlarmData alarm = alarmList[i];
				list[i] = DataHelper.Reading_Alarm_ST_Data(alarm);
			}
			final int result = BeanFactory.getOIEITClient().send_Reading_Alarm_Pending(list);
			log.info("ST_ITPT_ReadingAlarm_Pending() done! (" + result + ")");
			return STUtil.convertReply2ST(result);
		} catch (final Exception ex) {
			log.error("ST_ITPT_ReadingAlarm_Pending() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	@Override
	public int ST_ITPT_TrafficAlert_Pending(final int sessionID, final TrafficAlertData[] alertList)
			throws InvalidSessionIdException {
		STUtil.STAccessDenied();
		if (!BeanFactory.getSecurityManager().isValidSession(sessionID)) {
			throw new InvalidSessionIdException();
		}

		try {
			log.info("ST_ITPT_TrafficAlert_Pending() starting..." + Recorder.getTrafficAlert_pending(alertList));
			final Traffic_Alert_ST[] list = new Traffic_Alert_ST[alertList.length];
			for (int i = 0; i < alertList.length; i++) {
				final TrafficAlertData alert = alertList[i];
				list[i] = DataHelper.Traffic_Alert_ST_Data(alert);
			}
			final int result = BeanFactory.getOIEITClient().send_Traffic_Alert_Pending(list);
			log.info("ST_ITPT_TrafficAlert_Pending() done! (" + result + ")");
			return STUtil.convertReply2ST(result);
		} catch (final Exception ex) {
			log.error("ST_ITPT_TrafficAlert_Pending() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	@Override
	public int ST_ITPT_Equip_Status_InitialAll(final int sessionID, final String tunnelID,
			final EquipStatusData[] statusList) throws InvalidSessionIdException {
		log.info("ST_ITPT_Equip_Status_InitialAll() starting..." + Recorder.getEquipStatusRecord_init(statusList));
		STUtil.STAccessDenied();
		if (!BeanFactory.getSecurityManager().isValidSession(sessionID)) {
			throw new InvalidSessionIdException();
		}
		return process_Equip_Status_All(statusList);
	}

	public int process_Equip_Status_All(final EquipStatusData[] statusList) {
		try {
			final ArrayList<EquipStatusData> equipList = new ArrayList<EquipStatusData>();
			if (statusList == null) {
				return Constant.FAILURE;
			}

			for (int i = 0; i < statusList.length; i++) {
				final int result = process_Equip_Status_Update(statusList[i]);
				if (result == Constant.SUCCESS) {
					equipList.add(statusList[i]);
					final String equipmentID = statusList[i].equipID;
					EquipStatusTask.addEquipment(equipmentID);
				}
			} // end for

			final EquipStatusData[] list = new EquipStatusData[equipList.size()];
			for (int index = 0; index < equipList.size(); index++) {
				list[index] = equipList.get(index);
			}

			if (list.length > 0) {
				BeanFactory.getDBProcesser().saveHIST(list);
			}
			log.info("ST_ITPT_Equip_Status_InitialAll() finished," + list.length + "/" + statusList.length
					+ " status have been updated!");
			return Constant.SUCCESS;
		} catch (final Exception ex) {
			log.error("ST_ITPT_Equip_Status_InitialAll() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	@Override
	public int ST_ITPT_End_Of_InitialSending(final int sessionID) throws InvalidSessionIdException {

		log.info("ST_ITPT_End_Of_InitialSending() starting... (SessionID: " + sessionID + ")");
		STUtil.STAccessDenied();
		if (!BeanFactory.getSecurityManager().isValidSession(sessionID)) {
			throw new InvalidSessionIdException();
		}

		try {
			final int result = BeanFactory.getOIEITClient().Data_Ready();
			log.info("ST_ITPT_End_Of_InitialSending() done! (" + result + ")");
			return STUtil.convertReply2ST(result);
		} catch (final Exception ex) {
			log.error("ST_ITPT_End_Of_InitialSending() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	@Override
	public int ST_ITPT_RemoteCtrl_Resp(final int sessionID, final String execID, final int stepNum, final int execStatus)
			throws InvalidSessionIdException {
		log.info("ST_ITPT_RemoteCtrl_Resp() starting..." + "execID: " + execID + ", execStatus: " + execStatus
				+ ", Step num: " + stepNum);
		STUtil.STAccessDenied();
		if (!BeanFactory.getSecurityManager().isValidSession(sessionID)) {
			throw new InvalidSessionIdException();
		}

		try {
			final int result = BeanFactory.getOIEITClient().sendRemoteCtrlRes(execID, stepNum, execStatus);
			log.info("ST_ITPT_RemoteCtrl_Resp() done! (" + result + ")");
			return STUtil.convertReply2ST(result);
		} catch (final Exception ex) {
			log.error("ST_ITPT_RemoteCtrl_Resp() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	private final List<String> tunnelsDown = new ArrayList<String>();

	/**
	 * 
	 * This function is called by ITPMS when the status of a tunnel changes. The tunnel can be connected or disconnected
	 * 
	 * @param sessionID
	 *            ID assigned to the client upon successful login
	 * @param tunnelID
	 *            ID of the tunnel (FCT: "0" / WVI : "1" / SGT: "2")
	 * @param tunnelMode
	 *            The current mode of the tunnel; 0 - connected 1 - failover 2 - disconnected
	 * @return 0: Success 1: Fail
	 * @throws InvalidSessionIdException
	 */
	@Override
	public int ST_ITPT_TunnelStatus_Update(int sessionID, String tunnelID, int tunnelMode)
			throws InvalidSessionIdException {
		log.info("ST_ITPT_TunnelStatus_Update()...");
		try {
			Tunnel tunnel = Constant.getTunnel(tunnelID);

			if (tunnelMode == 2) {
				// Inform OIE that the tunnel is down
				tunnelsDown.add(tunnelID);
				return BeanFactory.getOIEITClient().send_TunnelDown(tunnel);
			} else {
				if (tunnelsDown.contains(tunnelID)) {
					// Run the thread to recover past tunnel data
					tunnelsDown.remove(tunnelID);
					Runn.run(new TunnelLinkRecoveryTask(tunnel));
				}

				// Inform OIE that the tunnel is up
				return BeanFactory.getOIEITClient().send_TunnelUp(tunnel);
			}
		} catch (InvalidAttributeValueException e) {
			log.error("Error:", e);
			return Constant.FAILURE_DATA_FORMAT;
		}
	}

	@Override
	public int ST_ITPT_SystemSettings_Update(int sessionID, String configParamName, String configParamValue)
			throws InvalidSessionIdException {
		log.info("ST_ITPT_SystemSettings_Update()... configParamName: " + configParamName + ", configParamValue: "
				+ configParamValue);
		
		STUtil.STAccessDenied();
		if (!BeanFactory.getSecurityManager().isValidSession(sessionID)) {
			throw new InvalidSessionIdException();
		}

		try {
			final int result = BeanFactory.getOIEITClient().send_Update_System_Setting(configParamName, configParamValue);
			log.info("ST_ITPT_SystemSettings_Update() done! (" + result + ")");
			return STUtil.convertReply2ST(result);
		} catch (final Exception ex) {
			log.error("ST_ITPT_End_Of_InitialSending() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}
}