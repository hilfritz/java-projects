package itransport.oim.intf.ts.function;

import TS2IT.T_Alarm;
import TS2IT.T_PastAlarm;
import TS2IT.T_Speed;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * interface : receiver of different kinds of data <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public interface IReceiver {

    /**
     * receive current Alarm information. <p>
     * save it into CurrentAlarmCache and database
     *
     * @param alarm T_Alarm
     * @exception Exception
     * */
    void receive(T_Alarm alarm) throws Exception;

    /**
     * receive current Alarm information. <p>
     * save it into CurrentAlarmCache and database
     *
     * @param alarms T_Alarm[]
     * @exception Exception
     * */
    void receive(T_Alarm[] alarms) throws Exception;

    /**
     * receive past alarm information
     *
     * @param pastAlarm T_PastAlarm
     * @exception Exception
     * */
    void receive(T_PastAlarm pastAlarm) throws Exception;

    /**
     * receive past speed information
     *
     * @param speed T_Speed
     * @exception Exception
     * */
    void receive(T_Speed speed) throws Exception;
}