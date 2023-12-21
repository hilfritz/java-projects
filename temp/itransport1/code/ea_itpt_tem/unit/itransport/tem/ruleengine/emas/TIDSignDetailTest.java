package itransport.tem.ruleengine.emas;

import java.util.Hashtable;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import sg.com.steria.test.ExtendedTestCase;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;

public class TIDSignDetailTest extends ExtendedTestCase {
	private static final Log LOG = LogFactory.getLog(TIDSignDetailTest.class);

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

		TEMPpty.tidCharMax = 18;
		TEMPpty.tidLineMax = 2;
		TEMPpty.tidPageMax = 2;

		TEMPpty.delayMin = 0;
		TEMPpty.delayMax = 30;
	}

	public void testTIDSignDetail() {
		TIDSignDetail sign = null;

		sign = new TIDSignDetail("am01");
		assertEquals(0, sign.getPicCode()); // default pictogram code is 0
		assertEquals(",", sign.getMsg()); // default message is 2 empty lines,
		// no toggling
		assertEquals(0, sign.getFlashCode()); // default flash mode is 0 (no
		// flashing)
		assertEquals(0, sign.getDelay()); // default delay is 0

		try {
			sign = new TIDSignDetail("Test_eqtSiteID");
			assertEquals(0, sign.getPicCode());
			assertEquals("Test_eqtSiteID", sign.getEqtSiteID());
			assertEquals(",", sign.getMsg());
			assertEquals(0, sign.getFlashCode());
			assertEquals(0, sign.getDelay());
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
	}

	public void testSetZoneType() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");

		sign.setZoneType("testZone");
		assertEquals("testZone", sign.getZoneType());

	}

	public void testGetZoneType() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");

		sign.setZoneType("testZone");
		assertEquals("testZone", sign.getZoneType());
	}

	public void testSetZoneTypeCode() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");

		sign.setZoneTypeCode(2);
		assertEquals(2, sign.getZoneTypeCode());
	}

	public void testGetZoneTypeCode() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");

		sign.setZoneTypeCode(5);
		assertEquals(5, sign.getZoneTypeCode());
	}

	public void testIsWithinQ() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");

		sign.setWithinQ(5);
		assertEquals(5, sign.isWithinQ());
	}

	public void testSetWithinQ() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");

		sign.setWithinQ(5);
		assertEquals(5, sign.isWithinQ());
	}

	public void testIsEvtCloseToJointPoint() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");

		sign.setEvtCloseToJointPointFlag(5);
		assertEquals(5, sign.isEvtCloseToJointPoint());
	}

	public void testSetEvtCloseToJointPointFlag() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");

		sign.setEvtCloseToJointPointFlag(5);
		assertEquals(5, sign.isEvtCloseToJointPoint());
	}

	public void testGetIndex() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");

		sign.setIndex(5);
		assertEquals(5, sign.getIndex());
	}

	public void testSetIndex() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");

		sign.setIndex(5);
		assertEquals(5, sign.getIndex());
	}

	public void testGetKmMark() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");

		sign.setKmMark(55);
		assertEquals(55, (long) sign.getKmMark());
	}

	public void testSetKmMark() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");

		sign.setKmMark(2);
		assertEquals(2, (long) sign.getKmMark());
	}

	public void testGetEventNo() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");

		sign.setEventNo(20);
		assertEquals(20, sign.getEventNo());
	}

	public void testSetEventNo() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");

		sign.setEventNo(20);
		assertEquals(20, sign.getEventNo());
	}

	public void testIsSameID() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");

		final int output = sign.isSameID("Test_eqtSiteID");
		assertEquals(1, output);
	}

	public void testSetLineMsg() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");

		try {
			sign.setMsg("Test 1/Test 2,Test 3/Test 4");
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
		sign.setLineMsg();

		assertEquals("Test 1", sign.getLine1Msg());
		assertEquals("Test 2", sign.getLine1ToggMsg());
		assertEquals("Test 3", sign.getLine2Msg());
		assertEquals("Test 4", sign.getLine2ToggMsg());

		try {
			sign.setMsg("Test 1/Test 2/Test 3, Test4,Test 5/Test6");
			fail("an exception should be raised");
		} catch (final TEMException e) {
			System.out.println("Exception caught as expected: " + e.getMessage());
		}
		sign.setLineMsg();

		assertEquals("Test 1", sign.getLine1Msg());
		assertEquals("Test 2", sign.getLine1ToggMsg());
		assertEquals("Test 3", sign.getLine2Msg());
		assertEquals("Test 4", sign.getLine2ToggMsg());
	}

	public void testHasProposed() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");
		sign.setHasProposed(true);
		assertTrue(sign.hasProposed());
	}

	public void testSetHasProposed() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");
		sign.setHasProposed(true);
		assertTrue(sign.hasProposed());
	}

	public void testContain() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");
		try {
			sign.setCommandList("1|0|contains !|4");
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertTrue(sign.contain("!"));
	}

	public void testReplace() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");
		try {
			sign.setCommandList("1|0|Message|4");
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
		sign.replace("Message", "THAT");
		String cmd = sign.getCommandList();
		assertEquals("1|0|THAT|4", cmd);

		sign.replace("4", "0");
		cmd = sign.getCommandList();
		assertEquals("1|0|THAT|0", cmd);
	}

	public void testSetAdjTIDType() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");
		sign.setAdjTIDType(10);
		assertEquals(10, sign.isAdjTIDDisplayAftExitD());
	}

	public void testIsAdjTIDDisplayAftExitD() {
		final TIDSignDetail sign = new TIDSignDetail("Test_eqtSiteID");
		sign.setAdjTIDType(10);
		assertEquals(10, sign.isAdjTIDDisplayAftExitD());
	}

}
