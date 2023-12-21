package itransport.tem.ruleengine.glide;

import junit.framework.TestCase;

import itransport.tem.ruleengine.glide.ActiveSPLockDetail;

public class ActiveSPLockDetailTest extends TestCase {

	protected void setUp() throws Exception {
		super.setUp();
	}

	public void testActiveSPLockDetailTest() {
		final ActiveSPLockDetail lock = new ActiveSPLockDetail("ann01");

		assertEquals("ann01", lock.getEqtSiteID());

		lock.setSPValue(0);
		assertEquals(0, lock.getSPValue());
		lock.setNumberOfPhases(3);
		assertEquals(3, lock.getNumberOfPhases());
		lock.setSSID(123);
		assertEquals(123, lock.getSSID());
		lock.setExecuteType(2);
		assertEquals(2, lock.getExecuteType());
	}

	public void testisSameID() {
		final ActiveSPLockDetail lock = new ActiveSPLockDetail("ann01");

		assertEquals(1, lock.isSameID("ann01"));
		assertEquals(0, lock.isSameID("ann02"));
	}
}
