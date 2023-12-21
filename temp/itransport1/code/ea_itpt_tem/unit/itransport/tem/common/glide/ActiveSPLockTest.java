package itransport.tem.common.glide;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

public class ActiveSPLockTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(ActiveSPLockTest.class);

	protected void setUp() throws Exception {
		super.setUp();

		TEMPpty.splitChangeMin = 1;
		TEMPpty.splitChangeMax = 5;

		TEMPpty.changeTypeMin = 1;
		TEMPpty.changeTypeMax = 10;

		TEMPpty.durationMin = 2;
		TEMPpty.durationMax = 5;

		TEMPpty.delayMin = 1;
		TEMPpty.delayMax = 10;

	}

	public void testActiveSPLock() {

		// test constructor with Eqt site id in parameter
		ActiveSPLock lock = new ActiveSPLock("act01");
		assertEquals("APS", lock.getEqtCtrlType());
		assertEquals("act01", lock.getEqtSiteID());

		// test constructor with String neweqtSiteID, char newphase, int newsplitChange, int newchangeType,
		// int newlockTime, int newdelay
		try {
			lock = new ActiveSPLock("act01", 'A', 1, 2, 3, 5);
		} catch (TEMException teme) {
			LOG.error("Unable to Instantiate ActiveSPLock: " + teme.getMessage(), teme);
			fail("Exception caught in testActiveSPLock: " + teme.getMessage());
		}

		assertEquals('A', lock.getPhase());
		assertEquals(1, lock.getSplitChange());
		assertEquals(2, lock.getChangeType());
		assertEquals(3, lock.getDuration());
		assertEquals(5, lock.getDelay());

	}

	public void testGetCommandList() {
		String expected = null, actual = null;
		final ActiveSPLock lock = new ActiveSPLock("act01");

		expected = (new Character((char) 0)).toString() + "|0|0|0|0";
		actual = lock.getCommandList();
		assertEquals(expected, actual);
	}

	public void testGetCommandListNoDelay() {
		String expected = null, actual = null;
		final ActiveSPLock lock = new ActiveSPLock("act01");

		expected = (new Character((char) 0)).toString() + "|0|0|0";
		actual = lock.getCommandListNoDelay();
		assertEquals(expected, actual);
	}

	public void testSetCommandListNoDelay() {

		final ActiveSPLock lock = new ActiveSPLock("act01");

		String commandlist = "A|1|2|5";
		try {
			lock.setCommandListNoDelay(commandlist);
		} catch (TEMException e) {
			LOG.error("Error in testSetCommandListNoDelay: " + e.getMessage(), e);
			fail("Exception caught in testSetCommandListNoDelay: " + e.getMessage());
		}
		assertEquals(commandlist, lock.getCommandListNoDelay());

		// Nb of token expected is 4. The previous comd list is kept
		commandlist = "A|1|2";
		try {
			lock.setCommandListNoDelay(commandlist);
			fail("Exception should be raised here");
		} catch (TEMException e) {
			LOG.trace("Caught expected error: " + e.getMessage(), e);
			assertTrue(e instanceof TEMException);
		}

	}

	public void testSetCommandList() {

		final ActiveSPLock lock = new ActiveSPLock("act01");

		String commandlist = "A|1|2|3|4";
		try {
			lock.setCommandList(commandlist);
		} catch (TEMException e) {
			LOG.error("Exception caught in testSetCommandList: " + e.getMessage(), e);
			fail("Exception caught in testSetCommandList: " + e.getMessage());
		}
		assertEquals(commandlist, lock.getCommandList());
	}
}
