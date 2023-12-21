package ste.umh.app.common;

import oracle.jdbc.driver.*;
import java.sql.*;
import java.util.Properties;
import java.util.Date;
import java.util.StringTokenizer;
import java.io.*;

public class UpdateByMax{
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2006/02/11 18:01:45 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: UpdateByMax.java,v $
 	 *	@Revision History Revision 1.4  2006/02/11 18:01:45  thauhuang
 	 *	@Revision History athau20060211 : add function UpdatedCTEEquipment
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2006/02/06 04:31:25  thauhuang
 	 *	@Revision History athau20060206 : added function for update Jeyes equipment and fct equipment
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:27:54  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


	public static boolean UpdatedLocation(String ctrlBox,String maximoroot){
		
		Connection connection = null;
		
		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		String DBpassword=new String();
 		
 		String umhProp = maximoroot+"masterCron.properties";

		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(umhProp);
			pt.load(configStream);

			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		
		}catch(IOException ioe){
			System.out.println("IO Exception :"+ioe);
		}
			
		try{
			// Load the JDBC driver
	        String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);
	    
	        // Create a connection to the database
	        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
	        connection = DriverManager.getConnection(url, DBusername, DBpassword);
	        Statement statement = connection.createStatement();
	        PreparedStatement pstmt = null;
	        String SQLstatement = new String();
			
			SQLstatement = "UPDATE UMHINTERFACE.ITPT_LL_LEASELINE_TEMP_T SET ADD_MAX ='false' "+
		        					"WHERE CONTROLLER_BOX_NUMBER='"+ctrlBox+"'";
        	statement.executeUpdate(SQLstatement);	
        	
			
			
		}catch(Exception e){
			System.out.println(e);
	        try{
				FileWriter file2 = new FileWriter(".//UpdateLocationErrorLog.txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				fileOutput.println("Date/Time Error :"+new Date());
				fileOutput.println("Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();
				
				return false;			
			}catch(IOException ioe){
				System.out.println(ioe);
				
			}//end catch(IOException ioe)
			
		}// end catch(Exception e)
		
		return true;
		
	} // end public static boolean UpdatedLocation(String ctrlBox)
	
	public static boolean UpdatedEquipment(String Asset_Code,String maximoroot){
		
		Connection connection = null;
		
		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		String DBpassword=new String();
		
		String umhProp = maximoroot+"masterCron.properties";
		
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(umhProp);
			pt.load(configStream);

			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		
		}catch(IOException ioe){
			System.out.println("IO Exception :"+ioe);
		}
		
		try{
			
			// Load the JDBC driver
	        String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);
	    
	        // Create a connection to the database
	        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
	        connection = DriverManager.getConnection(url, DBusername, DBpassword);
	        Statement statement = connection.createStatement();
	        PreparedStatement pstmt = null;
	        String SQLstatement = new String();
			
			SQLstatement = "UPDATE ITPT_FTP_EQTI_TEMP_T SET ADD_MAX ='false' "+
		        					"WHERE ASSETCODE='"+Asset_Code+"'";
        	statement.executeUpdate(SQLstatement);
			
			
		}catch(Exception e){
			System.out.println(e);
	        try{
				FileWriter file2 = new FileWriter(".//UpdateEquipmentErrorLog.txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				fileOutput.println("Date/Time Error :"+new Date());
				fileOutput.println("Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();
				
				return false;			
			}catch(IOException ioe){
				System.out.println(ioe);
				
			}//end catch(IOException ioe)
			
		}// end catch(Exception e)
		
		return true;
	}// end public static boolean UpdatedEquipment(String Asset_Code)
	
	public static boolean UpdatedJeyesEquipment(String Asset_Code,String maximoroot){
		
		Connection connection = null;
		
		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		String DBpassword=new String();
		
		String umhProp = maximoroot+"masterCron.properties";
		
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(umhProp);
			pt.load(configStream);

			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		
		}catch(IOException ioe){
			System.out.println("IO Exception :"+ioe);
		}
		
		try{
			
			// Load the JDBC driver
	        String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);
	    
	        // Create a connection to the database
	        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
	        connection = DriverManager.getConnection(url, DBusername, DBpassword);
	        Statement statement = connection.createStatement();
	        PreparedStatement pstmt = null;
	        String SQLstatement = new String();
			
			SQLstatement = "UPDATE JEYES_EQPT_TEMP_T SET ADD_MAX ='false' "+
		        					"WHERE EQPT_CODE='"+Asset_Code+"'";
        	statement.executeUpdate(SQLstatement);
			
			
		}catch(Exception e){
			System.out.println(e);
	        try{
				FileWriter file2 = new FileWriter(".//UpdateEquipmentErrorLog.txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				fileOutput.println("Date/Time Error :"+new Date());
				fileOutput.println("Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();
				
				return false;			
			}catch(IOException ioe){
				System.out.println(ioe);
				
			}//end catch(IOException ioe)
			
		}// end catch(Exception e)
		
		return true;
	}// end public static boolean UpdatedEquipment(String Asset_Code)


	public static boolean UpdatedPGSEquipment(String Asset_Code,String maximoroot){
		
		Connection connection = null;
		
		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		String DBpassword=new String();
		
		String umhProp = maximoroot+"masterCron.properties";
		
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(umhProp);
			pt.load(configStream);

			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		
		}catch(IOException ioe){
			System.out.println("IO Exception :"+ioe);
		}
		
		try{
			
			// Load the JDBC driver
	        String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);
	    
	        // Create a connection to the database
	        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
	        connection = DriverManager.getConnection(url, DBusername, DBpassword);
	        Statement statement = connection.createStatement();
	        PreparedStatement pstmt = null;
	        String SQLstatement = new String();
			
			SQLstatement = "UPDATE PGS_EQPT_TEMP_T SET ADD_MAX ='false' "+
		        					"WHERE EQPT_CODE='"+Asset_Code+"'";
        	statement.executeUpdate(SQLstatement);
			
			
		}catch(Exception e){
			System.out.println(e);
	        try{
				FileWriter file2 = new FileWriter(".//UpdateEquipmentErrorLog.txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				fileOutput.println("Date/Time Error :"+new Date());
				fileOutput.println("Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();
				
				return false;			
			}catch(IOException ioe){
				System.out.println(ioe);
				
			}//end catch(IOException ioe)
			
		}// end catch(Exception e)
		
		return true;
	}// end public static boolean UpdatePGSdEquipment(String Asset_Code)

	public static boolean UpdatedShortTunEquipment(String Asset_Code,String maximoroot){
		
		Connection connection = null;
		
		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		String DBpassword=new String();
		
		String umhProp = maximoroot+"masterCron.properties";
		
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(umhProp);
			pt.load(configStream);

			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		
		}catch(IOException ioe){
			System.out.println("IO Exception :"+ioe);
		}
		
		try{
			
			// Load the JDBC driver
	        String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);
	    
	        // Create a connection to the database
	        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
	        connection = DriverManager.getConnection(url, DBusername, DBpassword);
	        Statement statement = connection.createStatement();
	        PreparedStatement pstmt = null;
	        String SQLstatement = new String();
			
			SQLstatement = "UPDATE SHORTTUN_EQPT_TEMP_T SET ADD_MAX ='false' "+
		        					"WHERE EQPT_CODE='"+Asset_Code+"'";
        	statement.executeUpdate(SQLstatement);
			
			
		}catch(Exception e){
			System.out.println(e);
	        try{
				FileWriter file2 = new FileWriter(".//UpdateEquipmentErrorLog.txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				fileOutput.println("Date/Time Error :"+new Date());
				fileOutput.println("Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();
				
				return false;			
			}catch(IOException ioe){
				System.out.println(ioe);
				
			}//end catch(IOException ioe)
			
		}// end catch(Exception e)
		
		return true;
	}// end public static boolean UpdatedEquipment(String Asset_Code)

	public static boolean UpdatedCTEEquipment(String Asset_Code,String maximoroot){
		
		Connection connection = null;
		
		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		String DBpassword=new String();
		
		String umhProp = maximoroot+"masterCron.properties";
		
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(umhProp);
			pt.load(configStream);

			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		
		}catch(IOException ioe){
			System.out.println("IO Exception :"+ioe);
		}
		
		try{
			
			// Load the JDBC driver
	        String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);
	    
	        // Create a connection to the database
	        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
	        connection = DriverManager.getConnection(url, DBusername, DBpassword);
	        Statement statement = connection.createStatement();
	        PreparedStatement pstmt = null;
	        String SQLstatement = new String();
			
			SQLstatement = "UPDATE ITPT_FTP_EQTI_CTE SET ADD_MAX ='false' "+
		        					"WHERE ASSETCODE='"+Asset_Code+"'";
        	statement.executeUpdate(SQLstatement);
			
			
		}catch(Exception e){
			System.out.println(e);
	        try{
				FileWriter file2 = new FileWriter(".//UpdateEquipmentErrorLog.txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				fileOutput.println("Date/Time Error :"+new Date());
				fileOutput.println("Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();
				
				return false;			
			}catch(IOException ioe){
				System.out.println(ioe);
				
			}//end catch(IOException ioe)
			
		}// end catch(Exception e)
		
		return true;
	}// end public static boolean UpdatedEquipment(String Asset_Code)
	

}// end public class UpdateByMax