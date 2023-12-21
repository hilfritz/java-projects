package itransport.oim.intf.ts.sql.history;

import java.sql.SQLException;
import java.util.List;

import TS2IT.T_ListPastAlarm;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * interface : interact with table HIST_TS_FAULT <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public interface IDAOHistTSFault {

    /**
     * insert single record into database
     *
     * @param alarm T_ListPastAlarm
     * @exception SQLException
     * */
    void insert(T_ListPastAlarm alarm) throws SQLException;

    /**
     * batch insert records into database
     *
     *
     * @param alarms T_ListPastAlarm[]
     * @exception SQLException
     * */
    void insert(T_ListPastAlarm[] alarms) throws SQLException;

    /**
     * batch insert records into database, the items of List are T_ListPastAlarm[] <p>
     * treat every T_ListPastAlarm[] object as a batch
     *
     * @param list List
     * @exception SQLException
     * */
    void insert(List list) throws SQLException;

    /**
     * update single records based on the T_ListPastAlarm object and primary key alarmID <p>
     * passed in
     *
     * @param alarm T_ListPastAlarm
     * @param alarmID String
     * @exception SQLException
     * */
    void update(T_ListPastAlarm alarm, String alarmID) throws SQLException;

    /**
     * update records based on the T_ListPastAlarm[] and String[] passed in
     *
     * @param alarms T_ListPastAlarm[]
     * @param alarmIDs String[]
     * @exception SQLException
     * */
    void update(T_ListPastAlarm[] alarms, String[] alarmIDs) throws SQLException;

    /**
     * if the records passed in exist in the hist database then update, else insert<p>
     *
     * @param alarms T_ListPastAlarm[]
     * @exception SQLException
     * */
    void merge(T_ListPastAlarm[] alarms) throws SQLException;

    /**
     * truncate table dbo.TEMP_HIST_TS_FAULT
     *
     * @exception SQLException
     * */
    void truncateTemp() throws SQLException;

    /**
     * check whether the T_ListPastAlarm exist
     *
     * @param alarm T_ListPastAlarm
     * @return boolean
     * */
    boolean isExist(T_ListPastAlarm alarm);
}