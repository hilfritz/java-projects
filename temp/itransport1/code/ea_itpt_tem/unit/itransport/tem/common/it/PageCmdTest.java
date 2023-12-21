package itransport.tem.common.it;

import junit.framework.TestCase;

import itransport.tem.common.it.PageCmd;

public class PageCmdTest extends TestCase {
	protected void setUp() throws Exception {
		super.setUp();
	}

	public void testPhoneCmd() {
		final PageCmd phoneCmd = new PageCmd();

		assertEquals("-1", phoneCmd.getCmdID());
		assertEquals("IT", phoneCmd.getSysID());
		assertEquals("PAGE", phoneCmd.getEqtCtrlType());
		assertEquals(" ", phoneCmd.getEqtSiteID());
		assertEquals(0, phoneCmd.getDelay());
	}
}
