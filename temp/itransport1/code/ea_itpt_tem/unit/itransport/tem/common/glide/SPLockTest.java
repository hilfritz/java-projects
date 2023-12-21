package itransport.tem.common.glide;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import itransport.tem.common.glide.SPLock;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

public class SPLockTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(SPLockTest.class);
	protected void setUp() throws Exception {
		super.setUp();

		TEMPpty.durationMin = 0;
		TEMPpty.durationMax = 65536;

		TEMPpty.splitPlanMin = 0;
		TEMPpty.splitPlanMax = 16;

		TEMPpty.delayMin = 0;
		TEMPpty.delayMax = 3600;
	}

	public void testSPLock() {
		SPLock lock = new SPLock("lock01");
		assertEquals("SP", lock.getEqtCtrlType());
		assertEquals("lock01", lock.getEqtSiteID());

		// Normal scenario: all in range
		try {
			lock = new SPLock("lock01", 8, 300, 1000);

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(),e);
			fail("Exception caught: " + e.getMessage());
		}

		// Abnormal scenario: out of range data
		try {
			lock = new SPLock("lock01", 8, -5, 5000);
			fail("Should raise an exception");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}
	}

	public void testgetCommandList() {
		SPLock lock = new SPLock("lock01");
		String expectedCmdList = null, actualCmdList = null;

		// Normal scenario: all in range
		try {
			lock = new SPLock("lock01", 8, 300, 1000);
			actualCmdList = lock.getCommandList();
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		expectedCmdList = "8|300|1000";
		assertEquals(expectedCmdList, actualCmdList);
	}

	public void testgetCommandListNoDelay() {
		SPLock lock = new SPLock("lock01");
		String expectedCmdList = null, actualCmdList = null;

		// Normal scenario: all in range
		try {
			lock = new SPLock("lock01", 8, 300, 1000);
			actualCmdList = lock.getCommandListNoDelay();
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		expectedCmdList = "8|300";
		assertEquals(expectedCmdList, actualCmdList);
	}

	public void testsetCommandList() {
		final SPLock lock = new SPLock("lock01");

		// Normal scenario: all in range
		try {
			lock.setCommandList("8|1000|2000");
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(8, lock.getSpNo());
		assertEquals(1000, lock.getDuration());
		assertEquals(2000, lock.getDelay());

		// Abnormal scenario: no delimiter
		try {
			lock.setCommandList("810002000");
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

		// Abnormal scenario: leading-zeros number
		try {
			lock.setCommandList("8|002|000");
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(8, lock.getSpNo());
		assertEquals(2, lock.getDuration());
		assertEquals(0, lock.getDelay());

		// Abnormal scenario: wrong type
		try {
			lock.setCommandList("a|002|000");
			fail("Should raise an exception");
		} catch (final Exception e) {
			System.out.println("Exception caught as expected: " + e.getMessage());
			assertTrue(e instanceof TEMException);
		}

	}

	public void testsetCommandListNoDelay() {
		final SPLock lock = new SPLock("lock01");

		// Normal scenario: all in range
		try {
			lock.setCommandListNoDelay("8|1000");
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(8, lock.getSpNo());
		assertEquals(1000, lock.getDuration());

		// Abnormal scenario: no delimiter - handled by SPLock
		try {
			lock.setCommandListNoDelay("810002000");
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

		// Abnormal scenario: leading-zeros number
		try {
			lock.setCommandListNoDelay("8|002");
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(8, lock.getSpNo());
		assertEquals(2, lock.getDuration());
		assertEquals(0, lock.getDelay());

		// Abnormal scenario: wrong type
		try {
			lock.setCommandListNoDelay("a|002");
			fail("Should raise an exception");
		} catch (final Exception e) {
			System.out.println("Exception caught as expected: " + e.getMessage());
			assertTrue(e instanceof TEMException);
		}
	}
}
