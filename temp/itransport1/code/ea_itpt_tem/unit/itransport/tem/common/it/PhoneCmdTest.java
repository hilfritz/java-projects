package itransport.tem.common.it;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

public class PhoneCmdTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(PhoneCmdTest.class);

	protected void setUp() throws Exception {
		super.setUp();

		TEMPpty.delayMin = 0;
		TEMPpty.delayMax = 3600;
	}

	public void testPhoneCmd() {
		final PhoneCmd phoneCmd = new PhoneCmd();

		assertEquals("-1", phoneCmd.getCmdID());
		assertEquals("IT", phoneCmd.getSysID());
		assertEquals("PHONE", phoneCmd.getEqtCtrlType());
		assertEquals(" ", phoneCmd.getEqtSiteID());
		assertEquals(0, phoneCmd.getDelay());

	}

	public void testGetCommandList() {
		final PhoneCmd phoneCmd = new PhoneCmd();
		try {
			phoneCmd.setDelay(12);
			assertEquals("12", phoneCmd.getCommandList());
		} catch (final Exception e) {
			LOG.error("Exception in testGetCommandList: " + e.getMessage());
			fail("Exception caught: " + e.getMessage());
		}

	}

	public void testSetCommandList() {
		final PhoneCmd phoneCmd = new PhoneCmd();

		// Normal scenario
		try {
			phoneCmd.setCommandList("100");
			assertEquals("100", phoneCmd.getCommandList());
		} catch (final Exception e) {
			LOG.error("Exception in testSetCommandList: " + e.getMessage());
			fail("Exception caught: " + e.getMessage());
		}

		// Wrong data type
		try {
			phoneCmd.setCommandList("10a");
			fail("Exception should be raised here");
		} catch (final Exception e) {
			assertTrue(e instanceof TEMException);
		}
	}

	public void testSetCommandListNoDelay() {
		final PhoneCmd phoneCmd = new PhoneCmd();
		try {
			phoneCmd.setCommandListNoDelay("Anystring");
			assertEquals("", phoneCmd.getCommandListNoDelay());

		} catch (TEMException e) {
			LOG.error("Exception in testSetCommandListNoDelay: " + e.getMessage());
			fail("Exception caught: " + e.getMessage());
		}

	}
}
