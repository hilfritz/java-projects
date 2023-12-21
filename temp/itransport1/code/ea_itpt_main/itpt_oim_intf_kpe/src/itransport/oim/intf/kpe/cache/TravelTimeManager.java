package itransport.oim.intf.kpe.cache;

import itransport.oim.intf.kpe.persistent.history.vo.TravelTime;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * Title: KPE Interface
 * </p>
 * <p>
 * Description: Handing of data transmission
 * </p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Tao Xuesong
 * @version 1.0
 */

public class TravelTimeManager {
    private final static List<TravelTime[]> cacheList = new ArrayList<TravelTime[]>();
    private final static TravelTimeManager manager = new TravelTimeManager();
    
    private TravelTimeManager() {
    }
    
    public static TravelTimeManager getInstance() {
        return manager;
    }
    
    /**
     * get cache
     * 
     * @return List
     * */
    public synchronized List<TravelTime[]> getCache() {
        return cacheList;
    }
    
    /**
     * remove the object based on the index passed in
     * 
     * @param i
     *            int
     * @return TravelTime[]
     * */
    public synchronized TravelTime[] remove(int i) {
        return cacheList.remove(i);
    }
    
    /**
     * add travelTimes into cache
     * 
     * @param travelTimes
     *            TravelTime[]
     * @return boolean
     * */
    public synchronized boolean add(TravelTime[] travelTimes) {
        // cacheList.clear();
        return cacheList.add(travelTimes);
    }
}