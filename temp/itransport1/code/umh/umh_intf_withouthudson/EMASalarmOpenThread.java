/*
 *	Filename: EMASalarmOpenThread.java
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


public class EMASalarmOpenThread extends Thread
{	
	/*	
	 *	This function is to write the EMAS alarm into a temp table
	 *	ITPT_EMALARMOPEN_TEMP_T table.
	 *	Then it will check the status of the EMAS alarm from the CONFIRM_FLAG
	 *	IF the CONFIRM_FLAG is true, then it will call MAXIMO class to create
	 *	work order.
	 *	IF the CONFIRM_FLAG is false, then it check for duplication.
	 *	The duplication check is based on same AssetCode and RptFailureClass
	 *	and within 72 hours and NOT CLOSE or COMP.
	 *	The work order is duplicated ONLY when these 4 conditions is met.
	 *	Else the duplication flag is false.
	 *	If the Duplication flag (dupflag) is true, it will retrieve all the
	 *	work order and insert into UMH_DUP_ALARM_LIST_TEMP_T where 
	 *	these duplication work order list will be sent back to i-transport
	 *	for further processing.
	 *	if the Duplication flag (dupflag) is flase, it will call MAXIMO class
	 *	to create work order.
	 *
	 *	@Author				Thien Thau Huang
	 *	@Date Created		10 Nov 2004
	 *
	 *	@CVS $Revision: 1.1.1.1 $
 	 *	@Date Modified $Date: 2005/12/19 03:54:39 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: EMASalarmOpenThread.java,v $
 	 *	@Revision History Revision 1.1.1.1  2005/12/19 03:54:39  thauhuang
 	 *	@Revision History no message
 	 *	@Revision History
 	 *	@Revision History Revision 1.5  2005/06/07 02:33:34  thauhuang
 	 *	@Revision History athau20050607 : delete version of the file as it will be inputted by the cvs once check-in.
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/06/07 02:31:30  thauhuang
 	 *	@Revision History athau20050607 : added cvs revision,dat modified, modify by author and revision history log information.
 	 *	@Revision History
	 *
	 */
	
	//static long Report_Time;
	//static long Alarm_Start_Time;
	static String Asset_Code1;
	static String Asset_Code;
	//static short Eqp_Type;
	static String Reported_Failure_Class;
	static String Reported_Problem_Code;
	static String Alarm_ID;
	static String WO_Description;
	static String Reported_By;
	static short Origin;
	static boolean Confirm_Flag;
	static short Priority;
	static String Remarks;
	static String Caller_Name;
	static String Caller_Contact_No;
	static String CSO_Name;

	static UMH.GenericAlarmOpen[] alarmOpEMbulk;
	
	static FileWriter file3;
	static PrintWriter fileOutput1;
	
//	public static void passValue(UMH.GenericAlarmOpen[] alarmOpEM){
//		alarmOpEMbulk = alarmOpEM;
//	}
	
	
//	public void run(){
		
	public static boolean EMASAlarmOpen(UMH.GenericAlarmOpen[] alarmOpEM){
		
		alarmOpEMbulk = alarmOpEM;

		/* 
		 *	Declare Duplication flag
		 */
		boolean dupFlag = false;
		
		/* 
		 *	Declare Connection to database
		 */
		Connection connection = null;
		
 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
// 		String DBpassword=new String();
 		long StartTime = System.currentTimeMillis();
		String encDbPassword = new String();
		String decDbPassword = new String();
		String dirLog = new String();
		try{
//			file3 = new FileWriter(".//EMAlarmOpenWOCreate1.txt",true);
//			fileOutput1 = new PrintWriter(file3);
			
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
	 		encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");
	 		dirLog = pt.getProperty("PTY_DIR_LOG");
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");
	 		
	 		configStream.close();
		}catch(IOException ioe){
			System.out.println("IO Exception :"+ioe);
		}
		
		try{
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter fileItpt = new FileWriter(dirLog+"ITPT_EMASALARMOPEN"+dailylogDate+".txt",true);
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
	        
	        /*
	         *	Use to convert the Date type to long type
	         */
	        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        
			for(int count=0;count<alarmOpEMbulk.length;count++){
				
				String SQLstatement = new String();
		        
		        SQLstatement= "alter session set NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
	        	statement.executeUpdate(SQLstatement);
				
				/*
				 *	Get data from the GenericAlarmOpen
				 */
				java.util.Date Report_Time = new Date(alarmOpEMbulk[count].RptTime);
				String ReportTimeString = sdf.format(Report_Time);
				fileOutput.println("REPORTED TIME :"+ReportTimeString);
				
				java.util.Date Alarm_Start_Time = new Date(alarmOpEMbulk[count].AlarmStartTime);
				String AlarmStartTimeString = sdf.format(Alarm_Start_Time);
				fileOutput.println("ALARM START TIME :"+AlarmStartTimeString);
				/*
				 *	Change the Asset_Code
				 */
//				String Asset_Code = new String();
//				Asset_Code1 = alarmOpEMbulk[count].AssetCode;
//				StringTokenizer st1=new StringTokenizer(Asset_Code1,"_");
//				
//				while(st1.hasMoreTokens()){
//					Asset_Code = Asset_Code.concat(st1.nextToken());
//					
//				}
				Asset_Code = alarmOpEMbulk[count].AssetCode;
				fileOutput.println("ASSET CODE :"+Asset_Code);
				
				Reported_Failure_Class = alarmOpEMbulk[count].RptFailureClass;
				fileOutput.println("REPORTED FAILURE CLASS :"+Reported_Failure_Class);
				
				Reported_Problem_Code = alarmOpEMbulk[count].RptProblemCode;
				fileOutput.println("REPORTED PROBLEM CODE :"+Reported_Problem_Code);
				
				Alarm_ID = alarmOpEMbulk[count].AlarmID;
				fileOutput.println("ALARM ID :"+Alarm_ID);
				
				WO_Description = alarmOpEMbulk[count].WODesc;
				fileOutput.println("WO DESCRIPTION :"+WO_Description);
				
				Reported_By = alarmOpEMbulk[count].RptBy ;
				fileOutput.println("REPORTED BY :"+Reported_By);
				
				Origin = alarmOpEMbulk[count].Origin;
				fileOutput.println("ORIGIN :"+Origin);
				
				Confirm_Flag = alarmOpEMbulk[count].ConfirmFlag;
				fileOutput.println("CONFIRM FLAG :"+Confirm_Flag);
				
				Priority = alarmOpEMbulk[count].WOPriority;
				fileOutput.println("PRIORITY :"+Priority);
				
				Remarks = alarmOpEMbulk[count].Remarks;
				fileOutput.println("REMARKS :"+Remarks);

				String CallerTimeString = new String();
				if(alarmOpEMbulk[count].CallerTime != 0){
					java.util.Date Caller_Time = new Date(alarmOpEMbulk[count].CallerTime);
					CallerTimeString = sdf.format(Caller_Time);	
				}
				fileOutput.println("CALLER TIME :"+CallerTimeString);
				
				Caller_Name = alarmOpEMbulk[count].CallerName;
				fileOutput.println("CALLER NAME :"+Caller_Name);
				
				Caller_Contact_No = alarmOpEMbulk[count].CallerContactNo;
				fileOutput.println("CALLER CONTACT NO :"+Caller_Contact_No);
				
				CSO_Name = alarmOpEMbulk[count].CSOName;
				fileOutput.println("CSO NAME :"+CSO_Name);
				
				String ProcessedOK = "false";
				
				/*
		         *	Get System Date/Time
		         */
		        PreparedStatement pstmt = connection.prepareStatement("SELECT TO_CHAR(sysdate,'YYYY-MM-DD HH24:MI:SS') FROM DUAL");

		        ResultSet rset = pstmt.executeQuery();
		        rset.next();
		        String datetime = rset.getString(1);
//		        System.out.println("Date/Time Message Received :"+datetime);
		        fileOutput.println("Date/Time EMAS ALARM OPEN Received :"+datetime);
		        
		        pstmt = connection.prepareStatement("SELECT EMALARMSEQ.NEXTVAL FROM DUAL");
				rset = pstmt.executeQuery();
				rset.next();
				int seqNo = rset.getInt(1);
//				System.out.println("EMAS SEQ NO: "+seqNo);
//				rset.close();
//				rset=null;
//				pstmt.close();
//				pstmt=null;
				
				String WODescString = new String();
				if(WO_Description!=null&&WO_Description.length()>0&&!WO_Description.equalsIgnoreCase("")&&!WO_Description.equalsIgnoreCase("null"))
				{
					char [] WODescChar = WO_Description.toCharArray();

					for(int i=0; i<WO_Description.length();i++)
					{					
						if(new Character(WODescChar[i]).toString().equals("'"))
						{
							WODescString = WODescString.concat("'");
						}
						WODescString = WODescString.concat(new Character(WODescChar[i]).toString());
					}	
				}
				
				String remarkString = new String();
				if(Remarks!=null&&Remarks.length()>0&&!Remarks.equalsIgnoreCase("")&&!Remarks.equalsIgnoreCase("null"))
				{
					char [] RemarksChar = Remarks.toCharArray();

					for(int i=0; i<Remarks.length();i++){					
							
						if(new Character(RemarksChar[i]).toString().equals("'")){
							remarkString = remarkString.concat("'");
						}
						remarkString = remarkString.concat(new Character(RemarksChar[i]).toString());
					}	
				}
				
		        /*
		         *	Writing into EM_ALARMOPEN_TEMP_T table
		         */
				SQLstatement = "INSERT INTO ITPT_EMALARMOPEN_TEMP_T VALUES('"+ datetime+"','"+
						Asset_Code+"','"+Reported_Problem_Code+"','"+
						Reported_Failure_Class+"','"+Alarm_ID+"','"+WODescString+"','"+
						Reported_By+"','"+Origin+"','"+Confirm_Flag+"','"+
						ReportTimeString +"','"+AlarmStartTimeString+"','"+Priority+"','"+
						ProcessedOK+"','"+remarkString+"','"+Caller_Name+"','"+
						Caller_Contact_No+"','"+CallerTimeString+"','"+CSO_Name+"','"+seqNo+"')";

				statement.executeUpdate(SQLstatement);
//				System.out.println("ITPT_EMALARMOPEN_TEMP_T Updated");

				fileOutput.println();
				
				rset.close();
		        rset = null;
		        pstmt.close();
		        long EndTime = System.currentTimeMillis();
//		        fileOutput1.println("Start Time :"+ new java.util.Date(StartTime));
//		        fileOutput1.println("End Time :"+ new java.util.Date(EndTime));
//		        fileOutput1.println("Total Time :"+ (EndTime-StartTime)+" ms");
		        
			}
			
			/*
			 *	Close EM_ALARM_TEMP_T table connection
			 */
//			fileOutput1.close();
			fileOutput.close();
			statement.close();
			connection.close();
//			System.out.println("Closing ITPT_EMALARMOPEN_TEMP_T table");
			
			return true;
			
		}catch(Exception e)
		{
			try{
				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file2 = new FileWriter(".//ERRORLOG//EMAlarmOpenExceptionErrorLog"+dailylogDate+".txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
//				System.out.println(e);
				fileOutput.println("Date :"+new java.util.Date()+"Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();				
			}
			catch(IOException ioe)
			{
				System.out.println("IOException error = " + ioe);
			}// end catch (IOException ioe)	
			return false;
	    }// end catch (Exception e)	
	}
	
}