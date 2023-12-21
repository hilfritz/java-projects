package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import ilog.rules.dbms.IlrDbDataSource;

public class ObstacleTypeTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(ObstacleTypeTest.class);
	private final IlrDbDataSource ilrDS = null;

	protected void setUp() throws Exception {
		super.setUp();
	}

	public void testEquals() {
		TEMDbObject.setDatabaseActivated(false);

		final ObstacleType obj1 = new ObstacleType(ilrDS);
		assertNotNull(obj1);
		assertTrue(obj1.equals(obj1));

		ObstacleType obj2 = null;
		assertFalse("2 objects must be different since object 2 is null", obj1.equals(obj2));
		obj2 = new ObstacleType(ilrDS);
		assertNotNull(obj2);
		assertTrue(obj1.equals(obj2));

		try {
			obj1.setDispSeqNull();
			obj2.setDispSeqNull();
			assertTrue(obj1.equals(obj2));

			obj1.setDispSeq(5);
			assertFalse(obj1.equals(obj2));
			obj2.setDispSeq(5);
			assertTrue(obj1.equals(obj2));

			obj1.setObstacleTypeDesc("Road block");
			assertFalse(obj1.equals(obj2));
			obj2.setObstacleTypeDesc("Road block");
			assertTrue(obj1.equals(obj2));
		}
		catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}

	public void testhashCode() {
		TEMDbObject.setDatabaseActivated(false);

		final ObstacleType obj1 = new ObstacleType(ilrDS);
		assertNotNull(obj1);

		ObstacleType obj2 = null;
		assertFalse("2 objects must be different since object 2 is null", obj1.equals(obj2));
		obj2 = new ObstacleType(ilrDS);
		assertNotNull(obj2);
		assertEquals(obj1.hashCode(), obj2.hashCode());

		try {
			obj1.setDispSeqNull();
			obj2.setDispSeqNull();
			assertEquals(obj1.hashCode(), obj2.hashCode());

			obj1.setDispSeq(5);
			obj2.setDispSeq(5);
			assertEquals(obj1.hashCode(), obj2.hashCode());

			obj1.setObstacleTypeDesc("Road block");
			obj2.setObstacleTypeDesc("Road block");
			assertEquals(obj1.hashCode(), obj2.hashCode());
		}
		catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}
}
