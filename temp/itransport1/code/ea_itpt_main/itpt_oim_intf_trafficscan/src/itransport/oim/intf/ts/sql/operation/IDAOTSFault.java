package itransport.oim.intf.ts.sql.operation;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import TS2IT.T_Alarm;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * interface : interact with TS_Fault <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public interface IDAOTSFault {
    /**
     * insert single record into database
     *
     * @param alarm T_Alarm object to contain the record
     * @exception SQLException
     * */
    void insert(T_Alarm alarm) throws SQLException;

    /**
     * update one record based on the alarm object and alarm id passed in.
     *
     * @param alarmID String
     * @param alarm T_Alarm
     * @exception SQLException
     * */
    void update(T_Alarm alarm, String alarmID) throws SQLException;

    /**
     * update records based on the T_Alarm[] and String[] alarm id <p>
     * passed in.
     *
     * @param alarms T_Alarm[]
     * @param alarmIDs String[]
     * @exception SQLException
     * */
    void update(T_Alarm[] alarms, String[] alarmIDs) throws SQLException;

    /**
     * batch insert into database based on the T_Alarm[] passed in
     *
     * @param alarms T_Alarm[]
     * @exception SQLException
     * */
    void insert(T_Alarm[] alarms) throws SQLException;

    /**
     * batch insert into database, all elements in the List are T_Alarm[]
     *
     * @param list List
     * @exception SQLException
     * */
    void insert(List list) throws SQLException;

    /**
     * delete one record from database based on the alarm id passed in
     *
     * @param alarmID String
     * @exception SQLException
     * */
    void delete(String alarmID) throws SQLException;

    /**
     * delete records from database
     *
     * @param alarmIDs String[]
     * @exception SQLException
     * */
    void delete(String[] alarmIDs) throws SQLException;

    /**
     * truncate table dbo.TS_FAULT
     *
     * @exception SQLException
     * */
    void truncate() throws SQLException;

    /**
     * select all current alarm from database
     *
     * @return Map
     * @exception SQLException
     * */
    Map listAll() throws SQLException;
}
