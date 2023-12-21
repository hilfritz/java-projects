package itransport.oim.oie.ap;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import itransport.oim.oie.util.IDComparator;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class to hold every AP comes from EMAS (in fallback mode).
 * It uses a special comparator to sort AP according to customized order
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
 * @see IDComparator
 */

public class AP_Buffer {
	Map<String, AP_Item> _map = new TreeMap<String, AP_Item>(new IDComparator());

	public synchronized void add(AP_Item ap_item) {
		_map.put(ap_item.getID(), ap_item);
	}

	public synchronized AP_Item get(String id) {
		return _map.get(id);
	}

	public synchronized void replace(AP_Item ap_item) {
		String id = ap_item.getID();
		_map.put(id, ap_item);
	}

	// get all APs for an given IR ID
	public synchronized AP_Item[] getAll(int ir_id) {
		List<AP_Item> list = new ArrayList<AP_Item>();
		Iterator<AP_Item> it = _map.values().iterator();
		while (it.hasNext()) {
			AP_Item item = it.next();
			if (item.get_irID() == ir_id) {
				item.setStatus();
				list.add(item);
			}
		}
		return list.toArray(new AP_Item[0]);
	}

	// remove an all AP for an IR from buffer
	public synchronized void finishIR(int ir_id) {
		Iterator<AP_Item> it = _map.values().iterator();
		while (it.hasNext()) {
			AP_Item item = it.next();
			if (item.get_irID() == ir_id) {
				it.remove();
			}
		}
	}

	// return true if there is any plan for this ir id
	public synchronized boolean hasPlan(int ir_id) {
		Iterator<AP_Item> it = _map.values().iterator();
		while (it.hasNext()) {
			AP_Item item = it.next();
			if (item.get_irID() == ir_id && !item.noPlan()) {
				return true;
			}
		} // while
		return false;
	}

}
