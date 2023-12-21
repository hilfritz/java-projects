package itransport.tem.common.it;

import junit.framework.TestCase;

import itransport.tem.common.it.FaxCmd;

public class FaxCmdTest extends TestCase {
	protected void setUp() throws Exception {
		super.setUp();
	}

	public void testFaxCmd() {
		final FaxCmd faxCmd = new FaxCmd();

		assertEquals("-1", faxCmd.getCmdID());
		assertEquals("IT", faxCmd.getSysID());
		assertEquals("FAX", faxCmd.getEqtCtrlType());
		assertEquals(" ", faxCmd.getEqtSiteID());
		assertEquals(0, faxCmd.getDelay());
	}
}
