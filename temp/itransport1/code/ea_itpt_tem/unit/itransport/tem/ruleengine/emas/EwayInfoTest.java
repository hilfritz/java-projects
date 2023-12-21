package itransport.tem.ruleengine.emas;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

import junit.framework.TestCase;

import itransport.tem.ruleengine.emas.EwayInfo;

public class EwayInfoTest extends TestCase {
	protected void setUp() throws Exception {
		super.setUp();
	}

	public void testEwayInfo() {
		final EwayInfo eway = new EwayInfo("CTE", (float) 15.0, (float) 0.0);

		assertEquals("CTE", eway.getName());
		assertEquals((float) 0.0, eway.getMinKm(), 0.01);
		assertEquals((float) 15.0, eway.getMaxKM(), 0.01);
	}

	public void testsetEwayEntExiIntoTbl() {
		final EwayInfo eway = new EwayInfo("CTE", (float) 15.0, (float) 0.0);

		eway.setEwayEntExiIntoTbl(2, "Entrance X", "Slip Desc X2", 1, (float) 10.0);
		eway.setEwayEntExiIntoTbl(2, "Entrance Y", "Slip Desc Y2", 2, (float) 11.0);
		eway.setEwayEntExiIntoTbl(1, "Exit X", "Slip Desc X1", 1, (float) 12.0);
		eway.setEwayEntExiIntoTbl(1, "Exit Y", "Slip Desc Y1", 2, (float) 13.0);

		Hashtable temp = eway.getSlipdescTblForEntExi(2, 1);
		Enumeration elem = temp.elements();
		while (elem.hasMoreElements()) {
			assertEquals("Slip Desc X2", (String) elem.nextElement());
		}

		temp = eway.getSlipdescTblForEntExi(2, 2);
		elem = temp.elements();
		while (elem.hasMoreElements()) {
			assertEquals("Slip Desc Y2", (String) elem.nextElement());
		}

		temp = eway.getSlipdescTblForEntExi(1, 1);
		elem = temp.elements();
		while (elem.hasMoreElements()) {
			assertEquals("Slip Desc X1", (String) elem.nextElement());
		}

		temp = eway.getSlipdescTblForEntExi(1, 2);
		elem = temp.elements();
		while (elem.hasMoreElements()) {
			assertEquals("Slip Desc Y1", (String) elem.nextElement());
		}

		temp = eway.getRefPtTblForEntExi(2, 1);
		elem = temp.elements();
		while (elem.hasMoreElements()) {
			assertEquals("10.0", (String) elem.nextElement());
		}

		temp = eway.getRefPtTblForEntExi(2, 2);
		elem = temp.elements();
		while (elem.hasMoreElements()) {
			assertEquals("11.0", (String) elem.nextElement());
		}

		temp = eway.getRefPtTblForEntExi(1, 1);
		elem = temp.elements();
		while (elem.hasMoreElements()) {
			assertEquals("12.0", (String) elem.nextElement());
		}

		temp = eway.getRefPtTblForEntExi(1, 2);
		elem = temp.elements();
		while (elem.hasMoreElements()) {
			assertEquals("13.0", (String) elem.nextElement());
		}
	}

	public void testsetLanenumDirInVtr() {
		final EwayInfo eway = new EwayInfo("CTE", (float) 15.0, (float) 0.0);

		eway.setLanenumDirInVtr(1, (float) 5.0, 3);
		eway.setLanenumDirInVtr(1, (float) 7.0, 4);
		eway.setLanenumDirInVtr(1, (float) 10.0, 2);
		eway.setLanenumDirInVtr(2, (float) 3.0, 4);
		eway.setLanenumDirInVtr(2, (float) 4.0, 2);
		eway.setLanenumDirInVtr(2, (float) 5.0, 3);

		Vector v = eway.getVtrLanenumDir1();
		assertEquals("5.0|3", v.elementAt(0));
		assertEquals("7.0|4", v.elementAt(1));
		assertEquals("10.0|2", v.elementAt(2));

		v = eway.getVtrLanenumDir2();
		assertEquals("3.0|4", v.elementAt(0));
		assertEquals("4.0|2", v.elementAt(1));
		assertEquals("5.0|3", v.elementAt(2));

	}
}
