package itransport.oim.intf.st;

import itransport.oim.intf.st.util.BeanFactory;
import itransport.oim.intf.st.util.Constant;
import itransport.oim.intf.st.util.CorbaUtil;
import itransport.oim.intf.st.util.EquipStatusTask;
import itransport.oim.intf.st.util.STProperties;
import itransport.oim.intf.st.util.STUtil;
import itransport.utils.DB_Connection;
import itransport.utils.exception.LinkException;
import itransport.utils.security.SecurityManager;

import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: STInterface
 * </p>
 * <p>
 * Description: This is the main class of the Short Tunnel Interface system. ALl the paramaters all be initialized and
 * loaded,
 * <p>
 * the Corba links will be established and all period task engine started.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Huang Bo
 * @version 6.2 1. new Alarm field "CALLER_ORIGIN" added for MJR 94 - 06/05/2008 by H.B.
 */

public class STInterface {
	// log4j system properties key value
	private final static String FETAL_ERROR = "[STInterface]Fetal Error, application will exits";

	private static Logger log = Logger.getLogger(STInterface.class);

	/**
	 * Main class of the STInterface.
	 * <p>
	 * the log4j will be loaded and configure here
	 * 
	 * @param args
	 *            the System argumemnt, this will indicate the path of system property file.
	 */
	public static void main(final String[] args) {
		try {
			if ((args == null) || (args.length != 1)) {
				// Logger.getLogger(Constant.LOG_DOMAIN_NAME).info("[STInterface]Parameters passed in are wrong, application exits");
				System.exit(0);
			}

			STProperties.loadSTProperties(args[0]);
			final StringBuffer buffer = new StringBuffer("\n------------------------------------------------\n");
			buffer.append("| To Start ST Interface, this Interface is in  |\n");
			buffer.append("| charge of data exchanging between ITransport |\n");
			buffer.append("| and ST ITPMS systems                         |\n");
			buffer.append("------------------------------------------------\n");

			log.info(buffer.toString());

			// Initialize security manager
			Map<String, String> validCredentials = new HashMap<String, String>();
			validCredentials.put(STProperties.getSTITPTUserName(), STProperties.getSTITPTPassword());
			SecurityManager.createInstance(validCredentials);

			log.info("Init DB Connection pools...");
			DB_Connection.initPool(DB_Connection.CONN.OPE, STProperties.getOpeDBURL(), STProperties.getOpeDBUserName(),
					STProperties.getOpeDBPassword(), Constant.MAX_DB_CONN_POOL_SIZE);

			DB_Connection.initPool(DB_Connection.CONN.HIST, STProperties.getHistoryDBURL(),
					STProperties.getHistoryDBUserName(), STProperties.getHistoryDBPassword(),
					Constant.MAX_DB_CONN_POOL_SIZE);
			
			log.info("Init EquipStatusTask...");
			EquipStatusTask.init();

		} catch (final Exception ex) {
			log.info(FETAL_ERROR, ex);
		}

		try {
			startup(); // startup server

		} catch (final Exception ex) {
			log.info(FETAL_ERROR, ex);
			exit();
		}
	}

	/**
	 * ST Interface startup, the following is the steps :
	 * <p>
	 * 1. startup OI Corba Server
	 * <p>
	 * 2. startup ST Interface Corba Server
	 * <p>
	 * 3. startup ST Interface client for OI
	 * <p>
	 * 4. startup ST Interface client for ST System
	 * <p>
	 * 
	 * @throws {@link LinkException} handel all the links fault
	 */
	public synchronized static void startup() throws LinkException {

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
							log.error("Failed to register to I-Transport Naming Service, retry after 2 seconds");
							Thread.sleep(2000);
						}
					}
					
					CorbaUtil.getITNamingService().run();
				} catch (Exception ex) {
					log.error("IT Server Startup error", ex);
				}
			}
		}).start();

		// Ping OIE
		BeanFactory.getOIEITClient().ping();

		// Start corba server for ST
		new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					CorbaUtil.destroySTNaming();
					CorbaUtil.getSTNamingService().register();
					STUtil.setST_NameServer_Status(true);
					CorbaUtil.getSTNamingService().run();
				} catch (Exception ex) {
					log.error("ST Server startup error", ex);
					STUtil.setST_NameServer_Status(false);
				}
			}
		}).start();

		// Login to EA
		BeanFactory.getSTITClient().login();
	}

	/**
	 * the method will release resource before exit
	 */
	public static void release() {
		CorbaUtil.destroyITNaming(); // release services resource
		CorbaUtil.destroySTNaming();
	}

	/**
	 * ST Interface exit function
	 */
	public static void exit() {
		log.info("[STInterface] ST Interface shut down!");
		release();
		System.exit(0);
	}
}