/*
 *
 *	Filename: PBalarmOpenLoop.java
 *
 */
 
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Properties;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;

import psdi.app.workorder.WORemote;
import psdi.app.workorder.WOSetRemote;
import psdi.util.MXSession;
import psdi.util.MXSystemException;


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

	private static String serverName = "";
	private static String portNumber = "";
	private static String sid = "";
	private static String DBusername = "";
	//String DBpassword=new String();
	private static String daDate = "";
	private static String daIntersecNo = "";
	private static String encDbPassword = "";
	private static String decDbPassword = "";
	
	private static ArrayList GMP_PED_NO = new ArrayList();
	private static ArrayList IRS_PED_NO = new ArrayList();
	private static String GMP_THRESHOLD_OCCURENCE = "";

	private final static String[] GMP_CONSTANTS = new String[] {"GMP", "GREENMAN PLUS"};
	private final static String[] IRS_CONSTANTS = new String[] {"IRS", "INTELLIGENT ROAD STUD"};

	// Log4J Logger
	private static final Logger logger = Logger.getLogger(PBalarmOpenLoop.class);

	//SHN: just for testing
	/*public static void main(String[] args)
	{
		PBalarmOpenLoop.PBAlarmOpen();
	}*/

	//public void run(){
	public static void PBAlarmOpen()
	{
		Connection connection = null;
 		String sleepTime = "1000";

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
			//SHN: For Testing
			//InputStream configStream = new FileInputStream("C:\\workspace2\\umh_maximo_mbo\\config\\umh.properties");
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
			
			GMP_THRESHOLD_OCCURENCE = pt.getProperty("PTY_GMP_THRESHOLD_OCCURENCE");
			if (GMP_THRESHOLD_OCCURENCE == null || GMP_THRESHOLD_OCCURENCE.trim().length() <= 0)
			{
				GMP_THRESHOLD_OCCURENCE = "3";
			}
			
	 		configStream.close();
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

			    rset1 = pstmt.executeQuery();

			    boolean calcFault = rset1.next();
				String daTime = "";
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
			    	statement = connection.createStatement();

					daIntersecNo = rset1.getString(1);
					daDate1 = rset1.getString(2);

					System.out.println("(PBalarmOpenLoop) PBDate :"+daDate1 + "IntersecNo :"+daIntersecNo);
					logger.info("(PBalarmOpenLoop) PBDate :"+daDate1 + "IntersecNo :"+daIntersecNo);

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
				        String detectorAlarmAll = new String();

						while(rset3.next())
						{
							daDate = rset3.getString("PBDATE");
							daTime = rset3.getString("PBTIME");
							//commented by SHN 07 Feb 2012
							//daRegion = rset3.getString("PBREGION");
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

							boolean isGMP = false;
							boolean isIRS = false;
							boolean isPB = false;

							GMP_PED_NO.clear();
							IRS_PED_NO.clear();

							/*
							 *	Put all the Detector Alarm number and Detector Alarm equipment Number
							 *	into array detAlarmArray[] and detAlarmEqNumArray[] respectively
							 *
							 */
							NumberFormat nf = NumberFormat.getInstance();
							int i = 0;
							while(stDA.hasMoreTokens())
							{
								nf.setMinimumIntegerDigits(2);
								String detectorAlarm = nf.format(Integer.parseInt(stDA.nextToken()) );
								System.out.println("(PBalarmOpenLoop) PB : "+detectorAlarm);
								logger.info("(PBalarmOpenLoop) PB : "+detectorAlarm);

								detAlarmArray[i] = detectorAlarm;

								String gmpEqNumAlarm =  TSID + "_PED_" + detectorAlarm;
								String irsEqNumAlarm =  TSID + "_PED_" + detectorAlarm;

								PreparedStatement pstmt5 = connection.prepareStatement("SELECT EQNUM, DISABLED, FUNTYPE  "+
									      "FROM MAXIMO.EQUIPMENT "+
									      "WHERE LOCATION='"+TSID+"' AND SITEID='TLS' AND UPPER(FUNTYPE) IN ('"+GMP_CONSTANTS[0]+"', '"+GMP_CONSTANTS[1]+"', '"+IRS_CONSTANTS[0]+"', '"+IRS_CONSTANTS[1]+"')");
								System.out.println("(PBalarmOpenLoop) SELECT EQNUM, DISABLED  "+
									      "FROM MAXIMO.EQUIPMENT "+
									      "WHERE LOCATION='"+TSID+"' AND SITEID='TLS' AND UPPER(FUNTYPE) IN ('"+GMP_CONSTANTS[0]+"', '"+GMP_CONSTANTS[1]+"', '"+IRS_CONSTANTS[0]+"', '"+IRS_CONSTANTS[1]+"')");

								ResultSet rset5 = pstmt5.executeQuery();
								while (rset5.next())
								{
									String eqnum = rset5.getString(1);
									String activeIndicator = rset5.getString(2);
									String functionType = rset5.getString(3);

									if(eqnum != null && eqnum.equalsIgnoreCase(gmpEqNumAlarm) && 
									   "N".equalsIgnoreCase(activeIndicator) &&
									   (GMP_CONSTANTS[0].equalsIgnoreCase(functionType) || GMP_CONSTANTS[1].equalsIgnoreCase(functionType)))
									{
										isGMP = true;
										if (!GMP_PED_NO.contains(detectorAlarm))
										{
											GMP_PED_NO.add(detectorAlarm);
										}
									}
									
									if(eqnum != null && eqnum.equalsIgnoreCase(irsEqNumAlarm) && 
									   "N".equalsIgnoreCase(activeIndicator) &&
									   (IRS_CONSTANTS[0].equalsIgnoreCase(functionType) || IRS_CONSTANTS[1].equalsIgnoreCase(functionType)))
									{
										isIRS = true;
										if (!IRS_PED_NO.contains(detectorAlarm))
										{
											IRS_PED_NO.add(detectorAlarm);
										}
									}
								}
								if (rset5 != null)
									rset5.close();
								if (pstmt5 != null)
									pstmt5.close();

								System.out.println("isGMP = "+ isGMP);
								logger.info("isGMP = "+ isGMP);
								for(int j = 0; j < GMP_PED_NO.size(); j++)
				    			{
				    				String gmpPedNo = (String) GMP_PED_NO.get(j);

				    				System.out.println("GMP_PED_NO = "+ gmpPedNo);
				    				logger.info("GMP_PED_NO = "+ gmpPedNo);
				    			}

								System.out.println("isIRS = "+ isIRS);
								logger.info("isIRS = "+ isIRS);
								for(int j = 0; j < IRS_PED_NO.size(); j++)
				    			{
				    				String irsPedNo = (String) IRS_PED_NO.get(j);

				    				System.out.println("IRS_PED_NO = "+ irsPedNo);
				    				logger.info("IRS_PED_NO = "+ irsPedNo);
				    			}

								if (GMP_PED_NO != null && GMP_PED_NO.contains(detectorAlarm))
								{
									detAlarmEqNumArray[i] =  gmpEqNumAlarm;
				    			}
								else if (IRS_PED_NO != null && IRS_PED_NO.contains(detectorAlarm))
								{
									detAlarmEqNumArray[i] =  irsEqNumAlarm;
				    			}
								else
								{
									isPB = true;
									detAlarmEqNumArray[i] =  TSID + "_PED_" + detectorAlarm;
								}
								System.out.println("(PBalarmOpenLoop) PbAlarm "+detAlarmArray[i]);
								System.out.println("(PBalarmOpenLoop) EqNum "+detAlarmEqNumArray[i]);
								logger.info("(PBalarmOpenLoop) PbAlarm "+detAlarmArray[i]);
								logger.info("(PBalarmOpenLoop) EqNum "+detAlarmEqNumArray[i]);
								i++;
							}

							/*
							 *	Check the detector Alarm is active using each Equipment number
							 *	in detAlarmEqNumArray from MAXIMO.EQUIPMENT table
							 *
							 */

							//For PushButton
							String inactiveLoop = ""; // will be put in the Long Description for newly found loop
							String activeLoop = "";  // will be use to create work order
							String dbLoop = ""; // will be use to update the correct record
							String inactiveEQLoop = "";
							String activeEQLoop = "";

							//For GMP
							String inactiveGMPLoop = ""; // will be put in the Long Description for newly found loop
							String activeGMPLoop = "";  // will be use to create work order
							String dbGMPLoop = ""; // will be use to update the correct record
							String inactiveGMPEQLoop = "";
							String activeGMPEQLoop = "";

							//For IRS
							String inactiveIRSLoop = ""; // will be put in the Long Description for newly found loop
							String activeIRSLoop = "";  // will be use to create work order
							String dbIRSLoop = ""; // will be use to update the correct record
							String inactiveIRSEQLoop = "";
							String activeIRSEQLoop = "";

							for(i=0; i < detAlarmEqNumArray.length; i++)
							{
								String eqpt_type = "PUSHBUTTON";
								if (GMP_PED_NO != null && GMP_PED_NO.contains(detAlarmArray[i]))
								{
									//eqpt_type = GMP_EQPT_TYPE;
									
									if (dbGMPLoop != null && dbGMPLoop.length() > 0)
									{
										dbGMPLoop.concat(",");
									}
									dbGMPLoop = dbGMPLoop.concat("'"+new Integer(Integer.parseInt(detAlarmArray[i])).toString()+"'");
								}
								else if (IRS_PED_NO != null && IRS_PED_NO.contains(detAlarmArray[i]))
								{
									//eqpt_type = IRS_EQPT_TYPE;
									
									if (dbIRSLoop != null && dbIRSLoop.length() > 0)
									{
										dbIRSLoop.concat(",");
									}
									dbIRSLoop = dbIRSLoop.concat("'"+new Integer(Integer.parseInt(detAlarmArray[i])).toString()+"'");
								}
								else 
								{
									//eqpt_type = "PUSHBUTTON";
									
									if (dbLoop != null && dbLoop.length() > 0)
									{
										dbLoop.concat(",");
									}
									dbLoop = dbLoop.concat("'"+new Integer(Integer.parseInt(detAlarmArray[i])).toString()+"'");
								}

								PreparedStatement pstmt5 = connection.prepareStatement("SELECT DISABLED, FUNTYPE  "+
									      "FROM MAXIMO.EQUIPMENT "+
									      "WHERE EQNUM='"+detAlarmEqNumArray[i]+"' AND SITEID='TLS' AND EQPT_TYP='"+eqpt_type+"'");
								System.out.println("(PBalarmOpenLoop) SELECT DISABLED, FUNTYPE  "+
											"FROM MAXIMO.EQUIPMENT "+
											"WHERE EQNUM='"+detAlarmEqNumArray[i]+"' AND SITEID='TLS' AND EQPT_TYP='"+eqpt_type+"'");

								ResultSet rset5 = pstmt5.executeQuery();
								String activeIndicator = "";
								String functionType = "";
								if (rset5.next())
								{
									activeIndicator = rset5.getString(1);
									functionType = rset5.getString(2);
								}

								//if disabled
								if("Y".equalsIgnoreCase(activeIndicator))
								{
									System.out.println("(PBalarmOpenLoop) "+detAlarmEqNumArray[i]+" Not Active");

									if (GMP_CONSTANTS[0].equalsIgnoreCase(functionType) || GMP_CONSTANTS[1].equalsIgnoreCase(functionType))
									{
										if (inactiveGMPEQLoop != null && inactiveGMPEQLoop.length() > 0)
										{
											inactiveGMPEQLoop = inactiveGMPEQLoop.concat(",");
										}
										inactiveGMPEQLoop = inactiveGMPEQLoop.concat(detAlarmEqNumArray[i]);
										
										if (inactiveGMPLoop != null && inactiveGMPLoop.length() > 0)
										{
											inactiveGMPLoop = inactiveGMPLoop.concat(",");
										}
										inactiveGMPLoop = inactiveGMPLoop.concat(detAlarmArray[i]);
									}
									else if (IRS_CONSTANTS[0].equalsIgnoreCase(functionType) || IRS_CONSTANTS[1].equalsIgnoreCase(functionType))
									{
										if (inactiveIRSEQLoop != null && inactiveIRSEQLoop.length() > 0)
										{
											inactiveIRSEQLoop = inactiveIRSEQLoop.concat(",");
										}
										inactiveIRSEQLoop = inactiveIRSEQLoop.concat(detAlarmEqNumArray[i]);
										
										if (inactiveIRSLoop != null && inactiveIRSLoop.length() > 0)
										{
											inactiveIRSLoop = inactiveIRSLoop.concat(",");
										}
										inactiveIRSLoop = inactiveIRSLoop.concat(detAlarmArray[i]);
									}
									else
									{
										if (inactiveEQLoop != null && inactiveEQLoop.length() > 0)
										{
											inactiveEQLoop = inactiveEQLoop.concat(",");
										}
										inactiveEQLoop = inactiveEQLoop.concat(detAlarmEqNumArray[i]);
										
										if (inactiveLoop != null && inactiveLoop.length() > 0)
										{
											inactiveLoop = inactiveLoop.concat(",");
										}
										inactiveLoop = inactiveLoop.concat(detAlarmArray[i]);
									}
								}
								else if("N".equalsIgnoreCase(activeIndicator))
								{
									System.out.println("(PBalarmOpenLoop) "+detAlarmEqNumArray[i]+" Active");

									if (GMP_CONSTANTS[0].equalsIgnoreCase(functionType) || GMP_CONSTANTS[1].equalsIgnoreCase(functionType))
									{
										if (activeGMPEQLoop != null && activeGMPEQLoop.length() > 0)
										{
											activeGMPEQLoop = activeGMPEQLoop.concat(",");
										}
										activeGMPEQLoop = activeGMPEQLoop.concat(detAlarmEqNumArray[i]);
										
										if (activeGMPLoop != null && activeGMPLoop.length() > 0)
										{
											activeGMPLoop = activeGMPLoop.concat(",");
										}
										activeGMPLoop = activeGMPLoop.concat(detAlarmArray[i]);
									}
									else if (IRS_CONSTANTS[0].equalsIgnoreCase(functionType) || IRS_CONSTANTS[1].equalsIgnoreCase(functionType))
									{
										if (activeIRSEQLoop != null && activeIRSEQLoop.length() > 0)
										{
											activeIRSEQLoop = activeIRSEQLoop.concat(",");
										}
										activeIRSEQLoop = activeIRSEQLoop.concat(detAlarmEqNumArray[i]);
										
										if (activeIRSLoop != null && activeIRSLoop.length() > 0)
										{
											activeIRSLoop = activeIRSLoop.concat(",");
										}
										activeIRSLoop = activeIRSLoop.concat(detAlarmArray[i]);
									}
									else
									{
										if (activeEQLoop != null && activeEQLoop.length() > 0)
										{
											activeEQLoop = activeEQLoop.concat(",");
										}
										activeEQLoop = activeEQLoop.concat(detAlarmEqNumArray[i]);
										
										if (activeLoop != null && activeLoop.length() > 0)
										{
											activeLoop = activeLoop.concat(",");
										}
										activeLoop = activeLoop.concat(detAlarmArray[i]);
									}
								}

								rset5.close();
								rset5=null;
								pstmt5.close();					
							}
							//end of for loop

							if(activeGMPLoop.length()==0)
							{
								activeGMPLoop="Nil";
							}
							if(activeIRSLoop.length()==0)
							{
								activeIRSLoop="Nil";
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
							Site = "TLS";
							String WoID = "";
							String irsWoID = "";
							String gmpWoID = "";

							if (isGMP /* && !"Nil".equalsIgnoreCase(activeGMPLoop)*/)
							{
								System.out.println("(PBalarmOpenLoop) Create Work Order...");
								System.out.println("(PBalarmOpenLoop) Active GMP :"+activeGMPLoop);
								System.out.println("(PBalarmOpenLoop) Inactive GMP :"+inactiveGMPLoop);
								System.out.println("(PBalarmOpenLoop) DB GMP :"+dbGMPLoop);
								logger.info("(PBalarmOpenLoop) Create Work Order...");
								logger.info("(PBalarmOpenLoop) Active GMP :"+activeGMPLoop);
								logger.info("(PBalarmOpenLoop) Inactive GMP :"+inactiveGMPLoop);
								logger.info("(PBalarmOpenLoop) db GMP :"+dbGMPLoop);

								Remarks = "Faulty GMP : PED "+activeGMPLoop;
								
								StringTokenizer st1 = new StringTokenizer(activeGMPEQLoop, ",");
								int countGMPEQActiveLoop = st1.countTokens();
								String[] activeGMPEQLoopArray = new String[countGMPEQActiveLoop];
								int j =0;
								while(st1.hasMoreTokens())
								{
									activeGMPEQLoopArray[j] = st1.nextToken();
									j++;
								}

								gmpWoID = addworkorder( AlarmStartTimeString, detAlarmArray,
											         Remarks, TSID, activeGMPEQLoopArray, Site, session, daIntersecNo, daDate1, connection,
											         "GLIDE(GMP)", "GMP(GLIDE)", "GS/GMP/FAULTY");

								System.out.println("Created WOID["+ gmpWoID+ "] #TSID["+TSID+"] #IntersecNo["+daIntersecNo+"]");
								logger.info("Created WOID["+ gmpWoID+ "] #TSID["+TSID+"] #IntersecNo["+daIntersecNo+"]");
							}

							if (isIRS /* && !"Nil".equalsIgnoreCase(activeIRSLoop)*/)
							{
								System.out.println("(PBalarmOpenLoopS) Create Work Order...");
								System.out.println("(PBalarmOpenLoop) Active IRS :"+activeIRSLoop);
								System.out.println("(PBalarmOpenLoop) Inactive IRS :"+inactiveIRSLoop);
								System.out.println("(PBalarmOpenLoop) DB IRS :"+dbIRSLoop);
								logger.info("(PBalarmOpenLoop) Create Work Order...");
								logger.info("(PBalarmOpenLoop) Active IRS :"+activeIRSLoop);
								logger.info("(PBalarmOpenLoop) Inactive IRS :"+inactiveIRSLoop);
								logger.info("(PBalarmOpenLoop) db IRS :"+dbIRSLoop);

								Remarks = "Faulty IRS : PED "+activeIRSLoop;
								
								StringTokenizer st1 = new StringTokenizer(activeIRSEQLoop, ",");
								int countIRSEQActiveLoop = st1.countTokens();
								String[] activeIRSEQLoopArray = new String[countIRSEQActiveLoop];
								int j =0;
								while(st1.hasMoreTokens())
								{
									activeIRSEQLoopArray[j] = st1.nextToken();
									j++;
								}

								irsWoID = addworkorder( AlarmStartTimeString, detAlarmArray,
											         Remarks, TSID, activeIRSEQLoopArray, Site, session, daIntersecNo, daDate1, connection,
											         "GLIDE(IRS)", "IRS(GLIDE)", "GS/IRS/FAULTY");

								System.out.println("Created WOID["+ irsWoID+ "] #TSID["+TSID+"] #IntersecNo["+daIntersecNo+"]");
								logger.info("Created WOID["+ irsWoID+ "] #TSID["+TSID+"] #IntersecNo["+daIntersecNo+"]");
							}

							if (isPB)
							{
								System.out.println("(PBalarmOpenLoop) Create Work Order...");
								System.out.println("(PBalarmOpenLoop) Active PB :"+activeLoop);
								System.out.println("(PBalarmOpenLoop) Inactive PB :"+inactiveLoop);
								System.out.println("(PBalarmOpenLoop) DB PB :"+dbLoop);
								logger.info("(PBalarmOpenLoop) Create Work Order...");
								logger.info("(PBalarmOpenLoop) Active PB :"+activeLoop);
								logger.info("(PBalarmOpenLoop) Inactive PB :"+inactiveLoop);
								logger.info("(PBalarmOpenLoop) db PB :"+dbLoop);

								Remarks = "Faulty PB : PED "+activeLoop+", "+
								          "New PB : "+inactiveLoop;
								
								StringTokenizer st1 = new StringTokenizer(activeEQLoop, ",");
								int countEQActiveLoop = st1.countTokens();
								String[] activeEQLoopArray = new String[countEQActiveLoop];
								int j =0;
								while(st1.hasMoreTokens())
								{
									activeEQLoopArray[j]=st1.nextToken();
									j++;
								}

								WoID = addworkorder( AlarmStartTimeString, detAlarmArray,
											         Remarks, TSID, activeEQLoopArray, Site, session, daIntersecNo, daDate1, connection, 
											         "GLIDE(PB)", "PB(GLIDE)", "GS/BPB/PDEMAND");
								
								System.out.println("Created WOID["+ WoID+ "] #TSID["+TSID+"] #IntersecNo["+daIntersecNo+"]");
								logger.info("Created WOID["+ WoID+ "] #TSID["+TSID+"] #IntersecNo["+daIntersecNo+"]");
							}

							session.disconnect();

							StringBuffer gmpSb = new StringBuffer();
							for(int j = 0; GMP_PED_NO != null && j < GMP_PED_NO.size(); j++)
			    			{
								try
								{
				    				int gmpPedNo = Integer.parseInt((String) GMP_PED_NO.get(j));
				    				if (j > 0)
				    				{
				    					gmpSb.append(",");
				    				}
				    				gmpSb.append("'"+gmpPedNo+"'");
								}
								catch(NumberFormatException e)
								{
								}
			    			}

							StringBuffer irsSb = new StringBuffer();
							for(int j = 0; IRS_PED_NO != null && j < IRS_PED_NO.size(); j++)
			    			{
								try
								{
									int irsPedNo = Integer.parseInt((String) IRS_PED_NO.get(j));
				    				if (j > 0)
				    				{
				    					irsSb.append(",");
				    				}
				    				irsSb.append("'"+irsPedNo+"'");
								}
								catch(NumberFormatException e)
								{
								}
			    			}

							if(gmpWoID != null && gmpWoID.length() > 0 && !"NOTUPD".equalsIgnoreCase(gmpWoID))
							{
								SQLstatement = "UPDATE ITPT_FTP_PBCREATE_TEMP_T SET "+
											   "PROCESSEDOK='true',WOID='"+gmpWoID+"' WHERE PBINTERSECNO ='"+
											   daIntersecNo+"' AND PBDATE ='"+daDate+"' AND PROCESSEDOK='false' AND PUSHBUTTON IN ("+gmpSb.toString()+")";
								System.out.println(SQLstatement);
								statement.execute(SQLstatement);
							}
							if(irsWoID != null && irsWoID.length() > 0 && !"NOTUPD".equalsIgnoreCase(irsWoID))
							{
								SQLstatement = "UPDATE ITPT_FTP_PBCREATE_TEMP_T SET "+
											   "PROCESSEDOK='true',WOID='"+irsWoID+"' WHERE PBINTERSECNO ='"+
											   daIntersecNo+"' AND PBDATE ='"+daDate+"' AND PROCESSEDOK='false' AND PUSHBUTTON IN ("+irsSb.toString()+")";
								System.out.println(SQLstatement);
								statement.execute(SQLstatement);
							}
							if(WoID != null && WoID.length() > 0 && !"NOTUPD".equalsIgnoreCase(WoID))
							{
								SQLstatement = "UPDATE ITPT_FTP_PBCREATE_TEMP_T SET "+
											   "PROCESSEDOK='true',WOID='"+WoID+"' WHERE PBINTERSECNO ='"+
											   daIntersecNo+"' AND PBDATE ='"+daDate+"' AND PROCESSEDOK='false' ";

								if (GMP_PED_NO != null && GMP_PED_NO.size() > 0 || IRS_PED_NO != null && IRS_PED_NO.size() > 0)
								{
									SQLstatement = SQLstatement + "AND PUSHBUTTON NOT IN (";
									if (GMP_PED_NO != null && GMP_PED_NO.size() > 0)
									{
										SQLstatement = SQLstatement + gmpSb.toString();
									}
									if (IRS_PED_NO != null && IRS_PED_NO.size() > 0)
									{
										if (!SQLstatement.endsWith("("))
										{
											SQLstatement = SQLstatement + ",";
										}
										SQLstatement = SQLstatement + irsSb.toString();
									}
									SQLstatement = SQLstatement + ")";
								}

								System.out.println(SQLstatement);
								statement.execute(SQLstatement);
							}
						}// end if location has dl and not disabled
						else
						{
							SQLstatement = "UPDATE ITPT_FTP_PBCREATE_TEMP_T SET "+
											"PROCESSEDOK='locdis' WHERE PBINTERSECNO ='"+
											daIntersecNo+"' AND PBDATE ='"+daDate+"' AND PROCESSEDOK='false'";
							statement.execute(SQLstatement);
						}
					}// end if(rset4.close())
					else
					{
						SQLstatement = "UPDATE ITPT_FTP_PBCREATE_TEMP_T SET "+
                                       "PROCESSEDOK='noloc' WHERE PBINTERSECNO ='"+
                                       daIntersecNo+"' AND PBDATE ='"+daDate1+"' AND PROCESSEDOK='false'";
						statement.execute(SQLstatement);
					}
        			statement.close();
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
		    		logger.error("(PBalarmOpenLoop) Date :"+new java.util.Date()+"Exception Error :"+ getStackTrace(e));
		    		logger.error("(PBalarmOpenLoop) Intersec Num :"+daIntersecNo);

					String SQLstatement = "UPDATE ITPT_FTP_PBCREATE_TEMP_T SET "+
								"PROCESSEDOK='error' WHERE PBINTERSECNO ='"+
								daIntersecNo+"' AND PBDATE ='"+daDate+"' AND PROCESSEDOK='false'";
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
				try 
				{
					if (connection != null)
						connection.close();
				} 
				catch (SQLException e) 
				{
					e.printStackTrace();
				}

		    	/*try{
		    		Thread.sleep(Integer.parseInt(sleepTime));
		    	}catch(InterruptedException x){
					System.out.println("(PBalarmOpenLoop) Interrupted Exception :"+x);
				}*/
		    	System.gc();
		    }// end finally 
		    //}// end while(true) loop
		    
		    System.out.println("(PBalarmOpenLoop) End.");
			logger.error("(PBalarmOpenLoop) End.");
	}// end public static void main(String []args)

	public static String addworkorder(String AlarmStartTimeString, String[] DetectAlarmArray, String Remarks, String TSID,
				                      String[] activeLoopArray, String Site,MXSession session, String daIntersecNo,
				                      String daDate, Connection conn, String reportedType, String reptFailureClass, String reptProblemCode) throws Exception
	{
		String Host = "";
		String username = "";
		//String password = new String();
		String ReptType = reportedType;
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
			//SHN: For testing
			//InputStream configStream = new FileInputStream("C:\\workspace2\\umh_maximo_mbo\\config\\umh.properties");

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
			mboremote.setValue("REPT_FAILURECODE", reptFailureClass); // Reported Failure Class
			mboremote.setValue("REPT_PROBLEMCODE", reptProblemCode);
			mboremote.setValue("FAILURECODE", reptFailureClass);

			//original
			//mboremote.setValue("REPT_FAILURECODE","PB(GLIDE)"); // Reported Failure Class
			//mboremote.setValue("REPT_PROBLEMCODE","GS/BPB/PDEMAND");
			//mboremote.setValue("FAILURECODE","PB(GLIDE)");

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
			for(int i=0;i<activeLoopArray.length;i++)
			{
				StringTokenizer st1 = new StringTokenizer(activeLoopArray[i],"_");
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

	            System.out.println(activeLoopArray[i]);
	            logger.info("activeLoopArray["+i+"] = "+ activeLoopArray[i]);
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
	            mboremote.setValue("REPT_FAILURECODE", reptFailureClass); // Reported Failure Class
				mboremote.setValue("REPT_PROBLEMCODE", reptProblemCode);
				mboremote.setValue("FAILURECODE", reptFailureClass);

				//original
				//mboremote.setValue("REPT_FAILURECODE","PB(GLIDE)"); // Reported Failure Class
	            //mboremote.setValue("REPT_PROBLEMCODE","GS/BPB/PDEMAND");
	            //mboremote.setValue("FAILURECODE","PB(GLIDE)");
	            mboremote.setValue("EQNUM",activeLoopArray[i]);
	            mboremote.setValue("FAILDATE",AlarmStartTimeString);
	            mboremote.setValue("FAULT_DETECT_DT",AlarmStartTimeString);
	            mboremote.setValue("IS_CHARGEABLE","N");
	            mboremote.setValue("DESCRIPTION", Remarks);
	            mboremote.setValue("WORKTYPE","CM");
	            mboremote.setValue("ENV_COND","OTHERS");
	            mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
				mboremote.setValue("HAS_FW_WO", "N", 11L);
				mboremote.setValue("REPT_TYPE",ReptType);
				mboremote.setValue("IS_INTERMITTENT",isIntermittent);

				if (reportedType != null && reportedType.indexOf("GMP") != -1)
				{
					mboremote.setValue("RMK_MT","Faulty GMP : PED "+tempStr);
				}
				else if (reportedType != null && reportedType.indexOf("IRS") != -1)
				{
					mboremote.setValue("RMK_MT","Faulty IRS : PED "+tempStr);
				}
				else
				{
					mboremote.setValue("RMK_MT","Faulty PB : PED "+tempStr);
				}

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

	public static Connection getDBConnection() throws Exception
	{
		String driverName = "oracle.jdbc.driver.OracleDriver";
        Class.forName(driverName);
        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
        return DriverManager.getConnection(url, DBusername, decDbPassword);
	}
	
	private static String getStackTrace(Exception ex)
	{
		StringWriter sw = new StringWriter();
		ex.printStackTrace(new PrintWriter(sw));
		String stacktrace = sw.toString();

		return stacktrace;
	}
}// end PBalarmOpenLoop class
 