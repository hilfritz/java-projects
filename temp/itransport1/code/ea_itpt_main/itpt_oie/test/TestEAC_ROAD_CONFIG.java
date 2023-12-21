

import itransport.oim.oie.Configs;
import itransport.oim.oie.EAC_ROAD_CONFIG;
import itransport.oim.oie.GlobalVars;
import junit.framework.TestCase;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class TestEAC_ROAD_CONFIG  extends TestCase {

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
	public void testGetCorridorId() {
		
		//wrong road name
		assertEquals(-1, EAC_ROAD_CONFIG.getCorridorId("BUKIT TIMAH ROAD2", (short)1, (float)8));
		//wrong direction
		
		assertEquals(-1, EAC_ROAD_CONFIG.getCorridorId("BUKIT TIMAH ROAD", (short)2, (float)8));
		//wrong km mark
		assertEquals(-1, EAC_ROAD_CONFIG.getCorridorId("BUKIT TIMAH ROAD", (short)2, (float)90));

		//Possitive results
		assertEquals(50, EAC_ROAD_CONFIG.getCorridorId("BUKIT TIMAH ROAD", (short)1, (float)8));
		//another record
		assertEquals(50,EAC_ROAD_CONFIG.getCorridorId("BUKIT TIMAH ROAD", (short)1, (float)1.58));
		//another direction
		assertEquals(50,EAC_ROAD_CONFIG.getCorridorId("BUKIT TIMAH ROAD", (short)2, (float)0.5));
		
		
	}

	@Test
	public void testInit() {
		
		int length = EAC_ROAD_CONFIG.getListSize();
		assertEquals(length, 20);
	}

}
