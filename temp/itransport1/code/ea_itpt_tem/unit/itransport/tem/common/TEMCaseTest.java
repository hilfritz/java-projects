package itransport.tem.common;

import java.util.Date;
import java.util.Hashtable;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import sg.com.steria.test.ExtendedTestCase;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;

public class TEMCaseTest extends ExtendedTestCase {
	private static final Log LOG = LogFactory.getLog(TEMCaseTest.class);

	protected void setUp() throws Exception {
		super.setUp();

		TEMPpty.DB_ACTIVATED = false;
		final DataConfig dataConfig = DataConfig.getDataConfig();

		// Table 1
		// IR_TYPE table: store all the possible incident types.
		// 0: Accident, 1: Road Works, 2: removed (demonstration), 3: Vehicle
		// Breakdown, 4: Weather,
		// 5: Obstacle, 6: removed (stray animal), 7: Road Block, 8: Slow
		// Traffic,
		// 9: Miscellaneous, 10: removed (undefined), 11: Diversion, 12: removed
		// (deviation),
		// 13: removed (convoy), 14: Unattended Vehicle.
		final Hashtable irTypeTable = new Hashtable();
		irTypeTable.put("0", "Accident");
		irTypeTable.put("1", "Road Works");
		irTypeTable.put("2", "Removed (demonstration)");
		irTypeTable.put("3", "Vehicle Breakdown");
		irTypeTable.put("4", "Weather");
		irTypeTable.put("5", "Obstacle");
		irTypeTable.put("6", "Removed (stray animal)");
		irTypeTable.put("7", "Road Block");
		irTypeTable.put("8", "Slow Traffic");
		irTypeTable.put("9", "Miscellaneous");
		irTypeTable.put("10", "Removed (undefined)");
		irTypeTable.put("11", "Diversion");
		irTypeTable.put("12", "Removed (deviation)");
		irTypeTable.put("13", "Removed (convoy)");
		irTypeTable.put("14", "Unattended vehicle");
		setPrivateField(dataConfig, "irTypeTable", irTypeTable);

		// Table 2
		// IR_ACCIDENT_TYPE table: store all the possible incident types.
		// 0: chain collision, 1: skidded, 2: overturned, 3: others.
		final Hashtable accTypeTable = new Hashtable();
		accTypeTable.put("0", "Chain collision");
		accTypeTable.put("1", "Skidded");
		accTypeTable.put("2", "Oveturned");
		accTypeTable.put("3", "Others");
		setPrivateField(dataConfig, "accTypeTable", accTypeTable);

		// Table 3
		// IR_OBSTACLE_TYPE table: store all the possible obstacle types.
		// 0: fallen tree, 1: oil spill, 2: mud spill, 3: paint spill,
		// 4: flooding, 5: pot hole, 6: sunken road, 7: object not found, 8:
		// others.
		final Hashtable obstacleTable = new Hashtable();
		obstacleTable.put("0", "Fallen tree");
		obstacleTable.put("1", "Oil spill");
		obstacleTable.put("2", "Mud splill");
		obstacleTable.put("3", "Paint spill");
		obstacleTable.put("4", "Flooding");
		obstacleTable.put("5", "Pot hole");
		obstacleTable.put("6", "Sunken road");
		obstacleTable.put("7", "Object not found");
		obstacleTable.put("8", "Others");
		setPrivateField(dataConfig, "obstacleTable", obstacleTable);

		// Table 4
		// IR_RDWK_TYPE table: store all the possible road work types.
		// 0: plant pruning, 1: plant watering, 2: lane marking, 3: maintenance
		// work,
		// 4: road sweeping, 5: repair works, 6: others.
		final Hashtable rdwkTable = new Hashtable();
		rdwkTable.put("0", "Fallen tree");
		rdwkTable.put("1", "Oil spill");
		rdwkTable.put("2", "Mud splill");
		rdwkTable.put("3", "Paint spill");
		rdwkTable.put("4", "Flooding");
		rdwkTable.put("5", "Pot hole");
		rdwkTable.put("6", "Sunken road");
		setPrivateField(dataConfig, "rdwkTable", rdwkTable);

		// Table 5
		// IR_BREAKDOWN_TYPE table: store all the possible vehicle breakdown
		// types.
		// 0: no petrol, 1: flat tyre, 2: mechanical fault, 3: others.
		final Hashtable breakdnTable = new Hashtable();
		breakdnTable.put("0", "No petrol");
		breakdnTable.put("1", "Flat tyre");
		breakdnTable.put("2", "Mechanical fault");
		breakdnTable.put("3", "Others");
		setPrivateField(dataConfig, "breakdnTable", breakdnTable);

		// Table 6
		// IR_WEATHER_EVENT table: store all the possible weather event.
		// 0: rain, 1: wind, 2: removed (forest fire) , 3: bush fire, 4: HAZE
		final Hashtable weatherTable = new Hashtable();
		rdwkTable.put("0", "Rain");
		rdwkTable.put("1", "Wind");
		rdwkTable.put("2", "Removed (forest fire)");
		rdwkTable.put("3", "Bush fire");
		rdwkTable.put("4", "HAZE");
		setPrivateField(dataConfig, "weatherTable", weatherTable);

		// Table 7
		// IR_LOC_TYPE table: store incident location types.
		// 0: open expressway, 1: tunnel, 2: arterial road.
		// Create mock table
		final Hashtable locTypeTable = new Hashtable();
		locTypeTable.put("0", "Open Expressway");
		locTypeTable.put("2", "Arterial Road");
		setPrivateField(dataConfig, "locTypeTable", locTypeTable);

		// Table 9
		// IR_LANE_BLOCKAGE table: store incident lane blockage information.
		// 0: not use, 1: normal state, 2: location of event,
		// 3: closed lane due to LTA action, 4: closed lane due to event
		// blockage.
		final Hashtable laneBlockageTable = new Hashtable();
		laneBlockageTable.put("0", "not used");
		laneBlockageTable.put("1", "normal state");
		laneBlockageTable.put("2", "location of event");
		laneBlockageTable.put("3", "closed lane due to LTA action");
		laneBlockageTable.put("4", "closed lane due to event blockage");
		setPrivateField(dataConfig, "laneBlockageTable", laneBlockageTable);

		// Table 12
		// IR_VERI_STATE table: store all the status of incident record.
		// 0: notified, 1: confirmed, 2: anticipated, 3: in progress, 4: over.
		// Create mock table
		final Hashtable veriStateTable = new Hashtable();
		veriStateTable.put("0", "notified");
		veriStateTable.put("4", "over");
		setPrivateField(dataConfig, "veriStateTable", veriStateTable);

		// Table 17
		// IR_LOC_CODE table: store incident location code description.
		// 0, 0: main carriage way, 0, 1: exit, 0, 2: entrance, 1, 0: tunnel
		// main carriageway,
		// 1, 1: tunnel exit, 1,2: tunnel entrance, 2, 0: road link, 2, 1:
		// intersection yellow box.
		final Hashtable locTypeCodeTable = new Hashtable();
		locTypeCodeTable.put("00", "Main carriage way");
		locTypeCodeTable.put("01", "Exit");
		locTypeCodeTable.put("02", "Entrance");
		locTypeCodeTable.put("10", "Tunnel Main carriage way");
		setPrivateField(dataConfig, "locTypeCodeTable", locTypeCodeTable);

		// Valued taken from property file
		TEMPpty.notAppIrId = -1;
		TEMPpty.irIdMax = 999999999;
		TEMPpty.notAppSiteId = 0;
		TEMPpty.siteIdMax = 64999;
		TEMPpty.congtStatusMin = 0;
		TEMPpty.congtStatusMax = 1;
		TEMPpty.notAppDir = -1;
		TEMPpty.dirMax = 2;
		TEMPpty.roadnameMaxLength = 50;
		TEMPpty.notAppKm = (float) -99.0;
		TEMPpty.kmMarkMax = (float) 99.99;
		TEMPpty.notAppNodeId = 0;
		TEMPpty.nodeIdMax = 999999999;
		TEMPpty.locDetailMaxLength = 30;
		TEMPpty.laneBlockageSize = 5;
		TEMPpty.notAppTypeDetail = -1;
		TEMPpty.notAppCaseId = -1;
		TEMPpty.caseIdMax = 999999999;
		TEMPpty.ipIdMin = -99;
		TEMPpty.ipIdMax = 99;
		TEMPpty.priorityMin = 0;
		TEMPpty.priorityMax = 99;
	}

	public void testTEMCase() {
		int expectedCasedId = 0, actualCaseId = 0;
		Date expectedDateAdded = null, actualDateAdded = null;
		int expectedDir = 0;
		final int actualDir = 0;
		TEMEvent temEvent = null;

		// default values
		expectedCasedId = 0;
		expectedDateAdded = null;
		expectedDir = 0;
		TEMCase temCase = new TEMCase();
		TEMCase temCase2 = null;
		actualCaseId = temCase.getCaseID();
		assertEquals(expectedCasedId, actualCaseId);
		actualDateAdded = temCase.getDateAdded();
		assertNull(actualDateAdded);
		temCase.getDir();
		assertEquals(expectedDir, actualDir);

		// Constructor based on temEvent
		try {
			temEvent = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
					1234, 123, 456, 1, 1, "Somewhere", 2, "11111" // Must be temPpty.laneBlockageSize long, each char
					// is
					// a key in table 9
					, 0, 1615, (long) 1715, (float) 20.0, (long) 1700, 123456, 1, -1, 1);
			temCase = new TEMCase(temEvent);
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(1234, temCase.getCaseID());
		assertEquals(5, temCase.getType());
		assertEquals(1, temCase.getDir());
		assertEquals("KPE", temCase.getRoadName());
		assertEquals((float) 12.0, temCase.getUpPointKm(), 0.01);
		assertEquals((float) 15.0, temCase.getDnPointKm(), 0.01);
		assertEquals(5432, temCase.getUpNodeID());
		assertEquals(1234, temCase.getDnNodeID());
		assertEquals(1, temCase.getLocType());
		assertEquals(1, temCase.getLocCode());
		assertEquals("Somewhere", temCase.getLocDetail());
		assertEquals("11111", temCase.getLaneBlockage());
		assertEquals((float) 20.0, temCase.getEwayCongtEndPointKm(), 0.01);
		assertEquals(123456, temCase.getLinkCaseID());
		assertEquals(1, temCase.getTypeDetail());

		// Constructor based on input parameters
		try {
			temCase = new TEMCase(1234, 5, 1, "KPE", (float) 12.0, (float) 15.0, 5432, 1234, 1, 1, "Somewhere",
					"11111", (float) 20.0, 1, 123456, 1);
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(1234, temCase.getCaseID());
		assertEquals(5, temCase.getType());
		assertEquals(1, temCase.getDir());
		assertEquals("KPE", temCase.getRoadName());
		assertEquals((float) 12.0, temCase.getUpPointKm(), 0.01);
		assertEquals((float) 15.0, temCase.getDnPointKm(), 0.01);
		assertEquals(5432, temCase.getUpNodeID());
		assertEquals(1234, temCase.getDnNodeID());
		assertEquals(1, temCase.getLocType());
		assertEquals(1, temCase.getLocCode());
		assertEquals("Somewhere", temCase.getLocDetail());
		assertEquals("11111", temCase.getLaneBlockage());
		assertEquals((float) 20.0, temCase.getEwayCongtEndPointKm(), 0.01);
		assertEquals(123456, temCase.getLinkCaseID());
		assertEquals(1, temCase.getTypeDetail());

		// Constructor with separate temPlan
		try {
			final TEMPlan plan = new TEMPlan(1235);
			temCase = new TEMCase(1234, 5, 1, "KPE", (float) 12.0, (float) 15.0, 5432, 1234, 1, 1, "Somewhere",
					"11111", (float) 20.0, 1, 123456, 1, plan);
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(1234, temCase.getCaseID());
		assertEquals(5, temCase.getType());
		assertEquals(1, temCase.getDir());
		assertEquals("KPE", temCase.getRoadName());
		assertEquals((float) 12.0, temCase.getUpPointKm(), 0.01);
		assertEquals((float) 15.0, temCase.getDnPointKm(), 0.01);
		assertEquals(5432, temCase.getUpNodeID());
		assertEquals(1234, temCase.getDnNodeID());
		assertEquals(1, temCase.getLocType());
		assertEquals(1, temCase.getLocCode());
		assertEquals("Somewhere", temCase.getLocDetail());
		assertEquals("11111", temCase.getLaneBlockage());
		assertEquals((float) 20.0, temCase.getEwayCongtEndPointKm(), 0.01);
		assertEquals(123456, temCase.getLinkCaseID());
		assertEquals(1, temCase.getTypeDetail());

		// Copy constructor
		try {
			temCase2 = new TEMCase(temCase);
		} catch (final Exception e) {
			LOG.error("Exception caught:" + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(1234, temCase2.getCaseID());
		assertEquals(5, temCase2.getType());
		assertEquals(1, temCase2.getDir());
		assertEquals("KPE", temCase2.getRoadName());
		assertEquals((float) 12.0, temCase2.getUpPointKm(), 0.01);
		assertEquals((float) 15.0, temCase2.getDnPointKm(), 0.01);
		assertEquals(5432, temCase2.getUpNodeID());
		assertEquals(1234, temCase2.getDnNodeID());
		assertEquals(1, temCase2.getLocType());
		assertEquals(1, temCase2.getLocCode());
		assertEquals("Somewhere", temCase2.getLocDetail());
		assertEquals("11111", temCase2.getLaneBlockage());
		assertEquals((float) 20.0, temCase2.getEwayCongtEndPointKm(), 0.01);
		assertEquals(123456, temCase2.getLinkCaseID());
		assertEquals(1, temCase2.getTypeDetail());
	}

}
