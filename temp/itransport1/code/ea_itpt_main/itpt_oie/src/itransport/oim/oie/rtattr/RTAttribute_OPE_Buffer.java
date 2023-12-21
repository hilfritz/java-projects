package itransport.oim.oie.rtattr;

import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.Configs;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: This class acts as buffer to hold all OPE status coming from RT
 * attributes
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

public class RTAttribute_OPE_Buffer {
	private static Logger log = Logger.getLogger(RTAttribute_OPE_Buffer.class);
	private static Map<String, String> _map = new HashMap<String, String>();
	public static final String OPE_YES2 = "2";
	public static final String OPE_YES4 = "4";

	public static synchronized void addOpeStatus(String equip_id, String status) {
		log.info("Update Ope Equip=" + equip_id + " status=" + status);
		String key = equip_id + "ope";
		_map.put(key, status);
	}

	public static synchronized String getOpeStatus(String equip_id) {
		String key = equip_id + "ope";
		String status = _map.get(key);
		if (status == null) {
			status = Configs.getDefaultOpeStatus();
		}
		return status;
	}

	public static synchronized boolean isOperational(String equip_id) {
		String key = equip_id + "ope";
		String status = _map.get(key);
		if (status == null) {
			log.debug("OPE Status Not Found For Equipment ID=" + equip_id
					+ ", Use Default Value");
			status = Configs.getDefaultOpeStatus();
		}
		return OPE_YES2.equals(status) || OPE_YES4.equals(status); // 2 or 4 is
																	// operational
	}

	public static synchronized boolean needUpdate(String equip_id,
			String attrType, String attrValue) {
		String key = equip_id + attrType;
		String oldValue = _map.get(key);

		if (oldValue == null) {
			return true;
		} else {
			return !oldValue.equals(attrValue);
		}
	}

	public static synchronized void saveValue(String equip_id, String attrType,
			String attrValue) {
		String key = equip_id + attrType;
		_map.put(key, attrValue);
	}

}
