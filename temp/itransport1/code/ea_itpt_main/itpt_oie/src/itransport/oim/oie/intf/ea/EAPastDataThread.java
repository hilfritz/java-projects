package itransport.oim.oie.intf.ea;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;

import org.apache.log4j.Logger;

import itransport.T_CVMS;
import itransport.T_RVMS;
import itransport.T_VMS1;
import itransport.T_VMS2;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.alarm.tech.Tech_Alarm_EA_Item;
import itransport.oim.oie.alert.Traffic_Alert_EA_Item;
import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.corba.server.CorbaServerEA;
import itransport.oim.oie.db.ope.DB_VMS_Lib;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.equipment.EquipmentClassifier;
import itransportEA.TechAlarmData;
import itransportEA.TechAlarmDataSeqHolder;
import itransportEA.Tech_Alarm_EA;
import itransportEA.TrafficAlertDataSeqHolder;
import itransportEA.TravelTimeDataSeqHolder;

public class EAPastDataThread {
	private static Logger log = Logger.getLogger(EAPastDataThread.class);
	private String state = GlobalVars.EA_PAST_DATA_STATE_IDLE;
	private String pastDataType = null;
	private Thread pastDataThread = null;
	private String[] systemIds = null;
	private LinkedHashMap<Date, Date> startEndDates = null;
	private Date startDate = null;
	private Date endDate = null;
	private boolean isPastCarparkDataRecievedComplete = false;
	private boolean isPastTrafficMeasureRecievedComplete = false;
	private boolean isThreadToBeKilled = false;

	public EAPastDataThread(String pastDataType) {
		this.pastDataType = pastDataType;
		this.state = GlobalVars.EA_PAST_DATA_STATE_IDLE;
	}

	public void haveRecievedCarparkData() {
		// Ignore if the thread is not in idling mode
		if (!isIdle()) {
			log.debug("Past carpark data received");
			isPastCarparkDataRecievedComplete = true;
			pastDataThread.interrupt();
		}
	}

	public void haveRecievedTrafficMeasure() {
		// Ignore if the thread is not in idling mode
		if (!isIdle()) {
			log.debug("Past traffic measure received");
			isPastTrafficMeasureRecievedComplete = true;
			pastDataThread.interrupt();
		}
	}

	private Thread initCarparkDataThread() {
		Thread thread = new Thread(new Runnable() {
			private boolean isTimeout = false;

			@Override
			public void run() {
				try {
					log.info("Start thread to get Past Carpark Data: " + pastDataType);
					state = GlobalVars.EA_PAST_DATA_STATE_REQUESTING;

					// Process through the dates
					Iterator<Entry<Date, Date>> it = startEndDates.entrySet().iterator();

					while (it.hasNext()) {
						Entry<Date, Date> date = it.next();

						// Retry max 3 times
						for (int i = 0; i < 3; i++) {

							// If thread is triggered to be stop
							if (isThreadToBeKilled)
								return;

							isTimeout = false;
							isPastCarparkDataRecievedComplete = false;
							Exception exceptionCaught = null;

							try {
								log.info("Signal to EA to get Past carpark data: " + date.getKey() + " - "
										+ date.getValue());
								// Get past data
								int ret = CorbaClientEA.OI_EA_PGSPastCarparkData_Get(date.getKey().getTime(),
										date.getValue().getTime());

								if (ret != GlobalVars.RETURN_SUCCESS) {
									throw new Exception("Fail corba - OI_EA_PGSPastCarparkData_Get ");
								}

								// Timeout if never recieved carpark data for
								// more than 60 minutes
								synchronized (this) {
									this.wait(Configs.getEaLinkRecoveryTimeoutMins() * 60 * 1000);
								}
							} catch (Exception ex) {
								exceptionCaught = ex;
							} finally {
								if (isPastCarparkDataRecievedComplete) {
									log.info("Finish recieving past carpark data in time");
								} else {
									log.warn("Timeout");
									if (exceptionCaught != null)
										log.warn(exceptionCaught);
									isTimeout = true;
								}
							}

							// If never timeout, can exit the thread
							if (!isTimeout)
								return;
						}

						sendTechAlarm(pastDataType, date.getKey().getTime(), date.getValue().getTime());
					}
				} finally {
					state = GlobalVars.EA_PAST_DATA_STATE_IDLE;
					log.info("End thread to get Past Carpark Data: " + pastDataType);
				}
			}
		});
		thread.setDaemon(true);
		return thread;
	}

	private Thread initTechAlarmThread() {
		Thread thread = new Thread(new Runnable() {

			@Override
			public void run() {
				try {
					log.info("Start thread to get Past Tech Alarm: " + pastDataType);
					state = GlobalVars.EA_PAST_DATA_STATE_REQUESTING;

					for (String systemId : systemIds) {
						// Retry max 3 times
						for (int i = 0; i < 3; i++) {

							// If thread is triggered to be stop
							if (isThreadToBeKilled)
								return;

							try {
								// Get past data
								itransportEA.TechAlarmDataSeqHolder alarmList = new TechAlarmDataSeqHolder();
								int ret = CorbaClientEA.OI_EA_PastTechAlarm_Get(systemId, startDate.getTime(),
										endDate.getTime(), alarmList);

								if (ret != GlobalVars.RETURN_SUCCESS) {
									throw new Exception("Fail corba - OI_EA_PastTechAlarm_Get ");
								} else {
									log.info("Number of Past Tech Alarm from EA: " + alarmList.value.length);

									for (TechAlarmData data : alarmList.value) {

										log.info("Processing Past Tech Alarm =" + data.alarmID);
										Tech_Alarm_EA eaAlarm = new Tech_Alarm_EA();
										eaAlarm.alarm_id = data.alarmID;
										eaAlarm.alarmCode = String.valueOf(data.alarmCode);
										eaAlarm.detectDate = data.detTime;
										eaAlarm.equipmentId = data.equipID;
										eaAlarm.failure_class = data.failureClass;
										eaAlarm.status = String.valueOf(data.status);

										Tech_Alarm_EA_Item item = new Tech_Alarm_EA_Item(eaAlarm);
										item.saveToHisDB();
									}

									return;
								}

							} catch (Exception ex) {
								log.warn("Error in getting Past Tech Alarm from EA", ex);
							}
						}
						sendTechAlarm(systemId, startDate.getTime(), endDate.getTime());
					}
				} finally {
					state = GlobalVars.EA_PAST_DATA_STATE_IDLE;
					log.info("End thread to get Past Tech Alarm: " + pastDataType);
				}

			}
		}, "EARecovery.TechAlarmThread");
		thread.setDaemon(true);
		return thread;
	}

	private Thread initTrafficAlertThread() {
		Thread thread = new Thread(new Runnable() {

			@Override
			public void run() {
				try {
					log.info("Start thread to get Past Traffic Alert");
					state = GlobalVars.EA_PAST_DATA_STATE_REQUESTING;

					// Retry max 3 times
					for (int i = 0; i < 3; i++) {

						// If thread is triggered to be stop
						if (isThreadToBeKilled)
							return;

						try {
							// Get past data
							itransportEA.TrafficAlertDataSeqHolder alertList = new TrafficAlertDataSeqHolder();
							int ret = CorbaClientEA.OI_EA_PastTrafficAlert_Get(startDate.getTime(), endDate.getTime(),
									alertList);

							if (ret != GlobalVars.RETURN_SUCCESS) {
								throw new Exception("Fail corba - OI_EA_PastTrafficAlert_Get ");
							} else {

								log.info("Number of Past Traffic Alert from EA: " + alertList.value.length);

								// Process Past Traffic Alert from EA
								for (itransportEA.TrafficAlertData alert : alertList.value) {

									log.info("Processing Past Traffic Alert =" + alert.alertID);
									itransportEA.Traffic_Alert_EA data = new itransportEA.Traffic_Alert_EA();
									data.alertID = alert.alertID;
									data.detectDate = alert.detTime;
									data.incidentType = alert.incidentType;
									data.equipID = alert.equipID;
									data.laneAffected = alert.laneAffected;

									Traffic_Alert_EA_Item alert_item = new Traffic_Alert_EA_Item(data);

									// Save to Historical database
									alert_item.setAcknowledged();
									alert_item.saveToHisDB();

								}

								return;
							}

						} catch (Exception ex) {
							log.warn("Error in getting Past Traffic Alert from EA", ex);
						}
					}
					sendTechAlarm(pastDataType, startDate.getTime(), endDate.getTime());
				} finally {
					state = GlobalVars.EA_PAST_DATA_STATE_IDLE;
					log.info("End thread to get Past Traffic Alert");
				}
			}
		}, "EARecovery.TrafficAlertThread");
		thread.setDaemon(true);
		return thread;
	}

	private Thread initTrafficMeasureThread() {
		Thread thread = new Thread(new Runnable() {
			private boolean isTimeout = false;

			@Override
			public void run() {
				try {
					log.info("Start thread to get Past Traffic Measure");
					state = GlobalVars.EA_PAST_DATA_STATE_REQUESTING;

					// Process through the dates
					Iterator<Entry<Date, Date>> it = startEndDates.entrySet().iterator();

					while (it.hasNext()) {
						Entry<Date, Date> date = it.next();

						// Retry max 3 times
						for (int i = 0; i < 3; i++) {

							// If thread is triggered to be stop
							if (isThreadToBeKilled)
								return;

							isTimeout = false;
							isPastTrafficMeasureRecievedComplete = false;
							Exception exceptionCaught = null;

							try {
								// Get past data
								int ret = CorbaClientEA.OI_EA_PastTrafficMeasure_Get(date.getKey().getTime(),
										date.getValue().getTime());

								if (ret != GlobalVars.RETURN_SUCCESS) {
									throw new Exception("Fail corba - OI_EA_PastTrafficMeasure_Get ");
								}

								// Timeout if never recieved traffic measure for
								// more than 60 minutes
								synchronized (this) {
									this.wait(Configs.getEaLinkRecoveryTimeoutMins() * 60 * 1000);
								}
							} catch (Exception ex) {
								exceptionCaught = ex;
							} finally {

								if (isPastTrafficMeasureRecievedComplete) {
									log.info("Finish recieving past traffic measure in time");
								} else {
									log.warn("Error in getting Past Traffic Measure from EA");
									if (exceptionCaught != null)
										log.warn(exceptionCaught);
									isTimeout = true;
								}
							}

							// If never timeout, can exit the thread
							if (!isTimeout)
								return;
						}

						sendTechAlarm(pastDataType, date.getKey().getTime(), date.getValue().getTime());
					}
				} finally {
					state = GlobalVars.EA_PAST_DATA_STATE_IDLE;
					log.info("End thread to get Past traffic measure");
				}
			}
		});
		thread.setDaemon(true);
		return thread;
	}

	private Thread initTravelTimeThread() {
		Thread thread = new Thread(new Runnable() {

			@Override
			public void run() {
				try {
					log.info("Start thread to get Past Travel Time");
					state = GlobalVars.EA_PAST_DATA_STATE_REQUESTING;

					// Retry max 3 times
					for (int i = 0; i < 3; i++) {

						// If thread is triggered to be stop
						if (isThreadToBeKilled)
							return;

						try {
							// Get past data
							itransportEA.TravelTimeDataSeqHolder ttList = new TravelTimeDataSeqHolder();
							int ret = CorbaClientEA.OI_EA_PastTravelTime_Get(startDate.getTime(), endDate.getTime(),
									ttList);

							if (ret != GlobalVars.RETURN_SUCCESS) {
								throw new Exception("Fail corba - OI_EA_PastTravelTime_Get ");
							}

							log.info("Number of Past Travel Time from EA: " + ttList.value.length);

							// Process Past Travel Time from EA
							ret = CorbaServerEA.sendTravelTimeToDEM(ttList.value);
							log.info("Number of Past Travel Time from EA. TravelTime =" + ret);

							return;

						} catch (Exception ex) {
							log.warn("Error in getting Past Travel Time from EA", ex);
						}
					}
					sendTechAlarm(pastDataType, startDate.getTime(), endDate.getTime());

				} finally {
					state = GlobalVars.EA_PAST_DATA_STATE_IDLE;
					log.info("End thread to get Past Travel Time");
				}
			}
		});
		thread.setDaemon(true);
		return thread;
	}

	private Thread initVMSLibraryThread() {
		Thread thread = new Thread(new Runnable() {

			@Override
			public void run() {
				try {
					log.info("Start thread to get VMS Library");
					state = GlobalVars.EA_PAST_DATA_STATE_REQUESTING;

					// If thread is triggered to be stop
					if (isThreadToBeKilled)
						return;

					// UPDATE CVMS
					// Retry max 3 times
					for (int i = 0; i < 3; i++) {
						try {
							itransportEA.VMSMsgDataSeqHolder msgList = new itransportEA.VMSMsgDataSeqHolder();
							int ret = CorbaClientEA.OI_EA_VMSLibrary_GetUpdate(EquipmentClassifier.EA_EQT_TYPE_CVMS,
									startDate.getTime(), endDate.getTime(), msgList);

							if (ret != GlobalVars.RETURN_SUCCESS) {
								throw new Exception("Fail corba - OI_EA_VMSLibrary_GetUpdate ");
							}

							log.info("Number of CVMS from EA: " + msgList.value.length);
							T_CVMS[] cvmsList = EAVMSMsgHandling.convertToCVMSLibraryList(msgList.value);
							DB_VMS_Lib.updateCVMSLibraryInDB(cvmsList);

						} catch (Exception ex) {
							log.warn("Error in getting CVMS Msg from EA", ex);
							sendTechAlarm(pastDataType, startDate.getTime(), endDate.getTime());
						}
					}

					// If thread is triggered to be stop
					if (isThreadToBeKilled)
						return;

					// UPDATE RVMS
					// Retry max 3 times
					for (int i = 0; i < 3; i++) {
						try {
							itransportEA.VMSMsgDataSeqHolder msgList = new itransportEA.VMSMsgDataSeqHolder();
							int ret = CorbaClientEA.OI_EA_VMSLibrary_GetUpdate(EquipmentClassifier.EA_EQT_TYPE_RVMS,
									startDate.getTime(), endDate.getTime(), msgList);

							if (ret != GlobalVars.RETURN_SUCCESS) {
								throw new Exception("Fail corba - OI_EA_VMSLibrary_GetUpdate ");
							}

							log.info("Number of RVMS from EA: " + msgList.value.length);
							T_RVMS[] rvmsList = EAVMSMsgHandling.convertToRVMSLibraryList(msgList.value);
							DB_VMS_Lib.updateRVMSLibraryInDB(rvmsList);

						} catch (Exception ex) {
							log.warn("Error in getting RVMS Msg from EA", ex);
							sendTechAlarm(pastDataType, startDate.getTime(), endDate.getTime());
						}
					}

					// If thread is triggered to be stop
					if (isThreadToBeKilled)
						return;

					// UPDATE VMS1
					// Retry max 3 times
					for (int i = 0; i < 3; i++) {
						try {
							itransportEA.VMSMsgDataSeqHolder msgList = new itransportEA.VMSMsgDataSeqHolder();
							int ret = CorbaClientEA.OI_EA_VMSLibrary_GetUpdate(EquipmentClassifier.PGS_EQT_TYPE_VMS1,
									startDate.getTime(), endDate.getTime(), msgList);

							if (ret != GlobalVars.RETURN_SUCCESS) {
								throw new Exception("Fail corba - OI_EA_VMSLibrary_GetUpdate ");
							}

							log.info("Number of VMS1 from EA: " + msgList.value.length);
							T_VMS1[] vms1List = EAVMSMsgHandling.convertToVMS1LibraryList(msgList.value);
							DB_VMS_Lib.updateVMS1LibraryInDB(vms1List);

						} catch (Exception ex) {
							log.warn("Error in getting VMS1 Msg from EA", ex);
							sendTechAlarm(pastDataType, startDate.getTime(), endDate.getTime());
						}
					}

					// If thread is triggered to be stop
					if (isThreadToBeKilled)
						return;

					// UPDATE VMS2
					// Retry max 3 times
					for (int i = 0; i < 3; i++) {
						try {
							itransportEA.VMSMsgDataSeqHolder msgList = new itransportEA.VMSMsgDataSeqHolder();
							int ret = CorbaClientEA.OI_EA_VMSLibrary_GetUpdate(EquipmentClassifier.PGS_EQT_TYPE_VMS2,
									startDate.getTime(), endDate.getTime(), msgList);

							if (ret != GlobalVars.RETURN_SUCCESS) {
								throw new Exception("Fail corba - OI_EA_VMSLibrary_GetUpdate ");
							}

							log.info("Number of VMS2 from EA: " + msgList.value.length);
							T_VMS2[] vms2List = EAVMSMsgHandling.convertToVMS2LibraryList(msgList.value);
							DB_VMS_Lib.updateVMS2LibraryInDB(vms2List);

							log.info("Number of VMS2 Msg from EA =" + ret);

						} catch (Exception ex) {
							log.warn("Error in getting VMS2 Msg from EA", ex);
							sendTechAlarm(pastDataType, startDate.getTime(), endDate.getTime());
						}
					}
				} finally {
					state = GlobalVars.EA_PAST_DATA_STATE_IDLE;
					log.info("End thread to get Past Travel Time");
				}
			}
		});
		thread.setDaemon(true);
		return thread;
	}

	public boolean isIdle() {
		return GlobalVars.EA_PAST_DATA_STATE_IDLE.equals(state);
	}

	public void stop() {
		if (!isIdle()) {
			log.info("Stopping past thread: " + pastDataType + (systemIds != null ? ", systemId:" + systemIds : ""));
			isThreadToBeKilled = true;
			pastDataThread.interrupt();
			state = GlobalVars.EA_PAST_DATA_STATE_IDLE;
			isPastCarparkDataRecievedComplete = false;
			isPastTrafficMeasureRecievedComplete = false;
		}
	}

	/**
	 * For Past Tech Alarm
	 * 
	 * @param startDate
	 * @param endDate
	 * @param systemId
	 */
	public void getPastData(Date startDate, Date endDate, String[] systemIds) {
		this.systemIds = systemIds;
		getPastData(startDate, endDate);
	}

	/**
	 * For Past Travel Time or Past Traffic Alert
	 * 
	 * @param startDate
	 * @param endDate
	 */
	public void getPastData(Date startDate, Date endDate) {
		log.info("Requesting for past: " + pastDataType + (systemIds != null ? ", systemId:" + systemIds : ""));
		this.startDate = startDate;
		this.endDate = endDate;

		// Match the data type to determine which past data to get from EA
		if (GlobalVars.EA_PAST_DATA_TYPE_TRAVEL_TIME.equals(pastDataType))
			pastDataThread = initTravelTimeThread();
		else if (GlobalVars.EA_PAST_DATA_TYPE_TRAFFIC_ALERT.equals(pastDataType))
			pastDataThread = initTrafficAlertThread();
		else if (GlobalVars.EA_PAST_DATA_TYPE_TECH_ALARM.equals(pastDataType))
			pastDataThread = initTechAlarmThread();
		else if (GlobalVars.EA_PAST_DATA_TYPE_VMS_MSG.equals(pastDataType))
			pastDataThread = initVMSLibraryThread();

		pastDataThread.start();
	}

	/**
	 * For Past Traffic Measure or Past Carpark Data
	 * 
	 * @param startEndDates
	 */
	public void getPastData(LinkedHashMap<Date, Date> startEndDates) {
		log.info("Requesting for past: " + pastDataType);
		this.startEndDates = startEndDates;

		// Match the data type to determine which past data to get from EA
		if (GlobalVars.EA_PAST_DATA_TYPE_TRAFFIC_MEASURE.equals(pastDataType)) {
			pastDataThread = initTrafficMeasureThread();
		} else if (GlobalVars.EA_PAST_DATA_TYPE_CARPARK_DATA.equals(pastDataType)) {
			pastDataThread = initCarparkDataThread();
		}

		pastDataThread.start();
	}

	private Tech_Alarm_EA_Item generateAlarm(long startTime, long endTime) {
		itransportEA.Tech_Alarm_EA alarm = new Tech_Alarm_EA();

		alarm.alarmCode = "0"; // To be filled

		if (GlobalVars.EA_PAST_DATA_TYPE_TRAFFIC_ALERT.equals(pastDataType))
			alarm.alarmCode = GlobalVars.EA_PAST_DATA_ALARM_CODE_TRAFFIC_ALERT;
		else if (GlobalVars.EA_PAST_DATA_TYPE_TRAFFIC_MEASURE.equals(pastDataType))
			alarm.alarmCode = GlobalVars.EA_PAST_DATA_ALARM_CODE_TRAFFIC_MEASURE;
		else if (GlobalVars.EA_PAST_DATA_TYPE_TRAVEL_TIME.equals(pastDataType))
			alarm.alarmCode = GlobalVars.EA_PAST_DATA_ALARM_CODE_TRAVEL_TIME;
		else if (GlobalVars.EA_PAST_DATA_TYPE_CARPARK_DATA.equals(pastDataType))
			alarm.alarmCode = GlobalVars.EA_PAST_DATA_ALARM_CODE_CARPARK_DATA;
		else if (GlobalVars.EA_PAST_DATA_TYPE_TECH_ALARM.equals(pastDataType)) {
			alarm.alarmCode = GlobalVars.EA_PAST_DATA_ALARM_CODE_TECHNICAL_ALARM;

		}
		alarm.alarm_id = "EA_ITPTEALK_" + pastDataType + "_" + alarm.alarmCode;
		alarm.failure_class = "ITPTEALK";
		alarm.equipmentId = "ITPTEALK_" + pastDataType; // EAPASTDATA
		alarm.detectDate = new Date().getTime();
		alarm.status = String.valueOf(Tech_Alarm_Base.EA_STATUS_RAISED);

		SimpleDateFormat sdf = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss");
		alarm.desc = "Unable to recover past datas : Start time=" + sdf.format(startTime) + ", end time="
				+ sdf.format(endTime);
		log.info("generateAlarm=" + alarm.desc);
		return new Tech_Alarm_EA_Item(alarm);
	}

	private void sendTechAlarm(String name, long startTime, long endTime) {
		// Raise Tech Alarm, failed to retrieved past data from EA
		log.info("Failed to receive past data from EA, raising Tech Alarm: " + name);
		Tech_Alarm_EA_Item alarm = generateAlarm(startTime, endTime);
		log.debug("Alarm Contents: " + alarm);
		TechAlarmHandling.handleNew(alarm);
	}
}
