package itransport.tem.common.glide;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import itransport.tem.common.glide.GreenWindowRequest;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

public class GreenWindowRequestTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(GreenWindowRequestTest.class);
	protected void setUp() throws Exception {
		super.setUp();

		TEMPpty.durationMin = 0;
		TEMPpty.durationMax = 65535;
		TEMPpty.delayMin = 0;
		TEMPpty.delayMax = 5000;
	}

	public void testGreenWindowRequest() {
		GreenWindowRequest gwr = new GreenWindowRequest();

		assertEquals("GWR", gwr.getEqtCtrlType());
		final String[] newMulitpleSiteId = new String[3];
		newMulitpleSiteId[0] = "an01";
		newMulitpleSiteId[1] = "an02";
		newMulitpleSiteId[2] = "an03";

		// Normal scenario
		try {
			gwr = new GreenWindowRequest(newMulitpleSiteId, 1700, 5000, 2, 1000);
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
		assertEquals(1700, gwr.getStartTime());
		assertEquals(5000, gwr.getDuration());
		assertEquals(2, gwr.getPhase());
		assertEquals(1000, gwr.getDelay());

		// Out of range scenario
		try {
			gwr = new GreenWindowRequest(newMulitpleSiteId, 1700, 65536, 2, 6000);
			fail("Exception should be raised here");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}
	}

	public void testgetCommandList() {
		GreenWindowRequest gwr = null;
		final String[] newMulitpleSiteId = new String[3];
		newMulitpleSiteId[0] = "an01";
		newMulitpleSiteId[1] = "an02";
		newMulitpleSiteId[2] = "an03";

		try {
			gwr = new GreenWindowRequest(newMulitpleSiteId, 1700, 5000, 2, 1000);
			// System.out.println(gwr.getCommandList());
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
		assertEquals("an01,1700,5000,2|an02,1700,5000,2|an03,1700,5000,2|1000", gwr.getCommandList());
	}

	public void testgetCommandListNoDelay() {
		GreenWindowRequest gwr = null;
		final String[] newMulitpleSiteId = new String[3];
		newMulitpleSiteId[0] = "an01";
		newMulitpleSiteId[1] = "an02";
		newMulitpleSiteId[2] = "an03";

		try {
			gwr = new GreenWindowRequest(newMulitpleSiteId, 1700, 5000, 2, 1000);
			// System.out.println(gwr.getCommandList());
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
		assertEquals("an01,1700,5000,2|an02,1700,5000,2|an03,1700,5000,2", gwr.getCommandListNoDelay());
	}

	public void testsetCommandList() {
		final GreenWindowRequest gwr = new GreenWindowRequest();

		try {
			gwr.setCommandList("an01,1700,5000,2|an02,1700,5000,2|an03,1700,5000,2|1000");
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
		assertEquals(1700, gwr.getStartTime());
		assertEquals(5000, gwr.getDuration());
		assertEquals(2, gwr.getPhase());
		assertEquals(1000, gwr.getDelay());
	}

	public void testsetCommandListNoDelay() {
		final GreenWindowRequest gwr = new GreenWindowRequest();

		try {
			gwr.setCommandListNoDelay("an01,1700,5000,2|an02,1700,5000,2|an03,1700,5000,2");
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
		assertEquals(1700, gwr.getStartTime());
		assertEquals(5000, gwr.getDuration());
		assertEquals(2, gwr.getPhase());
	}
}
