package itransport.tem.common.emas;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

public class TTDSignTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(TTDSignTest.class);

	protected void setUp() throws Exception {
		super.setUp();
		TEMPpty.DB_ACTIVATED = false;

		TEMPpty.flashMin = 0;
		TEMPpty.flashMax = 5;
		TEMPpty.delayMin = 0;
		TEMPpty.delayMax = 30;
		TEMPpty.ttdCharMax = 18;
		TEMPpty.ttdLineMax = 2;
		TEMPpty.ttdPageMax = 3;
	}

	public void testTTDSign() {
		TTDSign sign = null;

		// Normal scenario
		sign = new TTDSign("TTDSignTesting");

		assertEquals("", sign.getMsg()); // default message is an empty string
		assertEquals(0, sign.getFlashCode()); // default flash mode is 0 (no
		// flashing)
		assertEquals(0, sign.getDelay()); // default delay is 0

		try {
			sign = new TTDSign("TTDSignTesting", "TEST,MESSAGE", 1, 20);
			assertEquals("TEST,MESSAGE", sign.getMsg());
			assertEquals(1, sign.getFlashCode());
			assertEquals(20, sign.getDelay());
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}

		// Test exception
		try {
			sign = new TTDSign("mySiteId", "myMsg", 0, 50);
			fail("An exception should raised");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}

		// set a cmd status
		sign.setCmdStatus("Status1");
		assertEquals("Status1", sign.getCmdStatus());

		// set a cmd id
		sign.setCmdID("CmdID_1");
		assertEquals("CmdID_1", sign.getCmdID());

		// set a sys id
		sign.setSysID("SysID_1");
		assertEquals("SysID_1", sign.getSysID());

	}

	public void testGetCommandList() {
		final TTDSign sign = new TTDSign("TTDSignTesting");
		String actualCommandList = null, expectedCommandList = null;

		// empty scenario
		// flashCode|msg|delay
		expectedCommandList = "0||0";
		actualCommandList = sign.getCommandList();
		assertEquals(expectedCommandList, actualCommandList);

		// normal scenario
		try {

			sign.setFlashCode(1);
			sign.setMsgByLine("TEST MSG LINE 1", "TEST MSG LINE 2", "TEST MSG LINE 3");
			sign.setDelay(20);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail();
		}
		expectedCommandList = "1|TEST MSG LINE 1/TEST MSG LINE 2/TEST MSG LINE 3|20";
		actualCommandList = sign.getCommandList();
		assertEquals(expectedCommandList, actualCommandList);

		// scenario with line 1 and line 2 not empty
		try {

			sign.setFlashCode(1);
			sign.setMsgByLine("TEST MSG LINE 1", "TEST MSG LINE 2", "");
			sign.setDelay(0);
		} catch (final Exception e) {
			fail();
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		expectedCommandList = "1|TEST MSG LINE 1/TEST MSG LINE 2|0";
		actualCommandList = sign.getCommandList();
		assertEquals(expectedCommandList, actualCommandList);

		// scenario with line 1 and line 3 not empty
		try {

			sign.setFlashCode(1);
			sign.setMsgByLine("TEST MSG LINE 1", "", "TEST MSG LINE 3");
			sign.setDelay(30);
		} catch (final Exception e) {
			fail();
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		expectedCommandList = "1|TEST MSG LINE 1/TEST MSG LINE 3|30";
		actualCommandList = sign.getCommandList();
		assertEquals(expectedCommandList, actualCommandList);

		// scenario with line 2 and line 3 not empty
		try {

			sign.setFlashCode(1);
			sign.setMsgByLine("", "TEST MSG LINE 2", "TEST MSG LINE 3");
			sign.setDelay(25);
		} catch (final Exception e) {
			fail();
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		expectedCommandList = "1|TEST MSG LINE 2/TEST MSG LINE 3|25";
		actualCommandList = sign.getCommandList();
		assertEquals(expectedCommandList, actualCommandList);

		// scenario with line 1 not empty only
		try {

			sign.setFlashCode(1);
			sign.setMsgByLine("TEST MSG LINE 1", "", "");
			sign.setDelay(25);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail();
		}
		expectedCommandList = "1|TEST MSG LINE 1|25";
		actualCommandList = sign.getCommandList();
		assertEquals(expectedCommandList, actualCommandList);

		// scenario with line 2 not empty only
		try {

			sign.setFlashCode(1);
			sign.setMsgByLine("", "TEST MSG LINE 2", "");
			sign.setDelay(5);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail();
		}
		expectedCommandList = "1|TEST MSG LINE 2|5";
		actualCommandList = sign.getCommandList();
		assertEquals(expectedCommandList, actualCommandList);

		// scenario with line 2 not empty only
		try {

			sign.setFlashCode(1);
			sign.setMsgByLine("", "", "TEST MSG LINE 3");
			sign.setDelay(6);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail();
		}
		expectedCommandList = "1|TEST MSG LINE 3|6";
		actualCommandList = sign.getCommandList();
		assertEquals(expectedCommandList, actualCommandList);
	}

	public void testGetCommandListNoDelay() {
		final TTDSign sign = new TTDSign("TTDSignTesting");
		String actualCommandList = null, expectedCommandList = null;

		// empty scenario
		// flashCode|msg|delay
		expectedCommandList = "0|";
		actualCommandList = sign.getCommandListNoDelay();
		assertEquals(expectedCommandList, actualCommandList);

		// normal scenario
		try {

			sign.setFlashCode(1);
			sign.setMsgByLine("TEST MSG LINE 1", "TEST MSG LINE 2", "TEST MSG LINE 3");

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail();
		}
		expectedCommandList = "1|TEST MSG LINE 1/TEST MSG LINE 2/TEST MSG LINE 3";
		actualCommandList = sign.getCommandListNoDelay();
		assertEquals(expectedCommandList, actualCommandList);

		// scenario with line 1 and line 2 not empty
		try {

			sign.setFlashCode(1);
			sign.setMsgByLine("TEST MSG LINE 1", "TEST MSG LINE 2", "");

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		expectedCommandList = "1|TEST MSG LINE 1/TEST MSG LINE 2";
		actualCommandList = sign.getCommandListNoDelay();
		assertEquals(expectedCommandList, actualCommandList);

		// scenario with line 1 and line 3 not empty
		try {

			sign.setFlashCode(1);
			sign.setMsgByLine("TEST MSG LINE 1", "", "TEST MSG LINE 3");

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		expectedCommandList = "1|TEST MSG LINE 1/TEST MSG LINE 3";
		actualCommandList = sign.getCommandListNoDelay();
		assertEquals(expectedCommandList, actualCommandList);

		// scenario with line 2 and line 3 not empty
		try {

			sign.setFlashCode(1);
			sign.setMsgByLine("", "TEST MSG LINE 2", "TEST MSG LINE 3");

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		expectedCommandList = "1|TEST MSG LINE 2/TEST MSG LINE 3";
		actualCommandList = sign.getCommandListNoDelay();
		assertEquals(expectedCommandList, actualCommandList);

		// scenario with line 1 not empty only
		try {

			sign.setFlashCode(1);
			sign.setMsgByLine("TEST MSG LINE 1", "", "");
			sign.setDelay(25);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		expectedCommandList = "1|TEST MSG LINE 1";
		actualCommandList = sign.getCommandListNoDelay();
		assertEquals(expectedCommandList, actualCommandList);

		// scenario with line 2 not empty only
		try {

			sign.setFlashCode(1);
			sign.setMsgByLine("", "TEST MSG LINE 2", "");
			sign.setDelay(5);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		expectedCommandList = "1|TEST MSG LINE 2";
		actualCommandList = sign.getCommandListNoDelay();
		assertEquals(expectedCommandList, actualCommandList);

		// scenario with line 2 not empty only
		try {

			sign.setFlashCode(1);
			sign.setMsgByLine("", "", "TEST MSG LINE 3");
			sign.setDelay(6);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		expectedCommandList = "1|TEST MSG LINE 3";
		actualCommandList = sign.getCommandListNoDelay();
		assertEquals(expectedCommandList, actualCommandList);
	}

	public void testSetCommandList() {
		final TTDSign sign = new TTDSign("TTDSignTesting");
		String cmdListWithDelay = null;
		int expectedFlashCode, expectedDelay, actualFlashCode, actualDelay;
		String expectedMsg = null, actualMsg = null;

		// Empty scenario ==> trigger Format inconsistent with ICD
		cmdListWithDelay = "0||0";

		try {
			sign.setCommandList(cmdListWithDelay);
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

		expectedFlashCode = 0;
		expectedMsg = "";
		expectedDelay = 0;

		actualFlashCode = sign.getFlashCode();
		actualDelay = sign.getDelay();
		actualMsg = sign.getMsg();

		assertEquals(expectedFlashCode, actualFlashCode);
		assertEquals(expectedDelay, actualDelay);
		assertEquals(expectedMsg, actualMsg);

		// Normal scenario
		cmdListWithDelay = "1|TEST MSG LINE 1/TEST MSG LINE 2/TEST MSG LINE 3|20";

		try {
			sign.setCommandList(cmdListWithDelay);
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

		expectedFlashCode = 1;
		expectedMsg = "TEST MSG LINE 1/TEST MSG LINE 2/TEST MSG LINE 3";
		expectedDelay = 20;

		actualFlashCode = sign.getFlashCode();
		actualDelay = sign.getDelay();
		actualMsg = sign.getMsg();

		assertEquals(expectedFlashCode, actualFlashCode);
		assertEquals(expectedDelay, actualDelay);
		assertEquals(expectedMsg, actualMsg);

		// Scenario with one line empty
		cmdListWithDelay = "1|TEST MSG LINE 1/TEST MSG LINE 2|20";

		try {
			sign.setCommandList(cmdListWithDelay);
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

		expectedFlashCode = 1;
		expectedMsg = "TEST MSG LINE 1/TEST MSG LINE 2";
		expectedDelay = 20;

		actualFlashCode = sign.getFlashCode();
		actualDelay = sign.getDelay();
		actualMsg = sign.getMsg();

		assertEquals(expectedFlashCode, actualFlashCode);
		assertEquals(expectedDelay, actualDelay);
		assertEquals(expectedMsg, actualMsg);

		// Scenario with two line empty
		cmdListWithDelay = "1|TEST MSG LINE 1|20";

		try {
			sign.setCommandList(cmdListWithDelay);
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

		expectedFlashCode = 1;
		expectedMsg = "TEST MSG LINE 1";
		expectedDelay = 20;

		actualFlashCode = sign.getFlashCode();
		actualDelay = sign.getDelay();
		actualMsg = sign.getMsg();

		assertEquals(expectedFlashCode, actualFlashCode);
		assertEquals(expectedDelay, actualDelay);
		assertEquals(expectedMsg, actualMsg);

		// Test Exception flash code out of range
		cmdListWithDelay = "10|TEST MSG LINE 1/TEST MSG LINE 2|20";

		try {
			sign.setCommandList(cmdListWithDelay);
			fail("An exception should be raised");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}

	}

	public void testSetCommandListNoDelay() {
		final TTDSign sign = new TTDSign("TTDSignTesting");
		String cmdListNoDelay = null;
		int expectedFlashCode, actualFlashCode;
		String expectedMsg = null, actualMsg = null;

		// Empty scenario
		cmdListNoDelay = "0|";

		try {
			sign.setCommandListNoDelay(cmdListNoDelay);
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

		expectedFlashCode = 0;
		expectedMsg = "";

		actualFlashCode = sign.getFlashCode();
		actualMsg = sign.getMsg();

		assertEquals(expectedFlashCode, actualFlashCode);
		assertEquals(expectedMsg, actualMsg);

		// Normal scenario
		cmdListNoDelay = "1|TEST MSG LINE 1/TEST MSG LINE 2/TEST MSG LINE 3";

		try {
			sign.setCommandListNoDelay(cmdListNoDelay);
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail();
		}

		expectedFlashCode = 1;
		expectedMsg = "TEST MSG LINE 1/TEST MSG LINE 2/TEST MSG LINE 3";

		actualFlashCode = sign.getFlashCode();
		actualMsg = sign.getMsg();

		assertEquals(expectedFlashCode, actualFlashCode);
		assertEquals(expectedMsg, actualMsg);

		// Scenario with one line empty
		cmdListNoDelay = "1|TEST MSG LINE 1/TEST MSG LINE 2";

		try {
			sign.setCommandListNoDelay(cmdListNoDelay);
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

		expectedFlashCode = 1;
		expectedMsg = "TEST MSG LINE 1/TEST MSG LINE 2";

		actualFlashCode = sign.getFlashCode();
		actualMsg = sign.getMsg();

		assertEquals(expectedFlashCode, actualFlashCode);
		assertEquals(expectedMsg, actualMsg);

		// Scenario with two line empty
		cmdListNoDelay = "1|TEST MSG LINE 1";

		try {
			sign.setCommandListNoDelay(cmdListNoDelay);
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

		expectedFlashCode = 1;
		expectedMsg = "TEST MSG LINE 1";

		actualFlashCode = sign.getFlashCode();
		actualMsg = sign.getMsg();

		assertEquals(expectedFlashCode, actualFlashCode);
		assertEquals(expectedMsg, actualMsg);

		// Scenario with ICD Format inconsistent
		cmdListNoDelay = "1|TEST MSG LINE 1/TEST MSG LINE 2|toto";

		try {
			sign.setCommandListNoDelay(cmdListNoDelay);
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

		expectedFlashCode = 0;
		expectedMsg = "";

		actualFlashCode = sign.getFlashCode();
		actualMsg = sign.getMsg();

		assertEquals(expectedFlashCode, actualFlashCode);
		assertEquals(expectedMsg, actualMsg);

		// Test Exception flash code out of range
		cmdListNoDelay = "10|TEST MSG LINE 1/TEST MSG LINE 2";

		try {
			sign.setCommandListNoDelay(cmdListNoDelay);
			fail("An exception should be raised");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}

		expectedFlashCode = 0;
		expectedMsg = "";

		actualFlashCode = sign.getFlashCode();
		actualMsg = sign.getMsg();

		assertEquals(expectedFlashCode, actualFlashCode);
		assertEquals(expectedMsg, actualMsg);
	}

	public void testTTDSignString() {
		final TTDSign sign = new TTDSign("myEqtSiteID");
		final String expectedSiteId = "myEqtSiteID";
		final String actualSiteId = sign.getEqtSiteID();
		final String expectedEqtCtrlType = "TTD";
		final String actualEqtCtrlType = sign.getEqtCtrlType();

		assertEquals(expectedSiteId, actualSiteId);
		assertEquals(expectedEqtCtrlType, actualEqtCtrlType);

	}

	public void testSetMsgByLine() {
		String expected = null, actual = null;

		// Testing exception
		final TTDSign sign = new TTDSign("test");
		try {
			sign.setMsgByLine("LINE1, LINE1 bis", "LINE2, LINE2 bis", "line3");
			fail("An exception should raised");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}

		// 1 page only
		try {
			expected = "LINE1";
			sign.setMsgByLine("LINE1", "", "");
			actual = sign.getMsg();
			assertEquals(expected, actual);

			expected = "LINE2";
			sign.setMsgByLine("", "LINE2", "");
			actual = sign.getMsg();
			assertEquals(expected, actual);

			expected = "LINE3";
			sign.setMsgByLine("", "", "LINE3");
			actual = sign.getMsg();
			assertEquals(expected, actual);
		} catch (final Exception e) {
			fail("An exception should NOT be raised");
		}

		// 2 pages
		try {
			expected = "LINE1/LINE2";
			sign.setMsgByLine("LINE1", "LINE2", "");
			actual = sign.getMsg();
			assertEquals(expected, actual);

			expected = "LINE2/LINE3";
			sign.setMsgByLine("", "LINE2", "LINE3");
			actual = sign.getMsg();
			assertEquals(expected, actual);

			expected = "LINE1/LINE3";
			sign.setMsgByLine("LINE1", "", "LINE3");
			actual = sign.getMsg();
			assertEquals(expected, actual);
		} catch (final Exception e) {
			fail("An exception should NOT be raised");
		}

		// 3 pages
		try {
			expected = "LINE1/LINE2/LINE3";
			sign.setMsgByLine("LINE1", "LINE2", "LINE3");
			actual = sign.getMsg();
			assertEquals(expected, actual);
		} catch (final Exception e) {
			fail("An exception should NOT be raised");
		}

	}

	public void testSetMsg() {
		final TTDSign sign = new TTDSign("test");

		try {
			final String line1 = "PLANT PRUNING ";
			final String line2 = null;
			sign.setMsg(line1 + "," + line2);
		} catch (final Exception e) {
			fail("An exception must not be raised");
		}
		assertEquals("PLANT PRUNING ,null", sign.getMsg());

		// Testing the exceptions
		// max number of lines
		try {
			sign.setMsg("LINE1, LINE1 bis, LINE2, LINE3, LINE 4, LINE5");
			fail("An exception should raised");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}

		// max number of page
		try {
			sign.setMsg("LINE1/LINE1 bis/ LINE2/LINE2 bis/LINE3/LINE4/LINE5");
			fail("An exception should raised");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}

		// max number of char
		try {
			sign.setMsg("This is a very long message");
			fail("An exception should raised");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}
	}

}
