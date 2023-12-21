package test;
import AlarmCloseThread;
import junit.framework.TestCase;
import UMH.GenericAlarmClose;

/**
 * @author olivier.huang
 */
public class AlarmCloseThreadTest extends TestCase {

	/**
	 * Test method for {@link AlarmCloseThread#AlarmClose(UMH.GenericAlarmClose[])}.
	 */
	public void testAlarmClose() {
		GenericAlarmClose alarmCloseData = new GenericAlarmClose(new String[] {"TS/10/10000303"}, System.currentTimeMillis());
		boolean processedOK = AlarmCloseThread.AlarmClose(new GenericAlarmClose[] {alarmCloseData});
		assertTrue(processedOK);
	}

}
