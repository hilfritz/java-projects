package itransport.oim.intf.kpe.persistent.gis;

import itransport.utils.DB_Connection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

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

public class UpdateDAOImpl {
    private final static int INVALID_VALUE = -1;
    
    public UpdateDAOImpl() {
    }
    
    /**
     * update table based on the table passed in
     * 
     * @param equipID
     *            String
     * @param status
     *            String
     * @param which
     *            int
     * @exception SQLException
     * */
    
    public void update(String equipID, String status, int which) throws SQLException {
        String[] strArray = SQLHelper.getESignBoardUpdateStatusSQL(which);
        if (strArray == null)
            return;
        
        int length = strArray.length;
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            // conn = this.getConnection(false);
            conn = DB_Connection.getOperationConnection(false);
            
            for (int i = 0; i < length; i++) {
                System.err.println(strArray[i]);
                ps = conn.prepareStatement(strArray[i]);
                ps.setString(1, status);
                ps.setString(2, equipID);
                System.err.println(strArray[i]);
                ps.executeUpdate();
            }
            
            conn.commit();
        } catch (Exception ex) {
            DB_Connection.rollback(conn);
            throw new SQLException(ex.getMessage(), ex);
        } finally {
            DB_Connection.close(conn, ps);
        }
    }
    
    /**
     * insert value into table
     * 
     * @param equipmentID
     *            String
     * @param bitmaps
     *            String[]
     * @param texts
     *            String[]
     * @param which
     *            int
     * @exception SQLException
     * */
    /*
     * public void update(String equipmentID, String[] bitmaps, String[] texts, int which) throws SQLException{ int
     * bitIndex = 0; if(bitmaps != null) bitIndex = bitmaps.length;
     * 
     * int textIndex = 0; if(texts != null) textIndex = texts.length;
     * 
     * int index = 1; String[] strArray = SQLHelper.getESignBoardUpdateDisplaySQL(bitIndex, textIndex, which);
     * if(strArray == null) return;
     * 
     * int arrLength = strArray.length;
     * 
     * Connection conn = null; PreparedStatement ps = null; try{ conn = this.getConnection(false); for(int i = 0; i <
     * arrLength; i ++){ System.err.println(strArray[i]); index = 1; ps = conn.prepareStatement(strArray[i]); for(int j
     * = 0; j < bitIndex; j ++){ ps.setString(index, bitmaps[j]); System.err.println("bitmaps : " + bitmaps[j]);
     * index++; }
     * 
     * for (int j = 0; j < textIndex; j++) { ps.setString(index, texts[j]); System.err.println("textIndex : " + texts[j]
     * + ":: " + index); index++; } ps.setString(index, equipmentID); ps.executeUpdate(); } conn.commit();
     * }catch(Exception ex){ DB_Connection.rollback(conn); throw new SQLException(ex.getMessage(),ex); }finally{
     * DB_Connection.close(conn, ps); } }
     */

    /**
     * update value into table
     * 
     * @param equipmentID
     *            String
     * @param bitmaps
     *            String[]
     * @param texts
     *            String[]
     * @param which
     *            int
     * @exception SQLException
     * */
    
    public void updateMixed(String equipmentID, String[] bitmaps, String[] texts, int which) throws SQLException {
        int bitIndex = 0;
        
        if (bitmaps != null)
            bitIndex = bitmaps.length;
        
        int textIndex = 0;
        if (texts != null)
            textIndex = texts.length;
        
        int index = 1;
        String[] strArray = SQLHelper.getESignBoardUpdateDisplaySQL(bitIndex, textIndex, which);
        if (strArray == null)
            return;
        int arrLength = strArray.length;
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            // conn = this.getConnection(false);
            conn = DB_Connection.getOperationConnection(false);
            
            for (int i = 0; i < arrLength; i++) {
                index = 1;
                ps = conn.prepareStatement(strArray[i]);
                for (int j = 0; j < bitIndex; j++) {
                    // /////////////Convert 00 to Itransport "0" Feb 2006 Yang xiaobo
                    if (bitmaps[j].equalsIgnoreCase("00"))
                        bitmaps[j] = "0";
                    // //////////////
                    ps.setString(index, bitmaps[j]);
                    index++;
                }
                
                for (int j = 0; j < textIndex; j++) {
                    ps.setString(index, texts[j]);
                    index++;
                }
                ps.setString(index, equipmentID);
                ps.executeUpdate();
            }
            conn.commit();
        } catch (Exception ex) {
            DB_Connection.rollback(conn);
            throw new SQLException(ex.getMessage(), ex);
        } finally {
            DB_Connection.close(conn, ps);
        }
    }
    
    /**
     * update value into table, only graphic code in the table column
     * 
     * @param equipmentID
     *            String
     * @param bitmaps
     *            String[]
     * @param which
     *            int
     * @exception SQLException
     * */
    
    public void updateGraphic(String equipmentID, String[] bitmaps, int which) throws SQLException {
        int bitIndex = 0;
        
        if (bitmaps != null)
            bitIndex = bitmaps.length;
        int index = 1;
        String[] strArray = SQLHelper.getESignBoardUpdateDisplaySQL(bitIndex, INVALID_VALUE, which);
        if (strArray == null)
            return;
        int arrLength = strArray.length;
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            // conn = this.getConnection(false);
            conn = DB_Connection.getOperationConnection(false);
            
            for (int i = 0; i < arrLength; i++) {
                index = 1;
                ps = conn.prepareStatement(strArray[i]);
                for (int j = 0; j < bitIndex; j++) {
                    ps.setString(index, bitmaps[j]);
                    index++;
                }
                ps.setString(index, equipmentID);
                ps.executeUpdate();
            }
            conn.commit();
        } catch (Exception ex) {
            DB_Connection.rollback(conn);
            throw new SQLException(ex.getMessage(), ex);
        } finally {
            DB_Connection.close(conn, ps);
        }
    }
    
    /**
     * update value into table, only message in the table column
     * 
     * @param equipmentID
     *            String
     * @param texts
     *            String[]
     * @param which
     *            int
     * @exception SQLException
     * */
    
    public void updateMessage(String equipmentID, String[] texts, int which) throws SQLException {
        int textIndex = 0;
        
        if (texts != null)
            textIndex = texts.length;
        int index = 1;
        String[] strArray = SQLHelper.getESignBoardUpdateDisplaySQL(INVALID_VALUE, textIndex, which);
        
        if (strArray == null)
            return;
        int arrLength = strArray.length;
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            // conn = this.getConnection(false);
            conn = DB_Connection.getOperationConnection(false);
            
            for (int i = 0; i < arrLength; i++) {
                index = 1;
                ps = conn.prepareStatement(strArray[i]);
                for (int j = 0; j < textIndex; j++) {
                    ps.setString(index, texts[j]);
                    index++;
                }
                ps.setString(index, equipmentID);
                ps.executeUpdate();
            }
            conn.commit();
        } catch (Exception ex) {
            DB_Connection.rollback(conn);
            throw new SQLException(ex.getMessage(), ex);
        } finally {
            DB_Connection.close(conn, ps);
        }
    }

}
