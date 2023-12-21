package itransport.tem.ruleengine.emas;

import java.util.Hashtable;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import sg.com.steria.test.ExtendedTestCase;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;

public class TTDSignDetailTest extends ExtendedTestCase {
	private static final Log LOG = LogFactory.getLog(TTDSignDetailTest.class);

	protected void setUp() throws Exception {
		super.setUp();
		super.setUp();

		TEMPpty.DB_ACTIVATED = false;
		final Hashtable vmsPicCodeTable = new Hashtable();
		vmsPicCodeTable.put("1", "Recommended Speed 50km/h");
		vmsPicCodeTable.put("63", "Yellow Blank");
		final DataConfig dataConfig = DataConfig.getDataConfig();
		setPrivateField(dataConfig, "vmsPicCodeTable", vmsPicCodeTable);

		TEMPpty.flashMin = 0;
		TEMPpty.flashMax = 1;

		TEMPpty.ttdCharMax = 15;
		TEMPpty.ttdLineMax = 1;
		TEMPpty.ttdPageMax = 3;

		TEMPpty.delayMin = 0;
		TEMPpty.delayMax = 30;
	}

	public void testTTDSignDetail() {
		TTDSignDetail sign = null;

		sign = new TTDSignDetail("aa01");
		assertEquals("", sign.getMsg()); // default message is 1 empty line, no
		// toggling
		assertEquals(0, sign.getFlashCode()); // default flash mode is 0 (no
		// flashing)
		assertEquals(0, sign.getDelay()); // default delay is 0

		sign.setKmMark((float) 12.5);
		assertEquals((float) 12.5, sign.getKmMark(), 0.01);
		sign.setZoneType("");
		assertEquals("", sign.getZoneType());
		sign.setWithinQ(1);
		assertEquals(1, sign.getWithinQ());
		sign.setEventNo(12);
		assertEquals(12, sign.getEventNo());
		sign.setRevertStatus(true);
		assertEquals(true, sign.isRevertStatus());
		sign.setLineTogg1Msg("LINE 1 TOGG");
		assertEquals("LINE 1 TOGG", sign.getLineTogg1Msg());
		sign.setLineTogg2Msg("LINE 2 TOGG");
		assertEquals("LINE 2 TOGG", sign.getLineTogg2Msg());
		sign.setWithinTunnelRange(1);
		assertEquals(1, sign.getWithinTunnelRange());
		sign.setWithinTunnelGISRange(1);
		assertEquals(1, sign.getWithinTunnelGISRange());
		sign.setIndex(12);
		assertEquals(12, sign.getIndex());
		sign.setLineMsg("LINE MSG");
		assertEquals("LINE MSG", sign.getLineMsg());
		assertEquals(1, sign.isSameID("aa01"));

	}

	public void testContain() {
		TTDSignDetail sign = null;

		// Normal scenario - found old string
		sign = new TTDSignDetail("aa01");
		try {
			sign.setCommandList("1|TEST MSG LINE 1/TEST MSG LINE 2/TEST MSG LINE 3|20");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertTrue(sign.contain("LINE 1"));
		assertFalse(sign.contain("LINE 4"));
	}

	public void testReplace() {
		TTDSignDetail sign = null;

		// Normal scenario - found old string
		sign = new TTDSignDetail("aa01");
		try {
			sign.setCommandList("1|TEST MSG LINE 1/TEST MSG LINE 2/TEST MSG LINE 3|20");
			sign.replace("LINE 1", "LINE 3");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals("1|TEST MSG LINE 3/TEST MSG LINE 2/TEST MSG LINE 3|20", sign.getCommandList());

		// Not found old string
		try {
			sign.setCommandList("1|TEST MSG LINE 1/TEST MSG LINE 2/TEST MSG LINE 3|20");
			sign.replace("LINE 4", "LINE 3");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals("1|TEST MSG LINE 1/TEST MSG LINE 2/TEST MSG LINE 3|20", sign.getCommandList());
	}

	public void testsetLineMsg() {
		TTDSignDetail sign = null;

		// Normal scenario - 3 lines
		sign = new TTDSignDetail("aa01");
		try {
			sign.setMsg("a/b/c");
			sign.setLineMsg();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals("a", sign.getLine1());
		assertEquals("b", sign.getLineTogg1());
		assertEquals("c", sign.getLineTogg2());
	}
}
