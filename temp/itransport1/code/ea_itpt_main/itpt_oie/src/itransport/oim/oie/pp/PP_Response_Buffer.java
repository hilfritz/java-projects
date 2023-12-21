package itransport.oim.oie.pp;

import java.util.HashMap;
import java.util.Map;

import itransport.ResponsePrdPlanStruct;
import itransport.oim.oie.db.ope.DB_Predefined_Plan;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: When a RT Attribute event comes, we check if there is a
 * predefined response plan defined for this event, eg, to see if the equiptment
 * id, attribute type and attibute value has a corresponding record in table
 * DB_Predefined_Plan. If yes, then we inform IW through event channel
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

public class PP_Response_Buffer {
	private static Map<String, ResponsePrdPlanStruct> _map = new HashMap<String, ResponsePrdPlanStruct>();

	public static boolean init() {
		// read all record from table Response_Predef_Plan when OI starts
		try {
			ResponsePrdPlanStruct[] items = DB_Predefined_Plan.getAllResponsePlan();
			for (int i = 0; i < items.length; i++) {
				String key = makeKey(items[i]);
				_map.put(key, items[i]);
			}
			return true;
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return false;
		}
	}

	public static String makeKey(ResponsePrdPlanStruct item) {
		return item.EQT_ID + "_" + item.ATTR_NAME + "_" + item.ATTR_VALUE;
	}

	public static String makeKey(String equipId, String attrType, String attrValue) {
		return equipId + "_" + attrType + "_" + attrValue;
	}

	public static synchronized boolean exist(String key) {
		return _map.containsKey(key);
	}

	public static synchronized ResponsePrdPlanStruct get(String key) {
		return _map.get(key);
	}

	public static synchronized void put(ResponsePrdPlanStruct item) {
		String key = makeKey(item);
		_map.put(key, item);
	}

	public static synchronized void delete(ResponsePrdPlanStruct item) {
		String key = makeKey(item);
		_map.remove(key);
	}

}
