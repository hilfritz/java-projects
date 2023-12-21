import itransport.oim.oie.Configs;
import itransport.oim.oie.DB_EAEquipment;
import itransport.oim.oie.EquipmentHandling;
import itransport.oim.oie.GlobalVars;
import itransportEA.EquipStatusData;
import junit.framework.TestCase;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;


public class TestEquipmentStatusUpdate extends TestCase {

	@Before
	public void setUp() throws Exception {
		super.setUp();
		Configs.loadProperties("E:/Projects/RP147/ea_oi/Steria/oiengine.properties");
		GlobalVars.initDBPools();
		DB_EAEquipment.init();
	}

	@After
	public void tearDown() throws Exception {
	}

	@Test
	public void testProcessEqtStatus_EAEquipStatusDataArray() {
		
		EquipStatusData[] dataList = new EquipStatusData[2];
		dataList[0] = new EquipStatusData();
		dataList[0].detTime = System.currentTimeMillis();
		dataList[0].equipID = "DCAM_506004";
		dataList[0].statusCode = "status";
		dataList[0].statusValue = 0;
		dataList[0].equipType = "DCAM";
		
		dataList[1] = new EquipStatusData();
		dataList[1].detTime = System.currentTimeMillis();
		dataList[1].equipID = "RVMS_501010";
		dataList[1].statusCode = "status";
		dataList[1].statusValue = 0;
		dataList[1].equipType = "RVMS";
		
		EquipmentHandling.processEqtStatus_EA(dataList);
	}

}
