package itransport.oim.intf.ts.sql.history;

import itransport.oim.intf.ts.util.LogAdapter;
import itransport.utils.DB_Connection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;

import TS2IT.T_RoadSegment;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * concrete object to implement interface ITSTrafficMeasureDAO <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class DAOHistTSTrafficMeasure implements IDAOHistTSTrafficMeasure {
    private static Logger log = Logger.getLogger(DAOHistTSTrafficMeasure.class);

    private final static String INSERT_SQL_STATEMENT =
        "INSERT INTO dbo.HIST_TS_TRAFFIC_MEASURE(LINK_ID, DATE_TIME, SPEED, STRAIGHT_SPEED, LEFTTURN_SPEED, " +
        "RIGHTTURN_SPEED, SAMPLE_SIZE, STANDARD_DEVIATION, CONFIDENCE_LEVEL, RECONSTITUTION) VALUES(?,?,?,?,?,?,?,?,?,?)";

    /**
     * only insert one record from roadSegment into database
     *
     * @param roadSegment T_RoadSegment
     * @exception SQLException
     * */
    public void insert(T_RoadSegment roadSegment) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getHistoryConnection(false);
            pstmt = conn.prepareStatement(INSERT_SQL_STATEMENT);
            this.prepare(roadSegment, pstmt);
            int inserted = pstmt.executeUpdate();
            //DBUtil.commit(conn);
            conn.commit();
        }
        catch (Exception ex) {
            log.error("Insert T_RoadSegment Error. " +
                                      LogAdapter.obj2Str(roadSegment, false), ex);
            try {
                conn.rollback(); 
            }
            catch(Exception me) {
                log.error("Rollback T_RoadSegment Error. " +
                                      LogAdapter.obj2Str(roadSegment, false), me); 
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * batch insert into databae
     *
     * @param roads T_RoadSegment[]
     * @exception SQLException
     * */
    public void insert(T_RoadSegment[] roads) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getHistoryConnection(false);
            pstmt = conn.prepareStatement(INSERT_SQL_STATEMENT);
            int index = roads.length;
            for (int i = 0; i < index; i++) {
                this.prepare(roads[i], pstmt);
                //pstmt.addBatch();
                pstmt.executeUpdate();
            }
            //pstmt.executeBatch();
            //DBUtil.commit(conn);
            conn.commit();
        }
        catch (Exception ex) {
            log.error("Insert T_RoadSegment[] Error. " + 
                                      LogAdapter.obj2Str(roads, false), ex);
            try {
                conn.rollback();
            }
            catch(Exception me) {
                log.error("Rollback T_RoadSegment[] Error. " + 
                                      LogAdapter.obj2Str(roads, false), me);  
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * batch insert into database, all elements in the List are T_RoadSegment[]
     *
     * @param list List
     * @exception SQLException
     * */
    public void insert(List list) throws SQLException {
        PreparedStatement pstmt = null;
        Connection conn = null;
        int innerLoop = 0;
        T_RoadSegment[] roads = null;

        try {
            //modified by Wang Dongyun
            //conn = this.getConnection(false);
            conn = DB_Connection.getHistoryConnection(false);
            pstmt = conn.prepareStatement(INSERT_SQL_STATEMENT);
            for (Iterator iterator = list.iterator(); iterator.hasNext(); ) {
                roads = (T_RoadSegment[]) (iterator.next());
                innerLoop = roads.length;

                for (int i = 0; i < innerLoop; i++) {
                    this.prepare(roads[i], pstmt);
                    //pstmt.addBatch();
                    pstmt.executeUpdate();
                }
                //pstmt.executeBatch();
            }
            //DBUtil.commit(conn);
            conn.commit();
        }
        catch (Exception ex) {
            log.error("Insert T_RoadSegment[] list Error. " +
                                      LogAdapter.obj2Str(list), ex);
            try {
                conn.rollback();  
            }
            catch(Exception me) {
                log.error("Rollback T_RoadSegment[] list Error. " +
                                      LogAdapter.obj2Str(list), me); 
            }
            throw new SQLException(ex.getMessage());
        }
        finally {
            DB_Connection.close(conn, pstmt);
        }
    }

    /**
     * prepare PreparedStatement based on the T_RoadSegment and PreparedStatement
     *
     * @param road T_RoadSegment
     * @param pstmt PreparedStatement
     * @exception SQLException
     * */
    private void prepare(T_RoadSegment road, PreparedStatement pstmt) throws SQLException {
        pstmt.setInt(1, road.linkID);
        pstmt.setTimestamp(2, new Timestamp(road.computedDate));
        pstmt.setFloat(3, road.averageSpeed);
        pstmt.setFloat(4, road.straightThroughSpeed);
        pstmt.setFloat(5, road.leftTurnSpeed);
        pstmt.setFloat(6, road.rightTurnSpeed);
        pstmt.setInt(7, road.sampleSize);
        pstmt.setFloat(8, road.standardDeviation);
        pstmt.setFloat(9, road.confidenceLevel);
        pstmt.setInt(10, road.reconstitution);
    }
}