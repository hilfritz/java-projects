package itransport.oim.oie.pp;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import itransport.PrdPlanStruct;
import itransport.oim.oie.util.Configs;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The buffer to hold every scheduled PP and to inform IW when it
 * is due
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

public class PP_Scheduled_Buffer {
	Map<String, PP_Scheduled_Item> _map = new HashMap<String, PP_Scheduled_Item>();

	private void checkPlan() {
		List<PP_Scheduled_Item> list = new LinkedList<PP_Scheduled_Item>();
		// check plan which one should be executed
		synchronized (this) {
			Iterator<PP_Scheduled_Item> it = _map.values().iterator();
			while (it.hasNext()) {
				PP_Scheduled_Item item = it.next();
				if (item.shouldStart(Configs.getScheduled_Plan_Notify_Time())) {
					// notify IWs that a scheduled plan should be started
					if (!item.isInhibition()) {
						list.add(item);
						if (item.isOneTimeOnly()) { // if the schedule is one
							// time only
							it.remove(); // _map.remove(key); //we delete it
							// after notify IWs
						}
						// ver 6.21 2007-09-13 by H.B.
						else { // otherwise ajust time for next time to execute
							item.ajustForNextTime();
						}
					}
				}
			} // while(it.hasNext)
		} // synchronozed

		while (list.size() > 0) {
			PP_Scheduled_Item item = list.remove(0);
			item.notifyIWs();
		}
	}

	public synchronized void updatePlan(PrdPlanStruct plan) {
		Iterator<PP_Scheduled_Item> it = _map.values().iterator();
		while (it.hasNext()) {
			PP_Scheduled_Item item = it.next();
			if (item.getPlanID() == plan.PP_HEADER.PP_ID) {
				// replace old plan with new one
				item.setPlan(plan);
			}
		}
	}

	public synchronized void add(PP_Scheduled_Item item) {
		String key = String.valueOf(item.getScheduleID());
		_map.put(key, item);
	}

	public synchronized PP_Scheduled_Item get(int schedule_id) {
		String key = String.valueOf(schedule_id);
		return _map.get(key);
	}

	public synchronized void delete(PP_Scheduled_Item item) {
		String key = String.valueOf(item.getScheduleID());
		_map.remove(key);
	}

	public synchronized void delete(PrdPlanStruct plan) {
		Iterator<PP_Scheduled_Item> it = _map.values().iterator();
		while (it.hasNext()) {
			PP_Scheduled_Item item = it.next();
			if (item.getPlanID() == plan.PP_HEADER.PP_ID) {
				it.remove();
			}
		}
	}

	public synchronized void delete(int schedule_id) {
		String key = String.valueOf(schedule_id);
		_map.remove(key);
	}

	private static PP_Scheduled_Buffer instance = null;

	private PP_Scheduled_Buffer() {
	}

	public synchronized static PP_Scheduled_Buffer getInstance() {
		if (instance == null) {
			instance = new PP_Scheduled_Buffer();
		}
		return instance;
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			getInstance().checkPlan();
		}

	}

}
