
/*
 * Filename: AlarmOpenLoop.java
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

public class AlarmOpenLoop extends Thread {
	/*
	 * This is a forever loop function to check for any Work Order to be created
	 * for TrafficScan, FCT and J-Eyes alarm.
	 * 
	 * @Author Thien Thau Huang
	 * 
	 * @Date Created 15 Sep 2005
	 * 
	 * @Delivery Tag $Name: RD119_MAX_03_21 $
	 * 
	 * @CVS $Revision: 1.4 $
	 * 
	 * @Date Modified $Date: 2007/01/03 06:32:25 $
	 * 
	 * @Modify By $Author: thauhuang $
	 * 
	 * @Revision History $Log: AlarmOpenLoop.java,v $
	 * 
	 * @Revision History Revision 1.1 2012/05/04 15:37:00 suharman
	 * 
	 * @Revision History Modified for GMP enhancements
	 * 
	 * @Revision History
	 * 
	 * @Revision History Revision 1.4 2007/01/03 06:32:25 thauhuang
	 * 
	 * @Revision History athau20070103 : ECR_TS_002
	 * 
	 * @Revision History Add condition WOSTATUS != JOBDONE to duplication check
	 * 
	 * @Revision History
	 * 
	 * @Revision History Revision 1.3 2006/03/23 07:49:45 thauhuang
	 * 
	 * @Revision History athau20060323 : check is the all the variable with type
	 * date/time if null or empty string, wil
	 * be ignore from being parsed from string to date/time format
	 * 
	 * @Revision History
	 * 
	 * @Revision History Revision 1.2 2006/03/08 07:32:49 thauhuang
	 * 
	 * @Revision History athau20060308 : set all the null value to empty string
	 * and modified all the datetime string
	 * format to date format
	 * 
	 * @Revision History
	 * 
	 * @Revision History Revision 1.1 2005/09/21 08:05:52 thauhuang
	 * 
	 * @Revision History athau20050921 : add new class for phase 2. process
	 * alarm open
	 * 
	 * @Revision History
	 */
	private static int AlarmOpenSeqNo;

	private static Connection connection = null;
	private static String serverName = new String();
	private static String portNumber = new String();
	private static String sid = new String();
	private static String DBusername = new String();
	// String DBpassword=new String();
	private static String encDbPassword = new String();
	private static String decDbPassword = new String();
	// private static String dirLog = new String();

	private static String Host = new String();
	private static String username = new String();
	private static String encPassword = new String();
	private static String decPassword = new String();

	private static String alarmOpenDuplicateHours = new String();
	private static String alarmOpenDuplicateHoursSGT = new String();
	private static ArrayList autoAlarmsImmediateCreateWO = new ArrayList();

	private static String sleepTime = "1000";

	// Log4J Logger
	private static final Logger logger = Logger.getLogger(AlarmOpenLoop.class);

	public static void AlarmOpen() {
		String Site = new String();
		String eqpt_typ = new String();
		String location = new String();
		int priority = 0;
		boolean disabled = false;
		String loc_typ = new String();

		String ReptType = new String();
		String wo2 = new String();

		GetPropertyFile();

		try {
			boolean addWO = false;
			/*
			 * Load the JDBC driver
			 */
			final String driverName = "oracle.jdbc.driver.OracleDriver";
			Class.forName(driverName);

			/*
			 * Create a connection to the ALARMOPEN_TEMP_T table
			 */

			final String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
			connection = DriverManager.getConnection(url, DBusername, decDbPassword);
			Statement statement = connection.createStatement();

			/*
			 * Alter session for inserting into Date column type in the database
			 */
			String SQLstatement = "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
			statement.executeUpdate(SQLstatement);

			/*
			 * Get System Date/Time
			 */
			PreparedStatement pstmt = connection
			        .prepareStatement("SELECT TO_CHAR(sysdate,'YYYY-MM-DD HH24:MI:SS') FROM DUAL");
			ResultSet rset1 = pstmt.executeQuery();

			String datetime = "";
			if (rset1.next()) {
				datetime = rset1.getString(1);
			}
			if (pstmt != null)
				pstmt.close();
			if (rset1 != null)
				rset1.close();

			final SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

			logger.debug("(AlarmOpenLoop) Start fetch from database ; " + new java.util.Date());

			pstmt = connection.prepareStatement(
			        "SELECT * " + "FROM ITPT_ALARMOPEN_TEMP_T WHERE PROCESSEDOK='false' ORDER BY LOGDATETIME");

			ResultSet rset3 = pstmt.executeQuery();

			while (rset3.next()) {
				disabled = false;
				AlarmOpenSeqNo = rset3.getInt(19);
				final String originStr = rset3.getString(8);
				String Asset_Code = rset3.getString(2).toUpperCase();
				final int woPriority = rset3.getInt(12);

				/*
				 * Get SITEID for each Equipment
				 */
				String sql1 = "SELECT SITEID, EQPT_TYP, LOCATION, PRIORITY, DISABLED FROM MAXIMO.EQUIPMENT WHERE EQNUM ='"
				        + Asset_Code + "'";
				if (originStr != null && originStr.trim().length() > 0 && Integer.parseInt(originStr) >= 7
				        && Integer.parseInt(originStr) <= 14) {
					int origin = Integer.parseInt(originStr);
					if (origin == 7 || origin == 8) {
						sql1 = sql1 + " AND SITEID = 'EA'";
					}
					else if (origin == 9 || origin == 10) {
						sql1 = sql1 + " AND SITEID = 'PGS'";
					}
					else if (origin == 13 || origin == 14) { // TODO: Please
					                                         // confirm
						sql1 = sql1 + " AND SITEID = 'TCS'";
					}
					else if (origin == 12) {
						sql1 = sql1 + " AND SITEID = 'RCS'";
					}
					else {
						sql1 = sql1 + " AND SITEID = 'ITPT'";
					}
				}

				PreparedStatement pstmt7 = connection.prepareStatement(sql1);
				ResultSet rset7 = pstmt7.executeQuery();

				if (rset7.next()) {
					Site = rset7.getString(1);
					eqpt_typ = rset7.getString(2);
					location = rset7.getString(3);

					// Check for equipment priority
					final String eqptPriority = rset7.getString(4);
					if (eqptPriority != null) {
						priority = Integer.parseInt(eqptPriority);
					}
					else {
						priority = woPriority;
					}

					disabled = "Y".equalsIgnoreCase(rset7.getString(5));
				}
				logger.info("(AlarmOpenLoop) AssetCode=" + Asset_Code + ", location=" + location + ", priority="
				        + priority + ", disabled=" + disabled);

				if (rset7 != null) {
					rset7.close();
				}
				if (pstmt7 != null) {
					pstmt7.close();
				}

				// Check for CRAC equipment and override the existing infos
				if ("CRAC".equalsIgnoreCase(eqpt_typ)) {
					final String sql2 = "SELECT SITEID, EQNUM, LOCATION, PRIORITY, DISABLED FROM MAXIMO.EQUIPMENT WHERE SITEID='CTE' AND EQNUM LIKE '%"
					        + Asset_Code + "%'";
					final PreparedStatement pstmt8 = connection.prepareStatement(sql2);
					final ResultSet rset8 = pstmt8.executeQuery();

					if (rset8.next()) {
						Site = rset8.getString(1);
						// override the eqnum
						Asset_Code = rset8.getString(2);
						location = rset8.getString(3);

						// Check for equipment priority
						final String eqptPriority = rset8.getString(4);
						if (eqptPriority != null) {
							priority = Integer.parseInt(eqptPriority);
						}
						else {
							priority = woPriority;
						}

						disabled = "Y".equalsIgnoreCase(rset8.getString(5));
					}

					logger.info("(AlarmOpenLoop) CRAC AssetCode=" + Asset_Code + ", location=" + location
					        + ", priority=" + priority + ", disabled=" + disabled);

					if (rset8 != null) {
						rset8.close();
					}
					if (pstmt8 != null) {
						pstmt8.close();
					}
				}
				// End of CRAC equipment

				// Technical alarms received for disabled equipment shall be
				// ignored by UMH
				if (disabled) {
					logger.info("(AlarmOpenLoop) AssetCode=" + Asset_Code
					        + " is disabled thus skip the creation of workorder.");

					String sqlUpdate = "UPDATE ITPT_ALARMOPEN_TEMP_T SET PROCESSEDOK='skip' WHERE ALARMSEQ ='"
					        + AlarmOpenSeqNo + "'";

					Statement stmt = connection.createStatement();
					stmt.execute(sqlUpdate);
					stmt.close();

					continue;
				}

				String Reported_Failure_Class = rset3.getString(4);
				if (!checkNullValue(Reported_Failure_Class)) {
					Reported_Failure_Class = Reported_Failure_Class.toUpperCase();
				}

				PreparedStatement pstmt6 = connection
				        .prepareStatement("SELECT FAILURELIST " + "FROM MAXIMO.FAILURELIST WHERE FAILURECODE='"
				                + Reported_Failure_Class + "' AND PARENT IS NULL AND SITEID='" + Site + "'");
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

					pstmt6 = connection.prepareStatement(
					        "SELECT FAILURECODE " + "FROM MAXIMO.FAILURELIST " + "WHERE PARENT ='" + FailureList
					                + "' AND FC_TO_ITPT='" + Reported_Problem_Code + "' AND SITEID='" + Site + "'");
					rset6 = pstmt6.executeQuery();

					if (rset6.next()) {
						RptProblemCodeUMH = rset6.getString(1);
					}
					else {
						logger.warn("(AlarmOpenLoop) Problem code " + Reported_Problem_Code + " couldn't be found.");
					}
				}

				if (rset6 != null)
					rset6.close();
				if (pstmt6 != null)
					pstmt6.close();

				final String Alarm_ID = rset3.getString(5);
				final String WO_Description = rset3.getString(6);
				String Reported_By = rset3.getString(7);
				if (!checkNullValue(Reported_By)) {
					Reported_By = Reported_By.toUpperCase();
				}
				else {
					Reported_By = "";
				}

				final short Origin = rset3.getShort(8);

				ReptType = LookUpVar("ORIGIN", Short.toString(Origin));

				final String Confirm_Flag = rset3.getString(9);

				final long ReportTime = sdf1.parse(rset3.getString(10)).getTime();
				String ReportTimeString = formatDateTime(ReportTime, sdf1);

				final long AlarmStartTime = sdf1.parse(rset3.getString(11)).getTime();
				String AlarmStartTimeString = formatDateTime(AlarmStartTime, sdf1);

				short Priority = rset3.getShort(12);
				String Remarks = rset3.getString(14);
				String Caller_Name = rset3.getString(15);
				if (!checkNullValue(Caller_Name)) {
					Caller_Name = Caller_Name.toUpperCase();
				}
				else {
					Caller_Name = "";
				}

				final String CallerTimeDBS = rset3.getString(17);
				String CallerTimeString = new String();
				if (CallerTimeDBS != null && !CallerTimeDBS.equalsIgnoreCase("null")) {
					long CallerTime = sdf1.parse(CallerTimeDBS).getTime();
					CallerTimeString = formatDateTime(CallerTime, sdf1);
				}

				final String Caller_Contact_No = rset3.getString(16);
				String CSO_Name = rset3.getString(18);
				if (!checkNullValue(CSO_Name)) {
					CSO_Name = CSO_Name.toUpperCase();
				}
				else {
					CSO_Name = "";
				}

				wo2 = LookUpVar("WO2", Site);

				boolean dupFlag = false;
				boolean forcedCreateWO = false;

				if ("true".equalsIgnoreCase(Confirm_Flag)) {
					forcedCreateWO = true;
				}

				if ("TCS".equalsIgnoreCase(Site)) {
					forcedCreateWO = true;
				}
				else {
					for (Iterator itr = autoAlarmsImmediateCreateWO.iterator(); itr.hasNext();) {
						String alarmSiteId = null;
						String alarmFailureCode = null;
						String assetId = null;

						final String autoAlarm = (String) itr.next();
						final StringTokenizer st = new StringTokenizer(autoAlarm, ":");
						if (st.hasMoreElements()) {
							alarmSiteId = (String) st.nextElement();

							if (st.hasMoreElements()) {
								alarmFailureCode = (String) st.nextElement();

								if (st.hasMoreElements()) {
									assetId = (String) st.nextElement();
								}
							}
						}

						System.out.println("alarmSiteId [" + alarmSiteId + "] alarmFailureCode[" + alarmFailureCode
						        + "] assetID[" + assetId + "].");
						logger.debug("alarmSiteId [" + alarmSiteId + "] alarmFailureCode[" + alarmFailureCode
						        + "] assetID[" + assetId + "].");
						if (alarmSiteId != null && alarmFailureCode != null && assetId != null
						        && alarmSiteId.equalsIgnoreCase(Site)
						        && alarmFailureCode.equalsIgnoreCase(Reported_Failure_Class)
						        && assetId.equalsIgnoreCase(Asset_Code)) {
							forcedCreateWO = true;
						}
					}
				}

				logger.debug("Forced created workorder=" + forcedCreateWO);
				if (forcedCreateWO) {
					/*
					 * Create Work Order
					 */

					boolean retrybool = false;
					int retry = 0;
					while (!retrybool && retry < 2) {
						logger.debug("(AlarmOpenLoop) retry = " + retry);

						final MXSession session = MXSession.getSession();
						try {
							addWO = addworkorder(Asset_Code, Reported_Failure_Class, RptProblemCodeUMH, Alarm_ID,
							        WO_Description, Reported_By, Origin, ReportTimeString, AlarmStartTimeString,
							        Priority, Remarks, Caller_Name, CallerTimeString, Caller_Contact_No, CSO_Name, Site,
							        eqpt_typ, location, loc_typ, AlarmOpenSeqNo, session, ReptType, wo2);

							retrybool = true;
						}
						catch (MXApplicationException mxe) {
							logger.error("(AlarmOpenLoop) add Workorder MXApplicationException :", mxe);
							retry++;
						}

						if (retry > 1) {
							addWO = false;
						}

						session.disconnect();

						if (!retrybool && retry < 2) {
							try {
								Thread.sleep(3000);
							}
							catch (InterruptedException ie) {
								logger.error("(AlarmOpenLoop) InterruptedException : ", ie);
							}
						}
					}
				}
				else if ("false".equalsIgnoreCase(Confirm_Flag)) {
					/*
					 * Check for duplication Condition for duplication check :
					 * Same Asset_Code, Reported_Failure_Class
					 * and Status not in WAPPR, COMP,CLOSE,CAN Set dupFlag to
					 * true/false
					 */
					String sql = "";
					if ("TSCAN".equalsIgnoreCase(
					        Site) /* || "TCS".equalsIgnoreCase(Site) */) {
						sql = "SELECT W1.WONUM, W1.FAULT_DETECT_DT FROM MAXIMO.WORKORDER W1 WHERE W1.EQNUM LIKE '"
						        + Asset_Code + "' AND W1.PARENT IS NOT NULL AND W1.REPT_FAILURECODE LIKE '"
						        + Reported_Failure_Class + "' AND W1.WORKTYPE = 'CM' AND W1.SITEID = '" + Site
						        + "' AND W1.STATUS NOT IN ('WAPPR','COMP','CLOSE','CAN','JOBDONE') "
						        + "AND W1.FAULT_DETECT_DT = ( " + "  SELECT MAX(FAULT_DETECT_DT) FROM MAXIMO.WORKORDER "
						        + "  WHERE WORKTYPE = W1.WORKTYPE  AND SITEID = W1.SITEID  "
						        + "  AND REPT_FAILURECODE = W1.REPT_FAILURECODE AND STATUS = W1.STATUS ) ";
					}
					else {
						sql = "SELECT WONUM, FAULT_DETECT_DT FROM MAXIMO.WORKORDER WHERE EQNUM LIKE '" + Asset_Code
						        + "' AND " + "PARENT IS NOT NULL AND REPT_FAILURECODE LIKE '" + Reported_Failure_Class
						        + "' AND WORKTYPE = 'CM' AND SITEID = '" + Site + "' AND "
						        + "STATUS NOT IN ('WAPPR','COMP','CLOSE','CAN')";
					}

					pstmt = connection.prepareStatement(sql);

					ResultSet rset = pstmt.executeQuery();
					dupFlag = rset.next();

					if (dupFlag) {
						if ("TSCAN".equalsIgnoreCase(Site)) {
							String faultDetectDateStr = rset.getString(2);
							if (faultDetectDateStr != null && faultDetectDateStr.trim().length() > 0) {
								final long faultDetectDate = sdf1.parse(faultDetectDateStr).getTime();
								double duplicateHours = 3.0;
								if (alarmOpenDuplicateHours != null && alarmOpenDuplicateHours.trim().length() > 0) {
									duplicateHours = Double.parseDouble(alarmOpenDuplicateHours) * 1.0;
								}
								final double diffHours = (AlarmStartTime - faultDetectDate) / (60.0 * 60.0 * 1000.0);
								logger.debug("diffHours = " + diffHours);
								if (diffHours <= duplicateHours) {
									logger.info("(AlarmOpenLoop) Alarm is duplicated and is within "
									        + new Double(duplicateHours).intValue() + " hours.");
								}
								else {
									logger.info("(AlarmOpenLoop) Alarm is duplicated and is more than "
									        + new Double(duplicateHours).intValue() + " hours.");
									dupFlag = false;
								}
							}
						}
						else if ("SGT".equalsIgnoreCase(Site)) {
							String faultDetectDateStr = rset.getString(2);
							if (faultDetectDateStr != null && faultDetectDateStr.trim().length() > 0) {
								final long faultDetectDate = sdf1.parse(faultDetectDateStr).getTime();
								double duplicateHours = 24.0;
								if (alarmOpenDuplicateHoursSGT != null
								        && alarmOpenDuplicateHoursSGT.trim().length() > 0) {
									duplicateHours = Double.parseDouble(alarmOpenDuplicateHoursSGT) * 1.0;
								}
								final double diffHours = (AlarmStartTime - faultDetectDate) / (60.0 * 60.0 * 1000.0);
								logger.debug("diffHours = " + diffHours);
								if (diffHours <= duplicateHours) {
									logger.info("(AlarmOpenLoop) SGT Alarm is duplicated and is within "
									        + new Double(duplicateHours).intValue() + " hours.");
								}
								else {
									logger.info("(AlarmOpenLoop) SGT Alarm is duplicated and is more than "
									        + new Double(duplicateHours).intValue() + " hours.");
									dupFlag = false;
								}
							}
						} /*
						   * else if ("TCS".equalsIgnoreCase(Site)) {
						   * String sql2 =
						   * "SELECT DWNTIME FROM MAXIMO.WORKPRIORITY WHERE SITEID='"
						   * + Site
						   * + "' AND PRIORITY = " + priority;
						   * PreparedStatement pstmt2 =
						   * connection.prepareStatement(sql2);
						   * ResultSet rset2 = pstmt2.executeQuery();
						   * double downTime = 0.0d;
						   * if (rset2.next()) {
						   * downTime = rset2.getDouble(1);
						   * }
						   * String faultDetectDateStr = rset.getString(2);
						   * if (faultDetectDateStr != null &&
						   * faultDetectDateStr.trim().length() > 0) {
						   * long faultDetectDate =
						   * sdf1.parse(faultDetectDateStr).getTime();
						   * double diffHours = (AlarmStartTime -
						   * faultDetectDate) / (60.0 * 60.0 * 1000.0);
						   * logger.debug("diffHours = " + diffHours);
						   * if (diffHours <= downTime) {
						   * logger.
						   * info("(AlarmOpenLoop) TCS Alarm is duplicated and is within "
						   * + downTime
						   * + " hours.");
						   * } else {
						   * logger.
						   * info("(AlarmOpenLoop) TCS Alarm is duplicated and is more than "
						   * + downTime
						   * + " hours.");
						   * dupFlag = false;
						   * }
						   * }
						   * if (rset2 != null)
						   * rset2.close();
						   * if (pstmt2 != null)
						   * pstmt2.close();
						   * }
						   */
					}

					if (rset != null) {
						rset.close();
					}
					if (pstmt != null) {
						pstmt.close();
					}

					if (dupFlag == true) {
						/*
						 * There is a need to re-execute the query as the
						 * rset.next() pointer has move to second row of
						 * the result each the rset.next() is called. Thus, when
						 * there is another rset.next() is called,
						 * it would return the second row of the result. If only
						 * one result in the resultset, an
						 * exception will be raised which is ResultSet
						 * exhausted.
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
						 * Similarly, when retrieving the result of each row,
						 * the query will be re-executed.
						 */
						pstmt = connection.prepareStatement(sql);
						rset = pstmt.executeQuery();
						logger.debug("(AlarmOpenLoop) dupFlag =" + dupFlag);
						int i = 0;
						final String[] WOlist = new String[arraysize];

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
						final Connection conn = DriverManager.getConnection(url, DBusername, decDbPassword);
						conn.setAutoCommit(false);
						final Statement stmt = conn.createStatement();
						SQLstatement = "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
						stmt.executeUpdate(SQLstatement);

						while (rset.next()) {
							WOlist[i] = rset.getString(1);

							if ("TSCAN".equalsIgnoreCase(
							        Site) /* || "TCS".equalsIgnoreCase(Site) */) {
								logger.info("(AlarmOpenLoop) " + Site + " DUPLICATE ALARM LIST:" + WOlist[i]);
								logger.info("(AlarmOpenLoop) Asset_Code:" + Asset_Code);
								logger.info("(AlarmOpenLoop) Reported_Failure_Class:" + Reported_Failure_Class);
								logger.info("(AlarmOpenLoop) Reported_Problem_Code:" + Reported_Problem_Code);
								logger.info("(AlarmOpenLoop) Alarm_ID:" + Alarm_ID);
							}
							else {
								logger.info("(AlarmOpenLoop) Not TSCAN DUPLICATE ALARM LIST:" + WOlist[i]);
								logger.info("(AlarmOpenLoop) Asset_Code:" + Asset_Code);
								logger.info("(AlarmOpenLoop) Reported_Failure_Class:" + Reported_Failure_Class);
								logger.info("(AlarmOpenLoop) Reported_Problem_Code:" + Reported_Problem_Code);
								logger.info("(AlarmOpenLoop) Alarm_ID:" + Alarm_ID);

								SQLstatement = "INSERT INTO UMH_DUP_ALARM_LIST_TEMP_T VALUES('" + datetime + "','"
								        + Asset_Code + "','" + Reported_Problem_Code + "','" + Reported_Failure_Class
								        + "','" + Alarm_ID + "','" + WO_Description + "','" + Reported_By + "','"
								        + Origin + "','" + Confirm_Flag + "','" + ReportTimeString + "','"
								        + AlarmStartTimeString + "','" + Priority + "','" + Remarks + "','"
								        + Caller_Name + "','" + Caller_Contact_No + "','" + CallerTimeString + "','"
								        + CSO_Name + "','" + WOlist[i] + "','false','" + seqNo + "')";
								stmt.executeUpdate(SQLstatement);
							}

							i++;
						}

						rset.close();
						pstmt.close();
						conn.commit();
						stmt.close();
						conn.close();
						addWO = true;
					}
					else if (dupFlag == false) {
						/*
						 * Call MAXIMO application class
						 */
						boolean retrybool = false;
						int retry = 0;
						while (!retrybool && retry < 2) {
							final MXSession session = MXSession.getSession();
							try {
								addWO = addworkorder(Asset_Code, Reported_Failure_Class, RptProblemCodeUMH, Alarm_ID,
								        WO_Description, Reported_By, Origin, ReportTimeString, AlarmStartTimeString,
								        Priority, Remarks, Caller_Name, CallerTimeString, Caller_Contact_No, CSO_Name,
								        Site, eqpt_typ, location, loc_typ, AlarmOpenSeqNo, session, ReptType, wo2);

								retrybool = true;
							}
							catch (MXApplicationException mxe) {
								logger.error("(AlarmOpenLoop) add Workorder MXApplicationException :", mxe);
								retry++;
							}

							if (retry > 1) {
								addWO = false;
							}

							session.disconnect();
							if (!retrybool && retry < 2) {
								try {
									Thread.sleep(3000);
								}
								catch (InterruptedException ie) {
									logger.error("(AlarmOpenLoop) InterruptedException :", ie);
								}
							}
						}
					}

					rset.close();
					pstmt.close();
				}

				if (addWO) {
					SQLstatement = "UPDATE ITPT_ALARMOPEN_TEMP_T SET " + "PROCESSEDOK='true' WHERE ALARMSEQ ='"
					        + AlarmOpenSeqNo + "'";
					statement.execute(SQLstatement);
				}
				else if (!addWO) {
					SQLstatement = "UPDATE ITPT_ALARMOPEN_TEMP_T SET " + "PROCESSEDOK='excep' WHERE ALARMSEQ ='"
					        + AlarmOpenSeqNo + "'";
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
		}
		catch (Exception e) {
			try {
				logger.error("(AlarmOpenLoop) Exception : ", e);
				logger.error("(AlarmOpenLoop) Alarm Open Seq Num :" + AlarmOpenSeqNo);

				final String SQLstatement = "UPDATE ITPT_ALARMOPEN_TEMP_T SET PROCESSEDOK='error' WHERE ALARMSEQ ='"
				        + AlarmOpenSeqNo + "'";

				if (connection == null || connection.isClosed()) {
					connection = null;

					final String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
					connection = DriverManager.getConnection(url, DBusername, decDbPassword);
				}

				final Statement statement = connection.createStatement();
				statement.execute(SQLstatement);
				statement.close();

				if (connection != null) {
					connection.close();
				}
			}
			catch (SQLException sqle) {
				logger.error("(AlarmOpenLoop) SQLException : ", sqle);
			}// end catch (IOException ioe)
		}
		finally {
			System.gc();
		}
		// }// end while(true) loop

	}// end public AlarmOpen()

	public static boolean addworkorder(String Asset_Code, String Reported_Failure_Class, String Reported_Problem_Code,
	        String Alarm_ID, String WO_Description, String Reported_By, short Origin, String ReportTimeString,
	        String AlarmStartTimeString, short Priority, String Remarks, String Caller_Name, String CallerTimeString,
	        String Caller_Contact_No, String CSO_Name, String Site, String eqptTyp, String location, String loc_typ,
	        int EMSeqNo, MXSession session, String ReptType, String wo2) throws Exception {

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
			logger.info("(AlarmOpenLoop) Start Parent ; WO Creation ; " + new java.util.Date());
			boolean getMBO = false;
			int retryGetMBO = 0;
			WOSetRemote mbosetremote = null;
			WORemote mboremote = null;

			while (!getMBO) {
				try {
					mbosetremote = (WOSetRemote) session.getMboSet("WORKORDER");
					mboremote = (WORemote) mbosetremote.addAtEnd();
					logger.info("Mbo add..");
					getMBO = true;
				}
				catch (Exception e) {
					logger.error("(AlarmOpenLoop) Exception upon MBO add : ", e);
					retryGetMBO++;
					if (retryGetMBO >= 5) {
						getMBO = true;
					}
					session.disconnect();
					try {
						Thread.sleep(5000);
						session.connect();
					}
					catch (InterruptedException ie) {
						logger.error("(AlarmOpenLoop) InterruptedException : ", ie);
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

			if (Reported_Failure_Class != null && Reported_Failure_Class.indexOf("GMP") != -1) {
				mboremote.setValue("WO9", "TSTWO");
				mboremote.setValue("WOJP1", "TSTWO");
				mboremote.setValue("LOC_TYP", "JUNCTION");
				mboremote.setValue("LOCATION", location);
				mboremote.setValue("FAILURECODE", Reported_Failure_Class);
			}

			mboremote.setValue("wo2", wo2, 11L);
			mboremote.setValue("EQPT_TYP", eqptTyp);
			mboremote.setValue("EQNUM", Asset_Code);
			logger.debug("Priority " + Priority);
			if (Priority != 0) {
				mboremote.setValue("WOPRIORITY", Priority);
				logger.debug("Priority mboremote.setValue(WOPRIORITY,Priority);" + Priority);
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
			logger.debug("REPT_TYPE " + ReptType);
			mboremote.setValue("REPT_TYPE", ReptType);
			logger.debug("CSO_NAME " + CSO_Name);
			mboremote.setValue("CSO_NAME", CSO_Name);
			mboremote.setValue("WORKTYPE", "CM");
			mboremote.setValue("RECTIFY_STATUS", "N");
			mboremote.setValue("IS_CHARGEABLE", "N");
			// mboremote.setValue("ENV_COND","OTHERS", 11L);
			mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
			mboremote.setValue("HAS_FW_WO", "N", 11L);
			wonum = mboremote.getString("WONUM");

			mbosetremote.save();
			logger.info("(AlarmOpen) End Parent ; WO Creation [" + wonum + "]; " + new java.util.Date());

			/*
			 * Create Task Work Order
			 */
			logger.info("(AlarmOpen) Start Task ; WO Creation ; " + new java.util.Date());
			int taskid = 10;
			mboremote = (WORemote) mbosetremote.addAtEnd();

			if (Reported_Failure_Class != null && Reported_Failure_Class.indexOf("GMP") != -1) {
				mboremote.setValue("WO9", "TSTWO");
				mboremote.setValue("WOJP1", "TSTWO");
				mboremote.setValue("LOC_TYP", "JUNCTION");
				mboremote.setValue("LOCATION", location);
				mboremote.setValue("FAILURECODE", Reported_Failure_Class);
			}

			mboremote.setValue("wo2", wo2, 11L);
			mboremote.setValue("ISTASK", true, 11L);
			mboremote.setValue("TASKID", taskid, 11L);
			mboremote.setValue("PARENT", wonum, 11L);
			// mboremote.setValue("ENV_COND","OTHERS", 11L);
			mboremote.setValue("EQPT_TYP", eqptTyp);
			mboremote.setValue("EQNUM", Asset_Code);
			mboremote.setValue("REPT_FAILURECODE", Reported_Failure_Class);
			mboremote.setValue("REPT_PROBLEMCODE", Reported_Problem_Code);
			if (Priority != 0) {
				mboremote.setValue("WOPRIORITY", Priority);
				logger.debug("TASK Priority = " + Priority);
			}
			logger.debug("TASK Priority " + Priority);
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
			// mboremote.setValue("STATUS", "APPR", 11L);
			logger.debug("Before Save Set ");
			mbosetremote.save();

			mbosetremote = (WOSetRemote) session.getMboSet("WORKORDER");
			mbosetremote.setWhere("wonum='" + wonum + "'");
			mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.setValue("WOJP1", "N", 11L);
			mbosetremote.save();

			mbosetremote = (WOSetRemote) session.getMboSet("WORKORDER");
			mbosetremote.setWhere("wonum='" + wonum + "'");
			mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.changeStatus("APPR", session.getDate(), "AUTO APPR");
			mbosetremote.save();

			/*
			 * Initiate Workflow
			 */
			logger.debug("(AlarmOpen) End Task ; WO Creation ; " + new java.util.Date());
			logger.debug("(AlarmOpen) Start route ; WO Routing ; " + new java.util.Date());
			mbosetremote = (WOSetRemote) session.getMboSet("WORKORDER");
			mbosetremote.setWhere("wonum='" + wonum + "'");
			mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.initiateWorkflow("AUTO ROUTE");
			mbosetremote.save();
			logger.debug("(AlarmOpen) End route ; WO Routing ; " + new java.util.Date());

			logger.info("Date/Time Creation :" + new java.util.Date());
			logger.info("Work Order ID:" + wonum);

			return true;
		}
		catch (MXSystemException mxse) {
			mxse.printStackTrace();
			logger.error("(AlarmOpen) MXSystemException ", mxse);
			return false;
		}
	}

	private static final String LookUpVar(final String vartype, final String varname) throws Exception {
		String varumhname = new String();

		final PreparedStatement pstmt9 = connection.prepareStatement("SELECT VARUMHNAME "
		        + "FROM UMHINTERFACE.INT_LOOKUP " + "WHERE VARTYPE ='" + vartype + "' AND VARNAME='" + varname + "'");
		final ResultSet rset9 = pstmt9.executeQuery();

		if (rset9.next()) {
			varumhname = rset9.getString(1);
		}
		rset9.close();
		pstmt9.close();

		return varumhname;
	}

	public static void GetPropertyFile() {
		try {
			System.out.println("GetProperties");
			/*
			 * Get the time interval of each message from properties file in
			 * umh.properties
			 */
			final Properties pt = new Properties();
			final InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
			Host = pt.getProperty("PTY_INT_HOST");
			username = pt.getProperty("PTY_INT_USERNAME");
			// password = pt.getProperty("PTY_INT_LOGIN");
			encPassword = pt.getProperty("PTY_ENCMAXIMOLOGIN");
			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
			sleepTime = pt.getProperty("PTY_SLEEP_TIME");
			serverName = pt.getProperty("PTY_DBSERVERNAME");
			portNumber = pt.getProperty("PTY_DBPORTNUMBER");
			sid = pt.getProperty("PTY_DBSID");
			DBusername = pt.getProperty("PTY_DBUSERNAME");

			encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");
			if (encDbPassword != null) {
				dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
				decDbPassword = new String(dec, "UTF8");
			}

			alarmOpenDuplicateHours = pt.getProperty("PTY_UMH_ALARMOPEN_DUPLICATE_HOURS");
			alarmOpenDuplicateHoursSGT = pt.getProperty("PTY_UMH_ALARMOPEN_DUPLICATE_HOURS_SGT");

			final String autoAlarmList = pt.getProperty("PTY_UMH_AUTO_ALARMOPEN_LIST");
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
		}
		catch (IOException ioe) {
			logger.error("(AlarmOpenLoop) IO Exception :", ioe);
		}
	}

	private static boolean checkNullValue(String str) {
		if (str == null || "".equalsIgnoreCase(str) || "null".equalsIgnoreCase(str)) {
			return true;
		}

		return false;
	}

	/**
	 * Format date with specific pattern
	 */
	private static String formatDateTime(long datetime, SimpleDateFormat sdf1) throws Exception {
		java.util.Date ReportTimeD = new java.util.Date(datetime);
		String ReportTimeString = sdf1.format(ReportTimeD);

		return ReportTimeString;
	}

}// end AlarmOpenLoop class
