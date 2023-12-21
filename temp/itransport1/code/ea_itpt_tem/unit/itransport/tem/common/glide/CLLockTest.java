package itransport.tem.common.glide;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import itransport.tem.common.glide.CLLock;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

public class CLLockTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(CLLockTest.class);
	
	protected void setUp() throws Exception {
		super.setUp();
		TEMPpty.cycleLengthMin = 20;
		TEMPpty.cycleLengthMax = 240;

		TEMPpty.durationMin = 0;
		TEMPpty.durationMax = 65535;

		TEMPpty.delayMin = 0;
		TEMPpty.delayMax = 3600;
	}

	public void testCLLock() {
		CLLock lock = new CLLock("lock01");
		assertEquals("CL", lock.getEqtCtrlType());
		assertEquals("lock01", lock.getEqtSiteID());

		// Normal scenario: all in range
		try {
			lock = new CLLock("lock01", 100, 300, 100);

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(),e);
			fail("Exception caught: " + e.getMessage());
		}

		// Abnormal scenario: out of range data
		try {
			lock = new CLLock("lock01", 8, -5, 5000);
			fail("Should raise an exception");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}
	}

	public void testgetCommandList() {
		CLLock lock = new CLLock("lock01");
		String expectedCmdList = null, actualCmdList = null;

		// Normal scenario: all in range
		try {
			lock = new CLLock("lock01", 100, 300, 1000);
			actualCmdList = lock.getCommandList();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		expectedCmdList = "100|300|1000";
		assertEquals(expectedCmdList, actualCmdList);
	}

	public void testgetCommandListNoDelay() {
		CLLock lock = new CLLock("lock01");
		String expectedCmdList = null, actualCmdList = null;

		// Normal scenario: all in range
		try {
			lock = new CLLock("lock01", 100, 300, 1000);
			actualCmdList = lock.getCommandListNoDelay();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		expectedCmdList = "100|300";
		assertEquals(expectedCmdList, actualCmdList);
	}

	public void testsetCommandList() {
		final CLLock lock = new CLLock("lock01");

		// Normal scenario: all in range
		try {
			lock.setCommandList("100|1000|2000");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(100, lock.getClLength());
		assertEquals(1000, lock.getDuration());
		assertEquals(2000, lock.getDelay());

		// Abnormal scenario: no delimiter
		try {
			lock.setCommandList("810002000");
			fail("Should raise an exception here");
		} catch (final Exception e) {
			System.out.println("Exception caught as expected: " + e.getMessage());
			assertTrue(e instanceof TEMException);
		}

		// Abnormal scenario: leading-zeros number
		try {
			lock.setCommandList("100|002|000");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(100, lock.getClLength());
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
		final CLLock lock = new CLLock("lock01");

		// Normal scenario: all in range
		try {
			lock.setCommandListNoDelay("100|1000");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(100, lock.getClLength());
		assertEquals(1000, lock.getDuration());

		// Abnormal scenario: no delimiter
		try {
			lock.setCommandListNoDelay("810002000");
			fail("Should raise an exception here");
		} catch (final Exception e) {
			System.out.println("Exception caught as expected: " + e.getMessage());
			assertTrue(e instanceof TEMException);
		}

		// Abnormal scenario: leading-zeros number
		try {
			lock.setCommandListNoDelay("100|002");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(100, lock.getClLength());
		assertEquals(2, lock.getDuration());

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
