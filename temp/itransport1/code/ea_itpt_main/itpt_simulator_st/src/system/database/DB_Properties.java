/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2010 
 * 
 * PACKAGE:    	SYSTEM.PROPERTIES
 * CLASS:		APP_DATABASE
 * DESCRIPTION: Database Instances
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:		17 August 2011

 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/17/2011       Initialization
 *
 ***************************************************************************/

package system.database;

import java.sql.*;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

import system.globals.Globals;
import system.properties.App_Properties;
import system.events.Sequencer;

import oracle.jdbc.driver.OracleDriver;

public class DB_Properties {

	/**
	 * Initialize the JDBC Database 
	 */
	public static void initJDBC() throws Exception {
	    
		Globals.DB_CONNECTION = getOracleJDBCConnection();
	    
	    if(Globals.DB_CONNECTION != null){
	    	
	       Globals.ENABLE_DATABASE_CONNECTION = true;
	       
	    }else{
	    	
	    	System.out.println("Error: Database not Connected!");
	    	
	    }
	}

	/**
	 * Gets the Oracle JDBC Connected 
	 */
	public static Connection getOracleJDBCConnection(){

		Connection connection = null;
		
		try {
			/* Class name for the JDBC Driver */
			Class.forName(App_Properties.getValue("JDBCDriver"));
		    
			/* Initialize the Oracle Driver */
			DriverManager.registerDriver(new OracleDriver());
		    
			/* Initialize the Connectivity using the registered driver */
			connection = DriverManager.getConnection(App_Properties.getValue("JDBCURL"), 
		    		App_Properties.getValue("JDBCUser"), App_Properties.getValue("JDBCPassword"));
			
		} catch (Exception e) {
			Sequencer.seq_log_failed_result("Database Not Connected");
		} 
		
		return connection;
	}
	
	/**
	 * Retrieving the Data for the statement created 
	 */
	public static String[] retrieve_results(String strStatement1, String strStatement2) throws Exception{
       
		/* No need to commit since it sends query */
		Globals.DB_CONNECTION.setAutoCommit(false);
       
		/* Initialize the statement object */
       Statement objStatement = Globals.DB_CONNECTION.createStatement();
       
       /* Execute the statement based from the query string */
       ResultSet objResults = objStatement.executeQuery(strStatement1);
       
	   List<String> fetchLists = new ArrayList<String>();
        
	   /* Retrieve the data inside by adding to the list */
	   while (objResults.next()) {
			fetchLists.add(objResults.getString(strStatement2));
       }
        
	   /* Storing inside the Array String */
       String[] arrString = (String[])fetchLists.toArray(new String[fetchLists.size()]);
        
       Arrays.sort(arrString);
       
       /* Terminates the Session */
       objStatement.close();
       
       return arrString;
	}
	
}
