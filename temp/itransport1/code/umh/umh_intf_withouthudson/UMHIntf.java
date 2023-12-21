/*
 *
 *	Filename: UMHping.java
 *
 */

import java.io.*;
import UMH.*;

import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import org.omg.CosNaming.NamingContextPackage.*; 
import java.util.*;
import java.sql.*;
import java.text.*;

public class UMHIntf extends Thread
{
	/*	
	 *	This function will run periodically to test the connection between
	 *	UMH and i-transport. The interval between each test is 30 secs
	 *	and this interval is configurable.
	 *	If there any connection fail, where the UMH_ITPT_PING method return
	 *	false or throws an exception, it will try to re test the connection
	 *	for the second time. If UMH_ITPT_PING method return false or throws an exception
	 *	in the second retry, then it will be confirm as connection fail.
	 *	
	 *	
	 *	@Author 			Thien Thau Huang
	 *	@Date Created		09 Nov 2004
	 *
	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2007/09/10 02:56:52 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: UMHIntf.java,v $
 	 *	@Revision History Revision 1.4  2007/09/10 02:56:52  thauhuang
 	 *	@Revision History athau20070910 : update sent work order status based on timestamp
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2006/04/04 07:09:49  thauhuang
 	 *	@Revision History athau20060404 : update those wo have been send in batch instead of update one record at one time. Function changed : UMHWoSent()
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2006/02/08 02:45:45  thauhuang
 	 *	@Revision History athau20060208 : Add ' in front of each ' during execution of SQL statement
 	 *	@Revision History
 	 *	@Revision History Revision 1.8  2006/02/08 02:43:31  thauhuang
 	 *	@Revision History athau20060208 : Add ' in front of each ' during execution of SQL statement
 	 *	@Revision History
 	 *	@Revision History Revision 1.7  2005/06/07 03:32:22  thauhuang
 	 *	@Revision History athau20050607 : added cvs revision,date modified, modify by author and revision history log information.
 	 *	@Revision History
 	 *
	 */
	static ORB orbThread; 
	private String stateThread;
	private static String [] argsInput;

	static UMHIntf dupAlarmListT1;
	static UMHIntf ftpRetryT1;
	static UMHIntf smsSentT1;
	static UMHIntf woSentT1;
	static UMHIntf UMHServerT1;

	private static boolean stopThread;
	private static boolean stopDupAlarm;
	private static boolean stopFtpRetry;
	private static boolean stopSmsSent;
	private static boolean stopWoSent;
	private static boolean init;

	private static long downtime;
	private static long uptime;

	static Process UMHserver;

	private static String umhEquipmentCode = "";
	private static String umhFailureCode = "";
	private static String umhProblemCode = "";

	public UMHIntf(String state,ORB orb,String [] args)
	{
		stateThread=state;
		orbThread = orb;
		argsInput=args;
	}

	public void run(){
		
		if(stateThread.equalsIgnoreCase("1")){
			while(!stopDupAlarm){
				UMHDupAlarmList();	
			}
		}
		else if(stateThread.equalsIgnoreCase("2")){
			while(!stopFtpRetry){
				UMHFtpRetry();	
			}
		}
		else if(stateThread.equalsIgnoreCase("3")){
			while(!stopSmsSent){
				UMHSmsSent();
			}
		}
		else if(stateThread.equalsIgnoreCase("4")){
			while(!stopWoSent){
				UMHWoSent();
			}
		}
		else if(stateThread.equalsIgnoreCase("5")){
			Server();
		}
	}

	public static void main(String [] args)
	{
		Connection connection = null;

		ORB orbmain = ORB.init(args,null);

		String intervalPing = new String();
		String initTimeInterval = new String();
		String dup_alarm_send_wait_time = new String();
		String serverName = new String();
		String portNumber = new String();
		String sid = new String();
		String DBusername = new String();
		//String DBpassword = new String();
		String encDbPassword = new String();
		String decDbPassword = new String();

		String nameService = new String();
		String serverObject = new String();
		String UMHserverObject = new String();

		String UMHServer = new String();
				
		int count = 0;
		String dirLog = new String();
		try{
			/*
	         *	Get the time interval of each message from 
	         *	properties file in umh.properties
	         */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);
			
			
			intervalPing = pt.getProperty("PTY_INTERVAL_PING");
			System.out.println("(PING) Ping Interval :"+intervalPing);
			
			initTimeInterval = pt.getProperty("PTY_STARTUPTIME");
			System.out.println("(PING) Initialisation Interval :"+initTimeInterval);			
			
			dup_alarm_send_wait_time = pt.getProperty("PTY_DUPALARM_SEND_WAIT_TIME");
			
			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		//DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");
	 		
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");
			
	 		nameService = pt.getProperty("PTY_NAMINGSERVICE");
	 		serverObject = pt.getProperty("PTY_ITPTSERVEROBJECT");
	 		UMHserverObject = pt.getProperty("PTY_UMHSERVEROBJECT");
	 		
	 		UMHServer=pt.getProperty("PTY_UMHSERVER");
	 		dirLog = pt.getProperty("PTY_DIR_LOG");
	 		
	 		umhEquipmentCode  = pt.getProperty("PTY_UMH_EQUIPMENTCODE");
	 		umhFailureCode  = pt.getProperty("PTY_UMH_FAILURECODE");
	 		umhProblemCode  = pt.getProperty("PTY_UMH_PROBLEMCODE");

	 		if (umhEquipmentCode != null) 
	 			umhEquipmentCode = umhEquipmentCode.trim();
	 		
	 		if (umhFailureCode != null) 
	 			umhFailureCode = umhFailureCode.trim();

	 		if (umhProblemCode != null) 
	 			umhProblemCode = umhProblemCode.trim();

	 		configStream.close();
		}catch(IOException ioe){
			System.out.println("IO Exception :"+ioe);
		}
		
		/*
		 *	Start UMH Server
		 */
//		String [] args1 ={"-Dvbroker.agent.enableLocator=false -DORBDefaultInitRef=corbaloc::athau:21000"};
//		ORB orbServer = ORB.init(args1,null);
//		try{
//			
//			Runtime rt = Runtime.getRuntime();
////			//UMHserver = rt.exec("runServer.bat");
////			UMHserver = rt.exec("vbj -Dvbroker.agent.enableLocator=false -DORBDefaultInitRef=corbaloc::10.66.18.200:21000 Server");
////			UMHServerT1= new UMHIntf("5",orbServer);
////			UMHServerT1.start();
//			UMHserver = rt.exec(UMHServer);
//			System.out.println("(Server) Start :"+UMHServer);
//			Thread.sleep(30000);
//
//		}catch(IOException ioe){
//			System.out.println("Start Server Exception Error :"+ioe);
//		}catch(InterruptedException ite){
//			System.out.println("Start Server Interrupted Exception Error :"+ite);
//		}
		/*
		 *	UMH Server Started
		 */
		 
//		try{
//			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
//			java.util.Date now = new java.util.Date();
//			String dailylogDate=simpledateformat.format(now);
//			FileWriter fileUmhlogin= new FileWriter(".//UMH_ITPT_PING"+dailylogDate+".txt",true);
//			PrintWriter fileOutputUmhlogin = new PrintWriter(fileUmhlogin);
//			
//			boolean loginSuccess = UMHLogin.UMHLoginITPT(args,orbmain);
//			System.out.println("LOGIN :"+loginSuccess);
//			//System.out.println("Args[] :"+args[0]);
//			while(!loginSuccess){
//				try{
//					System.out.println("LOGIN :"+loginSuccess);
//					Thread.sleep(60000);
//					loginSuccess = UMHLogin.UMHLoginITPT(args,orbmain);	
//					fileOutputUmhlogin.println("Date/Time Login :"+new java.util.Date());
//					fileOutputUmhlogin.println("Status Login :"+loginSuccess);
//					fileOutputUmhlogin.flush();
//				}catch(InterruptedException ie){
//					System.out.println("(PING) Interrupted Exception :"+ie);
//				}
//				
//			}
//			fileOutputUmhlogin.println();
//			fileOutputUmhlogin.close();	
//		}catch(IOException ioe){
//			System.out.println("(PING) Login IO Exception :"+ioe);
//		}
		
		/*
		 *	Link Initialisation
		 */
				
		stopThread = true;
		stopDupAlarm = true;
		stopFtpRetry = true;
		stopSmsSent = true;
		stopWoSent = true;
		init = true;
		
		dupAlarmListT1 = new UMHIntf("1",orbmain,args);
		ftpRetryT1 = new UMHIntf("2",orbmain,args);
		smsSentT1 = new UMHIntf("3",orbmain,args);
		woSentT1 = new UMHIntf("4",orbmain,args);
		
		dupAlarmListT1.start();
		ftpRetryT1.start();
		smsSentT1.start();
		woSentT1.start();

		UMHLinkInitialisation(args,orbmain); 

	    String datetime = new String();
		while(true)
		{
			try
			{
				/*
				 *	Initialize the ORB
				 */
				//System.out.println("(PING) Resolving the root Naming Context");			
				org.omg.CORBA.Object obj = 
					orbmain.resolve_initial_references(nameService);			
				
				NamingContextExt context =
					NamingContextExtHelper.narrow(obj);
					
				String name = serverObject;
				System.out.println("(PING) Resolving name: "+name);
				//System.out.println(name);
				org.omg.CORBA.Object object = context.resolve_str(name);
				System.out.println("(PING) Object resolved");
				UMH.UMH_ITPT UMHitpt = UMH.UMH_ITPTHelper.narrow(object);

				/*
				 *	Load the JDBC driver
				 */
		        String driverName = "oracle.jdbc.driver.OracleDriver";
		        Class.forName(driverName);
			    String url = new String();
			    Statement statement = null;
			    PreparedStatement pstmt = null;
			    ResultSet rset =null;
			    String SQLstatement = new String();

			    do
			    {
			    	/*
			         *	Create a connection to the database
			         */
			        url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
			        connection = DriverManager.getConnection(url, DBusername, decDbPassword);
			        statement = connection.createStatement();

					/*
			         *	Connection Test from ITPT
			         */	        	
			        pstmt = connection.prepareStatement("SELECT TO_CHAR(SYSDATE,'YYYY-MM-DD HH24:MI:SS') FROM DUAL");

			        /*
			         *	Get System Date/Time
			         */
			        rset = pstmt.executeQuery();
			        rset.next();
			        datetime = rset.getString(1);

			        System.out.println("(PING) :" +datetime);

			        SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
			        statement.executeUpdate(SQLstatement);

					try{
						SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
						java.util.Date now = new java.util.Date();
						String dailylogDate=simpledateformat.format(now);
						FileWriter fileUmhPing = new FileWriter(dirLog+"UMH_ITPT_PING"+dailylogDate+".txt",true);
						PrintWriter fileOutputUmhPing = new PrintWriter(fileUmhPing);
		
						boolean PingSuccess=UMHitpt.UMH_ITPT_PING();

						if(PingSuccess)
						{
							System.out.println("(PING) : receive "+PingSuccess);
							SQLstatement = "INSERT INTO UMH_PING_TEMP_T VALUES('"+ datetime+"','true')";
							statement.executeUpdate(SQLstatement);

							PreparedStatement p1stmt= connection.prepareStatement("SELECT WORK_ORDER_ID,EQPSTATUSSEQ,PROCESSEDOK,STATUS " +
									"FROM UMHINTERFACE.ITPT_EQPSTATUS_TEMP_T "+
									"WHERE EQUIPMENT_CODE='"+umhEquipmentCode+"' AND FAILURECLASS = '"+umhFailureCode+"' "+
									"AND LOGDATETIME = (SELECT MAX(LOGDATETIME) "+
											"FROM UMHINTERFACE.ITPT_EQPSTATUS_TEMP_T "+
											"WHERE EQUIPMENT_CODE ='"+umhEquipmentCode+"' AND FAILURECLASS = '"+umhFailureCode+"')");

							ResultSet r1set = p1stmt.executeQuery();
				        	if(r1set.next())
				        	{
				        		String wonum = r1set.getString(1);
				        		wonum = (wonum == null || "null".equalsIgnoreCase(wonum)) ? "" : wonum;

				        		String processedOK = r1set.getString(3);
				        		String status = r1set.getString(4);

				        		System.out.println("processedOK = "+ processedOK + ", status = "+ status);
				        		if ("true".equalsIgnoreCase(processedOK) && "false".equalsIgnoreCase(status))
				        		{
					        		PreparedStatement p2stmt = connection.prepareStatement("SELECT UMHINTERFACE.EQPSTATUSSEQ.NEXTVAL FROM DUAL");
									ResultSet r2set = p2stmt.executeQuery();
									if (r2set.next()) 
									{
										int seqNo = r2set.getInt(1);

										//Insert into ITPT_ALARMCLOSE_TEMP_T
										SQLstatement = "INSERT INTO ITPT_ALARMCLOSE_TEMP_T VALUES('"+ datetime+"','"+wonum+"','"+datetime+"', 'false')";
										statement.executeUpdate(SQLstatement);

										//Suharman 12/01/2011 : Insert into ITPT_EQPSTATUS_TEMP_T table with status = 'true'
										SQLstatement = "INSERT INTO UMHINTERFACE.ITPT_EQPSTATUS_TEMP_T VALUES('"+ datetime+"','true','"+umhEquipmentCode+"','"+datetime +"','"+wonum+"'," +
												       "'true','"+umhFailureCode+"','"+umhProblemCode+"','"+seqNo+"')";

								        statement.executeUpdate(SQLstatement);
									}
									
									if (r2set!=null)
										r2set.close();

									if (p2stmt != null)
										p2stmt.close();
				        		}
				        	}
				        	
				        	if (r1set!=null)
								r1set.close();

							if (p1stmt != null)
								p1stmt.close();

							fileOutputUmhPing.println("Date :"+new java.util.Date()+", Reply Return true");
							fileOutputUmhPing.println();
						}
						else if(!PingSuccess)
						{
							System.out.println("(PING) : receive "+!PingSuccess);
							SQLstatement = "INSERT INTO UMH_PING_TEMP_T VALUES('"+ datetime+"','false')";

							statement.executeUpdate(SQLstatement);

							UMHLogin.UMHLoginITPT(args,orbmain);
							fileOutputUmhPing.println("Date :"+new java.util.Date()+", Reply Return false");
							fileOutputUmhPing.println();
						}

						fileOutputUmhPing.close();	
					}
					catch(IOException ioe)
					{
						System.out.println("(PING) IOException :UMH_ITPT_PING.txt :"+ioe);
					}

					/*
					 *	Perform Self Ping
					 */
					boolean selfpingUmh = false;
					try
					{
						// Initialize the ORB

						//System.out.println("(selfPing) :Resolving the root Naming Context");
						org.omg.CORBA.Object objUmh = 
							orbmain.resolve_initial_references(nameService);
						NamingContextExt contextUmh =
							NamingContextExtHelper.narrow(objUmh);
						
						//System.out.println("(selfPing) : NameService "+nameService);
						//String name = "UMHMAIN/UMH/itpt_umh";
						String nameUmh = UMHserverObject;
						System.out.println("(selfPing) :Resolving name: "+nameUmh);
						//System.out.println("(selfPing) : Server Object "+nameUmh);
						org.omg.CORBA.Object objectUmh = contextUmh.resolve_str(nameUmh);
						System.out.println("(selfPing) :Object resolved");
						UMH.ITPT_UMH ITPTumh = UMH.ITPT_UMHHelper.narrow(objectUmh);

						ITPTumh.ITPT_UMH_PING();

						Runtime.getRuntime().gc();
						System.gc();
						selfpingUmh = true;
					}
					catch(Exception e)
					{
						try
						{
							SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
							java.util.Date now = new java.util.Date();
							String dailylogDate=simpledateformat.format(now);
							FileWriter fileUmh = new FileWriter(".//ERRORLOG//UMHSelfPingExceptionError"+dailylogDate+".txt",true);
							PrintWriter fileOutputUmh = new PrintWriter(fileUmh);
							System.out.println("Exception Error :"+e);
							fileOutputUmh.println("Date :"+new java.util.Date()+"Exception Error :"+e);
							fileOutputUmh.println();
							fileOutputUmh.close();				
						}
						catch(IOException ioe)
						{
							System.out.println(ioe);
						}// end catch (IOException ioe)
						Runtime.getRuntime().gc();
						System.gc();
						selfpingUmh = false;
					}
					/*
					 *	Finish Perform Self Ping
					 */

					System.out.println("(Ping) Self Ping :"+selfpingUmh);

					if(!selfpingUmh)
					{
						stopThread=true;
						stopDupAlarm = true;
						stopFtpRetry = true;
						stopSmsSent = true;
						stopWoSent = true;
						Thread.sleep(60000);
						boolean initSuccess = UMHLinkInitialisation(args,orbmain);
					}

					/*
					 *	Check if any of the Client Thread is dead
					 *	Restore back if dead.
					 */
					if(!woSentT1.isAlive()){
						woSentT1 = new UMHIntf("4",orbmain,args);
						woSentT1.start();
					}

					if(!dupAlarmListT1.isAlive()){
						dupAlarmListT1 = new UMHIntf("1",orbmain,args);
						dupAlarmListT1.start();
					}

					if(!smsSentT1.isAlive()){
						smsSentT1 = new UMHIntf("3",orbmain,args);
						smsSentT1.start();
					}
					
					if(!ftpRetryT1.isAlive()){
						ftpRetryT1 = new UMHIntf("2",orbmain,args);
						ftpRetryT1.start();
					}

			        rset.close();
			        rset = null;
			        pstmt.close();

					/*
					 *	Reset count of number of retry connection test 
					 *	after connection failure
					 */
					count=0;

					/*
					 *	The timeout for the next ping
					 */
					Thread.sleep(Integer.parseInt(intervalPing));
					//count++;
					System.out.println("(PING) Count :"+count);
					System.gc();
					Runtime.getRuntime().gc();

					if (statement != null)
						statement.close();
					if (connection != null)
						connection.close();
			    }
			    while(true);

			}
			catch (ClassNotFoundException e) 
			{
		    	System.out.println("(PING) :Class Not Found Exception :"+e);
		        // Could not find the database driver
		    } 
			catch (SQLException e) 
			{
		        System.out.println("(PING) :SQL Exception :"+e);
		        // Could not connect to the database
		    }
			catch(InterruptedException x)
		    {
				System.out.println("(PING) :Interrupted Exception :"+x);	
			}
			catch(SystemException e)
			{
				System.out.println("(PING) : System Exception :"+e);

				String errorMsg = e.getMessage();
				System.out.println("instanceof CORBA = "+ e.getLocalizedMessage());
				System.out.println("errorMsg = "+ errorMsg);
				if (errorMsg != null && errorMsg.indexOf("java.net.ConnectException") != -1)
				{
					createWorkorderUponLinkDown(connection, serverName, portNumber, sid, DBusername, decDbPassword,
                                                umhEquipmentCode, umhFailureCode, umhProblemCode, dirLog);
				}

				System.gc();
				Runtime.getRuntime().gc();

				count++;
				System.out.println("Count :"+count);
			}
			catch (UserException e)
			{
				System.out.println("(PING) :We have a problem..." + e);
				System.gc();

				count++;
				System.out.println("Count :"+count);
			}
			finally
			{
				System.gc();
				Runtime.getRuntime().gc();
				try
				{
					if(count==2)
					{	
						stopThread=true;
						stopDupAlarm = true;
						stopFtpRetry = true;
						stopSmsSent = true;
						stopWoSent = true;
						System.out.println("(PING) :To do Initialisation");
				 		
				 		//System.out.println(woSentT1.isAlive());
				 		downtime = System.currentTimeMillis();
						Thread.sleep(Integer.parseInt(initTimeInterval));
						count=0;

						/*
						 *	Link Initialisation
						 *
						 */
						boolean initSuccess = UMHLinkInitialisation(args,orbmain);
					}
					else
					{
						boolean loginSuccessRetry = UMHLogin.UMHLoginITPT(args,orbmain);
		
						//stopThread=true;

						//while(!loginSuccessRetry){
						//	try{
						//		Thread.sleep(20000);
						//  	loginSuccessRetry = UMHLogin.UMHLoginITPT(args);	
						//	}catch(InterruptedException ie){
						//		System.out.println("(PING) :Interrupted Exception :"+ie);
						//	}
						//}

						if(!woSentT1.isAlive()){
							woSentT1 = new UMHIntf("4",orbmain,args);
							woSentT1.start();
						}

						Thread.sleep(3000);

						if(!dupAlarmListT1.isAlive()){
							dupAlarmListT1 = new UMHIntf("1",orbmain,args);
							dupAlarmListT1.start();
						}

						Thread.sleep(3000);

						if(!smsSentT1.isAlive())
						{
							smsSentT1 = new UMHIntf("3",orbmain,args);
							smsSentT1.start();
						}

						Thread.sleep(3000);

						if(!ftpRetryT1.isAlive())
						{
							ftpRetryT1 = new UMHIntf("2",orbmain,args);
							ftpRetryT1.start();
						}

						System.out.println("(Ping) :Retry to rebind again");
						Thread.sleep(Integer.parseInt(intervalPing));
					}

					//stopThread=false;
				}
				catch(InterruptedException x)
				{
					System.out.println(x);
				}// end catch(InterruptedException x)
			}// end finally
		}
	}

	public static void UMHDupAlarmList()
	{
		Connection connection = null;

		String minWaitTime = "3000";
		String bufferlimit = new String();

 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		//String DBpassword=new String();
 		String encDbPassword = new String();
		String decDbPassword = new String();

		String nameService = new String();
		String serverObject = new String();
		int SeqNo=0;
		String dup_alarm_send_wait_time = new String();
		//System.out.println("DUPAALRMLSIT");
		String dirLog = new String();

		try
		{
			/*
	         *	Get the time interval of each message from 
	         *	properties file in umh.properties
	         */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
			minWaitTime = pt.getProperty("PTY_MIN_WAIT_TIME");
			//System.out.println("Min Wait Time :"+minWaitTime);
			
			bufferlimit = pt.getProperty("PTY_BUFFER_DUP_ALARM_LIST");
			//System.out.println("Buffer Limit :"+bufferlimit);

			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		//DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");
	 		
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");
			//str_args = pt.getProperty("PTY_STR_ARGS");
			//vb_servername = pt.getProperty("PTY_VB_SERVERNAME");
			//vb_portnum = pt.getProperty("PTY_VB_PORTNUM");
			//vb_nameserver=pt.getProperty("PTY_VB_NAMESERVER");

	 		nameService = pt.getProperty("PTY_NAMINGSERVICE");
	 		serverObject = pt.getProperty("PTY_ITPTSERVEROBJECT");
	 		dup_alarm_send_wait_time = pt.getProperty("PTY_DUPALARM_SEND_WAIT_TIME");
	 		dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}
		catch(IOException ioe)
		{
			System.out.println("(DUPA) :IO Exception :"+ioe);
		}

		try
		{
			/*
			 *	Sleep time
			 */
			if(init){
				Thread.sleep(Integer.parseInt(dup_alarm_send_wait_time));	
			}
			init = false;

			//do{	
				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file2 = new FileWriter(dirLog+"UMH_ITPT_DUP_ALARM_LIST"+dailylogDate+".txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				/*
				 *	Initialize the ORB
				 */
				//System.out.println("(DUPA) : Resolving the root Naming Context");
				org.omg.CORBA.Object obj = 
					orbThread.resolve_initial_references(nameService);
				NamingContextExt context =
					NamingContextExtHelper.narrow(obj);
				
				String name = serverObject;
				System.out.println("(DUPA) : Resolving name: "+name);
				//System.out.println("(DUPA) :"+name);
				org.omg.CORBA.Object object = context.resolve_str(name);
				System.out.println("(DUPA) : Object resolved");
				UMH.UMH_ITPT UMHitpt = UMH.UMH_ITPTHelper.narrow(object);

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
		        PreparedStatement pstmt = connection.prepareStatement("SELECT TO_CHAR(SYSDATE,'YYYY-MM-DD HH24:MI:SS') FROM DUAL");

		        /*
		         *	Get System Date/Time
		         */
		        ResultSet rset = pstmt.executeQuery();
		        rset.next();
		        String datetime = rset.getString(1);
		        rset.close();
		        rset = null;
		        pstmt.close();

		        System.out.println("(DUPA) "+datetime);

		        String SQLstatement = new String();
		        SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
		        statement.executeUpdate(SQLstatement);

				/*
				 *	Get the Alarm_ID which is havent sent to ITPT
				 */
				pstmt = connection.prepareStatement("SELECT DISTINCT(SEQUENCENO) FROM "+
					"UMH_DUP_ALARM_LIST_TEMP_T "+
					"WHERE SENTOK = 'false'");
				rset = pstmt.executeQuery();

				/*
				 *	Get total number of Duplicated alarm list
				 */
				int countDUPAlarmList=0;
				String [] countDupAlarm = new String[Integer.parseInt(bufferlimit)];
				while(rset.next()&&countDUPAlarmList< Integer.parseInt(bufferlimit)){
					countDupAlarm[countDUPAlarmList] = rset.getString(1);
					System.out.println("count count: "+countDupAlarm[countDUPAlarmList]);
					countDUPAlarmList++;
				}	
			
				//rset = pstmt.execute

				System.out.println("DUP AlARM COUNT :"+countDUPAlarmList);

				PreparedStatement pstmt4 = connection.prepareStatement("SELECT COUNT(DISTINCT(SEQUENCENO)) FROM "+
					"UMH_DUP_ALARM_LIST_TEMP_T "+
					"WHERE SENTOK = 'false'");
				ResultSet rset4 = pstmt4.executeQuery();
				rset4.next();
				String countnum = rset4.getString(1);

				//System.out.println("DUP AlARM COUNT FROM SELECT STMT:"+countnum);
				UMH.DupAlarmWOList[] uDupALBulk = new UMH.DupAlarmWOList[countDUPAlarmList];

				//Thread.sleep(20000);
				
				//fileOutput.flush();
				
				//file2 = new FileWriter(".//UMH_ITPT_DUP_ALARM_LIST.txt",true);
				//fileOutput = new PrintWriter(file2);
				//fileOutput.println("DUP AlARM COUNT :"+countDUPAlarmList);
				//fileOutput.close();
				//fileOutput.flush();
				/*
				 *	Re-Execute Query	
				 */
				rset = pstmt.executeQuery();
				int AlarmList = 0;

				boolean sendDupAlarmList2Itpt = false;
				/*
				 *	Get Duplicated Alarm data and put into DupAlarmWOList Object
				 */
		        while(rset.next() && AlarmList<countDUPAlarmList)
		        {
		        	//file2 = new FileWriter(".//UMH_ITPT_DUP_ALARM_LIST.txt",true);
		        	//fileOutput = new PrintWriter(file2);
		        	UMH.DupAlarmWOList uDupAL1 = new UMH.DupAlarmWOList();
		        	UMH.GenericAlarmOpen uGeAlOp1 = new UMH.GenericAlarmOpen();

		        	SeqNo = rset.getInt(1);
		        	//System.out.println(SeqNo);

		        	pstmt = connection.prepareStatement("SELECT * FROM "+
						"UMH_DUP_ALARM_LIST_TEMP_T "+
						"WHERE SEQUENCENO = '"+SeqNo+"'");
					ResultSet rset1 = pstmt.executeQuery();

					/*
					 *	Get total number of Work Order List for the corresponding Alarm ID
					 */
					int countWOList = 0;
					while(rset1.next()){
						countWOList++;
					}

					System.out.println("TOTAL WORK ORDER :"+countWOList);

					//Thread.sleep(20000);
					/*
					 *	Create Work Order List string array
					 */
					String WO_ID_LIST[] = new String[countWOList];
					rset1 = pstmt.executeQuery();

					/*
					 *	Put the Work Order List into string array
					 */
					int WO_ID = 0;
					while(rset1.next())
					{
						System.out.println("(DUPA) Duplicate Work Order ID :"+rset1.getString(18));
						fileOutput.println("Duplicate Work Order ID :"+rset1.getString(18));

						WO_ID_LIST[WO_ID] = rset1.getString(18);
						WO_ID++;
					}

			        rset1 = pstmt.executeQuery();
			        rset1.next();

					SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

					/*
					 *	Put only one of the record into Generic Alarm object
					 *	as the data of this Generic Alarm object has
					 *	duplicated Alarm.
					 */
					//long RptTime = sdf.parse(rset1.getString(10)).getTime();
					//long AlarmStartTime = sdf.parse(rset1.getString(11)).getTime();
					//long CallerTime = sdf.parse(rset1.getString(16)).getTime();

					String RptTimeString = rset1.getString(10);
					System.out.println("(DUPA) :Reported Time :"+RptTimeString);
					long RptTime = 0;
					if(RptTimeString==null)
					{
						uGeAlOp1.RptTime=0;
					}
					else
					{
						RptTime = sdf.parse(RptTimeString).getTime();
						uGeAlOp1.RptTime=RptTime;	
					}
					fileOutput.println("Reported Time :"+uGeAlOp1.RptTime);

					long AlarmStartTime = 0;
					String AlarmStartTimeString = rset1.getString(11);
					System.out.println("(DUPA) : Alarm Start Time :"+AlarmStartTimeString);
					if(AlarmStartTimeString==null)
					{
						uGeAlOp1.AlarmStartTime=0;
					}
					else
					{
						AlarmStartTime=sdf.parse(AlarmStartTimeString).getTime();
						uGeAlOp1.AlarmStartTime= AlarmStartTime;	
					}
					fileOutput.println("Alarm Start Time :"+uGeAlOp1.AlarmStartTime);

					uGeAlOp1.AssetCode=rset1.getString(2);
					System.out.println("(DUPA) : Asset Code :"+uGeAlOp1.AssetCode);
					if(uGeAlOp1.AssetCode==null)
					{
						uGeAlOp1.AssetCode="";
					}
					fileOutput.println("Asset Code :"+uGeAlOp1.AssetCode);

					uGeAlOp1.RptFailureClass=rset1.getString(4);
					System.out.println("(DUPA) : Reported Failure Class :"+uGeAlOp1.RptFailureClass);
					if(uGeAlOp1.RptFailureClass==null)
					{
						uGeAlOp1.RptFailureClass="";
					}
					fileOutput.println("Reported Failure Class :"+uGeAlOp1.RptFailureClass);

					uGeAlOp1.RptProblemCode=rset1.getString(3);
					System.out.println("(DUPA) : Reported Problem Code :"+uGeAlOp1.RptProblemCode);
					if(uGeAlOp1.RptProblemCode==null)
					{
						uGeAlOp1.RptProblemCode="";
					}
					fileOutput.println("Reported Problem Code :"+uGeAlOp1.RptProblemCode);

					uGeAlOp1.AlarmID=rset1.getString(5);
					System.out.println("(DUPA) : Alarm ID :"+uGeAlOp1.AlarmID);
					if(uGeAlOp1.AlarmID==null){
						uGeAlOp1.AlarmID="";
					}
					fileOutput.println("Alarm ID :"+uGeAlOp1.AlarmID);
				
					uGeAlOp1.WODesc=rset1.getString(6);
					System.out.println("(DUPA) : WO Description :"+uGeAlOp1.WODesc);
					if(uGeAlOp1.WODesc==null)
					{
						uGeAlOp1.WODesc="";
					}
					fileOutput.println("WO Description :"+uGeAlOp1.WODesc);

					uGeAlOp1.Remarks=rset1.getString(13);
					System.out.println("(DUPA) : Remarks :"+uGeAlOp1.Remarks);
					if(uGeAlOp1.Remarks==null)
					{
						uGeAlOp1.Remarks="";
					}
					fileOutput.println("Remarks :"+uGeAlOp1.Remarks);

					uGeAlOp1.RptBy=rset1.getString(7);
					System.out.println("(DUPA) : Reported By :"+uGeAlOp1.RptBy);
					if(uGeAlOp1.RptBy==null)
					{
						uGeAlOp1.RptBy="";
					}
					fileOutput.println("Reported By :"+uGeAlOp1.RptBy);

					String OriginString = rset1.getString(8);
					System.out.println("(DUPA) : Origin :"+OriginString);
					if(OriginString==null)
					{
						uGeAlOp1.Origin=0;
					}
					else
					{
						uGeAlOp1.Origin=rset1.getShort(8);	
					}
					fileOutput.println("Origin :"+uGeAlOp1.Origin);

					String ConfirmFlag = rset1.getString(9);
					System.out.println("(DUPA) : Confirm Flag :"+ConfirmFlag);
					if("true".equalsIgnoreCase(ConfirmFlag))
					{
						uGeAlOp1.ConfirmFlag = true;	
					}
					else if("false".equalsIgnoreCase(ConfirmFlag))
					{
						uGeAlOp1.ConfirmFlag = false;	
					}
					fileOutput.println("Confirm Flag :"+uGeAlOp1.ConfirmFlag);

					String WOPriorityString = rset1.getString(12);
					System.out.println("(DUPA) : WO Priority :"+WOPriorityString);
					if(WOPriorityString==null)
					{
						uGeAlOp1.WOPriority=0;
					}
					else
					{
						uGeAlOp1.WOPriority=rset1.getShort(12);
					}
					fileOutput.println("WO Priority :"+uGeAlOp1.WOPriority);
			
					uGeAlOp1.CallerName=rset1.getString(14);
					System.out.println("(DUPA) : Caller Name :"+uGeAlOp1.CallerName);
					if(uGeAlOp1.CallerName==null)
					{
						uGeAlOp1.CallerName="";
					}
					fileOutput.println("Caller Name :"+uGeAlOp1.CallerName);

					uGeAlOp1.CallerContactNo =rset1.getString(15);
					System.out.println("(DUPA) : Caller Contact No :"+uGeAlOp1.CallerContactNo);
					if(uGeAlOp1.CallerContactNo==null)
					{
						uGeAlOp1.CallerContactNo="";
					}
					fileOutput.println("Caller Contact No :"+uGeAlOp1.CallerContactNo);

					long Caller_Time = 0;
					String CallerTimeString = rset1.getString(16);
					System.out.println("(DUPA) : Caller Time String :"+CallerTimeString);
					if(CallerTimeString==null)
					{
						uGeAlOp1.CallerTime=0;
					}
					else
					{
						uGeAlOp1.CallerTime = sdf.parse(CallerTimeString).getTime();	
					}
					fileOutput.println("Caller Time :"+uGeAlOp1.CallerTime);

					uGeAlOp1.CSOName =rset1.getString(17);
					System.out.println("(DUPA) : CSO Name :"+uGeAlOp1.CSOName);
					if(uGeAlOp1.CSOName==null){
						uGeAlOp1.CSOName="";
					}
					fileOutput.println("CSO Name :"+uGeAlOp1.CSOName);	

					uDupAL1.WOIDs = WO_ID_LIST;
					uDupAL1.AlarmObj = uGeAlOp1;

					uDupALBulk[AlarmList] = uDupAL1;
					AlarmList++;

					rset1.close();
			        System.out.println("TOTAL WORK ORDER in CORBA object :"+AlarmList);
			        //Thread.sleep(20000);
			        sendDupAlarmList2Itpt = true;
			        
			        System.out.println("(DUPA) :"+datetime);
					fileOutput.println("DATE/TIME DUP ALARM LIST SENT :"+datetime);
					fileOutput.println();
			        fileOutput.flush();
			        //SQLstatement= "UPDATE UMH_DUP_ALARM_LIST_TEMP_T "+
			        //		"SET  SENTOK='true' "+
			        //		"WHERE SEQUENCENO = '"+SeqNo+"'";
			        //
			        //statement.executeUpdate(SQLstatement);

			        //fileOutput.close();		        	
		        }

		        //file2 = new FileWriter(".//UMH_ITPT_DUP_ALARM_LIST.txt",true);
		        //fileOutput = new PrintWriter(file2);

		        rset.close();
		        rset = null;
		        pstmt.close();

				/*
				 *	Call UMT_ITPT_DUP_ALARM_LIST method to send 
				 *	all the duplicated alarm list to i-transport
				 *	if sendDupAlarmList = true, then there is message to be
				 *	send to i-transport and vice versa
				 */
				long startTime=0;
				long endTime=0;
				long intervalTime=0;
				boolean returnValue = false;
				boolean relogin = false;
				if(sendDupAlarmList2Itpt)
				{
					startTime = System.currentTimeMillis();
					returnValue = UMHitpt.UMH_ITPT_DUP_ALARM_LIST(uDupALBulk);
					if(!returnValue){
						relogin=true;
					}
					endTime = System.currentTimeMillis();

					intervalTime=endTime-startTime;
				}

				/* 
				 *	Update SENTOK field to true to indicate
				 * 	the Message Sent is successful
				 */
				if(returnValue)
				{
					for(int countMessage1=0;countMessage1<uDupALBulk.length;countMessage1++)
					{
						//SQLstatement= "UPDATE UMH_DUP_ALARM_LIST_TEMP_T "+
						//		"SET  SENTOK='true' "+
						//		"WHERE SEQUENCENO = '"+SeqNo+"'";
						SQLstatement= "UPDATE UMH_DUP_ALARM_LIST_TEMP_T "+
								"SET  SENTOK='true' "+
								"WHERE SEQUENCENO = '"+countDupAlarm[countMessage1]+"'";

						statement.executeUpdate(SQLstatement);

						//System.out.println(SQLstatement);
						//Thread.sleep(10000);
					}	
				}
				if(relogin)
				{
					boolean loginSuccess = UMHLogin.UMHLoginITPT(argsInput,orbThread);
				}

				fileOutput.close();
				statement.close();
				connection.close();

				/*
				 *
				 */	
				long minWaitTimeLong = Long.parseLong(minWaitTime);
				long sleepTime =minWaitTimeLong -intervalTime;

				if(sleepTime>0)
				{
					minWaitTimeLong=sleepTime;
				}
				else
				{
					minWaitTimeLong=0;
				}
				System.out.println("(DUPA) Min_Wait_Time :"+minWaitTimeLong);
				Thread.sleep(minWaitTimeLong);
				System.gc();
				Runtime.getRuntime().gc();	
				//}while(true);
		}
		catch(Exception e)
		{
			System.out.println("(DUPA) : Exception Error:"+e);
			try
			{
				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file2 = new FileWriter(".//ERRORLOG//UMHdupAlarmExceptionErrorLog"+dailylogDate+".txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				//System.out.println(e);
				fileOutput.println("Date :"+new java.util.Date()+"Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();				
			}
			catch(IOException ioe)
			{
				System.out.println(ioe);	
			}// end catch (IOException ioe)
			System.gc();
			Runtime.getRuntime().gc();
		}
	}

	public static void  UMHFtpRetry()
	{
		Connection connection = null;

		String minWaitTime = "3000";

 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		//String DBpassword=new String();
 		String encDbPassword = new String();
		String decDbPassword = new String();

 		String nameService = new String();
		String serverObject = new String();
		String dirLog = new String();		
		try
		{
			/*
	         *	Get the time interval of each message from 
	         *	properties file in umh.properties
	         */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
			minWaitTime = pt.getProperty("PTY_MIN_WAIT_TIME");
			//System.out.println("(FTPR) Min Wait Time :"+minWaitTime);

			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		//DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");
	 		
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");
			//str_args = pt.getProperty("PTY_STR_ARGS");
			//vb_servername = pt.getProperty("PTY_VB_SERVERNAME");
			//vb_portnum = pt.getProperty("PTY_VB_PORTNUM");
			//vb_nameserver=pt.getProperty("PTY_VB_NAMESERVER");

	 		nameService = pt.getProperty("PTY_NAMINGSERVICE");
	 		serverObject = pt.getProperty("PTY_ITPTSERVEROBJECT");
	 		dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}
		catch(IOException ioe)
		{
			System.out.println("(FTPR) : IO Exception :"+ioe);
		}

		try
		{
			/*
			 *	Initialize the ORB
			 */
			//do{
				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file2 = new FileWriter(dirLog+"UMH_ITPT_FTPRETRY"+dailylogDate+".txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				//System.out.println("(FTPR) : Resolving the root Naming Context");
				org.omg.CORBA.Object obj = 
					orbThread.resolve_initial_references(nameService);
				NamingContextExt context =
					NamingContextExtHelper.narrow(obj);

				String name = serverObject;
				System.out.println("(FTPR) : Resolving name: "+name);
				//System.out.println("(FTPR) :"+name);
				org.omg.CORBA.Object object = context.resolve_str(name);
				System.out.println("(FTPR) : Object resolved");
				UMH.UMH_ITPT UMHitpt = UMH.UMH_ITPTHelper.narrow(object);
			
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
		        PreparedStatement pstmt = connection.prepareStatement("SELECT TO_CHAR(SYSDATE,'YYYY-MM-DD HH24:MI:SS') FROM DUAL");

		        /*
		         *	Get System Date/Time
		         */
		        ResultSet rset = pstmt.executeQuery();
		        rset.next();
		        String datetime = rset.getString(1);
		        //rset.close();
		        //rset = null;
		        //pstmt.close();
		        System.out.println("(FTPR) : "+datetime);

		        String SQLstatement = new String();

		        SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
		        statement.executeUpdate(SQLstatement);

				/*
				 *	Get the Filename which is have not sent to ITPT	
				 */
				pstmt = connection.prepareStatement("SELECT DISTINCT(FILENAME) FROM "+
					"UMH_FTPRETRY_TEMP_T "+
					"WHERE SENTOK = 'false'");
				rset = pstmt.executeQuery();
				/*
				pstmt = connection.prepareStatement("select filename, Ftp_Retry from "+
					"ITPT_FTPDONE_TEMP_T "+
					"where FTP_FAIL = 'true'");
				rset = pstmt.executeQuery();
				*/

				/*
				 *	 Get total number of filename need to be resend
				 */
				int countfile=0;
				while(rset.next())
				{
					countfile++;
				}

				String fileArray[] = new String[countfile];
				UMH.FTPRetry uFTPretry1 = new UMH.FTPRetry();

				/*
				 *	Re-execute Query or reset the rset.next() pointer 
				 *	to first row of the result
				 */
				rset = pstmt.executeQuery();
				int countfile1=0;
				boolean Resent=false;

				/*
				 *	This part is to check the number of time
				 *	to retry. 
				 */
		        while(rset.next())
		        {
		        	String filename = rset.getString(1);
		        	
		        	pstmt = connection.prepareStatement("SELECT FTP_RETRY FROM "+
					"ITPT_FTPDONE_TEMP_T "+
					"WHERE FILENAME = '"+filename+"'");
					
					ResultSet rset1 = pstmt.executeQuery();
					rset1.next();
		        	int retry = rset1.getInt(1);

		        	if (retry == 3)
		        	{	
		        		System.out.println("(FTPR) : Number of retry :"+retry);
		        		System.out.println("(FTPR) : Create Work Order");
		        		retry++;
		        		SQLstatement= "UPDATE ITPT_FTPDONE_TEMP_T "+
							"SET FTP_RETRY= "+retry+", LOGDATETIME ='"+datetime+"', "+
							"PROCESSEDOK='true', PROCESSEDALREADY='true' "+
							"WHERE FILENAME ='"+filename+"'";

						statement.executeUpdate(SQLstatement);

						SQLstatement= "UPDATE UMH_FTPRETRY_TEMP_T "+
								"SET SENTOK='true',LOGDATETIME='"+datetime+"' "+
								"WHERE FILENAME ='"+filename+"'";
		
						statement.executeUpdate(SQLstatement);

						Resent=false;

		        		/*
		        		 *	INSERT INTO ITPT_EQPSTATUS_TEMP_T TABLE
		        		 *	FOR CREATING WORK ORDER
		        		 */
		        		String fileType = new String();
						int i=0;
						for(i=0;i<4;i++)
						{
							fileType = fileType.concat(new Character(filename.charAt(i)).toString());
						}

						String failureClass = new String();
						String problemCode = new String();
						if( fileType.equals("DAPB"))
						{
							failureClass = "FTP";
							problemCode = "DAPB";
						}
						if( fileType.equals("EQTI"))
						{
							failureClass = "FTP";
							problemCode = "EQTI";
						}
						if( fileType.equals("SCMS"))
						{
							failureClass = "FTP";
							problemCode = "SCMS";
						}

						pstmt = connection.prepareStatement("SELECT EQPSTATUSSEQ.NEXTVAL FROM DUAL");
						rset = pstmt.executeQuery();
						rset.next();
						int seqNo = rset.getInt(1);
		        		/*
		        		 *	Call Maximo Class to Create WORK ORDER
		        		 */
		        		SQLstatement = "INSERT INTO ITPT_EQPSTATUS_TEMP_T VALUES('"+ 
		        			datetime+"','false','FTPFAIL','"+datetime +"','"+
							"','false','"+failureClass+"','"+problemCode+"','"+seqNo+"')";

						System.out.println(SQLstatement);
						statement.executeUpdate(SQLstatement);
		        	}
		        	
		        	/*
		        	 *	Put the filename to be resent into the fileArray.
		        	 */
		        	else if(retry<3)
		        	{
		        		fileArray[countfile1]=filename;
		        		System.out.println("(FTPR) : "+fileArray[countfile1]);
		        		fileOutput.println("Date/Time FTP Retry Filename  : "+datetime);
		        		fileOutput.println("FTP Retry Filename  : "+fileArray[countfile1]);
		        		fileOutput.println();
		        		fileOutput.flush();
		        		Resent=true;
		        	}
		        	countfile1++;
		        }

		        /*
		         *	Create a new FTPRetry object
		         */
		        UMH.FTPRetry[] uFTPretrybulk = new UMH.FTPRetry[1];

			    /*
			     *	This part is to check if the Resent is true.
			     *	If the Resent is true, it will call UMH_ITPT_FTPRETRY method
			     *	to send message for requesting resend file. 
			     *	Then it will update Ftp_Retry field in ITPT_FTPDONE_TEMP_T table
			     *	and set FTP_Fail field to false
			     */    
		        if(Resent)
		        {
			        uFTPretry1.Filenames = fileArray;

			        System.out.println("(FTPR) : "+datetime);

					uFTPretrybulk[0] = uFTPretry1;

					/*
					 *	Call UMH_ITPT_FTPRETRY method
					 *
					 */
					boolean returnValue = false;
					returnValue = UMHitpt.UMH_ITPT_FTPRETRY(uFTPretrybulk);

					/*
					 *	Update the ITPT_FTPDONE_TEMP_T table with the
					 *	current number of retry and set FTP_Fail to false
					 *	to indicate it is being retry again.
					 *	
					 *	Update UMH_FTPRETRY_TRMP_T table by setting SENTOK to true
					 *	to indicate the file has been requested to be sent again.
					 */
					if(returnValue)
					{
						for(countfile=0;countfile<uFTPretrybulk[0].Filenames.length;countfile++)
						{
							pstmt = connection.prepareStatement("SELECT FTP_RETRY FROM "+
							"ITPT_FTPDONE_TEMP_T "+
							"WHERE FILENAME = '"+uFTPretrybulk[0].Filenames[countfile]+"'");

							rset = pstmt.executeQuery();
							rset.next();
							int ftpRetry = rset.getInt(1);

							ftpRetry++;

							SQLstatement= "UPDATE ITPT_FTPDONE_TEMP_T "+
									"SET FTP_RETRY="+ftpRetry+
									"WHERE FILENAME ='"+uFTPretrybulk[0].Filenames[countfile]+"'";

							statement.executeUpdate(SQLstatement);

							SQLstatement= "UPDATE UMH_FTPRETRY_TEMP_T "+
									"SET SENTOK='true',LOGDATETIME='"+datetime+"' "+
									"WHERE FILENAME ='"+uFTPretrybulk[0].Filenames[countfile]+"'";

							statement.executeUpdate(SQLstatement);
						}	
					}
					else if(!returnValue)
					{
						boolean loginSuccess = UMHLogin.UMHLoginITPT(argsInput,orbThread);
					}
		        }

				fileOutput.close();
				rset.close();
		        rset = null;
		        pstmt.close();
		        statement.close();
		        connection.close();

		        Thread.sleep(Integer.parseInt(minWaitTime));	
	    		System.gc();
				Runtime.getRuntime().gc();

				//}while(true);
		}
		catch(Exception e)
		{
			System.out.println("(FPTR) Exception Error:"+e);
			try
			{
				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file2 = new FileWriter(".//ERRORLOG//UMHFtpRetryAlarmOpenExceptionErrorLog"+dailylogDate+".txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				//System.out.println("FTPR: "+e);
				fileOutput.println("Date :"+new java.util.Date()+"Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();				
			}
			catch(IOException ioe)
			{
				System.out.println(ioe);	
			}// end catch (IOException ioe)	
			System.gc();
			Runtime.getRuntime().gc();
		}
	}
	
	public static void UMHSmsSent()
	{
		Connection connection = null;

		String minWaitTime = "3000";
		String bufferlimit = "100";

 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		//String DBpassword=new String();
		String encDbPassword = new String();
		String decDbPassword = new String();

		String nameService = new String();
		String serverObject = new String();
		String dirLog = new String();
		String smsSent = "";

		try
		{
			/*
	         *	Get the time interval of each message from 
	         *	properties file in umh.properties
	         */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
			minWaitTime = pt.getProperty("PTY_MIN_WAIT_TIME");
			//System.out.println("Min Wait Time :"+minWaitTime);

			bufferlimit = pt.getProperty("PTY_BUFFER_SMS");
			//System.out.println("Buffer Limit :"+bufferlimit);

			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		//DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");

	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");
			//str_args = pt.getProperty("PTY_STR_ARGS");
			//vb_servername = pt.getProperty("PTY_VB_SERVERNAME");
			//vb_portnum = pt.getProperty("PTY_VB_PORTNUM");
			//vb_nameserver=pt.getProperty("PTY_VB_NAMESERVER");

	 		nameService = pt.getProperty("PTY_NAMINGSERVICE");
	 		serverObject = pt.getProperty("PTY_ITPTSERVEROBJECT");
	 		dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}
		catch(IOException ioe)
		{
			System.out.println("IO Exception :"+ioe);
		}

		int bufferlimitInt = Integer.parseInt(bufferlimit);

		try
		{	
			/*
			 *	Initialize the ORB
			 */
			//do{
				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file2 = new FileWriter(dirLog+"UMH_ITPT_SMS"+dailylogDate+".txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				//System.out.println("(SMS) :Resolving the root Naming Context");
				org.omg.CORBA.Object obj = 
					orbThread.resolve_initial_references(nameService);
				NamingContextExt context =
					NamingContextExtHelper.narrow(obj);

				String name = serverObject;
				System.out.println("(SMS) : Resolving name: "+name);
				//System.out.println("(SMS) :"+name);
				org.omg.CORBA.Object object = context.resolve_str(name);
				System.out.println("(SMS) : Object resolved");
				UMH.UMH_ITPT UMHitpt = UMH.UMH_ITPTHelper.narrow(object);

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
		        PreparedStatement pstmt = connection.prepareStatement("SELECT TO_CHAR(SYSDATE,'YYYY-MM-DD HH24:MI:SS') FROM DUAL");

		        /*
		         *	Get System Date/Time
		         */
		        ResultSet rset = pstmt.executeQuery();
		        rset.next();
		        String datetime = rset.getString(1);
		        rset.close();
		        rset = null;
		        pstmt.close();
		        System.out.println("(SMS) "+datetime);

		        String SQLstatement = new String();

		        SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
		        statement.executeUpdate(SQLstatement);

				/*
				 *	Get the Alarm_ID which is havent sent to ITPT
				 */
				pstmt = connection.prepareStatement("SELECT DISTINCT(MESSAGE) "+
					"FROM UMH_SMS_TEMP_T "+
					"WHERE SENTOK = 'false'");
				rset = pstmt.executeQuery();

				/*
				 *	Get total number of Duplicated alarm list
				 */
				int countMessage=0;
				while(rset.next()&&countMessage<bufferlimitInt)
				{
					countMessage++;
				}	

				/*
				 *	Declare the array to hold UMHwo object
				 */
				UMH.SMSSend[] uSMSbulk = new UMH.SMSSend[countMessage];

				/*
				 *	Re-execute Query to reset the rset.next() pointer 
				 *	to first row of the result.
				 */
				rset = pstmt.executeQuery();

				boolean sendSMS2Itpt=false;

				int countMessage1=0;

		        while(rset.next()&& countMessage1<countMessage)
		        {
		        	UMH.SMSSend uSMS1 = new UMH.SMSSend();

		        	String Message = rset.getString(1);

		        	String SMSText = "";
		        	char [] DescriptionChar = Message.toCharArray();
		        	for(int i=0;i<Message.length();i++){
		        		if(new Character(DescriptionChar[i]).toString().equals("'"))
		        		{
		        			SMSText = SMSText.concat("'");
		        		}
		        		SMSText=SMSText.concat(new Character(DescriptionChar[i]).toString());
		        	}

		        	pstmt = connection.prepareStatement("SELECT DISTINCT(PHONE_NO) FROM "+
						"UMH_SMS_TEMP_T "+
						"WHERE MESSAGE = '"+SMSText+"'");
					ResultSet rset1 = pstmt.executeQuery();

					int countPhoneList = 0;
					while(rset1.next())
					{
						countPhoneList++;
					}

					String Phone_No_List[] = new String[countPhoneList];
					rset1 = pstmt.executeQuery();
					
					System.out.println("(SMS) : Message :"+Message);
					System.out.println("(SMS) : SMSText :"+SMSText);
					fileOutput.println("Date/Time Message :"+datetime);
					fileOutput.println("Message :"+Message);
					/*
					 *	Put the Phone Number into string array
					 */
					int No_List = 0;
					while(rset1.next())
					{
						String phoneNo = rset1.getString(1);
						fileOutput.println("Phone NO :"+phoneNo);
						System.out.println("(SMS) : Phone List :"+rset1.getString(1));

						if(phoneNo==null && phoneNo.equalsIgnoreCase("null"))
						{
							Phone_No_List[No_List] ="";								
						}
						else
						{
							Phone_No_List[No_List] = rset1.getString(1);
						}
						No_List++;
					}
					fileOutput.println();
					fileOutput.flush();
					//System.out.println();
					rset1.close();
			        rset1 = null;

			        uSMS1.PhoneNos = Phone_No_List;
					uSMS1.Msg = Message;

					smsSent = smsSent.concat(SMSText).concat("','");

					uSMSbulk[countMessage1] = uSMS1;
					countMessage1++;

		        	sendSMS2Itpt=true;
		        }

		        fileOutput.close();
		        rset.close();
		        rset = null;
		        pstmt.close();
		        //System.out.println("(SMS) :"+datetime);

		        /*
		         *	Call UMH_ITPT_SMS method
		         *	if sendSMS2itpt = true, then there is message to be send
		         *	to i-transport and vice versa
		         */
		        long startTime=0;
				long endTime=0;
				long intervalTime=0;
				boolean returnValue = false;
				boolean relogin = false;
		        if(sendSMS2Itpt)
		        {
		        	startTime = System.currentTimeMillis();
			        returnValue = UMHitpt.UMH_ITPT_SMS(uSMSbulk);
			        if(!returnValue)
			        {
			        	relogin=true;
			        }
			        endTime = System.currentTimeMillis();

					intervalTime=endTime-startTime;
		        }

				/* 
				 *	Update SENTOK field to true to indicate
				 * 	the Message Sent is successful.
				 *	Only update the flag if successfully sent.
				 *	If return value is false, will try to relogin again.
				 */
				if(returnValue)
				{
					for(countMessage1=0;countMessage1<uSMSbulk.length;countMessage1++)
					{	
						String SMSText = "";
			        	char [] DescriptionChar = uSMSbulk[countMessage1].Msg.toCharArray();
			        	for(int i=0;i<uSMSbulk[countMessage1].Msg.length();i++)
			        	{
			        		if(new Character(DescriptionChar[i]).toString().equals("'"))
			        		{
			        			SMSText = SMSText.concat("'");
			        		}
			        		SMSText=SMSText.concat(new Character(DescriptionChar[i]).toString());
			        	}

						SQLstatement= "UPDATE UMH_SMS_TEMP_T "+
								"SET SENTOK='true' "+
								"WHERE MESSAGE = '"+SMSText+"'";
						System.out.println("[SMS] "+SMSText);
						statement.executeUpdate(SQLstatement);
					}	
				}
				if(relogin)
				{
					boolean loginSuccess = UMHLogin.UMHLoginITPT(argsInput,orbThread);
				}

				statement.close();
				connection.close();

				long minWaitTimeLong = Long.parseLong(minWaitTime);
				long sleepTime =minWaitTimeLong -intervalTime;

				if(sleepTime>0)
				{
					minWaitTimeLong=sleepTime;
				}
				else
				{
					minWaitTimeLong=0;
				}
				Thread.sleep(minWaitTimeLong);
				System.gc();
				Runtime.getRuntime().gc();	
				//}while(true);
		}
		catch(Exception e)
		{
			System.out.println("(SMS) : Exception Error:"+ e);
			try
			{
				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file2 = new FileWriter(".//ERRORLOG//UMHSendSMSExceptionErrorLog"+dailylogDate+".txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				//System.out.println(e);
				fileOutput.println("Date : "+new java.util.Date()+" Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();				
			}
			catch(IOException ioe)
			{
				System.out.println(ioe);
			}// end catch (IOException ioe)
			System.gc();
			Runtime.getRuntime().gc();
		}
	}
	
	public static void UMHWoSent()
	{
		Connection connection = null;

		String minWaitTime = "3000";
		String bufferlimit = "100";

 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		//String DBpassword=new String();
		String encDbPassword = new String();
		String decDbPassword = new String();
		
		String nameService = new String();
		String serverObject = new String();
		String dirLog = new String();
		String woSent = "";
		//String maxLogDateTimeString2 = "";

		try
		{
			/*
	         *	Get the time interval of each message from 
	         *	properties file in umh.properties
	         */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
			minWaitTime = pt.getProperty("PTY_MIN_WAIT_TIME");
			//System.out.println("Min Wait Time :"+minWaitTime);

			bufferlimit = pt.getProperty("PTY_BUFFER_WO");
			//System.out.println("Buffer Limit :"+bufferlimit);

			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		//DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		//System.out.println(sid);
	 		encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");
	 		
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");
//	 		str_args = pt.getProperty("PTY_STR_ARGS");
//	 		vb_servername = pt.getProperty("PTY_VB_SERVERNAME");
//	 		vb_portnum = pt.getProperty("PTY_VB_PORTNUM");
//	 		vb_nameserver=pt.getProperty("PTY_VB_NAMESERVER");
	 		
	 		nameService = pt.getProperty("PTY_NAMINGSERVICE");
	 		serverObject = pt.getProperty("PTY_ITPTSERVEROBJECT");
	 		dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}
		catch(IOException ioe)
		{
			System.out.println("(WO) :IO Exception :"+ioe);
		}

		int bufferlimitInt = Integer.parseInt(bufferlimit);

		try{
				
				
				/*
				 *	Initialize the ORB
				 */
//			do{
				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file2 = new FileWriter(dirLog+"UMH_ITPT_WO"+dailylogDate+".txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				
//				System.out.println("(WO) :Resolving the root Naming Context");
				org.omg.CORBA.Object obj = 
					orbThread.resolve_initial_references(nameService);
				NamingContextExt context =
					NamingContextExtHelper.narrow(obj);
				
				String name = serverObject;
				System.out.println("(WO) :Resolving name: "+name);
//				System.out.println("(WO) :"+name);
				org.omg.CORBA.Object object = context.resolve_str(name);
				System.out.println("(WO) :Object resolved");
				UMH.UMH_ITPT UMHitpt = UMH.UMH_ITPTHelper.narrow(object);
				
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
		        
		        String SQLstatement = new String();
		        SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
		        statement.executeUpdate(SQLstatement);
		        
		        /*
		         *	Get System Date/Time
		         */
		        PreparedStatement pstmt = connection.prepareStatement("SELECT TO_CHAR(SYSDATE,'YYYY-MM-DD HH24:MI:SS') FROM DUAL");

		        ResultSet rset1 = pstmt.executeQuery();
		        rset1.next();
		        String datetime = rset1.getString(1);
		        System.out.println("(WO) : Date :"+datetime);
		        System.out.println("(WO) : new java.util.Date() :"+ new java.util.Date());
		        rset1.close();
		        rset1 = null;
		        //pstmt.close();		        
				
				/*
				 *	Get the Alarm_ID which is havent sent to ITPT
				 */

				pstmt = connection.prepareStatement("SELECT WORK_ORDER_ID, max(LOGDATETIME) "+
							"FROM UMH_WO_TEMP_T "+
							"WHERE SENTOK LIKE 'false' "+
							"GROUP BY WORK_ORDER_ID");
				//System.out.println(pstmt);
				ResultSet rset = pstmt.executeQuery();
				//String s1 = "SELECT * FROM "+
				//	"UMH_WO_TEMP_T "+
				//	"WHERE SENTOK LIKE 'false'";
				//System.out.println(s1);
				//ResultSet rset =statement.executeQuery(s1);

				/*
				 *	Get total number of Duplicated alarm list
				 *	The total number must be limited to a certain number of 
				 *	buffer. Default is 100.
				 *
				 *	EG.
				 *	int count=0;
				 *	while(countWO<bufferlimit && rset.next()){
				 *		countWO++;
				 *	}
				 */

				int countWO=0;
				while(rset.next()&&countWO<bufferlimitInt){
					countWO++;
				}

				System.out.println("(WO) : Number of WO sent :"+ countWO);	

				/*
				 *	Declare the array to hold UMHwo object
				 */
				UMH.WO[] uWObulk = new UMH.WO[countWO];
				//System.out.println("(WO) : Declare WO Array");

				String [] woSentArray  = new String[countWO];
				String [] woSentMaxTimeArray  = new String[countWO];
				/*
				 *	Re-execute Query or reset the rset.next() pointer to first row of the result
				 */
				rset = pstmt.executeQuery();
				int countWO1=0;

				boolean sendWO2Itpt=false;
				/*
				 *	Retrieve Data from Table and put into the object array.
				 *	The number of data sent in one object shall 
				 */		
		        while(rset.next() && countWO1<countWO)
		        {
					SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

					String WOID = rset.getString(1);
					String maxLogDateTimeString = rset.getString(2);
					long maxLogDateTime = sdf.parse(maxLogDateTimeString).getTime();
					java.util.Date maxLogDateTimeT = new java.util.Date(maxLogDateTime);
					String maxLogDateTimeString2 = sdf.format(maxLogDateTimeT);
					System.out.println("(WO) :Latest Work Order Update :"+maxLogDateTimeString2);
					
					UMH.WO uWO1 = new UMH.WO();
					pstmt = connection.prepareStatement("SELECT * "+
							"FROM UMH_WO_TEMP_T "+
							"WHERE LOGDATETIME ='"+maxLogDateTimeString2+"' AND SENTOK LIKE 'false' AND "+
							"WORK_ORDER_ID = '"+WOID+"' "+
							"");
					ResultSet rset2 = pstmt.executeQuery();
					rset2.next();

					String wo =  rset2.getString(2);
					uWO1.WOID = wo;
					System.out.println("(WO) WO ID :"+uWO1.WOID);
					fileOutput.println("Work Order ID: "+uWO1.WOID);

					uWO1.ParentWOID =  rset2.getString(3);
					System.out.println("(WO) Parent WO ID:"+uWO1.ParentWOID);					
					if(uWO1.ParentWOID==null)
					{
						uWO1.ParentWOID="";
					}
					fileOutput.println("Parent WO ID: "+uWO1.ParentWOID);

					String WOHierarchy=rset2.getString(4);
					System.out.println("(WO) WO Hierarchy :"+WOHierarchy);
					if(WOHierarchy==null)
					{
						uWO1.WOHierarchy=0;
					}
					else
					{
						uWO1.WOHierarchy=rset2.getShort(4);
					}
					fileOutput.println("WO Hierarchy: "+uWO1.WOHierarchy);
					
					uWO1.Status = rset2.getString(5);
					System.out.println("(WO) WO Status :"+uWO1.Status);
					if(uWO1.Status==null){
						uWO1.Status="";
					}
					fileOutput.println("WO Status: "+uWO1.Status);

					long Status_Time = 0;
					//System.out.println(Status_Time);
					String StatusTimeString= rset2.getString(6);
					System.out.println("(WO) Status Time :"+StatusTimeString);
					if(StatusTimeString==null){
						uWO1.StatusTime=0;
					}
					else
					{
						Status_Time=sdf.parse(StatusTimeString).getTime();
						uWO1.StatusTime = Status_Time;
					}
					fileOutput.println("Status Time: "+uWO1.StatusTime);

					uWO1.EqptCode= rset2.getString(7);
					System.out.println("(WO) Equipment Code :"+uWO1.EqptCode);
					if(uWO1.EqptCode==null){
						uWO1.EqptCode="";
					}
					fileOutput.println("Equipment Code: "+uWO1.EqptCode);
					
					//uWO1.LocCode= rset2.getString(8);
					/*
					 *	Format the TLS Locations from 4 number to original similar to
					 *	i-transport. Eg. 0025 in MAXIMO.LOCATIONS change to 25
					 */
					String location = rset2.getString(8);
					PreparedStatement pstmtTemp = connection.prepareStatement("SELECT SITEID "+
							"FROM MAXIMO.LOCATIONS "+
							"WHERE LOCATION ='"+location+"'");
					ResultSet rsetTemp = pstmtTemp.executeQuery();
					if(rsetTemp.next()){
						String siteID = rsetTemp.getString(1);
						if(siteID.equalsIgnoreCase("TLS")){
							NumberFormat nf = NumberFormat.getInstance();
							nf.setMinimumIntegerDigits(1);
							nf.setGroupingUsed(false);
							String locFormatted =  nf.format(Integer.parseInt(location) );
							uWO1.LocCode=locFormatted;
						}
						else
						{
							uWO1.LocCode= location;
						}
					}
					System.out.println("(WO) Location Code :"+uWO1.LocCode);
					if(uWO1.LocCode==null){
						uWO1.LocCode="";
					}
					fileOutput.println("Location Code: "+uWO1.LocCode);
					rsetTemp.close();
					pstmtTemp.close();
					
					uWO1.RptFailureClass= rset2.getString(9);
					System.out.println("(WO) Reported Failure Class :"+uWO1.RptFailureClass);
					if(uWO1.RptFailureClass==null){
						uWO1.RptFailureClass="";
					}
					fileOutput.println("Reported Failure Class: "+uWO1.RptFailureClass);
					
					/*
					 *	Get Failure list from Failurelist Table for the FailureClass
					 */
					/*PreparedStatement pstmt6 = connection.prepareStatement("SELECT FAILURELIST "+
							"FROM MAXIMO.FAILURELIST "+
							"WHERE FAILURECODE='"+uWO1.RptFailureClass+"'");
					ResultSet rset6 = pstmt6.executeQuery();
					String FailureList = "";
					if(rset6.next()){
						FailureList = rset6.getString(1);
					}
					rset6.close();
					pstmt6.close();*/
					
					//String RptProblemCodeUMH = rset2.getString(10);
					//String RptProblemCodeITPT = "";
					uWO1.RptProblemCode= rset2.getString(10);
					System.out.println("(WO) Reported Problem Code :"+uWO1.RptProblemCode);
					if(uWO1.RptProblemCode==null){
						uWO1.RptProblemCode="";
					}
					/*else{
						pstmt6 = connection.prepareStatement("SELECT FC_TO_ITPT "+
								"FROM MAXIMO.FAILURELIST "+
								"WHERE PARENT ='"+FailureList+"' AND FAILURECODE='"+RptProblemCodeUMH+"'");
						rset6 = pstmt6.executeQuery();
						if(rset6.next()){
							uWO1.RptProblemCode = rset6.getString(1);
						}
						else{
							uWO1.RptProblemCode="";
						}
					}*/
					fileOutput.println("Reported Problem Code: "+uWO1.RptProblemCode);
					//rset6.close();
					//pstmt6.close();

					uWO1.FailureClass= rset2.getString(12);
					System.out.println("(WO) Failure Class :"+uWO1.FailureClass);
					if(uWO1.FailureClass==null){
						uWO1.FailureClass="";
					}
					fileOutput.println("Failure Class : "+uWO1.FailureClass);

					/*
					 *	Get Failure list from Failurelist Table for the FailureClass
					 */
					/*pstmt6 = connection.prepareStatement("SELECT FAILURELIST "+
							"FROM MAXIMO.FAILURELIST "+
							"WHERE FAILURECODE='"+uWO1.RptFailureClass+"'");
					rset6 = pstmt6.executeQuery();
					FailureList = "";
					if(rset6.next()){
						FailureList = rset6.getString(1);
					}
					rset6.close();
					pstmt6.close();
					String ProblemCodeUMH = rset2.getString(11);
					String ProblemCodeITPT = "";*/
					uWO1.ProblemCode=rset2.getString(11);
					System.out.println("(WO) Problem Code :"+uWO1.ProblemCode);
					if(uWO1.ProblemCode==null)
					{
						uWO1.ProblemCode="";
					}
					/*else{
						pstmt6 = connection.prepareStatement("SELECT FC_TO_ITPT "+
								"FROM MAXIMO.FAILURELIST "+
								"WHERE PARENT ='"+FailureList+"' AND FAILURECODE='"+ProblemCodeUMH+"'");
						rset6 = pstmt6.executeQuery();
						if(rset6.next()){
							uWO1.ProblemCode = rset6.getString(1);
						}
						else{
							uWO1.ProblemCode="";
						}
					}*/
					fileOutput.println("Problem Code: "+uWO1.ProblemCode);

					uWO1.WODesc= rset2.getString(13);
					System.out.println("(WO) WO Description :"+uWO1.WODesc);
					if(uWO1.WODesc==null)
					{
						uWO1.WODesc="";
					}
					fileOutput.println("WO Description : "+uWO1.WODesc);

					uWO1.AlarmID= rset2.getString(14);
					System.out.println("(WO) Alarm ID :"+uWO1.AlarmID);
					if(uWO1.AlarmID==null)
					{
						uWO1.AlarmID="";
					}
					fileOutput.println("Alarm ID : "+uWO1.AlarmID);
				
					uWO1.Remarks= rset2.getString(15);
					System.out.println("(WO) Remarks :"+uWO1.Remarks);
					if(uWO1.Remarks==null)
					{
						uWO1.Remarks="";
					}
					fileOutput.println("Remarks : "+uWO1.Remarks);

					String ProblemOccuredTimeString = rset2.getString(16);
					System.out.println("(WO) Problem Occured Time :"+ProblemOccuredTimeString);
					long Problem_Occured_Time=0;
					if(ProblemOccuredTimeString==null)
					{
						uWO1.ProblemOccuredTime=0;
					}
					else
					{
						Problem_Occured_Time = sdf.parse(ProblemOccuredTimeString).getTime();	
						uWO1.ProblemOccuredTime= Problem_Occured_Time;
					}
					fileOutput.println("Problem Occured Time : "+uWO1.ProblemOccuredTime);
					
					uWO1.ContractorID= rset2.getString(17);
					System.out.println("(WO) Contractor ID :"+uWO1.ContractorID);
					if(uWO1.ContractorID==null){
						uWO1.ContractorID="";
					}
					fileOutput.println("Contractor ID : "+uWO1.ContractorID);

					String WOPriority= rset2.getString(18);
					System.out.println("(WO) WO Priority :"+uWO1.WOPriority);
					if(WOPriority==null)
					{
						uWO1.WOPriority=0;
					}
					else
					{
						uWO1.WOPriority=rset2.getShort(18);
					}
					fileOutput.println("WO Priority : "+uWO1.WOPriority);

					String FaultOnsiteIndicator= rset2.getString(19);
					System.out.println("(WO) Fault OnSite Indicator :"+uWO1.FaultOnsiteIndicator);
					if(FaultOnsiteIndicator==null)
					{
						uWO1.FaultOnsiteIndicator=-1;
					}
					else
					{
						uWO1.FaultOnsiteIndicator=rset2.getShort(19);
					}
					fileOutput.println("Fault OnSite Indicator : "+uWO1.FaultOnsiteIndicator);

					uWO1.Caller_Name= rset2.getString(21);
					System.out.println("(WO) Caller Name :"+uWO1.Caller_Name);
					if(uWO1.Caller_Name==null)
					{
						uWO1.Caller_Name="";
					}
					fileOutput.println("Caller Name : "+uWO1.Caller_Name);

					uWO1.Caller_Contact_No= rset2.getString(22);
					System.out.println("(WO) Caller Contact No :"+uWO1.Caller_Contact_No);
					if(uWO1.Caller_Contact_No==null){
						uWO1.Caller_Contact_No="";
					}
					fileOutput.println("Caller Contact No : "+uWO1.Caller_Contact_No);

					long Caller_Time = 0;
					String CallerTimeString = rset2.getString(23);
					System.out.println("(WO) Caller Time :"+CallerTimeString);
					if(CallerTimeString==null){
						uWO1.Caller_Time=0;
					}
					else
					{
						uWO1.Caller_Time = sdf.parse(CallerTimeString).getTime();	
					}
					fileOutput.println("Caller Time : "+uWO1.Caller_Time);
				
					uWO1.CSO_Name = rset2.getString(24);
					System.out.println("(WO) CSO Name :"+uWO1.CSO_Name);
					if(uWO1.CSO_Name==null){
						uWO1.CSO_Name="";
					}
					fileOutput.println("CSO Name : "+uWO1.CSO_Name);

					long Alarm_Close_Time =0;
					String AlarmCloseTimeString = rset2.getString(25);
					System.out.println("(WO) Alarm Close Time :"+AlarmCloseTimeString);
					if(AlarmCloseTimeString==null){
						uWO1.Alarm_Close_Time =0;
					}
					else
					{
						uWO1.Alarm_Close_Time = sdf.parse(AlarmCloseTimeString).getTime();	
					}
					fileOutput.println("Alarm Close Time : "+uWO1.Alarm_Close_Time);
					
					uWObulk[countWO1] = uWO1;

					woSent = woSent.concat(wo).concat("','");

					woSentArray[countWO1] = wo;
					woSentMaxTimeArray[countWO1] =maxLogDateTimeString2;

					rset2.close();
					pstmt.close();
					countWO1++;

					sendWO2Itpt=true;

					/*SQLstatement= "UPDATE UMH_WO_TEMP_T "+
							"SET SENTOK='true' "+
							"WHERE WORK_ORDER_ID ='"+uWO1.WOID+"'";
					
					statement.executeUpdate(SQLstatement);*/
					fileOutput.println();
					fileOutput.flush();
		        }

		        rset.close();
		        rset = null;
		        pstmt.close();
		        System.out.println("(WO) Database Time :"+datetime);
		        System.out.println("(WO) Start send WO : java.util.Date()  :"+new java.util.Date() );

				/*
				 *	Call UMH_ITPT_WO method
				 */
				long startTime=0;
				long endTime=0;
				long intervalTime=0;
				boolean returnValue=false;
				boolean relogin = false;

				if(sendWO2Itpt)
				{
					startTime = System.currentTimeMillis();
					returnValue=UMHitpt.UMH_ITPT_WO(uWObulk);
					if(!returnValue)
					{
						relogin=true;
					}
					endTime = System.currentTimeMillis();

					intervalTime=endTime-startTime;	
				}

				System.out.println("start update database "+ new java.util.Date() );
				/*
				 *	Set sentOK field to true for all the Work Order being sent.
				 *	Only set the flag if successfully sent. If return false,
				 *	will retry to relogin again.
				 */
				if(returnValue)
				{
					/*
					 *	Updated 24/08/2007 - to update the work order sent based on the time it send. this to prevent it from
					 *					mark as sent work order for those have not been sent
					 */
					for(countWO=0;countWO<uWObulk.length;countWO++)
					{
						SQLstatement= "Update UMH_WO_TEMP_T "+
								"SET sentOK='true' "+
								"WHERE Work_Order_ID ='"+woSentArray[countWO]+"' "+
								"AND LOGDATETIME <= TO_DATE('"+woSentMaxTimeArray[countWO]+"','YYYY-MM-DD HH24:MI:SS')";

						statement.executeUpdate(SQLstatement);						
					}

					/*SQLstatement= "Update UMH_WO_TEMP_T "+
								"SET sentOK='true' "+
								"WHERE Work_Order_ID in ('"+woSent+"') ";
					System.out.println(SQLstatement);

					statement.executeUpdate(SQLstatement);*/
				}

				System.out.println("finish update database "+ new java.util.Date() );
				if(relogin){
					boolean loginSuccess = UMHLogin.UMHLoginITPT(argsInput,orbThread);
				}

				fileOutput.close();
				statement.close();
				connection.close();

				long minWaitTimeLong = Long.parseLong(minWaitTime);

				System.out.println("minWaitTimeLong "+minWaitTimeLong);

				long sleepTime =minWaitTimeLong -intervalTime;

				if(sleepTime>0)
				{
					minWaitTimeLong=sleepTime;
				}
				else
				{
					minWaitTimeLong=0;
				}

				System.out.println("intervalTime "+intervalTime);
				System.out.println("sleepTime "+sleepTime);
				System.out.println("minWaitTimeLong 2 "+minWaitTimeLong);				
				fileOutput.println("(WO) WO Wait for another sent : "+ new java.util.Date());
				fileOutput.println("(WO) WO Wait for another sent. Wait Time: "+minWaitTimeLong);
				Thread.sleep(minWaitTimeLong);
				System.gc();
				Runtime.getRuntime().gc();
				//}while(true);
		}
		catch(Exception e)
		{
			System.out.println("(WO) : Exception Error:"+e);
			try
			{
				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file2 = new FileWriter(".//ERRORLOG//UMHSendWOExceptionErrorLog"+dailylogDate+".txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				//System.out.println(e);
				fileOutput.println("Date :"+new java.util.Date()+"Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();				
			}
			catch(IOException ioe)
			{
				System.out.println(ioe);
			}// end catch (IOException ioe)	
			System.gc();
			Runtime.getRuntime().gc();
		}
	}

	public static boolean UMHLinkInitialisation(String [] args,ORB orbmain)
	{
		Connection connection = null;

		String serverName = new String();
		String portNumber = new String();
		String sid = new String();
		String DBusername = new String();
		//String DBpassword = new String();
		String encDbPassword = new String();
		String decDbPassword = new String();

		String nameService = new String();
		String serverObject = new String();
		String UMHserverObject = new String();

		String UMHServer = new String();

		String clearSMSBufferTime = new String();
		String dirLog = new String();
		try
		{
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
	 		//DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");

	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");

			System.out.println(serverName + " " + portNumber + " " + sid + " " + DBusername + " " + encDbPassword + " " + decDbPassword);

	 		nameService = pt.getProperty("PTY_NAMINGSERVICE");
	 		serverObject = pt.getProperty("PTY_ITPTSERVEROBJECT");
	 		UMHserverObject = pt.getProperty("PTY_UMHSERVEROBJECT");

	 		UMHServer=pt.getProperty("PTY_UMHSERVER");
	 		clearSMSBufferTime=pt.getProperty("PTY_CLEARSMSBUFFERTIME");
	 		dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}
		catch(IOException ioe)
		{
			System.out.println("IO Exception :"+ioe);
		}

		try
		{
			/*
			 *	If successfully connect to Naming Service,
			 *	Restart Server
			 */

			System.out.println("(INIT) Connecting to Naming Service");
			System.out.println("(INIT) Restarting UMH Server : " + new java.util.Date());

			try{
				UMHserver.destroy();
				//UMHServerT1=null;
			}catch(Exception e){
				System.out.println("No server started :"+e);
			}

			/*
			 *	Perform Self Ping
			 */
			boolean selfpingUmh = false;

			while(!selfpingUmh)
			{
				/*
				 *	Start UMH Server
				 */
				try{
					Thread.sleep(10000);
					Runtime rt = Runtime.getRuntime();
					//UMHserver = rt.exec("runServer.bat");
					UMHserver = rt.exec(UMHServer);
					//UMHServerT1= new UMHIntf("5",orbServer);
					//UMHServerT1.start();
					System.out.println("(SERVER) Server Restarted :"+UMHServer +" : "+ new java.util.Date());
					Thread.sleep(30000);
				}
				catch(IOException ioe)
				{
					System.out.println("Start Server Exception Error :"+ioe);
				}
				catch(InterruptedException ite)
				{
					System.out.println("Start Server Interrupted Exception Error :"+ite);
				}
				/*
				 *	UMH Server Started
				 */

				try
				{
					// Initialize the ORB
					System.out.println("(selfPing) :Resolving the root Naming Context");
					org.omg.CORBA.Object objUmh = 
						orbmain.resolve_initial_references(nameService);
					NamingContextExt contextUmh =
						NamingContextExtHelper.narrow(objUmh);

					System.out.println("(selfPing) : NameService "+nameService);
					//String name = "UMHMAIN/UMH/itpt_umh";
					String nameUmh = UMHserverObject;
					System.out.println("(selfPing) :Resolving name: ");
					System.out.println("(selfPing) : Server Object "+nameUmh);
					org.omg.CORBA.Object objectUmh = contextUmh.resolve_str(nameUmh);
					System.out.println("(selfPing) :Object resolved");
					UMH.ITPT_UMH ITPTumh = UMH.ITPT_UMHHelper.narrow(objectUmh);

					ITPTumh.ITPT_UMH_PING();

					Runtime.getRuntime().gc();
					System.gc();
					selfpingUmh = true;
				}
				catch(Exception e)
				{
					try
					{
						SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
						java.util.Date now = new java.util.Date();
						String dailylogDate=simpledateformat.format(now);
						FileWriter fileUmh = new FileWriter(".//ERRORLOG//UMHSelfPingExceptionError"+dailylogDate+".txt",true);
						PrintWriter fileOutputUmh = new PrintWriter(fileUmh);
						System.out.println("Exception Error :"+e);
						fileOutputUmh.println("Date :"+new java.util.Date()+"Exception Error :"+e);
						fileOutputUmh.println();
						fileOutputUmh.close();				
					}
					catch(IOException ioe)
					{
						System.out.println(ioe);
					}// end catch (IOException ioe)
					Runtime.getRuntime().gc();
					System.gc();
					selfpingUmh = false;

					UMHserver.destroy();
				}
				finally
				{
					try
					{
						System.out.println("Self Ping :"+selfpingUmh);
						Thread.sleep(10000);
					}
					catch(InterruptedException itpe )
					{
						System.out.println("Start Server SelfPing Exception Error :"+itpe);
					}
				}	
			}

			if(selfpingUmh)
			{
				System.out.println("Server started successfully. Self Ping Successful");
			}

			/*
			 *	Finish Perform Self Ping
			 */
			Thread.sleep(1000);

			try
			{
				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter fileUmhlogin= new FileWriter(dirLog+"UMH_ITPT_LOGIN"+dailylogDate+".txt",true);
				PrintWriter fileOutputUmhlogin = new PrintWriter(fileUmhlogin);

				boolean loginSuccess = UMHLogin.UMHLoginITPT(args,orbmain);
				System.out.println("LOGIN :"+loginSuccess);
				//System.out.println("Args[] :"+args[0]);

				while(!loginSuccess)
				{
					try
					{
						System.out.println("LOGIN 2 :"+loginSuccess);
						createWorkorderUponLinkDown(connection, serverName, portNumber, sid, DBusername, decDbPassword,
                                                    umhEquipmentCode, umhFailureCode, umhProblemCode, dirLog);

						Thread.sleep(20000);
						loginSuccess = UMHLogin.UMHLoginITPT(args,orbmain);	
						fileOutputUmhlogin.println("Date/Time Login :"+new java.util.Date());
						fileOutputUmhlogin.println("Status Login :"+loginSuccess);
					}
					catch(InterruptedException ie)
					{
						System.out.println("(PING) Interrupted Exception :"+ie);
					}
				}
				fileOutputUmhlogin.println();
				fileOutputUmhlogin.close();	
			}
			catch(IOException ioe)
			{
				System.out.println("(PING) Login IO Exception :"+ioe);
			}

			uptime = System.currentTimeMillis();

			long totalDowntime = uptime - Integer.parseInt(clearSMSBufferTime);

			System.out.println("Start Re-Initialisation : "+ new java.util.Date());
			stopThread=false;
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

	        String SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
	        statement.executeUpdate(SQLstatement);

	        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

	        java.util.Date totalDowntimeDate = new java.util.Date(totalDowntime);
	        String totalDowntimeString = sdf.format(totalDowntimeDate);
	        System.out.println("SMS will be clear before "+totalDowntimeString);
	        /*
	         *	Will not attempt to request the file resent. Thus, set all the SENTOK to true
	         */

			SQLstatement = "UPDATE UMH_SMS_TEMP_T SET SENTOK='true' WHERE LOGDATETIME < TO_DATE('"+totalDowntimeString+"')";
			System.out.println(SQLstatement);
			statement.executeUpdate(SQLstatement);

        	SQLstatement = "UPDATE UMH_FTPRETRY_TEMP_T SET SENTOK='true'";
			statement.executeUpdate(SQLstatement);

			stopWoSent = false;
			if(!woSentT1.isAlive())
			{
				woSentT1 = new UMHIntf("4",orbmain,args);
				woSentT1.start();
			}			

			//Thread.sleep(3000);

			stopSmsSent = false;
			if(!smsSentT1.isAlive())
			{
				smsSentT1 = new UMHIntf("3",orbmain,args);
				smsSentT1.start();
			}

			//Thread.sleep(3000);
			
			stopFtpRetry = false;
			if(!ftpRetryT1.isAlive())
			{
				ftpRetryT1 = new UMHIntf("2",orbmain,args);
				ftpRetryT1.start();
			}

			init = true;
			stopDupAlarm = false;
			if(!dupAlarmListT1.isAlive())
			{
				dupAlarmListT1 = new UMHIntf("1",orbmain,args);
				dupAlarmListT1.start();	
			}
		}
		catch(Exception e)
		{
			System.out.println("Exception Error :"+e);
		}

		return true;
	}

	public static void Server()
	{
		String nameService = new String();
		String ITRANSPORTContext= new String();
		String UMHContext = new String();
		String serverObject = new String();
		try
		{
			/*
	         *	Get the time interval of each message from 
	         *	properties file in umh.properties
	         */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
			nameService = pt.getProperty("PTY_NAMINGSERVICE");
			//System.out.println("Naming Service :"+nameService);
			ITRANSPORTContext = pt.getProperty("PTY_UMHMAINTCONTEXT");
			UMHContext = pt.getProperty("PTY_UMHCONTEXT");
	 		serverObject = pt.getProperty("PTY_UMHSERVEROBJECT");

	 		System.out.println(nameService);
	 		System.out.println(UMHContext);
	 		System.out.println(serverObject);
		}
		catch(IOException ioe)
		{
			System.out.println("IO Exception :"+ioe);
		}

		try
		{
			FileWriter fileUmhServer = new FileWriter(".//SERVERUMH.txt",true);
			PrintWriter fileOutputUmhServer = new PrintWriter(fileUmhServer);
			
			// 1. Initialize the ORB
			//org.omg.CORBA.ORB orb = org.omg.CORBA.ORB.init(args,null);
			System.out.println("1");

			// 2. Get a reference to the root POA
			org.omg.PortableServer.POA root_poa =
				org.omg.PortableServer.POAHelper.narrow(
					orbThread.resolve_initial_references("RootPOA"));
			System.out.println("2");
			// 3. Create policies for the market POA
			org.omg.CORBA.Policy[] umh_policies = {
				root_poa.create_lifespan_policy(
					org.omg.PortableServer.LifespanPolicyValue.PERSISTENT)
			};
			System.out.println("3");
			// 4. Create market POA capable of creating persistent objects
			org.omg.PortableServer.POA umh_poa =
				root_poa.create_POA("umh_poa",
					root_poa.the_POAManager(), umh_policies);
			System.out.println("4");
		
			// 5. Create the CORBA object for the UMH
			ITPT_UMHImpl umh_servant = new ITPT_UMHImpl();
			umh_poa.activate_object(umh_servant);
			ITPT_UMH umh = umh_servant._this(orbThread);
			// ** ITPT_UMH is the interface name ** //

			System.out.println("get reference");
			// 7. Get a reference to the initial naming context
			org.omg.CORBA.Object obj =
				orbThread.resolve_initial_references(nameService);
			NamingContextExt context =
				NamingContextExtHelper.narrow(obj);
			//System.out.println("Create the UMH context");
			fileOutputUmhServer.println("NameService :" +nameService);

			// 8. Create the UMH context
			String str_name = ITRANSPORTContext;
			//String str_name = "ITRANSPORT";
			System.out.println(str_name);
			fileOutputUmhServer.println("ITRANSPORTCONTEXT :"+str_name);

			NameComponent [] name = context.to_name(str_name);

			System.out.println("5");
			//context.bind_new_context(name);
			System.out.println(name[0]);

			try{
				context.bind_new_context(name);	
			}catch(AlreadyBound ex){
				System.out.println("Try to resolve "+str_name);
				context.resolve(name);
			}

			//context.new_context();
			//NamingContext nc1 = context.bind_new_context(name);
			//context.rebind(name,umh);
			System.out.println("5");
			//System.out.println("Bind umh.UMHObject object with the UMH name");

			str_name = UMHContext;
			//str_name = "ITRANSPORT/UMH";
			//str_name = "UMH";
			fileOutputUmhServer.println("UMHContext :"+str_name);
			name = context.to_name(str_name);
			try{
				context.bind_new_context(name);
			}catch(AlreadyBound ex){
				System.out.println("Try to resolve "+str_name);
				context.resolve(name);
			}

			System.out.println(name[0]);
			//System.out.println(name[1]);
			//context.bind_new_context(name);
			//context.bind_new_context(name);
			//context.rebind(name,umh);

			// 10. Bind umh.UMHObject object with the UMH name
			System.out.println("6");
			str_name =serverObject;
			fileOutputUmhServer.println("ITRANSPORT Object :"+str_name);
			//str_name ="ITRANSPORT/UMH/itpt_umh";
			//str_name ="itpt_umh";
			name = context.to_name(str_name);

			context.rebind(name,umh);

			// 11. Activate the POA manager
			root_poa.the_POAManager().activate();

			// 12. Wait for incoming requests
			fileOutputUmhServer.println(new java.util.Date() +": UMH Server is ready.");
			System.out.println("UMH Server is ready.");
			fileOutputUmhServer.println();
			fileOutputUmhServer.close();
			orbThread.run();	
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
	
	private static boolean createWorkorderUponLinkDown(Connection connection, String serverName, String portNumber, String sid, String DBusername, String decDbPassword,
			                                 String umhEquipmentCode, String umhFailureCode, String umhProblemCode, String dirLog)
	{
		boolean result = false;

		try
		{
			System.out.println("Exception org.omg.CORBA.OBJECT_NOT_EXIST.");
			System.out.println("Inserting record for link down");

			String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
	        System.out.println("URL = "+ url);

	        String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);

			connection = DriverManager.getConnection(url, DBusername, decDbPassword);

	        /*
	         *	Get System Date/Time
	         */
	        PreparedStatement pstmt = connection.prepareStatement("SELECT TO_CHAR(SYSDATE,'YYYY-MM-DD HH24:MI:SS') FROM DUAL");
	        ResultSet rset = pstmt.executeQuery();
	        rset.next();
	        String datetime = rset.getString(1);
	        if (rset != null)
	        	rset.close();
	        if (pstmt != null)
	        	pstmt.close();

	        //Checks if the previous failure already processed
	        String sql1 = "SELECT WORK_ORDER_ID,EQPSTATUSSEQ,PROCESSEDOK,STATUS " +
			"FROM UMHINTERFACE.ITPT_EQPSTATUS_TEMP_T "+
			"WHERE EQUIPMENT_CODE='"+umhEquipmentCode+"' AND FAILURECLASS = '"+umhFailureCode+"' "+
			"AND LOGDATETIME = (SELECT MAX(LOGDATETIME) "+
					"FROM UMHINTERFACE.ITPT_EQPSTATUS_TEMP_T "+
					"WHERE EQUIPMENT_CODE ='"+umhEquipmentCode+"' AND FAILURECLASS = '"+umhFailureCode+"')";
			System.out.println("SQL1 = "+ sql1);

			PreparedStatement p1stmt= connection.prepareStatement(sql1);
			ResultSet r1set = p1stmt.executeQuery();

			boolean r1Available = r1set.next();
			String processedOK = null;
			String status = null;

        	if(r1Available)
        	{
        		processedOK = r1set.getString(3);
        		status = r1set.getString(4);
        	}

    		System.out.println("processedOK = "+ processedOK + ", status = "+ status);
    		if (r1Available && "true".equalsIgnoreCase(processedOK) && "true".equalsIgnoreCase(status) || 
    			processedOK == null && status == null)
    		{
        		//not found
        		PreparedStatement p3stmt = connection.prepareStatement("SELECT UMHINTERFACE.EQPSTATUSSEQ.NEXTVAL FROM DUAL");
				ResultSet r3set = p3stmt.executeQuery();
				if (r3set.next()) 
				{
					int seqNo = r3set.getInt(1);

					Statement statement = connection.createStatement();

					String SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
			        statement.executeUpdate(SQLstatement);

			        SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
					java.util.Date now = new java.util.Date();
					String dailylogDate=simpledateformat.format(now);
			        FileWriter fileItptLinkFail= new FileWriter(dirLog+"UMH_ITPTLINKFAIL_"+dailylogDate+".txt",true);
					PrintWriter fileOutputItptLinkFail = new PrintWriter(fileItptLinkFail);

					//Suharman 12/01/2011 : Insert into ITPT_EQPSTATUS_TEMP_T table with status='false'
					SQLstatement = "INSERT INTO UMHINTERFACE.ITPT_EQPSTATUS_TEMP_T VALUES('"+ datetime+"','false','"+umhEquipmentCode+"','"+datetime +"',null," +
				       "'false','"+umhFailureCode+"','"+umhProblemCode+"','"+seqNo+"')";

					System.out.println("SQL = "+ SQLstatement);
			        statement.executeUpdate(SQLstatement);

			        if (statement != null) 
			        	statement.close();
			        
			        fileOutputItptLinkFail.println("Date/Time ITPTLinkFail :"+new java.util.Date());
			        fileOutputItptLinkFail.println("Insert a record => true");
			        fileOutputItptLinkFail.println();
			        fileOutputItptLinkFail.close();	
				}

				if (r3set != null)
					r3set.close();
    		}

        	if (r1set != null)
				r1set.close();

			if (connection != null)
				connection.close();
			
			result = true;
		}
		catch(SQLException sqlE)
		{
			System.out.println("(PING) :Encountered SQLException = " + sqlE);
		}
		catch(Exception e)
		{
			System.out.println("(PING) :Encountered Exception = " + e);
		}
		
		return result;
	}
}
	

