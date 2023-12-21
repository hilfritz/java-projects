package itransport.oim.intf.umh;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

/**
 * <p>Title: UMH Interface - UDBBufferInSMS</p>
 * <p>Description: Interface to persistent storage for storing SMS send requests from UMH</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.2.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 3.0        20050323  TMY       load existing sms records in UMH_TELALERT_SMS upon startup
 * 3.0        20050328  TMY       Explicitly specify schema name for db table access
 * 6.1.1      20051202  TMY       Rewrite class to support new implementation of parent class UDBOpBuffer
 * 6.2.1      20060118  TMY       For del() methods, execute SQL statement for deletion based on sequence number independently from the deletion from cache
 */

class UTaggedRecSMS {
    public int id = 0;
    public String message = "";
    public String phoneNo = "";
}

public class UDBBufferInSMS extends UDBOpBuffer {
	
    private static final String _schemaName = "DBO";
    private static final String _tableName = "UMH_TELALERT_SMS"; // receive buffer for SMSSend array from UMH
    private static final String _seqName = "TELALERT_SMS_ID_SEQ";
    private static final String _queryPrepStmtStr = "SELECT * FROM " + _schemaName + "." + _tableName;
    private static final String _insPrepStmtStr = "INSERT INTO " + _schemaName + "." + _tableName + " (ID, MESSAGE, PHONE_NO) VALUES (?,?,?)";
    private static final String _updPrepStmtStr = "UPDATE " + _schemaName + "." + _tableName + " SET ID=?, MESSAGE=?, PHONE_NO=? WHERE ID=?";
    private static final String _delPrepStmtStr = "DELETE FROM " + _schemaName + "." + _tableName + " WHERE ID = ?";
    private static final String _clearPrepStmtStr = "DELETE FROM " + _schemaName + "." + _tableName;
    private static final String _idSeqPrepStmtStr = "SELECT " + _schemaName + "." + _seqName + ".nextval FROM dual";
    private static final int _maxBatchSize = 1; // retrieve SMS records one at a time

    private static Vector _cache = null; // FIFO cache (synchronized with DBO.UMH_TELALERT_SMS) for faster retrieval of records

    public UDBBufferInSMS() {
       _cache = new Vector();
    }

    @Override
	public synchronized Object get() throws SQLException {
        reSyncCache();
        return _cache.clone();
        //return super.execPrepStmtQuery(super.SQLSTMT_QUERY, _queryPrepStmtStr, _maxBatchSize, null);
    }

    public synchronized Object getObjFromCache() {
        if (_cache.size() > 0)
            return _cache.firstElement(); // FIFO cache
        else
            return null;
    }

    public synchronized void reSyncCache() throws SQLException {
        _cache.clear();
        Vector taggedRecs = super.execPrepStmtQuery(super.SQLSTMT_QUERY, _queryPrepStmtStr, 0, null);
        if (taggedRecs != null) {
            int taggedRecCnt = taggedRecs.size();
            for (int i=0; i<taggedRecCnt; i++) {
                UTaggedRecSMS taggedRecSMS = (UTaggedRecSMS) taggedRecs.elementAt(i);
                _cache.addElement(taggedRecSMS);
            }
        }
    }

    private int putBySMSSend(itransport.oim.intf.umh.corba.SMSSend smsSend) throws SQLException {
        int rowsInserted = 0;

        if ( (smsSend != null) && (smsSend.PhoneNos != null) && (smsSend.PhoneNos.length > 0)) {
            Vector taggedRecs = new Vector();
            int phoneNumCnt = smsSend.PhoneNos.length;
            for (int i = 0; i < phoneNumCnt; i++) {
                UTaggedRecSMS taggedRecSMS = new UTaggedRecSMS();
                taggedRecSMS.id = getUniqueID();
                taggedRecSMS.message = smsSend.Msg;
                taggedRecSMS.phoneNo = smsSend.PhoneNos[i];
                taggedRecs.addElement(taggedRecSMS);

                _cache.addElement(taggedRecSMS);
            }
            int[] insRes = super.execPrepStmtUpdateByVector(super.SQLSTMT_INSERT, _insPrepStmtStr, taggedRecs);
            rowsInserted = super.execRes2AffectedRowCnt(insRes);
        }

        return rowsInserted;
    }

    private int[] putBySMSSendArray(itransport.oim.intf.umh.corba.SMSSend[] smsSendArray) throws SQLException {
        int[] insRes = null;

        if (smsSendArray != null) {
            Vector taggedRecs = new Vector();
            int smsSendArraySize = smsSendArray.length;
            for (int i = 0; i < smsSendArraySize; i++) {
                if ( (smsSendArray[i] != null) && (smsSendArray[i].PhoneNos != null) &&
                    (smsSendArray[i].PhoneNos.length > 0)) {
                    int phoneNumCnt = smsSendArray[i].PhoneNos.length;
                    for (int j = 0; j < phoneNumCnt; j++) {
                        UTaggedRecSMS taggedRecSMS = new UTaggedRecSMS();
                        taggedRecSMS.id = getUniqueID();
                        taggedRecSMS.message = smsSendArray[i].Msg;
                        taggedRecSMS.phoneNo = smsSendArray[i].PhoneNos[j];
                        taggedRecs.addElement(taggedRecSMS);

                        _cache.addElement(taggedRecSMS);
                    }
                }
            }
            insRes = super.execPrepStmtUpdateByVector(super.SQLSTMT_INSERT, _insPrepStmtStr, taggedRecs);
        }

        return insRes;
    }

    private int[] putByTaggedRecSMSVector(Vector taggedRecs) throws SQLException {
        int[] insRes = null;

        if ((taggedRecs != null) && (taggedRecs.size() > 0)) {
            int taggedRecCnt = taggedRecs.size();
            for (int i=0; i<taggedRecCnt; i++) {
                UTaggedRecSMS taggedRecSMS = (UTaggedRecSMS) taggedRecs.elementAt(i);
                taggedRecSMS.id = getUniqueID();
                taggedRecs.setElementAt(taggedRecSMS, i);

                _cache.addElement(taggedRecSMS);
            }
            insRes = super.execPrepStmtUpdateByVector(super.SQLSTMT_INSERT, _insPrepStmtStr, taggedRecs);
        }

        return insRes;
    }

    @Override
	public synchronized int put(Object obj) throws SQLException {
        int rowsInserted = 0;

        Vector backupCache = (Vector) _cache.clone();
        try {
            if (obj instanceof itransport.oim.intf.umh.corba.SMSSend[]) {
                int[] insRes = putBySMSSendArray((itransport.oim.intf.umh.corba.SMSSend[]) obj);
                rowsInserted = super.execRes2AffectedRowCnt(insRes);
            }
            else if (obj instanceof itransport.oim.intf.umh.corba.SMSSend) {
                rowsInserted = putBySMSSend((itransport.oim.intf.umh.corba.SMSSend) obj);
            }
            else if (obj instanceof Vector) {
                int[] insRes = putByTaggedRecSMSVector((Vector) obj);
                rowsInserted = super.execRes2AffectedRowCnt(insRes);
            }
        }
        catch (SQLException ex) {
            // restore cache to state before insertion
            _cache = backupCache;
            throw ex;
        }

        return rowsInserted;
    }

    private int getObjIndexInCache(Object obj) {
        UTaggedRecSMS delRecSMS = (UTaggedRecSMS) obj;
        int index = -1;

        int cacheSize = _cache.size();
/*
        Object[] taggedRecs = _cache.toArray();
        for (int i=0; i<cacheSize; i++) {
            if (((UTaggedRecSMS) taggedRecs[i]).id == delRecSMS.id) {
                index = i;
                break;
            }
        }
*/

        for (int i=0; i<cacheSize; i++) {
            UTaggedRecSMS taggedRecSMS = (UTaggedRecSMS) _cache.elementAt(i);
            if (taggedRecSMS.id == delRecSMS.id) {
                index = i;
                break;
            }
        }

        // log content of cache
        StringBuffer content = new StringBuffer();
        for (int i=0; i<cacheSize; i++) {
            UTaggedRecSMS taggedRecSMS = (UTaggedRecSMS) _cache.elementAt(i);
            StringBuffer contentElt = new StringBuffer();
            contentElt.append("{ID=" + taggedRecSMS.id);
            contentElt.append(", Msg=" + taggedRecSMS.message);
            contentElt.append(", PhoneNo=" + taggedRecSMS.phoneNo + "}");
            String contentEltStr = (i == cacheSize - 1) ? contentElt.toString() : contentElt.toString() + "; ";
            content.append(contentEltStr);
        }
        _log.debug("Cache index for ID=" + delRecSMS.id + " is " + index + ". Cache content: {" + content.toString() + "}", "", 0);

        return index;
    }

    private Object delObjFromCache(Object obj) {
        int index = getObjIndexInCache(obj);
        if (index >= 0)
            return _cache.remove(index);
        else
            return null;
    }

    private Vector delObjsFromCache(Vector objs) {
        Vector verifiedObjs = new Vector();
        int delObjCnt = objs.size();
        if (delObjCnt > 0) {
            for (int i=0; i<delObjCnt; i++) {
                Object delObj = delObjFromCache(objs.elementAt(i));
                if (delObj != null) {
                    UTaggedRecSMS taggedRecSMS = (UTaggedRecSMS) delObj;
                    verifiedObjs.addElement(taggedRecSMS);
                }
            }
        }
        return verifiedObjs;
    }

    private Object updateObjInCache(Object obj) {
        int index = getObjIndexInCache(obj);
        if (index >= 0)
            return _cache.set(index, obj);
        else
            return null;
    }

    private Vector updateObjsInCache(Vector objs) {
        Vector oldTaggedRecs = new Vector();
        int newObjCnt = objs.size();
        Object[] newTaggedRecs = new Object[objs.size()];
        objs.copyInto(newTaggedRecs);
        for (int i=0; i<newObjCnt; i++) {
            Object oldTaggedRec = updateObjInCache(newTaggedRecs[i]);
            if (oldTaggedRec != null)
                oldTaggedRecs.addElement(oldTaggedRec);
        }

        return oldTaggedRecs;
    }

    @Override
	public synchronized int update(Object obj) throws SQLException {
        int rowsUpdated = 0;

        if (obj instanceof Vector) {
            int[] updRes = super.execPrepStmtUpdateByVector(super.SQLSTMT_UPDATE, _updPrepStmtStr, (Vector) obj);
            rowsUpdated = super.execRes2AffectedRowCnt(updRes);
        }
        else if (obj instanceof UTaggedRecSMS) {
            rowsUpdated = super.execPrepStmtUpdateByObj(super.SQLSTMT_UPDATE, _updPrepStmtStr, obj);
        }

        return rowsUpdated;
    }

    @Override
	public synchronized int del(Object obj) throws SQLException {
        int rowsDeleted = 0;

        Vector backupCache = (Vector) _cache.clone();
        try {
            if (obj instanceof Vector) {
                Vector verifiedObjs = delObjsFromCache((Vector) obj);
                if (verifiedObjs.size() > 0) {
                    int[] delRes = super.execPrepStmtUpdateByVector(super.SQLSTMT_DELETE, _delPrepStmtStr, verifiedObjs);
                    rowsDeleted = super.execRes2AffectedRowCnt(delRes);
                }
            }
            else if (obj instanceof UTaggedRecSMS) {
                // [20060118] TMY: execute SQL statement for deletion based on sequence number independently from the deletion from cache
                delObjFromCache(obj);
                rowsDeleted = super.execPrepStmtUpdateByObj(super.SQLSTMT_DELETE, _delPrepStmtStr, obj);
            }
        }
        catch (SQLException ex) {
            // restore cache to state before deletion
            _cache = backupCache;
            throw ex;
        }

        return rowsDeleted;
    }

    public synchronized int del(int id) throws SQLException {
        int rowsDeleted = 0;

        Vector backupCache = (Vector) _cache.clone();
        UTaggedRecSMS taggedRecSMS = new UTaggedRecSMS();
        taggedRecSMS.id = id;
        try {
            // [20060118] TMY: execute SQL statement for deletion based on sequence number independently from the deletion from cache
            delObjFromCache(taggedRecSMS);
            rowsDeleted = super.execPrepStmtUpdateByObj(super.SQLSTMT_DELETE, _delPrepStmtStr, taggedRecSMS);
        }
        catch (SQLException ex) {
            // restore cache to state before deletion
            _cache = backupCache;
            throw ex;
        }

        return rowsDeleted;
    }

    @Override
	protected Object extractObjFromResultSet(ResultSet rs) throws SQLException {
        UTaggedRecSMS taggedRecSMS = new UTaggedRecSMS();
        taggedRecSMS.id = rs.getInt(1);
        taggedRecSMS.message = rs.getString(2);
        taggedRecSMS.phoneNo = rs.getString(3);
        return taggedRecSMS;
    }

    @Override
	protected PreparedStatement setPrepStmt(int sqlStmtType, PreparedStatement prepStmt, Object obj) throws SQLException {
        switch(sqlStmtType) {
            case SQLSTMT_QUERY: {
                // no setting required for query all
                break;
            }
            case SQLSTMT_INSERT: {
                UTaggedRecSMS taggedRecSMS = (UTaggedRecSMS) obj;
                prepStmt.setInt(1, taggedRecSMS.id);
                prepStmt.setString(2, taggedRecSMS.message);
                prepStmt.setString(3, taggedRecSMS.phoneNo);
                break;
            }
            case SQLSTMT_UPDATE: {
                UTaggedRecSMS taggedRecSMS = (UTaggedRecSMS) obj;
                prepStmt.setInt(1, taggedRecSMS.id);
                prepStmt.setString(2, taggedRecSMS.message);
                prepStmt.setString(3, taggedRecSMS.phoneNo);
                prepStmt.setInt(4, taggedRecSMS.id);
                break;
            }
            case SQLSTMT_DELETE: {
                UTaggedRecSMS taggedRecSMS = (UTaggedRecSMS) obj;
                prepStmt.setInt(1, taggedRecSMS.id);
                break;
            }
            default: {
                // log unhandled SQL statement type
                break;
            }
        }
        return prepStmt;
    }


    public synchronized int clear() throws SQLException {
        Vector backupCache = (Vector) _cache.clone();
        try {
            _cache.clear();
            return super.clear(_clearPrepStmtStr);
        }
        catch (SQLException ex) {
            // restore cache to state before deletion
            _cache = backupCache;
            throw ex;
        }
    }

    private synchronized int getUniqueID() throws SQLException {
        return getUniqueID(_idSeqPrepStmtStr);
    }

/*
    public static void main(String[] args) {
        UDBConnectionManager.driverNames = new String[1];
        UDBConnectionManager.driverNames[0] = "oracle.jdbc.OracleDriver";

        UDBConnectionManager.poolPropsHolders = new DBConnectionPoolPropsHolder[1];
        UDBConnectionManager.poolPropsHolders[0] = new DBConnectionPoolPropsHolder(UConsts.DB_CONNPOOLNAME_OPE, "jdbc:oracle:thin:@10.66.66.12:1521:tt0103", "DBO", "DBO12345", 20);

        UDBConnectionManager connMgr = UDBConnectionManager.getInstance();
        UDBBufferInSMS bufferInSMS = new UDBBufferInSMS();

        // test insertion of record by SMSSend
        try {
            int rowsInsBySMSSend = 0;
            for (int i = 0; i < 5; i++) {
                itransport.oim.intf.umh.corba.SMSSend sms = new itransport.oim.intf.umh.corba.SMSSend();
                sms.Msg = "Test message " + i;
                sms.PhoneNos = new String[2];
                sms.PhoneNos[0] = "12345678";
                sms.PhoneNos[1] = "87654321";
                rowsInsBySMSSend += bufferInSMS.put(sms);
            }
            log(rowsInsBySMSSend + " rows inserted by SMSSend");

            int rowsInsBySMSSendArray = 0;
            itransport.oim.intf.umh.corba.SMSSend[] smsSendArray = new itransport.oim.intf.umh.corba.SMSSend[5];
            for (int i = 0; i < smsSendArray.length; i++) {
                smsSendArray[i] = new itransport.oim.intf.umh.corba.SMSSend();
                smsSendArray[i].Msg = "Test message " + rowsInsBySMSSend + i;
                smsSendArray[i].PhoneNos = new String[2];
                smsSendArray[i].PhoneNos[0] = "12345678";
                smsSendArray[i].PhoneNos[1] = "87654321";
            }
            rowsInsBySMSSendArray = bufferInSMS.put(smsSendArray);
            log(rowsInsBySMSSendArray + " rows inserted by SMSSendArray");

            int rowsInsByVector = 0;
            Vector taggedRecs = new Vector();
            for (int i = rowsInsBySMSSend + rowsInsBySMSSendArray;
                 i < rowsInsBySMSSend + rowsInsBySMSSendArray + 10; i++) {
                UTaggedRecSMS taggedRec = new UTaggedRecSMS();
                taggedRec.message = "Test message " + i;
                taggedRec.phoneNo = "11112222";
                taggedRecs.addElement(taggedRec);
            }
            rowsInsByVector = bufferInSMS.put(taggedRecs);
            log(rowsInsByVector + " rows inserted by Vector");
            int rowsInserted = rowsInsBySMSSend + rowsInsBySMSSendArray + rowsInsByVector;
            log("Total of " + rowsInserted + " rows inserted");
        }
        catch (SQLException ex) {
            log(ex);
        }

        // test query record
        Vector taggedRecs = null;
        try {
            for (int i=0; i<_cache.size(); i++) {
                UTaggedRecSMS taggedRecCache = (UTaggedRecSMS) _cache.elementAt(i);
                log("Cache item: id=" + taggedRecCache.id + ", message=" + taggedRecCache.message + ", phoneNo=" + taggedRecCache.phoneNo);
            }

            UTaggedRecSMS taggedRec1 = (UTaggedRecSMS) bufferInSMS.getObjFromCache();
            log("First record: id=" + taggedRec1.id + ", message=" + taggedRec1.message + ", phoneNo=" + taggedRec1.phoneNo);

            taggedRecs = (Vector) bufferInSMS.get();
            for (int i = 0; i < taggedRecs.size(); i++) {
                UTaggedRecSMS taggedRec = (UTaggedRecSMS) taggedRecs.elementAt(i);
                log("All records: id=" + taggedRec.id + ", message=" + taggedRec.message + ", phoneNo=" +
                    taggedRec.phoneNo);
            }
            log(taggedRecs.size() + " rows found");

            UTaggedRecSMS taggedRec1a = (UTaggedRecSMS) bufferInSMS.getObjFromCache();
            log("First record: id=" + taggedRec1a.id + ", message=" + taggedRec1a.message + ", phoneNo=" + taggedRec1a.phoneNo);
        }
        catch (SQLException ex1) {
            log(ex1);
        }

        // test update record by Vector
        try {
            if ( (taggedRecs != null) && (taggedRecs.size() > 3)) {
                UTaggedRecSMS taggedRec1 = (UTaggedRecSMS) taggedRecs.elementAt(0);
                taggedRec1.message = "Updated message 0";
                UTaggedRecSMS taggedRec2 = (UTaggedRecSMS) taggedRecs.elementAt(1);
                taggedRec2.message = "Updated message 1";
                UTaggedRecSMS taggedRec3 = (UTaggedRecSMS) taggedRecs.elementAt(2);
                taggedRec3.message = "Updated message 2";

                int rowsUpdByTaggedRec = bufferInSMS.update(taggedRec1);
                log(rowsUpdByTaggedRec + " rows updated by UTaggedRecSMS");

                Vector updTaggedRecs = new Vector();
                updTaggedRecs.addElement(taggedRec2);
                updTaggedRecs.addElement(taggedRec3);
                int rowsUpdByVector = bufferInSMS.update(updTaggedRecs);
                log(rowsUpdByVector + " rows updated by Vector");
            }
        }
        catch (SQLException ex2) {
            log(ex2);
        }

        try {
            for (int i=0; i<_cache.size(); i++) {
                UTaggedRecSMS taggedRecCache = (UTaggedRecSMS) _cache.elementAt(i);
                log("Cache item: id=" + taggedRecCache.id + ", message=" + taggedRecCache.message + ", phoneNo=" + taggedRecCache.phoneNo);
            }

            UTaggedRecSMS taggedRec1 = (UTaggedRecSMS) bufferInSMS.getObjFromCache();
            log("First record: id=" + taggedRec1.id + ", message=" + taggedRec1.message + ", phoneNo=" + taggedRec1.phoneNo);

            taggedRecs = (Vector) bufferInSMS.get();
            for (int i = 0; i < taggedRecs.size(); i++) {
                UTaggedRecSMS taggedRec = (UTaggedRecSMS) taggedRecs.elementAt(i);
                log("All records: id=" + taggedRec.id + ", message=" + taggedRec.message + ", phoneNo=" +
                    taggedRec.phoneNo);
            }
            log(taggedRecs.size() + " rows found");

            UTaggedRecSMS taggedRec1a = (UTaggedRecSMS) bufferInSMS.getObjFromCache();
            log("First record: id=" + taggedRec1a.id + ", message=" + taggedRec1a.message + ", phoneNo=" + taggedRec1a.phoneNo);
        }
        catch (SQLException ex3) {
            log(ex3);
        }


        // test deletion
        try {
            int rowsDelByTaggedRec = 0;
            for (int i = 0; i < 5; i++) {
                UTaggedRecSMS taggedRec = (UTaggedRecSMS) taggedRecs.elementAt(i);
                rowsDelByTaggedRec += bufferInSMS.del(taggedRec);
            }
            log(rowsDelByTaggedRec + " rows deleted by UTaggedRecSMS");

            int rowsDelByVector = 0;
            Vector delTaggedRecs = new Vector();
            for (int i = rowsDelByTaggedRec; i < rowsDelByTaggedRec + 5; i++) {
                UTaggedRecSMS taggedRec = (UTaggedRecSMS) taggedRecs.elementAt(i);
                delTaggedRecs.addElement(taggedRec);
            }
            rowsDelByVector = bufferInSMS.del(delTaggedRecs);
            log(rowsDelByVector + " rows deleted by Vector");

            int rowsDelByID = 0;
            for (int i = rowsDelByTaggedRec + rowsDelByVector; i < rowsDelByTaggedRec + rowsDelByVector + 5; i++) {
                UTaggedRecSMS taggedRec = (UTaggedRecSMS) taggedRecs.elementAt(i);
                rowsDelByID += bufferInSMS.del(taggedRec.id);
            }
            log(rowsDelByID + " rows deleted by ID");

            int rowsDeleted = rowsDelByTaggedRec + rowsDelByVector + rowsDelByID;
            log("Total of " + rowsDeleted + " rows deleted");
        }
        catch (SQLException ex4) {
            log(ex4);
        }

        // test clearing records
        try {
            log(bufferInSMS.clear() + " rows cleared");
        }
        catch (SQLException ex5) {
            log(ex5);
        }


        try {
            Vector queryTaggedRecs = (Vector) bufferInSMS.get();
            log(queryTaggedRecs.size() + " rows remain");
        }
        catch (SQLException ex6) {
            log(ex6);
        }

        connMgr.release();
        System.exit(0);
    }
*/
}