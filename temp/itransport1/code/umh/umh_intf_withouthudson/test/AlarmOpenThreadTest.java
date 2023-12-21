/**
 * 
 */
package test;

import AlarmOpenThread;
import junit.framework.TestCase;
import UMH.GenericAlarmOpen;

/**
 * @author olivier.huang
 */
public class AlarmOpenThreadTest extends TestCase {

	/**
	 * Test method for {@link AlarmOpenThread#AlarmOpen(UMH.GenericAlarmOpen[])}
	 * .
	 */
	public void testAlarmOpen() {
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
		
		boolean processedOK = AlarmOpenThread.AlarmOpen(new GenericAlarmOpen[] {alarmOpenData});
		assertTrue(processedOK);
	}

}
