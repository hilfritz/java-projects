package itransport.oim.glideintf;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;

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
 * Company:
 * </p>
 * 
 * @author not attributable
 * @version 1.0
 */

public class WatchDog_NameServer {
	private static boolean _nameServerOK = true;
	private static boolean _finish = true;
	private static String _nameCorbaServer;

	private static int _sleepTime = 20;

	private static Logger _log = Logger.getLogger(WatchDog_NameServer.class);

	public static boolean isNameServerOK() {
		return _nameServerOK;
	}

	public static void setNameServerOK(boolean value) {
		_nameServerOK = value;
	}

	// when no watch dog need, set finished to true (eg, when name service down, all
	// corba
	// servers and event channel need re-initailize, the watch dog should exit and
	// then re-init
	// after servers and channel ready)
	public static void setFinish() {
		_finish = true;
	}

	public static void init() throws Exception {
		_finish = false;
		_nameCorbaServer = Configs.getProjectContextName() + "/" + Configs.getGlideContextName() + "/"
				+ Configs.getOIEGlideContextName();

		// start the watch dog
		Thread d = new Thread() {
			@Override
			public void run() {
				while (!_finish) {
					waitAWhile(_sleepTime);
					pingNamingService(_nameCorbaServer);
				}
			}
		};
		d.start();
	}

	private static void pingNamingService(String nameCorbaServer) {
		if (_nameServerOK) {
			try {
				org.omg.CORBA.Object obj = GlobalVars.getORBForOIE().resolve_initial_references("NameService");
				org.omg.CosNaming.NamingContextExt rootContext = org.omg.CosNaming.NamingContextExtHelper.narrow(obj);

				org.omg.CosNaming.NameComponent[] ns_fullname = rootContext.to_name(nameCorbaServer);
				org.omg.CORBA.Object oi = rootContext.resolve(ns_fullname);

				itransport.oim.glideintf.corba.OIE_GLIDE intf = itransport.oim.glideintf.corba.OIE_GLIDEHelper
						.narrow(oi);
				intf.OG_Ping();
				_nameServerOK = true;
			} catch (Exception e) {
				_log.error("WatchDog_CorbaServer, Ping Name Service Failed, Corba Server Need Re-initialized", e);
				_nameServerOK = false;
			}
		}
	}

	public static void waitTillNameServiceOK() {
		if (!_nameServerOK) {
			while (true) {
				try {
					org.omg.CORBA.Object obj = GlobalVars.getORBForOIE().resolve_initial_references("NameService");
					org.omg.CosNaming.NamingContextExt rootContext = org.omg.CosNaming.NamingContextExtHelper
							.narrow(obj);

					String fullname = Configs.getFullContextName();
					NameComponent[] ns_fullname = rootContext.to_name(fullname);
					obj = rootContext.resolve(ns_fullname);

					_nameServerOK = true;
					return;
				} catch (Exception e) {
					_log.error("WatchDog_CorbaServer", e);
				}
				waitAWhile(20);
			}
		}
	}

	private static void waitAWhile(int seconds) {
		try {
			Thread.sleep(1000 * _sleepTime); // sleep for a while so let the ping from OIE arrive first
		} catch (InterruptedException ex) {
		}
	}
}
