package itransport.tem.ruleengine;

import junit.framework.TestCase;

import itransport.tem.ruleengine.Site;

public class SiteTest extends TestCase {
	protected void setUp() throws Exception {
		super.setUp();
	}

	public void testSite() {
		final Site site = new Site(123, "One North", 3, 321, 1, 32, 'a');

		assertEquals(123, site.getSeqID());
		assertEquals("One North", site.getRegionName());
		assertEquals(3, site.getSSID());
		assertEquals(321, site.getSiteID());
		assertEquals(1, site.getCIflag());
		assertEquals(32, site.getSAID());
		assertEquals('a', site.getPhaseID());
	}
}
