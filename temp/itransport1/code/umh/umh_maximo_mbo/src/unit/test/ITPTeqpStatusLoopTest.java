package unit.test;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;
import psdi.util.MXSession;

public class ITPTeqpStatusLoopTest extends TestCase {
	private Class classObj = null;

	public ITPTeqpStatusLoopTest(String name) {
		super.setName(name);
	}

	public static void main(String[] args) {
		junit.textui.TestRunner.run(ITPTeqpStatusLoopTest.suite());
	}

	public static Test suite() {
		TestSuite suite = new TestSuite("Run all tests");
		/*
		 * suite.addTest(new ITPTeqpStatusLoopTest("testAutoACK") {
		 * protected void runTest() {
		 * testAutoACK();
		 * }
		 * });
		 * suite.addTest(new ITPTeqpStatusLoopTest("testEqStatusCreateWO") {
		 * protected void runTest() {
		 * testEqStatusCreateWO();
		 * }
		 * });
		 * suite.addTest(new ITPTeqpStatusLoopTest("testUpdateEqStatus") {
		 * protected void runTest() {
		 * testUpdateEqStatus();
		 * }
		 * });
		 */

		suite.addTest(new ITPTeqpStatusLoopTest("retrievedFromInterfaceTable") {
			protected void runTest() {
				retrievedFromInterfaceTable();
			}
		});
		return suite;
	}

	public void setUp() {
		try {
			classObj = Class.forName("ITPTeqpStatusLoop");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public void retrievedFromInterfaceTable() {
		try {
			Method alarmOpen = classObj.getMethod("ITPTEqpStatus", new Class[] {});
			alarmOpen.invoke(classObj, new Object[] {});
		} catch (SecurityException e) {
			e.printStackTrace();
		} catch (NoSuchMethodException e) {
			e.printStackTrace();
		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			e.printStackTrace();
		}
	}

	public void testUpdateEqStatus() {
		String WOID = "";
		String EqStatus = "";
		String Site = "";
		Date DetectedTimeD = null;

		try {
			MXSession session = MXSession.getSession();

			Method createWO = classObj.getMethod("UpdateEqStatus", new Class[] { String.class, String.class,
					String.class, Date.class, MXSession.class });

			Object obj = createWO.invoke(classObj, new Object[] { WOID, EqStatus, Site, DetectedTimeD, session });

			System.out.println("Return status = " + (String) obj);
			assertTrue("Error upon update equipment status", !"NOTUPD".equalsIgnoreCase((String) obj));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void testEqStatusCreateWO() {
		String EqStatus = "";
		String EquipmentCode = "";
		String Site = "";
		Date DetectedTimeD = null;
		String eqpt_typ = "";
		String failureClass = "";
		String problemCode = "";

		try {
			MXSession session = MXSession.getSession();

			Method createWO = classObj.getMethod("EqStatusCreateWO", new Class[] { String.class, String.class,
					String.class, Date.class, String.class, String.class, String.class, MXSession.class });

			Object obj = createWO.invoke(classObj, new Object[] { new String(EqStatus), EquipmentCode, Site,
					DetectedTimeD, eqpt_typ, failureClass, problemCode, session });

			System.out.println("Return status = " + (String) obj);
			assertTrue("Error upon creating workorder", !"NOTUPD".equalsIgnoreCase((String) obj));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void testAutoACK() {
		String wonum = "";
		String assignID = "";
		String siteID = "TLS";
		String EquipmentCode = "";
		String problemCode = "";

		try {
			MXSession session = MXSession.getSession();

			Method propertyFile = classObj.getMethod("GetPropertyFile", new Class[] {});
			propertyFile.invoke(classObj, new Object[] {});

			Method wfDescription = classObj.getMethod("getWFDescription", new Class[] { String.class });
			String WFDescription = (String) wfDescription.invoke(classObj, new Object[] { problemCode });

			if ("ITPTLINK".equalsIgnoreCase(EquipmentCode)) {
				siteID = "EMAS";
			}

			/** Initializing the driver **/
			Method connectionMethod = classObj.getMethod("getDBConnection", new Class[] {});
			Connection connection = (Connection) connectionMethod.invoke(classObj, new Object[] {});
			System.out.println("Connection = " + connection);

			if (connection != null) {
				PreparedStatement pstmt = connection.prepareStatement("SELECT WONUM,ASSIGNID,SITEID "
						+ "FROM UMH_SMS_WORKFLOW " + "WHERE WONUM='" + wonum + "'");
				ResultSet rset1 = pstmt.executeQuery();

				String WFID = "";
				if (rset1.next()) {
					// WONum = rset1.getString(1);
					WFID = rset1.getString(2);
					PreparedStatement pstmt1 = connection.prepareStatement("SELECT ASSIGNSTATUS,ASSIGNID "
							+ "FROM MAXIMO.WFASSIGNMENT " + "WHERE WFID='" + WFID + "' AND "
							+ "ASSIGNCODE='USR_INT' AND " + "RECORDKEY='" + wonum + "' AND " + "DESCRIPTION='"
							+ WFDescription.trim() + "' AND " + "SITEID='" + siteID + "'");

					ResultSet rset2 = pstmt1.executeQuery();
					if (rset2.next()) {
						assignID = rset2.getString(2);
					}
					rset2.close();
					pstmt1.close();

				}
				rset1.close();
				pstmt.close();
				connection.close();
			}

			System.out.println("invoking AutoAck");
			Method autoACK = classObj.getMethod("AutoACK", new Class[] { String.class, String.class, MXSession.class });

			Object obj = autoACK.invoke(classObj, new Object[] { new String(assignID), siteID, session });

			System.out.println("Return status = " + ((Boolean) obj).booleanValue());
			assertTrue("Error upon acknowledged the workorder", ((Boolean) obj).booleanValue());
		} catch (SecurityException e) {
			e.printStackTrace();
		} catch (NoSuchMethodException e) {
			e.printStackTrace();
		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
