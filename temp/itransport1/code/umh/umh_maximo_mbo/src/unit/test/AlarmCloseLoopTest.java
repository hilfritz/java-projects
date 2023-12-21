package unit.test;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.rmi.RemoteException;

import psdi.util.MXException;
import psdi.util.MXSession;
import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

public class AlarmCloseLoopTest extends TestCase 
{
	private Class classObj = null;

	public AlarmCloseLoopTest(String name)
	{
		super.setName(name);
	}

	public static void main(String[] args) 
	{
        junit.textui.TestRunner.run(AlarmCloseLoopTest.suite());
    }

	public static Test suite() 
	{
        TestSuite suite = new TestSuite("Run all tests");
        suite.addTest(new AlarmCloseLoopTest("testUpdAlarmClose") {
        	protected void runTest() { testUpdAlarmClose(); } 
        });
        return suite;
    }

	public void setUp() 
	{
		try 
		{
			classObj = Class.forName("AlarmCloseLoop");
		} 
		catch (ClassNotFoundException e) 
		{
			e.printStackTrace();
		} 
	}

	public void testUpdAlarmClose()
	{
		String Work_Order_ID = "";
		String AlarmCloseTimeString = ""; 
		String Site = "TLS";

		System.out.println("come = "+ classObj);
		try 
		{
			MXSession session = MXSession.getSession();

			Method workorder = classObj.getMethod("UpdAlarmClose", new Class[] { String.class, String.class, String.class, MXSession.class});

			Object obj = workorder.invoke(classObj, new Object[] { new String(Work_Order_ID), new String(AlarmCloseTimeString),
					new String(Site), session });

			System.out.println("Return status = "+ (Boolean) obj);
			assertFalse("Error upon creating workorder", ((Boolean) obj).booleanValue());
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
