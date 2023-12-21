package itransport.oim.oie.intf.umh;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

import itransport.ITPT_UMH_ITSAlarmOpen;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class to hold all send items, waiting for UMH interface to
 * fetch from
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class UMHSend_Buffer {
	private Map<Integer, UMHSend_Base> _map = new TreeMap<Integer, UMHSend_Base>(); // use to hold all send items,
																					// unique ID
	// the key

	/**
	 * put send items into buffer
	 * 
	 * @param alarm ITPT_UMH_ITSAlarmOpen
	 */
	public synchronized void save(UMHSend_Base item) {
		_map.put(new Integer(item.getUniqueID()), item);
	}

	public synchronized UMHSend_Base remove(int unique_id) {
		return _map.remove(new Integer(unique_id));
	}

	/**
	 * remove a send items with given alarm id
	 * 
	 * @param alarm_id String
	 */
	public synchronized UMHSend_Base removeByAlarmID(String alarm_id) {
		Iterator<UMHSend_Base> it = _map.values().iterator();
		while (it.hasNext()) {
			UMHSend_Base item = it.next();
			if (item.getAlarmID().equals(alarm_id)) {
				it.remove();
				return item;
			}
		}
		return null;
	}

	public synchronized boolean exists(String alarm_id) {
		Iterator<UMHSend_Base> it = _map.values().iterator();
		while (it.hasNext()) {
			UMHSend_Base item = it.next();
			if (item.getAlarmID().equals(alarm_id)) {
				return true;
			}
		}
		return false;
	}

	/**
	 * return first num send items from the buffer
	 * 
	 * @param num int
	 * @return ITPT_UMH_ITSAlarmOpen[]
	 */
	public synchronized ITPT_UMH_ITSAlarmOpen[] getData(int num) {
		UMHSend_Base[] items = _map.values().toArray(new UMHSend_Base[0]);
		int c = num < items.length ? num : items.length;

		ITPT_UMH_ITSAlarmOpen[] ret = new ITPT_UMH_ITSAlarmOpen[c];
		for (int i = 0; i < c; i++) {
			ret[i] = items[i].getData();
		}
		return ret;
	}

	public UMHSend_Buffer() {
	}

	/**
	 * removeByPartialAlarmID
	 * 
	 * @param alarm_id_partial String
	 */
	public synchronized void removeByPartialAlarmID(String alarm_id_partial) {
		Iterator<UMHSend_Base> it = _map.values().iterator();
		while (it.hasNext()) {
			UMHSend_Base item = it.next();
			if (item.getAlarmID().startsWith(alarm_id_partial)) {
				it.remove();
				item.deleteFromDB();
			}
		}
	}

}
