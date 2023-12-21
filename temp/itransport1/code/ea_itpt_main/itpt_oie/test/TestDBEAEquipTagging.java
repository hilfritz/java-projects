import itransport.oim.oie.Configs;
import itransport.oim.oie.DB_EA_Equip_Tagging;
import itransport.oim.oie.GlobalVars;
import junit.framework.TestCase;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;


public class TestDBEAEquipTagging  extends TestCase {

	@Before
	public void setUp() throws Exception {
		super.setUp();
		Configs.loadProperties("E:/Projects/RP147/ea_oi/Steria/oiengine.properties");
		GlobalVars.initDBPools();
	}

	@After
	public void tearDown() throws Exception {
	}

	@Test
	public void test_save() {
		try {
			DB_EA_Equip_Tagging._save("user_id", "RVMS_501001", "2","123", false);
			DB_EA_Equip_Tagging._save("user_id", "RVMS_501001", "2","123", true);
		} catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}

}
