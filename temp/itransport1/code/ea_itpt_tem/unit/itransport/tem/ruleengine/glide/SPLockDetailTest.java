package itransport.tem.ruleengine.glide;

import junit.framework.TestCase;

import itransport.tem.ruleengine.glide.SPLockDetail;

public class SPLockDetailTest extends TestCase {

	protected void setUp() throws Exception {
		super.setUp();
	}

	public void testSPLockDetail() {
		final SPLockDetail slLockDetail = new SPLockDetail("lock01");
		assertEquals("SP", slLockDetail.getEqtCtrlType());
		assertEquals("lock01", slLockDetail.getEqtSiteID());
		assertEquals(0, slLockDetail.getExecuteType());
	}

	public void testSetExecuteType() {
		final SPLockDetail slLockDetail = new SPLockDetail("lock01");
		assertEquals(0, slLockDetail.getExecuteType());
		slLockDetail.setExecuteType(1);
		assertEquals(1, slLockDetail.getExecuteType());
	}

	public void testIsSameID() {
		final SPLockDetail slLockDetail = new SPLockDetail("lock01");
		assertEquals(1, slLockDetail.isSameID("lock01"));
		assertEquals(0, slLockDetail.isSameID("lock02"));
	}

}
