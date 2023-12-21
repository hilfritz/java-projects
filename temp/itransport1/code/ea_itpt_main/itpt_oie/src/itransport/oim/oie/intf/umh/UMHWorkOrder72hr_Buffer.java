package itransport.oim.oie.intf.umh;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.UMH_ITPT_WO;
import itransport.oim.oie.util.Configs;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Any work order comes from UMH will be saved here for 72hr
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

public class UMHWorkOrder72hr_Buffer {
	private static Logger log = Logger.getLogger(UMHWorkOrder72hr_Buffer.class);
	private final Map<String, UMHWorkOrder_Item> _map = new HashMap<String, UMHWorkOrder_Item>();

	public synchronized UMH_ITPT_WO[] getAllData() {
		List<UMH_ITPT_WO> list = new LinkedList<UMH_ITPT_WO>();
		Iterator<UMHWorkOrder_Item> it = _map.values().iterator();
		while (it.hasNext()) {
			UMHWorkOrder_Item item = it.next();
			list.add(item.getData());
		}
		return list.toArray(new UMH_ITPT_WO[0]);
	}

	public synchronized UMHWorkOrder_Item get(String wo_id) {
		return _map.get(wo_id);
	}

	public synchronized void save(UMHWorkOrder_Item item) {
		_map.put(item.getID(), item);
	}

	public synchronized void remove(UMHWorkOrder_Item item) {
		_map.remove(item.getID());
	}

	private void checkTimeoutWO(long term) {
		List<UMHWorkOrder_Item> list = new LinkedList<UMHWorkOrder_Item>();
		synchronized (this) {
			Iterator<UMHWorkOrder_Item> it = _map.values().iterator();
			while (it.hasNext()) {
				UMHWorkOrder_Item item = it.next();
				if (timeout(term, item)) {
					log.debug("UMHWorkOrder72hr.checkTimeoutWO(), Timeout Foud for WO=" + item.toString());
					it.remove();
					list.add(item);
				}
			} // while
		} // synch

		while (list.size() > 0) {
			UMHWorkOrder_Item item = list.remove(0);
			// notify IW of this event
			item.notifyIW_72hr_Remove();
		}
	}

	private boolean timeout(long term, UMHWorkOrder_Item item) {
		return (System.currentTimeMillis() - item.getStatusTime() > term);
	}

	private static UMHWorkOrder72hr_Buffer instance = null;

	private UMHWorkOrder72hr_Buffer() {
	}

	public synchronized static UMHWorkOrder72hr_Buffer getInstance() {
		if (instance == null) {
			instance = new UMHWorkOrder72hr_Buffer();
		}
		return instance;
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			long _72hr = Configs.getWorkOrder72hrBufferTime() * 1000L;
			getInstance().checkTimeoutWO(_72hr);
		}
	}
}
