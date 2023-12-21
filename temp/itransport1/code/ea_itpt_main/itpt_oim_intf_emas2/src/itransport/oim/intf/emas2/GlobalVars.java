package itransport.oim.intf.emas2;

import java.util.Properties;

import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;
import org.omg.CORBA.Policy;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContext;
import org.omg.PortableServer.IdAssignmentPolicyValue;
import org.omg.PortableServer.LifespanPolicyValue;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;
import org.omg.PortableServer.POAPackage.AdapterAlreadyExists;
import org.omg.PortableServer.POAPackage.InvalidPolicy;

import itransport.utils.PropertiesUtil;
import itransport.utils.security.JCU;

public class GlobalVars {
	private static Logger log = Logger.getLogger(GlobalVars.class);

	public static final int TYPE_Accident = 0;
	public static final int TYPE_RoadWork = 1;
	// public static final int TYPE_Demonstration = 2; //removed
	public static final int TYPE_VehicleBreakdown = 3;
	public static final int TYPE_Weather = 4;
	public static final int TYPE_Obstacle = 5;
	// public static final int TYPE_StrayAnimal = 6; //removed
	public static final int TYPE_RoadBlock = 7;
	public static final int TYPE_SlowTraffic = 8;
	public static final int TYPE_Miscellaneous = 9;
	// public static final int TYPE_Undefined = 10; //removed
	public static final int TYPE_Diversion = 11;
	// public static final int TYPE_Deviation = 12; //removed
	// public static final int TYPE_Convoy = 13; //removed
	public static final int TYPE_UnattendedVehicle = 14;

	public static final int RETURN_SUCCESS = 1;
	public static final int RETURN_FAILED = 0;

	public static ORB orb = null;
	private static org.omg.CosNaming.NamingContextExt _rootContext = null;
	private static org.omg.PortableServer.POA _root_poa = null;
	private static JCU _jcu = new JCU();

	public static boolean exit = false;

	public synchronized static void initORB() {
		if (orb == null) {
			Properties props = new Properties();
			props.put("ORBInitRef", Configs.getORBInitRef());
			props.putAll(PropertiesUtil.getVbrokerProperties());

			orb = ORB.init((String[]) null, props);

			getNamingContext();
			WatchDog_NamingServer.setReady(true);
		}
	}

	public static void resetORB() {
		if (GlobalVars.orb != null) {
			try {
				GlobalVars.orb.shutdown(false);
			} catch (Exception e) {
				log.error(e);
			}
			GlobalVars.orb = null;
		}
		if (_rootContext != null) {
			try {
				_rootContext.destroy();
			} catch (Exception e) {
			}
			_rootContext = null;
		}
		if (_root_poa != null) {
			try {
				_root_poa.the_POAManager()._release();
			} catch (Exception e) {
			}
			_root_poa = null;
		}
	}

	public static synchronized org.omg.CosNaming.NamingContextExt getNamingContext() {
		while (_rootContext == null) {
			try {
				org.omg.CORBA.Object obj = GlobalVars.orb.resolve_initial_references("NameService");
				_rootContext = org.omg.CosNaming.NamingContextExtHelper.narrow(obj);
			} catch (org.omg.CORBA.ORBPackage.InvalidName e) {
				log.warn("Resolve Name Service Failed, Retry. " + e.getMessage());
				try {
					Thread.sleep(2000);
				} catch (InterruptedException ex1) {
				}
			} catch (org.omg.CORBA.OBJECT_NOT_EXIST e) {
				log.warn("Resolve Name Service Failed, Retry. " + e.getMessage());
				try {
					Thread.sleep(2000);
				} catch (InterruptedException ex1) {
				}
			} catch (org.omg.CORBA.OBJ_ADAPTER e) { // Added Mar. 05, 2004, this exception cause main hang up
				log.warn("Resolve Name Service Failed, Retry. " + e.getMessage());
				try {
					Thread.sleep(2000);
				} catch (InterruptedException ex1) {
				}
			} catch (Exception e) { // Added Mar. 05, 2004, to catch any exception
				log.warn("Resolve Name Service Failed, Retry. ", e);
				try {
					Thread.sleep(2000);
				} catch (InterruptedException ex1) {
				}
			}
		} // while
		return _rootContext;
	}

	public static org.omg.CosNaming.NamingContext bindContext(org.omg.CosNaming.NamingContext parentContext,
			String contextName) {
		NameComponent[] ns_name = { new NameComponent(contextName, "") };
		int count = 3; // we will try 3 time to bind or resolve a context
		while (count-- >= 0) {
			try {
				org.omg.CORBA.Object obj = parentContext.resolve(ns_name);
				log.info("Context resolved:" + contextName);
				return org.omg.CosNaming.NamingContextHelper.narrow(obj);
			} catch (Exception e) { // don't care
				log.error(e);
			}

			// the context not exists, so we need to bind a new one
			log.info("Context not found, to bind a new one:" + contextName);
			NamingContext newContext = null;
			try {
				newContext = parentContext.bind_new_context(ns_name);
				log.info("Context bound success:" + contextName);
				return newContext;
			} catch (Exception e) {
				log.error("Bind context error, try again:", e);
			}
		} // while
		log.info("GlobalVars.bindContext() failed, program exit. parentContext=" + parentContext + ",contextName="
				+ contextName);
		System.exit(0);
		return null;
	}

	public static org.omg.CosNaming.NamingContext resolveContext(org.omg.CosNaming.NamingContext parentContext,
			String contextName) throws Exception {
		NameComponent[] ns_name = { new NameComponent(contextName, "") };

		org.omg.CORBA.Object obj = parentContext.resolve(ns_name);
		log.info("Context resolved:" + contextName);
		return org.omg.CosNaming.NamingContextHelper.narrow(obj);
	}

	public static org.omg.PortableServer.POA getPOA(String poa_name) {
		if (_root_poa == null) {
			try {
				_root_poa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
			} catch (org.omg.CORBA.ORBPackage.InvalidName e) {
				log.error("Fatal error, program exit:", e);
				System.exit(0);
			}
		}

		Policy[] policies = { _root_poa.create_lifespan_policy(LifespanPolicyValue.TRANSIENT), // .PERSISTENT),
				_root_poa.create_id_assignment_policy(IdAssignmentPolicyValue.SYSTEM_ID) // .USER_ID)
		};

		POA poa = null;
		try {
			poa = _root_poa.create_POA(poa_name, _root_poa.the_POAManager(), policies);
		} catch (AdapterAlreadyExists e) {
			log.error("Fatal error, program exit:", e);
			System.exit(0);
		} catch (InvalidPolicy e) {
			log.error("Fatal error, program exit:", e);
			System.exit(0);
		}
		return poa;
	}

	public static void setExit(boolean exit) {
		GlobalVars.exit = exit;
		Thread stop = new Thread(new Runnable() {

			@Override
			public void run() {
				try {
					Thread.sleep(60000);
				} catch (InterruptedException e) {
				}
				log.warn("Force exit ...");
				System.exit(0);
			}
		});
		stop.setDaemon(true);
		stop.run();
	}

	public static String decrypt(String value) {
		try {
			return _jcu.decrypt(value);
		} catch (Exception e) {
			log.error(e);
			return null;
		}
	}
}
