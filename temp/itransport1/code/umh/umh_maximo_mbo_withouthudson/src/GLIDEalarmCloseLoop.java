/*
 *
 *	Filename: GLIDEalarmCloseLoop.java
 *
 */

import java.sql.*;
import java.text.*;
import java.util.*;
import java.io.*;
import psdi.app.workorder.*;
import psdi.util.*;
import psdi.util.MXSession;

public class GLIDEalarmCloseLoop extends Thread{
	
	/*
	 *	This is a forever loop function to look for any GLIDE alarm close
	 *	which have not been processed. It will get those records
	 *	from ITPT_GLALARMCLOSE_TEMP_T which the processedOK flag is false.
	 *	It will later been update to true if it sent to MAXIMO.
	 *
	 *	
	 *	@Author				Thien Thau Huang
	 *	@Date Created		24 Nov 2004
	 *
 	 *	@Delivery Tag $Tag:  $
	 * 	@CVS $Revision: 1.6 $
 	 *	@Date Modified $Date: 2005/05/30 00:21:52 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: GLIDEalarmCloseLoop.java,v $
 	 *	@Revision History Revision 1.6  2005/05/30 00:21:52  thauhuang
 	 *	@Revision History athau20050530 : add directory path for the log files
 	 *	@Revision History
 	 *	@Revision History Revision 1.5  2005/05/26 09:32:03  thauhuang
 	 *	@Revision History athau20050526 : decrypt encrypted login password for user interface
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/05/05 09:56:53  thauhuang
 	 *	@Revision History athau20050505 : add cvs log comment.
 	 *	@Revision History
 	 *
	 */
	 
//	public static void main(String []args){
//	public void run(){
	public static void GLAlarmClose(){

		Connection connection = null;
		
 		String sleepTime = "1000";
 		//String Site = "BEDFORD";
		String Site = new String();
 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
// 		String DBpassword=new String();
 		String Work_Order_ID = new String();
 		String encDbPassword = new String();
		String decDbPassword = new String();
		String dirLog = new String();
		try{
			/*
	         *	Get the time interval of each message from 
	         *	properties file in umh.properties
	         */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);
			
			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
//	 		DBpassword=pt.getProperty("PTY_DBPASSWORD");
			sleepTime = pt.getProperty("PTY_SLEEP_TIME");
			encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");
	 		
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");
			dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}catch(IOException ioe){
			System.out.println("(GLIDEAlarmClose) IO Exception :"+ioe);
		}
		
		MXSession session = MXSession.getSession();
		
//		while(true){
			
			try{
				boolean updateWO = false;
				/*	
				 *	Load the JDBC driver
				 */
		        String driverName = "oracle.jdbc.driver.OracleDriver";
		        Class.forName(driverName);
		    
		        /*	
		         *	Create a connection to the GL_ALARMCLOSE_TEMP_T table
		         */
		        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
		        connection = DriverManager.getConnection(url, DBusername, decDbPassword);
		        Statement statement = connection.createStatement();
		        
		        //SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
		        
				SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				
				String SQLstatement = new String();
		        
		        SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
	        	statement.executeUpdate(SQLstatement);
				
								
		        PreparedStatement pstmt = connection.prepareStatement("SELECT * "+
		        	"FROM ITPT_GLALARMCLOSE_TEMP_T WHERE PROCESSEDOK='false'");

		        ResultSet rset = pstmt.executeQuery();


				while(rset.next()){
					
					Work_Order_ID = rset.getString(2).toUpperCase();
					
					long AlarmCloseTime = sdf1.parse(rset.getString(3)).getTime();
					java.util.Date AlarmCloseTimeD = new java.util.Date(AlarmCloseTime);
					String AlarmCloseTimeString = sdf1.format(AlarmCloseTimeD);
					
					System.out.println("(GLIDEAlarmClose) WOID :"+Work_Order_ID);
					
					System.out.println("(GLIDEAlarmClose) Alarm Close Time :"+AlarmCloseTimeString);
					/*
					 *	Update MAXIMO database based on work order ID
					 */
					PreparedStatement pstmt1 = connection.prepareStatement("SELECT SITEID "+
							"FROM MAXIMO.WORKORDER WHERE WONUM ='"+Work_Order_ID+"'");
					ResultSet rset1 = pstmt1.executeQuery();
					rset1.next();
					Site = rset1.getString(1);
					
					System.out.println("(GLIDEAlarmClose) SITE "+Site);
					updateWO=UpdAlarmClose(Work_Order_ID, AlarmCloseTimeString,Site,session);
					session.disconnect();
					
					System.out.println("(GLIDEAlarmClose) Work Order ID " + Work_Order_ID);
					System.out.println("(GLIDEAlarmClose) Updating in progress...");
					
					/* 
					 *	Set the ProcessedOK to true to indicate
					 * 	it has been processed.
					 */
					
					if(updateWO){
						SQLstatement = "UPDATE ITPT_GLALARMCLOSE_TEMP_T SET "+
									"processedOK='true' WHERE WORK_ORDER_ID ='"+
									Work_Order_ID+"'";
						statement.execute(SQLstatement);	
					}
					Thread.sleep(Integer.parseInt(sleepTime));
					
					rset1.close();
					pstmt1.close();
				}
					
				rset.close();
		        rset = null;
		        pstmt.close();
		
				/*
				 *	Close MAXIMO database connection
				 */
//				System.out.println("(GLIDEAlarmClose) Closing all database connection");
				
				
				/*
				 *	Close all connection
				 */
				
				statement.close();
				connection.close();
				
	
			}catch (Exception e) {
				try{
					SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
					java.util.Date now = new java.util.Date();
					String dailylogDate=simpledateformat.format(now);
					FileWriter file2 = new FileWriter(dirLog+"GLAlarmCloseExceptionErrorLog"+dailylogDate+".txt",true);
					PrintWriter fileOutput = new PrintWriter(file2);
					System.out.println("(GLIDEAlarmClose) Exception "+e);
					fileOutput.println("Date :"+new java.util.Date()+"Exception Error :"+e);
					fileOutput.println("(GLIDEAlarmClose) GLIDE WO ID :"+Work_Order_ID);
					fileOutput.println();
					fileOutput.close();	
					String SQLstatement = "UPDATE ITPT_GLALARMCLOSE_TEMP_T SET "+
								"PROCESSEDOK='error' WHERE WORK_ORDER_ID ='"+
								Work_Order_ID+"'";
					
					Statement statement = connection.createStatement();;
					statement.execute(SQLstatement);
					
				}catch(IOException ioe){
					System.out.println("(GLIDEAlarmClose) File Not Found :"+ioe);
				}catch(SQLException sqle){
					System.out.println("(GLIDEAlarmClose) SQL Exception :"+sqle);
				}
		    	
		    
		    }
		    
		    finally{
//		    	try{
//		    		Thread.sleep(Integer.parseInt(sleepTime));
//		    	}catch(InterruptedException x){
//					System.out.println("(GLIDEAlarmClose) Interrupted Exception :"+x);
//				}
		    	System.gc();
		    
		    }// end finally
		    	
//		}// end while(true) loop
		
	}// end public static void main(String []args)
	
	public static boolean UpdAlarmClose(String Work_Order_ID, String AlarmCloseTimeString, 
			String Site,MXSession session) throws Exception {
	
	//public static void main(String [] args){
		String Host = new String();
		String username = new String();
		String password = new String();
//		String Site = "BEDFORD";
//		String Host = "ATHAU";
//		String username = "smith";
//		String password = "smith1";
		String encPassword = new String();
		String decPassword = new String();
		
		String dirLog = new String();
		
		try{
			/*
	         *	Get the time interval of each message from 
	         *	properties file in umh.properties
	         */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
			Host = pt.getProperty("PTY_INT_HOST");
//			username = pt.getProperty("PTY_INT_USERNAME");
//			password = pt.getProperty("PTY_INT_LOGIN");
//			encPassword = pt.getProperty("PTY_ENCMAXIMOLOGIN");
			System.out.println("Host :"+Host);
			
//			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
//			decPassword = new String(dec, "UTF8");
			
			if(Site.equalsIgnoreCase("TLS")){
				username = pt.getProperty("PTY_INT_USERNAMETL");
				
				encPassword = pt.getProperty("PTY_ENCMAXIMOLOGINTL");
				byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
				decPassword = new String(dec, "UTF8");
							
//				decPassword = "usr_int_tl";	
			}
			else if(Site.equalsIgnoreCase("GLIDE")){
				username =pt.getProperty("PTY_INT_USERNAMEGL");
				
				encPassword = pt.getProperty("PTY_ENCMAXIMOLOGINGL");
				byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
				decPassword = new String(dec, "UTF8");			
//				decPassword = "usr_int_gl";
			}
			dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}catch(IOException ioe){
			System.out.println("IO Exception :"+ioe);
		}
		
//		if(Site.equalsIgnoreCase("TLS")){
//			username="usr_int_tl";
//			decPassword="usr_int_tl";
//		}
//		else if(Site.equalsIgnoreCase("GLIDE")){
//			username="usr_int_gl";
//			decPassword="usr_int_gl";
//		}
		
		String wonum = new String();
		try{
			FileWriter file2 = new FileWriter(dirLog+"GLIDEALARMCLOSE.txt",true);
			PrintWriter fileOutput = new PrintWriter(file2);
			System.out.println(username);
			
			
//			if(!session.isConnected()){
				session.setHost(Host);
		        session.setUserName(username);
		        session.setPassword(decPassword);
		        session.setSite(Site);
		        session.connect();
		        String s2 = session.getURLAsString();
		        System.out.println(s2);
		        	
//			}
	        
	        System.out.println(Site);
			java.util.Date date1 = new java.util.Date();
			
			/*
			 *	Update Work Order GLIDE Alarm Close Time
			 */
			WOSetRemote mbosetremote = (WOSetRemote)session.getMboSet("WORKORDER");
			mbosetremote.setWhere("wonum='"+Work_Order_ID.toUpperCase().trim()+"'");
		
			WORemote mboremote = (WORemote) mbosetremote.getMbo(0);
			wonum = mboremote.getString("wonum");
			System.out.println("WONUM "+wonum);
			System.out.println(mboremote.getString("siteid"));
			mboremote.setValue("ALARM_ClOSE_TIME",AlarmCloseTimeString);
			System.out.println(AlarmCloseTimeString);
			mbosetremote.save();
		
			
			System.out.println("Work Order ID: "+Work_Order_ID);
			/*
			 *	Output the Work ORder ID to file.
			 */
			fileOutput.println("Work Order ID:"+Work_Order_ID);
			fileOutput.println("Alarm Close Time :"+AlarmCloseTimeString);
			fileOutput.println();
			fileOutput.close();
			return true;
		}
		catch(MXSystemException mxse)
		{
			System.out.println("MXSystemException "+mxse );
			//session.disconnect();
			return false;
		}
	}
}// end GLIDEalarmCloseLoop class