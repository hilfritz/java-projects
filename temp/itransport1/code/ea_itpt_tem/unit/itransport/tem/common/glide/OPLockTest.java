package itransport.tem.common.glide;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import itransport.tem.common.glide.OPLock;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

public class OPLockTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(OPLockTest.class);
	protected void setUp() throws Exception {
		super.setUp();
		TEMPpty.durationMin = 0;
		TEMPpty.durationMax = 65535;

		TEMPpty.delayMin = 0;
		TEMPpty.delayMax = 3600;

		TEMPpty.offsetPlanMin = 0;
		TEMPpty.offsetPlanMax = 4;
	}

	public void testOPLock() {
		OPLock lock = new OPLock("lock01");
		assertEquals("OP", lock.getEqtCtrlType());
		assertEquals("lock01", lock.getEqtSiteID());

		// Normal scenario: all in range
		try {
			lock = new OPLock("lock01", 2, 2000, 1000);

		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals("lock01", lock.getEqtSiteID());
		assertEquals(2, lock.getOpNo());
		assertEquals(2000, lock.getDuration());
		assertEquals(1000, lock.getDelay());

		// Abnormal scenario: out of range data
		try {
			lock = new OPLock("lock01", -5, 5000, 1000);
			fail("Should raise an exception");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}
	}

	public void testGetCommandList() {
		String expected = null, actual = null;
		final OPLock lock = new OPLock("act01");

		expected = "0|0|0";
		actual = lock.getCommandList();
		assertEquals(expected, actual);
	}

	public void testGetCommandListNoDelay() {
		String expected = null, actual = null;
		final OPLock lock = new OPLock("act01");

		expected = "0|0";
		actual = lock.getCommandListNoDelay();
		assertEquals(expected, actual);
	}

	public void testsetCommmandList() {
		final OPLock lock = new OPLock("lock01");

		// Normal scenario
		try {
			lock.setCommandList("2|2000|1000");
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(2, lock.getOpNo());
		assertEquals(2000, lock.getDuration());
		assertEquals(1000, lock.getDelay());
	}

	public void testsetCommmandListNoDelay() {
		final OPLock lock = new OPLock("lock01");

		// Normal scenario
		try {
			lock.setCommandListNoDelay("2|2000");
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(2, lock.getOpNo());
		assertEquals(2000, lock.getDuration());
	}
}
