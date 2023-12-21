package itransport.oim.oie.corba.server;

import java.sql.SQLException;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.PortableServer.POA;

import itransport.TCSTrafficMeasure;
import itransport.Tech_Alarm_TCS;
import itransport.oim.oie.corba.TCS_OI_Interface;
import itransport.oim.oie.corba.TCS_OI_InterfaceHelper;
import itransport.oim.oie.corba.TCS_OI_InterfacePOA;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.db.his.DB_His_Tech_Alarm;
import itransport.oim.oie.db.his.DB_His_Traffic_Measure;
import itransport.oim.oie.db.ope.DB_LinkID_TcsEquip;
import itransport.oim.oie.intf.tcs.TCS_Alarm_Item;
import itransport.oim.oie.intf.tcs.TcsHandling;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.util.sys.SystemTimeoutHandling;
import itransport.oim.oie.util.sys.System_ID;

public class CorbaServerTCS extends TCS_OI_InterfacePOA {
	private static Logger log = Logger.getLogger(CorbaServerTCS.class);

	public static boolean init() throws Exception {
		POA my_poa = GlobalVars.getRootPOA();

		CorbaServerTCS servant = new CorbaServerTCS();

		byte[] ap_id = my_poa.activate_object(servant);
		TCS_OI_Interface ap = TCS_OI_InterfaceHelper.narrow(my_poa.id_to_reference(ap_id));

		// get naming context
		NamingContextExt rootContext = GlobalVars.getNamingContext();

		String fullName = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
				+ Configs.getTCS_OIInterfaceName();

		NameComponent[] ns_name = rootContext.to_name(fullName);
		GlobalVars.bindObject(rootContext, ns_name, ap);

		// activate servant
		my_poa.the_POAManager().activate();
		return true;
	}

	@Override
	public int TCO_Ping() {
		log.info("TCO_Ping()");

		long time = System.currentTimeMillis() + Configs.getTCSTimeOut() * 1000L;

		SystemTimeoutHandling.msgReceived(System_ID.TCS_INTERFACE, time);

		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int TCO_TCS_Link_Up() {
		log.info("TCO_TCS_Link_Up()");
		SystemStatusHandling.TCS_Linkup();
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int TCO_TCS_Link_Down() {
		log.info("TCO_TCS_Link_Down()");
		SystemStatusHandling.TCS_Linkdown();
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int TCO_Hist_Traffic_Measure(TCSTrafficMeasure[] trafficMeasures) {
		log.info("TCO_Hist_Traffic_Measure() Start, Data Len=" + trafficMeasures.length);

		populateLinkId(trafficMeasures);

		try {
			DB_His_Traffic_Measure.saveBatch(trafficMeasures);
		} catch (Exception e) {
			log.error(e);
		}

		log.info("TCO_Hist_Traffic_Measure() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int TCO_Traffic_Measure(TCSTrafficMeasure[] trafficMeasures) {
		log.info("TCO_Traffic_Measure() Start, Data Len=" + trafficMeasures.length);

		populateLinkId(trafficMeasures);

		try {
			DB_His_Traffic_Measure.saveBatch(trafficMeasures);
		} catch (Exception e) {
			log.error(e);
		}

		int ret = sendTrafficMeasureToDEM(trafficMeasures);

		log.info("TCO_Traffic_Measure() End");
		return ret;
	}

	@Override
	public int TCO_Tech_Alarm(Tech_Alarm_TCS[] alarms) {
		log.info("TCO_Tech_Alarm() Start, length=" + alarms.length);

		for (Tech_Alarm_TCS alarm : alarms) {
			TCS_Alarm_Item item = new TCS_Alarm_Item(alarm);

			try {
				if (item.isOpen()) {
					TcsHandling.techAlarmOpen(item);
				} else {
					TcsHandling.techAlarmClose(item);

					try {
						DB_His_Tech_Alarm.save(alarm);
					} catch (SQLException e) {
						log.error("Error while saving historical TCS Tech Alarm", e);
					}

				}
			} catch (Exception ex) {
				log.error("Error processing alarm ID=" + item.getID(), ex);
			}
		}

		log.info("TCO_Tech_Alarm() End, length=" + alarms.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int sendTrafficMeasureToDEM(TCSTrafficMeasure[] trafficMeasures) {

		if (CorbaClientDEM.OD_TCS_Traffic_Measure(trafficMeasures)) {
			return GlobalVars.RETURN_SUCCESS;
		} else {
			return GlobalVars.RETURN_FAILED;
		}
	}

	private static void populateLinkId(TCSTrafficMeasure[] trafficMeasures) {
		for (TCSTrafficMeasure tcsTrafficMeasure : trafficMeasures) {
			tcsTrafficMeasure.linkId = DB_LinkID_TcsEquip.getLinkID(tcsTrafficMeasure.equipID, tcsTrafficMeasure.dir);
		}
	}

}
