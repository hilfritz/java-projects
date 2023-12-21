/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011
 * 
 * PACKAGE:    	SYSTEM.DATABASE
 * CLASS:	DB_INSTANCE
 * DESCRIPTION: Database Instances
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:	24 August 2012

 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization for the RP147 simulator.
 * HLT           1/21/2012       Updated the structure for more info on the 
 *                               source code
 *
 ***************************************************************************/
package system.database;

import java.sql.*;
import java.util.*;
import oracle.jdbc.OracleDriver;
import org.apache.log4j.Logger;
import system.events.Console;
import system.properties.App_Properties;

public class dbInstance {
    
    public static Connection objInitMySQLConn_;
    
    public static Connection objInitOracleConn_;
    	
    /* Log Constant for System Application */
    public final static Logger writeLog = Logger.getLogger("SystemApplicationLog");

    /**
     * @desc   Initialize the JDBC Database 
     */
    public static void initJDBC() throws Exception {

        objInitOracleConn_ = getOracleJDBCConnection();

        if(objInitOracleConn_ != null){

            writeLog.info("Successfully Initialized Oracle Database...");

        }

    }
    
    public static void initMySQL() throws Exception{
        
        objInitMySQLConn_ = getMySQLJDBCConnection();

        if(objInitMySQLConn_ != null){

            writeLog.info("Successfully Initialized Dissem MySQL Database...");

        }
        
    }
        
    
    /**
     * @desc   Initiate the Oracle JDBC Connectivity via driver 
     * @return connection - Oracle JDBC Connection
     **/
    public static Connection getOracleJDBCConnection() throws Exception{

        Connection connection = null;

        /* Class name for the JDBC Driver */
        Class.forName("oracle.jdbc.driver.OracleDriver");

        DriverManager.registerDriver(new OracleDriver());

        /* Initialize the Oracle Driver */
        connection = DriverManager.getConnection(
                App_Properties.getPropertyValue("OracleDBConnection"),
                App_Properties.getPropertyValue("OracleDBUserID"), 
                App_Properties.getPropertyValue("OracleDBPassword"));

        return connection;
    }
    
    /**
     * @desc   Initiate the Oracle JDBC Connectivity via driver 
     * @return connection - Oracle JDBC Connection
     **/
    public static Connection getMySQLJDBCConnection() throws Exception{

        Connection connection = null;

        /* Class name for the JDBC Driver */
        Class.forName("com.mysql.jdbc.Driver");

        /* Initialize the Oracle Driver */
        connection = DriverManager.getConnection(
                App_Properties.getPropertyValue("MySQLDBConnection"),
                App_Properties.getPropertyValue("MySQLDBUserID"), 
                App_Properties.getPropertyValue("MySQLDBPassword"));

        return connection;
    }


    /**
     * @desc    Retrieving the Data for the statement created 
     * @param   arg0 - SQL Statement
     * @param   arg1 - Column Header 
     * @return  arrString - Set of data found from the query
     */
    public static String[] executeOracleQuery(String arg0, String arg1) throws Exception{

        /* No need to commit since it sends query */
        objInitOracleConn_.setAutoCommit(false);

        /* Initialize the statement object */
        Statement objStatement = objInitOracleConn_.createStatement();

        /* Execute the statement based from the query string */
        ResultSet objResults = objStatement.executeQuery(arg0);

        List<String> fetchLists = new ArrayList<String>();

        /* Retrieve the data inside by adding to the list */
        while (objResults.next()) {
                fetchLists.add(objResults.getString(arg1));
        }

        /* Storing inside the Array String */
        String[] arrString = (String[])fetchLists.toArray(new String[fetchLists.size()]);

        Arrays.sort(arrString);

        /* Terminates the Session */
        objStatement.close();
        
        return arrString;
    }
    
    public static String[] executeMySQLQuery(String arg0, String arg1) throws Exception{

        /* No need to commit since it sends query */
        objInitMySQLConn_.setAutoCommit(false);

        /* Initialize the statement object */
        Statement objStatement = objInitMySQLConn_.createStatement();

        /* Execute the statement based from the query string */
        ResultSet objResults = objStatement.executeQuery(arg0);

        List<String> fetchLists = new ArrayList<String>();

        /* Retrieve the data inside by adding to the list */
        while (objResults.next()) {
            Console.writeLogInfo(objResults.getString(arg1));
                fetchLists.add(objResults.getString(arg1));
        }

        /* Storing inside the Array String */
        String[] arrString = (String[])fetchLists.toArray(new String[fetchLists.size()]);

        Arrays.sort(arrString);

        /* Terminates the Session */
        objStatement.close();
        
        return arrString;
    }

    
    /**
     * @desc    Retrieving data using standard SQL query 
     * @param   arg0 - DB Table
     * @param   arg1 - Column 
     * @return  results - Set of data found from the query
     */
    public static Object[] getDBOracleStandardQuery(String arg0, 
            String arg1) throws Exception{

        Object[] results = executeOracleQuery("SELECT " + arg1 + " FROM " 
                                + arg0 + "", arg1);
        
        return results;
    }

    /**
     * @desc    Retrieving data using standard SQL query with filter
     * @param   arg0 - DB Table
     * @param   arg1 - Column 
     * @param   arg2 - Filter By
     * @param   arg3 - Filter Name
     * @return  results - Set of data found from the query
     */
    public static Object[] getDBMySQLDissemQuery(String arg0) throws Exception{
        
        Object[] results = executeMySQLQuery("SELECT MSG FROM INCIDENT" 
                             + " WHERE IR_ID = '" + arg0 + "'", "MSG");
        return results;
        
    }
    
    /**
     * @desc    Retrieving data using standard SQL query with filter
     * @param   arg0 - DB Table
     * @param   arg1 - Column 
     * @param   arg2 - Filter By
     * @param   arg3 - Filter Name
     * @return  results - Set of data found from the query
     */
    public static Object[] getDBOracleStandardQuery(String arg0, 
            String arg1, String arg2, String arg3) throws Exception{
        
        Object[] results = executeOracleQuery("SELECT " + arg1 + " FROM " 
                             + arg0  + " WHERE " + arg2 + " = '" 
                             + arg3 + "'", arg1);
        return results;
        
    }

    /**
     * @desc    Inserting record to DB
     * @param   arg0 - Insert command
     */
    public static void InsertOracleData(String arg0) throws SQLException{
        
        objInitOracleConn_.setAutoCommit(false);
        
        Statement stmt = objInitOracleConn_.createStatement();
        
        stmt.executeQuery(arg0);
        
        stmt.execute("COMMIT");
        
        stmt.close();
    }

}
