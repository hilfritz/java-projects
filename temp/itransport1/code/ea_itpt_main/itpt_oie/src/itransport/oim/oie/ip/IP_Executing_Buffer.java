package itransport.oim.oie.ip;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: Put IP into this buffer when it is executed, remove it after all cmd's
 * ack field get get value (non-operational, ack or timeout), for Ack
 * persistance
 * </p>
 * <p>
 * Description:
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

public class IP_Executing_Buffer {
	private static Logger log = Logger.getLogger(IP_Executing_Buffer.class);
	private static Map<String, IP_Item> _mapData = new HashMap<String, IP_Item>();
	private static Map<String, Long> _mapTime = new HashMap<String, Long>();

	private static String makeKey(String iw_id, String exe_id) {
		return iw_id + "_" + exe_id;
	}

	public static synchronized void add(String iw_id, String exec_id, IP_Item item) {
		log.debug("IP_Executing_Buffer.add(), Size=" + _mapData.size());
		String key = makeKey(iw_id, exec_id);
		_mapData.put(key, item);
		_mapTime.put(key, new Long(System.currentTimeMillis()));
	}

	public static synchronized IP_Item get(String iw_id, String exec_id) {
		String key = makeKey(iw_id, exec_id);
		return _mapData.get(key);
	}

	public static synchronized void remove(String iw_id, String exec_id) {
		log.debug("IP_Executing_Buffer.remove(), Size=" + _mapData.size());
		String key = makeKey(iw_id, exec_id);
		_mapData.remove(key);
		_mapTime.remove(key);
	}

	public static synchronized void removeOutdatedData() {
		Iterator<Entry<String, Long>> it = _mapTime.entrySet().iterator();
		long curTime = System.currentTimeMillis();
		while (it.hasNext()) {
			Map.Entry<String, Long> entry = it.next();
			String key = entry.getKey();
			Long time = entry.getValue();
			if (curTime - time.longValue() > 24L * 60L * 60L * 1000L) {
				log.debug("IP_Executing_Buffer.removeOutdatedData(), Remove Item With Key=" + key);
				it.remove();
				_mapData.remove(key);
			}
		}
	}
}
