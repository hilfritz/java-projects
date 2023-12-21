


import itransport.oim.oie.Configs;
import itransport.oim.oie.DB_EAC_Sys_Health_Mapping;
import itransport.oim.oie.DB_Health_Status;
import itransport.oim.oie.GlobalVars;
import itransport.oim.oie.System_ID;

import java.util.HashMap;

import junit.framework.TestCase;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class TestEASystemStatus extends TestCase{

	@Before
	public void setUp() throws Exception {
		super.setUp();
		Configs.loadProperties("E:/Projects/RP147/ea_oi/Steria/oiengine_development.properties");
		GlobalVars.initDBPools();
		DB_EAC_Sys_Health_Mapping.init();
	}

	@After
	public void tearDown() throws Exception {
	}

	@Test
	public void test_EASubSystem()
	{
		 String[] ea_ids = System_ID.getEASubsystemIDs();
			try {
				
				HashMap map = DB_Health_Status.getEASubsystemStatus();
				for (int i = 0; i < ea_ids.length; i++) {
					System.out.println("System ID="+ea_ids[i]);
							
					String status = (String) map.get(ea_ids[i]);
					if(status!=null)
						System.out.println("status="+Integer.parseInt((String) map.get(ea_ids[i])));
					else {
						System.out.println("status is null");
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
	}
}
