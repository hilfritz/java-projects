package itransport.oim.intf.ts.function;

import itransport.library.util.StringUtil;
import itransport.oim.intf.ts.util.LogAdapter;

import org.apache.log4j.Logger;

import TS2IT.T_Alarm;
import TS2IT.T_FilterStatus;
import TS2IT.T_ListPastAlarm;
import TS2IT.T_PastAlarm;
import TS2IT.T_RoadSegment;
import TS2IT.T_Speed;

/**
 * <p>Title: Validator</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * Validator: Implementation class for interface IValidator.
 * Validates the data received from TS</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.3
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050920  TMY       Added description for class
 * 1.2        20051111  TMY       Modified range-checking for attributeValue to take into consideration negative short values
 * 1.2        20051111  TMY       Modified range-checking for filterValue to take into consideration negative short values
 * 1.2        20051111  TMY       Modified range-checking for reconstitution to take into consideration negative short values
 * 1.3        20051121  TMY       Skip validation of T_RoadSegment fields (not required to do so, as instructed by LTA)
 */

public class Validator
    implements IValidator {
    private static Logger log = Logger.getLogger(Validator.class);
    /**
     * check whether alarm passed in is valid or not
     *
     * @param alarm T_Alarm
     * @return boolean
     * */
    // [20051111] TMY: Modified range-checking for attributeValue to take into consideration negative short values
    public boolean validate(T_Alarm alarm) {
        try {
            if ((StringUtil.isNullOrEmpty(alarm.classID)) || (alarm.classID.length() != 3)) {
                log.warn("Invalid T_Alarm.classID field. " + LogAdapter.obj2Str(alarm, false));
                return false;
            }
            if ((StringUtil.isNullOrEmpty(alarm.instanceID)) || (alarm.instanceID.length() > 18)) {
                log.warn("Invalid T_Alarm.instanceID field. " + LogAdapter.obj2Str(alarm, false));
                return false;
            }
            if ((StringUtil.isNullOrEmpty(alarm.attributeCode)) || (alarm.attributeCode.length() != 3)) {
                log.warn("Invalid T_Alarm.attributeCode field. " + LogAdapter.obj2Str(alarm, false));
                return false;
            }
            // [20051111] TMY: Modified range-checking for attributeValue to take into consideration negative short values
            if ((alarm.attributeValue < 0) || (alarm.attributeValue > 1)) {
                log.warn("Invalid T_Alarm.attributeValue field. " + LogAdapter.obj2Str(alarm, false));
                return false;
            }

            return true;
        }
        catch (Exception ex) {
            log.error("Validate T_Alarm Error. " + LogAdapter.obj2Str(alarm, false), ex);
            return false;
        }
    }

    /**
     * check whether alarms passed in is valid or not
     *
     * @param alarms T_PastAlarm
     * @return boolean
     * */
    public boolean validate(T_PastAlarm alarms) {
        try {
            if (alarms.listPastAlarm != null) {
                T_ListPastAlarm[] pasts = alarms.listPastAlarm;
                int len = pasts.length;

                for (int i = 0; i < len; i++) {
                    if (!this.validate(pasts[i])) {
                        log.warn("Invalid T_PastAlarm.listPastAlarm[" + i + "] field.");
                        return false; // invalid T_ListPastAlarm content
                    }
                }
                return true;
            }
            else {
                log.warn("Invalid T_PastAlarm.listPastAlarm field. " + LogAdapter.obj2Str(alarms));
                return false; // listPastAlarm is null!
            }
        }
        catch (Exception ex) {
            log.error("Validate T_PastAlarm Error. " + LogAdapter.obj2Str(alarms), ex);
            return false;
        }
    }

    /**
     * check whether alarm passed in is valid or not
     *
     * @param alarm T_ListPastAlarm
     * @return boolean
     * */
    public boolean validate(T_ListPastAlarm alarm) {
        try {
            if ( (StringUtil.isNullOrEmpty(alarm.classID)) || (alarm.classID.length() != 3)) {
                log.warn("Invalid T_ListPastAlarm.classID field. " + LogAdapter.obj2Str(alarm, false));
                return false;
            }
            if ( (StringUtil.isNullOrEmpty(alarm.instanceID)) || (alarm.instanceID.length() > 18)) {
                log.warn("Invalid T_ListPastAlarm.instanceID field. " + LogAdapter.obj2Str(alarm, false));
                return false;
            }
            if ( (StringUtil.isNullOrEmpty(alarm.attributeCode)) ||
                (alarm.attributeCode.length() != 3)) {
                log.warn("Invalid T_ListPastAlarm.attributeCode field. " + LogAdapter.obj2Str(alarm, false));
                return false;
            }

            return true;
        }
        catch (Exception ex) {
            log.error("Validate T_ListPastAlarm Error. " + LogAdapter.obj2Str(alarm, false), ex);
            return false;
        }
    }

    /**
     * check whether filter passed in is valid or not
     *
     * @param filter T_FilterStatus
     * @return boolean
     * */
    // [20051111] TMY: Modified range-checking for filterValue to take into consideration negative short values
    public boolean validate(T_FilterStatus filter) {
        try {
            if ((StringUtil.isNullOrEmpty(filter.classID)) || (filter.classID.length() != 3)) {
                log.warn("Invalid T_FilterStatus.classID field. " + LogAdapter.obj2Str(filter, false));
                return false;
            }
            if ((StringUtil.isNullOrEmpty(filter.instanceID)) || (filter.instanceID.length() > 18)) {
                log.warn("Invalid T_FilterStatus.instanceID field. " + LogAdapter.obj2Str(filter, false));
                return false;
            }
            if ((StringUtil.isNullOrEmpty(filter.attributeCode)) || (filter.attributeCode.length() != 3)) {
                log.warn("Invalid T_FilterStatus.attributeCode field. " + LogAdapter.obj2Str(filter, false));
                return false;
            }
            // [20051111] TMY: Modified range-checking for filterValue to take into consideration negative short values
            if ((filter.filterValue < 0) || (filter.filterValue > 1)) {
                log.warn("Invalid T_FilterStatus.filterValue field. " + LogAdapter.obj2Str(filter, false));
                return false;
            }
            return true;
        }
        catch (Exception ex) {
            log.error("Validate T_FilterStatus Error. " + LogAdapter.obj2Str(filter, false), ex);
            return false;
        }
    }

    /**
     * check whether speed passed in is valid or not
     *
     * @param speed T_Speed
     * @return boolean
     * */
    // [20051121] TMY: Skip validation of T_RoadSegment fields (not required to do so, as instructed by LTA)
    public boolean validate(T_Speed speed) {
        try {
            if ((speed.currentPacket > Integer.MAX_VALUE) || (speed.currentPacket < 0)) {
                log.warn("Invalid T_Speed.currentPacket field. " + LogAdapter.obj2Str(speed));
                return false;
            }
            if ((speed.totalPacket > Integer.MAX_VALUE) || (speed.totalPacket < 0)) {
                log.warn("Invalid T_Speed.totalPacket field. " + LogAdapter.obj2Str(speed));
                return false;
            }
            if ((speed.roadSegmentNumber > 999999) || (speed.roadSegmentNumber < 0)) {
                log.warn("Invalid T_Speed.roadSegmentNumber field. " + LogAdapter.obj2Str(speed));
                return false;
            }
            if (speed.roadSegment == null) {
                log.warn("Invalid T_Speed.roadSegment field. " + LogAdapter.obj2Str(speed));
                return false;
            }

            // [20051121] TMY: Skip validation of T_RoadSegment fields
            /*
            T_RoadSegment[] roads = speed.roadSegment;
            int len = roads.length;
            for (int i=0; i<len; i++) {
                if (!this.validate(roads[i])) {
                    log.warn("Invalid T_Speed.roadSegment[" + i + "] field.");
                    return false;
                }
            }
            */
            return true;
        }
        catch (Exception ex) {
            log.error("Validate T_Speed Error. " + LogAdapter.obj2Str(speed), ex);
            return false;
        }
    }

    /**
     * check whether road segment passed in is valid or not
     *
     * @param road T_RoadSegment
     * @return boolean
     * */
    // [20051111] TMY: Modified range-checking for reconstitution to take into consideration negative short values
    public boolean validate(T_RoadSegment road) {
        try {
            if ((road.linkID > 999999999) || (road.linkID < 0)) {
                log.warn("Invalid T_RoadSegment.linkID field. " + LogAdapter.obj2Str(road, false));
                return false;
            }
            if ((road.sampleSize > 999999999) || (road.sampleSize < 0)) {
                log.warn("Invalid T_RoadSegment.sampleSize field. " + LogAdapter.obj2Str(road, false));
                return false;
            }
            // [20051111] TMY: Modified range-checking for reconstitution to take into consideration negative short values
            if ((road.reconstitution < 0) || (road.reconstitution > 1)) {
                log.warn("Invalid T_RoadSegment.reconstitution field. " + LogAdapter.obj2Str(road, false));
                return false;
            }

            return true;
        }
        catch (Exception ex) {
            log.error("Validate T_RoadSegment Error. " + LogAdapter.obj2Str(road, false), ex);
            return false;
        }
    }
}