package itransport.oim.intf.ts.cache;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import TS2IT.T_Alarm;

/**
 * <p>Title: BufferTSAlarm</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * <p>BufferTSAlarm: Buffer for temporary storage of TS alarms received from TS.
 * Alarms received from TS are stored in this buffer before they are pushed to OIE <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050919  TMY       Renamed StoredAlarmCache to BufferTSAlarm
 * 1.1        20050919  TMY       Added description to class
 */
public class BufferTSAlarm {
    private static Logger log = Logger.getLogger(BufferTSAlarm.class);
    private static List _list = null;
    private final static BufferTSAlarm _instance = new BufferTSAlarm();

    static {
        log.debug("Instance created.");
    }

    private BufferTSAlarm() {
        _list = new ArrayList();
    }

    public static BufferTSAlarm getInstance() {
        return _instance;
    }

    /**
     * remove the first object inside the cache
     *
     * @return Object
     * */
    private synchronized Object remove() {
        return _list.remove(0);
    }

    /**
     * remove from cache based on the object passed in
     *
     * @param object Object
     * @return boolean
     * */
    public synchronized boolean remove(Object object) {
        return _list.remove(object);
    }

    /**
     * insert the object passed in into cache
     *
     * @param alarm T_Alarm
     * */
    public synchronized void add(T_Alarm alarm) {
        _list.add(alarm);
        notifyAll();
    }

    /**
     * insert the object passed in at the first place of the list
     *
     * @param alarm T_Alarm
     * */
    public synchronized void addFirst(T_Alarm alarm) {
        _list.add(0, alarm);
        notifyAll();
    }

    /**
     * get Object from cache based on the key passed in
     *
     * @return Object
     * @exception Exception
     * */
    public synchronized Object get() {
        while (this.size() == 0) {
            try {
                wait();
            }
            catch (InterruptedException ex) {
            }
        }

        return this.remove();
    }

    /**
     * get cache size
     *
     * @return int
     * */
    public synchronized int size() {
        return _list.size();
    }

    /**
     * clear cache
     * */
    public synchronized void clear() {
        _list.clear();
    }
}