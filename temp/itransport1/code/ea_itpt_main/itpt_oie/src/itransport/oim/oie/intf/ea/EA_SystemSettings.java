package itransport.oim.oie.intf.ea;

import org.apache.log4j.Logger;
import org.omg.CORBA.StringHolder;

import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.db.ope.DB_SystemSettings;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemSettings;

public class EA_SystemSettings {
	private static Logger log = Logger.getLogger(EA_SystemSettings.class);

	public static void sendSystemSettingsToEA() {
		SystemSettings[] list = DB_SystemSettings.loadBySystem(DB_SystemSettings.SYTEM_ID_EA);
		log.debug("list size =" + list.length);

		for (int i = 0; i < list.length; i++) {
			SystemSettings setting = list[i];
			int ret = CorbaClientEA.OI_EA_SystemSettings_Set(setting.paramName, setting.paramValue);

			if (ret != GlobalVars.RETURN_FAILED) {
				log.error("EA_SystemSettings.sendSystemSettingsToEA Settings paramName=" + setting.paramName
						+ ", paramValue=" + setting.paramValue + ", return failure.");
			}
		}
	}

	public static String getSystemSettingsFromEA(String paramName) {
		StringHolder holder = new StringHolder();
		int ret = CorbaClientEA.OI_EA_SystemSettings_Get(paramName, holder);

		if (ret != GlobalVars.RETURN_FAILED) {
			log.error("EA_SystemSettings.sendSystemSettingsToEA.getSystemSettingsFromEA" + ", Settings paramName="
					+ paramName + ", paramValue=" + holder.value + ", return failure.");
		}

		return holder.value;
	}
}
