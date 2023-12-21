package unit.test;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;
import UMH.GenericAlarmClose;

/**
 * @author olivier.huang
 */
public class AlarmCloseThreadTest extends TestCase 
{
	private Class classObj = null;

	public AlarmCloseThreadTest(String name)
	{
		super.setName(name);
	}

	public static void main(String[] args) 
	{
        junit.textui.TestRunner.run(AlarmCloseThreadTest.suite());
    }

	public static Test suite() 
	{
		 TestSuite suite = new TestSuite("Run all tests");
	     suite.addTest(new AlarmCloseThreadTest("testAlarmClose") {
	     	protected void runTest() { testAlarmClose(); } 
	     });
	     return suite;
	}
	
	public void setUp() 
	{
		try 
		{
			classObj = Class.forName("AlarmCloseThread");
		} 
		catch (ClassNotFoundException e) 
		{
			e.printStackTrace();
		} 
	}

	/**
	 * Test method for {AlarmCloseThread#AlarmClose(UMH.GenericAlarmClose[])}.
	 */
	public void testAlarmClose() 
	{
		try 
		{

			GenericAlarmClose alarmCloseData = new GenericAlarmClose(new String[] {"TS/10/10000303"}, System.currentTimeMillis());

			Method alarmClose = classObj.getMethod("AlarmClose", new Class[] { UMH.GenericAlarmClose[].class });

			Object obj = alarmClose.invoke(classObj, new Object[] { alarmCloseData });

			System.out.println("Return status = "+ ((Boolean)obj).booleanValue());
			assertTrue("Error upon invoking AlarmClose", ((Boolean)obj).booleanValue());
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
