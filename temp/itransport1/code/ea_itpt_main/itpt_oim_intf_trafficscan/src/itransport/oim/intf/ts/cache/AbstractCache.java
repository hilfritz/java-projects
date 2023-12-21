package itransport.oim.intf.ts.cache;

import java.util.Iterator;
import java.util.Map;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * <p>AbstractCache: Class for cache implementation using Map object. Allow descendent classes to manipulate the Map object <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050919  TMY       Renamed AbstractCacheManager to AbstractCache
 * 1.1        20050919  TMY       Added description to class
 */

public abstract class AbstractCache implements ICache {
    protected Map map = null;

    /**
     * clear cache
     * */
    public synchronized void clear() {
        map.clear();
        map = null;
    }

    /**
     * get Object from cache based on the key passed in
     *
     * @param key String
     * @return Object
     * @exception Exception
     * */
    public synchronized Object get(String key) throws Exception {
        return map.get(key);
    }

    /**
     * get cache size
     *
     * @return int
     * */
    public synchronized int size() {
        return map.size();
    }

    /**
     * the key passed in is inside this cache
     *
     * @param key String
     * @return boolean
     * */
    public synchronized boolean containKey(String key) {
        return map.containsKey(key);
    }

    /**
     * get all values inside cache
     *
     * @return Iterator
     * */
    public synchronized Iterator values() {
        return map.values().iterator();
    }
}