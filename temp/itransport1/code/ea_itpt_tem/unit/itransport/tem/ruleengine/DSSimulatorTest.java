package itransport.tem.ruleengine;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

public class DSSimulatorTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(DSSimulatorTest.class);

	protected void setUp() throws Exception {
		super.setUp();

	}

	public void testgetDSSimulatedValue() {
		assertEquals(98, DSSimulator.getDSSimulatedValue(0, 30, 5));
		assertEquals(95, DSSimulator.getDSSimulatedValue(1, 30, 5));
		assertEquals(96, DSSimulator.getDSSimulatedValue(2, 30, 5));
		assertEquals(98, DSSimulator.getDSSimulatedValue(3, 30, 5));
		assertEquals(98, DSSimulator.getDSSimulatedValue(4, 30, 5));
		assertEquals(98, DSSimulator.getDSSimulatedValue(5, 30, 5));
		assertEquals(95, DSSimulator.getDSSimulatedValue(6, 30, 5));
		assertEquals(95, DSSimulator.getDSSimulatedValue(7, 30, 5));
		assertEquals(95, DSSimulator.getDSSimulatedValue(8, 30, 5));
		assertEquals(98, DSSimulator.getDSSimulatedValue(9, 30, 5));
		assertEquals(98, DSSimulator.getDSSimulatedValue(10, 30, 5));
		assertEquals(95, DSSimulator.getDSSimulatedValue(11, 30, 5));
		assertEquals(94, DSSimulator.getDSSimulatedValue(12, 30, 5));
		assertEquals(95, DSSimulator.getDSSimulatedValue(13, 30, 5));
		assertEquals(95, DSSimulator.getDSSimulatedValue(14, 30, 5));
		assertEquals(98, DSSimulator.getDSSimulatedValue(15, 30, 5));
		assertEquals(98, DSSimulator.getDSSimulatedValue(16, 30, 5));
		assertEquals(94, DSSimulator.getDSSimulatedValue(17, 30, 5));
		assertEquals(96, DSSimulator.getDSSimulatedValue(18, 30, 5));
		assertEquals(98, DSSimulator.getDSSimulatedValue(19, 30, 5));
		assertEquals(96, DSSimulator.getDSSimulatedValue(20, 30, 5));

		int value = DSSimulator.getDSSimulatedValue(20, 30, 1);
		assertTrue((value >= 97) && (value <= 101));
		value = DSSimulator.getDSSimulatedValue(40, 30, 1);
		assertTrue((value >= 91) && (value <= 95));

		value = DSSimulator.getDSSimulatedValue(20, 30, 2);
		assertTrue((value >= 96) && (value <= 99));
		value = DSSimulator.getDSSimulatedValue(40, 30, 2);
		assertTrue((value >= 93) && (value <= 96));

		value = DSSimulator.getDSSimulatedValue(1, 30, 3);
		assertEquals(98, value);
		value = DSSimulator.getDSSimulatedValue(20, 30, 3);
		assertTrue((value >= 93) && (value <= 99));
	}
}
