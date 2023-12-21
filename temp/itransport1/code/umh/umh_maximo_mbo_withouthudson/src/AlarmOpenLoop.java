/*
 *
 *	Filename: AlarmOpenLoop.java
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
import psdi.util.MXApplicationException;
import psdi.util.MXSession;
import psdi.util.MXSystemException;

public class AlarmOpenLoop extends Thread
{	
 	/*
 	 *	This is a forever loop function to check for any Work Order to be created
 	 *	for TrafficScan, FCT and J-Eyes alarm.
 	 *
 	 *	@Author				Thien Thau Huang
 	 *	@Date Created		15 Sep 2005
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_21 $
 	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2007/01/03 06:32:25 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: AlarmOpenLoop.java,v $
 	 *	@Revision History Revision 1.4  2007/01/03 06:32:25  thauhuang
 	 *	@Revision History athau20070103 : ECR_TS_002
 	 *	@Revision History Add condition WOSTATUS != JOBDONE to duplication check
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2006/03/23 07:49:45  thauhuang
 	 *	@Revision History athau20060323 : check is the all the variable with type date/time if null or empty string, wil be ignore from being parsed from string to date/time format
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2006/03/08 07:32:49  thauhuang
 	 *	@Revision History athau20060308 : set all the null value to empty string and modified all the datetime string format to date format
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2005/09/21 08:05:52  thauhuang
 	 *	@Revision History athau20050921 : add new class for phase 2. process alarm open
 	 *	@Revision History
 	 */
	private static int AlarmOpenSeqNo;
	
	private static Connection connection = null;
	private static String serverName = new String();
	private static String portNumber = new String();
	private static String sid = new String();
	private static String DBusername = new String();
	//String DBpassword=new String();
	private static String encDbPassword = new String();
	private static String decDbPassword = new String();
	//private static String dirLog = new String();
 	
	private static String Host = new String();
	private static String username = new String();
	private static String encPassword = new String();
	private static String decPassword = new String();
	
	private static String alarmOpenDuplicateHours = new String();

	private static String sleepTime = "1000";

	// Log4J Logger
	private static final Logger logger = Logger.getLogger(AlarmOpenLoop.class);
	
// 	public static void main(String []args){
//	public void run(){ 
	public static void AlarmOpen()
	{
 		String Site = new String();
 		String eqpt_typ=new String();
 		String location = new String();
 		String loc_typ = new String();
 		//long StartTime = System.currentTimeMillis();
 		
 		String ReptType=new String();
 		String wo2 = new String();

		GetPropertyFile();

//		while(true){

 			try
 			{
 				boolean addWO=false;
		    	/*	
				 *	Load the JDBC driver
				 */
			    String driverName = "oracle.jdbc.driver.OracleDriver";
			    Class.forName(driverName);

		        /*	
		         *	Create a connection to the ALARMOPEN_TEMP_T table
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

		        String datetime = "";
		        if (rset1.next())
		        {
		        	datetime = rset1.getString(1);
		        }
		        if (pstmt != null)
		        	pstmt.close();
		        if (rset1 != null)
		        	rset1.close();

				SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

				System.out.println("(AlarmOpen) Start fetch from database ; "+new java.util.Date()  );
				logger.debug("(AlarmOpen) Start fetch from database ; "+new java.util.Date());

		        pstmt = connection.prepareStatement("SELECT * "+
		        	"FROM ITPT_ALARMOPEN_TEMP_T WHERE PROCESSEDOK='false' ORDER BY LOGDATETIME");

		        ResultSet rset3 = pstmt.executeQuery();

				while(rset3.next())
				{
					AlarmOpenSeqNo = rset3.getInt(19);
					String originStr = rset3.getString(8);

					String Asset_Code = rset3.getString(2).toUpperCase();
					
					/*
					 *	Get SITEID for each Equipment
					 */
					String sql1 = "SELECT SITEID,EQPT_TYP,LOCATION FROM MAXIMO.EQUIPMENT WHERE EQNUM ='"+Asset_Code+"'";
					if (originStr != null && originStr.trim().length() > 0 && 
						Integer.parseInt(originStr) >= 7 && Integer.parseInt(originStr) <= 11)
					{
						int origin = Integer.parseInt(originStr);
						if (origin == 7 || origin == 8)
						{
							sql1 = sql1 + " AND SITEID = 'EA'";
						}
						else if (origin == 9 || origin == 10)
						{
							sql1 = sql1 + " AND SITEID = 'PGS'";
						}
						else 
						{
							sql1 = sql1 + " AND SITEID = 'ITPT'";
						}
					}
					PreparedStatement pstmt7 = connection.prepareStatement(sql1);

					ResultSet rset7 = pstmt7.executeQuery();

					if(rset7.next()) {
						Site = rset7.getString(1);
					}

					if(rset7 != null)
						rset7.close();
					if (pstmt7 != null)
						pstmt7.close();

					String Reported_Failure_Class= rset3.getString(4);
					if(Reported_Failure_Class!=null && !Reported_Failure_Class.equalsIgnoreCase("null") &&!Reported_Failure_Class.equalsIgnoreCase("")){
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

					if(rset6 != null)
						rset6.close();
					if (pstmt6 != null)
						pstmt6.close();
					
					String Reported_Problem_Code= rset3.getString(3);
					String RptProblemCodeUMH = new String();
					if(Reported_Problem_Code!=null && !Reported_Problem_Code.equalsIgnoreCase("null") &&!Reported_Problem_Code.equalsIgnoreCase(""))
					{
						Reported_Problem_Code = Reported_Problem_Code.toUpperCase();
						pstmt6 = connection.prepareStatement("SELECT FAILURECODE "+
								"FROM MAXIMO.FAILURELIST "+
								"WHERE PARENT ='"+FailureList+"' AND FC_TO_ITPT='"+Reported_Problem_Code+"' AND SITEID='"+Site+"'");
						rset6 = pstmt6.executeQuery();
						if(rset6.next())
						{
							RptProblemCodeUMH = rset6.getString(1);
						}
						else
						{
							logger.warn("(AlarmOpenLoop) Problem code "+Reported_Problem_Code+" couldn't be found.");
						}
					}

					if(rset6 != null)
						rset6.close();
					if (pstmt6 != null)
						pstmt6.close();
					
					String Alarm_ID= rset3.getString(5);
					String WO_Description= rset3.getString(6);
					String Reported_By= rset3.getString(7);
					if(Reported_By!=null && !Reported_By.equalsIgnoreCase("null") &&!Reported_By.equalsIgnoreCase(""))
					{
						Reported_By=Reported_By.toUpperCase();
					}
					else
					{
						Reported_By="";
					}

					short Origin= rset3.getShort(8);

					ReptType = LookUpVar("ORIGIN",Short.toString(Origin));

					String Confirm_Flag= rset3.getString(9);
					
					long ReportTime = sdf1.parse(rset3.getString(10)).getTime();
					String ReportTimeString = formatDateTime(ReportTime,sdf1);

					long AlarmStartTime = sdf1.parse(rset3.getString(11)).getTime();
					String AlarmStartTimeString = formatDateTime(AlarmStartTime,sdf1);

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

					String CallerTimeDBS = rset3.getString(17);
					String CallerTimeString = new String();
					if(CallerTimeDBS!=null && !CallerTimeDBS.equalsIgnoreCase("null") )
					{
						long CallerTime = sdf1.parse(CallerTimeDBS).getTime();
						CallerTimeString = formatDateTime(CallerTime,sdf1);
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

					if(Confirm_Flag.equalsIgnoreCase("true"))
					{
						/*
						 *	Create Work Order
						 */

						boolean retrybool=false;
						int retry=0;
						while(!retrybool && retry < 2)
						{
							MXSession session = MXSession.getSession();
							try
							{

								addWO = addworkorder(Asset_Code, Reported_Failure_Class,
											RptProblemCodeUMH, Alarm_ID, WO_Description,
											Reported_By, Origin, ReportTimeString, 
											AlarmStartTimeString, Priority, Remarks,
											Caller_Name, CallerTimeString, Caller_Contact_No,
											CSO_Name,Site,eqpt_typ,location,loc_typ,
											AlarmOpenSeqNo,session,ReptType,wo2);
				
								retrybool=true;	
							}
							catch(MXApplicationException mxe)
							{
								//System.out.println("(AlarmOpenLoop) new 1 add wo MXApplicationException :"+mxe);
								logger.error("(AlarmOpenLoop) new 1 add wo MXApplicationException :"+mxe);
								retry++;
								//System.out.println("(AlarmOpenLoop) new 2 add wo MXApplicationException :"+mxe);
								logger.error("(AlarmOpenLoop) new 2 add wo MXApplicationException :"+mxe);
							}

							if(retry>1)
							{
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
									//System.out.println("(AlarmOpen) InterruptedException"+ie );
									logger.error("(AlarmOpen) InterruptedException"	+ ie);
								}	
							}
						}
					}
					else if(Confirm_Flag.equalsIgnoreCase("false"))
					{
						/*
						 *	Check for duplication
						 *	Condition for duplication check :
						 *	Same Asset_Code, Reported_Failure_Class and 
						 *	Status not in WAPPR, COMP,CLOSE,CAN
						 *	Set dupFlag to true/false
						 */ 
						String sql = "";
						if(!"TSCAN".equalsIgnoreCase(Site))
						{
							sql = "SELECT WONUM FROM MAXIMO.WORKORDER "+
											"WHERE EQNUM LIKE '"+Asset_Code+"' AND "+
											"PARENT IS NOT NULL AND "+
											"REPT_FAILURECODE LIKE '"+Reported_Failure_Class+"' AND "+
											"WORKTYPE LIKE 'CM' AND "+
											"SITEID LIKE '"+Site+"' AND "+
											"STATUS NOT IN ('WAPPR','COMP','CLOSE','CAN')";
						}
						else if("TSCAN".equalsIgnoreCase(Site))
						{
							sql = "SELECT W1.WONUM, W1.FAULT_DETECT_DT FROM MAXIMO.WORKORDER W1 "+
											"WHERE W1.EQNUM LIKE '"+Asset_Code+"' AND "+
											"W1.PARENT IS NOT NULL AND "+
											"W1.REPT_FAILURECODE LIKE '"+Reported_Failure_Class+"' AND "+
											"W1.WORKTYPE LIKE 'CM' AND "+
											"W1.SITEID LIKE '"+Site+"' AND "+
											"W1.STATUS NOT IN ('WAPPR','COMP','CLOSE','CAN','JOBDONE') " +
											"AND W1.FAULT_DETECT_DT = ( "+
											"  SELECT MAX(FAULT_DETECT_DT) FROM MAXIMO.WORKORDER "+
											"  WHERE WORKTYPE = W1.WORKTYPE "+
										    "  AND SITEID = W1.SITEID "+
											"  AND REPT_FAILURECODE = W1.REPT_FAILURECODE "+
											"  AND STATUS = W1.STATUS "+
											") ";
						}

						pstmt = connection.prepareStatement(sql);						

						ResultSet rset = pstmt.executeQuery();
						dupFlag = rset.next();

						if(dupFlag && "TSCAN".equalsIgnoreCase(Site))
						{
							String faultDetectDateStr = rset.getString(2);
							if (faultDetectDateStr != null && faultDetectDateStr.trim().length() > 0)
							{
								long faultDetectDate = sdf1.parse(faultDetectDateStr).getTime();
								double duplicateHours = 3.0;
								if (alarmOpenDuplicateHours != null && alarmOpenDuplicateHours.trim().length() > 0)
						 		{
									duplicateHours = Double.parseDouble(alarmOpenDuplicateHours) * 1.0;
						 		}
								double diffHours = (AlarmStartTime - faultDetectDate) / ( 60.0 * 60.0 * 1000.0 );
								logger.debug("diffHours = "+ diffHours);
								if (diffHours <= duplicateHours)
								{
									logger.debug("Alarm is duplicated and is within "+new Double(duplicateHours).intValue()+" hours.");
								}
								else
								{
									logger.debug("Alarm is duplicated and is more than "+new Double(duplicateHours).intValue()+" hours.");
									dupFlag = false;
								}
							}
						}

						if (rset != null)
							rset.close();
						if (pstmt != null)
							pstmt.close();
						/*
						 *	If rset.next() return false, then no duplicate (dupFlag = false)
						 *	If rset.next() return true, then duplicate (dupFlag=true)
						 */

						if(dupFlag == true )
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
							//System.out.println("dupFlag ="+dupFlag);
							logger.debug("dupFlag ="+dupFlag);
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
								WOlist[i] = rset.getString(1);

								if(!Site.equalsIgnoreCase("TSCAN"))
								{
									logger.info("(AlarmOpenLoop) Not TSCAN DUPLICATE ALARM LIST:"+WOlist[i]);
									logger.info("(AlarmOpenLoop) Asset_Code:"+Asset_Code);
									logger.info("(AlarmOpenLoop) Reported_Failure_Class:"+Reported_Failure_Class);
									logger.info("(AlarmOpenLoop) Reported_Problem_Code:"+Reported_Problem_Code);
									logger.info("(AlarmOpenLoop) Alarm_ID:"+Alarm_ID);

									SQLstatement = "INSERT INTO UMH_DUP_ALARM_LIST_TEMP_T VALUES('"+ datetime+"','"+
											Asset_Code+"','"+Reported_Problem_Code+"','"+
											Reported_Failure_Class+"','"+Alarm_ID+"','"+WO_Description+"','"+
											Reported_By+"','"+Origin+"','"+Confirm_Flag+"','"+
											ReportTimeString +"','"+AlarmStartTimeString+"','"+Priority+"','"+
											Remarks+"','"+Caller_Name+"','"+
											Caller_Contact_No+"','"+CallerTimeString+"','"+CSO_Name+"','"+
											WOlist[i]+"','false','"+seqNo+"')";
									stmt.executeUpdate(SQLstatement);	
								}
								else if(Site.equalsIgnoreCase("TSCAN"))
								{
									/*
									 *	If Traffic Scan alarms is duplicated, it will output
									 *	to a file on daily basis.
									 */
									/*
									SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
									java.util.Date now = new java.util.Date();
									String dailylogDate=simpledateformat.format(now);
									FileWriter file2 = new FileWriter(dirLog+"TSCANDUPLICATE"+dailylogDate+".txt",true);
									PrintWriter fileOutput = new PrintWriter(file2);
									System.out.println("(AlarmOpenLoop) TSCAN DUPLICATE ALARM LIST:"+WOlist[i]);
									fileOutput.println("(AlarmOpenLoop) Date :"+new java.util.Date()+"");
									fileOutput.println("(AlarmOpenLoop) TSCAN DUPLICATE ALARM LIST:"+WOlist[i]);
									fileOutput.println("(AlarmOpenLoop) Asset_Code:"+Asset_Code);
									fileOutput.println("(AlarmOpenLoop) Reported_Failure_Class:"+Reported_Failure_Class);
									fileOutput.println("(AlarmOpenLoop) Reported_Problem_Code:"+Reported_Problem_Code);
									fileOutput.println("(AlarmOpenLoop) Alarm_ID:"+Alarm_ID);
									fileOutput.println();
									fileOutput.close();									
									*/
									logger.info("(AlarmOpenLoop) TSCAN DUPLICATE ALARM LIST:"+WOlist[i]);
									logger.info("(AlarmOpenLoop) Asset_Code:"+Asset_Code);
									logger.info("(AlarmOpenLoop) Reported_Failure_Class:"+Reported_Failure_Class);
									logger.info("(AlarmOpenLoop) Reported_Problem_Code:"+Reported_Problem_Code);
									logger.info("(AlarmOpenLoop) Alarm_ID:"+Alarm_ID);
								}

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
							/*
							 *	Call MAXIMO application class
							 */
							boolean retrybool=false;
							int retry=0;
							while(!retrybool && retry<2)
							{
								MXSession session = MXSession.getSession();
								try{
									
									addWO = addworkorder(Asset_Code, Reported_Failure_Class,
												RptProblemCodeUMH, Alarm_ID, WO_Description,
												Reported_By, Origin, ReportTimeString, 
												AlarmStartTimeString, Priority, Remarks,
												Caller_Name, CallerTimeString, Caller_Contact_No,
												CSO_Name,Site,eqpt_typ,location,loc_typ,
												AlarmOpenSeqNo,session,ReptType,wo2);
									retrybool=true;
								}
								catch(MXApplicationException mxe)
								{
									//System.out.println("(AlarmOpenLoop) new 1 add wo MXApplicationException :"+mxe);
									logger.error("(AlarmOpenLoop) new 1 add wo MXApplicationException :"+mxe);
									retry++;
									//System.out.println("(AlarmOpenLoop) new 2 add wo MXApplicationException :"+mxe);
									logger.error("(AlarmOpenLoop) new 2 add wo MXApplicationException :"+mxe);
								}

								if(retry>1)
								{
									addWO=false;
								}

								session.disconnect();
								if(!retrybool && retry<2)
								{
									try
									{
										Thread.sleep(3000);
									}catch(InterruptedException ie)	{
										//System.out.println("InterruptedException"+ie );
										logger.error("InterruptedException" + ie);
									}	
								}
							}
						}

//						else if ()

						rset.close();
						pstmt.close();
					}

					if(addWO)
					{
						SQLstatement = "UPDATE ITPT_ALARMOPEN_TEMP_T SET "+
									"PROCESSEDOK='true' WHERE ALARMSEQ ='"+
									AlarmOpenSeqNo+"'";
						statement.execute(SQLstatement);
					}
					else if(!addWO)
					{
						SQLstatement = "UPDATE ITPT_ALARMOPEN_TEMP_T SET "+
									"PROCESSEDOK='excep' WHERE ALARMSEQ ='"+
									AlarmOpenSeqNo+"'";
						statement.execute(SQLstatement);
					}

					Thread.sleep(Integer.parseInt(sleepTime));
				}

				rset3.close();
		        rset3 = null;
		        pstmt.close();
		
				/*
				 *	Close all connection
				 */
				statement.close();
				connection.close();
		    }
 			catch(Exception e)
 			{
		    	try
		    	{
		    		/*
		    		SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
					java.util.Date now = new java.util.Date();
					String dailylogDate=simpledateformat.format(now);
					FileWriter file2 = new FileWriter(dirLog+"AlarmOpenExceptionErrorLog"+dailylogDate+".txt",true);
					PrintWriter fileOutput = new PrintWriter(file2);
					System.out.println("(AlarmOpenLoop) "+e);
					fileOutput.println("(AlarmOpenLoop) Date :"+new java.util.Date()+"Exception Error :"+e);
					fileOutput.println("(AlarmOpenLoop) Alarm Open Seq Num :"+AlarmOpenSeqNo);
					fileOutput.println();
					fileOutput.close();
					*/
		    		System.out.println("(AlarmOpenLoop) "+e);
					logger.error("(AlarmOpenLoop) "+e);
					//fileOutput.println("(AlarmOpenLoop) Date :"+new java.util.Date()+"Exception Error :"+e);
					logger.error("(AlarmOpenLoop) Alarm Open Seq Num :"+AlarmOpenSeqNo);
		    		
					String SQLstatement = "UPDATE ITPT_ALARMOPEN_TEMP_T SET "+
								"PROCESSEDOK='error' WHERE ALARMSEQ ='"+
								AlarmOpenSeqNo+"'";
					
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
					System.out.println("(AlarmOpenLoop) IO Exception "+ioe);
					
				}*/
		    	catch(SQLException sqle)
		    	{
					System.out.println("(AlarmOpenLoop) SQL Exception :"+sqle);
					logger.error("(AlarmOpenLoop) SQL Exception :"+sqle);
				}// end catch (IOException ioe)	
		    }
		    finally
		    {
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
				String loc_typ,int EMSeqNo,MXSession session,String ReptType,String wo2) 
 		throws Exception 
    {
	
	//public static void main(String [] args){

		String wonum = new String();
		//String taskPriority = new String();
		try
		{
			/*
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter file2 = new FileWriter(dirLog+"CREATEWOALARMOPEN"+dailylogDate+".txt",true);
			PrintWriter fileOutput = new PrintWriter(file2);
			*/

			session.setHost(Host);
	        session.setUserName(username);
	        session.setPassword(decPassword);
	        session.setSite(Site);
	        session.connect();

			/*
			 *	Create Work Order
			 */
			//System.out.println("(AlarmOpen) Start Parent ; WO Creation ; "+new java.util.Date() );
	        logger.debug("(AlarmOpen) Start Parent ; WO Creation ; "+new java.util.Date());
			boolean getMBO = false;
	        int retryGetMBO =0;
	        WOSetRemote mbosetremote = null;
	        WORemote mboremote = null;
	        //WORemote mboremote1 = null;

	        while(!getMBO)
	        {
	        	try
	        	{
	        		mbosetremote = (WOSetRemote)session.getMboSet("WORKORDER");
					mboremote = (WORemote) mbosetremote.addAtEnd();
					System.out.println("Mbo add..");
	        		getMBO=true;
	        	}
	        	catch(Exception e)
	        	{
	        		//System.out.println("2 done (AlarmOpenLoop) STEWOSetRemote "+e);
	        		logger.error("2 done (AlarmOpenLoop) STEWOSetRemote "+e);
	        		retryGetMBO++;
	        		if(retryGetMBO>=5)
	        		{
	        			getMBO=true;
	        		}
	        		session.disconnect();
	        		try
	        		{
	        			Thread.sleep(5000);
	        			session.connect();
	        		}
	        		catch(InterruptedException ie)
	        		{
	        			//System.out.println("3 done (AlarmOpenLoop) InterruptedException :"+ie);
	        			logger.error("3 done (AlarmOpenLoop) InterruptedException :" + ie);
	        		}
	        		
	        	}
	        }
	        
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
	     
			//String taskwonum = new String();
			/*
			 *	Create Parent Work Order
			 */
			
			mboremote.setValue("wo2", wo2, 11L);
			mboremote.setValue("EQPT_TYP",eqptTyp);
			mboremote.setValue("EQNUM",Asset_Code);
			//System.out.println("Priority " +Priority);
			logger.debug("Priority " +Priority);
			if(Priority!=0)
			{
				mboremote.setValue("WOPRIORITY",Priority);
				//System.out.println("Priority mboremote.setValue(WOPRIORITY,Priority);" +Priority);
				logger.debug("Priority mboremote.setValue(WOPRIORITY,Priority);" +Priority);
			}
			
			mboremote.setValue("REPORTEDBY",Reported_By);
			mboremote.setValue("REPT_FAILURECODE",Reported_Failure_Class);
			mboremote.setValue("REPT_PROBLEMCODE",Reported_Problem_Code);
			mboremote.setValue("DESCRIPTION",WO_Description);
			mboremote.setValue("REPORTDATE",ReportTimeD);
			mboremote.setValue("TASKID_LONGDESCRIPTION", Remarks);
			mboremote.setValue("FAULT_DETECT_DT",AlarmStartTimeD);
			mboremote.setValue("ALARM_ID",Alarm_ID);
			mboremote.setValue("REPT_NAM",Caller_Name);
			mboremote.setValue("REPT_DT",CallerTimeD);
			mboremote.setValue("REPT_CNTCT_NUM",Caller_Contact_No);
			//System.out.println("REPT_TYPE "+ReptType);
			logger.debug("REPT_TYPE "+ReptType);
			mboremote.setValue("REPT_TYPE",ReptType);
			//System.out.println("CSO_NAME "+CSO_Name);
			logger.debug("CSO_NAME "+CSO_Name);
			mboremote.setValue("CSO_NAME",CSO_Name);
			mboremote.setValue("WORKTYPE","CM");
			mboremote.setValue("RECTIFY_STATUS", "N");
			mboremote.setValue("IS_CHARGEABLE","N");
			//mboremote.setValue("ENV_COND","OTHERS", 11L);
			mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
			mboremote.setValue("HAS_FW_WO", "N", 11L);
			wonum = mboremote.getString("WONUM");

			//mboremote.setValue("STATUS", "APPR", 11L);
			mbosetremote.save();
			//System.out.println("(AlarmOpen) End Parent ; WO Creation ; "+new java.util.Date() );
			logger.debug("(AlarmOpen) End Parent ; WO Creation ["+wonum+"]; "+new java.util.Date() );
			
			//mbosetremote.setWhere("wonum='"+wonum+"'");
			//taskPriority = mboremote.getString("WOPRIORITY");
			//System.out.println("TASK Priority mboremote.setValue(WOPRIORITY,Priority);" +taskPriority);
			//mbosetremote.save();

			/*
			 *	Create Task Work Order
			 */
			//System.out.println("(AlarmOpen) Start Task ; WO Creation ; "+new java.util.Date() );
			logger.debug("(AlarmOpen) Start Task ; WO Creation ; " + new java.util.Date());
			int taskid = 10;
			mboremote = (WORemote) mbosetremote.addAtEnd();

			mboremote.setValue("wo2", wo2, 11L);
			mboremote.setValue("ISTASK", true,11L);
			mboremote.setValue("TASKID", taskid,11L);
			mboremote.setValue("PARENT",wonum,11L);
			//mboremote.setValue("ENV_COND","OTHERS", 11L);
			mboremote.setValue("EQPT_TYP",eqptTyp);
			mboremote.setValue("EQNUM",Asset_Code);
			mboremote.setValue("REPT_FAILURECODE",Reported_Failure_Class);
			mboremote.setValue("REPT_PROBLEMCODE",Reported_Problem_Code);
			if(Priority!=0)
			{
				mboremote.setValue("WOPRIORITY",Priority);
				//System.out.println("TASK Priority mboremote.setValue(WOPRIORITY,Priority);" +Priority);
				logger.debug("TASK Priority mboremote.setValue(WOPRIORITY,Priority);" + Priority);
			}
			System.out.println("TASK Priority " +Priority);
			logger.debug("TASK Priority " +Priority);
			mboremote.setValue("REPORTEDBY",Reported_By);
			mboremote.setValue("REPT_FAILURECODE",Reported_Failure_Class);
			mboremote.setValue("REPT_PROBLEMCODE",Reported_Problem_Code);
			mboremote.setValue("DESCRIPTION",WO_Description);
			mboremote.setValue("REPORTDATE",ReportTimeD);
			mboremote.setValue("TASKID_LONGDESCRIPTION", Remarks);
			mboremote.setValue("FAULT_DETECT_DT",AlarmStartTimeD);
			mboremote.setValue("ALARM_ID",Alarm_ID);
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

			//mboremote.setValue("STATUS", "APPR", 11L);
			//System.out.println("Before Save Set ");
			logger.debug("Before Save Set ");
			mbosetremote.save();

			mbosetremote = (WOSetRemote)session.getMboSet("WORKORDER");
			mbosetremote.setWhere("wonum='"+wonum+"'");
			mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.setValue("WOJP1", "N", 11L);
			mbosetremote.save();

			mbosetremote = (WOSetRemote)session.getMboSet("WORKORDER");
			mbosetremote.setWhere("wonum='"+wonum+"'");
			mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.changeStatus("APPR",session.getDate(),"AUTO APPR");
			mbosetremote.save();

			/*
			 *	Initiate Workflow
			 */
			//System.out.println("(AlarmOpen) End Task ; WO Creation ; "+new java.util.Date() );
			//System.out.println("(AlarmOpen) Start route ; WO Routing ; "+new java.util.Date() );
			logger.debug("(AlarmOpen) End Task ; WO Creation ; " + new java.util.Date());
			logger.debug("(AlarmOpen) Start route ; WO Routing ; " + new java.util.Date());
			mbosetremote = (WOSetRemote)session.getMboSet("WORKORDER");
			mbosetremote.setWhere("wonum='"+wonum+"'");
			mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.initiateWorkflow("AUTO ROUTE");
			mbosetremote.save();
			//System.out.println("(AlarmOpen) End route ; WO Routing ; "+new java.util.Date() );
			logger.debug("(AlarmOpen) End route ; WO Routing ; "+new java.util.Date());

			/*
			 *	Output the Work ORder ID to file.
			 */
			/*
			fileOutput.println("Date/Time Creation :"+new java.util.Date());
			fileOutput.println("Work Order ID:"+wonum);
			fileOutput.println();
			fileOutput.close();
			*/
			logger.info("Date/Time Creation :" + new java.util.Date());
			logger.info("Work Order ID:" + wonum);

			return true;
		}
		catch(MXSystemException mxse)
		{
			//System.out.println("(AlarmOpen) MXSystemException "+mxse );
			logger.error("(AlarmOpen) MXSystemException " + mxse);
			return false;
		}
	}

	private static String LookUpVar(String vartype, String varname) throws Exception
	{
		String varumhname=new String();

		PreparedStatement pstmt9 = connection.prepareStatement("SELECT VARUMHNAME "+
			"FROM UMHINTERFACE.INT_LOOKUP "+
			"WHERE VARTYPE ='"+vartype+"' AND VARNAME='"+varname+"'");
		ResultSet rset9 = pstmt9.executeQuery();

		if(rset9.next())
		{
			varumhname = rset9.getString(1);
		}
		rset9.close();
		pstmt9.close();

		return varumhname;		
	}

	private static void GetPropertyFile()
	{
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
			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
			sleepTime = pt.getProperty("PTY_SLEEP_TIME");
			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		//DBpassword=pt.getProperty("PTY_DBPASSWORD");

	 		encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");
	 		if (encDbPassword != null)
	 		{
	 			dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
	 			decDbPassword = new String(dec, "UTF8");
	 		}

	 		alarmOpenDuplicateHours = pt.getProperty("PTY_UMH_ALARMOPEN_DUPLICATE_HOURS");

	 		//dirLog = pt.getProperty("PTY_DIR_LOG");
 		   configStream.close();
			//System.out.println("Sleep Time :"+sleepTime);
		}
		catch(IOException ioe)
		{
			System.out.println("IO Exception :"+ioe);
			logger.error("IO Exception :" + ioe);
		}
	}

	private static String formatDateTime(long datetime,SimpleDateFormat sdf1) throws Exception
	{
		java.util.Date ReportTimeD = new java.util.Date(datetime);
		String ReportTimeString = sdf1.format(ReportTimeD);
		
		return ReportTimeString;
	}
 }// end AlarmOpenLoop class