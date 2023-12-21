package itransport.oim.intf.ts.cache;

import itransport.oim.intf.ts.function.IReceiver;
import itransport.oim.intf.ts.util.BeanFactory;

import java.util.Iterator;
import java.util.Vector;

import org.apache.log4j.Logger;

import TS2IT.T_Alarm;

/**
 * <p>Title: BufferTSAlarmStatus</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * <p>BufferTSAlarmStatus: Buffer for holding TS alarms sent by TS
 * before the first filter status setting is received. These initial alarms are
 * also known as alarm status. These alarms will be dispatched to OIE after the
 * delay for the first filter status setting has expired</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050919  TMY       Renamed InitialAlarmCache to BufferTSAlarmStatus
 * 1.1        20050919  TMY       Added description to class
 */

public class BufferTSAlarmStatus {
    private static Logger log = Logger.getLogger(BufferTSAlarmStatus.class);

    private static Vector _vector = null;
    private static BufferTSAlarmStatus _instance = null;

    static {
        log.debug("Instance created.");
    }

    private BufferTSAlarmStatus() {
        _vector = new Vector();
    }

    public static synchronized BufferTSAlarmStatus getInstance() {
        if (_instance == null) {
            _instance = new BufferTSAlarmStatus();

        }
        return _instance;
    }

    /**
     * clear itself
     * */
    public void clear() {
        _vector.clear();
    }

    /**
     * get the cache size
     *
     * @return int
     * */
    public int size() {
        return _vector.size();
    }

    /**
     * insert the valid alarm passed in into cache
     *
     * @param alarm T_Alarm
     * @exception Exception
     * */
    public void add(T_Alarm alarm) {
        _vector.addElement(alarm);
    }

    /**
     * process the data inside InitialAlarmCache, push them to OIEngine
     *
     * @exception Exception
     * */
    public void manipulate() throws Exception {
        synchronized (_vector) {
            IReceiver receiver = BeanFactory.getReceiver();
            T_Alarm[] alarms = new T_Alarm[0];
            receiver.receive( (T_Alarm[]) _vector.toArray(alarms));
            _vector.clear();
        }
    }

    /**
     * override toString() method to print the content inside this cache
     *
     * @return String
     * */
    public String toString() {
        String result = "";
        for (Iterator it = _vector.iterator(); it.hasNext(); ) {
            result += it.next().toString() + ", ";

        }
        return result;
    }
}