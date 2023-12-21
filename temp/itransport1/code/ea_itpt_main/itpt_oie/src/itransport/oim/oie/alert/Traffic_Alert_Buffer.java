package itransport.oim.oie.alert;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.Traffic_Alert;
import itransport.Traffic_Alert_EMAS;
import itransport.Traffic_Alert_GLIDE;
import itransport.Traffic_Alert_Inference;
import itransport.Traffic_Alert_ST;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.run.Sched.SchedJob;
import itransportEA.Traffic_Alert_EA;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The buffer to hold all current traffic alerts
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

public class Traffic_Alert_Buffer {
	private static Logger log = Logger.getLogger(Traffic_Alert_Buffer.class);
	private final Map<String, Traffic_Alert_Base> _map = new HashMap<String, Traffic_Alert_Base>();

	public synchronized void add(Traffic_Alert_EMAS[] alerts) {
		log.debug("Traffic_Alert_Buffer.add(), Init Buffer from EMAS2");
		for (int i = 0; i < alerts.length; i++) {
			Traffic_Alert_EMAS_Item newItem = new Traffic_Alert_EMAS_Item(alerts[i]);
			Traffic_Alert_EMAS_Item oldItem = (Traffic_Alert_EMAS_Item) _map
					.get(newItem.getID().substring(0, newItem.getID().lastIndexOf("_")));
			if (oldItem == null) { // a new alert comes
				_map.put(newItem.getID().substring(0, newItem.getID().lastIndexOf("_")), newItem);
				newItem.saveToDB();
			} else if (oldItem.getDetectTime() < newItem.getDetectTime()) {
				// a dup alert with latest detect time, update buffer and db
				_map.put(newItem.getID().substring(0, newItem.getID().lastIndexOf("_")), newItem);
				oldItem.deleteFromDB();
				newItem.saveToDB();
				// the old one need send back ack to emas
				oldItem.sendAckToOrg();
			} else {
				// a dup alert with older detect time, ignore it but send ack
				// back to emas
				newItem.sendAckToOrg();
			}
		} // for
	}

	public synchronized void add(Traffic_Alert_EA[] alerts) {
		log.debug("Traffic_Alert_Buffer.add(), Init Buffer from EA");
		for (int i = 0; i < alerts.length; i++) {
			Traffic_Alert_EA_Item newItem = new Traffic_Alert_EA_Item(alerts[i]);
			Traffic_Alert_EA_Item oldItem = (Traffic_Alert_EA_Item) _map.get(newItem.getAlertOrigin());
			if (oldItem == null || oldItem.isAcknowledged()) { // a new alert comes
				_map.put(newItem.getAlertOrigin(), newItem);
				log.debug("Traffic_Alert_Buffer.add(), put in map =" + _map.get(newItem.getAlertOrigin()));
				if (newItem.saveToDB()) {
					log.debug("Traffic_Alert_Buffer.add(), save to DB successfully");
				} else {
					log.debug("Traffic_Alert_Buffer.add(), fails to save to DB successfully");
				}

			} else {
				newItem.setQualif(Traffic_Alert_Base.QALIF_UNVERIFIED);
				newItem.setAcknowledged();
				newItem.sendAckToOrg();
				newItem.saveToHisDB();
			}
		} // for

	}

	public synchronized void add(Traffic_Alert_ST[] alerts) {
		log.debug("Traffic_Alert_Buffer.add(), Init Buffer from ST");
		for (int i = 0; i < alerts.length; i++) {
			Traffic_Alert_ST_Item newItem = new Traffic_Alert_ST_Item(alerts[i]);
			Traffic_Alert_ST_Item oldItem = (Traffic_Alert_ST_Item) _map.get(newItem.getID());
			if (oldItem == null) { // a new alert comes
				_map.put(newItem.getID(), newItem);
				newItem.saveToDB();
			}
		} // for

	}

	public synchronized void add(Traffic_Alert_GLIDE[] alerts) {
		log.debug("Traffic_Alert_Buffer.add(), Init Buffer from GLIDE");
		for (int i = 0; i < alerts.length; i++) {
			Traffic_Alert_GLIDE_Item item = new Traffic_Alert_GLIDE_Item(alerts[i]);
			if (_map.containsKey(item.getID())) {
				item.deleteFromDB();
			}
			_map.put(item.getID(), item);
			item.saveToDB();
		}
	}

	/**
	 * when OIE starts, all AID alerts also need to be read from current DB and put
	 * into buffer
	 * 
	 * @param alerts Traffic_Alert_Inference[]
	 */
	public synchronized void add(Traffic_Alert_Inference[] alerts) {
		log.debug("Traffic_Alert_Buffer.add(), AID alerts");
		for (int i = 0; i < alerts.length; i++) {
			Traffic_Alert_DEM_Item item = new Traffic_Alert_DEM_Item(alerts[i]);
			_map.put(item.getID(), item);
		}
	}

	public synchronized boolean isNew(String techAlertID) {
		if (_map.get(techAlertID) == null) {
			return true;
		} else {
			return false;
		}
	}

	public synchronized Traffic_Alert_Base get(String id) {
		return _map.get(id);
	}

	public synchronized void add(String trafficAlertID, Traffic_Alert_Base alert) {
		_map.put(trafficAlertID, alert);
	}

	public synchronized itransport.Traffic_Alert[] getCurrentAlerts() {
		List<Traffic_Alert> list = new LinkedList<Traffic_Alert>();
		Iterator<String> keys = _map.keySet().iterator();
		while (keys.hasNext()) {
			String key = keys.next();
			Traffic_Alert_Base item = get(key);

			itransport.Traffic_Alert corbaitem = new itransport.Traffic_Alert(item.getAlertType(),
					GlobalVars.createCorbaAny());

			item.insertDataIntoAny(corbaitem.traffic_alert_value);
			list.add(corbaitem);

			log.debug("Traffic_Alert_Buffer.getCurrentAlerts [" + corbaitem + "]");

		}
		log.debug("Traffic_Alert_Buffer.getCurrentAlerts list size " + list.size());
		return list.toArray(new itransport.Traffic_Alert[0]);
	}

	private synchronized void removeOverTimedAlerts() {
		int reservedTime = Configs.getTraffic_Alert_Buffer_ReservedTime();
		long curTime = System.currentTimeMillis();

		Iterator<Traffic_Alert_Base> it = _map.values().iterator();
		while (it.hasNext()) {
			Traffic_Alert_Base alert = it.next();
			if (alert.isAcknowledged()) {
				long term = curTime - alert.getAckTime();
				if (term / 1000 > reservedTime) {
					// Oct. 2, 2003. No need to notify IW when overtime alerts
					// being deleted
					// then notify all iws through event channel
					log.info("Traffic_Alert_Buffer, To Remove Timeout Alert=" + alert.getID());
					it.remove(); // this alert should be removed
				}
			}
		} // while
	}

	private static Traffic_Alert_Buffer instance = null;

	private Traffic_Alert_Buffer() {
	}

	public synchronized static Traffic_Alert_Buffer getInstance() {
		if (instance == null) {
			instance = new Traffic_Alert_Buffer();
			// if a alert is acknowledged, it will be deleted in 10 min
		}
		return instance;
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			getInstance().removeOverTimedAlerts();
		}
	}

}
