package itransport.oim.oie.intf.umh;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

import itransport.ITPT_UMH_GLAlarmClose;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The buffer to hold all GLIDE alarm close message, which needs
 * sending to UMH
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

public class UMHSend_Buffer_Close {
	private Map<Integer, UMHSend_Close_GLIDE_Item> _map = new TreeMap<Integer, UMHSend_Close_GLIDE_Item>(); // use to
																											// hold all
																											// send
																											// items of
																											// close
	// alarm, unique id the key

	/**
	 * put close send item into buffer
	 * 
	 * @param alarm ITPT_UMH_ITSAlarmOpen
	 */
	public synchronized void save(UMHSend_Close_GLIDE_Item item) {
		_map.put(new Integer(item.getUniqueID()), item);
	}

	public synchronized UMHSend_Close_GLIDE_Item remove(int unique_id) {
		return _map.remove(new Integer(unique_id));
	}

	/**
	 * return true if the wo_id is alaredy in the send buffer
	 * 
	 * @param wo_id String
	 * @return boolean
	 */
	public synchronized boolean exists(String wo_id) {
		Iterator<UMHSend_Close_GLIDE_Item> it = _map.values().iterator();
		while (it.hasNext()) {
			UMHSend_Close_GLIDE_Item close_item = it.next();
			if (wo_id.equals(close_item.getData().Work_Order_ID[0])) {
				return true;
			}
		}
		return false;
	}

	/**
	 * return first num close send item from the buffer with given flag
	 * 
	 * @param num int
	 * @return ITPT_UMH_ITSAlarmOpen[]
	 */
	public synchronized ITPT_UMH_GLAlarmClose[] getData(int num) {
		UMHSend_Close_GLIDE_Item[] items = _map.values().toArray(new UMHSend_Close_GLIDE_Item[0]);
		int c = num < items.length ? num : items.length;

		ITPT_UMH_GLAlarmClose[] ret = new ITPT_UMH_GLAlarmClose[c];
		for (int i = 0; i < c; i++) {
			ret[i] = items[i].getData();
		}
		return ret;
	}

	public UMHSend_Buffer_Close() {
	}

}
