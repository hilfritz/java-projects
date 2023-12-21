package itransport.tem.ruleengine.emas;

import junit.framework.TestCase;

import itransport.tem.ruleengine.emas.Eway;

public class EwayTest extends TestCase {

	private static final float DELTA_FLOAT = 0.01f;

	protected void setUp() throws Exception {
		super.setUp();
	}

	public void testEway() {
		Eway eway = null;

		eway = new Eway();
		assertNull(eway.getName());
		assertEquals(0.0f, eway.getStartPoint(), DELTA_FLOAT);
		assertEquals(0, eway.getDir());

		eway = new Eway("EXPRESS/1/5.5");
		assertEquals("EXPRESS", eway.getName());
		assertEquals(5.5f, eway.getStartPoint(), DELTA_FLOAT);
		assertEquals(1, eway.getDir());
	}

	public void testGetDir() {
		final Eway eway = new Eway();

		assertEquals(-1, eway.getDir("", ""));
		assertEquals(-1, eway.getDir(null, "CHANGI"));
		assertEquals(-1, eway.getDir("PIE", null));

		assertEquals(1, eway.getDir("AYE", "TUAS"));
		assertEquals(2, eway.getDir("AYE", "ECP"));

		assertEquals(1, eway.getDir("BKE", "W'LANDS"));
		assertEquals(2, eway.getDir("BKE", "PIE"));

		assertEquals(1, eway.getDir("CTE", "SLE"));
		assertEquals(2, eway.getDir("CTE", "AYE"));

		assertEquals(1, eway.getDir("ECP", "AYE"));
		assertEquals(2, eway.getDir("ECP", "CHANGI"));

		assertEquals(1, eway.getDir("KJE", "PIE"));
		assertEquals(2, eway.getDir("KJE", "BKE"));

		assertEquals(1, eway.getDir("PIE", "TUAS"));
		assertEquals(2, eway.getDir("PIE", "CHANGI"));

		assertEquals(1, eway.getDir("SLE", "BKE"));
		assertEquals(2, eway.getDir("SLE", "TPE"));
		assertEquals(2, eway.getDir("SLE", "CTE"));

		assertEquals(1, eway.getDir("TPE", "SLE"));
		assertEquals(2, eway.getDir("TPE", "PIE"));

		assertEquals(1, eway.getDir("TUN", "TUAS"));
		assertEquals(2, eway.getDir("TUN", "AYE"));
	}

	public void testSetName() {
		final Eway eway = new Eway();
		String expected = null, actual = null;

		expected = null;
		eway.setName(expected);
		actual = eway.getName();
		assertEquals(expected, actual);

		expected = "";
		eway.setName(expected);
		actual = eway.getName();
		assertEquals(expected, actual);

		expected = "PIE";
		eway.setName(expected);
		actual = eway.getName();
		assertEquals(expected, actual);
	}

	public void testSetStartPoint() {
		final Eway eway = new Eway();
		float expected = Float.NaN, actual = Float.NaN;

		expected = 0.0f;
		eway.setStartPoint(expected);
		actual = eway.getStartPoint();
		assertEquals(expected, actual, DELTA_FLOAT);

		expected = 10.0f;
		eway.setStartPoint(expected);
		actual = eway.getStartPoint();
		assertEquals(expected, actual, DELTA_FLOAT);

		// TODO verify we can accept negative value for Eway.startPoint
		expected = -10.0f;
		eway.setStartPoint(expected);
		actual = eway.getStartPoint();
		assertEquals(expected, actual, DELTA_FLOAT);
	}

	public void testSetDir() {
		final Eway eway = new Eway();
		int expected = Integer.MIN_VALUE, actual = Integer.MIN_VALUE;

		expected = 1;
		eway.setDir(expected);
		actual = eway.getDir();
		assertEquals(expected, actual);

		expected = 1;
		eway.setDir(expected);
		actual = eway.getDir();
		assertEquals(expected, actual);

		// TODO verify we can accept values different from 1 or 2 for Eway.dir
		expected = 0;
		eway.setDir(expected);
		actual = eway.getDir();
		assertEquals(expected, actual);

		// TODO verify we can accept values different from 1 or 2 for Eway.dir
		expected = -10;
		eway.setDir(expected);
		actual = eway.getDir();
		assertEquals(expected, actual);
	}

}
