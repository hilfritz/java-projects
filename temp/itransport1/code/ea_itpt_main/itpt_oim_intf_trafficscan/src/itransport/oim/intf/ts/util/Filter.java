package itransport.oim.intf.ts.util;

import itransport.oim.intf.ts.cache.DBCacheTSFault;
import itransport.oim.intf.ts.cache.DBCacheTSIFilterConfig;
import itransport.oim.intf.ts.cache.ICache;
import itransport.oim.intf.ts.common.exception.IDHelperException;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;

import TS2IT.T_Alarm;
import TS2IT.T_ListPastAlarm;
import TS2IT.T_PastAlarm;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * filter class <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class Filter {
    private static Logger log = Logger.getLogger(Filter.class);

    private Filter() {}

    /**
     * verify current alarm if alarm_id is inside the filter status cache return true<p>
     * else return false
     *
     * @param alarm T_Alarm
     * @return boolean
     * */
    public static boolean isFilteredAlarm(T_Alarm alarm) {
        try {
            ICache cache = DBCacheTSIFilterConfig.getInstance();
            String id = IDHelper.getAlarm_ID(alarm);
            if (cache.containKey(id)) {
                switch (alarm.attributeValue) {
                    case Constant.OPEN_ALARM:
                        log.info("Open alarm filtered. " + LogAdapter.obj2Str(alarm, false));
                        break;
                    case Constant.RELEASED_ALARM:
                        log.info("Alarm closure filtered. " + LogAdapter.obj2Str(alarm, false));
                        break;
                    default:
                        log.info("Alarm (unknown attributeValue) filtered. " + LogAdapter.obj2Str(alarm, false));
                        break;
                }
                return true;
            }
            else {
                return false;
            }
        }
        catch (IDHelperException ex) {
            log.error("Invalid alarm. " + LogAdapter.obj2Str(alarm,false), ex);
        }
        return true;
    }

    /**
     * two kinds of current alarms should be discarded and return true: <p>
     * 1. no open alarm matched with closure alarm in cache <p>
     * 2. existing in cache already
     *
     * @param alarm T_Alarm
     * @return boolean
     * */
    public static boolean isDiscardedAlarm(T_Alarm alarm) {
        try {
            ICache cache = DBCacheTSFault.getInstance();
            String id = IDHelper.getAlarmCache_ID(alarm);
            /* check whther the alarm exists in current alarm cache, if yes the alarm
             * should be discarded */
            if (cache.containKey(id)) {
                switch (alarm.attributeValue) {
                    case Constant.OPEN_ALARM:
                        log.info("Open alarm discarded. Alarm already exists. " + LogAdapter.obj2Str(alarm, false));
                        break;
                    case Constant.RELEASED_ALARM:
                        log.info("Alarm closure discarded. Alarm closure already exists. " + LogAdapter.obj2Str(alarm, false));
                        break;
                    default:
                        log.info("Alarm (unknown attributeValue) discarded. Alarm already exists. " + LogAdapter.obj2Str(alarm, false));
                        break;
                }
                return true;
            }
            /*
             * check whether the alarm is closure alarm and no matched open alarm if yes the
             * alarm should be discarded
             */
            String openID = IDHelper.getAlarm_ID(alarm) + "_" + Constant.OPEN_ALARM;
            if (!cache.containKey(openID) && (alarm.attributeValue == Constant.RELEASED_ALARM)) {
                log.info("Alarm closure discarded. No open alarm found. " + LogAdapter.obj2Str(alarm,false));
                return true;
            }
            return false;
        }
        catch (IDHelperException ex) {
            log.error("Invalid alarm. " + LogAdapter.obj2Str(alarm,false), ex);
        }
        return true;
    }

    /**
     * verify the past alarm if the release date is invalid (equal to 0)<p>
     * return false else return true
     *
     * @param alarm T_ListPastAlarm
     * @return boolean
     * */
    public static boolean isValidReleaseDate(T_ListPastAlarm alarm) {
        if (alarm.releaseDate > 0L) {
            return true;
        }
        log.info("Past alarm discarded. Invalid releaseDate. " + LogAdapter.obj2Str(alarm,false));
        return false;
    }

    /**
     * invalid value will be filtered and return a new T_Alarm[]
     *
     * @param alarms T_Alarm[]
     * @return T_Alarm[]
     * */
    public static T_Alarm[] filter(T_Alarm[] alarms) {
        int length = alarms.length;
        List list = new ArrayList();

        for (int i = 0; i < length; i++) {
            if (!isFilteredAlarm(alarms[i]) && !isDiscardedAlarm(alarms[i])) {
                list.add(alarms[i]);
            }
        }

        int size = list.size();

        int index = 0;
        T_Alarm[] filteredAlarms = new T_Alarm[size];
        for (Iterator it = list.iterator(); it.hasNext(); ) {
            filteredAlarms[index] = (T_Alarm) it.next();
            index++;
        }

        return filteredAlarms;
    }

    /**
     * filter past alarms to remove past alarms with invalid release dates.
     * return a new T_PastAlarm containing the filtered past alarms.
     *
     * @param alarm T_PastAlarm
     * @return T_PastAlarm
     * */
    public static T_PastAlarm filter(T_PastAlarm alarm) {
        T_ListPastAlarm[] pastAlarms = alarm.listPastAlarm;
        int length = pastAlarms.length;
        List list = new ArrayList();

        for (int i = 0; i < pastAlarms.length; i++) {
            if (isValidReleaseDate(pastAlarms[i])) {
                list.add(pastAlarms[i]);
            }
        }

        int size = list.size();

        int index = 0;
        T_ListPastAlarm[] filteredListPastAlarms = new T_ListPastAlarm[size];
        for (Iterator it = list.iterator(); it.hasNext(); ) {
            filteredListPastAlarms[index] = (T_ListPastAlarm) it.next();
            index++;
        }

        alarm.listPastAlarm = filteredListPastAlarms;
        return alarm;
    }
}