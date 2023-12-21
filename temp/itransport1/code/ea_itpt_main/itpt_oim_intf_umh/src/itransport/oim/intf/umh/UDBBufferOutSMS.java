package itransport.oim.intf.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Vector;

/**
 * <p>Title: UMH Interface - UDBBufferOutSMS</p>
 * <p>Description: Buffer interface to persistent storage for SMS messages received from contractors</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 3.0        20050328  TMY       Explicitly specify schema name for db table access
 * 5.2        20050423  TMY       Set index i in for-loop in del() to decrement instead of increment (bug fix)
 * 6.1.1      20051202  TMY       Rewrite class to support new implementation of parent class UDBOpBuffer
 */

class UTaggedRecSMSRecv {
    public int id = 0;
    public itransport.oim.intf.umh.corba.SMSRecv smsRecv = null;
    public UTaggedRecSMSRecv() {
        smsRecv = new itransport.oim.intf.umh.corba.SMSRecv();
    }
}

public class UDBBufferOutSMS extends UDBOpBuffer {
    private static final String _schemaName = "DBO";
    private static final String _tableName = "UMH_SEND_BUFFER_SMS";
    private static final String _seqName = "SEND_SMS_ID_SEQ";
    private static final String _insPrepStmtStr = "INSERT INTO " + _schemaName + "." + _tableName + " (ID, SMS_MESSAGE, RECEIVE_TIME) VALUES (?,?,?)";
    private static final String _updPrepStmtStr = "UPDATE " + _schemaName + "." + _tableName + " SET ID=?, SMS_MESSAGE=?, RECEIVE_TIME=? WHERE ID=?";
    private static final String _queryPrepStmtStr = "SELECT * FROM " + _schemaName + "." + _tableName + " ORDER BY RECEIVE_TIME";
    private static final String _delPrepStmtStr = "DELETE FROM " + _schemaName + "." + _tableName + " WHERE ID = ?";
    private static final String _clearPrepStmtStr = "DELETE FROM " + _schemaName + "." + _tableName;
    private static final String _idSeqPrepStmtStr = "SELECT " + _schemaName + "." + _seqName + ".nextval FROM dual";
    private static int _maxBatchSize = 0;

    public UDBBufferOutSMS() {
        _maxBatchSize = UConfigs.getBufferMaxBatchSize();
//        _maxBatchSize = 100;
    }

    /**
     * Retrieve the records in the table, subjected to a max of the predetermined
     * batch size (default 100).
     * @return A vector containing the tagged SMSRecv objects
     * @throws SQLException
     */
    @Override
	public synchronized Object get() throws SQLException {
        return execPrepStmtQuery(super.SQLSTMT_QUERY, _queryPrepStmtStr, _maxBatchSize, null);
/*
        Connection conn = null;
        PreparedStatement prepStmt = null;
        ResultSet rs = null;
        Vector taggedRecs = new Vector();

        conn = super.getConnection();
        if (conn != null) {
            try {
                super.beginTransaction(conn);
                prepStmt = conn.prepareStatement(_queryPrepStmtStr);
                rs = prepStmt.executeQuery();
                super.endTransaction(conn);

                int curBatchSize = 0;
                while (rs.next() && (curBatchSize < _maxBatchSize)) {
                    UTaggedRecSMSRecv taggedRecSMSRecv = new UTaggedRecSMSRecv();
                    taggedRecSMSRecv.id = rs.getInt(1);
                    taggedRecSMSRecv.smsRecv.Msg = rs.getString(2);
                    taggedRecSMSRecv.smsRecv.RecvDateTime = (rs.getTimestamp(3)).getTime();

                    taggedRecs.addElement(taggedRecSMSRecv);
                    curBatchSize++;
                }

                return taggedRecs;
            }
            catch (SQLException ex) {
                throw ex;
            }
            finally {
                super.releaseResources(rs, prepStmt);
                if (conn != null)
                    super.freeConnection(conn);
            }
        }
        else {
            // TODO: log failure to get db connection
            return null;
        }
*/
    }

    /**
     * Insert record(s) into the table
     * @param obj i) Vector containing the SMSRecv objects to be inserted, OR
     * ii) SMSRecv object to be inserted
     * @return Number of rows inserted
     * @throws SQLException
     */
    @Override
	public synchronized int put(Object obj) throws SQLException {
        int rowsInserted = 0;

        if (obj instanceof itransport.oim.intf.umh.corba.SMSRecv) {
            //rowsInserted = putBySMSRecv((umhinterface.UMH.SMSRecv) obj);
            rowsInserted = super.execPrepStmtUpdateByObj(super.SQLSTMT_INSERT, _insPrepStmtStr, obj);
        }
        else if (obj instanceof Vector) {
            //int[] insRes = putByVector((Vector) obj);
            int[] insRes = execPrepStmtUpdateByVector(super.SQLSTMT_INSERT, _insPrepStmtStr, (Vector) obj);
            rowsInserted = super.execRes2AffectedRowCnt(insRes);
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
        else if (obj instanceof UTaggedRecSMSRecv) {
            rowsUpdated = super.execPrepStmtUpdateByObj(super.SQLSTMT_UPDATE, _updPrepStmtStr, obj);
        }
        return rowsUpdated;
    }

    /**
     * Delete the specified record(s) from the table
     * @param obj i) Vector containing the UTaggedRecSMSRecv objects corresponding
     * to the records to be deleted; OR ii) UTaggedRecSMSRecv object corresponding
     * to the record to be deleted
     * @return Number of rows deleted
     * @throws SQLException
     */
    @Override
	public synchronized int del(Object obj) throws SQLException {
        int rowsDeleted = 0;

        if (obj instanceof Vector) {
            //int[] delRes = delByVector((Vector) obj);
            int[] delRes = super.execPrepStmtUpdateByVector(super.SQLSTMT_DELETE, _delPrepStmtStr, (Vector) obj);
            rowsDeleted = super.execRes2AffectedRowCnt(delRes);
        }
        else if (obj instanceof UTaggedRecSMSRecv) {
            //rowsDeleted = delByTaggedRecSMSRecv((UTaggedRecSMSRecv) obj);
            rowsDeleted = super.execPrepStmtUpdateByObj(super.SQLSTMT_DELETE, _delPrepStmtStr, obj);
        }

        return rowsDeleted;
    }

    /**
     * Delete a record from the table based on the unique ID associated with the
     * record
     * @param id Unique ID associated with the record to be deleted
     * @return Number of row deleted
     * @throws SQLException
     */
    public synchronized int del(int id) throws SQLException {
        Connection conn = null;
        PreparedStatement prepStmt = null;
        int rowsDeleted = 0;

        conn = super.getConnection();
        if (conn != null) {
            try {
                super.beginTransaction(conn);
                prepStmt = conn.prepareStatement(_delPrepStmtStr);
                prepStmt.setInt(1, id);
                rowsDeleted = prepStmt.executeUpdate();
                super.endTransaction(conn);
            }
            catch (SQLException ex) {
                if (conn != null)
                    super.rollback(conn);
                throw ex;
            }
            finally {
                super.releaseResources(null, prepStmt);
                if (conn != null)
                    super.freeConnection(conn);
            }
        }
        else {
            // TODO: log failure to get db connection
        }
        return rowsDeleted;
    }

    /**
     * Clear all records in the table
     * @return Number of rows deleted
     * @throws SQLException
     */
    public synchronized int clear() throws SQLException {
        return super.clear(_clearPrepStmtStr);
    }

    /**
     * Get a unique ID for identifying each record inserted into the table
     * @return A unique ID based on a sequence generator
     * @throws SQLException
     */
    private synchronized int getUniqueID() throws SQLException {
        return getUniqueID(_idSeqPrepStmtStr);
    }

    /**
     * Insert a record into the table based on the SMSRecv object input
     * @param smsRecv SMSRecv object containing information on the record to be
     * inserted
     * @return Number of row inserted
     * @throws SQLException
     */
/*
    private int putBySMSRecv(umhinterface.UMH.SMSRecv smsRecv) throws SQLException {
        Connection conn = null;
        PreparedStatement prepStmt = null;
        int rowsInserted = 0;

        conn = super.getConnection();
        if (conn != null) {
            try {
                super.beginTransaction(conn);
                prepStmt = conn.prepareStatement(_insPrepStmtStr);
                prepStmt.setInt(1, getUniqueID());
                prepStmt.setString(2, smsRecv.Msg);
                prepStmt.setTimestamp(3, new Timestamp(smsRecv.RecvDateTime));
                rowsInserted = prepStmt.executeUpdate();
                super.endTransaction(conn);
            }
            catch (SQLException ex) {
                if (conn != null)
                    super.rollback(conn);
                throw ex;
            }
            finally {
                super.releaseResources(null, prepStmt);
                if (conn != null)
                    super.freeConnection(conn);
            }
        }
        else {
            // TODO: log failure to get db connection
        }
        return rowsInserted;
    }
*/

    /**
     * Insert records into the table based on the Vector object input that stores
     * the SMSRecv objects
     * @param smsRecvs Vector containing the SMSRecv objects
     * @return int[] containing the insertion result for each SMSRecv object
     * @throws SQLException
     */
/*
    private int[] putByVector(Vector smsRecvs) throws SQLException {
        Connection conn = null;
        PreparedStatement prepStmt = null;
        int[] insRes = null;

        conn = super.getConnection();
        if (conn != null) {
            try {
                super.beginTransaction(conn);
                prepStmt = conn.prepareStatement(_insPrepStmtStr);

                int expInsCnt = (smsRecvs.size());
                for (int i=0; i<expInsCnt; i++) {
                    umhinterface.UMH.SMSRecv smsRecv = (umhinterface.UMH.SMSRecv) smsRecvs.elementAt(i);
                    prepStmt.setInt(1, getUniqueID());
                    prepStmt.setString(2, smsRecv.Msg);
                    prepStmt.setTimestamp(3, new Timestamp(smsRecv.RecvDateTime));
                    prepStmt.addBatch();
                }
                insRes = prepStmt.executeBatch();
                super.endTransaction(conn);
            }
            catch (SQLException ex) {
                if (conn != null)
                    super.rollback(conn);
                throw ex;
            }
            finally {
                super.releaseResources(null, prepStmt);
                if (conn != null)
                    super.freeConnection(conn);
            }
        }
        else {
            // TODO: log failure to get db connection
        }

        return insRes;
    }
*/

    /**
     * Update records in the table based on the UTaggedRecSMSRecv object input.
     * @param taggedRecSMSRecv Reference object for used in updating the records
     * @return Number of rows updated
     * @throws SQLException
     */
/*
    private int updateByTaggedRecSMSRecv(UTaggedRecSMSRecv taggedRecSMSRecv) throws SQLException {
        Connection conn = null;
        PreparedStatement prepStmt = null;
        int rowsUpdated = 0;

        conn = super.getConnection();
        if (conn != null) {
            try {
                super.beginTransaction(conn);
                prepStmt = conn.prepareStatement(_updPrepStmtStr);
                prepStmt.setInt(1, taggedRecSMSRecv.id);
                prepStmt.setString(2, taggedRecSMSRecv.smsRecv.Msg);
                prepStmt.setTimestamp(3, new Timestamp(taggedRecSMSRecv.smsRecv.RecvDateTime));
                prepStmt.setInt(4, taggedRecSMSRecv.id);
                rowsUpdated = prepStmt.executeUpdate();
                super.endTransaction(conn);
            }
            catch (SQLException ex) {
                if (conn != null)
                    super.rollback(conn);
                throw ex;
            }
            finally {
                super.releaseResources(null, prepStmt);
                if (conn != null)
                    super.freeConnection(conn);
            }
        }
        else {
            // TODO: log failure to get db connection
        }

        return rowsUpdated;
    }
*/

    /**
     * Update records in the table based on the UTaggedRecSMSRecv objects stored
     * in the Vector object input
     * @param smsRecvs Vector containing the UTaggedRecSMSRecv objects
     * @return int[] containing the update result based on each UTaggedRecSMSRecv
     * @throws SQLException
     */
/*
    private int[] updateByVector(Vector smsRecvs) throws SQLException {
        Connection conn = null;
        PreparedStatement prepStmt = null;
        int[] updRes = null;

        conn = super.getConnection();
        if (conn != null) {
            try {
                super.beginTransaction(conn);
                prepStmt = conn.prepareStatement(_updPrepStmtStr);

                int expUpdCnt = smsRecvs.size();
                for (int i=0; i<expUpdCnt; i++) {
                    UTaggedRecSMSRecv taggedRecSMSRecv = (UTaggedRecSMSRecv) smsRecvs.elementAt(i);
                    prepStmt.setInt(1, taggedRecSMSRecv.id);
                    prepStmt.setString(2, taggedRecSMSRecv.smsRecv.Msg);
                    prepStmt.setTimestamp(3, new Timestamp(taggedRecSMSRecv.smsRecv.RecvDateTime));
                    prepStmt.setInt(4, taggedRecSMSRecv.id);
                    prepStmt.addBatch();
                }
                updRes = prepStmt.executeBatch();
                super.endTransaction(conn);
            }
            catch (SQLException ex) {
                if (conn != null)
                    super.rollback(conn);
                throw ex;
            }
            finally {
                super.releaseResources(null, prepStmt);
                if (conn != null)
                    super.freeConnection(conn);
            }
        }
        else {
            // TODO: log failure to get db connection
        }

        return updRes;
    }
*/


    /**
     * Delete a record from the table based on the UTaggedRecSMSRecv object input
     * @param taggedRecSMSRecv UTaggedRecSMSRecv object corresponding to the record
     * to be deleted
     * @return Number of row deleted
     * @throws SQLException
     */
/*
    private int delByTaggedRecSMSRecv(UTaggedRecSMSRecv taggedRecSMSRecv) throws SQLException {
        return del(taggedRecSMSRecv.id);
    }
*/

    /**
     * Delete the records corresponding to the UTaggedRecSMSRecv objects stored
     * in the Vector object input
     * @param taggedRecs Vector containing the UTaggedRecSMSRecv objects corresponding
     * to the records to be deleted
     * @return int[] containing the result of deletion for each record
     * @throws SQLException
     */
/*
    private int[] delByVector(Vector taggedRecs) throws SQLException {
        Connection conn = null;
        PreparedStatement prepStmt = null;
        int[] delRes = null;

        conn = super.getConnection();
        if (conn != null) {
            try {
                super.beginTransaction(conn);
                prepStmt = conn.prepareStatement(_delPrepStmtStr);

                int expDelCnt = taggedRecs.size();
                for (int i = 0; i < expDelCnt; i++) {
                    UTaggedRecSMSRecv taggedRecSMSRecv = (UTaggedRecSMSRecv) taggedRecs.elementAt(i);
                    prepStmt.setInt(1, taggedRecSMSRecv.id);
                    prepStmt.addBatch();
                }
                delRes = prepStmt.executeBatch();
                super.endTransaction(conn);
            }
            catch (SQLException ex) {
                if (conn != null)
                    super.rollback(conn);
                throw ex;
            }
            finally {
                super.releaseResources(null, prepStmt);
                if (conn != null)
                    super.freeConnection(conn);
            }
        }
        else {
            // TODO: log failure to get db connection
        }
        return delRes;
    }
*/

    @Override
	protected PreparedStatement setPrepStmt(int sqlStmtType, PreparedStatement prepStmt, Object obj) throws SQLException {
        switch(sqlStmtType) {
            case SQLSTMT_QUERY: {
                // no setting required for query all
                break;
            }
            case SQLSTMT_INSERT: {
                itransport.oim.intf.umh.corba.SMSRecv smsRecv = (itransport.oim.intf.umh.corba.SMSRecv) obj;
                prepStmt.setInt(1, getUniqueID());
                prepStmt.setString(2, smsRecv.Msg);
                prepStmt.setTimestamp(3, new Timestamp(smsRecv.RecvDateTime));
                break;
            }
            case SQLSTMT_UPDATE: {
                UTaggedRecSMSRecv taggedRecSMSRecv = (UTaggedRecSMSRecv) obj;
                prepStmt.setInt(1, taggedRecSMSRecv.id);
                prepStmt.setString(2, taggedRecSMSRecv.smsRecv.Msg);
                prepStmt.setTimestamp(3, new Timestamp(taggedRecSMSRecv.smsRecv.RecvDateTime));
                prepStmt.setInt(4, taggedRecSMSRecv.id);
                break;
            }
            case SQLSTMT_DELETE: {
                UTaggedRecSMSRecv taggedRecSMSRecv = (UTaggedRecSMSRecv) obj;
                prepStmt.setInt(1, taggedRecSMSRecv.id);
                break;
            }
            default: {
                // log unhandled SQL statement type
                break;
            }
        }
        return prepStmt;
    }

    @Override
	protected Object extractObjFromResultSet(ResultSet rs) throws SQLException {
        UTaggedRecSMSRecv taggedRecSMSRecv = new UTaggedRecSMSRecv();
        taggedRecSMSRecv.id = rs.getInt(1);
        taggedRecSMSRecv.smsRecv.Msg = rs.getString(2);
        taggedRecSMSRecv.smsRecv.RecvDateTime = (rs.getTimestamp(3)).getTime();
        return taggedRecSMSRecv;
    }
/*
    public static void main(String[] args) {
        UDBConnectionManager.driverNames = new String[1];
        UDBConnectionManager.driverNames[0] = "oracle.jdbc.OracleDriver";

        UDBConnectionManager.poolPropsHolders = new DBConnectionPoolPropsHolder[1];
        UDBConnectionManager.poolPropsHolders[0] = new DBConnectionPoolPropsHolder(UConsts.DB_CONNPOOLNAME_OPE, "jdbc:oracle:thin:@10.66.66.12:1521:tt0103", "DBO", "DBO12345", 20);

        UDBConnectionManager connMgr = UDBConnectionManager.getInstance();
        UDBBufferOutSMS bufferOutSMS = new UDBBufferOutSMS();

        // test table insertion
        int rowsInserted = 0;
        try {
            for (int i=0; i<10; i++) {
                itransport.oim.intf.umh.corba.SMSRecv smsRecv = new itransport.oim.intf.umh.corba.SMSRecv(System.currentTimeMillis(), "Test message " + i);
                rowsInserted += bufferOutSMS.put(smsRecv);
            }
            log(rowsInserted + " rows inserted by SMSRecv into " + _schemaName + "." + _tableName);

            Vector smsRecvs = new Vector();
            for (int i=100; i<110; i++) {
                itransport.oim.intf.umh.corba.SMSRecv smsRecv = new itransport.oim.intf.umh.corba.SMSRecv(System.currentTimeMillis(), "Test message " + i);
                smsRecvs.add(smsRecv);
            }
            int rowsInsertedByVector = bufferOutSMS.put(smsRecvs);
            rowsInserted += rowsInsertedByVector;
            log(rowsInsertedByVector + " rows inserted by vector into " + _schemaName + "." + _tableName);
            log("Total of " + rowsInserted + " rows inserted into " + _schemaName + "." + _tableName);
        }
        catch (SQLException ex) {
            log(ex);
        }

        // test table query
        Vector taggedRecs = null;
        try {
            taggedRecs = (Vector) bufferOutSMS.get();
            for (int i = 0; i<taggedRecs.size(); i++) {
                UTaggedRecSMSRecv taggedSMSRecv = (UTaggedRecSMSRecv) taggedRecs.elementAt(i);
                log("taggedRecSMSRecv.id = " + taggedSMSRecv.id);
                log(taggedSMSRecv.smsRecv.toString());
            }
            log(taggedRecs.size() + " records found");
        }
        catch (SQLException ex1) {
            log(ex1);
        }

        // test table update
        Vector taggedUpdRecs = new Vector();
        int rowsUpdated = 0;
        try {
            int updByVectorCnt = java.lang.Math.min(taggedRecs.size(), 5);
            for (int i = 0; i < updByVectorCnt; i++) {
                UTaggedRecSMSRecv refTaggedRecSMSRecv = (UTaggedRecSMSRecv) taggedRecs.elementAt(i);
                UTaggedRecSMSRecv taggedRecSMSRecv = new UTaggedRecSMSRecv();
                taggedRecSMSRecv.id = refTaggedRecSMSRecv.id;
                taggedRecSMSRecv.smsRecv = new itransport.oim.intf.umh.corba.SMSRecv(refTaggedRecSMSRecv.smsRecv.RecvDateTime, "Updated test message " + i);
                taggedUpdRecs.addElement(taggedRecSMSRecv);
            }
            rowsUpdated = bufferOutSMS.update(taggedUpdRecs);
            log(rowsUpdated + " rows updated by vector in " + _schemaName + "." + _tableName);

            int rowsUpdByTaggedRec = 0;
            int updByTaggedRecCnt = java.lang.Math.min(taggedRecs.size() - updByVectorCnt, 5);
            for (int i=updByVectorCnt; i< updByVectorCnt + updByTaggedRecCnt; i++) {
                UTaggedRecSMSRecv refTaggedRecSMSRecv = (UTaggedRecSMSRecv) taggedRecs.elementAt(i);
                UTaggedRecSMSRecv taggedRecSMSRecv = new UTaggedRecSMSRecv();
                taggedRecSMSRecv.id = refTaggedRecSMSRecv.id;
                taggedRecSMSRecv.smsRecv = new itransport.oim.intf.umh.corba.SMSRecv(refTaggedRecSMSRecv.smsRecv.RecvDateTime, "Updated test message " + i);
                rowsUpdByTaggedRec += bufferOutSMS.update(taggedRecSMSRecv);
            }
            rowsUpdated += rowsUpdByTaggedRec;
            log(rowsUpdByTaggedRec + " rows updated by tagged record in " + _schemaName + "." + _tableName);
        }
        catch (SQLException ex5) {
            log(ex5);
        }


        Vector newTaggedRecs = null;
        try {
            newTaggedRecs = (Vector) bufferOutSMS.get();
            for (int i = 0; i<newTaggedRecs.size(); i++) {
                UTaggedRecSMSRecv taggedSMSRecv = (UTaggedRecSMSRecv) newTaggedRecs.elementAt(i);
                log("taggedRecSMSRecv.id = " + taggedSMSRecv.id);
                log(taggedSMSRecv.smsRecv.toString());
            }
            log(newTaggedRecs.size() + " records found");
        }
        catch (SQLException ex6) {
            log(ex6);
        }

        // test table record deletion
        Vector taggedDelRecs = new Vector();
        int rowsDeleted = 0;
        try {
            int delByVectorCnt = java.lang.Math.min(taggedRecs.size(),5);
            for (int i=0; i<delByVectorCnt; i++) {
                taggedDelRecs.add(taggedRecs.elementAt(i));
            }
            rowsDeleted = bufferOutSMS.del(taggedDelRecs);
            log(rowsDeleted + " rows deleted by vector from " + _schemaName + "." + _tableName);

            int delByTaggedRecCnt = java.lang.Math.min((taggedRecs.size() - delByVectorCnt),5);
            int rowsDelByTaggedRec = 0;
            for (int i=delByVectorCnt; i<delByVectorCnt + delByTaggedRecCnt; i++) {
                UTaggedRecSMSRecv taggedRec = (UTaggedRecSMSRecv) (taggedRecs.elementAt(i));
                rowsDelByTaggedRec += bufferOutSMS.del(taggedRec);
            }
            rowsDeleted += rowsDelByTaggedRec;
            log(rowsDelByTaggedRec + " rows deleted by tagged record from " + _schemaName + "." + _tableName);

            int delByID = java.lang.Math.min((taggedRecs.size() - delByVectorCnt - delByTaggedRecCnt), 5);
            int rowsDelByID = 0;
            for (int i=delByVectorCnt + delByTaggedRecCnt; i<delByVectorCnt + delByTaggedRecCnt + delByID; i++) {
                UTaggedRecSMSRecv taggedRec = (UTaggedRecSMSRecv) (taggedRecs.elementAt(i));
                rowsDelByID += bufferOutSMS.del(taggedRec.id);
            }
            rowsDeleted += rowsDelByID;
            log(rowsDelByID + " rows deleted by ID from " + _schemaName + "." + _tableName);
            log("Total of " + rowsDeleted + " rows deleted from " + _schemaName + "." + _tableName);
        }
        catch (SQLException ex2) {
            log(ex2);
        }

        // test clearing of table
        try {
            int rowsCleared = bufferOutSMS.clear();
            log(rowsCleared + " rows cleared from " + _schemaName + "." + _tableName);
        }
        catch (SQLException ex3) {
            log(ex3);
        }

        Vector taggedRemRecs = null;
        try {
            taggedRemRecs = (Vector) bufferOutSMS.get();
            for (int i=0; i<taggedRemRecs.size(); i++) {
                UTaggedRecSMSRecv taggedSMSRecv = (UTaggedRecSMSRecv) taggedRemRecs.elementAt(i);
                log("taggedRecSMSRecv.id = " + taggedSMSRecv.id);
                log(taggedSMSRecv.smsRecv.toString());
            }
            log(taggedRemRecs.size() + " records remain");
        }
        catch (SQLException ex4) {
            log(ex4);
        }

        connMgr.release();
        System.exit(0);
    }
*/

/*
    public synchronized void put(Vector data) throws SQLException, ClassNotFoundException {
        for (int i = 0; i < data.size(); i++) {
            umhinterface.UMH.SMSRecv smsRecv = (umhinterface.UMH.SMSRecv) data.elementAt(i);
            this.beginTransaction();
            PreparedStatement insPrepStmt = super.getInsPrepStmt();
            insPrepStmt.setInt(1, super.getUniqueID());
            insPrepStmt.setString(2, smsRecv.Msg);
            insPrepStmt.setTimestamp(3, new Timestamp(smsRecv.RecvDateTime));
            insPrepStmt.executeUpdate();
            this.endTransaction();
        }
    }

    public synchronized void get() throws SQLException, ClassNotFoundException {
        super.beginTransaction();
        PreparedStatement queryPrepStmt = super.getQueryPrepStmt();
        ResultSet rs = queryPrepStmt.executeQuery();
        super.endTransaction();
        int curBatchSize = 0;
        while (rs.next() && (curBatchSize < _maxBatchSize)) {
            UTaggedRecSMSRecv taggedRecSMSRecv = new UTaggedRecSMSRecv();
            taggedRecSMSRecv.id = rs.getInt(1);
            taggedRecSMSRecv.smsRecv.Msg = rs.getString(2);
            taggedRecSMSRecv.smsRecv.RecvDateTime = (rs.getTimestamp(3)).getTime();

            _mbOutSMS.put(taggedRecSMSRecv);
            curBatchSize++;
        }
    }

    public synchronized void del() throws SQLException, ClassNotFoundException {
        // [20050423] TMY: set index i to decrement instead of increment (bug fix)
        for (int i = _mbOutSMS.size() - 1; i >= 0; i--) {
            UTaggedRecSMSRecv taggedRecSMSRecv = new UTaggedRecSMSRecv();
            taggedRecSMSRecv = (UTaggedRecSMSRecv) _mbOutSMS.elementAt(i);
            super.beginTransaction();
            PreparedStatement delPrepStmt = this.getDelPrepStmt();
            delPrepStmt.setInt(1, taggedRecSMSRecv.id);
            delPrepStmt.executeUpdate();
            super.endTransaction();
            _mbOutSMS.remove(i);
        }
    }

    public synchronized void clear() throws SQLException, ClassNotFoundException {
        super.beginTransaction();
        PreparedStatement clearPrepStmt = this.getClearPrepStmt();
        clearPrepStmt.execute();
        super.endTransaction();
        _mbOutSMS.clear();
    }

    public synchronized int getTaggedRecCount() {
        return _mbOutSMS.size();
    }

    public synchronized UTaggedRecSMSRecv readTaggedRec(int index) {
        return (UTaggedRecSMSRecv) _mbOutSMS.elementAt(index);
    }
*/
}