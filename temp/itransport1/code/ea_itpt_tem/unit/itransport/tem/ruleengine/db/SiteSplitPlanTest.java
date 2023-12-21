package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import ilog.rules.dbms.IlrDbDataSource;

public class SiteSplitPlanTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(SiteSplitPlanTest.class);
	private final IlrDbDataSource ilrDS = null;

	protected void setUp() throws Exception {
		super.setUp();
	}
	
	public void testEquals() {
		TEMDbObject.setDatabaseActivated(false);

		final SiteSplitPlan obj1 = new SiteSplitPlan(ilrDS);
		assertNotNull(obj1);
		assertTrue(obj1.equals(obj1));

		SiteSplitPlan obj2 = null;
		assertFalse("2 objects must be different since object 2 is null", obj1.equals(obj2));
		obj2 = new SiteSplitPlan(ilrDS);
		assertNotNull(obj2);
		assertTrue(obj1.equals(obj2));
		
		try {
			obj1.setDclNull();
			obj1.setFeaturesNull();
			obj1.setLateDemandThresholdNull();
			obj1.setNextPhaseNull();
			obj1.setSplitValNull();
			
			obj2.setDclNull();
			obj2.setFeaturesNull();
			obj2.setLateDemandThresholdNull();
			obj2.setNextPhaseNull();
			obj2.setSplitValNull();
			assertTrue(obj1.equals(obj2));
			
			obj1.setDcl(5);
			assertFalse(obj1.equals(obj2));
			obj2.setDcl(5);
			assertTrue(obj1.equals(obj2));
			
			obj1.setFeatures(2);
			assertFalse(obj1.equals(obj2));
			obj2.setFeatures(2);
			assertTrue(obj1.equals(obj2));
			
			obj1.setFlags(10);
			assertFalse(obj1.equals(obj2));
			obj2.setFlags(10);
			assertTrue(obj1.equals(obj2));
			
			obj1.setLateDemandThreshold(200);
			assertFalse(obj1.equals(obj2));
			obj2.setLateDemandThreshold(200);
			assertTrue(obj1.equals(obj2));
			
			obj1.setNextPhase("02");
			assertFalse(obj1.equals(obj2));
			obj2.setNextPhase("02");
			assertTrue(obj1.equals(obj2));
			
			obj1.setSplitVal(123);
			assertFalse(obj1.equals(obj2));
			obj2.setSplitVal(123);
			assertTrue(obj1.equals(obj2));
		}
		catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}
	
	public void testhashCode(){
		TEMDbObject.setDatabaseActivated(false);

		final SiteSplitPlan obj1 = new SiteSplitPlan(ilrDS);
		assertNotNull(obj1);

		SiteSplitPlan obj2 = null;
		assertFalse("2 objects must be different since object 2 is null", obj1.equals(obj2));
		obj2 = new SiteSplitPlan(ilrDS);
		assertNotNull(obj2);
		
		try {
			obj1.setDclNull();
			obj1.setFeaturesNull();
			obj1.setLateDemandThresholdNull();
			obj1.setNextPhaseNull();
			obj1.setSplitValNull();
			
			obj2.setDclNull();
			obj2.setFeaturesNull();
			obj2.setLateDemandThresholdNull();
			obj2.setNextPhaseNull();
			obj2.setSplitValNull();
			assertEquals(obj1.hashCode(), obj2.hashCode());
			
			obj1.setDcl(5);
			obj2.setDcl(5);
			assertEquals(obj1.hashCode(), obj2.hashCode());
			
			obj1.setFeatures(2);
			obj2.setFeatures(2);
			assertEquals(obj1.hashCode(), obj2.hashCode());
			
			obj1.setFlags(10);
			obj2.setFlags(10);
			assertEquals(obj1.hashCode(), obj2.hashCode());
			
			obj1.setLateDemandThreshold(200);
			obj2.setLateDemandThreshold(200);
			assertEquals(obj1.hashCode(), obj2.hashCode());
			
			obj1.setNextPhase("02");
			obj2.setNextPhase("02");
			assertEquals(obj1.hashCode(), obj2.hashCode());
			
			obj1.setSplitVal(123);
			obj2.setSplitVal(123);
			assertEquals(obj1.hashCode(), obj2.hashCode());
		}
		catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	} 
}
