package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import ilog.rules.dbms.IlrDbDataSource;

public class EwayObjectTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(EwayObjectTest.class);
	private final IlrDbDataSource ilrDS = null;

	protected void setUp() throws Exception {
		super.setUp();
	}

	public void testEquals() {
		TEMDbObject.setDatabaseActivated(false);

		final EwayObject obj1 = new EwayObject(ilrDS);
		assertNotNull(obj1);
		assertTrue(obj1.equals(obj1));

		EwayObject obj2 = null;
		assertFalse("2 objects must be different since object 2 is not fully initialized", obj1.equals(obj2));
		obj2 = new EwayObject(ilrDS);
		assertNotNull(obj2);

		try {
			obj1.setAssoEntNull();
			obj1.setAssoEwayNull();
			obj1.setObjTypeNull();
			obj1.setRefPointNull();
			obj1.setRoadNameNull();
			obj1.setRouteIDNull();
			obj1.setSlipDescNull();

			obj2.setAssoEntNull();
			obj2.setAssoEwayNull();
			obj2.setObjTypeNull();
			obj2.setRefPointNull();
			obj2.setRoadNameNull();
			obj2.setRouteIDNull();
			obj2.setSlipDescNull();
			assertTrue(obj1.equals(obj2));

			obj1.setAssoEnt("E1");
			obj1.setAssoEway("KPE");
			//obj1.setDir(1);
			obj1.setInhibition(2);
			//obj1.setObjID("1234");
			obj1.setObjType("Some type");
			obj1.setRefPoint((float)2.0);
			obj1.setRoadName("Some road");
			obj1.setRouteID("4321");
			obj1.setSlipDesc("Slip desc");

			obj2.setAssoEnt("E1");
			obj2.setAssoEway("KPE");
			//obj2.setDir(1);
			obj2.setInhibition(2);
			//obj2.setObjID("1234");
			obj2.setObjType("Some type");
			obj2.setRefPoint((float)2.0);
			obj2.setRoadName("Some road");
			obj2.setRouteID("4321");
			obj2.setSlipDesc("Slip desc");

			assertEquals(obj1.hashCode(), obj2.hashCode());
		}
		catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}

	public void testhashCode() {
		TEMDbObject.setDatabaseActivated(false);

		final EwayObject obj1 = new EwayObject(ilrDS);
		assertNotNull(obj1);
		assertTrue(obj1.equals(obj1));

		EwayObject obj2 = new EwayObject(ilrDS);
		assertNotNull(obj2);
		try {
			obj1.setAssoEntNull();
			obj1.setAssoEwayNull();
			obj1.setObjTypeNull();
			obj1.setRefPointNull();
			obj1.setRoadNameNull();
			obj1.setRouteIDNull();
			obj1.setSlipDescNull();

			obj2.setAssoEntNull();
			obj2.setAssoEwayNull();
			obj2.setObjTypeNull();
			obj2.setRefPointNull();
			obj2.setRoadNameNull();
			obj2.setRouteIDNull();
			obj2.setSlipDescNull();
			
			assertEquals(obj1.hashCode(), obj2.hashCode());
			
			obj1.setAssoEnt("E1");
			obj1.setAssoEway("KPE");
			//obj1.setDir(1);
			obj1.setInhibition(2);
			//obj1.setObjID("1234");
			obj1.setObjType("Some type");
			obj1.setRefPoint((float)2.0);
			obj1.setRoadName("Some road");
			obj1.setRouteID("4321");
			obj1.setSlipDesc("Slip desc");

			obj2.setAssoEnt("E1");
			obj2.setAssoEway("KPE");
			//obj2.setDir(1);
			obj2.setInhibition(2);
			//obj2.setObjID("1234");
			obj2.setObjType("Some type");
			obj2.setRefPoint((float)2.0);
			obj2.setRoadName("Some road");
			obj2.setRouteID("4321");
			obj2.setSlipDesc("Slip desc");
			
			assertEquals(obj1.hashCode(), obj2.hashCode());
			
		} catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}
}
