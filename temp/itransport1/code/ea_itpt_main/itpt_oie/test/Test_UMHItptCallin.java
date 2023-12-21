
import itransport.ItptEqtInfoStruct;
import itransport.Tech_Alarm_Itpt;
import itransport.oim.oie.Configs;
import itransport.oim.oie.CorbaServerIW;
import itransport.oim.oie.DB_ItptEquipment;
import itransport.oim.oie.EquipmentHandling;
import itransport.oim.oie.GlobalVars;
import junit.framework.TestCase;



public class Test_UMHItptCallin extends TestCase{

	public void setUp() throws Exception {
		super.setUp();
		Configs.loadProperties("E:/Projects/RP147/ea_oi/Steria/oiengine.properties");
		GlobalVars.initDBPools();
		DB_ItptEquipment.init();
	}

	public void tearDown() throws Exception {
	}

	public void testGetItptEquipmentList() {
		
		ItptEqtInfoStruct[] list = EquipmentHandling.getItptEqtList("ITE");
		assertEquals(list.length, 12);
		list = EquipmentHandling.getItptEqtList("ita");
		assertEquals(list.length, 8);
		list = EquipmentHandling.getItptEqtList("ITD");
		assertEquals(list.length, 3);
		
		 
		for(ItptEqtInfoStruct item: list)
		{
			System.out.println(item);
		}
		
		
	}

	public void testCreateItptCallinAlarm()
	{
		
		CorbaServerIW iw = new CorbaServerIW();
		Tech_Alarm_Itpt alarm = new Tech_Alarm_Itpt();
		alarm.alarmID="CI_ITPT_fallback";
		alarm.equipID = "fallback";
		alarm.caller_name = "test";
		alarm.detTime = System.currentTimeMillis();
		alarm.caller_time = System.currentTimeMillis();
		alarm.alarmCode = "TIM";
		alarm.failureClass = "ita";
		alarm.status = "ACK";
		alarm.caller_Origin = 101;
		
		iw.CO_UMH_CallinAlarm_New_Itpt("Mindy",
				 alarm,false);
	}
	

	public void testSendItptCallinAlarm()
	{
		
		CorbaServerIW iw = new CorbaServerIW();
		Tech_Alarm_Itpt alarm = new Tech_Alarm_Itpt();
		alarm.alarmID="CI_ITPT_opedb";
		alarm.equipID = "opedb";
		alarm.caller_name = "test";
		alarm.detTime = System.currentTimeMillis();
		alarm.caller_time = System.currentTimeMillis();
		alarm.alarmCode = "DBS";
		alarm.failureClass = "ita";
		alarm.status = "ACK";
		alarm.caller_Origin = 101;
		
		iw.CO_UMH_CallinAlarm_New_Itpt("Mindy",
				 alarm,true);
	}

}
