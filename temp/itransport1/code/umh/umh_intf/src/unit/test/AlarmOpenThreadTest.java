/**
 * 
 */
package unit.test;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;
import UMH.GenericAlarmOpen;

/**
 * @author olivier.huang
 */
public class AlarmOpenThreadTest extends TestCase 
{
	private Class classObj = null;

	public AlarmOpenThreadTest(String name)
	{
		super.setName(name);
	}

	public static void main(String[] args) 
	{
        junit.textui.TestRunner.run(AlarmOpenThreadTest.suite());
    }

	public static Test suite() 
	{
		 TestSuite suite = new TestSuite("Run all tests");
	     suite.addTest(new AlarmOpenThreadTest("testAlarmOpen") {
	     	protected void runTest() { testAlarmOpen(); } 
	     });
	     return suite;
	}
	
	public void setUp() 
	{
		try 
		{
			classObj = Class.forName("AlarmOpenThread");
		} 
		catch (ClassNotFoundException e) 
		{
			e.printStackTrace();
		} 
	}

	/**
	 * Test method for {AlarmOpenThread#AlarmOpen(UMH.GenericAlarmOpen[])}
	 * .
	 */
	public void testAlarmOpen() 
	{
		try 
		{

			/*
			GenericAlarmOpen alarmOpenData = new GenericAlarmOpen((short)1, System
					.currentTimeMillis(), "AssetCode", "RptFailureClass",
					"RptProblemCode", "AlarmID", "WODesc", "Remarks", "RptBy", (short)2,
					"CallerName", "CallerContactNo", System.currentTimeMillis(),
					"CSOName", false, (short)3);
			*/
			
			GenericAlarmOpen alarmOpenData = new GenericAlarmOpen(System
					.currentTimeMillis(), System.currentTimeMillis(),
					"tsl_citynet", "tsl", "con", "TS_tsl_citynet_con",
					"No connection", "Remarks", "TrafficScan", (short) 1,
					"CallerName", "88888888", System.currentTimeMillis(),
					"CSOName", true, (short) 3);

			Method alarmOpen = classObj.getMethod("AlarmOpen", new Class[] { UMH.GenericAlarmOpen[].class });

			Object obj = alarmOpen.invoke(classObj, new Object[] { alarmOpenData });

			System.out.println("Return status = "+ ((Boolean)obj).booleanValue());
			assertTrue("Error upon invoking AlarmOpen", ((Boolean)obj).booleanValue());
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
