package itransport.tem.common.glide;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import itransport.tem.common.glide.DiversionPlan;
import itransport.tem.utils.TEMPpty;

public class DiversionPlanTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(DiversionPlanTest.class);
	
	protected void setUp() throws Exception {
		super.setUp();

		TEMPpty.delayMin = 0;
		TEMPpty.delayMax = 30;

		TEMPpty.durationMin = 0;
		TEMPpty.durationMax = 65535;

	}

	public void testDiversionPlan() {
		DiversionPlan dPlan = new DiversionPlan();
		assertEquals("DIVERSIONPLAN", dPlan.getEqtCtrlType());
		assertEquals("", dPlan.getEqtSiteID());

		try {
			dPlan = new DiversionPlan("ramp1", 1234, 60, 1000, 20);
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals("ramp1", dPlan.getRampID());
		assertEquals(1234, dPlan.getRouteID());
		assertEquals(60, dPlan.getVolPercentage());
		assertEquals(1000, dPlan.getDuration());
		assertEquals(20, dPlan.getDelay());
	}

	public void testGetCommandList() {
		final DiversionPlan plan = new DiversionPlan();
		String actualCommandList = null, expectedCommandList = null;

		String rampId = null;
		int routeId = 0;
		int volPercentage = 0, duration = 0, delay = 0;

		// empty scenario
		expectedCommandList = "null|0|0|0|0";
		actualCommandList = plan.getCommandList();
		assertEquals(expectedCommandList, actualCommandList);

		// normal scenario
		rampId = "RAMP1";
		routeId = 2;
		volPercentage = 8;
		delay = 5;
		duration = 10;
		try {
			plan.setRampID(rampId);
			plan.setRouteID(routeId);
			plan.setVolPercentage(volPercentage);
			plan.setDelay(delay);
			plan.setDuration(duration);
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		expectedCommandList = rampId + "|" + routeId + "|" + volPercentage + "|" + delay + "|" + duration;
		actualCommandList = plan.getCommandList();
		assertEquals(expectedCommandList, actualCommandList);
	}

	public void testGetCommandListNoDelay() {
		final DiversionPlan plan = new DiversionPlan();
		String actualCommandList = null, expectedCommandList = null;

		String rampId = null;
		int routeId = 0;
		int volPercentage = 0, duration = 0, delay = 0;

		// empty scenario
		expectedCommandList = "null|0|0|0";
		actualCommandList = plan.getCommandListNoDelay();
		assertEquals(expectedCommandList, actualCommandList);

		// normal scenario
		rampId = "RAMP1";
		routeId = 2;
		volPercentage = 8;
		delay = 5;
		duration = 10;
		try {
			plan.setRampID(rampId);
			plan.setRouteID(routeId);
			plan.setVolPercentage(volPercentage);
			plan.setDelay(delay);
			plan.setDuration(duration);
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		expectedCommandList = rampId + "|" + routeId + "|" + volPercentage + "|" + duration;
		actualCommandList = plan.getCommandListNoDelay();
		assertEquals(expectedCommandList, actualCommandList);
	}

	public void testsetCommandList() {
		final DiversionPlan dPlan = new DiversionPlan();

		// Normal scenario
		try {
			dPlan.setCommandList("ramp1|1234|60|1000|20");
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals("ramp1", dPlan.getRampID());
		assertEquals(1234, dPlan.getRouteID());
		assertEquals(60, dPlan.getVolPercentage());
		assertEquals(1000, dPlan.getDuration());
		assertEquals(20, dPlan.getDelay());
	}

	public void testsetCommandListNodelay() {
		final DiversionPlan dPlan = new DiversionPlan();

		// Normal scenario
		try {
			dPlan.setCommandListNoDelay("ramp1|1234|60|1000");
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals("ramp1", dPlan.getRampID());
		assertEquals(1234, dPlan.getRouteID());
		assertEquals(60, dPlan.getVolPercentage());
		assertEquals(1000, dPlan.getDuration());
	}
}
