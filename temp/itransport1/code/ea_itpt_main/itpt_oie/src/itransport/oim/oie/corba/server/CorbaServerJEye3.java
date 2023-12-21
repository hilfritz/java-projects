package itransport.oim.oie.corba.server;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.PortableServer.POA;

import itransport.Tech_Alarm_JEYE;
import itransport.Tech_Alarm_JEYE_SeqHolder;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.alarm.tech.Tech_Alarm_JEye_Item;
import itransport.oim.oie.corba.JEye3_OI_Interface;
import itransport.oim.oie.corba.JEye3_OI_InterfaceHelper;
import itransport.oim.oie.corba.JEye3_OI_InterfacePOA;
import itransport.oim.oie.intf.kpe.KPEEqtHandling;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.util.sys.SystemTimeoutHandling;
import itransport.oim.oie.util.sys.System_ID;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Wrapper class of jeye3_oi CORBA server
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003-2005
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, Oct. 3, 2005
 */

public class CorbaServerJEye3 extends JEye3_OI_InterfacePOA {
	private static Logger log = Logger.getLogger(CorbaServerJEye3.class);

	/**
	 * Call this function to initialize CORBA server for JEye3
	 * 
	 * @throws Exception
	 * @return boolean
	 */
	public static boolean init() throws Exception {
		POA my_poa = GlobalVars.getRootPOA();
		CorbaServerJEye3 servant = new CorbaServerJEye3();

		byte[] ap_id = my_poa.activate_object(servant);
		JEye3_OI_Interface ap = JEye3_OI_InterfaceHelper.narrow(my_poa.id_to_reference(ap_id));

		// get naming context
		NamingContextExt rootContext = GlobalVars.getNamingContext();

		String fullName = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
				+ Configs.getJEye3_OIInterfaceName();

		NameComponent[] ns_name = rootContext.to_name(fullName);
		GlobalVars.bindObject(rootContext, ns_name, ap);

		// activate servant
		my_poa.the_POAManager().activate();
		return true;
	}

	/**
	 * J3O_AlarmClear
	 * 
	 * @param fault Tech_Alarm_JEYE
	 * @return int
	 */
	@Override
	public int J3O_AlarmClear(Tech_Alarm_JEYE fault) {
		log.info("J3O_AlarmClear() Start, fault.alarm_id=" + fault.alarm_id);
		Tech_Alarm_JEye_Item item = new Tech_Alarm_JEye_Item(fault);
		TechAlarmHandling.handleClearanceFromJEye(item);
		KPEEqtHandling.JEye_AlarmClose(fault);
		log.info("J3O_AlarmClear() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * J3O_AlarmNew
	 * 
	 * @param fault Tech_Alarm_JEYE
	 * @return int
	 */
	@Override
	public int J3O_AlarmNew(Tech_Alarm_JEYE fault) {
		log.info("J3O_AlarmNew() Start, fault.alarm_id=" + fault.alarm_id);
		Tech_Alarm_JEye_Item item = new Tech_Alarm_JEye_Item(fault);

		TechAlarmHandling.handleNew(item);
		KPEEqtHandling.JEye_AlarmOpen(fault);
		log.info("J3O_AlarmNew() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * J3O_GetCurrentJeyeAlarms
	 * 
	 * @param faultSeq Tech_Alarm_JEYE_SeqHolder
	 * @return int
	 */
	@Override
	public int J3O_GetCurrentJeyeAlarms(Tech_Alarm_JEYE_SeqHolder faultSeq) {
		log.info("J3O_GetCurrentJeyeAlarms() Start");
		faultSeq.value = TechAlarmHandling.getAllJEysAlarms();
		log.info("J3O_GetCurrentJeyeAlarms() End, faultSeq.length=" + faultSeq.value.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	// /**
	// * J3O_JeyeLinkDown
	// *
	// * @return int
	// */
	// public int J3O_JeyeLinkDown() {
	// log.info("J3O_JeyeLinkDown()");
	// SystemStatusHandling.JEye3Linkdown();
	// return GlobalVars.RETURN_SUCCESS;
	// }

	// /**
	// * J3O_JeyeLinkUp
	// *
	// * @return int
	// */
	// public int J3O_JeyeLinkUp() {
	// log.info("J3O_JeyeLinkUp()");
	// SystemStatusHandling.JEye3Linkup();
	// return GlobalVars.RETURN_SUCCESS;
	// }

	/**
	 * J3O_Ping, status==0-->jeye linkup, ==1-->jeye linkdown
	 * 
	 * @return int
	 */
	@Override
	public int J3O_Ping(int status) {
		log.info("J3O_Ping(), Status=" + status);

		if (status == 0)
			SystemStatusHandling.JEye3Linkup();
		else
			SystemStatusHandling.JEye3Linkdown();
		// else system status unkown

		long time = System.currentTimeMillis() + Configs.getJEye3TimeOut() * 1000L;

		SystemTimeoutHandling.msgReceived(System_ID.JEYE3_INTERFACE, time);
		return GlobalVars.RETURN_SUCCESS;
	}
}
