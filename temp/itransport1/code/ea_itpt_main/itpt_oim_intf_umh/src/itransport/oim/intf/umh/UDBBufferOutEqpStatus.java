package itransport.oim.intf.umh;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Vector;

/**
 * <p>Title: UMH Interface - UDBBufferOutEqpStatus</p>
 * <p>Description: Buffer interface to persistent storage for equipment status</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 3.0        20050328  TMY       Explicitly specify schema name for db table access
 * 6.1.1      20051202  TMY       Rewrite class to support new implementation of parent class UDBOpBuffer
 * 6.3.1      20060127  TMY       Added conditionalPutInitial() & conditionalPutInitialByEqpStatus() to provide special handling for eqpt status that has not been sent to UMH yet. Prevent negation of buffered status if the status change takes place before the initial status is sent to UMH
 */

class UTaggedRecEqpStatus {
    public int id = 0;
    public itransport.oim.intf.umh.corba.EqptStatus eqpStatus = null;
    public UTaggedRecEqpStatus() {
        eqpStatus = new itransport.oim.intf.umh.corba.EqptStatus();
    }
}

public class UDBBufferOutEqpStatus extends UDBOpBuffer {
    private static final String _schemaName = "DBO";
    private static final String _tableName = "UMH_SEND_BUFFER_EQPSTATUS";
    private static final String _seqName = "SEND_EQPSTATUS_ID_SEQ";
    private static final String _insPrepStmtStr = "INSERT INTO " + _schemaName + "." + _tableName + " (ID, DETECTED_TIME, EQUIPMENT_CODE, STATUS) VALUES (?,?,?,?)";
    private static final String _queryPrepStmtStr = "SELECT * FROM " + _schemaName + "." + _tableName + " ORDER BY DETECTED_TIME";
    private static final String _delPrepStmtStr = "DELETE FROM " + _schemaName + "." + _tableName + " WHERE ID = ?";
    private static final String _idSeqPrepStmtStr = "SELECT " + _schemaName + "." + _seqName + ".nextval FROM dual";
    private static final String _updPrepStmtStr = "UPDATE " + _schemaName + "." + _tableName + " SET DETECTED_TIME = ?, STATUS = ? WHERE EQUIPMENT_CODE = ?";
    private static final String _queryCondPrepStmtStr = "SELECT * FROM " + _schemaName + "." + _tableName + " WHERE EQUIPMENT_CODE = ?";
    private static final String _clearPrepStmtStr = "DELETE FROM " + _schemaName + "." + _tableName;
    private static int _maxBatchSize = 0;

    protected static final int SQLSTMT_QUERY_COND = 1000;

    public final int STATUS_DOWN = 0;
    public final int STATUS_UP = 1;

    public UDBBufferOutEqpStatus() {
        _maxBatchSize = UConfigs.getBufferMaxBatchSize();
//        _maxBatchSize = 100;
    }

    @Override
	public synchronized Object get() throws SQLException {
        return super.execPrepStmtQuery(super.SQLSTMT_QUERY, _queryPrepStmtStr, _maxBatchSize, null);
    }

    public synchronized Object conditionalGet(itransport.oim.intf.umh.corba.EqptStatus eqpStatus) throws SQLException {
        return super.execPrepStmtQuery(SQLSTMT_QUERY_COND, _queryCondPrepStmtStr, _maxBatchSize, eqpStatus);
    }

    @Override
	public synchronized int put(Object obj) throws SQLException {
        int rowsInserted = 0;

        if (obj instanceof itransport.oim.intf.umh.corba.EqptStatus) {
            rowsInserted = super.execPrepStmtUpdateByObj(super.SQLSTMT_INSERT, _insPrepStmtStr, obj);
        }
        else if (obj instanceof Vector) {
            int[] insRes = super.execPrepStmtUpdateByVector(super.SQLSTMT_INSERT, _insPrepStmtStr, (Vector) obj);
            rowsInserted = super.execRes2AffectedRowCnt(insRes);
        }

        return rowsInserted;
    }

    /**
     * Special handling for equipment status that has not been sent to UMH yet. These equipment status may still be in the buffer
     * This method prevents the negation of buffered status if the status change takes place before the initial status is sent to UMH
     * @param obj EqpStatus structure(s) containing the equipment status that has not been sent to UMH yet
     * @return number of rows affected
     * @throws SQLException
     */
    public synchronized int conditionalPutInitial(Object obj) throws SQLException {
        int rowsInserted = 0;

        if (obj instanceof Vector) {
            int eqpStatusCnt = ((Vector) obj).size();
            for (int i=0; i<eqpStatusCnt; i++) {
                itransport.oim.intf.umh.corba.EqptStatus eqpStatus = (itransport.oim.intf.umh.corba.EqptStatus) ((Vector) obj).elementAt(i);
                rowsInserted += conditionalPutInitialByEqpStatus(eqpStatus);
            }
        }
        else if (obj instanceof itransport.oim.intf.umh.corba.EqptStatus) {
            rowsInserted = conditionalPutInitialByEqpStatus((itransport.oim.intf.umh.corba.EqptStatus) obj);
        }

        return rowsInserted;
    }

    public synchronized int conditionalPut(Object obj) throws SQLException {
        int rowsInserted = 0;

        if (obj instanceof Vector) {
            int eqpStatusCnt = ((Vector) obj).size();
            for (int i=0; i<eqpStatusCnt; i++) {
                itransport.oim.intf.umh.corba.EqptStatus eqpStatus = (itransport.oim.intf.umh.corba.EqptStatus) ((Vector) obj).elementAt(i);
                rowsInserted += conditionalPutByEqpStatus(eqpStatus);
            }
        }
        else if (obj instanceof itransport.oim.intf.umh.corba.EqptStatus) {
            rowsInserted = conditionalPutByEqpStatus((itransport.oim.intf.umh.corba.EqptStatus) obj);
        }

        return rowsInserted;
    }

    @Override
	public synchronized int update(Object obj) throws SQLException {
        int rowsUpdated = 0;

        if (obj instanceof Vector) {
            int[] updRes = super.execPrepStmtUpdateByVector(super.SQLSTMT_UPDATE, _updPrepStmtStr, (Vector) obj);
            rowsUpdated = super.execRes2AffectedRowCnt(updRes);
        }
        else if (obj instanceof itransport.oim.intf.umh.corba.EqptStatus) {
            rowsUpdated = super.execPrepStmtUpdateByObj(super.SQLSTMT_UPDATE, _updPrepStmtStr, obj);
        }

        return rowsUpdated;
    }

    @Override
	public synchronized int del(Object obj) throws SQLException {
        int rowsDeleted = 0;

        if (obj instanceof Vector) {
            int[] delRes = super.execPrepStmtUpdateByVector(super.SQLSTMT_DELETE, _delPrepStmtStr, (Vector) obj);
            rowsDeleted = super.execRes2AffectedRowCnt(delRes);
        }
        else if (obj instanceof UTaggedRecEqpStatus) {
            rowsDeleted = super.execPrepStmtUpdateByObj(super.SQLSTMT_DELETE, _delPrepStmtStr, obj);
        }

        return rowsDeleted;
    }

    public synchronized int del(int id) throws SQLException {
        UTaggedRecEqpStatus taggedRecEqpStatus = new UTaggedRecEqpStatus();
        taggedRecEqpStatus.id = id;
        return super.execPrepStmtUpdateByObj(super.SQLSTMT_DELETE, _delPrepStmtStr, taggedRecEqpStatus);
    }

    public synchronized int clear() throws SQLException {
        return super.clear(_clearPrepStmtStr);
    }

    private synchronized int getUniqueID() throws SQLException {
        return getUniqueID(_idSeqPrepStmtStr);
    }

    /**
     * Support the special handling for equipment status that has not been sent to UMH yet
     * Insert the equipment status if it is not in the buffer, update it if it is already found in the buffer
     * @param eqpStatus EqptStatus structure containing the status of the equipment
     * @return number of rows affected
     * @throws SQLException
     */
    private int conditionalPutInitialByEqpStatus(itransport.oim.intf.umh.corba.EqptStatus eqpStatus) throws SQLException {
        int rowsAffected = 0;

        Vector taggedRecs = (Vector) conditionalGet(eqpStatus);
        if (taggedRecs != null) {
            if (taggedRecs.size() > 0) {
                // existing record in db for the equipment code is found, update the record
                rowsAffected = super.execPrepStmtUpdateByObj(super.SQLSTMT_UPDATE, _updPrepStmtStr, eqpStatus);
            }
            else {
                // no record for equipment code is found in db, insert new record
                rowsAffected = super.execPrepStmtUpdateByObj(super.SQLSTMT_INSERT, _insPrepStmtStr, eqpStatus);
            }
        }
        else {
            // problem getting db connection
        }

        return rowsAffected;
    }

    private int conditionalPutByEqpStatus(itransport.oim.intf.umh.corba.EqptStatus eqpStatus) throws SQLException {
        int rowsInserted = 0;
        Vector taggedRecs = (Vector) conditionalGet(eqpStatus);
        if (taggedRecs != null) {
            if (taggedRecs.size() > 0) {
                // existing record in db for the equipment code is found
                for (int i=0; i<taggedRecs.size(); i++) {
                    UTaggedRecEqpStatus taggedRecEqpStatus = (UTaggedRecEqpStatus) taggedRecs.elementAt(i);
                    if (taggedRecEqpStatus.eqpStatus.Status != eqpStatus.Status) {
                        // status in db is different from current value, delete existing record, i.e. overall negation of status change
                        super.execPrepStmtUpdateByObj(super.SQLSTMT_DELETE, _delPrepStmtStr, taggedRecEqpStatus);
                    }
                    else {
                        // status in db is same as the one in db, ignore
                    }
                }
            }
            else {
                // no record for equipment code is found in db, insert new record
                rowsInserted = super.execPrepStmtUpdateByObj(super.SQLSTMT_INSERT, _insPrepStmtStr, eqpStatus);
            }
        }
        else {
            // problem getting db connection
        }
        return rowsInserted;
    }

    @Override
	protected Object extractObjFromResultSet(ResultSet rs) throws SQLException {
        UTaggedRecEqpStatus taggedRecEqpStatus = new UTaggedRecEqpStatus();
        taggedRecEqpStatus.id = rs.getInt(1);
        taggedRecEqpStatus.eqpStatus.DetDateTime = (rs.getTimestamp(2)).getTime();
        taggedRecEqpStatus.eqpStatus.EqptCode = rs.getString(3);
        taggedRecEqpStatus.eqpStatus.Status = ((rs.getInt(4) == STATUS_UP) ? true : false);
        return taggedRecEqpStatus;
    }

    @Override
	protected PreparedStatement setPrepStmt(int sqlStmtType, PreparedStatement prepStmt, Object obj) throws SQLException {
        switch (sqlStmtType) {
            case SQLSTMT_QUERY: {
                // setting not required for query all
                break;
            }
            case SQLSTMT_INSERT: {
                itransport.oim.intf.umh.corba.EqptStatus eqpStatus = (itransport.oim.intf.umh.corba.EqptStatus) obj;
                prepStmt.setInt(1, getUniqueID());
                prepStmt.setTimestamp(2, new Timestamp(eqpStatus.DetDateTime));
                prepStmt.setString(3, eqpStatus.EqptCode);
                prepStmt.setInt(4, (eqpStatus.Status ? STATUS_UP : STATUS_DOWN));
                break;
            }
            case SQLSTMT_UPDATE: {
                itransport.oim.intf.umh.corba.EqptStatus eqpStatus = (itransport.oim.intf.umh.corba.EqptStatus) obj;
                prepStmt.setTimestamp(1, new Timestamp(eqpStatus.DetDateTime));
                prepStmt.setInt(2, (eqpStatus.Status ? STATUS_UP : STATUS_DOWN));
                prepStmt.setString(3, eqpStatus.EqptCode);
                break;
            }
            case SQLSTMT_DELETE: {
                UTaggedRecEqpStatus taggedRecEqpStatus = (UTaggedRecEqpStatus) obj;
                prepStmt.setInt(1, taggedRecEqpStatus.id);
                break;
            }
            case SQLSTMT_QUERY_COND: {
                itransport.oim.intf.umh.corba.EqptStatus eqpStatus = (itransport.oim.intf.umh.corba.EqptStatus) obj;
                prepStmt.setString(1, eqpStatus.EqptCode);
                break;
            }
            default: {
                // log unhandled SQL statement type
                break;
            }
        }
        return prepStmt;
    }

/*
    public static void main(String[] args) {
        UDBConnectionManager.driverNames = new String[1];
        UDBConnectionManager.driverNames[0] = "oracle.jdbc.OracleDriver";

        UDBConnectionManager.poolPropsHolders = new DBConnectionPoolPropsHolder[1];
        UDBConnectionManager.poolPropsHolders[0] = new DBConnectionPoolPropsHolder(UConsts.DB_CONNPOOLNAME_OPE, "jdbc:oracle:thin:@10.66.66.12:1521:tt0103", "DBO", "DBO12345", 20);

        UDBConnectionManager connMgr = UDBConnectionManager.getInstance();
        UDBBufferOutEqpStatus bufferOutEqpStatus = new UDBBufferOutEqpStatus();

        // test record insertion by EqpStatus
        try {
            itransport.oim.intf.umh.corba.EqptStatus eqpStatus1 = new itransport.oim.intf.umh.corba.EqptStatus(System.
                currentTimeMillis(), "SMSSERVICE", true);
            itransport.oim.intf.umh.corba.EqptStatus eqpStatus2 = new itransport.oim.intf.umh.corba.EqptStatus(System.
                currentTimeMillis(), "STAGING", true);
            itransport.oim.intf.umh.corba.EqptStatus eqpStatus3 = new itransport.oim.intf.umh.corba.EqptStatus(System.
                currentTimeMillis(), "EMASLINK", true);
            int rowsInserted = 0;
            rowsInserted += bufferOutEqpStatus.put(eqpStatus1);
            rowsInserted += bufferOutEqpStatus.put(eqpStatus2);
            rowsInserted += bufferOutEqpStatus.put(eqpStatus3);
            log(rowsInserted + " rows inserted by EqpStatus in " + _schemaName + "." + _tableName);
        }
        catch (SQLException ex) {
            log(ex);
        }

        printQuery(bufferOutEqpStatus);

        // test update record by EqpStatus
        try {
            itransport.oim.intf.umh.corba.EqptStatus eqpStatus = new itransport.oim.intf.umh.corba.EqptStatus(System.
                currentTimeMillis(), "SMSSERVICE", false);
            int rowsUpdated = bufferOutEqpStatus.update(eqpStatus);
            log(rowsUpdated + " rows updated by EqpStatus in " + _schemaName + "." + _tableName);
        }
        catch (SQLException ex3) {
            log(ex3);
        }

        printQuery(bufferOutEqpStatus);

        // test conditional insert by EqpStatus
        try {
            itransport.oim.intf.umh.corba.EqptStatus eqpStatus1 = new itransport.oim.intf.umh.corba.EqptStatus(System.
                currentTimeMillis(), "SMSSERVICE", false);
            itransport.oim.intf.umh.corba.EqptStatus eqpStatus2 = new itransport.oim.intf.umh.corba.EqptStatus(System.
                currentTimeMillis(), "STAGING", false);
            itransport.oim.intf.umh.corba.EqptStatus eqpStatus3 = new itransport.oim.intf.umh.corba.EqptStatus(System.
                currentTimeMillis(), "EMASLINK", true);
            itransport.oim.intf.umh.corba.EqptStatus eqpStatus4 = new itransport.oim.intf.umh.corba.EqptStatus(System.
                currentTimeMillis(), "GLIDELINK", true);
            int rowsInserted = 0;
            rowsInserted += bufferOutEqpStatus.conditionalPut(eqpStatus1);
            rowsInserted += bufferOutEqpStatus.conditionalPut(eqpStatus2);
            rowsInserted += bufferOutEqpStatus.conditionalPut(eqpStatus3);
            rowsInserted += bufferOutEqpStatus.conditionalPut(eqpStatus4);
            log(rowsInserted + " rows inserted by EqpStatus (conditional insertion) in " + _schemaName + "." + _tableName);
        }
        catch (SQLException ex4) {
            log(ex4);
        }

        // test query
        printQuery(bufferOutEqpStatus);

        // test record deletion by UTaggedRecEqpStatus
        try {
            int rowsDeleted = 0;
            Vector taggedRecs = (Vector) bufferOutEqpStatus.get();
            for (int i = 0; i < taggedRecs.size() - 1; i++) {
                UTaggedRecEqpStatus taggedRec = (UTaggedRecEqpStatus) taggedRecs.elementAt(i);
                rowsDeleted += bufferOutEqpStatus.del(taggedRec);
            }
            log(rowsDeleted + " rows deleted by UTaggeRecEqpStatus in " + _schemaName + "." + _tableName);
        }
        catch (SQLException ex2) {
            log(ex2);
        }

        // test clear record
        try {
            int rowsCleared = bufferOutEqpStatus.clear();
            log(rowsCleared + " rows cleared in " + _schemaName + "." + _tableName);
        }
        catch (SQLException ex5) {
            log(ex5);
        }

        // test record insertion by Vector
        try {
            itransport.oim.intf.umh.corba.EqptStatus eqpStatus1 = new itransport.oim.intf.umh.corba.EqptStatus(System.
                currentTimeMillis(), "SMSSERVICE", false);
            itransport.oim.intf.umh.corba.EqptStatus eqpStatus2 = new itransport.oim.intf.umh.corba.EqptStatus(System.
                currentTimeMillis(), "STAGING", false);
            itransport.oim.intf.umh.corba.EqptStatus eqpStatus4 = new itransport.oim.intf.umh.corba.EqptStatus(System.
                currentTimeMillis(), "GLIDELINK", false);
            int rowsInserted = 0;

            Vector eqpStatusVector = new Vector();
            eqpStatusVector.addElement(eqpStatus1);
            eqpStatusVector.addElement(eqpStatus2);
            eqpStatusVector.addElement(eqpStatus4);
            rowsInserted = bufferOutEqpStatus.put(eqpStatusVector);
            log(rowsInserted + " rows inserted by Vector in " + _schemaName + "." + _tableName);
        }
        catch (SQLException ex) {
            log(ex);
        }

        printQuery(bufferOutEqpStatus);

        // test record update
        try {
            Vector updEqpStatusVector = new Vector();
            itransport.oim.intf.umh.corba.EqptStatus eqpStatus1 = new itransport.oim.intf.umh.corba.EqptStatus(System.
                currentTimeMillis(), "SMSSERVICE", true);
            itransport.oim.intf.umh.corba.EqptStatus eqpStatus2 = new itransport.oim.intf.umh.corba.EqptStatus(System.
                currentTimeMillis(), "STAGING", true);
            updEqpStatusVector.addElement(eqpStatus1);
            updEqpStatusVector.addElement(eqpStatus2);
            int rowsUpdated = bufferOutEqpStatus.update(updEqpStatusVector);
            log(rowsUpdated + " rows updated by Vector in " + _schemaName + "." + _tableName);
        }
        catch (SQLException ex6) {
            log(ex6);
        }

        printQuery(bufferOutEqpStatus);

        // test conditional insert by Vector
        try {
            Vector insEqpStatusVector = new Vector();
            itransport.oim.intf.umh.corba.EqptStatus eqpStatus1 = new itransport.oim.intf.umh.corba.EqptStatus(System.
                currentTimeMillis(), "SMSSERVICE", false);
            itransport.oim.intf.umh.corba.EqptStatus eqpStatus2 = new itransport.oim.intf.umh.corba.EqptStatus(System.
                currentTimeMillis(), "STAGING", true);
            itransport.oim.intf.umh.corba.EqptStatus eqpStatus3 = new itransport.oim.intf.umh.corba.EqptStatus(System.
                currentTimeMillis(), "EMASLINK", true);
            insEqpStatusVector.addElement(eqpStatus1);
            insEqpStatusVector.addElement(eqpStatus2);
            insEqpStatusVector.addElement(eqpStatus3);
            int rowsInserted = bufferOutEqpStatus.conditionalPut(insEqpStatusVector);
            log(rowsInserted + " rows inserted by Vector (conditional insertion) in " + _schemaName +
                "." + _tableName);
        }
        catch (SQLException ex7) {
            log(ex7);
        }

        printQuery(bufferOutEqpStatus);

        // test record deletion by Vector
        try {
            int rowsDeleted = 0;
            Vector taggedRecs = (Vector) bufferOutEqpStatus.get();
            Vector delTaggedRecs = new Vector();
            for (int i = 0; i < taggedRecs.size() - 1; i++) {
                UTaggedRecEqpStatus taggedRec = (UTaggedRecEqpStatus) taggedRecs.elementAt(i);
                delTaggedRecs.addElement(taggedRec);
            }
            rowsDeleted = bufferOutEqpStatus.del(delTaggedRecs);
            log(rowsDeleted + " rows deleted by Vector in " + _schemaName + "." + _tableName);
        }
        catch (SQLException ex2) {
            log(ex2);
        }

        try {
            int rowsCleared = bufferOutEqpStatus.clear();
            log(rowsCleared + " rows cleared in " + _schemaName + "." + _tableName);
        }
        catch (SQLException ex5) {
            log(ex5);
        }

        connMgr.release();
        System.exit(0);
    }

    private static void printQuery(UDBBufferOutEqpStatus bufferOutEqpStatus) {
        try {
            Vector taggedRecs = (Vector) bufferOutEqpStatus.get();
            for (int i = 0; i < taggedRecs.size(); i++) {
                UTaggedRecEqpStatus taggedRec = (UTaggedRecEqpStatus) taggedRecs.elementAt(i);
                _log.debug("","id=" + taggedRec.id + ", " + taggedRec.eqpStatus.toString(),0);
            }
        }
        catch (SQLException ex) {
            _log.exception(ex);
        }
    }
*/

/*
    public synchronized void put(Vector data) throws SQLException, ClassNotFoundException {
        for (int i = 0; i < data.size(); i++) {
            umhinterface.UMH.EqptStatus eqpStatus = (umhinterface.UMH.EqptStatus) data.elementAt(i);
            int status = STATUS_DOWN;
            if (eqpStatus.Status)
                status = STATUS_UP;

            // Check whether EqpStatus for the eqpt already exist, insert if it does not
            boolean insertRec = true;
            boolean updRec = true;
            boolean delRec = false;
            int recID = 0;
            super.beginTransaction();
            PreparedStatement queryHandleDupPrepStmt = super.getConnection().prepareStatement(_queryHandleDupPrepStmtStr);
            queryHandleDupPrepStmt.setString(1, eqpStatus.EqptCode);
            ResultSet rs = queryHandleDupPrepStmt.executeQuery();
            super.endTransaction();
            if (rs.next()) {
                int oldStatus = rs.getInt(4);
                recID = rs.getInt(1);
                if (status == oldStatus) {
                    // Existing eqpStatus in buffer is the same as new eqpStatus, discard new eqpStatus
                    insertRec = false;
                    updRec = false;
                    delRec = false;
                }
                else {
                    // Existing eqpStatus in buffer differs from new eqpStatus, discard existing & new eqpStatus (overall effect = no change)
                    insertRec = false;
                    updRec = false;
                    delRec = true;
                }
            }
            else {
                // No existing eqpStatus found in buffer, insert eqpStatus into buffer
                updRec = false;
                insertRec = true;
                delRec = false;
            }

            // Update existing EqpStatus for the eqpt if any, otherwise insert EqpStatus
            if (updRec) {
                super.beginTransaction();
                PreparedStatement updPrepStmt = super.getUpdPrepStmt();
                updPrepStmt.setInt(1, super.getUniqueID());
                updPrepStmt.setTimestamp(2, new Timestamp(eqpStatus.DetDateTime));
                updPrepStmt.setInt(3, status);
                updPrepStmt.setString(4, eqpStatus.EqptCode);
                updPrepStmt.executeUpdate();
                insertRec = false;
                super.endTransaction();
            }

            if (insertRec) {
                super.beginTransaction();
                PreparedStatement insPrepStmt = this.getInsPrepStmt();
                insPrepStmt.setInt(1, super.getUniqueID());
                insPrepStmt.setTimestamp(2, new Timestamp(eqpStatus.DetDateTime));
                insPrepStmt.setString(3, eqpStatus.EqptCode);
                insPrepStmt.setInt(4, status);
                insPrepStmt.executeUpdate();
                super.endTransaction();
            }

            if (delRec) {
                super.beginTransaction();
                PreparedStatement delPrepStmt = super.getDelPrepStmt();
                delPrepStmt.setInt(1, recID);
                delPrepStmt.executeUpdate();
                super.endTransaction();
            }
        }
    }

    public synchronized void get() throws SQLException, ClassNotFoundException {
        super.beginTransaction();
        PreparedStatement queryPrepStmt = super.getQueryPrepStmt();
        ResultSet rs = queryPrepStmt.executeQuery();
        super.endTransaction();
        int curBatchSize = 0;
        while (rs.next() && (curBatchSize < _maxBatchSize)) {
            UTaggedRecEqpStatus taggedRecEqpStatus = new UTaggedRecEqpStatus();
            taggedRecEqpStatus.id = rs.getInt(1);
            taggedRecEqpStatus.eqpStatus.DetDateTime = (rs.getTimestamp(2)).getTime();
            taggedRecEqpStatus.eqpStatus.EqptCode = rs.getString(3);
            if (rs.getInt(4) == STATUS_UP)
                taggedRecEqpStatus.eqpStatus.Status = true;
            else
                taggedRecEqpStatus.eqpStatus.Status = false;

            _mbOutEqpStatus.put(taggedRecEqpStatus);
            curBatchSize++;
        }
    }

//    public void peek() throws SQLException, ClassNotFoundException {
//    }

    public synchronized void del() throws SQLException, ClassNotFoundException {
        for (int i = _mbOutEqpStatus.size() - 1; i >= 0; i--) {
            UTaggedRecEqpStatus taggedRecEqpStatus = new UTaggedRecEqpStatus();
            taggedRecEqpStatus = (UTaggedRecEqpStatus) _mbOutEqpStatus.elementAt(i);
            super.beginTransaction();
            PreparedStatement delPrepStmt = super.getDelPrepStmt();
            delPrepStmt.setInt(1, taggedRecEqpStatus.id);
            delPrepStmt.executeUpdate();
            super.endTransaction();
            _mbOutEqpStatus.remove(i);
        }
    }

    public synchronized void clear() throws SQLException, ClassNotFoundException {
        super.beginTransaction();
        PreparedStatement clearPrepStmt = this.getClearPrepStmt();
        clearPrepStmt.execute();
        super.endTransaction();
        _mbOutEqpStatus.clear();
    }

    public synchronized int getTaggedRecCount() {
        return _mbOutEqpStatus.size();
    }

    public synchronized UTaggedRecEqpStatus readTaggedRec(int index) {
        return (UTaggedRecEqpStatus) _mbOutEqpStatus.elementAt(index);
    }
*/
}