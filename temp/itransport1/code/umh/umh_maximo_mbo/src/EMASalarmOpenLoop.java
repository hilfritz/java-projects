/*
 * Filename: EMASalarmOpenLoop.java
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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Properties;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;

import psdi.app.workorder.WORemote;
import psdi.app.workorder.WOSetRemote;
import psdi.util.MXApplicationException;
import psdi.util.MXSession;
import psdi.util.MXSystemException;

public class EMASalarmOpenLoop extends Thread {
	/*
	 * This is a forever loop function to check for any Work Order to be created for EMAS alarm.
	 * @Author Thien Thau Huang
	 * @Date Created 25 Nov 2004
	 * @Delivery Tag $Name: RD119_MAX_03_27 $
	 * @CVS $Revision: 1.26 $
	 * @Date Modified $Date: 2008/04/24 02:34:08 $
	 * @Modify By $Author: thauhuang $
	 * @Revision History $Log: EMASalarmOpenLoop.java,v $
	 * @Revision History Revision 1.26 2008/04/24 02:34:08 thauhuang
	 * @Revision History athau20080424 : CR 009/07/2008 Remove hardcoding of the ORIGIN to REPORTING PARTY value. Amend
	 * to using lookup table
	 * @Revision History
	 * @Revision History Revision 1.25 2006/03/23 07:49:45 thauhuang
	 * @Revision History athau20060323 : check is the all the variable with type date/time if null or empty string, wil
	 * be ignore from being parsed from string to date/time format
	 * @Revision History
	 * @Revision History Revision 1.24 2006/03/08 07:32:29 thauhuang
	 * @Revision History athau20060308 : set all the null value to empty string and modified all the datetime string
	 * format to date format
	 * @Revision History
	 * @Revision History Revision 1.23 2006/02/08 09:00:10 thauhuang
	 * @Revision History athau20060208 : change status to APPR after creating parent and task wo. setvalue of wojp1 to
	 * the parent for the purpose of initiating the getting wopriority if null.
	 * @Revision History
	 * @Revision History Revision 1.22 2005/12/08 04:11:44 thauhuang
	 * @Revision History athau20051208 : add ctewocm value for wo2. this is use for filtering for cte site only can see
	 * cte wo
	 * @Revision History
	 * @Revision History Revision 1.21 2005/10/08 08:24:50 thauhuang
	 * @Revision History athau20051008: modified site to CTE
	 * @Revision History
	 * @Revision History Revision 1.20 2005/09/15 06:39:37 thauhuang
	 * @Revision History athau20050915: modified to comment out the set the addWo flag always to true. this will flag
	 * the alarm sent is successfully created workorder.
	 * @Revision History
	 * @Revision History Revision 1.19 2005/09/15 06:09:58 thauhuang
	 * @Revision History athau20050915: modified the update table, all the hardcode EMWO to variable according to site
	 * TUNCTE or EMAS
	 * @Revision History
	 * @Revision History Revision 1.18 2005/06/22 08:35:42 thauhuang
	 * @Revision History athau20050622 : change the setSite to variable rather than hard-code the EMAS site
	 * @Revision History
	 * @Revision History Revision 1.17 2005/06/13 08:51:40 thauhuang
	 * @Revision History athau20050613 : close all the result and preparestatement connection after it finish used to
	 * ensure the unused resources is free.
	 * @Revision History
	 * @Revision History Revision 1.16 2005/05/30 00:21:52 thauhuang
	 * @Revision History athau20050530 : add directory path for the log files
	 * @Revision History
	 * @Revision History Revision 1.15 2005/05/26 05:57:52 thauhuang
	 * @Revision History athau20050526 : decrypt encrypted login password for user interface
	 * @Revision History
	 * @Revision History Revision 1.14 2005/05/18 07:01:12 thauhuang
	 * @Revision History athau20050518 : Check task wo if the wo priority is 0, then will not set value so that the
	 * system will automatically set accordingly.
	 * @Revision History
	 * @Revision History Revision 1.13 2005/05/18 06:26:19 thauhuang
	 * @Revision History athau20050518 : Check if the wo priority is 0, then will not set value so that the system will
	 * automatically set accordingly.
	 * @Revision History
	 * @Revision History Revision 1.12 2005/05/14 08:46:43 thauhuang
	 * @Revision History athau20050514 : change the route wo after the creation of parent and task wo
	 * @Revision History
	 * @Revision History Revision 1.11 2005/05/12 10:13:44 thauhuang
	 * @Revision History athau20050512 : added close preparestatement connection after finish creation of each
	 * workorder.
	 * @Revision History
	 * @Revision History Revision 1.10 2005/05/05 09:57:08 thauhuang
	 * @Revision History athau20050505 : add cvs log comment.
	 * @Revision History
	 */
	private static int EMSeqNo;
	private static Connection connection = null;

	// Log4J Logger
	private static final Logger logger = Logger.getLogger(EMASalarmOpenLoop.class);

	public static void EMAlarmOpen() {
		// Connection connection = null;
		String sleepTime = "1000";
		String Site = new String();
		String eqpt_typ = new String();
		String location = new String();
		String loc_typ = new String();
		boolean disabled = false;

		String serverName = new String();
		String portNumber = new String();
		String sid = new String();
		String DBusername = new String();
		String encDbPassword = new String();
		String decDbPassword = new String();

		String alarmOpenDuplicateHours = new String();
		ArrayList autoAlarmsImmediateCreateWO = new ArrayList();

		String ReptType = new String();
		String wo2 = new String();

		try {
			/*
			 * Get the time interval of each message from properties file in umh.properties
			 */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
			sleepTime = pt.getProperty("PTY_SLEEP_TIME");

			serverName = pt.getProperty("PTY_DBSERVERNAME");
			portNumber = pt.getProperty("PTY_DBPORTNUMBER");
			sid = pt.getProperty("PTY_DBSID");
			DBusername = pt.getProperty("PTY_DBUSERNAME");

			encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");

			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");

			alarmOpenDuplicateHours = pt.getProperty("PTY_UMH_EMASALARMOPEN_DUPLICATE_HOURS");
			final String autoAlarmList = pt.getProperty("PTY_UMH_AUTO_EMASALARMOPEN_LIST");

			logger.debug("autoAlarmList=" + autoAlarmList);

			if (!checkNullValue(autoAlarmList)) {
				final StringTokenizer st = new StringTokenizer(autoAlarmList, ",");
				while (st.hasMoreElements()) {
					final String alarm = (String) st.nextElement();
					logger.debug("Added autoAlarm = " + alarm);

					autoAlarmsImmediateCreateWO.add(alarm);
				}
			}

			configStream.close();
		} catch (IOException ioe) {
			logger.error("(EMASAlarmOpenLoop) IO Exception : ", ioe);
		}

		try {
			boolean addWO = false;

			/*
			 * Load the JDBC driver
			 */
			String driverName = "oracle.jdbc.driver.OracleDriver";
			Class.forName(driverName);

			/*
			 * Create a connection to the GL_ALARMCLOSE_TEMP_T table
			 */

			String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
			connection = DriverManager.getConnection(url, DBusername, decDbPassword);
			Statement statement = connection.createStatement();

			/*
			 * Alter session for inserting into Date column type in the database
			 */
			String SQLstatement = new String();
			SQLstatement = "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
			statement.executeUpdate(SQLstatement);

			/*
			 * Get System Date/Time
			 */
			PreparedStatement pstmt = connection
					.prepareStatement("SELECT TO_CHAR(sysdate,'YYYY-MM-DD HH24:MI:SS') FROM DUAL");

			ResultSet rset1 = pstmt.executeQuery();
			rset1.next();

			String datetime = rset1.getString(1);
			pstmt.close();
			rset1.close();

			SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

			logger.debug("(EMASAlarmOpenLoop) Start fetch from database ; " + new java.util.Date());
			System.out.println("(EMASAlarmOpenLoop) Start fetch from database ; " + new java.util.Date()
					+ " - datetime=" + datetime);

			pstmt = connection.prepareStatement("SELECT * FROM ITPT_EMALARMOPEN_TEMP_T WHERE PROCESSEDOK='false'");
			ResultSet rset3 = pstmt.executeQuery();

			while (rset3.next()) {
				disabled = false;
				EMSeqNo = rset3.getInt(19);
				String Asset_Code = rset3.getString(2).toUpperCase();

				/*
				 * Get SITEID for each Equipment
				 */
				PreparedStatement pstmt7 = connection.prepareStatement("SELECT SITEID, EQPT_TYP, LOCATION, DISABLED "
						+ "FROM MAXIMO.EQUIPMENT WHERE EQNUM ='" + Asset_Code + "'");
				ResultSet rset7 = pstmt7.executeQuery();

				if (rset7.next()) {
					Site = rset7.getString(1);
					eqpt_typ = rset7.getString(2);
					location = rset7.getString(3);
					disabled = "Y".equalsIgnoreCase(rset7.getString(4));
				}

				logger.info("(EMASAlarmOpenLoop) AssetCode=" + Asset_Code + ", EMSeqNo=" + EMSeqNo + ", eqptTyp="
						+ eqpt_typ + ", disabled=" + disabled);

				if (rset7 != null)
					rset7.close();
				if (pstmt7 != null)
					pstmt7.close();

				// Technical alarms received for disabled equipment shall be ignored by UMH
				if (disabled) {
					logger.info("(EMASalarmOpenLoop) AssetCode=" + Asset_Code
							+ " is disabled thus skip the creation of workorder.");

					String sqlUpdate = "UPDATE ITPT_EMALARMOPEN_TEMP_T SET PROCESSEDOK='skip' WHERE EMALARMSEQ ='"
							+ EMSeqNo + "'";

					Statement stmt = connection.createStatement();
					stmt.execute(sqlUpdate);
					stmt.close();

					continue;
				}

				String Reported_Failure_Class = rset3.getString(4);
				if (!checkNullValue(Reported_Failure_Class)) {
					Reported_Failure_Class = Reported_Failure_Class.toUpperCase();
				}

				PreparedStatement pstmt6 = connection.prepareStatement("SELECT FAILURELIST "
						+ "FROM MAXIMO.FAILURELIST WHERE FAILURECODE='" + Reported_Failure_Class
						+ "' AND PARENT IS NULL AND SITEID='" + Site + "'");
				ResultSet rset6 = pstmt6.executeQuery();
				String FailureList = new String();

				if (rset6.next()) {
					FailureList = rset6.getString(1);
				}
				if (rset6 != null)
					rset6.close();
				if (pstmt6 != null)
					pstmt6.close();

				String Reported_Problem_Code = rset3.getString(3);
				String RptProblemCodeUMH = new String();
				if (!checkNullValue(Reported_Problem_Code)) {
					Reported_Problem_Code = Reported_Problem_Code.toUpperCase();

					pstmt6 = connection.prepareStatement("SELECT FAILURECODE FROM MAXIMO.FAILURELIST "
							+ "WHERE PARENT ='" + FailureList + "' AND FC_TO_ITPT='" + Reported_Problem_Code
							+ "' AND SITEID='" + Site + "'");
					rset6 = pstmt6.executeQuery();

					if (rset6.next()) {
						RptProblemCodeUMH = rset6.getString(1);
					}
				}
				if (rset6 != null)
					rset6.close();
				if (pstmt6 != null)
					pstmt6.close();

				String Alarm_ID = rset3.getString(5);
				String WO_Description = rset3.getString(6);
				if (!checkNullValue(WO_Description)) {
					// do nothing
				} else {
					WO_Description = "";
				}

				String Reported_By = rset3.getString(7);
				if (!checkNullValue(Reported_By)) {
					Reported_By = Reported_By.toUpperCase();
				} else {
					Reported_By = "";
				}

				short Origin = rset3.getShort(8);

				// Added 25/3/2008 - athau - Lookup reporting party instead of hardcoded
				ReptType = LookUpVar("ORIGIN", Short.toString(Origin));

				String Confirm_Flag = rset3.getString(9);

				long ReportTime = sdf1.parse(rset3.getString(10)).getTime();
				java.util.Date ReportTimeD = new java.util.Date(ReportTime);
				String ReportTimeString = sdf1.format(ReportTimeD);

				long AlarmStartTime = sdf1.parse(rset3.getString(11)).getTime();
				java.util.Date AlarmStartTimeD = new java.util.Date(AlarmStartTime);
				String AlarmStartTimeString = sdf1.format(AlarmStartTimeD);

				short Priority = rset3.getShort(12);
				String Remarks = rset3.getString(14);
				String Caller_Name = rset3.getString(15);
				if (!checkNullValue(Caller_Name)) {
					Caller_Name = Caller_Name.toUpperCase();
				} else {
					Caller_Name = "";
				}

				String CallerTimeDBS = rset3.getString(17);
				String CallerTimeString = new String();
				if (!checkNullValue(CallerTimeDBS)) {
					long CallerTime = sdf1.parse(CallerTimeDBS).getTime();
					java.util.Date CallerTimeD = new java.util.Date(CallerTime);
					CallerTimeString = sdf1.format(CallerTimeD);
				}

				String Caller_Contact_No = rset3.getString(16);
				String CSO_Name = rset3.getString(18);
				if (!checkNullValue(CSO_Name)) {
					CSO_Name = CSO_Name.toUpperCase();
				} else {
					CSO_Name = "";
				}

				wo2 = LookUpVar("WO2", Site);

				boolean dupFlag = false;

				if ("true".equalsIgnoreCase(Confirm_Flag)) {
					/*
					 * Call MAXIMO application class
					 */

					boolean retrybool = false;
					int retry = 0;

					while (!retrybool && retry < 2) {
						MXSession session = MXSession.getSession();
						try {
							addWO = addworkorder(Asset_Code, Reported_Failure_Class, RptProblemCodeUMH, Alarm_ID,
									WO_Description, Reported_By, Origin, ReportTimeString, AlarmStartTimeString,
									Priority, Remarks, Caller_Name, CallerTimeString, Caller_Contact_No, CSO_Name,
									Site, eqpt_typ, location, loc_typ, EMSeqNo, session, ReptType, wo2);

							retrybool = true;
						} catch (MXApplicationException mxe) {
							logger.error("(EMASalarmOpenLoop) add Workorder MXApplicationException :", mxe);
							retry++;
						}

						if (retry > 1) {
							addWO = false;
						}

						session.disconnect();

						if (!retrybool && retry < 2) {
							try {
								Thread.sleep(3000);
							} catch (InterruptedException ie) {
								logger.error("(EMASalarmOpenLoop) InterruptedException : ", ie);
							}
						}
					}
				} else if ("false".equalsIgnoreCase(Confirm_Flag)) {
					/*
					 * Check for duplication
					 * Check if there is any same equipment code and failure code Check if the result of the work order
					 * is either in COMP or in CLOSE status Set dupFlag to true/false
					 * -
					 * 20 May 2014
					 * To check duplication for 'WCA' failure class within 3 hours (configurable)
					 */

					boolean dupCheckBasedOnThreshold = false;
					for (Iterator itr = autoAlarmsImmediateCreateWO.iterator(); itr.hasNext();) {
						final String autoAlarmFailureCode = (String) itr.next();

						if (autoAlarmFailureCode.equalsIgnoreCase(Reported_Failure_Class)) {
							logger.info("(EMASalarmOpenLoop) DupCheckFailureCode=" + autoAlarmFailureCode);
							dupCheckBasedOnThreshold = true;
						}
					}
					logger.info("(EMASalarmOpenLoop) dupCheckBasedOnThreshold = " + dupCheckBasedOnThreshold);

					String sql = "SELECT WONUM, FAULT_DETECT_DT FROM MAXIMO.WORKORDER WHERE EQNUM = '" + Asset_Code
							+ "' AND PARENT IS NOT NULL AND REPT_FAILURECODE LIKE '" + Reported_Failure_Class
							+ "' AND WORKTYPE = 'CM' AND SITEID = '" + Site + "' AND "
							// + "FAULT_DETECT_DT > to_date('"+WOPERIOD+"') AND "+
							+ " STATUS NOT IN ('WAPPR','COMP','CLOSE','CAN')";

					if (dupCheckBasedOnThreshold) {
						sql = sql + "  ORDER BY FAULT_DETECT_DT DESC, WONUM DESC ";
					}
					logger.debug("DupCheck SQL=" + sql);

					pstmt = connection.prepareStatement(sql);
					ResultSet rset = pstmt.executeQuery();
					if (rset.next()) {
						dupFlag = true;

						if (dupCheckBasedOnThreshold) {
							String faultDetectDateStr = rset.getString(2);
							logger.info("AlarmStartTime = " + AlarmStartTimeString);
							logger.info("faultDetectDateStr = " + faultDetectDateStr);

							if (faultDetectDateStr != null && faultDetectDateStr.trim().length() > 0) {
								long faultDetectDate = sdf1.parse(faultDetectDateStr).getTime();

								double duplicateHours = 3.0;
								if (alarmOpenDuplicateHours != null && alarmOpenDuplicateHours.trim().length() > 0) {
									duplicateHours = Double.parseDouble(alarmOpenDuplicateHours) * 1.0;
								}

								double diffHours = (AlarmStartTime - faultDetectDate) / (60.0 * 60.0 * 1000.0);
								logger.info("diffHours = " + diffHours);

								if (diffHours <= duplicateHours) {
									logger.info("(EMASalarmOpenLoop) Alarm is duplicated and is within "
											+ new Double(duplicateHours).intValue() + " hours.");
								} else {
									logger.info("(EMASalarmOpenLoop) Alarm is duplicated and is more than "
											+ new Double(duplicateHours).intValue() + " hours.");
									dupFlag = false;
								}
							}
						}
					}

					if (rset != null)
						rset.close();
					if (pstmt != null)
						pstmt.close();
					/*
					 * If rset.next() return false, then no duplicate (dupFlag = false) If rset.next() return true, then
					 * duplicate (dupFlag=true)
					 */

					if (dupFlag == true) {
						/*
						 * There is a need to re-execute the query as the rset.next() pointer has move to second row of
						 * the result each the rset.next() is called. Thus, when there is another rset.next() is called,
						 * it would return the second row of the result. If only one result in the resultset, an
						 * exception will be raised which is ResultSet exhausted.
						 */
						pstmt = connection.prepareStatement(sql);
						rset = pstmt.executeQuery();
						int arraysize = 0;

						/*
						 * Count the number of the duplicated Work Order List
						 */
						while (rset.next()) {
							arraysize++;
						}

						rset.close();
						pstmt.close();
						/*
						 * Similarly, when retrieving the result of each row, the query will be re-executed.
						 */
						pstmt = connection.prepareStatement(sql);
						rset = pstmt.executeQuery();
						logger.info("(EMASalarmOpenLoop) dupFlag=" + dupFlag + " for Asset_Code[" + Asset_Code
								+ "], Reported_Failure_Class[" + Reported_Failure_Class + "], Site=[" + Site + "]");
						int i = 0;
						String[] WOlist = new String[arraysize];

						PreparedStatement pstmt2 = connection.prepareStatement("select wosequence.nextval from dual");
						ResultSet rset2 = pstmt2.executeQuery();
						rset2.next();
						int seqNo = rset2.getInt(1);
						rset2.close();
						rset2 = null;
						pstmt2.close();
						pstmt2 = null;

						/*
						 * Put the result into WOlist String array
						 */
						Connection conn = DriverManager.getConnection(url, DBusername, decDbPassword);
						conn.setAutoCommit(false);
						Statement stmt = conn.createStatement();
						SQLstatement = "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
						stmt.executeUpdate(SQLstatement);

						while (rset.next()) {
							WOlist[i] = rset.getString(1);

							SQLstatement = "INSERT INTO UMH_DUP_ALARM_LIST_TEMP_T VALUES('" + datetime + "','"
									+ Asset_Code + "','" + Reported_Problem_Code + "','" + Reported_Failure_Class
									+ "','" + Alarm_ID + "','" + WO_Description + "','" + Reported_By + "','" + Origin
									+ "','" + Confirm_Flag + "','" + ReportTimeString + "','" + AlarmStartTimeString
									+ "','" + Priority + "','" + Remarks + "','" + Caller_Name + "','"
									+ Caller_Contact_No + "','" + CallerTimeString + "','" + CSO_Name + "','"
									+ WOlist[i] + "','false','" + seqNo + "')";

							stmt.executeUpdate(SQLstatement);

							i++;
						}

						rset.close();
						pstmt.close();
						conn.commit();
						stmt.close();
						conn.close();
						addWO = true;
					} else if (dupFlag == false) {
						/*
						 * Call MAXIMO application class
						 */
						boolean retrybool = false;
						int retry = 0;
						while (!retrybool && retry < 2) {
							MXSession session = MXSession.getSession();
							try {
								addWO = addworkorder(Asset_Code, Reported_Failure_Class, RptProblemCodeUMH, Alarm_ID,
										WO_Description, Reported_By, Origin, ReportTimeString, AlarmStartTimeString,
										Priority, Remarks, Caller_Name, CallerTimeString, Caller_Contact_No, CSO_Name,
										Site, eqpt_typ, location, loc_typ, EMSeqNo, session, ReptType, wo2);
								retrybool = true;
							} catch (MXApplicationException mxe) {
								logger.error("(EMASalarmOpenLoop) add Workorder MXApplicationException : ", mxe);
								retry++;
							}

							if (retry > 1) {
								addWO = false;
							}

							session.disconnect();
							if (!retrybool && retry < 2) {
								try {
									Thread.sleep(3000);
								} catch (InterruptedException ie) {
									logger.error("(EMASalarmOpenLoop) InterruptedException : " + ie);
								}
							}

						}
					}
					rset.close();
					pstmt.close();
				}

				if (addWO) {
					SQLstatement = "UPDATE ITPT_EMALARMOPEN_TEMP_T SET " + "PROCESSEDOK='true' WHERE EMALARMSEQ ='"
							+ EMSeqNo + "'";
					statement.execute(SQLstatement);
				} else if (!addWO) {
					SQLstatement = "UPDATE ITPT_EMALARMOPEN_TEMP_T SET " + "PROCESSEDOK='excep' WHERE EMALARMSEQ ='"
							+ EMSeqNo + "'";
					statement.execute(SQLstatement);
				}

				Thread.sleep(Integer.parseInt(sleepTime));
			}

			rset3.close();
			rset3 = null;
			pstmt.close();

			/*
			 * Close all connection
			 */
			statement.close();
			connection.close();
		} catch (Exception e) {
			try {
				logger.error("(EMASalarmOpenLoop) Exception : ", e);
				logger.error("(EMASalarmOpenLoop) EMAS Seq Num :" + EMSeqNo);

				String SQLstatement = "UPDATE ITPT_EMALARMOPEN_TEMP_T SET " + "PROCESSEDOK='error' WHERE EMALARMSEQ ='"
						+ EMSeqNo + "'";

				if (connection == null || connection.isClosed()) {
					String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
					connection = DriverManager.getConnection(url, DBusername, decDbPassword);
				}

				Statement statement = connection.createStatement();
				statement.execute(SQLstatement);
				statement.close();

				if (connection != null)
					connection.close();
			} catch (SQLException sqle) {
				logger.error("(EMASalarmOpenLoop) SQL Exception : ", sqle);
			}// end catch (IOException ioe)
		} finally {
			System.gc();
		}

		// }// end while(true) loop

	}// end public static void main(String [] args)

	public static boolean addworkorder(String Asset_Code, String Reported_Failure_Class, String Reported_Problem_Code,
			String Alarm_ID, String WO_Description, String Reported_By, short Origin, String ReportTimeString,
			String AlarmStartTimeString, short Priority, String Remarks, String Caller_Name, String CallerTimeString,
			String Caller_Contact_No, String CSO_Name, String Site, String eqptTyp, String location, String loc_typ,
			int EMSeqNo, MXSession session, String ReptType, String wo2) throws Exception {

		String Host = new String();
		String username = new String();

		String encPassword = new String();
		String decPassword = new String();

		try {
			/*
			 * Get the time interval of each message from properties file in umh.properties
			 */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
			Host = pt.getProperty("PTY_INT_HOST");
			username = pt.getProperty("PTY_INT_USERNAME");
			encPassword = pt.getProperty("PTY_ENCMAXIMOLOGIN");

			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");

			configStream.close();
		} catch (IOException ioe) {
			logger.error("(EMASalarmOpenLoop) IO Exception : ", ioe);
		}

		String wonum = new String();
		try {
			session.setHost(Host);
			session.setUserName(username);
			session.setPassword(decPassword);
			session.setSite(Site);
			session.connect();

			/*
			 * Create Work Order
			 */
			logger.info("(EMASAlarmOpenLoop) Start Parent ; WO Creation ; " + new java.util.Date());
			boolean getMBO = false;
			int retryGetMBO = 0;
			WOSetRemote mbosetremote = null;
			WORemote mboremote = null;

			while (!getMBO) {
				try {
					mbosetremote = (WOSetRemote) session.getMboSet("WORKORDER");
					mboremote = (WORemote) mbosetremote.add();
					getMBO = true;
				} catch (Exception e) {
					logger.error("(EMASalarmOpenLoop) Exception upon add MBO : ", e);
					retryGetMBO++;

					if (retryGetMBO >= 5) {
						getMBO = true;
					}
					session.disconnect();
					try {
						Thread.sleep(5000);
						session.connect();
					} catch (InterruptedException ie) {
						logger.error("(EMASalarmOpenLoop) InterruptedException :", ie);
					}
				}
			}

			final SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

			java.util.Date AlarmStartTimeD = null;
			if (!checkNullValue(AlarmStartTimeString)) {
				long AlarmStartTimeL = sdf1.parse(AlarmStartTimeString).getTime();
				AlarmStartTimeD = new java.util.Date(AlarmStartTimeL);
			}

			java.util.Date CallerTimeD = null;
			if (!checkNullValue(CallerTimeString)) {
				long CallerTimeL = sdf1.parse(CallerTimeString).getTime();
				CallerTimeD = new java.util.Date(CallerTimeL);
			}

			java.util.Date ReportTimeD = null;
			if (!checkNullValue(ReportTimeString)) {
				long ReportTimeL = sdf1.parse(ReportTimeString).getTime();
				ReportTimeD = new java.util.Date(ReportTimeL);
			}

			/*
			 * Create Parent Work Order
			 */
			mboremote.setValue("wo2", wo2, 11L);
			mboremote.setValue("EQPT_TYP", eqptTyp);
			mboremote.setValue("EQNUM", Asset_Code);
			if (Priority != 0) {
				mboremote.setValue("WOPRIORITY", Priority);
			}

			mboremote.setValue("REPORTEDBY", Reported_By);
			mboremote.setValue("REPT_FAILURECODE", Reported_Failure_Class);
			mboremote.setValue("REPT_PROBLEMCODE", Reported_Problem_Code);
			mboremote.setValue("DESCRIPTION", WO_Description);
			mboremote.setValue("REPORTDATE", ReportTimeD);
			mboremote.setValue("TASKID_LONGDESCRIPTION", Remarks);
			mboremote.setValue("FAULT_DETECT_DT", AlarmStartTimeD);
			mboremote.setValue("ALARM_ID", Alarm_ID);
			mboremote.setValue("REPT_NAM", Caller_Name);
			mboremote.setValue("REPT_DT", CallerTimeD);
			mboremote.setValue("REPT_CNTCT_NUM", Caller_Contact_No);
			mboremote.setValue("REPT_TYPE", ReptType);
			mboremote.setValue("CSO_NAME", CSO_Name);
			mboremote.setValue("WORKTYPE", "CM");
			mboremote.setValue("RECTIFY_STATUS", "N");
			mboremote.setValue("IS_CHARGEABLE", "N");
			mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
			mboremote.setValue("HAS_FW_WO", "N", 11L);

			wonum = mboremote.getString("WONUM");
			mbosetremote.save();
			logger.info("(EMASAlarmOpenLoop) End Parent ; WO Creation ; " + new java.util.Date());

			/*
			 * Create Task Work Order
			 */
			logger.info("(EMASAlarmOpenLoop) Start Task ; WO Creation ; " + new java.util.Date());
			int taskid = 10;
			mboremote = (WORemote) mbosetremote.add();

			mboremote.setValue("wo2", wo2, 11L);
			mboremote.setValue("ISTASK", true, 11L);
			mboremote.setValue("TASKID", taskid, 11L);
			mboremote.setValue("PARENT", wonum);
			mboremote.setValue("EQPT_TYP", eqptTyp);
			mboremote.setValue("EQNUM", Asset_Code);
			mboremote.setValue("REPT_FAILURECODE", Reported_Failure_Class);
			mboremote.setValue("REPT_PROBLEMCODE", Reported_Problem_Code);

			if (Priority != 0) {
				mboremote.setValue("WOPRIORITY", Priority);
			}

			mboremote.setValue("REPORTEDBY", Reported_By);
			mboremote.setValue("REPT_FAILURECODE", Reported_Failure_Class);
			mboremote.setValue("REPT_PROBLEMCODE", Reported_Problem_Code);
			mboremote.setValue("DESCRIPTION", WO_Description);

			mboremote.setValue("REPORTDATE", ReportTimeD);
			mboremote.setValue("TASKID_LONGDESCRIPTION", Remarks);
			mboremote.setValue("FAULT_DETECT_DT", AlarmStartTimeD);
			mboremote.setValue("ALARM_ID", Alarm_ID);
			mboremote.setValue("REPT_NAM", Caller_Name);
			mboremote.setValue("REPT_DT", CallerTimeD);
			mboremote.setValue("REPT_CNTCT_NUM", Caller_Contact_No);
			mboremote.setValue("REPT_TYPE", ReptType);
			mboremote.setValue("CSO_NAME", CSO_Name);
			mboremote.setValue("WORKTYPE", "CM");
			mboremote.setValue("RECTIFY_STATUS", "N");
			mboremote.setValue("IS_CHARGEABLE", "N");
			mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
			mboremote.setValue("HAS_FW_WO", "N", 11L);

			mbosetremote.save();

			mbosetremote.setWhere("wonum='" + wonum + "'");
			mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.setValue("WOJP1", "N", 11L);
			mbosetremote.save();

			/*
			 * Change Status
			 */
			mbosetremote.setWhere("wonum='" + wonum + "'");
			mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.changeStatus("APPR", session.getDate(), "AUTO APPR");
			mbosetremote.save();

			/*
			 * Initiate Workflow
			 */
			logger.info("(EMASAlarmOpen) End Task ; WO Creation ; " + new java.util.Date());

			logger.info("(EMASAlarmOpenLoop) Start route ; WO Routing ; " + new java.util.Date());
			mbosetremote.setWhere("wonum='" + wonum + "'");
			mboremote = (WORemote) mbosetremote.getMbo(0);

			mboremote.initiateWorkflow("AUTO ROUTE");
			mbosetremote.save();
			logger.info("(EMASAlarmOpenLoop) End route ; WO Routing ; " + new java.util.Date());

			/*
			 * Output the Work ORder ID to file.
			 */
			logger.info("(EMASAlarmOpenLoop) Date/Time Creation :" + new java.util.Date());
			logger.info("(EMASAlarmOpenLoop) Work Order ID:" + wonum);

			return true;
		} catch (MXSystemException mxse) {
			logger.error("(EMASAlarmOpenLoop) MXSystemException : ", mxse);
			return false;

		}
	}

	private static boolean checkNullValue(String str) {
		if (str == null || "".equalsIgnoreCase(str) || "null".equalsIgnoreCase(str)) {
			return true;
		}

		return false;
	}

	private static String LookUpVar(String vartype, String varname) throws Exception {
		String varumhname = new String();

		PreparedStatement pstmt9 = connection.prepareStatement("SELECT VARUMHNAME " + "FROM UMHINTERFACE.INT_LOOKUP "
				+ "WHERE VARTYPE ='" + vartype + "' AND VARNAME='" + varname + "' AND VARSITEID='EMAS' ");
		ResultSet rset9 = pstmt9.executeQuery();

		if (rset9.next()) {
			varumhname = rset9.getString(1);
		}
		rset9.close();
		pstmt9.close();

		return varumhname;
	}
}// end EMASalarmOpenLoop class