package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import junit.framework.TestCase;

import ilog.rules.dbms.IlrDbDataSource;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class CurrentSitePlanStatusTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(CurrentSitePlanStatusTest.class);
	private final IlrDbDataSource ilrDS = null;

	protected void setUp() throws Exception {
		super.setUp();
	}

	public void testEquals() {
		TEMDbObject.setDatabaseActivated(false);

		final CurrentSitePlanStatus object1 = new CurrentSitePlanStatus(this.ilrDS);
		assertNotNull(object1);
		assertTrue(object1.equals(object1));

		CurrentSitePlanStatus object2 = null;
		assertFalse("2 objects must be different since object 2 is not fully initialized", object1.equals(object2));
		object2 = new CurrentSitePlanStatus(this.ilrDS);
		assertNotNull(object2);
		try {
			object1.setCtlModeNull();
			object1.setCycleTimeNull();
			object1.setLinkPlanNoNull();
			object1.setOffsetPlanNoNull();
			object1.setOpLockedNull();
			object1.setPtANull();
			object1.setPtBNull();
			object1.setPtCNull();
			object1.setPtDNull();
			object1.setPtENull();
			object1.setPtFNull();
			object1.setPtGNull();
			object1.setSplitPlanNoNull();
			object1.setSpLockedNull();
			object1.setSsLocksNull();
			assertFalse("2 objects must be different since object 2 is not fully initialized", object1.equals(object2));

			object2.setCtlModeNull();
			assertFalse("2 objects must be different since object 2 is not fully initialized", object1.equals(object2));
			object2.setCycleTimeNull();
			assertFalse("2 objects must be different since object 2 is not fully initialized", object1.equals(object2));
			object2.setLinkPlanNoNull();
			assertFalse("2 objects must be different since object 2 is not fully initialized", object1.equals(object2));
			object2.setOffsetPlanNoNull();
			assertFalse("2 objects must be different since object 2 is not fully initialized", object1.equals(object2));
			object2.setOpLockedNull();
			assertFalse("2 objects must be different since object 2 is not fully initialized", object1.equals(object2));
			object2.setPtANull();
			assertFalse("2 objects must be different since object 2 is not fully initialized", object1.equals(object2));
			object2.setPtBNull();
			assertFalse("2 objects must be different since object 2 is not fully initialized", object1.equals(object2));
			object2.setPtCNull();
			assertFalse("2 objects must be different since object 2 is not fully initialized", object1.equals(object2));
			object2.setPtDNull();
			assertFalse("2 objects must be different since object 2 is not fully initialized", object1.equals(object2));
			object2.setPtENull();
			assertFalse("2 objects must be different since object 2 is not fully initialized", object1.equals(object2));
			object2.setPtFNull();
			assertFalse("2 objects must be different since object 2 is not fully initialized", object1.equals(object2));
			object2.setPtGNull();
			assertFalse("2 objects must be different since object 2 is not fully initialized", object1.equals(object2));
			object2.setSplitPlanNoNull();
			assertFalse("2 objects must be different since object 2 is not fully initialized", object1.equals(object2));
			object2.setSpLockedNull();
			assertFalse("2 objects must be different since object 2 is not fully initialized", object1.equals(object2));
			object2.setSsLocksNull();
			assertTrue("2 objects must be the same since object 2 is fully initialized", object1.equals(object2));

			object1.setCtlMode(1);
			assertFalse(object1.equals(object2));
			object2.setCtlMode(1);
			assertTrue(object1.equals(object2));

			object1.setCycleTime(100);
			assertFalse(object1.equals(object2));
			object2.setCycleTime(100);
			assertTrue(object1.equals(object2));

			object1.setLinkPlanNo(1234);
			assertFalse(object1.equals(object2));
			object2.setLinkPlanNo(1234);
			assertTrue(object1.equals(object2));

			object1.setOffsetPlanNo(4321);
			assertFalse(object1.equals(object2));
			object2.setOffsetPlanNo(4321);
			assertTrue(object1.equals(object2));

			object1.setOpLocked(1);
			assertFalse(object1.equals(object2));
			object2.setOpLocked(1);
			assertTrue(object1.equals(object2));

			object1.setPtA(123);
			assertFalse(object1.equals(object2));
			object2.setPtA(123);
			assertTrue(object1.equals(object2));

			object1.setPtB(123);
			assertFalse(object1.equals(object2));
			object2.setPtB(123);
			assertTrue(object1.equals(object2));

			object1.setPtC(123);
			assertFalse(object1.equals(object2));
			object2.setPtC(123);
			assertTrue(object1.equals(object2));

			object1.setPtD(123);
			assertFalse(object1.equals(object2));
			object2.setPtD(123);
			assertTrue(object1.equals(object2));

			object1.setPtE(123);
			assertFalse(object1.equals(object2));
			object2.setPtE(123);
			assertTrue(object1.equals(object2));

			object1.setPtF(123);
			assertFalse(object1.equals(object2));
			object2.setPtF(123);
			assertTrue(object1.equals(object2));

			object1.setPtG(123);
			assertFalse(object1.equals(object2));
			object2.setPtG(123);
			assertTrue(object1.equals(object2));

			object1.setSplitPlanNo(321);
			assertFalse(object1.equals(object2));
			object2.setSplitPlanNo(321);
			assertTrue(object1.equals(object2));

			object1.setSpLocked(23);
			assertFalse(object1.equals(object2));
			object2.setSpLocked(23);
			assertTrue(object1.equals(object2));

			object1.setSsLocks(32);
			assertFalse(object1.equals(object2));
			object2.setSsLocks(32);
			assertTrue(object1.equals(object2));
		}
		catch (final SQLException e){
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}

	public void testhashCode() {
		TEMDbObject.setDatabaseActivated(false);
		final CurrentSitePlanStatus object1 = new CurrentSitePlanStatus(this.ilrDS);
		assertNotNull(object1);
		CurrentSitePlanStatus object2 = new CurrentSitePlanStatus(this.ilrDS);
		assertNotNull(object2);
		
		try {
			object1.setCtlModeNull();
			object1.setCycleTimeNull();
			object1.setLinkPlanNoNull();
			object1.setOffsetPlanNoNull();
			object1.setOpLockedNull();
			object1.setPtANull();
			object1.setPtBNull();
			object1.setPtCNull();
			object1.setPtDNull();
			object1.setPtENull();
			object1.setPtFNull();
			object1.setPtGNull();
			object1.setSplitPlanNoNull();
			object1.setSpLockedNull();
			object1.setSsLocksNull();
			
			object2.setCtlModeNull();
			object2.setCycleTimeNull();
			object2.setLinkPlanNoNull();
			object2.setOffsetPlanNoNull();
			object2.setOpLockedNull();
			object2.setPtANull();
			object2.setPtBNull();
			object2.setPtCNull();
			object2.setPtDNull();
			object2.setPtENull();
			object2.setPtFNull();
			object2.setPtGNull();
			object2.setSplitPlanNoNull();
			object2.setSpLockedNull();
			object2.setSsLocksNull();
			
			assertEquals(object1.hashCode(), object2.hashCode());
			
			object1.setCtlMode(1);
			object1.setCycleTime(100);
			object1.setLinkPlanNo(1234);
			object1.setOffsetPlanNo(4321);
			object1.setOpLocked(1);
			object1.setPtA(123);
			object1.setPtB(123);
			object1.setPtC(123);
			object1.setPtD(123);
			object1.setPtE(123);
			object1.setPtF(123);
			object1.setPtG(123);
			object1.setSplitPlanNo(321);
			object1.setSpLocked(23);
			object1.setSsLocks(32);
			
			object2.setCtlMode(1);
			object2.setCycleTime(100);
			object2.setLinkPlanNo(1234);
			object2.setOffsetPlanNo(4321);
			object2.setOpLocked(1);
			object2.setPtA(123);
			object2.setPtB(123);
			object2.setPtC(123);
			object2.setPtD(123);
			object2.setPtE(123);
			object2.setPtF(123);
			object2.setPtG(123);
			object2.setSplitPlanNo(321);
			object2.setSpLocked(23);
			object2.setSsLocks(32);
			
			assertEquals(object1.hashCode(), object2.hashCode());
		}
		catch (final SQLException e){
			LOG.error("Exception caught: " + e.getMessage(), e);
		}

	}
}
