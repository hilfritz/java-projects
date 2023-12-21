package itransport.oim.oie.tests.corba;

import itransport.oim.oie.Configs;
import itransport.oim.oie.GlobalVars;
import itransport.oim.oie.corba.SYSAW_OI_Interface;
import itransport.oim.oie.corba.SYSAW_OI_InterfaceHelper;
import itransport.oim.oie.corba.SystemSetting;
import itransport.oim.oie.corba.SystemSettingListHolder;
import itransport.utils.tests.AbstractCorbaTest;

import org.omg.CosNaming.NameComponent;

public class Test_CorbaServerSYSAW extends AbstractCorbaTest {

	private SYSAW_OI_Interface intf = null;

	@Override
	public void setUp() throws Exception {
		super.setUp();

		// Get IW client
		String fullname = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
				+ Configs.getSYSAW_OIInterfaceName();
		NameComponent[] ns_fullname = context.to_name(fullname);

		org.omg.CORBA.Object obj = context.resolve(ns_fullname);

		intf = SYSAW_OI_InterfaceHelper.narrow(obj);
	}

	@Override
	public void tearDown() throws Exception {
	}

	public void test_SYSAW_OI_SystemSettings_EA() {
		SystemSettingListHolder settings = new SystemSettingListHolder();
		settings.value = new SystemSetting[6];

		settings.value[0] = new SystemSetting("SYS_FREQ_RAW_TRAFFIC_DATA", "", 0);
		settings.value[1] = new SystemSetting("SYS_FREQ_AVG_TRAFFIC_DATA", "", 0);
		settings.value[2] = new SystemSetting("SYS_FREQ_LANE_LOS", "", 0);
		settings.value[3] = new SystemSetting("SYS_FREQ_EA_TRAVEL_TIME", "", 0);
		settings.value[4] = new SystemSetting("SYS_FREQ_ADJUSTED_SPEED", "", 0);
		settings.value[5] = new SystemSetting("SYS_PGS_OCCUPANCY", "", 0);

		assertEquals(GlobalVars.RETURN_SUCCESS, intf.SYSAW_OI_SystemSettings_Get("EA", settings));
		for (SystemSetting s : settings.value) {
			assertEquals(GlobalVars.RETURN_SUCCESS, s.result);
			assertNotNull(s.settingValue);
		}

		assertEquals(GlobalVars.RETURN_SUCCESS, intf.SYSAW_OI_SystemSettings_Set("EA", settings));
	}

	public void test_SYSAW_OI_SystemSettings_EA_KO() {
		SystemSettingListHolder settings = new SystemSettingListHolder();
		settings.value = new SystemSetting[7];

		settings.value[0] = new SystemSetting("SYS_FREQ_RAW_TRAFFIC_DATA", "", 0);
		settings.value[1] = new SystemSetting("SYS_FREQ_AVG_TRAFFIC_DATA", "", 0);
		settings.value[2] = new SystemSetting("SYS_FREQ_LANE_LOS", "", 0);
		settings.value[3] = new SystemSetting("SYS_FREQ_EA_TRAVEL_TIME", "", 0);
		settings.value[4] = new SystemSetting("SYS_FREQ_ADJUSTED_SPEED", "", 0);
		settings.value[5] = new SystemSetting("SYS_PGS_OCCUPANCY", "", 0);
		settings.value[6] = new SystemSetting("NOT_A_VALID_PARAMETER", "", 0);

		assertEquals(GlobalVars.RETURN_FAILED, intf.SYSAW_OI_SystemSettings_Get("EA", settings));
		for (SystemSetting s : settings.value) {
			if (s.settingName.equals("NOT_A_VALID_PARAMETER")) {
				assertEquals(GlobalVars.RETURN_FAILED, s.result);
				assertTrue(s.settingValue.isEmpty());
			} else {
				assertEquals(GlobalVars.RETURN_SUCCESS, s.result);
				assertTrue(!s.settingValue.isEmpty());
			}
		}

		settings.value[6].settingValue = "value";
		assertEquals(GlobalVars.RETURN_FAILED, intf.SYSAW_OI_SystemSettings_Set("EA", settings));
		for (SystemSetting s : settings.value) {
			if (s.settingName.equals("NOT_A_VALID_PARAMETER")) {
				assertEquals(GlobalVars.RETURN_FAILED, s.result);
			} else {
				assertEquals(GlobalVars.RETURN_SUCCESS, s.result);
			}
		}

	}

	public void test_SYSAW_OI_SystemSettings_ST() {
		SystemSettingListHolder settings = new SystemSettingListHolder();
		settings.value = new SystemSetting[4];

		settings.value[0] = new SystemSetting("AAAA", "", 0);
		settings.value[1] = new SystemSetting("BBB", "", 0);
		settings.value[2] = new SystemSetting("CC", "", 0);
		settings.value[3] = new SystemSetting("D", "", 0);

		assertEquals(GlobalVars.RETURN_SUCCESS, intf.SYSAW_OI_SystemSettings_Get("ST", settings));
		for (SystemSetting s : settings.value) {
			assertEquals(GlobalVars.RETURN_SUCCESS, s.result);
			assertNotNull(s.settingValue);
		}

		assertEquals(GlobalVars.RETURN_SUCCESS, intf.SYSAW_OI_SystemSettings_Set("ST", settings));
	}

	public void test_SYSAW_OI_SystemSettings_ST_KO() {
		SystemSettingListHolder settings = new SystemSettingListHolder();
		settings.value = new SystemSetting[5];

		settings.value[0] = new SystemSetting("AAAA", "", 0);
		settings.value[1] = new SystemSetting("NOT_A_VALID_PARAMETER", "", 0);
		settings.value[2] = new SystemSetting("BBB", "", 0);
		settings.value[3] = new SystemSetting("CC", "", 0);
		settings.value[4] = new SystemSetting("D", "", 0);

		assertEquals(GlobalVars.RETURN_FAILED, intf.SYSAW_OI_SystemSettings_Get("ST", settings));
		for (SystemSetting s : settings.value) {
			if (s.settingName.equals("NOT_A_VALID_PARAMETER")) {
				assertEquals(GlobalVars.RETURN_FAILED, s.result);
				assertTrue(s.settingValue.isEmpty());
			} else {
				assertEquals(GlobalVars.RETURN_SUCCESS, s.result);
				assertTrue(!s.settingValue.isEmpty());
			}
		}

		settings.value[4].settingValue = "value";
		assertEquals(GlobalVars.RETURN_FAILED, intf.SYSAW_OI_SystemSettings_Set("ST", settings));
		for (SystemSetting s : settings.value) {
			if (s.settingName.equals("NOT_A_VALID_PARAMETER")) {
				assertEquals(GlobalVars.RETURN_FAILED, s.result);
			} else {
				assertEquals(GlobalVars.RETURN_SUCCESS, s.result);
			}
		}

	}

}
