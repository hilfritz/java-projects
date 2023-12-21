package itransport.tem.ruleengine.emas;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import itransport.tem.common.emas.TEDSign;
import itransport.tem.utils.TEMPpty;

public class TEDSignDetailTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(TEDSignDetailTest.class);

	protected void setUp() throws Exception {
		super.setUp();

		TEMPpty.tedCharMax = 18;
		TEMPpty.tedLineMax = 3;
		TEMPpty.tedPageMax = 2;

		TEMPpty.delayMin = 0;
		TEMPpty.delayMax = 30;
	}

	public void testTEDSignDetail() {
		TEDSignDetail sign = null;

		sign = new TEDSignDetail("aa01");
		assertEquals(",,", sign.getMsg()); // default message is 3 empty lines
		assertEquals("TED", sign.getEqtCtrlType());
		assertEquals(0, sign.getDelay()); // default delay is 0

		TEDSign tedSign = null;
		tedSign = new TEDSign("site_1");
		try {
			tedSign.setMsg("Hello");
			sign = new TEDSignDetail(tedSign);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals("Hello", sign.getMsg());
		assertEquals("TED", sign.getEqtCtrlType());
		assertEquals("site_1", sign.getEqtSiteID());
		assertEquals(0, sign.getDelay()); // default delay is 0
		assertEquals("", sign.getDnstreamLUSId());

		sign.setZoneType("");
		assertEquals("", sign.getZoneType());
		sign.setZoneTypeCode(3);
		assertEquals(3, sign.getZoneTypeCode());
		sign.setEventNo(12);
		assertEquals(12, sign.getEventNo());
	}

	public void testContain() {
		TEDSignDetail sign = null;

		// Normal scenario - found old string
		sign = new TEDSignDetail("aa01");
		try {
			sign.setCommandList("TEST MSG LINE 1/TEST MSG LINE 2|20");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertTrue(sign.contain("LINE 1"));
		assertFalse(sign.contain("LINE 4"));
	}

	public void testReplace() {
		TEDSignDetail sign = null;

		// Normal scenario - found old string
		sign = new TEDSignDetail("aa01");
		try {
			sign.setCommandList("TEST MSG LINE 1/TEST MSG LINE 2|20");
			sign.replace("LINE 1", "LINE 3");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals("TEST MSG LINE 3/TEST MSG LINE 2|20", sign.getCommandList());

		// Not found old string
		try {
			sign.setCommandList("TEST MSG LINE 1/TEST MSG LINE 2|20");
			sign.replace("LINE 4", "LINE 3");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals("TEST MSG LINE 1/TEST MSG LINE 2|20", sign.getCommandList());
	}

	public void testgetLaneNo() {
		final TEDSignDetail sign = new TEDSignDetail("aa01");
		assertEquals(1, sign.getLaneNo());
	}
}
