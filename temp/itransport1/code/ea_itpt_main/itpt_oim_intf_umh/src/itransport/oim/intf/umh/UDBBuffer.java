package itransport.oim.intf.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * <p>Title: UMH Interface</p>
 * <p>Description: Base class for interface to persistent database storage</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1.1
 */

abstract class UDBBuffer {

	protected ULogger _log = ULogger.getLogger(this.getClass());
	
    private static UDBConnectionManager _connMgr = null;
    private final static Object _lockConnMgr = new Object();

    private static UDBConnectionManager getConnectionManager() {
        synchronized(_lockConnMgr) {
            if (_connMgr == null)
                _connMgr = UDBConnectionManager.getInstance();
        }
        return _connMgr;
    }

    protected Connection getConnection(String poolName) throws SQLException {
        return getConnectionManager().getConnection(poolName);
    }

    protected void freeConnection(String poolName, Connection conn) {
        getConnectionManager().freeConnection(poolName, conn);
    }

    protected void beginTransaction(Connection conn) throws SQLException {
        conn.setAutoCommit(false);
    }

    protected void endTransaction(Connection conn) throws SQLException {
        conn.commit();
        conn.setAutoCommit(true);
    }

    protected void rollback(Connection conn) throws SQLException {
        // rollback only if auto-commit has been disabled
        if (!conn.getAutoCommit())
            conn.rollback();
    }

    protected void releaseResources(ResultSet rs, PreparedStatement prepStmt) {
        try {
            if (rs != null) {
                rs.close();
            }
        }
        catch (SQLException ex) {
            // suppress exception, proceed to close PreparedStatement
        }

        try {
            if (prepStmt != null) {
                prepStmt.close();
            }
        }
        catch (SQLException ex1) {
            // suppress exception
        }
    }

    protected int getUniqueID(String poolName, String prepStmtStr) throws SQLException {
        Connection conn = null;
        PreparedStatement prepStmt = null;
        ResultSet rs = null;
        int id = 0;

        conn = getConnection(poolName);
        if (conn != null) {
            try {
                beginTransaction(conn);
                prepStmt = conn.prepareStatement(prepStmtStr);
                rs = prepStmt.executeQuery();
                endTransaction(conn);
                rs.next();
                id = rs.getInt(1);
            }
            catch (SQLException ex) {
                throw ex;
            }
            finally {
                releaseResources(rs, prepStmt);
                if (conn != null)
                    freeConnection(poolName, conn);
            }
        }
        else {
            // log failure to get db connection
            logGetConnFailure();
        }
        return id;
    }

    protected int clear(String poolName, String prepStmtStr) throws SQLException {
        Connection conn = null;
        PreparedStatement prepStmt = null;
        int rowsDeleted = 0;

        conn = getConnection(poolName);
        if (conn != null) {
            try {
                beginTransaction(conn);
                prepStmt = conn.prepareStatement(prepStmtStr);
                rowsDeleted = prepStmt.executeUpdate();
                endTransaction(conn);
            }
            catch (SQLException ex) {
                if (conn != null)
                    rollback(conn);
                throw ex;
            }
            finally {
                releaseResources(null, prepStmt);
                if (conn != null)
                    freeConnection(poolName, conn);
            }
        }
        else {
            // log failure to get db connection
            logGetConnFailure();
        }
        return rowsDeleted;
    }

    protected Connection nullifyConnection(String poolName, Connection conn, ResultSet rs, PreparedStatement prepStmt) {
        releaseResources(rs, prepStmt);
        if (conn != null)
            freeConnection(poolName, conn);
        return null;
    }

    protected static int execRes2AffectedRowCnt(int[] execRes) {
        return UDBUtils.execRes2AffectedRowCnt(execRes);
    }

    protected void logGetConnFailure() {
        // no implementation in UDBBuffer, descendant classes must override this method to log connection failure
    }

    abstract Object get() throws SQLException;
    abstract int put(Object obj) throws SQLException;
    abstract int update(Object obj) throws SQLException;
    abstract int del(Object obj) throws SQLException;
}