package itransport.oim.oie.ip;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.IDComparator;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class to hold every IP comes from Inference. It uses a
 * special comparator to sort IP according to customized order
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

public class IP_Buffer {
	// hold all IPs comes from DEM
	private final Map<String, IP_Item> _ip_map = new TreeMap<String, IP_Item>(new IDComparator());

	// the buffer holds all IR ID which are waiting for IP
	private final IP_WaitingIR_Buffer _ir_waiting = new IP_WaitingIR_Buffer();

	// when an IR send to DEM and expecting an IP, put it here so we know if the
	// IP timeout
	public synchronized void addWaitingIR_ID(int ir_id) {
		_ir_waiting.addIRID(ir_id); // .put(temp, new
		// Long(System.currentTimeMillis()));
	}

	// see if an IR ID is in the waiting list
	public synchronized boolean isWaitingIR(int ir_id) {
		return _ir_waiting.contains(ir_id);
	}

	// remove an IR (and all IP for it, if any) from waiting list
	public synchronized void finishIR(int ir_id) {
		_ir_waiting.removeAll(ir_id);
		Iterator<IP_Item> it = _ip_map.values().iterator();
		while (it.hasNext()) {
			IP_Item item = it.next();
			if (item.getIR_ID() == ir_id) {
				it.remove();
			}
		}
	}

	// when an IP comes from DEM, we put it here so IWs can get it back
	public synchronized void add(IP_Item ip_item) {
		_ip_map.put(ip_item.getID(), ip_item);
		_ir_waiting.removeOne(ip_item.getIR_ID());
	}

	// dy
	// remove IR from the waiting buffer if the IP ID is negative
	public synchronized void remove(IP_Item ip_item) {
		_ir_waiting.removeOne(ip_item.getIR_ID());
	}

	// dy

	// get IP from an id (==_ir_id+"_"+_ip_id)
	public synchronized IP_Item get(String id) {
		return _ip_map.get(id);
	}

	// get all IPs for an given IR ID
	public synchronized IP_Item[] getAll(int ir_id) {
		List<IP_Item> list = new LinkedList<IP_Item>();
		Iterator<IP_Item> it = _ip_map.values().iterator();
		while (it.hasNext()) {
			IP_Item item = it.next();
			if (item.getIR_ID() == ir_id) {
				list.add(item);
			}
		}
		return list.toArray(new IP_Item[0]);
	}

	// return true if there is any plan for this ir id
	public synchronized boolean hasPlan(int ir_id) {
		Iterator<IP_Item> it = _ip_map.values().iterator();
		while (it.hasNext()) {
			IP_Item item = it.next();
			if (item.getIR_ID() == ir_id && !item.noPlan()) {
				return true;
			}
		} // while
		return false;
	}

	private static IP_Buffer instance = null;

	private IP_Buffer() {
	}

	public synchronized static IP_Buffer getInstance() {
		if (instance == null) {
			instance = new IP_Buffer();
		}
		return instance;
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			int timeout_len = Configs.getIPTimeoutLength();
			try {
				getInstance()._ir_waiting.checkTimeout(timeout_len);
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
			}
		} // run()
	}

}
