package unit.test;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;
import psdi.util.MXSession;

public class GLIDEalarmOpenLoopTest extends TestCase {
	private Class classObj = null;

	public GLIDEalarmOpenLoopTest(String name) {
		super.setName(name);
	}

	public static void main(String[] args) {
		junit.textui.TestRunner.run(GLIDEalarmOpenLoopTest.suite());
	}

	public static Test suite() {
		TestSuite suite = new TestSuite("Run all tests");
		/*
		 * suite.addTest(new GLIDEalarmOpenLoopTest("testAddWorkorder") {
		 * protected void runTest() {
		 * testAddWorkorder();
		 * }
		 * });
		 */

		suite.addTest(new GLIDEalarmOpenLoopTest("retrievedFromInterfaceTable") {
			protected void runTest() {
				retrievedFromInterfaceTable();
			}
		});
		return suite;
	}

	public void setUp() {
		try {
			classObj = Class.forName("GLIDEalarmOpenLoop");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public void retrievedFromInterfaceTable() {
		try {
			Method alarmOpen = classObj.getMethod("GLAlarmOpen", new Class[] {});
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

	public void testAddWorkorder() {
		String Asset_Code = "0353";
		String Reported_Failure_Class = "CONTL";
		String Reported_Problem_Code = "ST";
		String Alarm_ID = "CI_IWA_1307417156";
		String WO_Description = "Stop Talking. NCST";
		String Reported_By = "FC";
		short Origin = 1004;
		// in yyyy-MM-dd HH:mm:ss format
		String ReportTimeString = "2011-06-07 11:26:03";
		// in yyyy-MM-dd HH:mm:ss format
		String AlarmStartTimeString = "2011-06-07 11:25:57";
		short Priority = 0;
		String Remarks = "";
		String Caller_Name = "";
		// in yyyy-MM-dd HH:mm:ss format
		String CallerTimeString = "";
		String Caller_Contact_No = "";
		String CSO_Name = "";
		String Site = "";
		String eqpt_typ = "";
		String location = "";
		String EqNum = "";
		String loc_typ = "";
		String ReptType = "";
		String wo2 = "";

		try {
			MXSession session = MXSession.getSession();

			Method workorder = classObj.getMethod("addworkorder", new Class[] { String.class, String.class,
					String.class, String.class, String.class, String.class, short.class, String.class, String.class,
					short.class, String.class, String.class, String.class, String.class, String.class, String.class,
					String.class, String.class, String.class, int.class, MXSession.class, String.class, String.class });

			Object obj = workorder.invoke(classObj, new Object[] { new String(Asset_Code),
					new String(Reported_Failure_Class), new String(Reported_Problem_Code), new String(Alarm_ID),
					new String(WO_Description), new String(Reported_By), new Short(Origin),
					new String(ReportTimeString), new String(AlarmStartTimeString), new Short(Priority),
					new String(Remarks), new String(Caller_Name), new String(CallerTimeString),
					new String(Caller_Contact_No), new String(CSO_Name), new String(location), new String(EqNum),
					new String(Site), new String(eqpt_typ), new String(loc_typ), session, new String(ReptType),
					new String(wo2) });

			System.out.println("Return status = " + (Boolean) obj);
			assertFalse("Error upon creating workorder", ((Boolean) obj).booleanValue());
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
}
