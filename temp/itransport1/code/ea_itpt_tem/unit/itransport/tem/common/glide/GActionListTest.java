package itransport.tem.common.glide;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import itransport.tem.common.glide.GActionList;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

public class GActionListTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(GActionListTest.class);
	
	protected void setUp() throws Exception {
		super.setUp();

		TEMPpty.delayMin = 0;
		TEMPpty.delayMax = 3000;

		TEMPpty.actionListMin = 0;
		TEMPpty.actionListMax = 64999;
	}

	public void testGActionList() {
		GActionList gActionList = new GActionList();

		assertEquals("AL", gActionList.getEqtCtrlType());
		assertEquals(" ", gActionList.getEqtSiteID());

		// Normal scenario
		try {
			gActionList = new GActionList("Orchard", 5432, 1000);
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals("Orchard", gActionList.getRegionName());
		assertEquals(5432, gActionList.getActionListNo());
		assertEquals(1000, gActionList.getDelay());

		// Out of bound scenario
		try {
			gActionList = new GActionList("Orchard", 65000, 1000);
			fail("Exception should be raised here");
			assertNull(gActionList);
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);

		}
	}

	public void testgetCommandList() {
		GActionList gActionList = null;
		// Normal scenario
		try {
			gActionList = new GActionList("Orchard", 5432, 1000);
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals("Orchard|5432|1000", gActionList.getCommandList());
	}

	public void testgetCommandListNoDelay() {
		GActionList gActionList = null;
		// Normal scenario
		try {
			gActionList = new GActionList("Orchard", 5432, 1000);
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals("Orchard|5432", gActionList.getCommandListNoDelay());
	}

	public void testsetCommandList() {
		final GActionList gActionList = new GActionList();

		// Normal scenario
		try {
			gActionList.setCommandList("Orchard|5432|1000");

		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals("Orchard", gActionList.getRegionName());
		assertEquals(5432, gActionList.getActionListNo());
		assertEquals(1000, gActionList.getDelay());

		// Omit delimiter
		try {
			gActionList.setCommandList("Orchard54321000");
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

		// Wrong data type
		try {
			gActionList.setCommandList("Orchard|5a432|1000");
			fail("Exception caught as expected");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}

		// Null string
		try {
			gActionList.setCommandList(null);
			fail("Exception caught as expected");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}
	}

	public void testsetCommandListNoDelay() {
		final GActionList gActionList = new GActionList();

		// Normal scenario
		try {
			gActionList.setCommandListNoDelay("Orchard|5432");

		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals("Orchard", gActionList.getRegionName());
		assertEquals(5432, gActionList.getActionListNo());

		// Omit delimiter
		try {
			gActionList.setCommandListNoDelay("Orchard54321000");
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

		// Wrong data type
		try {
			gActionList.setCommandListNoDelay("Orchard|5a432");
			fail("Exception caught as expected");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}

		// Null string
		try {
			gActionList.setCommandListNoDelay(null);
			fail("Exception caught as expected");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}
	}

}
