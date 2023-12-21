
import itransport.oim.oie.Configs;
import itransport.oim.oie.EquipmentHandling;
import itransport.oim.oie.GlobalVars;
import junit.framework.TestCase;

import org.junit.After;
import org.junit.Before;


public class TestLinkRecovery  extends TestCase{

	@Before
	public void setUp() throws Exception {
		super.setUp();
		Configs.loadProperties("E:/Projects/RP147/ea_oi/Steria/oiengine.properties");
		GlobalVars.initDBPools();
	}

	@After
	public void tearDown() throws Exception {
	}

	public void testPGSLKStatusHandling1() {
		
		
		itransportEA.EquipStatusData data = new itransportEA.EquipStatusData();
		data.equipID = "PGSLK_02";
		data.statusCode = "pgsLinkStat";
		data.statusValue = 2;
		data.equipType = "PGSLK";
		data.detTime = System.currentTimeMillis();
		
		EquipmentHandling.checkEASystemStatus(data);
		
		
		
		data = new itransportEA.EquipStatusData();
		data.equipID = "PGSLK_01";
		data.statusCode = "pgsLinkStat";
		data.statusValue = 2;
		data.equipType = "PGSLK";
		data.detTime = System.currentTimeMillis();
		
		data = new itransportEA.EquipStatusData();
		data.equipID = "PGSLK_01";
		data.statusCode = "ccsswStat";
		data.statusValue = 0;
		data.equipType = "CCSSW";
		data.detTime = System.currentTimeMillis();
		
		EquipmentHandling.checkEASystemStatus(data);
		
		
		
		
	
	}
	
public void testPGSLKStatusHandling2() {
		
		
		itransportEA.EquipStatusData 
		data = new itransportEA.EquipStatusData();
		data.equipID = "CCSSW_01";
		data.statusCode = "ccsswStat";
		data.statusValue = 2;
		data.equipType = "CCSSW";
		data.detTime = System.currentTimeMillis();
		
		EquipmentHandling.checkEASystemStatus(data);
		
		data = new itransportEA.EquipStatusData();
		data.equipID = "PGSLK_02";
		data.statusCode = "pgsLinkStat";
		data.statusValue = 2;
		data.equipType = "PGSLK";
		data.detTime = System.currentTimeMillis();
		EquipmentHandling.checkEASystemStatus(data);
		
		data = new itransportEA.EquipStatusData();
		data.equipID = "CCSSW_01";
		data.statusCode = "ccsswStat";
		data.statusValue = 0;
		data.equipType = "CCSSW";
		data.detTime = System.currentTimeMillis();
		
		EquipmentHandling.checkEASystemStatus(data);
		

	}
}
