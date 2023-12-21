/*
 *
 *	Filename: ITPTeqpStatusLoop.java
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
import psdi.mbo.WFMboRemote;
import psdi.util.MXSession;
import psdi.util.MXSystemException;
 
 public class ITPTeqpStatusLoop extends Thread
 {	
 	/*
 	 *	This is a forever loop function to look for Equipment Status record
 	 *	which have not been processed. It will get the records from
 	 *	ITPT_EQPSTATUS_TEMP_T table which the processedOK flag is false.
 	 *	It will update the processedOK flag to true after
 	 *	it sent to MAXIMO.
 	 *	
 	 *	@Author				Thien Thau Huang
 	 *	@Date Created		24 Nov 2004
 	 *
 	 *	@Delivery Tag $Tag:  $
	 * 	@CVS $Revision: 1.9 $
 	 *	@Date Modified $Date: 2005/08/04 06:49:22 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: ITPTeqpStatusLoop.java,v $
 	 *	@Revision History Revision 1.9  2005/08/04 06:49:22  thauhuang
 	 *	@Revision History athau20050803 : To get the unique pair of up and down status of each equipment. This is to make sure it get and update the work order id correctly if there is 2 pair of up and down equipment receive in a short time.
 	 *	@Revision History
 	 *	@Revision History Revision 1.8  2005/08/02 03:08:51  thauhuang
 	 *	@Revision History athau20050802 : PRID : FF_EM_011 - To get the work order id after each successful creation and route of the work order. Thus when the next eqp status up received, it will retrieve the recent eqp status down work order id.
 	 *	@Revision History
 	 *	@Revision History Revision 1.7  2005/07/14 03:34:52  thauhuang
 	 *	@Revision History athau20050707 : remove test data "injured" word.
 	 *	@Revision History
 	 *	@Revision History Revision 1.6  2005/05/30 00:21:52  thauhuang
 	 *	@Revision History athau20050530 : add directory path for the log files
 	 *	@Revision History
 	 *	@Revision History Revision 1.5  2005/05/05 09:56:33  thauhuang
 	 *	@Revision History athau20050505 : add cvs log comment.
 	 *	@Revision History remove debugging line.
 	 *	@Revision History
 	 *
 	 */

	// Log4J Logger
	private static final Logger logger = Logger.getLogger(ITPTeqpStatusLoop.class);

// 	public static void main(String []args){
//	public void run(){
 	public static void ITPTEqpStatus()
 	{
 		Connection connection = null;
 		String sleepTime = "2000";

  		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		//String DBpassword=new String();
 		String encDbPassword = new String();
		String decDbPassword = new String();

 		String EquipmentCode = new String();
 		String WFDescriptionFTPEQTI = new String();
 		String WFDescriptionFTPDAPB = new String();
 		String WFDescriptionFTPSCMS = new String();

 		String WFDescriptionSMS = new String();
 		String WFDescriptionEMASLINK = new String();
 		String WFDescriptionGLIDELINK = new String();
 		String WFDescriptionSTAGING = new String();
 		String WFDescriptionEALINK = new String();
 		String WFDescriptionPGSLINK = new String();
 		String WFDescriptionUMHLINK = new String();

		String umhEquipmentCode = "";
		String umhFailureCode = "";
		String umhProblemCode = "";

 		int eqpStatusSeq = 0;
 		//String dirLog= new String();		
		try
		{
			/*
	         *	Get the time interval of each message from 
	         *	properties file in umh.properties
	         */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);

			sleepTime = pt.getProperty("PTY_EQPSLEEP_TIME");
			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
	 		//DBpassword=pt.getProperty("PTY_DBPASSWORD");

	 		encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");

	 		umhEquipmentCode  = pt.getProperty("PTY_UMH_EQUIPMENTCODE");
	 		umhFailureCode  = pt.getProperty("PTY_UMH_FAILURECODE");
	 		umhProblemCode  = pt.getProperty("PTY_UMH_PROBLEMCODE");

	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");
	 		
	 		WFDescriptionFTPEQTI = pt.getProperty("PTY_WFDESCRIPTIONEQPFTPEQTI");
	 		WFDescriptionFTPDAPB = pt.getProperty("PTY_WFDESCRIPTIONEQPFTPDAPB");
	 		WFDescriptionFTPSCMS = pt.getProperty("PTY_WFDESCRIPTIONEQPFTPSCMS");

	 		WFDescriptionSMS = pt.getProperty("PTY_WFDESCRIPTIONEQPSMS");

	 		WFDescriptionEMASLINK = pt.getProperty("PTY_WFDESCRIPTIONEQPEMASLINK");
	 		WFDescriptionGLIDELINK = pt.getProperty("PTY_WFDESCRIPTIONEQPGLIDELINK");

	 		WFDescriptionEALINK = pt.getProperty("PTY_WFDESCRIPTIONEQPEALINK");
	 		WFDescriptionPGSLINK = pt.getProperty("PTY_WFDESCRIPTIONEQPPGSLINK");

	 		WFDescriptionSTAGING = pt.getProperty("PTY_WFDESCRIPTIONEQPSTAGING");

	 		WFDescriptionUMHLINK = pt.getProperty("PTY_WFDESCRIPTIONEQPUMHLINK");

	 		//dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
	 		//System.out.println("Sleep Time :"+sleepTime);
		}
		catch(IOException ioe)
		{
			//System.out.println("(ITPTeqpStatusLoop) IO Exception :"+ioe);
			logger.debug("(ITPTeqpStatusLoop) IO Exception :"+ioe);
		}
		
		MXSession session = MXSession.getSession();
		 
// 		while(true){

 			try
 			{
				boolean updWO = false;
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

		        //SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
		        
				SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

				System.out.println("(ITPTeqpStatusLoop) Start fetch from database ; "+new java.util.Date()  );
				logger.debug("(ITPTeqpStatusLoop) Start fetch from database ; "+new java.util.Date()  );

				String SQLstatement = new String();

		        SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'DD-MM-YYYY HH24:MI:SS'";
	        	statement.executeUpdate(SQLstatement);

		        PreparedStatement pstmt = connection.prepareStatement("SELECT "+
		        		"STATUS,EQUIPMENT_CODE,DETECTED_TIME,WORK_ORDER_ID,EQPSTATUSSEQ,FAILURECLASS,PROBLEMCODE "+
		        	"FROM ITPT_EQPSTATUS_TEMP_T WHERE PROCESSEDOK='false' ORDER BY LOGDATETIME");

		        ResultSet rset = pstmt.executeQuery();

				while(rset.next())
				{
					String Status = rset.getString(1);
					EquipmentCode = rset.getString(2).toUpperCase();
					
					long DetectedTime = sdf1.parse(rset.getString(3)).getTime();
					java.util.Date DetectedTimeD = new java.util.Date(DetectedTime);
					//String DetectedTimeString = sdf1.format(DetectedTimeD);

					//pstmt = connection.prepareStatement("SELECT WORK_ORDER_ID,EQPSTATUSSEQ,FAILURECLASS,PROBLEMCODE "+
					//"FROM ITPT_EQPSTATUS_TEMP_T "+
					//"WHERE EQUIPMENT_CODE ='"+EquipmentCode+"' AND PROCESSEDOK='false' "+
					//"AND STATUS='"+Status+"'"+
					//"AND LOGDATETIME = (SELECT MAX(LOGDATETIME) "+
					//    "FROM ITPT_EQPSTATUS_TEMP_T "+
					//	  "WHERE EQUIPMENT_CODE ='"+EquipmentCode+"' "+
					//    "AND STATUS='"+Status+"') AND PROCESSEDOK='false'");

					//ResultSet rset1 = pstmt.executeQuery();
					//boolean haveRecord = rset1.next();
			        String WORK_ORDER_ID = new String();
			        String failureClass = new String();
			        String problemCode = new String();
			        eqpStatusSeq = rset.getInt(5);
			        failureClass = rset.getString(6);
		        	problemCode = rset.getString(7);

			        if("true".equalsIgnoreCase(Status))
			        {
			        	//WORK_ORDER_ID = rset1.getString(1);
			        	PreparedStatement p1stmt= connection.prepareStatement("SELECT WORK_ORDER_ID,EQPSTATUSSEQ " +
			        									"FROM ITPT_EQPSTATUS_TEMP_T "+
			        									"WHERE EQUIPMENT_CODE='"+EquipmentCode+"' "+
			        									"AND PROCESSEDOK='true' AND "+
			        									"STATUS='false' AND LOGDATETIME = (SELECT MAX(LOGDATETIME) "+
			        											"FROM ITPT_EQPSTATUS_TEMP_T "+
			        											"WHERE EQUIPMENT_CODE ='"+EquipmentCode+"' AND "+
			        											"STATUS='false' AND PROCESSEDOK='true')");

			        	/*
			        	System.out.println("SELECT WORK_ORDER_ID,EQPSTATUSSEQ " +
			        									"FROM ITPT_EQPSTATUS_TEMP_T "+
			        									"WHERE EQUIPMENT_CODE='"+EquipmentCode+"' "+
			        									"AND PROCESSEDOK='true' AND "+
			        									"STATUS='false' AND LOGDATETIME = (SELECT MAX(LOGDATETIME) "+
			        											"FROM ITPT_EQPSTATUS_TEMP_T "+
			        											"WHERE EQUIPMENT_CODE ='"+EquipmentCode+"' AND "+
			        											"STATUS='false' AND PROCESSEDOK='true')");
			        											*/
			        	logger.debug("SELECT WORK_ORDER_ID,EQPSTATUSSEQ " +
								"FROM ITPT_EQPSTATUS_TEMP_T "+
								"WHERE EQUIPMENT_CODE='"+EquipmentCode+"' "+
								"AND PROCESSEDOK='true' AND "+
								"STATUS='false' AND LOGDATETIME = (SELECT MAX(LOGDATETIME) "+
										"FROM ITPT_EQPSTATUS_TEMP_T "+
										"WHERE EQUIPMENT_CODE ='"+EquipmentCode+"' AND "+
										"STATUS='false' AND PROCESSEDOK='true')");

			        	ResultSet r1set = p1stmt.executeQuery();
			        	if(r1set.next())
			        	{
			        		WORK_ORDER_ID = r1set.getString(1);
			        		int statusSeq = r1set.getInt(2);
			        		
			        		SQLstatement = "UPDATE ITPT_EQPSTATUS_TEMP_T SET "+
											" WORK_ORDER_ID='"+WORK_ORDER_ID+"' "+
											"WHERE EQPSTATUSSEQ ='"+statusSeq+"'";
			        		//statement = connection.createStatement();
							statement.execute(SQLstatement);
			        	}
			        	if (r1set != null)
			        		r1set.close();
			        	if (p1stmt != null)
			        		p1stmt.close();
			        }
			        
			        String WFDescription = new String();
			        String SiteID = "";
			        String eqpt_typ = "";

			        if("STAGING".equalsIgnoreCase(EquipmentCode))
			        {
			        	WFDescription = WFDescriptionSTAGING;
			        }
			        else if("EMASLINK".equalsIgnoreCase(EquipmentCode))
			        {
			        	WFDescription = WFDescriptionEMASLINK;
			        }
			        else if("GLIDELINK".equalsIgnoreCase(EquipmentCode))
			        {
			        	WFDescription = WFDescriptionGLIDELINK;
			        }
			        else if("EALINK".equalsIgnoreCase(EquipmentCode))
			        {
			        	WFDescription = WFDescriptionEALINK;
			        }
			        else if("PGSLINK".equalsIgnoreCase(EquipmentCode))
			        {
			        	WFDescription = WFDescriptionPGSLINK;
			        }
			        else if("SMSSERVICE".equalsIgnoreCase(EquipmentCode))
			        {
			        	WFDescription = WFDescriptionSMS;
			        }
			        else if("FTPFAIL".equalsIgnoreCase(EquipmentCode))
			        {
			        	if("EQTI".equalsIgnoreCase(problemCode))
			        	{
			        		WFDescription = WFDescriptionFTPEQTI;
			        	}
			        	else if("DAPB".equalsIgnoreCase(problemCode))
			        	{
			        		WFDescription = WFDescriptionFTPDAPB;
			        	}
			        	else if("SCMS".equalsIgnoreCase(problemCode))
			        	{
			        		WFDescription = WFDescriptionFTPSCMS;
			        	}
			        }
			        //Suharman 12/01/2010 - Create workorder with new equipment code
			        else if(EquipmentCode.equalsIgnoreCase(umhEquipmentCode)) 
			        {
			        	System.out.println("Equipment Code = "+umhEquipmentCode);
			        	System.out.println("Failure Code = "+umhFailureCode);
			        	System.out.println("Problem Code = "+umhProblemCode);
			        	WFDescription = WFDescriptionUMHLINK;

			        	SiteID = "EMAS";
			        	eqpt_typ ="OTHERS";
			        	EquipmentCode = umhEquipmentCode;
			        	failureClass = umhFailureCode;
			        	problemCode = umhProblemCode;
			        }

			        /*
			         *	Retrieve the SiteID from MAXIMO.EQUIPMNT Table
			         *
			         */
			        pstmt = connection.prepareStatement("SELECT SITEID, EQPT_TYP "+
			        			"FROM MAXIMO.EQUIPMENT "+
			        			"WHERE EQNUM LIKE '"+EquipmentCode.trim()+"'");
			        ResultSet rset1 = pstmt.executeQuery();

			        boolean found = rset1.next();
			        logger.debug("(ITPTeqpStatusLoop) Record ?"+found);
			        logger.debug("SELECT SITEID,EQPT_TYP "+
			        			"FROM MAXIMO.EQUIPMENT "+
			        			"WHERE EQNUM LIKE '"+EquipmentCode.trim()+"'");
			        logger.info("(ITPTeqpStatusLoop) Equipment Code = "+EquipmentCode);

			        if (found)
			        {
				        SiteID = rset1.getString(1);
				        eqpt_typ = rset1.getString(2);
			        }
			        logger.info("(ITPTeqpStatusLoop) Site ID = "+SiteID);
			        logger.info("(ITPTeqpStatusLoop) Eqpt Type = "+eqpt_typ);

			        if (rset1 != null)
			        	rset1.close();
			        if (pstmt != null)
			        	pstmt.close();

					/*
					 *	Update MAXIMO database based on Equipment Code
					 *	Need to set the flag in the MAXIMO
					 * 
					 *	Set the ProcessedOK to true to indicate
					 * 	it has been processed.
					 */
			        logger.info("(ITPTeqpStatusLoop) WORK_ORDER_ID = "+WORK_ORDER_ID);
					String WOID = new String();
					if( "false".equalsIgnoreCase(Status) )
					{
						WOID = EqStatusCreateWO(Status,
									EquipmentCode,SiteID,DetectedTimeD,
									eqpt_typ,failureClass,problemCode,session);
						updWO = true;
						logger.info("(ITPTeqpStatusLoop) Work Order ID = "+WOID);

						//Commented it's been handled by the maximo workflow
						//Suharman 12/01/2010 - Send email for UMH
						/*if(EquipmentCode.equalsIgnoreCase("OIM01"))
						{
							StringBuffer toEmail = new StringBuffer();
						    MboSetRemote mbosetremote = (MboSetRemote)session.getMboSet("MAXUSERGROUPS");
						    StringBuffer sqlWhere = new StringBuffer("GRPNAME='GP_UM_UM' or GRPNAME='GP_UM_TECH'");
						    mbosetremote.setWhere(sqlWhere.toString());
						    MboRemote mboremote;
						    for(int i = 0; (mboremote = (MboRemote)mbosetremote.getMbo(i)) != null; i++)          
			                {
						    	String username = mboremote.getUserName();
						    	
						    	if (username != null && username.trim().length()>0)
						    	{
						    		MboSetRemote mbosetremote1 = (MboSetRemote)session.getMboSet("LABOR");
						    		StringBuffer sqlWhere1 = new StringBuffer("LABORCODE='"+username+"'");
						    		mbosetremote1.setWhere(sqlWhere1.toString());
						    		
						    		MboRemote mboremote1;
								    for(int j = 0; (mboremote1 = (MboRemote)mbosetremote1.getMbo(j)) != null; j++)          
					                {
								    	if ("ACTIVE".equalsIgnoreCase(mboremote1.getString("STATUS")))
								    	{
								    		String email = mboremote1.getString("PAGEPIN");
								    		if (email != null && email.trim().length()>0)
								    		{
								    			if (toEmail.toString().length()>0)
								    				toEmail.append(",");

								    			toEmail.append(email);
								    		}
								    	}
					                }
						    	}
			                }
						    
							String adminEmail = MXServer.getMXServer().getConfig().getProperty("mxe.adminEmail");
							String title = "umhservapp MXServer Workflow assignment: WORK ORDER "+WOID+" - Link Down between i-transport and UMH";

							StringBuffer message = new StringBuffer();
							message.append("Content:").append("The following Workflow task was assigned to the contractor. Rectify fault found on workorder.");
							MXServer.sendEMail(toEmail.toString(), (adminEmail!=null)?adminEmail:"", title, message.toString());
						}*/
					}
					else if("true".equalsIgnoreCase(Status) && WORK_ORDER_ID != null && !WORK_ORDER_ID.equalsIgnoreCase("null"))
					{
						/*
						 *	Get the AssignID for Auto ACK
						 */
						pstmt = connection.prepareStatement("SELECT WONUM,ASSIGNID,SITEID "+
									"FROM UMH_SMS_WORKFLOW "+
									"WHERE WONUM='"+WORK_ORDER_ID+"'");
						rset1 = pstmt.executeQuery();
						
						logger.info("WFDescription = "+ WFDescription);
						//String WONum = new String();
						String WFID = new String();
						//String WorkFlowActive = new String();
						String AssignID = new String();
						if(rset1.next())
						{
							//WONum = rset1.getString(1);
							WFID = rset1.getString(2);
							PreparedStatement pstmt1 = connection.prepareStatement("SELECT ASSIGNSTATUS,ASSIGNID "+
									"FROM MAXIMO.WFASSIGNMENT "+
									"WHERE WFID='"+WFID+"' AND "+
									"ASSIGNCODE='USR_INT' AND "+ 
									"RECORDKEY='"+WORK_ORDER_ID+"' AND "+
									"DESCRIPTION='"+WFDescription.trim()+"' AND "+
									"SITEID='"+SiteID+"'");
							logger.debug("SELECT ASSIGNSTATUS,ASSIGNID "+
									"FROM MAXIMO.WFASSIGNMENT "+
									"WHERE WFID='"+WFID+"' AND "+
									"ASSIGNCODE='USR_INT' AND "+ 
									"RECORDKEY='"+WORK_ORDER_ID+"' AND "+
									"DESCRIPTION='"+WFDescription+"' AND "+
									"SITEID='"+SiteID+"'");
							ResultSet rset2 = pstmt1.executeQuery();
							if(rset2.next())
							{
								//WorkFlowActive = rset2.getString(1);
								AssignID = rset2.getString(2);
							}
							rset2.close();
							pstmt1.close();
							
						}
						rset1.close();

						logger.info("ASSIGNID = "+ AssignID);
						WOID = UpdateEqStatus(WORK_ORDER_ID,Status, SiteID,DetectedTimeD,session);
						
						updWO = AutoACK(AssignID,SiteID,session);
					}
					else if("true".equalsIgnoreCase(Status) && (WORK_ORDER_ID==null || WORK_ORDER_ID.equalsIgnoreCase("null")) )
					{
						WOID="";
						updWO=true;
						logger.info("Status is true and work order is null");
					}
					
					if(!"NOTUPD".equalsIgnoreCase(WOID) && updWO)
					{
						SQLstatement = "UPDATE ITPT_EQPSTATUS_TEMP_T SET "+
											"PROCESSEDOK='true', WORK_ORDER_ID='"+WOID+"'"+
											"WHERE EQPSTATUSSEQ ='"+eqpStatusSeq+"'";
						logger.debug(SQLstatement);
						statement = connection.createStatement();
						statement.execute(SQLstatement);	
					}
					else if("NOTUPD".equalsIgnoreCase(WOID) || !updWO)
					{
						SQLstatement = "UPDATE ITPT_EQPSTATUS_TEMP_T SET "+
											"PROCESSEDOK='excep', WORK_ORDER_ID='"+WOID+"'"+
											"WHERE EQPSTATUSSEQ ='"+eqpStatusSeq+"'";
						statement = connection.createStatement();
						statement.execute(SQLstatement);	
					}

					Thread.sleep(Integer.parseInt(sleepTime));
				}

				rset.close();
		        rset = null;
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
					FileWriter file2 = new FileWriter(dirLog+"EqptStatusExceptionErrorLog"+dailylogDate+".txt",true);
					PrintWriter fileOutput = new PrintWriter(file2);
					*/
					logger.debug("(ITPTeqpStatusLoop) Exception " +e);
					logger.error("Date :"+new java.util.Date()+" - Exception Error :"+e);
					logger.error("(ITPTeqpStatusLoop) EQP Seq Num :"+eqpStatusSeq);
					//fileOutput.println();
					//fileOutput.close();

					String SQLstatement = "UPDATE ITPT_EQPSTATUS_TEMP_T SET "+
									"PROCESSEDOK='error' "+
									"WHERE EQPSTATUSSEQ ='"+eqpStatusSeq+"'";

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
				catch(SQLException sqle)
				{
					logger.error("(ITPTeqpStatusLoop) SQL Exception :"+sqle);					
				}/*catch(IOException ioe){
					System.out.println("(ITPTeqpStatusLoop) IO Exception "+ioe);
				}*/
		    }
		    finally
		    {
		    	/*try{
		    		Thread.sleep(Integer.parseInt(sleepTime));
		    	}catch(InterruptedException x){
					System.out.println("(ITPTeqpStatusLoop) Interrupted Exception :"+x);
				}*/

		    	System.gc();
		    }
 			
// 		}// end while(true) loop
 		
 	}// end public static void main(String []args)

 	public static String UpdateEqStatus(String WOID, String EqStatus, 
					String Site,java.util.Date DetectedTimeD,
					MXSession session) throws Exception 
	{
	//public static void main(String [] args){
		String Host = new String();
		String username = new String();
		//String password = new String();
		//Site = "BEDFORD";
		//String Host = "ATHAU";
		//String username = "smith";
		//String password = "smith1";
		//String dirLog= new String();
		String encPassword = new String();
		String decPassword = new String();
		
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
			logger.debug("Host :"+Host);
			encPassword = pt.getProperty("PTY_ENCMAXIMOLOGIN");
			logger.debug("Host :"+Host);
			
			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
			//dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}catch(IOException ioe){
			logger.debug("IO Exception :"+ioe);
		}
		
		String wonum = new String();
		try{
			//if(!session.isConnected()){
				session.setHost(Host);
		        session.setUserName(username);
		        session.setPassword(decPassword);
		        session.setSite(Site);
		        session.connect();
		        String s2 = session.getURLAsString();
		        
		        logger.debug(s2);	
		        //}
	        
			java.util.Date date1 = new java.util.Date();
			logger.info("Current Date/Time: "+date1);
			wonum = WOID;
			/*
			 *	Set Equipment Status to up
			 *	Set Alarm Close Time for the Equipment
			 */
			//System.out.println("session.getMboSet :"+wonum);
			WOSetRemote mbosetremote = (WOSetRemote)session.getMboSet("WORKORDER"); 
			mbosetremote.setWhere("wonum='"+wonum+"'");
			//System.out.println("mbosetremote.getMbo(0) :"+wonum);
			WORemote mboremote = (WORemote) mbosetremote.getMbo(0);
			//System.out.println("update task :"+wonum);
			mboremote.setValue("ALARM_ClOSE_TIME",DetectedTimeD);
			//System.out.println("update task :"+wonum);
			mbosetremote.save(); 
			
			mbosetremote.setWhere("parent='"+wonum+"'");
			mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.setValue("ALARM_ClOSE_TIME",DetectedTimeD);
			//System.out.println("update parent :"+wonum);
			mbosetremote.save(); 
			
			logger.info("finish update parent :"+wonum + " "+new java.util.Date());

			return wonum;
		}catch(MXSystemException mxse){
			logger.debug("MXSystemException "+mxse );
			session.disconnect();
			return "NOTUPD";
		}
	}
	
	public static String EqStatusCreateWO(String EqStatus, 
					String EquipmentCode,String Site,java.util.Date DetectedTimeD,
					String eqpt_typ,String failureClass,
					String problemCode,MXSession session) 
		throws Exception 
    {
		System.out.println("Entering EqStatusCreateWO..");

		String Host = new String();
		String username = new String();
		//String password = new String();
		//Site = "BEDFORD";
		//String Host = "ATHAU";
		//String username = "smith";
		//String password = "smith1";
		String encPassword = new String();
		String decPassword = new String();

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
			logger.debug("Host :"+Host);
			encPassword = pt.getProperty("PTY_ENCMAXIMOLOGIN");
			logger.debug("Host :"+Host);

			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
		}
		catch(IOException ioe)
		{
			logger.debug("IO Exception :"+ioe);
		}

		String wonum = new String();
		try
		{
			//if(!session.isConnected()){
				session.setHost(Host);
		        session.setUserName(username);
		        session.setPassword(decPassword);
		        session.setSite(Site);
		        session.connect();
		        String s2 = session.getURLAsString();

		        logger.debug(s2);	
		    //}

			java.util.Date date1 = new java.util.Date();
			logger.debug("Current Date/Time: "+date1);

			/*
			 *	Create Work Order
			 */
			WOSetRemote mbosetremote = (WOSetRemote)session.getMboSet("WORKORDER");
			WORemote mboremote = (WORemote) mbosetremote.addAtEnd();

			wonum = mboremote.getString("WONUM");
			System.out.println("wonum = "+wonum);

			mboremote.setValue("wo2", "EMWO", 11L);
			mboremote.setValue("EQPT_TYP",eqpt_typ.toUpperCase(), 11L);
			//System.out.println(EquipmentCode+"'");
			mboremote.setValue("EQNUM",EquipmentCode.toUpperCase(), 11L);
			//System.out.println(DetectedTimeD);
			mboremote.setValue("FAULT_DETECT_DT",DetectedTimeD, 11L);
			mboremote.setValue("RECTIFY_STATUS", "N", 11L);
			//System.out.println(failureClass);
			mboremote.setValue("REPT_FAILURECODE",failureClass, 11L);
			//System.out.println(problemCode);
			mboremote.setValue("REPT_PROBLEMCODE", problemCode, 11L);
			mboremote.setValue("DESCRIPTION",problemCode, 11L);
			mboremote.setValue("ENV_COND","OTHERS", 11L);
			mboremote.setValue("WORKTYPE","CM", 11L);
			mbosetremote.save();

			/*
			 *	Create Task Work Order
			 */
			int taskid = 10;
			mboremote = (WORemote) mbosetremote.add();
			mboremote.setValue("wo2", "EMWO", 11L);
			mboremote.setValue("ISTASK", true ,11L);
			mboremote.setValue("TASKID", taskid,11L);
			mboremote.setValue("PARENT",wonum,11L);

			//System.out.println(eqpt_typ);
			mboremote.setValue("EQPT_TYP",eqpt_typ.toUpperCase());
			//System.out.println(EquipmentCode);
			mboremote.setValue("EQNUM",EquipmentCode.toUpperCase());
			//System.out.println(DetectedTimeD);
			mboremote.setValue("FAULT_DETECT_DT",DetectedTimeD);
			mboremote.setValue("RECTIFY_STATUS", "N");
			//System.out.println(failureClass);
			mboremote.setValue("REPT_FAILURECODE",failureClass);
			//System.out.println(problemCode);
			mboremote.setValue("REPT_PROBLEMCODE", problemCode);
			mboremote.setValue("DESCRIPTION",problemCode);
			mboremote.setValue("ENV_COND","OTHERS");
			mboremote.setValue("WORKTYPE","CM");
			mbosetremote.save();

			/*
			 *	Change Status
			 */
			System.out.println("Change Status");
			System.out.println("=============");
			mbosetremote = (WOSetRemote)session.getMboSet("WORKORDER");
			mbosetremote.setWhere("wonum='"+wonum+"'");
			mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.changeStatus("APPR",session.getDate(),"AUTO APPR");
			mbosetremote.save();

			logger.debug("change status "+wonum);

	        /*
			 *	Initiate Workflow
			 */
			System.out.println("Initiate Workflow");
			System.out.println("=================");
			mbosetremote = (WOSetRemote)session.getMboSet("WORKORDER");
			mbosetremote.setWhere("wonum='"+wonum+"'");
			mboremote = (WORemote) mbosetremote.getMbo(0);
			logger.debug("initiateWorkflow 1 :" );
			mboremote.initiateWorkflow("EQUIPMENT DOWN");
			logger.debug("initiateWorkflow 2 :" );
			mbosetremote.save();

			logger.debug("(ITPTEQPSTATUS) End Create WO"+new java.util.Date());			

			return wonum;
		}
		catch(MXSystemException mxse)
		{
			System.out.println("MXSystemException 1 :"+mxse);
			logger.debug("MXSystemException 1 :"+mxse );
			session.disconnect();
			return "NOTUPD";
		}
	}

	public static boolean AutoACK(String assignID, String siteID,MXSession session) throws Exception
	{
		String Host = new String();
		String username = new String();
		//String password = new String();
		
		String encPassword = new String();
		String decPassword = new String();
		try{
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
			logger.debug("Host :"+Host);
			
			encPassword = pt.getProperty("PTY_ENCMAXIMOLOGIN");
			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
		}catch(IOException ioe){
			logger.debug("IO Exception :"+ioe);
		}
		
		try{
//			if(!session.isConnected()){
				session.setHost(Host);
		        session.setUserName(username);
		        session.setPassword(decPassword);
		        session.setSite(siteID);
		        session.connect();
//		        String s2 = session.getURLAsString();	
//			}
				        
	        psdi.workflow.WFAssignmentSetRemote wfassignmentsetremote = (psdi.workflow.WFAssignmentSetRemote)session.getMboSet("WFASSIGNMENT");
	        wfassignmentsetremote.setWhere("ASSIGNID='"+assignID+"'");
	        psdi.workflow.WFAssignmentRemote wfassignmentremote = (psdi.workflow.WFAssignmentRemote)wfassignmentsetremote.getMbo(0);
	        
	        psdi.workflow.WFInstanceRemote wfinstanceremote = (psdi.workflow.WFInstanceRemote)wfassignmentremote.getWFInstance();
	        
	        psdi.workflow.WFActionSetRemote wfactionsetremote = (psdi.workflow.WFActionSetRemote)session.getMboSet("WFACTION");
	        
	        int processid = wfassignmentremote.getInt("processid");
	        //System.out.println(processid);
	        String processrev = wfassignmentremote.getString("processrev");
	        //System.out.println(processrev);
	        String nodeid = wfassignmentremote.getString("nodeid");
	        //System.out.println(nodeid);
	        String sqlquery = "ProcessId = " + processid + "";
			        sqlquery += " AND ProcessRev = '" + processrev + "'";
			        sqlquery += " AND ActionValue = 'ACCEPT'";
			        sqlquery += " AND OwnerNodeId = '" + nodeid + "'";

			//System.out.println(sqlquery);
	        wfactionsetremote.setWhere(sqlquery);
	       
	        psdi.workflow.WFActionRemote wfactionremote = (psdi.workflow.WFActionRemote)wfactionsetremote.getMbo(0);
	        //System.out.println(wfactionremote.getString("actionid"));
	        //System.out.println(wfactionremote.getString("ownernodeid"));
	        
	        WFMboRemote wfmbo = wfinstanceremote.getWFMbo();
	        //System.out.println(wfmbo.getInternalStatus());
	        wfmbo.completeWorkflowAssignment(wfassignmentremote.getString("assignid"), wfactionremote.getString("actionid"), "");
	        
	        wfassignmentsetremote.save();
	        
	        logger.info("ROUTE SUCCESSFUL"+new java.util.Date());
	        return true;
		}
		catch(MXSystemException mxse)
		{
			logger.debug("MXSystemException "+mxse );
			session.disconnect();
			return false;
		}
	}
 }// end ITPTeqpStatusLoop class