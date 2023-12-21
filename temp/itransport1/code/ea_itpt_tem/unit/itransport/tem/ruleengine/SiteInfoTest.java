package itransport.tem.ruleengine;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

public class SiteInfoTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(SiteInfoTest.class);

	protected void setUp() throws Exception {
		super.setUp();
	}

	public void testSiteInfo() {
		final Site site = new Site(123, "One North", 3, 321, 1, 32, 'a');

		SiteInfo siteInfo = new SiteInfo(site);
		assertEquals(123, siteInfo.getSeqID());
		assertEquals("One North", siteInfo.getRegionName());
		assertEquals(3, siteInfo.getSSID());
		assertEquals(321, siteInfo.getSiteID());
		assertEquals(1, siteInfo.getCIflag());
		assertEquals(32, siteInfo.getSAID());
		assertEquals('a', siteInfo.getPhaseID());

		siteInfo = new SiteInfo(site, 123214);
		assertEquals(123214, siteInfo.getRouteIdOnAR());
	}

	public void testGetSet() {
		final Site site = new Site(123, "One North", 3, 321, 1, 32, 'a');

		final SiteInfo siteInfo = new SiteInfo(site);
		siteInfo.setDS(0);
		assertEquals(0, siteInfo.getDS());
	}
}
