package itransport.oim.oie.alarm.tech;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;

import itransport.Tech_Alarm;
import itransport.Tech_Alarm_JEYE;
import itransport.oim.oie.db.gis.DB_GIS_Glide_Site;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The buffer to hold all current technical alarms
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

public class Tech_Alarm_Buffer {
	private static Logger log = Logger.getLogger(Tech_Alarm_Buffer.class);
	private final Map<String, Tech_Alarm_Base> _map = new HashMap<String, Tech_Alarm_Base>();

	public synchronized void delete(String techAlarmID) {
		_map.remove(techAlarmID);
	}

	public synchronized void add(Tech_Alarm_Base alarm) {
		_map.put(alarm.getID(), alarm);
	}

	public synchronized Tech_Alarm_Base get(String techAlarmID) {
		return _map.get(techAlarmID);
	}

	public synchronized itransport.Tech_Alarm[] getCurrentAlarms() {
		log.info("Tech_Alarm_Buffer.getCurrentAlarms() Start");
		List<Tech_Alarm> list = new LinkedList<Tech_Alarm>();
		Iterator<Tech_Alarm_Base> values = _map.values().iterator();
		while (values.hasNext()) {
			Tech_Alarm_Base alarm = values.next();
			itransport.Tech_Alarm corbaitem = new itransport.Tech_Alarm(alarm.getAlarmType(),
					GlobalVars.createCorbaAny());
			alarm.insertDataIntoAny(corbaitem.tech_alarm_value);
			list.add(corbaitem);
			log.debug("Traffic_Alert_Buffer.getCurrentAlarms [" + corbaitem + "]");
		}
		// get return array and clear the arraylist to free memory
		itransport.Tech_Alarm[] ret = list.toArray(new itransport.Tech_Alarm[0]);

		log.info("Tech_Alarm_Buffer.getCurrentAlarms() End. ret = " + ret.length);
		return ret;
	}

	private synchronized void checkToRemove() {
		// check Alarms, if the status is closed, remove it in one hour later
		final int length = Configs.getTech_Alarm_Buffer_ReservedTime(); // reserve
																		// closed
																		// alarm
																		// for
																		// one
																		// hour
		long curTime = System.currentTimeMillis();
		Iterator<Tech_Alarm_Base> it = _map.values().iterator();

		while (it.hasNext()) {
			Tech_Alarm_Base alarm = it.next();
			if (alarm.isClosed() && alarm.canBeRemoved()) {

				long term = curTime - alarm.getClearTime();
				if (term > length * 1000) {
					// ready to delete them ONE hour later after being closed
					log.info("Tech_Alarm_Buffer, To Removed Closed Alarm=" + alarm.getID());
					it.remove();
				}
			}
		} // while
	}

	// glide_alarms: the new alarm just got from glide
	private void removeOutdated_GLIDE(Map<String, Tech_Alarm_GLIDE_Item> newAlarmsMap) {
		// if our current alarm cannot be found in glide (means that glide has
		// cleared it. remove it from our current buffer if it is acked
		Iterator<String> it = _map.keySet().iterator();

		Set<Integer> newSiteIDs = new HashSet<Integer>(); // to keep the site ids which should
		// have alarm
		while (it.hasNext()) {
			try {
				String key = it.next();
				Tech_Alarm_Base oldAlarm = _map.get(key);

				if (oldAlarm instanceof Tech_Alarm_GLIDE_Item) {
					// see if a new alarm with same id exist
					Tech_Alarm_GLIDE_Item newAlarm = newAlarmsMap.get(key);

					if (newAlarm == null) { // this alarm is no longer in glide
						if (oldAlarm.isAcknowledged()) {
							if (oldAlarm.isUMHFlag_Error() || oldAlarm.isUMHFlag_Wait()) {
								log.info("Tech_Alarm_Buffer,removeOutdated_GLIDE(), Set Status Close, Alarm ID=" + key);
								// modified Mar. 17, 2005 CG, if the alarm
								// status is Acked|E or Acked|W, set
								// status=close and retain it in buffer
								oldAlarm.setStatusToClose();
							} else {
								log.info("Tech_Alarm_Buffer,removeOutdated_GLIDE(), To Remove, Alarm ID=" + key);
								oldAlarm.setStatusToClose();
								oldAlarm.deleteFromDB();
								oldAlarm.saveToHisDB();

								it.remove(); // remove it from current buffer
							}
						} else { // it is cleared in glide, so become cleared
									// without ack
							// ((Tech_Alarm_GLIDE_Item)oldalarm).resetGISFlag();
							log.info("Tech_Alarm_Buffer,removeOutdated_GLIDE(), Set Clear Time, Alarm ID=" + key);
							oldAlarm.setClearTime(System.currentTimeMillis());

							// if we clear gis glag only when closed
							int siteID = ((Tech_Alarm_GLIDE_Item) oldAlarm).getSourceID();
							newSiteIDs.add(new Integer(siteID));
						}
					} else { // this alarm still in glide, so the site id should
								// have a gis flag
						log.info("Tech_Alarm_Buffer,removeOutdated_GLIDE(), Add Site ID, Alarm ID=" + key);
						newSiteIDs.add(new Integer(newAlarm.getSourceID()));
					}
				} // if instance
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
			}
		} // while

		// now we get all site ids which should have a gis flsg, so if any site
		// id
		// not in this list, should to remove its gis flag
		List<Integer> oldSetIDs = DB_GIS_Glide_Site.getAlarmSiteIDs();
		Iterator<Integer> it2 = oldSetIDs.iterator();
		while (it2.hasNext()) {
			Integer oldSiteID = it2.next();
			if (!newSiteIDs.contains(oldSiteID)) {
				try {
					DB_GIS_Glide_Site.reset(oldSiteID.intValue());
				} catch (SQLException e) {
					ErrorHandling.DBError(e);
				}
			}
		} // while
	}

	private void removeOutdated_EMAS(Map<String, Tech_Alarm_EMAS_Item> newAlarmsMap) {
		// if our current alarm cannot be found in emas2 (means that emas has
		// cleared it. remove it from our current buffer if it is acked
		Iterator<String> it = _map.keySet().iterator();
		while (it.hasNext()) {
			try {
				String key = it.next();
				Tech_Alarm_Base oldAlarm = _map.get(key);
				if (oldAlarm instanceof Tech_Alarm_EMAS_Item) {
					// see if a new alarm with same id exists
					Tech_Alarm_EMAS_Item newAlarm = newAlarmsMap.get(key);

					if (newAlarm == null) {
						// old alarm not in current buffer, so this alarm is
						// already cleared in emas

						if (oldAlarm.isAcknowledged()) {
							// the old alarm has ack, and now is cleared in
							// emas, so it is closed
							if (oldAlarm.isUMHFlag_Error() || oldAlarm.isUMHFlag_Wait()) {
								// modified Mar. 17, 2005 CG, if the alarm
								// status is Acked|E or Acked|W, set
								// status=close and retain it in buffer
								oldAlarm.setStatusToClose();
							} else {
								log.info("Tech_Alarm_Buffer,removeOutdated_EMAS(), To Remove Alarm ID=" + key);
								oldAlarm.setStatusToClose();

								oldAlarm.deleteFromDB();
								oldAlarm.saveToHisDB();

								((Tech_Alarm_EMAS_Item) oldAlarm).clearRTAttributeTable();
								((Tech_Alarm_EMAS_Item) oldAlarm).updateGISDB();

								// remove old alarm from buffer
								it.remove();
							}
						} else { // the old alarm become cleared without ack
							log.info("Tech_Alarm_Buffer,removeOutdated_EMAS(), To Set Clear Time of Alarm ID=" + key);
							oldAlarm.setClearTime(System.currentTimeMillis());
						}
					}
				} // if instanceof
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
			}
		} // while
	}

//	private void removeOutdated_Itpt(Map newAlarmsMap) {
//		// if our current alarm cannot be found in ea (means that emas has
//		// cleared it. remove it from our current buffer if it is acked
//		Iterator<String> it = _map.keySet().iterator();
//		while (it.hasNext()) {
//			try {
//				String key = it.next();
//				Tech_Alarm_Base oldAlarm = _map.get(key);
//				if (oldAlarm instanceof Tech_Alarm_ItptCallin_Item) {
//					// see if a new alarm with same id exists
//					Tech_Alarm_ItptCallin_Item newAlarm = (Tech_Alarm_ItptCallin_Item) newAlarmsMap.get(key);
//
//					if (newAlarm == null) {
//						// old alarm not in current buffer, so this alarm is
//						// already cleared in ea
//
//						if (oldAlarm.isAcknowledged()) {
//							// the old alarm has ack, and now is cleared in ea,
//							// so it is closed
//							if (oldAlarm.isUMHFlag_Error() || oldAlarm.isUMHFlag_Wait()) {
//								// if the alarm status is Acked|E or Acked|W,
//								// set status=close and retain it in buffer
//								oldAlarm.setStatusToClose();
//							} else {
//								log.debug("Tech_Alarm_Buffer,removeOutdated_Itpt(), To Remove Alarm ID=" + key);
//								oldAlarm.setStatusToClose();
//
//								oldAlarm.deleteFromDB();
//								oldAlarm.saveToHisDB();
//								// remove old alarm from buffer
//								it.remove();
//							}
//						} else { // the old alarm become cleared without ack,
//							log.debug("Tech_Alarm_Buffer,removeOutdated_Itpt(), To Set Clear Time of Alarm ID=" + key);
//							oldAlarm.setClearTime(System.currentTimeMillis());
//						}
//					}
//				} // if instanceof
//			} catch (Exception e) {
//				ErrorHandling.MiscError(e);
//			}
//		} // while
//	}

	private void removeOutdated_EA(Map<String, Tech_Alarm_EA_Item> newAlarmsMap) {
		// if our current alarm cannot be found in ea (means that emas has
		// cleared it. remove it from our current buffer if it is acked
		Iterator<String> it = _map.keySet().iterator();
		while (it.hasNext()) {
			try {
				String key = it.next();
				Tech_Alarm_Base oldAlarm = _map.get(key);
				if (oldAlarm instanceof Tech_Alarm_EA_Item) {
					// see if a new alarm with same id exists
					Tech_Alarm_EA_Item newAlarm = newAlarmsMap.get(key);

					if (newAlarm == null) {
						// old alarm not in current buffer, so this alarm is
						// already cleared in ea

						if (oldAlarm.isAcknowledged()) {
							// the old alarm has ack, and now is cleared in ea,
							// so it is closed
							if (oldAlarm.isUMHFlag_Error() || oldAlarm.isUMHFlag_Wait()) {
								// if the alarm status is Acked|E or Acked|W,
								// set status=close and retain it in buffer
								oldAlarm.setStatusToClose();
							} else {
								log.info("Tech_Alarm_Buffer,removeOutdated_EA(), To Remove Alarm ID=" + key);
								oldAlarm.setStatusToClose();

								oldAlarm.deleteFromDB();
								oldAlarm.saveToHisDB();

								((Tech_Alarm_EA_Item) oldAlarm).resetGISFlag();

								// remove old alarm from buffer
								it.remove();
							}
						} else { // the old alarm become cleared without ack,
							log.info("Tech_Alarm_Buffer,removeOutdated_EA(), To Set Clear Time of Alarm ID=" + key);
							oldAlarm.setClearTime(System.currentTimeMillis());
						}
					}
				} // if instanceof
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
			}
		} // while
	}

	private void removeOutdated_ST(Map<String, Tech_Alarm_ST_Item> newAlarmsMap) {
		// if our current alarm cannot be found in st (means that emas has
		// cleared it. remove it from our current buffer if it is acked
		Iterator<String> it = _map.keySet().iterator();
		while (it.hasNext()) {
			try {
				String key = it.next();
				Tech_Alarm_Base oldAlarm = _map.get(key);
				if (oldAlarm instanceof Tech_Alarm_ST_Item) {
					// see if a new alarm with same id exists
					Tech_Alarm_ST_Item newAlarm = newAlarmsMap.get(key);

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
								log.info("Tech_Alarm_Buffer,removeOutdated_ST(), To Remove Alarm ID=" + key);
								oldAlarm.setStatusToClose();

								oldAlarm.deleteFromDB();
								oldAlarm.saveToHisDB();

								// remove old alarm from buffer
								it.remove();
							}
						} else { // the old alarm become cleared without ack
							log.info("Tech_Alarm_Buffer,removeOutdated_ST(), To Set Clear Time of Alarm ID=" + key);
							oldAlarm.setClearTime(System.currentTimeMillis());
						}
					}
				} // if instanceof
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
			}
		} // while
	}

	public synchronized void add(Tech_Alarm_EMAS_Item[] newAlarms) {
		// put every id form emas2 into a set
		Map<String, Tech_Alarm_EMAS_Item> newAlarmsMap = new HashMap<String, Tech_Alarm_EMAS_Item>();
		for (int i = 0; i < newAlarms.length; i++) {
			newAlarmsMap.put(newAlarms[i].getID(), newAlarms[i]);
		}
		removeOutdated_EMAS(newAlarmsMap);

		for (int i = 0; i < newAlarms.length; i++) {
			Tech_Alarm_Base oldalarm = _map.get(newAlarms[i].getID());
			if (oldalarm == null) { // put into buffer if this id not exist (it
									// is a new alarm)
				_map.put(newAlarms[i].getID(), newAlarms[i]);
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
					oldalarm.deleteFromDB(); //
					oldalarm.saveToHisDB(); // .saveToDB();
				}
			}
		}
	}

	public synchronized void add(Tech_Alarm_GLIDE_Item[] newAlarms) {
		// put every id form glide into a set
		Map<String, Tech_Alarm_GLIDE_Item> newAlarmsMap = new HashMap<String, Tech_Alarm_GLIDE_Item>();

		for (int i = 0; i < newAlarms.length; i++) {
			newAlarmsMap.put(newAlarms[i].getID(), newAlarms[i]);
		}
		removeOutdated_GLIDE(newAlarmsMap);

		for (int i = 0; i < newAlarms.length; i++) {
			Tech_Alarm_Base oldalarm = _map.get(newAlarms[i].getID());
			if (oldalarm == null) { // put into buffer if this id not exist (it
									// is a new alarm)
				_map.put(newAlarms[i].getID(), newAlarms[i]);
				newAlarms[i].setGISFlag(); // Special for GLIDE, set some bit of
											// status field in table
											// GIS_Glide_Site to 1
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

	public synchronized void add(Tech_Alarm_EA_Item[] newAlarms) {
		// put every id form EA into a set
		Map<String, Tech_Alarm_EA_Item> newAlarmsMap = new HashMap<String, Tech_Alarm_EA_Item>();

		for (int i = 0; i < newAlarms.length; i++) {
			newAlarmsMap.put(newAlarms[i].getID(), newAlarms[i]);
		}
		removeOutdated_EA(newAlarmsMap);

		for (int i = 0; i < newAlarms.length; i++) {

			Tech_Alarm_Base oldalarm = _map.get(newAlarms[i].getID());

			if (oldalarm == null) { // put into buffer if this id not exist (it
									// is a new alarm)

				if (newAlarms[i].isClosed()) {
					log.debug("Tech_Alarm_Buffer.1");
					// Just write to Historical Database
					newAlarms[i].setClearTime(newAlarms[i].getDetectionTime());
					newAlarms[i].saveToHisDB();
				} else {
					log.debug("Tech_Alarm_Buffer.2");

					log.debug("Tech_Alarm_Buffer.add put in map = " + newAlarms[i]);
					if (newAlarms[i].isAcknowledged()) {
						newAlarms[i].setAckTime(newAlarms[i].getDetectionTime());
					}
					newAlarms[i].setGISFlag();
					newAlarms[i].saveToDB();
					newAlarms[i].sendToAllCCMs();
					_map.put(newAlarms[i].getID(), newAlarms[i]);
				}
			} else { // exist in buffer already

				long oldClearTime = oldalarm.getClearTime();
				long oldAckTime = oldalarm.getAckTime();

				log.info("Tech_Alarm_Buffer. OLDTechAlarmID=" + oldalarm.getID() + "New AlarmID=" + newAlarms[i].getID()
						+ ", oldClearTime = " + oldClearTime + ",oldAckTime = " + oldAckTime);

				// If Alarm is raised
				if (!newAlarms[i].isAcknowledged() && !newAlarms[i].isClosed()) {

					if (oldClearTime != 0 && oldAckTime == 0) {
						log.error("Tech_alarm_pending,close , update close time to IW =" + oldalarm.getID());
						oldalarm.setStatusToOpen();
						oldalarm.setClearTime(0);
						oldalarm.updateClearToDB();
					} else if (oldClearTime != 0 && oldAckTime != 0) {
						log.error(
								"Tech_alarm_pending, Alarm state incompatible. set old alarm as closed, raised new alarm="
										+ oldalarm.getID());
						// delete old alarm, save to history db
						oldalarm.deleteFromDB();
						oldalarm.saveToHisDB();
						// put the new one in buffer
						_map.put(newAlarms[i].getID(), newAlarms[i]);
						oldalarm.sendToAllCCMsClose();
						newAlarms[i].sendToAllCCMs();
					}
				}

				// If Alarm is closed but not acknowledged
				else if (newAlarms[i].isClosed()) {
					if (oldClearTime == 0 && oldAckTime == 0) {
						log.debug("Tech_Alarm_Buffer.3");
						// Not ACK, Clear time and status are updated and IW
						// list remains, wait for IW to ACK this alarm
						oldalarm.setClearTime(newAlarms[i].getDetectionTime());
						oldalarm.updateClearToDB();
						oldalarm.sendToAllCCMsCloseWithoutAck();
					} else if (oldClearTime == 0 && oldAckTime != 0) {
						log.debug("Tech_Alarm_Buffer.4");
						// Already ACK, Alarm is removed from IW list and save
						// to historical db
						oldalarm.setClearTime(newAlarms[i].getDetectionTime());
						oldalarm.setStatusToClose();
						oldalarm.deleteFromDB();
						oldalarm.saveToHisDB();
						oldalarm.sendToAllCCMsClose();
					} else if (oldClearTime != 0 && oldAckTime != 0) {
						log.debug("Tech_Alarm_Buffer.5");
						// Already ACK, delete old alarm, save to history db
						oldalarm.deleteFromDB();
						oldalarm.saveToHisDB();
						oldalarm.sendToAllCCMsClose();
					}
				}
				// Alarm is acknowledge
				else if (newAlarms[i].isAcknowledged()) {
					if (oldAckTime == 0) {
						log.debug("Tech_Alarm_Buffer.6");
						oldalarm.setAckTime(newAlarms[i].getDetectionTime());
					}

					// Alarm is cleared, save to histotical DB
					if (oldalarm.getClearTime() != 0) {
						log.debug("Tech_Alarm_Buffer.7");
						oldalarm.deleteFromDB();
						oldalarm.saveToHisDB();
						oldalarm.sendToAllCCMsClose();
					} else {
						log.debug("Tech_Alarm_Buffer.8");
						if (oldalarm.getAckTime() == 0)
							oldalarm.setAckTime(newAlarms[i].getDetectionTime());
						oldalarm.setStatusToAcknowledged();
						oldalarm._saved = true;
						oldalarm.saveToDB();
						oldalarm.sendToAllCCMsAck();
					}

				}
			}
		}
	}

	public synchronized void add(Tech_Alarm_ST_Item[] newAlarms) {
		// put every id form ST into a set
		Map<String, Tech_Alarm_ST_Item> newAlarmsMap = new HashMap<String, Tech_Alarm_ST_Item>();

		for (int i = 0; i < newAlarms.length; i++) {
			newAlarmsMap.put(newAlarms[i].getID(), newAlarms[i]);
		}
		removeOutdated_ST(newAlarmsMap);

		for (int i = 0; i < newAlarms.length; i++) {
			Tech_Alarm_Base oldalarm = _map.get(newAlarms[i].getID());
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

	// return true if there is an alarm exists on this equipment
	public synchronized boolean hasEMASAlarm(String eqt_id) {
		Iterator<Tech_Alarm_Base> it = _map.values().iterator();
		while (it.hasNext()) {
			Tech_Alarm_Base alarm = it.next();
			if (alarm instanceof Tech_Alarm_EMAS_Item) {
				String equip_id = ((Tech_Alarm_EMAS_Item) alarm).equipmentID();
				if (equip_id.equals(eqt_id)) {
					return true;
				}
			}
		} // while
		return false;
	}

	public synchronized boolean hasEAAlarm(String eqt_id) {
		Iterator<Tech_Alarm_Base> it = _map.values().iterator();
		while (it.hasNext()) {
			Tech_Alarm_Base alarm = it.next();
			if (alarm instanceof Tech_Alarm_EMAS_Item) {
				String equip_id = ((Tech_Alarm_EMAS_Item) alarm).equipmentID();
				if (equip_id.equals(eqt_id)) {
					return true;
				}
			}
		} // while
		return false;
	}

	// return true if there is an alarm exists on this equipment
	public synchronized boolean hasSTAlarm(String eqt_id) {
		Iterator<Tech_Alarm_Base> it = _map.values().iterator();
		while (it.hasNext()) {
			Tech_Alarm_Base alarm = it.next();
			if (alarm instanceof Tech_Alarm_ST_Item) {
				String equip_id = ((Tech_Alarm_ST_Item) alarm).equipmentID();
				if (equip_id.equals(eqt_id)) {
					return true;
				}
			}
		} // while
		return false;
	}

	// return true if there is an alarm exists on this equipment
	public synchronized boolean hasSTAlarm(String eqt_id, String alarmcode) {
		Iterator<Tech_Alarm_Base> it = _map.values().iterator();
		while (it.hasNext()) {
			Tech_Alarm_Base alarm = it.next();
			if (alarm instanceof Tech_Alarm_ST_Item) {

				String equip_id = ((Tech_Alarm_ST_Item) alarm).equipmentID();
				String alarm_code = ((Tech_Alarm_ST_Item) alarm).getAlarmCode();
				if (equip_id.equals(eqt_id) && alarm_code.equalsIgnoreCase(alarmcode)) {
					return true;
				}
			}
		} // while
		return false;
	}

	// return true if there is an equip failure exists on this site id
	public synchronized boolean hasGlideEquipFailure(int site_id) {
		Iterator<Tech_Alarm_Base> it = _map.values().iterator();
		while (it.hasNext()) {
			Tech_Alarm_Base alarm = it.next();
			if (alarm instanceof Tech_Alarm_GLIDE_Item) {
				Tech_Alarm_GLIDE_Item glide_alarm = (Tech_Alarm_GLIDE_Item) alarm;
				if (glide_alarm.source_id() == site_id && glide_alarm.equipFailure()) {
					return true;
				}
			}
		} // while
		return false;
	}

	public synchronized void setAllFlagsToWait() {
		Iterator<Tech_Alarm_Base> it = _map.values().iterator();
		while (it.hasNext()) {
			try {
				Tech_Alarm_Base alarm = it.next();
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
		Iterator<Tech_Alarm_Base> it = _map.values().iterator();
		while (it.hasNext()) {
			try {
				Tech_Alarm_Base alarm = it.next();
				if (alarm.isUMHFlag_Wait()) { // wait becomes error when UMH
												// down
					alarm.setUMHFlag_Error();
				}
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
			}
		} // while
	}

	private static Tech_Alarm_Buffer instance = null;

	private Tech_Alarm_Buffer() {
	}

	public synchronized static Tech_Alarm_Buffer getInstance() {
		if (instance == null) {
			instance = new Tech_Alarm_Buffer();
		}
		return instance;
	}

	/**
	 * getAllJEysAlarms to read all JEye alarms
	 * 
	 * @return Tech_Alarm_JEYE[]
	 */
	public synchronized Tech_Alarm_JEYE[] getAllJEysAlarms() {
		List<Tech_Alarm_JEYE> list = new LinkedList<Tech_Alarm_JEYE>();
		Iterator<Tech_Alarm_Base> it = _map.values().iterator();
		while (it.hasNext()) {
			Tech_Alarm_Base alarm = it.next();
			if (Tech_Alarm_Base.TECH_ALARM_JEye == alarm.getAlarmType()) {
				Tech_Alarm_JEYE data = ((Tech_Alarm_JEye_Item) alarm).getJEyeData();
				list.add(data);
			}
		} // while
		return list.toArray(new Tech_Alarm_JEYE[0]);
	}

	public synchronized Tech_Alarm_EA_Item[] getAllEAAlarms() {
		List<Tech_Alarm_Base> list = new LinkedList<Tech_Alarm_Base>();
		Iterator<Tech_Alarm_Base> it = _map.values().iterator();
		while (it.hasNext()) {
			Tech_Alarm_Base alarm = it.next();
			if (alarm instanceof Tech_Alarm_EA_Item) {
				list.add(alarm);
			}
		} // while
		return list.toArray(new Tech_Alarm_EA_Item[0]);
	}

	/**
	 * removeByPartialAlarmID Only for OPE Alarm
	 * 
	 * @param alarm_id_partial String Yang xiaobo April 20066
	 */
	public synchronized void removeByPartialAlarmID(String alarm_id_partial) {
		Iterator<Tech_Alarm_Base> it = _map.values().iterator();
		while (it.hasNext()) {
			Tech_Alarm_Base item = it.next();
			if (item.getID().startsWith(alarm_id_partial)) {
				it.remove();
				// item.deleteFromDB(); OPE alarm do not save to DB
			}
		}
	}

	// /////////////////////////////ver ERS/////////////////////////////
	public synchronized void add(Tech_Alarm_ERS_Item[] newAlarms) {
		// put every id form ERS into a set
		Map<String, Tech_Alarm_ERS_Item> newAlarmsMap = new HashMap<String, Tech_Alarm_ERS_Item>();

		for (int i = 0; i < newAlarms.length; i++) {
			newAlarmsMap.put(newAlarms[i].getID(), newAlarms[i]);
		}
		removeOutdated_ERS(newAlarmsMap);

		for (int i = 0; i < newAlarms.length; i++) {
			Tech_Alarm_Base oldalarm = _map.get(newAlarms[i].getID());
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

	private void removeOutdated_ERS(Map<String, Tech_Alarm_ERS_Item> newAlarmsMap) {
		// if our current alarm cannot be found in st (means that emas has
		// cleared it. remove it from our current buffer if it is acked
		Iterator<String> it = _map.keySet().iterator();
		while (it.hasNext()) {
			try {
				String key = it.next();
				Tech_Alarm_Base oldAlarm = _map.get(key);
				if (oldAlarm instanceof Tech_Alarm_ERS_Item) {
					// see if a new alarm with same id exists
					Tech_Alarm_ERS_Item newAlarm = newAlarmsMap.get(key);

					if (newAlarm == null) {
						// old alarm not in current buffer, so this alarm is
						// already cleared in emas

						if (oldAlarm.isAcknowledged()) {
							// the old alarm has ack, and now is cleared in st,
							// so it is closed
							log.info("Tech_Alarm_Buffer,removeOutdated_ERS(), To Remove Alarm ID=" + key);
							oldAlarm.setStatusToClose();

							oldAlarm.deleteFromDB();
							oldAlarm.saveToHisDB();

							((Tech_Alarm_ERS_Item) oldAlarm).resetGISFlag();

							// remove old alarm from buffer
							it.remove();

						} else { // the old alarm become cleared without ack
							log.info("Tech_Alarm_Buffer,removeOutdated_ERS(), To Set Clear Time of Alarm ID=" + key);
							oldAlarm.setClearTime(System.currentTimeMillis());
						}
					}
				} // if instanceof
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
			}
		} // while
	}

	public synchronized boolean hasERSAlarm() {
		Iterator<Tech_Alarm_Base> it = _map.values().iterator();
		while (it.hasNext()) {
			Tech_Alarm_Base alarm = it.next();
			if (alarm instanceof Tech_Alarm_ERS_Item) {

				return true;
			}
		} // while
		return false;
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			getInstance().checkToRemove();
		}
	}

}
