package unit.test;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.StringTokenizer;

import psdi.util.MXSession;
import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

public class LOOPalarmOpenLoopTest extends TestCase 
{
	private Class classObj = null;

	public LOOPalarmOpenLoopTest(String name)
	{
		super.setName(name);
	}

	public static void main(String[] args) 
	{
        junit.textui.TestRunner.run(LOOPalarmOpenLoopTest.suite());
    }

	public static Test suite() 
	{
        TestSuite suite = new TestSuite("Run all tests");
        suite.addTest(new LOOPalarmOpenLoopTest("testAddWorkorder") {
        	protected void runTest() { testAddWorkorder(); } 
        });
        return suite;
    }

	public void setUp() 
	{
		try 
		{
			classObj = Class.forName("LOOPalarmOpenLoop");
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

		try 
		{
			MXSession session = MXSession.getSession();

			Method workorder = classObj.getMethod("addworkorder", new Class[] { String.class, String[].class, 
					String.class, String.class, String[].class,
					MXSession.class, String.class });

			Object obj = workorder.invoke(classObj, new Object[] { new String(AlarmStartTimeString), DetectAlarmArray,
					new String(Remarks), new String(TSID), activeEQLoopArray,
					new String(Site),  session, new String(daIntersecNo) });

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
