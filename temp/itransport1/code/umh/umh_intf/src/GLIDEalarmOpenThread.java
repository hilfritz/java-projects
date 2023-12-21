/*
 *
 *	Filename: GLIDEalarmOpenThread.java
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

public class GLIDEalarmOpenThread extends Thread{
	
	/*
	 *	This function is to write the GLIDE alarm into a temp table
	 *	ITPT_GLALARMOPEN_TEMP_T table.
	 *	Then it will check the status of the GLIDE alarm from the CONFIRM_FLAG.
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
	 *	@Author		Thien Thau Huang
	 *	@Date		10 Nov 2004
	 *
	 *	@CVS $Revision: 1.1.1.1 $
 	 *	@Date Modified $Date: 2005/12/19 03:54:39 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: GLIDEalarmOpenThread.java,v $
 	 *	@Revision History Revision 1.1.1.1  2005/12/19 03:54:39  thauhuang
 	 *	@Revision History no message
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/06/07 02:41:17  thauhuang
 	 *	@Revision History athau20050607 : added cvs revision,dat modified, modify by author and revision history log information.
 	 *	@Revision History
 	 *
	 */
	
	static long Report_Time;
	static long Alarm_Start_Time;
	static String Asset_Code;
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
	
	static UMH.GenericAlarmOpen[] alarmOpGLbulk;
	
//	public static void passValue(UMH.GenericAlarmOpen[] alarmOpGL){
//		
//		alarmOpGLbulk=alarmOpGL;
//	}
	
	
//	public void run(){
	public static boolean GLIDEAlarmOpen(UMH.GenericAlarmOpen[] alarmOpGL){
		alarmOpGLbulk=alarmOpGL;
		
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
			FileWriter fileItpt = new FileWriter(dirLog+"ITPT_GLIDEALARMOPEN"+dailylogDate+".txt",true);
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
	        
			for(int count=0;count<alarmOpGLbulk.length;count++){
				
				String SQLstatement = new String();
		        SQLstatement= "alter session set NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
	        	statement.executeUpdate(SQLstatement);
	        	
	        	/*
				 *	Copy the value from the GenericAlarmOpen to respective variable
				 */
	        	java.util.Date Report_Time = new Date(alarmOpGLbulk[count].RptTime);
				String ReportTimeString = sdf.format(Report_Time);
				fileOutput.println("REPORTED TIME :"+ReportTimeString);
				
				java.util.Date Alarm_Start_Time = new Date(alarmOpGLbulk[count].AlarmStartTime);
				String AlarmStartTimeString = sdf.format(Alarm_Start_Time);
				fileOutput.println("ALARM START TIME :"+AlarmStartTimeString);
				
				Asset_Code = alarmOpGLbulk[count].AssetCode;
				fileOutput.println("ASSET CODE :"+Asset_Code);
				
				Reported_Failure_Class = alarmOpGLbulk[count].RptFailureClass;
				fileOutput.println("REPORTED FAILURE CLASS :"+Reported_Failure_Class);
				
				Reported_Problem_Code = alarmOpGLbulk[count].RptProblemCode;
				fileOutput.println("REPORTED PROBLEM CODE :"+Reported_Problem_Code);
				
				Alarm_ID = alarmOpGLbulk[count].AlarmID;
				fileOutput.println("ALARM ID :"+Alarm_ID);
				
				WO_Description = alarmOpGLbulk[count].WODesc;
				fileOutput.println("WO DESCRIPTION :"+WO_Description);
				
				Reported_By = alarmOpGLbulk[count].RptBy ;
				fileOutput.println("REPORTED BY :"+Reported_By);
				
				Origin = alarmOpGLbulk[count].Origin;
				fileOutput.println("ORIGIN :"+Origin);
				
				Confirm_Flag = alarmOpGLbulk[count].ConfirmFlag;
				fileOutput.println("CONFIRM FLAG :"+Confirm_Flag);
				
				Priority = alarmOpGLbulk[count].WOPriority;
				fileOutput.println("PRIORITY :"+Priority);
				
				Remarks = alarmOpGLbulk[count].Remarks;
				fileOutput.println("REMARKS :"+Remarks);
								
				String CallerTimeString = new String();
				if(alarmOpGLbulk[count].CallerTime != 0){
					java.util.Date Caller_Time = new Date(alarmOpGLbulk[count].CallerTime);
					CallerTimeString = sdf.format(Caller_Time);	
				}
				fileOutput.println("CALLER TIME :"+CallerTimeString);
				
				Caller_Name = alarmOpGLbulk[count].CallerName;
				fileOutput.println("CALLER NAME :"+Caller_Name);
				
				Caller_Contact_No = alarmOpGLbulk[count].CallerContactNo;
				fileOutput.println("CALLER CONTACT NO :"+Caller_Contact_No);
				
				CSO_Name = alarmOpGLbulk[count].CSOName;
				fileOutput.println("CSO NAME :"+CSO_Name);
				
				
				String ProcessedOK = "false";
				/*
		         *	Get System Date/Time
		         */
		        PreparedStatement pstmt = connection.prepareStatement("SELECT TO_CHAR(SYSDATE,'YYYY-MM-DD HH24:MI:SS') FROM DUAL");
		        ResultSet rset = pstmt.executeQuery();
		        rset.next();
		        String datetime = rset.getString(1);
//		        System.out.println("Date/Time Message Received :"+datetime);
		        fileOutput.println("Date/Time EMAS ALARM OPEN Received :"+datetime);

				pstmt = connection.prepareStatement("SELECT GLALARMSEQ.NEXTVAL FROM DUAL");
				rset = pstmt.executeQuery();
				rset.next();
				int seqNo = rset.getInt(1);						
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

					for(int i=0; i<Remarks.length();i++)
					{
						if(new Character(RemarksChar[i]).toString().equals("'"))
						{
							remarkString = remarkString.concat("'");
						}
						remarkString = remarkString.concat(new Character(RemarksChar[i]).toString());
					}	
					
				}
	        	/*
		         *	Writing into EM_ALARMOPEN_TEMP_T table
		         */
				SQLstatement = "INSERT INTO ITPT_GLALARMOPEN_TEMP_T VALUES('"+ datetime+"','"+
						Asset_Code+"','"+Reported_Problem_Code+"','"+
						Reported_Failure_Class+"','"+Alarm_ID+"','"+WODescString+"','"+
						Reported_By+"','"+Origin+"','"+Confirm_Flag+"','"+
						ReportTimeString +"','"+AlarmStartTimeString+"','"+Priority+"','"+
						ProcessedOK+"','"+remarkString+"','"+Caller_Name+"','"+
						Caller_Contact_No+"','"+CallerTimeString+"','"+CSO_Name+"','"+seqNo+"')";
				

				statement.executeUpdate(SQLstatement);
//				System.out.println("ITPT_GLALARMOPEN_TEMP_T Updated");
				
				fileOutput.println();
				rset.close();
		        rset = null;
		        pstmt.close();
		        
			}
			
			/*
			 *	Close EM_ALARM_TEMP_T table connection
			 */
			fileOutput.close();
			statement.close();
			connection.close();
//			System.out.println("Closing ITPT_GLALARMOPEN_TEMP_T table");
			
			return true;
		
		}catch (Exception e){
			try{
				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file2 = new FileWriter(".//ERRORLOG//GLAlarmOpenExceptionErrorLog"+dailylogDate+".txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				System.out.println(e);
				fileOutput.println("Date :"+new java.util.Date()+"Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();				
			}
			catch(IOException ioe)
			{
				System.out.println("IOException error = "+ ioe);
				
			}// end catch (IOException ioe)	
			return false;
	    }// end catch (Exception e)	
	}
	
}