package itransport.tem.ruleengine;

import java.util.Hashtable;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import sg.com.steria.test.ExtendedTestCase;
import itransport.tem.common.TEMEvent;
import itransport.tem.ruleengine.emas.EwayInfo;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;

public class ConfigTest extends ExtendedTestCase {
	private static final Log LOG = LogFactory.getLog(ConfigTest.class);

	protected void setUp() throws Exception {
		super.setUp();
		TEMPpty.DB_ACTIVATED = false;

		final DataConfig dataConfig = DataConfig.getDataConfig();

		final Hashtable vmsPicCodeTable = new Hashtable();
		vmsPicCodeTable.put("1", "Recommended Speed 50km/h");
		vmsPicCodeTable.put("63", "Yellow Blank");
		setPrivateField(dataConfig, "vmsPicCodeTable", vmsPicCodeTable);

		final Vector ewayinfoVtr = new Vector();

		EwayInfo eway = new EwayInfo("CTE", (float) 12.0, (float) 0.0);
		ewayinfoVtr.addElement(eway);

		eway = new EwayInfo("KPE", (float) 10.0, (float) 0.0);
		ewayinfoVtr.addElement(eway);

		eway = new EwayInfo("TUN", (float) 10.0, (float) 0.0);
		// setEwayEntExiIntoTbl: locCode (0: main carriageway, 1: exit, 2:
		// entrance), locDetail, slipDesc, dir (1 or 2), refptr
		eway.setEwayEntExiIntoTbl(1, "kbexi_tunnkgjava", "Slip Desc X1", 1, (float) 13.0);
		eway.setEwayEntExiIntoTbl(1, "kbexi_tunskgjava", "Slip Desc Y1", 2, (float) 12.0);
		eway.setEwayEntExiIntoTbl(1, "kbexi_tunnchinswee", "Slip Desc X1", 1, (float) 10.0);
		eway.setEwayEntExiIntoTbl(1, "kbexi_tunschinswee", "Slip Desc Y1", 2, (float) 8.0);
		ewayinfoVtr.addElement(eway);

		setPrivateField(dataConfig, "ewayinfoVtr", ewayinfoVtr);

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
		locTypeTable.put("1", "Tunnel");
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

		// RULE ENGINE - EXPRESSWAY
		TEMPpty.alertZoneLengthMainCarriage = (float) 1.0;
		TEMPpty.alertZoneLengthExit = (float) 3.0;
		TEMPpty.massJamLength = (float) 2.0;
	}

	public void testConfig() {
		final Config cf = new Config();

		assertEquals((float) 12.0, Config.kjTunnelMin, 0.01);
		assertEquals((float) 13.0, Config.kjTunnelMax, 0.01);
		assertEquals((float) 8.0, Config.csTunnelMin, 0.01);
		assertEquals((float) 10.0, Config.csTunnelMax, 0.01);

	}

	public void testgetTMDList() {
		final Vector vtr = Config.getTMDList();
		assertEquals("antmd_vs25", vtr.elementAt(0));
		assertEquals("antmd_vs30", vtr.elementAt(1));
		assertEquals("antmd_vs55", vtr.elementAt(2));
		assertEquals("antmd_vs50", vtr.elementAt(3));
		assertEquals("antmd_vs10", vtr.elementAt(4));
		assertEquals("antmd_vs15", vtr.elementAt(5));
		assertEquals("antmd_vs80", vtr.elementAt(6));

	}

	public void testisTotalClosure() {
		Config cf = null;
		TEMEvent temEvent = null;
		try {
			cf = new Config();
			temEvent = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
					1234, 123, 456, 1, 0, "Somewhere", 2, "11111110101", 0, 1615, (long) 1715, (float) 20.0,
					(long) 1700, 123456, 1, -1, 1);
			assertEquals(0, cf.isTotalClosure(temEvent));
			temEvent = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
					1234, 123, 456, 1, 0, "Somewhere", 2, "11111000000", 0, 1615, (long) 1715, (float) 20.0,
					(long) 1700, 123456, 1, -1, 1);
			assertEquals(1, cf.isTotalClosure(temEvent));

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
	}

	public void testgetClosureStatus() {
		Config cf = null;
		TEMEvent temEvent = null;
		// TODO

		// try {
		// cf = new Config();
		// // Event on Main Carriageway, not all lanes blocked
		// temEvent = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
		// 1234, 123, 456, 1, 0, "Somewhere", 2, "11111112121", 0, 1615, (long) 1715, (float) 20.0,
		// (long) 1700, 123456, 1);
		// assertEquals(0, cf.getClosureStatus(new TEMEventDetail(temEvent)));
		//
		// // Event on Main Carriageway, all lanes blocked
		// temEvent = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
		// 1234, 123, 456, 1, 0, "Somewhere", 2, "11111222222", 0, 1615, (long) 1715, (float) 20.0,
		// (long) 1700, 123456, 1);
		// assertEquals(1, cf.getClosureStatus(new TEMEventDetail(temEvent)));
		// // Event on Entrance, all lanes blocked
		// temEvent = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
		// 1234, 123, 456, 1, 2, "Somewhere", 2, "11111111122", 0, 1615, (long) 1715, (float) 20.0,
		// (long) 1700, 123456, 1);
		// assertEquals(1, cf.getClosureStatus(new TEMEventDetail(temEvent)));
		// // Event on Exit, all lanes blocked
		// temEvent = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
		// 1234, 123, 456, 1, 1, "Somewhere", 2, "11111111122", 0, 1615, (long) 1715, (float) 20.0,
		// (long) 1700, 123456, 1);
		// assertEquals(1, cf.getClosureStatus(new TEMEventDetail(temEvent)));
		// // Event on Exit, not all lanes blocked
		// temEvent = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
		// 1234, 123, 456, 1, 1, "Somewhere", 2, "11111111112", 0, 1615, (long) 1715, (float) 20.0,
		// (long) 1700, 123456, 1);
		// assertEquals(0, cf.getClosureStatus(new TEMEventDetail(temEvent)));
		//
		// } catch (final Exception e) {
		//
		// fail("Exception caught: " + e.getMessage());
		// }

	}

	public void testisTotalClosureOnMainCarrageway() {
		Config cf = null;
		try {
			cf = new Config();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

		assertEquals(1, cf.isTotalClosureOnMainCarrageway("11111222222".toCharArray()));
		assertEquals(0, cf.isTotalClosureOnMainCarrageway("11111222122".toCharArray()));
	}

	public void testisExitEntTotalClosure() {
		Config cf = null;
		TEMEvent temEvent = null;
		try {
			cf = new Config();
			// Event on Main Carriageway, not all lanes blocked
			temEvent = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
					1234, 123, 456, 1, 0, "Somewhere", 2, "21111112113", 0, 1615, (long) 1715, (float) 20.0,
					(long) 1700, 123456, 1, -1, 1);
			assertEquals(1, cf.isExitEntTotalClosure(temEvent));
			assertEquals(3, cf.statusOfExitEnt(temEvent));
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

	}

	public void testisOnShoulder() {
		Config cf = null;
		TEMEvent temEvent = null;
		try {
			cf = new Config();
			// Event on Main Carriageway, not all lanes blocked
			temEvent = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
					1234, 123, 456, 1, 0, "Somewhere", 2, "21111112121", 0, 1615, (long) 1715, (float) 20.0,
					(long) 1700, 123456, 1, -1, 1);
			temEvent.setWreckageRemovalTime(100);
			assertEquals(1, cf.isOnShoulder(temEvent));
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
	}

	public void testgetTotalNumberOfLane() {
		Config cf = null;
		TEMEvent temEvent = null;
		try {
			cf = new Config();
			// Event on Main Carriageway, not all lanes blocked
			temEvent = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
					1234, 123, 456, 1, 0, "Somewhere", 2, "21111112121", 0, 1615, (long) 1715, (float) 20.0,
					(long) 1700, 123456, 1, -1, 1);
			assertEquals(6, cf.getTotalNumberOfLane(temEvent));

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
	}

	public void testatAftReferencedExitIsEway() {
		Config cf = null;
		try {
			cf = new Config();
			cf.setEventATorAFTInfoArray("", "KPE01");
			assertEquals(1, cf.atAftReferencedExitIsEway());
			cf.setEventATorAFTInfoArray("", "WVI");
			assertEquals(0, cf.atAftReferencedExitIsEway());
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
	}

	public void testgetJamString() {
		Config cf = null;
		try {
			cf = new Config();
			assertEquals("HEAVY TRAFFIC", cf.getJamString((float) 0.5));
			assertEquals("JAM", cf.getJamString((float) 1.5));
			assertEquals("MASSIVE JAM", cf.getJamString((float) 2.5));
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
	}

	public void testgetAlertZoneLength() {
		Config cf = null;
		TEMEvent temEvent = null;
		// TODO

		// try {
		// cf = new Config();
		//
		// // Roadblock on Open Expressway's main Carriageway,
		// temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
		// 1234, 123, 456, 0, 0, "Somewhere", 2, "11111112121", 0, 1615, (long) 1715, (float) 20.0,
		// (long) 1700, 123456, 1);
		// assertEquals(0.0, cf.getAlertZoneLength(new TEMEventDetail(temEvent)), 0.01);
		//
		// // Obstacle on Open Expressway's main Carriageway,
		// temEvent = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
		// 1234, 123, 456, 0, 0, "Somewhere", 2, "11111112121", 0, 1615, (long) 1715, (float) 20.0,
		// (long) 1700, 123456, 1);
		// // Must be equal alertZoneLength
		// cf.setAlertZoneLength((float) 1.0);
		// assertEquals(0.0, cf.getAlertZoneLength(new TEMEventDetail(temEvent)), 0.01);
		//
		// // Roadblock on Open Expressway's Exit
		// temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
		// 1234, 123, 456, 0, 1, "Somewhere", 2, "11111112121", 0, 1615, (long) 1715, (float) 20.0,
		// (long) 1700, 123456, 1);
		// assertEquals(0.0, cf.getAlertZoneLength(new TEMEventDetail(temEvent)), 0.01);
		//
		// // Obstacle on Open Expressway's Exit
		// temEvent = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
		// 1234, 123, 456, 0, 1, "Somewhere", 2, "11111112121", 0, 1615, (long) 1715, (float) 20.0,
		// (long) 1700, 123456, 1);
		// final TEMEventDetail eventDetail = new TEMEventDetail(temEvent);
		// eventDetail.setQLength((float) 0.0);
		// // Must equals alertZoneLengthExit
		// cf.setAlertZoneLengthExit((float) 2.0);
		// assertEquals(2.0, cf.getAlertZoneLength(eventDetail), 0.01);
		// } catch (final Exception e) {
		//
		// fail("Exception caught: " + e.getMessage());
		// }
	}

	public void testgetTypeForVMSDisplay() {
		Config cf = null;
		try {
			cf = new Config();
			assertEquals("ROAD WORKS", cf.getTypeForVMSDisplay(1, "LANE MARKING"));
			assertEquals("WORKS", cf.getTypeForVMSDisplay(1, "MAINTENANCE WORK"));
			assertEquals("ROAD WORKS", cf.getTypeForVMSDisplay(1, "OTHERS"));
			assertEquals("WORKS", cf.getTypeForVMSDisplay(1, "REPAIR WORKS"));
			assertEquals("ROAD WORKS", cf.getTypeForVMSDisplay(1, ""));
			assertEquals("OBJECT", cf.getTypeForVMSDisplay(5, "OTHERS"));
			assertEquals("OBJECT", cf.getTypeForVMSDisplay(5, ""));
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
	}

	public void testsetEndPointOfAlertZone() {
		Config cf = null;
		TEMEvent temEvent1 = null, temEvent2 = null, temEvent3 = null;
		// TODO

		// try {
		// cf = new Config();
		// // Roadblock on Open Expressway's main Carriageway,
		// temEvent1 = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
		// 1234, 123, 456, 0, 0, "Somewhere", 2, "11111112121", 0, 1615, (long) 1715, (float) 20.0,
		// (long) 1700, 123456, 1);
		//
		// // Obstacle on Open Expressway's main Carriageway,
		// temEvent2 = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 16.0, 5432,
		// 1234, 123, 456, 0, 0, "Somewhere", 2, "11111112121", 0, 1615, (long) 1715, (float) 20.0,
		// (long) 1700, 123456, 1);
		//
		// cf.setEndPointOfAlertZone(new TEMEventDetail(temEvent1), new TEMEventDetail(temEvent2));
		// assertEquals((float) 15.0, cf.getEndPointOfAlertZone(), 0.01);
		//
		// // Obstacle on Open Expressway's main Carriageway, direction 1
		// temEvent3 = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 11.0, 5432,
		// 1234, 123, 456, 0, 0, "Somewhere", 2, "11111112121", 0, 1615, (long) 1715, (float) 20.0,
		// (long) 1700, 123456, 1);
		// cf.setAlertZoneLength((float) 1.0);
		// cf.setEndPointOfAlertZone(new TEMEventDetail(temEvent3));
		// assertEquals((float) 11.0, cf.getEndPointOfAlertZone(), 0.01);
		//
		// // Obstacle on Open Expressway's main Carriageway, direction 2
		// temEvent3 = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 2, "KPE", (float) 12.0, (float) 11.0, 5432,
		// 1234, 123, 456, 0, 0, "Somewhere", 2, "11111112121", 0, 1615, (long) 1715, (float) 20.0,
		// (long) 1700, 123456, 1);
		// cf.setEndPointOfAlertZone(new TEMEventDetail(temEvent3));
		// assertEquals((float) 11.0, cf.getEndPointOfAlertZone(), 0.01);
		//
		// Vector eventVtr = new Vector();
		// eventVtr.addElement(new TEMEventDetail(temEvent1));
		// eventVtr.addElement(new TEMEventDetail(temEvent2));
		// cf.setEndPointOfAlertZone(eventVtr);
		// assertEquals((float) 15.0, cf.getEndPointOfAlertZone(), 0.01);
		//
		// eventVtr = new Vector();
		// eventVtr.addElement(new TEMEventDetail(temEvent3));
		// cf.setEndPointOfAlertZone(eventVtr);
		// assertEquals((float) 11.0, cf.getEndPointOfAlertZone(), 0.01);
		//
		// } catch (final Exception e) {
		//
		// fail("Exception caught:" + e.getMessage());
		// }
	}

	public void testsetFinalAlertZoneLength() {
		Config cf = null;
		TEMEvent temEvent = null;
		// TODO

		// try {
		// cf = new Config();
		//
		// // Roadblock on Open Expressway's main Carriageway,
		// temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
		// 1234, 123, 456, 0, 0, "Somewhere", 2, "11111112121", 0, 1615, (long) 1715, (float) 20.0,
		// (long) 1700, 123456, 1);
		// cf.setFinalAlertZoneLength(new TEMEventDetail(temEvent));
		// assertEquals(1.0, cf.getAlertZoneLength(), 0.01);
		//
		// // Slow traffic on Open Expressway's main Carriageway,
		// temEvent = new TEMEvent(1234, 8, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
		// 1234, 123, 456, 0, 0, "Somewhere", 2, "11111112121", 0, 1615, (long) 1715, (float) 20.0,
		// (long) 1700, 123456, 1);
		// cf.setFinalAlertZoneLength(new TEMEventDetail(temEvent));
		// assertEquals(0.0, cf.getAlertZoneLength(), 0.01);
		// } catch (final Exception e) {
		//
		// fail("Exception caught:" + e.getMessage());
		// }
	}

	public void testgetEwayDir() {
		Config cf = null;
		try {
			cf = new Config();
			assertEquals("TUAS", cf.getEwayDir(1, "PIE"));
			assertEquals("CHANGI", cf.getEwayDir(2, "PIE"));
			assertEquals("SLE", cf.getEwayDir(1, "CTE"));
			assertEquals("AYE", cf.getEwayDir(2, "CTE"));
			assertEquals("SLE", cf.getEwayDir(1, "TUN"));
			assertEquals("AYE", cf.getEwayDir(2, "TUN"));
			assertEquals("TUAS", cf.getEwayDir(1, "AYE"));
			assertEquals("ECP", cf.getEwayDir(2, "AYE"));
			assertEquals("W'LANDS", cf.getEwayDir(1, "BKE"));
			assertEquals("PIE", cf.getEwayDir(2, "BKE"));
			assertEquals("AYE", cf.getEwayDir(1, "ECP"));
			assertEquals("CHANGI", cf.getEwayDir(2, "ECP"));
			assertEquals("PIE", cf.getEwayDir(1, "KJE"));
			assertEquals("BKE", cf.getEwayDir(2, "KJE"));
			assertEquals("BKE", cf.getEwayDir(1, "SLE"));
			assertEquals("CTE", cf.getEwayDir(2, "SLE"));
			assertEquals("SLE", cf.getEwayDir(1, "TPE"));
			assertEquals("PIE", cf.getEwayDir(2, "TPE"));
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
	}

	public void testgetLane() {
		Config cf = null;
		TEMEvent temEvent = null;
		try {
			cf = new Config();

			// Roadblock on Open Expressway's main Carriageway,
			temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
					1234, 123, 456, 0, 0, "Somewhere", 2, "11111111121", 0, 1615, (long) 1715, (float) 20.0,
					(long) 1700, 123456, 1, -1, 1);
			// Lane 2 from right to left in laneBlockage is not normal
			assertEquals(2, cf.getLane(temEvent));

			// Roadblock on Open Expressway's main Carriageway,
			temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
					1234, 123, 456, 0, 0, "Somewhere", 2, "11111112111", 0, 1615, (long) 1715, (float) 20.0,
					(long) 1700, 123456, 1, -1, 1);
			// Lane 4 from right to left in laneBlockage is not normal
			assertEquals(4, cf.getLane(temEvent));
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
	}

	public void testgetProblemLane() {
		Config cf = null;
		TEMEvent temEvent = null;
		try {
			cf = new Config();

			// Roadblock on Open Expressway's main Carriageway, lane 2, 4, 5 affected
			temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
					1234, 123, 456, 0, 0, "Somewhere", 2, "11111143121", 0, 1615, (long) 1715, (float) 20.0,
					(long) 1700, 123456, 1, -1, 1);
			final int[] probLane = cf.getProblemLane(temEvent);
			assertEquals(2, probLane[0]);
			assertEquals(4, probLane[1]);
			assertEquals(5, probLane[2]);

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}

	}

	public void testgetMergedIRLaneBlockageInfo() {
		Config cf = null;
		TEMEvent temEvent1 = null, temEvent2 = null;
		// TODO

		// try {
		// cf = new Config();
		// // Roadblock on Open Expressway's main Carriageway,
		// temEvent1 = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
		// 1234, 123, 456, 0, 0, "Somewhere", 2, "11111114429", 0, 1615, (long) 1715, (float) 20.0,
		// (long) 1700, 123456, 1);
		//
		// // Obstacle on Open Expressway's main Carriageway,
		// temEvent2 = new TEMEvent(1234, 5, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 16.0, 5432,
		// 1234, 123, 456, 0, 0, "Somewhere", 2, "11111112131", 0, 1615, (long) 1715, (float) 20.0,
		// (long) 1700, 123456, 1);
		// final char[] mergedLanes = cf.getMergedIRLaneBlockageInfo(new TEMEventDetail(temEvent1),
		// new TEMEventDetail(temEvent2));
		// // temEvent2 has more lanes -> problem lanes of temEvent2 shadow ones of temEvent1
		// assertEquals("11111112431", String.valueOf(mergedLanes));
		// } catch (final Exception e) {
		//
		// fail("Exception caught:" + e.getMessage());
		// }

	}

	public void testgetProblemLanesText() {
		Config cf = null;
		TEMEvent temEvent = null;
		try {
			cf = new Config();

			// Roadblock on Open Expressway's main Carriageway, lane 2, 4, 5 affected
			temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
					1234, 123, 456, 0, 0, "Somewhere", 2, "11111143121", 0, 1615, (long) 1715, (float) 20.0,
					(long) 1700, 123456, 1, -1, 1);
			int[] probLane = cf.getProblemLane(temEvent);
			String text = cf.getProblemLanesText(probLane);
			assertEquals("2 4 5", text);

			// Roadblock on Open Expressway's main Carriageway, lane 0, 2, 4, 5 affected
			temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "KPE", (float) 12.0, (float) 15.0, 5432,
					1234, 123, 456, 0, 0, "Somewhere", 2, "01111143121", 0, 1615, (long) 1715, (float) 20.0,
					(long) 1700, 123456, 1, -1, 1);
			probLane = cf.getProblemLane(temEvent);
			text = cf.getProblemLanesText(probLane);
			assertEquals("2 4 5&SH", text);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
	}

	public void testgetExitWithoutDirection() {
		try {
			final Config cf = new Config();
			assertEquals("Exit", cf.getExitWithoutDirection("Exit(1)"));
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
	}

	public void testgetEventType() {
		try {
			// IR_TYPE table: store all the possible incident types.
			// 0: Accident, 1: Road Works, 2: removed (demonstration), 3: Vehicle
			// Breakdown, 4: Weather,
			// 5: Obstacle, 6: removed (stray animal), 7: Road Block, 8: Slow
			// Traffic,
			// 9: Miscellaneous, 10: removed (undefined), 11: Diversion, 12: removed
			// (deviation),
			// 13: removed (convoy), 14: Unattended Vehicle.
			final Hashtable irTypeTable = new Hashtable();
			irTypeTable.put(new Integer(0), "Accident"); // NOPMD - JRules 4.5 requires this notation
			irTypeTable.put(new Integer(1), "Road Works"); // NOPMD - JRules 4.5 requires this notation
			irTypeTable.put(new Integer(2), "Removed (demonstration)"); // NOPMD - JRules 4.5 requires this notation
			irTypeTable.put(new Integer(3), "Vehicle Breakdown"); // NOPMD - JRules 4.5 requires this notation
			irTypeTable.put(new Integer(4), "Weather"); // NOPMD - JRules 4.5 requires this notation
			irTypeTable.put(new Integer(5), "Obstacle"); // NOPMD - JRules 4.5 requires this notation
			irTypeTable.put(new Integer(6), "Removed (stray animal)"); // NOPMD - JRules 4.5 requires this notation
			irTypeTable.put(new Integer(7), "Road Block"); // NOPMD - JRules 4.5 requires this notation
			irTypeTable.put(new Integer(8), "Slow Traffic"); // NOPMD - JRules 4.5 requires this notation
			irTypeTable.put(new Integer(9), "Miscellaneous"); // NOPMD - JRules 4.5 requires this notation
			irTypeTable.put(new Integer(10), "Removed (undefined)"); // NOPMD - JRules 4.5 requires this notation
			irTypeTable.put(new Integer(11), "Diversion"); // NOPMD - JRules 4.5 requires this notation
			irTypeTable.put(new Integer(12), "Removed (deviation)"); // NOPMD - JRules 4.5 requires this notation
			irTypeTable.put(new Integer(13), "Removed (convoy)"); // NOPMD - JRules 4.5 requires this notation
			irTypeTable.put(new Integer(14), "Unattended vehicle"); // NOPMD - JRules 4.5 requires this notation
			final Config cf = new Config();
			// cf.irTypeTable = irTypeTable;
			assertEquals("ACCIDENT", cf.getEventType(0));
			assertEquals(null, cf.getEventType(20));
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
	}

	public void testgetEventTypeDetail() {
		try {
			final Config cf = new Config();

			// Road work subtype mock table - from Config. getTypeForVMSDisplay()
			final Hashtable roadworkSubtypeTable = new Hashtable();
			roadworkSubtypeTable.put(new Integer(0), "LANE MARKING");
			roadworkSubtypeTable.put(new Integer(1), "MAINTENANCE WORK");
			roadworkSubtypeTable.put(new Integer(2), "OTHERS");
			roadworkSubtypeTable.put(new Integer(3), "REPAIR WORKS");
			roadworkSubtypeTable.put(new Integer(4), "");
			// cf.roadworkSubtypeTable = roadworkSubtypeTable;

			// Obstacle subtype mock table - from Config. getTypeForVMSDisplay()
			final Hashtable obstacleSubtypeTable = new Hashtable();
			obstacleSubtypeTable.put(new Integer(0), "OTHERS");
			obstacleSubtypeTable.put(new Integer(1), "");
			// cf.obstacleSubtypeTable = obstacleSubtypeTable;

			assertEquals("ROAD WORKS", cf.getEventTypeDetail(1, 0));
			assertEquals("WORKS", cf.getEventTypeDetail(1, 1));
			assertEquals("ROAD WORKS", cf.getEventTypeDetail(1, 2));
			assertEquals("WORKS", cf.getEventTypeDetail(1, 3));
			assertEquals("ROAD WORKS", cf.getEventTypeDetail(1, 4));
			assertEquals("OBJECT", cf.getEventTypeDetail(5, 0));
			assertEquals("OBJECT", cf.getEventTypeDetail(5, 1));
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
	}

	public void testgetTunnelLocInfoCode() {
		try {
			final Config cf = new Config();

			// Compare to Chinswee and KG tunnel -> refer to setUp()
			assertEquals(1, cf.getTunnelLocInfoCode((float) 15.0));
			assertEquals(2, cf.getTunnelLocInfoCode((float) 12.5));
			assertEquals(3, cf.getTunnelLocInfoCode((float) 11.0));
			assertEquals(4, cf.getTunnelLocInfoCode((float) 9.0));
			assertEquals(5, cf.getTunnelLocInfoCode((float) 7.0));
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
	}

	public void testgetTunLocInfoArray() {
		try {
			final Config cf = new Config();
			String[] locInfo;
			cf.setExitB("BRADDELL");
			cf.setExitD("JLN BAHAGIA");
			locInfo = cf.getTunLocInfoArray(0, (float) 15.0, 1);
			assertEquals("AFT", locInfo[0]);
			assertEquals("JLN BAHAGIA", locInfo[1]);
			locInfo = cf.getTunLocInfoArray(0, (float) 12.5, 1);
			assertEquals("IN", locInfo[0]);
			assertEquals("KG JAVA TUNNEL", locInfo[1]);
			locInfo = cf.getTunLocInfoArray(0, (float) 11.0, 1);
			assertEquals("AFT", locInfo[0]);
			assertEquals("CHIN SWEE TUNNEL", locInfo[1]);
			locInfo = cf.getTunLocInfoArray(0, (float) 9.0, 1);
			assertEquals("IN", locInfo[0]);
			assertEquals("CHIN SWEE TUNNEL", locInfo[1]);
			locInfo = cf.getTunLocInfoArray(0, (float) 7.0, 1);
			assertEquals("AFT", locInfo[0]);
			assertEquals("JLN BAHAGIA", locInfo[1]);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
	}

	public void testisTMD() {
		try {
			final Config cf = new Config();
			assertEquals(1, cf.isTMD("antmd_vs55"));
			assertEquals(0, cf.isTMD("antmd_vs90"));
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
	}

	public void testisInTunnelRange() {
		Config cf = null;
		TEMEvent temEvent = null;
		try {
			cf = new Config();

			// Roadblock on Open Expressway's main Carriageway
			temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "CTE", (float) 12.0, (float) 10.0, 5432,
					1234, 123, 456, 0, 0, "Somewhere", 2, "11111143121", 0, 1615, (long) 1715, (float) 20.0,
					(long) 1700, 123456, 1, -1, 1);
			assertEquals(1, cf.isInTunnelRange(temEvent));

			// Roadblock on Open Expressway's main Carriageway
			// Roadblock on Open Expressway's main Carriageway
			temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "KPE", (float) 17.0, (float) 15.0, 5432,
					1234, 123, 456, 0, 0, "Somewhere", 2, "11111143121", 0, 1615, (long) 1715, (float) 20.0,
					(long) 1700, 123456, 1, -1, 1);
			assertEquals(0, cf.isInTunnelRange(temEvent));

			temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "CTE", (float) 12.0, (float) 10.0, 5432,
					1234, 123, 456, 0, 0, "Somewhere", 2, "11111143121", 0, 1615, (long) 1715, (float) 10.0,
					(long) 1700, 123456, 1, -1, 1);
			assertEquals(1, cf.isInTunnelRange(temEvent));
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
	}

	public void testisTunnelIR() {
		Config cf = null;
		TEMEvent temEvent = null;
		// TODO

		// try {
		// cf = new Config();
		//
		// // Roadblock on Open Expressway's main Carriageway
		// temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "CTE", (float) 12.0, (float) 10.0, 5432,
		// 1234, 123, 456, 0, 0, "Somewhere", 2, "11111143121", 0, 1615, (long) 1715, (float) 20.0,
		// (long) 1700, 123456, 1);
		// assertTrue(Config.isTunnelIR(new TEMEventDetail(temEvent)));
		//
		// // Roadblock on Open Expressway's main Carriageway
		// // Roadblock on Open Expressway's main Carriageway
		// temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "KPE", (float) 17.0, (float) 15.0, 5432,
		// 1234, 123, 456, 0, 0, "Somewhere", 2, "11111143121", 0, 1615, (long) 1715, (float) 20.0,
		// (long) 1700, 123456, 1);
		// assertFalse(Config.isTunnelIR(new TEMEventDetail(temEvent)));
		//
		// temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "CTE", (float) 12.0, (float) 10.0, 5432,
		// 1234, 123, 456, 0, 0, "Somewhere", 2, "11111143121", 0, 1615, (long) 1715, (float) 10.0,
		// (long) 1700, 123456, 1);
		// assertTrue(Config.isTunnelIR(new TEMEventDetail(temEvent)));
		// } catch (final Exception e) {
		//
		// fail("Exception caught:" + e.getMessage());
		// }
	}

	public void testisWithinAtAftRange() {
		try {
			final Config cf = new Config();
			assertTrue(cf.isWithinAtAftRange((float) 15.0, (float) 13.0, 1, 2, 3));
			assertTrue(cf.isWithinAtAftRange((float) 16.0, (float) 13.0, 2, 2, 3));
			assertFalse(cf.isWithinAtAftRange((float) 17.0, (float) 13.0, 1, 2, 3));
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
	}

	public void testgetTunnelEventLocation() {
		Config cf = null;
		TEMEvent temEvent = null;
		try {
			cf = new Config();

			// Roadblock on Open Expressway's main Carriageway
			temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "CTE", (float) 12.0, (float) 15.0, 5432,
					1234, 123, 456, 0, 0, "Somewhere", 2, "11111143121", 0, 1615, (long) 1715, (float) 20.0,
					(long) 1700, 123456, 1, -1, 1);
			assertEquals(1, cf.getTunnelEventLocation(temEvent));

			// Roadblock on Open Expressway's main Carriageway
			temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "CTE", (float) 12.0, (float) 12.5, 5432,
					1234, 123, 456, 0, 0, "Somewhere", 2, "11111143121", 0, 1615, (long) 1715, (float) 20.0,
					(long) 1700, 123456, 1, -1, 1);
			assertEquals(2, cf.getTunnelEventLocation(temEvent));

			// Roadblock on Open Expressway's main Carriageway
			temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "CTE", (float) 12.0, (float) 11.0, 5432,
					1234, 123, 456, 0, 0, "Somewhere", 2, "11111143121", 0, 1615, (long) 1715, (float) 20.0,
					(long) 1700, 123456, 1, -1, 1);
			assertEquals(3, cf.getTunnelEventLocation(temEvent));

			// Roadblock on Open Expressway's main Carriageway
			temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "CTE", (float) 12.0, (float) 9.5, 5432, 1234,
					123, 456, 0, 0, "Somewhere", 2, "11111143121", 0, 1615, (long) 1715, (float) 20.0, (long) 1700,
					123456, 1, -1, 1);
			assertEquals(4, cf.getTunnelEventLocation(temEvent));

			// Roadblock on Open Expressway's main Carriageway
			temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "CTE", (float) 12.0, (float) 7.5, 5432, 1234,
					123, 456, 0, 0, "Somewhere", 2, "11111143121", 0, 1615, (long) 1715, (float) 20.0, (long) 1700,
					123456, 1, -1, 1);
			assertEquals(5, cf.getTunnelEventLocation(temEvent));
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
	}

	public void testisSameTMDGroup() {
		try {
			assertEquals(1, Config.isSameTMDGroup("antmd_vs25", "antmd_vs30"));
			assertEquals(1, Config.isSameTMDGroup("antmd_vs55", "antmd_vs50"));
			assertEquals(1, Config.isSameTMDGroup("antmd_vs10", "antmd_vs15"));
			assertEquals(0, Config.isSameTMDGroup("antmd_vs25", "antmd_vs55"));
			assertEquals(0, Config.isSameTMDGroup("antmd_vs55", "antmd_vs10"));
			assertEquals(0, Config.isSameTMDGroup("antmd_vs10", "antmd_vs35"));
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
	}

	public void testgetLockStatus() {
		try {
			final Config cf = new Config();
			cf.setLockStatus(1234, 3);
			cf.setLockStatus(2345, 2);
			assertEquals(3, cf.getLockStatus(1234));
			assertEquals(2, cf.getLockStatus(2345));
			assertEquals(0, cf.getLockStatus(3456));
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
	}

	public void testgetAdjustSPValueAftChange() {
		try {
			final Config cf = new Config();
			assertEquals(8, cf.getAdjustSPValueAftChange(5, 4, 8));
			assertEquals(5, cf.getAdjustSPValueAftChange(8, -4, 5));
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
	}

	public void testgetAdjustChangedSPValue() {
		try {
			final Config cf = new Config();
			assertEquals(3, cf.getAdjustChangedSPValue(5, 4, 8));
			assertEquals(3, cf.getAdjustChangedSPValue(8, -4, 5));
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
	}

	public void testgetAdjustCLValue() {
		try {
			final Config cf = new Config();
			assertEquals(8, cf.getAdjustCLValue(5, (float) 4.0, 8));
			assertEquals(7, cf.getAdjustCLValue(5, (float) 0.4, 8));
			assertEquals(5, cf.getAdjustCLValue(8, (float) -4.0, 5));
			assertEquals(6, cf.getAdjustCLValue(8, (float) -0.2, 5));
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
	}

	public void testsetMainEwayTEMEvent() {
		Config cf = null;
		TEMEvent temEvent = null;
		try {
			cf = new Config();

			// Roadblock on Open Expressway's main Carriageway
			temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "CTE", (float) 12.0, (float) 15.0, 5432,
					1234, 123, 456, 0, 0, "Somewhere", 2, "11111143121", 0, 1615, (long) 1715, (float) 0.0,
					(long) 1700, 123456, 1, -1, 1);
			cf.setMainEwayTEMEvent(temEvent);
			assertEquals((float) 15, temEvent.getEwayCongtEndPointKm(), 0.01);
			assertEquals((float) 0.0, cf.getQueueOnMainEway(), 0.01);
			temEvent = cf.getMainEwayTEMEvent();
			assertEquals((float) 15, temEvent.getEwayCongtEndPointKm(), 0.01);
			assertEquals((float) 0.0, cf.getQueueOnMainEway(), 0.01);

			// Roadblock on Open Expressway's main Carriageway
			temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "CTE", (float) 12.0, (float) 15.0, 5432,
					1234, 123, 456, 0, 0, "Somewhere", 2, "11111143121", 1, 1615, (long) 1715, (float) 20.0,
					(long) 1700, 123456, 1, -1, 1);
			cf.setMainEwayTEMEvent(temEvent);
			assertEquals((float) 5.0, cf.getQueueOnMainEway(), 0.01);

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
	}

	public void testsetQueue() {
		try {
			final Config cf = new Config();
			cf.setQueue(1, (float) 15.0, (float) 12.0);
			assertEquals((float) 3.0, cf.getQueue(), 0.01);
			cf.setQueue(2, (float) 12.0, (float) 15.0);
			assertEquals((float) 3.0, cf.getQueue(), 0.01);

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
	}

	public void testisTunnelGISRange() {
		TEMEvent temEvent = null;
		// TODO
		// try {
		// final Config cf = new Config();
		// temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "CTE", (float) 12.0, (float) 15.0, 5432,
		// 1234, 123, 456, 0, 0, "Somewhere", 2, "11111143121", 0, 1615, (long) 1715, (float) 0.0,
		// (long) 1700, 123456, 1);
		// // Down point not in tunnel range
		// assertEquals(0, cf.isTunnelGISRange(new TEMEventDetail(temEvent)));
		//
		// temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 2, "CTE", (float) 12.0, (float) 8.0, 5432, 1234,
		// 123, 456, 0, 0, "Somewhere", 2, "11111143121", 0, 1615, (long) 1715, (float) 0.0, (long) 1700,
		// 123456, 1);
		// // Down point in tunnel range
		// assertEquals(1, cf.isTunnelGISRange(new TEMEventDetail(temEvent)));
		//
		// assertEquals(1, cf.isTunnelGISRange((float) 7.0));
		// assertEquals(0, cf.isTunnelGISRange((float) 13.0));
		// } catch (final Exception e) {
		//
		// fail("Exception caught:" + e.getMessage());
		// }

	}

	public void testSetGet() {
		try {
			final Config cf = new Config();
			cf.setQueue((float) 5.0);
			assertEquals((float) 5.0, cf.getQueue(), 0.01);
			cf.setAlertZoneLength((float) 2.0);
			assertEquals((float) 2.0, cf.getAlertZoneLength(), 0.01);
			cf.setAlertZoneLengthExit((float) 2.0);
			assertEquals((float) 2.0, cf.getAlertZoneLengthExit(), 0.01);
			cf.setCount(5, 2, 4, 3);
			assertEquals(5, cf.getTIDCount());
			assertEquals(2, cf.getExitCount());
			assertEquals(4, cf.getAdjTIDCount());
			assertEquals(3, cf.getAdjExitCount());
			cf.setMassiveJamLength((float) 10.0);
			assertEquals((float) 10.0, cf.getMassiveJamLength(), 0.01);
			cf.setLastObjectRefPoint((float) 7.0);
			assertEquals((float) 7.0, cf.getLastObjectRefPoint(), 0.01);
			cf.setDnDistOfAt((float) 5.0);
			assertEquals((float) 5.0, cf.getDnDistOfAt(), 0.01);
			cf.setUpDistOfAt((float) 8.0);
			assertEquals((float) 8.0, cf.getUpDistOfAt(), 0.01);
			cf.setExitA("Exit A");
			assertEquals("Exit A", cf.getExitA());
			cf.setExitB("Exit B");
			assertEquals("Exit B", cf.getExitB());
			cf.setExitD("Exit D");
			assertEquals("Exit D", cf.getExitD());
			cf.setExitARef((float) 5.0);
			assertEquals((float) 5.0, cf.getExitARef(), 0.01);
			Config.setExitD1("Exit D1");
			assertEquals("Exit D1", cf.getExitD1());
			cf.setDeltaCycleLength((float) 0.01);
			assertEquals((float) 0.01, cf.getDeltaCycleLength(), 0.001);
			cf.setDeltaSPValue(1);
			assertEquals(1, cf.getDeltaSPValue());
			cf.setDeltaSPValueNonCI(2);
			assertEquals(2, cf.getDeltaSPValueNonCI());
			cf.setMinSPforStretchPhase(5);
			assertEquals(5, cf.getMinSPforStretchPhase());
			cf.setMinSPforOtherPhases(4);
			assertEquals(4, cf.getMinSPforOtherPhases());
			cf.setClLimMax(20);
			assertEquals(20, cf.getClLimMax());
			cf.setClLimMin(10);
			assertEquals(10, cf.getClLimMin());
			cf.setSpLimMax(20);
			assertEquals(20, cf.getSpLimMax());
			final TEMEvent temEvent = new TEMEvent(1234, 7, (long) 1600, (long) 1700, 1, "CTE", (float) 12.0,
					(float) 15.0, 5432, 1234, 123, 456, 0, 0, "Somewhere", 2, "11111143121", 0, 1615, (long) 1715,
					(float) 0.0, (long) 1700, 123456, 1, -1, 1);

			// TODO
			// cf.setDnStreamIR(new TEMEventDetail(temEvent));
			cf.setNumOfLane(6);
			assertEquals(6, cf.getNumOfLane());
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			fail("Exception caught:" + e.getMessage());
		}
	}

}
