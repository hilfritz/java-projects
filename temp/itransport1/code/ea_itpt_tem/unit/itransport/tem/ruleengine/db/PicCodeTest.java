package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import ilog.rules.dbms.IlrDbDataSource;

public class PicCodeTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(PicCodeTest.class);
	private final IlrDbDataSource ilrDS = null;

	protected void setUp() throws Exception {
		super.setUp();
	}

	public void testEquals() {
		TEMDbObject.setDatabaseActivated(false);

		final PicCode obj1 = new PicCode(ilrDS);
		assertNotNull(obj1);
		assertTrue(obj1.equals(obj1));

		PicCode obj2 = null;
		assertFalse("2 objects must be different since object 2 is null", obj1.equals(obj2));
		obj2 = new PicCode(ilrDS);
		assertNotNull(obj2);
		assertTrue(obj1.equals(obj2));
		
		try {
			obj1.setCodeDescNull();
			obj2.setCodeDescNull();
			assertTrue(obj1.equals(obj2));
			
			obj1.setCodeDesc("Code Desc");
			assertFalse(obj1.equals(obj2));
			obj2.setCodeDesc("Code Desc");
			assertTrue(obj1.equals(obj2));
			
			obj1.setPicFileName("picCode.dat");
			assertFalse(obj1.equals(obj2));
			obj2.setPicFileName("picCode.dat");
			assertTrue(obj1.equals(obj2));
		}
		catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}
	
	public void testhashCode() {
		TEMDbObject.setDatabaseActivated(false);

		final PicCode obj1 = new PicCode(ilrDS);
		assertNotNull(obj1);

		PicCode obj2 = new PicCode(ilrDS);
		assertNotNull(obj2);
		assertEquals(obj1.hashCode(), obj2.hashCode());
		
		
		try {
			obj1.setCodeDescNull();
			obj2.setCodeDescNull();
			assertEquals(obj1.hashCode(), obj2.hashCode());
			
			obj1.setCodeDesc("Code Desc");
			obj2.setCodeDesc("Code Desc");
			assertEquals(obj1.hashCode(), obj2.hashCode());
			
			obj1.setPicFileName("picCode.dat");
			obj2.setPicFileName("picCode.dat");
			assertEquals(obj1.hashCode(), obj2.hashCode());
		}
		catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}
}
