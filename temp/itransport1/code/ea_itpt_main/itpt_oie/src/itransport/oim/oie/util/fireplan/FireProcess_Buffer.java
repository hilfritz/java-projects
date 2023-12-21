package itransport.oim.oie.util.fireplan;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.FireProcessStruct;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: When a fire plan activated, OIE will keep the plan in this
 * buffer and notify all IW a fire plan in progress. After all plans in this
 * fire zone executed, OIE notiyf all IW to clear the icon of fire plna in
 * progree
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
public class FireProcess_Buffer {
	private static Logger log = Logger.getLogger(FireProcess_Buffer.class);
	private static Map<String, FireZone_Item> _buffer = new HashMap<String, FireZone_Item>(); // hold all fire zone item

	// the current active zone, any activated pp should belong to a fire zone
	// which is called current fire zone
	private static int _current_zone = -1;

	private static int _current_pp_id = -1;
	private static String _current_pp = "";
	private static String _current_execID = "";

	// when a predefined plan (fire) begins, call this function
	public static synchronized void activate(int pp_id, String pp, String execID, int fireAreaID) {
		log.debug("FireProcess_Buffer.activate(), PP ID=" + pp_id + ",PP=" + pp + ", Exec ID=" + execID
				+ ", Fire Area ID=" + fireAreaID);

		// if a unfinished current zone switched, all other fire zone item
		// should be reset.
		if (fireAreaID != _current_zone) {
			resetAllZones();

		}
		_current_zone = fireAreaID;
		_current_pp_id = pp_id;
		_current_pp = pp;
		_current_execID = execID;

		FireZone_Item item = getFireZoneItem(fireAreaID);
		if (item == null) {
			try {
				item = new FireZone_Item(fireAreaID);
				saveFireZoneItem(fireAreaID, item);
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
			}
		}

		if (!item.isStarted()) {
			CorbaEventChannel.fireProcessBegin(fireAreaID, pp_id, pp, execID);

		}
		item.execute(pp);

		if (item.isFinished()) {
			CorbaEventChannel.fireProcessEnd(fireAreaID, pp_id, pp, execID);
			removeFireZoneItem(fireAreaID);
			_current_zone = -1;
			_current_pp_id = -1;
			_current_pp = "";
			_current_execID = "";
		}
	}

	private static synchronized void resetAllZones() {
		Iterator<FireZone_Item> it = _buffer.values().iterator();
		while (it.hasNext()) {
			FireZone_Item item = it.next();
			item.reset();
		}
	}

	private static synchronized FireZone_Item getFireZoneItem(int fireAreaID) {
		return _buffer.get(String.valueOf(fireAreaID));
	}

	private static synchronized void saveFireZoneItem(int fireAreaID, FireZone_Item item) {
		_buffer.put(String.valueOf(fireAreaID), item);
	}

	private static synchronized void removeFireZoneItem(int fireAreaID) {
		_buffer.remove(String.valueOf(fireAreaID));
	}

	public static synchronized FireProcessStruct firePlanInProgress() {
		for (Iterator<FireZone_Item> it = _buffer.values().iterator(); it.hasNext();) {
			FireZone_Item item = it.next();
			if (item.isStarted()) {
				FireProcessStruct data = new FireProcessStruct(1, _current_zone, _current_pp_id, _current_pp,
						_current_execID);
				return data;
			}
		}
		return null;
	}

	public static synchronized int clearCurrentFireProcess() {

		try {
			removeFireZoneItem(_current_zone);
			_current_zone = -1;
			_current_pp_id = -1;
			_current_pp = "";
			_current_execID = "";
			CorbaEventChannel.fireProcessEnd(_current_zone, _current_pp_id, _current_pp, _current_execID);
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		return GlobalVars.RETURN_SUCCESS;

	}

//	public static void main(String[] args) {
	// //create a file plan
	// DB_FireArea_Config_Item item=new DB_FireArea_Config_Item();
	// item._deact_emd_plan="emd1";
	// item._deact_pd_plan="pd1";
	// item._deact_vd_plan="vd1";
	// item._deact_vent_plan="vent1";
	//
	// item._fire_plant_plan="plant1";
	// item._traffic_fire_plan="fire1";
	// item._firearea_id=1;
	//
	// //add into buffer
	// FireProcess fp = new FireProcess(item);
	// _buffer.put(String.valueOf(item._firearea_id),fp);
	//
	// System.out.println(anyFirePlanInProgress());
	//
	// //begin fire process
	// PP_FireProcess_Buffer.begin(0,"emd1","01");
	// PP_FireProcess_Buffer.begin(0,"pd1","02");
	// System.out.println(anyFirePlanInProgress());
	// PP_FireProcess_Buffer.begin(0,"vd1","03");
	// PP_FireProcess_Buffer.begin(0,"vent1","04");
	//
	// //create a file plan
	// item=new DB_FireArea_Config_Item();
	// item._deact_emd_plan="emd1";
	// item._deact_pd_plan="pd2";
	// item._deact_vd_plan="vd2";
	// item._deact_vent_plan="vent2";
	//
	// item._fire_plant_plan="plant2";
	// item._traffic_fire_plan="fire1";
	// item._firearea_id=2;
	//
	// //add into buffer
	// fp = new FireProcess(item);
	// _buffer.put(String.valueOf(item._firearea_id),fp);
	//
	// System.out.println(anyFirePlanInProgress());
	//
	// //begin fire process
	// PP_FireProcess_Buffer.begin(1,"emd1","11");
	// PP_FireProcess_Buffer.begin(1,"pd2","12");
	// System.out.println(anyFirePlanInProgress());
	// PP_FireProcess_Buffer.begin(1,"vd2","13");
	// PP_FireProcess_Buffer.begin(1,"vent2","14");
	//
	// System.out.println(anyFirePlanInProgress());
	// PP_FireProcess_Buffer.begin(0,"plant1","05");
	// PP_FireProcess_Buffer.begin(0,"fire1","06");
	// System.out.println(anyFirePlanInProgress());
	//
	//
	// System.out.println(anyFirePlanInProgress());
	// PP_FireProcess_Buffer.begin(1,"plant2","15");
	// PP_FireProcess_Buffer.begin(1,"fire1","16");
	// System.out.println(anyFirePlanInProgress());
	//
	// PP_FireProcess_Buffer.begin(1,"fire1","16");
	// System.out.println(anyFirePlanInProgress());
//	}
}
