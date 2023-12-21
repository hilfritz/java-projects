package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import ilog.rules.dbms.IlrDbDataSource;

public class SSLinkPlanTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(SSLinkPlanTest.class);
	private final IlrDbDataSource ilrDS = null;

	protected void setUp() throws Exception {
		super.setUp();
	}
	
	public void testEquals() {
		TEMDbObject.setDatabaseActivated(false);

		final SSLinkPlan obj1 = new SSLinkPlan(ilrDS);
		assertNotNull(obj1);
		assertTrue(obj1.equals(obj1));

		SSLinkPlan obj2 = null;
		assertFalse("2 objects must be different since object 2 is null", obj1.equals(obj2));
		obj2 = new SSLinkPlan(ilrDS);
		assertNotNull(obj2);
		assertTrue(obj1.equals(obj2));
		
		try {
			obj1.setHclOffsetNull();
			obj1.setLclOffsetNull();
			obj1.setPhaseIDNull();
			
			obj2.setHclOffsetNull();
			obj2.setLclOffsetNull();
			obj2.setPhaseIDNull();
			assertTrue(obj1.equals(obj2));
			
			obj1.setHclOffset(200);
			assertFalse(obj1.equals(obj2));
			obj2.setHclOffset(200);
			assertTrue(obj1.equals(obj2));
			
			obj1.setLclOffset(100);
			assertFalse(obj1.equals(obj2));
			obj2.setLclOffset(100);
			assertTrue(obj1.equals(obj2));
			
			obj1.setPhaseID("01");
			assertFalse(obj1.equals(obj2));
			obj2.setPhaseID("01");
			assertTrue(obj1.equals(obj2));
			
			obj1.setSiteId(1234);
			assertFalse(obj1.equals(obj2));
			obj2.setSiteId(1234);
			assertTrue(obj1.equals(obj2));
		}
		catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}
	
	public void testhashCode() {
		TEMDbObject.setDatabaseActivated(false);

		final SSLinkPlan obj1 = new SSLinkPlan(ilrDS);
		assertNotNull(obj1);

		SSLinkPlan obj2 = null;
		assertFalse("2 objects must be different since object 2 is null", obj1.equals(obj2));
		obj2 = new SSLinkPlan(ilrDS);
		assertNotNull(obj2);
		assertEquals(obj1.hashCode(), obj2.hashCode());
		
		try {
			obj1.setHclOffsetNull();
			obj1.setLclOffsetNull();
			obj1.setPhaseIDNull();
			
			obj2.setHclOffsetNull();
			obj2.setLclOffsetNull();
			obj2.setPhaseIDNull();
			assertEquals(obj1.hashCode(), obj2.hashCode());
			
			obj1.setHclOffset(200);
			obj2.setHclOffset(200);
			assertEquals(obj1.hashCode(), obj2.hashCode());
			
			obj1.setLclOffset(100);
			obj2.setLclOffset(100);
			assertEquals(obj1.hashCode(), obj2.hashCode());
			
			obj1.setPhaseID("01");
			obj2.setPhaseID("01");
			assertEquals(obj1.hashCode(), obj2.hashCode());
			
			obj1.setSiteId(1234);
			obj2.setSiteId(1234);
			assertEquals(obj1.hashCode(), obj2.hashCode());
		}
		catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}
}
