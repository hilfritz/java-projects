package itransport.tem.common.emas;

import java.util.Hashtable;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import sg.com.steria.test.ExtendedTestCase;

import itransport.tem.common.emas.TMDSign;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;

public class TMDSignTest extends ExtendedTestCase {
	private static final Log LOG = LogFactory.getLog(TMDSignTest.class);

	// TODO check the TMD properties from existing config file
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

		TEMPpty.tmdCharMax = 18;
		TEMPpty.tmdLineMax = 2;
		TEMPpty.tmdPageMax = 2;

		TEMPpty.delayMin = 0;
		TEMPpty.delayMax = 30;
	}

	public void testTMDSign() {
		TMDSign sign = null;

		sign = new TMDSign("an01");
		assertEquals(0, sign.getPicCode()); // default pictogram code is 0
		assertEquals(",", sign.getMsg()); // default message is 2 empty lines,
		// no toggling
		assertEquals(0, sign.getFlashCode()); // default flash mode is 0 (no
		// flashing)
		assertEquals(0, sign.getDelay()); // default delay is 0

		try {
			sign = new TMDSign("an01", 1, "TEST,EMAS", 1, 10);
			assertEquals(1, sign.getPicCode());
			assertEquals("TEST,EMAS", sign.getMsg());
			assertEquals(1, sign.getFlashCode());
			assertEquals(10, sign.getDelay());
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}

	public void testGetCommandList() {
		final TMDSign sign = new TMDSign("an01");
		String actualCommandList = null, expectedCommandList = null;

		// empty scenario
		expectedCommandList = "0|0|,|0";
		actualCommandList = sign.getCommandList();
		assertEquals(expectedCommandList, actualCommandList);

		// normal scenario
		try {
			sign.setPicCode(0);
			sign.setFlashCode(1);
			sign.setMsgByLine("TEST EMAS", "TEST EMAS", "PAGE 1", "PAGE 2");
			sign.setDelay(10);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		expectedCommandList = "0|1|TEST EMAS/TEST EMAS,PAGE 1/PAGE 2|10";
		actualCommandList = sign.getCommandList();
		assertEquals(expectedCommandList, actualCommandList);

		// normal scenario - 1 line only
		try {
			sign.setPicCode(0);
			sign.setFlashCode(1);
			sign.setMsg("TEST EMAS,PAGE 1");
			sign.setDelay(10);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		expectedCommandList = "0|1|TEST EMAS,PAGE 1|10";
		actualCommandList = sign.getCommandList();
		assertEquals(expectedCommandList, actualCommandList);
	}

	public void testGetCommandListNoDelay() {
		final TMDSign sign = new TMDSign("an01");
		String actualCommandList = null, expectedCommandList = null;

		// empty scenario
		expectedCommandList = "0|0|,";
		actualCommandList = sign.getCommandListNoDelay();
		assertEquals(expectedCommandList, actualCommandList);

		// normal scenario
		try {
			sign.setPicCode(0);
			sign.setFlashCode(1);
			sign.setMsgByLine("TEST EMAS", "TEST EMAS", "PAGE 1", "PAGE 2");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		expectedCommandList = "0|1|TEST EMAS/TEST EMAS,PAGE 1/PAGE 2";
		actualCommandList = sign.getCommandListNoDelay();
		assertEquals(expectedCommandList, actualCommandList);

		// normal scenario - 1 line only
		try {
			sign.setPicCode(0);
			sign.setFlashCode(1);
			sign.setMsg("TEST EMAS,PAGE 1");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		expectedCommandList = "0|1|TEST EMAS,PAGE 1";
		actualCommandList = sign.getCommandListNoDelay();
		assertEquals(expectedCommandList, actualCommandList);
	}

	public void testSetMsgByLine() {
		final TMDSign sign = new TMDSign("an01");
		String actualMsg = null, expectedMsg = null;

		try {
			sign.setMsgByLine(null, null, null, null);
			fail("TEMExeception shouild have be thrown");
		} catch (final Exception e) {
			if (e instanceof TEMException) {
				System.out.println("Exception caught as expected: " + e.getMessage());
			} else {
				LOG.error("Exception caught: " + e.getMessage(),e);
				fail("Exception caught: " + e.getMessage());
			}
		}

		expectedMsg = ",";
		try {
			sign.setMsgByLine("", "", "", "");
			actualMsg = sign.getMsg();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertEquals(expectedMsg, actualMsg);

		expectedMsg = "EMAS,TESTING";
		try {
			sign.setMsgByLine("EMAS", "", "TESTING", "");
			actualMsg = sign.getMsg();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertEquals(expectedMsg, actualMsg);

		expectedMsg = "EMAS/TEST1,TESTING/";
		try {
			sign.setMsgByLine("EMAS", "TEST1", "TESTING", "");
			actualMsg = sign.getMsg();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertEquals(expectedMsg, actualMsg);

		expectedMsg = "EMAS/,TESTING/TEST2";
		try {
			sign.setMsgByLine("EMAS", "", "TESTING", "TEST2");
			actualMsg = sign.getMsg();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertEquals(expectedMsg, actualMsg);

		expectedMsg = "PLANT PRUNING ,";
		try {
			sign.setMsgByLine("PLANT PRUNING ", "", "", "");
			actualMsg = sign.getMsg();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertEquals(expectedMsg, actualMsg);
	}

	public void testsetCommandList() {
		final TMDSign sign = new TMDSign("an01");
		String actualMsg = null, expectedMsg = null;
		int actualPicto = 0, expectedPicto = 0;
		int actualFlashMode = 0, expectedFlashMode = 0;
		int actualDelay = 0, expectedDelay = 0;

		expectedPicto = 0;
		expectedFlashMode = 1;
		expectedMsg = "TEST EMAS/TEST EMAS,PAGE 1/PAGE 2";
		expectedDelay = 10;

		try {
			sign.setCommandList("0|1|TEST EMAS/TEST EMAS,PAGE 1/PAGE 2|10");
			actualPicto = sign.getPicCode();
			actualFlashMode = sign.getFlashCode();
			actualMsg = sign.getMsg();
			actualDelay = sign.getDelay();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertEquals(expectedPicto, actualPicto);
		assertEquals(expectedFlashMode, actualFlashMode);
		assertEquals(expectedMsg, actualMsg);
		assertEquals(expectedDelay, actualDelay);
	}

	public void testsetCommandListNoDelay() {
		final TMDSign sign = new TMDSign("an01");
		String actualMsg = null, expectedMsg = null;
		int actualPicto = 0, expectedPicto = 0;
		int actualFlashMode = 0, expectedFlashMode = 0;

		expectedPicto = 0;
		expectedFlashMode = 1;
		expectedMsg = "TEST EMAS/TEST EMAS,PAGE 1/PAGE 2";
		try {
			sign.setCommandListNoDelay("0|1|TEST EMAS/TEST EMAS,PAGE 1/PAGE 2");
			actualPicto = sign.getPicCode();
			actualFlashMode = sign.getFlashCode();
			actualMsg = sign.getMsg();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertEquals(expectedPicto, actualPicto);
		assertEquals(expectedFlashMode, actualFlashMode);
		assertEquals(expectedMsg, actualMsg);
	}

	public void testSetMsg() {
		final TMDSign sign = new TMDSign("an01");

		try {
			sign.setMsg("PLANT PRUNING ," + null);
		} catch (final Exception e) {
			fail("An exception must not be raised");
		}
		assertEquals("PLANT PRUNING ,null", sign.getMsg());

		try {
			sign.setMsg("This is a super long message I want to test right here");
			fail("An exception should be raised");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}

	}

	public void testSetPicCode() {
		// Test the exception pic code out of range only
		final TMDSign sign = new TMDSign("an01");
		try {
			sign.setPicCode(100);
			fail("An exception should be raised");
		} catch (final Exception e) {
			System.out.println("Exception caught as expected: " + e.getMessage());
			assertTrue(e instanceof TEMException);
		}
	}

}
