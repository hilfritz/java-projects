package itransport.tem.ruleengine;

import java.util.Hashtable;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import sg.com.steria.test.ExtendedTestCase;
import itransport.tem.common.TEMEvent;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;

public class TEMEventDetailTest extends ExtendedTestCase {
	private static final Log LOG = LogFactory.getLog(TEMEventDetailTest.class);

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
		// blockage, 9: Not in schema but refered to a lot in code
		final Hashtable laneBlockageTable = new Hashtable();
		laneBlockageTable.put("0", "not used");
		laneBlockageTable.put("1", "normal state");
		laneBlockageTable.put("2", "location of event");
		laneBlockageTable.put("3", "closed lane due to LTA action");
		laneBlockageTable.put("4", "closed lane due to event blockage");
		laneBlockageTable.put("9", "");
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
		TEMPpty.laneBlockageSize = 11;
		TEMPpty.notAppTypeDetail = -1;

	}

	public void testTEMEventDetail() {
		TEMEvent temEvent = null;
		TEMEventDetail temEventDetail = null;

		// Normal scenario
		try {
			temEvent = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
					1234, 123, 456, 1, 1, "Somewhere", 2, "11111111111" // Must be TEMPpty.laneBlockageSize long, each
					// char
					// is a key in table 9
					, 0, 1615, (long) 1715, (float) 20.0, (long) 1700, 123456, 1, -1, 1);
			temEventDetail = new TEMEventDetail(temEvent);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(1234, temEventDetail.getIrId());
		assertEquals(5, temEventDetail.getType());
		assertEquals(1600, temEventDetail.getStartTime());
		assertEquals(1700, temEventDetail.getEndTime());
		assertEquals(1, temEventDetail.getDir());
		assertEquals("KPE", temEventDetail.getRoadName());
		assertEquals((float) 12.0, temEventDetail.getUpPointKm(), 0.01);
		assertEquals((float) 15.0, temEventDetail.getDnPointKm(), 0.01);
		assertEquals(5432, temEventDetail.getUpNodeID());
		assertEquals(1234, temEventDetail.getDnNodeID());
		assertEquals(123, temEventDetail.getUpSiteID());
		assertEquals(456, temEventDetail.getDnSiteID());
		assertEquals(1, temEventDetail.getLocType());
		assertEquals(1, temEventDetail.getLocCode());
		assertEquals("Somewhere", temEventDetail.getLocDetail());
		assertEquals(2, temEventDetail.getVerifyState());
		assertEquals("11111111111", temEventDetail.getLaneBlockage());
		assertEquals(0, temEventDetail.getCongtStatus());
		assertEquals(1615, temEventDetail.getCongtStartTime());
		assertEquals(1715, temEventDetail.getCongtEndTime());
		assertEquals((float) 20.0, temEventDetail.getEwayCongtEndPointKm(), 0.01);
		assertEquals(1700, temEventDetail.getWreckageRemovalTime());
		assertEquals(123456, temEventDetail.getLinkIRID());
		assertEquals(1, temEventDetail.getTypeDetail());
	}

	public void testgetTotalNumberOfLane() {
		TEMEvent temEvent = null;
		TEMEventDetail temEventDetail = null;

		// Normal scenario
		try {
			temEvent = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
					1234, 123, 456, 1, 1, "Somewhere", 2, "11111111111" // Must be TEMPpty.laneBlockageSize long, each
					// char
					// is a key in table 9
					, 0, 1615, (long) 1715, (float) 20.0, (long) 1700, 123456, 1, -1, 1);
			temEventDetail = new TEMEventDetail(temEvent);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(6, temEventDetail.getTotalNumberOfLane());

		// 2 lanes not counted
		try {
			temEvent = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
					1234, 123, 456, 1, 1, "Somewhere", 2, "11111119191" // Must be TEMPpty.laneBlockageSize long, each
					// char
					// is a key in table 9
					, 0, 1615, (long) 1715, (float) 20.0, (long) 1700, 123456, 1, -1, 1);
			temEventDetail = new TEMEventDetail(temEvent);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(4, temEventDetail.getTotalNumberOfLane());
	}

	public void testisOnShoulder() {
		TEMEvent temEvent = null;
		TEMEventDetail temEventDetail = null;

		// Normal scenario
		try {
			temEvent = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
					1234, 123, 456, 1, 1, "Somewhere", 2, "21111111111" // Must be TEMPpty.laneBlockageSize long, each
					// char
					// is a key in table 9
					, 0, 1615, (long) 1715, (float) 20.0, (long) 1700, 123456, 1, -1, 1);
			temEventDetail = new TEMEventDetail(temEvent);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
		assertTrue(temEventDetail.isOnShoulder());
	}

	public void testtoString() {
		TEMEvent temEvent = null;
		TEMEventDetail temEventDetail = null;

		// Normal scenario
		try {
			temEvent = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
					1234, 123, 456, 1, 1, "Somewhere", 2, "91111111111" // Must be TEMPpty.laneBlockageSize long, each
					// char
					// is a key in table 9
					, 0, 1615, (long) 1715, (float) 20.0, (long) 1700, 123456, 1, -1, 1);
			temEventDetail = new TEMEventDetail(temEvent);
		} catch (final Exception e) {

			fail("Exception caught: " + e.getMessage());
		}
		assertEquals(
				"IR_ID=1234; TYPE=5; END_TIME=1700; DIR=1; ROADNAME=KPE; UP_POINT=12.0; DN_POINT=15.0; UP_NODE=5432; DN_NODE=1234; LOC_TYPE=1; LOC_CODE=1; LOC_DETAIL=Somewhere; VERISTATE=2; LANE_BLK=91111111111; CONGT_STATUS=0; CONGT_END_TIME=1715; CONGT_END_PT=; TIME_REMOVE=1700; LINKED_IR_ID=123456; TYPE_DETAIL=1",
				temEventDetail.toString());
	}

	public void testCompareLaneBlockage() {
		TEMEvent temEvent = null;
		TEMEventDetail temEventDetail = null;

		// Normal scenario
		try {
			temEvent = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
					1234, 123, 456, 1, 1, "Somewhere", 2, "19999999933" // Must be TEMPpty.laneBlockageSize long, each
					// char
					// is a key in table 9
					, 0, 1615, (long) 1715, (float) 20.0, (long) 1700, 123456, 1, -1, 1);
			temEventDetail = new TEMEventDetail(temEvent);

		} catch (TEMException e) {
			fail("Exception caught: " + e.getMessage());
		}
		assertTrue(temEventDetail.compareLaneBlockage("19999999922"));
		assertTrue(temEventDetail.compareLaneBlockage("19999999944"));
		assertTrue(temEventDetail.compareLaneBlockage("19999999933"));

	}
}