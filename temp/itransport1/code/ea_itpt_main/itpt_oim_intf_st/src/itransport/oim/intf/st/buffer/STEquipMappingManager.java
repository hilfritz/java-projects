package itransport.oim.intf.st.buffer;

import itransport.oim.intf.st.util.BeanFactory;
import itransport.utils.exception.SystemInitializedException;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * Title: STEquipMappingManager
 * </p>
 * <p>
 * Description: Short Tunnel system load the table "ST_EQUIP_MAPPING" data into its buffer periodly , it will improve
 * the efficency of data access
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Huang Bo
 * @version 1.0
 */

public class STEquipMappingManager {

	/**
	 * Buffer consists of key (Equip_ID) and value (Link_ID) key : Equip_ID, value : Link_ID
	 */
	private final static Map<String, Integer> mappingCache = new HashMap<String, Integer>();
	private final static STEquipMappingManager manager = new STEquipMappingManager();

	private STEquipMappingManager() {
		load();
	}

	public static STEquipMappingManager getInstance() {
		return manager;
	}

	/**
	 * Load data in the database into the buffer of interface system
	 */
	public synchronized void load() {
		try {
			if (mappingCache.size() > 0) {
				mappingCache.clear();
			}
			BeanFactory.getOpeDAOOperation().listAllSTEqtMapping(mappingCache);
		} catch (final Exception ex) {
			throw new SystemInitializedException(ex.getMessage());
		}
	}

	/**
	 * lookup an link id by using a key (equip id)
	 * 
	 * @param key
	 * @return
	 */
	public synchronized Integer getLinkID(final String key) {
		final Integer linkID = mappingCache.get(key);
		return linkID;
	}

	public synchronized boolean checkLinkID(final String key) {
		return mappingCache.containsKey(key);
	}

}