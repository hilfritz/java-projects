package itransport.oim.oie.util.fireplan;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

import itransport.oim.oie.db.ope.DB_FireArea_Config;
import itransport.oim.oie.db.ope.DB_FireArea_Config_Item;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: A wrapper class to hold all 6 plans (2 activate and 4
 * deactivate) for used in fire process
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
 * @see FireProcess_Buffer
 */

public class FireZone_Item {
	private static Boolean YES = Boolean.TRUE;
	private static Boolean NO = Boolean.FALSE;
	private int _fire_zone;

	// the plans in this fire process
	private Map<String, Boolean> _plans = new HashMap<String, Boolean>();

	// return true if any one plan started
	synchronized boolean isStarted() {
		Iterator<Boolean> it = _plans.values().iterator();
		while (it.hasNext()) {
			Boolean temp = it.next();
			if (temp.booleanValue()) {
				return true;
			}
		}
		return false;
	}

	// return true if all plans in this fire zone finished
	synchronized boolean isFinished() {
		Iterator<Boolean> it = _plans.values().iterator();
		while (it.hasNext()) {
			Boolean temp = it.next();
			if (!temp.booleanValue()) {
				return false;
			}
		}
		return true;
	}

	// this fire zone contains a pp
	synchronized boolean contains(String pp) {
		return _plans.containsKey(pp);
	}

	// a pp is excuted or not
	synchronized boolean isExecuted(String pp) {
		Boolean temp = _plans.get(pp);
		return temp.booleanValue();
	}

	// reset all plans in the zone to NO (means it has to be re-executed)
	synchronized void reset() {
		Iterator<Entry<String, Boolean>> it = _plans.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Boolean> entry = it.next();
			entry.setValue(NO);
		}
	}

	// a pp executed
	synchronized void execute(String pp) {
		Boolean temp = _plans.get(pp);
		if (temp != null) {
			if (temp.booleanValue()) {
				Exception e = new Exception("Duplicated PP Excecution For Fire Zone=" + _fire_zone + ", PP=" + pp);
				ErrorHandling.MiscError(e);
			} else {
				_plans.put(pp, YES);
			}
		} else {
			Exception e = new Exception("PP Not Found For Fire Zone=" + _fire_zone + ", PP=" + pp);
			ErrorHandling.MiscError(e);
		}
	}

	FireZone_Item(int fireAreaID) throws SQLException {
		_fire_zone = fireAreaID;
		try {
			DB_FireArea_Config_Item item = DB_FireArea_Config.getOne(fireAreaID);

			// a fire area contains 6 plans
			_plans.put(item._deact_emd_plan, NO);
			_plans.put(item._deact_pd_plan, NO);
			_plans.put(item._deact_vd_plan, NO);
			_plans.put(item._deact_vent_plan, NO);
			_plans.put(item._fire_plant_plan, NO);
			_plans.put(item._traffic_fire_plan, NO);

		} catch (SQLException e) {
			throw e;
		}
	}

}
