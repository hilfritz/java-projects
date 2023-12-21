import itransport.oim.oie.Configs;
import itransport.oim.oie.EAC_ROAD_CONFIG;
import itransport.oim.oie.GlobalVars;
import itransport.oim.oie.JEye_GIS_Mapping;
import junit.framework.TestCase;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;


public class TestJeyes extends TestCase{

	@Before
	public void setUp() throws Exception {
		super.setUp();
		Configs.loadProperties("E:/Projects/RP147/ea_oi/Steria/oiengine.properties");
		GlobalVars.initDBPools();
		EAC_ROAD_CONFIG.init();
	}

	@After
	public void tearDown() throws Exception {
	}

	@Test
	public void testInit() {
		JEye_GIS_Mapping.init();
		System.out.println("SIZE="+JEye_GIS_Mapping.getMapSize());
	}

}
