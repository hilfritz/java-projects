/**
 * 
 */
package system.properties;

import java.sql.*;

import oracle.jdbc.driver.*;
import org.apache.log4j.Logger;

import system.common.Globals;

/**
 * @author harvy.torres
 *
 */
public class DBConnection {

	public static Connection con = null;
	
	/* Initialize log for this package */
	static Logger logger = Logger.getLogger(DBConnection.class);
	  
	public static void initJDBC() throws Exception {
	    con = getOracleJDBCConnection();
	    
	    if(con!= null){
	       logger.info("Got Connection.");
	       DatabaseMetaData meta = con.getMetaData();
	       logger.info("Driver Name : "+meta.getDriverName());
	       logger.info("Driver Version : "+meta.getDriverVersion());
	       logger.info("Starting Database Initialization Thread... Success!");
	       Globals.ENABLE_DATABASE_CONNECTION = true;
	    }
	}

	public static Connection getOracleJDBCConnection(){

		Connection connection = null;
		
		try {
			Class.forName(Configuration.getValue("JDBCDriver"));
		    DriverManager.registerDriver(new OracleDriver());
		    connection = DriverManager.getConnection(Configuration.getValue("JDBCURL"), 
		    		Configuration.getValue("JDBCUser"), Configuration.getValue("JDBCPassword"));
		} catch (Exception e) {
		    logger.debug("Could not find the database driver", e);
		} 
		
		return connection;
	}
	
	public static ResultSet QueryData(String cmdQuery) throws SQLException{
	   con.setAutoCommit(false);
       Statement stmt = con.createStatement();
       ResultSet rset = 
            stmt.executeQuery(cmdQuery);
       stmt.close();
       return rset;
	}
	
	public static void InsertData(String cmdQuery) throws SQLException{
	   con.setAutoCommit(false);
       Statement stmt = con.createStatement();
       stmt.executeQuery(cmdQuery);
       stmt.execute("COMMIT");
       stmt.close();
	}
	
}
