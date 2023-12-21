package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import ilog.rules.dbms.IlrDbDataSource;

import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.db.ArtLayout;
import itransport.tem.ruleengine.db.TEMDbObject;

public class ArtLayoutTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(ArtLayoutTest.class);

	private final IlrDbDataSource ilrDS = null;

	protected void setUp() throws Exception {
		super.setUp();
	}

	public void testEqualsObject() {
		TEMDbObject.setDatabaseActivated(false);

		ArtLayout object1 = null;
		try {
			object1 = new ArtLayout(this.ilrDS, null, false);
		} catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(),e);
			fail("Exception caught:" + e.getMessage());
		}
		assertNotNull(object1);

		assertTrue(object1.equals(object1));

		ArtLayout object2 = null;
		assertFalse("ArtLayout should be different as object2 is null", object1.equals(object2));
		try {
			object2 = new ArtLayout(this.ilrDS, null, false);
		} catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(),e);
			fail("Exception caught:" + e.getMessage());
		}
		assertNotNull(object2);

		try {
			object1.setRoadName("ROAD1");
			object1.setRouteList("ROAD_A");
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(),e);
			fail("Exception caught:" + e.getMessage());
		}
		assertTrue(object1.equals(object1));

		try {
			assertFalse("ArtLayout should be different as object2 is not fully initialized", object1.equals(object2));
			object2.setRoadName("ROAD1");
			assertFalse("ArtLayout should be different as object2 is not fully initialized", object1.equals(object2));
			object2.setRouteList("ROAD_A");
			assertTrue("ArtLayout should be the same as object2", object1.equals(object2));
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(),e);
			fail("Exception caught:" + e.getMessage());
		}

	}

	public void testhashCode() {
		TEMDbObject.setDatabaseActivated(false);

		ArtLayout obj1 = null, obj2 = null;
		try {
			obj1 = new ArtLayout(this.ilrDS, null, false);
			obj2 = new ArtLayout(this.ilrDS, null, false);
			assertEquals(obj1.hashCode(), obj2.hashCode());
			
			obj1.setRoadName("ROAD1");
			obj1.setRouteList("ROAD_A");
			obj2.setRoadName("ROAD1");
			obj2.setRouteList("ROAD_A");
			assertEquals(obj1.hashCode(), obj2.hashCode());
		} catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}

	}

}
