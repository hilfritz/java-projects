/*
 * Filename: GLIDEalarmOpenLoop.java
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
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Properties;

import org.apache.log4j.Logger;

import psdi.app.workorder.WORemote;
import psdi.util.MXApplicationException;
import psdi.util.MXSession;
import psdi.util.MXSystemException;
import ste.umh.app.workorder.STEWOSetRemote;

public class GLIDEalarmOpenLoop extends Thread {
	/*
	 * This is a forever loop function to check for any Work Order to be created for GLIDE alarm.
	 * @Author Thien Thau Huang
	 * @Date Created 25 Nov 2004
	 * @Delivery Tag $Tag: $
	 * @CVS $Revision: 1.18 $
	 * @Date Modified $Date: 2008/04/24 02:34:08 $
	 * @Modify By $Author: thauhuang $
	 * @Revision History $Log: GLIDEalarmOpenLoop.java,v $
	 * @Revision History Revision 1.18 2008/04/24 02:34:08 thauhuang
	 * @Revision History athau20080424 : CR 009/07/2008 Remove hardcoding of the ORIGIN to REPORTING PARTY value. Amend
	 * to using lookup table
	 * @Revision History
	 * @Revision History Revision 1.17 2005/12/02 06:00:02 thauhuang
	 * @Revision History athau20051202 : Retrieve the location only siteid = TLS. This is due to some location is same
	 * in JEYES.
	 * @Revision History
	 * @Revision History Revision 1.16 2005/06/13 08:51:21 thauhuang
	 * @Revision History athau20050613 : close all the result and preparestatement connection after it finish used to
	 * ensure the unused resources is free.
	 * @Revision History
	 * @Revision History Revision 1.15 2005/05/30 00:21:52 thauhuang
	 * @Revision History athau20050530 : add directory path for the log files
	 * @Revision History
	 * @Revision History Revision 1.14 2005/05/26 09:31:46 thauhuang
	 * @Revision History athau20050526 : decrypt encrypted login password for user interface
	 * @Revision History
	 * @Revision History Revision 1.13 2005/05/18 06:26:19 thauhuang
	 * @Revision History athau20050518 : Check if the wo priority is 0, then will not set value so that the system will
	 * automatically set accordingly.
	 * @Revision History
	 * @Revision History Revision 1.12 2005/05/14 08:46:43 thauhuang
	 * @Revision History athau20050514 : change the route wo after the creation of parent and task wo
	 * @Revision History
	 * @Revision History Revision 1.11 2005/05/12 10:14:54 thauhuang
	 * @Revision History athau20050512 : added setvalue wojp1 to 'tstwo' for workflow used.
	 * @Revision History
	 * @Revision History Revision 1.10 2005/05/05 09:56:45 thauhuang
	 * @Revision History athau20050505 : add cvs log comment.
	 * @Revision History
	 * @Revision History Revision 1.9 2005/05/04 10:05:22 thauhuang
	 * @Revision History athau20050504 : remove unnecessary logging to improve performance.
	 * @Revision History add distinct logging for work order creation and routing time for testing on 15 may 2005
	 * @Revision History
	 */
	private static int GLSeqNo;
	private static Connection connection = null;

	// Log4J Logger
	private static final Logger logger = Logger.getLogger(GLIDEalarmOpenLoop.class);

	public static void GLAlarmOpen() {
		String sleepTime = "1000";

		String serverName = new String();
		String portNumber = new String();
		String sid = new String();
		String DBusername = new String();
		String encDbPassword = new String();
		String decDbPassword = new String();

		String ReptType = new String();
		String wo2 = new String();
		boolean disabled = false;

		/*
		 * The Site Value maybe GLIDE or any revelant name
		 */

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
			configStream.close();
		} catch (IOException ioe) {
			logger.error("(GLIDEalarmOpenLoop) IOException :", ioe);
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

			String SQLstatement = new String();
			SQLstatement = "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
			statement.executeUpdate(SQLstatement);

			// SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

			SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

			/*
			 * Get System Date/Time
			 */
			PreparedStatement pstmt = connection
					.prepareStatement("SELECT TO_CHAR(sysdate,'YYYY-MM-DD HH24:MI:SS') FROM DUAL");

			ResultSet rset1 = pstmt.executeQuery();
			rset1.next();
			String datetime = rset1.getString(1);
			rset1.close();
			pstmt.close();

			logger.debug("(GLIDEAlarmOpen) Start fetch from database ; " + new java.util.Date());

			pstmt = connection.prepareStatement("SELECT * FROM ITPT_GLALARMOPEN_TEMP_T WHERE PROCESSEDOK='false'");
			ResultSet rset3 = pstmt.executeQuery();

			while (rset3.next()) {
				disabled = false;
				GLSeqNo = rset3.getInt(19);

				String eqNum = new String();
				String location = new String();
				String Site = new String();
				String eqpt_typ = new String();

				String Asset_Code = rset3.getString(2).toUpperCase();
				logger.info("(GLIDEAlarmOpenLoop) AssetCode=" + Asset_Code);

				/*
				 * Check the Asset_Code is in Locations or Equipment Table If found in Equipment Table then,
				 * eqNum=Asset_Code, location = null If found in Locations Table then, eqNum = null , location
				 * =Asset_Code If not found in both table, throws Exception (handle by MAXIMO)
				 */
				pstmt = connection.prepareStatement("SELECT EQNUM, SITEID, EQPT_TYP, DISABLED "
						+ "FROM MAXIMO.EQUIPMENT WHERE EQNUM ='" + Asset_Code + "' AND SITEID='GLIDE'");

				ResultSet rset4 = pstmt.executeQuery();
				if (rset4.next()) {
					eqNum = Asset_Code;
					Site = rset4.getString(2);
					eqpt_typ = rset4.getString(3);
					disabled = "Y".equalsIgnoreCase(rset4.getString(4));

					System.out.println("(GLIDEalarmOpenLoop) eqNum " + eqNum);
					logger.debug("(GLIDEalarmOpenLoop) eqNum " + eqNum);
				} else if (!rset4.next()) {
					NumberFormat nf = NumberFormat.getInstance();
					nf.setMinimumIntegerDigits(4);
					nf.setGroupingUsed(false);
					String locString = nf.format(Integer.parseInt(Asset_Code));

					pstmt = connection.prepareStatement("SELECT LOCATION, SITEID, DISABLED "
							+ "FROM MAXIMO.LOCATIONS WHERE LOCATION ='" + locString + "' AND SITEID='TLS'");
					ResultSet rset5 = pstmt.executeQuery();

					if (rset5.next()) {
						location = locString;
						Site = rset5.getString(2);
						disabled = "Y".equalsIgnoreCase(rset5.getString(3));
					} else if (!rset5.next()) {
						eqNum = Asset_Code;
						Site = "GLIDE";
					}
					if (rset5 != null)
						rset5.close();
					if (pstmt != null)
						pstmt.close();
				}
				logger.info("(GLIDEAlarmOpenLoop) AssetCode=" + Asset_Code + ", location=" + location + ", site="
						+ Site + ", disabled=" + disabled);

				if (rset4 != null)
					rset4.close();
				if (pstmt != null)
					pstmt.close();

				// Technical alarms received for disabled equipment shall be ignored by UMH
				if (disabled) {
					logger.info("(GLIDEAlarmOpenLoop) AssetCode=" + Asset_Code
							+ " is disabled thus skip the creation of workorder.");

					String sqlUpdate = "UPDATE ITPT_GLALARMOPEN_TEMP_T SET PROCESSEDOK='skip' WHERE GLALARMSEQ ='"
							+ GLSeqNo + "'";

					Statement stmt = connection.createStatement();
					stmt.execute(sqlUpdate);
					stmt.close();

					continue;
				}

				String Reported_Failure_Class = rset3.getString(4);
				if (!checkNullValue(Reported_Failure_Class)) {
					Reported_Failure_Class = Reported_Failure_Class.toUpperCase();
				}

				// Modified SHN 9/12/2011 - added site id
				PreparedStatement pstmt6 = connection.prepareStatement("SELECT FAILURELIST "
						+ "FROM MAXIMO.FAILURELIST WHERE FAILURECODE='" + Reported_Failure_Class
						+ "' AND PARENT IS NULL AND SITEID='" + Site + "'");
				ResultSet rset6 = pstmt6.executeQuery();
				String FailureList = new String();
				if (rset6.next()) {
					FailureList = rset6.getString(1);
				}
				rset6.close();
				pstmt6.close();

				String Reported_Problem_Code = rset3.getString(3);
				String RptProblemCodeUMH = new String();
				if (!checkNullValue(Reported_Problem_Code)) {
					Reported_Problem_Code = Reported_Problem_Code.toUpperCase();

					// Modified SHN 9/12/2011 - added site id
					pstmt6 = connection.prepareStatement("SELECT FAILURECODE FROM MAXIMO.FAILURELIST "
							+ "WHERE PARENT ='" + FailureList + "' AND FC_TO_ITPT='"
							+ Reported_Problem_Code.toUpperCase() + "' AND SITEID='" + Site + "'");
					rset6 = pstmt6.executeQuery();

					if (rset6.next()) {
						RptProblemCodeUMH = rset6.getString(1);
					}
				}

				rset6.close();
				pstmt6.close();

				String Alarm_ID = rset3.getString(5);
				String WO_Description = rset3.getString(6);
				String Reported_By = rset3.getString(7);
				if (!checkNullValue(Reported_By)) {
					Reported_By = Reported_By.toUpperCase();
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
				}

				wo2 = LookUpVar("WO2", Site);

				boolean dupFlag = false;

				if ("true".equalsIgnoreCase(Confirm_Flag)) {
					/*
					 * Create Work Order
					 */

					boolean retrybool = false;
					int retry = 0;
					while (!retrybool && retry < 2) {
						MXSession glsession = MXSession.getSession();
						try {

							addWO = addworkorder(Asset_Code, Reported_Failure_Class, RptProblemCodeUMH, Alarm_ID,
									WO_Description, Reported_By, Origin, ReportTimeString, AlarmStartTimeString,
									Priority, Remarks, Caller_Name, CallerTimeString, Caller_Contact_No, CSO_Name,
									location, eqNum, Site, eqpt_typ, glsession, ReptType, wo2);
							retrybool = true;
						} catch (MXApplicationException mxe) {
							logger.error("(GLIDEalarmOpenLoop) add Workorder MXApplicationException : ", mxe);
							retry++;
						}

						if (retry > 1) {
							addWO = false;
						}

						glsession.disconnect();

						if (!retrybool && retry < 2) {
							try {
								Thread.sleep(3000);
							} catch (InterruptedException ie) {
								logger.error("(GLIDEalarmOpenLoop) InterruptedException : ", ie);
							}
						}
					}

					logger.info("(GLIDEalarmOpenLoop) Successfull Create WO.");
				} else if ("false".equalsIgnoreCase(Confirm_Flag)) {
					/*
					 * Check if there is any same equipment code and failure code Check if the result of the work order
					 * is either in COMP or in CLOSE status Set dupFlag to true/false
					 */
					pstmt = connection.prepareStatement("SELECT VARVALUE FROM MAXIMO.MAXVARS "
							+ "WHERE VARNAME='DUPLI_DURATION'");
					ResultSet rset = pstmt.executeQuery();
					rset.next();
					int dupliDuration = Integer.parseInt(rset.getString(1));
					rset.close();
					pstmt.close();

					pstmt = connection.prepareStatement("SELECT VARVALUE FROM MAXIMO.MAXVARS "
							+ "WHERE VARNAME='DUPLI_DAYHOURS'");
					rset = pstmt.executeQuery();
					rset.next();
					int dupliHours = Integer.parseInt(rset.getString(1));
					rset.close();
					pstmt.close();

					SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
					Calendar thecalendar = new GregorianCalendar();
					thecalendar.setTime(ReportTimeD);
					thecalendar.add(Calendar.DATE, -(dupliDuration / dupliHours));
					String WOPERIOD = sdf.format(thecalendar.getTime());

					String sql = new String();
					if ("GLIDE".equalsIgnoreCase(Site)) {
						sql = "SELECT WONUM FROM MAXIMO.WORKORDER WHERE EQNUM LIKE '" + eqNum + "' AND "
								+ "PARENT IS NOT NULL AND REPT_FAILURECODE LIKE '" + Reported_Failure_Class + "' AND "
								+ "SITEID = 'GLIDE' AND WORKTYPE = 'CM' AND FAULT_DETECT_DT > to_date('" + WOPERIOD
								+ "') AND " + "STATUS NOT IN ('WAPPR','COMP','CLOSE','CAN')";

						pstmt = connection.prepareStatement(sql);
						rset = pstmt.executeQuery();

						dupFlag = rset.next();

						rset.close();
						pstmt.close();
						logger.debug(sql);
					} else if ("TLS".equalsIgnoreCase(Site)) {
						sql = "SELECT WONUM FROM MAXIMO.WORKORDER WHERE LOCATION LIKE '" + location + "' AND "
								+ "PARENT IS NOT NULL AND REPT_FAILURECODE LIKE '" + Reported_Failure_Class + "' AND "
								+ "SITEID = 'TLS' AND WORKTYPE = 'CM' AND FAULT_DETECT_DT > to_date('" + WOPERIOD
								+ "') AND " + "STATUS NOT IN ('WAPPR','COMP','CLOSE','CAN')";

						pstmt = connection.prepareStatement(sql);
						rset = pstmt.executeQuery();

						dupFlag = rset.next();

						rset.close();
						pstmt.close();
					}

					/*
					 * Put the result into STRING ARRAY If STRING ARRAY length is 0, then no duplicate (dupFlag = false)
					 * If STRING ARRAY length is not 0, then duplicate (dupFlag=true)
					 */
					if (dupFlag == true) {
						logger.info("Add to WO duplicate list");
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

						int i = 0;
						String[] WOlist = new String[arraysize];

						PreparedStatement pstmt1 = connection.prepareStatement("SELECT WOSEQUENCE.NEXTVAL FROM DUAL");
						rset1 = pstmt1.executeQuery();
						rset1.next();
						int seqNo = rset1.getInt(1);
						rset1.close();
						rset1 = null;
						pstmt1.close();
						pstmt1 = null;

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
							MXSession glsession = MXSession.getSession();
							try {
								addWO = addworkorder(Asset_Code, Reported_Failure_Class, RptProblemCodeUMH, Alarm_ID,
										WO_Description, Reported_By, Origin, ReportTimeString, AlarmStartTimeString,
										Priority, Remarks, Caller_Name, CallerTimeString, Caller_Contact_No, CSO_Name,
										location, eqNum, Site, eqpt_typ, glsession, ReptType, wo2);
								retrybool = true;
							} catch (MXApplicationException mxe) {
								logger.error("(GLIDEalarmOpenLoop) add Workorder MXApplicationException : ", mxe);
								retry++;
							}

							if (retry > 1) {
								addWO = false;
							}

							glsession.disconnect();

							if (!retrybool && retry < 2) {
								try {
									Thread.sleep(3000);
								} catch (InterruptedException ie) {
									logger.error("(GLIDEalarmOpenLoop) InterruptedException : ", ie);
								}
							}
						}
					}
					rset.close();
					pstmt.close();
				}

				if (addWO) {
					SQLstatement = "UPDATE ITPT_GLALARMOPEN_TEMP_T SET " + "PROCESSEDOK='true' WHERE GLALARMSEQ ='"
							+ GLSeqNo + "'";
					statement.execute(SQLstatement);
				} else if (!addWO) {
					SQLstatement = "UPDATE ITPT_GLALARMOPEN_TEMP_T SET " + "PROCESSEDOK='excep' WHERE GLALARMSEQ ='"
							+ GLSeqNo + "'";
					statement.execute(SQLstatement);
				}
				Thread.sleep(Integer.parseInt(sleepTime));
			}

			rset3.close();
			rset3 = null;

			/*
			 * Close all connection
			 */

			statement.close();
			connection.close();
		} catch (Exception e) {
			try {
				logger.error("(GLIDEalarmOpenLoop) Date :" + new java.util.Date() + "Exception Error :", e);
				logger.error("(GLIDEalarmOpenLoop) GLIDE Seq Num :" + GLSeqNo);

				String SQLstatement = "UPDATE ITPT_GLALARMOPEN_TEMP_T SET " + "PROCESSEDOK='error' WHERE GLALARMSEQ ='"
						+ GLSeqNo + "'";

				if (connection == null || connection.isClosed()) {
					connection = null;
					String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
					connection = DriverManager.getConnection(url, DBusername, decDbPassword);
				}

				Statement statement = connection.createStatement();
				statement.execute(SQLstatement);
				statement.close();

				if (connection != null)
					connection.close();
			} catch (SQLException sqle) {
				logger.error("(GLIDEalarmOpenLoop) SQL Exception :", sqle);
			}
		} finally {
			System.gc();

		}// end finally

	}// end public static void main(String []args)

	public static boolean addworkorder(String Asset_Code, String Reported_Failure_Class, String Reported_Problem_Code,
			String Alarm_ID, String WO_Description, String Reported_By, short Origin, String ReportTimeString,
			String AlarmStartTimeString, short Priority, String Remarks, String Caller_Name, String CallerTimeString,
			String Caller_Contact_No, String CSO_Name, String Location, String EqNum, String Site, String eqpt_typ,
			MXSession session, String ReptType, String wo2) throws Exception {

		String username = new String();
		String decPassword = new String();
		String Host = new String();
		String encPassword = new String();

		try {
			/*
			 * Get the time interval of each message from properties file in umh.properties
			 */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
			Host = pt.getProperty("PTY_INT_HOST");

			if ("TLS".equalsIgnoreCase(Site)) {
				username = pt.getProperty("PTY_INT_USERNAMETL");

				encPassword = pt.getProperty("PTY_ENCMAXIMOLOGINTL");
				byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
				decPassword = new String(dec, "UTF8");
			} else if ("GLIDE".equalsIgnoreCase(Site)) {
				username = pt.getProperty("PTY_INT_USERNAMEGL");

				encPassword = pt.getProperty("PTY_ENCMAXIMOLOGINGL");
				byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
				decPassword = new String(dec, "UTF8");
			}

			configStream.close();
		} catch (IOException ioe) {
			logger.error("(GLIDEalarmOpenLoop) addworkorder - IOException : ", ioe);
		}

		String wonum = new String();
		try {

			/*
			 * Create Work Order
			 */
			if ("TLS".equalsIgnoreCase(Site)) {
				session.setHost(Host);
				session.setUserName(username);
				session.setPassword(decPassword);
				session.setSite("TLS");
				session.connect();

				/*
				 * Create Parent Work Order
				 */
				logger.info("(GLIDEAlarmOpen) addworkorder - Start Parent; WO Creation ; " + new java.util.Date());
				boolean getMBO = false;

				int retryGetMBO = 0;
				STEWOSetRemote mbosetremote = null;
				WORemote mboremote = null;
				while (!getMBO) {
					try {
						// System.out.println("1 done (GLIDEalarmOpenLoop) Connection TLS "+session.isConnected());
						mbosetremote = (STEWOSetRemote) session.getMboSet("WORKORDER");
						// System.out.println(new java.util.Date()+" 1.1 done (GLIDEalarmOpenLoop) STEWOSetRemote ");
						mboremote = (WORemote) mbosetremote.add();
						// System.out.println(new java.util.Date()+ " 1.2 done (GLIDEalarmOpenLoop) STEWOSetRemote ");
						getMBO = true;
					} catch (Exception e) {
						logger.error("(GLIDEalarmOpenLoop) addworkorder - STEWOSetRemote " + e);
						retryGetMBO++;
						if (retryGetMBO >= 5) {
							getMBO = true;
						}
						session.disconnect();
						try {
							Thread.sleep(5000);
							session.connect();
						} catch (InterruptedException ie) {
							logger.error("(GLIDEalarmOpenLoop) addworkorder - InterruptedException :" + ie);
						}
					}
				}

				mboremote.setValue("WO9", "TSTWO");
				mboremote.setValue("WOJP1", "TSTWO");
				mboremote.setValue("LOC_TYP", "JUNCTION");

				if (Priority != 0) {
					mboremote.setValue("WOPRIORITY", Priority);
				}

				mboremote.setValue("LOCATION", Location);
				mboremote.setValue("REPORTEDBY", Reported_By);
				mboremote.setValue("REPT_FAILURECODE", Reported_Failure_Class);
				mboremote.setValue("REPT_PROBLEMCODE", Reported_Problem_Code);
				mboremote.setValue("DESCRIPTION", WO_Description);
				mboremote.setValue("REPORTDATE", ReportTimeString);
				mboremote.setValue("TASKID_LONGDESCRIPTION", Remarks);
				mboremote.setValue("FAULT_DETECT_DT", AlarmStartTimeString);
				mboremote.setValue("ALARM_ID", Alarm_ID);
				mboremote.setValue("REPT_NAM", Caller_Name);
				mboremote.setValue("REPT_DT", CallerTimeString);
				mboremote.setValue("REPT_CNTCT_NUM", Caller_Contact_No);
				mboremote.setValue("REPT_TYPE", ReptType);
				mboremote.setValue("CSO_NAME", CSO_Name);
				mboremote.setValue("IS_CHARGEABLE", "N");
				mboremote.setValue("RECTIFY_STATUS", "N");
				mboremote.setValue("WORKTYPE", "CM");
				mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
				mboremote.setValue("HAS_FW_WO", "N", 11L);
				mboremote.setValue("ENV_COND", "OTHERS");
				wonum = mboremote.getString("WONUM");
				mboremote.setValue("STATUS", "APPR", 11L);
				mbosetremote.save();
				logger.info("(GLIDEAlarmOpen) addworkorder - End Parent ; WO Creation ; " + new java.util.Date());

				/*
				 * Create Task Work Order
				 */
				logger.info("(GLIDEAlarmOpen) addworkorder - Start Task ; WO Creation ; " + new java.util.Date());
				int taskid = 10;
				mboremote = (WORemote) mbosetremote.add();
				mboremote.setValue("WO9", "TSTWO");

				mboremote.setValue("WOJP1", "TSTWO");
				mboremote.setValue("PARENT", wonum);
				mboremote.setValue("TASKID", taskid, 11L);
				mboremote.setValue("RECTIFY_STATUS", "N");
				mboremote.setValue("IsTask", true, 11L);
				mboremote.setValue("LOC_TYP", "JUNCTION");
				if (Priority != 0) {
					mboremote.setValue("WOPRIORITY", Priority);
				}

				mboremote.setValue("LOCATION", Location);
				mboremote.setValue("REPORTEDBY", Reported_By);
				mboremote.setValue("REPT_FAILURECODE", Reported_Failure_Class); // Reported Failure Class
				mboremote.setValue("REPT_PROBLEMCODE", Reported_Problem_Code); // Reported Problem Code
				mboremote.setValue("DESCRIPTION", WO_Description);
				mboremote.setValue("REPORTDATE", ReportTimeString);
				mboremote.setValue("TASKID_LONGDESCRIPTION", Remarks);
				mboremote.setValue("FAULT_DETECT_DT", AlarmStartTimeString);
				mboremote.setValue("ALARM_ID", Alarm_ID);
				mboremote.setValue("REPT_NAM", Caller_Name);
				mboremote.setValue("REPT_DT", CallerTimeString);
				mboremote.setValue("REPT_CNTCT_NUM", Caller_Contact_No);
				mboremote.setValue("REPT_TYPE", ReptType);
				mboremote.setValue("CSO_NAME", CSO_Name);
				mboremote.setValue("IS_CHARGEABLE", "N");
				mboremote.setValue("WORKTYPE", "CM");
				mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
				mboremote.setValue("HAS_FW_WO", "N", 11L);
				mboremote.setValue("ENV_COND", "OTHERS");
				mboremote.setValue("STATUS", "APPR", 11L);

				mbosetremote.save();
				logger.info("(GLIDEAlarmOpen) addworkorder - End Task ; WO Creation ; " + new java.util.Date());

				logger.info("(GLIDEAlarmOpen) addworkorder - Start route ; WO Routing ; " + new java.util.Date());
				mbosetremote.setWhere("wonum='" + wonum + "'");
				mboremote = (WORemote) mbosetremote.getMbo(0);
				mboremote.initiateWorkflow("");

				mbosetremote.save();
				logger.info("(GLIDEAlarmOpen) End route ; WO Routing ; " + new java.util.Date());
			} else if ("GLIDE".equalsIgnoreCase(Site)) {
				session.setHost(Host);
				session.setUserName(username);
				session.setPassword(decPassword);
				session.setSite("GLIDE");
				session.connect();

				logger.info("(GLIDEAlarmOpen) addworkorder - Start Parent ; WO Creation ; " + new java.util.Date());
				boolean getMBO = false;
				int retryGetMBO = 0;
				STEWOSetRemote mbosetremote = null;
				WORemote mboremote = null;
				while (!getMBO) {
					try {
						mbosetremote = (STEWOSetRemote) session.getMboSet("WORKORDER");
						mboremote = (WORemote) mbosetremote.add();
						getMBO = true;
					} catch (Exception e) {
						logger.error("(GLIDEalarmOpenLoop) addworkorder - STEWOSetRemote " + e);
						retryGetMBO++;
						if (retryGetMBO >= 5) {
							getMBO = true;
						}
						session.disconnect();
						try {
							Thread.sleep(5000);
							session.connect();
						} catch (InterruptedException ie) {
							logger.error("(EMASalarmOpenLoop) addworkorder - InterruptedException :" + ie);
						}
					}
				}

				/*
				 * Create Parent Work Order
				 */
				mboremote.setValue("wo2", "GLWO", 11L);
				mboremote.setValue("LOC_TYP", "LOCATION");
				if (Priority != 0) {
					mboremote.setValue("WOPRIORITY", Priority);
				}

				mboremote.setValue("EQPT_TYP", eqpt_typ);
				mboremote.setValue("EQNUM", EqNum);
				mboremote.setValue("REPORTEDBY", Reported_By);
				mboremote.setValue("REPT_FAILURECODE", Reported_Failure_Class);
				mboremote.setValue("REPT_PROBLEMCODE", Reported_Problem_Code);
				mboremote.setValue("DESCRIPTION", WO_Description);
				mboremote.setValue("REPORTDATE", ReportTimeString);
				mboremote.setValue("TASKID_LONGDESCRIPTION", Remarks);
				mboremote.setValue("FAULT_DETECT_DT", AlarmStartTimeString);
				mboremote.setValue("ALARM_ID", Alarm_ID);
				mboremote.setValue("REPT_NAM", Caller_Name);
				mboremote.setValue("REPT_DT", CallerTimeString);
				mboremote.setValue("REPT_CNTCT_NUM", Caller_Contact_No);
				mboremote.setValue("REPT_TYPE", ReptType);
				mboremote.setValue("RECTIFY_STATUS", "N");
				mboremote.setValue("CSO_NAME", CSO_Name);
				mboremote.setValue("IS_CHARGEABLE", "N");
				mboremote.setValue("WORKTYPE", "CM");
				mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
				mboremote.setValue("HAS_FW_WO", "N", 11L);
				mboremote.setValue("ENV_COND", "OTHERS");
				mboremote.setValue("STATUS", "APPR", 11L);
				wonum = mboremote.getString("WONUM");
				mbosetremote.save();
				logger.info("(GLIDEAlarmOpen) addworkorder - End Parent ; WO Creation ; " + new java.util.Date());

				/*
				 * Create Task Work Order
				 */
				logger.info("(GLIDEAlarmOpen) addworkorder - Start Task ; WO Creation ; " + new java.util.Date());
				int taskid = 10;
				mboremote = (WORemote) mbosetremote.add();
				mboremote.setValue("wo2", "GLWO", 11L);
				mboremote.setValue("EQPT_TYP", eqpt_typ);
				mboremote.setValue("PARENT", wonum);
				mboremote.setValue("TASKID", taskid, 11L);
				// System.out.println("TASKID");
				mboremote.setValue("IsTask", true, 11L);
				mboremote.setValue("RECTIFY_STATUS", "N");
				// System.out.println("IsTask");
				mboremote.setValue("LOC_TYP", "LOCATION");
				if (Priority != 0) {
					mboremote.setValue("WOPRIORITY", Priority);
				}

				mboremote.setValue("EQNUM", EqNum);
				mboremote.setValue("REPORTEDBY", Reported_By);
				mboremote.setValue("REPT_FAILURECODE", Reported_Failure_Class); // Reported Failure Class
				mboremote.setValue("REPT_PROBLEMCODE", Reported_Problem_Code); // Reported Problem Code
				mboremote.setValue("DESCRIPTION", WO_Description);
				mboremote.setValue("REPORTDATE", ReportTimeString);
				mboremote.setValue("TASKID_LONGDESCRIPTION", Remarks);
				mboremote.setValue("FAULT_DETECT_DT", AlarmStartTimeString);
				mboremote.setValue("ALARM_ID", Alarm_ID);
				mboremote.setValue("REPT_NAM", Caller_Name);
				mboremote.setValue("REPT_DT", CallerTimeString);
				mboremote.setValue("REPT_CNTCT_NUM", Caller_Contact_No);
				mboremote.setValue("REPT_TYPE", ReptType);
				mboremote.setValue("CSO_NAME", CSO_Name);
				mboremote.setValue("IS_CHARGEABLE", "N");
				mboremote.setValue("WORKTYPE", "CM");
				mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
				mboremote.setValue("HAS_FW_WO", "N", 11L);
				mboremote.setValue("ENV_COND", "OTHERS");
				mboremote.setValue("STATUS", "APPR", 11L);

				mbosetremote.save();
				logger.info("(GLIDEAlarmOpen) addworkorder - End Task ; WO Creation ; " + new java.util.Date());

				logger.info("(GLIDEAlarmOpen) addworkorder - Start route ; WO Routing ; " + new java.util.Date());
				mbosetremote.setWhere("wonum='" + wonum + "'");
				mboremote = (WORemote) mbosetremote.getMbo(0);
				mboremote.initiateWorkflow("");
				mbosetremote.save();
				logger.info("(GLIDEAlarmOpen) addworkorder - End route ; WO Routing ; " + new java.util.Date());
			}

			/*
			 * Output the Work ORder ID to file.
			 */
			logger.info("(GLIDEalarmOpenLoop) addworkorder - Date/Time Creation : " + new java.util.Date());
			logger.info("(GLIDEalarmOpenLoop) addworkorder - Work Order ID: " + wonum);

			return true;

		} catch (MXSystemException mxse) {
			logger.error("(GLIDEalarmOpenLoop) addworkorder - MXSystemException : ", mxse);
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
				+ "WHERE VARTYPE ='" + vartype + "' AND VARNAME='" + varname + "' AND VARSITEID='GLIDE'");
		ResultSet rset9 = pstmt9.executeQuery();

		if (rset9.next()) {
			varumhname = rset9.getString(1);
		}
		rset9.close();
		pstmt9.close();

		return varumhname;
	}
}// end GLIDEalarmOpenLoop class
