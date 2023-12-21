package itransport.oim.intf.tcs.corba;

import itransport.TCSTrafficMeasure;
import itransport.Tech_Alarm_TCS;
import itransport.oim.intf.tcs.util.Configs;
import itransport.oim.intf.tcs.util.GlobalVars;
import itransport.oim.oie.corba.TCS_OI_Interface;
import itransport.oim.oie.corba.TCS_OI_InterfaceHelper;

import java.util.Properties;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;

public class CorbaClientOI {
	private static Logger log = Logger.getLogger(CorbaClientOI.class);

	private static boolean _ready;
	private static TCS_OI_Interface tcs_oi_intf = null;

	public static void init() {
		Properties p = System.getProperties();
		p.put("ORBInitRef", Configs.getORBInitRef());
		p.put("vbroker.orb.enableBiDir", "both");// server|both|none
		System.setProperties(p);

		try {
			NamingContextExt context = GlobalVars.getNamingContext();

			String fullname = Configs.getProjectContextName() + "/"
					+ Configs.getOIContextName() + "/"
					+ Configs.getTCSOIInterfaceName();

			NameComponent[] ns_fullname = context.to_name(fullname);

			org.omg.CORBA.Object obj = context.resolve(ns_fullname);
			tcs_oi_intf = TCS_OI_InterfaceHelper.narrow(obj);

			// actually call the server to see if it is really up
			tcs_oi_intf.TCO_Ping();

			_ready = true;
		} catch (Exception e) {
			_ready = false;
			log.error(e);
		}
	}

	public static boolean isReady() {
		return _ready;
	}

	public static int TCO_Ping() throws Exception {
		if (!_ready) {
			log.info("CorbaClientOI not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			log.info("CorbaClientOI.TCO_Ping");
			return tcs_oi_intf.TCO_Ping();
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static int TCO_TCS_Link_Down() throws Exception {
		if (!_ready) {
			log.info("CorbaClientOI not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			log.info("CorbaClientOI.TCO_TCS_Link_Down");
			return tcs_oi_intf.TCO_TCS_Link_Down();
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static int TCO_TCS_Link_Up() throws Exception {
		if (!_ready) {
			log.info("CorbaClientOI not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			log.info("CorbaClientOI.TCO_TCS_Link_Up");
			return tcs_oi_intf.TCO_TCS_Link_Up();
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static int TCO_Traffic_Measure(TCSTrafficMeasure[] trafficMeasures)
			throws Exception {
		if (!_ready) {
			log.info("CorbaClientOI not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			log.info("CorbaClientOI.TCO_Traffic_Measure: length="
					+ trafficMeasures.length);
			return tcs_oi_intf.TCO_Traffic_Measure(trafficMeasures);
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static int TCO_Hist_Traffic_Measure(
			TCSTrafficMeasure[] trafficMeasures) throws Exception {
		if (!_ready) {
			log.info("CorbaClientOI not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			log.info("CorbaClientOI.TCO_Hist_Traffic_Measure: length="
					+ trafficMeasures.length);
			return tcs_oi_intf.TCO_Hist_Traffic_Measure(trafficMeasures);
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public static int TCO_Tech_Alarm(Tech_Alarm_TCS[] alarms) throws Exception {
		if (!_ready) {
			log.info("CorbaClientOI not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			log.info("CorbaClientOI.TCO_Tech_Alarm: length=" + alarms.length);
			return tcs_oi_intf.TCO_Tech_Alarm(alarms);
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

}
