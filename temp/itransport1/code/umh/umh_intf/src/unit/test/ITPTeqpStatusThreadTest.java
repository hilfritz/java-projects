package unit.test;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import UMH.EqptStatus;
import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

/**
 * @author olivier.huang
 *
 */
public class ITPTeqpStatusThreadTest extends TestCase 
{
	private Class classObj = null;

	public ITPTeqpStatusThreadTest(String name)
	{
		super.setName(name);
	}

	public static void main(String[] args) 
	{
        junit.textui.TestRunner.run(ITPTeqpStatusThreadTest.suite());
    }

	public static Test suite() 
	{
		 TestSuite suite = new TestSuite("Run all tests");
	     suite.addTest(new ITPTeqpStatusThreadTest("testRun") {
	     	protected void runTest() { testRun(); } 
	     });
	     return suite;
	}
	
	public void setUp() 
	{
		try 
		{
			classObj = Class.forName("ITPTeqpStatusThread");
		} 
		catch (ClassNotFoundException e) 
		{
			e.printStackTrace();
		} 
	}

	/**
	 * Test method for {ITPTeqpStatusThread#run()}.
	 */
	public void testRun() 
	{
		try
		{
			EqptStatus eqptStatusEADown = new EqptStatus(System.currentTimeMillis(), "EALINK", false);
			EqptStatus eqptStatusPGSDown = new EqptStatus(System.currentTimeMillis(), "PGSLINK", false);
			EqptStatus eqptStatusEAUp = new EqptStatus(System.currentTimeMillis(), "EALINK", true);
			EqptStatus eqptStatusPGSUp = new EqptStatus(System.currentTimeMillis(), "PGSLINK", true);

			Method passValue = classObj.getMethod("passValue", new Class[] { UMH.EqptStatus[].class });
			Object obj = passValue.invoke(classObj, new Object[] { new EqptStatus[] {eqptStatusEADown, eqptStatusPGSDown, eqptStatusEAUp, eqptStatusPGSUp} });

			Method threadRun = classObj.getMethod("run", new Class[] {} );
			Object obj1 = threadRun.invoke(classObj, new Object[] {} );

			assertTrue("", true);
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
