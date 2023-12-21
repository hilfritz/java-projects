package itransport.tem.common.emas;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

public class DelayCmdTest extends TestCase {

	private static final Log LOG = LogFactory.getLog(DelayCmdTest.class);

	protected void setUp() throws Exception {
		super.setUp();
		TEMPpty.DB_ACTIVATED = false;

		TEMPpty.delayMax = 10;
		TEMPpty.delayMin = 1;
	}

	public void testGetCommandList() {
		DelayCmd dc = null;
		int myDelay = 1;
		try {
			dc = new DelayCmd(myDelay);
		} catch (TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertEquals(String.valueOf(myDelay), dc.getCommandList());
	}

	public void testSetCommandList() {
		DelayCmd dc = new DelayCmd();
		String myDelay = "5";

		try {
			dc.setCommandList(myDelay);
		} catch (TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} catch (NumberFormatException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}

		assertEquals(String.valueOf(myDelay), dc.getCommandList());

	}

	public void testGetCommandListNoDelay() {

		int myDelay = 5;
		DelayCmd dc = null;
		try {
			dc = new DelayCmd(myDelay);
		} catch (TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertEquals(String.valueOf(myDelay), dc.getCommandListNoDelay());

	}

	public void testSetCommandListNoDelay() {
		DelayCmd dc = new DelayCmd();
		String myDelay = "5";

		try {
			dc.setCommandListNoDelay(myDelay);
		} catch (TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} catch (NumberFormatException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}

		assertEquals(String.valueOf(myDelay), dc.getCommandListNoDelay());
	}

	public void testDelayCmd() {
		DelayCmd delayCmd = new DelayCmd();
		assertEquals("DL", delayCmd.getSysID());
		assertEquals(" ", delayCmd.getEqtCtrlType());
		assertEquals(" ", delayCmd.getEqtSiteID());

		int myDelay = 5;
		try {
			delayCmd = new DelayCmd(myDelay);
		} catch (TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertEquals("DL", delayCmd.getSysID());
		assertEquals(" ", delayCmd.getEqtCtrlType());
		assertEquals(" ", delayCmd.getEqtSiteID());
		assertEquals(5, delayCmd.getDelay());

	}

}
