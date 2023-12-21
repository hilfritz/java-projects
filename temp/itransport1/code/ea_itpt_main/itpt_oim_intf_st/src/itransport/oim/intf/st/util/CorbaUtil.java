package itransport.oim.intf.st.util;

import itransport.oim.intf.st.corba.service.ITNamingService;
import itransport.oim.intf.st.corba.service.STNamingService;
import itransport.utils.NamingService;
import itransport.utils.PropertiesUtil;
import itransport.utils.exception.NamingServiceException;

import java.util.Properties;

import org.apache.log4j.Logger;
import org.omg.CORBA.Any;
import org.omg.CORBA.ORB;
import org.omg.CORBA.Policy;
import org.omg.CORBA.PolicyManager;
import org.omg.CORBA.PolicyManagerHelper;
import org.omg.CORBA.SetOverrideType;
import org.omg.Messaging.RELATIVE_RT_TIMEOUT_POLICY_TYPE;

/**
 * <p>
 * Title: CorbaUtil
 * </p>
 * <p>
 * Description: All Corba utitility function and paramenters
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Huang Bo
 * @version 1.0
 */

public class CorbaUtil {
	private CorbaUtil() {
	}

	private static Logger log = Logger.getLogger(CorbaUtil.class);
	private static NamingService _it_Naming = null;
	private static NamingService _st_Naming = null;
	private static ORB _it_orb = null; // itnamingservice
	private static ORB _st_orb = null; // stnamingservice
	private static ORB _orb_forAny = org.omg.CORBA.ORB.init();

	/**
	 * lookup a naming service between OI and ST Interface
	 * <p>
	 * lookup a naming service between OIE and Interface, if naming service is null and then create a new one
	 * 
	 * @return a naming service, RemoteService
	 */
	public static NamingService getITNamingService() {
		synchronized (LockFactory.getITNamingServiceLock()) {
			try {
				if (_it_Naming == null) {
					_it_Naming = new ITNamingService();
				}
			} catch (final NamingServiceException naming) {
				log.debug("[CorbaUtil]create ITNamingService Error", naming);
				_it_Naming = null;
			}
			return _it_Naming;
		}
	}

	/**
	 * Destroy ITNamingService
	 */
	public static void destroyITNaming() {
		synchronized (LockFactory.getITNamingServiceLock()) { // get a lock for ITNamingService
			if (_it_Naming == null) {
				return; // terminated when ITNamingService doesnot exist, if it is exist go to destroy it
			}

			try {
				_it_Naming.destroy();
			} catch (final Exception ex) {
				log.debug("[CorbaUtil]Destory ITNamingService Error", ex);
			}
			_it_Naming = null;
		}
	}

	/**
	 * Call by {@link ITNamingService} and {@link STNamingService} to get an ORB object for corba connection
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
	 * Initial and return an initialized IT Name server ORB object Called between OIE and Interface
	 * 
	 * @return ORB object for IT name server
	 */
	public static ORB initITORB() {
		final Properties props = new Properties();
		log.debug("[CorbaUtil]IT ORB Init Reference is : " + STProperties.getITORBInitRef());
		props.put(Constant.ORB_INIT_REF, STProperties.getITORBInitRef());
		props.putAll(PropertiesUtil.getVbrokerProperties());

		final ORB _orb = ORB.init((String[]) null, props);
		try {
			setORBTimeout(_orb);
		} catch (final Exception e) {
			log.debug("[CorbaUtil] initITORB() Set ORB Timeout Error", e);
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
	 * lookup a naming service between Stub and Interface, if naming service is null and then create a new one
	 * 
	 * @return a naming service, RemoteService
	 */
	public static NamingService getSTNamingService() {
		synchronized (LockFactory.getSTNamingServiceLock()) {
			try {
				if (_st_Naming == null) {
					_st_Naming = new STNamingService();
				}
			} catch (final NamingServiceException naming) {
				log.debug("[CorbaUtil]create STNamingService Error", naming);
				_st_Naming = null;
			}
			return _st_Naming;
		}
	}

	/**
	 * destroy the name service of STNamingService
	 */
	public static void destroySTNaming() {
		synchronized (LockFactory.getSTNamingServiceLock()) {
			if (_st_Naming == null) {
				return;
			}
			try {
				_st_Naming.destroy();
			} catch (final Exception ex) {
				log.debug("[CorbaUtil]Destory STNamingService Error", ex);
			}
			_st_Naming = null;
		}
	}

	/**
	 * return an initialized ST ORB object ORB is between Interface and Stub
	 * 
	 * @return ORB object
	 */
	public static ORB initSTORB() {
		final Properties props = new Properties();
		log.debug("[CorbaUtil]ST ORB Init Reference is : " + STProperties.getSTORBInitRef());
		props.put(Constant.ORB_INIT_REF, STProperties.getSTORBInitRef());
		props.putAll(PropertiesUtil.getVbrokerProperties());

		final ORB _orb = ORB.init((String[]) null, props);
		try {
			setORBTimeout(_orb);
		} catch (final Exception e) {
			log.debug("[CorbaUtil] initSTORB() Set ORB Timeout Error", e);
		}
		return _orb;
	}

	/**
	 * return an ST ORB object
	 * 
	 * @return ST ORB object
	 */
	public static ORB getSTORB() {
		synchronized (LockFactory.getSTORBLock()) {
			if (_st_orb == null) {
				_st_orb = initSTORB();
			}
			return _st_orb;
		}
	}

	/**
	 * reset ST ORB
	 */
	public static void resetSTORB() {
		synchronized (LockFactory.getSTORBLock()) {
			if (_st_orb != null) {
				_st_orb.shutdown(false);
				_st_orb.destroy();
				_st_orb = null;
			}
		}
	}

	/**
	 * Specify the RequestTimeOut in 100s of Nanosecs.
	 * 
	 * @param _orb
	 *            ORB object
	 * @throws Exception
	 */
	private static void setORBTimeout(final ORB _orb) throws Exception {
		// Specify the RequestTimeOut in 100s of Nanosecs.
		final Any policyValue = _orb.create_any();
		policyValue.insert_long(STProperties.getRequestTimeOut());
		// Create Policy
		final org.omg.CORBA.Policy rttPolicy = _orb.create_policy(RELATIVE_RT_TIMEOUT_POLICY_TYPE.value, policyValue);
		final PolicyManager orbManager = PolicyManagerHelper
				.narrow(_orb.resolve_initial_references("ORBPolicyManager"));
		orbManager.set_policy_overrides(new Policy[] { rttPolicy }, SetOverrideType.SET_OVERRIDE);

	}

	public static Any create_any() {
		return _orb_forAny.create_any();
	}
}
