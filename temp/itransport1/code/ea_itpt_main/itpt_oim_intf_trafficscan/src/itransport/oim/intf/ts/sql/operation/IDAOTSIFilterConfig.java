package itransport.oim.intf.ts.sql.operation;

import itransport.oim.intf.ts.sql.operation.entity.FilterConfig;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * interface : interact with TSI_FILTERCONFIG
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public interface IDAOTSIFilterConfig {

    /**
     * insert one record into database
     *
     * @param config FilterConfig object to contain the record
     * @exception SQLException
     * */
    void insert(FilterConfig config) throws SQLException;

    /**
     * update one record based on the filter object and param id passed in.
     *
     * @param paramID String
     * @param config FilterConfig
     * @exception SQLException
     * */
    void update(FilterConfig config, String paramID) throws SQLException;

    /**
     * batch update records based on the T_FilterStatus[] and String[] param id <p>
     * passed in.
     *
     * @param filters FilterConfig[]
     * @param paramID String[]
     * @exception SQLException
     * */
    void update(FilterConfig[] filters, String[] paramID) throws SQLException;

    /**
     * batch insert into database based on the T_FilterStatus[] passed in
     *
     * @param filters FilterConfig[]
     * @exception SQLException
     * */
    void insert(FilterConfig[] filters) throws SQLException;

    /**
     * delete one record from database based on the param id passed in
     *
     * @param paramID String
     * @exception SQLException
     * */
    void delete(String paramID) throws SQLException;

    /**
     * batch delete records from database
     *
     * @param paramIDs String[]
     * @exception SQLException
     * */
    void delete(String[] paramIDs) throws SQLException;

    /**
     * search records based on the param id passed in, if record exists return true,<p>
     * else return false
     *
     * @param paramID String
     * @return boolean
     * */
    boolean isExist(String paramID);

    /**
     * list all records of Filter Status
     *
     * @return Map
     * @exception SQLException
     * */
    Map listAllFilteredParamID() throws SQLException;

    /**
     * query all records based on the string passed in
     *
     * @param criteria String
     * @exception SQLException
     * @return List
     * */
    List query(String criteria) throws SQLException;
}
