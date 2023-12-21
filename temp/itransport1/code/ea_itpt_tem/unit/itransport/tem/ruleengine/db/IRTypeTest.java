package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import ilog.rules.dbms.IlrDbDataSource;

public class IRTypeTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(IRTypeTest.class);
	private final IlrDbDataSource ilrDS = null;

	protected void setUp() throws Exception {
		super.setUp();
	}
	
	public void testEquals() {
		TEMDbObject.setDatabaseActivated(false);

		final IRType obj1 = new IRType(ilrDS);
		assertNotNull(obj1);
		assertTrue(obj1.equals(obj1));

		IRType obj2 = null;
		assertFalse("2 objects must be different since object 2 is null", obj1.equals(obj2));
		obj2 = new IRType(ilrDS);
		assertNotNull(obj2);
		assertTrue(obj1.equals(obj2));
		
		try {
			obj1.setTypeDesc("Accident");
			assertFalse(obj1.equals(obj2));
			obj2.setTypeDesc("Accident");
			assertTrue(obj1.equals(obj2));
		}
		catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}
	
	public void testhashCode() {
		TEMDbObject.setDatabaseActivated(false);

		final IRType obj1 = new IRType(ilrDS);
		assertNotNull(obj1);

		IRType obj2 = new IRType(ilrDS);
		assertNotNull(obj2);
		assertEquals(obj1.hashCode(), obj2.hashCode());
		
		try {
			obj1.setTypeDesc("Accident");
			obj2.setTypeDesc("Accident");
			assertEquals(obj1.hashCode(), obj2.hashCode());
		}
		catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}
}
