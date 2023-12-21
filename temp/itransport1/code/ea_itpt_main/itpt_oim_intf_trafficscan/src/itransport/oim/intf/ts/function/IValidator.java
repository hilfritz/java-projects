package itransport.oim.intf.ts.function;

import TS2IT.T_Alarm;
import TS2IT.T_FilterStatus;
import TS2IT.T_ListPastAlarm;
import TS2IT.T_PastAlarm;
import TS2IT.T_RoadSegment;
import TS2IT.T_Speed;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * interface : validate different kinds of data <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public interface IValidator {
    /**
     * check whether alarm passed in is valid or not
     *
     * @param alarm T_Alarm
     * @return boolean
     * */
    boolean validate(T_Alarm alarm);

    /**
     * check whether alarms passed in is valid or not
     *
     * @param alarms T_PastAlarm
     * @return boolean
     * */
    boolean validate(T_PastAlarm alarms);

    /**
     * check whether filter passed in is valid or not
     *
     * @param filter T_FilterStatus
     * @return boolean
     * */
    boolean validate(T_FilterStatus filter);

    /**
     * check whether speed passed in is valid or not
     *
     * @param speed T_Speed
     * @return boolean
     * */
    boolean validate(T_Speed speed);

    /**
     * check whether road segment passed in is valid or not
     *
     * @param road T_RoadSegment
     * @return boolean
     * */
    boolean validate(T_RoadSegment road);

    /**
     * check whether alarm passed in is valid or not
     *
     * @param alarm T_ListPastAlarm
     * @return boolean
     * */
    boolean validate(T_ListPastAlarm alarm);
}