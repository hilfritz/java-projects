package itransport.oim.oie.corba.server;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.PortableServer.POA;

import itransport.oim.je1.corba.JEYE_OIE_Interface;
import itransport.oim.je1.corba.JEYE_OIE_InterfaceHelper;
import itransport.oim.je1.corba.JEYE_OIE_InterfacePOA;
import itransport.oim.oie.corba.client.CorbaClientDEM;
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
 * Description: Wrapper class of jeye_oi CORBA server
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */

public class CorbaServerJEye extends JEYE_OIE_InterfacePOA {
	private static Logger log = Logger.getLogger(CorbaServerJEye.class);

	/**
	 * Call this function to initialize CORBA server for JEye
	 * 
	 * @throws Exception
	 * @return boolean
	 */
	public static boolean init() throws Exception {
		POA my_poa = GlobalVars.getRootPOA();
		CorbaServerJEye servant = new CorbaServerJEye();

		byte[] ap_id = my_poa.activate_object(servant);
		JEYE_OIE_Interface ap = JEYE_OIE_InterfaceHelper.narrow(my_poa.id_to_reference(ap_id));

		// get naming context
		NamingContextExt rootContext = GlobalVars.getNamingContext();

		// start----for faster speed, we bind object in one step
		String fullName = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
				+ Configs.getJEyesI_OIInterfaceName();

		NameComponent[] ns_name = rootContext.to_name(fullName);
		GlobalVars.bindObject(rootContext, ns_name, ap);
		// end -----for faster speed, we bind object in one step

		// //resolve project context
		// String name1 = Configs.getProjectContextName();
		// NamingContext context1 = GlobalVars.bindContext(rootContext, name1);
		//
		// //resolve module context
		// String name2 = Configs.getOIContextName();
		// NamingContext context2 = GlobalVars.bindContext(context1, name2);
		//
		// //then we bind our interface
		// String interfaceName = Configs.getJEyesI_OIInterfaceName();
		// NameComponent[] ns_name = {
		// new NameComponent(interfaceName, "")};
		// context2.rebind(ns_name, ap);

		// activate servant
		my_poa.the_POAManager().activate();
		return true;
	}

	@Override
	public boolean JE1O_Traffic_Measure(itransport.JE1TrafficMeasure[] TrafficMeasureSequence) {
		log.info("JE1O_Traffic_Measure(), JE1TrafficMeasure Len=" + TrafficMeasureSequence.length);

		// jeye only works in platform mode
		if (GlobalVars.isPlatformMode()) {
			return CorbaClientDEM.OD_JE1_Traffic_Measure(TrafficMeasureSequence);
		} else {
			return false;
		}
	}

	@Override
	public boolean JE1O_Ping(boolean flag) {
		log.info("JE1O_Ping(), Flag=" + flag);

		long time = System.currentTimeMillis() + Configs.getJEye1TimeOut() * 1000L;

		SystemTimeoutHandling.msgReceived(System_ID.JEYE1_INTERFACE, time);
		SystemStatusHandling.JEye1InterfaceLinkup();

		if (flag) {
			SystemStatusHandling.JEye1Linkup();
		} else {
			SystemStatusHandling.JEye1LinkDown();
		}
		return false;
	}

}
