package itransport.oim.oie.corba.client;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;

import itransport.oim.ersintf.corba.OI_ERS_Interface;
import itransport.oim.ersintf.corba.OI_ERS_InterfaceHelper;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.util.sys.System_ID;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: ver ERS - Corba Client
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

public class CorbaClientERS {
	private static OI_ERS_Interface _intf = null;
	private static boolean _ready = false;

	private static Logger log = Logger.getLogger(CorbaClientERS.class);

	public static boolean isReady() {
		return _ready;
	}

	public static void setReady(boolean ready) {
		_ready = ready;
	}

	public static boolean init() {
		log.debug("Init CorbaClientERS");
		String fullname = null;
		try {
			NamingContextExt context = GlobalVars.getNamingContext();

			// we can also resolve the name in one step:
			fullname = Configs.getProjectContextName() + "/" + Configs.getERSContextName() + "/"
					+ Configs.getOI_ERSInterfaceName();

			NameComponent[] ns_fullname = context.to_name(fullname);
			org.omg.CORBA.Object obj = context.resolve(ns_fullname);

			_intf = OI_ERS_InterfaceHelper.narrow(obj);
			_intf.OI_ERS_Ping();
			_ready = true;
			log.info("Init CorbaClientERS success:" + fullname);
		} catch (Exception e) {
			_ready = false;
			log.debug("Init CorbaClientERS Failed, Try Again");
			ErrorHandling.CorbaClientInitError(System_ID.ERS_INTERFACE, "Init CorbaClientERS Failed, Try Again");
		}
		return _ready;
	}

	public static int OI_ERS_Ping() {
		if (!_ready) {
			log.warn("OI_ERS_Ping(), CorbaClientERS not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			// from the return value we know if ERS is down
			int erslink = _intf.OI_ERS_Ping();
			log.debug("OI_ERS_Ping(), Return Value=" + erslink);

			if (erslink == GlobalVars.RETURN_SUCCESS) { // st interface link is
														// ok
				if (SystemStatusHandling.isERSStatusGood()) {
					log.debug("OI_ERS_Ping() ERS & ERS Interface links ok");
				} else {
					log.warn("OI_ERS_Ping() ERS links down");
				}
				return GlobalVars.RETURN_SUCCESS;
			} else {
				log.error("OI_ERS_Ping(), Return Value=" + erslink + ", ERS Down");
				return GlobalVars.RETURN_FAILED;
			}
		} catch (Exception e) {
			ErrorHandling.ERSCorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int ERS_Tech_Alarm_Ack(long time, String sign_id, String type, String message) {
		log.info("CorbaClientERS.ERS_Tech_Alarm_Ack(), Sign_ID = " + sign_id + " Type=" + type);
		if (!_ready) {
			log.warn("CorbaClientERS.ERS_Tech_Alarm_Ack(), CorbaClientERS not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_ERS_ACK(time, sign_id, type, message);
			log.info("CorbaClientERS.ERS_Tech_Alarm_Ack() done");
			return ret;
		} catch (Exception e) {
			ErrorHandling.STCorbaError(e);
			_ready = false;
		}
		return GlobalVars.RETURN_FAILED;

	}

}
