package itransport.oim.intf.ts.sql.operation;

import itransport.oim.intf.ts.sql.operation.entity.FilterConfig;
import itransport.oim.intf.ts.sql.operation.entity.FilterStatus;
import itransport.oim.intf.ts.util.IDHelper;
import itransport.oim.intf.ts.util.LogAdapter;
import itransport.utils.DB_Connection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import TS2IT.T_FilterStatus;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * concrete object to implement ITSIFilterConfigDAO <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class DAOTSIFilterConfig implements IDAOTSIFilterConfig {
    private static Logger log = Logger.getLogger(DAOTSIFilterConfig.class);

    private final static String INSERT_SQL_STATEMENT =
        "INSERT INTO dbo.TSI_FILTERCONFIG(PARAM_ID, PARAM_VALUE, DATE_TIME, UPDATED_BY) " +
        "VALUES(?,?,?,?)";

    private final static String UPDATE_SQL_STATEMENT =
        "UPDATE dbo.TSI_FILTERCONFIG SET PARAM_VALUE = ?, DATE_TIME = ?, " +
        "UPDATED_BY = ? WHERE PARAM_ID = ?";

    private final static String DELETE_SQL_STATEMENT =
        "DELETE FROM dbo.TSI_FILTERCONFIG WHERE PARAM_ID = ?";

    private final static String QUERY_SQL_STATEMENT =
        "SELECT PARAM_ID FROM dbo.TSI_FILTERCONFIG WHERE PARAM_ID = ?";

    //modified by Wang Dongyun
    //seems no use
    /*
    private final static String MERGE_SQL_STATEMENT =
        "MERGE INTO dbo.TSI_FILTERCONFIG O  USING (SELECT * FROM dbo.TEMP_TSI_FILTERCONFIG " +
        "WHERE PARAM_ID = ?) N ON (O.PARAM_ID = N.PARAM_ID) WHEN MATCHED THEN UPDATE " +
        "SET O.PARAM_VALUE = N.PARAM_VALUE, O.DATE_TIME = N.DATE_TIME, O.UPDATE_BY = N.UPDATED_BY " +
        "WHEN NOT MATCHED THEN INSERT (O.PARAM_VALUE, O.DATE_TIME, O.UPDATED_BY) " +
        "VALUES (N.PARAM_VALUE, N.DATE_TIME, N.UPDATED_BY);";
     */

    /*retrieve all param_ids need to be filtered*/
    private final static String QUERY_ALL_FILTERED_SQL_STATEMENT =
        "SELECT PARAM_ID FROM dbo.TSI_FILTERCONFIG WHERE PARAM_VALUE = 1 ORDER BY PARAM_ID";

    private final static String QUERY_CRITERIA_SQL_STATEMENT =
        "SELECT * FROM dbo.TSI_FILTERCONFIG WHERE PARAM_ID LIKE ? ORDER BY PARAM_ID";

    private final static String QUERY_ALL_SQL_STATEMENT = "SELECT * FROM dbo.TSI_FILTERCONFIG";

    /**
     * insert one record into database
     *
     * @param config FilterConfig object to contain the record
     * @exception SQLException
     * */
    public void insert(FilterConfig config) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getOperationConnection(false);
            pstmt = conn.prepareStatement(INSERT_SQL_STATEMENT);
            this.prepare(pstmt, config);
            int inserted = pstmt.executeUpdate();
            //DBUtil.commit(conn);
            conn.commit();
        }
        catch (Exception ex) {
            log.error("Insert FilterConfig Error. UpdatedBy: " + config.getUpdatedBy() + " " + LogAdapter.obj2Str(config.getFilterStatus(), false), ex);
            try {
                DB_Connection.rollback(conn);
            }
            catch(Exception me) {
                log.error("Rollback FilterConfig Error. UpdatedBy: " +
                                      config.getUpdatedBy() + " " +
                                      LogAdapter.obj2Str(config.getFilterStatus(), false), me);  
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * update one record based on the filter object and param id passed in.
     *
     * @param paramID String
     * @param config FilterConfig
     * @exception SQLException
     * */
    public void update(FilterConfig config, String paramID) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by WangDongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getOperationConnection(false);
            pstmt = conn.prepareStatement(UPDATE_SQL_STATEMENT);
            this.prepare(pstmt, config, paramID);
            int updated = pstmt.executeUpdate();
            //DBUtil.commit(conn);
            conn.commit();
        }
        catch (Exception ex) {
            log.error("Update FilterConfig Error. UpdatedBy: " + config.getUpdatedBy() + " paramID: " + paramID + " " + LogAdapter.obj2Str(config.getFilterStatus(), false), ex);
            try {
                conn.rollback();
            }
            catch (Exception me) {
                log.error("Rollback FilterConfig Error. UpdatedBy: " +
                                      config.getUpdatedBy() + " paramID: " + paramID + " " +
                                      LogAdapter.obj2Str(config.getFilterStatus(), false), me);
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * batch insert into database based on the FilterConfig[] passed in
     *
     * @param filters FilterConfig[]
     * @exception SQLException
     * */
    public void insert(FilterConfig[] filters) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getOperationConnection(false);
            pstmt = conn.prepareStatement(INSERT_SQL_STATEMENT);
            int index = filters.length;

            for (int i = 0; i < index; i++) {
                this.prepare(pstmt, filters[i]);
                //pstmt.addBatch();
                pstmt.executeUpdate();
            }
            //pstmt.executeBatch();
            //DBUtil.commit(conn);
            conn.commit();
        }
        catch (Exception ex) {
            log.error("Insert FilterConfig[] Error.", ex);
            try {
                conn.rollback();
            }
            catch(Exception me) {
                log.error("Rollback FilterConfig[] Error.", me);
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * batch update records based on the FilterConfig[] and String[] param id <p>
     * passed in.
     *
     * @param filters FilterConfig[]
     * @param paramID String[]
     * @exception SQLException
     * */
    public void update(FilterConfig[] filters, String[] paramID) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getOperationConnection(false);
            pstmt = conn.prepareStatement(UPDATE_SQL_STATEMENT);

            int index = filters.length;

            for (int i = 0; i < index; i++) {
                this.prepare(pstmt, filters[i], paramID[i]);
                //pstmt.addBatch();
                pstmt.executeUpdate();
            }
            //pstmt.executeBatch();
            //DBUtil.commit(conn);
            conn.commit();
        }
        catch (Exception ex) {
            log.error("Update FilterConfig[] Error.", ex);
            try {
                conn.rollback();
            }
            catch(Exception me) {
                log.error("Rollback Update FilterConfig[] Error.", me);
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * delete one record from database based on the param id passed in
     *
     * @param paramID String
     * @exception SQLException
     * */
    public void delete(String paramID) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getOperationConnection(false);
            pstmt = conn.prepareStatement(DELETE_SQL_STATEMENT);
            pstmt.setString(1, paramID);
            int deleted = pstmt.executeUpdate();
            //DBUtil.commit(conn);
            conn.commit();
        }
        catch (Exception ex) {
            log.error("Delete Error. paramID: " + paramID, ex);
            try {
                conn.rollback();
            }
            catch(Exception me) {
                log.error("Rollback Delete Error. paramID: " + paramID, me);
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * batch delete records from database
     *
     * @param paramIDs String[]
     * @exception SQLException
     * */
    public void delete(String[] paramIDs) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getOperationConnection(false);
            pstmt = conn.prepareStatement(DELETE_SQL_STATEMENT);
            int index = paramIDs.length;

            for (int i = 0; i < index; i++) {
                pstmt.setString(1, paramIDs[i]);
                //pstmt.addBatch();
                pstmt.executeUpdate();
            }
            //pstmt.executeBatch();
            //DBUtil.commit(conn);
            conn.commit();
        }
        catch (Exception ex) {
            log.error("Delete Error. paramIDs: " + LogAdapter.obj2Str(paramIDs, false), ex);
            try {
                conn.rollback();
            }
            catch(Exception me) {
                log.error("Rollback Delete Error. paramIDs: " +
                                      LogAdapter.obj2Str(paramIDs, false), me);
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * list all records of Filter Status
     *
     * @return List
     * @exception SQLException
     * */
    public Map listAllFilteredParamID() throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        ResultSet rs = null;
        Map map = new HashMap();
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection();
            conn = DB_Connection.getOperationConnection(false);
            pstmt = conn.prepareStatement(QUERY_ALL_FILTERED_SQL_STATEMENT);
            rs = pstmt.executeQuery();
            String id = null;

            while (rs.next()) {
                id = rs.getString("PARAM_ID");
                map.put(id, id);
            }
        }
        catch (Exception ex) {
            log.error("Query all filtered paramIDs Error.", ex);
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt, rs);
        }
        return map;
    }

    /**
     * search records based on the param id passed in, if record exists return true, <p>
     * else return false
     *
     * @param paramID String
     * @return boolean
     * */
    public boolean isExist(String paramID) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(true);
            conn = DB_Connection.getOperationConnection(true);
            pstmt = conn.prepareStatement(QUERY_SQL_STATEMENT);
            pstmt.setString(1, paramID);

            rs = pstmt.executeQuery();
            if (rs.next()) {
                return true;
            }
        }
        catch (SQLException ex) {
            log.error("Query by paramID " + paramID + " Error.", ex);
        }
        finally {
            DB_Connection.close(conn, pstmt, rs);
        }
        return false;
    }

    /**
     * query all records based on the string passed in
     *
     * @param criteria String
     * @exception SQLException
     * @return List
     * */
    public List query(String criteria) throws SQLException {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List list = null;
        try {
            list = new ArrayList();
            //modified by Wang Dongyun
            //conn = this.getConnection(true);
            conn = DB_Connection.getOperationConnection(true);
            /*if criteria is null or empty then retrieve all records from
              this table else query based on the criteria passed in*/
            if (criteria == null || criteria.length() == 0) {
                pstmt = conn.prepareStatement(QUERY_ALL_SQL_STATEMENT);
            }
            else {
                pstmt = conn.prepareStatement(QUERY_CRITERIA_SQL_STATEMENT);
                String id = "%" + criteria + "%";
                pstmt.setString(1, id);
            }

            rs = pstmt.executeQuery();
            while (rs.next()) {
                FilterStatus status = new FilterStatus();
                status.setDateTime(rs.getTimestamp("DATE_TIME").getTime());
                status.setParamID(rs.getString("PARAM_ID"));
                status.setParamValue(rs.getInt("PARAM_VALUE"));
                status.setUpdatedBy(rs.getString("UPDATED_BY"));
                list.add(status);
            }
        }
        catch (SQLException ex) {
            log.error("Query by criteria \"" + criteria + "\" Error.", ex);
        }
        finally {
            DB_Connection.close(conn, pstmt, rs);
        }
        return list;
    }

    /**
     * prepare PreparedStatement based on the pstmt and filter passed in for insertion
     *
     * @param pstmt PreparedStatement
     * @param config FilterConfig
     * @exception Exception
     * */
    private void prepare(PreparedStatement pstmt, FilterConfig config) throws Exception {
        T_FilterStatus filter = config.getFilterStatus();
        pstmt.setString(1, IDHelper.getFilterStatus_ID(filter));
        pstmt.setShort(2, filter.filterValue);
        pstmt.setTimestamp(3, new Timestamp(filter.sendingDate));
        pstmt.setString(4, config.getUpdatedBy());
    }

    /**
     * prepare PreparedStatement based on the pstmt, filter and param id passed in for update
     *
     * @param pstmt PreparedStatement
     * @param config FilterConfig
     * @param paramID String
     * @exception Exception
     * */
    private void prepare(PreparedStatement pstmt, FilterConfig config, String paramID) throws
        Exception {
        T_FilterStatus filter = config.getFilterStatus();
        pstmt.setShort(1, filter.filterValue);
        pstmt.setTimestamp(2, new Timestamp(filter.sendingDate));
        pstmt.setString(3, config.getUpdatedBy());
        pstmt.setString(4, paramID);
    }
}
