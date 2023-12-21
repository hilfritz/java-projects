package itransport.oim.intf.ts.cache;

import itransport.oim.intf.ts.sql.operation.IDAOTSFault;
import itransport.oim.intf.ts.util.BeanFactory;
import itransport.oim.intf.ts.util.IDHelper;

import org.apache.log4j.Logger;

import TS2IT.T_Alarm;

/**
 * <p>Title: DBCacheTSFault</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * <p>DBCacheTSFault: Cache synchronized with DBO.TS_FAULT for providing fast read.
 * Implements write-thru policy for updating cache content</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050919  TMY       Renamed CurrentAlarmCache to DBCacheTSFault
 * 1.1        20050919  TMY       Added description to class
 */

public class DBCacheTSFault
    extends AbstractCache {
    private static Logger log = Logger.getLogger(DBCacheTSFault.class);
    /**
     * this map's key is (ALARM_ID + _ + attributeValue)from DB and value is the T_Alarm
     * */
    private static class CacheHolder {
        static {
            log.debug("Instance created.");
        }

        static final DBCacheTSFault cache = new DBCacheTSFault();
    }

    private DBCacheTSFault() {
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
     * @return CurrentAlarmCache
     * */
    public static DBCacheTSFault getInstance() {
        return CacheHolder.cache;
    }

    /**
     * load cache object
     *
     * @exception Exception
     * */
    public synchronized void load() throws Exception {
        IDAOTSFault dao = BeanFactory.getDAOTSFault();
        if (map != null) {
            map.clear();
        }
        map = dao.listAll();
    }

    /**
     * remove from cache based on the object passed in
     *
     * @param object Object the key of map
     * @return Object
     * */
    public synchronized Object remove(Object object) {
        return map.remove(object);
    }

    /**
     * insert the object passed in into cache
     *
     * @param object Object
     * @exception Exception
     * */
    public synchronized void insert(Object object) throws Exception {
        T_Alarm alarm = (T_Alarm) object;
        String id = IDHelper.getAlarmCache_ID(alarm);
        map.put(id, alarm);
    }
}