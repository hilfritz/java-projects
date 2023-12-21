package unit;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

import psdi.app.equipment.EquipmentRemote;
import psdi.app.equipment.EquipmentSetRemote;
import psdi.util.MXApplicationException;
import psdi.util.MXSession;
import psdi.util.MXSystemException;

public class CreateEquipment {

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

				String eqnum = "";
				try {
					Statement stmt = con.createStatement();
					ResultSet rs = stmt
							.executeQuery("SELECT eqnum FROM ( SELECT eqnum, eqpt_typ, location FROM  equipment where siteid='"
									+ siteid + "' and parent is null ORDER BY DBMS_RANDOM.RANDOM) WHERE  rownum =1");
					if (rs.next()) {
						eqnum = rs.getString(1);
					}

					rs.close();
					stmt.close();
				} catch (SQLException e) {
					throw new MXApplicationException("SQLException caught on retrieving equipment", e.getMessage());
				} finally {
					if (con != null && !con.isClosed()) {
						con.close();
					}
				}

				updateEquipment(eqnum, session);

			} catch (Throwable t) {
				t.printStackTrace();
				System.out.println("(updateEquipment) MXSystemException " + t.getMessage());
			}
		}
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
			System.out.println("(updateEquipment) IO Exception :" + ioe.getMessage());
		}

	}

	public static boolean updateEquipment(String Asset_Code, MXSession session) throws Exception {

		try {
			/*
			 * Update Equipment
			 */
			System.out.println("(updateEquipment) updating " + Asset_Code + " at " + new java.util.Date());
			boolean getMBO = false;
			int retryGetMBO = 0;
			EquipmentSetRemote mbosetremote = null;
			EquipmentRemote mboremote = null;

			while (!getMBO) {
				try {
					mbosetremote = (EquipmentSetRemote) session.getMboSet("EQUIPMENT");
					mbosetremote.setWhere("EQNUM='" + Asset_Code + "' ");

					mboremote = (EquipmentRemote) mbosetremote.getMbo(0);
					System.out.println("Mbo update..");
					getMBO = true;
				} catch (Exception e) {
					System.out.println("(updateEquipment) Exception upon getting MBO : " + e.getMessage());
					retryGetMBO++;
					if (retryGetMBO >= 5) {
						getMBO = true;
					}
					session.disconnect();
					try {
						Thread.sleep(5000);
						session.connect();
					} catch (InterruptedException ie) {
						System.out.println("(updateEquipment) InterruptedException : " + ie.getMessage());
					}
				}
			}

			if (mboremote != null) {

				mboremote.setValue("DESCRIPTION", mboremote.getString("DESCRIPTION") + "", 11L);

				System.out.println("Before Save Equipment Set ");
				mbosetremote.save();
			}

			return true;
		} catch (MXSystemException mxse) {
			mxse.printStackTrace();
			System.out.println("(updateEquipment) MXSystemException " + mxse.getMessage());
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
