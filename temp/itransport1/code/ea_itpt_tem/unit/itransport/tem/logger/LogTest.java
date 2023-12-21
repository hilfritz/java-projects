package itransport.tem.logger;

import junit.framework.TestCase;

import itransport.tem.logger.Log;

public class LogTest extends TestCase {

	protected void setUp() throws Exception {
		super.setUp();
	}

	public void testPrint() {
		final boolean iLogMaintain = true;
		Log.print(iLogMaintain, "Test String");
		Log.print(iLogMaintain, false);
		Log.print(iLogMaintain, 1);
		Log.print(iLogMaintain, 1l);
		Log.print(iLogMaintain, 1.7f);
		Log.print(iLogMaintain, 1.7d);
		Log.print(iLogMaintain, 'a');
		assertTrue("This test is not testing anything but the beghavior of the Log.print() method.", true);
	}

}
