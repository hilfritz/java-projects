package itransport.oim.intf.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.StringTokenizer;
import java.util.Vector;

/**
 * <p>Title: UMH Interface - UDBBufferOutFTPDone</p>
 * <p>Description: Buffer interface to persistent storage for FTP Done messages</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.2.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 3.0        20050328  TMY       Explicitly specify schema name for db table access
 * 6.1.1      20051202  TMY       Rewrite class to support new implementation of parent class UDBOpBuffer
 * 6.2.1      20051223  TMY       Added schema name for SQL statement _queryCondPrepStmtStr for querying DBO.UMH_SEND_BUFFER_FTPDONE based on FILENAME_LIST
 */

class UTaggedRecFTPDone {
    public int id = 0;
    public itransport.oim.intf.umh.corba.FTPDone ftpDone = null;
    public UTaggedRecFTPDone() {
        ftpDone = new itransport.oim.intf.umh.corba.FTPDone();
    }
}

public class UDBBufferOutFTPDone extends UDBOpBuffer {
    private static final String _schemaName = "DBO";
    private static final String _tableName = "UMH_SEND_BUFFER_FTPDONE";
    private static final String _seqName = "SEND_FTPDONE_ID_SEQ";
    private static final String _updPrepStmtStr = "UPDATE " + _schemaName + "." + _tableName + " SET ID=?, FILENAME_LIST=?, SENT_TIME=? WHERE ID=?";
    private static final String _insPrepStmtStr = "INSERT INTO " + _schemaName + "." + _tableName + " (ID, FILENAME_LIST, SENT_TIME) VALUES (?,?,?)";
    private static final String _queryPrepStmtStr = "SELECT * FROM " + _schemaName + "." + _tableName + " ORDER BY SENT_TIME";
    private static final String _delPrepStmtStr = "DELETE FROM " + _schemaName + "." + _tableName + " WHERE ID = ?";
    private static final String _clearPrepStmtStr = "DELETE FROM " + _schemaName + "." + _tableName;
    private static final String _idSeqPrepStmtStr = "SELECT " + _schemaName + "." + _seqName + ".nextval FROM dual";
    private static final String _queryCondPrepStmtStr = "SELECT * FROM " + _schemaName + "." + _tableName + " WHERE FILENAME_LIST=?";
    private static final String INSERT_UMH_GLIDE_LOG_ALERT = "INSERT INTO dbo.UMH_GLIDE_LOG_ALERT (ALERT_ID, OCCUR_DATE, DESCRIPTION) values (dbo.UMH_GLIDE_LOG_SEQ.nextval,?,?)";
    private static int _maxBatchSize = 0;
    private static final String _filenameDelimiter = "|";

    protected static final int SQLSTMT_QUERY_COND = 100;

    public UDBBufferOutFTPDone() {
        _maxBatchSize = UConfigs.getBufferMaxBatchSize();
//        _maxBatchSize = 100;
    }

	public void glideLogAlert(String filename) {
		Connection conn = null;
		PreparedStatement psmt = null;
		try {
			conn = getConnection();

			beginTransaction(conn);

			psmt = conn.prepareStatement(INSERT_UMH_GLIDE_LOG_ALERT);
			psmt.setTimestamp(1, new Timestamp(System.currentTimeMillis()));
			psmt.setString(2, "Failed to send " + filename + " file to UMH");
			psmt.execute();

			endTransaction(conn);

		} catch (Exception ex) {
			_log.exception(ex);
			try {
				rollback(conn);
			} catch (SQLException e) {
			}
		} finally {
			conn = this.nullifyConnection(conn, null, psmt);
		}
	}
    
    /**
     * Retrieve the records in the table, subjected to a max of the predetermined
     * batch size (default 100).
     * @return A vector containing the tagged SMSRecv objects
     * @throws SQLException
     */
    @Override
	public synchronized Object get() throws SQLException {
        return super.execPrepStmtQuery(super.SQLSTMT_QUERY, _queryPrepStmtStr, _maxBatchSize, null);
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
                    UTaggedRecFTPDone taggedRecFTPDone = new UTaggedRecFTPDone();
                    taggedRecFTPDone.id = rs.getInt(1);
                    taggedRecFTPDone.ftpDone.Filenames = str2StrArray(rs.getString(2), _filenameDelimiter);
                    taggedRecFTPDone.ftpDone.MsgSentDateTime = (rs.getTimestamp(3)).getTime();
                    taggedRecs.addElement(taggedRecFTPDone);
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

    public synchronized Object conditionalGet(itransport.oim.intf.umh.corba.FTPDone ftpDone) throws SQLException {
        return super.execPrepStmtQuery(SQLSTMT_QUERY_COND, _queryCondPrepStmtStr, _maxBatchSize, ftpDone);
/*
        Connection conn = null;
        PreparedStatement prepStmt = null;
        ResultSet rs = null;
        Vector taggedRecs = new Vector();

        conn = super.getConnection();
        if (conn != null) {
            try {
                super.beginTransaction(conn);
                prepStmt = conn.prepareStatement(_queryCondPrepStmtStr);
                prepStmt.setString(1, strArray2Str(ftpDone.Filenames, _filenameDelimiter));
                rs = prepStmt.executeQuery();
                super.endTransaction(conn);

                int curBatchSize = 0;
                while (rs.next() && (curBatchSize < _maxBatchSize)) {
                    UTaggedRecFTPDone taggedRecFTPDone = new UTaggedRecFTPDone();
                    taggedRecFTPDone.id = rs.getInt(1);
                    taggedRecFTPDone.ftpDone.Filenames = str2StrArray(rs.getString(2), _filenameDelimiter);
                    taggedRecFTPDone.ftpDone.MsgSentDateTime = (rs.getTimestamp(3)).getTime();
                    taggedRecs.addElement(taggedRecFTPDone);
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
     * @param obj i) Vector containing the FTPDone objects to be inserted, OR
     * ii) FTPDone object to be inserted
     * @return Number of rows inserted
     * @throws SQLException
     */
    @Override
	public synchronized int put(Object obj) throws SQLException {
        int rowsInserted = 0;

        if (obj instanceof itransport.oim.intf.umh.corba.FTPDone) {
            //rowsInserted = putByFTPDone((umhinterface.UMH.FTPDone) obj);
            rowsInserted = super.execPrepStmtUpdateByObj(super.SQLSTMT_INSERT, _insPrepStmtStr, obj);
        }
        else if (obj instanceof Vector) {
            //int[] insRes = putByVector((Vector) obj);
            int[] insRes = super.execPrepStmtUpdateByVector(super.SQLSTMT_INSERT, _insPrepStmtStr, (Vector) obj);
            rowsInserted = super.execRes2AffectedRowCnt(insRes);
        }

        return rowsInserted;
    }

    public synchronized int conditionalPut(Object obj) throws SQLException {
        int rowsInserted = 0;

        if (obj instanceof Vector) {
            int ftpDoneCnt = ((Vector) obj).size();
            for (int i=0; i<ftpDoneCnt; i++) {
                itransport.oim.intf.umh.corba.FTPDone ftpDone = (itransport.oim.intf.umh.corba.FTPDone) ((Vector) obj).elementAt(i);
                rowsInserted += conditionalPutByFTPDone(ftpDone);
            }
        }
        else if (obj instanceof itransport.oim.intf.umh.corba.FTPDone) {
            rowsInserted = conditionalPutByFTPDone((itransport.oim.intf.umh.corba.FTPDone) obj);
        }

        return rowsInserted;
    }

    @Override
	public synchronized int update(Object obj) throws SQLException {
        int rowsUpdated = 0;

        if (obj instanceof Vector) {
            //int[] updRes = updateByVector((Vector) obj);
            int[] updRes = super.execPrepStmtUpdateByVector(super.SQLSTMT_UPDATE, _updPrepStmtStr, (Vector) obj);
            rowsUpdated = super.execRes2AffectedRowCnt(updRes);
        }
        else if (obj instanceof UTaggedRecFTPDone) {
            //rowsUpdated = updateByTaggedRecFTPDone((UTaggedRecFTPDone) obj);
            rowsUpdated = super.execPrepStmtUpdateByObj(super.SQLSTMT_UPDATE, _updPrepStmtStr, obj);
        }

        return rowsUpdated;
    }

    /**
     * Delete the specified record(s) from the table
     * @param obj i) Vector containing the UTaggedRecFTPDone objects corresponding
     * to the records to be deleted; OR ii) UTaggedRecFTPDone object corresponding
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
        else if (obj instanceof UTaggedRecFTPDone) {
            //rowsDeleted = delByTaggedRecFTPDone((UTaggedRecFTPDone) obj);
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
        UTaggedRecFTPDone taggedRecFTPDone = new UTaggedRecFTPDone();
        taggedRecFTPDone.id = id;
        return super.execPrepStmtUpdateByObj(super.SQLSTMT_DELETE, _delPrepStmtStr, taggedRecFTPDone);
/*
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
*/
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
     * Insert a record into the table based on the FTPDone object input
     * @param ftpDone FTPDone object containing information on the record to be
     * inserted
     * @return Number of row inserted
     * @throws SQLException
     */
/*
    private int putByFTPDone(umhinterface.UMH.FTPDone ftpDone) throws SQLException {
        Connection conn = null;
        PreparedStatement prepStmt = null;
        int rowsInserted = 0;

        conn = super.getConnection();
        if (conn != null) {
            try {
                String filenames = strArray2Str(ftpDone.Filenames, _filenameDelimiter);

                super.beginTransaction(conn);
                prepStmt = conn.prepareStatement(_insPrepStmtStr);
                prepStmt.setInt(1, getUniqueID());
                prepStmt.setString(2, filenames);
                prepStmt.setTimestamp(3, new Timestamp(ftpDone.MsgSentDateTime));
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
     * the FTPDone objects
     * @param ftpDones Vector containing the FTPDone objects
     * @return int[] containing the insertion result for each FTPDone object
     * @throws SQLException
     */
/*
    private int[] putByVector(Vector ftpDones) throws SQLException {
        Connection conn = null;
        PreparedStatement prepStmt = null;
        int[] insRes = null;

        conn = super.getConnection();
        if (conn != null) {
            try {
                super.beginTransaction(conn);
                prepStmt = conn.prepareStatement(_insPrepStmtStr);

                int expInsCnt = (ftpDones.size());
                for (int i=0; i<expInsCnt; i++) {
                    umhinterface.UMH.FTPDone ftpDone = (umhinterface.UMH.FTPDone) ftpDones.elementAt(i);
                    String filenames = strArray2Str(ftpDone.Filenames, _filenameDelimiter);
                    prepStmt.setInt(1, getUniqueID());
                    prepStmt.setString(2, filenames);
                    prepStmt.setTimestamp(3, new Timestamp(ftpDone.MsgSentDateTime));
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

    private int conditionalPutByFTPDone(itransport.oim.intf.umh.corba.FTPDone ftpDone) throws SQLException {
        int rowsInserted = 0;
        Vector taggedRecs = (Vector) conditionalGet(ftpDone);
        if (taggedRecs != null) {
            if (taggedRecs.size() > 0) {
                for (int i=0; i<taggedRecs.size(); i++) {
                    UTaggedRecFTPDone taggedRecFTPDone = (UTaggedRecFTPDone) taggedRecs.elementAt(i);
                    // update existing record
                    //updateByTaggedRecFTPDone(taggedRecFTPDone);
                    super.execPrepStmtUpdateByObj(super.SQLSTMT_UPDATE, _updPrepStmtStr, taggedRecFTPDone);
                }
            }
            else {
                // insert new record
                //rowsInserted = putByFTPDone(ftpDone);
                rowsInserted = super.execPrepStmtUpdateByObj(super.SQLSTMT_INSERT, _insPrepStmtStr, ftpDone);
            }
        }
        else {
            // problem getting db connection
        }
        return rowsInserted;
    }

/*
    private int updateByTaggedRecFTPDone(UTaggedRecFTPDone taggedRecFTPDone) throws SQLException {
        Connection conn = null;
        PreparedStatement prepStmt = null;
        int rowsUpdated = 0;

        conn = super.getConnection();
        if (conn != null) {
            try {
                super.beginTransaction(conn);
                prepStmt = conn.prepareStatement(_updPrepStmtStr);
                prepStmt.setInt(1, taggedRecFTPDone.id);
                prepStmt.setString(2, strArray2Str(taggedRecFTPDone.ftpDone.Filenames, _filenameDelimiter));
                prepStmt.setTimestamp(3, new Timestamp(taggedRecFTPDone.ftpDone.MsgSentDateTime));
                prepStmt.setInt(4, taggedRecFTPDone.id);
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

    private int[] updateByVector(Vector ftpDones) throws SQLException {
        Connection conn = null;
        PreparedStatement prepStmt = null;
        int[] updRes = null;

        conn = super.getConnection();
        if (conn != null) {
            try {
                super.beginTransaction(conn);
                prepStmt = conn.prepareStatement(_updPrepStmtStr);

                int expUpdCnt = ftpDones.size();
                for (int i=0; i<expUpdCnt; i++) {
                    UTaggedRecFTPDone taggedRecFTPDone = (UTaggedRecFTPDone) ftpDones.elementAt(i);
                    prepStmt.setInt(1, taggedRecFTPDone.id);
                    prepStmt.setString(2, strArray2Str(taggedRecFTPDone.ftpDone.Filenames, _filenameDelimiter));
                    prepStmt.setTimestamp(3, new Timestamp(taggedRecFTPDone.ftpDone.MsgSentDateTime));
                    prepStmt.setInt(4, taggedRecFTPDone.id);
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
     * Delete a record from the table based on the UTaggedRecFTPDone object input
     * @param taggedRecFTPDone UTaggedRecFTPDone object corresponding to the record
     * to be deleted
     * @return Number of row deleted
     * @throws SQLException
     */
/*
    private int delByTaggedRecFTPDone(UTaggedRecFTPDone taggedRecFTPDone) throws SQLException {
        return del(taggedRecFTPDone.id);
    }
*/

    /**
     * Delete the records corresponding to the UTaggedRecFTPDone objects stored
     * in the Vector object input
     * @param taggedRecs Vector containing the UTaggedRecFTPDone objects corresponding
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
                    UTaggedRecFTPDone taggedRecFTPDone = (UTaggedRecFTPDone) taggedRecs.elementAt(i);
                    prepStmt.setInt(1, taggedRecFTPDone.id);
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
	protected Object extractObjFromResultSet(ResultSet rs) throws SQLException {
        UTaggedRecFTPDone taggedRecFTPDone = new UTaggedRecFTPDone();
        taggedRecFTPDone.id = rs.getInt(1);
        taggedRecFTPDone.ftpDone.Filenames = str2StrArray(rs.getString(2), _filenameDelimiter);
        taggedRecFTPDone.ftpDone.MsgSentDateTime = (rs.getTimestamp(3)).getTime();
        return taggedRecFTPDone;
    }

    @Override
	protected PreparedStatement setPrepStmt(int sqlStmtType, PreparedStatement prepStmt, Object obj) throws SQLException {
        switch (sqlStmtType) {
            case SQLSTMT_QUERY: {
                // no setting required for query all
                break;
            }
            case SQLSTMT_INSERT: {
                itransport.oim.intf.umh.corba.FTPDone ftpDone = (itransport.oim.intf.umh.corba.FTPDone) obj;
                String filenames = strArray2Str(ftpDone.Filenames, _filenameDelimiter);
                prepStmt.setInt(1, getUniqueID());
                prepStmt.setString(2, filenames);
                prepStmt.setTimestamp(3, new Timestamp(ftpDone.MsgSentDateTime));
                break;
            }
            case SQLSTMT_UPDATE: {
                UTaggedRecFTPDone taggedRecFTPDone = (UTaggedRecFTPDone) obj;
                prepStmt.setInt(1, taggedRecFTPDone.id);
                prepStmt.setString(2, strArray2Str(taggedRecFTPDone.ftpDone.Filenames, _filenameDelimiter));
                prepStmt.setTimestamp(3, new Timestamp(taggedRecFTPDone.ftpDone.MsgSentDateTime));
                prepStmt.setInt(4, taggedRecFTPDone.id);
                break;
            }
            case SQLSTMT_DELETE: {
                UTaggedRecFTPDone taggedRecFTPDone = (UTaggedRecFTPDone) obj;
                prepStmt.setInt(1, taggedRecFTPDone.id);
                break;
            }
            case SQLSTMT_QUERY_COND: {
                itransport.oim.intf.umh.corba.FTPDone ftpDone = (itransport.oim.intf.umh.corba.FTPDone) obj;
                prepStmt.setString(1, strArray2Str(ftpDone.Filenames, _filenameDelimiter));
                break;
            }
            default: {
                // log unhandled SQL statement type
                break;
            }
        }
        return prepStmt;
    }

    /**
     * Concatenate the elements of a string array as a string; each element is
     * delimitered by delim
     * @param strArray String array whose elements are to be concatenated
     * @param delim Delimiter for each string array element
     * @return Concatenated string array elements
     */
    private static String strArray2Str(String[] strArray, String delim) {
        StringBuffer strBuf = new StringBuffer();
        if ((strArray != null) && (strArray.length > 0)) {
            int strArraySize = strArray.length;
            strBuf.append(strArray[0]);
            for (int i=1; i<strArraySize; i++) {
                strBuf.append(delim);
                strBuf.append(strArray[i]);
            }
        }
        return strBuf.toString();
    }

    /**
     * Split a string into a string array that comprises the string tokens
     * derived using a StringTokenizer
     * @param str String to be split
     * @param delim Delimiter for determining the string tokens
     * @return String array comprising the string tokens from the input string
     */
    private static String[] str2StrArray(String str, String delim) {
        StringTokenizer tokens = new StringTokenizer(str, delim);
        String[] strArray = new String[tokens.countTokens()];

        int i = 0;
        while (tokens.hasMoreTokens()) {
            strArray[i] = tokens.nextToken();
            i++;
        }

        return strArray;
    }

/*
    public static void main(String[] args) {
        UDBConnectionManager.driverNames = new String[1];
        UDBConnectionManager.driverNames[0] = "oracle.jdbc.OracleDriver";

        UDBConnectionManager.poolPropsHolders = new DBConnectionPoolPropsHolder[1];
        UDBConnectionManager.poolPropsHolders[0] = new DBConnectionPoolPropsHolder(UConsts.DB_CONNPOOLNAME_OPE, "jdbc:oracle:thin:@10.66.66.12:1521:tt0103", "DBO", "DBO12345", 20);

        UDBConnectionManager connMgr = UDBConnectionManager.getInstance();
        UDBBufferOutFTPDone bufferOutFTPDone = new UDBBufferOutFTPDone();

        // test table insertion
        int rowsInserted = 0;
        try {
            for (int i=0; i<10; i++) {
                String filename = "filename_";
                String filenames = filename + i + "-" + 0;
                for (int j=1; j<2; j++)
                    filenames += _filenameDelimiter + filename + i + "-" + j;
                itransport.oim.intf.umh.corba.FTPDone ftpDone = new itransport.oim.intf.umh.corba.FTPDone(System.currentTimeMillis(), str2StrArray(filenames, _filenameDelimiter));
                rowsInserted += bufferOutFTPDone.put(ftpDone);
            }
            log(rowsInserted + " rows inserted by FTPDone into " + _schemaName + "." + _tableName);

            Vector ftpDones = new Vector();
            for (int i=100; i<110; i++) {
                String filename = "filename_";
                String filenames = filename + i + "-" + 0;
                for (int j=1; j<2; j++)
                    filenames += _filenameDelimiter + filename + i + "-" + j;
                itransport.oim.intf.umh.corba.FTPDone ftpDone = new itransport.oim.intf.umh.corba.FTPDone(System.currentTimeMillis(), str2StrArray(filenames, _filenameDelimiter));
                ftpDones.add(ftpDone);
            }
            int rowsInsertedByVector = bufferOutFTPDone.put(ftpDones);
            rowsInserted += rowsInsertedByVector;
            log(rowsInsertedByVector + " rows inserted by vector into " + _schemaName + "." + _tableName);
            log("Total of " + rowsInserted + " rows inserted into " + _schemaName + "." + _tableName);
        }
        catch (SQLException ex) {
            log(ex);
        }

        // test conditional insert
        try {
            String testFilenames = "filename_0-0" + _filenameDelimiter + "filename_0-1";
            itransport.oim.intf.umh.corba.FTPDone ftpDone = new itransport.oim.intf.umh.corba.FTPDone();
            ftpDone.MsgSentDateTime = System.currentTimeMillis();
            ftpDone.Filenames = str2StrArray(testFilenames, _filenameDelimiter);
            log(bufferOutFTPDone.conditionalPut(ftpDone) + " rows inserted for " + testFilenames);

            testFilenames = "filename_888-0" + _filenameDelimiter + "filename_888-1";
            ftpDone.MsgSentDateTime = System.currentTimeMillis();
            ftpDone.Filenames = str2StrArray(testFilenames, _filenameDelimiter);
            log(bufferOutFTPDone.conditionalPut(ftpDone) + " rows inserted for " + testFilenames);
        }
        catch (SQLException ex5) {
            log(ex5);
        }

        // test table query
        Vector taggedRecs = null;
        try {
            taggedRecs = (Vector) bufferOutFTPDone.get();
            for (int i = 0; i<taggedRecs.size(); i++) {
                UTaggedRecFTPDone taggedFTPDone = (UTaggedRecFTPDone) taggedRecs.elementAt(i);
                log("taggedRecFTPDone.id = " + taggedFTPDone.id);
                log(taggedFTPDone.ftpDone.toString());
            }
            log(taggedRecs.size() + " records found");
        }
        catch (SQLException ex1) {
            log(ex1);
        }

        // test table record deletion
        Vector taggedDelRecs = new Vector();
        int rowsDeleted = 0;
        try {
            int delByVectorCnt = java.lang.Math.min(taggedRecs.size(),5);
            for (int i=0; i<delByVectorCnt; i++) {
                taggedDelRecs.add(taggedRecs.elementAt(i));
            }
            rowsDeleted = bufferOutFTPDone.del(taggedDelRecs);
            log(rowsDeleted + " rows deleted by vector from " + _schemaName + "." + _tableName);

            int delByTaggedRecCnt = java.lang.Math.min((taggedRecs.size() - delByVectorCnt),5);
            int rowsDelByTaggedRec = 0;
            for (int i=delByVectorCnt; i<delByVectorCnt + delByTaggedRecCnt; i++) {
                UTaggedRecFTPDone taggedRec = (UTaggedRecFTPDone) (taggedRecs.elementAt(i));
                rowsDelByTaggedRec += bufferOutFTPDone.del(taggedRec);
            }
            rowsDeleted += rowsDelByTaggedRec;
            log(rowsDelByTaggedRec + " rows deleted by tagged record from " + _schemaName + "." + _tableName);

            int delByID = java.lang.Math.min((taggedRecs.size() - delByVectorCnt - delByTaggedRecCnt), 5);
            int rowsDelByID = 0;
            for (int i=delByVectorCnt + delByTaggedRecCnt; i<delByVectorCnt + delByTaggedRecCnt + delByID; i++) {
                UTaggedRecFTPDone taggedRec = (UTaggedRecFTPDone) (taggedRecs.elementAt(i));
                rowsDelByID += bufferOutFTPDone.del(taggedRec.id);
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
            int rowsCleared = bufferOutFTPDone.clear();
            log(rowsCleared + " rows cleared from " + _schemaName + "." + _tableName);
        }
        catch (SQLException ex3) {
            log(ex3);
        }

        Vector taggedRemRecs = null;
        try {
            taggedRemRecs = (Vector) bufferOutFTPDone.get();
            for (int i=0; i<taggedRemRecs.size(); i++) {
                UTaggedRecFTPDone taggedFTPDone = (UTaggedRecFTPDone) taggedRemRecs.elementAt(i);
                log("taggedRecFTPDone.id = " + taggedFTPDone.id);
                log(taggedFTPDone.ftpDone.toString());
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
    private final String _filenameDelimiter = "|";
    private String _queryHandleExistingPrepStmtStr = "";
    protected UMemoryBufferOutFTPDone _mbOutFTPDone = null;

    private static final String _schemaName = "DBO";

    public UDBBufferOutFTPDone() {
        _clName = this.getClass().getName();
        _pkgName = this.getClass().getPackage().getName();

        // [20050328] TMY: explicitly specify schema name for db table access
        _tableName = _schemaName + "." + UConfigs.getBufName_SendFTPDone();  // "DBO.UMH_SEND_BUFFER_FTPDONE";
        _updPrepStmtStr = "UPDATE " + _tableName + " SET ID=?, FILENAME_LIST=?, SENT_TIME=? WHERE ID=?";
        _insPrepStmtStr = "INSERT INTO " + _tableName + " (ID, FILENAME_LIST, SENT_TIME) VALUES (?,?,?)";
        _queryPrepStmtStr = "SELECT * FROM " + _tableName + " ORDER BY SENT_TIME";
        _delPrepStmtStr = "DELETE FROM " + _tableName + " WHERE ID = ?";
        _idSeqPrepStmtStr = "SELECT " + _schemaName + "." + "SEND_FTPDONE_ID_SEQ.nextval FROM dual";
        _clearPrepStmtStr = "DELETE FROM " + _tableName;
        _queryHandleExistingPrepStmtStr = "SELECT * FROM " + _tableName + " WHERE FILENAME_LIST=?";
        _maxBatchSize = UConfigs.getBufferMaxBatchSize();
        _mbOutFTPDone = new UMemoryBufferOutFTPDone();
    }

    public synchronized void put(Vector data) throws SQLException, ClassNotFoundException {
        if ((data != null) && (data.size() > 0)) {
            for (int i = 0; i < data.size(); i++) {
                boolean updRec = false;
                boolean insRec = false;
                int id = 0;

                umhinterface.UMH.FTPDone ftpDone = (umhinterface.UMH.FTPDone) data.elementAt(i);
                String filenames = "";
                if ( (ftpDone != null) && (ftpDone.Filenames != null) &&
                    (ftpDone.Filenames.length > 0)) {
                    filenames = ftpDone.Filenames[0];
                    for (int j = 1; j < ftpDone.Filenames.length; j++) {
                        if (ftpDone.Filenames[j] != null)
                            filenames = filenames + _filenameDelimiter + ftpDone.Filenames[j];
                    }
                }
                else
                    return;

                // check whether a FTPDone record with the same filename list already exist in the send buffer
                super.beginTransaction();
                PreparedStatement queryHandleExistingPrepStmt = super.getCustomPrepStmt(
                    _queryHandleExistingPrepStmtStr);
                queryHandleExistingPrepStmt.setString(1, filenames);
                ResultSet rs = queryHandleExistingPrepStmt.executeQuery();
                super.endTransaction();
                if (rs.next()) {
                    id = rs.getInt("ID");
                    updRec = true;
                    insRec = false;
                }
                else {
                    updRec = false;
                    insRec = true;
                }
                rs.close();

                if (updRec) {
                    super.beginTransaction();
                    PreparedStatement updPrepStmt = super.getUpdPrepStmt();
                    updPrepStmt.setInt(1, id);
                    updPrepStmt.setString(2, filenames);
                    updPrepStmt.setTimestamp(3, new Timestamp(ftpDone.MsgSentDateTime));
                    updPrepStmt.setInt(4, id);
                    updPrepStmt.executeUpdate();
                    super.endTransaction();
                }

                if (insRec) {
                    super.beginTransaction();
                    PreparedStatement insPrepStmt = super.getInsPrepStmt();
                    insPrepStmt.setInt(1, this.getUniqueID());
                    insPrepStmt.setString(2, filenames);
                    insPrepStmt.setTimestamp(3, new Timestamp(ftpDone.MsgSentDateTime));
                    insPrepStmt.executeUpdate();
                    super.endTransaction();
                }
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
            UTaggedRecFTPDone taggedRecFTPDone = new UTaggedRecFTPDone();
            taggedRecFTPDone.id = rs.getInt(1);
            taggedRecFTPDone.ftpDone.MsgSentDateTime = (rs.getTimestamp(3)).getTime();
            StringTokenizer filenameTokens = new StringTokenizer(rs.getString(2), _filenameDelimiter);
            taggedRecFTPDone.ftpDone.Filenames = new String[filenameTokens.countTokens()];
            int i = 0;
            while (filenameTokens.hasMoreTokens()) {
                taggedRecFTPDone.ftpDone.Filenames[i] = filenameTokens.nextToken();
                i++;
            }

            _mbOutFTPDone.put(taggedRecFTPDone);
            curBatchSize++;
        }
    }

//    public void peek() throws SQLException, ClassNotFoundException {
//    }

    public synchronized void del() throws SQLException, ClassNotFoundException {
        if (_mbOutFTPDone.size() > 0) {
            for (int i = _mbOutFTPDone.size() - 1; i >= 0; i--) {
                UTaggedRecFTPDone taggedRecFTPDone = new UTaggedRecFTPDone();
                taggedRecFTPDone = (UTaggedRecFTPDone) _mbOutFTPDone.elementAt(i);
                super.beginTransaction();
                PreparedStatement delPrepStmt = this.getDelPrepStmt();
                delPrepStmt.setInt(1, taggedRecFTPDone.id);
                delPrepStmt.executeUpdate();
                super.endTransaction();
                _mbOutFTPDone.remove(i);
            }
        }
    }

    public synchronized void clear() throws SQLException, ClassNotFoundException {
        super.beginTransaction();
        PreparedStatement clearPrepStmt = this.getClearPrepStmt();
        clearPrepStmt.execute();
        super.endTransaction();
        _mbOutFTPDone.clear();
    }

    public synchronized int getTaggedRecCount() {
        return _mbOutFTPDone.size();
    }

    public synchronized UTaggedRecFTPDone readTaggedRec(int index) {
        return (UTaggedRecFTPDone) _mbOutFTPDone.elementAt(index);
    }
*/
}