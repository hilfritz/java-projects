package itransport.oim.glideintf;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContext;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Registers ManualMapMatching Receiver to OIEngine Naming Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author Ravi
 * @version 1.0, 12 Jan 2004
 */

public class ManualMapMatching {

	private static boolean _ready;
	private static Logger _log = Logger.getLogger(ManualMapMatching.class);

	public ManualMapMatching() {
	}

	public static boolean isReady() {
		return _ready;
	}

	/**
	 * Initialises ManualMapMatching if GlideInterface is Connected to OIEngine as
	 * Client
	 */
	public static void init() {
		try {
			POA poa = POAHelper.narrow(GlobalVars.getORBForOIE().resolve_initial_references("RootPOA"));
			org.omg.CORBA.Object objRef = GlobalVars.getORBForOIE().resolve_initial_references("NameService");
			NamingContextExt ctx = NamingContextExtHelper.narrow(objRef);

			// Create servant and register it with the ORB
			ManualMapMatchReciever mapMatchImpl = new ManualMapMatchReciever();
			// Activate the servant
			poa.activate_object_with_id(Configs.getProjectContextName().getBytes(), mapMatchImpl);
			NamingContext projectContext = bindContext(ctx, Configs.getProjectContextName());
			NamingContext glideContext = bindContext(projectContext, Configs.getGlideContextName());
			NameComponent[] ns_name = { new NameComponent(Configs.getManualMapMatchContext(), "") };
			glideContext.rebind(ns_name, poa.servant_to_reference(mapMatchImpl));
			_log.info("Bound MaualMapMatchContext on OI Naming Server");

			// activate servant
			poa.the_POAManager().activate();
			// if no exception set _init to true
			_ready = true;
			_log.info("ManualMapMatching Receiver Initialised");
			// run orb
			runORB();
		} catch (Exception e) {
			_log.error(e);
			_ready = false;
		}
	}

	/**
	 * Runs ORB in a separate thread as it blocks process
	 */
	private static void runORB() {
		GlobalVars.runORBForOIE();
	}

	/**
	 * Binds ManualMapMatching Object in to the OIENaming Server
	 * 
	 * @param parentContext
	 * @param contextName
	 * @return
	 */
	public static org.omg.CosNaming.NamingContext bindContext(org.omg.CosNaming.NamingContext parentContext,
			String contextName) {
		NameComponent[] ns_name = { new NameComponent(contextName, "") };
		int num = 1;
		while (num <= 3) {
			try {
				org.omg.CORBA.Object obj = parentContext.resolve(ns_name);
				return org.omg.CosNaming.NamingContextHelper.narrow(obj);
			} catch (Exception e) {
				_log.error(e);
			}
			NamingContext newContext = null;
			try {
				newContext = parentContext.bind_new_context(ns_name);
				return newContext;
			} catch (Exception e) {
				_log.error("Error occured " + num + " time", e);
			}
			num++;
		} // while close
		_log.error("ManualMapMatching.bindContext(), Fatal Error, Cannot Bind Context, Program Exit");
		System.exit(0);
		return null;
	}

	public static void releaseResources() {
		GlobalVars.shutdownORBForOIE();
		_ready = false;
	}

}
