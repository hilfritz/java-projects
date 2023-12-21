/*
 *	Filename: ITPTsmsThread.java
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
import java.util.Properties;
import java.util.StringTokenizer;

public class ITPTsmsThread extends Thread{
	
	/*
	 *	This class is to insert SMS message into ITPT_SMS_TEMP_T table.
	 *	The SMS message receive is in the form of <Work_Order_ID>#<SMS Type>.
	 *	This class will parse the SMS message to get the <Work_Order_ID> and
	 *	<SMS Type>. 
	 *	<SMS Type> could be ACK, SITE and DONE.
	 *	Receive_Date_Time is the Date and Time of the SMS being received in i-transport.
	 *	This Date and Time value will be used to update the ACK, SITE and DONE
	 *	field in ITPT_SMS_TEMP_T table.
	 *
	 *	@Author 			Thien Thau Huang
	 *	@Date Created		01 Nov 2004
	 *
	 *	@CVS $Revision: 1.1.1.1 $
 	 *	@Date Modified $Date: 2005/12/19 03:54:39 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: ITPTsmsThread.java,v $
 	 *	@Revision History Revision 1.1.1.1  2005/12/19 03:54:39  thauhuang
 	 *	@Revision History no message
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/07/14 03:36:16  thauhuang
 	 *	@Revision History athau20050707 : ignore message which has more than 2 words in between each # in the SMS message.
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/06/07 03:25:05  thauhuang
 	 *	@Revision History athau20050607 : added cvs revision,date modified, modify by author and revision history log information.
 	 *	@Revision History
	 *
	 */
	
	static String Message;
	static long Receive_Date_Time;
	static UMH.SMSRecv[] smsBulk;

//	public static void passValue(UMH.SMSRecv[] iSMSpass){
//		 smsBulk = iSMSpass;
//	}
	
	//public void run(){
	public static boolean ITPTsms(UMH.SMSRecv[] iSMSpass )
	{	
		smsBulk = iSMSpass;
		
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
	 		
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");
			dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}catch(IOException ioe){
			System.out.println("IO Exception :"+ioe);
		}
		
		try{
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter fileItpt = new FileWriter(dirLog+"ITPT_SMS"+dailylogDate+".txt",true);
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

			for(int count=0;count<smsBulk.length;count++)
			{
				String SQLstatement = new String();
		        
		        SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
	        	statement.executeUpdate(SQLstatement);
	        	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

	        	if (smsBulk[count].Msg == null)
	        	{
	        		fileOutput.println("Received null sms message, process is skipped.");
	        		continue;
	        	}

				Message = smsBulk[count].Msg.toUpperCase();
				fileOutput.println("SMS MESSAGE :"+Message);
				
				Receive_Date_Time = smsBulk[count].RecvDateTime;
				java.util.Date ReceiveDateTime = new java.util.Date(Receive_Date_Time);
				String ReceiveDateTimeString = sdf.format(ReceiveDateTime);
				fileOutput.println("SMS RECEIVE DATE TIME :"+ReceiveDateTimeString);
								
				/*
				 *	Declare Work_Order_ID ans Status of the SMS
				 */
				String Work_Order_ID = new String();
				String status = new String();
				
				/*
				 *	Declare and set ProcessedOK to false to indicate this message has not
				 *	been processed/ has not update MAXIMO table
				 */
				String ProcessedOK="false";

		        /*
		         *	Get System Date/Time
		         */
		        PreparedStatement pstmt = connection.prepareStatement("SELECT TO_CHAR(SYSDATE,'YYYY-MM-DD HH24:MI:SS') FROM DUAL");
		        ResultSet rset = pstmt.executeQuery();
		        rset.next();
		        String datetime = rset.getString(1);
//		        System.out.println("Message Date/Time :"+datetime);
				fileOutput.println("MESSAGE DATE/TIME :"+ReceiveDateTimeString);
				fileOutput.println();
				fileOutput.close();		
				int tokenNo=1;
				StringTokenizer stcomma = new StringTokenizer(Message,"#");
				
				while(stcomma.hasMoreTokens()){
					if(tokenNo==1){
						Work_Order_ID = stcomma.nextToken();
						tokenNo = 2;	
					}
					else if(tokenNo==2){
						status = stcomma.nextToken();
						tokenNo=3;
					}
					else{
						stcomma.nextToken();
					}
//					System.out.println(Work_Order_ID);
				}
				
//				System.out.println("SMS Message: " +Message);	
//				System.out.println("SMS Work_Order_ID: " +Work_Order_ID);
//				System.out.println("SMS Status: "+ status);
//				System.out.println("SMS Receieve Date/Time: "+ ReceiveDateTimeString);
				
				/*
				 *	Connect to ITPT_SMS_SMS_TEMP_T table
				 */
//				System.out.println("Connecting ITPT_SMS_TEMP_T table connection");
				
				SQLstatement = "INSERT INTO ITPT_SMS_TEMP_T VALUES('"+ datetime+"','"+
							Message +"','"+ReceiveDateTimeString+"','false','"+
							Work_Order_ID+"','','','','"+
							ProcessedOK+"')";
				statement.executeUpdate(SQLstatement);
					
		
				rset.close();
		        rset = null;
		        pstmt.close();

			}
			
			/*
			 *	Close ITPT_SMS_TEMP_T table connection
			 */
//			System.out.println("Closing ITPT_SMS_TEMP_T table connection");
			fileOutput.close();	
	        statement.close();
			connection.close();
			return true;
		}
		catch (Exception e) 
		{	
			try{
				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file2 = new FileWriter(".//ERRORLOG//SMSExceptionErrorLog"+dailylogDate+".txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
//				System.out.println(e);
				fileOutput.println("Date :"+new java.util.Date()+" Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();	
			}catch(IOException ioe){
//				System.out.println(ioe);
			}
			return false;
	    }
	}
	
}