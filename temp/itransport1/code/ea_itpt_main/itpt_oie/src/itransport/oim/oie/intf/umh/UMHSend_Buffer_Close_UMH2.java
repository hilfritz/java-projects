package itransport.oim.oie.intf.umh;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

import org.apache.log4j.Logger;

import itransport.ITPT_UMH_GLAlarmClose;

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
 * Company: CET
 * </p>
 * 
 * @author not attributable
 * @version 1.0
 */

public class UMHSend_Buffer_Close_UMH2 {
	private static Logger log = Logger.getLogger(UMHSend_Buffer_Close_UMH2.class);
	private Map<Integer, UMHSend_Close_UMH2_Item> _map = new TreeMap<Integer, UMHSend_Close_UMH2_Item>(); // use to hold
																											// all send
																											// items of
																											// close
	// alarm, unique id the key

	/**
	 * put close send item into buffer
	 * 
	 * @param alarm ITPT_UMH_ITSAlarmOpen
	 */
	public synchronized void save(UMHSend_Close_UMH2_Item item) {
		_map.put(new Integer(item.getUniqueID()), item);
	}

	public synchronized UMHSend_Close_UMH2_Item remove(int unique_id) {
		return _map.remove(new Integer(unique_id));
	}

	/**
	 * return true if the wo_id is alaredy in the send buffer
	 * 
	 * @param wo_id String
	 * @return boolean
	 */
	public synchronized boolean update(String wo_id, long clearTime) {
		Iterator<UMHSend_Close_UMH2_Item> it = _map.values().iterator();
		while (it.hasNext()) {
			UMHSend_Close_UMH2_Item close_item = it.next();
			if (wo_id.equals(close_item.getData().Work_Order_ID[0])) {
				log.debug("UMHSend_Buffer_Close.update(), WO ID Found And Updated For WO ID=" + wo_id);
				close_item.setClearTime(clearTime);
				close_item.updateClearTimeToDB();
				return true;
			}
		}
		log.debug("UMHSend_Buffer_Close.update(), No WO ID Found, No Update For WO ID=" + wo_id);
		return false;
	}

	public synchronized boolean removeByWOID(String wo_id) {
		log.debug("UMHSend_Buffer_Close.removeByWOID(), WID=" + wo_id);

		boolean found = false;
		Iterator<UMHSend_Close_UMH2_Item> it = _map.values().iterator();
		while (it.hasNext()) {
			UMHSend_Close_UMH2_Item close_item = it.next();
			String target_id = close_item.getData().Work_Order_ID[0];
			if (wo_id.equals(target_id)) {
				log.debug("UMHSend_Buffer_Close.removeByWOID(), To Remove For W ID=" + wo_id);
				it.remove();
				close_item.deleteFromToDB();
				found = true;
			}
		}
		return found;
	}

	/**
	 * return first num close send item from the buffer with given flag
	 * 
	 * @param num int
	 * @return ITPT_UMH_ITSAlarmOpen[]
	 */
	public synchronized ITPT_UMH_GLAlarmClose[] getData(int num) {
		UMHSend_Close_UMH2_Item[] items = _map.values().toArray(new UMHSend_Close_UMH2_Item[0]);
		int c = num < items.length ? num : items.length;

		ITPT_UMH_GLAlarmClose[] ret = new ITPT_UMH_GLAlarmClose[c];
		for (int i = 0; i < c; i++) {
			ret[i] = items[i].getData();
		}
		return ret;
	}

	public UMHSend_Buffer_Close_UMH2() {
	}

}
