/*
 *
 *	Filename: GLIDEalarmCloseThread.java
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

public class GLIDEalarmCloseThread extends Thread{
	
	/*
	 *	This function is to write the GLIDE alarm close into the
	 *	ITPT_GLALARMCLOSE_TEMP_T table.
	 *	Then it will update the MAXIMO table on which GLIDE alarm
	 *	is close.
	 *
	 *	@Author		Thien Thau Huang
	 *	@Date		10 Nov 2004
	 *	
	 *	@CVS $Revision: 1.1.1.1 $
 	 *	@Date Modified $Date: 2005/12/19 03:54:39 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: GLIDEalarmCloseThread.java,v $
 	 *	@Revision History Revision 1.1.1.1  2005/12/19 03:54:39  thauhuang
 	 *	@Revision History no message
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/06/07 02:36:17  thauhuang
 	 *	@Revision History athau20050607 : added cvs revision,dat modified, modify by author and revision history log information.
 	 *	@Revision History
	 *
	 */
	 
	//static String [] Work_Order_ID;
	//static long Alarm_Closed_Time;
	static UMH.GenericAlarmClose[] alarmClGLbulk;
	
//	public static void passValue(UMH.GenericAlarmClose[] alarmClGL){
//		
//		alarmClGLbulk=alarmClGL;
//	}
	
	
//	public void run(){
	
	public static boolean GLIDEAlarmClose(UMH.GenericAlarmClose[] alarmClGL){
		
		alarmClGLbulk=alarmClGL;
		
		Connection connection = null;
		
 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
// 		String DBpassword=new String();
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
	 		dirLog = pt.getProperty("PTY_DIR_LOG");
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");
	 		configStream.close();
		}catch(IOException ioe){
//			System.out.println("IO Exception :"+ioe);
		}
				
		try{
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter fileItpt = new FileWriter(dirLog+"ITPT_GLIDEALARMCLOSE"+dailylogDate+".txt",true);
			PrintWriter fileOutput = new PrintWriter(fileItpt);
			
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
	        
	        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        
			for(int count=0;count<alarmClGLbulk.length;count++){
				
				String SQLstatement = new String();
		        
		        SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
	        	statement.executeUpdate(SQLstatement);
	        	
				String Work_Order_ID[] = alarmClGLbulk[count].WOIDs;
				
				java.util.Date Alarm_Closed_Time = new Date(alarmClGLbulk[count].AlarmCloseTime);
				String AlarmClosedTimeString = sdf.format(Alarm_Closed_Time);
				
		        PreparedStatement pstmt = connection.prepareStatement("select to_char(sysdate,'YYYY-MM-DD HH24:MI:SS') from dual");
	        
		        /*
		         *	Get System Date/Time
		         */
		        ResultSet rset = pstmt.executeQuery();
		        rset.next();
		        String datetime = rset.getString(1);
		        
//		        System.out.println("Date/Time Message Received :"+datetime);
				fileOutput.println("Date/Time Message Received :"+datetime);
		        String ProcessedOK="false";
		        
		        /*
		         *	Get the Work_Order_ID array size
		         */
				for(int j=0;j<Work_Order_ID.length;j++)
				{
					/*
					 *	Writing into GL_ALARMCLOSE_TEMP_T table
					 */
					SQLstatement = "INSERT INTO ITPT_GLALARMCLOSE_TEMP_T VALUES('"+ datetime+"','"+
							Work_Order_ID[j]+"','"+AlarmClosedTimeString+"','"+ProcessedOK+"')";
					
					statement.executeUpdate(SQLstatement);
					fileOutput.println("WORK ORDER ID :"+Work_Order_ID[j]);
					fileOutput.println("ALARM CLOSE TIME :"+AlarmClosedTimeString);
					fileOutput.println("Date/Time GLIDE ALARM CLOSE Received :"+datetime);
					fileOutput.println();
				}

				rset.close();
		        rset = null;
		        pstmt.close(); 
			}
			
			/*
			 *	Close MAXIMO database connection
			 */
//			System.out.println("Closing all database connection");
			//Thread.sleep(1000);
			
			/*
			 *	Close all connection
			 */
			fileOutput.close();
			statement.close();
			connection.close();

			return true;
		}
		catch (Exception e) 
		{
	    	try{
	    		FileWriter file2 = new FileWriter(".//ERRORLOG//GLAlarmCloseExceptionErrorLog.txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
//				System.out.println(e);
				fileOutput.println("Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();	
	    	}
	    	catch(IOException ioe)
	    	{
	    		System.out.println("File Not Found :"+ioe);
	    	}
	    	
	    	return false;

	    }	
	}// end public static void main(String [] args)
	
}// end GLIDEalarmCloseThread class