package itransport.tem.common.glide;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import itransport.tem.common.glide.LPLock;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

public class LPLockTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(LPLockTest.class);
	protected void setUp() throws Exception {
		super.setUp();

		TEMPpty.linkPlanMin = 0;
		TEMPpty.linkPlanMax = 4;

		TEMPpty.offsetSelectMin = 0;
		TEMPpty.offsetSelectMax = 2;

		TEMPpty.durationMin = 0;
		TEMPpty.durationMax = 65535;

		TEMPpty.delayMin = 0;
		TEMPpty.delayMax = 3600;
	}

	public void testLPLock() {
		LPLock lock = new LPLock("lock01");
		assertEquals("LP", lock.getEqtCtrlType());
		assertEquals("lock01", lock.getEqtSiteID());

		// Normal scenario: all in range
		try {
			lock = new LPLock("lock01", 2, 1, 2000, 1000);

		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals("lock01", lock.getEqtSiteID());
		assertEquals(2, lock.getLpNo());
		assertEquals(1, lock.getOffset());
		assertEquals(2000, lock.getDuration());
		assertEquals(1000, lock.getDelay());

		// Abnormal scenario: out of range data
		try {
			lock = new LPLock("lock01", 2, -5, 5000, 1000);
			fail("Should raise an exception");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}
	}

	public void testgetCommandList() {
		LPLock lock = new LPLock("lock01");
		String expectedCmdList = null, actualCmdList = null;

		// Normal scenario: all in range
		try {
			lock = new LPLock("lock01", 2, 1, 2000, 1000);
			actualCmdList = lock.getCommandList();
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		expectedCmdList = "2|1|2000|1000";
		assertEquals(expectedCmdList, actualCmdList);
	}

	public void testgetCommandListNoDelay() {
		LPLock lock = new LPLock("lock01");
		String expectedCmdList = null, actualCmdList = null;

		// Normal scenario: all in range
		try {
			lock = new LPLock("lock01", 2, 1, 2000, 1000);
			actualCmdList = lock.getCommandListNoDelay();
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		expectedCmdList = "2|1|2000";
		assertEquals(expectedCmdList, actualCmdList);
	}

	public void testsetCommmandList() {
		final LPLock lock = new LPLock("lock01");

		// Normal scenario
		try {
			lock.setCommandList("2|1|2000|1000");
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(2, lock.getLpNo());
		assertEquals(1, lock.getOffset());
		assertEquals(2000, lock.getDuration());
		assertEquals(1000, lock.getDelay());
	}

	public void testsetCommmandListNoDelay() {
		final LPLock lock = new LPLock("lock01");

		// Normal scenario
		try {
			lock.setCommandListNoDelay("2|1|2000");
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(2, lock.getLpNo());
		assertEquals(1, lock.getOffset());
		assertEquals(2000, lock.getDuration());
	}
}
