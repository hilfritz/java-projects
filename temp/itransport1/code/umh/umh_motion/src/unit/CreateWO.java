package unit;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Properties;

import psdi.app.workorder.WORemote;
import psdi.app.workorder.WOSetRemote;
import psdi.util.MXApplicationException;
import psdi.util.MXSession;
import psdi.util.MXSystemException;

public class CreateWO {

	private static String Host = new String();
	private static String username = new String();
	private static String encPassword = new String();
	private static String decPassword = new String();

	private static String serverName;
	private static String portNumber;
	private static String dbUsername = "";
	private static String dbPassword = "";
	private static String dbSID = "";

	public static void main(String[] args) {
		MXSession session = MXSession.getSession();

		final String driverName = "oracle.jdbc.driver.OracleDriver";
		String siteid = "";

		GetPropertyFile();

		while (true) {
			final int intNumber = new Double(Math.random() * 4).intValue();
			switch (intNumber) {
			case 0: {
				siteid = "EMAS";
			}
				break;
			case 1: {
				siteid = "EA";
			}
				break;
			case 2: {
				siteid = "TLS";
			}
				break;
			case 3: {
				siteid = "WVT";
			}
				break;
			}

			try {
				Class.forName(driverName);

				session.setHost(Host);
				session.setUserName(username);
				session.setPassword(decPassword);
				session.setSite(siteid);
				session.connect();

				final String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + dbSID;
				final Connection con = DriverManager.getConnection(url, dbUsername, dbPassword);

				String failureCode = "";
				String eqnum = "";
				String eqptType = "";
				String location = "";
				try {
					Statement stmt = con.createStatement();
					ResultSet rs = stmt
							.executeQuery("SELECT failurecode FROM ( SELECT failurecode FROM failurelist  where siteid='"
									+ siteid + "' and parent is null ORDER BY DBMS_RANDOM.RANDOM) WHERE  rownum =1");
					if (rs.next()) {
						failureCode = rs.getString(1);
					}
					rs.close();
					stmt.close();

					stmt = con.createStatement();
					rs = stmt
							.executeQuery("SELECT eqnum, eqpt_typ, location FROM ( SELECT eqnum, eqpt_typ, location FROM  equipment where siteid='"
									+ siteid + "' and parent is null ORDER BY DBMS_RANDOM.RANDOM) WHERE  rownum =1");
					if (rs.next()) {
						eqnum = rs.getString(1);
						eqptType = rs.getString(2);
						location = rs.getString(3);
					}

					rs.close();
					stmt.close();
				} catch (SQLException e) {
					throw new MXApplicationException("SQLException caught on retrievinf equipment", e.getMessage());
				} finally {
					if (con != null && !con.isClosed()) {
						con.close();
					}
				}

				String wo2 = "";
				String reptType = siteid;
				if ("EMAS".equalsIgnoreCase(siteid)) {
					wo2 = "EMWO";
				} else if ("EA".equalsIgnoreCase(siteid)) {
					wo2 = "EAWOCM";
				} else if ("TLS".equalsIgnoreCase(siteid)) {
					wo2 = "TSTWO";
					reptType = "OTHERS";
				} else if ("WVT".equalsIgnoreCase(siteid)) {
					wo2 = "WVTWOCM";
				}

				String time = formatDateTime();

				addworkorder(eqnum, failureCode, "", "", siteid + " MOTION test", "UMH_STERIA", (short) 1, time, time,
						(short) 1, "MOTION Test", "FC", time, "", "", siteid, eqptType, location, "", 0, session,
						reptType, wo2);

			} catch (Throwable t) {
				t.printStackTrace();
				System.out.println("(CreateWO) MXSystemException " + t.getMessage());
			}
		}
	}

	private static String formatDateTime() throws Exception {
		final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

		java.util.Date reportTime = new java.util.Date();
		final String ReportTimeString = sdf.format(reportTime);

		return ReportTimeString;
	}

	public static void GetPropertyFile() {
		try {
			System.out.println("GetProperties");
			/*
			 * Get the time interval of each message from properties file in umh.properties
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

			serverName = pt.getProperty("PTY_DBSERVERNAME");
			portNumber = pt.getProperty("PTY_DBPORTNUMBER");

			dbSID = pt.getProperty("PTY_DBSID");
			dbUsername = pt.getProperty("PTY_DBUSERNAME");

			String encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");
			if (encDbPassword != null) {
				dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
				dbPassword = new String(dec, "UTF8");
			}

			configStream.close();
		} catch (IOException ioe) {
			ioe.printStackTrace();
			System.out.println("(CreateWO) IO Exception :" + ioe.getMessage());
		}

	}

	public static boolean addworkorder(String Asset_Code, String Reported_Failure_Class, String Reported_Problem_Code,
			String Alarm_ID, String WO_Description, String Reported_By, short Origin, String ReportTimeString,
			String AlarmStartTimeString, short Priority, String Remarks, String Caller_Name, String CallerTimeString,
			String Caller_Contact_No, String CSO_Name, String Site, String eqptTyp, String location, String loc_typ,
			int EMSeqNo, MXSession session, String ReptType, String wo2) throws Exception {

		String wonum = new String();
		try {
			/*
			 * Create Work Order
			 */
			System.out.println("(CreateWO) Start Parent ; WO Creation ; " + new java.util.Date());
			boolean getMBO = false;
			int retryGetMBO = 0;
			WOSetRemote mbosetremote = null;
			WORemote mboremote = null;

			while (!getMBO) {
				try {
					mbosetremote = (WOSetRemote) session.getMboSet("WORKORDER");
					mboremote = (WORemote) mbosetremote.addAtEnd();
					System.out.println("Mbo add..");
					getMBO = true;
				} catch (Exception e) {
					System.out.println("(CreateWO) Exception upon MBO add : " + e.getMessage());
					retryGetMBO++;
					if (retryGetMBO >= 5) {
						getMBO = true;
					}
					session.disconnect();
					try {
						Thread.sleep(5000);
						session.connect();
					} catch (InterruptedException ie) {
						System.out.println("(CreateWO) InterruptedException : " + ie.getMessage());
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
			System.out.println("Priority " + Priority);
			if (Priority != 0) {
				mboremote.setValue("WOPRIORITY", Priority);
				System.out.println("Priority mboremote.setValue(WOPRIORITY,Priority);" + Priority);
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
			System.out.println("REPT_TYPE " + ReptType);
			mboremote.setValue("REPT_TYPE", ReptType);
			System.out.println("CSO_NAME " + CSO_Name);
			mboremote.setValue("CSO_NAME", CSO_Name);
			mboremote.setValue("WORKTYPE", "CM");
			mboremote.setValue("RECTIFY_STATUS", "N");
			mboremote.setValue("IS_CHARGEABLE", "N");
			// mboremote.setValue("ENV_COND","OTHERS", 11L);
			mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
			mboremote.setValue("HAS_FW_WO", "N", 11L);
			wonum = mboremote.getString("WONUM");

			mbosetremote.save();
			System.out.println("(CreateWO) End Parent ; WO Creation [" + wonum + "]; " + new java.util.Date());

			/*
			 * Create Task Work Order
			 */
			System.out.println("(CreateWO) Start Task ; WO Creation ; " + new java.util.Date());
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
				System.out.println("TASK Priority = " + Priority);
			}
			System.out.println("TASK Priority " + Priority);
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
			System.out.println("Before Save Set ");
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
			System.out.println("(CreateWO) End Task ; WO Creation ; " + new java.util.Date());
			System.out.println("(CreateWO) Start route ; WO Routing ; " + new java.util.Date());
			mbosetremote = (WOSetRemote) session.getMboSet("WORKORDER");
			mbosetremote.setWhere("wonum='" + wonum + "'");
			mboremote = (WORemote) mbosetremote.getMbo(0);
			mboremote.initiateWorkflow("AUTO ROUTE");
			mbosetremote.save();
			System.out.println("(CreateWO) End route ; WO Routing ; " + new java.util.Date());

			System.out.println("Date/Time Creation :" + new java.util.Date());
			System.out.println("Work Order ID:" + wonum);

			return true;
		} catch (MXSystemException mxse) {
			mxse.printStackTrace();
			System.out.println("(CreateWO) MXSystemException " + mxse.getMessage());
			return false;
		}
	}

	private static boolean checkNullValue(String str) {
		if (str == null || "".equalsIgnoreCase(str) || "null".equalsIgnoreCase(str)) {
			return true;
		}

		return false;
	}
}
