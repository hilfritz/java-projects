package itransport.oim.intf.ts.sql.history;

import java.sql.SQLException;
import java.util.List;

import TS2IT.T_RoadSegment;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * interface : interact with HIST_TS_TRAFFIC_MEASURE <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public interface IDAOHistTSTrafficMeasure {

    /**
     * only insert one record from roadSegment into database
     *
     * @param roadSegment T_RoadSegment
     * @exception SQLException
     * */
    void insert(T_RoadSegment roadSegment) throws SQLException;

    /**
     * batch insert into databae
     *
     * @param roads T_RoadSegment[]
     * @exception SQLException
     * */
    void insert(T_RoadSegment[] roads) throws SQLException;

    /**
     * batch insert into database, all elements in the List are T_RoadSegment[]
     *
     * @param list List
     * @exception SQLException
     * */
    void insert(List list) throws SQLException;

}