package itransport.oim.intf.emas;

import org.apache.log4j.Logger;

import itransport.oim.emasintf.corba.OI_EMAS_Interface;
import itransport.oim.emasintf.corba.OI_EMAS_InterfaceHelper;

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
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class WatchDog_NamingServer {
	private static Logger log = Logger.getLogger(WatchDog_NamingServer.class);
	private static boolean _ready = false;

	public static void setReady(boolean ready) {
		_ready = ready;
	}

	public static boolean isReady() {
		return _ready;
	}

	public static void init() {
		Thread d = new Thread("WatchDog") {
			int sleepTime = Configs.getName_Server_Checking_Period();
			String fullname = Configs.getProjectContextName() + "/" + Configs.getEMASContextName() + "/"
					+ Configs.getOIEMASInterfaceName();

			@Override
			public void run() {
				log.info("WatchDog_NamingServer starts");
				while (!GlobalVars.exit) {
					try {
						sleep(sleepTime * 1000);
					} catch (InterruptedException ex) {
					}
					pingNamingService(fullname);
				}
				log.info("WatchDog_NamingServer ends");
			}
		};
		d.start();
	}

	private static void pingNamingService(String fullname) {
		// when _ready==true (which will be set in GlobalVars.init())
		if (!GlobalVars.exit && _ready) {
			try {
				org.omg.CORBA.Object obj = GlobalVars.orb.resolve_initial_references("NameService");
				org.omg.CosNaming.NamingContextExt rootContext = org.omg.CosNaming.NamingContextExtHelper.narrow(obj);

				org.omg.CosNaming.NameComponent[] ns_fullname = rootContext.to_name(fullname);
				org.omg.CORBA.Object oi = rootContext.resolve(ns_fullname);

				OI_EMAS_Interface intf = OI_EMAS_InterfaceHelper.narrow(oi);
				intf.OE_SelfPing();
			} catch (Exception e) {
				_ready = false;
				log.error("Name Service failed, Corba Server and Corba Client need to re-initialize");
			}
		}
	}

	private WatchDog_NamingServer() {
	}

}
