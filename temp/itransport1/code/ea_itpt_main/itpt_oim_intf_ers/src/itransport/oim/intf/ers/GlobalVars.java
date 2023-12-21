package itransport.oim.intf.ers;

import itransport.utils.PropertiesUtil;

import java.net.ServerSocket;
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

/**
 * <p>
 * Title: ERS Interface
 * </p>
 * <p>
 * Description: Interface between ERS and OI engine
 * </p>
 * <p>
 * Copyright: Copyright (c) 2008
 * </p>
 * <p>
 * Company:
 * </p>
 * 
 * @author
 * @version 1.5
 */

public class GlobalVars {
	public static boolean exit = false;

	private static Logger log = Logger.getLogger(GlobalVars.class);

	// /////////////////////Last msg from ERS////////////////////////////
	public static long _lastMsgArriveTime = 0L; // millis

	// ///////////////////////check link alarm status////////////////////
	public static boolean _linkAlarm = false;
	public static boolean _incomingData = false;
	public static boolean _hasInformDownStatus = false;
	public static boolean _hasInformUpStatus = false;

	// ////////////////////////Return Value//////////////////////////////
	public static final int RETURN_SUCCESS = 0;
	public static final int RETURN_FAILED = -1;

	// /////////////////////////Seq Number//////////////////////////////
	private volatile static int _seqId = 1;
	private static java.lang.Object _lockOther = new java.lang.Object();

	// //////////////////////////////Socket Object///////////////////////
	public static boolean _ready = false;

	public static ServerSocket m_ServerSocket = null;
	public static SocketIO socketio = null;

	public static ORB orb = null;
	private static org.omg.CosNaming.NamingContextExt _rootContext = null;
	private static org.omg.PortableServer.POA _root_poa = null;

	public static int getSeqNum() {
		synchronized (_lockOther) {
			int temp = _seqId;
			_seqId++;
			return temp;
		}
	}

	public synchronized static void initORB() {
		if (orb == null) {
			Properties p = new Properties();
			String temp = Configs.getORBInitRef();
			p.put("ORBInitRef", temp);
			p.putAll(PropertiesUtil.getVbrokerProperties());

			orb = ORB.init((String[]) null, p);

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
				log.info("Resolve Name Service Failed, Retry. " + e.getMessage());
				try {
					Thread.sleep(2000);
				} catch (InterruptedException ex1) {
				}
			} catch (org.omg.CORBA.OBJECT_NOT_EXIST e) {
				log.info("Resolve Name Service Failed, Retry. " + e.getMessage());
				try {
					Thread.sleep(2000);
				} catch (InterruptedException ex1) {
				}
			} catch (org.omg.CORBA.OBJ_ADAPTER e) { // Added Mar. 05, 2004, this exception cause main hang up
				log.info("Resolve Name Service Failed, Retry. " + e.getMessage());
				try {
					Thread.sleep(2000);
				} catch (InterruptedException ex1) {
				}
			} catch (Exception e) { // Added Mar. 05, 2004, to catch any exception
				log.info("Resolve Name Service Failed, Retry. " + e.getMessage());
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

	public static void ersLinkDown(String callerName) {
		// SocketWrapper.close(callerName);
		if (CorbaClientOI.isReady()) {
			CorbaClientOI.ERS_OI_Link_Status(false);
		}
	}

	public static boolean isSocketReady() {
		return _ready;
	}

	public static void setSocketReady(boolean value) {
		_ready = value;
	}

	public static boolean isTimeout() { // timout is true
		long timeout = 60 * 1000L;
		if ((System.currentTimeMillis() - _lastMsgArriveTime) > timeout) {
			return true;
		}
		return false;
	}

}
