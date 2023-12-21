package itransport.oim.oie.corba.client;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;

import itransport.oim.corba.OI_UMH;
import itransport.oim.corba.OI_UMHHelper;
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
 * Description: Wrapper class of oie_umh interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class CorbaClientUMH {
	private static OI_UMH _intf = null;
	private static boolean _ready = false;

	private static Logger log = Logger.getLogger(CorbaClientUMH.class);

	public static boolean isReady() {
		return _ready;
	}

	public static void setReady(boolean ready) {
		_ready = ready;
	}

	public static boolean init() {
		String fullname = null;
		try {
			NamingContextExt context = GlobalVars.getNamingContext();

			// we can also resolve the name in one step:
			fullname = Configs.getProjectContextName() + "/" + Configs.getUMHContextName() + "/"
					+ Configs.getOI_UMHInterfaceName();
			log.info("Init CorbaClientUMH, fullname=" + fullname);

			NameComponent[] ns_fullname = context.to_name(fullname);
			org.omg.CORBA.Object obj = context.resolve(ns_fullname);

			_intf = OI_UMHHelper.narrow(obj);
			_intf.OU_Ping();
			_ready = true;
			log.info("Init CorbaClientUMH success:" + fullname);
		} catch (Exception e) {
			_ready = false;
			ErrorHandling.CorbaClientInitError(System_ID.UMH_INTERFACE, "Init CorbaClientUMH Failed, Try Again");
		}
		return _ready;
	}

	public static int OU_Shutdown() {
		if (!_ready) {
			log.warn("OU_Shutdown(), CorbaClientUMH not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			log.info("OU_Shutdown() Start");
			int ret = _intf.OU_Shutdown();
			log.info("OU_Shutdown() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.UMHCorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OU_System_Status(String[] System_ID, boolean[] Status) {
		if (!_ready) {
			log.warn("OU_System_Status(), CorbaClientUMH not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			log.info("OU_System_Status() Start, system_id=" + System_ID[0] + ", status=" + Status[0]);
			int ret = _intf.OU_System_Status(System_ID, Status);
			log.info("OU_System_Status() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.UMHCorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}

	}

	public static int OU_Ping() {
		if (!_ready) {
			log.warn("OU_Ping(), CorbaClientUMH not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			log.debug("OU_Ping() Start");
			int ret;
			boolean umhlink = _intf.OU_Ping();
			if (umhlink) { // link between UMH and UMH interface is ok
				log.debug("OU_Ping() End, Ret=" + umhlink);
				ret = GlobalVars.RETURN_SUCCESS;
				SystemStatusHandling.UMHLinkup();
			} else { // not ok
				log.warn("OU_Ping() End, Ret=" + umhlink);
				ret = GlobalVars.RETURN_FAILED;
				SystemStatusHandling.UMHLinkdown("UMH Down, Known From OU_Ping()");
			}
			return ret;
		} catch (Exception e) {
			ErrorHandling.UMHCorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OU_Shutdown_UMH() {
		if (!_ready) {
			log.warn("OU_Shutdown_UMH(), CorbaClientUMH not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			log.info("OU_Shutdown_UMH() Start");
			boolean ret = _intf.OU_Shutdown_UMH();
			log.info("OU_Shutdown_UMH() End, ret=" + ret);
			return ret ? GlobalVars.RETURN_SUCCESS : GlobalVars.RETURN_FAILED;
		} catch (Exception e) {
			ErrorHandling.UMHCorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}
}
