package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import ilog.rules.dbms.IlrDbDataSource;

public class RoadworkTypeTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(RoadworkTypeTest.class);
	private final IlrDbDataSource ilrDS = null;

	protected void setUp() throws Exception {
		super.setUp();
	}
	
	public void testEquals() {
		TEMDbObject.setDatabaseActivated(false);

		final RoadworkType obj1 = new RoadworkType(ilrDS);
		assertNotNull(obj1);
		assertTrue(obj1.equals(obj1));

		RoadworkType obj2 = null;
		assertFalse("2 objects must be different since object 2 is null", obj1.equals(obj2));
		obj2 = new RoadworkType(ilrDS);
		assertNotNull(obj2);
		assertTrue(obj1.equals(obj2));
		
		try {
			obj1.setDispSeqNull();
			obj2.setDispSeqNull();
			assertTrue(obj1.equals(obj2));
			
			obj1.setDispSeq(12);
			assertFalse(obj1.equals(obj2));
			obj2.setDispSeq(12);
			assertTrue(obj1.equals(obj2));
			
			obj1.setRdwkTypeDesc("Road enhancement");
			assertFalse(obj1.equals(obj2));
			obj2.setRdwkTypeDesc("Road enhancement");
			assertTrue(obj1.equals(obj2));
		}
		catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}
	
	public void testhashCode() {
		TEMDbObject.setDatabaseActivated(false);

		final RoadworkType obj1 = new RoadworkType(ilrDS);
		assertNotNull(obj1);

		RoadworkType obj2 = null;
		obj2 = new RoadworkType(ilrDS);
		assertNotNull(obj2);
		
		try {
			obj1.setDispSeqNull();
			obj2.setDispSeqNull();
			assertEquals(obj1.hashCode(), obj2.hashCode());
			
			obj1.setDispSeq(12);
			obj2.setDispSeq(12);
			assertEquals(obj1.hashCode(), obj2.hashCode());
			
			obj1.setRdwkTypeDesc("Road enhancement");
			obj2.setRdwkTypeDesc("Road enhancement");
			assertEquals(obj1.hashCode(), obj2.hashCode());
		}
		catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}
		
}
