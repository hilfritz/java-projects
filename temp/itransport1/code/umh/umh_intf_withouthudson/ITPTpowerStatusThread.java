/*
 *
 *	Filename : ITPTpowerStatusThread.java
 *
 */

import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

public class ITPTpowerStatusThread extends Thread
{
	/*
	 *	This class is to insert the Shutdown message into ITPT_SHUTDOWN_TEMP_T table.
	 *	This message is sent from i-transport
	 *	when i-transport detecting UPS battery low and AC Mains down.
	 *
	 *
	 *	@Author				Thien Thau Huang
	 *	@Date Created		12 Nov 2004
	 *
	 *	@CVS $Revision: 1.1.1.1 $
 	 *	@Date Modified $Date: 2005/12/19 03:54:39 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: ITPTpowerStatusThread.java,v $
 	 *	@Revision History Revision 1.1.1.1  2005/12/19 03:54:39  thauhuang
 	 *	@Revision History no message
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/06/07 03:24:29  thauhuang
 	 *	@Revision History athau20050607 : added cvs revision,date modified, modify by author and revision history log information.
 	 *	@Revision History
 	 *
	 */
	
	static short status;
	static long Date_Time;
	static UMH.ShutdownSignal[] itptPowerStatusbulk;
	
	public static void passValue(UMH.ShutdownSignal[] itptPowerStatus)
	{
		itptPowerStatusbulk = itptPowerStatus;
	}

	public void run()
	{
		Connection connection = null;

 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
// 		String DBpassword=new String();
 		String sleepTime = new String();
		String encDbPassword = new String();
		String decDbPassword = new String();
		String dirLog = new String();
		
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);

			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
//	 		DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");
	 		
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");
	 		sleepTime = pt.getProperty("PTY_POWERSTATUS_SLEEP");
	 		dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}catch(IOException ioe){
//			System.out.println("IO Exception :"+ioe);
		}
		
		try{
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter fileItpt = new FileWriter(dirLog+"ITPT_POWERSTATUS"+dailylogDate+".txt",true);
			PrintWriter fileOutput = new PrintWriter(fileItpt);
			
			/*
			 *	Load the JDBC driver
			 */
	        String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);
	    
	        /*
	         *	Create a connection to the database
	         */
	        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
	        connection = DriverManager.getConnection(url, DBusername, decDbPassword);
	        Statement statement = connection.createStatement();
	        
	        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        
			for(int count=0;count<itptPowerStatusbulk.length;count++)
			{
				String SQLstatement = new String();
				SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
	        	statement.executeUpdate(SQLstatement);

				status = itptPowerStatusbulk[count].Status;
				fileOutput.println("STATUS :"+status);
				
				java.util.Date DateTime = new Date(itptPowerStatusbulk[count].ShutdownDateTime);
				String Date_TimeString = sdf.format(DateTime);
				fileOutput.println("DATE/TIME SHUTDOWN :"+Date_TimeString);
				
				//String ProcessedOK ="false";
		        
		        /*
		         *	Get System Date/Time
		         *	This may different from the Date_Time sent from i-transport
		         *	in the SHUTDOWN message. This is for the LOGDATETIME field
		         *	in the ITPT_SHUTDOWN_TEMP_T table.
		         */
		        PreparedStatement pstmt = connection.prepareStatement("SELECT TO_CHAR(SYSDATE,'YYYY-MM-DD HH24:MI:SS') FROM DUAL");
		        ResultSet rset = pstmt.executeQuery();
		        rset.next();
		        String datetime = rset.getString(1);
//		        System.out.println("Message Date/Time :"+datetime);
		        fileOutput.println("Date/Time SHUTDOWN MESSAGE RECEIVED :"+datetime);

				/*	
				 *	Connect to ITPT_SHUTDOWN_TEMP_T table
				 *	Write into ITPT_SHUTDOWN_TEMP_T table
				 */
//				System.out.println("Connecting to ITPT_SHUTDOWN_TEMP_T table");
				//System.out.println("Please wait... ");

				SQLstatement = "INSERT INTO ITPT_SHUTDOWN_TEMP_T VALUES('"+ datetime+"','"+
						status+"','"+Date_TimeString+"','','false')";
				
				statement.executeUpdate(SQLstatement);

				if(status ==1)
				{
					/*	POWER DOWN	*/
//					System.out.println("Power down");
					fileOutput.println("STATUS 1 : POWER DOWN");
					/*	Inform Other PC to Shut Down Properly	*/
//					System.out.println("Informing Other PC to Shut Down Properly");
					
//					SQLstatement = "UPDATE ITPT_INFORMSHUTDOWN SET STATUS ='true' "+
//								"WHERE SERVER ='RPTSHUTDOWN'";
//					statement.executeUpdate(SQLstatement);
//					
					fileOutput.println("REPORT SERVER SHUTDOWN :"+new java.util.Date());
//					Thread.sleep(3*Integer.parseInt(sleepTime));
//					
//					SQLstatement = "UPDATE ITPT_INFORMSHUTDOWN SET STATUS ='true' "+
//								"WHERE SERVER ='DBSHUTDOWN'";
//					statement.executeUpdate(SQLstatement);
					fileOutput.println("DATABASE SERVER SHUTDOWN :"+new java.util.Date());
					fileOutput.println("APPLICATION SERVER SHUTDOWN :"+new java.util.Date());
					SocketClient2.shutdown();					
				}

				fileOutput.println("APPLICATION SERVER SHUTDOWN :"+new java.util.Date());
				SQLstatement = "UPDATE ITPT_SHUTDOWN_TEMP_T SET PROCESSEDOK ='true'";
				statement.executeUpdate(SQLstatement);
				
				fileOutput.println();
				fileOutput.close();	
				rset.close();
		        rset = null;
		        pstmt.close();
			}
			
			/*
			 *	Close database connection
			 */
//			System.out.println("Closing ITPT_SHUTDOWN_TEMP_T table");
			
			fileOutput.close();
			statement.close();
			connection.close();	

		}catch (Exception e) {
	    	System.out.println("Exception Error :"+e);
	    	try{
	    		SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file2 = new FileWriter(".//ERRORLOG//SMSExceptionErrorLog"+dailylogDate+".txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
//				System.out.println(e);
				fileOutput.println("Date :"+new java.util.Date()+"Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();				
			}catch(IOException ioe)
			{
				System.out.println("IOException error = " + ioe);
			}// end catch(IOException ioe)
	    }// end catch(Exception e)	
	}// end public run()
	
}// end public class ITPTpowerStatusThread