package itransport.tem.ruleengine.glide;

import junit.framework.TestCase;

import itransport.tem.ruleengine.glide.CLLockDetail;
import itransport.tem.utils.TEMPpty;

public class CLLockDetailTest extends TestCase {
	protected void setUp() throws Exception {
		super.setUp();
		TEMPpty.cycleLengthMin = 20;
		TEMPpty.cycleLengthMax = 240;

		TEMPpty.durationMin = 0;
		TEMPpty.durationMax = 65535;

		TEMPpty.delayMin = 0;
		TEMPpty.delayMax = 3600;
	}

	public void testCLLockDetail() {
		CLLockDetail clLockDetail = null;

		clLockDetail = new CLLockDetail("lock01");
		assertEquals("CL", clLockDetail.getEqtCtrlType());
		assertEquals("lock01", clLockDetail.getEqtSiteID());

		clLockDetail.setExecuteType(0);
		assertEquals(0, clLockDetail.getExecuteType());
		clLockDetail.setLinkedGroupNo(1);
		assertEquals(1, clLockDetail.getLinkedGroupNo());
		clLockDetail.setSSID(123);
		assertEquals(123, clLockDetail.getSSID());

	}

	public void testisSameID() {
		final CLLockDetail clLockDetail = new CLLockDetail("lock01");
		assertEquals(1, clLockDetail.isSameID("lock01"));
		assertEquals(0, clLockDetail.isSameID("lock02"));
	}
}
