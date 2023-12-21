package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import ilog.rules.dbms.IlrDbDataSource;

public class EwayConfigTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(EwayConfigTest.class);
	private final IlrDbDataSource ilrDS = null;

	protected void setUp() throws Exception {
		super.setUp();
	}

	public void testEquals() {
		TEMDbObject.setDatabaseActivated(false);

		final EwayConfig obj1 = new EwayConfig(ilrDS);
		assertNotNull(obj1);
		assertTrue(obj1.equals(obj1));

		EwayConfig obj2 = null;
		assertFalse("2 objects must be different since object 2 is not fully initialized", obj1.equals(obj2));
		obj2 = new EwayConfig(ilrDS);
		assertNotNull(obj2);

		try {
			obj1.setEwayDdo("Eway ddo");
			assertFalse("2 objects must be different since object 2 is not fully initialized", obj1.equals(obj2));
			obj2.setEwayDdo("Eway ddo");
			assertTrue(obj1.equals(obj1));

			obj1.setEwayDup("Dup");
			assertFalse("2 objects must be different since object 2 is not fully initialized", obj1.equals(obj2));
			obj2.setEwayDup("Dup");
			assertTrue(obj1.equals(obj1));

			obj1.setEwayErp((float)2.0);
			assertFalse("2 objects must be different since object 2 is not fully initialized", obj1.equals(obj2));
			obj2.setEwayErp((float)2.0);
			assertTrue(obj1.equals(obj1));

			obj1.setEwayIst(15);
			assertFalse("2 objects must be different since object 2 is not fully initialized", obj1.equals(obj2));
			obj2.setEwayIst(15);
			assertTrue(obj1.equals(obj1));

			obj1.setEwayLab("Lab");
			assertFalse("2 objects must be different since object 2 is not fully initialized", obj1.equals(obj2));
			obj2.setEwayLab("Lab");
			assertTrue(obj1.equals(obj1));

			obj1.setEwayName("KPE");
			assertFalse("2 objects must be different since object 2 is not fully initialized", obj1.equals(obj2));
			obj2.setEwayName("KPE");
			assertTrue(obj1.equals(obj1));

			obj1.setEwaySrp((float)3.0);
			assertFalse("2 objects must be different since object 2 is not fully initialized", obj1.equals(obj2));
			obj2.setEwaySrp((float)3.0);
			assertTrue(obj1.equals(obj1));
		}
		catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}

	}

	public void testhashCode() {
		TEMDbObject.setDatabaseActivated(false);
		final EwayConfig obj1 = new EwayConfig(ilrDS);
		assertNotNull(obj1);
		EwayConfig obj2 = new EwayConfig(ilrDS);
		assertNotNull(obj2);
		try {
			obj1.setEwayDdo("Eway ddo");
			obj1.setEwayDup("Dup");
			obj1.setEwayErp((float)2.0);
			obj1.setEwayIst(15);
			obj1.setEwayLab("Lab");
			obj1.setEwayName("KPE");
			obj1.setEwaySrp((float)3.0);
			
			obj2.setEwayDdo("Eway ddo");
			obj2.setEwayDup("Dup");
			obj2.setEwayErp((float)2.0);
			obj2.setEwayIst(15);
			obj2.setEwayLab("Lab");
			obj2.setEwayName("KPE");
			obj2.setEwaySrp((float)3.0);
			
			assertTrue(obj1.equals(obj2));
			assertEquals(obj1.hashCode(), obj2.hashCode());
		}
		catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}
}
