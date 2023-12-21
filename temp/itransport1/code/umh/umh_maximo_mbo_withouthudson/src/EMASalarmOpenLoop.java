/*
 *
 *	Filename: EMASalarmOpenLoop.java
 *
 */
 
import java.sql.*;
import java.text.*;
import java.util.*;
import java.io.*;

import org.apache.log4j.Logger;

import psdi.util.*;
import psdi.app.workorder.*;

public class EMASalarmOpenLoop extends Thread
{	
 	/*
 	 *	This is a forever loop function to check for any Work Order to be created
 	 *	for EMAS alarm.
 	 *
 	 *	@Author				Thien Thau Huang
 	 *	@Date Created		25 Nov 2004
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_27 $
 	 *	@CVS $Revision: 1.26 $
 	 *	@Date Modified $Date: 2008/04/24 02:34:08 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: EMASalarmOpenLoop.java,v $
 	 *	@Revision History Revision 1.26  2008/04/24 02:34:08  thauhuang
 	 *	@Revision History athau20080424 : CR 009/07/2008 Remove hardcoding of the ORIGIN to REPORTING PARTY value. Amend to using lookup table
 	 *	@Revision History
 	 *	@Revision History Revision 1.25  2006/03/23 07:49:45  thauhuang
 	 *	@Revision History athau20060323 : check is the all the variable with type date/time if null or empty string, wil be ignore from being parsed from string to date/time format
 	 *	@Revision History
 	 *	@Revision History Revision 1.24  2006/03/08 07:32:29  thauhuang
 	 *	@Revision History athau20060308 : set all the null value to empty string and modified all the datetime string format to date format
 	 *	@Revision History
 	 *	@Revision History Revision 1.23  2006/02/08 09:00:10  thauhuang
 	 *	@Revision History athau20060208 : change status to APPR after creating parent and task wo. setvalue of wojp1 to the parent for the purpose of initiating the getting wopriority if null.
 	 *	@Revision History
 	 *	@Revision History Revision 1.22  2005/12/08 04:11:44  thauhuang
 	 *	@Revision History athau20051208 : add ctewocm value for wo2. this is use for filtering for cte site only can see cte wo
 	 *	@Revision History
 	 *	@Revision History Revision 1.21  2005/10/08 08:24:50  thauhuang
 	 *	@Revision History athau20051008: modified site to CTE
 	 *	@Revision History
 	 *	@Revision History Revision 1.20  2005/09/15 06:39:37  thauhuang
 	 *	@Revision History athau20050915: modified to comment out the set the addWo flag always to true. this will flag the alarm sent is successfully created workorder.
 	 *	@Revision History
 	 *	@Revision History Revision 1.19  2005/09/15 06:09:58  thauhuang
 	 *	@Revision History athau20050915: modified the update table, all the hardcode EMWO to variable according to site TUNCTE or EMAS
 	 *	@Revision History
 	 *	@Revision History Revision 1.18  2005/06/22 08:35:42  thauhuang
 	 *	@Revision History athau20050622 : change the setSite to variable rather than hard-code the EMAS site
 	 *	@Revision History
 	 *	@Revision History Revision 1.17  2005/06/13 08:51:40  thauhuang
 	 *	@Revision History athau20050613 : close all the result and preparestatement connection after it finish used to ensure the unused resources is free.
 	 *	@Revision History
 	 *	@Revision History Revision 1.16  2005/05/30 00:21:52  thauhuang
 	 *	@Revision History athau20050530 : add directory path for the log files
 	 *	@Revision History
 	 *	@Revision History Revision 1.15  2005/05/26 05:57:52  thauhuang
 	 *	@Revision History athau20050526 : decrypt encrypted login password for user interface
 	 *	@Revision History
 	 *	@Revision History Revision 1.14  2005/05/18 07:01:12  thauhuang
 	 *	@Revision History athau20050518 : Check task wo if the wo priority is 0, then will not set value so that the system will automatically set accordingly.
 	 *	@Revision History
 	 *	@Revision History Revision 1.13  2005/05/18 06:26:19  thauhuang
 	 *	@Revision History athau20050518 : Check if the wo priority is 0, then will not set value so that the system will automatically set accordingly.
 	 *	@Revision History
 	 *	@Revision History Revision 1.12  2005/05/14 08:46:43  thauhuang
 	 *	@Revision History athau20050514 : change the route wo after the creation of parent and task wo
 	 *	@Revision History
 	 *	@Revision History Revision 1.11  2005/05/12 10:13:44  thauhuang
 	 *	@Revision History athau20050512 : added close preparestatement connection after finish creation of each workorder.
 	 *	@Revision History
 	 *	@Revision History Revision 1.10  2005/05/05 09:57:08  thauhuang
 	 *	@Revision History athau20050505 : add cvs log comment.
 	 *	@Revision History
 	 */
 	private static FileWriter file3;
	private static PrintWriter fileOutput1;
	private static int EMSeqNo;
	private static Connection connection = null;

	// Log4J Logger
	private static final Logger logger = Logger.getLogger(EMASalarmOpenLoop.class);

// 	public static void main(String []args){
//	public void run(){ 
	public static void EMAlarmOpen()
	{
		//Connection connection = null;
 		String sleepTime = "1000";
 		String Site = new String();
 		String eqpt_typ=new String();
 		String location = new String();
 		String loc_typ = new String();

 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		//String DBpassword=new String();
 		String encDbPassword = new String();
		String decDbPassword = new String();
 		String dirLog = new String();
 		
 		String ReptType=new String();
 		String wo2 = new String();
 		
 		//long StartTime = System.currentTimeMillis();
 						
		try{
			//file3 = new FileWriter(".//EMAlarmOpenWOCreate2.txt",true);
			//fileOutput1 = new PrintWriter(file3);
			/*
	         *	Get the time interval of each message from 
	         *	properties file in umh.properties
	         */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
			sleepTime = pt.getProperty("PTY_SLEEP_TIME");
			
			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		//DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		
	 		encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");
	 		
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");
	 		dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
			//System.out.println("Sleep Time :"+sleepTime);
		}
		catch(IOException ioe)
		{
			logger.error("IO Exception :"+ioe);
		}
				
//		while(true){
 			try
 			{
 				boolean addWO=false;
 				//boolean sysExcep=false;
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
		        
		        //System.out.println(url);
		        /*
		         *	Alter session for inserting into Date column type in the database
		         */
		        String SQLstatement = new String(); 
		        SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
	        	statement.executeUpdate(SQLstatement);
	        	
	        	/*
		         *	Get System Date/Time
		         */
		        PreparedStatement pstmt = connection.prepareStatement("SELECT TO_CHAR(sysdate,'YYYY-MM-DD HH24:MI:SS') FROM DUAL");

		        ResultSet rset1 = pstmt.executeQuery();
		        rset1.next();
		        
		        String datetime = rset1.getString(1);
		        pstmt.close();
		        rset1.close();
		        //System.out.println("(EMASalarmOpenLoop) Date/Time :"+datetime);
		        //SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

				SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				
				System.out.println("(EMASAlarmOpen) Start fetch from database ; "+new java.util.Date()  );
				logger.debug("(EMASAlarmOpen) Start fetch from database ; "+new java.util.Date()  );
				
		        pstmt = connection.prepareStatement("SELECT * "+
		        	"FROM ITPT_EMALARMOPEN_TEMP_T WHERE PROCESSEDOK='false'");

		        ResultSet rset3 = pstmt.executeQuery();

				while(rset3.next())
				{	
					EMSeqNo = rset3.getInt(19);

					String Asset_Code = rset3.getString(2).toUpperCase();
					/*
					 *	Get SITEID for each Equipment
					 */
					PreparedStatement pstmt7 = connection.prepareStatement("SELECT SITEID,EQPT_TYP,LOCATION "+
						"FROM MAXIMO.EQUIPMENT "+
						"WHERE EQNUM ='"+Asset_Code+"'");
					ResultSet rset7 = pstmt7.executeQuery();

					if(rset7.next())
					{
						Site = rset7.getString(1);
						eqpt_typ = rset7.getString(2);
						location = rset7.getString(3);
					}

					rset7.close();
					pstmt7.close();

					String Reported_Failure_Class= rset3.getString(4);
					if(Reported_Failure_Class!=null && !Reported_Failure_Class.equalsIgnoreCase("null") && !Reported_Failure_Class.equalsIgnoreCase(""))
					{
						Reported_Failure_Class = Reported_Failure_Class.toUpperCase();
					}
					PreparedStatement pstmt6 = connection.prepareStatement("SELECT FAILURELIST "+
							"FROM MAXIMO.FAILURELIST "+
							"WHERE FAILURECODE='"+Reported_Failure_Class+"' AND PARENT IS NULL AND SITEID='"+Site+"'");
					ResultSet rset6 = pstmt6.executeQuery();
					String FailureList = new String();

					if(rset6.next()){
						FailureList = rset6.getString(1);
					}
					rset6.close();
					pstmt6.close();

					String Reported_Problem_Code= rset3.getString(3);
					String RptProblemCodeUMH = new String();
					if(Reported_Problem_Code!=null && !Reported_Problem_Code.equalsIgnoreCase("null") &&!Reported_Problem_Code.equalsIgnoreCase("")){
						Reported_Problem_Code = Reported_Problem_Code.toUpperCase();
						pstmt6 = connection.prepareStatement("SELECT FAILURECODE "+
								"FROM MAXIMO.FAILURELIST "+
								"WHERE PARENT ='"+FailureList+"' AND FC_TO_ITPT='"+Reported_Problem_Code+"' AND SITEID='"+Site+"'");
						rset6 = pstmt6.executeQuery();
						if(rset6.next()){
							RptProblemCodeUMH = rset6.getString(1);
						}
					}
					//System.out.println("(EMASalarmOpenLoop) Problem code in ITPT :"+Reported_Problem_Code);
					//System.out.println("(EMASalarmOpenLoop) Problem code in UMH :"+RptProblemCodeUMH);
					rset6.close();
					pstmt6.close();

					String Alarm_ID= rset3.getString(5);
					String WO_Description= rset3.getString(6);
					if(WO_Description!=null && !WO_Description.equalsIgnoreCase("null") &&!WO_Description.equalsIgnoreCase(""))
					{
						// do nothing
					}
					else
					{
						WO_Description="";
					}

					String Reported_By= rset3.getString(7);
					if(Reported_By!=null && !Reported_By.equalsIgnoreCase("null") &&!Reported_By.equalsIgnoreCase("")){
						Reported_By=Reported_By.toUpperCase();
					}
					else
					{
						Reported_By="";
					}

					short Origin= rset3.getShort(8);

					// Added 25/3/2008 - athau - Lookup reporting party instead of hardcoded
					ReptType = LookUpVar("ORIGIN",Short.toString(Origin));

					String Confirm_Flag= rset3.getString(9);

					long ReportTime = sdf1.parse(rset3.getString(10)).getTime();
					java.util.Date ReportTimeD = new java.util.Date(ReportTime);
					String ReportTimeString = sdf1.format(ReportTimeD);

					long AlarmStartTime = sdf1.parse(rset3.getString(11)).getTime();
					java.util.Date AlarmStartTimeD = new java.util.Date(AlarmStartTime);
					String AlarmStartTimeString = sdf1.format(AlarmStartTimeD);
					
					short Priority= rset3.getShort(12);
					String Remarks= rset3.getString(14);
					String Caller_Name= rset3.getString(15);
					if(Caller_Name!=null && !Caller_Name.equalsIgnoreCase("null") &&!Caller_Name.equalsIgnoreCase(""))
					{
						Caller_Name=Caller_Name.toUpperCase();
					}
					else
					{
						Caller_Name="";
					}

					/*long CallerTime = sdf1.parse(rset3.getString(17)).getTime();
					java.util.Date CallerTimeD = new java.util.Date(CallerTime);
					String CallerTimeString = sdf1.format(CallerTimeD);*/

					String CallerTimeDBS = rset3.getString(17);
					//System.out.println(CallerTimeDBS);
					String CallerTimeString = new String();
					if(CallerTimeDBS!=null && !CallerTimeDBS.equalsIgnoreCase("null") )
					{
						long CallerTime = sdf1.parse(CallerTimeDBS).getTime();
						java.util.Date CallerTimeD = new java.util.Date(CallerTime);
						CallerTimeString = sdf1.format(CallerTimeD);
					}

					String Caller_Contact_No= rset3.getString(16);
					String CSO_Name= rset3.getString(18);
					if(CSO_Name!=null && !CSO_Name.equalsIgnoreCase("null") &&!CSO_Name.equalsIgnoreCase(""))
					{
						CSO_Name=CSO_Name.toUpperCase();
					}
					else
					{
						CSO_Name="";
					}

					wo2 = LookUpVar("WO2",Site);

					boolean dupFlag=false;

					if("true".equalsIgnoreCase(Confirm_Flag))
					{
						//System.out.println("Confirm_Flag is " + Confirm_Flag);
						
						/*
						 *	Create Work Order
						 */
						//System.out.println("Create Work Order...");
						
						/*
						 *	Get SITEID for each Equipment
						 */
						PreparedStatement pstmt4 = connection.prepareStatement("SELECT SITEID,EQPT_TYP,LOCATION "+
							"FROM MAXIMO.EQUIPMENT "+
							"WHERE EQNUM ='"+Asset_Code+"'");
						ResultSet rset4 = pstmt4.executeQuery();
						
						if(rset4.next())
						{
							Site = rset4.getString(1);
							eqpt_typ = rset4.getString(2);
							location = rset4.getString(3);

							/*PreparedStatement pstmt5 = connection.prepareStatement("SELECT LOC_TYP "+
								"FROM MAXIMO.LOCATIONS "+
								"WHERE LOCATION ='"+location+"'");
							ResultSet rset5 = pstmt5.executeQuery();
							if(rset5.next()){
								loc_typ=rset5.getString(1);
							}*/
						}

						rset4.close();
						pstmt4.close();
						//System.out.println(Asset_Code);
						//System.out.println("SITE ID :"+Site);
						/*
						 *	Call MAXIMO application class
						 */
						//System.out.println("(EMASalarmOpenLoop) Calling MAXIMO application class in progress.... Please Wait...");
						boolean retrybool=false;
						int retry=0;
						
						while(!retrybool && retry<2)
						{
							MXSession session = MXSession.getSession();
							//System.out.println(session);
							try
							{
								//System.out.println("(EMASAlarmOpen) Start to create WO : "+new java.util.Date() );
								addWO = addworkorder(Asset_Code, Reported_Failure_Class,
											RptProblemCodeUMH, Alarm_ID, WO_Description,
											Reported_By, Origin, ReportTimeString, 
											AlarmStartTimeString, Priority, Remarks,
											Caller_Name, CallerTimeString, Caller_Contact_No,
											CSO_Name,Site,eqpt_typ,location,loc_typ,
											EMSeqNo,session,ReptType,wo2);
								//System.out.println("(EMASAlarmOpen) End WO Creation : "+new java.util.Date() );
								//addWO=true;
								
								//if(!addWO){
								//	sysExcep=true;	
								//}
								retrybool=true;	
							}
							catch(MXApplicationException mxe)
							{
								logger.error("(EMASalarmOpenLoop) new 1 add wo MXApplicationException :"+mxe);
								retry++;
								logger.error("(EMAS alarmOpenLoop) new 2 add wo MXApplicationException :"+mxe);
							}
							
							if(retry>1){
								addWO=false;
							}
								
							session.disconnect();
							
							if(!retrybool && retry<2)
							{
								try{
									Thread.sleep(3000);
								}catch(InterruptedException ie)	
								{
									logger.error("(EMASAlarmOpen) InterruptedException"+ie );
								}	
							}
						}
					}
					else if("false".equalsIgnoreCase(Confirm_Flag))
					{
						//System.out.println("(EMASalarmOpenLoop) Confirm_Flag is " + Confirm_Flag);
						//System.out.println("(EMASalarmOpenLoop) Checking MAXIMO Database for any Duplication");
						//System.out.print(" Check for similar Asset Code(Equipment No)");
						//System.out.println(" and Reported Failure Class");
						//System.out.println("(EMASalarmOpenLoop) Check if the work order is not close/comp and within 72 hours");
						//System.out.println();
						/*
						 *	Check for duplication
						 */
						
						/*	
						 *	Connect to MAXIMO database
						 */
						
						/* 	Check if there is any same equipment code and failure code
						 * 	Check if the result of the work order is either in COMP or
						 *		in CLOSE status
						 *	Set dupFlag to true/false
						 */ 
						
						// **** Need to get the status and the time of received alarm *********
						// **** This is to check the status not equal to Complete and Closed **
						// **** and within 72 hours of the received alarm *********************
						/*	TimeCreated is the time of the work order being created.
						 *	This should be change if the exact field name is known.
						 */
//						pstmt = connection.prepareStatement("SELECT VARVALUE "+
//															"FROM MAXIMO.MAXVARS "+
//															"WHERE VARNAME='DUPLI_DURATION'");
//						ResultSet rset = pstmt.executeQuery();
//						rset.next();
//						int dupliDuration = Integer.parseInt(rset.getString(1));
//						rset.close();
//						pstmt.close();
//						
//						pstmt = connection.prepareStatement("SELECT VARVALUE "+
//															"FROM MAXIMO.MAXVARS "+
//															"WHERE VARNAME='DUPLI_DAYHOURS'");
//						rset = pstmt.executeQuery();
//						rset.next();
//						int dupliHours = Integer.parseInt(rset.getString(1));
//						rset.close();
//						pstmt.close();
						
//				       	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//				        Calendar thecalendar = new GregorianCalendar();
//				        thecalendar.setTime(ReportTimeD);
//				        thecalendar.add(thecalendar.DATE, -(dupliDuration/dupliHours));
//				        String WOPERIOD = sdf.format(thecalendar.getTime());

						String sql = "SELECT WONUM FROM MAXIMO.WORKORDER "+
										"WHERE EQNUM LIKE '"+Asset_Code+"' AND "+
										"PARENT IS NOT NULL AND "+
										"REPT_FAILURECODE LIKE '"+Reported_Failure_Class+"' AND "+
										"WORKTYPE LIKE 'CM' AND "+
										"SITEID LIKE '"+Site+"' AND "+
//										"FAULT_DETECT_DT > to_date('"+WOPERIOD+"') AND "+
										"STATUS NOT IN ('WAPPR','COMP','CLOSE','CAN')";
						//System.out.println(sql);
						pstmt = connection.prepareStatement(sql);

						ResultSet rset = pstmt.executeQuery();

						dupFlag = rset.next();

						rset.close();
						pstmt.close();
						/*
						 *	If rset.next() return false, then no duplicate (dupFlag = false)
						 *	If rset.next() return true, then duplicate (dupFlag=true)
						 */

						if(dupFlag == true)
						{
							/* 	There is a need to re-execute the query as the rset.next() pointer
							 * 	has move to second row of the result each the rset.next() is called.
							 * 	Thus, when there is another rset.next() is called, it would return
							 * 	the second row of the result.
							 * 	If only one result in the resultset, an exception will be raised
							 *	which is ResultSet exhausted.
							 */ 
							pstmt = connection.prepareStatement(sql);
							rset = pstmt.executeQuery();
							int arraysize=0;

							/*
							 *	Count the number of the duplicated Work Order List
							 */
							while(rset.next()){
								arraysize++;
							}

							rset.close();
							pstmt.close();
							/*
							 *	Similarly, when retrieving the result of each row, the query will
							 *	be re-executed.
							 */
							pstmt = connection.prepareStatement(sql);
							rset = pstmt.executeQuery();
							logger.info("dupFlag ="+dupFlag+" for Asset_Code["+Asset_Code+"], Reported_Failure_Class["+Reported_Failure_Class+"], Site=["+Site+"]");
							System.out.println("dupFlag ="+dupFlag);
							int i=0;
							String [] WOlist= new String[arraysize];

							PreparedStatement pstmt2 = connection.prepareStatement("select wosequence.nextval from dual");
							ResultSet rset2 = pstmt2.executeQuery();
							rset2.next();
							int seqNo = rset2.getInt(1);	
							rset2.close();
							rset2=null;
							pstmt2.close();
							pstmt2=null;

							/*	
							 *	Put the result into WOlist String array
							 */
							Connection conn = DriverManager.getConnection(url, DBusername, decDbPassword);
							conn.setAutoCommit(false);
							Statement stmt = conn.createStatement();
							SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
        					stmt.executeUpdate(SQLstatement);

							while(rset.next())
							{
								// **** Start to check the status is equal to ***********
								// ****Complete and Closed ******************************
								// **** and within 72 hours of the received alarm time **
								WOlist[i] = rset.getString(1);
								//System.out.println("(EMASalarmOpenLoop) Duplicate Alarm List Work Order ID: "+WOlist[i]);
								
						        /*
						         *	Alter session for inserting into Date column type in the database
						         */
						        /*SQLstatement = new String(); 
						        SQLstatement= "alter session set NLS_DATE_FORMAT = 'DD-MM-YYYY HH24:MI:SS'";
					        	statement.executeUpdate(SQLstatement);						
					        	System.out.println(WOlist[i]);
								System.out.println(datetime);
								System.out.println(ReportTimeString);
								System.out.println(AlarmStartTimeString);
								System.out.println(CallerTimeString);*/
	        				
								SQLstatement = "INSERT INTO UMH_DUP_ALARM_LIST_TEMP_T VALUES('"+ datetime+"','"+
										Asset_Code+"','"+Reported_Problem_Code+"','"+
										Reported_Failure_Class+"','"+Alarm_ID+"','"+WO_Description+"','"+
										Reported_By+"','"+Origin+"','"+Confirm_Flag+"','"+
										ReportTimeString +"','"+AlarmStartTimeString+"','"+Priority+"','"+
										Remarks+"','"+Caller_Name+"','"+
										Caller_Contact_No+"','"+CallerTimeString+"','"+CSO_Name+"','"+
										WOlist[i]+"','false','"+seqNo+"')";

								stmt.executeUpdate(SQLstatement);

								i++;
							}

							rset.close();
							pstmt.close();
							conn.commit();
							stmt.close();
							conn.close();
							addWO=true;
						}
						else if(dupFlag == false)
						{
							//System.out.println("(EMASalarmOpenLoop) dupFlag is " + dupFlag);
							
							/*
							 *	Create Work Order
							 */
							//System.out.println("(EMASalarmOpenLoop) Create Work Order...");
							
							/*
							 *	Get SITEID for each Equipment
							 */
							PreparedStatement pstmt4 = connection.prepareStatement("SELECT SITEID,EQPT_TYP,LOCATION "+
								"FROM MAXIMO.EQUIPMENT "+
								"WHERE EQNUM ='"+Asset_Code+"'");
							ResultSet rset4 = pstmt4.executeQuery();
							
							if(rset4.next())
							{
								Site = rset4.getString(1);
								eqpt_typ =rset4.getString(2);
								location = rset4.getString(3);
								
//								PreparedStatement pstmt5 = connection.prepareStatement("SELECT LOC_TYP "+
//									"FROM MAXIMO.LOCATIONS "+
//									"WHERE LOCATION ='"+location+"'");
//								ResultSet rset5 = pstmt5.executeQuery();
//								
//								if(rset5.next()){
//									loc_typ=rset5.getString(1);
//								}
//								rset5.close();
//								pstmt5.close();
							}
							
							rset4.close();
							pstmt4.close();
						
							/*
							 *	Call MAXIMO application class
							 */
							boolean retrybool=false;
							int retry=0;
							while(!retrybool && retry<2)
							{
								MXSession session = MXSession.getSession();
								//System.out.println(session);
								//System.out.println("(EMASalarmOpenLoop) Calling MAXIMO application class in progress.... Please Wait...");
								try{
									
									addWO = addworkorder(Asset_Code, Reported_Failure_Class,
												RptProblemCodeUMH, Alarm_ID, WO_Description,
												Reported_By, Origin, ReportTimeString, 
												AlarmStartTimeString, Priority, Remarks,
												Caller_Name, CallerTimeString, Caller_Contact_No,
												CSO_Name,Site,eqpt_typ,location,loc_typ,
												EMSeqNo,session,ReptType,wo2);
									//System.out.println("(EMASAlarmOpen) End WO Creation : "+new java.util.Date() );
									//addWO=true;
									retrybool=true;
								}
								catch(MXApplicationException mxe)
								{
									logger.error("(EMASalarmOpenLoop) new 1 add wo MXApplicationException :"+mxe);
									retry++;
									logger.error("(EMAS alarmOpenLoop) new 2 add wo MXApplicationException :"+mxe);
								}

								if(retry>1){
									addWO=false;
								}
							
								session.disconnect();
								if(!retrybool && retry<2)
								{
									try
									{
										Thread.sleep(3000);
									}
									catch(InterruptedException ie)	
									{
										logger.error("InterruptedException"+ie );
									}	
								}
									
							}
						}
						rset.close();
						pstmt.close();
					}
					
					if(addWO)
					{
						SQLstatement = "UPDATE ITPT_EMALARMOPEN_TEMP_T SET "+
									"PROCESSEDOK='true' WHERE EMALARMSEQ ='"+
									EMSeqNo+"'";
						statement.execute(SQLstatement);						
					}
					else if(!addWO)
					{
						SQLstatement = "UPDATE ITPT_EMALARMOPEN_TEMP_T SET "+
									"PROCESSEDOK='excep' WHERE EMALARMSEQ ='"+
									EMSeqNo+"'";
						statement.execute(SQLstatement);
					}
					
					//System.out.println("(EMASAlarmOpen) End of 1 record : "+new java.util.Date() );
					Thread.sleep(Integer.parseInt(sleepTime));
				}

				rset3.close();
		        rset3 = null;
		        pstmt.close();
				
				/*
				 *	Close all connection
				 */
		        //fileOutput1.close();
				statement.close();
				connection.close();
		    }
 			catch(Exception e)
 			{
		    	try
		    	{
		    		/*SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
					java.util.Date now = new java.util.Date();
					String dailylogDate=simpledateformat.format(now);
					FileWriter file2 = new FileWriter(dirLog+"EMAlarmOpenExceptionErrorLog"+dailylogDate+".txt",true);
					PrintWriter fileOutput = new PrintWriter(file2);
					System.out.println("(EMASalarmOpenLoop) "+e);
					fileOutput.println("(EMASalarmOpenLoop) Date :"+new java.util.Date()+"Exception Error :"+e);
					fileOutput.println("(EMASalarmOpenLoop) EMAS Seq Num :"+EMSeqNo);
					fileOutput.println();
					fileOutput.close();*/
		    		logger.error("(EMASalarmOpenLoop) "+e);
		    		logger.error("(EMASalarmOpenLoop) Date :"+new java.util.Date()+"Exception Error :"+e);
		    		logger.error("(EMASalarmOpenLoop) EMAS Seq Num :"+EMSeqNo);

					String SQLstatement = "UPDATE ITPT_EMALARMOPEN_TEMP_T SET "+
								"PROCESSEDOK='error' WHERE EMALARMSEQ ='"+
								EMSeqNo+"'";

					if (connection == null || connection.isClosed())
					{
						String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
						connection = DriverManager.getConnection(url, DBusername, decDbPassword);
					}

					Statement statement = connection.createStatement();;
					statement.execute(SQLstatement);
					statement.close();
					if (connection != null)
					connection.close();			
				}
		    	/*catch(IOException ioe)
		    	{
					logger.error("(EMASalarmOpenLoop) IO Exception "+ioe);
				}*/
		    	catch(SQLException sqle)
		    	{
		    		logger.error("(EMASalarmOpenLoop) SQL Exception :"+sqle);
		    		System.out.println("(EMASalarmOpenLoop) SQL Exception :"+sqle);
				}// end catch (IOException ioe)	
		    }
		    finally
		    {
		    	/*try{
		    		
		    		Thread.sleep(Integer.parseInt(sleepTime));
		    	}catch(InterruptedException x){
					System.out.println("(EMASalarmOpenLoop) Interrupted Exception :"+x);
				}*/
		    	System.gc();
			}
 			
// 		}// end while(true) loop
 		
 	}// end public static void main(String [] args)
 	
 	public static boolean addworkorder(String Asset_Code, String Reported_Failure_Class,
				String Reported_Problem_Code, String Alarm_ID, String WO_Description,
				String Reported_By, short Origin, String ReportTimeString, 
				String AlarmStartTimeString, short Priority, String Remarks,
				String Caller_Name, String CallerTimeString, String Caller_Contact_No,
				String CSO_Name, String Site,String eqptTyp,String location, 
				String loc_typ,int EMSeqNo,MXSession session,String ReptType,String wo2) throws Exception {
	
	//public static void main(String [] args){
		String Host = new String();
		String username = new String();
		//String password = new String();
		//String ReptType = new String();
		//Site = "BEDFORD";
		//String Host = "ATHAU";
		//String username = "smith";
		//String password = "smith1";
		
		String encPassword = new String();
		String decPassword = new String();
		
		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		String encDbPassword = new String();
		String decDbPassword = new String();
		String dirLog = new String();
		//String wo2 = new String();

		try
		{
			/*
	         *	Get the time interval of each message from 
	         *	properties file in umh.properties
	         */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
			Host = pt.getProperty("PTY_INT_HOST");
			username = pt.getProperty("PTY_INT_USERNAME");
			//password = pt.getProperty("PTY_INT_LOGIN");
			
			encPassword = pt.getProperty("PTY_ENCMAXIMOLOGIN");
			//System.out.println("Host :"+Host);

			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");

			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		//DBpassword=pt.getProperty("PTY_DBPASSWORD");

	 		encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");

	 		dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");
			dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}
		catch(IOException ioe)
		{
			logger.error("(EMASAlarmOpen) IO Exception :"+ioe);
		}
		
		String wonum = new String();
		try{
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			//FileWriter file2 = new FileWriter(dirLog+"CREATEWOEMAS"+dailylogDate+".txt",true);
			//PrintWriter fileOutput = new PrintWriter(file2);
		
//			System.out.println("(EMASalarmOpenLoop) Session connection :"+session.isConnected());
////			if(!session.isConnected()){
				session.setHost(Host);
		        session.setUserName(username);
		        session.setPassword(decPassword);
		        session.setSite(Site);
		        session.connect();
//		        String s2 = session.getURLAsString();
//		        System.out.println(s2);
//		        System.out.println(Site);
//			}
	     

			/*java.util.Date date1 = new java.util.Date();

			if(Origin == 0){
				ReptType="PUBLIC";
			}
			else if(Origin  ==1){
				ReptType="EMAS";
			}
			
			if(Site.equalsIgnoreCase("EMAS")){
				wo2="EMWO";
			}
			else if(Site.equalsIgnoreCase("CTE")){
				wo2="CTEWOCM";
			}*/

			/*
			 *	Create Work Order
			 */
			logger.info("(EMASAlarmOpen) Start Parent ; WO Creation ; "+new java.util.Date() );
			System.out.println("(EMASAlarmOpen) Start Parent ; WO Creation ; "+new java.util.Date() );
			boolean getMBO = false;
	        int retryGetMBO =0;
	        WOSetRemote mbosetremote = null;
	        WORemote mboremote = null;

	        while(!getMBO)
	        {
	        	try
	        	{
	        		//System.out.println("1 done (EMASalarmOpenLoop) Connection EMAS "+session.isConnected());
	        		mbosetremote = (WOSetRemote)session.getMboSet("WORKORDER");
	        		//System.out.println("1.1 done (EMASalarmOpenLoop)");
	        		//System.out.println("4 done (EMASalarmOpenLoop) STEWOSetRemote ");
					mboremote = (WORemote) mbosetremote.add();
					//System.out.println("4.1 done (EMASalarmOpenLoop) STEWOSetRemote ");
	        		getMBO=true;
	        	}
	        	catch(Exception e)
	        	{
	        		System.out.println("2 done (EMASalarmOpenLoop) STEWOSetRemote "+e);
	        		retryGetMBO++;
	        		if(retryGetMBO>=5)
	        		{
	        			getMBO=true;
	        		}
	        		session.disconnect();
	        		try{
	        			Thread.sleep(5000);
	        			session.connect();
	        		}catch(InterruptedException ie){
	        			System.out.println("3 done (EMASalarmOpenLoop) InterruptedException :"+ie);
	        		}
	        	}
	        }
	        //WOSetRemote mbosetremote = (WOSetRemote)session.getMboSet("WORKORDER");

			SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

	        java.util.Date AlarmStartTimeD=null;
	        if(AlarmStartTimeString != null && !AlarmStartTimeString.equalsIgnoreCase("null") && !AlarmStartTimeString.equalsIgnoreCase(""))
	        {
		        long AlarmStartTimeL = sdf1.parse(AlarmStartTimeString).getTime();
				AlarmStartTimeD = new java.util.Date(AlarmStartTimeL);	
	        }

			java.util.Date CallerTimeD=null;
			if(CallerTimeString != null && !CallerTimeString.equalsIgnoreCase("null") && !CallerTimeString.equalsIgnoreCase(""))
			{
		        long CallerTimeL = sdf1.parse(CallerTimeString).getTime();
				CallerTimeD = new java.util.Date(CallerTimeL);	
	        }

			java.util.Date ReportTimeD=null;
			if(ReportTimeString != null && !ReportTimeString.equalsIgnoreCase("null") && !ReportTimeString.equalsIgnoreCase(""))
			{
		        long ReportTimeL = sdf1.parse(ReportTimeString).getTime();
				ReportTimeD = new java.util.Date(ReportTimeL);
	        }

			//System.out.println("4.2 done (EMASalarmOpenLoop) STEWOSetRemote ");
			String taskwonum = new String();
			/*
			 *	Create Parent Work Order
			 */
			mboremote.setValue("wo2", wo2, 11L);
			/*System.out.println(eqptTyp);
			mboremote.setValue("LOC_TYP",loc_typ);
			System.out.println(Asset_Code);
			mboremote.setValue("LOCATION",location);
			System.out.println("Priority "+Priority);*/
			mboremote.setValue("EQPT_TYP",eqptTyp);
			//System.out.println(new java.util.Date()+" <---> 10 done (EMAS) Asset_Code:"+Asset_Code+":");
			//Thread.sleep(3000);
			mboremote.setValue("EQNUM",Asset_Code);
			//System.out.println(new java.util.Date()+" <---> 10.1 done (EMAS) Asset_Code "+Asset_Code);
			if(Priority!=0){
				//System.out.println("Set value Priority "+Priority);
				mboremote.setValue("WOPRIORITY",Priority);
			}

			//System.out.println("(EMAS)Reported_By "+Reported_By);
			mboremote.setValue("REPORTEDBY",Reported_By);
			//System.out.println("(EMAS) Reported_Failure_Class "+Reported_Failure_Class);
			mboremote.setValue("REPT_FAILURECODE",Reported_Failure_Class);
			//System.out.println(Reported_Problem_Code+"abc");
			mboremote.setValue("REPT_PROBLEMCODE",Reported_Problem_Code);
			mboremote.setValue("DESCRIPTION",WO_Description);
			//System.out.println("ReportTimeString " +ReportTimeString);
			mboremote.setValue("REPORTDATE",ReportTimeD);
			mboremote.setValue("TASKID_LONGDESCRIPTION", Remarks);
			//System.out.println("AlarmStartTimeString "+AlarmStartTimeString);
			mboremote.setValue("FAULT_DETECT_DT",AlarmStartTimeD);
			mboremote.setValue("ALARM_ID",Alarm_ID);
			//System.out.println("Caller_Name "+Caller_Name);
			mboremote.setValue("REPT_NAM",Caller_Name);
			mboremote.setValue("REPT_DT",CallerTimeD);
			mboremote.setValue("REPT_CNTCT_NUM",Caller_Contact_No);
			mboremote.setValue("REPT_TYPE",ReptType);
			mboremote.setValue("CSO_NAME",CSO_Name);
			mboremote.setValue("WORKTYPE","CM");
			mboremote.setValue("RECTIFY_STATUS", "N");
			mboremote.setValue("IS_CHARGEABLE","N");
			//mboremote.setValue("ENV_COND","OTHERS");
			mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
			mboremote.setValue("HAS_FW_WO", "N", 11L);
			
			//System.out.println("Saving");
			wonum = mboremote.getString("WONUM");
			//mboremote.setValue("STATUS", "APPR", 11L);
			mbosetremote.save();
			logger.info("(EMASAlarmOpen) End Parent ; WO Creation ; "+new java.util.Date() );
			System.out.println("(EMASAlarmOpen) End Parent ; WO Creation ; "+new java.util.Date() );
			
			/*
			 *	Create Task Work Order
			 */
			System.out.println("(EMASAlarmOpen) Start Task ; WO Creation ; "+new java.util.Date() );
			logger.info("(EMASAlarmOpen) Start Task ; WO Creation ; "+new java.util.Date() );
			int taskid = 10;
			mboremote = (WORemote) mbosetremote.add();
			//System.out.println(wonum);

			mboremote.setValue("wo2", wo2, 11L);
			mboremote.setValue("ISTASK", true,11L);
			mboremote.setValue("TASKID", taskid,11L);
			mboremote.setValue("PARENT",wonum);

			//mboremote.setValue("LOC_TYP",loc_typ);
			//System.out.println("Asset_Code "+Asset_Code);
			//mboremote.setValue("LOCATION",location);
			//mboremote.setValue("ENV_COND","OTHERS");
			
			mboremote.setValue("EQPT_TYP",eqptTyp);
			
			//System.out.println(new java.util.Date()+" <---> 10.1 done (EMAS) Task:Asset_Code:"+Asset_Code+":");
			//Thread.sleep(3000);
			mboremote.setValue("EQNUM",Asset_Code);
			//System.out.println(new java.util.Date()+" <---> 10.1 done (EMAS) Task:Asset_Code:"+Asset_Code+":");
			
			mboremote.setValue("REPT_FAILURECODE",Reported_Failure_Class);
			mboremote.setValue("REPT_PROBLEMCODE",Reported_Problem_Code);
			//System.out.println(Priority);
			
			if(Priority!=0){
				//System.out.println("Set value Priority "+Priority);
				mboremote.setValue("WOPRIORITY",Priority);
			}

			//System.out.println(Reported_By);
			mboremote.setValue("REPORTEDBY",Reported_By);
			//System.out.println(Reported_Failure_Class);
			mboremote.setValue("REPT_FAILURECODE",Reported_Failure_Class);
			mboremote.setValue("REPT_PROBLEMCODE",Reported_Problem_Code);
			mboremote.setValue("DESCRIPTION",WO_Description);
			
			//System.out.println("REPORTDATE "+ReportTimeString);
			mboremote.setValue("REPORTDATE",ReportTimeD);
			mboremote.setValue("TASKID_LONGDESCRIPTION", Remarks);
			//System.out.println("AlarmStartTimeString "+AlarmStartTimeString);
			mboremote.setValue("FAULT_DETECT_DT",AlarmStartTimeD);
			mboremote.setValue("ALARM_ID",Alarm_ID);
			//System.out.println("Alarm_ID "+Alarm_ID);
			mboremote.setValue("REPT_NAM",Caller_Name);
			mboremote.setValue("REPT_DT",CallerTimeD);
			mboremote.setValue("REPT_CNTCT_NUM",Caller_Contact_No);
			mboremote.setValue("REPT_TYPE",ReptType);
			mboremote.setValue("CSO_NAME",CSO_Name);
			mboremote.setValue("WORKTYPE","CM");
			mboremote.setValue("RECTIFY_STATUS", "N");
			mboremote.setValue("IS_CHARGEABLE","N");
			mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
			mboremote.setValue("HAS_FW_WO", "N", 11L);
			
			//taskwonum =mboremote.getString("WONUM");
			//mboremote.setValue("STATUS", "APPR", 11L);
			//System.out.println("Task Work Order Num :"+taskwonum);
			mbosetremote.save();
			
			mbosetremote.setWhere("wonum='"+wonum+"'");
			mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.setValue("WOJP1", "N", 11L);
			mbosetremote.save();
			
			mbosetremote.setWhere("wonum='"+wonum+"'");
			mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.changeStatus("APPR",session.getDate(),"AUTO APPR");
			mbosetremote.save();
			
			/*
			 *	Change Status
			 */
			//System.out.println(wonum);
			//mbosetremote.setWhere("wonum='"+wonum+"'");
			//mboremote = (WORemote) mbosetremote.getMbo(0);
			//mboremote.changeStatus("APPR",session.getDate(),"AUTO APPR");
			//mbosetremote.save();
			
			/*
			 *	Initiate Workflow
			 */
			//System.out.println(wonum);
			System.out.println("(EMASAlarmOpen) End Task ; WO Creation ; "+new java.util.Date() );
			logger.info("(EMASAlarmOpen) End Task ; WO Creation ; "+new java.util.Date() );
			//System.out.println("(EMASAlarmOpen) Start route ; WO Routing ; "+new java.util.Date() );
			//mbosetremote.setWhere("wonum='"+wonum+"'");
			//mboremote = (WORemote) mbosetremote.getMbo(0);
			//
			//mboremote.initiateWorkflow("AUTO ROUTE");
			//mbosetremote.save();
			//System.out.println("(EMASAlarmOpen) End route ; WO Routing ; "+new java.util.Date() );
			//System.out.println(new java.util.Date()+" Work Order ID: "+wonum);
			
			System.out.println("(EMASAlarmOpen) Start route ; WO Routing ; "+new java.util.Date() );
			logger.info("(EMASAlarmOpen) Start route ; WO Routing ; "+new java.util.Date() );
			mbosetremote.setWhere("wonum='"+wonum+"'");
			mboremote = (WORemote) mbosetremote.getMbo(0);
			
			mboremote.initiateWorkflow("AUTO ROUTE");
			mbosetremote.save();
			System.out.println("(EMASAlarmOpen) End route ; WO Routing ; "+new java.util.Date() );
			logger.info("(EMASAlarmOpen) End route ; WO Routing ; "+new java.util.Date() );
			
			/*
			 *	Output the Work ORder ID to file.
			 */
			logger.info("Date/Time Creation :"+new java.util.Date());
			logger.info("Work Order ID:"+wonum);
			System.out.println("Work Order ID:"+wonum);
			//fileOutput.println("Date/Time Creation :"+new java.util.Date());
			//fileOutput.println("Work Order ID:"+wonum);
			//fileOutput.println();
			//fileOutput.close();
			//session.disconnect();
			
			
			/*	
			 *	Load the JDBC driver
			 */
		    /*String driverName = "oracle.jdbc.driver.OracleDriver";
		    Class.forName(driverName);*/
    
	        /*	
	         *	Create a connection to the GL_ALARMCLOSE_TEMP_T table
	         */
	        
	        /*String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
	        Connection connection = DriverManager.getConnection(url, DBusername, decDbPassword);
	        Statement statement = connection.createStatement();

			statement.execute("INSERT INTO INT_ROUTE_WO "+
									"VALUES('"+wonum+"','EMAS','false')");
			statement.close();
			connection.close();*/

			return true;
		}
		catch(MXSystemException mxse)
		{
			/*MXServer mxserver = MXServer.getMXServer();
	        UserInfo ui = mxserver.getSystemUserInfo();
	        String SID = mxserver.getConfig().getProperty("mxe.db.url");
	    	String maximoPassword = mxserver.getConfig().getProperty("mxe.db.password");
	    	String maximoUserName = mxserver.getConfig().getProperty("mxe.db.user");
	    	
	    	DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
				
			java.sql.Connection  con = null;
			Statement stmt;
			
			con=DriverManager.getConnection(SID, maximoUserName, maximoPassword);
			
			stmt = con.createStatement();
			
			stmt.execute("UPDATE ITPT_EMALARMOPEN_TEMP_T SET "+
								"PROCESSEDOK='error' WHERE EMALARMSEQ ='"+
								EMSeqNo+"'");
			stmt.close();
			con.close();*/
			System.out.println("(EMASAlarmOpen) MXSystemException "+mxse );
			//session.disconnect();
			return false;

		}
	}
 	
 	private static String LookUpVar(String vartype, String varname) throws Exception{
		
		String varumhname=new String();
		
		PreparedStatement pstmt9 = connection.prepareStatement("SELECT VARUMHNAME "+
			"FROM UMHINTERFACE.INT_LOOKUP "+
			"WHERE VARTYPE ='"+vartype+"' AND VARNAME='"+varname+"'");
		ResultSet rset9 = pstmt9.executeQuery();
		
		if(rset9.next()){
			varumhname = rset9.getString(1);
		}
		rset9.close();
		pstmt9.close();
		
		return varumhname;
	}
 }// end EMASalarmOpenLoop class