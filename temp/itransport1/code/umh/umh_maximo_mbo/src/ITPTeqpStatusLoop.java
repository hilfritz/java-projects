/*
 * Filename: ITPTeqpStatusLoop.java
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

public class ITPTeqpStatusLoop extends Thread {
	/**
	 * This is a forever loop function to look for Equipment Status record
	 * which have not been processed. It will get the records from
	 * ITPT_EQPSTATUS_TEMP_T table which the processedOK flag is false.
	 * It will update the processedOK flag to true after
	 * it sent to MAXIMO.
	 * 
	 * @Author Thien Thau Huang
	 * @Date Created 24 Nov 2004
	 * @Delivery Tag $Tag: $
	 * @CVS $Revision: 1.9 $
	 * @Date Modified $Date: 2005/08/04 06:49:22 $
	 * @Modify By $Author: thauhuang $
	 * @Revision History $Log: ITPTeqpStatusLoop.java,v $
	 * @Revision History Revision 1.9 2005/08/04 06:49:22 thauhuang
	 * @Revision History athau20050803 : To get the unique pair of up and down status of each equipment. This is to make
	 *           sure it get and update the work order id correctly if there is 2 pair of up and down equipment receive
	 *           in a short
	 *           time.
	 * @Revision History
	 * @Revision History Revision 1.8 2005/08/02 03:08:51 thauhuang
	 * @Revision History athau20050802 : PRID : FF_EM_011 - To get the work order id after each successful creation and
	 *           route of the work order. Thus when the next eqp status up received, it will retrieve the recent eqp
	 *           status down
	 *           work order id.
	 * @Revision History
	 * @Revision History Revision 1.7 2005/07/14 03:34:52 thauhuang
	 * @Revision History athau20050707 : remove test data "injured" word.
	 * @Revision History
	 * @Revision History Revision 1.6 2005/05/30 00:21:52 thauhuang
	 * @Revision History athau20050530 : add directory path for the log files
	 * @Revision History
	 * @Revision History Revision 1.5 2005/05/05 09:56:33 thauhuang
	 * @Revision History athau20050505 : add cvs log comment.
	 * @Revision History remove debugging line.
	 * @Revision History
	 */

	private static String sleepTime = "2000";
	private static String serverName = new String();
	private static String portNumber = new String();
	private static String sid = new String();
	private static String DBusername = new String();
	private static String encDbPassword = new String();
	private static String decDbPassword = new String();

	private static String EquipmentCode = new String();
	private static String WFDescriptionFTPEQTI = new String();
	private static String WFDescriptionFTPDAPB = new String();
	private static String WFDescriptionFTPSCMS = new String();

	private static String WFDescriptionSMS = new String();
	private static String WFDescriptionEMASLINK = new String();
	private static String WFDescriptionGLIDELINK = new String();
	private static String WFDescriptionSTAGING = new String();
	private static String WFDescriptionEALINK = new String();
	private static String WFDescriptionPGSLINK = new String();
	private static String WFDescriptionSTLINK = new String();
	private static String WFDescriptionTCSLINK = new String();
	private static String WFDescriptionUMHLINK = new String();

	private static String umhEquipmentCode = "";
	private static String umhFailureCode = "";
	private static String umhProblemCode = "";

	// Log4J Logger
	private static final Logger logger = Logger.getLogger(ITPTeqpStatusLoop.class);

	public static void ITPTEqpStatus() {
		Connection connection = null;

		int eqpStatusSeq = 0;
		boolean disabled = false;

		GetPropertyFile();

		MXSession session = MXSession.getSession();

		try {
			boolean updWO = false;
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

			SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

			logger.debug("(ITPTeqpStatusLoop) Start fetch from database ; " + new java.util.Date());

			String SQLstatement = new String();

			SQLstatement = "ALTER SESSION SET NLS_DATE_FORMAT = 'DD-MM-YYYY HH24:MI:SS'";
			statement.executeUpdate(SQLstatement);

			PreparedStatement pstmt = connection.prepareStatement("SELECT "
					+ "STATUS,EQUIPMENT_CODE,DETECTED_TIME,WORK_ORDER_ID,EQPSTATUSSEQ,FAILURECLASS,PROBLEMCODE "
					+ "FROM ITPT_EQPSTATUS_TEMP_T WHERE PROCESSEDOK='false' ORDER BY LOGDATETIME");

			ResultSet rset = pstmt.executeQuery();

			while (rset.next()) {
				disabled = false;
				String Status = rset.getString(1);
				EquipmentCode = rset.getString(2).toUpperCase();

				long DetectedTime = sdf1.parse(rset.getString(3)).getTime();
				java.util.Date DetectedTimeD = new java.util.Date(DetectedTime);

				String WORK_ORDER_ID = new String();
				String failureClass = new String();
				String problemCode = new String();
				eqpStatusSeq = rset.getInt(5);
				failureClass = rset.getString(6);
				problemCode = rset.getString(7);

				if ("true".equalsIgnoreCase(Status)) {
					final String sql = "SELECT WORK_ORDER_ID,EQPSTATUSSEQ "
							+ "FROM ITPT_EQPSTATUS_TEMP_T WHERE EQUIPMENT_CODE='" + EquipmentCode + "' "
							+ "AND PROCESSEDOK='true' AND "
							+ "STATUS='false' AND LOGDATETIME = (SELECT MAX(LOGDATETIME) "
							+ "FROM ITPT_EQPSTATUS_TEMP_T WHERE EQUIPMENT_CODE ='" + EquipmentCode + "' AND "
							+ "STATUS='false' AND PROCESSEDOK='true')";
					logger.debug("(ITPTeqpStatusLoop) sql=" + sql);

					PreparedStatement p1stmt = connection.prepareStatement(sql);

					ResultSet r1set = p1stmt.executeQuery();
					if (r1set.next()) {
						WORK_ORDER_ID = r1set.getString(1);
						int statusSeq = r1set.getInt(2);

						SQLstatement = "UPDATE ITPT_EQPSTATUS_TEMP_T SET WORK_ORDER_ID='" + WORK_ORDER_ID + "' "
								+ "WHERE EQPSTATUSSEQ ='" + statusSeq + "'";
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

				WFDescription = getWFDescription(problemCode);

				// Suharman 12/01/2010 - Create workorder with new equipment code
				if (EquipmentCode.equalsIgnoreCase(umhEquipmentCode)) {
					logger.info("(ITPTeqpStatusLoop) Equipment Code = " + umhEquipmentCode);
					logger.info("(ITPTeqpStatusLoop) Failure Code = " + umhFailureCode);
					logger.info("(ITPTeqpStatusLoop) Problem Code = " + umhProblemCode);

					SiteID = "EMAS";
					eqpt_typ = "OTHERS";
					EquipmentCode = umhEquipmentCode;
					failureClass = umhFailureCode;
					problemCode = umhProblemCode;
				}

				/*
				 * Retrieve the SiteID from MAXIMO.EQUIPMENT Table
				 */
				pstmt = connection.prepareStatement("SELECT SITEID, EQPT_TYP, DISABLED FROM MAXIMO.EQUIPMENT "
						+ "WHERE EQNUM LIKE '" + EquipmentCode.trim() + "'");
				ResultSet rset1 = pstmt.executeQuery();

				boolean found = rset1.next();
				logger.debug("(ITPTeqpStatusLoop) Record ?" + found);
				logger.info("(ITPTeqpStatusLoop) Equipment Code = " + EquipmentCode);

				if (found) {
					SiteID = rset1.getString(1);
					eqpt_typ = rset1.getString(2);
					disabled = "Y".equalsIgnoreCase(rset1.getString(3));
				}
				logger.info("(ITPTeqpStatusLoop) Site= " + SiteID + ", EqptType= " + eqpt_typ + ", disabled= "
						+ disabled);

				// Technical alarms received for disabled equipment shall be ignored by UMH
				if (disabled) {
					logger.info("(ITPTeqpStatusLoop) EquipmentCode=" + EquipmentCode
							+ " is disabled thus skip the creation of workorder.");

					String sqlUpdate = "UPDATE ITPT_EQPSTATUS_TEMP_T SET PROCESSEDOK='skip' WHERE EQPSTATUSSEQ ='"
							+ eqpStatusSeq + "'";

					Statement stmt = connection.createStatement();
					stmt.execute(sqlUpdate);
					stmt.close();

					continue;
				}

				if (rset1 != null)
					rset1.close();
				if (pstmt != null)
					pstmt.close();

				/*
				 * Update MAXIMO database based on Equipment Code
				 * Need to set the flag in the MAXIMO
				 * Set the ProcessedOK to true to indicate
				 * it has been processed.
				 */
				logger.info("(ITPTeqpStatusLoop) WORK_ORDER_ID = " + WORK_ORDER_ID);
				String WOID = new String();
				if ("false".equalsIgnoreCase(Status)) {
					WOID = EqStatusCreateWO(Status, EquipmentCode, SiteID, DetectedTimeD, eqpt_typ, failureClass,
							problemCode, session);
					updWO = true;
					logger.info("(ITPTeqpStatusLoop) Work Order ID = " + WOID);
				} else if ("true".equalsIgnoreCase(Status) && WORK_ORDER_ID != null
						&& !WORK_ORDER_ID.equalsIgnoreCase("null")) {
					/*
					 * Get the AssignID for Auto ACK
					 */
					pstmt = connection.prepareStatement("SELECT WONUM,ASSIGNID,SITEID FROM UMH_SMS_WORKFLOW "
							+ "WHERE WONUM='" + WORK_ORDER_ID + "'");
					rset1 = pstmt.executeQuery();

					logger.info("WFDescription = " + WFDescription);
					String WFID = new String();
					String AssignID = new String();
					if (rset1.next()) {
						WFID = rset1.getString(2);

						final String sql1 = "SELECT ASSIGNSTATUS,ASSIGNID FROM MAXIMO.WFASSIGNMENT WHERE WFID='" + WFID
								+ "' AND ASSIGNCODE='USR_INT' AND RECORDKEY='" + WORK_ORDER_ID + "' AND "
								+ "DESCRIPTION='" + WFDescription.trim() + "' AND SITEID='" + SiteID + "'";
						logger.debug(sql1);

						PreparedStatement pstmt1 = connection.prepareStatement(sql1);
						ResultSet rset2 = pstmt1.executeQuery();

						if (rset2.next()) {
							AssignID = rset2.getString(2);
						}
						rset2.close();
						pstmt1.close();

					}
					rset1.close();

					logger.info("ASSIGNID = " + AssignID);
					WOID = UpdateEqStatus(WORK_ORDER_ID, Status, SiteID, DetectedTimeD, session);

					updWO = AutoACK(AssignID, SiteID, session);
				} else if ("true".equalsIgnoreCase(Status)
						&& (WORK_ORDER_ID == null || WORK_ORDER_ID.equalsIgnoreCase("null"))) {
					WOID = "";
					updWO = true;
					logger.info("Status is true and work order is null");
				}

				if (!"NOTUPD".equalsIgnoreCase(WOID) && updWO) {
					SQLstatement = "UPDATE ITPT_EQPSTATUS_TEMP_T SET " + "PROCESSEDOK='true', WORK_ORDER_ID='" + WOID
							+ "'" + "WHERE EQPSTATUSSEQ ='" + eqpStatusSeq + "'";
					logger.debug(SQLstatement);
					statement = connection.createStatement();
					statement.execute(SQLstatement);
				} else if ("NOTUPD".equalsIgnoreCase(WOID) || !updWO) {
					SQLstatement = "UPDATE ITPT_EQPSTATUS_TEMP_T SET " + "PROCESSEDOK='excep', WORK_ORDER_ID='" + WOID
							+ "'" + "WHERE EQPSTATUSSEQ ='" + eqpStatusSeq + "'";
					logger.debug(SQLstatement);
					statement = connection.createStatement();
					statement.execute(SQLstatement);
				}

				Thread.sleep(Integer.parseInt(sleepTime));
			}

			rset.close();
			rset = null;
			pstmt.close();

			/*
			 * Close all connection
			 */
			statement.close();
			connection.close();
		} catch (Exception e) {
			try {
				logger.debug("(ITPTeqpStatusLoop) Exception " + e);
				logger.error("(ITPTeqpStatusLoop) Date :" + new java.util.Date() + " - Exception Error :" + e);
				logger.error("(ITPTeqpStatusLoop) EQP Seq Num :" + eqpStatusSeq);

				String SQLstatement = "UPDATE ITPT_EQPSTATUS_TEMP_T SET " + "PROCESSEDOK='error' "
						+ "WHERE EQPSTATUSSEQ ='" + eqpStatusSeq + "'";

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
				logger.error("(ITPTeqpStatusLoop) SQL Exception :" + sqle);
			}
		} finally {
			System.gc();
		}
	}// end public static void main(String []args)

	public static String UpdateEqStatus(String WOID, String EqStatus, String Site, java.util.Date DetectedTimeD,
			MXSession session) throws Exception {
		String Host = new String();
		String username = new String();
		String encPassword = new String();
		String decPassword = new String();

		try {
			/*
			 * Get the time interval of each message from
			 * properties file in umh.properties
			 */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
			Host = pt.getProperty("PTY_INT_HOST");
			username = pt.getProperty("PTY_INT_USERNAME");
			// password = pt.getProperty("PTY_INT_LOGIN");
			logger.debug("Host :" + Host);
			encPassword = pt.getProperty("PTY_ENCMAXIMOLOGIN");
			logger.debug("Host :" + Host);

			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
			configStream.close();
		} catch (IOException ioe) {
			logger.error("IO Exception :" + ioe);
		}

		String wonum = new String();
		try {
			// if(!session.isConnected()){
			session.setHost(Host);
			session.setUserName(username);
			session.setPassword(decPassword);
			session.setSite(Site);
			session.connect();
			String s2 = session.getURLAsString();

			logger.debug(s2);
			// }

			java.util.Date date1 = new java.util.Date();
			logger.info("(ITPTeqpStatusLoop) Current Date/Time: " + date1);
			wonum = WOID;
			/*
			 * Set Equipment Status to up
			 * Set Alarm Close Time for the Equipment
			 */
			WOSetRemote mbosetremote = (WOSetRemote) session.getMboSet("WORKORDER");
			mbosetremote.setWhere("wonum='" + wonum + "'");
			WORemote mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.setValue("ALARM_ClOSE_TIME", DetectedTimeD);
			mbosetremote.save();

			mbosetremote.setWhere("parent='" + wonum + "'");
			mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.setValue("ALARM_ClOSE_TIME", DetectedTimeD);
			mbosetremote.save();

			logger.info("(ITPTeqpStatusLoop) finish update parent :" + wonum + " " + new java.util.Date());

			return wonum;
		} catch (MXSystemException mxse) {
			logger.error("(ITPTeqpStatusLoop) MXSystemException : ", mxse);
			session.disconnect();
			return "NOTUPD";
		}
	}

	public static String EqStatusCreateWO(String EqStatus, String EquipmentCode, String Site,
			java.util.Date DetectedTimeD, String eqpt_typ, String failureClass, String problemCode, MXSession session)
			throws Exception {
		logger.debug("Entering EqStatusCreateWO..");

		String Host = new String();
		String username = new String();
		String encPassword = new String();
		String decPassword = new String();

		try {
			/*
			 * Get the time interval of each message from
			 * properties file in umh.properties
			 */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
			Host = pt.getProperty("PTY_INT_HOST");
			username = pt.getProperty("PTY_INT_USERNAME");
			// password = pt.getProperty("PTY_INT_LOGIN");
			logger.debug("Host :" + Host);
			encPassword = pt.getProperty("PTY_ENCMAXIMOLOGIN");
			logger.debug("Host :" + Host);

			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
		} catch (IOException ioe) {
			logger.error("(ITPTeqpStatusLoop) IO Exception :", ioe);
		}

		String wonum = new String();
		try {
			session.setHost(Host);
			session.setUserName(username);
			session.setPassword(decPassword);
			session.setSite(Site);
			session.connect();
			String s2 = session.getURLAsString();

			logger.debug(s2);

			java.util.Date date1 = new java.util.Date();
			logger.info("Current Date/Time: " + date1);

			/*
			 * Create Work Order
			 */
			WOSetRemote mbosetremote = (WOSetRemote) session.getMboSet("WORKORDER");
			WORemote mboremote = (WORemote) mbosetremote.addAtEnd();

			wonum = mboremote.getString("WONUM");
			logger.debug("wonum = " + wonum);

			mboremote.setValue("wo2", "EMWO", 11L);
			mboremote.setValue("EQPT_TYP", eqpt_typ.toUpperCase(), 11L);
			mboremote.setValue("EQNUM", EquipmentCode.toUpperCase(), 11L);
			mboremote.setValue("FAULT_DETECT_DT", DetectedTimeD, 11L);
			mboremote.setValue("RECTIFY_STATUS", "N", 11L);
			mboremote.setValue("REPT_FAILURECODE", failureClass, 11L);
			mboremote.setValue("REPT_PROBLEMCODE", problemCode, 11L);
			mboremote.setValue("DESCRIPTION", problemCode, 11L);
			mboremote.setValue("ENV_COND", "OTHERS", 11L);
			mboremote.setValue("WORKTYPE", "CM", 11L);
			mbosetremote.save();

			/*
			 * Create Task Work Order
			 */
			int taskid = 10;
			mboremote = (WORemote) mbosetremote.add();
			mboremote.setValue("wo2", "EMWO", 11L);
			mboremote.setValue("ISTASK", true, 11L);
			mboremote.setValue("TASKID", taskid, 11L);
			mboremote.setValue("PARENT", wonum, 11L);

			mboremote.setValue("EQPT_TYP", eqpt_typ.toUpperCase());
			mboremote.setValue("EQNUM", EquipmentCode.toUpperCase());
			mboremote.setValue("FAULT_DETECT_DT", DetectedTimeD);
			mboremote.setValue("RECTIFY_STATUS", "N");
			mboremote.setValue("REPT_FAILURECODE", failureClass);
			mboremote.setValue("REPT_PROBLEMCODE", problemCode);
			mboremote.setValue("DESCRIPTION", problemCode);
			mboremote.setValue("ENV_COND", "OTHERS");
			mboremote.setValue("WORKTYPE", "CM");
			mbosetremote.save();

			/*
			 * Change Status
			 */
			logger.info("(ITPTeqpStatusLoop) Change Status");
			logger.info("(ITPTeqpStatusLoop) =============");
			mbosetremote = (WOSetRemote) session.getMboSet("WORKORDER");
			mbosetremote.setWhere("wonum='" + wonum + "'");
			mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.changeStatus("APPR", session.getDate(), "AUTO APPR");
			mbosetremote.save();

			logger.info("change status " + wonum);

			/*
			 * Initiate Workflow
			 */
			logger.info("(ITPTeqpStatusLoop) Initiate Workflow");
			logger.info("(ITPTeqpStatusLoop) =================");
			mbosetremote = (WOSetRemote) session.getMboSet("WORKORDER");
			mbosetremote.setWhere("wonum='" + wonum + "'");
			mboremote = (WORemote) mbosetremote.getMbo(0);
			logger.debug("(ITPTeqpStatusLoop) initiateWorkflow 1 :");
			mboremote.initiateWorkflow("EQUIPMENT DOWN");
			logger.debug("(ITPTeqpStatusLoop) initiateWorkflow 2 :");
			mbosetremote.save();

			logger.info("(ITPTeqpStatusLoop) End Create WO" + new java.util.Date());

			return wonum;
		} catch (MXSystemException mxse) {
			logger.error("(ITPTeqpStatusLoop) MXSystemException : ", mxse);
			session.disconnect();
			return "NOTUPD";
		}
	}

	public static boolean AutoACK(String assignID, String siteID, MXSession session) throws Exception {
		String Host = new String();
		String username = new String();
		String encPassword = new String();
		String decPassword = new String();
		try {
			/*
			 * Get the time interval of each message from
			 * properties file in umh.properties
			 */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
			Host = pt.getProperty("PTY_INT_HOST");
			username = pt.getProperty("PTY_INT_USERNAME");
			logger.debug("Host :" + Host);

			encPassword = pt.getProperty("PTY_ENCMAXIMOLOGIN");
			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
		} catch (IOException ioe) {
			logger.error("(ITPTeqpStatusLoop) IOException : ", ioe);
		}

		try {
			// if(!session.isConnected()){
			session.setHost(Host);
			session.setUserName(username);
			session.setPassword(decPassword);
			session.setSite(siteID);
			session.connect();
			// String s2 = session.getURLAsString();
			// }

			psdi.workflow.WFAssignmentSetRemote wfassignmentsetremote = (psdi.workflow.WFAssignmentSetRemote) session
					.getMboSet("WFASSIGNMENT");
			wfassignmentsetremote.setWhere("ASSIGNID='" + assignID + "'");
			psdi.workflow.WFAssignmentRemote wfassignmentremote = (psdi.workflow.WFAssignmentRemote) wfassignmentsetremote
					.getMbo(0);

			psdi.workflow.WFInstanceRemote wfinstanceremote = (psdi.workflow.WFInstanceRemote) wfassignmentremote
					.getWFInstance();

			psdi.workflow.WFActionSetRemote wfactionsetremote = (psdi.workflow.WFActionSetRemote) session
					.getMboSet("WFACTION");

			int processid = wfassignmentremote.getInt("processid");
			// System.out.println(processid);
			String processrev = wfassignmentremote.getString("processrev");
			// System.out.println(processrev);
			String nodeid = wfassignmentremote.getString("nodeid");
			// System.out.println(nodeid);
			String sqlquery = "ProcessId = " + processid + "";
			sqlquery += " AND ProcessRev = '" + processrev + "'";
			sqlquery += " AND ActionValue = 'ACCEPT'";
			sqlquery += " AND OwnerNodeId = '" + nodeid + "'";

			wfactionsetremote.setWhere(sqlquery);

			psdi.workflow.WFActionRemote wfactionremote = (psdi.workflow.WFActionRemote) wfactionsetremote.getMbo(0);
			// System.out.println(wfactionremote.getString("actionid"));
			// System.out.println(wfactionremote.getString("ownernodeid"));

			WFMboRemote wfmbo = wfinstanceremote.getWFMbo();
			// System.out.println(wfmbo.getInternalStatus());
			wfmbo.completeWorkflowAssignment(wfassignmentremote.getString("assignid"), wfactionremote
					.getString("actionid"), "");

			wfassignmentsetremote.save();

			logger.info("ROUTE SUCCESSFUL" + new java.util.Date());
			return true;
		} catch (MXSystemException mxse) {
			logger.error("(ITPTeqpStatusLoop) MXSystemException : ", mxse);
			session.disconnect();
			return false;
		}
	}

	public static String getWFDescription(String problemCode) {
		String WFDescription = "";

		if ("STAGING".equalsIgnoreCase(EquipmentCode)) {
			WFDescription = WFDescriptionSTAGING;
		} else if ("EMASLINK".equalsIgnoreCase(EquipmentCode)) {
			WFDescription = WFDescriptionEMASLINK;
		} else if ("GLIDELINK".equalsIgnoreCase(EquipmentCode)) {
			WFDescription = WFDescriptionGLIDELINK;
		} else if ("EALINK".equalsIgnoreCase(EquipmentCode)) {
			WFDescription = WFDescriptionEALINK;
		} else if ("PGSLINK".equalsIgnoreCase(EquipmentCode)) {
			WFDescription = WFDescriptionPGSLINK;
		} else if ("STLINK".equalsIgnoreCase(EquipmentCode)) {
			WFDescription = WFDescriptionSTLINK;
		} else if ("TCSLINK".equalsIgnoreCase(EquipmentCode)) {
			WFDescription = WFDescriptionTCSLINK;
		} else if ("SMSSERVICE".equalsIgnoreCase(EquipmentCode)) {
			WFDescription = WFDescriptionSMS;
		} else if ("FTPFAIL".equalsIgnoreCase(EquipmentCode)) {
			if ("EQTI".equalsIgnoreCase(problemCode)) {
				WFDescription = WFDescriptionFTPEQTI;
			} else if ("DAPB".equalsIgnoreCase(problemCode)) {
				WFDescription = WFDescriptionFTPDAPB;
			} else if ("SCMS".equalsIgnoreCase(problemCode)) {
				WFDescription = WFDescriptionFTPSCMS;
			}
		}
		// Suharman 12/01/2010 - Create workorder with new equipment code
		else if (EquipmentCode.equalsIgnoreCase(umhEquipmentCode)) {
			WFDescription = WFDescriptionUMHLINK;
		}

		return WFDescription;
	}

	public static void GetPropertyFile() {
		try {
			/*
			 * Get the time interval of each message from
			 * properties file in umh.properties
			 */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);

			sleepTime = pt.getProperty("PTY_EQPSLEEP_TIME");
			serverName = pt.getProperty("PTY_DBSERVERNAME");
			portNumber = pt.getProperty("PTY_DBPORTNUMBER");
			sid = pt.getProperty("PTY_DBSID");
			DBusername = pt.getProperty("PTY_DBUSERNAME");

			encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");

			umhEquipmentCode = pt.getProperty("PTY_UMH_EQUIPMENTCODE");
			umhFailureCode = pt.getProperty("PTY_UMH_FAILURECODE");
			umhProblemCode = pt.getProperty("PTY_UMH_PROBLEMCODE");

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
			WFDescriptionSTLINK = pt.getProperty("PTY_WFDESCRIPTIONEQPSTLINK");

			WFDescriptionSTAGING = pt.getProperty("PTY_WFDESCRIPTIONEQPSTAGING");

			WFDescriptionUMHLINK = pt.getProperty("PTY_WFDESCRIPTIONEQPUMHLINK");

			WFDescriptionTCSLINK = pt.getProperty("PTY_WFDESCRIPTIONEQPTCSLINK");

			// dirLog = pt.getProperty("PTY_DIR_LOG");
			configStream.close();
		} catch (IOException ioe) {
			logger.error("(ITPTeqpStatusLoop) IO Exception : ", ioe);
		}
	}

	public static Connection getDBConnection() throws Exception {
		String driverName = "oracle.jdbc.driver.OracleDriver";
		Class.forName(driverName);
		String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
		return DriverManager.getConnection(url, DBusername, decDbPassword);
	}
}// end ITPTeqpStatusLoop class