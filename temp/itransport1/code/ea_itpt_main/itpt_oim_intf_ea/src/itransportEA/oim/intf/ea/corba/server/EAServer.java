package itransportEA.oim.intf.ea.corba.server;

import java.util.Date;

import org.apache.log4j.Logger;

import itransportEA.EA_itransport_InterfacePOA;
import itransportEA.EquipStatusData;
import itransportEA.InvalidSessionIdException;
import itransportEA.TravelTimeData;
import itransportEA.oim.intf.ea.function.ExternalProcessor;
import itransportEA.oim.intf.ea.util.BeanFactory;
import itransportEA.oim.intf.ea.util.Constant;
import itransportEA.oim.intf.ea.util.EAUtil;
import itransportEA.oim.intf.ea.util.Recorder;

/**
 * <p>
 * Title:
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

public class EAServer extends EA_itransport_InterfacePOA {

	private itransport.utils.security.SecurityManager manager = null;
	private final ExternalProcessor processor = BeanFactory.getExternalProcessor();

	private static Logger logger = Logger.getLogger(EAServer.class);

	public EAServer() {
		manager = itransport.utils.security.SecurityManager.getInstance();
	}

	/**
	 * <pre>
	 *   long EA_ITPT_PastTrafficMeasure_Set (in long sessionID,
	 * 	                                       in itransportEA.TrafficMeasureDataSeq tmList)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_PastTrafficMeasure_Set(int sessionID, itransportEA.TrafficMeasureData[] tmList)
			throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_PastTrafficMeasure_Set() starting... sessionID: " + sessionID + " record.length: "
					+ tmList.length);
			if (logger.isDebugEnabled()) {
				logger.debug("EA_IT_PastTrafficMeasure_Set() record: " + Recorder.getTrafficDataRecord(tmList));
			}
			EAUtil.eaAccessDenied();
			int result = processor.process_PastTrafficMeasure_Set(tmList);
			logger.info("EA_IT_PastTrafficMeasure_Set() done! (" + result + ")");
			return result;

		} catch (Exception ex) {
			logger.error("EA_IT_PastTrafficMeasure_Set() failed", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	/**
	 * <pre>
	 *   long EA_ITPT_PastTrafficMeasure_End (in long sessionID)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_PastTrafficMeasure_End(int sessionID) throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_PastTrafficMeasure_End() starting... sessionID: " + sessionID);
			EAUtil.eaAccessDenied();
			int result = processor.process_PastTrafficMeasure_End();
			logger.info("EA_IT_PastTrafficMeasure_End() done! (" + result + ")");
			return result;

		} catch (Exception ex) {
			logger.error("EA_IT_PastTrafficMeasure_End() failed", ex);
			return Constant.FAILURE_SYSTEM;
		}

	}

	/**
	 * <pre>
	 *   long EA_ITPT_PastTrafficMeasure_Start (in long sessionID,
	 * 	                                         in long numOfDetectors)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_PastTrafficMeasure_Start(int sessionID, int numOfDetectors)
			throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_PastTrafficMeasure_Start() starting... sessionID: " + sessionID + " Number of Detectors:"
					+ numOfDetectors + " ");

			EAUtil.eaAccessDenied();
			int result = processor.process_PastTrafficMeasure_Start(numOfDetectors);
			logger.info("EA_IT_PGSPastCarparkData_Set() done! (" + result + ")");
			return result;

		} catch (Exception ex) {
			logger.error("EA_IT_PGSPastCarparkData_Set() failed", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	/**
	 * <pre>
	 *   long EA_ITPT_PGSPastCarparkData_Set (in long sessionID,
	 * 	                                       in itransportEA.CMSInfoDataSeq carparkInfoList)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_PGSPastCarparkData_Set(int sessionID, itransportEA.CMSInfoData[] carparkInfoList)
			throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_PGSPastCarparkData_Set() starting... sessionID: " + sessionID + " data.length: "
					+ carparkInfoList.length);
			if (logger.isDebugEnabled()) {
				logger.debug("EA_IT_PGSPastCarparkData_Set() data:" + Recorder.getCMSInfoData(carparkInfoList));
			}
			EAUtil.eaAccessDenied();
			int result = processor.process_PGSPastCarparkData_Set(carparkInfoList);
			logger.info("EA_IT_PGSPastCarparkData_Set() done! (" + result + ")");
			return result;

		} catch (Exception ex) {
			logger.error("EA_IT_PGSPastCarparkData_Set() failed", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	/**
	 * <pre>
	 *   long EA_ITPT_VMSMessage_InitialAll (in long sessionID, in string systemID,
	 * 	                                      in itransportEA.VMSMsgDataSeq vmsMsgDataList)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_VMSMessage_InitialAll(int sessionID, java.lang.String systemID,
			itransportEA.VMSMsgData[] vmsMsgDataList) throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_VMSMessage_InitialAll() starting... sessionID: " + sessionID + " systemID: " + systemID
					+ " data.length: " + vmsMsgDataList.length);
			if (logger.isDebugEnabled()) {
				logger.debug("EA_IT_VMSMessage_InitialAll() starting..." + Recorder.getVMSLibraryF2P(vmsMsgDataList));
			}
			EAUtil.eaAccessDenied();
			int result = processor.process_VMSMessage_InitialAll(systemID, vmsMsgDataList);
			logger.info("EA_IT_VMSMessage_InitialAll() done! (" + result + ")");
			return result;

		} catch (Exception ex) {
			logger.error("EA_IT_VMSMessage_InitialAll() failed", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	/**
	 * <pre>
	 *   long EA_ITPT_AlertSnapshot (in long sessionID, in string alertID,
	 * 	                              in itransportEA.AlertSnapshotData snapshot)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_AlertSnapshot(int sessionID, java.lang.String alertID, itransportEA.AlertSnapshotData snapshot)
			throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_AlertSnapshot() starting... sessionID: " + sessionID + " alertID: " + alertID
					+ " snapshotFile.length: " + snapshot.snapshotFile.length);
			if (logger.isDebugEnabled()) {
				logger.debug("EA_IT_AlertSnapshot() snapshot: " + Recorder.getAlertSnapshotData(snapshot));
			}
			EAUtil.eaAccessDenied();
			int result = processor.process_AlertSnapshot(alertID, snapshot);
			logger.info("EA_IT_AlertSnapshot() done! (" + result + ")");
			return result;
		} catch (Exception ex) {
			logger.error("EA_IT_AlertSnapshot() failed", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	/**
	 * <pre>
	 *   long EA_ITPT_PGSPastCarparkData_End (in long sessionID)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_PGSPastCarparkData_End(int sessionID) throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_PGSPastCarparkData_End() starting... sessionID: " + sessionID);
			EAUtil.eaAccessDenied();
			int result = processor.process_PGSPastCarparkData_End();
			logger.info("EA_IT_PGSPastCarparkData_End() done! (" + result + ")");
			return result;
		} catch (Exception ex) {
			logger.error("EA_IT_PGSPastCarparkData_End() failed", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	/**
	 * <pre>
	 *   long EA_ITPT_PGSPastCarparkData_Start (in long sessionID,
	 * 	                                         in long numOfCarparks)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_PGSPastCarparkData_Start(int sessionID, int numOfCarparks)
			throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_PGSPastCarparkData_Start() starting... sessionID: " + sessionID + " Number of Carpark"
					+ numOfCarparks);
			EAUtil.eaAccessDenied();
			int result = processor.process_PGSPastCarparkData_Start(numOfCarparks);
			logger.info("EA_IT_PGSPastCarparkData_Start() done! (" + result + ")");
			return result;
		} catch (Exception ex) {
			logger.error("EA_IT_PGSPastCarparkData_Start() failed", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	/**
	 * <pre>
	 *   long EA_ITPT_AdjustedSpeed_Set (in long sessionID,
	 * 	                                  in itransportEA.AdjustedSpeedDataSeq adjustedSpeedDataList)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_AdjustedSpeed_Set(int sessionID, itransportEA.AdjustedSpeedData[] adjustedSpeedDataList)
			throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {

			logger.info("EA_IT_AdjustedSpeed_Set() starting... sessionID: " + sessionID);
			if (logger.isDebugEnabled()) {

				for (int i = 0; i < adjustedSpeedDataList.length; i++) {
					itransportEA.AdjustedSpeedData data = adjustedSpeedDataList[i];
					logger.debug("AdjustedSpeed:data[equipID=" + data.equipID + ",adjustedSpeed=" + data.adjustedSpeed
							+ ", measureType=" + data.measureType + ",timestamp= " + data.timestamp);
				}
				logger.debug("EA_IT_AdjustedSpeed_Set() :" + Recorder.getAdjustedSpeedData(adjustedSpeedDataList));
			}
			EAUtil.eaAccessDenied();
			int result = processor.process_AdjustedSpeed_Set(adjustedSpeedDataList);

			// int result=0;
			logger.info("EA_IT_AdjustedSpeed_Set() done! (" + result + ")");
			return result;

		} catch (Exception ex) {
			logger.error("EA_IT_AdjustedSpeed_Set() failed", ex);
			return Constant.FAILURE_SYSTEM;
		}

	}

	/**
	 * <pre>
	 *   long EA_ITPT_LOS_Set (in long sessionID,
	 * 	                        in itransportEA.LOSDataSeq losDataList)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_LOS_Set(int sessionID, itransportEA.LOSData[] losDataList)
			throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_LOS_Set() starting... sessionID: " + sessionID + " data.length: " + losDataList.length);
			if (logger.isDebugEnabled()) {
				logger.debug("EA_IT_LOS_Set() data:" + Recorder.getLOSData(losDataList));
			}
			EAUtil.eaAccessDenied();
			int result = processor.process_LOS_Set(losDataList);
			logger.info("EA_IT_LOS_Set() done! (" + result + ")");
			return result;
		} catch (Exception ex) {
			logger.error("EA_IT_LOS_Set() failed", ex);
			return Constant.FAILURE_SYSTEM;
		}

	}

	/**
	 * <pre>
	 *   long EA_ITPT_PGSCarparkData_Set (in long sessionID,
	 * 	                                   in itransportEA.CMSInfoDataSeq carparkInfoList)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_PGSCarparkData_Set(int sessionID, itransportEA.CMSInfoData[] carparkInfoList)
			throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_PGSCarparkData_Set() starting... sessionID: " + sessionID + " data.length: "
					+ carparkInfoList.length);
			if (logger.isDebugEnabled()) {
				logger.debug("EA_IT_PGSCarparkData_Set() data:" + Recorder.getCMSInfoData(carparkInfoList));
			}
			EAUtil.eaAccessDenied();

			int result = processor.process_PGSCarparkData_Set(carparkInfoList);
			logger.info("EA_IT_PGSCarparkData_Set() done! (" + result + ")");
			return result;
		} catch (Exception ex) {
			logger.error("EA_IT_PGSCarparkData_Set() failed", ex);
			return Constant.FAILURE_SYSTEM;
		}

	}

	/**
	 * <pre>
	 *   long EA_ITPT_VMSMessage_Update (in long sessionID, in string equipType,
	 * 	                                  in string equipmentID,
	 * 	                                  in itransportEA.VMSMsgData msg)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_VMSMessage_Update(int sessionID, java.lang.String equipType, java.lang.String equipmentID,
			itransportEA.VMSMsgData msg) throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_VMSMessage_Update() starting... sessionID: " + sessionID + " equipType: " + equipType
					+ " equipmentID: " + equipmentID);
			if (logger.isDebugEnabled()) {
				logger.debug("EA_IT_VMSMessage_Update() record:" + Recorder.getVMSMessageRecord(sessionID, msg));
			}
			EAUtil.eaAccessDenied();

			int result = processor.process_VMSMessage_Update(equipType, equipmentID, msg);
			logger.info("EA_IT_VMSMessage_Update() done! (" + result + ")");
		} catch (Exception ex) {
			logger.error("EA_IT_VMSMessage_Update() failed", ex);
			return Constant.FAILURE_SYSTEM;
		}
		return 1;
	}

	/**
	 * <pre>
	 *   long EA_ITPT_TravelTime_Update (in long sessionID,
	 * 	                                  in itransportEA.TravelTimeDataSeq ttList)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_TravelTime_Update(int sessionID, TravelTimeData[] ttList)
			throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_TravelTime_Update() starting... sessionID: " + sessionID + " ttList.length: "
					+ ttList.length);

			if (logger.isDebugEnabled()) {
				for (itransportEA.TravelTimeData data : ttList) {
					logger.info(data.toString());
				}
			}

			EAUtil.eaAccessDenied();
			int result = processor.process_TravelTime_Update(ttList);
			logger.info("EA_IT_TravelTime_Update() done! (" + result + ")");
			return result;
		} catch (Exception ex) {
			logger.error("EA_IT_TravelTime_Update() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}

	}

	/**
	 * <pre>
	 *   long EA_ITPT_End_Of_InitialSending (in long sessionID)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_End_Of_InitialSending(int sessionID) throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_End_Of_InitialSending() starting... sessionID: " + sessionID);

			EAUtil.eaAccessDenied();
			int result = processor.process_End_Of_InitialSending();
			logger.info("EA_IT_End_Of_InitialSending() done!");
			return result;
		} catch (Exception ex) {
			logger.error("EA_IT_End_Of_InitialSending() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	/**
	 * <pre>
	 *   long EA_ITPT_Equip_Status_InitialAll (in long sessionID, in string systemID,
	 * 	                                        in itransportEA.EquipStatusDataSeq statusList)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_Equip_Status_InitialAll(int sessionID, java.lang.String systemID,
			itransportEA.EquipStatusData[] statusList) throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_Equip_Status_InitialAll() starting... sessionID: " + sessionID + " systemID: " + systemID
					+ " statusList.length: " + statusList.length);
			if (logger.isDebugEnabled()) {
				logger.debug(
						"EA_IT_Equip_Status_InitialAll() record:" + Recorder.getEquipStatusRecord_init(statusList));
			}
			EAUtil.eaAccessDenied();

			// For system ID is we are assuming there is only one system id "EA"
			int result = processor.process_Equip_Status_InitialAll(systemID, statusList);
			logger.info("EA_IT_Equip_Status_InitialAll() done!");
			return result;
		} catch (Exception ex) {
			logger.error("EA_IT_Equip_Status_InitialAll() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	/**
	 * <pre>
	 *   long EA_ITPT_TrafficAlert_Pending (in long sessionID,
	 * 	                                     in itransportEA.TrafficAlertDataSeq alertList)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_TrafficAlert_Pending(int sessionID, itransportEA.TrafficAlertData[] alertList)
			throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_TrafficAlert_Pending() starting... sessionID: " + sessionID + " alertList.length="
					+ alertList.length);
			if (logger.isDebugEnabled()) {
				logger.debug("EA_IT_TrafficAlert_Pending() record:" + Recorder.getTrafficAlertRecord(alertList));
			}
			EAUtil.eaAccessDenied();

			int result = processor.process_TrafficAlert_Pending(alertList);
			logger.info("EA_IT_TrafficAlert_Pending() done!");
			return result;
		} catch (Exception ex) {
			logger.error("EA_IT_TrafficAlert_Pending() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}

	}

	/**
	 * <pre>
	 *   long EA_ITPT_TechAlarm_Pending (in long sessionID, in string systemID,
	 * 	                                  in itransportEA.TechAlarmDataSeq alarmList)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_TechAlarm_Pending(int sessionID, java.lang.String systemID,
			itransportEA.TechAlarmData[] alarmList) throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_Tech_Pending() starting... sessionID: " + sessionID + " alarmList.length: "
					+ alarmList.length);
			if (logger.isDebugEnabled()) {
				logger.debug("EA_IT_Tech_Pending() record:" + Recorder.getTechAlarm_pending(alarmList));
			}
			EAUtil.eaAccessDenied();

			int result = processor.process_Tech_Alarm_Pending(alarmList);
			logger.info("EA_IT_Tech_Pending() done!");
			return result;
		} catch (Exception ex) {
			logger.error("EA_IT_Tech_Pending() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}

	}

	/**
	 * <pre>
	 *   long EA_ITPT_Tech_Alarm (in long sessionID,
	 * 	                           in itransportEA.TechAlarmDataSeq alarmList)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_Tech_Alarm(int sessionID, itransportEA.TechAlarmData[] alarmList)
			throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_Tech_Alarm() starting... sessionID: " + sessionID + " alarmList.length: "
					+ alarmList.length);
			if (logger.isDebugEnabled()) {
				logger.debug("EA_IT_Tech_Alarm() record:" + Recorder.getTechAlarm_pending(alarmList));
			}
			EAUtil.eaAccessDenied();

			int result = processor.process_Tech_Alarm(alarmList);
			logger.info("EA_IT_Tech_Alarm() done!");
			return result;
		} catch (Exception ex) {
			logger.error("EA_IT_Tech_Alarm() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	/**
	 * <pre>
	 *   long EA_ITPT_Traffic_Alert (in long sessionID,
	 * 	                              in itransportEA.TrafficAlertData alert)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_Traffic_Alert(int sessionID, itransportEA.TrafficAlertData alert)
			throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_Traffic_Alert() starting... sessionID: " + sessionID + " alert: "
					+ alert.toString().replace("\n", ""));
			if (logger.isDebugEnabled()) {
				logger.debug("EA_IT_Traffic_Alert() record:" + Recorder.getTrafficAlertRecord(alert));
			}
			EAUtil.eaAccessDenied();
			int result = processor.process_Traffic_Alert(alert);
			logger.info("EA_IT_Traffic_Alert() done! (" + result + ")");
			return result;
		} catch (Exception ex) {
			logger.error("EA_IT_Traffic_Alert() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	/**
	 * <pre>
	 *   long EA_ITPT_Traffic_Measure (in long sessionID,
	 * 	                                in itransportEA.TrafficMeasureDataSeq tmList)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_Traffic_Measure(int sessionID, itransportEA.TrafficMeasureData[] tmList)
			throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info(
					"EA_IT_Traffic_Measure() starting... sessionID: " + sessionID + " tmList.length: " + tmList.length);
			if (logger.isDebugEnabled()) {
				logger.debug("EA_IT_Traffic_Measure() record:" + Recorder.getTrafficDataRecord(tmList));
			}

			EAUtil.eaAccessDenied();

			int result = processor.process_Traffic_Measure(tmList);
			logger.info("EA_IT_Traffic_Measure() done! (" + result + ")");
			return result;
		} catch (Exception ex) {
			logger.error("EA_IT_Traffic_Measure() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	/**
	 * <pre>
	 *   long EA_ITPT_Ping (in long sessionID)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_Ping(int sessionID) throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_Ping() starting... sessionID: " + sessionID);
			EAUtil.eaAccessDenied();
			EAUtil.setEAtoIT_Link_Status(true);
			logger.info("EA_IT_Ping() done! <" + Constant.SUCCESS + ">");
			return Constant.SUCCESS;
		} catch (Exception ex) {
			logger.error("EA_IT_Ping() failed", ex);
			EAUtil.setEAtoIT_Link_Status(false);
			return Constant.FAILURE_SYSTEM;
		}

	}

	/**
	 * <pre>
	 *   long EA_ITPT_Logout (in long sessionID)
	 * 	    raises (itransportEA.InvalidSessionIdException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_Logout(int sessionID) throws itransportEA.InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_Logout() starting... sessionID: " + sessionID);
			EAUtil.eaAccessDenied();
			manager.logout(sessionID);
			EAUtil.setEAtoIT_Link_Status(false);
			logger.info("EA_IT_Logout() done! ");
			return Constant.SUCCESS;
		} catch (Exception ex) {
			logger.error("EA_IT_Logout() failed", ex);
			return Constant.FAILURE_SYSTEM;
		}
	}

	/**
	 * <pre>
	 *   long EA_ITPT_Login (in string userName, in string password,
	 * 	                      in long long startDT, in long long endDT)
	 * 	    raises (itransportEA.AuthenticationFailedException){return 1;}
	 * </pre>
	 */
	@Override
	public int EA_ITPT_Login(java.lang.String userName, java.lang.String password, long startDT, long endDT)
			throws itransportEA.AuthenticationFailedException {
		try {
			logger.info("EA_IT_Login() starting... " + Recorder.getRecord(userName, password) + " startDT: "
					+ new Date(startDT) + " endDT: " + new Date(endDT));
			if (logger.isDebugEnabled()) {
				logger.debug("EA_IT_Login() record:" + Recorder.getRecord(userName, password));
			}
			EAUtil.eaAccessDenied();
			int _sessionID = manager.login(userName, password);
			if (_sessionID == -1) {
				throw new itransportEA.AuthenticationFailedException();
			}

			EAUtil.setEAtoIT_Link_Status(true);
			logger.info("EA_IT_Login() done! (Session ID:" + _sessionID + ")");
			return _sessionID;
		} catch (itransportEA.AuthenticationFailedException ex) {
			logger.error("EA_IT_Login() Fail. throw AuthenticationFailedException", ex);
			throw ex;
		} catch (Exception ex) {
			logger.error("EA_IT_Login() Fail.", ex);
			return Constant.FAILURE_SYSTEM;
		}

	}

	@Override
	public int EA_ITPT_RemoteCtrl_Resp(int sessionID, String execID, String cmdID, int execStatus)
			throws InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info("EA_IT_RemoteCtrl_Resp() starting... execID=" + execID + ", cmdID=" + cmdID + ", execStatus="
					+ execStatus);
			if (logger.isDebugEnabled()) {
				logger.debug(
						"EA_IT_RemoteCtrl_Resp() execID=" + execID + ", cmdID=" + cmdID + ", execStatus=" + execStatus);
			}

			EAUtil.eaAccessDenied();

			int result = processor.process_RemoteCtrl_Resp(execID, cmdID, execStatus);
			logger.info("EA_IT_RemoteCtrl_Resp() done!");
			return result;
		} catch (Exception ex) {
			logger.error("EA_IT_RemoteCtrl_Resp() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}

	}

	@Override
	public int EA_ITPT_Equip_Status(int sessionID, EquipStatusData[] statusList) throws InvalidSessionIdException {
		if (!manager.isValidSession(sessionID))
			throw new InvalidSessionIdException();

		try {
			logger.info(
					"EA_IT_Equip_Status() starting... sessionID: " + sessionID + " record.length:" + statusList.length);
			if (logger.isDebugEnabled()) {
				for (EquipStatusData data : statusList) {
					logger.debug("EA_IT_Equip_Status() record:" + Recorder.getEquipStatusRecord(data));
				}
			}
			EAUtil.eaAccessDenied();

			int result = processor.process_Equip_Status("CVMS", statusList);
			logger.info("EA_IT_Equip_Status() done. restuls = " + result);
			return result;
		} catch (Exception ex) {
			logger.error("EA_IT_Equip_Status() failed!", ex);
			return Constant.FAILURE_SYSTEM;
		}

	}

}
