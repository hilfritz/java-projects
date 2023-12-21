package itransport.tem.common.emas;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import itransport.tem.utils.TEMPpty;

public class TEDSignTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(TEDSignTest.class);

	protected void setUp() throws Exception {
		super.setUp();

		TEMPpty.tedCharMax = 18;
		TEMPpty.tedLineMax = 3;
		TEMPpty.tedPageMax = 2;

		TEMPpty.delayMin = 0;
		TEMPpty.delayMax = 30;
	}

	public void testTEDSign() {
		TEDSign sign = null;

		sign = new TEDSign("site_1");
		assertEquals(",,", sign.getMsg());

		try {
			sign = new TEDSign("site_1", "Hello,World", 20);
			assertEquals("site_1", sign.getEqtSiteID());
			assertEquals("Hello,World", sign.getMsg());
			assertEquals(20, sign.getDelay());
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}

	public void testgetCommandList() {
		final TEDSign sign = new TEDSign("site_1");
		String actualCommandList = null, expectedCommandList = null;

		// Empty scenario
		expectedCommandList = ",,|0";
		actualCommandList = sign.getCommandList();
		assertEquals(expectedCommandList, actualCommandList);

		// normal scenario
		try {
			sign.setMsgByLine("TEST EMAS", "TEST EMAS", "PAGE 1", "PAGE 2", "TEST 1", "TEST 2");
			sign.setDelay(10);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		expectedCommandList = "TEST EMAS/TEST EMAS,PAGE 1/PAGE 2,TEST 1/TEST 2|10";
		actualCommandList = sign.getCommandList();
		assertEquals(expectedCommandList, actualCommandList);

		// normal scenario - 1 line only
		try {
			sign.setMsg("TEST EMAS,PAGE 1");
			sign.setDelay(10);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		expectedCommandList = "TEST EMAS,PAGE 1|10";
		actualCommandList = sign.getCommandList();
		assertEquals(expectedCommandList, actualCommandList);
	}

	public void testgetCommandListNoDelay() {
		final TEDSign sign = new TEDSign("site_1");
		assertEquals(",,", sign.getCommandListNoDelay());
	}

	public void testsetCommandList() {
		final TEDSign sign = new TEDSign("site_1");

		// Empty scenario
		try {
			sign.setCommandList(",,|0");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertEquals(",,", sign.getMsg());
		assertEquals(0, sign.getDelay());

		// Normal scenario
		try {
			sign.setCommandList("TEST1,TEST2|0");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertEquals("TEST1,TEST2", sign.getMsg());
		assertEquals(0, sign.getDelay());
	}

	public void testsetCommandListNoDelay() {
		final TEDSign sign = new TEDSign("site_1");

		// Empty scenario
		try {
			sign.setCommandListNoDelay(",,");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertEquals(",,", sign.getMsg());

		// Normal scenario
		try {
			sign.setCommandListNoDelay("TEST1,TEST2");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertEquals("TEST1,TEST2", sign.getMsg());
	}

}
