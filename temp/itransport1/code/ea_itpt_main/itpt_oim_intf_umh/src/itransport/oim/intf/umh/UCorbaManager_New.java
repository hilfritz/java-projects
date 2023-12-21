package itransport.oim.intf.umh;

import itransport.utils.PropertiesUtil;

import java.util.Properties;

import org.omg.CORBA.Policy;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContext;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.PortableServer.POAHelper;

import com.inprise.vbroker.orb.ORB;

/**
 * <p>
 * Title: UMH Interface - UCorbaManager_New
 * </p>
 * <p>
 * Description: Manage the setup & shutdown of corba objects
 * </p>
 * <p>
 * Copyright: Copyright (c) 2004
 * </p>
 * <p>
 * Company: ST Electronics (Info-Comm Systems) Pte Ltd
 * </p>
 * 
 * @author Tok Meng Yong
 * @version 6.3
 */

public class UCorbaManager_New {
	private final ULogger _log = ULogger.getLogger(this.getClass());
	private static UCorbaManager_New _instance = null; // singleton instance for this class
	private static final UCorbaServerOIE_New _corbaServerOIE = new UCorbaServerOIE_New(); // singleton instance of
																							// CorbaServerOIE
	private static final UCorbaServerUMH_New _corbaServerUMH = new UCorbaServerUMH_New(); // singleton instance of
																							// CorbaServerUMH
	private static final UCorbaClientOIE_New _corbaClientOIE = new UCorbaClientOIE_New(); // singleton instance of
																							// CorbaClientOIE
	private static final UCorbaClientUMH_New _corbaClientUMH = new UCorbaClientUMH_New(); // singleton instance of
																							// CorbaClientUMH
	private static final UCorbaClientUMHIntf_New _corbaClientUMHIntf = new UCorbaClientUMHIntf_New(); // singleton
																										// instance of
																										// CorbaClientUMHIntf

	/**
	 * Constructor
	 */
	private UCorbaManager_New() {
	}

	/**
	 * Get singleton instance of CorbaManager
	 * 
	 * @return singleton instance of CorbaManager
	 */
	public static UCorbaManager_New getInstance() {
		if (_instance == null) {
			_instance = new UCorbaManager_New();
		}
		return _instance;
	}

	/**
	 * Get singleton instance of CorbaClientOIE
	 * 
	 * @return singleton instance of CorbaClientOIE, or null if its object reference has not been resolved yet
	 */
	public UCorbaClientOIE_New getCorbaClientOIE() {
		return (corbaObjHolderOIE.clientOIE != null) ? _corbaClientOIE : null;
	}

	/**
	 * Get singleton instance of CorbaClientUMH
	 * 
	 * @return singleton instance of CorbaClientUMH, or null if its object reference has not been resolved yet
	 */
	public UCorbaClientUMH_New getCorbaClientUMH() {
		return (corbaObjHolderUMH.clientUMH != null) ? _corbaClientUMH : null;
	}

	/**
	 * Get singleton instance of CorbaClientUMHIntf
	 * 
	 * @return singleton instance of CorbaClientUMHIntf, or null if its object reference has not been resolved yet
	 */
	public UCorbaClientUMHIntf_New getCorbaClientUMHIntf() {
		return (corbaObjHolderUMH.clientUMHIntf != null) ? _corbaClientUMHIntf : null;
	}

	/**
	 * Get instance of CorbaClientOIE obtained using a current resolution of the name context
	 * 
	 * @return instance of CorbaClientOIE, or null if its object reference cannot be resolved
	 * @throws Exception
	 */
	public UCorbaClientOIE_New refreshCorbaClientOIE() throws Exception {
		try {
			startClient(corbaObjHolderOIE);
			return getCorbaClientOIE();
		} catch (Exception ex) {
			throw ex;
		}
	}

	/**
	 * Get instance of CorbaClientUMH obtained using a current resolution of the name context
	 * 
	 * @return instance of CorbaClientUMH, or null if its object reference cannot be resolved
	 * @throws Exception
	 */
	public UCorbaClientUMH_New refreshCorbaClientUMH() throws Exception {
		try {
			startClient(corbaObjHolderUMH);
			return getCorbaClientUMH();
		} catch (Exception ex) {
			throw ex;
		}
	}

	/**
	 * Get instance of CorbaClientUMHIntf obtained using a current resolution of the name context
	 * 
	 * @return instance of CorbaClientUMHIntf, or null if its object reference cannot be resolved
	 * @throws Exception
	 */
	public UCorbaClientUMHIntf_New refreshCorbaClientUMHIntf() throws Exception {
		try {
			startClientUMHIntf();
			return getCorbaClientUMHIntf();
		} catch (Exception ex) {
			throw ex;
		}
	}

	// /////////////////////////////////////////////////////////////////////////////
	private final CorbaObjHolder corbaObjHolderOIE = new CorbaObjHolder(CorbaObjHolder.TYPE_OIE);
	private final CorbaObjHolder corbaObjHolderUMH = new CorbaObjHolder(CorbaObjHolder.TYPE_UMH);

	/**
	 * <p>
	 * Title: UMH Interface - CorbaObjHolder
	 * </p>
	 * <p>
	 * Description: Structure for holding corba objects relevant to the specified type of connection
	 * </p>
	 * <p>
	 * Copyright: Copyright (c) 2004
	 * </p>
	 * <p>
	 * Company: ST Electronics (Info-Comm Systems) Pte Ltd
	 * </p>
	 * 
	 * @author Tok Meng Yong
	 * @version 6.3
	 */
	class CorbaObjHolder {
		public static final int TYPE_UNKNOWN = 0;
		public static final int TYPE_OIE = 1;
		public static final int TYPE_UMH = 2;
		private int _type = TYPE_UNKNOWN;
		private String _name = "";

		public ORB orb = null;
		public org.omg.PortableServer.POA rootPOA = null;
		public org.omg.PortableServer.POA serverPOA = null;
		public org.omg.CosNaming.NamingContextExt rootNameContextExt = null;
		public final String initRefRootPOA = "RootPOA";
		public final String nameServiceName = "NameService";
		public String serverPOAName = "";
		public String fullContextName_Server = ""; // e.g. "ITRANSPORT/UMH/oi_umh";
		public String fullContextName_Client = "";
		public String fullContextName_ClientUMHIntf = "";

		public final UCorbaServerOIE_New servantOIE = _corbaServerOIE;
		public itransport.oim.corba.OI_UMH serverOIE = null;
		public itransport.umh.corba.UMH_OI clientOIE = null;

		public final UCorbaServerUMH_New servantUMH = _corbaServerUMH;
		public itransport.oim.intf.umh.corba.UMH_ITPT serverUMH = null;
		public itransport.oim.intf.umh.corba.ITPT_UMH clientUMH = null;

		public itransport.oim.intf.umh.corba.UMH_ITPT clientUMHIntf = null;

		/**
		 * Constructor. Also sets the type and serverPOA name for the specified type of connection
		 * 
		 * @param type
		 *            Type of connection
		 */
		public CorbaObjHolder(int type) {
			_type = type;
			_name = (_type == TYPE_OIE) ? "OIE" : ((_type == TYPE_UMH) ? "UMH" : "");
			serverPOAName = (_type == TYPE_OIE) ? "OIECorbaServerPOA"
					: ((_type == TYPE_UMH) ? "UMHCorbaServerPOA" : "");
		}

		/**
		 * Get the content of this class as a string
		 * 
		 * @return string containing the field values stored in an instance of this class
		 */
		@Override
		public String toString() {
			StringBuffer strBuf = new StringBuffer();
			strBuf.append("{ name=" + _name);
			strBuf.append(", type=" + _type);
			strBuf.append(", orb=" + orb);
			strBuf.append(", rootPOA=" + rootPOA);
			strBuf.append(", serverPOA=" + serverPOA);
			strBuf.append(", rootNameContextExt=" + rootNameContextExt);
			strBuf.append(", initRefRootPOA=" + initRefRootPOA);
			strBuf.append(", nameServiceName=" + nameServiceName);
			strBuf.append(", serverPOAName=" + serverPOAName);
			strBuf.append(", fullContextName_Server=" + fullContextName_Server);
			strBuf.append(", fullContextName_Client=" + fullContextName_Client);
			strBuf.append(", fullContextName_ClientUMHIntf=" + fullContextName_ClientUMHIntf);
			strBuf.append(", servantOIE=" + servantOIE);
			strBuf.append(", serverOIE=" + serverOIE);
			strBuf.append(", clientOIE=" + clientOIE);
			strBuf.append(", servantUMH=" + servantUMH);
			strBuf.append(", serverUMH=" + serverUMH);
			strBuf.append(", clientUMH=" + clientUMH);
			strBuf.append(", clientUMHIntf=" + clientUMHIntf + " }");
			return strBuf.toString();
		}

		/**
		 * Clear the corba objects set for this class
		 */
		public void clear() {
			orb = null;
			rootPOA = null;
			serverPOA = null;
			rootNameContextExt = null;
			fullContextName_Server = "";
			fullContextName_Client = "";
			fullContextName_ClientUMHIntf = "";
			serverOIE = null;
			serverUMH = null;
			clientOIE = null;
			clientUMH = null;
			clientUMHIntf = null;
		}

		/**
		 * Check whether this instance is a holder for OIE connection corba objects
		 * 
		 * @return true if this instance is a holder for OIE connection corba objects, false otherwise
		 */
		public final boolean isTypeOIE() {
			return (_type == TYPE_OIE) ? true : false;
		}

		/**
		 * Check whether this instance is a holder for UMH connection corba objects
		 * 
		 * @return true if this instance is a holder for UMH connection corba objects, false otherwise
		 */
		public final boolean isTypeUMH() {
			return (_type == TYPE_UMH) ? true : false;
		}

		/**
		 * Check whether this instance is a holder for unknown type corba objects
		 * 
		 * @return true if this instance is a holder for unknown type corba objects, false otherwise
		 */
		public final boolean isTypeUnknown() {
			return (_type == TYPE_UNKNOWN) ? true : false;
		}

		/**
		 * Get the type name for this instance
		 * 
		 * @return type name for this instance
		 */
		public final String getTypeName() {
			return _name;
		}

		/**
		 * Destroy the server POA stored in this instance
		 * 
		 * @throws Exception
		 */
		private void destroyServerPOA() throws Exception {
			try {
				if (serverPOA != null) {
					serverPOA.destroy(true, true);
				}
			} catch (Exception ex) {
				throw ex;
			}
		}

		/**
		 * Shutdown and destroy the ORB stored in this instance
		 * 
		 * @throws Exception
		 */
		private void destroyORB() throws Exception {
			try {
				if (orb != null) {
					orb.shutdown(true);
				}
			} catch (Exception ex1) {
				// catch exception to ensure ORB is destroyed if shutdown fails
				// DO NOT THROW EXCEPTION HERE!
			}

			try {
				if (orb != null) {
					orb.destroy();
				}
			} catch (Exception ex2) {
				// catch exception to ensure ORB is set to null if destroy fails
				throw ex2;
			}
		}

		/**
		 * Destroy the root name context stored in this instance
		 * 
		 * @throws Exception
		 */
		private void destroyRootContext() throws Exception {
			try {
				if (rootNameContextExt != null) {
					rootNameContextExt.destroy();
				}
			} catch (Exception ex) {
				throw ex;
			}
		}

		/**
		 * Release the root POA manager for the root POA stored in this instance
		 */
		private void releaseRootPOAManager() {
			if (rootPOA != null) {
				rootPOA.the_POAManager()._release();
			}
		}
	}

	/**
	 * Perform the following: 1. Initialise ORB for name server 2. Get root naming context
	 * 
	 * @param holder
	 *            CorbaObjHolder containing information on the type of ORB to start
	 * @throws Exception
	 */
	private void startORB(CorbaObjHolder holder) throws Exception {
		if (holder.orb != null)
			throw new Exception("ORB still running");
		if (holder.isTypeUnknown())
			throw new Exception("Holder " + holder.getTypeName() + " type is unknown");

		Properties p = new Properties();
		p.put("ORBInitRef",
				(holder.isTypeOIE() ? UConfigs.getCORBA_ITPT_ORBInitRef() : UConfigs.getCORBA_UMH_ORBInitRef()));
		p.putAll(PropertiesUtil.getVbrokerProperties());
		p.put("vbroker.se.iiop_tp.host",
				(holder.isTypeOIE() ? UConfigs.getCORBA_ITPT_IIOPTPHost() : UConfigs.getCORBA_UMH_IIOPTPHost()));
		p.put("vbroker.agent.enableLocator", (holder.isTypeOIE() ? UConfigs.getCORBA_ITPT_AgentEnableLocator()
				: UConfigs.getCORBA_UMH_AgentEnableLocator()));
		p.put("borland.enterprise.licenseDir",
				(holder.isTypeOIE() ? UConfigs.getCORBA_ITPT_LicenseDir() : UConfigs.getCORBA_UMH_LicenseDir()));
		p.put("vbroker.orb.enableBiDir",
				(holder.isTypeOIE() ? UConfigs.getCORBA_ITPT_EnableBiDir() : UConfigs.getCORBA_UMH_EnableBiDir()));

		final String stepName = "ORB_" + holder.getTypeName() + " startup ";

		_log.debug("", "ORB initialise with parameters:" + p.toString(), 0);

		// 1. initialise the orb
		String strSuccess = stepName + "(1/2): ORB initialised";
		String strFailure = stepName + "(1/2): Initialise ORB failure";
		try {
			String[] args = new String[0];
			holder.orb = (com.inprise.vbroker.orb.ORB) org.omg.CORBA.ORB.init(args, p);
			_log.debug("", strSuccess, 0);
		} catch (Exception ex1) {
			_log.warn(ex1.toString(), strFailure, 0, ex1);
			throw ex1;
		}

		// 2. get reference to root naming context
		strSuccess = stepName + "(2/2): Obtained root naming context";
		strFailure = stepName + "(2/2): Get root naming context failure";
		try {
			org.omg.CORBA.Object obj = holder.orb.resolve_initial_references(holder.nameServiceName);
			holder.rootNameContextExt = NamingContextExtHelper.narrow(obj);
			_log.debug("", strSuccess, 0);
		} catch (Exception ex2) {
			_log.warn(ex2.toString(), strFailure, 0, ex2);
			throw ex2;
		}
	}

	/**
	 * Perform the following: 1. shutdown serverPOA (if any) 2. shutdown ORB (if any) 3. destroy ORB (if any)
	 * 
	 * @param holder
	 *            CorbaObjHolder instance containing the corba objects to destroy
	 */
	private void stopORB(CorbaObjHolder holder) {
		// 1. shutdown serverPOA (if any)
		// 2. shutdown ORB (if any)
		// 3. destroy ORB (if any)

		_log.debug("", "Ensure ORB_" + holder.getTypeName() + " shutdown started", 0);
		try {
			// deactivate POAManager (etherealise POAs = true, wait for completion = true)
			holder.destroyServerPOA();
			holder.destroyORB();

			// holder.destroyRootContext();
			// holder.releaseRootPOAManager();

			// clear objects in holder
			holder.clear();
			_log.debug("", "Ensure ORB_" + holder.getTypeName() + " shutdown completed", 0);
		} catch (Exception ex1) {
			_log.warn(ex1.toString(), "Ensure ORB_" + holder.getTypeName() + " shutdown failed", 0, ex1);
			_log.exception(ex1);
			// cleanup upon encountering exception will be handled in finally{} block
		} finally {
			try {
				holder.destroyORB();
			} catch (Exception ex) {
			}

			try {
				holder.destroyRootContext();
			} catch (Exception ex2) {
			}

			try {
				holder.releaseRootPOAManager();
			} catch (Exception ex3) {
			}

			holder.clear();
		}
	}

	/**
	 * Start up CorbaServer. Will block if successful, throw exception otherwise.
	 * 
	 * @param holder
	 *            CorbaObjHolder containing information on the type of corba server to start
	 * @throws Exception
	 */
	private void startServer(CorbaObjHolder holder) throws Exception {
		if (holder.orb == null)
			throw new Exception("ORB is not ready");
		if (holder.isTypeUnknown())
			throw new Exception("Holder " + holder.getTypeName() + " type is unknown");

		String strProjectContextName = UConfigs.getContextNameProject();
		String strContextContextName = holder.isTypeOIE() ? UConfigs.getContextNameContextUMHIntf() : UConfigs
				.getContextNameContextITPT();
		String strInterfaceContextName = holder.isTypeOIE() ? UConfigs.getContextNameIntf_OIE_UMHIntf() : UConfigs
				.getContextNameIntf_UMH_UMHIntf();
		holder.fullContextName_Server = strProjectContextName + "/" + strContextContextName + "/"
				+ strInterfaceContextName;

		// log(holder.toString());

		final String stepName = "CorbaServer" + holder.getTypeName() + " initialisation ";

		// 1. Get reference to root poa
		String strSuccess = stepName + "(1/7): Obtained reference to root POA";
		String strFailure = stepName + "(1/7): Get reference to root POA failure";
		try {
			holder.rootPOA = POAHelper.narrow(holder.orb.resolve_initial_references(holder.initRefRootPOA));
			_log.debug("", strSuccess, 0);
		} catch (Exception ex1) {
			_log.warn(ex1.toString(), strFailure, 0, ex1);
			throw ex1;
		}

		// 2. create policies for server poa
		strSuccess = stepName + "(2/7): Created TRANSIENT lifespan policy for server POA";
		strFailure = stepName + "(2/7): Create TRANSIENT lifespan policy failure";
		Policy[] policies = null;
		try {
			policies = new Policy[1];
			policies[0] = holder.rootPOA.create_lifespan_policy(org.omg.PortableServer.LifespanPolicyValue.TRANSIENT);
			_log.debug("", strSuccess, 0);
		} catch (Exception ex2) {
			_log.warn(ex2.toString(), strFailure, 0, ex2);
			throw ex2;
		}

		// 3. create server poa
		strSuccess = stepName + "(3/7): Created server POA";
		strFailure = stepName + "(3/7): Create server POA failure";
		try {
			holder.serverPOA = holder.rootPOA.create_POA(holder.serverPOAName, holder.rootPOA.the_POAManager(),
					policies);
			_log.debug("", strSuccess, 0);
		} catch (Exception ex3) {
			_log.warn(ex3.toString(), strFailure, 0, ex3);
			throw ex3;
		}

		// 4. create servant
		strSuccess = stepName + "(4/7): Created servant object";
		strFailure = stepName + "(4/7): Create servant object failure";
		try {
			byte[] ap_ID = null;
			if (holder.isTypeOIE()) {
				ap_ID = holder.serverPOA.activate_object(holder.servantOIE);
			} else {
				ap_ID = holder.serverPOA.activate_object(holder.servantUMH);
			}
			_log.debug("", strSuccess, 0);
		} catch (Exception ex4) {
			_log.warn(ex4.toString(), strFailure, 0, ex4);
			throw ex4;
		}

		// 5. bind servant to full context name
		strSuccess = stepName + "(5/7): Servant bound to context name " + holder.fullContextName_Server;
		strFailure = stepName + "(5/7): Bind servant to context name " + holder.fullContextName_Server + " failure";
		try {
			String _clName = this.getClass().getName();

			NamingContext nameContextProject = UCorbaUtils.bindContext(_clName, holder.rootNameContextExt, "",
					strProjectContextName);
			NamingContext nameContextContext = UCorbaUtils.bindContext(_clName, nameContextProject,
					strProjectContextName + "/", strContextContextName);
			NameComponent[] ns_name = { new NameComponent(strInterfaceContextName, "") };
			if (holder.isTypeOIE())
				nameContextContext.rebind(ns_name, holder.serverPOA.servant_to_reference(holder.servantOIE));
			else
				nameContextContext.rebind(ns_name, holder.serverPOA.servant_to_reference(holder.servantUMH));
			_log.debug("", strSuccess, 0);
		} catch (Exception ex5) {
			_log.warn(ex5.toString(), strFailure, 0, ex5);
			throw ex5;
		}

		// 6. activate server poa
		strSuccess = stepName + "(6/7): Server POA manager activated";
		strFailure = stepName + "(6/7): Activate server POA manager failure";
		try {
			holder.serverPOA.the_POAManager().activate();
			_log.debug("", strSuccess, 0);
		} catch (Exception ex6) {
			_log.warn(ex6.toString(), strFailure, 0, ex6);
			throw ex6;
		}

		// log(holder.toString());

		// 7. run orb & wait for connection, orb will block until it is shutdown
		strSuccess = stepName + "(7/7): ORB running";
		strFailure = stepName + "(7/7): Run ORB failure";
		try {
			_log.debug("", strSuccess, 0);
			if (holder.isTypeOIE())
				ULinkManager.getInstance().setLinkIntStatus(true);
			else
				ULinkManager.getInstance().setLinkExtStatus(true);
			holder.orb.run();
		} catch (Exception ex7) {
			_log.warn(ex7.toString(), strFailure, 0, ex7);
			throw ex7;
		}
	}

	/**
	 * Resolve the corba object corresponding to the name context for the corba client for UMH Intf
	 * 
	 * @throws Exception
	 */
	public void startClientUMHIntf() throws Exception {
		if (corbaObjHolderUMH.orb == null)
			throw new Exception("ORB is not ready");
		if (corbaObjHolderUMH.isTypeUnknown())
			throw new Exception("Holder UMHIntf type is unknown");

		corbaObjHolderUMH.fullContextName_ClientUMHIntf = UConfigs.getContextNameProject() + "/"
				+ UConfigs.getContextNameContextITPT() + "/" + UConfigs.getContextNameIntf_UMH_UMHIntf();

		final String stepName = "CorbaClientUMHIntf initialisation ";

		// 1. Get object reference corresponding to full context name
		String strSuccess = stepName + "(1/2): Obtained object reference for "
				+ corbaObjHolderUMH.fullContextName_ClientUMHIntf;
		String strFailure = stepName + "(1/2): Cannot get object reference for "
				+ corbaObjHolderUMH.fullContextName_ClientUMHIntf;
		org.omg.CORBA.Object obj = null;
		try {
			obj = UCorbaUtils.resolveObjRef(corbaObjHolderUMH.rootNameContextExt,
					corbaObjHolderUMH.fullContextName_ClientUMHIntf);

		} catch (Exception ex) {
			_log.warn(ex.toString(), strFailure, 0, ex);
			throw ex;
		}
		if (obj != null) {
			_log.debug("", strSuccess, 0);
		} else {
			_log.warn("", strFailure, 0);
			throw new Exception("CorbaClientUMHIntf intialisation failure");
		}

		// 2. Get narrowed UMH_UMHIntf object
		strSuccess = stepName + "(2/2): Narrowed object reference for "
				+ corbaObjHolderUMH.fullContextName_ClientUMHIntf;
		strFailure = stepName + "(2/2): Cannot narrow object reference for "
				+ corbaObjHolderUMH.fullContextName_ClientUMHIntf;
		corbaObjHolderUMH.clientUMHIntf = null;
		_corbaClientUMHIntf.setClient(null);
		try {
			corbaObjHolderUMH.clientUMHIntf = getNarrowedObjRef_ClientUMHIntf();
			_corbaClientUMHIntf.setClient(corbaObjHolderUMH.clientUMHIntf);
		} catch (Exception ex1) {
			_log.warn(ex1.toString(), strFailure, 0, ex1);
			throw ex1;
		}

		if (corbaObjHolderUMH.clientUMHIntf == null) {
			_log.warn("", strFailure, 0);
			throw new Exception("CorbaClientUMHIntf intialisation failure");
		} else {
			_log.debug("", strSuccess, 0);
		}
	}

	// must not be executed from the main thread
	private void startClient(CorbaObjHolder holder) throws Exception {
		if (holder.orb == null)
			throw new Exception("ORB is not ready");
		if (holder.isTypeUnknown())
			throw new Exception("Holder " + holder.getTypeName() + " type is unknown");

		String strContextNameProject = UConfigs.getContextNameProject();
		String strContextNameContext = holder.isTypeOIE() ? UConfigs.getContextNameContextOIE() : UConfigs
				.getContextNameContextUMH();
		String strContextNameInterface = holder.isTypeOIE() ? UConfigs.getContextNameIntf_UMHIntf_OIE() : UConfigs
				.getContextNameIntf_UMHIntf_UMH();
		holder.fullContextName_Client = strContextNameProject + "/" + strContextNameContext + "/"
				+ strContextNameInterface;

		final String stepName = "CorbaClient" + holder.getTypeName() + " initialisation ";

		// 1. Get object reference corresponding to full context name
		String strSuccess = stepName + "(1/2): Obtained object reference for " + holder.fullContextName_Client;
		String strFailure = stepName + "(1/2): Cannot get object reference for " + holder.fullContextName_Client;
		org.omg.CORBA.Object obj = null;
		try {
			obj = UCorbaUtils.resolveObjRef(holder.rootNameContextExt, holder.fullContextName_Client);
		} catch (Exception ex) {
			_log.warn(ex.toString(), strFailure, 0, ex);
			throw ex;
		}
		if (obj != null) {
			_log.debug("", strSuccess, 0);
		} else {
			_log.warn("", strFailure, 0);
			throw new Exception("CorbaClient" + holder.getTypeName() + " intialisation failure");
		}

		// 2. Get narrowed UMH_OI or UMHIntf_UMH object
		strSuccess = stepName + "(2/2): Narrowed object reference for " + holder.fullContextName_Client;
		strFailure = stepName + "(2/2): Cannot narrow object reference for " + holder.fullContextName_Client;
		if (holder.isTypeOIE()) {
			holder.clientOIE = null;
			_corbaClientOIE.setClient(null);
			try {
				holder.clientOIE = getNarrowedObjRef_ClientOIE();
				_corbaClientOIE.setClient(holder.clientOIE);
			} catch (Exception ex1) {
				_log.warn(ex1.toString(), strFailure, 0, ex1);
				throw ex1;
			}
		} else {
			holder.clientUMH = null;
			_corbaClientUMH.setClient(null);
			try {
				holder.clientUMH = getNarrowedObjRef_ClientUMH();
				_corbaClientUMH.setClient(holder.clientUMH);
			} catch (Exception ex2) {
				_log.warn(ex2.toString(), strFailure, 0, ex2);
				throw ex2;
			}
		}

		if ((holder.clientOIE == null) & (holder.clientUMH == null)) {
			_log.warn("", strFailure, 0);
			throw new Exception("CorbaClient" + holder.getTypeName() + " intialisation failure");
		} else {
			_log.debug("", strSuccess, 0);
		}
	}

	private itransport.umh.corba.UMH_OI getNarrowedObjRef_ClientOIE() throws Exception {
		try {
			return itransport.umh.corba.UMH_OIHelper.narrow(UCorbaUtils.resolveObjRef(
					corbaObjHolderOIE.rootNameContextExt, corbaObjHolderOIE.fullContextName_Client));
		} catch (Exception ex) {
			throw ex;
		}
	}

	private itransport.oim.intf.umh.corba.ITPT_UMH getNarrowedObjRef_ClientUMH() throws Exception {
		try {
			return itransport.oim.intf.umh.corba.ITPT_UMHHelper.narrow(UCorbaUtils.resolveObjRef(
					corbaObjHolderUMH.rootNameContextExt, corbaObjHolderUMH.fullContextName_Client));
		} catch (Exception ex) {
			throw ex;
		}
	}

	private itransport.oim.intf.umh.corba.UMH_ITPT getNarrowedObjRef_ClientUMHIntf() throws Exception {
		try {
			return itransport.oim.intf.umh.corba.UMH_ITPTHelper.narrow(UCorbaUtils.resolveObjRef(
					corbaObjHolderUMH.rootNameContextExt, corbaObjHolderUMH.fullContextName_ClientUMHIntf));
		} catch (Exception ex) {
			throw ex;
		}
	}

	/**
	 * Get the implementation of CorbaServerOIE
	 * 
	 * @return implementation of CorbaServerOIE
	 * @throws Exception
	 */
	private itransport.oim.corba.OI_UMH getNarrowedObjRef_ServerOIE() throws Exception {
		try {
			return itransport.oim.corba.OI_UMHHelper.narrow(UCorbaUtils.resolveObjRef(
					corbaObjHolderOIE.rootNameContextExt, corbaObjHolderOIE.fullContextName_Server));
		} catch (Exception ex) {
			throw ex;
		}
	}

	private itransport.oim.intf.umh.corba.UMH_ITPT getNarrowedObjRef_ServerUMH() throws Exception {
		try {
			return itransport.oim.intf.umh.corba.UMH_ITPTHelper.narrow(UCorbaUtils.resolveObjRef(
					corbaObjHolderUMH.rootNameContextExt, corbaObjHolderUMH.fullContextName_Server));
		} catch (Exception ex) {
			throw ex;
		}
	}

	// /////////////////////////////////////////////////////////////////////////////

	// ------------------------------------------------------------------------------
	private void setupLink(CorbaObjHolder holder) {
		if (holder.isTypeUnknown()) {
			_log.warn("", "Holder " + holder.getTypeName() + " type is unknown", 0);
			return;
		}

		// Ensure existing ORB, server and client are shutdown and destroyed
		// 1. setup ORB
		// 2. setup CorbaClientOIE/CorbaClientUMH
		// 3. setup CorbaServerOIE/CorbaServerUMH
		// retry from new thread if any step should fail

		// do not proceed to setup ext link if int link is down
		if (holder.isTypeUMH() && !ULinkManager.getInstance().getLinkIntStatus())
			return;

		// shutdown and destroy any existing ORB
		if (holder.isTypeOIE())
			shutdownLinkInt();
		else
			shutdownLinkExt();

		// do not proceed to setup ext link if int link is down
		if (holder.isTypeUMH() && !ULinkManager.getInstance().getLinkIntStatus())
			return;

		// 1. Setup ORB for itpt/UMH name server
		do {
			try {
				// do not proceed to setup ext link if int link is down
				if (holder.isTypeUMH() && !ULinkManager.getInstance().getLinkIntStatus()) {
					shutdownLinkExt();
					return;
				}

				startORB(holder);
				if (holder.orb != null)
					break;
			} catch (Exception ex) {
				_log.exception(ex);

				stopORB(holder);

				// retry again after timeout period (default 10sec for int link, 60sec for ext link)
				pause(holder.isTypeOIE() ? UConfigs.getEventMgrPeriodConnectToOIE() : UConfigs
						.getEventMgrPeriodConnectToUMH());
			}
		} while (true);

		// 2. Setup CorbaClientOIE/CorbaClientUMH
		try {
			// do not proceed to setup ext link if int link is down
			if (holder.isTypeUMH() && !ULinkManager.getInstance().getLinkIntStatus()) {
				shutdownLinkExt();
				return;
			}

			startClient(holder);
		} catch (Exception ex1) {
			_log.exception(ex1);

			// retry again after timeout period (default 10sec for int link, 60sec for ext link)
			pause(holder.isTypeOIE() ? UConfigs.getEventMgrPeriodConnectToOIE() : UConfigs
					.getEventMgrPeriodConnectToUMH());

			if (holder.isTypeOIE()) {
				new Thread(new Runnable() {
					@Override
					public void run() {
						setupLinkInt();
					}
				}).start();
			} else {
				new Thread(new Runnable() {
					@Override
					public void run() {
						setupLinkExt();
					}
				}).start();
			}
			return;
		}

		// 3. Setup CorbaServerOIE/CorbaServerUMH
		try {
			// do not proceed to setup ext link if int link is down
			if (holder.isTypeUMH() && !ULinkManager.getInstance().getLinkIntStatus()) {
				shutdownLinkExt();
				return;
			}

			startServer(holder);

			// thread will block here if orb is running within startServer()
			// orb has just been shutdown, set link status to false in ULinkManager
			if (holder.isTypeOIE())
				ULinkManager.getInstance().setLinkIntStatus(false);
			else
				ULinkManager.getInstance().setLinkExtStatus(false);
		} catch (Exception ex2) {
			_log.exception(ex2);

			// retry again after timeout period (default 10sec for int link, 60sec for ext link)
			pause(holder.isTypeOIE() ? UConfigs.getEventMgrPeriodConnectToOIE() : UConfigs
					.getEventMgrPeriodConnectToUMH());

			if (holder.isTypeOIE()) {
				new Thread(new Runnable() {
					@Override
					public void run() {
						setupLinkInt();
					}
				}).start();
			} else {
				new Thread(new Runnable() {
					@Override
					public void run() {
						setupLinkExt();
					}
				}).start();
			}
			return;
		}
	}

	public void setupLinkInt() {
		setupLink(corbaObjHolderOIE);
	}

	public void setupLinkExt() {
		setupLink(corbaObjHolderUMH);
	}

	private void shutdownLink(CorbaObjHolder holder) {
		if (holder.isTypeUnknown()) {
			_log.warn("", "Holder " + holder.getTypeName() + " type is unknown", 0);
			return;
		}

		// 1. shutdown serverPOA (if any)
		// 2. shutdown ORB (if any)
		// 3. destroy ORB (if any)

		final String procName = holder.isTypeOIE() ? "Ensure internal link shutdown "
				: "Ensure external link shutdown ";

		_log.debug("", procName + "started", 0);
		try {
			stopORB(holder);
			_log.debug("", procName + "completed", 0);
		} catch (Exception ex1) {
			_log.warn(ex1.toString(), procName + "failed", 0);
			_log.exception(ex1);
		}

		// set link status to false in ULinkManager
		if (holder.isTypeOIE())
			ULinkManager.getInstance().setLinkIntStatus(false);
		else
			ULinkManager.getInstance().setLinkExtStatus(false);
	}

	public void shutdownLinkInt() {
		shutdownLink(corbaObjHolderOIE);
	}

	public void shutdownLinkExt() {
		shutdownLink(corbaObjHolderUMH);
	}

	private void pause(long duration) {
		try {
			Thread.currentThread().sleep(duration);
		} catch (InterruptedException ex) {
		}
	}
	// ------------------------------------------------------------------------------
}