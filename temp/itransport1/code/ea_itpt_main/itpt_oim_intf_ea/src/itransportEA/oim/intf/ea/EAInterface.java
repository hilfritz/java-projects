package itransportEA.oim.intf.ea;

import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.utils.security.SecurityManager;
import itransportEA.oim.intf.ea.util.BeanFactory;
import itransportEA.oim.intf.ea.util.CorbaUtil;
import itransportEA.oim.intf.ea.util.EAProperties;
import itransportEA.oim.intf.ea.util.EAUtil;

public class EAInterface {

	/**
	 * <p>
	 * Title: EAInterface
	 * </p>
	 * <p>
	 * Description: This is the main class of the EMAS Arterial Interface system.
	 * ALl the paramaters all be initialized and loaded,
	 * <p>
	 * the Corba links will be established and all period task engine started.
	 * </p>
	 * <p>
	 * Copyright: Copyright (c) 2010
	 * </p>
	 * <p>
	 * Company: Steria Asia Pte Ltd
	 * </p>
	 * 
	 * @author Rong Ji Lim
	 * @version 0.1
	 */

	private static boolean shutdown = false;

	public static void shutdown() {
		shutdown = true;
	}

	private static Logger logger = Logger.getLogger(EAInterface.class);

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		try {
			if (args == null || args.length != 1) {
				System.exit(0);
			}

			EAProperties.loadEAProperties(args[0]);
			StringBuffer buffer = new StringBuffer();
			buffer.append("------------------------------------------------\n");
			buffer.append("| To Start EA Interface, this Interface is in  |\n");
			buffer.append("| charge of data exchanging between ITransport |\n");
			buffer.append("| and EA ITPMS systems                         |\n");
			buffer.append("------------------------------------------------\n");

			// Initialize security manager
			Map<String, String> validCredentials = new HashMap<String, String>();
			validCredentials.put(EAProperties.getEAITPTUserName(), EAProperties.getEAITPTPassword());
			SecurityManager.createInstance(validCredentials);

			logger.info(buffer.toString());

		} catch (Exception ex) {
			logger.error("Fatal Error, application will exits", ex);
		}

		try {
			startup(); // startup server

			// Wait for shutdown signal
			logger.info("EA Interface started. Waiting for shutdown signal.");
			do {
				Thread.sleep(5000);
			} while (!shutdown);

		} catch (InterruptedException ie) {
			logger.warn("EA Interface interrupted. Application will exit...");

		} catch (Exception ex) {
			logger.error("Fatal Error. Application will exit...", ex);
		}

		// Release
		release();

		logger.info("EA Interface exiting!");
		System.exit(0);

	}

	private synchronized static void startup() throws Exception {

		// Start corba server for OIE
		new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					CorbaUtil.destroyITNaming();

					while (true) {
						try {
							CorbaUtil.getITNamingService().register();
							break;
						} catch (Exception ex) {
							logger.error("Failed to register to I-Transport Naming Service, retry after 2 seconds");
							Thread.sleep(2000);
						}
					}

					CorbaUtil.getITNamingService().run();
				} catch (Exception ex) {
					logger.error("IT Server Startup error", ex);
				}
			}
		}).start();

		// Ping OIE
		BeanFactory.getOIEITClient().ping();

		// Start corba server for EA
		new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					CorbaUtil.destroyEANaming();
					CorbaUtil.getEANamingService().register();
					EAUtil.setEA_NameServer_Status(true);
					CorbaUtil.getEANamingService().run();
				} catch (Exception ex) {
					logger.error("EA Server startup error", ex);
					EAUtil.setEA_NameServer_Status(false);
				}
			}
		}).start();

		// Login to EA
		BeanFactory.getEAITClient().login();
	}

	/**
	 * the method will release resource before exit
	 */
	private static void release() {
		logger.info("EA Interface releasing resources....");

		// disconnect from OIE
		BeanFactory.getOIEITClient().send_LinkDown();

		// release services resource
		CorbaUtil.destroyITNaming();
		CorbaUtil.destroyEANaming();

		// disconnect from EA
		BeanFactory.getEAITClient().logout();

		logger.info("EA Interface resources released!");
	}
}
