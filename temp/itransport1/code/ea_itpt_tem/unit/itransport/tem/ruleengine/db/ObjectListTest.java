package itransport.tem.ruleengine.db;

import junit.framework.TestCase;

import ilog.rules.dbms.IlrDbDataSource;
import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.Config;
import itransport.tem.ruleengine.TEMEventDetail;
import itransport.tem.utils.TEMPpty;

public class ObjectListTest extends TestCase {

	protected void setUp() throws Exception {
		super.setUp();
	}

	public void testsetAffectedEqtMainEA() {
		TEMPpty temPpty = new TEMPpty("./data/tem.properties");

		IlrDbDataSource dtSrc = new DbSource().getDbSource();
		try {
			TEMEventDetail event = new TEMEventDetail();
			event.setIRID(1);
			event.setDir(1);
			event.setLaneBlockage("19999999222");
			event.setUpPointKm(15);
			event.setDnPointKm(15);
			event.setType(0);
			event.setLocCode(3);
			event.setLocType(3);
			event.setRoadName("EAC_0");

			// with congestion
			// event.setEwayCongtEndPointKm((float) 13.4);
			event.setCongtStatus(0);

			ObjectList objList = new ObjectList();

			objList.setAffectedEqtMainEA(event);
			System.out.println("Affected TID: " + objList.getAffectedTIDList());
			System.out.println("Affected AVMS: " + objList.getAffectedAVMS());
			System.out.println("Affected FMS: " + objList.getAffectedFMSList());



			Config conf = new Config();

			// String[] v = conf.messageParagraphing("RVMS", event, "Multi-veh Acc at,West Coast Hwy",
			// "Massive jam aft,Sentosa G'way,Drive with care");
			//
			// String v = conf.messageParagraphing("RVMS", event, "Multi-veh Acc at,West Coast Hwy",
			// "Some jam message taht goes 2nd line and 3rd line", "Some advisory msg");

			String[] v = conf.messageParagraphing("RVMS", "Heavy Traffic at,U Bt Timah Rd,popop", "", "", "");

			// String[] v = conf.messageParagraphing("RVMS", event, "West Coast Hwy (BN Vista) Closed",
			// "Massive Jam aft,Cantonment Lk", "Drive with care");

			// String[] v = conf.messageParagraphing("RVMS", event,
			// "Multi-veh acc at, U.BT Timah Rd/Choa Chu Kang Rd Junction", "Massive jam aft,Dairy Farm Rd");
			System.out.println(v[0] + "|" + v[1]);

		} catch (TEMException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// }
		// public void testsetAffectedEqtEAConnectingRoad() {
		// TEMPpty temPpty = new TEMPpty("./data/tem.properties");
		//
		// IlrDbDataSource dtSrc = new DbSource().getDbSource();
		// try {
		// TEMEventDetail event = new TEMEventDetail();
		// event.setIRID(1);
		// event.setDir(1);
		// event.setLaneBlockage("19999999211");
		// event.setUpPointKm(0.7f);
		// event.setDnPointKm(0.7f);
		// event.setType(5);
		// event.setLocCode(2);
		// event.setLocType(3);
		// event.setRoadName("Stevens Road");
		//
		// // with congestion
		// // event.setEwayCongtEndPointKm((float) 13.4);
		// event.setCongtStatus(0);
		//
		// ObjectList objList = new ObjectList();
		//
		// objList.setAffectedEqtEACnLr(event);
		// System.out.println("Affected TID: " + objList.getAffectedTIDList());
		// System.out.println("Affected AVMS: " + objList.getAffectedAVMS());
		//
		// } catch (TEMException e) {
		// // TODO Auto-generated catch block
		// e.printStackTrace();
		// }
		//
		// }

		// public void testsetAffectedEqtEASlipRoad() {
		// TEMPpty temPpty = new TEMPpty("./data/tem.properties");
		//
		// IlrDbDataSource dtSrc = new DbSource().getDbSource();
		// try {
		// TEMEventDetail event = new TEMEventDetail();
		// event.setIRID(1);
		// event.setDir(1);
		// event.setLaneBlockage("19999999211");
		// event.setUpPointKm(10.3f);
		// event.setDnPointKm(10.3f);
		// event.setType(0);
		// event.setLocCode(3);
		// event.setLocType(3);
		// event.setRoadName("Upper Bukit Timah Road");
		// event.setEaId("EAC_0");
		// event.setLocDetail("srexi_001");
		//
		// // with congestion
		// event.setEwayCongtEndPointKm((float) 6);
		// event.setCongtStatus(1);
		//
		// ObjectList objList = new ObjectList();
		//
		// objList.setAffectedEqtEASlipRoad(event);
		// System.out.println("Affected TID: " + objList.getAffectedTIDList());
		// System.out.println("Affected AVMS: " + objList.getAffectedAVMS());
		//
		// } catch (TEMException e) {
		// // TODO Auto-generated catch block
		// e.printStackTrace();
		// }
		//
		// }

		// public void testhasAlternativeExit() {
		// TEMPpty temPpty = new TEMPpty("./data/tem.properties");
		// try {
		// TEMEventDetail event = new TEMEventDetail();
		// event.setIRID(1);
		// event.setDir(1);
		// event.setEaId("EAC_0");
		// event.setLaneBlockage("19999999211");
		// event.setUpPointKm(0.7f);
		// event.setDnPointKm(0.7f);
		// event.setType(5);
		// event.setLocCode(1);
		// event.setLocType(3);
		// event.setRoadName("Dairy Farm Road");
		//
		// // with congestion
		// // event.setEwayCongtEndPointKm((float) 13.4);
		// event.setCongtStatus(0);
		//
		// ObjectList objList = new ObjectList();
		// boolean o = objList.hasAlternativeExit(event, "amvms_v2102");
		//
		// System.out.println(o);
		//
		// } catch (TEMException e) {
		// // TODO Auto-generated catch block
		// e.printStackTrace();
		// }
		//
		// }
	}
}
