package itransport.oim.oie.corba.server;

import org.apache.log4j.Logger;
import org.omg.CORBA.StringHolder;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.PortableServer.POA;

import itransport.oim.oie.corba.SYSAW_OI_Interface;
import itransport.oim.oie.corba.SYSAW_OI_InterfaceHelper;
import itransport.oim.oie.corba.SYSAW_OI_InterfacePOA;
import itransport.oim.oie.corba.SystemSetting;
import itransport.oim.oie.corba.SystemSettingListHolder;
import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.System_ID;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Wrapper class of sysaw_oi CORBA server
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011
 * </p>
 * <p>
 * Company: STERIA
 * </p>
 */

public class CorbaServerSYSAW extends SYSAW_OI_InterfacePOA {

	private static Logger log = Logger.getLogger(CorbaServerSYSAW.class);

	public static boolean init() throws Exception {
		POA my_poa = GlobalVars.getRootPOA();
		CorbaServerSYSAW servant = new CorbaServerSYSAW();

		byte[] ap_id = my_poa.activate_object(servant);
		SYSAW_OI_Interface ap = SYSAW_OI_InterfaceHelper.narrow(my_poa.id_to_reference(ap_id));

		// get naming context
		NamingContextExt rootContext = GlobalVars.getNamingContext();

		String fullName = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
				+ Configs.getSYSAW_OIInterfaceName();

		NameComponent[] ns_name = rootContext.to_name(fullName);
		GlobalVars.bindObject(rootContext, ns_name, ap);

		// activate servant
		my_poa.the_POAManager().activate();
		return true;
	}

	@Override
	public int SYSAW_OI_SystemSettings_Get(String systemName, SystemSettingListHolder settings) {
		log.info("SYSAW_OI_SystemSettings_Get(" + systemName + ", " + settings + ")");
		int result = GlobalVars.RETURN_SUCCESS;

		if (System_ID.EA.equalsIgnoreCase(systemName)) {

			StringHolder val = new StringHolder();
			for (SystemSetting setting : settings.value) {
				int ret = CorbaClientEA.OI_EA_SystemSettings_Get(setting.settingName, val);
				if (ret == GlobalVars.RETURN_SUCCESS) {
					setting.result = GlobalVars.RETURN_SUCCESS;
					setting.settingValue = val.value;
				} else {
					setting.result = GlobalVars.RETURN_FAILED;
					result = GlobalVars.RETURN_FAILED;
				}
			}

		} else if (System_ID.ST.equalsIgnoreCase(systemName)) {

			StringHolder val = new StringHolder();
			for (SystemSetting setting : settings.value) {
				int ret = CorbaClientST.OS_SystemSettings_Get(setting.settingName, val);
				if (ret == GlobalVars.RETURN_SUCCESS) {
					setting.result = GlobalVars.RETURN_SUCCESS;
					setting.settingValue = val.value;
				} else {
					setting.result = GlobalVars.RETURN_FAILED;
					result = GlobalVars.RETURN_FAILED;
				}
			}

		} else {
			log.info("Error " + systemName + " is invalid!!!");
			return GlobalVars.RETURN_FAILED;
		}
		log.info("SYSAW_OI_SystemSettings_Get(), ret=" + result);

		return result;
	}

	@Override
	public int SYSAW_OI_SystemSettings_Set(String systemName, SystemSettingListHolder settings) {

		log.info("SYSAW_OI_SystemSettings_Set(" + systemName + ", " + settings + ")");
		int result = GlobalVars.RETURN_SUCCESS;

		if (System_ID.EA.equalsIgnoreCase(systemName)) {

			for (SystemSetting setting : settings.value) {
				int ret = CorbaClientEA.OI_EA_SystemSettings_Set(setting.settingName, setting.settingValue);
				if (ret == GlobalVars.RETURN_SUCCESS) {
					setting.result = GlobalVars.RETURN_SUCCESS;
				} else {
					setting.result = GlobalVars.RETURN_FAILED;
					result = GlobalVars.RETURN_FAILED;
				}
			}

		} else if (System_ID.ST.equalsIgnoreCase(systemName)) {

			for (SystemSetting setting : settings.value) {
				int ret = CorbaClientST.OS_SystemSettings_Set(setting.settingName, setting.settingValue);
				if (ret == GlobalVars.RETURN_SUCCESS) {
					setting.result = GlobalVars.RETURN_SUCCESS;
				} else {
					setting.result = GlobalVars.RETURN_FAILED;
					result = GlobalVars.RETURN_FAILED;
				}
			}

		} else {
			log.info("Error " + systemName + " is invalid!!!");
			return GlobalVars.RETURN_FAILED;
		}
		log.info("SYSAW_OI_SystemSettings_Set(), ret=" + result);
		return result;
	}

	@Override
	public int SYSAW_OIE_CORBA_Status_Check() {
		return GlobalVars.RETURN_SUCCESS;
	}

}
