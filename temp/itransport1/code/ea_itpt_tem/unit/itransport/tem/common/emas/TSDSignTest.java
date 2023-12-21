package itransport.tem.common.emas;

import java.util.Hashtable;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import sg.com.steria.test.ExtendedTestCase;

import itransport.tem.common.emas.TSDSign;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;

public class TSDSignTest extends ExtendedTestCase {
	private static final Log LOG = LogFactory.getLog(TSDSignTest.class);

	protected void setUp() throws Exception {
		super.setUp();

		TEMPpty.DB_ACTIVATED = false;
		final Hashtable vmsPicCodeTable = new Hashtable();
		vmsPicCodeTable.put("1", "Recommended Speed 50km/h");
		vmsPicCodeTable.put("63", "Yellow Blank");
		final DataConfig dataConfig = DataConfig.getDataConfig();
		setPrivateField(dataConfig, "vmsPicCodeTable", vmsPicCodeTable);

		TEMPpty.flashMin = 0;
		TEMPpty.flashMax = 1;
		TEMPpty.delayMin = 0;
		TEMPpty.delayMax = 30;
	}

	public void testGetCommandList() {
		final TSDSign sign = new TSDSign("TSDSignTesting");
		String actualCommandList = null, expectedCommandList = null;

		// empty scenario
		// piccode|flashcode|delay
		expectedCommandList = "0|0|0";
		actualCommandList = sign.getCommandList();
		assertEquals(expectedCommandList, actualCommandList);

		// normal scenario
		try {
			sign.setFlashCode(1);
			sign.setPicCode(0);
			sign.setDelay(20);
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		expectedCommandList = "0|1|20";
		actualCommandList = sign.getCommandList();
		assertEquals(expectedCommandList, actualCommandList);
	}

	public void testGetCommandListNoDelay() {
		final TSDSign sign = new TSDSign("TSDSignTesting");
		String actualCommandList = null, expectedCommandList = null;

		// empty scenario
		// piccode|flashcode|delay
		expectedCommandList = "0|0";
		actualCommandList = sign.getCommandListNoDelay();
		assertEquals(expectedCommandList, actualCommandList);

		// normal scenario
		try {
			sign.setFlashCode(1);
			sign.setPicCode(0);
			sign.setDelay(20);
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		expectedCommandList = "0|1";
		actualCommandList = sign.getCommandListNoDelay();
		assertEquals(expectedCommandList, actualCommandList);
	}

	public void testSetCommandList() {
		final TSDSign sign = new TSDSign("TSDSignTesting");
		String cmdListWithDelay = null;
		int expectedFlashCode, expectedDelay, expectedPicCode, actualFlashCode, actualDelay, actualPicCode;

		// Empty scenario
		cmdListWithDelay = "0|0|0";

		try {
			sign.setCommandList(cmdListWithDelay);
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}

		expectedFlashCode = 0;
		expectedPicCode = 0;
		expectedDelay = 0;
		actualPicCode = sign.getPicCode();
		actualFlashCode = sign.getFlashCode();
		actualDelay = sign.getDelay();

		assertEquals(expectedFlashCode, actualFlashCode);
		assertEquals(expectedDelay, actualDelay);
		assertEquals(expectedPicCode, actualPicCode);

		// Normal scenario
		cmdListWithDelay = "0|1|20";
		try {
			sign.setCommandList(cmdListWithDelay);
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		expectedPicCode = 0;
		expectedFlashCode = 1;
		expectedDelay = 20;
		actualPicCode = sign.getPicCode();
		actualFlashCode = sign.getFlashCode();
		actualDelay = sign.getDelay();
		assertEquals(expectedFlashCode, actualFlashCode);
		assertEquals(expectedDelay, actualDelay);
		assertEquals(expectedPicCode, actualPicCode);

		// Test Exception : put a String as parameter
		cmdListWithDelay = "0|cmdList With Delay|20";
		try {
			sign.setCommandList(cmdListWithDelay);
			fail("An exception should be raised");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}

		// Test Exception : put a pic code out of range
		cmdListWithDelay = "105|0|20";
		try {
			sign.setCommandList(cmdListWithDelay);
			fail("An exception should be raised");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}

		// Test Exception : Format inconsistent with ICD
		cmdListWithDelay = "0|1";
		try {
			sign.setCommandList(cmdListWithDelay);

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertEquals(0, sign.getPicCode());
		assertEquals(0, sign.getFlashCode());
	}

	public void testSetCommandListNoDelay() {
		final TSDSign sign = new TSDSign("TSDSignTesting");
		String cmdListNoDelay = null;
		int expectedFlashCode, expectedPicCode, actualFlashCode, actualPicCode;

		cmdListNoDelay = "0|0";
		try {
			sign.setCommandListNoDelay(cmdListNoDelay);
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		expectedFlashCode = 0;
		expectedPicCode = 0;
		actualPicCode = sign.getPicCode();
		actualFlashCode = sign.getFlashCode();
		assertEquals(expectedFlashCode, actualFlashCode);
		assertEquals(expectedPicCode, actualPicCode);

		// Normal scenario
		cmdListNoDelay = "0|1";
		try {
			sign.setCommandListNoDelay(cmdListNoDelay);
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		expectedPicCode = 0;
		expectedFlashCode = 1;
		actualPicCode = sign.getPicCode();
		actualFlashCode = sign.getFlashCode();
		assertEquals(expectedFlashCode, actualFlashCode);
		assertEquals(expectedPicCode, actualPicCode);

		// Test Exception : put a String as parameter
		cmdListNoDelay = "0|cmdList No Delay";
		try {
			sign.setCommandListNoDelay(cmdListNoDelay);
			fail("An exception should be raised");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}

		// Test Exception : put a String as parameter
		cmdListNoDelay = "cmdList No Delay|1";
		try {
			sign.setCommandListNoDelay(cmdListNoDelay);
			fail("An exception should be raised");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}

		// Test Exception : put a pic code out of range
		cmdListNoDelay = "105|0";
		try {
			sign.setCommandListNoDelay(cmdListNoDelay);
			fail("An exception should be raised");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}

		// Test Exception : Format inconsistent with ICD
		cmdListNoDelay = "0|1|20";
		try {
			sign.setCommandListNoDelay(cmdListNoDelay);

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertEquals(0, sign.getPicCode());
		assertEquals(0, sign.getFlashCode());
	}

	public void testTSDSign() {

		// Test constructor TSDSign(final String neweqtSiteID)
		TSDSign sign = null;

		// Normal scenario
		String expectedEqtSiteID = "TSDSignTesting";
		sign = new TSDSign(expectedEqtSiteID);
		assertEquals(0, sign.getFlashCode()); // default flash mode is 0 (no
		// flashing)
		assertEquals(0, sign.getDelay()); // default delay is 0
		assertEquals("TSD", sign.getEqtCtrlType());
		assertEquals(expectedEqtSiteID, sign.getEqtSiteID());

		// Test constructor TSDSign(final String neweqtSiteID, final int
		// newpicCode, final int newflashCode, final int newdelay)
		expectedEqtSiteID = "TSDSignTesting";
		int expectedPicCode = 0;
		int expectedFlashCode = 1;
		int expectedDelay = 10;
		try {
			sign = new TSDSign(expectedEqtSiteID, expectedPicCode, expectedFlashCode, expectedDelay);
			assertEquals(expectedEqtSiteID, sign.getEqtSiteID());
			assertEquals(expectedPicCode, sign.getPicCode());
			assertEquals(expectedFlashCode, sign.getFlashCode());
			assertEquals(expectedDelay, sign.getDelay());

		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}

		// Test exception
		expectedEqtSiteID = "TSDSignTesting";
		expectedPicCode = 105;
		expectedFlashCode = 1;
		expectedDelay = 10;
		try {
			sign = new TSDSign(expectedEqtSiteID, expectedPicCode, expectedFlashCode, expectedDelay);
			fail("An exception should be raised");

		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}

	}

	public void testSetPicCode() {
		// Normal scenario
		TSDSign sign = null;
		sign = new TSDSign("TestTSDSign");
		try {
			sign.setPicCode(0);
		} catch (final TEMException e1) {
			LOG.error("Exception caught: " + e1.getMessage(), e1);
		}
		assertEquals(0, sign.getPicCode());

		// Exception scenario
		try {
			sign.setPicCode(103);
			fail("An exception should be raised");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}

	}

	public void testSetFlashCode() {
		// Normal scenario
		TSDSign sign = null;
		sign = new TSDSign("TestTSDSign");
		try {
			sign.setFlashCode(0);
		} catch (final TEMException e1) {
			LOG.error("Exception caught: " + e1.getMessage(), e1);
		}
		assertEquals(0, sign.getFlashCode());

		// Exception scenario
		try {
			sign.setFlashCode(5);
			fail("An exception should be raised");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}
	}

}
