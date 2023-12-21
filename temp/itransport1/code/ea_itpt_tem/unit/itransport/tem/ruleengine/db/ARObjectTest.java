package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import itransport.tem.ruleengine.db.ARObject;
import itransport.tem.ruleengine.db.TEMDbObject;

import ilog.rules.dbms.IlrDbDataSource;

public class ARObjectTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(ARObjectTest.class);
	private final IlrDbDataSource ilrDS = null;

	protected void setUp() throws Exception {
		super.setUp();
		// IDatabaseTester databaseTester = new
		// JdbcDatabaseTester("org.hsqldb.jdbcDriver",
		// "jdbc:hsqldb:mem:mynotes",
		// "sa", "");
		// IDatabaseConnection dbUnitConnection =
		// databaseTester.getConnection();
		// DatabaseConfig config = dbUnitConnection.getConfig();
		// config.setProperty(DatabaseConfig.PROPERTY_DATATYPE_FACTORY, new
		// HsqldbDataTypeFactory());
		//
		// Connection connection = dbUnitConnection.getConnection();
		// Statement statement = connection.createStatement();
		// String sql = readSqlFile("dbo.route.sql");
		// statement.execute(sql);
		// dbUnitConnection.close();

	}

	// private String readSqlFile(String fileName) throws FileNotFoundException
	// {
	// StringBuilder strBuilder = new StringBuilder();
	// Scanner scanner = new Scanner(new
	// File(getClass().getResource(fileName).getFile()));
	//
	// while (scanner.hasNextLine()) {
	// String line = scanner.nextLine();
	// strBuilder.append(line);
	// }
	// scanner.close();
	//
	// return strBuilder.toString();
	// }

	public final void testGetRegionName() {
		int expectedCiFlag = -1, actualCiFlag = -1;
		String expectedPhaseId = null, actualPhaseId = null;
		String expectedRegionName = null, actualRegionName = null;

		ARObject object = new ARObject(this.ilrDS, null);
		assertNotNull(object);

		expectedCiFlag = 0;
		expectedPhaseId = null;
		expectedRegionName = null;

		actualCiFlag = object.getCiFlag();
		assertEquals(expectedCiFlag, actualCiFlag);
		actualPhaseId = object.getPhaseID();
		assertEquals(expectedPhaseId, actualPhaseId);
		actualRegionName = object.getRegionName();
		assertEquals(expectedRegionName, actualRegionName);

		try {
			expectedCiFlag = 1;
			expectedPhaseId = "S";
			expectedRegionName = "N";
			object = new ARObject(this.ilrDS, expectedCiFlag, expectedPhaseId, expectedRegionName, 100, 100, 100, 100,
					100, 0);

			actualCiFlag = object.getCiFlag();
			assertEquals(expectedCiFlag, actualCiFlag);
			actualPhaseId = object.getPhaseID();
			assertEquals(expectedPhaseId, actualPhaseId);
			actualRegionName = object.getRegionName();
			assertEquals(expectedRegionName, actualRegionName);
		} catch (final SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}

	public void testEquals() {
		TEMDbObject.setDatabaseActivated(false);

		final ARObject object1 = new ARObject(this.ilrDS, null);
		assertNotNull(object1);

		ARObject object2 = null;
		assertFalse("ARObject should be different as object2 is null", object1.equals(object2));
		object2 = new ARObject(this.ilrDS, null);
		assertNotNull(object2);

		object1.setCiFlagNull();
		object1.setPhaseIDNull();
		object1.setRegionNameNull();
		object1.setSaIDNull();
		object1.setSiteIDNull();
		object1.setSsIDNull();
		object1.setTravelTimeNull();
		assertFalse("ARObject should be different as object2 is not fully initialized", object1.equals(object2));

		object2.setCiFlagNull();
		assertFalse("ARObject should be different as object2 is not fully initialized", object1.equals(object2));
		object2.setPhaseIDNull();
		assertFalse("ARObject should be different as object2 is not fully initialized", object1.equals(object2));
		object2.setRegionNameNull();
		assertFalse("ARObject should be different as object2 is not fully initialized", object1.equals(object2));
		object2.setSaIDNull();
		assertFalse("ARObject should be different as object2 is not fully initialized", object1.equals(object2));
		object2.setSiteIDNull();
		assertFalse("ARObject should be different as object2 is not fully initialized", object1.equals(object2));
		object2.setSsIDNull();
		assertFalse("ARObject should be different as object2 is not fully initialized", object1.equals(object2));
		object2.setTravelTimeNull();
		assertTrue("ARObject should be equals as object2 is fully initialized", object1.equals(object2));

		object1.setCiFlag(1);
		assertFalse(object1.equals(object2));
		object1.setCiFlagNull();
		assertTrue(object1.equals(object2));

		object1.setPhaseID("1");
		assertFalse(object1.equals(object2));
		object1.setPhaseIDNull();
		assertTrue(object1.equals(object2));

		object1.setRegionName("N");
		assertFalse(object1.equals(object2));
		object1.setRegionNameNull();
		assertTrue(object1.equals(object2));

		// RouteID is a key - test more complicated
		// object1.setRouteID(1);
		// assertFalse(object1.equals(object2));
		// object1.setRouteID(0);
		// assertTrue(object1.equals(object2));

		object1.setSaID(1);
		assertFalse(object1.equals(object2));
		object1.setSaIDNull();
		assertTrue(object1.equals(object2));

		// SeqID is a key - test more complicated
		// object1.setSeqID(1);
		// assertFalse(object1.equals(object2));
		// object1.setSeqID(0);
		// assertTrue(object1.equals(object2));

		object1.setSiteID(1);
		assertFalse(object1.equals(object2));
		object1.setSiteIDNull();
		assertTrue(object1.equals(object2));

		object1.setSsID(1);
		assertFalse(object1.equals(object2));
		object1.setSsIDNull();
		assertTrue(object1.equals(object2));

		object1.setTravelTime(1);
		assertFalse(object1.equals(object2));
		object1.setTravelTimeNull();
		assertTrue(object1.equals(object2));
	}
	
	public void testhashCode() {
		TEMDbObject.setDatabaseActivated(false);
		ARObject obj1 = new ARObject(this.ilrDS, null);
		assertNotNull(obj1);
		obj1.setCiFlagNull();
		obj1.setPhaseIDNull();
		obj1.setRegionNameNull();
		obj1.setSaIDNull();
		obj1.setSiteIDNull();
		obj1.setSsIDNull();
		obj1.setTravelTimeNull();
		
		
		ARObject obj2 = new ARObject(this.ilrDS, null);
		assertNotNull(obj2);
		obj2.setCiFlagNull();
		obj2.setPhaseIDNull();
		obj2.setRegionNameNull();
		obj2.setSaIDNull();
		obj2.setSiteIDNull();
		obj2.setSsIDNull();
		obj2.setTravelTimeNull();
		
		assertEquals(obj1.hashCode(), obj2.hashCode());
		
		obj1.setCiFlag(1);
		obj1.setPhaseID("01");
		obj1.setRegionName("Orchard");
		//obj1.setRouteID(12);
		obj1.setSaID(2);
		//obj1.setSeqID(5);
		obj1.setSiteID(12345);
		obj1.setSsID(321);
		obj1.setTravelTime(2345);
		
		obj2.setCiFlag(1);
		obj2.setPhaseID("01");
		obj2.setRegionName("Orchard");
		//obj2.setRouteID(12);
		obj2.setSaID(2);
		//obj2.setSeqID(5);
		obj2.setSiteID(12345);
		obj2.setSsID(321);
		obj2.setTravelTime(2345);
		
		assertEquals(obj1.hashCode(), obj2.hashCode());
	}

}
