package itransport.oim.oie.corba.server;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.PortableServer.POA;

import itransport.oim.erp.corba.ERP_OIE_Interface;
import itransport.oim.erp.corba.ERP_OIE_InterfaceHelper;
import itransport.oim.erp.corba.ERP_OIE_InterfacePOA;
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
 * Description: Wrapper class of erp_oi CORBA server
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

public class CorbaServerERP extends ERP_OIE_InterfacePOA {
	private static Logger log = Logger.getLogger(CorbaServerERP.class);

	/**
	 * Call this function to initialize CORBA server for ERP
	 * 
	 * @throws Exception
	 * @return boolean
	 */
	public static boolean init() throws Exception {
		POA my_poa = GlobalVars.getRootPOA();
		CorbaServerERP servant = new CorbaServerERP();

		byte[] ap_id = my_poa.activate_object(servant);
		ERP_OIE_Interface ap = ERP_OIE_InterfaceHelper.narrow(my_poa.id_to_reference(ap_id));

		// get naming context
		NamingContextExt rootContext = GlobalVars.getNamingContext();

		// start----for faster speed, we bind object in one step
		String fullName = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
				+ Configs.getERP_OIInterfaceName();

		NameComponent[] ns_name = rootContext.to_name(fullName);
		GlobalVars.bindObject(rootContext, ns_name, ap);
		// end -----for faster speed, we bind object in one step

		// activate servant
		my_poa.the_POAManager().activate();
		return true;
	}

	@Override
	public boolean ERPO_Traffic_Measure(itransport.ERPTrafficMeasure[] TrafficMeasureSequence) {
		log.info("ERPO_Traffic_Measure(), FTrafficMeasureSequence Len=" + TrafficMeasureSequence.length);
		if (GlobalVars.isPlatformMode()) {
			return CorbaClientDEM.OD_ERP_Traffic_Measure(TrafficMeasureSequence);
		} else {
			return false;
		}
	}

	@Override
	public boolean ERPO_Ping(boolean flag) {
		log.debug("ERPO_Ping(), Flag=" + flag);

		long time = System.currentTimeMillis() + Configs.getERPTimeOut() * 1000L;

		SystemTimeoutHandling.msgReceived(System_ID.ERP_INTERFACE, time);

		if (flag) {
			log.info("ERPO_Ping(), ERP link is UP");
			SystemTimeoutHandling.msgReceived(System_ID.ERP, time);
		} else {
			log.warn("ERPO_Ping(), ERP link is DOWN");
			SystemStatusHandling.ERPLinkDown();
		}
		return false;
	}

}
