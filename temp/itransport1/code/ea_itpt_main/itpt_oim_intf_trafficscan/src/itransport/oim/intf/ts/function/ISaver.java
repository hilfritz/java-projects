package itransport.oim.intf.ts.function;

import java.sql.SQLException;

import TS2IT.T_Alarm;
import TS2IT.T_FilterStatus;
import TS2IT.T_ListPastAlarm;
import TS2IT.T_PastAlarm;
import TS2IT.T_Speed;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * interface : database operation for different kinds of data <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public interface ISaver {
    /**
     * save current alarm passed in into database
     *
     * @param alarm T_Alarm
     * @exception SQLException
     * */
    void save(T_Alarm alarm) throws SQLException;

    /**
     * save current alarm array passed in into database
     *
     * @param alarms T_Alarm[]
     * @exception SQLException
     * */
    void save(T_Alarm[] alarms) throws SQLException;

    /**
     * save past alarm array passed in into database
     *
     * @param alarm T_PastAlarm
     * @exception SQLException
     * */

    void save(T_PastAlarm alarm) throws SQLException;

    /**
     * save past alarm passed in into database
     *
     * @param pastAlarm T_ListPastAlarm
     * @exception SQLException
     * */
    void save(T_ListPastAlarm pastAlarm) throws SQLException;

    /**
     * save past speed passed in into database
     *
     * @param speed T_Speed
     * @exception SQLException
     * */
    void save(T_Speed speed) throws SQLException;

    /**
     * save filter status passed in into database
     *
     * @param filter T_FilterStatus
     * @exception SQLException
     * */
    void save(T_FilterStatus filter) throws SQLException;
}