package itransport.oim.oie.corba.server;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.PortableServer.POA;

import itransport.TS_Alarm;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.intf.trafficscan.TrafficScanHandling;
import itransport.oim.oie.intf.trafficscan.TrafficScan_Alarm_Item;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.util.sys.SystemTimeoutHandling;
import itransport.oim.oie.util.sys.System_ID;
import itransport.oim.ts.corba.TS_OIE_Interface;
import itransport.oim.ts.corba.TS_OIE_InterfaceHelper;
import itransport.oim.ts.corba.TS_OIE_InterfacePOA;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Wrapper class of trafficscan_oi CORBA server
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
 * @version 1.1, 01 Aug 2005
 */

public class CorbaServerTrafficScan extends TS_OIE_InterfacePOA {

	private static Logger log = Logger.getLogger(CorbaServerTrafficScan.class);

	/**
	 * Call this function to initialize CORBA server for TrafficScan
	 * 
	 * @throws Exception
	 * @return boolean
	 */
	public static boolean init() throws Exception {
		POA my_poa = GlobalVars.getRootPOA();
		CorbaServerTrafficScan servant = new CorbaServerTrafficScan();

		byte[] ap_id = my_poa.activate_object(servant);
		TS_OIE_Interface ap = TS_OIE_InterfaceHelper.narrow(my_poa.id_to_reference(ap_id));

		// get naming context
		NamingContextExt rootContext = GlobalVars.getNamingContext();

		String fullName = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
				+ Configs.getTrafficScan_OIInterfaceName();

		NameComponent[] ns_name = rootContext.to_name(fullName);
		GlobalVars.bindObject(rootContext, ns_name, ap);

		// activate servant
		my_poa.the_POAManager().activate();
		return true;
	}

	@Override
	public boolean TSO_Traffic_Measure(itransport.TSTrafficMeasure[] seq) {
		// traffic scan only works for platform mode
		if (GlobalVars.isPlatformMode()) {
			log.info("TSO_Traffic_Measure() Start, TSTrafficMeasure Len=" + seq.length);

			// for (int i = 0; i < seq.length; i++) { //todo remove after test
			// log.debug("TSTrafficMeasure[" + i + "]=" + seq[i].toString());
			// }
			boolean ret = CorbaClientDEM.OD_TrafficScan_Traffic_Measure(seq);
			log.info("TSO_Traffic_Measure() End");
			return ret;
		} else {
			log.info("TSO_Traffic_Measure() Only Available On Platform Mode");
			return true;
		}
	}

	public boolean TSO_Ping(boolean flag) {// old traffic scan, true: ts on;
											// false: ts off
		log.info("TSO_Ping() Start, Flag=" + flag);

		int timeout = Configs.getTrafficScanTimeOut();
		if (timeout == -1) {
			timeout = Configs.getTrafficScanTimeOut();
		}
		long time = System.currentTimeMillis() + timeout * 1000L;

		SystemTimeoutHandling.msgReceived(System_ID.TRAFFIC_SCAN_INTERFACE, time);

		// todo, to remove (for new traffic scan, the linkdown/up is sent by an
		// alarm, so the flag is no more used)
		if (flag)
			SystemStatusHandling.TrafficScan_Linkup();
		else
			SystemStatusHandling.TrafficScan_Linkdown();

		log.info("TSO_Ping() End");
		return true;
	}

	@Override
	public boolean TSO_Ping() {// new traffic scan, no flag
		log.info("TSO_Ping() Start");

		long time = System.currentTimeMillis() + Configs.getTrafficScanTimeOut() * 1000L;

		SystemTimeoutHandling.msgReceived(System_ID.TRAFFIC_SCAN_INTERFACE, time);

		log.info("TSO_Ping() End");
		return true;
	}

	/**
	 * TSO_Current_Alarm
	 * 
	 * @param alarm TS_Alarm
	 * @return boolean
	 */
	@Override
	public boolean TSO_Current_Alarm(TS_Alarm data) {
		log.info("TSO_Current_Alarm() Start, data=" + data.toString());
		TrafficScan_Alarm_Item item = new TrafficScan_Alarm_Item(data);
		if (item.isLinkFailure()) {
			if (item.isOpen())
				TrafficScanHandling.linkAlarmOpen(item);// TS linkdown
			else
				TrafficScanHandling.linkAlarmClose(item);// TS linkup
		} else if (item.isNoDatatFailure()) {
			if (item.isOpen())//
				TrafficScanHandling.noDataAlarmOpen(item);// TS No Data
			else
				TrafficScanHandling.noDataAlarmClose(item);// TS No Data Close
															// (Have Data)
		} else {
			if (item.isOpen())
				TrafficScanHandling.faultAlarmOpen(item);// TS Fault Open
			else
				TrafficScanHandling.faultAlarmClose(item);// TS Fault Close
		}
		log.info("TSO_Current_Alarm() End");
		return true;
	}

	/**
	 * TSO_Current_Alarm_Array
	 * 
	 * @param TSAlarmSequence TS_Alarm[]
	 * @return boolean
	 */
	@Override
	public boolean TSO_Current_Alarm_Array(TS_Alarm[] data) {
		log.info("TSO_Current_Alarm_Array() Start, Len=" + data.length);
		for (int i = 0; i < data.length; i++) {
			try {
				TSO_Current_Alarm(data[i]);
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
			}
		}
		log.info("TSO_Current_Alarm_Array() End");
		return true;
	}
}
