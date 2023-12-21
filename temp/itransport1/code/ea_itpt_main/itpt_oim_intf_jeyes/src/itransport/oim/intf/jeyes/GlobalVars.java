package itransport.oim.intf.jeyes;

import itransport.oim.intf.jeyes.crypto.CryptoCore;
import itransport.utils.PropertiesUtil;
import itransport.utils.security.JCU;

import java.util.Properties;

import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;
import org.omg.CORBA.Policy;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContext;
import org.omg.CosNaming.NamingContextPackage.AlreadyBound;
import org.omg.CosNaming.NamingContextPackage.CannotProceed;
import org.omg.CosNaming.NamingContextPackage.InvalidName;
import org.omg.CosNaming.NamingContextPackage.NotFound;
import org.omg.PortableServer.IdAssignmentPolicyValue;
import org.omg.PortableServer.LifespanPolicyValue;
import org.omg.PortableServer.POAHelper;
import org.omg.PortableServer.POAPackage.AdapterAlreadyExists;
import org.omg.PortableServer.POAPackage.InvalidPolicy;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Wrapper of all global variables and util functions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Sep 2005
 */

public class GlobalVars {

	public static final int RETURN_SUCCESS = 0;
	public static final int RETURN_FAILED = -1;

	private static org.omg.CosNaming.NamingContextExt _rootContext = null;
	private static org.omg.PortableServer.POA _rootPOA = null;
	private static org.omg.PortableServer.POA _myPOA = null;

	private static JCU _jcu = new JCU();

	private static ORB _orb = null;

	private static Logger log = Logger.getLogger(GlobalVars.class);

	static CryptoCore _cipherCommon = null;
	static CryptoCore _cipherOwn = null;

	final public static int STATUS_OK = 0;
	final public static int STATUS_BAD = 1;
	final public static int STATUS_UNKNOWN = 2;

	private static int _jeye_status = STATUS_UNKNOWN;

	public static int getJEyeStatus() {
		return _jeye_status;
	}

	public static void setJEyeOK() {
		if (_jeye_status != STATUS_OK) {
			_jeye_status = STATUS_OK;
			AlarmHandling.sendJEyeLinkAlarmClose();
		}
	}

	public static void setJEyeBAD() {
		if (_jeye_status != STATUS_BAD) {
			_jeye_status = STATUS_BAD;
			AlarmHandling.sendJEyeLinkAlarmOpen();
		}
	}

	public static boolean init() throws Exception {
		// init own cipher to decryped strings read from properties
		_cipherOwn = new CryptoCore("my salty", 10, "only time");

		String commonSalt = Configs.getCipherSalt();
		String commonInit = Configs.getCipherInitString();
		int itcnt = Configs.getCipherInterationCnt();
		String pwd = Configs.getJEyePassword();

		commonSalt = _cipherOwn.decrypt(commonSalt);
		commonInit = _cipherOwn.decrypt(commonInit);
		pwd = _cipherOwn.decrypt(pwd);

		_cipherCommon = new CryptoCore(commonSalt, itcnt, commonInit);

		log.info("GlobalVars.init(), To init Orb");
		_orb = initOrb();

		log.info("GlobalVars.init(), To Get Name Context");
		_rootContext = getNamingContext();

		log.info("GlobalVars.init(), To Get POA");
		_rootPOA = getRootPOA(_orb);
		return true;
	}

	public static String ChangeNull(String value) {
		return value == null ? "" : value;
	}

	public static java.sql.Timestamp ChangeNull(java.sql.Timestamp value) {
		return value == null ? new java.sql.Timestamp(0L) : value;
	}

	synchronized public static org.omg.CORBA.ORB getOrb() {
		return _orb;
	}

	public static void orbRun() {
		_orb.run();
	}

	public static void shutdownOrb(boolean waitForComplete) {
		_orb.shutdown(waitForComplete);
	}

	private synchronized static ORB initOrb() {
		Properties p = new Properties();
		p.put("ORBInitRef", Configs.getORBInitRef());
		p.put("vbroker.agent.enableLocator", Configs.getAgentEnableLocator());
		p.put("vbroker.se.iiop_tp.host", Configs.getORBHostIPForJEye());
		// Specifies the port number that is used with the host name property
		p.put("vbroker.se.iiop_tp.scm.iiop_tp.listener.port", Configs.getORBListenerPortForJEye());

		p.putAll(PropertiesUtil.getVbrokerProperties());

		return ORB.init((String[]) null, p);
	}

	public static synchronized org.omg.CosNaming.NamingContextExt getNamingContext() {
		org.omg.CosNaming.NamingContextExt context = null;
		while (context == null) {
			try {
				org.omg.CORBA.Object obj = _orb.resolve_initial_references("NameService");
				context = org.omg.CosNaming.NamingContextExtHelper.narrow(obj);
			} catch (org.omg.CORBA.ORBPackage.InvalidName e) {
				log.info("Resolve Name Service Failed, Retry. " + e.getMessage());
				try {
					Thread.sleep(2000);
				} catch (InterruptedException ex1) {
				}
			} catch (org.omg.CORBA.OBJECT_NOT_EXIST e) {
				log.info("Resolve Name Service Failed, Retry. " + e.getMessage());
				try {
					Thread.currentThread().sleep(2000);
				} catch (InterruptedException ex1) {
				}
			} catch (org.omg.CORBA.OBJ_ADAPTER e) {
				log.info("Resolve Name Service Failed, Retry. " + e.getMessage());
				try {
					Thread.currentThread().sleep(2000);
				} catch (InterruptedException ex1) {
				}
			} catch (Exception e) { // added Mar. 05, 2004. catch any exception
				log.info("Resolve Name Service Failed, Retry. " + e.getMessage());
				try {
					Thread.currentThread().sleep(2000);
				} catch (InterruptedException ex1) {
				}
			}
		} // while

		try {
			Thread.currentThread().sleep(2000);
		} catch (InterruptedException ex1) {
		}

		return context;
	}

	public static void createContextPath(NamingContext nc, NameComponent[] name) throws org.omg.CORBA.UserException {
		NamingContext tmpCxt = nc;
		NameComponent[] tmpName = new NameComponent[1];
		for (int i = 0; i < name.length; i++) {
			try {
				tmpName[0] = name[i];
				tmpCxt = tmpCxt.bind_new_context(tmpName);
			} catch (NotFound ex) {
				continue;
			} catch (AlreadyBound ex) {
				tmpCxt = org.omg.CosNaming.NamingContextExtHelper.narrow(tmpCxt.resolve(tmpName));
				continue;
			} catch (InvalidName e) {
				throw e;
			} catch (CannotProceed e) {
				throw e;
			}
		}
	}

	public static void bindObject(NamingContext nc, NameComponent[] name, org.omg.CORBA.Object obj)
			throws org.omg.CORBA.UserException {
		try {
			nc.rebind(name, obj);
		} catch (NotFound nf) {
			NameComponent[] tmpName = new NameComponent[name.length - 1];
			for (int i = 0; i < name.length - 1; i++) {
				tmpName[i] = name[i];
			}
			createContextPath(nc, tmpName);
			nc.rebind(name, obj);
		}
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
				log.info("Bind context error, try again:" + e.getMessage());

			}
		} // while
		log.info("GlobalVars.bindContext() failed, Program Exit. parentContext=" + parentContext + ",contextName="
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

	public static org.omg.PortableServer.POA getRootPOA(ORB orb) {
		if (_rootPOA == null) {
			try {
				_rootPOA = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
			} catch (org.omg.CORBA.ORBPackage.InvalidName e) {
				log.error("GlobalVars.getRootPOA(), Fatal error, program exit:", e);
				System.exit(0);
			} catch (Exception e) {
				log.error("GlobalVars.getRootPOA(), Fatal error, program exit:", e);
				System.exit(0);
			}
		}
		return _rootPOA;
	}

	public static org.omg.PortableServer.POA getMyPOA(String poa_name) {
		if (_myPOA == null) {
			Policy[] policies = { _rootPOA.create_lifespan_policy(LifespanPolicyValue.PERSISTENT),
					_rootPOA.create_id_assignment_policy(IdAssignmentPolicyValue.SYSTEM_ID) };

			try {
				_rootPOA = getRootPOA(_orb);
				_myPOA = _rootPOA.create_POA(poa_name, _rootPOA.the_POAManager(), policies);
			} catch (AdapterAlreadyExists e) {
				log.error("Fatal error, program exit:", e);
				System.exit(0);
			} catch (InvalidPolicy e) {
				log.error("Fatal error, program exit:", e);
				System.exit(0);
			}
		}
		return _myPOA;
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
