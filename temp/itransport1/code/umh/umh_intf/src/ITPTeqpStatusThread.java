/*
 *
 *	Filename: ITPTeqpStatusThread.java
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

public class ITPTeqpStatusThread extends Thread
{
	/*
	 *	This class is invoked when there is any change in equipment status.
	 *	The equipment will be SMS Service, Staging Server, EMAS Link and GLIDE Link.
	 *	If the SMS Service is down, an email will be send to all the 
	 *	LTA Maintenance Personnel. A work order will also be created and route to
	 *	System Admin.
	 *	For other equipment (Staging Server, EMAS Link and GLIDE Link),
	 *	
	 *	@Author 	Thien Thau Huang
	 *	@Date		01 Nov 2004
	 *
	 *	@CVS $Revision: 1.1.1.1 $
 	 *	@Date Modified $Date: 2005/12/19 03:54:39 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: ITPTeqpStatusThread.java,v $
 	 *	@Revision History Revision 1.1.1.1  2005/12/19 03:54:39  thauhuang
 	 *	@Revision History no message
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/06/07 02:50:53  thauhuang
 	 *	@Revision History athau20050607 : added cvs revision,dat modified, modify by author and revision history log information.
 	 *	@Revision History
 	 *
	 */
	static boolean Status;
	static String EquipmentCode;
	static long DetectedTime;
	static UMH.EqptStatus[] itpteqpStatusbulk;
	
	public static void passValue(UMH.EqptStatus[] itpteqpStatus)
	{
		itpteqpStatusbulk=itpteqpStatus;
	}
	
	
	public void run()
	{
		Connection connection = null;

 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
// 		String DBpassword=new String();
 		String encDbPassword = new String();
		String decDbPassword = new String();
		String dirLog = new String();
		String emaslinkNoProcIntv = new String();
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);

			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		//DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		dirLog = pt.getProperty("PTY_DIR_LOG");
	 		encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");
	 		emaslinkNoProcIntv = pt.getProperty("PTY_NOPROCEMASLNK_INTERVAL");
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");
	 		configStream.close();
		}
		catch(IOException ioe)
		{
			System.out.println("IO Exception :"+ioe);
		}
				
		try
		{
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter fileItpt = new FileWriter(dirLog+"ITPT_EQPSTATUS"+dailylogDate+".txt",true);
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
	         *	Use to convert long format to Date format
	         */
	        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

			for(int count=0;count<itpteqpStatusbulk.length;count++)
			{
				String SQLstatement = new String();

		        SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
	        	statement.executeUpdate(SQLstatement);
	        	
				Status=itpteqpStatusbulk[count].Status;
				
				EquipmentCode=itpteqpStatusbulk[count].EqptCode;
				
				java.util.Date Detected_Time = new Date(itpteqpStatusbulk[count].DetDateTime);
				String DetectedTimeString = sdf.format(Detected_Time);

				long DetectedTimeLong = itpteqpStatusbulk[count].DetDateTime;
//				long ignoreDetIntTime = DetectedTimeLong+Long.parseLong(emaslinkNoProcIntv);

				fileOutput.println("Detected_Time :"+Detected_Time);
//				fileOutput.println("ignoreDetIntTime :"+new Date(ignoreDetIntTime));

				String ProcessedOK="false";

				PreparedStatement pstmt = connection.prepareStatement("SELECT TO_CHAR(sysdate,'YYYY-MM-DD HH24:MI:SS') FROM DUAL");

//				System.out.println("EQUIPMENT CODE :"+EquipmentCode);
				fileOutput.println("Equipment Code :"+EquipmentCode);

//				System.out.println("Status :"+Status);
				fileOutput.println("STATUS :"+Status);

//				System.out.println("Detected Time :"+DetectedTimeString);
				fileOutput.println("DETECTED TIME :"+DetectedTimeString);

		        /*
		         *	Get System Date/Time
		         */
		        ResultSet rset = pstmt.executeQuery();
		        rset.next();
		        String datetime = rset.getString(1);
//		        System.out.println(datetime);
		        fileOutput.println("DATE/TIME EQP STATUS RECEIVED :"+datetime);
//		        fileOutput.println();
		        
		        /*
		         *	Check Equipment Code if it
		         *
		         */
		        pstmt = connection.prepareStatement("SELECT STATUS,WORK_ORDER_ID "+
		        				"FROM ITPT_EQPSTATUS_TEMP_T "+
		        				"WHERE EQUIPMENT_CODE ='"+EquipmentCode+"' "+
		        				"AND LOGDATETIME = (SELECT MAX(LOGDATETIME) "+
		        						"FROM ITPT_EQPSTATUS_TEMP_T "+
		        						"WHERE EQUIPMENT_CODE ='"+EquipmentCode+"')");
	         
		        rset = pstmt.executeQuery();
		        boolean haveRecord = rset.next();
		        String DBEqpStatus = new String();
		        String DBWork_Order_ID = new String();
		        if(haveRecord)
		        {
			        DBEqpStatus = rset.getString(1);
			        DBWork_Order_ID = rset.getString(2);
			        fileOutput.println("WORK ORDER NUM :"+DBWork_Order_ID);	
		        }
		        
		        String failureClass = new String();
		        String problemCode = new String();
		        if("STAGING".equalsIgnoreCase(EquipmentCode))
		        {
		        	failureClass="STAGING";
		        	problemCode="SVRFAIL";
		        }
		        else if("SMSSERVICE".equalsIgnoreCase(EquipmentCode))
		        {
		        	failureClass="SMS";
		        	problemCode="SMSFAIL";
		        }
		        else if("EMASLINK".equalsIgnoreCase(EquipmentCode))
		        {
		        	failureClass="EMASLINK";
		        	problemCode="LINKFAIL"; 
		        }
		        else if("GLIDELINK".equalsIgnoreCase(EquipmentCode))
		        {
		        	failureClass="GLIDELINK";
		        	problemCode="LINKFAIL";
		        }
		        else if("EALINK".equalsIgnoreCase(EquipmentCode))
		        {
		        	failureClass="EALINK";
		        	problemCode="LINKFAIL";
		        }
		        else if("PGSLINK".equalsIgnoreCase(EquipmentCode))
		        {
		        	failureClass="PGSLINK";
		        	problemCode="LINKFAIL";
		        }
		        else if("STLINK".equalsIgnoreCase(EquipmentCode))
		        {
		        	failureClass="STLINK";
		        	problemCode="LINKFAIL";
		        }
                else if("TCSLINK".equalsIgnoreCase(EquipmentCode))
		        {
		        	failureClass="TCSLINK";
		        	problemCode="LINKFAIL";
		        }

		        /*
			     *	Convert boolean to String
		         */
		        String SentEqpStatus = new String();
		        if(Status)
		        {
		        	SentEqpStatus = "true";	
		        }
		        else if(!Status)
		        {
		        	SentEqpStatus = "false";
		        	DBWork_Order_ID ="";
		        }
		        
		        pstmt = connection.prepareStatement("SELECT EQPSTATUSSEQ.NEXTVAL FROM DUAL");
				rset = pstmt.executeQuery();
				rset.next();
				int seqNo = rset.getInt(1);
		        /*
		         *	Connect to ITPT_EQPSTATUS_TEMP_T table
		         *	Write the data into table
		         */
				fileOutput.flush();
				SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				
				if(!SentEqpStatus.equalsIgnoreCase(DBEqpStatus) || !haveRecord)
				{	
					if(SentEqpStatus.equalsIgnoreCase("false"))
					{
						String sql = "SELECT MAX(LOGDATETIME) "+
								"FROM ITPT_EQPSTATUS_TEMP_T "+
								"WHERE EQUIPMENT_CODE='"+EquipmentCode+"' AND STATUS='true'";
						PreparedStatement stmt = connection.prepareStatement(sql);
						
						ResultSet resultset = stmt.executeQuery();
						
						if(resultset.next()){
							
							long dbDetectedTimeLong = sdf1.parse(resultset.getString(1)).getTime();
							long ignoreDetIntTime = dbDetectedTimeLong+Long.parseLong(emaslinkNoProcIntv);
							
							fileOutput.println("[dbDetectedTimeLong]"+dbDetectedTimeLong);
							fileOutput.println("[ignoreDetIntTime]"+ignoreDetIntTime);
							fileOutput.println("[DetectedTimeLong]"+DetectedTimeLong);
							
							if(DetectedTimeLong>ignoreDetIntTime)
							{
								SQLstatement = "INSERT INTO ITPT_EQPSTATUS_TEMP_T VALUES('"+ datetime+"','"+
										Status +"','"+EquipmentCode+"','"+DetectedTimeString +"','"+
										DBWork_Order_ID+"','"+
										ProcessedOK+"','"+failureClass+"','"+problemCode+"','"+seqNo+"')";
		
								statement.executeUpdate(SQLstatement);	
							}
							
						}
						else
						{
							fileOutput.println("[NOEQUIPMENT]"+sql);
						}
					}
					else if(SentEqpStatus.equalsIgnoreCase("true"))
					{
						SQLstatement = "INSERT INTO ITPT_EQPSTATUS_TEMP_T VALUES('"+ datetime+"','"+
									Status +"','"+EquipmentCode+"','"+DetectedTimeString +"','"+
									DBWork_Order_ID+"','"+
									ProcessedOK+"','"+failureClass+"','"+problemCode+"','"+seqNo+"')";
		
						statement.executeUpdate(SQLstatement);	
						
					}				
				}
				else
				{
					fileOutput.println("Ignore because equipment status and existing status are equal.");
				}
				
				fileOutput.println();
				fileOutput.close();
				rset.close();
		        rset = null;
		        pstmt.close();
			}

	    	/*
	    	 *	Close database connection
	    	 */
			connection.close();
			statement.close();	
			
		}
		catch (Exception e) 
		{	
			try{
				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file2 = new FileWriter(".//ERRORLOG//EqpStatusExceptionErrorLog"+dailylogDate+".txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				System.out.println(e);
				fileOutput.println("Date :"+new java.util.Date()+"Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();
			}
			catch(IOException ioe)
			{
				System.out.println("IO Exception :"+ioe);
			}
	    }// end catch(Exception e)

	}// end public void run()
}// end public class ITPTeqpStatusThread