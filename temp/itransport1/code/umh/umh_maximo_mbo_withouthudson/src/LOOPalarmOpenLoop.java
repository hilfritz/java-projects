/*
 *
 *	Filename: LOOPalarmOpenLoop.java
 *
 */
 
import java.sql.*;
import java.text.*;
import java.util.*;
import java.io.*;

import org.apache.log4j.Logger;

import psdi.app.workorder.*;
import psdi.util.*;

public class LOOPalarmOpenLoop extends Thread
{
	/*
	 *
	 *	@Author		Thien Thau Huang
	 *	@Date		24 Jan 2005
	 *
	 *	@Delivery Tag $Tag:  $
	 * 	@CVS $Revision: 1.14 $
 	 *	@Date Modified $Date: 2009/02/02 06:44:32 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: LOOPalarmOpenLoop.java,v $
 	 *	@Revision History Revision 1.14  2009/02/02 06:44:32  thauhuang
 	 *	@Revision History athau20090202 :  CRF No : 013/10/2008 : Add filter to select loop equipment where eqpt_type = DETECTOR LOOP
 	 *	@Revision History
 	 *	@Revision History Revision 1.13  2005/10/08 08:24:19  thauhuang
 	 *	@Revision History athau20051008: select the distinct detector loop to avoid any duplication
 	 *	@Revision History
 	 *	@Revision History Revision 1.12  2005/06/13 08:49:20  thauhuang
 	 *	@Revision History athau20050613 : PRID : WF_DL_42
 	 *	@Revision History -Actual failure class not populated. Action: Set value of "LOOP" to failure class field.
 	 *	@Revision History -Remove the counting of the rectified,outstanding and new DA as it being done during the processing of the DA in the interface.
 	 *	@Revision History -Remove the checking of any new location, no loop at  the location or location is disabled as it being done during the processing of the DA in the interface.
 	 *	@Revision History
 	 *	@Revision History Revision 1.11  2005/05/30 00:21:52  thauhuang
 	 *	@Revision History athau20050530 : add directory path for the log files
 	 *	@Revision History
 	 *	@Revision History Revision 1.10  2005/05/27 01:16:10  thauhuang
 	 *	@Revision History athau20050527 : add delete any existing record in the new_detect_fault, outstanding_detect_fault and rectify_detect_fault table such that it has only one single record for the computation of the total loops faulty, rectify loops faulty and total new loops faulty
 	 *	@Revision History
 	 *	@Revision History Revision 1.9  2005/05/26 09:34:06  thauhuang
 	 *	@Revision History athau20050526 : decrypt encrypted login password for user interface.
 	 *	@Revision History Ignore count those detector loops which location does not exist in UMH DB, location is disabled in UMH DB and location has no detector loop in UMH DB.
 	 *	@Revision History
 	 *	@Revision History Revision 1.8  2005/05/16 07:52:48  thauhuang
 	 *	@Revision History athau20050516 : add checking for the location is exist in MAXIMO, location is disabled in MAXIMO and location has detector loop. This is used in the report inform users if any of this exception case happen.
 	 *	@Revision History
 	 *	@Revision History Revision 1.7  2005/05/14 08:50:49  thauhuang
 	 *	@Revision History athau20050514 : add setvalue for LOOPS_FAULTY field and default value is "Y".
 	 *	@Revision History add setvalue for REPT_PROBLEMCODE field and default value is "FAULTY".
 	 *	@Revision History change default value RECTIFY_STATUS field to "N".
 	 *	@Revision History remove the sleep for every execution of this function.
 	 *	@Revision History
 	 *	@Revision History Revision 1.6  2005/05/12 10:16:15  thauhuang
 	 *	@Revision History athau20050512 : added setvalue location to tsid and modify setvalue intersec_num to daintersecno
 	 *	@Revision History
 	 *	@Revision History Revision 1.5  2005/05/05 09:55:13  thauhuang
 	 *	@Revision History athau20050505 : add route wo.
 	 *	@Revision History add cvs log comment.
 	 *	@Revision History
	 *
	 */

	// Log4J Logger
	private static final Logger logger = Logger.getLogger(LOOPalarmOpenLoop.class);

//	public static void main(String []args){
//	public void run(){
	public static void LOAlarmOpen()
	{
		Connection connection = null;
 		String sleepTime = "1000";
 		
 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		//String DBpassword=new String();
		String daDate = new String();
 		String daIntersecNo = new String();
 		String encDbPassword = new String();
		String decDbPassword = new String();

 		/*
 		 *	The Site Value maybe LOOP or any revelant name
 		 *
 		 */
 		String Site = "TLS";
		String dirLog= new String();

		try
		{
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
	 		//System.out.println(sid);
			//System.out.println("Sleep Time :"+sleepTime);
		}
		catch(IOException ioe)
		{
			System.out.println("(LOOPalarmOpenLoop) IO Exception :"+ioe);
			logger.error("(LOOPalarmOpenLoop) IO Exception :"+ioe);
		}

		MXSession session = MXSession.getSession();

//		while(true){

			try
			{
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

		        String SQLstatement = new String(); 
		        SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
	        	statement.executeUpdate(SQLstatement);

		        SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");

				SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

				System.out.println("(LOOPalarmOpenLoop) Start fetch from database ; "+new java.util.Date() );
			    logger.debug("(LOOPalarmOpenLoop) Start fetch from database ; "+new java.util.Date() );

	        	/*
		         *	Get System Date/Time
		         */
		        PreparedStatement pstmt = connection.prepareStatement("SELECT TO_CHAR(sysdate,'YYYY-MM-DD HH24:MI:SS') FROM DUAL");

		        ResultSet rset1 = pstmt.executeQuery();
		        rset1.next();
		        String datetime = rset1.getString(1);
		        //System.out.println("(LOOPalarmOpenLoop) Date/Time Message Received :"+datetime);

			    pstmt = connection.prepareStatement("SELECT DAINTERSECNO,DADATE "+
			    				"FROM ITPT_FTP_DACREATE_TEMP_T "+
			    				"WHERE PROCESSEDOK ='false' "+
			    				"GROUP BY DAINTERSECNO,DADATE");			    

			    rset1=pstmt.executeQuery();

			    boolean calcFault = rset1.next();
				String daTime = new String();
				String daRegion = new String();
				String daDate1 = new String();
				String AlarmStartTimeString = new String();
				String Remarks = new String();
				String TSID = new String();
				String loc_disabled = new String();
				String loc_has_dl = new String();

				/*
				 *	Reset resultSet
				 */
				rset1=pstmt.executeQuery();

			    while(rset1.next())
			    {
					daIntersecNo = rset1.getString(1);
					daDate1=rset1.getString(2);
					pstmt = connection.prepareStatement("SELECT LOCATION,DISABLED,HAS_DL FROM "+
							"MAXIMO.LOCATIONS "+
							"WHERE INTERSEC_NUM ='"+daIntersecNo+"'");
					ResultSet rset4 = pstmt.executeQuery();

					if(rset4.next())
					{
						TSID = rset4.getString(1);
						loc_disabled=rset4.getString(2);
						loc_has_dl=rset4.getString(3);

						System.out.println("(LOOPalarmOpenLoop) Traffic Light ID :"+TSID);

					    pstmt = connection.prepareStatement("SELECT DISTINCT DETECTORALARM,DADATE,DATIME,DAREGION,DAINTERSECNO,NEWFAULT "+
				        	"FROM ITPT_FTP_DACREATE_TEMP_T WHERE PROCESSEDOK='false' "+
				        	"AND DAINTERSECNO ='"+daIntersecNo+"' AND DADATE ='"+daDate1+"'");

				        ResultSet rset3 = pstmt.executeQuery();
				        System.out.println("(LOOPalarmOpenLoop) Intersec Num "+daIntersecNo);
				        String detectorAlarmAll = new String();

						while(rset3.next())
						{
							daDate = rset3.getString("DADATE");
							daTime = rset3.getString("DATIME");
							daRegion = rset3.getString("DAREGION");

							String dateTime = daDate.concat(" ").concat(daTime);
							//System.out.println(dateTime);					
							long AlarmStartTime = sdf.parse(dateTime).getTime();
							java.util.Date AlarmStartTimeD = new java.util.Date(AlarmStartTime);
							AlarmStartTimeString = sdf1.format(AlarmStartTimeD);

							System.out.println("(LOOPalarmOpenLoop) Alarm Start Time "+AlarmStartTimeString);
							logger.info("(LOOPalarmOpenLoop) Alarm Start Time "+AlarmStartTimeString);

							String detectorAlarm = rset3.getString("DETECTORALARM");
							detectorAlarmAll = detectorAlarmAll.concat(detectorAlarm).concat(",");
						}
						rset3.close();
				        rset3 = null;
				        pstmt.close();

						/*if(loc_disabled.equalsIgnoreCase("Y")){
							SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
							java.util.Date now = new java.util.Date();
							String dailylogDate=simpledateformat.format(now);
							FileWriter file2 = new FileWriter(dirLog+"LOOPS_LOCATION_DISABLED"+dailylogDate+".txt",true);
							PrintWriter fileOutput = new PrintWriter(file2);
							System.out.println("(LOOPalarmOpenLoop) LOOPS LOCATION IS DISABLED");
							fileOutput.println("(LOOPalarmOpenLoop) Date :"+new java.util.Date());
							fileOutput.println("(LOOPalarmOpenLoop) Intersec Num :"+daIntersecNo);
							fileOutput.println();
							fileOutput.close();
							SQLstatement = "UPDATE ITPT_FTP_DACREATE_TEMP_T SET "+
											"PROCESSEDOK='locDis' WHERE DAINTERSECNO ='"+
											daIntersecNo+"' AND DADATE ='"+daDate+"'";
							System.out.println(SQLstatement);
							statement.execute(SQLstatement);
						}
						if(loc_has_dl.equalsIgnoreCase("N")){
							SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
							java.util.Date now = new java.util.Date();
							String dailylogDate=simpledateformat.format(now);
							FileWriter file2 = new FileWriter(dirLog+"LOOPS_LOCATION_NO_DL"+dailylogDate+".txt",true);
							PrintWriter fileOutput = new PrintWriter(file2);
							System.out.println("(LOOPalarmOpenLoop) LOOPS LOCATION HAS NO DETECTOR LOOP");
							fileOutput.println("(LOOPalarmOpenLoop) Date :"+new java.util.Date());
							fileOutput.println("(LOOPalarmOpenLoop) Intersec Num :"+daIntersecNo);
							fileOutput.println();
							fileOutput.close();
							SQLstatement = "UPDATE ITPT_FTP_DACREATE_TEMP_T SET "+
											"PROCESSEDOK='noDL' WHERE DAINTERSECNO ='"+
											daIntersecNo+"' AND DADATE ='"+daDate+"'";
							statement.execute(SQLstatement);
						}*/
						
						if("N".equalsIgnoreCase(loc_disabled) && "Y".equalsIgnoreCase(loc_has_dl))
						{
							System.out.println("(LOOPalarmOpenLoop) Detector Alarm :"+detectorAlarmAll);
							logger.debug("(LOOPalarmOpenLoop) Detector Alarm :"+detectorAlarmAll);

							StringTokenizer stDA = new StringTokenizer(detectorAlarmAll,",");

							int countDA = stDA.countTokens();

							String detAlarmArray[] = new String[countDA];
							String detAlarmEqNumArray[] = new String[countDA];
							
							/*
							 *	Put all the Detector Alarm number and Detector Alarm equipment Number
							 *	into array detAlarmArray[] and detAlarmEqNumArray[] respectively
							 *
							 */
							NumberFormat nf = NumberFormat.getInstance();
							int i =0;
							while(stDA.hasMoreTokens())
							{
								nf.setMinimumIntegerDigits(2);
								String detectorAlarm = nf.format(Integer.parseInt(stDA.nextToken()) );
								System.out.println("(LOOPalarmOpenLoop) DA "+detectorAlarm);

								detAlarmArray[i]=detectorAlarm;
								detAlarmEqNumArray[i] = TSID.concat("_").concat(detectorAlarm);
								System.out.println("(LOOPalarmOpenLoop) detAlarm "+detAlarmArray[i]);
								System.out.println("(LOOPalarmOpenLoop) EqNum "+detAlarmEqNumArray[i]);
								i++;
							}
							
							/*
							 *	Check the detector Alarm is active using each Equipment number
							 *	in detAlarmEqNumArray from MAXIMO.EQUIPMENT table
							 *
							 */
							String inactiveLoop = new String(); // will be put in the Long Description for newly found loop
							String activeLoop = new String();  // will be use to create work order
							String inactiveEQLoop = new String();
							String activeEQLoop = new String();

							for(i=0;i<detAlarmEqNumArray.length;i++)
							{
								pstmt = connection.prepareStatement("SELECT DISABLED  "+
											"FROM MAXIMO.EQUIPMENT "+
											"WHERE EQNUM='"+detAlarmEqNumArray[i]+"' AND SITEID='TLS' AND EQPT_TYP='DETECTOR LOOP'");
								rset4 = pstmt.executeQuery();
								rset4.next();
								String activeIndicator = rset4.getString(1);

								if("Y".equalsIgnoreCase(activeIndicator))
								{
									System.out.println("(LOOPalarmOpenLoop) "+detAlarmEqNumArray[i]+" Not Active");
									logger.info("(LOOPalarmOpenLoop) "+detAlarmEqNumArray[i]+" Not Active");
									inactiveEQLoop = inactiveEQLoop.concat(detAlarmEqNumArray[i]).concat(",");
									inactiveLoop = inactiveLoop.concat(detAlarmArray[i]).concat(",");
								
								}
								else if("N".equalsIgnoreCase(activeIndicator))
								{
									System.out.println("(LOOPalarmOpenLoop) "+detAlarmEqNumArray[i]+" Active");
									logger.info("(LOOPalarmOpenLoop) "+detAlarmEqNumArray[i]+" Active");
									activeEQLoop = activeEQLoop.concat(detAlarmEqNumArray[i]).concat(",");
									activeLoop = activeLoop.concat(detAlarmArray[i]).concat(",");
								}

								rset4.close();
								pstmt.close();						
							}

							if(activeLoop.length()==0)
							{
								activeLoop="Nil";
							}
							if(inactiveLoop.length()==0)
							{
								inactiveLoop="Nil";
							}
							/*
							 *	Create Work Order
							 */
							System.out.println("(LOOPalarmOpenLoop) Create Work Order...");
							System.out.println("(LOOPalarmOpenLoop) Active Loop :"+activeLoop);
							System.out.println("(LOOPalarmOpenLoop) Inactive Loop :"+inactiveLoop);
							logger.info("(LOOPalarmOpenLoop) Create Work Order...");
							logger.info("(LOOPalarmOpenLoop) Active Loop :"+activeLoop);
							logger.info("(LOOPalarmOpenLoop) Inactive Loop :"+inactiveLoop);

							Remarks ="Faulty Loop : "+activeLoop+
									 "New Loop : "+inactiveLoop;
							//System.out.println(Remarks);
							Site = "TLS";

							StringTokenizer st1 = new StringTokenizer(activeEQLoop,",");
							int countEQActiveLoop = st1.countTokens();
							String [] activeEQLoopArray = new String[countEQActiveLoop];
							i =0;
							while(st1.hasMoreTokens()){
								activeEQLoopArray[i]=st1.nextToken();
								i++;
							}

							String WoID = addworkorder( AlarmStartTimeString, detAlarmArray,
								Remarks, TSID,activeEQLoopArray,Site,session,daIntersecNo);

							session.disconnect();
							
							if(!"NOTUPD".equalsIgnoreCase(WoID))
							{
								SQLstatement = "UPDATE ITPT_FTP_DACREATE_TEMP_T SET "+
											"PROCESSEDOK='true',WOID='"+WoID+"' WHERE DAINTERSECNO ='"+
											daIntersecNo+"' AND DADATE ='"+daDate+"'";
								statement.execute(SQLstatement);
							}
						}// end if location has dl and not disabled
					}// end if(rset4.close())
					
					/*else{
						SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
						java.util.Date now = new java.util.Date();
						String dailylogDate=simpledateformat.format(now);
						FileWriter file2 = new FileWriter(dirLog+"LOOPS_NO_LOCATION"+dailylogDate+".txt",true);
						PrintWriter fileOutput = new PrintWriter(file2);
						System.out.println("(LOOPalarmOpenLoop) LOOPS NO LOCATION ");
						fileOutput.println("(LOOPalarmOpenLoop) Date :"+new java.util.Date());
						fileOutput.println("(LOOPalarmOpenLoop) Intersec Num :"+daIntersecNo);
						fileOutput.println();
						fileOutput.close();
						SQLstatement = "UPDATE ITPT_FTP_DACREATE_TEMP_T SET "+
										"PROCESSEDOK='noLoc' WHERE DAINTERSECNO ='"+
										daIntersecNo+"' AND DADATE='"+daDate1+"'";
						statement.execute(SQLstatement);
					}*/
					
					rset4.close();
					pstmt.close();

			        Thread.sleep(Integer.parseInt(sleepTime));
			    }
//			    daDate="26-MAY-2005";
//			    if(calcFault){
//			    	
//			    	SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'DD-MON-YYYY'";
//		        	statement.executeUpdate(SQLstatement);
//	        	
//				    /*
//					 *	Count today new detector fault
//					 */
//				    PreparedStatement pstmt6 = connection.prepareStatement("SELECT COUNT(*),DAREGION "+
//									"FROM ITPT_FTP_DACREATE_TEMP_T WHERE DADATE ='"+daDate+"' "+
//									"AND NEWFAULT='Y' "+
//									"AND PROCESSEDOK NOT IN ('noLoc','noDL','locDis') "+
//									"GROUP BY DAREGION");
//					ResultSet rset6 = pstmt6.executeQuery();
//					
//					while(rset6.next()){
//						
//						SQLstatement = "DELETE FROM NEW_DETECT_FAULT "+
//									"WHERE DADATE='"+daDate+"' AND DAREGION='"+rset6.getString(2)+"'";
//						
//						statement.executeUpdate(SQLstatement);
//						
//						SQLstatement = "INSERT INTO NEW_DETECT_FAULT VALUES('"+
//								daDate+"','"+rset6.getString(1)+
//								"','"+rset6.getString(2)+"')";
//						
//						statement.executeUpdate(SQLstatement);
//					}
//				    rset6.close();
//				    pstmt6.close();
//				    
//				    /*
//					 *	Part 5.2 : Count rectified detector fault
//					 */
//					pstmt6 = connection.prepareStatement("SELECT COUNT(*),DAREGION "+
//									"FROM ITPT_FTP_DACREATE_TEMP_T WHERE DADATE ='"+daDate+"' "+
//									"AND NEWFAULT='R' "+
//									"AND PROCESSEDOK NOT IN ('noLoc','noDL','locDis') "+
//									"GROUP BY DAREGION");
//					rset6 = pstmt6.executeQuery();
//					
//					while(rset6.next()){
//						
//						SQLstatement = "DELETE FROM RECTIFY_DETECT_FAULT "+
//									"WHERE DADATE='"+daDate+"' "+
//									"AND DAREGION='"+rset6.getString(2)+"'";
//						
//						statement.executeUpdate(SQLstatement);
//						
//						SQLstatement = "INSERT INTO RECTIFY_DETECT_FAULT VALUES('"+
//								daDate+"','"+rset6.getString(1)+
//								"','"+rset6.getString(2)+"')";
//						
//						statement.executeUpdate(SQLstatement);
//						
//					}
//				 	rset6.close();
//				    pstmt6.close();
//				    
//				 	/*
//					 *	Part 5.3 : Count total detector fault found today
//					 */
//					pstmt6 = connection.prepareStatement("SELECT COUNT(*),DAREGION "+
//									"FROM ITPT_FTP_DACREATE_TEMP_T WHERE DADATE='"+daDate+"' "+
//									"AND NEWFAULT IN ('Y','N') "+
//									"AND PROCESSEDOK NOT IN ('noLoc','noDL','locDis') "+
//									"GROUP BY DAREGION");
//					rset6 = pstmt6.executeQuery();
//					
//					while(rset6.next()){
//						
//						SQLstatement = "DELETE FROM OUTSTANDING_DETECT_FAULT "+
//									"WHERE DADATE='"+daDate+"' "+
//									"AND DAREGION='"+rset6.getString(2)+"'";
//						
//						statement.executeUpdate(SQLstatement);
//						
//						SQLstatement = "INSERT INTO OUTSTANDING_DETECT_FAULT VALUES('"+
//								daDate+"','"+rset6.getString(1)+
//								"','"+rset6.getString(2)+"')";
//						
//						statement.executeUpdate(SQLstatement);
//						
//					}			 	
//				 	rset6.close();
//				    pstmt6.close();	
//			    }

			    //System.out.println("stop");
				/*
				 *	Close all connection
				 */
				rset1.close();
				pstmt.close();
				statement.close();
				connection.close();
				//Thread.sleep(10000);
			}
			catch(Exception e)
			{
		    	try
		    	{
		    		/*SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
					java.util.Date now = new java.util.Date();
					String dailylogDate=simpledateformat.format(now);
					FileWriter file2 = new FileWriter(dirLog+"LOAlarmOpenExceptionErrorLog"+dailylogDate+".txt",true);
					PrintWriter fileOutput = new PrintWriter(file2);
					System.out.println("(LOOPalarmOpenLoop) Exception "+e);
					fileOutput.println("(LOOPalarmOpenLoop) Date :"+new java.util.Date()+"Exception Error :"+e);
					fileOutput.println("(LOOPalarmOpenLoop) Intersec Num :"+daIntersecNo);
					fileOutput.println();
					fileOutput.close();*/
					
		    		System.out.println("(LOOPalarmOpenLoop) Exception "+e);
					logger.error("(LOOPalarmOpenLoop) Date :"+new java.util.Date()+"Exception Error :"+e);
					logger.error("(LOOPalarmOpenLoop) Intersec Num :"+daIntersecNo);

					String SQLstatement = "UPDATE ITPT_FTP_DACREATE_TEMP_T SET "+
								"PROCESSEDOK='error' WHERE DAINTERSECNO ='"+
								daIntersecNo+"' AND DADATE ='"+daDate+"'";
					
					if (connection == null || connection.isClosed())
					{
						String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
						connection = DriverManager.getConnection(url, DBusername, decDbPassword);
					}

					Statement statement = connection.createStatement();
					statement.execute(SQLstatement);
					statement.close();
					if (connection != null)
					connection.close();
				}
		    	/*catch(IOException ioe)
		    	{
					System.out.println("(LOOPalarmOpenLoop) IO Exception "+ioe);
					
				}*/// end catch (IOException ioe)
				catch(SQLException sqle)
				{
					System.out.println("(LOOPalarmOpenLoop) SQL Exception :"+sqle);
					logger.error("(LOOPalarmOpenLoop) SQL Exception :"+sqle);
				}
		    }
		    finally
		    {
		    	/*try{
		    		Thread.sleep(Integer.parseInt(sleepTime));
		    	}catch(InterruptedException x){
					System.out.println("(LOOPalarmOpenLoop) Interrupted Exception :"+x);
				}*/
		    	System.gc();
		    
		    }// end finally 
		    
//		}// end while(true) loop
		
	}// end public static void main(String []args)
	
	public static String addworkorder(String AlarmStartTimeString,
				String []DetectAlarmArray, String Remarks, String TSID,
				String []activeEQLoopArray, String Site,MXSession session, String daIntersecNo) throws Exception
	{
	//public static void main(String [] args){
		String Host = new String();
		String username = new String();
		//String password = new String();
		String ReptType = new String();
		String encPassword = new String();
		String decPassword = new String();
		String dirLog= new String();

		try{
			/*
	         *	Get the time interval of each message from 
	         *	properties file in umh.properties
	         */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
			Host = pt.getProperty("PTY_INT_HOST");
			username = pt.getProperty("PTY_INT_USERNAMETL");
			//password = pt.getProperty("PTY_INT_LOGIN");
			System.out.println("Host :"+Host);
			encPassword = pt.getProperty("PTY_ENCMAXIMOLOGINTL");
			System.out.println("Host :"+Host);
			
			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
			dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}
		catch(IOException ioe)
		{
			System.out.println("IO Exception :"+ioe);
			logger.error("IO Exception :"+ioe);
		}
		
		//username="usr_int_tl";
		//decPassword="usr_int_tl";
		String wonum = new String();
		try
		{
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter file2 = new FileWriter(dirLog+"CREATEWOLOOP"+dailylogDate+".txt",true);
			PrintWriter fileOutput = new PrintWriter(file2);
		
//			if(!session.isConnected()){
				session.setHost(Host);
		        session.setUserName(username);
		        session.setPassword(decPassword);
		        session.setSite(Site);
		        session.connect();
		        String s2 = session.getURLAsString();
		        System.out.println(s2);	
//			}

	        System.out.println("adding work order site id : " +Site);
			java.util.Date date1 = new java.util.Date();

			/*
			 *	Create Parent Work Order
			 */
			WOSetRemote mbosetremote = (WOSetRemote)session.getMboSet("WORKORDER");

			WORemote mboremote = (WORemote) mbosetremote.add();
			mboremote.setValue("WO9","TSDWO");
			mboremote.setValue("WOJP1","TSDWO");
			mboremote.setValue("LOC_TYP","JUNCTION");
			mboremote.setValue("INTERSEC_NUM",daIntersecNo);
			mboremote.setValue("LOCATION",TSID);
			mboremote.setValue("REPT_FAILURECODE","LOOP"); // Reported Failure Class
			mboremote.setValue("REPT_PROBLEMCODE","FAULTY");
			mboremote.setValue("FAILURECODE","LOOP");
			mboremote.setValue("IS_CHARGEABLE","N");
			mboremote.setValue("DESCRIPTION", Remarks);
			mboremote.setValue("FAILDATE",AlarmStartTimeString);
			mboremote.setValue("FAULT_DETECT_DT",AlarmStartTimeString);
			mboremote.setValue("WORKTYPE","CM");
			mboremote.setValue("ENV_COND","OTHERS");
			mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
			mboremote.setValue("HAS_FW_WO", "N", 11L);
			//mboremote.setValue("PHONE","91192150");
			//mboremote.setValue("NOTIFY_DT",date1);
			//mboremote.setValue("CONTRACT","INIT1");

			wonum = mboremote.getString("WONUM");
			System.out.println("Parent WO :"+wonum);
			fileOutput.println("Work Order ID:"+wonum);
			fileOutput.flush();
			mbosetremote.save();

			/*
			 *	Create Child Work Order
			 */
	        int x = 10;
			for(int i=0;i<activeEQLoopArray.length;i++)
			{
	            System.out.println(activeEQLoopArray[i]);
	            mboremote = (WORemote) mbosetremote.add();
	            mboremote.setValue("wo9", "TSDWO");
	            mboremote.setValue("WOJP1","TSDWO");
	            mboremote.setValue("PARENT",wonum);
	            mboremote.setValue("TASKID", x, 11L);
	            mboremote.setValue("RECTIFY_STATUS", "N");
	            mboremote.setValue("LOOPS_FAULTY", "Y");
	            mboremote.setValue("IsTask", true, 11L);
	            mboremote.setValue("LOC_TYP","JUNCTION");
	            mboremote.setValue("INTERSEC_NUM",daIntersecNo);
	            mboremote.setValue("LOCATION",TSID);
	            mboremote.setValue("EQPT_TYP", "DETECTOR LOOP");
	            mboremote.setValue("REPT_FAILURECODE","LOOP"); // Reported Failure Class
	            mboremote.setValue("REPT_PROBLEMCODE","FAULTY");
	            mboremote.setValue("FAILURECODE","LOOP");
	            mboremote.setValue("EQNUM",activeEQLoopArray[i]);
	            mboremote.setValue("FAILDATE",AlarmStartTimeString);
	            mboremote.setValue("FAULT_DETECT_DT",AlarmStartTimeString);
	            mboremote.setValue("IS_CHARGEABLE","N");
	            mboremote.setValue("WORKTYPE","CM");
	            mboremote.setValue("ENV_COND","OTHERS");
	            mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
				mboremote.setValue("HAS_FW_WO", "N", 11L);
	            //mboremote.setValue("CONTRACT","INIT1");

	            String taskwonum = mboremote.getString("WONUM");
	            System.out.println("Child WO :"+taskwonum);
	            fileOutput.println("Task Work Order ID:"+taskwonum);
				fileOutput.flush();
	            mbosetremote.save();
	            x = x + 10;
			}
			
			/*
			 *	Change Status
			 */
			mbosetremote.setWhere("wonum='"+wonum+"'");
			mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.changeStatus("APPR",session.getDate(),"AUTO APPR");
			mbosetremote.save();

			/*
			 *	Initiate Workflow
			 */
			mbosetremote.setWhere("wonum='"+wonum+"'");
			mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.initiateWorkflow("");
			mbosetremote.save();

			/*
			 *	Output the Work ORder ID to file.
			 */

			fileOutput.close();
			System.out.println(wonum);
			return wonum;
		}
		catch(MXSystemException mxse)
		{
			System.out.println("MXSystemException "+mxse );
			logger.error("MXSystemException "+mxse );
			//session.disconnect();
			return "NOTUPD";
		}
	}
}// end GLIDEalarmOpenLoop class
 