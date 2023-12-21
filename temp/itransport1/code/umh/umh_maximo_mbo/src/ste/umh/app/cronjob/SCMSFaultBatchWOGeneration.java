package ste.umh.app.cronjob;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang.StringUtils;
import org.apache.regexp.RE;

import psdi.app.location.LocationRemote;
import psdi.app.location.LocationSetRemote;
import psdi.app.workorder.WORemote;
import psdi.app.workorder.WOSetRemote;
import psdi.util.MXSession;

/**
 * This class is used to create the workorder in MAXIMO application
 * 
 * @author Suharman.Djaja
 * 
 */
public class SCMSFaultBatchWOGeneration {
	private static String serverName = "";
	private static String portNumber = "";
	private static String sid = "";
	private static String DBusername = "";
	private static String encDbPassword = "";
	private static String decDbPassword = "";

	private static String host = "";
	private static String username = "";
	private static String encPassword = "";
	private static String decPassword = "";

	private static String dirLog = "";

	private static String ptyLFGTE8HrsDate = "";
	private static String ptyLFGTE8HrsStartDay = "";
	private static String ptyLFGTE8HrsEndDay = "";

	private static String ptyLFLT8HrsDate = "";
	private static String ptyLFLT8HrsStartDay = "";
	private static String ptyLFLT8HrsEndDay = "";

	private static String ptyBOFYWDDate = "";
	private static String ptyBOFYWDStartDay = "";
	private static String ptyBOFYWDEndDay = "";

	private static String ptyLFThresholdHours = "";
	private static String ptyBOFYWDThresholdOccurrence = "";

	public static void main(String[] args) {
		if (args != null && args.length > 0) {
			SCMSFaultBatchWOGeneration scmsFaultBatchWOGeneration = new SCMSFaultBatchWOGeneration();

			String maximoDir = args[0];

			if ("LF1".equalsIgnoreCase(args[1])) {
				scmsFaultBatchWOGeneration.processingLFLessThanEightHours(maximoDir);
			} else if ("LF2".equalsIgnoreCase(args[1])) {
				scmsFaultBatchWOGeneration.processingLFEightHoursOrMore(maximoDir);
			} else if ("BOFYWD".equalsIgnoreCase(args[1])) {
				scmsFaultBatchWOGeneration.processingBOFYWDFault(maximoDir);
			}
		}

		//new SCMSFaultBatchWOGeneration().processingLFEightHoursOrMore("C:\\workspace2\\umh_maximo_mbo\\config\\");
	}

	public boolean processingBOFYWDFault(String maximoDir) {
		boolean resultOK = false;
		long start = System.currentTimeMillis();
		Date currentDateTime = Calendar.getInstance().getTime();

		System.out.println("(SCMSFaultBatchWOGeneration) Entering processingBOFYWDFault ; " + currentDateTime);

		String errorHeaderMsg = "(SCMSFaultBatchWOGeneration::processingBOFYWDFault) ";

		Connection connection = null;
		Statement statement = null;
		PreparedStatement pstmt = null;
		ResultSet rs1 = null;

		GetPropertyFile(maximoDir);

		// construct start date and end date from input in the umh.properties file
		String operator1 = "";
		int numberOfDays1 = 0;
		String operator2 = "";
		int numberOfDays2 = 0;

		RE re = new RE("[:space:]*D[:space:]*([-|+])[:space:]*([:digit:]+)");
		boolean matchedStartDay = re.match(ptyBOFYWDStartDay);
		if (matchedStartDay) {
			operator1 = re.getParen(1);
			try {
				numberOfDays1 = Integer.parseInt(re.getParen(2));
			} catch (NumberFormatException e) {
				numberOfDays1 = 0;
			}
		}

		boolean matchedEndDay = re.match(ptyBOFYWDEndDay);
		if (matchedEndDay) {
			operator2 = re.getParen(1);
			try {
				numberOfDays2 = Integer.parseInt(re.getParen(2));
			} catch (NumberFormatException e) {
				numberOfDays2 = 0;
			}
		}

		String processingDate = !StringUtils.isEmpty(ptyBOFYWDDate) ? ptyBOFYWDDate.trim() : "SYSDATE";
		String startDate = parseDate(processingDate, operator1, numberOfDays1);
		String endDate = parseDate(processingDate, operator2, numberOfDays2);

		MXSession session = MXSession.getSession();

		try {
			openMXConnection(session);

			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate = simpledateformat.format(now);
			FileWriter fileSCMS = new FileWriter(dirLog + "SCMSFaultBatchWOGeneration" + dailylogDate + ".txt", true);
			PrintWriter fileOutput = new PrintWriter(fileSCMS);

			System.out.println(errorHeaderMsg + "Processing records from startDate[" + startDate + "], endDate["
					+ endDate + "]");
			fileOutput.println(errorHeaderMsg + "Processing records from startDate[" + startDate + "], endDate["
					+ endDate + "]");

			/*
			 * Load the JDBC driver
			 */
			String driverName = "oracle.jdbc.driver.OracleDriver";
			Class.forName(driverName);

			/*
			 * Create a connection to the UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T table
			 */

			String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
			connection = DriverManager.getConnection(url, DBusername, decDbPassword);
			// connection.setAutoCommit(false);
			// connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
			statement = connection.createStatement();

			/*
			 * Alter session for inserting into Date column type in the database
			 */
			String SQLstatement = new String();
			SQLstatement = "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
			statement.executeUpdate(SQLstatement);
			statement.close();

			SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");

			String prevSource = null;
			String prevRegion = null;
			long prevSeqNo = 0;
			// Date prevFaultDateTime = null;
			// Date prevAlarmCloseDateTime = null;

			int occurrence = 1;

			/*
			 * Processing BO/FY/WD
			 * 1. if these faults (regardless of the fault type) occurred 3 times or more within 7days
			 * (ie. from Monday (0000hr) to Sunday (2359hr)), UMH shall trigger a fault report (ie. CM Work Order)
			 * 2. The number of fault report shall be limited to 1 per location per week
			 * 3. The CM WO shall be generated by UMH for weekly periods including Sat, Sun and public holidays
			 * The selection criteria is from startDate[D-7] and endDate[D-1], where D is Monday
			 * example: D=20/06/2011 -> startDate=13/06/2011, endDate=19/06/2011
			 */

			StringBuffer SQLStatement1 = new StringBuffer("SELECT * FROM UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T ");
			SQLStatement1.append("WHERE PROCESSEDOK='false' ");
			SQLStatement1.append("AND (SCMS_FAULTTYPE='BO' OR SCMS_FAULTTYPE='WD' OR SCMS_FAULTTYPE='FY') ");
			SQLStatement1.append("AND (TO_DATE(SCMS_FAULTDATE||''||SCMS_FAULTTIME, 'DD-MON-YYYY HH24:MI:SS') BETWEEN ");
			SQLStatement1.append("TO_DATE('" + startDate + " 00:00:00','DD-MON-YYYY HH24:MI:SS') AND TO_DATE('"
					+ endDate + " 23:59:59','DD-MON-YYYY HH24:MI:SS')) ");
			// SQLStatement1.append("TO_DATE(TO_CHAR(SYSDATE-7, 'DD-MON-YYYY')||' 00:00:00','DD-MON-YYYY HH24:MI:SS') AND TO_DATE(TO_CHAR(SYSDATE-1, 'DD-MON-YYYY')||' 23:59:00','DD-MON-YYYY HH24:MI:SS')) ");
			// SQLStatement1.append("TO_DATE('01-JUN-2011 00:00:00','DD-MON-YYYY HH24:MI:SS') AND TO_DATE('01-JUN-2011 23:59:59','DD-MON-YYYY HH24:MI:SS')) ");
			SQLStatement1.append("ORDER BY SCMS_REGION, SCMS_SOURCE, SCMS_FAULTDATE, SCMS_FAULTTIME");

			pstmt = connection.prepareStatement(SQLStatement1.toString());
			rs1 = pstmt.executeQuery();

			while (rs1.next() && session != null && session.isConnected()) {
				long seqNo = rs1.getLong(1);
				String faultDateStr = rs1.getString(2);
				String faultTimeStr = rs1.getString(3);
				String region = rs1.getString(4);
				String source = rs1.getString(5); // intersection number
				String faultType = rs1.getString(6);
				String status = rs1.getString(7);
				String resolvedDateStr = rs1.getString(8);
				String resolvedTimeStr = rs1.getString(9);

				Date faultDateTime = null;
				Date alarmCloseDateTime = null;

				try {
					faultDateTime = sdf.parse(faultDateStr + " " + faultTimeStr);

					if (!StringUtils.isEmpty(resolvedDateStr) && !StringUtils.isEmpty(resolvedTimeStr)) {
						alarmCloseDateTime = sdf.parse(resolvedDateStr + " " + resolvedTimeStr);
					}
				} catch (ParseException e) {
					System.out.println(errorHeaderMsg + "Encountered ParseException error = " + e);
					fileOutput.println(errorHeaderMsg + "Encountered ParseException error = " + e);
				}

				/*
				 * Checks the occurrence of BO/FY/WD with the same source and region otherwise need to reset the counter
				 */
				if (!StringUtils.isEmpty(prevSource) && !StringUtils.isEmpty(prevRegion)) {
					if (!prevSource.equalsIgnoreCase(source) || !prevRegion.equalsIgnoreCase(region)) {
						occurrence = 1;
					} else if (prevSource.equalsIgnoreCase(source) && prevRegion.equalsIgnoreCase(region)) {
						occurrence++;

						checkOccurrence(fileOutput, connection, statement, SQLstatement, occurrence, seqNo, region,
								source, startDate, endDate, faultDateTime, alarmCloseDateTime, errorHeaderMsg, session);
					}
				}
				/*
				 * else
				 * {
				 * occurrence++;
				 * }
				 */

				// old code
				/*
				 * if (!StringUtils.isEmpty(prevSource) && !StringUtils.isEmpty(prevRegion) &&
				 * (!prevSource.equalsIgnoreCase(source) || !prevRegion.equalsIgnoreCase(region)))
				 * {
				 * checkOccurrence(fileOutput, connection, statement, SQLstatement,
				 * occurrence, prevSeqNo, prevRegion, prevSource,
				 * startDate, endDate, prevFaultDateTime, prevAlarmCloseDateTime, errorHeaderMsg, session);
				 * occurrence = 0;
				 * }
				 * else
				 * {
				 * occurrence++;
				 * }
				 */

				try {
					SQLstatement = "UPDATE UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T SET PROCESSEDOK='true', PROCESSEDDATE=SYSDATE WHERE SCMS_SEQ ='"
							+ seqNo + "' AND PROCESSEDOK='false' ";
					statement = connection.createStatement();
					statement.execute(SQLstatement);
				} catch (SQLException e) {
					System.out.println(errorHeaderMsg + "Encountered SQLException upon updating the status :" + e);
					fileOutput.println(errorHeaderMsg + "Encountered SQLException upon updating the status :" + e);
				} finally {
					if (statement != null)
						statement.close();
				}

				prevSource = source;
				prevRegion = region;
				prevSeqNo = seqNo;
				// prevFaultDateTime = faultDateTime;
				// prevAlarmCloseDateTime = alarmCloseDateTime;
			}// end while

			// checkOccurrence(fileOutput, connection, statement, SQLstatement,
			// occurrence, prevSeqNo, prevRegion, prevSource,
			// startDate, endDate, prevFaultDateTime, prevAlarmCloseDateTime, errorHeaderMsg, session);

			// commit the connection
			// connection.commit();

			if (fileOutput != null)
				fileOutput.close();

			resultOK = true;
		} catch (Exception e) {
			System.out.println(errorHeaderMsg + "Encountered Exception :" + e);

			// try to rollback the transaction
			/*
			 * try
			 * {
			 * connection.rollback();
			 * }
			 * catch (SQLException e1)
			 * {
			 * System.out.println(errorHeaderMsg + "SQLException Rollback error :"+e1);
			 * }
			 */

			try {
				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate = simpledateformat.format(now);
				FileWriter file2 = new FileWriter(dirLog + "ERRORLOG/SCMSFaultBatchWOGenerationErrorLog" + dailylogDate
						+ ".txt", true);
				PrintWriter fileOutput = new PrintWriter(file2);
				fileOutput.println("Date :" + new java.util.Date() + "Exception Error :" + e);
				// fileOutput.println("Transaction is rollback.");
				fileOutput.println();
				fileOutput.close();
			} catch (IOException ioe) {
				System.out.println(errorHeaderMsg + "IOException error = " + ioe);
			}
		} finally {
			try {
				if (pstmt != null)
					pstmt.close();

				if (rs1 != null)
					rs1.close();

				if (statement != null)
					statement.close();

				// restore back the connection
				// connection.setAutoCommit(true);

				if (connection != null)
					connection.close();

				if (session != null)
					session.disconnect();
			} catch (SQLException e) {
				System.out.println(errorHeaderMsg + "Encountered SQLException upon closing the statement :" + e);
			} catch (Exception e) {
				System.out.println(errorHeaderMsg + "Encountered Exception :" + e);
			}
		}

		long elapsedTimeMillis = System.currentTimeMillis() - start;
		System.out.println("(SCMSFaultBatchWOGeneration) Leaving processingBOFYWDFault ; "
				+ (elapsedTimeMillis / 1000F) + " seconds.");

		return resultOK;
	}

	private void checkOccurrence(PrintWriter fileOutput, Connection connection, Statement statement,
			String SQLstatement, int occurrence, long seqNo, String region, String source, String startDate,
			String endDate, Date faultDateTime, Date alarmCloseDateTime, String errorHeaderMsg, MXSession session)
			throws Exception {
		if (occurrence >= new Integer(ptyBOFYWDThresholdOccurrence).intValue()) {
			// Creates workorder for the last BO/FY/WD with the same source and region
			System.out.println("Creating workorder for SeqNo = " + seqNo);
			fileOutput.println("Creating workorder for SeqNo = " + seqNo);

			// Checks if there is already a workorder been created within the selection criteria date range
			int totalWonum = 0;
			StringBuffer SQLStatement3 = new StringBuffer(
					"SELECT COUNT(WONUM) FROM UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T WHERE ");
			SQLStatement3.append("(SCMS_FAULTTYPE='BO' OR SCMS_FAULTTYPE='WD' OR SCMS_FAULTTYPE='FY') ");
			SQLStatement3.append("AND WONUM IS NOT NULL ");
			SQLStatement3.append("AND SCMS_REGION = '" + region + "' ");
			SQLStatement3.append("AND SCMS_SOURCE = '" + source + "' ");
			SQLStatement3.append("AND (TO_DATE(SCMS_FAULTDATE||''||SCMS_FAULTTIME, 'DD-MON-YYYY HH24:MI:SS') BETWEEN ");
			SQLStatement3.append("TO_DATE('" + startDate + " 00:00:00','DD-MON-YYYY HH24:MI:SS') AND TO_DATE('"
					+ endDate + " 23:59:59','DD-MON-YYYY HH24:MI:SS')) ");
			PreparedStatement pstmt3 = connection.prepareStatement(SQLStatement3.toString());
			ResultSet rs3 = pstmt3.executeQuery();
			if (rs3.next()) {
				totalWonum = rs3.getInt(1);
			}

			if (rs3 != null)
				rs3.close();
			if (pstmt3 != null)
				pstmt3.close();

			System.out.println("totalWonum = " + totalWonum);
			fileOutput.println("totalWonum = " + totalWonum);

			// If no workorder has been created then need to create one
			if (totalWonum <= 0) {
				String[] result = addWorkorder(faultDateTime, alarmCloseDateTime, region, source, 0, "CONTL(GLIDE)",
						"GS/BO/FY/WD", "GLIDE(BO/FY/WD)", "GS/Blackout/Flashing/Watchdog", session);
				String wonum = result[0];
				String errorMsg = result[1];

				// Update WONUM to the last record of the occurrence
				if (!StringUtils.isEmpty(wonum)) {
					try {
						SQLstatement = "UPDATE UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T SET WONUM='" + wonum
								+ "', ERROR_MESSAGE='' WHERE SCMS_SEQ ='" + seqNo + "'";
						statement = connection.createStatement();
						statement.execute(SQLstatement);
					} catch (SQLException e) {
						System.out.println(errorHeaderMsg + "Encountered SQLException upon updating wonum :" + e);
						fileOutput.println(errorHeaderMsg + "Encountered SQLException upon updating wonum :" + e);
					} finally {
						if (statement != null)
							statement.close();
					}
				}
				// error encountered
				else {
					if (!StringUtils.isEmpty(errorMsg)) {
						try {
							statement = connection.createStatement();

							if (errorMsg.length() > 200) {
								errorMsg = errorMsg.substring(0, 200);
							}

							SQLstatement = "UPDATE UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T SET ERROR_MESSAGE='"
									+ errorMsg + "', PROCESSEDOK='error' WHERE SCMS_SEQ ='" + seqNo + "'";
							statement.execute(SQLstatement);

							SQLstatement = "UPDATE UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T SET PROCESSEDOK='error', ERROR_MESSAGE='refer to record seqno "
									+ seqNo + "', PROCESSEDDATE=SYSDATE ";
							SQLstatement = SQLstatement + "WHERE SCMS_REGION ='" + region + "' AND SCMS_SOURCE='"
									+ source + "' ";
							SQLstatement = SQLstatement
									+ "AND (SCMS_FAULTTYPE='BO' OR SCMS_FAULTTYPE='WD' OR SCMS_FAULTTYPE='FY') ";
							SQLstatement = SQLstatement + "AND SCMS_SEQ != '" + seqNo + "' ";
							SQLstatement = SQLstatement
									+ "AND (TO_DATE(SCMS_FAULTDATE||''||SCMS_FAULTTIME, 'DD-MON-YYYY HH24:MI:SS') BETWEEN ";
							SQLstatement = SQLstatement + "TO_DATE('" + startDate
									+ " 00:00:00','DD-MON-YYYY HH24:MI:SS') AND TO_DATE('" + endDate
									+ " 23:59:59','DD-MON-YYYY HH24:MI:SS')) ";

							System.out.println("SQL error = " + SQLstatement);
							statement.execute(SQLstatement);
						} catch (SQLException e) {
							System.out.println(errorHeaderMsg + "Encountered SQLException upon updating wonum :" + e);
							fileOutput.println(errorHeaderMsg + "Encountered SQLException upon updating wonum :" + e);
						} finally {
							if (statement != null)
								statement.close();
						}
					}
				}
			}// end totalWonum
		}
	}

	public boolean processingLFEightHoursOrMore(String maximoDir) {
		boolean resultOK = false;
		long start = System.currentTimeMillis();
		Date currentDateTime = Calendar.getInstance().getTime();

		System.out.println("(SCMSFaultBatchWOGeneration) Entering processingLFEightHoursOrMore ; " + currentDateTime);

		String errorHeaderMsg = "(SCMSFaultBatchWOGeneration::processingLFEightHoursOrMore) ";

		Connection connection = null;
		Statement statement = null;
		PreparedStatement pstmt = null;
		ResultSet rs1 = null;

		GetPropertyFile(maximoDir);

		// construct start date and end date from input in the umh.properties file
		String operator1 = "";
		int numberOfDays1 = 0;
		String operator2 = "";
		int numberOfDays2 = 0;

		RE re = new RE("[:space:]*D[:space:]*([-|+])[:space:]*([:digit:]+)");
		boolean matchedStartDay = re.match(ptyLFGTE8HrsStartDay);
		if (matchedStartDay) {
			operator1 = re.getParen(1);
			try {
				numberOfDays1 = Integer.parseInt(re.getParen(2));
			} catch (NumberFormatException e) {
				numberOfDays1 = 0;
			}
		}

		boolean matchedEndDay = re.match(ptyLFGTE8HrsEndDay);
		if (matchedEndDay) {
			operator2 = re.getParen(1);
			try {
				numberOfDays2 = Integer.parseInt(re.getParen(2));
			} catch (NumberFormatException e) {
				numberOfDays2 = 0;
			}
		}

		String processingDate = !StringUtils.isEmpty(ptyLFGTE8HrsDate) ? ptyLFGTE8HrsDate.trim() : "SYSDATE";
		String startDate = parseDate(processingDate, operator1, numberOfDays1);
		String endDate = parseDate(processingDate, operator2, numberOfDays2);

		// for testing only
		// startDate = "01-JUN-2011";
		// endDate = "01-JUN-2011";

		MXSession session = MXSession.getSession();

		try {
			openMXConnection(session);

			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate = simpledateformat.format(now);
			FileWriter fileSCMS = new FileWriter(dirLog + "SCMSFaultBatchWOGeneration" + dailylogDate + ".txt", true);
			PrintWriter fileOutput = new PrintWriter(fileSCMS);

			System.out.println(errorHeaderMsg + "Processing records from startDate[" + startDate + "], endDate["
					+ endDate + "]");
			fileOutput.println(errorHeaderMsg + "Processing records from startDate[" + startDate + "], endDate["
					+ endDate + "]");

			/*
			 * Load the JDBC driver
			 */
			String driverName = "oracle.jdbc.driver.OracleDriver";
			Class.forName(driverName);

			/*
			 * Create a connection to the UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T table
			 */

			String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
			connection = DriverManager.getConnection(url, DBusername, decDbPassword);
			// connection.setAutoCommit(false);
			// connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
			statement = connection.createStatement();

			/*
			 * Alter session for inserting into Date column type in the database
			 */
			String SQLstatement = new String();
			SQLstatement = "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
			statement.executeUpdate(SQLstatement);
			statement.close();

			SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
			SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MMM-yyyy");

			/*
			 * Processing LF where the latest alarm open is more or equal than 8 hours before the end of the day
			 * (current date 23:59:59)
			 * and immediately created the CM Workorder.
			 * The logic is always takes one day before for processing.
			 * The selection criteria is from startDate[D-1] and endDate[D-1].
			 * example: D=20/06/2011 -> startDate=19/06/2011, endDate=19/06/2011
			 */

			StringBuffer SQLStatement1 = new StringBuffer(
					"SELECT SCMS_SEQ, SCMS_FAULTDATE, SCMS_FAULTTIME, SCMS_REGION, SCMS_SOURCE, SCMS_FAULTTYPE, SCMS_STATUS, SCMS_RESOLVEDATE, SCMS_RESOLVETIME ");
			SQLStatement1.append("FROM ");
			SQLStatement1.append("( ");
			SQLStatement1.append("  SELECT MAX(SCMS_FAULTDATE||''||SCMS_FAULTTIME) FAULTDATETIME, ");
			SQLStatement1
					.append("  SCMS_SEQ, SCMS_FAULTDATE, SCMS_FAULTTIME, SCMS_REGION, SCMS_SOURCE, SCMS_FAULTTYPE, SCMS_STATUS, SCMS_RESOLVEDATE, SCMS_RESOLVETIME ");
			SQLStatement1.append("  FROM UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T ");
			SQLStatement1.append("  WHERE PROCESSEDOK = 'false' ");
			SQLStatement1.append("  AND SCMS_FAULTTYPE='LF' ");
			// SQLStatement1.append("  AND SCMS_REGION='R1' AND SCMS_SOURCE='103' ");
			SQLStatement1
					.append("  AND (TO_DATE(SCMS_FAULTDATE||''||SCMS_FAULTTIME, 'DD-MON-YYYY HH24:MI:SS') BETWEEN ");
			SQLStatement1.append("     TO_DATE('" + startDate + " 00:00:00','DD-MON-YYYY HH24:MI:SS') AND TO_DATE('"
					+ endDate + " 23:59:59','DD-MON-YYYY HH24:MI:SS')) ");
			// SQLStatement1.append("  TO_DATE(TO_CHAR(SYSDATE-1, 'DD-MON-YYYY')||' 00:00:00','DD-MON-YYYY HH24:MI:SS') AND TO_DATE(TO_CHAR(SYSDATE-1, 'DD-MON-YYYY')||' 23:59:59','DD-MON-YYYY HH24:MI:SS') ");
			SQLStatement1
					.append("  GROUP BY SCMS_SEQ, SCMS_FAULTDATE, SCMS_FAULTTIME, SCMS_REGION, SCMS_SOURCE, SCMS_FAULTTYPE, SCMS_STATUS, SCMS_RESOLVEDATE, SCMS_RESOLVETIME ");
			SQLStatement1.append("  ORDER BY SCMS_REGION, SCMS_SOURCE, SCMS_FAULTDATE, SCMS_FAULTTIME ");
			SQLStatement1.append(") ");
			// SQLStatement1.append("WHERE (TO_DATE(TO_CHAR(SYSDATE-1, 'DD-MON-YYYY')||' 23:59:59','DD-MON-YYYY HH24:MI:SS')-TO_DATE(FAULTDATETIME,'DD-MON-YYYY HH24:MI:SS'))*24 >= 8");
			SQLStatement1.append("WHERE (TO_DATE('" + endDate
					+ " 23:59:59','DD-MON-YYYY HH24:MI:SS')-TO_DATE(FAULTDATETIME,'DD-MON-YYYY HH24:MI:SS'))*24 >= "
					+ ptyLFThresholdHours);
			// SQLStatement1.append("AND SCMS_STATUS='OPEN' ");
			pstmt = connection.prepareStatement(SQLStatement1.toString());
			rs1 = pstmt.executeQuery();

			while (rs1.next() && session != null && session.isConnected()) {
				int seqNo = rs1.getInt(1);
				String faultDateStr = rs1.getString(2);
				String faultTimeStr = rs1.getString(3);
				String region = rs1.getString(4);
				String source = rs1.getString(5);
				String faultType = rs1.getString(6);
				String status = rs1.getString(7);
				String resolvedDateStr = rs1.getString(8);
				String resolvedTimeStr = rs1.getString(9);

				Date faultDateTime = null;
				Date faultDate = null;
				Date currentDate = null;
				Date alarmCloseDateTime = null;

				String processedOK = "true";

				try {
					faultDateTime = sdf.parse(faultDateStr + " " + faultTimeStr);
					faultDate = sdf1.parse(faultDateStr);
					currentDate = sdf1.parse(sdf1.format(currentDateTime));

					if (!StringUtils.isEmpty(resolvedDateStr) && !StringUtils.isEmpty(resolvedTimeStr)) {
						alarmCloseDateTime = sdf.parse(resolvedDateStr + " " + resolvedTimeStr);
					}
				} catch (ParseException e) {
					System.out.println(errorHeaderMsg + "Encountered ParseException error = " + e);
				}

				// we only interested in 'OPEN' status
				if ("OPEN".equalsIgnoreCase(status)) {
					// Checks if there is already a workorder been created within the selection criteria date range
					int totalWonum = 0;

					StringBuffer SQLStatement2 = new StringBuffer(
							"SELECT SCMS_SEQ, WONUM, SCMS_STATUS, SCMS_FAULTDATE, SCMS_FAULTTIME ");
					SQLStatement2.append("FROM UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T ");
					SQLStatement2.append("WHERE SCMS_FAULTTYPE='LF' ");
					SQLStatement2.append("AND PROCESSEDOK='true' ");
					SQLStatement2.append("AND SCMS_REGION = '" + region + "' ");
					SQLStatement2.append("AND SCMS_SOURCE = '" + source + "' ");
					SQLStatement2.append("AND WONUM IS NOT NULL ");
					SQLStatement2
							.append("AND (TO_DATE(SCMS_FAULTDATE||''||SCMS_FAULTTIME, 'DD-MON-YYYY HH24:MI:SS') BETWEEN ");
					SQLStatement2.append("TO_DATE('" + startDate + " 00:00:00','DD-MON-YYYY HH24:MI:SS') AND TO_DATE('"
							+ endDate + " 23:59:59','DD-MON-YYYY HH24:MI:SS')) ");
					SQLStatement2.append("ORDER BY SCMS_SEQ DESC ");
					// SQLStatement2.append("ORDER BY TO_CHAR(TO_DATE(SCMS_FAULTDATE),'YYYY/MM/DD')||SCMS_FAULTTIME DESC");
					PreparedStatement pstmt2 = connection.prepareStatement(SQLStatement2.toString());
					ResultSet rs2 = pstmt2.executeQuery();
					if (rs2.next()) {
						String exScmsSeqNo = rs2.getString(1);
						String exWonum = rs2.getString(2);
						String exStatus = rs2.getString(3);
						String exFaultDate = rs2.getString(4);
						String exFaultTime = rs2.getString(5);

						fileOutput.println("exScmsSeqNo = " + exScmsSeqNo);
						fileOutput.println("exWonum = " + exWonum);
						fileOutput.println("exStatus = " + exStatus);
						if ("OPEN".equalsIgnoreCase(exStatus) && !StringUtils.isEmpty(exWonum)) {
							totalWonum = 1;
							System.out.println("There has been a workorder [" + exWonum + "] created on " + exFaultDate
									+ " " + exFaultTime + " with seqNo[" + exScmsSeqNo + "]");
							fileOutput.println("There has been a workorder [" + exWonum + "] created on " + exFaultDate
									+ " " + exFaultTime + " with seqNo[" + exScmsSeqNo + "]");
						}
					}

					if (rs2 != null)
						rs2.close();
					if (pstmt2 != null)
						pstmt2.close();

					System.out.println("totalWonum = " + totalWonum);
					fileOutput.println("totalWonum = " + totalWonum);

					/** added bug fixing alarm close within 24 hours still generating WO */
					StringBuffer SQLStatement3 = new StringBuffer(
							"SELECT SCMS_SEQ, WONUM, SCMS_STATUS, SCMS_FAULTDATE, SCMS_FAULTTIME ");
					SQLStatement3.append("FROM UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T ");
					SQLStatement3.append("WHERE SCMS_FAULTTYPE='LF' ");
					// SQLStatement3.append("AND PROCESSEDOK='true' ");
					SQLStatement3.append("AND SCMS_REGION = '" + region + "' ");
					SQLStatement3.append("AND SCMS_SOURCE = '" + source + "' ");
					SQLStatement3.append("AND SCMS_STATUS='CLOSE' ");
					SQLStatement3
							.append("AND (TO_DATE(SCMS_FAULTDATE||''||SCMS_FAULTTIME, 'DD-MON-YYYY HH24:MI:SS') BETWEEN ");
					SQLStatement3.append("TO_DATE('" + startDate + " 00:00:00','DD-MON-YYYY HH24:MI:SS') AND TO_DATE('"
							+ endDate + " 23:59:59','DD-MON-YYYY HH24:MI:SS')) ");
					SQLStatement3
							.append("AND (TO_DATE('"
									+ endDate
									+ " 23:59:59','DD-MON-YYYY HH24:MI:SS')-TO_DATE(SCMS_FAULTDATE||''||SCMS_FAULTTIME,'DD-MON-YYYY HH24:MI:SS'))*24 <= 24 ");
					SQLStatement3.append("ORDER BY SCMS_SEQ DESC ");

					PreparedStatement pstmt3 = connection.prepareStatement(SQLStatement3.toString());
					ResultSet rs3 = pstmt3.executeQuery();
					if (rs3.next()) {
						String exScmsSeqNo = rs3.getString(1);
						String exWonum = rs3.getString(2);
						String exStatus = rs3.getString(3);
						String exFaultDate = rs3.getString(4);
						String exFaultTime = rs3.getString(5);

						fileOutput.println("exScmsSeqNo = " + exScmsSeqNo);
						fileOutput.println("exWonum = " + exWonum);
						fileOutput.println("exStatus = " + exStatus);
						if ("CLOSE".equalsIgnoreCase(exStatus)) {
							totalWonum = 1;
							System.out.println("There has been a closed alarm within 24 hours on " + exFaultDate + " "
									+ exFaultTime + " with seqNo[" + exScmsSeqNo + "]");
							fileOutput.println("There has been a closed alarm within 24 hours on " + exFaultDate + " "
									+ exFaultTime + " with seqNo[" + exScmsSeqNo + "]");
						}
					}

					if (rs3 != null)
						rs3.close();
					if (pstmt3 != null)
						pstmt3.close();
					/** end added bug fixing alarm close within 24 hours still generating WO */

					System.out.println("totalWonum = " + totalWonum);
					fileOutput.println("totalWonum = " + totalWonum);

					// If no workorder has been created then need to create one
					if (totalWonum <= 0) {
						System.out.println("Creating workorder for SeqNo = " + seqNo);
						fileOutput.println("Creating workorder for SeqNo = " + seqNo);

						String[] result = addWorkorder(faultDateTime, alarmCloseDateTime, region, source, 0,
								"CONTL/LF(GLIDE)", "GS/LF", "GLIDE(LF)", "GS/Lamp Fault", session);
						String wonum = result[0];
						String errorMsg = result[1];

						// Update WONUM to the last record of the occurrence
						if (!StringUtils.isEmpty(wonum)) {
							try {
								SQLstatement = "UPDATE UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T SET WONUM='" + wonum
										+ "',ERROR_MESSAGE='' WHERE SCMS_SEQ ='" + seqNo + "'";
								statement = connection.createStatement();
								statement.execute(SQLstatement);
							} catch (SQLException e) {
								System.out.println(errorHeaderMsg + "Encountered SQLException upon updating wonum :"
										+ e);
								fileOutput.println(errorHeaderMsg + "Encountered SQLException upon updating wonum :"
										+ e);
							} finally {
								if (statement != null)
									statement.close();
							}
						}
						// error encountered
						else {
							if (!StringUtils.isEmpty(errorMsg)) {
								processedOK = "error";

								try {
									SQLstatement = "UPDATE UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T SET ERROR_MESSAGE='"
											+ errorMsg + "' WHERE SCMS_SEQ ='" + seqNo + "'";
									statement = connection.createStatement();
									statement.execute(SQLstatement);
								} catch (SQLException e) {
									System.out.println(errorHeaderMsg
											+ "Encountered SQLException upon updating wonum :" + e);
									fileOutput.println(errorHeaderMsg
											+ "Encountered SQLException upon updating wonum :" + e);
								} finally {
									if (statement != null)
										statement.close();
								}
							}
						}
					}
				}// end if 'OPEN'

				try {
					SQLstatement = "UPDATE UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T SET PROCESSEDOK='" + processedOK
							+ "', PROCESSEDDATE=SYSDATE WHERE SCMS_SEQ ='" + seqNo + "'";
					statement = connection.createStatement();
					statement.execute(SQLstatement);
				} catch (SQLException e) {
					System.out.println(errorHeaderMsg + "Encountered SQLException upon updating the status :" + e);
					fileOutput.println(errorHeaderMsg + "Encountered SQLException upon updating the status :" + e);
				} finally {
					if (statement != null)
						statement.close();
				}

			}// end while

			// commit the connection
			// connection.commit();

			if (fileOutput != null)
				fileOutput.close();

			resultOK = true;
		} catch (Exception e) {
			System.out.println(errorHeaderMsg + "Encountered Exception :" + e);

			// try to rollback the transaction
			/*
			 * try
			 * {
			 * connection.rollback();
			 * }
			 * catch (SQLException e1)
			 * {
			 * System.out.println(errorHeaderMsg + "SQLException Rollback error :"+e1);
			 * }
			 */

			try {
				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate = simpledateformat.format(now);
				FileWriter file2 = new FileWriter(dirLog + "ERRORLOG/SCMSFaultBatchWOGenerationErrorLog" + dailylogDate
						+ ".txt", true);
				PrintWriter fileOutput = new PrintWriter(file2);
				fileOutput.println("Date :" + new java.util.Date() + "Exception Error :" + e);
				// fileOutput.println("Transaction is rollback.");
				fileOutput.println();
				fileOutput.close();
			} catch (IOException ioe) {
				System.out.println(errorHeaderMsg + "IOException error = " + ioe);
			}
		} finally {
			try {
				if (statement != null)
					statement.close();

				if (pstmt != null)
					pstmt.close();

				if (rs1 != null)
					rs1.close();

				// restore back the connection
				// connection.setAutoCommit(true);

				if (connection != null)
					connection.close();

				if (session != null)
					session.disconnect();
			} catch (SQLException e) {
				System.out.println(errorHeaderMsg + "Encountered SQLException upon closing the statement :" + e);
			} catch (Exception e) {
				System.out.println(errorHeaderMsg + "Encountered Exception :" + e);
			}
		}

		long elapsedTimeMillis = System.currentTimeMillis() - start;
		System.out.println("(SCMSFaultBatchWOGeneration) Leaving processingLFEightHoursOrMore ; "
				+ (elapsedTimeMillis / 1000F) + " seconds.");

		return resultOK;
	}

	public boolean processingLFLessThanEightHours(String maximoDir) {
		boolean resultOK = false;
		long start = System.currentTimeMillis();
		Date currentDateTime = Calendar.getInstance().getTime();

		System.out.println("(SCMSFaultBatchWOGeneration) Entering processingLFLessThanEightHours ; " + currentDateTime);

		String errorHeaderMsg = "(SCMSFaultBatchWOGeneration::processingLFLessThanEightHours) ";

		Connection connection = null;
		Statement statement = null;
		PreparedStatement pstmt = null;
		ResultSet rs1 = null;

		GetPropertyFile(maximoDir);

		// construct start date and end date from input in the umh.properties file
		String operator1 = "";
		int numberOfDays1 = 0;
		String operator2 = "";
		int numberOfDays2 = 0;

		RE re = new RE("[:space:]*D[:space:]*([-|+])[:space:]*([:digit:]+)");
		boolean matchedStartDay = re.match(ptyLFLT8HrsStartDay);
		if (matchedStartDay) {
			operator1 = re.getParen(1);
			try {
				numberOfDays1 = Integer.parseInt(re.getParen(2));
			} catch (NumberFormatException e) {
				numberOfDays1 = 0;
			}
		}

		boolean matchedEndDay = re.match(ptyLFLT8HrsEndDay);
		if (matchedEndDay) {
			operator2 = re.getParen(1);
			try {
				numberOfDays2 = Integer.parseInt(re.getParen(2));
			} catch (NumberFormatException e) {
				numberOfDays2 = 0;
			}
		}

		String processingDate = !StringUtils.isEmpty(ptyLFLT8HrsDate) ? ptyLFLT8HrsDate.trim() : "SYSDATE";
		String startDate = parseDate(processingDate, operator1, numberOfDays1);
		String endDate = parseDate(processingDate, operator2, numberOfDays2);

		String startDate2 = parseDate(processingDate, operator1, (numberOfDays1 > 0) ? numberOfDays1 - 1
				: numberOfDays1);
		String endDate2 = parseDate(processingDate, operator2, (numberOfDays2 > 0) ? numberOfDays2 - 1 : numberOfDays2);

		// for testing only
		// startDate = "01-JUN-2011";
		// endDate = "01-JUN-2011";

		// startDate2 = "02-JUN-2011";
		// endDate2 = "02-JUN-2011";

		MXSession session = MXSession.getSession();

		try {
			openMXConnection(session);

			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate = simpledateformat.format(now);
			FileWriter fileSCMS = new FileWriter(dirLog + "SCMSFaultBatchWOGeneration" + dailylogDate + ".txt", true);
			PrintWriter fileOutput = new PrintWriter(fileSCMS);

			System.out.println(errorHeaderMsg + "Processing records from startDate[" + startDate + "], endDate["
					+ endDate + "]");
			fileOutput.println(errorHeaderMsg + "Processing records from startDate[" + startDate + "], endDate["
					+ endDate + "]");

			/*
			 * Load the JDBC driver
			 */
			String driverName = "oracle.jdbc.driver.OracleDriver";
			Class.forName(driverName);

			/*
			 * Create a connection to the UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T table
			 */

			String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
			connection = DriverManager.getConnection(url, DBusername, decDbPassword);
			// connection.setAutoCommit(false);
			// connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
			statement = connection.createStatement();

			/*
			 * Alter session for inserting into Date column type in the database
			 */
			String SQLstatement = new String();
			SQLstatement = "ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'";
			statement.executeUpdate(SQLstatement);
			statement.close();

			SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");

			/*
			 * Processing LF where the latest alarm open is less than 8 hours before the end of the day (current date
			 * 23:59:59)
			 * and was not cleared on the subsequent day (day+1), the CM workorder will be created on day+2
			 * The logic is always takes two days before for processing.
			 * The selection criteria is from startDate[D-2] and endDate[D-2].
			 * example: D=20/06/2011 -> startDate=18/06/2011, endDate=18/06/2011
			 * startDate2[D-1] and endDate2[D-1].
			 * example: D=20/06/2011 -> startDate=19/06/2011, endDate=19/06/2011
			 */

			StringBuffer SQLStatement1 = new StringBuffer(
					"SELECT SCMS_SEQ, SCMS_FAULTDATE, SCMS_FAULTTIME, SCMS_REGION, SCMS_SOURCE, SCMS_FAULTTYPE, SCMS_STATUS, SCMS_RESOLVEDATE, SCMS_RESOLVETIME ");
			SQLStatement1.append("FROM ");
			SQLStatement1.append("( ");
			SQLStatement1.append("  SELECT MAX(SCMS_FAULTDATE||''||SCMS_FAULTTIME) FAULTDATETIME, ");
			SQLStatement1
					.append("  SCMS_SEQ, SCMS_FAULTDATE, SCMS_FAULTTIME, SCMS_REGION, SCMS_SOURCE, SCMS_FAULTTYPE, SCMS_STATUS, SCMS_RESOLVEDATE, SCMS_RESOLVETIME ");
			SQLStatement1.append("  FROM UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T ");
			SQLStatement1.append("  WHERE PROCESSEDOK = 'false' ");
			SQLStatement1.append("  AND SCMS_FAULTTYPE='LF' ");
			SQLStatement1
					.append("  AND (TO_DATE(SCMS_FAULTDATE||''||SCMS_FAULTTIME, 'DD-MON-YYYY HH24:MI:SS') BETWEEN ");
			SQLStatement1.append("     TO_DATE('" + startDate + " 00:00:00','DD-MON-YYYY HH24:MI:SS') AND TO_DATE('"
					+ endDate + " 23:59:59','DD-MON-YYYY HH24:MI:SS')) ");
			// SQLStatement1.append("  TO_DATE(TO_CHAR(SYSDATE-2, 'DD-MON-YYYY')||' 00:00:00','DD-MON-YYYY HH24:MI:SS') AND TO_DATE(TO_CHAR(SYSDATE-2, 'DD-MON-YYYY')||' 23:59:59','DD-MON-YYYY HH24:MI:SS') ");
			SQLStatement1
					.append("  GROUP BY SCMS_SEQ, SCMS_FAULTDATE, SCMS_FAULTTIME, SCMS_REGION, SCMS_SOURCE, SCMS_FAULTTYPE, SCMS_STATUS, SCMS_RESOLVEDATE, SCMS_RESOLVETIME ");
			SQLStatement1.append("  ORDER BY SCMS_REGION, SCMS_SOURCE, SCMS_FAULTDATE, SCMS_FAULTTIME ");
			SQLStatement1.append(") ");
			// SQLStatement1.append("WHERE (TO_DATE(TO_CHAR(SYSDATE-2, 'DD-MON-YYYY')||' 23:59:59','DD-MON-YYYY HH24:MI:SS')-TO_DATE(FAULTDATETIME,'DD-MON-YYYY HH24:MI:SS'))*24 < 8");
			SQLStatement1.append("WHERE (TO_DATE('" + endDate
					+ " 23:59:59','DD-MON-YYYY HH24:MI:SS')-TO_DATE(FAULTDATETIME,'DD-MON-YYYY HH24:MI:SS'))*24 < "
					+ ptyLFThresholdHours);
			// SQLStatement1.append("AND SCMS_STATUS='OPEN' ");
			pstmt = connection.prepareStatement(SQLStatement1.toString());
			rs1 = pstmt.executeQuery();

			System.out.println("coming..");
			while (rs1.next() && session != null && session.isConnected()) {
				long seqNo = rs1.getLong(1);
				String faultDateStr = rs1.getString(2);
				String faultTimeStr = rs1.getString(3);
				String region = rs1.getString(4);
				String source = rs1.getString(5);
				String faultType = rs1.getString(6);
				String status = rs1.getString(7);
				String resolvedDateStr = rs1.getString(8);
				String resolvedTimeStr = rs1.getString(9);

				Date faultDateTime = null;
				Date alarmCloseDateTime = null;

				String processedOK = "true";

				try {
					faultDateTime = sdf.parse(faultDateStr + " " + faultTimeStr);

					if (!StringUtils.isEmpty(resolvedDateStr) && !StringUtils.isEmpty(resolvedTimeStr)) {
						alarmCloseDateTime = sdf.parse(resolvedDateStr + " " + resolvedTimeStr);
					}
				} catch (ParseException e) {
					System.out.println(errorHeaderMsg + "Encountered ParseException error = " + e);
					fileOutput.println(errorHeaderMsg + "Encountered ParseException error = " + e);
				}

				// we only interested with 'OPEN' status
				if ("OPEN".equalsIgnoreCase(status)) {
					// check it must be within 8 hours and there is no 'close' status for the same source/region
					StringBuffer SQLStatement2 = new StringBuffer("SELECT COUNT(A.SCMS_REGION) ");
					SQLStatement2.append("FROM UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T A ");
					SQLStatement2.append("WHERE A.PROCESSEDOK='false' ");
					SQLStatement2.append("AND A.SCMS_FAULTTYPE='LF' ");
					SQLStatement2.append("AND A.SCMS_STATUS = 'CLOSE' ");
					// SQLStatement2.append("AND (TO_DATE(A.SCMS_FAULTDATE||''||A.SCMS_FAULTTIME, 'DD-MON-YYYY HH24:MI:SS') BETWEEN ");
					SQLStatement2
							.append("AND (TO_DATE(A.SCMS_RESOLVEDATE||''||A.SCMS_RESOLVETIME, 'DD-MON-YYYY HH24:MI:SS') BETWEEN ");
					SQLStatement2.append("  TO_DATE('" + startDate2
							+ " 00:00:00','DD-MON-YYYY HH24:MI:SS') AND TO_DATE('" + endDate2
							+ " 23:59:59','DD-MON-YYYY HH24:MI:SS')) ");
					// SQLStatement2.append("TO_DATE(TO_CHAR(SYSDATE-1, 'DD-MON-YYYY')||' 00:00:00','DD-MON-YYYY HH24:MI:SS') AND TO_DATE(TO_CHAR(SYSDATE-1, 'DD-MON-YYYY')||' 23:59:59','DD-MON-YYYY HH24:MI:SS')) ");
					SQLStatement2.append("AND A.SCMS_REGION = '" + region + "' ");
					SQLStatement2.append("AND A.SCMS_SOURCE = '" + source + "' ");
					PreparedStatement pstmt2 = connection.prepareStatement(SQLStatement2.toString());
					ResultSet rs2 = pstmt2.executeQuery();

					// Create CM workorder if the alarm was never closed for the whole day
					if (rs2.next()) {
						int totalRecord = rs2.getInt(1);
						if (totalRecord <= 0) {
							System.out.println("Creating workorder for SeqNo = " + seqNo);
							fileOutput.println("Creating workorder for SeqNo = " + seqNo);

							// Checks if there is already a workorder been created within the selection criteria date
							// range
							int totalWonum = 0;
							StringBuffer SQLStatement3 = new StringBuffer(
									"SELECT COUNT(WONUM) FROM UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T WHERE ");
							SQLStatement3.append("SCMS_FAULTTYPE='LF' ");
							SQLStatement3.append("AND WONUM IS NOT NULL ");
							SQLStatement3.append("AND SCMS_REGION = '" + region + "' ");
							SQLStatement3.append("AND SCMS_SOURCE = '" + source + "' ");
							SQLStatement3
									.append("AND (TO_DATE(SCMS_FAULTDATE||''||SCMS_FAULTTIME, 'DD-MON-YYYY HH24:MI:SS') BETWEEN ");
							SQLStatement3.append("TO_DATE('" + startDate
									+ " 00:00:00','DD-MON-YYYY HH24:MI:SS') AND TO_DATE('" + endDate2
									+ " 23:59:59','DD-MON-YYYY HH24:MI:SS')) ");
							PreparedStatement pstmt3 = connection.prepareStatement(SQLStatement3.toString());
							ResultSet rs3 = pstmt3.executeQuery();
							if (rs3.next()) {
								totalWonum = rs3.getInt(1);
							}

							if (rs3 != null)
								rs3.close();
							if (pstmt3 != null)
								pstmt3.close();

							System.out.println("totalWonum = " + totalWonum);
							fileOutput.println("totalWonum = " + totalWonum);

							// If no workorder has been created then need to create one
							if (totalWonum <= 0) {
								String[] result = addWorkorder(faultDateTime, alarmCloseDateTime, region, source, 0,
										"CONTL/LF(GLIDE)", "GS/LF", "GLIDE(LF)", "GS/Lamp Fault", session);
								String wonum = result[0];
								String errorMsg = result[1];

								// Update WONUM to the last record of the occurrence
								if (!StringUtils.isEmpty(wonum)) {
									try {
										SQLstatement = "UPDATE UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T SET WONUM='"
												+ wonum + "',ERROR_MESSAGE='' WHERE SCMS_SEQ ='" + seqNo + "'";
										statement = connection.createStatement();
										statement.execute(SQLstatement);
									} catch (SQLException e) {
										System.out.println(errorHeaderMsg
												+ "Encountered SQLException upon updating wonum :" + e);
										fileOutput.println(errorHeaderMsg
												+ "Encountered SQLException upon updating wonum :" + e);
									} finally {
										if (statement != null)
											statement.close();
									}
								}
								// error encountered
								else {
									if (!StringUtils.isEmpty(errorMsg)) {
										processedOK = "error";

										try {
											SQLstatement = "UPDATE UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T SET ERROR_MESSAGE='"
													+ errorMsg + "' WHERE SCMS_SEQ ='" + seqNo + "'";
											statement = connection.createStatement();
											statement.execute(SQLstatement);
										} catch (SQLException e) {
											System.out.println(errorHeaderMsg
													+ "Encountered SQLException upon updating wonum :" + e);
											fileOutput.println(errorHeaderMsg
													+ "Encountered SQLException upon updating wonum :" + e);
										} finally {
											if (statement != null)
												statement.close();
										}
									}
								}
							}// end of totalWonum
						}
					}

					if (pstmt2 != null)
						pstmt2.close();
					if (rs2 != null)
						rs2.close();
				} // end if 'OPEN'

				try {
					SQLstatement = "UPDATE UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T SET PROCESSEDOK='" + processedOK
							+ "', PROCESSEDDATE=SYSDATE WHERE SCMS_SEQ ='" + seqNo + "'";
					statement = connection.createStatement();
					statement.execute(SQLstatement);
				} catch (SQLException e) {
					System.out.println(errorHeaderMsg + "Encountered SQLException upon updating the status :" + e);
					fileOutput.println(errorHeaderMsg + "Encountered SQLException upon updating the status :" + e);
				} finally {
					if (statement != null)
						statement.close();
				}

			}// end while

			// commit the connection
			// connection.commit();

			if (fileOutput != null)
				fileOutput.close();

			resultOK = true;
		} catch (Exception e) {
			System.out.println(errorHeaderMsg + "Encountered Exception :" + e);

			// try to rollback the transaction
			/*
			 * try
			 * {
			 * connection.rollback();
			 * }
			 * catch (SQLException e1)
			 * {
			 * System.out.println(errorHeaderMsg + "SQLException Rollback error :"+e1);
			 * }
			 */

			try {
				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate = simpledateformat.format(now);
				FileWriter file2 = new FileWriter(dirLog + "ERRORLOG/SCMSFaultBatchWOGenerationErrorLog" + dailylogDate
						+ ".txt", true);
				PrintWriter fileOutput = new PrintWriter(file2);
				fileOutput.println("Date :" + new java.util.Date() + " - Exception Error :" + e);
				// fileOutput.println("Transaction is rollback.");
				fileOutput.println();
				fileOutput.close();
			} catch (IOException ioe) {
				System.out.println(errorHeaderMsg + "IOException error = " + ioe);
			}
		} finally {
			try {
				if (statement != null)
					statement.close();

				if (pstmt != null)
					pstmt.close();

				if (rs1 != null)
					rs1.close();

				// restore back the connection
				// connection.setAutoCommit(true);

				if (connection != null)
					connection.close();

				if (session != null)
					session.disconnect();
			} catch (SQLException e) {
				System.out.println(errorHeaderMsg + "Encountered SQLException upon closing the statement :" + e);
			} catch (Exception e) {
				System.out.println(errorHeaderMsg + "Encountered Exception :" + e);
			}
		}

		long elapsedTimeMillis = System.currentTimeMillis() - start;
		System.out.println("(SCMSFaultBatchWOGeneration) Leaving processingLFLessThanEightHours ; "
				+ (elapsedTimeMillis / 1000F) + " seconds.");

		return resultOK;
	}

	private static String[] addWorkorder(Date faultDateTime, Date alarmCloseDateTime, String region,
			String intersec_num, int priority, String failureCode, String problemCode, String reptType,
			String woRemarks, MXSession session) {
		System.out.println("Entering addWorkorder..");

		Date currentDate = Calendar.getInstance().getTime();
		WOSetRemote wosetremote = null;
		WORemote woremote = null;
		String wonum = null;
		String errorMessage = null;
		String location = null;
		String[] result = new String[2];

		if (session == null) {
			result[0] = null;
			result[1] = null;
			return result;
		}

		try {
			LocationSetRemote locsetremote = (LocationSetRemote) session.getMboSet("LOCATIONS");
			locsetremote.setWhere(" INTERSEC_NUM = '" + intersec_num.trim() + "'");
			LocationRemote locremote = (LocationRemote) locsetremote.getMbo(0);
			if (locremote != null) {
				location = locremote.getString("LOCATION");
			}

			System.out.println("(SCMSFaultBatchWOGeneration) Parent; WO Creation ; " + currentDate);

			wosetremote = (WOSetRemote) session.getMboSet("WORKORDER");
			woremote = (WORemote) wosetremote.add();

			if (priority != 0) {
				woremote.setValue("WOPRIORITY", priority);
			}
			woremote.setValue("LOC_REGION", region);
			woremote.setValue("LOCATION", location);

			woremote.setValue("REPORTEDBY", username);
			woremote.setValue("NOTIFY_DT", new Date());
			woremote.setValue("REPT_FAILURECODE", failureCode, 11L); // Reported Failure Class
			woremote.setValue("REPT_PROBLEMCODE", problemCode, 11L); // Reported Problem Code
			woremote.setValue("DESCRIPTION", woRemarks);
			woremote.setValue("REPORTDATE", new Date());
			woremote.setValue("TASKID_LONGDESCRIPTION", "");
			woremote.setValue("ALARM_ID", "");
			woremote.setValue("REPT_NAM", "");
			woremote.setValue("REPT_DT", "");
			woremote.setValue("REPT_CNTCT_NUM", "");
			woremote.setValue("REPT_TYPE", reptType);
			woremote.setValue("CSO_NAME", "");
			woremote.setValue("IS_CHARGEABLE", "N");
			woremote.setValue("INTERSEC_NUM", intersec_num);
			woremote.setValue("LOC_DIVISION", ""); // it will set automatically by maximo
			woremote.setValue("RECTIFY_STATUS", "N");
			woremote.setValue("IS_VERIFIED_PM", "N", 11L);
			woremote.setValue("HAS_FW_WO", "N", 11L);
			woremote.setValue("FAULT_DETECT_DT", faultDateTime);
			if (alarmCloseDateTime != null) {
				woremote.setValue("ALARM_CLOSE_TIME", alarmCloseDateTime, 11L);
				woremote.setValue("STATUS", "CLOSE", 11L);
			}
			woremote.setValue("WORKTYPE", "CM");
			woremote.setValue("ORGID", "LTA");
			woremote.setValue("SITEID", "TLS");
			woremote.setValue("IS_CHARGEABLE", "N");
			woremote.setValue("ENV_COND", "OTHERS");
			woremote.setValue("WO2", "EQtype");
			woremote.setValue("WO3", "EnvCondWO");
			woremote.setValue("STATUS", "WAPPR", 11L);
			/*
			 * woremote.setValue("WO4","");
			 * woremote.setValue("WO5","");
			 * woremote.setValue("WO6","");
			 * woremote.setValue("WO7","");
			 * woremote.setValue("WO8","");
			 */
			woremote.setValue("WO9", "TSTWO");
			woremote.setValue("WOJP1", "TSTWO");
			woremote.setValue("LOC_TYP", "JUNCTION");
			wonum = woremote.getString("WONUM");
			wosetremote.save();
			System.out.println("Work Order ID:" + wonum);

			System.out.println("(SCMSFaultBatchWOGeneration) End Parent; WO Creation ; " + currentDate);

			/*
			 * Create Task Work Order
			 */
			System.out.println("(SCMSFaultBatchWOGeneration) Start Task ; WO Creation ; " + currentDate);

			int taskid = 10;
			wosetremote = (WOSetRemote) session.getMboSet("WORKORDER");
			woremote = (WORemote) wosetremote.add();
			woremote.setValue("WO9", "TSTWO");
			woremote.setValue("WOJP1", "TSTWO");
			woremote.setValue("PARENT", wonum);
			woremote.setValue("TASKID", taskid, 11L);
			woremote.setValue("RECTIFY_STATUS", "N");
			woremote.setValue("IsTask", true, 11L);
			woremote.setValue("LOC_TYP", "JUNCTION");
			if (priority != 0) {
				woremote.setValue("WOPRIORITY", priority);
			}

			woremote.setValue("NOTIFY_DT", new Date());
			woremote.setValue("LOCATION", location, 11L);
			woremote.setValue("INTERSEC_NUM", intersec_num, 11L);
			woremote.setValue("REPORTEDBY", username); // set to default
			woremote.setValue("REPT_FAILURECODE", failureCode, 11L); // Reported Failure Class
			woremote.setValue("REPT_PROBLEMCODE", problemCode, 11L); // Reported Problem Code
			woremote.setValue("DESCRIPTION", woRemarks);
			woremote.setValue("REPORTDATE", new Date());
			// woremote.setValue("TASKID_LONGDESCRIPTION", "");
			System.out.println("faultDateTime = " + faultDateTime);
			woremote.setValue("FAULT_DETECT_DT", faultDateTime);
			woremote.setValue("ALARM_ID", "");
			woremote.setValue("REPT_NAM", "");
			woremote.setValue("REPT_DT", "");
			woremote.setValue("REPT_CNTCT_NUM", "");
			woremote.setValue("REPT_TYPE", reptType);
			woremote.setValue("CSO_NAME", "");
			woremote.setValue("IS_CHARGEABLE", "N");
			woremote.setValue("WORKTYPE", "CM");
			woremote.setValue("IS_VERIFIED_PM", "N", 11L);
			woremote.setValue("HAS_FW_WO", "N", 11L);
			woremote.setValue("ENV_COND", "OTHERS");
			woremote.setValue("STATUS", "WAPPR", 11L);
			System.out.println("Saving...");
			wosetremote.save();

			System.out.println("Auto approve..");
			wosetremote = (WOSetRemote) session.getMboSet("WORKORDER");
			wosetremote.setWhere("wonum='" + wonum + "'");
			woremote = (WORemote) wosetremote.getMbo(0);
			woremote.changeStatus("APPR", session.getDate(), "AUTO APPR");
			wosetremote.save();

			System.out.println("(SCMSFaultBatchWOGeneration) End Task ; WO Creation ; " + currentDate);

			System.out.println("(SCMSFaultBatchWOGeneration) Start route ; WO Routing ; " + new java.util.Date());
			wosetremote = (WOSetRemote) session.getMboSet("WORKORDER");
			wosetremote.setWhere("wonum='" + wonum + "'");
			woremote = (WORemote) wosetremote.getMbo(0);
			woremote.initiateWorkflow("AUTO ROUTE");
			wosetremote.save();

			System.out.println("Is record in workflow = " + woremote.isRecordInWorkflow());

			System.out.println("(SCMSFaultBatchWOGeneration) End route ; WO Routing ; " + new java.util.Date());
		} catch (Exception e) {
			wonum = null;
			errorMessage = e.getMessage();
			if (errorMessage != null && errorMessage.trim().length() > 300) {
				errorMessage = errorMessage.substring(0, 300);
			}

			System.out.println("Encountered exception upon creating workorder :" + errorMessage);
		}

		result[0] = wonum;
		result[1] = errorMessage;

		System.out.println("Leaving addWorkorder..");

		return result;
	}

	private static void GetPropertyFile(String path) {
		try {
			/*
			 * Get the time interval of each message from
			 * properties file in umh.properties
			 */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(path + "umh.properties");
			pt.load(configStream);

			host = pt.getProperty("PTY_INT_HOST");
			username = pt.getProperty("PTY_INT_USERNAME");
			encPassword = pt.getProperty("PTY_ENCMAXIMOLOGIN");

			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");

			serverName = pt.getProperty("PTY_DBSERVERNAME");
			portNumber = pt.getProperty("PTY_DBPORTNUMBER");
			sid = pt.getProperty("PTY_DBSID");
			DBusername = pt.getProperty("PTY_DBUSERNAME");

			encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");
			if (encDbPassword != null) {
				dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
				decDbPassword = new String(dec, "UTF8");
			}

			dirLog = pt.getProperty("PTY_DIR_LOG");

			ptyLFGTE8HrsDate = pt.getProperty("PTY_LF_GTE8HRS_DATE");
			ptyLFGTE8HrsStartDay = pt.getProperty("PTY_LF_GTE8HRS_START_DAY");
			ptyLFGTE8HrsEndDay = pt.getProperty("PTY_LF_GTE8HRS_END_DAY");

			ptyLFLT8HrsDate = pt.getProperty("PTY_LF_LT8HRS_DATE");
			ptyLFLT8HrsStartDay = pt.getProperty("PTY_LF_LT8HRS_START_DAY");
			ptyLFLT8HrsEndDay = pt.getProperty("PTY_LF_LT8HRS_END_DAY");

			ptyBOFYWDDate = pt.getProperty("PTY_BOFYWD_DATE");
			ptyBOFYWDStartDay = pt.getProperty("PTY_BOFYWD_START_DAY");
			ptyBOFYWDEndDay = pt.getProperty("PTY_BOFYWD_END_DAY");

			ptyLFThresholdHours = pt.getProperty("LF_THRESHOLD_HOURS");
			if (StringUtils.isEmpty(ptyLFThresholdHours)) {
				// defaulted to 8 hours
				ptyLFThresholdHours = "8";
			}

			ptyBOFYWDThresholdOccurrence = pt.getProperty("BOFYWD_THRESHOLD_OCCURRENCE");
			if (StringUtils.isEmpty(ptyBOFYWDThresholdOccurrence)) {
				// defaulted to 3
				ptyBOFYWDThresholdOccurrence = "3";
			}

			configStream.close();
		} catch (FileNotFoundException e) {
			System.out.println("Encountered FileNotFoundException :" + e.getMessage());
		} catch (IOException ioe) {
			System.out.println("IO Exception error :" + ioe.getMessage());
		}
	}

	private String parseDate(String inputDate, String operator, int numberOfDays) {
		Calendar cal = Calendar.getInstance();
		Date currentDateTime = cal.getTime();
		String returnDateStr = null;

		SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MMM-yyyy");

		if ("SYSDATE".equalsIgnoreCase(inputDate)) {
			cal.setTime(currentDateTime);
		}
		// parse the format
		else {
			try {
				Date date = sdf1.parse(inputDate);
				cal.setTime(date);
			} catch (ParseException e) {
				// set to current date
				cal.setTime(currentDateTime);
			}
		}

		if ("-".equalsIgnoreCase(operator)) {
			cal.add(Calendar.DAY_OF_MONTH, -1 * numberOfDays);
			returnDateStr = sdf1.format(cal.getTime());
		} else if ("+".equalsIgnoreCase(operator)) {
			cal.add(Calendar.DAY_OF_MONTH, numberOfDays);
			returnDateStr = sdf1.format(cal.getTime());
		}

		return returnDateStr;
	}

	private void openMXConnection(MXSession session) throws Exception {
		if (session != null) {
			session.setHost(host);
			session.setUserName(username);
			session.setPassword(decPassword);
			session.setSite("TLS");
			session.connect();
		}
	}
}
