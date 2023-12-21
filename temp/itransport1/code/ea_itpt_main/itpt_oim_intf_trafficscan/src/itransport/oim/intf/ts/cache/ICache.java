package itransport.oim.intf.ts.cache;

import java.util.Iterator;

/**
 * <p>Title: ICache</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * ICache: Interface for cache. Specify the basic caching functions that should be implemented in descendent classes <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050919  TMY       Renamed class from ICacheManager to ICache
 * 1.1        20050919  TMY       Added description for interface
 */

public interface ICache {
    /**
     * load cache object
     *
     * @exception Exception
     * */
    void load() throws Exception;

    /**
     * clear cache
     * */
    void clear();

    /**
     * remove from cache based on the object passed in
     *
     * @param object Object
     * @return Object
     * */
    Object remove(Object object);

    /**
     * insert the object passed in into cache
     *
     * @param object Object
     * @exception Exception
     * */
    void insert(Object object) throws Exception;

    /**
     * get Object from cache based on the key passed in
     *
     * @param key String
     * @return Object
     * @exception Exception
     * */
    Object get(String key) throws Exception;

    /**
     * get cache size
     *
     * @return int
     * */
    int size();

    /**
     * the key passed in is inside this cache
     *
     * @param key String
     * @return boolean
     * */
    boolean containKey(String key);

    /**
     * get all values inside cache
     *
     * @return Iterator
     * */
    Iterator values();
}