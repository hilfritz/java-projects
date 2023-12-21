/*
 *
 *	Filename: ITPTsmsLoop.java
 *
 */
 
import java.sql.*;
import java.text.*;
import java.util.*;
import java.io.*;

import org.apache.log4j.Logger;

import psdi.mbo.*;
import psdi.app.workorder.*;
import psdi.util.*;

public class ITPTsmsLoop extends Thread
{
	/*	
	 *	This function is to update the Work Order 
	 *	when there is sms reply from contractor
	 *
	 *	@Author				Thien Thau Huang
	 *	@Date Created		25 Nov 2005
	 *
 	 *	@Delivery Tag $Tag:  $
	 * 	@CVS $Revision: 1.13 $
 	 *	@Date Modified $Date: 2006/03/08 07:33:41 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: ITPTsmsLoop.java,v $
 	 *	@Revision History Revision 1.13  2006/03/08 07:33:41  thauhuang
 	 *	@Revision History athau20060308 : modified the datetime string format to date format
 	 *	@Revision History
 	 *	@Revision History Revision 1.12  2005/12/21 03:47:03  thauhuang
 	 *	@Revision History athau20051221 : Add sms acknowlegdement for phase 2
 	 *	@Revision History
 	 *	@Revision History Revision 1.11  2005/07/14 03:34:11  thauhuang
 	 *	@Revision History athau20050707 : remove test data "injured" word.
 	 *	@Revision History ignore message which has more than 2 words in between each # in the SMS message.
 	 *	@Revision History
 	 *	@Revision History Revision 1.10  2005/06/13 08:52:47  thauhuang
 	 *	@Revision History athau20050613 : change the assignee code to USR_INT as the USR_INT_GL and USR_INT_TL will not be used.
 	 *	@Revision History
 	 *	@Revision History Revision 1.9  2005/05/30 00:21:52  thauhuang
 	 *	@Revision History athau20050530 : add directory path for the log files
 	 *	@Revision History
 	 *	@Revision History Revision 1.8  2005/05/26 09:32:03  thauhuang
 	 *	@Revision History athau20050526 : decrypt encrypted login password for user interface
 	 *	@Revision History
 	 *	@Revision History Revision 1.7  2005/05/14 09:30:51  thauhuang
 	 *	@Revision History athau20050514 : remove close preparestatement.
 	 *	@Revision History declare each resultset variable in each of the if else statement to make it only be access in the each of the nested if else statement
 	 *	@Revision History
 	 *	@Revision History Revision 1.6  2005/05/05 09:56:11  thauhuang
 	 *	@Revision History athau20050505 : add cvs log comment.
 	 *	@Revision History remove debugging line.
 	 *	@Revision History
	 *
	 */

	// Log4J Logger
	private static final Logger logger = Logger.getLogger(ITPTsmsLoop.class);

//	public static void main(String []args){
//	public void run(){
	public static void ITPTSms()
	{
		Connection connection = null;
 		String sleepTime = "1000";

 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
 		//String DBpassword=new String();
		String encDbPassword = new String();
		String decDbPassword = new String();

		String Message = new String();

		String WFDescription = new String();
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

			WFDescription = pt.getProperty("PTY_WFDESCRIPTION");
			dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
	 		//System.out.println("Sleep Time :"+sleepTime);
		}
		catch(IOException ioe)
		{
			logger.error("(ITPTsmsLoop) IO Exception :"+ioe);
			System.out.println("(ITPTsmsLoop) IO Exception :"+ioe);
		}

		MXSession  session = MXSession.getSession();

// 		while(true){

 			try
 			{
 				boolean updWO = false;
				boolean updWOAutoACK = false;
 				boolean smsfail=false;
 				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				//FileWriter file2 = new FileWriter(dirLog+"SMSErrorLog"+dailylogDate+".txt",true);
				//PrintWriter fileOutput = new PrintWriter(file2);

				/*	
				 *	Load the JDBC driver
				 */
		        String driverName = "oracle.jdbc.driver.OracleDriver";
		        Class.forName(driverName);

		        /*	
		         *	Create a connection
		         */

		        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
		        connection = DriverManager.getConnection(url, DBusername, decDbPassword);
		        Statement statement = connection.createStatement();

		        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

		        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

				System.out.println("(ITPTsmsLoop) Start fetch from database ; "+new java.util.Date()  );
				logger.debug("(ITPTsmsLoop) Start fetch from database ; "+new java.util.Date()  );

				String SQLstatement = new String();
		        
		        SQLstatement= "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
	        	statement.executeUpdate(SQLstatement);

	        	//ResultSet rset1 = null;

		        PreparedStatement pstmt = connection.prepareStatement("SELECT * "+
		        	"FROM ITPT_SMS_TEMP_T WHERE PROCESSEDOK='false'");

		        ResultSet rset = pstmt.executeQuery();

		        while(rset.next())
		        {
		        	String LogDateTime = rset.getString(1);
					Message = rset.getString(2).toUpperCase();
					String Work_Order_ID = rset.getString(5);

					long ReceiveDateTime = sdf1.parse(rset.getString(3)).getTime();
					java.util.Date ReceiveDateTimeD = new java.util.Date(ReceiveDateTime);
					String ReceiveDateTimeString = sdf.format(ReceiveDateTimeD);

					//String ReceiveDateTimeString = rset.getString(3);
					String status = new String();

					System.out.println(Message);
					int tokenNo=1;
					StringTokenizer stcomma = new StringTokenizer(Message,"#");

					while(stcomma.hasMoreTokens())
					{
						if(tokenNo==1)
						{
							//Work_Order_ID = stcomma.nextToken();
							stcomma.nextToken();
							tokenNo = 2;	
						}
						else if(tokenNo==2){
							
							status = stcomma.nextToken();
							tokenNo=3;
						}
						else
						{
							stcomma.nextToken();
						}
					}

					if("ACK".equalsIgnoreCase(status))
					{
						logger.debug("(ITPTsmsLoop) This is a "+ status + " SMS message");
						
						if(Work_Order_ID!=null && !Work_Order_ID.equalsIgnoreCase(""))
						{
							/*
							 *	Update ACKdate field in MAXIMO
							 */
							logger.debug("(ITPTsmsLoop) Updating MAXIMO database");
							
							/*
							 *	Get the SiteID for this workorder
							 */
							pstmt = connection.prepareStatement("SELECT SITEID,SMS_ACK_TM FROM MAXIMO.WORKORDER "+
										"WHERE WONUM='"+Work_Order_ID+"'");

							logger.debug("SELECT SITEID,SMS_ACK_TM FROM MAXIMO.WORKORDER "+
										"WHERE WONUM='"+Work_Order_ID+"'");

							ResultSet rset1 = pstmt.executeQuery();

							String siteID = new String();
							String SMSACKDateString = new String();
							if(rset1.next())
							{
								siteID = rset1.getString(1);
								SMSACKDateString = rset1.getString(2);	
							}
							
							logger.debug("(ITPTsmsLoop) Site ID "+siteID);
							logger.debug("(ITPTsmsLoop) ACK Date "+SMSACKDateString);

							/*
							 *	Get the AssignID for Auto ACK
							 */
							pstmt = connection.prepareStatement("SELECT WONUM,ASSIGNID,SITEID "+
										"FROM UMH_SMS_WORKFLOW "+
										"WHERE WONUM='"+Work_Order_ID+"'");
							rset1 = pstmt.executeQuery();
							
							String WONum = new String();
							String WFID = new String();
							String WorkFlowActive = new String();
							String AssignID = new String();
							if(rset1.next())
							{
								WONum = rset1.getString(1);
								WFID = rset1.getString(2);

								if("GLIDE".equalsIgnoreCase(siteID))
								{
									PreparedStatement pstmt1 = connection.prepareStatement("SELECT ASSIGNSTATUS,ASSIGNID "+
											"FROM MAXIMO.WFASSIGNMENT "+
											"WHERE WFID='"+WFID+"' AND "+
											"ASSIGNCODE='USR_INT' AND "+ 
											"RECORDKEY='"+Work_Order_ID+"' AND "+
											"DESCRIPTION='"+WFDescription.trim()+"' AND "+
											"SITEID='"+siteID+"'");
									logger.debug("SELECT ASSIGNSTATUS,ASSIGNID "+
											"FROM MAXIMO.WFASSIGNMENT "+
											"WHERE WFID='"+WFID+"' AND "+
											"ASSIGNCODE='USR_INT' AND "+ 
											"RECORDKEY='"+Work_Order_ID+"' AND "+
											"DESCRIPTION='"+WFDescription+"' AND "+
											"SITEID='"+siteID+"'");

									ResultSet rset2 = pstmt1.executeQuery();
									if(rset2.next()){
										WorkFlowActive = rset2.getString(1);
										AssignID = rset2.getString(2);
									}
									rset2.close();
									pstmt1.close();
								}
								else if("TLS".equalsIgnoreCase(siteID))
								{
									PreparedStatement pstmt1 = connection.prepareStatement("SELECT ASSIGNSTATUS,ASSIGNID "+
											"FROM MAXIMO.WFASSIGNMENT "+
											"WHERE WFID='"+WFID+"' AND "+
											"ASSIGNCODE='USR_INT' AND "+ 
											"RECORDKEY='"+Work_Order_ID+"' AND "+
											"DESCRIPTION='"+WFDescription.trim()+"' AND "+
											"SITEID='"+siteID+"'");
									logger.debug("SELECT ASSIGNSTATUS,ASSIGNID "+
											"FROM MAXIMO.WFASSIGNMENT "+
											"WHERE WFID='"+WFID+"' AND "+
											"ASSIGNCODE='USR_INT' AND "+ 
											"RECORDKEY='"+Work_Order_ID+"' AND "+
											"DESCRIPTION='"+WFDescription+"' AND "+
											"SITEID='"+siteID+"'");
									ResultSet rset2 = pstmt1.executeQuery();
									if(rset2.next()){
										WorkFlowActive = rset2.getString(1);
										AssignID = rset2.getString(2);
									}
									rset2.close();
									pstmt1.close();
								}
								else if("EMAS".equalsIgnoreCase(siteID))
								{
									PreparedStatement pstmt1 = connection.prepareStatement("SELECT ASSIGNSTATUS,ASSIGNID "+
											"FROM MAXIMO.WFASSIGNMENT "+
											"WHERE WFID='"+WFID+"' AND "+
											"ASSIGNCODE='USR_INT' AND "+ 
											"RECORDKEY='"+Work_Order_ID+"' AND "+
											"DESCRIPTION='"+WFDescription.trim()+"' AND "+
											"SITEID='"+siteID+"'");
									logger.debug("SELECT ASSIGNSTATUS,ASSIGNID "+
											"FROM MAXIMO.WFASSIGNMENT "+
											"WHERE WFID='"+WFID+"' AND "+
											"ASSIGNCODE='USR_INT' AND "+ 
											"RECORDKEY='"+Work_Order_ID+"' AND "+
											"DESCRIPTION='"+WFDescription+"' AND "+
											"SITEID='"+siteID+"'");
									ResultSet rset2 = pstmt1.executeQuery();
									if(rset2.next()){
										WorkFlowActive = rset2.getString(1);
										AssignID = rset2.getString(2);
									}
									rset2.close();
									pstmt1.close();
								}
								else
								{
									PreparedStatement pstmt1 = connection.prepareStatement("SELECT ASSIGNSTATUS,ASSIGNID "+
											"FROM MAXIMO.WFASSIGNMENT "+
											"WHERE WFID='"+WFID+"' AND "+
											"ASSIGNCODE='USR_INT' AND "+ 
											"RECORDKEY='"+Work_Order_ID+"' AND "+
											"DESCRIPTION='"+WFDescription.trim()+"' AND "+
											"SITEID='"+siteID+"'");
									logger.debug("SELECT ASSIGNSTATUS,ASSIGNID "+
											"FROM MAXIMO.WFASSIGNMENT "+
											"WHERE WFID='"+WFID+"' AND "+
											"ASSIGNCODE='USR_INT' AND "+ 
											"RECORDKEY='"+Work_Order_ID+"' AND "+
											"DESCRIPTION='"+WFDescription+"' AND "+
											"SITEID='"+siteID+"'");
									ResultSet rset2 = pstmt1.executeQuery();
									if(rset2.next()){
										WorkFlowActive = rset2.getString(1);
										AssignID = rset2.getString(2);
									}
									rset2.close();
									pstmt1.close();
								}

								if(SMSACKDateString==null || SMSACKDateString.equalsIgnoreCase("null"))
								{
									logger.debug(WorkFlowActive +"   WFID "+ WFID +" AssignID  " +AssignID);
									if(WorkFlowActive.equalsIgnoreCase("ACTIVE")){
										updWOAutoACK = AutoACK(AssignID,siteID,session);
										logger.debug(WorkFlowActive);
									}

									Thread.sleep(2000);

									logger.debug("(ITPTsmsLoop) Updating ACK Date/Time Field");
									updWO = ACKSMS(ReceiveDateTimeString, Work_Order_ID,siteID,session);

									session.disconnect();
									smsfail=false;
								}
								else
								{
									logger.debug("(ITPTsmsLoop) ACK Date/Time Field Updated");
									updWOAutoACK=true;
									updWO=true;
									smsfail=false;
								}
							}
							else
							{
								logger.info("(ITPTsmsLoop) Invalid SMS. No such record :");
								logger.info("(ITPTsmsLoop) Interface Received Date/Time :"+LogDateTime);
								logger.info("(ITPTsmsLoop) Received Date/Time :"+ReceiveDateTimeString);
								logger.info("(ITPTsmsLoop) SMS Message :"+Message);
								//fileOutput.println("(ITPTsmsLoop) Invalid SMS. No such record :");
								//fileOutput.println("(ITPTsmsLoop) Interface Received Date/Time :"+LogDateTime);
								//fileOutput.println("(ITPTsmsLoop) Received Date/Time :"+ReceiveDateTimeString);
								//fileOutput.println("(ITPTsmsLoop) SMS Message :"+Message);
								//fileOutput.println();
								updWOAutoACK=true;
								updWO=true;
								smsfail=true;
							}
							rset1.close();
							rset1=null;
							//pstmt.close();							

							//MAXChangeStatusOnACKSMS.ChangeStatusACK();

							/*
							 *	Update ACKdate field in MAXIMO database table
							 */
							logger.info("(ITPTsmsLoop) Writing into ITPT_SMS_TEMP_T table");

							SQLstatement = "UPDATE ITPT_SMS_TEMP_T SET ACK_DATE = '"+ 
								ReceiveDateTimeString+ "'"+"WHERE Work_Order_ID ='"+Work_Order_ID+"'";
							statement.executeUpdate(SQLstatement);			
						}
						else
						{
							logger.info("(ITPTsmsLoop) Invalid SMS.");
							logger.info("(ITPTsmsLoop) Interface Received Date/Time :"+LogDateTime);
							logger.info("(ITPTsmsLoop) Received Date/Time :"+ReceiveDateTimeString);
							logger.info("(ITPTsmsLoop) SMS Message :"+Message);
							//System.out.println("(ITPTsmsLoop) Invalid SMS.");
							//fileOutput.println("(ITPTsmsLoop) Invalid SMS.");
							//fileOutput.println("(ITPTsmsLoop) Interface Received Date/Time :"+LogDateTime);
							//fileOutput.println("(ITPTsmsLoop) Received Date/Time :"+ReceiveDateTimeString);
							//fileOutput.println("(ITPTsmsLoop) SMS Message :"+Message);
							//fileOutput.println();
							updWOAutoACK=true;
							updWO=true;
							smsfail=true;
						}
					}
					else if("SITE".equalsIgnoreCase(status))
					{
						logger.debug("(ITPTsmsLoop) This is a "+ status + " SMS message");

						if(Work_Order_ID!=null && !Work_Order_ID.equalsIgnoreCase(""))
						{
							
							/*
							 *	Update SITEdate field in MAXIMO
							 */
							logger.debug("(ITPTsmsLoop) Updating MAXIMO database");
							
							/*
							 *	Get the SiteID for this workorder
							 */
							pstmt = connection.prepareStatement("SELECT SITEID,SMS_INPRG_TM FROM MAXIMO.WORKORDER "+
										"WHERE WONUM='"+Work_Order_ID+"'");
							ResultSet rset1 = pstmt.executeQuery();
							
							if(rset1.next())
							{
								String siteID = rset1.getString(1);
								String SMSInprgDateString = rset1.getString(2);
								System.out.println("(ITPTsmsLoop) Site ID "+siteID);
								System.out.println("(ITPTsmsLoop) Inprg Date "+SMSInprgDateString);
								
								if(SMSInprgDateString==null || SMSInprgDateString.equalsIgnoreCase("null"))
								{
									System.out.println("(ITPTsmsLoop) Updating In Progress Date/Time Field");
									updWO=SITESMS(ReceiveDateTimeString, Work_Order_ID,siteID,session);	
									updWOAutoACK=true;
									smsfail=false;
								}
								else
								{
									System.out.println("(ITPTsmsLoop) In Progress Date/Time Field Updated");
									updWOAutoACK=true;
									updWO=true;
									smsfail=false;
								}
								session.disconnect();	
							}
							else
							{
								System.out.println("No such record :"+Work_Order_ID);
								logger.info("(ITPTsmsLoop) Invalid SMS. No such record :");
								logger.info("(ITPTsmsLoop) Interface Received Date/Time :"+LogDateTime);
								logger.info("(ITPTsmsLoop) Received Date/Time :"+ReceiveDateTimeString);
								logger.info("(ITPTsmsLoop) SMS Message :"+Message);

								//fileOutput.println("(ITPTsmsLoop) Invalid SMS. No such record :");
								//fileOutput.println("(ITPTsmsLoop) Interface Received Date/Time :"+LogDateTime);
								//fileOutput.println("(ITPTsmsLoop) Received Date/Time :"+ReceiveDateTimeString);
								//fileOutput.println("(ITPTsmsLoop) SMS Message :"+Message);
								//fileOutput.println();
								updWOAutoACK=true;
								updWO=true;
								smsfail=true;
							}

							/*
							 *	Update SITEdate field in ITPT_SMS_TEMP_T TABLE
							 */
							logger.debug("(ITPTsmsLoop) Writing into ITPT_SMS_TEMP_T table");

							SQLstatement = "UPDATE ITPT_SMS_TEMP_T SET SITE_DATE = '"+ 
								ReceiveDateTimeString+ "'"+"WHERE Work_Order_ID ='"+Work_Order_ID+"'";
							statement.executeUpdate(SQLstatement);

							rset1.close();
							rset1=null;
							//pstmt.close();
						}
						else
						{
							System.out.println("(ITPTsmsLoop) Invalid SMS.");
							logger.info("(ITPTsmsLoop) Invalid SMS.");
							logger.info("(ITPTsmsLoop) Interface Received Date/Time :"+LogDateTime);
							logger.info("(ITPTsmsLoop) Received Date/Time :"+ReceiveDateTimeString);
							logger.info("(ITPTsmsLoop) SMS Message :"+Message);
							//fileOutput.println("(ITPTsmsLoop) Invalid SMS.");
							//fileOutput.println("(ITPTsmsLoop) Interface Received Date/Time :"+LogDateTime);
							//fileOutput.println("(ITPTsmsLoop) Received Date/Time :"+ReceiveDateTimeString);
							//fileOutput.println("(ITPTsmsLoop) SMS Message :"+Message);
							//fileOutput.println();
							updWOAutoACK=true;
							updWO=true;
							smsfail=true;
						}
					}
					else if("DONE".equalsIgnoreCase(status))
					{
						logger.debug("(ITPTsmsLoop) This is a "+ status + " SMS message");
						if(Work_Order_ID!=null && !Work_Order_ID.equalsIgnoreCase(""))
						{
							/*
							 *	Update DONEdate field in MAXIMO database table
							 */
							logger.debug("(ITPTsmsLoop) Updating MAXIMO database");
							
							/*
							 *	Get the SiteID for this workorder
							 */
							pstmt = connection.prepareStatement("SELECT SITEID,SMS_JOBDONE_TM FROM MAXIMO.WORKORDER "+
										"WHERE WONUM='"+Work_Order_ID+"'");
							ResultSet rset1 = pstmt.executeQuery();
							
							if(rset1.next())
							{
								String siteID = rset1.getString(1);
								String SMSDoneDateString = rset1.getString(2);
								System.out.println("(ITPTsmsLoop) Site ID "+siteID);
								System.out.println("(ITPTsmsLoop) Done Date "+SMSDoneDateString);
								logger.debug("(ITPTsmsLoop) Site ID "+siteID);
								logger.debug("(ITPTsmsLoop) Done Date "+SMSDoneDateString);
								
								if(SMSDoneDateString==null || SMSDoneDateString.equalsIgnoreCase("null"))
								{
									System.out.println("(ITPTsmsLoop) Updating JOBDONE Date/Time Field");
									logger.debug("(ITPTsmsLoop) Updating JOBDONE Date/Time Field");
									updWO=DONESMS(ReceiveDateTimeString, Work_Order_ID,siteID,session);	
									updWOAutoACK=true;
									smsfail=false;
								}
								else
								{
									System.out.println("(ITPTsmsLoop) JOBDONE Date/Time Field Updated");
									logger.debug("(ITPTsmsLoop) JOBDONE Date/Time Field Updated");
									updWOAutoACK=true;
									updWO=true;
									smsfail=false;
								}
								session.disconnect();	
							}
							else
							{
								System.out.println("No such record :"+Work_Order_ID);
								logger.info("(ITPTsmsLoop) Invalid SMS. No such record :");
								logger.info("(ITPTsmsLoop) Interface Received Date/Time :"+LogDateTime);
								logger.info("(ITPTsmsLoop) Received Date/Time :"+ReceiveDateTimeString);
								logger.info("(ITPTsmsLoop) SMS Message :"+Message);
								//fileOutput.println("(ITPTsmsLoop) Invalid SMS. No such record :");
								//fileOutput.println("(ITPTsmsLoop) Interface Received Date/Time :"+LogDateTime);
								//fileOutput.println("(ITPTsmsLoop) Received Date/Time :"+ReceiveDateTimeString);
								//fileOutput.println("(ITPTsmsLoop) SMS Message :"+Message);
								//fileOutput.println();
								updWOAutoACK=true;
								updWO=true;
								smsfail=true;
							}
							
							/*
							 *	Update DONEdate field in ITPT_SMS_TEMP_T TABLE
							 */
							logger.debug("(ITPTsmsLoop) Writing into ITPT_SMS_TEMP_T table");

							SQLstatement = "UPDATE ITPT_SMS_TEMP_T SET DONE_DATE = '"+ 
								ReceiveDateTimeString+ "'"+" WHERE WORK_ORDER_ID ='"+Work_Order_ID+"'";

							statement.executeUpdate(SQLstatement);
							
							rset1.close();
							rset1=null;
							//pstmt.close();
						}
						else
						{
							System.out.println("(ITPTsmsLoop) Invalid SMS.");
							logger.info("(ITPTsmsLoop) Invalid SMS.");
							logger.info("(ITPTsmsLoop) Interface Received Date/Time :"+LogDateTime);
							logger.info("(ITPTsmsLoop) Received Date/Time :"+ReceiveDateTimeString);
							logger.info("(ITPTsmsLoop) SMS Message :"+Message);
							//fileOutput.println("(ITPTsmsLoop) Interface Received Date/Time :"+LogDateTime);
							//fileOutput.println("(ITPTsmsLoop) Received Date/Time :"+ReceiveDateTimeString);
							//fileOutput.println("(ITPTsmsLoop) SMS Message :"+Message);
							//fileOutput.println();
							updWOAutoACK=true;
							updWO=true;
							smsfail=true;
						}
					}
					else
					{
						System.out.println("(ITPTsmsLoop) Invalid SMS.");
						System.out.println("NO WORKORDER SMS TYPE");
						logger.info("(ITPTsmsLoop) Invalid SMS.");
						logger.info("(ITPTsmsLoop) NO WORKORDER SMS TYPE.");
						logger.info("(ITPTsmsLoop) Invalid SMS.");
						logger.info("(ITPTsmsLoop) Interface Received Date/Time :"+LogDateTime);
						logger.info("(ITPTsmsLoop) Received Date/Time :"+ReceiveDateTimeString);
						logger.info("(ITPTsmsLoop) SMS Message :"+Message);
						//fileOutput.println("(ITPTsmsLoop) Invalid SMS.");
						//fileOutput.println("(ITPTsmsLoop) Interface Received Date/Time :"+LogDateTime);
						//fileOutput.println("(ITPTsmsLoop) Received Date/Time :"+ReceiveDateTimeString);
						//fileOutput.println("(ITPTsmsLoop) SMS Message :"+Message);
						//fileOutput.println();
						updWOAutoACK=true;
						updWO=true;
						smsfail=true;
					}

					//if(rset1!=null){
					//  rset1.close();	
					//}

					//pstmt.close();

					if(updWO&&updWOAutoACK)
					{
						if(!smsfail)
						{
							SQLstatement = "UPDATE ITPT_SMS_TEMP_T SET "+
										"PROCESSEDOK='true' WHERE MESSAGE ='"+Message+"'";
							statement.execute(SQLstatement);	
						}
						else if(smsfail)
						{
							SQLstatement = "UPDATE ITPT_SMS_TEMP_T SET "+
										"PROCESSEDOK='true',SMS_FAIL='true' WHERE MESSAGE ='"+Message+"'";
							statement.execute(SQLstatement);
						}							
					}

					Thread.sleep(Integer.parseInt(sleepTime));
				}

		        //System.out.println("rset.close");	
				rset.close();
				//System.out.println("rset.null");
		        rset = null;
		        //System.out.println("pstmt.close");
		        pstmt.close();				

				/*
				 *	Close all connection
				 */
		        //System.out.println("Closing Connection");
				//fileOutput.close();
				statement.close();
				connection.close();
			}
 			catch (Exception e) 
 			{
				try
				{
					/*SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
					java.util.Date now = new java.util.Date();
					String dailylogDate=simpledateformat.format(now);
					FileWriter file2 = new FileWriter(dirLog+"SMSExceptionErrorLog"+dailylogDate+".txt",true);
					PrintWriter fileOutput = new PrintWriter(file2);
			    	fileOutput.println("Date :"+new java.util.Date()+"Exception Error :"+e);
			    	fileOutput.println("(ITPTeqpStatusLoop) SMS Message :"+Message);
			    	fileOutput.println();
			    	fileOutput.close();
			    	System.out.println("(ITPTsmsLoop) Exception Error :"+e);*/

					logger.error("Date :"+new java.util.Date()+"Exception Error :"+e);
					logger.error("(ITPTsmsLoop) SMS Message :"+Message);
					logger.error("(ITPTsmsLoop) Exception Error :"+e);

			    	String SQLstatement = "UPDATE ITPT_SMS_TEMP_T SET "+
								"PROCESSEDOK='error' WHERE MESSAGE ='"+Message+"'";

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
					System.out.println("(ITPTsmsLoop) IO Exception "+ioe);
				}*/// end catch(IOException ioe)
				catch(SQLException sqle)
				{
					System.out.println("(ITPTsmsLoop) SQL Exception :"+sqle);
				}
		    }// end catch(Exception e)
		    finally
		    {
		    	/*try{
		    		Thread.sleep(Integer.parseInt(sleepTime));
		    	}catch(InterruptedException x){
					// Ignore
				}*/
		    	System.gc();
		    	
		    }// end finally
 			
// 		}// end while(true) loop
		
	}// end public static void main(String []args)

	public static boolean ACKSMS(String ReceiveDateTimeString, String WONUM, String Site,MXSession session) throws Exception
	{
		String Host = new String();
		String username = new String();
		//String password = new String();
		String ReptType = new String();	
		//String Site = "BEDFORD";
		//FileWriter file2 = new FileWriter(".//CREATEWOEMAS.txt",true);
		//PrintWriter fileOutput = new PrintWriter(file2);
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
			System.out.println("Host :"+Host);
			encPassword = pt.getProperty("PTY_ENCMAXIMOLOGIN");
			//System.out.println("Host :"+Host);

			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
			if("TLS".equalsIgnoreCase(Site))
			{
				username=pt.getProperty("PTY_INT_USERNAMETL");
				encPassword = pt.getProperty("PTY_ENCMAXIMOLOGINTL");
				dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
				decPassword = new String(dec, "UTF8");
				//decPassword="usr_int_tl";
			}
			else if("GLIDE".equalsIgnoreCase(Site))
			{
				username=pt.getProperty("PTY_INT_USERNAMEGL");
				encPassword = pt.getProperty("PTY_ENCMAXIMOLOGINGL");
				dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
				decPassword = new String(dec, "UTF8");
				//decPassword="usr_int_gl";
			}
		}
		catch(IOException ioe)
		{
			logger.error("IO Exception :"+ioe);
		}

		try
		{
			//if(!session.isConnected()){
				System.out.println(username);
				System.out.println(Site);
		        session.setHost(Host);
		        session.setUserName(username);
		        session.setPassword(decPassword);
		        session.setSite(Site);
		        session.connect();
		        String s2 = session.getURLAsString();	
		        //}

			SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        long ReceiveDateTimeL = sdf1.parse(ReceiveDateTimeString).getTime();
			java.util.Date ReceiveDateTimeD = new java.util.Date(ReceiveDateTimeL);

	        /*
			 *	Update Work Order
			 */
			WOSetRemote mbosetremote = (WOSetRemote)session.getMboSet("WORKORDER");
			mbosetremote.setWhere("wonum='"+WONUM+"'");

			WORemote mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.setValue("SMS_ACK_TM",ReceiveDateTimeD);

			mbosetremote.save();
			return true;
		}
		catch(MXSystemException mxse)
		{
			logger.error("MXSystemException "+mxse );
			session.disconnect();
			return false;
		}
	}

	public static boolean SITESMS(String ReceiveDateTimeString, String WONUM, String siteID,MXSession session) throws Exception
	{
		String Host = new String();
		String username = new String();
		//String password = new String();
		String ReptType = new String();
		String encPassword = new String();
		String decPassword = new String();	
		//String Site = "BEDFORD";
		//FileWriter file2 = new FileWriter(".//CREATEWOEMAS.txt",true);
		//PrintWriter fileOutput = new PrintWriter(file2);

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
			System.out.println("Host :"+Host);

			encPassword = pt.getProperty("PTY_ENCMAXIMOLOGIN");
			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
			if("TLS".equalsIgnoreCase(siteID))
			{
				username=pt.getProperty("PTY_INT_USERNAMETL");
				
				encPassword = pt.getProperty("PTY_ENCMAXIMOLOGINTL");
				dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
				decPassword = new String(dec, "UTF8");
				//decPassword="usr_int_tl";
			}
			else if("GLIDE".equalsIgnoreCase(siteID))
			{
				username=pt.getProperty("PTY_INT_USERNAMEGL");

				encPassword = pt.getProperty("PTY_ENCMAXIMOLOGINGL");
				dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
				decPassword = new String(dec, "UTF8");
				//decPassword="usr_int_gl";
			}
		}
		catch(IOException ioe)
		{
			logger.error("IO Exception :"+ioe);
		}
		
//		if(siteID.equalsIgnoreCase("TLS")){
//			username="usr_int_tl";
//			decPassword="usr_int_tl";
//		}
//		else if(siteID.equalsIgnoreCase("GLIDE")){
//			username="usr_int_gl";
//			decPassword="usr_int_gl";
//		}

		try
		{
//			if(!session.isConnected()){
				session.setHost(Host);
		        session.setUserName(username);
		        session.setPassword(decPassword);
		        session.setSite(siteID);
		        session.connect();
		        String s2 = session.getURLAsString();	
//			}
	        
	        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        long ReceiveDateTimeL = sdf1.parse(ReceiveDateTimeString).getTime();
			java.util.Date ReceiveDateTimeD = new java.util.Date(ReceiveDateTimeL);

	        /*
			 *	Update Work Order
			 */
			WOSetRemote mbosetremote = (WOSetRemote)session.getMboSet("WORKORDER");
			mbosetremote.setWhere("wonum='"+WONUM+"'");

			WORemote mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.setValue("SMS_INPRG_TM",ReceiveDateTimeD);

			mbosetremote.save();
			return true;
		}
		catch(MXSystemException mxse)
		{
			logger.error("MXSystemException "+mxse );
			session.disconnect();
			return false;
		}
	}

	public static boolean DONESMS(String ReceiveDateTimeString, String WONUM, String siteID,MXSession session) throws Exception
	{
		String Host = new String();
		String username = new String();
		//String password = new String();
		String ReptType = new String();
		//String Site = "BEDFORD";
		String encPassword = new String();
		String decPassword = new String();
		//FileWriter file2 = new FileWriter(".//CREATEWOEMAS.txt",true);
		//PrintWriter fileOutput = new PrintWriter(file2);
		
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
			System.out.println("Host :"+Host);
			
			encPassword = pt.getProperty("PTY_ENCMAXIMOLOGIN");
			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
			
			if("TLS".equalsIgnoreCase(siteID))
			{
				username=pt.getProperty("PTY_INT_USERNAMETL");
				encPassword = pt.getProperty("PTY_ENCMAXIMOLOGINTL");
				dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
				decPassword = new String(dec, "UTF8");
				//decPassword="usr_int_tl";
			}
			else if("GLIDE".equalsIgnoreCase(siteID))
			{
				username=pt.getProperty("PTY_INT_USERNAMEGL");
				encPassword = pt.getProperty("PTY_ENCMAXIMOLOGINGL");
				dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
				decPassword = new String(dec, "UTF8");
				//decPassword="usr_int_gl";
			}
		}
		catch(IOException ioe)
		{
			logger.error("IO Exception :"+ioe);
		}
		
//		if(siteID.equalsIgnoreCase("TLS")){
//			username="usr_int_tl";
//			decPassword="usr_int_tl";
//		}
//		else if(siteID.equalsIgnoreCase("GLIDE")){
//			username="usr_int_gl";
//			decPassword="usr_int_gl";
//		}

		try{
//			if(!session.isConnected()){
				session = MXSession.getSession();
		        session.setHost(Host);
		        session.setUserName(username);
		        session.setPassword(decPassword);
		        session.setSite(siteID);
		        session.connect();
		        String s2 = session.getURLAsString();	
//			}

	        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        long ReceiveDateTimeL = sdf1.parse(ReceiveDateTimeString).getTime();
			java.util.Date ReceiveDateTimeD = new java.util.Date(ReceiveDateTimeL);
			System.out.println("ReceiveDateTimeD "+ReceiveDateTimeD);
	        /*
			 *	Update Work Order
			 */
			WOSetRemote mbosetremote = (WOSetRemote)session.getMboSet("WORKORDER");
			mbosetremote.setWhere("wonum='"+WONUM+"'");
			
			WORemote mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.setValue("SMS_JOBDONE_TM",ReceiveDateTimeD);
			
			mbosetremote.save();
			return true;
		}
		catch(MXSystemException mxse)
		{
			logger.error("MXSystemException "+mxse );
			session.disconnect();
			return false;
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
			System.out.println("Host :"+Host);
			
			encPassword = pt.getProperty("PTY_ENCMAXIMOLOGIN");
			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
			
			if("TLS".equalsIgnoreCase(siteID))
			{
				username=pt.getProperty("PTY_INT_USERNAMETL");
				encPassword = pt.getProperty("PTY_ENCMAXIMOLOGINTL");
				dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
				decPassword = new String(dec, "UTF8");
				//decPassword="usr_int_tl";
			}
			else if("GLIDE".equalsIgnoreCase(siteID))
			{
				username=pt.getProperty("PTY_INT_USERNAMEGL");
				encPassword = pt.getProperty("PTY_ENCMAXIMOLOGINGL");
				dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
				decPassword = new String(dec, "UTF8");
				//decPassword="usr_int_gl";
			}
		}
		catch(IOException ioe)
		{
			logger.error("IO Exception :"+ioe);
		}

//		if(siteID.equalsIgnoreCase("TLS")){
//			username="usr_int_tl";
//			decPassword="usr_int_tl";
//		}
//		else if(siteID.equalsIgnoreCase("GLIDE")){
//			username="usr_int_gl";
//			decPassword="usr_int_gl";
//		}

		try
		{
//			if(!session.isConnected()){
				session.setHost(Host);
		        session.setUserName(username);
		        session.setPassword(decPassword);
		        session.setSite(siteID);
		        session.connect();
		        //String s2 = session.getURLAsString();	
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

	        logger.info("ROUTE SUCCESSFUL "+new java.util.Date());
	        return true;
		}
		catch(MXSystemException mxse)
		{
			logger.error("MXSystemException "+mxse );
			session.disconnect();
			return false;
		}
	}
}// end EMASalarmOpenLoop class