package itransport.oim.glideintf;

import java.util.Properties;

import org.omg.CORBA.Policy;
import org.omg.CORBA.PolicyManager;
import org.omg.CORBA.PolicyManagerHelper;
import org.omg.CORBA.SetOverrideType;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContext;
import org.omg.CosNaming.NamingContextPackage.AlreadyBound;
import org.omg.CosNaming.NamingContextPackage.CannotProceed;
import org.omg.CosNaming.NamingContextPackage.NotFound;
import org.omg.Messaging.RELATIVE_RT_TIMEOUT_POLICY_TYPE;

import itransport.utils.PropertiesUtil;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Defines Global variables of GlideInterface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author Ravi
 * @version 1.0, 23 Jun 2003
 */

public class GlobalVars {

	public static final int PLATFORM_MODE = 0;
	public static final int FALLBACK_MODE = 1;
	public static final int SUCCESS = 0;
	public static final int FAILED = -1;
	public static final int LOG_TEST = 1;
	public static final int LOG_INFO = 2;
	public static final int LOG_DEBUG = 3;

	private static org.omg.CORBA.ORB _orbSCATS = null; // cg
	private static org.omg.CORBA.ORB _orbSCATSEvent = null; // cg

	private static org.omg.CORBA.ORB _orbForOIE = null; // cg
	private static boolean _orbForOIEStarted = false; // cg

	private static java.lang.Object _orbLock = new java.lang.Object();

	public GlobalVars() {
	}

	public static void init() {
	}

	/**
	 * Returns boolean (true) if running mode is platform
	 * 
	 * @return
	 */
	public static boolean isPlatFormMode() {
		return Configs.getRunningMode() == GlobalVars.PLATFORM_MODE;
	}

	/**
	 * Returns boolean (true) if running mode is fallback
	 * 
	 * @return
	 */
	public static boolean isFallBackMode() {
		return Configs.getRunningMode() == GlobalVars.FALLBACK_MODE;
	}

	// For filtering of ParkedAlarms Req:LTA(Chua)on 15/06/04
	/**
	 * Maintains the updated buffer of Parked Sites
	 * 
	 * @param pkFilter
	 * 
	 * 
	 *                 Yan xiaobo 01/05/2006 obsolete
	 */
	// public static void updatePKFilter(Vector pkFilter) {
	// remove the existing buffer if any
	// _pkFilter.removeAllElements();
	// _pkFilter = pkFilter;
	// }

	// code added by cg--Nov. 05, 2004
	public static org.omg.CORBA.ORB getORBForSCATSNotify() {
		if (_orbSCATSEvent == null) {
			synchronized (_orbLock) {
				if (_orbSCATSEvent == null) {
					Properties temp = new Properties();
					temp.put("org.omg.CORBA.ORBClass", "com.inprise.vbroker.orb.ORB");
					temp.put("org.omg.CORBA.ORBSingletonClass", "com.inprise.vbroker.orb.ORB");
					temp.put("ORBInitRef", Configs.getScatsORBInitRef());

					_orbSCATSEvent = org.omg.CORBA.ORB.init((String[]) null, temp);
				}
			}
		}
		return _orbSCATSEvent;
	}

	public static org.omg.CORBA.ORB getORBForSCATS() throws Exception {
		if (_orbSCATS == null) {
			synchronized (_orbLock) {
				if (_orbSCATS == null) {
					Properties temp = new Properties();
					temp.put("ORBInitRef", Configs.getScatsORBInitRef());
					temp.put(
							"org.omg.PortableInterceptor.ORBInitializerClass.au.gov.nsw.rta.scats.corba.session.client.ClientSessionORBInitializer",
							"au.gov.nsw.rta.scats.corba.session.client.ClientSessionORBInitializer");
					temp.putAll(PropertiesUtil.getVbrokerProperties());

					_orbSCATS = org.omg.CORBA.ORB.init((String[]) null, temp);

					// Specify the RequestTimeOut in 100s of Nanosecs.
					org.omg.CORBA.Any policyValue = _orbSCATS.create_any();
					policyValue.insert_long(Configs.getRequestTimeOut() * 10000000);

					// Create Policy
					org.omg.CORBA.Policy rttPolicy = _orbSCATS.create_policy(RELATIVE_RT_TIMEOUT_POLICY_TYPE.value,
							policyValue);
					PolicyManager orbManager = PolicyManagerHelper
							.narrow(_orbSCATS.resolve_initial_references("ORBPolicyManager"));
					orbManager.set_policy_overrides(new Policy[] { rttPolicy }, SetOverrideType.SET_OVERRIDE);

				}
			}
		}
		return _orbSCATS;
	}

	public static org.omg.CORBA.ORB getORBForOIE() {
		if (_orbForOIE == null) {
			synchronized (_orbLock) {
				if (_orbForOIE == null) {
					Properties temp = new Properties();
					temp.put("ORBInitRef", Configs.getOIEORBInitRef());
					temp.putAll(PropertiesUtil.getVbrokerProperties());

					_orbForOIE = org.omg.CORBA.ORB.init((String[]) null, temp);
				}
			}
		}
		return _orbForOIE;
	}

	public static void shutdownORBForSCATS() {
		if (_orbSCATS != null) {
			synchronized (_orbLock) {
				if (_orbSCATS != null) {
					_orbSCATS.shutdown(false);
					_orbSCATS = null;
				}
			}
		}
	}

	public static void shutdownORBForOIE() {
		if (_orbForOIE != null) {
			synchronized (_orbLock) {
				if (_orbForOIE != null) {
					_orbForOIEStarted = false;
					_orbForOIE.shutdown(false);
					_orbForOIE = null;
				}
			}
		}
	}

	public static void runORBForOIE() {
		if (!_orbForOIEStarted) {
			synchronized (_orbLock) {
				if (!_orbForOIEStarted) {
					Thread d = new Thread(new Runnable() {
						@Override
						public void run() {
							_orbForOIE.run();
						}
					});
					_orbForOIEStarted = true;
					d.start();
				}
			} // syn
		}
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

}
