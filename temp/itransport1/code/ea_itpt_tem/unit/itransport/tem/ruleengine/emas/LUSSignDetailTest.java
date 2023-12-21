package itransport.tem.ruleengine.emas;

import java.util.Hashtable;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import sg.com.steria.test.ExtendedTestCase;
import itransport.tem.common.emas.LUSSign;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;

public class LUSSignDetailTest extends ExtendedTestCase {
	private static final Log LOG = LogFactory.getLog(LUSSignDetailTest.class);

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

	public void testLUSSignDetail() {
		LUSSign sign = null;
		LUSSignDetail signDetail = null;

		signDetail = new LUSSignDetail("an01");
		assertEquals("LUS", signDetail.getEqtCtrlType());
		assertEquals("an01", signDetail.getEqtSiteID());

		signDetail = new LUSSignDetail("an01", "EM");
		assertEquals("EM", signDetail.getSysID());
		assertEquals("an01", signDetail.getEqtSiteID());

		try {
			sign = new LUSSign("an01", 25, 1000);
			signDetail = new LUSSignDetail(sign);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals("LUS", signDetail.getEqtCtrlType());
		assertEquals("an01", signDetail.getEqtSiteID());
		assertEquals(25, signDetail.getPicCode());
		assertEquals(1000, signDetail.getDelay());

		signDetail.setS1ZoneType("zone type 1");
		signDetail.setS1ZoneTypeCode(2);
		signDetail.setS2ZoneType("zone type 2");
		signDetail.setS2ZoneTypeCode(3);
		signDetail.setIndx(15);
		signDetail.setKmMark((float) 12.0);
		signDetail.setEventNo(54132);
		signDetail.setNextTEDId("an02");
		assertEquals("zone type 1", signDetail.getS1ZoneType());
		assertEquals("zone type 2", signDetail.getS2ZoneType());
		assertEquals(2, signDetail.getS1ZoneTypeCode());
		assertEquals(3, signDetail.getS2ZoneTypeCode());
		assertEquals(15, signDetail.getIndex());
		assertEquals((float) 12.0, signDetail.getKmMark(), 0.01);
		assertEquals("an02", signDetail.getNextTEDId());
		assertEquals(54132, signDetail.getEventNo());

	}

	public void testgetLaneNo() {
		LUSSignDetail signDetail = null;

		signDetail = new LUSSignDetail("an01");
		assertEquals(1, signDetail.getLaneNo());
		assertEquals(1, LUSSignDetail.getLaneNo("an01"));
	}

	public void testisOnProblemLane() {
		LUSSignDetail signDetail = null;
		signDetail = new LUSSignDetail("an01");

		final int[] problemLanes = { 1, 2 };
		assertEquals(1, signDetail.isOnProblemLane(problemLanes));
		signDetail = new LUSSignDetail("an02");
		assertEquals(1, signDetail.isOnProblemLane(problemLanes));
		signDetail = new LUSSignDetail("an03");
		assertEquals(0, signDetail.isOnProblemLane(problemLanes));
	}

}
