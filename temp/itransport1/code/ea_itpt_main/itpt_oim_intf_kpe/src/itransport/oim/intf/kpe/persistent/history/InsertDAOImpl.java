package itransport.oim.intf.kpe.persistent.history;

import itransport.KPEMCETrafficMeasure;
import itransport.oim.intf.kpe.persistent.history.vo.Attribute;
import itransport.oim.intf.kpe.persistent.history.vo.TravelTime;
import itransport.utils.DB_Connection;

import java.io.ByteArrayInputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

import org.apache.log4j.Logger;

/**
 * 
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

public class InsertDAOImpl {
    
    private final static Logger log = Logger.getLogger(InsertDAOImpl.class);
    
    private final static String IMAGE_INSERT_STATEMENT = "INSERT INTO DBO.HIST_MCE_TDS(DATE_TIME, EQUIP_ID, IMAGE) VALUES(?,?,?)";
    private final static String ATTRIBUTE_INSERT_STATEMENT = "INSERT INTO DBO.HIST_KPE_MCE_ATTRIBUTE(EQUIP_ID, DATE_TIME, ATTRIBUTE, ATTRIBUTE_TYPE) VALUES(?,?,?,?)";
    private final static String TRAVEL_TIME_INSERT_STATEMENT = "INSERT INTO DBO.HIST_KPE_MCE_TRAVEL_TIME(DATE_TIME, ORIGIN, DESTINATION, TRAVEL_TIME) VALUES(?,?,?,?)";
    
    private final static String TRAFFIC_DATA_INSERT_STATEMENT = "INSERT INTO DBO.HIST_KPE_MCE_TRAFFIC_MEASURE(LINK_ID,DATE_TIME,VOL, OCC, SPEED,HEADWAY,FLOW1,FLOW2,FLOW3,FLOW4,FLOW5) VALUES(?,?,?,?,?,?,?,?,?,?,?)";
    
    /**
     * insert passed data into table HIST_KPE_MCE_ATTRIBUTE
     * 
     * @param _attribute
     *            Attribute
     * @exception SQLException
     * */
    
    public void insert(Attribute _attribute) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            // conn = this.getConnection(false);
            conn = DB_Connection.getHistoryConnection(false);
            
            pstmt = conn.prepareStatement(ATTRIBUTE_INSERT_STATEMENT);
            this.prepare(_attribute, pstmt);
            pstmt.executeUpdate();
            
            conn.commit();
            // DB_Connection.commit(conn);
        } catch (Exception ex) {
            DB_Connection.rollback(conn);
            throw new SQLException(ex.getMessage(), ex);
        } finally {
            DB_Connection.close(conn, pstmt);
        }
    }
    
    /**
     * batch insert into table HIST_KPE_MCE_ATTRIBUTE
     * 
     * @param _attributes
     *            Attribute[]
     * @exception SQLException
     * */
    
    public void insert(Attribute[] _attributes) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            // conn = this.getConnection(false);
            conn = DB_Connection.getHistoryConnection(false);
            
            pstmt = conn.prepareStatement(ATTRIBUTE_INSERT_STATEMENT);
            int index = _attributes.length;
            for (int i = 0; i < index; i++) {
                this.prepare(_attributes[i], pstmt);
                pstmt.addBatch();
            }
            pstmt.executeBatch();
            
            conn.commit();
            // DB_Connection.commit(conn);
        } catch (Exception ex) {
            DB_Connection.rollback(conn);
            throw new SQLException(ex.getMessage(), ex);
        } finally {
            DB_Connection.close(conn, pstmt);
        }
    }
    
	/**
	 * insert into table HIST_MCE_TDS
	 * 
	 * @param equipID
	 *            String
	 * @param image
	 *            byte[]
	 * @exception SQLException
	 * */
	public void insert(String equipID, byte[] image) throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getHistoryConnection(false);

			pstmt = conn.prepareStatement(IMAGE_INSERT_STATEMENT);
			pstmt.setTimestamp(1, new Timestamp(System.currentTimeMillis()));
			pstmt.setString(2, equipID);
			pstmt.setBinaryStream(3, new ByteArrayInputStream(image), image.length);
			pstmt.executeUpdate();

			conn.commit();
		} catch (Exception ex) {
			DB_Connection.rollback(conn);
			throw new SQLException(ex.getMessage(), ex);
		} finally {
			DB_Connection.close(conn, pstmt);
		}
	}
    
    /**
     * insert passed data into table HIST_TRAVEL_TIME
     * 
     * @param travelTime
     *            TravalTime
     * @exception SQLException
     * */
    
    public void insert(TravelTime travelTime) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            // conn = this.getConnection(false);
            conn = DB_Connection.getHistoryConnection(false);
            
            pstmt = conn.prepareStatement(TRAVEL_TIME_INSERT_STATEMENT);
            this.prepare(travelTime, pstmt);
            pstmt.executeUpdate();
            conn.commit();
            // DB_Connection.commit(conn);
        } catch (Exception ex) {
            DB_Connection.rollback(conn);
            throw new SQLException(ex.getMessage(), ex);
        } finally {
            DB_Connection.close(conn, pstmt);
        }
    }
    
    /**
     * batch insert passed data into table HIST_TRAVEL_TIME
     * 
     * @param travelTimes
     *            TravalTime[]
     * @exception SQLException
     * */
    
    public void insert(TravelTime[] travelTimes) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            // conn = this.getConnection(false);
            conn = DB_Connection.getHistoryConnection(false);
            
            pstmt = conn.prepareStatement(TRAVEL_TIME_INSERT_STATEMENT);
            
            int index = travelTimes.length;
            // log.debug("Testing(KPE-TravelTime): insert data size = "+index);
            
            for (int i = 0; i < index; i++) {
                this.prepare(travelTimes[i], pstmt);
                pstmt.addBatch();
            }
            pstmt.executeBatch();
            conn.commit();
            DB_Connection.commit(conn);
        } catch (Exception ex) {
            DB_Connection.rollback(conn);
            throw new SQLException(ex.getMessage(), ex);
        } finally {
            DB_Connection.close(conn, pstmt);
        }
    }
    
    private void prepare(Attribute _attribute, PreparedStatement pstmt) throws SQLException {
        pstmt.setString(1, _attribute.getEquipID());
        pstmt.setTimestamp(2, new Timestamp(_attribute.getDateTime()));
        pstmt.setString(3, _attribute.getAttribute());
        pstmt.setString(4, _attribute.getAttributeType());
    }
    
    private void prepare(TravelTime _travelTime, PreparedStatement pstmt) throws SQLException {
        pstmt.setTimestamp(1, new Timestamp(_travelTime.getDateTime()));
        pstmt.setString(2, _travelTime.getOrigin());
        pstmt.setString(3, _travelTime.getDestination());
        pstmt.setShort(4, _travelTime.getTravelTime());
    }
    
    /**
     * insert passed data into table HIST_KPE_MCE_TRAFFIC_MEASURE
     * 
     * @param trafficData
     *            TrafficData
     * @exception SQLException
     * */
    
    public void insert(KPEMCETrafficMeasure trafficData) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            // conn = this.getConnection(false);
            conn = DB_Connection.getHistoryConnection(false);
            
            pstmt = conn.prepareStatement(TRAFFIC_DATA_INSERT_STATEMENT);
            this.prepare(trafficData, pstmt);
            pstmt.executeUpdate();
            conn.commit();
            // DB_Connection.commit(conn);
        } catch (Exception ex) {
            DB_Connection.rollback(conn);
            throw new SQLException(ex.getMessage(), ex);
        } finally {
            DB_Connection.close(conn, pstmt);
        }
    }
    
    /**
     * batch insert passed data into table HIST_KPE_MCE_TRAFFIC_MEASURE
     * 
     * @param trafficData
     *            TrafficData[]
     * @exception SQLException
     * */
    
    public void insert(KPEMCETrafficMeasure[] trafficData) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            // conn = this.getConnection(false);
            conn = DB_Connection.getHistoryConnection(false);
            
            pstmt = conn.prepareStatement(TRAFFIC_DATA_INSERT_STATEMENT);
            int index = trafficData.length;
            for (int i = 0; i < index; i++) {
                this.prepare(trafficData[i], pstmt);
                pstmt.addBatch();
            }
            pstmt.executeBatch();
            conn.commit();
            // DB_Connection.commit(conn);
        } catch (Exception ex) {
            DB_Connection.rollback(conn);
            throw new SQLException(ex.getMessage(), ex);
        } finally {
            DB_Connection.close(conn, pstmt);
        }
    }
    
    public void insertPast(KPEMCETrafficMeasure[] trafficData) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            // conn = this.getConnection(false);
            conn = DB_Connection.getHistoryConnection(false);
            
            pstmt = conn.prepareStatement(TRAFFIC_DATA_INSERT_STATEMENT);
            int index = trafficData.length;
            for (int i = 0; i < index; i++) {
                this.preparePast(trafficData[i], pstmt);
                pstmt.addBatch();
            }
            pstmt.executeBatch();
            conn.commit();
            // DB_Connection.commit(conn);
        } catch (Exception ex) {
            DB_Connection.rollback(conn);
            throw new SQLException(ex.getMessage(), ex);
        } finally {
            DB_Connection.close(conn, pstmt);
        }
    }
    
    private void preparePast(KPEMCETrafficMeasure _trafficData, PreparedStatement pstmt) throws SQLException {
        
        pstmt.setInt(1, _trafficData.linkID);
        pstmt.setTimestamp(2, new Timestamp(_trafficData.dateTime));
        pstmt.setInt(3, _trafficData.vol);
        pstmt.setFloat(4, _trafficData.occ);
        pstmt.setInt(5, _trafficData.speed);
        pstmt.setFloat(6, _trafficData.headway);
        pstmt.setInt(7, _trafficData.vol1);
        pstmt.setInt(8, _trafficData.vol2);
        pstmt.setInt(9, _trafficData.vol3);
        pstmt.setInt(10, _trafficData.vol4);
        pstmt.setInt(11, _trafficData.vol5);
        
    }
    
    private void prepare(KPEMCETrafficMeasure _trafficData, PreparedStatement pstmt) throws SQLException {
        
        pstmt.setInt(1, _trafficData.linkID);
        pstmt.setTimestamp(2, new Timestamp(System.currentTimeMillis()));
        pstmt.setInt(3, _trafficData.vol);
        pstmt.setFloat(4, _trafficData.occ);
        pstmt.setInt(5, _trafficData.speed);
        pstmt.setFloat(6, _trafficData.headway);
        pstmt.setInt(7, _trafficData.vol1);
        pstmt.setInt(8, _trafficData.vol2);
        pstmt.setInt(9, _trafficData.vol3);
        pstmt.setInt(10, _trafficData.vol4);
        pstmt.setInt(11, _trafficData.vol5);
        
    }

}
