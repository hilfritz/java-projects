package itransport.oim.oie.intf.umh;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import itransport.UMH_ITPT_WO;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The buffer to hold all current work orders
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

public class UMHWorkOrder_Buffer {
	private Map<String, UMHWorkOrder_Item> _map = new HashMap<String, UMHWorkOrder_Item>(); // work order is the key,
																							// work order the
	// value

	/**
	 * IW to read all current work orders
	 * 
	 * @return UMH_ITPT_WO[]
	 */
	public synchronized UMH_ITPT_WO[] getAllData() {
		List<UMH_ITPT_WO> list = new LinkedList<UMH_ITPT_WO>();
		Iterator<UMHWorkOrder_Item> it = _map.values().iterator();
		while (it.hasNext()) {
			UMHWorkOrder_Item item = it.next();
			list.add(item.getData());
		}
		return list.toArray(new UMH_ITPT_WO[0]);
	}

	/**
	 * get one work order with the given work order id
	 * 
	 * @param wo_id String
	 * @return UMH_ITPT_WO
	 */
	public synchronized UMHWorkOrder_Item get(String wo_id) {
		return _map.get(wo_id);
	}

	/**
	 * get all work order of a given alarm id
	 * 
	 * @param alarm_id String
	 * @return UMH_ITPT_WO[]
	 */
	public synchronized UMHWorkOrder_Item[] getWOForAlarmID(String alarm_id) {
		List<UMHWorkOrder_Item> list = new LinkedList<UMHWorkOrder_Item>();
		Iterator<UMHWorkOrder_Item> it = _map.values().iterator();
		while (it.hasNext()) {
			UMHWorkOrder_Item item = it.next();
			if (alarm_id.equals(item.getAlarmID())) {
				list.add(item);
			}
		}
		return list.toArray(new UMHWorkOrder_Item[0]);
	}

	public synchronized UMHWorkOrder_Item[] getWOForPartialAlarmID(String partial_alarm_id) {
		List<UMHWorkOrder_Item> list = new LinkedList<UMHWorkOrder_Item>();
		Iterator<UMHWorkOrder_Item> it = _map.values().iterator();
		while (it.hasNext()) {
			UMHWorkOrder_Item item = it.next();
			if (item.getAlarmID().startsWith(partial_alarm_id)) {
				list.add(item);
			}
		}
		return list.toArray(new UMHWorkOrder_Item[0]);
	}

	/**
	 * return true if the alarm has at least one work order
	 * 
	 * @param alarm_id String
	 * @return boolean
	 */
	public synchronized boolean hasWO(String alarm_id) {
		Iterator<UMHWorkOrder_Item> it = _map.values().iterator();
		while (it.hasNext()) {
			UMHWorkOrder_Item item = it.next();
			if (item.getAlarmID().equals(alarm_id)) {
				return true;
			}
		}
		return false;
	}

	/**
	 * put one work order into the buffer
	 * 
	 * @param wo UMH_ITPT_WO
	 */
	public synchronized void save(UMHWorkOrder_Item item) {
		_map.put(item.getID(), item);
	}

	/**
	 * remove one work order form the buffer
	 * 
	 * @param wo UMH_ITPT_WO
	 */
	public synchronized void remove(UMHWorkOrder_Item item) {
		_map.remove(item.getID());
	}

}
