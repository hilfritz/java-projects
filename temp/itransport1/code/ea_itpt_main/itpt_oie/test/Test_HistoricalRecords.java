
import itransport.Tech_Alarm_EA;
import itransport.oim.oie.Configs;
import itransport.oim.oie.DB_His_Tech_Alarm;
import itransport.oim.oie.GlobalVars;
import itransport.oim.oie.UserProfile;
import junit.framework.TestCase;


public class Test_HistoricalRecords  extends TestCase{


	public void setUp() throws Exception {
		super.setUp();
		Configs.loadProperties("E:/Projects/RP147/ea_oi/Steria/oiengine.properties");
		GlobalVars.initDBPools();
	}


	public void tearDown() throws Exception {
	}

	public void testEATechnicalAlarm() {
		try {
			Tech_Alarm_EA alarm = new Tech_Alarm_EA();
			alarm.alarmID = "12345";
			alarm.zoneId = 1;
			alarm.equipID  = "AAA";
			alarm.detTime = System.currentTimeMillis();
			alarm.ackDate  = System.currentTimeMillis();
			alarm.clearDate = System.currentTimeMillis();
			alarm.userId = "TEST";
			alarm.alarmCode = 1;
			alarm.report_time = System.currentTimeMillis();
			alarm.work_order_priority = 3;
			alarm.reported_failure_class = "VMS1";
			alarm.remarks = "REMARKS";
			//alarm.failureClass = "VMS1";
			UserProfile user_profile = null;

			DB_His_Tech_Alarm.save(alarm, user_profile);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
