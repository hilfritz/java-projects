import itransport.oim.oie.Configs;
import itransport.oim.oie.DB_SystemSettings;
import itransport.oim.oie.GlobalVars;
import junit.framework.TestCase;

import org.junit.After;
import org.junit.Before;


public class TestSystemSettings  extends TestCase {
	@Before
	public void setUp() throws Exception {
		super.setUp();
		Configs.loadProperties("E:/Projects/RP147/ea_oi/Steria/oiengine.properties");
		GlobalVars.initDBPools();
	}

	@After
	public void tearDown() throws Exception {
	}
	
	public void testSystemSettings()
	{
		DB_SystemSettings.init();
	}
	
	public void testLoadBySystem()
	{
		DB_SystemSettings.loadBySystem("EA");
	}
	
	public void testUpdateSystemSettings()
	{
		DB_SystemSettings.setSystemSettings("SYS_PGS_OCCUPANCY", "10");
	}
}
