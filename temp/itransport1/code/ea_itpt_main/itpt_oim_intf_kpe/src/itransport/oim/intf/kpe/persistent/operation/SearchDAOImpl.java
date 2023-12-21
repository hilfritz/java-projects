package itransport.oim.intf.kpe.persistent.operation;

import itransport.oim.intf.kpe.persistent.operation.vo.KPEITMapping;
import itransport.oim.intf.kpe.util.Constant;
import itransport.oim.intf.kpe.util.IRHelper;
import itransport.utils.DB_Connection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: KPE Interface
 * </p>
 * <p>
 * Description: Handing of data transmission
 * </p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Tao Xuesong
 * @version 1.0
 */

public class SearchDAOImpl {
    private final static Logger log = Logger.getLogger(SearchDAOImpl.class);
    private static final String EQUIP_ID_QUERY_SQL = "SELECT * FROM DBO.KPE_MCE_EQUIP";
    private final static String KPE_EQT_MAPPING_QUERY_SQL = "SELECT * FROM DBO.KPE_EQUIP_MAPPING UNION SELECT * FROM DBO.MCE_EQUIP_MAPPING";
    private static final String KPEIT_MAPPING_QUERY_SQL = "SELECT * FROM DBO.KPE_MCE_ITPT_ENTEXT_MAPPING";
    private static final String MAPPING_UPDATE_QUERY_SQL = "SELECT UPDATE_DATE FROM DBO.MAPPING_UPDATE WHERE TABLE_NAME = '"
            + Constant.MAPPING_TABLE_NAME + "'";
    private static final String IR_QUERY_SQL = "SELECT IR_ID FROM DBO.IR WHERE ELS_ID1 = ?";
    
    private static final String IR_CAUSE_QUERY_SQL = "SELECT ELS_ID1,ROAD_NAME FROM DBO.IR WHERE IR_ID = ?";
    
    // KPE_MCE_ITPT_ENTEXT_MAPPING TABLE FIELDS
    private final static String KPE_ROAD_NAME = "KPE_ROAD_NAME";
    private final static String KPE_DIR = "KPE_DIR";
    private final static String KPE_LOC_CODE = "KPE_LOC_CODE";
    private final static String KPE_LOC_DETAIL = "KPE_LOC_DETAIL";
    private final static String ITPT_ROAD_NAME = "ITPT_ROAD_NAME";
    private final static String ITPT_DIR = "ITPT_DIR";
    private final static String ITPT_LOC_CODE = "ITPT_LOC_CODE";
    private final static String ITPT_LOC_DETAIL = "ITPT_LOC_DETAIL";
    private final static String ITPT_CREATE_FLAG = "ITPT_CREATE_FLAG";
    private final static String SYMBOL = "SYMBOL";
    private final static String SLIP_LEN = "SLIP_LEN";
    private final static String ITPT_REF_KM = "ITPT_REF_KM";
    private final static String FORMULA_PLUS = "FORMULA_PLUS";
    private final static String FORMULA_MINUS = "FORMULA_MINUS";
    
    /**
     * retrieve table updated date
     * 
     * @return long
     * @exception SQLException
     * */
    
    public long getUpdatedDate() throws SQLException {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            // conn = this.getConnection();
            conn = DB_Connection.getOperationConnection(false);
            
            ps = conn.prepareStatement(MAPPING_UPDATE_QUERY_SQL);
            rs = ps.executeQuery();
            if (rs.next())
                return rs.getTimestamp("UPDATE_DATE").getTime();
        } finally {
            DB_Connection.close(conn, ps, rs);
        }
        return 0l;
    }
    
    /**
     * retrieve all equipment id from database
     * 
     * @return List
     * @exception SQLException
     * */
    
    public List<String> ListAllEquipID() throws SQLException {
        List<String> list = new ArrayList<String>();
        Connection conn = null;
        ResultSet rs = null;
        PreparedStatement ps = null;
        try {
            // conn = this.getConnection();
            conn = DB_Connection.getOperationConnection(false);
            
            ps = conn.prepareStatement(EQUIP_ID_QUERY_SQL);
            rs = ps.executeQuery();
            while (rs.next())
                list.add(rs.getString("EQUIP_ID"));
        } finally {
            DB_Connection.close(conn, ps, rs);
        }
        return list;
    }
    
    /**
     * retrieve all records from DB
     * 
     * @param map
     *            Map
     * @exception SQLException
     * */
    
    public void listAllKPEEqtMapping(Map<String, Integer> map) throws SQLException {
        Connection conn = null;
        ResultSet rs = null;
        PreparedStatement ps = null;
        try {
            // conn = this.getConnection();
            conn = DB_Connection.getOperationConnection(false);
            
            ps = conn.prepareStatement(KPE_EQT_MAPPING_QUERY_SQL);
            rs = ps.executeQuery();
            while (rs.next())
                map.put(rs.getString("EQUIP_ID"), new Integer(rs.getInt("LINK_ID")));
        } finally {
            DB_Connection.close(conn, ps, rs);
        }
    }
    
    /**
     * retrieve all records from DB
     * 
     * @return List
     * @exception SQLException
     * */
    
    public List<KPEITMapping> listAllKPEITMapping() throws SQLException {
        List<KPEITMapping> list = new ArrayList<KPEITMapping>();
        Connection conn = null;
        ResultSet rs = null;
        PreparedStatement ps = null;
        try {
            // conn = this.getConnection();
            conn = DB_Connection.getOperationConnection(false);
            
            ps = conn.prepareStatement(KPEIT_MAPPING_QUERY_SQL);
            rs = ps.executeQuery();
            while (rs.next()) {
                KPEITMapping mapping = new KPEITMapping();
                this.setKPEITMapping(mapping, rs);
                list.add(mapping);
                
            }
        } finally {
            DB_Connection.close(conn, ps, rs);
        }
        return list;
    }
    
    /**
     * get cause IR_ID from database table IR based on the elsID passed in
     * <p>
     * if not found return -1
     * 
     * @param elsID
     *            int
     * @return int
     * @exception SQLException
     * */
    
    public int getCauseIRID(int elsID) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            // conn = this.getConnection();
            conn = DB_Connection.getOperationConnection(false);
            
            ps = conn.prepareStatement(IR_QUERY_SQL);
            ps.setInt(1, elsID);
            rs = ps.executeQuery();
            if (rs.next())
                return rs.getInt("IR_ID");
        } catch (SQLException sqlEx) {
            log.error("[ISearchDAO]getCauseIRID() error", sqlEx);
        } finally {
            DB_Connection.close(conn, ps, rs);
        }
        return Constant.NOT_FOUND_CAUSE;
    }
    
    /**
     * get cause IR ELS_ID1 and Road Name from database table IR based on the IR ID passed in
     * <p>
     * if not found return -1
     * 
     * @param irID
     *            int
     * @return Map
     * */
    
    public Map<String, String> getCauseELSID(int irID) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        // key : ELS_ID1, value : ROAD_NAME
        Map<String, String> map = new HashMap<String, String>();
        try {
            // conn = this.getConnection();
            conn = DB_Connection.getOperationConnection(false);
            
            ps = conn.prepareStatement(IR_CAUSE_QUERY_SQL);
            ps.setInt(1, irID);
            rs = ps.executeQuery();
            while (rs.next()) {
                map.put("ELS_ID1", rs.getString("ELS_ID1"));
                map.put("ROAD_NAME", rs.getString("ROAD_NAME"));
            }
        } catch (SQLException sqlEx) {
            log.error("[ISearchDAO]getCauseELSID() error", sqlEx);
        } finally {
            DB_Connection.close(conn, ps, rs);
        }
        return map;
    }
    
    /**
     * set bean based on the ResultSet passed in
     * 
     * @param mapping
     *            KPEITMapping
     * @param rs
     *            ResultSet
     * @exception SQLException
     * */
    private void setKPEITMapping(KPEITMapping mapping, ResultSet rs) throws SQLException {
        mapping.setFormularMinus(rs.getString(FORMULA_MINUS));
        mapping.setFormularPlus(rs.getString(FORMULA_PLUS));
        mapping.setItptCreateFlag(rs.getInt(ITPT_CREATE_FLAG));
        mapping.setItptDir(rs.getInt(ITPT_DIR));
        mapping.setItptLocCode(rs.getInt(ITPT_LOC_CODE));
        mapping.setItptLocDetail(rs.getString(ITPT_LOC_DETAIL));
        mapping.setItptRefKM(rs.getFloat(ITPT_REF_KM));
        mapping.setItptRoadName(rs.getString(ITPT_ROAD_NAME));
        mapping.setKpeDir(rs.getInt(KPE_DIR));
        mapping.setKpeLocCode(rs.getInt(KPE_LOC_CODE));
        mapping.setKpeLocDetail(rs.getString(KPE_LOC_DETAIL));
        mapping.setKpeRoadName(rs.getString(KPE_ROAD_NAME));
        mapping.setSlipLen(rs.getFloat(SLIP_LEN));
        mapping.setSymbol(rs.getString(SYMBOL));
    }
    
    /**
     * test Gisdata
     * 
     * @return List
     * @exception SQLException
     * */
    
    public void testAllKPEITMapping() {
        Connection conn = null;
        ResultSet rs = null;
        PreparedStatement ps = null;
        try {
            // conn = this.getConnection();
            conn = DB_Connection.getOperationConnection(false);
            ps = conn.prepareStatement(KPEIT_MAPPING_QUERY_SQL);
            rs = ps.executeQuery();
            
            // / test GISdate ///////
            ps = conn.prepareStatement(KPEIT_MAPPING_QUERY_SQL);
            rs = ps.executeQuery();
            while (rs.next()) {
                KPEITMapping mapping = new KPEITMapping();
                this.setKPEITMapping(mapping, rs);
                IRHelper.testGISEntExtData(mapping);
            }
            // ///////////////////////
        } catch (SQLException sqlEx) {
            log.error("[testAllKPEITMapping error", sqlEx);
        } finally {
            DB_Connection.close(conn, ps, rs);
        }
        return;
    }

}
