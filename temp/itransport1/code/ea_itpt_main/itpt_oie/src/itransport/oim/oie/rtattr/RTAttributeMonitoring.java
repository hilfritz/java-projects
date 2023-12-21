package itransport.oim.oie.rtattr;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.db.ope.DB_Ctrl_RT_Mapping;
import itransport.oim.oie.db.ope.DB_Ctrl_RT_Pending;
import itransport.oim.oie.ip.IP_VMSMsg_Buffer;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: STEE-InfoComm
 * </p>
 * 
 * @author H.B.
 * @version 6.30 - RT monitoring
 */

public class RTAttributeMonitoring {
	private static Logger log = Logger.getLogger(RTAttributeMonitoring.class);
	private final Map<String, RTAttributeMonitoringData> _map = new HashMap<String, RTAttributeMonitoringData>(); // RT
																													// pending
																													// buffer

	private void check() {

		log.debug("RTAttributeMonitoring.check() start buffer size: " + _map.size());
		try {

			LinkedList<RTAttributeMonitoringData> list = new LinkedList<RTAttributeMonitoringData>();

			synchronized (_map) {
				// check RT which one is expired

				Iterator<RTAttributeMonitoringData> it = _map.values().iterator();

				while (it.hasNext()) {
					RTAttributeMonitoringData _item = it.next();
					long _ackTime = _item.acktime;
					long _curTime = System.currentTimeMillis();
					String _class_id = GlobalVars.getClassID(_item.eqt_id);

					int _threshold = DB_Ctrl_RT_Mapping.getThreshold(_class_id, _item.ctrl_code);

					if ((_curTime - _ackTime) > _threshold) {

						// check ctrl value wether is same with site message
						String site_msg = ",,";
						try {
							site_msg = changeToEMASFormat(IP_VMSMsg_Buffer.getMsg(_item.eqt_id));
						} catch (Exception e) {
							ErrorHandling.MiscError(e);
						}

						if (!site_msg.equalsIgnoreCase(_item.ctrl_value)) {
							// remove from buffer
							log.debug("RTAttributeMonitoring.check() add to list " + "eqt_id: " + _item.eqt_id
									+ "site_msg:" + site_msg + " , ctrl_msg: " + _item.ctrl_value);
							list.add(_item);
						}
						it.remove();
						// delete(_item.eqt_id, _item.ctrl_code);
						// version 6.32
					}
				} // end while
			} // end syn

			for (int i = 0; i < list.size(); i++) {
				RTAttributeMonitoringData _data = list.get(i);
				// 1. save ctrl to database
				try {
					// find data from current DB, Save to hist db, delete old
					// data
					RTAttributeMonitoringData[] _oldData = DB_Ctrl_RT_Pending.get(_data.eqt_id, _data.ctrl_code);

					if (_oldData.length > 0) {
						// log.debug("RTAttributeMonitoring.check() old data number: "
						// + _oldData.length);
						DB_Ctrl_RT_Pending.saveHIST(_oldData[0]);
						DB_Ctrl_RT_Pending.deleteByCtrlCode(_oldData[0].eqt_id, _oldData[0].ctrl_code);
					}

				} catch (SQLException e) {
					ErrorHandling.DBError(e);
				}

				try {
					DB_Ctrl_RT_Pending.saveOPE(_data);
				} catch (SQLException e) {
					ErrorHandling.DBError(e);
				}
				// 2. remove from buffer
				delete(_data.eqt_id, _data.ctrl_code);
			} // end for

			// 3. inform all IWs to reload pending no RT attr
			if (list.size() > 0) {
				CorbaEventChannel.sendNoRTAttrToAllCCM();
				log.debug("RTAttributeMonitoring.check() - RT timeout inform IWs, number of items= " + list.size());
			} // end if

			log.debug("RTAttributeMonitoring.check() end buffer size: " + _map.size());

		} catch (Exception e) {
			ErrorHandling.MiscError(e);

		}

	}

	private static RTAttributeMonitoring instance = null;

	private RTAttributeMonitoring() {

	}

	public synchronized static RTAttributeMonitoring getInstance() {
		if (instance == null) {
			instance = new RTAttributeMonitoring();
		}
		return instance;
	}

	public void add(String eqt_id, String iw_id, String ctrl_type, String ctrl_value, byte zone_id, long ack_time) {
		// String key = makeKey(eqt_id, attr_code);
		// ////////////////////////////////
		// do not monitoring the duplicate ctrl, ctrl value is same with site
		// message
		String site_msg = ",,";
		try {
			site_msg = changeToEMASFormat(IP_VMSMsg_Buffer.getMsg(eqt_id));
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
		}

		if (site_msg.equalsIgnoreCase(ctrl_value)) {
			log.debug("RTAttributeMonitoring duplicate ctrl equipment:" + eqt_id + " site msg: " + site_msg
					+ " ctrl value: " + ctrl_value);
			return;
		}

		// //////////////////////////////////////////////////////////////////////////////////////////
		synchronized (_map) {
			String key = makeKey(eqt_id, ctrl_type);
			if (_map.containsKey(key)) {
				delete(key);
			}
			RTAttributeMonitoringData value = makeValue(eqt_id, iw_id, ctrl_type, ctrl_value, zone_id, ack_time);
			_map.put(key, value);
		}
		// /////////////////////////////////////////////////////////

		try {
			// 1. find data from current DB
			RTAttributeMonitoringData[] _struct = DB_Ctrl_RT_Pending.get(eqt_id, ctrl_type);

			if (_struct.length > 0) {
				// 2. delete from current DB
				DB_Ctrl_RT_Pending.deleteByCtrlCode(eqt_id, ctrl_type);
				// 3. inform IWs to refresh
				CorbaEventChannel.sendNoRTAttrToAllCCM();
				// 4. save it to historical DB
				DB_Ctrl_RT_Pending.saveHIST(_struct[0]);
			}
		} catch (SQLException e) {
			log.debug(e.toString());
		}

		log.debug("RTAttributeMonitoring.add(), eqt_id=" + eqt_id + ", ctrl_type=" + ctrl_type + ", ctrl_value"
				+ ctrl_value + ", iw_id=" + iw_id + ", zone_id=" + zone_id);
	}

	public synchronized RTAttributeMonitoringData get(String eqt_id, String attr_code) {
		String key = makeKey(eqt_id, attr_code);
		// String key = makeKey(eqt_id);
		return _map.get(key);
	}

	public synchronized RTAttributeMonitoringData get(String key) {
		return _map.get(key);
	}

	/*
	 * public synchronized void delete(String eqt_id, String attr_code) { String key
	 * = makeKey(eqt_id, attr_code); // String key = makeKey(eqt_id);
	 * if(_map.containsKey(key)){ _map.remove(key); }
	 * 
	 * }
	 */

	public synchronized void delete(String eqt_id, String ctrl_code) {
		String key = makeKey(eqt_id, ctrl_code);
		if (_map.containsKey(key)) {
			_map.remove(key);
		}

	}

	public synchronized void delete(String key) {
		_map.remove(key);
	}

	/**
	 * to empty the pending buffer
	 */
	public synchronized void clear() {
		_map.clear();
		// _map = null;
	}

	private String makeKey(String eqt_id, String ctrl_type) {
		return eqt_id + "," + ctrl_type;
	}

	private RTAttributeMonitoringData makeValue(String eqt_id, String iw_id, String ctrl_type, String ctrl_value,
			byte zone_id, long ack_time) {
		RTAttributeMonitoringData value = new RTAttributeMonitoringData();
		value.eqt_id = eqt_id;
		value.iw_id = iw_id;
		value.ctrl_code = ctrl_type;
		value.ctrl_value = ctrl_value;
		value.zone_id = zone_id;
		value.acktime = ack_time;
		return value;
	}

	public static String changeToEMASFormat(String ctrlParam) {
		return ctrlParam.replace('|', ',');
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			if (CorbaClientEMAS.isReady()) {
				// check thread buffer
				getInstance().check();

			} else {
				log.debug("RTAttributeMonitoring thread is runing, EMAS link is not ready!");
				getInstance().clear();

			}
		}
	}

}