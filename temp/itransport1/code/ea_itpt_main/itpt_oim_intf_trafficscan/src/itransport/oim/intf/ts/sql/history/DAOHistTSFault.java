package itransport.oim.intf.ts.sql.history;

import itransport.library.util.DateUtil;
import itransport.oim.intf.ts.util.IDHelper;
import itransport.oim.intf.ts.util.LogAdapter;
import itransport.utils.DB_Connection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;

import TS2IT.T_ListPastAlarm;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * concrete object to implement interface IHistTSFaultDAO <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class DAOHistTSFault implements IDAOHistTSFault {
    private static Logger log = Logger.getLogger(DAOHistTSFault.class);

    private final static String INSERT_SQL_STATEMENT =
        "INSERT INTO dbo.HIST_TS_FAULT(ALARM_ID, EQUIP_ID, DATE_TIME, END_TIME, ALARM_TYPE) " +
        "VALUES(?,?,?,?,?)";
    private final static String UPDATE_SQL_STATEMENT =
        "UPDATE dbo.HIST_TS_FAULT SET EQUIP_ID = ?, DATE_TIME = ?, " +
        "END_TIME = ?, ALARM_TYPE = ? WHERE ALARM_ID = ?";
    private final static String DELETE_SQL_STATEMENT =
        "DELETE FROM dbo.HIST_TS_FAULT WHERE ALARM_ID = ?";

    private final static String TEMP_INSERT_SQL_STATEMENT =
        "INSERT INTO dbo.TEMP_HIST_TS_FAULT(ALARM_ID, EQUIP_ID, DATE_TIME, END_TIME, ALARM_TYPE) " +
        "VALUES(?,?,?,?,?)";

    /*private final static String MERGE_SQL_STATEMENT  =
        "MERGE INTO dbo.HIST_TS_FAULT HIST USING (SELECT * FROM dbo.TEMP_HIST_TS_FAULT " +
        ") TEMP ON (HIST.PARAM_ID = TEMP.PARAM_ID) WHEN MATCHED THEN UPDATE " +
        "SET HIST.PARAM_VALUE = TEMP.PARAM_VALUE, HIST.DATE_TIME = TEMP.DATE_TIME, HIST.UPDATE_BY = TEMP.UPDATED_BY " +
         "WHEN NOT MATCHED THEN INSERT (HIST.PARAM_ID, HIST.PARAM_VALUE, HIST.DATE_TIME, HIST.UPDATED_BY) " +
        "VALUES (TEMP.PARAM_ID, TEMP.PARAM_VALUE, TEMP.DATE_TIME, TEMP.UPDATED_BY);";*/
    private final static String MERGE_SQL_STATEMENT =
        "MERGE INTO dbo.HIST_TS_FAULT HIST USING (SELECT * FROM dbo.TEMP_HIST_TS_FAULT " +
        ") TEMP ON (HIST.ALARM_ID = TEMP.ALARM_ID) WHEN MATCHED THEN UPDATE SET " +
        " HIST.EQUIP_ID = TEMP.EQUIP_ID, HIST.DATE_TIME = TEMP.DATE_TIME, HIST.END_TIME = TEMP.END_TIME, " +
        " HIST.ALARM_TYPE = TEMP.ALARM_TYPE WHEN NOT MATCHED THEN INSERT (HIST.ALARM_ID, " +
        " HIST.EQUIP_ID, HIST.DATE_TIME, HIST.END_TIME, HIST.ALARM_TYPE) " +
        "VALUES (TEMP.ALARM_ID, TEMP.EQUIP_ID, TEMP.DATE_TIME, TEMP.END_TIME, TEMP.ALARM_TYPE)";

    //private final static String TRUNCATE_TEMP_SQL_STATEMENT =
    //    "TRUNCATE TABLE dbo.TEMP_HIST_TS_FAULT";
    private final static String TRUNCATE_TEMP_SQL_STATEMENT =
        "DELETE FROM dbo.TEMP_HIST_TS_FAULT";

    private final static String QUERY_SQL_STATEMENT =
        "SELECT ALARM_ID FROM dbo.HIST_TS_FAULT WHERE ALARM_ID = ? AND END_TIME = TO_DATE(?,'MM/DD/YYYY HH24:MI:SS')";

    /**
     * insert single record into database
     *
     * @param alarm T_ListPastAlarm
     * @exception SQLException
     * */
    public void insert(T_ListPastAlarm alarm) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getHistoryConnection(false);
            pstmt = conn.prepareStatement(INSERT_SQL_STATEMENT);
            this.prepare(alarm, pstmt);
            int inserted = pstmt.executeUpdate();
            //DBUtil.commit(conn);
            conn.commit();
        }
        catch (Exception ex) {
          log.error("Insert T_ListPastAlarm Error. " +
                                    LogAdapter.obj2Str(alarm, false), ex);
          try
          {
              conn.rollback();
          }
          catch(Exception me)
          {     
              log.error("Rollback T_ListPastAlarm Error. " +
                                    LogAdapter.obj2Str(alarm, false), me); 
          }
          throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * batch insert records into database
     *
     * @param alarms T_ListPastAlarm[]
     * @exception SQLException
     * */
    public void insert(T_ListPastAlarm[] alarms) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getHistoryConnection(false);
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
            log.error("Insert T_ListPastAlarm[] Error. " +
                                      LogAdapter.obj2Str(alarms, false), ex);
            try
            {
                conn.rollback();   
            }
            catch(Exception me)
            { 
                log.error("Rollback T_ListPastAlarm[] Error. " +
                                      LogAdapter.obj2Str(alarms, false), me);  
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * batch insert records into database, the items of List are T_ListPastAlarm[]
     *
     * @param list List
     * @exception SQLException
     * */
    public void insert(List list) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        T_ListPastAlarm[] alarms = null;
        int innerLoop = 0;
        try {
            //added by Wang Dongyun
            conn = DB_Connection.getHistoryConnection(false);
            pstmt = conn.prepareStatement(INSERT_SQL_STATEMENT);

            for (Iterator iterator = list.iterator(); iterator.hasNext(); ) {
                alarms = (T_ListPastAlarm[]) iterator.next();
                innerLoop = alarms.length;

                for (int i = 0; i < innerLoop; i++) {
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
            log.error("Insert T_ListPastAlarm[] list Error. " +
                                      LogAdapter.obj2Str(list), ex);
            try {
                conn.rollback();
            }
            catch(Exception me) { 
                log.error("Rollback T_ListPastAlarm[] list Error. " +
                                      LogAdapter.obj2Str(list), me);  
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * update single records based on the T_ListPastAlarm object and primary key alarmID <p>
     * passed in
     *
     * @param alarm T_ListPastAlarm
     * @param alarmID String
     * @exception SQLException
     * */
    public void update(T_ListPastAlarm alarm, String alarmID) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getHistoryConnection(false);
            pstmt = conn.prepareStatement(UPDATE_SQL_STATEMENT);
            this.prepare(alarm, pstmt, alarmID);
            int updated = pstmt.executeUpdate();
            //DBUtil.commit(conn);
            conn.commit();
        }
        catch (Exception ex) {
            log.error("Update T_ListPastAlarm based on alarmID " +
                                      alarmID + " Error. " + LogAdapter.obj2Str(alarm, false), ex);
            try {
                conn.rollback();
            }
            catch(Exception me) {    
                log.error("Rollback T_ListPastAlarm based on alarmID " +
                                      alarmID + " Error. " + LogAdapter.obj2Str(alarm, false), me);
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * update records based on the T_ListPastAlarm[] and String[] passed in
     *
     * @param alarms T_ListPastAlarm[]
     * @param alarmIDs String[]
     * @exception SQLException
     * */
    public void update(T_ListPastAlarm[] alarms, String[] alarmIDs) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getHistoryConnection(false);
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
            log.error("Update T_ListPastAlarm[] Error. alarmIDs: " +
                                      LogAdapter.obj2Str(alarmIDs, false) + "\n" +
                                      LogAdapter.obj2Str(alarms, false), ex);
            try {
                conn.rollback();   
            }
            catch(Exception me) {
                log.error("Rollback T_ListPastAlarm[] Error. alarmIDs: " +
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
     * if the records passed in does't exist in the hist database then insert<p>
     *
     * @param alarms T_ListPastAlarm[]
     * @exception SQLException
     * */
    public void merge(T_ListPastAlarm[] alarms) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            /**
             * step 1: clear the temp table
             * */
            this.truncateTemp();
            /**
             * step 2: insert into temp table
             * */
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getHistoryConnection(false);
            pstmt = conn.prepareStatement(TEMP_INSERT_SQL_STATEMENT);
            int index = alarms.length;
            for (int i = 0; i < index; i++) {
                this.prepare(alarms[i], pstmt);
                //modified by Wang Dongyun
                //pstmt.addBatch();
                pstmt.executeUpdate();
            }
            //modified by Wang Dongyun
            //pstmt.executeBatch();
            pstmt.close();

            /**
             * step 3: merge into DBO.HIST_TS_FAULT
             * */
            pstmt = conn.prepareStatement(MERGE_SQL_STATEMENT);
            //modified by Wang Dongyun
            //pstmt.executeBatch();
            //DBUtil.commit(conn);
            pstmt.executeUpdate();
            conn.commit();
        }
        catch (Exception ex) {
            //modified by Wang Dongyun
            log.error("Merge T_ListPastAlarm[] Error. " +
                    LogAdapter.obj2Str(alarms, false), ex);
            try {
                conn.rollback(); 
            }
            catch(Exception me) {
                log.error("Rollback Merge T_ListPastAlarm[] Error. " +
                                      LogAdapter.obj2Str(alarms, false), me);  
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * check whether the T_ListPastAlarm exist
     *
     * @param alarm T_ListPastAlarm
     * @return boolean
     * */
    public boolean isExist(T_ListPastAlarm alarm) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        boolean flag = false; //added by Wang Dongyun
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(true);
            conn = DB_Connection.getHistoryConnection(true);
            pstmt = conn.prepareStatement(QUERY_SQL_STATEMENT);
            pstmt.setString(1, IDHelper.getPastAlarm_ID(alarm));
            pstmt.setString(2, DateUtil.format(new java.util.Date(alarm.releaseDate), 
                "MM/dd/yyyy HH:mm:ss"));
            rs = pstmt.executeQuery();
            if (rs.next()) {
                //return true;
                flag = true;
            }
        }
        catch (Exception ex) {
            log.error("Query T_ListPastAlarm Error. " + LogAdapter.obj2Str(alarm, false), ex);
        }
        finally {
            DB_Connection.close(conn, pstmt, rs);
        }
        //return false;
        return flag;
    }

    /**
     * prepare PreparedStatement based on the alarm and pstmt passed in <p>
     *
     * @param alarm T_ListPastAlarm
     * @param pstmt PreparedStatement
     * @exception Exception
     * */
    private void prepare(T_ListPastAlarm alarm, PreparedStatement pstmt) throws Exception {
        pstmt.setString(1, IDHelper.getPastAlarm_ID(alarm));
        pstmt.setString(2, IDHelper.getPastEquip_ID(alarm));
        pstmt.setTimestamp(3, new Timestamp(alarm.detectionDate));
        pstmt.setTimestamp(4, new Timestamp(alarm.releaseDate));
        pstmt.setString(5, alarm.attributeCode);
    }

    /**
     * prepare PreparedStatement based on alarm, pstmt and alarmID passed in <p>
     *
     * @param alarm T_ListPastAlarm
     * @param pstmt PreparedStatement
     * @param alarmID String
     * @exception Exception
     * */
    private void prepare(T_ListPastAlarm alarm, PreparedStatement pstmt, String alarmID) throws
        Exception {
        pstmt.setString(1, IDHelper.getPastEquip_ID(alarm));
        pstmt.setTimestamp(2, new Timestamp(alarm.detectionDate));
        pstmt.setTimestamp(3, new Timestamp(alarm.releaseDate));
        pstmt.setString(4, alarm.attributeCode);
        pstmt.setString(5, alarmID);
    }

    /**
     * truncate table dbo.TEMP_HIST_TS_FAULT
     *
     * @exception SQLException
     * */
    public void truncateTemp() throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getHistoryConnection(false);
            pstmt = conn.prepareStatement(TRUNCATE_TEMP_SQL_STATEMENT);
            pstmt.executeUpdate();
            //DBUtil.commit(conn);
            conn.commit();
        }
        catch (Exception ex) {
            log.debug("TruncateTemp Error.", ex);
            try {      
                conn.rollback();   
            }
            catch(Exception me) {
                log.debug("Rollback TruncateTemp Error.", me);   
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }
}