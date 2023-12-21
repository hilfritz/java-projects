package unit.test;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.Connection;
import java.util.StringTokenizer;

import psdi.util.MXSession;
import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

public class PBalarmOpenLoopTest extends TestCase
{
	private Class classObj = null;

	public PBalarmOpenLoopTest(String name)
	{
		super.setName(name);
	}

	public static void main(String[] args) 
	{
        junit.textui.TestRunner.run(PBalarmOpenLoopTest.suite());
    }

	public static Test suite() 
	{
		 TestSuite suite = new TestSuite("Run all tests");
	     suite.addTest(new PBalarmOpenLoopTest("testAddWorkorder") {
	     	protected void runTest() { testAddWorkorder(); } 
	     });
	     return suite;
	}
	
	public void setUp() 
	{
		try 
		{
			classObj = Class.forName("PBalarmOpenLoop");
		} 
		catch (ClassNotFoundException e) 
		{
			e.printStackTrace();
		} 
	}
	
	public void testAddWorkorder()
	{
		//in yyyy-MM-dd HH:mm:ss format
		String AlarmStartTimeString = "";

		String detectorAlarmAll = "";
		StringTokenizer stDA = new StringTokenizer(detectorAlarmAll,",");
		int countDA = stDA.countTokens();
		String[] DetectAlarmArray = new String[countDA];

		String Remarks = "";
		String TSID = "";

		String activeEQLoop = "";
		StringTokenizer st1 = new StringTokenizer(activeEQLoop,",");
		int countEQActiveLoop = st1.countTokens();
		String[] activeEQLoopArray = new String[countEQActiveLoop];

		String Site = "";
		String daIntersecNo = "";
		String daDate = "";
		Connection conn = null;

		try 
		{
			MXSession session = MXSession.getSession();

			/** Initializing the driver **/
			Method connectionMethod = classObj.getMethod("getDBConnection", new Class[] {});
			Connection connection = (Connection) connectionMethod.invoke(classObj, new Object[] {} );
	        System.out.println("Connection = "+ connection);

			Method workorder = classObj.getMethod("addworkorder", new Class[] { String.class, String[].class, 
					String.class, String.class, String[].class, String.class,
					MXSession.class, String.class, String.class, Connection.class });

			Object obj = workorder.invoke(classObj, new Object[] { AlarmStartTimeString, DetectAlarmArray,
					new String(Remarks), new String(TSID), activeEQLoopArray,
					new String(Site), session, daIntersecNo, daDate, conn });

			System.out.println("Return status = "+ (String) obj);
			assertTrue("Error upon creating workorder", !"NOTUPD".equalsIgnoreCase((String)obj));
		} 
		catch (SecurityException e) 
		{
			e.printStackTrace();
		}
		catch (NoSuchMethodException e) 
		{
			e.printStackTrace();
		} 
		catch (IllegalArgumentException e) 
		{
			e.printStackTrace();
		} 
		catch (IllegalAccessException e) 
		{
			e.printStackTrace();
		}
		catch (InvocationTargetException e) 
		{
			e.printStackTrace();
		}
	}
}
