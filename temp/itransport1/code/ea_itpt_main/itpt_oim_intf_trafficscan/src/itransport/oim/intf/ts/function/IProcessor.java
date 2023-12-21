package itransport.oim.intf.ts.function;

import TS2IT.T_Alarm;
import TS2IT.T_FilterStatus;
import TS2IT.T_ListPastAlarm;
import TS2IT.T_PastAlarm;
import TS2IT.T_Speed;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * interface : processor of different kinds of data <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public interface IProcessor {
    /**
     * process current alarm passed in
     *
     * @param alarm T_Alarm
     * @exception Exception
     * */
    void process(T_Alarm alarm) throws Exception;

    /**
     * process current alarm array passed in
     *
     * @param alarms T_Alarm[]
     * @exception Exception
     * */
    void process(T_Alarm[] alarms) throws Exception;

    /**
     * process past alarm array passed in
     *
     * @param alarm T_PastAlarm
     * @exception Exception
     * */
    void process(T_PastAlarm alarm) throws Exception;

    /**
     * process past alarm passed in
     *
     * @param pastAlarm T_ListPastAlarm
     * @exception Exception
     * */
    void process(T_ListPastAlarm pastAlarm) throws Exception;

    /**
     * process past speed passed in
     *
     * @param speed T_Speed
     * @exception Exception
     * */
    void process(T_Speed speed) throws Exception;

    /**
     * process filter status passed in
     *
     * @param filter T_FilterStatus
     * @exception Exception
     * */
    void process(T_FilterStatus filter) throws Exception;
}