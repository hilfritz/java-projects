package unit.test;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;
import psdi.util.MXSession;

public class GLIDEAlarmCloseLoopTest extends TestCase 
{
	private Class classObj = null;

	public GLIDEAlarmCloseLoopTest(String name)
	{
		super.setName(name);
	}

	public static void main(String[] args) 
	{
        junit.textui.TestRunner.run(GLIDEAlarmCloseLoopTest.suite());
    }

	public static Test suite() 
	{
        TestSuite suite = new TestSuite("Run all tests");
        suite.addTest(new GLIDEAlarmCloseLoopTest("testUpdAlarmClose") {
        	protected void runTest() { testUpdAlarmClose(); } 
        });
        return suite;
    }

	public void setUp()
	{
		try 
		{
			classObj = Class.forName("GLIDEalarmCloseLoop");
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
		String Site = "GLIDE";
		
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
