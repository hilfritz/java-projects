package itransport.oim.intf.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

/**
 * <p>Title: UMH Interface</p>
 * <p>Description: Abstract class that defines the generic behaviour of an
 * interface to persistent operational dababase storage</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1.1
 */

abstract class UDBOpBuffer extends UDBBuffer {
	
	
    private final static String _poolName = UConsts.DB_CONNPOOLNAME_OPE;
    protected final static int SQLSTMT_QUERY  = 1;
    protected final static int SQLSTMT_INSERT = 2;
    protected final static int SQLSTMT_UPDATE = 3;
    protected final static int SQLSTMT_DELETE = 4;

    protected int SQL_MAX_RETRY = 1; // max no of execution retry after SQL exception is encountered during statement execution

    protected Connection getConnection() throws SQLException {
        return super.getConnection(_poolName);
    }

    protected void freeConnection(Connection conn) {
        super.freeConnection(_poolName, conn);
    }

    protected Connection nullifyConnection(Connection conn, ResultSet rs, PreparedStatement prepStmt) {
        return super.nullifyConnection(_poolName, conn, rs, prepStmt);
    }

    protected int getUniqueID(String prepStmtStr) throws SQLException {
        Connection conn = null;
        PreparedStatement prepStmt = null;
        ResultSet rs = null;
        int id = 0;

        int retryAttempt = 0;
        retry:
        while (retryAttempt <= SQL_MAX_RETRY) {
            conn = this.getConnection();
            if (conn != null) {
                try {
                    super.beginTransaction(conn);
                    prepStmt = conn.prepareStatement(prepStmtStr);
                    rs = prepStmt.executeQuery();
                    super.endTransaction(conn);
                    rs.next();
                    id = rs.getInt(1);

                    retryAttempt = SQL_MAX_RETRY + 1; // no more retry attempt
                }
                catch (SQLException ex) {
                    if (retryAttempt++ < SQL_MAX_RETRY) {
                        conn = this.nullifyConnection(conn, rs, prepStmt);
                        continue retry;
                    }
                    else {
                        throw ex;
                    }
                }
                finally {
                    conn = this.nullifyConnection(conn, rs, prepStmt);
                }
            }
            else {
                // log failure to get db connection
                logGetConnFailure();
                if (retryAttempt++ < SQL_MAX_RETRY)
                    continue retry;
                else
                    break;
            }
        }
        return id;
    }

    protected int clear(String prepStmtStr) throws SQLException {
        Connection conn = null;
        PreparedStatement prepStmt = null;
        int rowsDeleted = 0;

        int retryAttempt = 0;
        retry:
        while (retryAttempt <= SQL_MAX_RETRY) {
            conn = this.getConnection();
            if (conn != null) {
                try {
                    super.beginTransaction(conn);
                    prepStmt = conn.prepareStatement(prepStmtStr);
                    rowsDeleted = prepStmt.executeUpdate();
                    super.endTransaction(conn);

                    retryAttempt = SQL_MAX_RETRY + 1; // no more retry attempt
                }
                catch (SQLException ex) {
                    if (conn != null)
                        rollback(conn);

                    if (retryAttempt++ < SQL_MAX_RETRY) {
                        conn = this.nullifyConnection(conn, null, prepStmt);
                        continue retry;
                    }
                    else {
                        throw ex;
                    }
                }
                finally {
                    conn = this.nullifyConnection(conn, null, prepStmt);
                }
            }
            else {
                // log failure to get db connection
                logGetConnFailure();
                if (retryAttempt++ < SQL_MAX_RETRY)
                    continue retry;
                else
                    break;
            }
        }
        return rowsDeleted;
    }

    protected Vector execPrepStmtQuery(int sqlStmtType, String prepStmtStr, int maxFetchSize, Object obj) throws SQLException {
        Connection conn = null;
        PreparedStatement prepStmt = null;
        ResultSet rs = null;
        Vector queryRes = new Vector();
        int retryAttempt = 0;

        // loop for retrying SQL statement execution (if SQL_MAX_RETRY = 0, no retry attempt will be made)
        retry:
        while (retryAttempt <= SQL_MAX_RETRY) {
            conn = getConnection();
            if (conn != null) {
                try {
                    super.beginTransaction(conn);
                    prepStmt = conn.prepareStatement(prepStmtStr);
                    prepStmt = setPrepStmt(sqlStmtType, prepStmt, obj);
                    rs = prepStmt.executeQuery();
                    super.endTransaction(conn);

                    int curBatchSize = 0;
                    if (maxFetchSize > 0) {
                        // fetch the first maxFetchSize records
                        while (rs.next() && (curBatchSize < maxFetchSize)) {
                            Object extractedObj = extractObjFromResultSet(rs);
                            queryRes.addElement(extractedObj);
                            curBatchSize++;
                        }
                    }
                    else {
                        // fetch all available records
                        while (rs.next()) {
                            Object extractedObj = extractObjFromResultSet(rs);
                            queryRes.addElement(extractedObj);
                            curBatchSize++;
                        }
                    }

                    retryAttempt = SQL_MAX_RETRY + 1; // no more retry attempt
                }
                catch (SQLException ex) {
                    if (retryAttempt++ < SQL_MAX_RETRY) {
                        conn = this.nullifyConnection(conn, rs, prepStmt);
                        continue retry;
                    }
                    else {
                        throw ex;
                    }
                }
                finally {
                    conn = this.nullifyConnection(conn, rs, prepStmt);
                }
            }
            else {
                // log failure to get db connection
                logGetConnFailure();
                return null;
            }
        }
        return queryRes;
    }

    protected int execPrepStmtUpdateByObj(int sqlStmtType, String prepStmtStr, Object obj) throws SQLException {
        Connection conn = null;
        PreparedStatement prepStmt = null;
        int rowsAffected = 0;

        int retryAttempt = 0;
        retry:
        while (retryAttempt <= SQL_MAX_RETRY) {
            conn = getConnection();
            if (conn != null) {
                try {
                    super.beginTransaction(conn);
                    prepStmt = conn.prepareStatement(prepStmtStr);
                    prepStmt = setPrepStmt(sqlStmtType, prepStmt, obj);
                    rowsAffected = prepStmt.executeUpdate();
                    super.endTransaction(conn);

                    retryAttempt = SQL_MAX_RETRY + 1; // no more retry attempt
                }
                catch (SQLException ex) {
                    if (conn != null)
                        super.rollback(conn);
                    if (retryAttempt++ < SQL_MAX_RETRY) {
                        conn = this.nullifyConnection(conn, null, prepStmt);
                        continue retry;
                    }
                    else {
                        throw ex;
                    }
                }
                finally {
                    conn = this.nullifyConnection(conn, null, prepStmt);
                }
            }
            else {
                // log failure to get db connection
                logGetConnFailure();
                if (retryAttempt++ < SQL_MAX_RETRY)
                    continue retry;
                else
                    break;
            }
        }
        return rowsAffected;
    }


    protected int[] execPrepStmtUpdateByVector(int sqlStmtType, String prepStmtStr, Vector objs) throws SQLException {
        Connection conn = null;
        PreparedStatement prepStmt = null;
        int[] execRes = null;

        int retryAttempt = 0;

        retry:
        while (retryAttempt <= SQL_MAX_RETRY) {
            conn = getConnection();
            if (conn != null) {
                try {
                    super.beginTransaction(conn);
                    prepStmt = conn.prepareStatement(prepStmtStr);

                    int expExecCnt = objs.size();
                    if (expExecCnt > 0) {
                        for (int i = 0; i < expExecCnt; i++) {
                            Object obj = objs.elementAt(i);
                            prepStmt = setPrepStmt(sqlStmtType, prepStmt, obj);
                            prepStmt.addBatch();
                        }
                        execRes = prepStmt.executeBatch();
                    }
                    super.endTransaction(conn);

                    retryAttempt = SQL_MAX_RETRY + 1; // no more retry attempt
                }
                catch (SQLException ex) {
                    if (conn != null)
                        super.rollback(conn);

                    if (retryAttempt++ < SQL_MAX_RETRY) {
                        conn = this.nullifyConnection(conn, null, prepStmt);
                        continue retry;
                    }
                    else {
                        throw ex;
                    }
                }
                finally {
                    conn = this.nullifyConnection(conn, null, prepStmt);
                }
            }
            else {
                // log failure to get db connection
                logGetConnFailure();
                if (retryAttempt++ < SQL_MAX_RETRY)
                    continue retry;
                else
                    break;
            }
        }

        return execRes;
    }

    @Override
	protected void logGetConnFailure() {
        _log.warn( "", "Connection cannot be obtained from " + UConsts.DB_CONNPOOLNAME_OPE, 0);
    }


    /**
     * Set the PreparedStatement for executing the SQL statement specified by
     * sqlStmtType. Descendant classes should provide the implementation for
     * setting the PreparedStatement.
     * @param sqlStmtType Code for the type of SQL statement to execute
     * @param prepStmt PreparedStatement that needs to be set for executing the SQL statement
     * @param obj The reference object for deriving the settings for prepStmt
     * @return PreparedStatement after setting
     * @throws SQLException
     */
    abstract protected PreparedStatement setPrepStmt(int sqlStmtType, PreparedStatement prepStmt, Object obj) throws SQLException;

    /**
     * Extract the current row as an application-specific object from the ResultSet.
     * Descendant classes should provide the implementation for extracting the
     * data in the current row and storing it in the desired object form.
     * @param rs ResultSet containing the query results
     * @return The application-specific object for storing the data extracted
     * from the current row in the ResultSet
     * @throws SQLException
     */
    abstract protected Object extractObjFromResultSet(ResultSet rs) throws SQLException;
}