/**
 * 
 */
package test;

import UMH.EqptStatus;
import ITPTeqpStatusThread;
import junit.framework.TestCase;

/**
 * @author olivier.huang
 *
 */
public class ITPTeqpStatusThreadTest extends TestCase {

	/**
	 * Test method for {@link ITPTeqpStatusThread#run()}.
	 */
	public void testRun() {
		EqptStatus eqptStatusEADown = new EqptStatus(System.currentTimeMillis(), "EALINK", false);
		EqptStatus eqptStatusPGSDown = new EqptStatus(System.currentTimeMillis(), "PGSLINK", false);
		EqptStatus eqptStatusEAUp = new EqptStatus(System.currentTimeMillis(), "EALINK", true);
		EqptStatus eqptStatusPGSUp = new EqptStatus(System.currentTimeMillis(), "PGSLINK", true);
		
		ITPTeqpStatusThread eqtStatusThread = new ITPTeqpStatusThread();
		ITPTeqpStatusThread.passValue(new EqptStatus[] {eqptStatusEADown, eqptStatusPGSDown, eqptStatusEAUp, eqptStatusPGSUp});
		eqtStatusThread.run();
		
		assertTrue(true); // if no exception so far, OK
	}

}
