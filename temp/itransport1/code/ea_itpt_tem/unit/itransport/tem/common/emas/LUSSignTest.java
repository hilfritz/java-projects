package itransport.tem.common.emas;

import java.util.Hashtable;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import sg.com.steria.test.ExtendedTestCase;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;

public class LUSSignTest extends ExtendedTestCase {
	private static final Log LOG = LogFactory.getLog(LUSSignTest.class);

	protected void setUp() throws Exception {
		super.setUp();

		TEMPpty.DB_ACTIVATED = false;
		final Hashtable vmsPicCodeTable = new Hashtable();
		vmsPicCodeTable.put("1", "Recommended Speed 50km/h");
		vmsPicCodeTable.put("63", "Yellow Blank");
		final DataConfig dataConfig = DataConfig.getDataConfig();
		setPrivateField(dataConfig, "vmsPicCodeTable", vmsPicCodeTable);

		TEMPpty.delayMin = 0;
		TEMPpty.delayMax = 3600;
	}

	public void testLUSSign() {
		LUSSign lusSign = new LUSSign("an01");

		assertEquals("LUS", lusSign.getEqtCtrlType());
		assertEquals("an01", lusSign.getEqtSiteID());

		// Normal scenario
		try {
			lusSign = new LUSSign("an01", 25, 1000);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}

		// Abnormal scenario
		try {
			lusSign = new LUSSign("an01", 100, 1000);
			fail("Should raise an exception here");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
			System.out.println("Exception caught as expected: " + e.getMessage());
		}
	}

	public void testGetCommandList() {
		LUSSign lusSign = new LUSSign("an01");
		String expectedCmdList = null, actualCmdList = null;

		// Normal scenario: all in range
		try {
			lusSign = new LUSSign("an01", 25, 1000);
			actualCmdList = lusSign.getCommandList();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		expectedCmdList = "25|1000";
		assertEquals(expectedCmdList, actualCmdList);
	}

	public void testGetCommandListNoDelay() {
		LUSSign lusSign = new LUSSign("an01");
		String expectedCmdList = null, actualCmdList = null;

		// Normal scenario: all in range
		try {
			lusSign = new LUSSign("an01", 25, 1000);
			actualCmdList = lusSign.getCommandListNoDelay();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		expectedCmdList = "25";
		assertEquals(expectedCmdList, actualCmdList);
	}

	public void testSetCommandList() {
		final LUSSign lusSign = new LUSSign("an01");

		// Normal scenario: all in range
		try {
			lusSign.setCommandList("25|2000");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertEquals(25, lusSign.getPicCode());
		assertEquals(2000, lusSign.getDelay());

		// Abnormal scenario: no delimiter
		try {
			lusSign.setCommandList("252000");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}

		// Abnormal scenario: leading-zeros number
		try {
			lusSign.setCommandList("025|002000");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertEquals(25, lusSign.getPicCode());
		assertEquals(2000, lusSign.getDelay());

		// Abnormal scenario: wrong type
		try {
			lusSign.setCommandList("a|002|000");
			fail("Should raise an exception");
		} catch (final Exception e) {
			LOG.info("Exception caught as expected: " + e.getMessage());
			assertTrue(e instanceof TEMException);
		}

	}

	public void testSetCommandListNoDelay() {
		final LUSSign lusSign = new LUSSign("an01");

		// Normal scenario: all in range
		try {
			lusSign.setCommandListNoDelay("25");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertEquals(25, lusSign.getPicCode());

		// Abnormal scenario: delimiter
		try {
			lusSign.setCommandListNoDelay("25|2000");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}

		// Abnormal scenario: leading-zeros number
		try {
			lusSign.setCommandListNoDelay("025");
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertEquals(25, lusSign.getPicCode());

		// Abnormal scenario: wrong type
		try {
			lusSign.setCommandListNoDelay("a");
			fail("Should raise an exception");
		} catch (final Exception e) {
			LOG.info("Exception caught as expected: " + e.getMessage());
			assertTrue(e instanceof TEMException);
		}

	}
}
