package itransport.oim.intf.ts.cache;

import itransport.oim.intf.ts.common.exception.IDHelperException;
import itransport.oim.intf.ts.sql.operation.IDAOTSIFilterConfig;
import itransport.oim.intf.ts.util.BeanFactory;
import itransport.oim.intf.ts.util.Constant;
import itransport.oim.intf.ts.util.IDHelper;

import org.apache.log4j.Logger;

import TS2IT.T_FilterStatus;

/**
 * <p>Title: DBCacheTSIFilterConfig</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * <p>DBCacheTSIFilterConfig: Cache synchronized with DBO.TSI_FILTERCONFIG.
 * Implements write-thru policy for updating cache content</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050919  TMY       Renamed FilterStatusCache to DBCacheTSIFilterConfig
 * 1.1        20050919  TMY       Added description to class
 */

public class DBCacheTSIFilterConfig
    extends AbstractCache {
    private static Logger log = Logger.getLogger(DBCacheTSIFilterConfig.class);
    /**
     * this map's key is PARAM_ID from DB and value is the PARAM_ID
     * */
    private static class CacheHolder {
        static {
            log.debug("Instance created.");
        }

        static final DBCacheTSIFilterConfig manager = new DBCacheTSIFilterConfig();
    }

    private DBCacheTSIFilterConfig() {
        try {
            this.load();
        }
        catch (Exception ex) {
            log.error("Load Error.", ex);
        }
    }

    /**
     * get the only instance of this class in system
     *
     * @return FilterStatusCache
     * */
    public static DBCacheTSIFilterConfig getInstance() {
        return CacheHolder.manager;
    }

    /**
     * load cache object
     *
     * @exception Exception
     * */
    public synchronized void load() throws Exception {
        IDAOTSIFilterConfig dao = BeanFactory.getDAOTSIFilterConfig();
        map = dao.listAllFilteredParamID();
    }

    /**
     * remove from cache based on the object passed in
     *
     * @param object Object
     * @return Object
     * @exception Exception
     * */
    public synchronized Object remove(Object object) {
        try {
            return map.remove(IDHelper.getFilterStatus_ID( (T_FilterStatus) object));
        }
        catch (IDHelperException ex) {
            log.error("Generate FilterStatus ID Error.", ex);
            return null;
        }
    }

    /**
     * insert the object passed in into cache
     *
     * @param object Object
     * @exception Exception
     * */
    public synchronized void insert(Object object) throws Exception {
        T_FilterStatus filter = (T_FilterStatus) object;
        String id = IDHelper.getFilterStatus_ID(filter);
        short switcher = filter.filterValue;

        switch (switcher) {
            case Constant.FILTERED_ALARM:
                map.put(id, id);
                break;
            case Constant.NONFILTERD_ALARM:
                map.remove(id);
                break;
            default:
                break;
        }
    }

    public synchronized void print() {
        log.info("Content: " + map.toString());
    }
}