/*
 *
 *	Filename: PBalarmOpenLoop.java
 *
 */
 
import java.sql.*;
import java.text.*;
import java.util.*;
import java.io.*;

import org.apache.log4j.Logger;

import psdi.app.workorder.*;
import psdi.util.*;

public class PBalarmOpenLoop extends Thread
{	
	/*
	 *
	 *	@Author		Thien Thau Huang
	 *	@Date		28 Jan 2009
	 *
	 *	@Delivery Tag $Tag:  $
	 * 	@CVS $Revision: 1.3 $
 	 *	@Date Modified $Date: 2009/02/25 08:39:55 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: PBalarmOpenLoop.java,v $
 	 *	@Revision History Revision 1.3  2009/02/25 08:39:55  thauhuang
 	 *	@Revision History athau20090225 : check if the PB is enabled. Only to create PB fault which is enabled.
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2009/02/10 03:47:00  thauhuang
 	 *	@Revision History athau20090209 : change eqnum format to <location id>_PED_<PB No>
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2009/02/06 04:01:12  thauhuang
 	 *	@Revision History athau20090206 :  CRF No : 013/10/2008 : Added creation of Push Button fault
 	 *	@Revision History
	 *
	 */

	// Log4J Logger
	private static final Logger logger = Logger.getLogger(PBalarmOpenLoop.class);

//	public static void main(String []args){
//	public void run(){
	public static void PBAlarmOpen()
	{
		Connection connection = null;
 		String sleepTime = "1000";
 		
 		String serverName = "";
 		String portNumber = "";
 		String sid = "";
 		String DBusername = "";
// 		String DBpassword=new String();
		String daDate = "";
 		String daIntersecNo = "";
 		String encDbPassword = "";
		String decDbPassword = "";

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
			logger.error("(PBalarmOpenLoop) IO Exception :"+ioe);
			System.out.println("(PBalarmOpenLoop) IO Exception :"+ioe);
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

	        	/*
		         *	Get System Date/Time
		         */
		        PreparedStatement pstmt = connection.prepareStatement("SELECT TO_CHAR(sysdate,'YYYY-MM-DD HH24:MI:SS') FROM DUAL");

		        ResultSet rset1 = pstmt.executeQuery();
		        rset1.next();
		        String datetime = rset1.getString(1);
		        //System.out.println("(PBalarmOpenLoop) Date/Time Message Received :"+datetime);

			    pstmt = connection.prepareStatement("SELECT PBINTERSECNO,PBDATE "+
			    				"FROM ITPT_FTP_PBCREATE_TEMP_T "+
			    				"WHERE PROCESSEDOK ='false' "+
			    				"GROUP BY PBINTERSECNO,PBDATE");			    

			    rset1=pstmt.executeQuery();

			    boolean calcFault = rset1.next();
				String daTime = "";
				String daRegion = "";
				String daDate1 = "";
				String AlarmStartTimeString = "";
				String Remarks = "";
				String TSID = "";
				String loc_disabled = "";
				String loc_has_dl = "";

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

						System.out.println("(PBalarmOpenLoop) Traffic Light ID :"+TSID);
						logger.info("(PBalarmOpenLoop) Traffic Light ID :"+TSID);

					    pstmt = connection.prepareStatement("SELECT DISTINCT PUSHBUTTON,PBDATE,PBTIME,PBREGION,PBINTERSECNO "+
				        	"FROM ITPT_FTP_PBCREATE_TEMP_T WHERE PROCESSEDOK='false' "+
				        	"AND PBINTERSECNO ='"+daIntersecNo+"' AND PBDATE ='"+daDate1+"'");

				        ResultSet rset3 = pstmt.executeQuery();
				        System.out.println("(PBalarmOpenLoop) Intersec Num "+daIntersecNo);
				        String detectorAlarmAll = new String();

						while(rset3.next())
						{
							daDate = rset3.getString("PBDATE");
							daTime = rset3.getString("PBTIME");
							daRegion = rset3.getString("PBREGION");
							//faultcount = rset3.getString("FAULTCOUNT");

							String dateTime = daDate.concat(" ").concat(daTime);
							//System.out.println(dateTime);					
							long AlarmStartTime = sdf.parse(dateTime).getTime();
							java.util.Date AlarmStartTimeD = new java.util.Date(AlarmStartTime);
							AlarmStartTimeString = sdf1.format(AlarmStartTimeD);

							System.out.println("(PBalarmOpenLoop) Alarm Start Time "+AlarmStartTimeString);

							String detectorAlarm = rset3.getString("PUSHBUTTON");
							detectorAlarmAll = detectorAlarmAll.concat(detectorAlarm).concat(",");
						}
						rset3.close();
				        rset3 = null;
				        pstmt.close();

				        // Check if the location disabled / no location defined / new region
				        // TO DO : do checking 02/02/2009

						if(loc_disabled.equalsIgnoreCase("N") )
						{
							System.out.println("(PBalarmOpenLoop) Push Button :"+detectorAlarmAll);
							logger.info("(PBalarmOpenLoop) Push Button :"+detectorAlarmAll);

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
								System.out.println("(PBalarmOpenLoop) PB : "+detectorAlarm);

								detAlarmArray[i]=detectorAlarm;
								detAlarmEqNumArray[i] =  TSID + "_PED_" + detectorAlarm;
								System.out.println("(PBalarmOpenLoop) PbAlarm "+detAlarmArray[i]);
								System.out.println("(PBalarmOpenLoop) EqNum "+detAlarmEqNumArray[i]);
								i++;
							}

							/*
							 *	Check the detector Alarm is active using each Equipment number
							 *	in detAlarmEqNumArray from MAXIMO.EQUIPMENT table
							 *
							 */
							String inactiveLoop = ""; // will be put in the Long Description for newly found loop
							String activeLoop = "";  // will be use to create work order
							String inactiveEQLoop = "";
							String activeEQLoop = "";

							for(i=0;i<detAlarmEqNumArray.length;i++)
							{
								pstmt = connection.prepareStatement("SELECT DISABLED  "+
											"FROM MAXIMO.EQUIPMENT "+
											"WHERE EQNUM='"+detAlarmEqNumArray[i]+"' AND SITEID='TLS' AND EQPT_TYP='PUSHBUTTON'");
								System.out.println("(PBalarmOpenLoop) SELECT DISABLED  "+
											"FROM MAXIMO.EQUIPMENT "+
											"WHERE EQNUM='"+detAlarmEqNumArray[i]+"' AND SITEID='TLS' AND EQPT_TYP='PUSHBUTTON'");
								rset4 = pstmt.executeQuery();
								rset4.next();
								String activeIndicator = rset4.getString(1);

								if("Y".equalsIgnoreCase(activeIndicator))
								{
									System.out.println("(PBalarmOpenLoop) "+detAlarmEqNumArray[i]+" Not Active");
									inactiveEQLoop = inactiveEQLoop.concat(detAlarmEqNumArray[i]).concat(",");
									inactiveLoop = inactiveLoop.concat(detAlarmArray[i]).concat(",");
								
								}
								else if("N".equalsIgnoreCase(activeIndicator))
								{
									System.out.println("(PBalarmOpenLoop) "+detAlarmEqNumArray[i]+" Active");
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
							System.out.println("(PBalarmOpenLoop) Create Work Order...");
							System.out.println("(PBalarmOpenLoop) Active PB :"+activeLoop);
							System.out.println("(PBalarmOpenLoop) Inactive PB :"+inactiveLoop);

							Remarks ="Faulty PB : PED "+activeLoop+", "+
									 "New PB : "+inactiveLoop;
							//System.out.println(Remarks);
							Site = "TLS";

							StringTokenizer st1 = new StringTokenizer(activeEQLoop,",");
							int countEQActiveLoop = st1.countTokens();
							String [] activeEQLoopArray = new String[countEQActiveLoop];
							i =0;
							while(st1.hasMoreTokens())
							{
								activeEQLoopArray[i]=st1.nextToken();
								i++;
							}

							String WoID = addworkorder( AlarmStartTimeString, detAlarmArray,
								Remarks, TSID,activeEQLoopArray,Site,session,daIntersecNo,daDate1,connection);

							session.disconnect();

							if(!"NOTUPD".equalsIgnoreCase(WoID))
							{
								SQLstatement = "UPDATE ITPT_FTP_PBCREATE_TEMP_T SET "+
											"PROCESSEDOK='true',WOID='"+WoID+"' WHERE PBINTERSECNO ='"+
											daIntersecNo+"' AND PBDATE ='"+daDate+"'";
								statement.execute(SQLstatement);
							}
						}// end if location has dl and not disabled
						else
						{
							SQLstatement = "UPDATE ITPT_FTP_PBCREATE_TEMP_T SET "+
											"PROCESSEDOK='locdis' WHERE PBINTERSECNO ='"+
											daIntersecNo+"' AND PBDATE ='"+daDate+"'";
							statement.execute(SQLstatement);
						}
					}// end if(rset4.close())
					else
					{
						SQLstatement = "UPDATE ITPT_FTP_PBCREATE_TEMP_T SET "+
											"PROCESSEDOK='noloc' WHERE PBINTERSECNO ='"+
											daIntersecNo+"' AND PBDATE ='"+daDate1+"'";
						statement.execute(SQLstatement);
					}
					rset4.close();
					pstmt.close();

			        Thread.sleep(Integer.parseInt(sleepTime));
			    }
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
					FileWriter file2 = new FileWriter(dirLog+"PBAlarmOpenExceptionErrorLog"+dailylogDate+".txt",true);
					PrintWriter fileOutput = new PrintWriter(file2);
					System.out.println("(PBalarmOpenLoop) Exception "+e);
					fileOutput.println("(PBalarmOpenLoop) Date :"+new java.util.Date()+"Exception Error :"+e);
					fileOutput.println("(PBalarmOpenLoop) Intersec Num :"+daIntersecNo);
					fileOutput.println();
					fileOutput.close();*/

		    		logger.error("(PBalarmOpenLoop) Exception "+e);
		    		logger.error("(PBalarmOpenLoop) Date :"+new java.util.Date()+"Exception Error :"+e);
		    		logger.error("(PBalarmOpenLoop) Intersec Num :"+daIntersecNo);

					String SQLstatement = "UPDATE ITPT_FTP_PBCREATE_TEMP_T SET "+
								"PROCESSEDOK='error' WHERE PBINTERSECNO ='"+
								daIntersecNo+"' AND PBDATE ='"+daDate+"'";
					Statement statement = connection.createStatement();
					statement.execute(SQLstatement);
					statement.close();
					connection.close();
								
				}
		    	/*catch(IOException ioe)
				{
					System.out.println("(PBalarmOpenLoop) IO Exception "+ioe);
				}// end catch (IOException ioe)*/
				catch(SQLException sqle)
				{
					System.out.println("(PBalarmOpenLoop) SQL Exception :"+sqle);
					logger.error("(PBalarmOpenLoop) SQL Exception :"+sqle);
				}
		    }
		    finally
		    {
		    	/*try{
		    		Thread.sleep(Integer.parseInt(sleepTime));
		    	}catch(InterruptedException x){
					System.out.println("(PBalarmOpenLoop) Interrupted Exception :"+x);
				}*/
		    	System.gc();
		    }// end finally 
		    //}// end while(true) loop
	}// end public static void main(String []args)
	
	public static String addworkorder(String AlarmStartTimeString,
				String []DetectAlarmArray, String Remarks, String TSID,
				String []activeEQLoopArray, String Site,MXSession session, String daIntersecNo,
				String daDate, Connection conn) throws Exception
	{
	//public static void main(String [] args){
		String Host = "";
		String username = "";
		//String password = new String();
		String ReptType = "GLIDE(PB)";
		String encPassword = "";
		String decPassword = "";
		String dirLog= "";
		String isIntermittent = "N";
		int tempint = 0;
		String tempStr = "";
		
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
			logger.error("IO Exception :"+ioe);
			System.out.println("IO Exception :"+ioe);
		}

		//username="usr_int_tl";
		//decPassword="usr_int_tl";
		String wonum = new String();
		try
		{
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			//FileWriter file2 = new FileWriter(dirLog+"CREATEWOPB"+dailylogDate+".txt",true);
			//PrintWriter fileOutput = new PrintWriter(file2);

			//if(!session.isConnected()){
				session.setHost(Host);
		        session.setUserName(username);
		        session.setPassword(decPassword);
		        session.setSite(Site);
		        session.connect();
		        String s2 = session.getURLAsString();
		        System.out.println(s2);	
		    //}

	        System.out.println(Site);
			java.util.Date date1 = new java.util.Date();

			/*
			 *	Create Parent Work Order
			 */
			WOSetRemote mbosetremote = (WOSetRemote)session.getMboSet("WORKORDER");

			WORemote mboremote = (WORemote) mbosetremote.add();
			mboremote.setValue("WO9","TSTWO");
			mboremote.setValue("WOJP1","TSTWO");
			mboremote.setValue("LOC_TYP","JUNCTION");
			mboremote.setValue("INTERSEC_NUM",daIntersecNo);
			mboremote.setValue("LOCATION",TSID);
			mboremote.setValue("REPT_FAILURECODE","PB(GLIDE)"); // Reported Failure Class
			mboremote.setValue("REPT_PROBLEMCODE","GS/BPB/PDEMAND");
			mboremote.setValue("FAILURECODE","PB(GLIDE)");
			mboremote.setValue("IS_CHARGEABLE","N");
			mboremote.setValue("DESCRIPTION", Remarks);
			mboremote.setValue("FAILDATE",AlarmStartTimeString);
			mboremote.setValue("FAULT_DETECT_DT",AlarmStartTimeString);
			mboremote.setValue("WORKTYPE","CM");
			mboremote.setValue("ENV_COND","OTHERS");
			mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
			mboremote.setValue("HAS_FW_WO", "N", 11L);
			mboremote.setValue("REPT_TYPE",ReptType);
			mboremote.setValue("IS_INTERMITTENT","N");

			wonum = mboremote.getString("WONUM");
			System.out.println("Parent WO :"+wonum);
			logger.info("Work Order ID:"+wonum);
			//fileOutput.println("Work Order ID:"+wonum);
			//fileOutput.flush();
			mbosetremote.save();

			/*
			 *	Create Child Work Order
			 */
	        int x = 10;
			for(int i=0;i<activeEQLoopArray.length;i++)
			{
				StringTokenizer st1 = new StringTokenizer(activeEQLoopArray[i],"_");
				st1.nextToken();
				st1.nextToken();
				tempStr = st1.nextToken();
				tempint = Integer.parseInt(tempStr);

				String stmt = "SELECT DISTINCT ISINTERMITTENT "+
				        	"FROM ITPT_FTP_PBCREATE_TEMP_T WHERE PROCESSEDOK='false' "+
				        	"AND PBINTERSECNO ='"+daIntersecNo+"' AND PBDATE ='"+daDate+"' AND PUSHBUTTON='"+tempint+"'";

	            System.out.println(stmt);

				PreparedStatement pstmt = conn.prepareStatement(stmt);

		        ResultSet rset1 = pstmt.executeQuery();
		        while(rset1.next())
		        {
		        	isIntermittent = rset1.getString("ISINTERMITTENT");
	            	System.out.println("Creating child wo : adaDate : "+daDate +  " : daIntersecNo : "+daIntersecNo + " : isIntermittent : "+isIntermittent);
		        }

		        rset1.close();
		        rset1 = null;
		        pstmt.close();
		        pstmt = null;

	            System.out.println(activeEQLoopArray[i]);
	            logger.info("activeEQLoopArray["+i+"] = "+ activeEQLoopArray[i]);
	            mboremote = (WORemote) mbosetremote.add();
	            mboremote.setValue("wo9", "TSTWO");
	            mboremote.setValue("WOJP1","TSTWO");
	            mboremote.setValue("PARENT",wonum);
	            mboremote.setValue("TASKID", x, 11L);
	            mboremote.setValue("RECTIFY_STATUS", "N");
	            mboremote.setValue("LOOPS_FAULTY", "N");
	            mboremote.setValue("IsTask", true, 11L);
	            mboremote.setValue("LOC_TYP","JUNCTION");
	            mboremote.setValue("INTERSEC_NUM",daIntersecNo);
	            mboremote.setValue("LOCATION",TSID);
	            mboremote.setValue("EQPT_TYP", "PUSHBUTTON");
	            mboremote.setValue("REPT_FAILURECODE","PB(GLIDE)"); // Reported Failure Class
	            mboremote.setValue("REPT_PROBLEMCODE","GS/BPB/PDEMAND");
	            mboremote.setValue("FAILURECODE","PB(GLIDE)");
	            mboremote.setValue("EQNUM",activeEQLoopArray[i]);
	            mboremote.setValue("FAILDATE",AlarmStartTimeString);
	            mboremote.setValue("FAULT_DETECT_DT",AlarmStartTimeString);
	            mboremote.setValue("IS_CHARGEABLE","N");
	            mboremote.setValue("WORKTYPE","CM");
	            mboremote.setValue("ENV_COND","OTHERS");
	            mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
				mboremote.setValue("HAS_FW_WO", "N", 11L);
				mboremote.setValue("REPT_TYPE",ReptType);
				mboremote.setValue("IS_INTERMITTENT",isIntermittent);
				mboremote.setValue("RMK_MT","Faulty PB : PED "+tempStr);

				//mboremote.setValue("CONTRACT","INIT1");

	            String taskwonum = mboremote.getString("WONUM");
	            System.out.println("Child WO :"+taskwonum);
	            logger.info("Task Work Order ID:"+taskwonum);
	            //fileOutput.println("Task Work Order ID:"+taskwonum);
				//fileOutput.flush();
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
			
			//fileOutput.close();
			System.out.println("WONUM = "+ wonum);
			logger.info("WONUM = "+ wonum);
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
}// end PBalarmOpenLoop class
 