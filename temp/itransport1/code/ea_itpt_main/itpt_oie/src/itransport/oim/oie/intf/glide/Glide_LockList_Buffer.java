package itransport.oim.oie.intf.glide;

import java.util.HashMap;
import java.util.Map;

import itransport.LockListStruct;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: This class saves lock/unlock status of GLIDE sites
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

public class Glide_LockList_Buffer {
	private Map<String, LockListStruct> _map = new HashMap<String, LockListStruct>();

	private LockListStruct getDefaultLockListStruct(int site_id) {
		return new LockListStruct(site_id, (short) 0, 0L, (short) 0, 0L, (short) 0, 0L, (short) 0, 0L, (short) 0, 0L,
				(short) 0, 0L);
	}

	public synchronized LockListStruct get(int site_id) {
		String key = String.valueOf(site_id);
		return _map.get(key);
	}

	public synchronized void add(LockListStruct lls) {
		String key = String.valueOf(lls.SITE_ID);
		_map.put(key, lls);
	}

	public synchronized void SetCycleTime(int site_id) {
		LockListStruct lls = get(site_id);
		if (lls == null) {
			lls = getDefaultLockListStruct(site_id);
			add(lls);
		}
		lls.CYCLE_TIME_LOCKED = 1; // locked
		lls.CYCLE_TIME_LOCK_TIME = System.currentTimeMillis();
	}

	public synchronized void ClearCycleTimeLock(int site_id) {
		LockListStruct lls = get(site_id);
		if (lls == null) {
			lls = getDefaultLockListStruct(site_id);
			add(lls);
		}
		lls.CYCLE_TIME_LOCKED = 0; // unlocked
		lls.CYCLE_TIME_LOCK_TIME = System.currentTimeMillis();
	}

	public synchronized void SetSplitPlan(int site_id) {
		LockListStruct lls = get(site_id);
		if (lls == null) {
			lls = getDefaultLockListStruct(site_id);
			add(lls);
		}
		lls.SPLIT_PLAN_LOCKED = 1; // locked
		lls.SPLIT_PLAN_LOCK_TIME = System.currentTimeMillis();
	}

	public synchronized void ClearSplitPlanLock(int site_id) {
		LockListStruct lls = get(site_id);
		if (lls == null) {
			lls = getDefaultLockListStruct(site_id);
			add(lls);
		}
		lls.SPLIT_PLAN_LOCKED = 0; // unlocked
		lls.SPLIT_PLAN_LOCK_TIME = System.currentTimeMillis();
	}

	public synchronized void SetLinkPlan(int site_id) {
		LockListStruct lls = get(site_id);
		if (lls == null) {
			lls = getDefaultLockListStruct(site_id);
			add(lls);
		}
		lls.LINK_PLAN_LOCKED = 1; // locked
		lls.LINK_PLAN_LOCK_TIME = System.currentTimeMillis();
	}

	public synchronized void ClearLinkPlanLock(int site_id) {
		LockListStruct lls = get(site_id);
		if (lls == null) {
			lls = getDefaultLockListStruct(site_id);
			add(lls);
		}
		lls.LINK_PLAN_LOCKED = 0; // unlocked
		lls.LINK_PLAN_LOCK_TIME = System.currentTimeMillis();
	}

	public synchronized void SetMD(int site_id) {
		LockListStruct lls = get(site_id);
		if (lls == null) {
			lls = getDefaultLockListStruct(site_id);
			add(lls);
		}
		lls.MD_LOCKED = 1; // locked
		lls.MD_LOCK_TIME = System.currentTimeMillis();
	}

	public synchronized void ClearMDLock(int site_id) {
		LockListStruct lls = get(site_id);
		if (lls == null) {
			lls = getDefaultLockListStruct(site_id);
			add(lls);
		}
		lls.MD_LOCKED = 0; // unlocked
		lls.MD_LOCK_TIME = System.currentTimeMillis();
	}

	public synchronized void SetActivePhaseSplit(int site_id) {
		LockListStruct lls = get(site_id);
		if (lls == null) {
			lls = getDefaultLockListStruct(site_id);
			add(lls);
		}
		lls.ACTIVE_PHASE_SPLIT_LOCKED = 1; // locked
		lls.ACTIVE_PHASE_SPLIT_LOCK_TIME = System.currentTimeMillis();
	}

	public synchronized void ClearActivePhaseSplitLock(int site_id) {
		LockListStruct lls = get(site_id);
		if (lls == null) {
			lls = getDefaultLockListStruct(site_id);
			add(lls);
		}
		lls.ACTIVE_PHASE_SPLIT_LOCKED = 0; // unlocked
		lls.ACTIVE_PHASE_SPLIT_LOCK_TIME = System.currentTimeMillis();
	}

	public synchronized void SetOffsetPlan(int site_id) {
		LockListStruct lls = get(site_id);
		if (lls == null) {
			lls = getDefaultLockListStruct(site_id);
			add(lls);
		}
		lls.OFFSET_PLAN_LOCKED = 1; // locked
		lls.OFFSET_PLAN_LOCK_TIME = System.currentTimeMillis();
	}

	public synchronized void ClearOffsetPlanLock(int site_id) {
		LockListStruct lls = get(site_id);
		if (lls == null) {
			lls = getDefaultLockListStruct(site_id);
			add(lls);
		}
		lls.OFFSET_PLAN_LOCKED = 0; // unlocked
		lls.OFFSET_PLAN_LOCK_TIME = System.currentTimeMillis();
	}

	public synchronized int Put_LockList(java.lang.String iwID, itransport.LockListStruct[] lock_list) {
		for (int i = 0; i < lock_list.length; i++) {
			String key = String.valueOf(lock_list[i].SITE_ID);
			LockListStruct old = _map.get(key);
			if (old == null) {
				_map.put(key, lock_list[i]);
			} else {

				// compare lock times, keep the nearest ones
				compareAndUpdate(lock_list[i], old);
			}
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	private void compareAndUpdate(LockListStruct lls, LockListStruct old) {
		// compare new data with old one, to keep newer one
		if (old.ACTIVE_PHASE_SPLIT_LOCK_TIME < lls.ACTIVE_PHASE_SPLIT_LOCK_TIME) {
			old.ACTIVE_PHASE_SPLIT_LOCKED = lls.ACTIVE_PHASE_SPLIT_LOCKED;
		}
		if (old.CYCLE_TIME_LOCK_TIME < lls.CYCLE_TIME_LOCK_TIME) {
			old.CYCLE_TIME_LOCKED = lls.CYCLE_TIME_LOCKED;
		}
		if (old.LINK_PLAN_LOCK_TIME < lls.LINK_PLAN_LOCK_TIME) {
			old.LINK_PLAN_LOCKED = lls.LINK_PLAN_LOCKED;
		}
		if (old.MD_LOCK_TIME < lls.MD_LOCK_TIME) {
			old.MD_LOCKED = lls.MD_LOCKED;
		}
		if (old.OFFSET_PLAN_LOCK_TIME < lls.OFFSET_PLAN_LOCK_TIME) {
			old.OFFSET_PLAN_LOCKED = lls.OFFSET_PLAN_LOCKED;
		}
		if (old.SPLIT_PLAN_LOCK_TIME < lls.SPLIT_PLAN_LOCK_TIME) {
			old.SPLIT_PLAN_LOCKED = lls.SPLIT_PLAN_LOCKED;
		}
	}

	public synchronized LockListStruct[] getCurrentLockList() {
		return _map.values().toArray(new LockListStruct[0]);
	}

	public Glide_LockList_Buffer() {
	}
}
