package itransport.oim.oie.corba.server;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.PortableServer.POA;

import itransport.Tech_Alarm_ERS;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.alarm.tech.Tech_Alarm_ERS_Item;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.ERS_OI_Interface;
import itransport.oim.oie.corba.ERS_OI_InterfaceHelper;
import itransport.oim.oie.corba.ERS_OI_InterfacePOA;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.equipment.EquipmentHandling;
import itransport.oim.oie.util.sys.SystemStatusHandling;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: STEE-InfoComm
 * </p>
 * 
 * @author H.B.
 * @version ver ERS
 */

public class CorbaServerERS extends ERS_OI_InterfacePOA {

	private static Logger log = Logger.getLogger(CorbaServerERS.class);

	/**
	 * Call this function to initialize CORBA server for ERS
	 * 
	 * @throws Exception
	 * @return boolean
	 */
	public static boolean init() throws Exception {
		POA my_poa = GlobalVars.getRootPOA();

		CorbaServerERS servant = new CorbaServerERS();

		byte[] ap_id = my_poa.activate_object(servant);
		ERS_OI_Interface ap = ERS_OI_InterfaceHelper.narrow(my_poa.id_to_reference(ap_id));

		// get naming context
		NamingContextExt rootContext = GlobalVars.getNamingContext();

		String fullName = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
				+ Configs.getERS_OIInterfaceName();

		NameComponent[] ns_name = rootContext.to_name(fullName);
		GlobalVars.bindObject(rootContext, ns_name, ap);

		// activate servant
		my_poa.the_POAManager().activate();
		return true;
	}

	@Override
	public int ERS_OI_Ping() {
		log.debug("ERS_OI_Ping()");
		// do nothing
		return GlobalVars.RETURN_SUCCESS;

	}

	@Override
	public int ERS_OI_Link_Status(boolean status) {
		log.debug("ERS_OI_Link_Status() Start, Status=" + status);

		if (status) {
			SystemStatusHandling.ERS_Linkup();
			log.info("ERS_OI_Link_Status(), Status=" + status);
		} else {
			SystemStatusHandling.ERS_Linkdown();
			log.warn("ERS_OI_Link_Status(), Status=" + status);
		}

		log.debug("ERS_OI_Link_Status() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int ERS_OI_Equip_Refresh(String sign_id) {
		log.info("ERS_OI_Equip_Refresh() Start, sign_id=" + sign_id);
		EquipmentHandling.ERS_Eqt_Refresh(sign_id);
		CorbaEventChannel.notifyERSEquip_Refresh(sign_id);
		log.info("ERS_OI_Equip_Refresh() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int ERS_OI_Alarm(Tech_Alarm_ERS alarm) {

		log.info("ERS_OI_Alarm() Start, alarm.alarm_id=" + alarm.alarm_id);
		Tech_Alarm_ERS_Item item = new Tech_Alarm_ERS_Item(alarm);

		if (alarm.status == Tech_Alarm_Base.STATUS_OPEN) {
			TechAlarmHandling.handleNew(item);
		}
		if (alarm.status == Tech_Alarm_Base.STATUS_CLOSED || alarm.clearDate != 0) {
			TechAlarmHandling.handleClearanceFromERS(item);
		}

		log.info("ERS_OI_Alarm() End");
		return GlobalVars.RETURN_SUCCESS;
	}

}
