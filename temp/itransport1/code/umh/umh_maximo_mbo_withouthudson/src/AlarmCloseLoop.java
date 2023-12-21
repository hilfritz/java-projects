/*
 *
 *	Filename: AlarmCloseLoop.java
 *
 */

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Properties;

import org.apache.log4j.Logger;

import psdi.app.workorder.WORemote;
import psdi.app.workorder.WOSetRemote;
import psdi.util.MXSession;
import psdi.util.MXSystemException;

public class AlarmCloseLoop extends Thread
{
	/*
	 *	This is a forever loop function to look for any Alarm close
	 *	which have not been processed. It will get those records
	 *	from ITPT_ALARMCLOSE_TEMP_T which the processedOK flag is false.
	 *	It will later been update to true if it sent to MAXIMO.
	 *
	 *	
	 *	@Author				Thien Thau Huang
	 *	@Date Created		15 Sep 2005
	 *
 	 *	@Delivery Tag $Name: RD119_MAX_03_13 $
	 * 	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2006/03/08 07:33:13 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: AlarmCloseLoop.java,v $
 	 *	@Revision History Revision 1.2  2006/03/08 07:33:13  thauhuang
 	 *	@Revision History athau20060308 : modified the datetime string format to date format
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2005/09/21 08:05:36  thauhuang
 	 *	@Revision History athau20050921 : add new class for phase 2. process alarm close time
 	 *	@Revision History
 	 *
	 */
	 
	// Log4J Logger
	private static final Logger logger = Logger.getLogger(AlarmCloseLoop.class);
	
//	public static void main(String []args){
//	public void run(){
	public static void AlarmClose()
	{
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
//		String dirLog = new String();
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
	 		//DBpassword=pt.getProperty("PTY_DBPASSWORD");
			sleepTime = pt.getProperty("PTY_SLEEP_TIME");
			encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");

	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");
			//dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}
		catch(IOException ioe)
		{
			//System.out.println("(AlarmClose) IO Exception :"+ioe);
			logger.error("(AlarmClose) IO Exception :"+ioe);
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
		         *	Create a connection to the ALARMCLOSE_TEMP_T table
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
		        	"FROM ITPT_ALARMCLOSE_TEMP_T WHERE PROCESSEDOK='false'");

		        ResultSet rset = pstmt.executeQuery();

				while(rset.next())
				{
					Work_Order_ID = rset.getString(2).toUpperCase();
					
					long AlarmCloseTime = sdf1.parse(rset.getString(3)).getTime();
					java.util.Date AlarmCloseTimeD = new java.util.Date(AlarmCloseTime);
					String AlarmCloseTimeString = sdf1.format(AlarmCloseTimeD);
					
					//System.out.println("(AlarmClose) WOID :"+Work_Order_ID);
					logger.debug("(AlarmClose) WOID :"+Work_Order_ID);
					//System.out.println("(AlarmClose) Alarm Close Time :"+AlarmCloseTimeString);
					logger.debug("(AlarmClose) Alarm Close Time :"+AlarmCloseTimeString);
					
					/*
					 *	Update MAXIMO database based on work order ID
					 */
					PreparedStatement pstmt1 = connection.prepareStatement("SELECT SITEID "+
							"FROM MAXIMO.WORKORDER WHERE WONUM ='"+Work_Order_ID+"'");
					ResultSet rset1 = pstmt1.executeQuery();
					rset1.next();
					Site = rset1.getString(1);
					
					//System.out.println("(AlarmClose) SITE "+Site);
					logger.debug("(AlarmClose) SITE "+Site);
					updateWO=UpdAlarmClose(Work_Order_ID, AlarmCloseTimeString,Site,session);
					session.disconnect();
					
					//System.out.println("(AlarmClose) Work Order ID " + Work_Order_ID);
					//System.out.println("(AlarmClose) Updating in progress...");
					logger.debug("(AlarmClose) Work Order ID " + Work_Order_ID);
					logger.debug("(AlarmClose) Updating in progress...");
					
					/* 
					 *	Set the ProcessedOK to true to indicate
					 * 	it has been processed.
					 */
					
					if(updateWO)
					{
						SQLstatement = "UPDATE ITPT_ALARMCLOSE_TEMP_T SET "+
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
//				System.out.println("(AlarmClose) Closing all database connection");
				
				
				/*
				 *	Close all connection
				 */
				statement.close();
				connection.close();
			}
			catch (Exception e) 
			{
				try{
//					SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
//					java.util.Date now = new java.util.Date();
//					String dailylogDate=simpledateformat.format(now);
//					FileWriter file2 = new FileWriter(dirLog+"AlarmCloseExceptionErrorLog"+dailylogDate+".txt",true);
					/*
					PrintWriter fileOutput = new PrintWriter(file2);
					System.out.println("(AlarmClose) Exception "+e);
					fileOutput.println("Date :"+new java.util.Date()+"Exception Error :"+e);
					fileOutput.println("(AlarmClose) WO ID :"+Work_Order_ID);
					fileOutput.println();
					fileOutput.close();
					*/
					logger.error("(AlarmClose) Exception "+e);
					logger.error("Date :"+new java.util.Date()+"Exception Error :"+e);
					logger.error("(AlarmClose) WO ID :"+Work_Order_ID);

					String SQLstatement = "UPDATE ITPT_ALARMCLOSE_TEMP_T SET "+
								"PROCESSEDOK='error' WHERE WORK_ORDER_ID ='"+
								Work_Order_ID+"'";

					if (connection == null || connection.isClosed())
					{
						connection = null;

						String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
						connection = DriverManager.getConnection(url, DBusername, decDbPassword);
					}

					Statement statement = connection.createStatement();;
					statement.execute(SQLstatement);
					statement.close();
					if (connection != null)
					connection.close();
				}/*catch(IOException ioe){
					System.out.println("(AlarmClose) File Not Found :"+ioe);
				}*/
				catch(SQLException sqle)
				{
					//System.out.println("(AlarmClose) SQL Exception :"+sqle);
					logger.error("(AlarmClose) SQL Exception :"+sqle);
				}
		    }
		    finally
		    {
		    	/*try{
		    		Thread.sleep(Integer.parseInt(sleepTime));
		    	}catch(InterruptedException x){
					System.out.println("(AlarmClose) Interrupted Exception :"+x);
				}*/
		    	System.gc();
		    }// end finally
		    	
//		}// end while(true) loop
		
	}// end public static void main(String []args)
	
//	public 
	private static boolean UpdAlarmClose(String Work_Order_ID, String AlarmCloseTimeString, 
			String Site,MXSession session) throws Exception {
	
	//public static void main(String [] args){
		String Host = new String();
		String username = new String();
//		String password = new String();
//		String Site = "BEDFORD";
//		String Host = "ATHAU";
//		String username = "smith";
//		String password = "smith1";
		String encPassword = new String();
		String decPassword = new String();
		
//		String dirLog = new String();
		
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
			
			username = pt.getProperty("PTY_INT_USERNAME");
			
			encPassword = pt.getProperty("PTY_ENCMAXIMOLOGIN");
			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
			

			//dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}catch(IOException ioe){
			System.out.println("IO Exception :"+ioe);
		}
		
		String wonum = new String();
		try{
			//FileWriter file2 = new FileWriter(dirLog+"ALARMCLOSE.txt",true);
			//PrintWriter fileOutput = new PrintWriter(file2);
			//System.out.println(username);
			logger.debug(username);
			
			session.setHost(Host);
	        session.setUserName(username);
	        session.setPassword(decPassword);
	        session.setSite(Site);
	        session.connect();
	        String s2 = session.getURLAsString();
	        //System.out.println(s2);
	        logger.debug(s2);

	        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        long AlarmCloseTimeL = sdf1.parse(AlarmCloseTimeString).getTime();
			java.util.Date AlarmCloseTimeD = new java.util.Date(AlarmCloseTimeL);

	        //System.out.println(Site);
			logger.debug(Site);
			//java.util.Date date1 = new java.util.Date();

			/*
			 *	Update Work Order Alarm Close Time
			 */
			WOSetRemote mbosetremote = (WOSetRemote)session.getMboSet("WORKORDER");
			mbosetremote.setWhere("wonum='"+Work_Order_ID.toUpperCase().trim()+"'");

			WORemote mboremote = (WORemote) mbosetremote.getMbo(0);
			wonum = mboremote.getString("wonum");
			System.out.println("WONUM "+wonum);
			System.out.println(mboremote.getString("siteid"));
			mboremote.setValue("ALARM_ClOSE_TIME",AlarmCloseTimeD);
			System.out.println(AlarmCloseTimeD);
			mbosetremote.save();

			//System.out.println("Work Order ID: "+Work_Order_ID);
			logger.debug("Work Order ID: "+Work_Order_ID);
			/*
			 *	Output the Work ORder ID to file.
			 */
			/*
			fileOutput.println("Work Order ID:"+Work_Order_ID);
			fileOutput.println("Alarm Close Time :"+AlarmCloseTimeString);
			fileOutput.println("Alarm Close Time :"+AlarmCloseTimeD);
			fileOutput.println();
			fileOutput.close();
			*/
			logger.info("Work Order ID:"+Work_Order_ID);
			logger.info("Alarm Close Time :"+AlarmCloseTimeString);
			logger.info("Alarm Close Time :"+AlarmCloseTimeD);
			return true;
		}
		catch(MXSystemException mxse)
		{
			//System.out.println("MXSystemException "+mxse );
			logger.error("MXSystemException "+mxse );
			//session.disconnect();
			return false;
		}
	}
}// end AlarmCloseLoop class