package itransport.oim.glideintf;

import java.util.Set;

import org.apache.log4j.Logger;
import org.omg.CosNotifyComm.StructuredPullSupplier;

import SCATS.AlarmMgrAlarmStruct;
import SCATS.AlarmMgrAlarmStructHelper;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Recieves New,Ack & Clear Alarms From Scats and Send to OIE
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author Ravi
 * @version 1.0, 23 Jun 2003
 * 
 *          Yang xiaobo modified 01/05/2006
 */

public class Glide_AlarmChannel {

	private static boolean _ready = false;

	private static Set<String> _filter = Configs.getAlarmFilters();
	private static Set<String> _regionfilter = Configs.getRegionAlarmFilters();

	private static Logger _log = Logger.getLogger(Glide_AlarmChannel.class);

	private static StructuredPullSupplier pullSupplier = null;

	private static GuardedQueue _queue = new GuardedQueue(1000);
	private static Thread alarmThread = new Thread() {
		@Override
		public void run() {
			while (true) {
				flushAlarmsToOIE();
			}
		}
	};
	static {
		alarmThread.start();
	}

	public Glide_AlarmChannel() {
	}

	/**
	 * Flushes All Alarms to OIE
	 * 
	 * 
	 * Yang xiaobo Parked Alarm filtering mechanism modified 01/05/2005
	 * 
	 */
	private static void flushAlarmsToOIE() {
		String alarm_id = "";
		int source_id;
		int node_id = 0;
		int alarm_type;
		String frn = "";
		byte zoneId = 0;
		String status = "";
		long ackDate;
		long detectDate;
		long clearDate;
		String userId = "";
		byte glide_userId;
		String remarks = "";
		String desc = "";

		AlarmMgrAlarmStruct alarm = (AlarmMgrAlarmStruct) _queue.get();
		_log.info("Glide_AlarmChannel, alarm from GLIDE=" + alarm.toString().replace("\n", ""));
		// check whether this alarm belongs to site or region
		source_id = alarm.alarmId / 100;
		// need to filter out all alarms other than site specific
		if (source_id < 65000) {
			alarm_type = alarm.alarmId % 100;
			_log.debug("Glide_AlarmChannel, tech alarm, source ID=" + source_id + ", alarm type=" + alarm_type);

			// ///////////////// Yang xiaobo 01/05/2006 //////////
			CorbaServerOIE.updateRealTimeParkedAlarmFilter(alarm);
			// ////////////////////////////////////////////////////

			// filter out alarms as stated in properties file
			if (_filter.contains(String.valueOf(alarm_type))) {
				// filter out hiddent alarms
				if (!isAlarmHidden(alarm.state)) {

					// filter out all alalrms belong to Park site,Rq:by LTA (Chua)15/06/04
					// CET informed that there might be risk of loosing alrms if once site
					// becomes unparked as there is no alarm for unparking, any how the list
					// of parked sites (pkfilter) will be updated every week (after weekly
					// update of configuration data), if there is a need for immediate update
					// of pkfilter, then glidei or oie or corbaserver need to restart

					// New Parked Site Alarm Filtering mechanism
					// Update Parked Site Alarm Filter List after the filtering

					// Yang xiaobo 01/05/2006
					// if (!CorbaServerOIE._pkFilterRealTime.contains(String.valueOf(source_id))) {

					// (version 6.7)
					// if (CorbaServerOIE.passPKFilter(String.valueOf(source_id),alarm.alarmDate,
					// alarm.alarmTime) ) {

					glide_userId = (byte) alarm.userId;
					remarks = alarm.remarks;
					if (remarks == null) {
						remarks = "";
					}

					// TSMFault _tsmFault = GlideAlarmFormat.getTSMFault();
					// UMH2 to abolish this TSMFault class, which will be taken away from Glide
					// Alarm structure
					// March 2006 Yang xiaobo

					// Date formats to be converted to long before passing to OI Engine
					detectDate = GlideAlarmFormat.getFormatedDate(alarm.alarmDate, alarm.alarmTime);
					ackDate = GlideAlarmFormat.getFormatedDate(alarm.ackDate, alarm.ackTime);
					if (((alarm.state == 0) && (alarm.userId == 0) && (alarm.count == 0)) || alarm.state == 2) {
						clearDate = System.currentTimeMillis();
					} else {
						clearDate = 0;
					}
					itransport.Tech_Alarm_GLIDE glide_alarm = new itransport.Tech_Alarm_GLIDE(alarm_id, source_id,
							node_id, alarm_type, frn,
							// _tsmFault,
							zoneId, status, ackDate, detectDate, clearDate, alarm.count, userId, glide_userId,
							alarm.alarmId, remarks, desc, "", // UMH_send_flag;
							0L, // report_time;
							(byte) 0, // work_order_priority;

							"", // reported_failure_class;
							"", // UMH_remarks;
							"", // reported_by;

							"", // caller_name;
							"", // caller_contact_no;
							0L, // caller_time;
							"", // cso_name;
							false // dup
							, (short) 1 // (version 6.9) - new field "Caller_Origin"
					);
					if (alarm.state <= 3) {
						short result = -1;
						if ((alarm.state == 3) && (alarm.userId == 0) && (alarm.count > 0)) {
							printMsg("NewAlarm", glide_alarm.toString().replace("\n", ""));

							// (version 6.7)
							if (CorbaServerOIE.passPKFilter(String.valueOf(source_id), alarm.alarmDate,
									alarm.alarmTime)) {

								result = CorbaClientOIE.GO_AlarmNew(glide_alarm);
								if (result == GlobalVars.SUCCESS) {
									printSuccess("NewAlarm");
								}

								// (version 6.7)
							} else {
								// useful for debugging
								_log.info("Glide_AlarmChannel, parked site new alarm discarded");
							}

						} else if ((alarm.state == 2) && (alarm.count > 0)) {
							printMsg("UnAck ClearAlarm", glide_alarm.toString().replace("\n", ""));
							result = CorbaClientOIE.GO_AlarmClear(glide_alarm);
							if (result == GlobalVars.SUCCESS) {
								printSuccess("UnAck ClearAlarm");
							}
						} else if ((alarm.state == 1) && (alarm.userId > 0) && (alarm.count > 0)) {
							printMsg("AckAlarm", glide_alarm.toString().replace("\n", ""));
							result = CorbaClientOIE.GO_AlarmAck(glide_alarm);
							if (result == GlobalVars.SUCCESS) {
								printSuccess("AckAlarm");
							}
						} else if ((alarm.state == 0) && (alarm.userId == 0) && (alarm.count == 0)) {
							printMsg("ClearAlarm", glide_alarm.toString().replace("\n", ""));
							result = CorbaClientOIE.GO_AlarmClear(glide_alarm);
							if (result == GlobalVars.SUCCESS) {
								printSuccess("ClearAlarm");
							}
						}
					}

					// (version 6.7)
					// } // pk filter
					// else {
					// //useful for debugging
					// _log.info("Glide_AlarmChannel, Parked Site Alarm Discarded");
					// }

				} // hidden
				else
					_log.info("Glide_AlarmChannel, hidden alarm discarded");
			} else
				// filter
				_log.info("Glide_AlarmChannel, alarm filtered");
		} // if it is site specific alarm
		else if (source_id >= 100000 && source_id <= 164000) { // source id>=100000 && <=164000 is region alarm
			// Region alarm, added for UMH, Feb. 17, 2005, Chen Gang
			alarm_type = alarm.alarmId % 100;
			_log.info("Glide_AlarmChannel, region alarm, source ID=" + source_id + ", alarm type=" + alarm_type);
			// filter out alarms as stated in properties file
			if (_regionfilter.contains(String.valueOf(alarm_type))) {
				// filter out hiddent alarms
				if (!isAlarmHidden(alarm.state)) {
					_log.debug("Scats send region alarm to GI :" + alarm.toString().replace("\n", ""));
					// Convert the values to be i-transport compatible
					glide_userId = (byte) alarm.userId;
					remarks = alarm.remarks;
					if (remarks == null) {
						remarks = "";
					}

					// TSMFault _tsmFault = GlideAlarmFormat.getTSMFault();
					// UMH2 to abolish this TSMFault class, which will be taken away from Glide
					// Alarm structure
					// March 2006 Yang xiaobo

					// Date formats to be converted to long before passing to OI Engine
					detectDate = GlideAlarmFormat.getFormatedDate(alarm.alarmDate, alarm.alarmTime);
					ackDate = GlideAlarmFormat.getFormatedDate(alarm.ackDate, alarm.ackTime);
					if (((alarm.state == 0) && (alarm.userId == 0) && (alarm.count == 0)) || alarm.state == 2) {
						clearDate = System.currentTimeMillis();
					} else {
						clearDate = 0;
					}
					itransport.Tech_Alarm_GLIDE glide_alarm = new itransport.Tech_Alarm_GLIDE(alarm_id, source_id,
							node_id, alarm_type + 70, frn,
							// _tsmFault,
							zoneId, status, ackDate, detectDate, clearDate, alarm.count, userId, glide_userId,
							alarm.alarmId, remarks, desc, "", // UMH_send_flag;
							0L, // report_time;
							(byte) 0, // work_order_priority;

							"", // reported_failure_class;
							"", // UMH_remarks;
							"", // reported_by;

							"", // caller_name;
							"", // caller_contact_no;
							0L, // caller_time;
							"", // cso_name;
							false // dup
							, (short) 1 // (version 6.9) - new field "Caller_Origin"
					);
					if (alarm.state <= 3) {
						short result = -1;
						if ((alarm.state == 3) && (alarm.userId == 0) && (alarm.count > 0)) {
							printMsg("NewAlarm", glide_alarm.toString().replace("\n", ""));
							result = CorbaClientOIE.GO_AlarmNew(glide_alarm);
							if (result == GlobalVars.SUCCESS) {
								printSuccess("NewAlarm");
							}
						} else if ((alarm.state == 2) && (alarm.count > 0)) {
							printMsg("UnAck ClearAlarm", glide_alarm.toString().replace("\n", ""));
							result = CorbaClientOIE.GO_AlarmClear(glide_alarm);
							if (result == GlobalVars.SUCCESS) {
								printSuccess("UnAck ClearAlarm");
							}
						} else if ((alarm.state == 1) && (alarm.userId > 0) && (alarm.count > 0)) {
							printMsg("AckAlarm", glide_alarm.toString().replace("\n", ""));
							result = CorbaClientOIE.GO_AlarmAck(glide_alarm);
							if (result == GlobalVars.SUCCESS) {
								printSuccess("AckAlarm");
							}
						} else if ((alarm.state == 0) && (alarm.userId == 0) && (alarm.count == 0)) {
							printMsg("ClearAlarm", glide_alarm.toString().replace("\n", ""));
							result = CorbaClientOIE.GO_AlarmClear(glide_alarm);
							if (result == GlobalVars.SUCCESS) {
								printSuccess("ClearAlarm");
							}
						}
					}
					// ////////////////////////////////////////////
				} // hidden
				else
					_log.info("Glide_AlarmChannel, hidden alarm discarded");
			} // filter
			else
				_log.info("Glide_AlarmChannel, alarm filtered");
		}
		// Region alarm, added for UMH, Feb. 17, 2005, Chen Gang--End
	} // flushed alarms to oiengine

	/**
	 * Returns true if the Alarm is Hiddent Alarm
	 * 
	 * @param state
	 * @return
	 */
	public static boolean isAlarmHidden(byte state) {
		boolean hidden = false;
		String mask = "";
		mask = Integer.toBinaryString(state);
		int length = mask.length();
		if (length > 3) {
			if (mask.substring(length - 4, length - 3).equals("1")) {
				hidden = true;
			}
		}
		return hidden;
	}

	public static boolean isReady() {
		return _ready;
	}

	/**
	 * Starts a thread to monitor incoming detector counts
	 */
	public static void init() {

		try {
			pullSupplier = CorbaChannelUtil.createStructuredProxyPullSupplier("AlarmMgrAlarmDataChannel");

			_ready = true;
			if (_ready) {
				Thread d = new Thread(new Runnable() {
					@Override
					public void run() {
						while (_ready) {
							try {
								org.omg.CORBA.Any data = pullSupplier.pull_structured_event().remainder_of_body;
								// set the current message time
								GlideInterfaceLinksMonitor.setLatestMessageTime(System.currentTimeMillis());
								AlarmMgrAlarmStruct alarm = AlarmMgrAlarmStructHelper.extract(data); // *YL* 041201
								_queue.put(alarm);
							} catch (Exception e) {
								_log.error("Error in handling of data from pullSupplier", e);
								disconnect();
							}
						}
					}
				});
				d.start();
			} // if
		} catch (Exception e) {
			_log.error("Error in createStructuredProxyPullSupplier", e);
			disconnect();
		}
	} // startAlarmChannel

	public static void printMsg(String alarm, String details) {
		_log.debug("GI sending " + alarm + " to OIE :" + details);
	}

	public static void printSuccess(String str) {
		_log.debug("Sending " + str + " to OIE Success");
	}

	private static void disconnect() {
		_ready = false;
		CorbaChannelUtil.cleanup(pullSupplier);
	}

}
