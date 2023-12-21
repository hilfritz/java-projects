package itransport.oim.intf.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.StringTokenizer;
import java.util.Vector;

/**
 * <p>Title: UMH Interface</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1.1
 */

abstract class UDBSubMapper {

	protected static ULogger _log = ULogger.getLogger(UDBSubMapper.class);
	
    // schema names
    protected static final String _schemaName_ITPT = "DBO";
    protected static final String _schemaName_UMH  = "UMHSTATICDATA";
    protected static final String _schemaName_ITPTFB = "DBO";

    // table & sequence names for GLIDE tech alarm description
    protected static final String _tableName_ITPT_GLTechAlarmDesc = "GLIDE_TECH_ALARM_DESC";
    protected static final String _idSeqName_ITPT_GLTechAlarmDesc = "GLIDE_TECH_ALARM_ID_SEQ";

    // source tables for info required by UMH
    protected static final String _tableName_ITPT_SiteInv      = "SITE_INVENTORY";
    protected static final String _tableName_ITPT_Region       = "REGION";
    protected static final String _tableName_ITPT_SiteStConfig = "SITE_STREET_CONFIG";

    // destination tables for info required by UMH
    protected static final String _tableName_UMH_LineNum               = "ITPT_LINENUM";
    protected static final String _tableName_UMH_RegCompNum            = "ITPT_REGCOMPNUM";
    protected static final String _tableName_UMH_LocName               = "ITPT_LOCNAME";
    protected static final String _tableName_UMH_CtrlBoxNum            = "ITPT_CTRLBOXNUM";
    protected static final String _tableName_UMH_LeaseLine_LastUpdTime = "ITPT_LEASELINE_LASTUPDTIME";

    /**
     * Query statements for writing itpt static data to staging server
     */
    protected static final String _queryPrepStmtStr_ITPT_SiteInv = "SELECT * FROM " + _schemaName_ITPT + "." + _tableName_ITPT_SiteInv;
    protected static final String _queryPrepStmtStr_ITPT_Region = "SELECT * FROM " + _schemaName_ITPT + "." + _tableName_ITPT_Region;
    protected static final String _queryPrepStmtStr_ITPT_SiteStConfig = "SELECT * FROM " + _schemaName_ITPT + "." + _tableName_ITPT_SiteStConfig;
    protected static final String _queryPrepStmtStr_UMH_LeaseLine_LastUpdTime = "SELECT * FROM " + _schemaName_UMH + "." + _tableName_UMH_LeaseLine_LastUpdTime;

    /**
     * Clear statements for clearing tables at staging server before before writing itpt static data
     */
    protected static final String _clearPrepStmtStr_UMH_LineNum = "DELETE FROM " + _schemaName_UMH + "." + _tableName_UMH_LineNum;
    protected static final String _clearPrepStmtStr_UMH_RegCompNum = "DELETE FROM " + _schemaName_UMH + "." + _tableName_UMH_RegCompNum;
    protected static final String _clearPrepStmtStr_UMH_LocName = "DELETE FROM " + _schemaName_UMH + "." + _tableName_UMH_LocName;
    protected static final String _clearPrepStmtStr_UMH_CtrlBoxNum = "DELETE FROM " + _schemaName_UMH + "." + _tableName_UMH_CtrlBoxNum;

    /**
     * Insert/Update statements for inserting static data at staging server
     */
    protected static final String _insPrepStmtStr_UMH_LineNum = "INSERT INTO " + _schemaName_UMH + "." + _tableName_UMH_LineNum + " (SITE_ID, LINE_NO) VALUES (?,?)";
    protected static final String _insPrepStmtStr_UMH_RegCompNum = "INSERT INTO " + _schemaName_UMH + "." + _tableName_UMH_RegCompNum + " (SITE_ID, RC_NO) VALUES (?,?)";
    protected static final String _insPrepStmtStr_UMH_LocName = "INSERT INTO " + _schemaName_UMH + "." + _tableName_UMH_LocName + " (SITE_ID, LOCATION) VALUES (?,?)";
    protected static final String _insPrepStmtStr_UMH_CtrlBoxNum = "INSERT INTO " + _schemaName_UMH + "." + _tableName_UMH_CtrlBoxNum + " (SITE_ID, CONTROLLER_BOX_NUMBER) VALUES (?,?)";
    protected static final String _insPrepStmtStr_UMH_LeaseLine_LastUpdTime = "INSERT INTO " + _schemaName_UMH + "." + _tableName_UMH_LeaseLine_LastUpdTime + " (TIMESTAMP) VALUES (?)";
    protected static final String _updPrepStmtStr_UMH_LeaseLine_LastUpdTime = "UPDATE " + _schemaName_UMH + "." + _tableName_UMH_LeaseLine_LastUpdTime + " SET TIMESTAMP = ?";

    // source tables for info required by ITPT
    protected static final String _tableName_UMH_FailureClass = "UMH_FAILURECLASS";
    protected static final String _tableName_UMH_ProblemCode = "UMH_PROBLEMCODE";
    protected static final String _tableName_UMH_SignalInv = "UMH_SIGNALINV";
    protected static final String _tableName_UMH_LaborCode = "UMH_LABORCODE";
    protected static final String _tableName_UMH_Contractor = "UMH_CONTRACTOR";
    protected static final String _tableName_UMH_WOStatus = "UMH_WO_STATUS";

    // destination tables for info required by ITPT
    protected static final String _tableName_ITPT_FailureClass = "UMH_FAILURECLASS";
    protected static final String _tableName_ITPT_ProblemCode = "UMH_PROBLEMCODE";
    protected static final String _tableName_ITPT_SignalInv = "UMH_SIGNALINV";
    protected static final String _tableName_ITPT_LaborCode = "UMH_LABORCODE";
    protected static final String _tableName_ITPT_Contractor = "UMH_CONTRACTOR";
    protected static final String _tableName_ITPT_WOStatus = "UMH_WO_STATUS";

    /**
     * Statements for reading static data from staging server to itpt
     */
    protected static final String _queryPrepStmtStr_UMH_FailureClass = "SELECT * FROM " + _schemaName_UMH + "." + _tableName_UMH_FailureClass;
    protected static final String _queryPrepStmtStr_UMH_ProblemCode = "SELECT * FROM " + _schemaName_UMH + "." + _tableName_UMH_ProblemCode;
    protected static final String _queryPrepStmtStr_UMH_SignalInv = "SELECT * FROM " + _schemaName_UMH + "." + _tableName_UMH_SignalInv;
    protected static final String _queryPrepStmtStr_UMH_LaborCode = "SELECT * FROM " + _schemaName_UMH + "." + _tableName_UMH_LaborCode;
    protected static final String _queryPrepStmtStr_UMH_Contractor = "SELECT * FROM " + _schemaName_UMH + "." + _tableName_UMH_Contractor;
    protected static final String _queryPrepStmtStr_UMH_WOStatus = "SELECT * FROM " + _schemaName_UMH + "." + _tableName_UMH_WOStatus;

    protected static final String _clearPrepStmtStr_ITPT_FailureClass = "DELETE FROM " + _schemaName_ITPT + "." + _tableName_ITPT_FailureClass;
    protected static final String _clearPrepStmtStr_ITPT_ProblemCode = "DELETE FROM " + _schemaName_ITPT + "." + _tableName_ITPT_ProblemCode;
    protected static final String _clearPrepStmtStr_ITPT_SignalInv = "DELETE FROM " + _schemaName_ITPT + "." + _tableName_ITPT_SignalInv;
    protected static final String _clearPrepStmtStr_ITPT_LaborCode = "DELETE FROM " + _schemaName_ITPT + "." + _tableName_ITPT_LaborCode;
    protected static final String _clearPrepStmtStr_ITPT_Contractor = "DELETE FROM " + _schemaName_ITPT + "." + _tableName_ITPT_Contractor;
    protected static final String _clearPrepStmtStr_ITPT_WOStatus = "DELETE FROM " + _schemaName_ITPT + "." + _tableName_ITPT_WOStatus;

    protected static final String _insPrepStmtStr_ITPT_FailureClass = "INSERT INTO " + _schemaName_ITPT + "." + _tableName_ITPT_FailureClass + " (SOURCEID, FAILURE_CLASS, FAILURE_CLASS_DESC) VALUES (?,?,?)";
    protected static final String _insPrepStmtStr_ITPT_ProblemCode = "INSERT INTO " + _schemaName_ITPT + "." + _tableName_ITPT_ProblemCode + " (FAILURE_CLASS, PROBLEM_CODE, PROBLEM_CODE_DESC) VALUES (?,?,?)";
    protected static final String _insPrepStmtStr_ITPT_SignalInv = "INSERT INTO " + _schemaName_ITPT + "." + _tableName_ITPT_SignalInv + " (TRAFFIC_SIGNAL_ID, TEMP_ROAD_NAME, SIGNALIZATION_TYPE, SYSTEM_TYPE) VALUES (?,?,?,?)";
    protected static final String _insPrepStmtStr_ITPT_LaborCode = "INSERT INTO " + _schemaName_ITPT + "." + _tableName_ITPT_LaborCode + " (LABOR_CODE, NAME) VALUES (?,?)";
    protected static final String _insPrepStmtStr_ITPT_Contractor = "INSERT INTO " + _schemaName_ITPT + "." + _tableName_ITPT_Contractor + " (CONTRACTOR_ID, COMPANY_NAME, TEL_NUMBER, FAX_NUMBER) VALUES (?,?,?,?)";
    protected static final String _insPrepStmtStr_ITPT_WOStatus = "INSERT INTO " + _schemaName_ITPT + "." + _tableName_ITPT_WOStatus + " (STATUS, DESCRIPTION) VALUES (?,?)";

    /**
     * Statements for mapping GLIDE tech alarm descriptions
     */
    protected static final String _queryCondPrepStmtStr_ITPT_FailureClass = "SELECT * FROM " + _schemaName_ITPT + "." + _tableName_ITPT_FailureClass + " WHERE FAILURE_CLASS = ?";
    protected static final String _queryCondPrepStmtStr_ITPT_GLTechAlarmDesc = "SELECT * FROM " + _schemaName_ITPT + "." + _tableName_ITPT_GLTechAlarmDesc + " WHERE ALARM_MNEMONIC = ?";
    // !!! Ensure alarm description is kept within 50 chars !!!
    protected static final String _insPrepStmtStr_ITPT_GLTechAlarmDesc = "INSERT INTO " + _schemaName_ITPT + "." + _tableName_ITPT_GLTechAlarmDesc + " (ALARM_CODE, ALARM_MNEMONIC, ALARM_DESC) VALUES (?,?,?)";
    protected static final String _updPrepStmtStr_ITPT_GLTechAlarmDesc = "UPDATE " + _schemaName_ITPT + "." + _tableName_ITPT_GLTechAlarmDesc + " SET ALARM_CODE = ?, ALARM_MNEMONIC = ?, ALARM_DESC = ? WHERE ALARM_MNEMONIC = ?";

    /**
     * Statement for getting unique ID for alarm code
     */
    protected static final String _idSeqPrepStmtStr_ITPT_GLTechAlarmDesc = "SELECT " + _schemaName_ITPT + "." + _idSeqName_ITPT_GLTechAlarmDesc + ".nextval FROM dual";

    /**
     * Fallback cloning
     */
    protected static final String _queryPrepStmtStr_ITPT_FailureClass = "SELECT * FROM " + _schemaName_ITPT + "." + _tableName_ITPT_FailureClass;
    protected static final String _queryPrepStmtStr_ITPT_ProblemCode = "SELECT * FROM " + _schemaName_ITPT + "." + _tableName_ITPT_ProblemCode;
    protected static final String _queryPrepStmtStr_ITPT_SignalInv = "SELECT * FROM " + _schemaName_ITPT + "." + _tableName_ITPT_SignalInv;
    protected static final String _queryPrepStmtStr_ITPT_LaborCode = "SELECT * FROM " + _schemaName_ITPT + "." + _tableName_ITPT_LaborCode;
    protected static final String _queryPrepStmtStr_ITPT_Contractor = "SELECT * FROM " + _schemaName_ITPT + "." + _tableName_ITPT_Contractor;
    protected static final String _queryPrepStmtStr_ITPT_WOStatus = "SELECT * FROM " + _schemaName_ITPT + "." + _tableName_ITPT_WOStatus;

    protected static final String _queryPrepStmtStr_ITPT_GLTechAlarmDesc = "SELECT * FROM " + _schemaName_ITPT + "." + _tableName_ITPT_GLTechAlarmDesc;
    protected static final String _clearPrepStmtStr_ITPT_GLTechAlarmDesc = "DELETE FROM " + _schemaName_ITPT + "." + _tableName_ITPT_GLTechAlarmDesc;

    // source ID types that require insertion into the GLIDE tech alarm description table for new problem codes
    protected static final String _glTechAlarm_SrcID_GLIDE = "GLIDE";
    protected static final String _glTechAlarm_SrcID_TLS   = "TLS";

    /**
     * Codes for SQL statement execution; used by setPrepStmt() for determining how the substitution parameters are to be set
     */
    protected final static int SQLSTMT_QUERY                            = 100; // unconditional query
    protected final static int SQLSTMT_QUERY_COND_FAILURECLASS          = 101;
    protected final static int SQLSTMT_QUERY_COND_GL_TECHALARM_DESC     = 102;

    protected final static int SQLSTMT_INSERT_UMH_LINENUM               = 200;
    protected final static int SQLSTMT_INSERT_UMH_REGCOMPNUM            = 201;
    protected final static int SQLSTMT_INSERT_UMH_LOCNAME               = 202;
    protected final static int SQLSTMT_INSERT_UMH_CTRLBOXNUM            = 203;
    protected final static int SQLSTMT_INSERT_UMH_LEASELINE_LASTUPDTIME = 204;
    protected final static int SQLSTMT_INSERT_ITPT_FAILURECLASS         = 205;
    protected final static int SQLSTMT_INSERT_ITPT_PROBLEMCODE          = 206;
    protected final static int SQLSTMT_INSERT_ITPT_SIGNALINV            = 207;
    protected final static int SQLSTMT_INSERT_ITPT_LABORCODE            = 208;
    protected final static int SQLSTMT_INSERT_ITPT_CONTRACTOR           = 209;
    protected final static int SQLSTMT_INSERT_ITPT_WO_STATUS            = 210;
    protected final static int SQLSTMT_INSERT_ITPT_GL_TECHALARM_DESC    = 211;

    protected final static int SQLSTMT_UPDATE_UMH_LEASELINE_LASTUPDTIME = 300;
    protected final static int SQLSTMT_UPDATE_ITPT_GL_TECHALARM_DESC    = 301;

    protected final static int SQLSTMT_DELETE                           = 400; // delete all records

    protected final static int SQLSTMT_IDSEQ_ITPT_GL_TECHALARM_DESC     = 500;

    // Database names
    protected static final String _dbName_OPE = "(OPE)";
    protected static final String _dbName_STG = "(STG)";
    protected static final String _dbName_FB  = "(FB)";

    // Connection pool names
    private static final String _poolName_OPE = UConsts.DB_CONNPOOLNAME_OPE;
//     private static final String _poolName_FB = UConsts.DB_CONNPOOLNAME_FB;
    private static final String _poolName_STG = UConsts.DB_CONNPOOLNAME_STG;

    private static UDBConnectionManager _connMgr = null;
    private static final Object _lockConnMgr = new Object();

    private UDBConnectionManager getConnectionManager(){
        synchronized(_lockConnMgr) {
            if (_connMgr == null)
                _connMgr = UDBConnectionManager.getInstance();
        }
        return _connMgr;
    }

    /**
     * Get a Connection from the specified connection pool
     * @param poolName Name of the connection pool
     * @return Connection from the specified connection pool; Null if connection cannot be obtained
     * @throws SQLException 
     */
    private Connection getConnection(String poolName) throws SQLException {
        Connection conn = null;
        conn = getConnectionManager().getConnection(poolName);
        if (conn == null)
            logGetConnFailure(poolName);
        return conn;
    }

    /**
     * Get a Connection from the OPE database connection pool
     * @return Connection from the OPE database connection pool; Null if connection cannot be obtained
     * @throws SQLException 
     */
    protected Connection getConnectionOPE() throws SQLException {
        return getConnection(_poolName_OPE);
    }

    /**
     * Get a Connection from the fallback database connection pool
     * @return Connection from the fallback database connection pool; Null if connection cannot be obtained
     * @throws SQLException 
     */
//    protected Connection getConnectionFB() throws SQLException {
//        return getConnection(_poolName_FB);
//    }

    /**
     * Get a Connection from the staging server database connection pool
     * @return Connection from the staging server database connection pool; Null if connection cannot be obtained
     * @throws SQLException 
     */
    protected Connection getConnectionSTG() throws SQLException {
        return getConnection(_poolName_STG);
    }

    /**
     * Return the specified Connection back to the specified connection pool
     * @param poolName Name of the connection pool
     * @param conn Connection to return to the pool
     */
    private void freeConnection(String poolName, Connection conn) {
        if (conn != null)
            getConnectionManager().freeConnection(poolName, conn);
    }

    /**
     * Return the specified Connection back to the OPE connection pool
     * @param conn Connection to return to the OPE connection pool
     */
    protected void freeConnectionOPE(Connection conn) {
        freeConnection(_poolName_OPE, conn);
    }

    /**
     * Return the specified Connection back to the fallback connection pool
     * @param conn Connection to return to the fallback connection pool
     */
//    protected void freeConnectionFB(Connection conn) {
//        freeConnection(_poolName_FB, conn);
//    }

    /**
     * Return the specified Connection back to the staging server connection pool
     * @param conn Connection to return to the staging server connection pool
     */
    protected void freeConnectionSTG(Connection conn) {
        freeConnection(_poolName_STG, conn);
    }

    /**
     * Mark the beginning of a database transaction block. Auto-commit is set to false.
     * @param conn Connection to use for the transaction
     * @throws SQLException
     */
    protected void beginTransaction(Connection conn) throws SQLException {
        conn.setAutoCommit(false);
    }

    /**
     * Mark the end of a database transaction block. SQL statements enclosed within the transaction block are commited. Auto-commit is reset to true.
     * @param conn Connection to use for the transaction
     * @throws SQLException
     */
    protected void endTransaction(Connection conn) throws SQLException {
        conn.commit();
        conn.setAutoCommit(true);
    }

    /**
     * Rollback all SQL statement execution since the last database transaction commit
     * @param conn Connection to use for the rollback
     * @throws SQLException
     */
    protected void rollback(Connection conn) throws SQLException {
        // rollback only if auto-commit has been disabled
        if (!conn.getAutoCommit())
            conn.rollback();
    }

    /**
     * Explicitly close the specified ResultSet and PreparedStatement
     * @param rs ResultSet to close
     * @param prepStmt PreparedStatement to close
     */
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

    /**
     * Generic execution of PreparedStatement for query
     * @param sqlStmtType Type of SQL statement to execute
     * @param conn Connection to use for execution
     * @param prepStmtStr String expression for the PreparedStatement to execute
     * @param obj (Optional) Object containing the parameters for use in parameter-substitution
     * @param extractData True if data in ResultSet is to be stored in the UDBResultSetHolder structure
     * @return UDBResultSetHolder containing the information and data retrieved from the ResultSet
     * @throws SQLException
     */
    protected UDBResultSetHolder execPrepStmtQueryByObj(int sqlStmtType, Connection conn, String prepStmtStr, Object obj, boolean extractData) throws SQLException {
        PreparedStatement prepStmt = null;
        ResultSet rs = null;
        UDBResultSetHolder rsHolder = null;

        try {
            prepStmt = conn.prepareStatement(prepStmtStr);
            prepStmt = setPrepStmt(sqlStmtType, prepStmtStr, prepStmt, obj);
            rs = prepStmt.executeQuery();
            rsHolder = new UDBResultSetHolder(rs, prepStmtStr, extractData);
        }
        catch (SQLException ex) {
            throw ex;
        }
        finally {
            releaseResources(rs, prepStmt);
        }

        return rsHolder;
    }

    /**
     * Generic execution of PreparedStatement for INSERT, UPDATE and DELETE
     * @param sqlStmtType Type of SQL statement to execute
     * @param conn Connection to use for execution
     * @param prepStmtStr String expression for the PreparedStatement to execute
     * @param obj (Optional) Object containing the parameters for use in parameter-substitution
     * @return Number of rows affected by the execution of the PreparedStatement
     * @throws SQLException
     */
    protected int execPrepStmtUpdateByObj(int sqlStmtType, Connection conn, String prepStmtStr, Object obj) throws SQLException {
        PreparedStatement prepStmt = null;
        int rowsAffected = 0;

        if (conn != null) {
            try {
                prepStmt = conn.prepareStatement(prepStmtStr);
                prepStmt = setPrepStmt(sqlStmtType, prepStmtStr, prepStmt, obj);
                rowsAffected = prepStmt.executeUpdate();
            }
            catch (SQLException ex) {
                //conn.rollback();
                throw ex;
            }
            finally {
                releaseResources(null, prepStmt);
            }
        }

        return rowsAffected;
    }

    /**
     * Generic batch execution of PreparedStatement for INSERT, UPDATE and DELETE
     * @param sqlStmtType Type of SQL statement to execute
     * @param conn Connection to use for execution
     * @param prepStmtStr String expression for the PreparedStatement to execute
     * @param objs Vector containing the objects storing the parameters for use in parameter-substitution
     * @return int[] containing the result of the batch execution
     * @throws SQLException
     */
    protected int[] execPrepStmtUpdateByVector(int sqlStmtType, Connection conn, String prepStmtStr, Vector objs) throws SQLException {
        PreparedStatement prepStmt = null;
        int execRes[] = null;

        if (conn != null) {
            try {
                prepStmt = conn.prepareStatement(prepStmtStr);
                int expObjCnt = objs.size();
                for (int i = 0; i < expObjCnt; i++) {
                    Object obj = objs.elementAt(i);
                    prepStmt = setPrepStmt(sqlStmtType, prepStmtStr, prepStmt, obj);
                    prepStmt.addBatch();
                }
                execRes = prepStmt.executeBatch();
            }
            catch (SQLException ex) {
                //conn.rollback();
                throw ex;
            }
            finally {
                releaseResources(null, prepStmt);
            }
        }

        return execRes;
    }

    /**
     * Extract records containing Site Inventory data from UDBResultSetHolder
     * @param rsHolder UDBResultSetHolder containing the raw data retrieved from a SQL query
     * @return Vector containing the Site Inventory records
     */
    protected Vector extractSiteInventoryData(UDBResultSetHolder rsHolder) {
        Vector holders = new Vector();

        int index_SiteID = rsHolder.getColumnIndex("SITE_ID");
        int index_CtrlBoxNo = rsHolder.getColumnIndex("CTRL_BOX_NO");
        int index_TeleLineNo = rsHolder.getColumnIndex("TELE_LINE_NO");
        int index_CtrlType = rsHolder.getColumnIndex("CTRL_TYPE");

        rsHolder.beforeFirst();
        while (rsHolder.next()) {
            int siteID = rsHolder.getInt(index_SiteID);
            String ctrlBoxNo = rsHolder.getString(index_CtrlBoxNo);
            String teleLineNo = rsHolder.getString(index_TeleLineNo);
            String ctrlType = rsHolder.getString(index_CtrlType);
            SiteInventoryHolder siteInventoryHolder = new SiteInventoryHolder(siteID, ctrlBoxNo, teleLineNo, ctrlType);
            holders.addElement(siteInventoryHolder);
        }
        return holders;
    }

    /**
     * Extract records containing Region data from UDBResultSetHolder
     * @param rsHolder UDBResultSetHolder containing the raw data retrieved from a SQL query
     * @return Vector containing the Region records
     */
    protected Vector extractRegionData(UDBResultSetHolder rsHolder) {
        Vector holders = new Vector();

        int index_SiteID = rsHolder.getColumnIndex("SITE_ID");
        int index_SSNo = rsHolder.getColumnIndex("SS_NO");
        int index_RegionName = rsHolder.getColumnIndex("REGION_NAME");

        rsHolder.beforeFirst();
        while (rsHolder.next()) {
            int siteID = rsHolder.getInt(index_SiteID);
            int ssNo = rsHolder.getInt(index_SSNo);
            String regionName = rsHolder.getString(index_RegionName);
            RegionHolder regionHolder = new RegionHolder(siteID, ssNo, regionName);
            holders.addElement(regionHolder);
        }
        return holders;
    }

    /**
     * Extract records containing Site Street Config data from UDBResultSetHolder
     * @param rsHolder UDBResultSetHolder containing the raw data retrieved from a SQL query
     * @return Vector containing the Site Street Config records
     */
    protected Vector extractSiteStConfigData(UDBResultSetHolder rsHolder) {
        Vector holders = new Vector();

        int index_SiteID = rsHolder.getColumnIndex("SITE_ID");
        int index_Idx = rsHolder.getColumnIndex("IDX");
        int index_StreetName = rsHolder.getColumnIndex("STREET_NAME");

        rsHolder.beforeFirst();
        while (rsHolder.next()) {
            int siteID = rsHolder.getInt(index_SiteID);
            int idx = rsHolder.getInt(index_Idx);
            String streetName = rsHolder.getString(index_StreetName);
            SiteStConfigHolder siteStConfigHolder = new SiteStConfigHolder(siteID, idx, streetName);
            holders.addElement(siteStConfigHolder);
        }
        return holders;
    }


    /**
     * Extract records containing Failure Class data from UDBResultSetHolder
     * @param rsHolder UDBResultSetHolder containing the raw data retrieved from a SQL query
     * @return Vector containing the Failure Class records
     */
    protected Vector extractFailureClassData(UDBResultSetHolder rsHolder) {
        Vector holders = new Vector();

        int index_SourceID = rsHolder.getColumnIndex("SOURCEID");
        int index_FailureClass = rsHolder.getColumnIndex("FAILURE_CLASS");
        int index_FailureClassDesc = rsHolder.getColumnIndex("FAILURE_CLASS_DESC");

        rsHolder.beforeFirst();
        while (rsHolder.next()) {
            String sourceID = rsHolder.getString(index_SourceID);
            String failureClass = rsHolder.getString(index_FailureClass);
            String failureClassDesc = rsHolder.getString(index_FailureClassDesc);
            FailureClassHolder failureClassHolder = new FailureClassHolder(sourceID, failureClass, failureClassDesc);
            holders.addElement(failureClassHolder);
        }
        return holders;
    }

    /**
     * Extract records containing Problem Code data from UDBResultSetHolder
     * @param rsHolder UDBResultSetHolder containing the raw data retrieved from a SQL query
     * @return Vector containing the Problem Code records
     */
    protected Vector extractProblemCodeData(UDBResultSetHolder rsHolder) {
        Vector holders = new Vector();

        int index_FailureClass = rsHolder.getColumnIndex("FAILURE_CLASS");
        int index_ProblemCode = rsHolder.getColumnIndex("PROBLEM_CODE");
        int index_ProblemCodeDesc = rsHolder.getColumnIndex("PROBLEM_CODE_DESC");

        rsHolder.beforeFirst();
        while (rsHolder.next()) {
            String failureClass = rsHolder.getString(index_FailureClass);
            String problemCode = rsHolder.getString(index_ProblemCode);
            String problemCodeDesc = rsHolder.getString(index_ProblemCodeDesc);
            ProblemCodeHolder problemCodeHolder = new ProblemCodeHolder(failureClass, problemCode, problemCodeDesc);
            holders.addElement(problemCodeHolder);
        }
        return holders;
    }

    /**
     * Extract records containing Signal Inventory data from UDBResultSetHolder
     * @param rsHolder UDBResultSetHolder containing the raw data retrieved from a SQL query
     * @return Vector containing the Signal Inventory records
     */
    protected Vector extractSignalInvData(UDBResultSetHolder rsHolder) {
        Vector holders = new Vector();

        int index_TrafficSignalID = rsHolder.getColumnIndex("TRAFFIC_SIGNAL_ID");
        int index_TempRoadName = rsHolder.getColumnIndex("TEMP_ROAD_NAME");
        int index_SignalizationType = rsHolder.getColumnIndex("SIGNALIZATION_TYPE");
        int index_SystemType = rsHolder.getColumnIndex("SYSTEM_TYPE");

        rsHolder.beforeFirst();
        while (rsHolder.next()) {
            String trafficSignalID = rsHolder.getString(index_TrafficSignalID);
            String tempRoadName = rsHolder.getString(index_TempRoadName);
            String signalizationType = rsHolder.getString(index_SignalizationType);
            String systemType = rsHolder.getString(index_SystemType);
            SignalInventoryHolder signalInvHolder = new SignalInventoryHolder(trafficSignalID, tempRoadName, signalizationType, systemType);
            holders.addElement(signalInvHolder);
        }
        return holders;
    }

    /**
     * Extract records containing Labor Code data from UDBResultSetHolder
     * @param rsHolder UDBResultSetHolder containing the raw data retrieved from a SQL query
     * @return Vector containing the Labor Code records
     */
    protected Vector extractLaborCodeData(UDBResultSetHolder rsHolder) {
        Vector holders = new Vector();

        int index_LaborCode = rsHolder.getColumnIndex("LABOR_CODE");
        int index_Name = rsHolder.getColumnIndex("NAME");

        rsHolder.beforeFirst();
        while (rsHolder.next()) {
            String laborCode = rsHolder.getString(index_LaborCode);
            String name = rsHolder.getString(index_Name);
            LaborCodeHolder laborCodeHolder = new LaborCodeHolder(laborCode, name);
            holders.addElement(laborCodeHolder);
        }
        return holders;
    }

    /**
     * Extract records containing Contractor data from UDBResultSetHolder
     * @param rsHolder UDBResultSetHolder containing the raw data retrieved from a SQL query
     * @return Vector containing the Contractor records
     */
    protected Vector extractContractorData(UDBResultSetHolder rsHolder) {
        Vector holders = new Vector();

        int index_ContractorID = rsHolder.getColumnIndex("CONTRACTOR_ID");
        int index_CompanyName = rsHolder.getColumnIndex("COMPANY_NAME");
        int index_TelNumber = rsHolder.getColumnIndex("TEL_NUMBER");
        int index_FaxNumber = rsHolder.getColumnIndex("FAX_NUMBER");

        rsHolder.beforeFirst();
        while (rsHolder.next()) {
            String contractorID = rsHolder.getString(index_ContractorID);
            String companyName = rsHolder.getString(index_CompanyName);
            String telNo = rsHolder.getString(index_TelNumber);
            String faxNo = rsHolder.getString(index_FaxNumber);
            ContractorHolder contractorHolder = new ContractorHolder(contractorID, companyName, telNo, faxNo);
            holders.addElement(contractorHolder);
        }
        return holders;
    }

    /**
     * Extract records containing WO Status data from UDBResultSetHolder
     * @param rsHolder UDBResultSetHolder containing the raw data retrieved from a SQL query
     * @return Vector containing the WO Status records
     */
    protected Vector extractWOStatusData(UDBResultSetHolder rsHolder) {
        Vector holders = new Vector();

        int index_Status = rsHolder.getColumnIndex("STATUS");
        int index_Description = rsHolder.getColumnIndex("DESCRIPTION");

        rsHolder.beforeFirst();
        while (rsHolder.next()) {
            String status = rsHolder.getString(index_Status);
            String desc = rsHolder.getString(index_Description);
            WOStatusHolder woStatusHolder = new WOStatusHolder(status, desc);
            holders.addElement(woStatusHolder);
        }
        return holders;
    }

    /**
     * Extract records containing GLIDE Technical Alarm Description data from UDBResultSetHolder
     * @param rsHolder UDBResultSetHolder containing the raw data retrieved from a SQL query
     * @return Vector containing the GLIDE Technical Alarm Description records
     */
    protected Vector extractGLTechAlarmDescData(UDBResultSetHolder rsHolder) {
        Vector holders = new Vector();

        int index_AlarmCode = rsHolder.getColumnIndex("ALARM_CODE");
        int index_AlarmMnemonic = rsHolder.getColumnIndex("ALARM_MNEMONIC");
        int index_AlarmDesc = rsHolder.getColumnIndex("ALARM_DESC");

        rsHolder.beforeFirst();
        while (rsHolder.next()) {
            int alarmCode = rsHolder.getInt(index_AlarmCode);
            String alarmMnemonic = rsHolder.getString(index_AlarmMnemonic);
            String alarmDesc = rsHolder.getString(index_AlarmDesc);
            GLTechAlarmDescHolder glTechAlarmDescHolder = new GLTechAlarmDescHolder(alarmCode, alarmMnemonic, alarmDesc);
            holders.addElement(glTechAlarmDescHolder);
        }

        return holders;
    }

    /**
     * Extract raw data from a UDBResultSetHolder and store the records (in their own customised data structure) within a Vector
     * @param holderType Type of customised data structure for storing the raw data
     * @param rsHolder Source UDBResultSetHolder for extracting the raw data
     * @return Vector containing the records extracted from the specified UDBResultSetHolder
     */
    protected Vector extractDataFromHolder(int holderType, UDBResultSetHolder rsHolder) {
        Vector records = null;
        switch (holderType) {
            case UDBResultSetHolder.TYPE_SITEINV: {records = extractSiteInventoryData(rsHolder); break;}
            case UDBResultSetHolder.TYPE_REGION: {records = extractRegionData(rsHolder); break;}
            case UDBResultSetHolder.TYPE_SITESTCONFIG: {records = extractSiteStConfigData(rsHolder); break;}
            case UDBResultSetHolder.TYPE_GLTECHALARMDESC: {records = extractGLTechAlarmDescData(rsHolder); break;}
            case UDBResultSetHolder.TYPE_FAILURECLASS: {records = extractFailureClassData(rsHolder); break;}
            case UDBResultSetHolder.TYPE_PROBLEMCODE: {records = extractProblemCodeData(rsHolder); break;}
            case UDBResultSetHolder.TYPE_SIGNALINV: {records = extractSignalInvData(rsHolder); break;}
            case UDBResultSetHolder.TYPE_LABORCODE: {records = extractLaborCodeData(rsHolder); break;}
            case UDBResultSetHolder.TYPE_CONTRACTOR: {records = extractContractorData(rsHolder); break;}
            case UDBResultSetHolder.TYPE_WOSTATUS: {records = extractWOStatusData(rsHolder); break;}
            default: break;
        }
        return records;
    }

    /**
     * Clear a target table & populate it with data from an identically structured source table.
     * @param srcConn Connection to source table
     * @param destConn Connection to target table
     * @param rsHolderType Type of custom structure to use for storing data from the souce table
     * @param sqlStmtStr_SrcQuery SQL statement to execute for querying the source table
     * @param sqlStmtStr_DestClear SQL statement to execute for clearing the target table
     * @param sqlStmtStr_DestIns SQL statement to execute for inserting records into the target table
     * @param sqlStmt_InsType Type of record insertion; determines the manner in which parameters within prepared statements are set
     * @return True if the cloning operation is successful, False if unsuccessful
     */
    protected final boolean cloneTable(Connection srcConn,
                                       Connection destConn,
                                       int rsHolderType,
                                       String sqlStmtStr_SrcQuery,
                                       String sqlStmtStr_DestClear,
                                       String sqlStmtStr_DestIns,
                                       int sqlStmt_InsType) {
        boolean res = false;
        try {
            beginTransaction(srcConn);
            beginTransaction(destConn);
            // query source table
            UDBResultSetHolder rsHolder = execPrepStmtQueryByObj(SQLSTMT_QUERY, srcConn, sqlStmtStr_SrcQuery, null, true);
            // extract and store query results in holders
            Vector recordHolders = extractDataFromHolder(rsHolderType, rsHolder);
            // clear destination table
            int rowsDel = execPrepStmtUpdateByObj(SQLSTMT_DELETE, destConn, sqlStmtStr_DestClear, null);
            // insert into destination table
            int[] rowsIns = execPrepStmtUpdateByVector(sqlStmt_InsType, destConn, sqlStmtStr_DestIns, recordHolders);
            endTransaction(srcConn);
            endTransaction(destConn);
            res = true;
        }
        catch (SQLException ex) {
            _log.exception(ex);
            try {
                rollback(destConn);
            }
            catch (SQLException ex1) {
                _log.exception(ex1);
;
            }
        }
        return res;
    }

    /**
     * Insert parameters into the specified SQL UPDATE prepared statement
     * @param prepStmtStr SQL update prepared statement containing the substitutable parameter place-holders "?"
     * @param params Parameters for insertion into the specified prepared statement
     * @return String expression for the SQL statement based on the supplied parameters
     */
    protected String expandUpdateSQLStmtStr(String prepStmtStr, String[] params) {
        // UPDATE SchemaName.TableName SET field_1 = ?, field_2 = ?, field_3 = ? WHERE field_1 = ?
        // token count == param count
        StringTokenizer tokens = new StringTokenizer(prepStmtStr, "?");
        StringBuffer strBuf = new StringBuffer();
        try {
            int tokenCnt = tokens.countTokens();
            for (int i = 0; i < tokenCnt; i++) {
                strBuf.append(tokens.nextToken());
                strBuf.append(params[i]);
            }
            return strBuf.toString();
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), "Log SQL PreparedStatement failed.", 0);
            _log.exception(ex);
            return prepStmtStr;
        }
    }

    /**
     * Insert parameters into the specified SQL INSERT prepared statement
     * @param prepStmtStr SQL INSERT prepared statement containing the substitutable parameter place-holders "?"
     * @param params Parameters for insertion into the specified prepared statement
     * @return String expression for the SQL statement based on the supplied parameters
     */
    protected String expandInsertSQLStmtStr(String prepStmtStr, String[] params) {
        // INSERT INTO SchemaName.TableName (field_1, field_2, field_3) VALUES (?,?,?)
        // token count == param count + 1
        StringTokenizer tokens = new StringTokenizer(prepStmtStr, "?");
        StringBuffer strBuf = new StringBuffer();
        try {
            int paramCnt = params.length;
            for (int i = 0; i < paramCnt; i++) {
                strBuf.append(tokens.nextToken());
                strBuf.append(params[i]);
            }
            strBuf.append(tokens.nextToken());
            return strBuf.toString();
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), "Log SQL PreparedStatement failed.", 0);
            _log.exception(ex);
            return prepStmtStr;
        }
    }

    /**
     * Return the string expression for the specified SQL DELETE prepared statement
     * @param prepStmtStr SQL DELETE prepared statement
     * @param params No parameter expected
     * @return String expression for the SQL statement
     */
    protected String expandDeleteSQLStmtStr(String prepStmtStr, String[] params) {
        // DELETE FROM SchemaName.TableName
        // param count == 0
        return prepStmtStr;
    }

    /**
     * Return the string expression for the specified SQL SELECT prepared statement
     * @param prepStmtStr SQL SELECT prepared statement
     * @param params No parameter expected
     * @return String expression for the SQL statement
     */
    protected String expandQuerySQLStmtStr(String prepStmtStr, String[] params) {
        // SELECT * FROM SchemaName.TableName
        // param count == 0
        return prepStmtStr;
    }

    /**
     * Insert parameters into the specified SQL SELECT prepared statement
     * @param prepStmtStr SQL SELECT prepared statement containing the substitutable parameter place-holders "?"
     * @param params Parameters for insertion into the specified prepared statement
     * @return String expression for the SQL statement based on the supplied parameters
     */
    protected String expandQueryCondSQLStmtStr(String prepStmtStr, String[] params) {
        // SELECT * FROM SchemaName.TableName WHERE field_1 = ?
        // token count == param count
        return expandUpdateSQLStmtStr(prepStmtStr, params);
    }

    /**
     * Abstract method for setting the substitution parameters (if any) for the specified PreparedStatement
     * @param sqlStmtType Type of SQL PreparedStatement
     * @param prepStmtStr String expression for the PreparedStatement
     * @param prepStmt PreparedStatement to be used for setting the substitution parameters
     * @param obj (Optional) Object containing the parameters to be used for substitution
     * @return PreparedStatement containing the specified parameters
     * @throws SQLException
     */
    abstract protected PreparedStatement setPrepStmt(int sqlStmtType, String prepStmtStr, PreparedStatement prepStmt, Object obj) throws SQLException;

    /**
     * Abstract method for executing the mapping operation for the descendant class
     * @return True if successful; False if unsuccessful
     */
    abstract protected boolean mapStaticData();


    /**
     * Log SQL statement to be executed
     * @param sqlStmtStr SQL statement to log
     */
    protected void logSQLStmt(String sqlStmtStr) {
        _log.debug( "", sqlStmtStr, 0);
    }

    /**
     * Log mapping failure
     * @param srcDB Source database name
     * @param srcSchema Source schema name
     * @param srcTable Source table name
     * @param destDB Destination database name
     * @param destSchema Destination schema name
     * @param destTable Destination table name
     * @param ex Exception encountered
     */
    protected void logMapError(String srcDB, String srcSchema, String srcTable, String destDB, String destSchema, String destTable, Exception ex) {
        StringBuffer errMsg = new StringBuffer();
        errMsg.append("Map ");
        errMsg.append(srcDB + " ");
        errMsg.append(srcSchema + "." + srcTable + " to ");
        errMsg.append(destDB + " ");
        errMsg.append(destSchema + "." + destTable);
        errMsg.append(" failed.");

        _log.warn( (ex != null) ? ex.toString() : "", errMsg.toString(), 0);
        if (ex != null)
            _log.exception(ex);
    }

    /**
     * Log failure to get database connection
     * @param poolName Name of database connection pool to get connection from
     */
    protected void logGetConnFailure(String poolName) {
        _log.warn( "", "Connection cannot be obtained from " + poolName, 0);
    }
}

// Holder structures for storing records retrieved from each database table
class GLTechAlarmDescHolder {
    public int alarmCode = 0;
    public String alarmMnemonic = "";
    public String alarmDesc = "";
    public GLTechAlarmDescHolder(int alarmCode, String alarmMnemonic, String alarmDesc) {
        this.alarmCode = alarmCode;
        this.alarmMnemonic = alarmMnemonic;
        this.alarmDesc = alarmDesc;
    }
}

class FailureClassHolder {
    public String sourceID = "";
    public String failureClass = "";
    public String failureClassDesc = "";
    public FailureClassHolder(String sourceID, String failureClass, String failureClassDesc) {
        this.sourceID = sourceID;
        this.failureClass = failureClass;
        this.failureClassDesc = failureClassDesc;
    }
}
class ContractorHolder {
    public String contractorID = "";
    public String companyName = "";
    public String telNo = "";
    public String faxNo = "";
    public ContractorHolder(String contractorID, String companyName, String telNo, String faxNo) {
        this.contractorID = contractorID;
        this.companyName = companyName;
        this.telNo = telNo;
        this.faxNo = faxNo;
    }
}
class ProblemCodeHolder {
    public String failureClass = "";
    public String problemCode = "";
    public String problemCodeDesc = "";
    public ProblemCodeHolder(String failureClass, String problemCode, String problemCodeDesc) {
        this.failureClass = failureClass;
        this.problemCode = problemCode;
        this.problemCodeDesc = problemCodeDesc;
    }
}
class LaborCodeHolder {
    public String laborCode = "";
    public String name = "";
    public LaborCodeHolder(String laborCode, String name) {
        this.laborCode = laborCode;
        this.name = name;
    }
}
class SignalInventoryHolder {
    public String trafficSignalID = "";
    public String tempRdName = "";
    public String signalType = "";
    public String systemType = "";
    public SignalInventoryHolder(String trafficSignalID, String tempRdName, String signalType, String systemType) {
        this.trafficSignalID = trafficSignalID;
        this.tempRdName = tempRdName;
        this.signalType = signalType;
        this.systemType = systemType;
    }
}
class WOStatusHolder {
    public String status = "";
    public String desc = "";
    public WOStatusHolder(String status, String desc) {
        this.status = status;
        this.desc = desc;
    }
}


class SiteInventoryHolder {
    public int siteID = 0;
    public String ctrlBoxNo = "";
    public String teleLineNo = "";
    public String ctrlType = "";
    public SiteInventoryHolder(int siteID, String ctrlBoxNo, String teleLineNo, String ctrlType) {
        this.siteID = siteID;
        this.ctrlBoxNo = ctrlBoxNo;
        this.teleLineNo = teleLineNo;
        this.ctrlType = ctrlType;
    }
}
class RegionHolder {
    public int siteID = 0;
    public int ssNO = 0;
    public String regionName = "";
    public RegionHolder(int siteID, int ssNo, String regionName) {
        this.siteID = siteID;
        this.ssNO = ssNo;
        this.regionName = regionName;
    }
}
class SiteStConfigHolder {
    public int siteID =0;
    public int idx = 0;
    public String streetName = "";
    public SiteStConfigHolder(int siteID, int idx, String streetName) {
        this.siteID = siteID;
        this.idx = idx;
        this.streetName = streetName;
    }
}

class ControllerBoxNumberHolder {
    public String siteID = "";
    public String ctrlBoxNo = "";
    public ControllerBoxNumberHolder(String siteID, String ctrlBoxNo) {
        this.siteID = siteID;
        this.ctrlBoxNo = ctrlBoxNo;
    }
}
class LineNumberHolder {
    public String siteID = "";
    public String lineNo = "";
    public LineNumberHolder(String siteID, String lineNo) {
        this.siteID = siteID;
        this.lineNo = lineNo;
    }
}
class LocationNameHolder {
    public String siteID = "";
    public String location = "";
    public LocationNameHolder(String siteID, String location) {
        this.siteID = siteID;
        this.location = location;
    }
}
class RegionComputerNumberHolder {
    public String siteID = "";
    public String rcNo = "";
    public RegionComputerNumberHolder(String siteID, String rcNo) {
        this.siteID = siteID;
        this.rcNo = rcNo;
    }
}
class LeaseLineLastUpdateTimeHolder {
    public String timestamp = "";
    public LeaseLineLastUpdateTimeHolder(String timestamp) {
        this.timestamp = timestamp;
    }
}