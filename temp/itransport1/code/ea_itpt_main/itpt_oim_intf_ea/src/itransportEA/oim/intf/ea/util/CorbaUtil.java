package itransportEA.oim.intf.ea.util;

import java.util.Properties;

import org.apache.log4j.Logger;
import org.omg.CORBA.Any;
import org.omg.CORBA.ORB;
import org.omg.CORBA.Policy;
import org.omg.CORBA.PolicyManager;
import org.omg.CORBA.PolicyManagerHelper;
import org.omg.CORBA.SetOverrideType;
import org.omg.Messaging.RELATIVE_RT_TIMEOUT_POLICY_TYPE;

import itransport.utils.NamingService;
import itransport.utils.PropertiesUtil;
import itransport.utils.exception.NamingServiceException;
import itransportEA.oim.intf.ea.library.service.EANamingService;
import itransportEA.oim.intf.ea.library.service.ITNamingService;

/**
 * <p>
 * Title: CorbaUtil
 * </p>
 * <p>
 * Description: All Corba utitility function and paramenters
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010
 * </p>
 * <p>
 * Company: Steria Asia Pte Ltd
 * </p>
 * 
 * @author Rong Ji Lim
 * @version 1.0
 */

public class CorbaUtil {
	private CorbaUtil() {
	}

	private static NamingService _it_Naming = null;
	private static NamingService _ea_Naming = null;
	private static ORB _it_orb = null; // itnamingservice
	private static ORB _ea_orb = null; // eanamingservice

	private static Logger logger = Logger.getLogger(CorbaUtil.class);

	/**
	 * lookup a naming service between OI and ST Interface
	 * <p>
	 * lookup a naming service between OIE and Interface, if naming service is null
	 * and then create a new one
	 * 
	 * @return a naming service, RemoteService
	 */
	public static NamingService getITNamingService() {
		synchronized (LockFactory.getITNamingServiceLock()) {
			try {
				if (_it_Naming == null) {
					_it_Naming = new ITNamingService();
				}
			} catch (NamingServiceException naming) {
				logger.debug("create ITNamingService Error", naming);
				_it_Naming = null;
			}
			return _it_Naming;
		}
	}

	/**
	 * Destroy ITNamingService
	 */
	public static void destroyITNaming() {
		synchronized (LockFactory.getITNamingServiceLock()) { // get a lock for
																// ITNamingService
			if (_it_Naming == null) {
				return; // terminated when ITNamingService doesnot exist, if it
						// is exist go to destroy it
			}

			try {
				_it_Naming.destroy();
			} catch (Exception ex) {
				logger.debug("Destory ITNamingService Error", ex);
			}
			_it_Naming = null;
		}
	}

	/**
	 * Call by {@link ITNamingService} and {@link STNamingService} to get an ORB
	 * object for corba connection
	 * 
	 * @return a IT name service orb object
	 */
	public static ORB getITORB() {
		synchronized (LockFactory.getITORBLock()) {
			if (_it_orb == null) {
				_it_orb = initITORB(); // first time , IT Name server init
			}
			return _it_orb;
		}
	}

	/**
	 * Initial and return an initialized IT Name server ORB object Called between
	 * OIE and Interface
	 * 
	 * @return ORB object for IT name server
	 */
	public static ORB initITORB() {
		Properties props = new Properties();
		logger.debug("IT ORB Init Reference is : " + EAProperties.getITORBInitRef());
		props.put(Constant.ORB_INIT_REF, EAProperties.getITORBInitRef());
		props.putAll(PropertiesUtil.getVbrokerProperties());

		ORB _orb = ORB.init((String[]) null, props);
		try {
			setORBTimeout(_orb);
		} catch (Exception e) {
			logger.debug("initITORB() Set ORB Timeout Error", e);
		}
		return _orb;
	}

	/**
	 * Reset a IT name server ORB object
	 */
	public static void resetITORB() {
		synchronized (LockFactory.getITORBLock()) {
			if (_it_orb != null) {
				_it_orb.shutdown(false);
				_it_orb.destroy();
				_it_orb = null;
			}
		}
	}

	// ST naming servcie

	/**
	 * lookup a naming service between Stub and ST Interface
	 * <p>
	 * lookup a naming service between Stub and Interface, if naming service is null
	 * and then create a new one
	 * 
	 * @return a naming service, RemoteService
	 */
	public static NamingService getEANamingService() {
		synchronized (LockFactory.getEANamingServiceLock()) {
			try {
				if (_ea_Naming == null) {
					_ea_Naming = new EANamingService();
				}
			} catch (NamingServiceException naming) {
				logger.error("create EANamingService Error", naming);
				_ea_Naming = null;
			}
			return _ea_Naming;
		}
	}

	/**
	 * destroy the name service of EANamingService
	 */
	public static void destroyEANaming() {
		synchronized (LockFactory.getEANamingServiceLock()) {
			if (_ea_Naming == null) {
				return;
			}
			try {
				_ea_Naming.destroy();
			} catch (Exception ex) {
				logger.debug("Destory EANamingService Error", ex);
			}
			_ea_Naming = null;
		}
	}

	/**
	 * return an initialized ST ORB object ORB is between Interface and Stub
	 * 
	 * @return ORB object
	 */
	public static ORB initEAORB() {
		Properties props = new Properties();
		logger.info("EA ORB Init Reference is : " + EAProperties.getEAORBInitRef());
		props.put(Constant.ORB_INIT_REF, EAProperties.getEAORBInitRef());
		props.putAll(PropertiesUtil.getVbrokerProperties());

		ORB _orb = ORB.init((String[]) null, props);
		try {
			setORBTimeout(_orb);
		} catch (Exception e) {
			logger.debug("initEAORB() Set ORB Timeout Error", e);
		}
		return _orb;
	}

	/**
	 * return an ST ORB object
	 * 
	 * @return ST ORB object
	 */
	public static ORB getEAORB() {
		synchronized (LockFactory.getEAORBLock()) {
			if (_ea_orb == null) {
				_ea_orb = initEAORB();
			}
			return _ea_orb;
		}
	}

	/**
	 * reset ST ORB
	 */
	public static void resetEAORB() {
		synchronized (LockFactory.getEAORBLock()) {
			if (_ea_orb != null) {
				_ea_orb.shutdown(false);
				_ea_orb.destroy();
				_ea_orb = null;
			}
		}
	}

	/**
	 * Specify the RequestTimeOut in 100s of Nanosecs.
	 * 
	 * @param _orb ORB object
	 * @throws Exception
	 */
	private static void setORBTimeout(ORB _orb) throws Exception {
		// Specify the RequestTimeOut in 100s of Nanosecs.
		Any policyValue = _orb.create_any();
		policyValue.insert_long(EAProperties.getRequestTimeOut());
		// Create Policy
		org.omg.CORBA.Policy rttPolicy = _orb.create_policy(RELATIVE_RT_TIMEOUT_POLICY_TYPE.value, policyValue);
		PolicyManager orbManager = PolicyManagerHelper.narrow(_orb.resolve_initial_references("ORBPolicyManager"));
		orbManager.set_policy_overrides(new Policy[] { rttPolicy }, SetOverrideType.SET_OVERRIDE);

	}
}
