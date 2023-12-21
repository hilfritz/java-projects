package itransport.oim.oie.alarm.reading;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;

import itransport.Reading_Alarm;
import itransport.Reading_Alarm_Fire;
import itransport.Reading_Alarm_PMCS;
import itransport.Tech_Alarm_EMAS;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The buffer to holds all current reading alarms
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */

public class Reading_Alarm_Buffer {
	private static Logger log = Logger.getLogger(Reading_Alarm_Buffer.class);
	private final Map<String, Reading_Alarm_Base> _map = new HashMap<String, Reading_Alarm_Base>();

	public synchronized void add(Reading_Alarm_Base alarm) {
		_map.put(alarm.getID(), alarm);
	}

	public synchronized Reading_Alarm_Base get(String alarm_id) {
		Reading_Alarm_Base alarm = _map.get(alarm_id);
		return alarm;
	}

	public synchronized boolean isNew(Reading_Alarm_Base alarm) {
		return !_map.containsKey(alarm.getID());
	}

	public synchronized void delete(String id) {
		_map.remove(id);
	}

	public synchronized void initReadingFireAlarmFromEMAS2(Tech_Alarm_EMAS[] data) {
		Set<String> emas2ids = new HashSet<String>(); // remember all ids from emas2

		for (int i = 0; i < data.length; i++) {
			String class_id = GlobalVars.getClassID(data[i].equipmentId);
			Reading_Alarm_Base emas2Alarm = null;

			if (Reading_Alarm_Base.isPMCSReadingAlarm(class_id, data[i].alarmCode)) {
				Reading_Alarm_PMCS temp = new Reading_Alarm_PMCS(data[i].alarm_id, data[i].detectDate, data[i].ackDate,
						data[i].clearDate, data[i].userId, data[i].equipmentId, data[i].alarmCode, data[i].freeText,
						data[i].status, data[i].desc, data[i].zoneId, data[i].UMH_send_flag, data[i].report_time,
						data[i].work_order_priority, data[i].reported_failure_class, data[i].remarks,
						data[i].reported_by, data[i].caller_name, data[i].caller_contact_no, data[i].caller_time,
						data[i].cso_name, data[i].dup,
						data[i].caller_Origin); /*
												 * ver 6.26 - MJR94 - new "Caller_Origin" field
												 */

				emas2Alarm = new Reading_Alarm_PMCS_Item(temp);
			} else if (Reading_Alarm_Base.isFireReadingAlarm(class_id, data[i].alarmCode)) {
				Reading_Alarm_Fire temp = new Reading_Alarm_Fire(data[i].alarm_id, data[i].detectDate, data[i].ackDate,
						data[i].clearDate, data[i].userId, data[i].equipmentId, data[i].alarmCode, data[i].freeText,
						data[i].status, data[i].desc, data[i].zoneId, data[i].UMH_send_flag, data[i].report_time,
						data[i].work_order_priority, data[i].reported_failure_class, data[i].remarks,
						data[i].reported_by, data[i].caller_name, data[i].caller_contact_no, data[i].caller_time,
						data[i].cso_name, data[i].dup,
						data[i].caller_Origin); /*
												 * ver 6.26 - MJR94 - new "Caller_Origin" field
												 */
				emas2Alarm = new Reading_Alarm_Fire_Item(temp);
			} else {
				continue; // not a reading alarm, do nothing
			}

			String emas2id = emas2Alarm.getID();
			emas2ids.add(emas2id); // put all id from emas2 in the set

			Reading_Alarm_Base curralarm = _map.get(emas2id);
			if (curralarm == null) { // if this alarm NOT in buffer, means a new
										// alarm
				_map.put(emas2id, emas2Alarm);
				emas2Alarm.sendToAllCCMs();
			} else { // this alarm already in buffer
				if (emas2Alarm.getClearTime() != 0) { // this alarm closed by
														// emas, we suppose its
														// clear time should be
														// set
					Reading_Alarm_Base curAlarm = _map.get(emas2id);
					if (curAlarm.isAcknowledged()) { // so if current alarm is
														// acked, it should be
														// closed
						curAlarm.setStatusToClose();
						curAlarm.setClearTime(emas2Alarm.getClearTime());
						curAlarm.deleteFromDB();
						curAlarm.saveToHisDB();
						curAlarm.sendCloseToAllCCMs();
					} else { // the alarm is clear by emas but not yet acked by
								// IW, set the clear time
						curAlarm.setClearTime(emas2Alarm.getClearTime());
						curAlarm.sendCloseWithoutAckToAllCCMs();
					}
				}
			}
		}

		// see if any our current alarm is not in emas' database
		Iterator<String> it = _map.keySet().iterator();
		while (it.hasNext()) {
			String key = it.next();
			if (!emas2ids.contains(key)) { // not in emas, so we delete this
											// alarm if it is acked
				Reading_Alarm_Base alarm = _map.get(key);
				if (alarm.isAcknowledged()) {
					alarm.setStatusToClose();
					alarm.deleteFromDB();
					alarm.saveToHisDB();
					alarm.sendCloseToAllCCMs();
				} else {
					; // if the alarm is not acked, do nothing
				}
			}
		}
	}

	public synchronized void setAllFlagsToWait() {
		Iterator<Reading_Alarm_Base> it = _map.values().iterator();
		while (it.hasNext()) {
			try {
				Reading_Alarm_Base alarm = it.next();
				if (alarm.isUMHFlag_Error()) { // error becomes wait if link UMH
												// linkup
					alarm.setUMHFlag_Wait();
				}
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
			}
		} // while
	}

	public synchronized void setAllFlagsToError() {
		Iterator<Reading_Alarm_Base> it = _map.values().iterator();
		while (it.hasNext()) {
			try {
				Reading_Alarm_Base alarm = it.next();
				if (alarm.isUMHFlag_Wait()) { // wait becomes error when UMH
												// down
					alarm.setUMHFlag_Error();
				}
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
			}
		} // while
	}

	public synchronized Reading_Alarm[] getReadingAlarmList() {
		List<Reading_Alarm> al = new LinkedList<Reading_Alarm>();
		Iterator<String> it = _map.keySet().iterator();
		while (it.hasNext()) {
			String key = it.next();
			Reading_Alarm_Base alarm = _map.get(key);
			Reading_Alarm temp = new Reading_Alarm();
			temp.class_id = alarm.getAlarmType();
			temp.reading_alarm_value = alarm.toAny();
			al.add(temp);
		} // while
		return al.toArray(new Reading_Alarm[0]);
	}

	private synchronized void checkToRemove() {
		// check Alarms, if the status is closed, remove it in one hour later
		Iterator<String> it = _map.keySet().iterator();

		while (it.hasNext()) {
			String alarm_id = it.next();
			Reading_Alarm_Base alarm = get(alarm_id);
			if (alarm.isClosed() && alarm.canBeRemoved()) {
				long term = System.currentTimeMillis() - alarm.getClearTime();
				if (term > Configs.getReading_Alarm_Buffer_ReservedTime() * 1000) {
					// ready to delete them ONE hour later after being closed
					it.remove();
					log.info("Reading_Alarm_Buffer, To Remove Closed Alarm=" + alarm.getID());
				}
			}
		} // while
	}

	private static Reading_Alarm_Buffer instance = null;

	private Reading_Alarm_Buffer() {
	}

	public synchronized static Reading_Alarm_Buffer getInstance() {
		if (instance == null) {
			instance = new Reading_Alarm_Buffer();
		}
		return instance;
	}

	public synchronized void add(Reading_Alarm_ST_Item[] newAlarms) {
		// put every id form ST into a set
		Map<String, Reading_Alarm_ST_Item> newAlarmsMap = new HashMap<String, Reading_Alarm_ST_Item>();

		for (int i = 0; i < newAlarms.length; i++) {
			newAlarmsMap.put(newAlarms[i].getID(), newAlarms[i]);
		}
		removeOutdated_ST(newAlarmsMap);

		for (int i = 0; i < newAlarms.length; i++) {
			Reading_Alarm_Base oldalarm = _map.get(newAlarms[i].getID());
			if (oldalarm == null) { // put into buffer if this id not exist (it
									// is a new alarm)
				_map.put(newAlarms[i].getID(), newAlarms[i]);
				newAlarms[i].setGISFlag();
			} else { // exist in buffer already
				long newClearTime = newAlarms[i].getClearTime();
				long newAckTime = newAlarms[i].getAckTime();

				long oldClearTime = oldalarm.getClearTime();
				long oldAckTime = oldalarm.getAckTime();

				if (newClearTime == 0 && newAckTime == 0) {
					if (oldClearTime == 0 && oldAckTime == 0) {
						; // ignore
					} else if (oldClearTime == 0 && oldAckTime != 0) {
						; // ignore
					} else if (oldClearTime != 0 && oldAckTime == 0) {
						oldalarm.setClearTime(0);
						oldalarm.updateClearToDB();
					} else if (oldClearTime != 0 && oldAckTime != 0) {
						// delete old alarm, save to history db
						oldalarm.deleteFromDB();
						oldalarm.saveToHisDB();
						// put the new one in buffer
						_map.put(newAlarms[i].getID(), newAlarms[i]);
					}
				} else if (newClearTime == 0 && newAckTime != 0) {
					if (oldClearTime == 0 && oldAckTime == 0) {
						oldalarm.setStatusToAcknowledged();
						oldalarm.setAckTime(newAckTime);
						oldalarm.saveToDB();
					} else if (oldClearTime == 0 && oldAckTime != 0) {
						; // ignored
					} else if (oldClearTime != 0 && oldAckTime == 0) {
						; // ignored, shouldn't happen
					} else if (oldClearTime != 0 && oldAckTime != 0) {
						; // ignored, shouldn't happen
					}
				} else if (newClearTime != 0 && newAckTime == 0) {
					if (oldClearTime == 0 && oldAckTime == 0) {
						oldalarm.setClearTime(newClearTime);
						oldalarm.updateClearToDB();
					} else if (oldClearTime == 0 && oldAckTime != 0) {
						oldalarm.setStatusToClose();
						oldalarm.setClearTime(newClearTime);
						oldalarm.saveToDB();
					} else if (oldClearTime != 0 && oldAckTime == 0) {
						; // ignored, shouldn't happen
					} else if (oldClearTime != 0 && oldAckTime != 0) {
						// delete old alarm, save to history db
						oldalarm.deleteFromDB();
						oldalarm.saveToHisDB();
						_map.put(newAlarms[i].getID(), newAlarms[i]);
					}
				} else if (newClearTime != 0 && newAckTime != 0) {
					// not likely happen
					oldalarm.setStatusToClose();
					oldalarm.setClearTime(newClearTime);
					oldalarm.setAckTime(newAckTime);
					oldalarm.deleteFromDB(); // .saveToDB();
					oldalarm.saveToHisDB();
				}
			}
		}
	}

	private void removeOutdated_ST(Map<String, Reading_Alarm_ST_Item> newAlarmsMap) {
		// if our current alarm cannot be found in st (means that emas has
		// cleared it. remove it from our current buffer if it is acked
		Iterator<String> it = _map.keySet().iterator();
		while (it.hasNext()) {
			try {
				String key = it.next();
				Reading_Alarm_Base oldAlarm = _map.get(key);
				if (oldAlarm instanceof Reading_Alarm_ST_Item) {
					// see if a new alarm with same id exists
					Reading_Alarm_ST_Item newAlarm = newAlarmsMap.get(key);

					if (newAlarm == null) {
						// old alarm not in current buffer, so this alarm is
						// already cleared in emas

						if (oldAlarm.isAcknowledged()) {
							// the old alarm has ack, and now is cleared in st,
							// so it is closed
							if (oldAlarm.isUMHFlag_Error() || oldAlarm.isUMHFlag_Wait()) {
								// if the alarm status is Acked|E or Acked|W,
								// set status=close and retain it in buffer
								oldAlarm.setStatusToClose();
							} else {
								log.info("Reading_Alarm_Buffer,removeOutdated_ST(), To Remove Alarm ID=" + key);
								oldAlarm.setStatusToClose();

								oldAlarm.deleteFromDB();
								oldAlarm.saveToHisDB();

								// remove old alarm from buffer
								it.remove();
							}
						} else { // the old alarm become cleared without ack
							log.info("Reading_Alarm_Buffer,removeOutdated_ST(), To Set Clear Time of Alarm ID=" + key);
							oldAlarm.setClearTime(System.currentTimeMillis());
						}
					}
				} // if instanceof
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
			}
		} // while
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			getInstance().checkToRemove();
		}
	}

}
