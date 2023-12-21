package itransport.oim.intf.ers;

import itransport.oim.ersintf.corba.OI_ERS_Interface;
import itransport.oim.ersintf.corba.OI_ERS_InterfaceHelper;

import org.apache.log4j.Logger;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2007</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class WatchDog_NamingServer {
	private static boolean _ready = false;
	private static Logger log = Logger.getLogger(WatchDog_ERSConnection.class);

	public static void setReady(boolean ready) {
		_ready = ready;
	}

	public static boolean isReady() {
		return _ready;
	}

	public static void init() {
		Thread d = new Thread("WatchDog") {
			int sleepTime = Configs.getName_Server_Checking_Period();
			String fullname = Configs.getProjectContextName() + "/" +
			Configs.getERSContextName()+ "/" +
			Configs.getOIERSInterfaceName();

			public void run() {

				while (!GlobalVars.exit) {
					try {
						sleep(sleepTime * 1000);
					}
					catch (InterruptedException ex) {
					}
					pingNamingService(fullname);
				}

			}
		};
		d.start();
	}

	private static void pingNamingService(String fullname) {
		//when _ready==true (which will be set in GlobalVars.init())
		log.info("WatchDog_NamingServer starts");
		if(!GlobalVars.exit && _ready){
			try {
				org.omg.CORBA.Object obj = GlobalVars.orb.resolve_initial_references("NameService");
				org.omg.CosNaming.NamingContextExt rootContext = org.omg.CosNaming.NamingContextExtHelper.narrow(obj);

				org.omg.CosNaming.NameComponent[] ns_fullname = rootContext.to_name(fullname);
				org.omg.CORBA.Object oi = rootContext.resolve(ns_fullname);

				OI_ERS_Interface intf = OI_ERS_InterfaceHelper.narrow(oi);
				intf.OI_ERS_Ping();
			}
			catch (Exception e) {
				_ready = false;
				log.error("Name Service Failed, Corba Server and Corba Client Need Re-initialized");
			}
		}
		log.info("WatchDog_NamingServer end");
	}

	private WatchDog_NamingServer() {
	}


}