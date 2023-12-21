package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import ilog.rules.dbms.IlrDbDataSource;

public class RegionTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(RegionTest.class);
	private final IlrDbDataSource ilrDS = null;

	protected void setUp() throws Exception {
		super.setUp();
	}
	
	public void testEquals() {
		TEMDbObject.setDatabaseActivated(false);

		final Region obj1 = new Region(ilrDS);
		assertNotNull(obj1);
		assertTrue(obj1.equals(obj1));

		Region obj2 = null;
		assertFalse("2 objects must be different since object 2 is null", obj1.equals(obj2));
		obj2 = new Region(ilrDS);
		assertNotNull(obj2);
		assertTrue(obj1.equals(obj2));
		
		try {
			obj1.setRegionName("Orchard");
			assertFalse(obj1.equals(obj2));
			obj2.setRegionName("Orchard");
			assertTrue(obj1.equals(obj2));
			
			obj1.setSsNo(123);
			assertFalse(obj1.equals(obj2));
			obj2.setSsNo(123);
			assertTrue(obj1.equals(obj2));
		}
		catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}
	public void testhashCode() {	
		TEMDbObject.setDatabaseActivated(false);

		final Region obj1 = new Region(ilrDS);
		assertNotNull(obj1);

		Region obj2 = null;
		obj2 = new Region(ilrDS);
		assertNotNull(obj2);
		assertEquals(obj1.hashCode(), obj2.hashCode());
		
		try {
			obj1.setRegionName("Orchard");
			obj2.setRegionName("Orchard");
			assertEquals(obj1.hashCode(), obj2.hashCode());
			
			obj1.setSsNo(123);
			obj2.setSsNo(123);
			assertEquals(obj1.hashCode(), obj2.hashCode());
		}
		catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}
}
