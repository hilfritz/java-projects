package itransport.oim.oie.util;

import org.apache.log4j.Logger;

import itransport.utils.run.Sched;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class is a monitor of name service, it checks name server
 * periodcally to see if it is down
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

public class WatchDog_NameServer {
	private static Logger log = Logger.getLogger(WatchDog_NameServer.class);
	private static boolean _nameServerOK = true;
	private static String _nameCorbaServer = null;

	public static boolean isNameServerOK() {
		return _nameServerOK;
	}

	public static void setNameServerOK(boolean value) {
		_nameServerOK = value;
	}

	/**
	 * Call this function to start the monitor thread
	 * 
	 * @throws Exception
	 */
	public static void init() throws Exception {
		_nameCorbaServer = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
				+ Configs.getEMAS_OIInterfaceName();

		// start the watch dog
		pingNamingService(_nameCorbaServer);
	}

	private static void pingNamingService(String nameCorbaServer) {
		log.debug("WatchDog_NameServer.pingNamingService()");
		if (_nameServerOK) {
			try {
				org.omg.CORBA.Object obj = GlobalVars.getOrb().resolve_initial_references("NameService");
				org.omg.CosNaming.NamingContextExt rootContext = org.omg.CosNaming.NamingContextExtHelper.narrow(obj);

				org.omg.CosNaming.NameComponent[] ns_fullname = rootContext.to_name(nameCorbaServer);
				org.omg.CORBA.Object oi = rootContext.resolve(ns_fullname);

				itransport.oim.oie.corba.EMAS_OI_Interface intf = itransport.oim.oie.corba.EMAS_OI_InterfaceHelper
						.narrow(oi);
				intf.EO_Ping();
				_nameServerOK = true;

				schedulePingNamingService();
			} catch (Exception e) {
				log.debug("WatchDog_NameServer, Ping Name Service Failed, Corba Server Need Re-initialized");
				_nameServerOK = false;
			}
		}
	}

	private static void schedulePingNamingService() {
		int _sleepTime = Configs.getName_Server_Checking_Period();
		Sched.getInstance().schedule(new SchedJob() {
			@Override
			public void exec() {
				pingNamingService(_nameCorbaServer);
			}
		}, _sleepTime * 1000);

	}

	/**
	 * re-try and wait until name service is ok
	 */
	public static void waitTillNameServiceOK() {
		if (!_nameServerOK) {
			while (true) {
				try {
					org.omg.CORBA.Object obj = GlobalVars.getOrb().resolve_initial_references("NameService");
					org.omg.CosNaming.NamingContextExtHelper.narrow(obj);
					return;
				} catch (Exception e) {
					log.error("WatchDog_NameServer.waitTillNameServiceOK(), Get NameService Failed, Try Again");
				}
				waitAWhile(20);
				schedulePingNamingService();
			}
		}
	}

	private static void waitAWhile(int seconds) {
		try {
			Thread.sleep(1000 * seconds); // sleep for a while so let the ping
			// from OIE arrive first
		} catch (InterruptedException ex) {
		}
	}
}
