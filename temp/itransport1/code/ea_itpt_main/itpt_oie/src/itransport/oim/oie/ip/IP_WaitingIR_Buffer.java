package itransport.oim.oie.ip;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The buffer holds every IR which is waiting for an IP, so we know
 * if an IP expectation is timeout
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003, Modified April 22, 2004, Chen Gang
 * @see IP_Buffer
 */

public class IP_WaitingIR_Buffer {
	// hold all IR IDs that expecting IP, the key is issue time (sorted by
	// ascend), value IR ID
	private Map<Long, Integer> _map = new TreeMap<Long, Integer>();
	private static long _previousKeyValue = 0;

	/**
	 * use current system time by calling System.currentTimeMillis() as key.
	 * however, to prevent 2 functions call at same milli-seconds, a pre-caution
	 * checking taken.
	 * 
	 * @return Long
	 */
	private Long getKey() {
		long keyValue = System.currentTimeMillis();
		if (keyValue == _previousKeyValue) {
			// if the new value is same as previous generated one, return ++X
			return new Long(++_previousKeyValue);
		} else {
			_previousKeyValue = keyValue;
			return new Long(keyValue);
		}
	}

	public void addIRID(int ir_id) {
		synchronized (_map) {
			Long key = getKey();
			_map.put(key, new Integer(ir_id));
		}
	}

	// return true if the map contains a ir id (value)
	public boolean contains(int ir_id) {
		synchronized (_map) {
			Iterator<Integer> it = _map.values().iterator();
			while (it.hasNext()) {
				Integer id = it.next();
				if (id.intValue() == ir_id) {
					return true;
				}
			}
			return false;
		}
	}

	// remove all items in the map whose value ==ir id
	public void removeAll(int ir_id) {
		synchronized (_map) {
			Iterator<Integer> it = _map.values().iterator();
			while (it.hasNext()) {
				Integer id = it.next();
				if (id.intValue() == ir_id) {
					it.remove();
				}
			}
		}
	}

	public void removeOne(int ir_id) {
		synchronized (_map) {
			Iterator<Integer> it = _map.values().iterator();
			while (it.hasNext()) {
				Integer id = it.next();
				if (id.intValue() == ir_id) {
					it.remove();
					return;
				}
			}
		}
	}

	// check time out for IP request, if an request time out, we remove the ir
	// id from
	// the waiting list
	public void checkTimeout(int seconds) {
		List<Integer> list = new LinkedList<Integer>();
		synchronized (this) {
			long currTime = System.currentTimeMillis();
			Iterator<Entry<Long, Integer>> it = _map.entrySet().iterator();
			while (it.hasNext()) {
				Entry<Long, Integer> entry = it.next();
				Long time = entry.getKey();
				Integer ir_id = entry.getValue();
				if (currTime - time.longValue() > seconds * 1000) {
					it.remove();
					list.add(ir_id);
				}
			}
		} // synchronized

		Integer[] ir_id = list.toArray(new Integer[0]);
		if (ir_id.length > 0) {
			IPHandling.informIWIPTimeout(ir_id);
		}
	}

	public IP_WaitingIR_Buffer() {
	}
}
