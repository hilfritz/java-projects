/*
 *
 *	Filename: GLIDEalarmOpenLoop.java
 *
 */
 
import java.sql.*;
import java.text.*;
import java.util.*;
import java.io.*;

import org.apache.log4j.Logger;

import psdi.app.workorder.*;
import psdi.util.*;
import ste.umh.app.workorder.STEWOSetRemote;

public class GLIDEalarmOpenLoop extends Thread
{	
	/*
	 *	This is a forever loop function to check for any Work Order to be created
 	 *	for GLIDE alarm.
	 *
	 *	@Author				Thien Thau Huang
	 *	@Date Created		25 Nov 2004
	 *
	 *	@Delivery Tag $Tag:  $
	 * 	@CVS $Revision: 1.18 $
 	 *	@Date Modified $Date: 2008/04/24 02:34:08 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: GLIDEalarmOpenLoop.java,v $
 	 *	@Revision History Revision 1.18  2008/04/24 02:34:08  thauhuang
 	 *	@Revision History athau20080424 : CR 009/07/2008 Remove hardcoding of the ORIGIN to REPORTING PARTY value. Amend to using lookup table
 	 *	@Revision History
 	 *	@Revision History Revision 1.17  2005/12/02 06:00:02  thauhuang
 	 *	@Revision History athau20051202 : Retrieve the location only siteid = TLS. This is due to some location is same in JEYES.
 	 *	@Revision History
 	 *	@Revision History Revision 1.16  2005/06/13 08:51:21  thauhuang
 	 *	@Revision History athau20050613 : close all the result and preparestatement connection after it finish used to ensure the unused resources is free.
 	 *	@Revision History
 	 *	@Revision History Revision 1.15  2005/05/30 00:21:52  thauhuang
 	 *	@Revision History athau20050530 : add directory path for the log files
 	 *	@Revision History
 	 *	@Revision History Revision 1.14  2005/05/26 09:31:46  thauhuang
 	 *	@Revision History athau20050526 : decrypt encrypted login password for user interface
 	 *	@Revision History
 	 *	@Revision History Revision 1.13  2005/05/18 06:26:19  thauhuang
 	 *	@Revision History athau20050518 : Check if the wo priority is 0, then will not set value so that the system will automatically set accordingly.
 	 *	@Revision History
 	 *	@Revision History Revision 1.12  2005/05/14 08:46:43  thauhuang
 	 *	@Revision History athau20050514 : change the route wo after the creation of parent and task wo
 	 *	@Revision History
 	 *	@Revision History Revision 1.11  2005/05/12 10:14:54  thauhuang
 	 *	@Revision History athau20050512 : added setvalue wojp1 to 'tstwo' for workflow used.
 	 *	@Revision History
 	 *	@Revision History Revision 1.10  2005/05/05 09:56:45  thauhuang
 	 *	@Revision History athau20050505 : add cvs log comment.
 	 *	@Revision History
 	 *	@Revision History Revision 1.9  2005/05/04 10:05:22  thauhuang
 	 *	@Revision History athau20050504 : remove unnecessary logging to improve performance.
 	 *	@Revision History add distinct logging for work order creation and routing time for testing on 15 may 2005
 	 *	@Revision History
 	 *	
	 */
	private static int GLSeqNo;
	private static Connection connection = null;

	// Log4J Logger
	private static final Logger logger = Logger.getLogger(GLIDEalarmOpenLoop.class);

//	public static void main(String []args){
//	public void run(){
	public static void GLAlarmOpen()
	{
		//Connection connection = null;
 		String sleepTime = "1000";
 		
 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		String encDbPassword = new String();
		String decDbPassword = new String();
		
 		String ReptType=new String();
 		String wo2 = new String();
 		//String DBpassword=new String();
 		/*
 		 *	The Site Value maybe GLIDE or any revelant name
 		 *
 		 */
 		//String Site = "BEDFORD";
		String dirLog = new String();		
		try{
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
			logger.error("(GLIDEalarmOpenLoop) IO Exception :"+ioe);
		}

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
		         *	Create a connection to the GL_ALARMCLOSE_TEMP_T table
		         */
		        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
		        connection = DriverManager.getConnection(url, DBusername, decDbPassword);
		        Statement statement = connection.createStatement();

		        String SQLstatement = new String(); 
		        SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
	        	statement.executeUpdate(SQLstatement);

	        	//SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

				SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

	        	/*
		         *	Get System Date/Time
		         */
		        PreparedStatement pstmt = connection.prepareStatement("SELECT TO_CHAR(sysdate,'YYYY-MM-DD HH24:MI:SS') FROM DUAL");

		        ResultSet rset1 = pstmt.executeQuery();
		        rset1.next();
		        String datetime = rset1.getString(1);
		        rset1.close();
		        pstmt.close();
		        //System.out.println("(GLIDEalarmOpenLoop) Date/Time Message :"+datetime);

		        System.out.println("(GLIDEAlarmOpen) Start fetch from database ; "+new java.util.Date() );
			    logger.debug("(GLIDEAlarmOpen) Start fetch from database ; "+new java.util.Date() );

		        pstmt = connection.prepareStatement("SELECT * "+
		        	"FROM ITPT_GLALARMOPEN_TEMP_T WHERE PROCESSEDOK='false'");

		        ResultSet rset3 = pstmt.executeQuery();
		        
				while(rset3.next())
				{
					GLSeqNo = rset3.getInt(19);

					String eqNum = new String();
					String location = new String(); 
					String Site = new String();
					String eqpt_typ = new String();
					
					String Asset_Code = rset3.getString(2).toUpperCase();
					/*
					 *	Check the Asset_Code is in Locations or Equipment Table
					 *	If found in Equipment Table then, eqNum=Asset_Code, location = null
					 *	If foun in Locations Table then, eqNum = null , location =Asset_Code
					 *	If not found in both table, throws Exception (handle by MAXIMO)
					 */
					pstmt = connection.prepareStatement("SELECT EQNUM ,SITEID,EQPT_TYP "+
							"FROM MAXIMO.EQUIPMENT WHERE EQNUM ='"+Asset_Code+"' AND SITEID='GLIDE'");
					System.out.println("SELECT EQNUM ,SITEID,EQPT_TYP "+
							"FROM MAXIMO.EQUIPMENT WHERE EQNUM ='"+Asset_Code+"' AND SITEID='GLIDE'");
					ResultSet rset4 = pstmt.executeQuery();
					if(rset4.next())
					{
						eqNum = Asset_Code;
						Site = rset4.getString(2);
						eqpt_typ = rset4.getString(3);
						System.out.println("(GLIDEalarmOpenLoop) EqNUM "+eqNum);
						logger.debug("(GLIDEalarmOpenLoop) EqNUM "+eqNum);
					}
					else if(!rset4.next())
					{
						NumberFormat nf = NumberFormat.getInstance();
						nf.setMinimumIntegerDigits(4);
						nf.setGroupingUsed(false);
						String locString = nf.format(Integer.parseInt(Asset_Code));
			
						pstmt = connection.prepareStatement("SELECT LOCATION , SITEID "+
								"FROM MAXIMO.LOCATIONS WHERE LOCATION ='"+locString+"' AND SITEID='TLS'");
						ResultSet rset5 = pstmt.executeQuery();	
						
						if(rset5.next())
						{
							location = locString;
							//System.out.println("(GLIDEalarmOpenLoop) location "+location);
							Site=rset5.getString(2);
						}
						else if(!rset5.next())
						{
							eqNum = Asset_Code;
							Site="GLIDE";
						}
						rset5.close();
						pstmt.close();
						
					}
					rset4.close();
					pstmt.close();
					
					String Reported_Failure_Class= rset3.getString(4);
					if(Reported_Failure_Class!=null && !Reported_Failure_Class.equalsIgnoreCase("null") &&!Reported_Failure_Class.equalsIgnoreCase("")){
						Reported_Failure_Class=Reported_Failure_Class.toUpperCase();
					}
					PreparedStatement pstmt6 = connection.prepareStatement("SELECT FAILURELIST "+
							"FROM MAXIMO.FAILURELIST "+
							"WHERE FAILURECODE='"+Reported_Failure_Class+"' AND PARENT IS NULL");
					ResultSet rset6 = pstmt6.executeQuery();
					String FailureList = new String();
					if(rset6.next()){
						FailureList = rset6.getString(1);
						//System.out.println("FailureList " + FailureList);
					}
					rset6.close();
					pstmt6.close();

					String Reported_Problem_Code= rset3.getString(3);
					String RptProblemCodeUMH = new String();
					if(Reported_Problem_Code!=null && !Reported_Problem_Code.equalsIgnoreCase("null") &&!Reported_Problem_Code.equalsIgnoreCase("")){
						Reported_Problem_Code=Reported_Problem_Code.toUpperCase();
						pstmt6 = connection.prepareStatement("SELECT FAILURECODE "+
								"FROM MAXIMO.FAILURELIST "+
								"WHERE PARENT ='"+FailureList+"' AND FC_TO_ITPT='"+Reported_Problem_Code.toUpperCase()+"'");
						rset6 = pstmt6.executeQuery();
						//System.out.println("SELECT FAILURECODE "+
						//"FROM MAXIMO.FAILURELIST "+
						//"WHERE PARENT ='"+FailureList+"' AND FC_TO_ITPT='"+Reported_Problem_Code.toUpperCase()+"'");
						if(rset6.next()){
							RptProblemCodeUMH = rset6.getString(1);
						}
					}
					//System.out.println("(GLIDEalarmOpenLoop) Problem code in ITPT :"+Reported_Problem_Code);
					//System.out.println("(GLIDEalarmOpenLoop) Problem code in UMH :"+RptProblemCodeUMH);
					rset6.close();
					pstmt6.close();

					String Alarm_ID= rset3.getString(5);
					String WO_Description= rset3.getString(6);
					String Reported_By= rset3.getString(7);
					if(Reported_By!=null && !Reported_By.equalsIgnoreCase("null") &&!Reported_By.equalsIgnoreCase("")){
						Reported_By=Reported_By.toUpperCase();
					}
					
					short Origin= rset3.getShort(8);
										
					// Added 25/3/2008 - athau - Lookup reporting party instead of hardcoded
					ReptType = LookUpVar("ORIGIN",Short.toString(Origin));

					String Confirm_Flag= rset3.getString(9);

					long ReportTime = sdf1.parse(rset3.getString(10)).getTime();
					java.util.Date ReportTimeD = new java.util.Date(ReportTime);
					String ReportTimeString = sdf1.format(ReportTimeD);
					//String ReportTimeString =rset3.getString(10);
					
					long AlarmStartTime = sdf1.parse(rset3.getString(11)).getTime();
					java.util.Date AlarmStartTimeD = new java.util.Date(AlarmStartTime);
					String AlarmStartTimeString = sdf1.format(AlarmStartTimeD);
					//String AlarmStartTimeString = rset3.getString(11);

					//String AlarmStartTimeString = rset3.getString(11);
					short Priority= rset3.getShort(12);
					String Remarks= rset3.getString(14);
					String Caller_Name= rset3.getString(15);
					if(Caller_Name!=null && !Caller_Name.equalsIgnoreCase("null") &&!Caller_Name.equalsIgnoreCase("")){
						Caller_Name=Caller_Name.toUpperCase();
					}

					//System.out.println("Date/Time Message Received :"+rset3.getString(17));
					String CallerTimeDBS = rset3.getString(17);
					//System.out.println(CallerTimeDBS);
					String CallerTimeString = new String();
					if(CallerTimeDBS!=null && !CallerTimeDBS.equalsIgnoreCase("null") )
					{
						long CallerTime = sdf1.parse(CallerTimeDBS).getTime();
						java.util.Date CallerTimeD = new java.util.Date(CallerTime);
						CallerTimeString = sdf1.format(CallerTimeD);
					}
					/*if(CallerTime!=0){
					}
					long CallerTime = sdf1.parse(rset3.getString(11)).getTime();
					java.util.Date AlarmStartTimeD = new java.util.Date(AlarmStartTime);
					String AlarmStartTimeString = sdf1.format(ReportTimeD);
					String CallerTimeString = rset3.getString(17);*/

					//String CallerTimeString = rset3.getString(17);
					String Caller_Contact_No= rset3.getString(16);
					String CSO_Name= rset3.getString(18);
					if(CSO_Name!=null && !CSO_Name.equalsIgnoreCase("null") &&!CSO_Name.equalsIgnoreCase(""))
					{
						CSO_Name=CSO_Name.toUpperCase();
					}

					wo2 = LookUpVar("WO2",Site);

					boolean dupFlag=false;

			        if("true".equalsIgnoreCase(Confirm_Flag))
			        {
			        	//System.out.println("(GLIDEalarmOpenLoop) Confirm_Flag is " + Confirm_Flag);
						
						/*
						 *	Create Work Order
						 */
			        	//System.out.println("(GLIDEalarmOpenLoop) Create Work Order...");

			        	/*
						 *	Call MAXIMO application class
						 */
			        	//System.out.println("(GLIDEalarmOpenLoop) Calling MAXIMO application class in progress....");
			        	//System.out.println("Please Wait...");
						
						/*
						 *	Get SITEID for each Equipment
						 */
						/*PreparedStatement pstmt4 = connection.prepareStatement("SELECT SITEID "+
							"FROM MAXIMO.EQUIPMENT "+
							"WHERE EQNUM ='"+Asset_Code+"'");
						ResultSet rset4 = pstmt4.executeQuery();
						rset4.next();
						Site = rset4.getString(1);
						rset4.close();
						pstmt4.close();*/
						
						boolean retrybool=false;
						int retry=0;
						while(!retrybool && retry<2)
						{
							MXSession glsession = MXSession.getSession();
							System.out.println(glsession);
							try{
								
								addWO= addworkorder(Asset_Code, Reported_Failure_Class,
											RptProblemCodeUMH, Alarm_ID, WO_Description,
											Reported_By, Origin, ReportTimeString, 
											AlarmStartTimeString, Priority, Remarks,
											Caller_Name, CallerTimeString, Caller_Contact_No,
											CSO_Name,location,eqNum,Site,eqpt_typ,glsession,ReptType,wo2);
								//System.out.println("(GLIDEAlarmOpen) End: WO Creation : "+System.currentTimeMillis() );			
								retrybool=true;	
							}
							catch(MXApplicationException mxe)
							{
								logger.error("(GLIDEalarmOpenLoop) new 1 add wo MXApplicationException :"+mxe);
								retry++;
								logger.error("(GLIDEalarmOpenLoop) new 2 add wo MXApplicationException :"+mxe);
							}

							if(retry>1)
							{
								addWO=false;
							}

							glsession.disconnect();

							if(!retrybool && retry<2)
							{
								try{
									Thread.sleep(3000);
								}catch(InterruptedException ie)	{
									System.out.println("InterruptedException"+ie );
								}	
							}
						}

						System.out.println("Successfull Create WO");
						logger.info("Successfull Create WO");
					}
					else if("false".equalsIgnoreCase(Confirm_Flag))
					{

						/*System.out.println("(GLIDEalarmOpenLoop) Confirm_Flag is " + Confirm_Flag);
						System.out.println("(GLIDEalarmOpenLoop) Check MAXIMO Database for any Duplication");
						System.out.print(" Check for similar Asset Code(Controller Box No)");
						System.out.println(" and Reported Failure Class");
						System.out.println("(GLIDEalarmOpenLoop) Check if the work order is not close/comp and within 72 hours");
						System.out.println();*/
						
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
						pstmt = connection.prepareStatement("SELECT VARVALUE "+
															"FROM MAXIMO.MAXVARS "+
															"WHERE VARNAME='DUPLI_DURATION'");
						ResultSet rset = pstmt.executeQuery();
						rset.next();
						int dupliDuration = Integer.parseInt(rset.getString(1));
						rset.close();
						pstmt.close();

						pstmt = connection.prepareStatement("SELECT VARVALUE "+
															"FROM MAXIMO.MAXVARS "+
															"WHERE VARNAME='DUPLI_DAYHOURS'");
						rset = pstmt.executeQuery();
						rset.next();
						int dupliHours = Integer.parseInt(rset.getString(1));
						rset.close();
						pstmt.close();

				       	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				       	//Date thedate = getDate("ReportDate");
				        Calendar thecalendar = new GregorianCalendar();
				        thecalendar.setTime(ReportTimeD);
				        thecalendar.add(thecalendar.DATE, -(dupliDuration/dupliHours));
				        String WOPERIOD = sdf.format(thecalendar.getTime());

						String sql = new String();
						if("GLIDE".equalsIgnoreCase(Site))
						{
							sql = "SELECT WONUM FROM MAXIMO.WORKORDER "+
											"WHERE EQNUM LIKE '"+eqNum+"' AND "+
											"PARENT IS NOT NULL AND "+
											"REPT_FAILURECODE LIKE '"+Reported_Failure_Class+"' AND "+
											"SITEID LIKE 'GLIDE' AND "+
											"WORKTYPE LIKE 'CM' AND "+
											"FAULT_DETECT_DT > to_date('"+WOPERIOD+"') AND "+
											"STATUS NOT IN ('WAPPR','COMP','CLOSE','CAN')";	
							pstmt = connection.prepareStatement(sql);
							rset = pstmt.executeQuery();
							dupFlag = rset.next();
							rset.close();
							pstmt.close();
							System.out.println(sql);
						}
						else if("TLS".equalsIgnoreCase(Site))
						{
							sql = "SELECT WONUM FROM MAXIMO.WORKORDER "+
											"WHERE LOCATION LIKE '"+location+"' AND "+
											"PARENT IS NOT NULL AND "+
											"REPT_FAILURECODE LIKE '"+Reported_Failure_Class+"' AND "+
											"SITEID LIKE 'TLS' AND "+
											"WORKTYPE LIKE 'CM' AND "+
											"FAULT_DETECT_DT > to_date('"+WOPERIOD+"') AND "+
											"STATUS NOT IN ('WAPPR','COMP','CLOSE','CAN')";	
							pstmt = connection.prepareStatement(sql);
							rset = pstmt.executeQuery();
							dupFlag = rset.next();
							rset.close();
							pstmt.close();
						}

						//System.out.println("(GLIDEalarmOpenLoop) dupFlag"+dupFlag);

						/* 	
						 *	Put the result into STRING ARRAY
						 * 	If STRING ARRAY length is 0, then no duplicate (dupFlag = false)
						 *	If STRING ARRAY length is not 0, then duplicate (dupFlag=true)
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
							 * 	Count the number of the duplicated Work Order List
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
							//System.out.println("(GLIDEalarmOpenLoop) dupFlag ="+dupFlag);
							int i=0;
							String [] WOlist= new String[arraysize];

							PreparedStatement pstmt1 = connection.prepareStatement("SELECT WOSEQUENCE.NEXTVAL FROM DUAL");
							rset1 = pstmt1.executeQuery();
							rset1.next();
							int seqNo = rset1.getInt(1);						
							rset1.close();
							rset1=null;
							pstmt1.close();
							pstmt1=null;
							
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

								/*System.out.println(WOlist[i]);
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
								
								/*SQLstatement = "INSERT INTO UMH_DUP_ALARM_LIST_TEMP_T VALUES('','"+
										Asset_Code+"','"+Reported_Problem_Code+"','"+
										Reported_Failure_Class+"','"+Alarm_ID+"','"+WO_Description+"','"+
										Reported_By+"','"+Origin+"','"+Confirm_Flag+"','"+
										ReportTimeString +"','"+AlarmStartTimeString+"','"+Priority+"','"+
										Remarks+"','"+Caller_Name+"','"+
										Caller_Contact_No+"','"+CallerTimeString+"','"+CSO_Name+"','"+
										WOlist[i]+"','false','"+seqNo+"')";*/

								stmt.executeUpdate(SQLstatement);

								//statement.executeUpdate(SQLstatement);
								i++;
							}

							conn.commit();
							stmt.close();
							conn.close();
							addWO=true;
							// Call UMHdupAlarmList
							//UMHdupAlarmList.UMHdupAlarmList(WOlist,Alarm_ID);
						}
						else if(dupFlag == false)
						{
							//System.out.println("(GLIDEalarmOpenLoop) dupFlag is " + dupFlag);

							/*
							 *	Create Work Order
							 */
							//System.out.println("(GLIDEalarmOpenLoop) Create Work Order...");
							
							/*
							 *	Get SITEID for each Equipment
							 */
							/*PreparedStatement pstmt4 = connection.prepareStatement("SELECT SITEID "+
								"FROM MAXIMO.EQUIPMENT "+
								"WHERE EQNUM ='"+Asset_Code+"'");
							ResultSet rset4 = pstmt4.executeQuery();
							rset4.next();
							Site = rset4.getString(1);
							rset4.close();
							pstmt4.close();*/

							/*
							 *	Call MAXIMO application class
							 */
							boolean retrybool=false;
							int retry=0;
							while(!retrybool && retry<2)
							{
								//System.out.println("(GLIDEalarmOpenLoop) Calling MAXIMO application class in progress.... Please Wait...");
								MXSession glsession = MXSession.getSession();
								//System.out.println(glsession);
								try
								{
									//System.out.println("(GLIDEAlarmOpen) Start to create WO : "+System.currentTimeMillis() );
									addWO = addworkorder(Asset_Code, Reported_Failure_Class,
												RptProblemCodeUMH, Alarm_ID, WO_Description,
												Reported_By, Origin, ReportTimeString, 
												AlarmStartTimeString, Priority, Remarks,
												Caller_Name, CallerTimeString, Caller_Contact_No,
												CSO_Name,location,eqNum, Site,eqpt_typ,glsession,ReptType,wo2);
									//System.out.println("(GLIDEAlarmOpen) End WO Creation : "+System.currentTimeMillis() );
									retrybool=true;	
								}
								catch(MXApplicationException mxe)
								{
									logger.error("(GLIDEalarmOpenLoop) new 1 add wo MXApplicationException :"+mxe);
									retry++;
									logger.error("(GLIDEalarmOpenLoop) new 2 add wo MXApplicationException :"+mxe);
								}

								if(retry>1){
									addWO=false;
								}

								glsession.disconnect();

								if(!retrybool && retry<2)
								{
									try{
										Thread.sleep(3000);
									}
									catch(InterruptedException ie)	
									{
										logger.error("(GLIDEalarmOpenLoop) InterruptedException"+ie );
									}	
								}
							}
						}
						rset.close();
						pstmt.close();
					}

					if(addWO)
					{
						SQLstatement = "UPDATE ITPT_GLALARMOPEN_TEMP_T SET "+
									"PROCESSEDOK='true' WHERE GLALARMSEQ ='"+
									GLSeqNo+"'";
						statement.execute(SQLstatement);	
					}
					else if(!addWO)
					{
						SQLstatement = "UPDATE ITPT_GLALARMOPEN_TEMP_T SET "+
									"PROCESSEDOK='excep' WHERE GLALARMSEQ ='"+
									GLSeqNo+"'";
						statement.execute(SQLstatement);
					}
					//System.out.println("(GLIDEAlarmOpen) End of 1 record : "+System.currentTimeMillis() );
					Thread.sleep(Integer.parseInt(sleepTime));
				}
				
				rset3.close();
		        rset3 = null;
		        //pstmt.close();
		
				/*
				 *	Close MAXIMO database connection
				 */
		        //System.out.println("(GLIDEalarmOpenLoop) Closing all database connection");
				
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
		    		/*SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
					java.util.Date now = new java.util.Date();
					String dailylogDate=simpledateformat.format(now);
					FileWriter file2 = new FileWriter(dirLog+"GLAlarmOpenExceptionErrorLog"+dailylogDate+".txt",true);
					PrintWriter fileOutput = new PrintWriter(file2);
					System.out.println("(GLIDEalarmOpenLoop) "+e);
					fileOutput.println("Date :"+new java.util.Date()+"Exception Error :"+e);
					fileOutput.println("(GLIDEalarmOpenLoop) GLIDE Seq Num :"+GLSeqNo);
					fileOutput.println();
					fileOutput.close();*/

		    		logger.error("(GLIDEalarmOpenLoop) "+e);
		    		logger.error("Date :"+new java.util.Date()+"Exception Error :"+e);
		    		logger.error("(GLIDEalarmOpenLoop) GLIDE Seq Num :"+GLSeqNo);

					String SQLstatement = "UPDATE ITPT_GLALARMOPEN_TEMP_T SET "+
								"PROCESSEDOK='error' WHERE GLALARMSEQ ='"+
								GLSeqNo+"'";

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
				}
		    	catch(SQLException sqle)
		    	{
					logger.error("(GLIDEalarmOpenLoop) SQL Exception :"+sqle);
					System.out.println("(GLIDEalarmOpenLoop) SQL Exception :"+sqle);
				}
				/*catch(IOException ioe){
					System.out.println("(GLIDEalarmOpenLoop) IO Exception"+ioe);
					
				}*/// end catch (IOException ioe)	
		    }
		    finally
		    {
		    	/*try{
		    		Thread.sleep(Integer.parseInt(sleepTime));
		    	}catch(InterruptedException x){
					System.out.println("(GLIDEalarmOpenLoop) Interrupted Exception :"+x);
				}*/
		    	System.gc();
		    
		    }// end finally 
//		}// end while(true) loop
		
	}// end public static void main(String []args)
	
	public static boolean addworkorder(String Asset_Code, String Reported_Failure_Class,
				String Reported_Problem_Code, String Alarm_ID, String WO_Description,
				String Reported_By, short Origin, String ReportTimeString, 
				String AlarmStartTimeString, short Priority, String Remarks,
				String Caller_Name, String CallerTimeString, String Caller_Contact_No,
				String CSO_Name,String Location, String EqNum, String Site,
				String eqpt_typ,MXSession session,String ReptType,String wo2) throws Exception{
	
	//public static void main(String [] args){
		String username = new String();
		String decPassword = new String();

		String Host = new String();

		//String password = new String();
		//String ReptType = new String();
		String encPassword = new String();
		
		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		String encDbPassword = new String();
		String decDbPassword = new String();
		
		SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
		java.util.Date now = new java.util.Date();
		String dailylogDate=simpledateformat.format(now);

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

			if("TLS".equalsIgnoreCase(Site))
			{
				username = pt.getProperty("PTY_INT_USERNAMETL");

				encPassword = pt.getProperty("PTY_ENCMAXIMOLOGINTL");
				byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
				decPassword = new String(dec, "UTF8");

				//decPassword = "usr_int_tl";	
			}
			else if("GLIDE".equalsIgnoreCase(Site))
			{
				username = pt.getProperty("PTY_INT_USERNAMEGL");

				encPassword = pt.getProperty("PTY_ENCMAXIMOLOGINGL");
				byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
				decPassword = new String(dec, "UTF8");			
				//decPassword = "usr_int_gl";
			}

			/*username = pt.getProperty("PTY_INT_USERNAME");
			password = pt.getProperty("PTY_INT_LOGIN");
			System.out.println("Host :"+Host);
			encPassword = pt.getProperty("PTY_ENCMAXIMOLOGIN");
			System.out.println("Host :"+Host);

			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");*/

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
		}
		catch(IOException ioe)
		{
			logger.error("(GLIDEalarmOpenLoop) IO Exception :"+ioe);
		}

		String wonum = new String();
		try
		{
	        //FileWriter file2 = new FileWriter(dirLog+"CREATEWOGLIDE"+dailylogDate+".txt",true);
			//PrintWriter fileOutput = new PrintWriter(file2);
			//java.util.Date date1 = new java.util.Date();
			
			/*if(Origin == 0){
				ReptType="PUBLIC";
			}
			else if(Origin  ==1){
				ReptType="GLIDE";
			}*/

			//System.out.println(" WORKORDER : start");
			/*
			 *	Create Work Order
			 */
			if("TLS".equalsIgnoreCase(Site))
			{
				//System.out.println("(GLIDEalarmOpenLoop) TLS Session connection :"+session.isConnected());
				//if(!session.isConnected()){
				session.setHost(Host);
		        session.setUserName(username);
		        session.setPassword(decPassword);
		        session.setSite("TLS");
		        session.connect();
		        //String s2 = session.getURLAsString();
		        
		        //System.out.println(s2);	
					
		        //}
	        
		        // System.out.println(Site);
		        
		        /*
				 *	Create Parent Work Order
				 */
		        logger.debug("(GLIDEAlarmOpen) Start Parent; WO Creation ; "+new java.util.Date() );
		        boolean getMBO = false;
		        
		        int retryGetMBO =0;
		        STEWOSetRemote mbosetremote = null;
		        WORemote mboremote = null;
		        while(!getMBO)
		        {
		        	try
		        	{
		        		//System.out.println("1 done (GLIDEalarmOpenLoop) Connection TLS "+session.isConnected());
		        		mbosetremote = (STEWOSetRemote)session.getMboSet("WORKORDER");
		        		//System.out.println(new java.util.Date()+" 1.1 done (GLIDEalarmOpenLoop) STEWOSetRemote ");
						mboremote = (WORemote) mbosetremote.add();
						//System.out.println(new java.util.Date()+ " 1.2 done (GLIDEalarmOpenLoop) STEWOSetRemote ");
		        		getMBO=true;
		        	}
		        	catch(Exception e)
		        	{
		        		logger.error("2 done (GLIDEalarmOpenLoop) STEWOSetRemote "+e);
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
		        			logger.error("(GLIDEalarmOpenLoop) InterruptedException :"+ie);
		        		}
		        	}
		        }

				//System.out.println(" WORKORDER 1:");


		        //System.out.println("4.2 done (GLIDEalarmOpenLoop) STEWOSetRemote ");
				String taskwonum = new String();

				mboremote.setValue("WO9","TSTWO");
				mboremote.setValue("WOJP1","TSTWO");
				mboremote.setValue("LOC_TYP", "JUNCTION");

				if(Priority!=0){
					mboremote.setValue("WOPRIORITY",Priority);
				}
				
				//System.out.println(new java.util.Date()+" <---> 10 done (TLS) Location:"+Location+":");
				//Thread.sleep(3000);
				mboremote.setValue("LOCATION",Location);
				//System.out.println(new java.util.Date()+" <---> 10.1 done (TLS) Location "+Location);
				mboremote.setValue("REPORTEDBY",Reported_By);
				mboremote.setValue("REPT_FAILURECODE",Reported_Failure_Class);
				//System.out.println("(TLS) Reported_Problem_Code "+Reported_Problem_Code);
				mboremote.setValue("REPT_PROBLEMCODE",Reported_Problem_Code);
				mboremote.setValue("DESCRIPTION",WO_Description);
				//System.out.println("(TLS) ReportTimeString "+ReportTimeString);
				mboremote.setValue("REPORTDATE",ReportTimeString);
				mboremote.setValue("TASKID_LONGDESCRIPTION", Remarks);
				mboremote.setValue("FAULT_DETECT_DT",AlarmStartTimeString);
				mboremote.setValue("ALARM_ID",Alarm_ID);
				mboremote.setValue("REPT_NAM",Caller_Name);
				mboremote.setValue("REPT_DT",CallerTimeString);
				mboremote.setValue("REPT_CNTCT_NUM",Caller_Contact_No);
				mboremote.setValue("REPT_TYPE",ReptType);
				mboremote.setValue("CSO_NAME",CSO_Name);
				mboremote.setValue("IS_CHARGEABLE","N");
				mboremote.setValue("RECTIFY_STATUS", "N");
				mboremote.setValue("WORKTYPE","CM");
				mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
				mboremote.setValue("HAS_FW_WO", "N", 11L);
				mboremote.setValue("ENV_COND","OTHERS");
				wonum = mboremote.getString("WONUM");
				mboremote.setValue("STATUS", "APPR", 11L);
				mbosetremote.save();
				logger.debug("(GLIDEAlarmOpen) End Parent ; WO Creation ; "+new java.util.Date() );
				
				//mbosetremote.setWhere("wonum='"+wonum+"'");
				//mboremote = (WORemote) mbosetremote.getMbo(0);

				/*
				 *	Create Task Work Order
				 */
				logger.debug("(GLIDEAlarmOpen) Start Task ; WO Creation ; "+new java.util.Date() );
				int taskid = 10;
				mboremote = (WORemote) mbosetremote.add();
				mboremote.setValue("WO9","TSTWO");

				mboremote.setValue("WOJP1","TSTWO");
				mboremote.setValue("PARENT",wonum);
				mboremote.setValue("TASKID", taskid, 11L);
				mboremote.setValue("RECTIFY_STATUS", "N");
				mboremote.setValue("IsTask", true, 11L);
				mboremote.setValue("LOC_TYP", "JUNCTION");
				if(Priority!=0){
					mboremote.setValue("WOPRIORITY",Priority);
				}

				//System.out.println(new java.util.Date()+" <---> 10 done (TLS) task Location:"+Location+":");
				//Thread.sleep(3000);
				mboremote.setValue("LOCATION",Location);
				
				//System.out.println(new java.util.Date()+" <---> 10.1 done (TLS) task: Location:"+Location+":");
				//System.out.println("(TLS) Location "+Location);
				mboremote.setValue("REPORTEDBY",Reported_By);
				mboremote.setValue("REPT_FAILURECODE",Reported_Failure_Class); // Reported Failure Class
				//System.out.println(Reported_Problem_Code);
				mboremote.setValue("REPT_PROBLEMCODE",Reported_Problem_Code); // Reported Problem Code
				//System.out.println(WO_Description);
				mboremote.setValue("DESCRIPTION",WO_Description);
				mboremote.setValue("REPORTDATE",ReportTimeString);
				mboremote.setValue("TASKID_LONGDESCRIPTION", Remarks);
				mboremote.setValue("FAULT_DETECT_DT",AlarmStartTimeString);
				mboremote.setValue("ALARM_ID",Alarm_ID);
				mboremote.setValue("REPT_NAM",Caller_Name);
				mboremote.setValue("REPT_DT",CallerTimeString);
				mboremote.setValue("REPT_CNTCT_NUM",Caller_Contact_No);
				mboremote.setValue("REPT_TYPE",ReptType);
				mboremote.setValue("CSO_NAME",CSO_Name);
				mboremote.setValue("IS_CHARGEABLE","N");
				mboremote.setValue("WORKTYPE","CM");
				mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
				mboremote.setValue("HAS_FW_WO", "N", 11L);
				mboremote.setValue("ENV_COND","OTHERS");
				mboremote.setValue("STATUS", "APPR", 11L);
				//taskwonum =mboremote.getString("WONUM");
				//System.out.println("Task Work Order Num :"+taskwonum);

				mbosetremote.save();
				System.out.println("(GLIDEAlarmOpen) End Task ; WO Creation ; "+new java.util.Date() );
				//System.out.println("WO Created");
				/*
				 *	Change Status
				 */
				/*mbosetremote.setWhere("wonum='"+wonum+"'");
				mboremote = (WORemote) mbosetremote.getMbo(0);
				
				mboremote.changeStatus("APPR",session.getDate(),"AUTO APPR");
				mbosetremote.save();*/
				
				/*
				 *	Initiate Workflow
				 */
				/*System.out.println("(GLIDEAlarmOpen) Start route ; WO Routing ; "+new java.util.Date()  );
				mbosetremote.setWhere("wonum='"+wonum+"'");
				mboremote = (WORemote) mbosetremote.getMbo(0);
				mboremote.initiateWorkflow("");
				mbosetremote.save();
				System.out.println("(GLIDEAlarmOpen) End route ; WO Routing ; "+new java.util.Date()  );*/
				
				System.out.println("(GLIDEAlarmOpen) Start route ; WO Routing ; "+new java.util.Date()  );
				mbosetremote.setWhere("wonum='"+wonum+"'");
				mboremote = (WORemote) mbosetremote.getMbo(0);
				mboremote.initiateWorkflow("");
				mbosetremote.save();
				System.out.println("(GLIDEAlarmOpen) End route ; WO Routing ; "+new java.util.Date()  );	
			}
			else if("GLIDE".equalsIgnoreCase(Site))
			{
				//System.out.println("(GLIDEalarmOpenLoop) GLIDE Session connection :"+session.isConnected());
				//if(!session.isConnected()){
				session.setHost(Host);
		        session.setUserName(username);
		        session.setPassword(decPassword);
		        session.setSite("GLIDE");
		        session.connect();
		        String s2 = session.getURLAsString();
		        
		        //System.out.println(s2);	
					
		        //}
	        
		        //System.out.println(Site);
		        System.out.println("(GLIDEAlarmOpen) Start Parent ; WO Creation ; "+new java.util.Date()  );	
		        boolean getMBO = false;
		        int retryGetMBO =0;
		        STEWOSetRemote mbosetremote = null;
		        WORemote mboremote = null;
		        while(!getMBO )
		        {
		        	try{
		        		//System.out.println("1 done (GLIDEalarmOpenLoop) Connection GLIDE "+session.isConnected());
		        		mbosetremote = (STEWOSetRemote)session.getMboSet("WORKORDER");
		        		//System.out.println("4 done (GLIDEalarmOpenLoop)");
				        mboremote = (WORemote) mbosetremote.add();
				        //System.out.println("4.1 done (GLIDEalarmOpenLoop)");
				        //System.out.println("1.1 done (GLIDEalarmOpenLoop)");
		        		getMBO=true;
		        	}catch(Exception e){
		        		System.out.println("2 done (GLIDEalarmOpenLoop) STEWOSetRemote "+e);
		        		retryGetMBO++;
		        		if(retryGetMBO>=5){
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

		        //System.out.println("4.2 done (GLIDEalarmOpenLoop)");
		        String taskwonum = new String();
				/*
				 *	Create Parent Work Order
				 */
				mboremote.setValue("wo2", "GLWO", 11L);
				mboremote.setValue("LOC_TYP", "LOCATION");
				if(Priority!=0 ){
					mboremote.setValue("WOPRIORITY",Priority);
				}

				//System.out.println("<---> 10 done (GLIDE) Location "+EqNum);
				mboremote.setValue("EQPT_TYP",eqpt_typ);
				//System.out.println("<---> 10 done (GLIDE) EQNUM "+EqNum);
				mboremote.setValue("EQNUM",EqNum);
				//System.out.println("<---> 10.1 done (GLIDE) EQNUM "+EqNum);
				//System.out.println("(GLIDE) EQNUM"+EqNum);
				mboremote.setValue("REPORTEDBY",Reported_By);
				mboremote.setValue("REPT_FAILURECODE",Reported_Failure_Class);
				mboremote.setValue("REPT_PROBLEMCODE",Reported_Problem_Code);
				//System.out.println("REPT_PROBLEMCODE " +Reported_Problem_Code);
				mboremote.setValue("DESCRIPTION",WO_Description);
				mboremote.setValue("REPORTDATE",ReportTimeString);
				mboremote.setValue("TASKID_LONGDESCRIPTION", Remarks);
				mboremote.setValue("FAULT_DETECT_DT",AlarmStartTimeString);
				mboremote.setValue("ALARM_ID",Alarm_ID);
				mboremote.setValue("REPT_NAM",Caller_Name);
				mboremote.setValue("REPT_DT",CallerTimeString);
				mboremote.setValue("REPT_CNTCT_NUM",Caller_Contact_No);
				mboremote.setValue("REPT_TYPE",ReptType);
				mboremote.setValue("RECTIFY_STATUS", "N");
				mboremote.setValue("CSO_NAME",CSO_Name);
				mboremote.setValue("IS_CHARGEABLE","N");
				mboremote.setValue("WORKTYPE","CM");
				mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
				mboremote.setValue("HAS_FW_WO", "N", 11L);
				mboremote.setValue("ENV_COND","OTHERS");
				mboremote.setValue("STATUS", "APPR", 11L);
				wonum = mboremote.getString("WONUM");
				mbosetremote.save();
				logger.debug("(GLIDEAlarmOpen) End Parent ; WO Creation ; "+new java.util.Date()  );

				//System.out.println(wonum);

				/*
				 *	Create Task Work Order
				 */
				logger.debug("(GLIDEAlarmOpen) Start Task ; WO Creation ; "+new java.util.Date()  );
				int taskid = 10;
				mboremote = (WORemote) mbosetremote.add();
				mboremote.setValue("wo2", "GLWO", 11L);
				mboremote.setValue("EQPT_TYP",eqpt_typ);
				mboremote.setValue("PARENT",wonum);
				mboremote.setValue("TASKID", taskid, 11L);
				//System.out.println("TASKID");
				mboremote.setValue("IsTask", true, 11L);
				mboremote.setValue("RECTIFY_STATUS", "N");
				//System.out.println("IsTask");
				mboremote.setValue("LOC_TYP", "LOCATION");
				if(Priority!=0 ){
					mboremote.setValue("WOPRIORITY",Priority);
				}

				mboremote.setValue("EQNUM",EqNum);
				mboremote.setValue("REPORTEDBY",Reported_By);
				mboremote.setValue("REPT_FAILURECODE",Reported_Failure_Class); // Reported Failure Class
				mboremote.setValue("REPT_PROBLEMCODE",Reported_Problem_Code); // Reported Problem Code
				mboremote.setValue("DESCRIPTION",WO_Description);
				mboremote.setValue("REPORTDATE",ReportTimeString);
				mboremote.setValue("TASKID_LONGDESCRIPTION", Remarks);
				mboremote.setValue("FAULT_DETECT_DT",AlarmStartTimeString);
				mboremote.setValue("ALARM_ID",Alarm_ID);
				mboremote.setValue("REPT_NAM",Caller_Name);
				mboremote.setValue("REPT_DT",CallerTimeString);
				mboremote.setValue("REPT_CNTCT_NUM",Caller_Contact_No);
				mboremote.setValue("REPT_TYPE",ReptType);
				mboremote.setValue("CSO_NAME",CSO_Name);
				mboremote.setValue("IS_CHARGEABLE","N");
				mboremote.setValue("WORKTYPE","CM");
				mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
				mboremote.setValue("HAS_FW_WO", "N", 11L);
				mboremote.setValue("ENV_COND","OTHERS");
				mboremote.setValue("STATUS", "APPR", 11L);
				//taskwonum =mboremote.getString("WONUM");
				//System.out.println("Task Work Order Num :"+taskwonum);
				
				mbosetremote.save();
				System.out.println("(GLIDEAlarmOpen) End Task ; WO Creation ; "+new java.util.Date()  );
				logger.info("(GLIDEAlarmOpen) End Task ; WO Creation ; "+new java.util.Date()  );

				/*
				 *	Change Status
				 */
				//mbosetremote.setWhere("wonum='"+wonum+"'");
				//mboremote = (WORemote) mbosetremote.getMbo(0);
				//System.out.println("Task Work Order Num 1:"+taskwonum);
				//mboremote.changeStatus("APPR",session.getDate(),"AUTO APPR");
				//System.out.println("Task Work Order Num 1.1:"+taskwonum);
				//mbosetremote.save();
				//System.out.println("Task Work Order Num 2:"+taskwonum);
				/*
				 *	Initiate Workflow
				 */
				//System.out.println("(GLIDEAlarmOpen) Start route ; WO Routing ; "+new java.util.Date() );
				//mbosetremote.setWhere("wonum='"+wonum+"'");
				//mboremote = (WORemote) mbosetremote.getMbo(0);
				//System.out.println("Task Work Order Num 3:"+taskwonum);
				//mboremote.initiateWorkflow("");
				//mbosetremote.save();
				//System.out.println("Task Work Order Num 4:"+taskwonum);
				//System.out.println("(GLIDEAlarmOpen) End route ; WO Routing ; "+new java.util.Date() );
				System.out.println("(GLIDEAlarmOpen) Start route ; WO Routing ; "+new java.util.Date() );
				logger.info("(GLIDEAlarmOpen) Start route ; WO Routing ; "+new java.util.Date() );
				mbosetremote.setWhere("wonum='"+wonum+"'");
				mboremote = (WORemote) mbosetremote.getMbo(0);
				mboremote.initiateWorkflow("");
				mbosetremote.save();
				System.out.println("(GLIDEAlarmOpen) End route ; WO Routing ; "+new java.util.Date() );
				logger.info("(GLIDEAlarmOpen) End route ; WO Routing ; "+new java.util.Date() );	
			}

			/*
			 *	Output the Work ORder ID to file.
			 */
			//System.out.println(new java.util.Date()+" WO Created");
			logger.info("Date/Time Creation :"+ new java.util.Date());
			logger.info("Work Order ID:"+wonum);
			System.out.println("Work Order ID:"+wonum);
			//fileOutput.println("Date/Time Creation :"+ new java.util.Date());
			//fileOutput.println("Work Order ID:"+wonum);
			//fileOutput.println();
			//fileOutput.close();
			//session.disconnect();

			/*	
			 *	Load the JDBC driver
			 */
		    //String driverName = "oracle.jdbc.driver.OracleDriver";
		    //Class.forName(driverName);
    
	        /*	
	         *	Create a connection to the GL_ALARMCLOSE_TEMP_T table
	         */
	        
	        /*String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
	        Connection connection = DriverManager.getConnection(url, DBusername, decDbPassword);
	        Statement statement = connection.createStatement();
			
			statement = connection.createStatement();
			statement.execute("INSERT INTO INT_ROUTE_WO "+
									"VALUES('"+wonum+"','"+Site+"','false')");
			statement.close();
			connection.close();*/
			return true;

			//System.out.println(wonum);	
		}
		catch(MXSystemException mxse)
		{
			logger.error("(GLIDEalarmOpenLoop) MXSystemException "+mxse );
			//session.disconnect();
			return false;
		}
	}

	private static String LookUpVar(String vartype, String varname) throws Exception
	{
		String varumhname=new String();

		PreparedStatement pstmt9 = connection.prepareStatement("SELECT VARUMHNAME "+
			"FROM UMHINTERFACE.INT_LOOKUP "+
			"WHERE VARTYPE ='"+vartype+"' AND VARNAME='"+varname+"' AND VARSITEID='GLIDE'");
		ResultSet rset9 = pstmt9.executeQuery();

		if(rset9.next()){
			varumhname = rset9.getString(1);
		}
		rset9.close();
		pstmt9.close();

		return varumhname;		
	}
}// end GLIDEalarmOpenLoop class
 