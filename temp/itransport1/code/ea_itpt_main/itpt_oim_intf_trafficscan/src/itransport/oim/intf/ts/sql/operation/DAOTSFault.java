package itransport.oim.intf.ts.sql.operation;

import itransport.library.util.StringUtil;
import itransport.oim.intf.ts.util.IDHelper;
import itransport.oim.intf.ts.util.LogAdapter;
import itransport.utils.DB_Connection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import TS2IT.T_Alarm;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * concrete object to implement ITSFaultDAO <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class DAOTSFault implements IDAOTSFault {
    private static Logger log = Logger.getLogger(DAOTSFault.class);

    private final static String INSERT_SQL_STATEMENT =
        "INSERT INTO dbo.TS_FAULT(ALARM_ID, EQUIP_ID, DATE_TIME, REPT_TIME, ALARM_TYPE, ALARM_STATUS) " +
        "VALUES(?,?,?,?,?,?)";
    private final static String UPDATE_SQL_STATEMENT =
        "UPDATE dbo.TS_FAULT SET ALARM_ID = ?, EQUIP_ID = ?, DATE_TIME = ?, REPT_TIME = ?, " +
        "ALARM_TYPE = ?, ALARM_STATUS = ? WHERE ALARM_ID = ? ";
    private final static String DELETE_SQL_STATEMENT =
        "DELETE FROM dbo.TS_FAULT WHERE ALARM_ID LIKE ?";
    //modified by Wang Dongyun
    //private final static String TRUNCATE_SQL_STATEMENT = "TRUNCATE TABLE dbo.TS_FAULT";
    private final static String TRUNCATE_SQL_STATEMENT = "DELETE FROM dbo.TS_FAULT";

    private final static String QUERY_ALL_SQL_STATEMENT =
        "SELECT * FROM dbo.TS_FAULT ORDER BY DATE_TIME";

    /**
     * insert single record into database
     *
     * @param alarm T_Alarm object to contain the record
     * @exception SQLException
     * */
    public void insert(T_Alarm alarm) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getOperationConnection(false);
            pstmt = conn.prepareStatement(INSERT_SQL_STATEMENT);

            this.prepare(alarm, pstmt);
            int inserted = pstmt.executeUpdate();
            //DBUtil.commit(conn);
            conn.commit();
        }
        catch (Exception ex) {
            log.error("Insert T_Alarm Error. " +
                                      LogAdapter.obj2Str(alarm, false), ex);
            try {
                conn.rollback(); 
            }
            catch(Exception me) {
                log.error("Rollback T_Alarm Error. " +
                                      LogAdapter.obj2Str(alarm, false), me);
            }
             throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * update one record based on the alarm object and alarm id passed in.
     *
     * @param alarmID String
     * @param alarm T_Alarm
     * @exception SQLException
     * */
    public void update(T_Alarm alarm, String alarmID) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getOperationConnection(false);
            pstmt = conn.prepareStatement(UPDATE_SQL_STATEMENT);

            this.prepare(alarm, pstmt);
            int updated = pstmt.executeUpdate();
            //DBUtil.commit(conn);
            conn.commit();
        }
        catch (Exception ex) {
            log.error("Update T_Alarm based on alarmID " + alarmID +
                                      " Error. " + LogAdapter.obj2Str(alarm, false), ex);
            try {
                conn.rollback(); 
            }
            catch(Exception me) {
                log.error("Rollback T_Alarm based on alarmID " + alarmID +
                                      " Error. " + LogAdapter.obj2Str(alarm, false), me);
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * batch update records based on the T_Alarm[] and String[] alarm id <p>
     * passed in.
     *
     * @param alarms T_Alarm[]
     * @param alarmIDs String[]
     * @exception SQLException
     * */
    public void update(T_Alarm[] alarms, String[] alarmIDs) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getOperationConnection(false);
            pstmt = conn.prepareStatement(UPDATE_SQL_STATEMENT);
            int index = alarms.length;

            for (int i = 0; i < index; i++) {
                this.prepare(alarms[i], pstmt, alarmIDs[i]);
                //pstmt.addBatch();
                pstmt.executeUpdate();
            }
            //pstmt.executeBatch();
            //DBUtil.commit(conn);
            conn.commit();
        }
        catch (Exception ex) {
            log.error("Update T_Alarm[] Error. alarmIDs: " +
                                      LogAdapter.obj2Str(alarmIDs, false) + "\n" +
                                      LogAdapter.obj2Str(alarms, false), ex);
            try {
                conn.rollback();
            }
            catch(Exception me) {
                log.error("Rollback T_Alarm[] Error. alarmIDs: " +
                                      LogAdapter.obj2Str(alarmIDs, false) + "\n" +
                                      LogAdapter.obj2Str(alarms, false), me);
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * batch insert into database based on the T_Alarm[] passed in
     *
     * @param alarms T_Alarm[]
     * @exception SQLException
     * */
    public void insert(T_Alarm[] alarms) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getOperationConnection(false);
            pstmt = conn.prepareStatement(INSERT_SQL_STATEMENT);

            int index = alarms.length;
            for (int i = 0; i < index; i++) {
                this.prepare(alarms[i], pstmt);
                //pstmt.addBatch();
                pstmt.executeUpdate();
            }
            //pstmt.executeBatch();
            //DBUtil.commit(conn);
            conn.commit();
        }
        catch (Exception ex) {
            log.error("Insert T_Alarm[] Error. " + LogAdapter.obj2Str(alarms, false), ex);
            try {
                conn.rollback();
            }
            catch(Exception me) {
                log.error("Rollback T_Alarm[] Error. " + LogAdapter.obj2Str(alarms, false), me); 
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * batch insert into database, all elements in the List are T_Alarm[]
     *
     * @param list List
     * @exception SQLException
     * */
    public void insert(List list) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getOperationConnection(false);
            pstmt = conn.prepareStatement(INSERT_SQL_STATEMENT);
            int innerLooper = 0;
            T_Alarm[] alarms = null;

            for (Iterator iterator = list.iterator(); iterator.hasNext(); ) {
                alarms = (T_Alarm[]) iterator.next();
                innerLooper = alarms.length;
                for (int i = 0; i < innerLooper; i++) {
                    this.prepare(alarms[i], pstmt);
                    //pstmt.addBatch();
                    pstmt.executeUpdate();
                }
                //pstmt.executeBatch();
            }
            //DBUtil.commit(conn);
            conn.commit();
        }
        catch (Exception ex) {
            log.error("Insert T_Alarm[] list Error. " + LogAdapter.obj2Str(list), ex);
            try {
                conn.rollback();
            }
            catch(Exception me) {
                log.error("Rollback T_Alarm[] list Error. " + LogAdapter.obj2Str(list), me); 
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * delete one record from database based on the alarm id passed in
     *
     * @param alarmID String
     * @exception SQLException
     * */
    public void delete(String alarmID) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getOperationConnection(false);
            pstmt = conn.prepareStatement(DELETE_SQL_STATEMENT);
            alarmID = alarmID + "%";
            pstmt.setString(1, alarmID);
            pstmt.executeUpdate();
            //DBUtil.commit(conn);
            conn.commit();
        }
        catch (Exception ex) {
            log.error("Delete alarm Error. alarmID: " + alarmID, ex);
            try {
                conn.rollback();
            }
            catch(Exception me) {
                log.error("Rollback Delete alarm Error. alarmID: " + alarmID, me);    
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * delete records from database
     *
     * @param alarmIDs String[]
     * @exception SQLException
     * */
    public void delete(String[] alarmIDs) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getOperationConnection(false);
            pstmt = conn.prepareStatement(DELETE_SQL_STATEMENT);
            int index = alarmIDs.length;

            for (int i = 0; i < index; i++) {
                pstmt.setString(1, alarmIDs[i]);
                //pstmt.addBatch();
                pstmt.executeUpdate();
            }
            //pstmt.executeBatch();
            //DBUtil.commit(conn);
            conn.commit();
        }
        catch (Exception ex) {
            log.error("Delete alarms Error. alarmIDs: " + LogAdapter.obj2Str(alarmIDs, false), ex);
            try {
               conn.rollback();
            }
            catch(Exception me) {
                log.error("Rollback Delete alarms Error. alarmIDs: " + LogAdapter.obj2Str(alarmIDs, false), me);
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * truncate table dbo.TS_FAULT
     *
     * @exception SQLException
     * */
    public void truncate() throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getOperationConnection(false);
            pstmt = conn.prepareStatement(TRUNCATE_SQL_STATEMENT);
            pstmt.executeUpdate();
            //DBUtil.commit(conn);
            conn.commit();
        }
        catch (Exception ex) {
            log.error("Truncate Error.", ex);
            try {
                conn.rollback();
            }
            catch(Exception me) {
                log.error("Rollback Truncate Error.", me);
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * select all current alarm from database
     *
     * @return Map
     * @exception SQLException
     * */
    public Map listAll() throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        ResultSet rs = null;
        Map map = new HashMap();
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection();
            conn = DB_Connection.getOperationConnection(false);
            pstmt = conn.prepareStatement(QUERY_ALL_SQL_STATEMENT);
            rs = pstmt.executeQuery();

            String[] ids = null;
            String classID = null;
            String instanceID = null;
            String attibuteCode = null;
            String equip_id = null;
            String alarm_id = null;

            long sendingDate = 0L;
            long triggeringDate = 0L;
            int index = 0;

            while (rs.next()) {
                alarm_id = rs.getString("ALARM_ID");
                equip_id = rs.getString("EQUIP_ID");
                ids = this.split(equip_id);
                index = ids.length;
                classID = ids[0];
                for (int i = 1; i < index; i++) {
                    if (i == 1) {
                        instanceID = ids[i];
                    }
                    else {
                        instanceID += "_" + ids[i];
                    }
                }
                attibuteCode = rs.getString("ALARM_TYPE");
                sendingDate = rs.getTimestamp("REPT_TIME").getTime();
                triggeringDate = rs.getTimestamp("DATE_TIME").getTime();
                T_Alarm alarm = new T_Alarm(sendingDate, triggeringDate,
                                            classID, instanceID,
                                            attibuteCode, rs.getShort("ALARM_STATUS"));

                alarm_id += "_" + alarm.attributeValue;
                map.put(alarm_id, alarm);
            }
        }
        catch (Exception ex) {
            log.error("Query all Error.", ex);
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt, rs);
        }
        return map;
    }

    /**
     * split the string and return a String[]
     *
     * @param id String
     * @return String[]
     * */
    private String[] split(String id) {
        return StringUtil.split(id, "_");
    }

    /**
     * prepare PreparedStatement based on the alarm and pstmt passed in for insertion
     *
     * @param alarm T_Alarm
     * @param pstmt PreparedStatement
     * @exception Exception
     * */
    private void prepare(T_Alarm alarm, PreparedStatement pstmt) throws Exception {
        pstmt.setString(1, IDHelper.getAlarm_ID(alarm));
        pstmt.setString(2, IDHelper.getEquip_ID(alarm));
        pstmt.setTimestamp(3, new Timestamp(alarm.triggeringDate));
        pstmt.setTimestamp(4, new Timestamp(alarm.sendingDate));
        pstmt.setString(5, alarm.attributeCode);
        pstmt.setShort(6, alarm.attributeValue);
    }

    /**
     * prepare PreparedStatement based on the pstmt, alarm and alarm id passed in for update
     *
     * @param pstmt PreparedStatement
     * @param alarm T_Alarm
     * @param alarmID String
     * @exception Exception
     * */
    private void prepare(T_Alarm alarm, PreparedStatement pstmt, String alarmID) throws Exception {
        prepare(alarm, pstmt);
        pstmt.setString(7, alarmID);
    }
}