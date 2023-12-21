package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import ilog.rules.dbms.IlrDbDataSource;

public class SubsystemCyclePlanTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(SubsystemCyclePlanTest.class);
	private final IlrDbDataSource ilrDS = null;

	protected void setUp() throws Exception {
		super.setUp();
	}
	
	public void testEquals() {
		TEMDbObject.setDatabaseActivated(false);

		final SubsystemCyclePlan obj1 = new SubsystemCyclePlan(ilrDS);
		assertNotNull(obj1);
		assertTrue(obj1.equals(obj1));

		SubsystemCyclePlan obj2 = null;
		assertFalse("2 objects must be different since object 2 is null", obj1.equals(obj2));
		obj2 = new SubsystemCyclePlan(ilrDS);
		assertNotNull(obj2);
		assertTrue(obj1.equals(obj2));
		
		try {
			obj1.setCycleLengthNull();
			obj1.setCyclePlanNoNull();
			assertTrue(obj1.equals(obj2));
			
			obj1.setCycleLength(500);
			assertFalse(obj1.equals(obj2));
			obj2.setCycleLength(500);
			assertTrue(obj1.equals(obj2));
			
			obj1.setCyclePlanNo(2);
			assertFalse(obj1.equals(obj2));
			obj2.setCyclePlanNo(2);
			assertTrue(obj1.equals(obj2));
		}
		catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}
	
	public void testhashCode() {
		TEMDbObject.setDatabaseActivated(false);

		final SubsystemCyclePlan obj1 = new SubsystemCyclePlan(ilrDS);
		assertNotNull(obj1);

		SubsystemCyclePlan obj2 = null;
		assertFalse("2 objects must be different since object 2 is null", obj1.equals(obj2));
		obj2 = new SubsystemCyclePlan(ilrDS);
		assertNotNull(obj2);
		assertEquals(obj1.hashCode(), obj2.hashCode());
		
		try {
			obj1.setCycleLengthNull();
			obj1.setCyclePlanNoNull();
			
			obj2.setCycleLengthNull();
			obj2.setCyclePlanNoNull();
			assertEquals(obj1.hashCode(), obj2.hashCode());
			
			obj1.setCycleLength(500);
			obj2.setCycleLength(500);
			assertEquals(obj1.hashCode(), obj2.hashCode());
			
			obj1.setCyclePlanNo(2);
			obj2.setCyclePlanNo(2);
			assertEquals(obj1.hashCode(), obj2.hashCode());
		}
		catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}
}
