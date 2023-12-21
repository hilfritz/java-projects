/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011
 * 
 * PACKAGE:    	SYSTEM.DATABASE
 * CLASS:		DB_INSTANCE
 * DESCRIPTION: Database Instances
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:		24 August 2012

 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization for the RP147 simulator.
 *
 ***************************************************************************/
package system.database;

import java.sql.*;
import java.util.*;
import system.properties.App_Properties;

/**
 *
 * @author tharvylo
 */
public class dbInstance {
    
	public static Connection objInitConn;
	
	/**
	 * Initialize the JDBC Database 
	 */
	public static void initJDBC() throws Exception {
	    
		objInitConn = getOracleJDBCConnection();
	    
	    if(objInitConn != null){
	    	
	    	System.out.println("Successfully Initialized Database...\n");
	    	
	    }
	}

	/**
	 * Gets the Oracle JDBC Connected 
	 */
	public static Connection getOracleJDBCConnection(){

		Connection connection = null;
		
		try {
			/* Class name for the JDBC Driver */
			Class.forName("com.mysql.jdbc.Driver");
		    
			/* Initialize the Oracle Driver */
			connection = DriverManager.getConnection(App_Properties.getPropertyValue("DBConnection")
					,App_Properties.getPropertyValue("DBUserID"), App_Properties.getPropertyValue("DBPassword"));
			
		} catch (Exception e) {
			e.printStackTrace();
		} 
		
		return connection;
	}
	
	/**
	 * Retrieving the Data for the statement created 
	 */
	public static String[] executeQuery(String strStatement1, String strStatement2) throws Exception{
       
		/* No need to commit since it sends query */
		objInitConn.setAutoCommit(false);
       
		/* Initialize the statement object */
       Statement objStatement = objInitConn.createStatement();
       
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
	
	public static Object[] getDBStandardQuery(String dbTable, String columnName) throws Exception{
			
		Object[] results = executeQuery("SELECT " + columnName + " FROM " + dbTable + ";", columnName);
		return results;
	}
	
	public static Object[] getDBStandardQuery(String dbTable, String columnName, 
			String filterBy, String filterName) throws Exception{
		Object[] results = executeQuery("SELECT " + columnName + " FROM " + dbTable 
											+ " WHERE " + filterBy + " = '" + filterName + "';", columnName);
		return results;
	}
}
