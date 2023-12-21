package itransport.oim.oie;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.corba.client.CorbaClientEMAS2;
import itransport.oim.oie.corba.client.CorbaClientERS;
import itransport.oim.oie.corba.client.CorbaClientGLIDE;
import itransport.oim.oie.corba.client.CorbaClientIWs;
import itransport.oim.oie.corba.client.CorbaClientKPE;
import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.corba.client.CorbaClientUMH;
import itransport.oim.oie.corba.server.CorbaServerDEM;
import itransport.oim.oie.corba.server.CorbaServerEA;
import itransport.oim.oie.corba.server.CorbaServerEMAS;
import itransport.oim.oie.corba.server.CorbaServerERP;
import itransport.oim.oie.corba.server.CorbaServerERS;
import itransport.oim.oie.corba.server.CorbaServerGLIDE;
import itransport.oim.oie.corba.server.CorbaServerIW;
import itransport.oim.oie.corba.server.CorbaServerJEye;
import itransport.oim.oie.corba.server.CorbaServerJEye3;
import itransport.oim.oie.corba.server.CorbaServerKPE;
import itransport.oim.oie.corba.server.CorbaServerRIMSRO;
import itransport.oim.oie.corba.server.CorbaServerST;
import itransport.oim.oie.corba.server.CorbaServerSYSAW;
import itransport.oim.oie.corba.server.CorbaServerTCS;
import itransport.oim.oie.corba.server.CorbaServerTrafficScan;
import itransport.oim.oie.corba.server.CorbaServerUMH;
import itransport.oim.oie.db.ope.DB_Client;
import itransport.oim.oie.intf.ea.EALinkRecoveryHandling;
import itransport.oim.oie.intf.rims.RIMSGIS_Server;
import itransport.oim.oie.ip.IP_Executing_Buffer;
import itransport.oim.oie.ir.IRHandling;
import itransport.oim.oie.pp.PP_Executing_Buffer;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.WatchDog_NameServer;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.utils.run.Runn;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: OIE bootstrap class.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 6.28 - 17/07/2008 by H.B.
 */

public class OIEngineMain extends ThreadGroup {
	private static Logger log = Logger.getLogger(OIEngineMain.class);
	private static boolean _shutdown = false;

	@Override
	public void uncaughtException(Thread t, Throwable e) {
		log.error("Un-caughte Exception in thread:" + t.toString() + ", e=" + e.toString());
	}

	// shutdown external interface and Corba Server and exit the program
	public static void shutDown() {
		_shutdown = true;
	}

	private OIEngineMain(String propertiesFile) {
		super("OIEngine Main Thread");
		if (!Configs.loadProperties(propertiesFile)) { // properties must be
														// loaded before doing
														// anything
			log.error("Fatal Error, Load Properties File " + propertiesFile + " Failed");
			System.exit(0);
		}
	}

	private static void orbRun() {
		// because orb.run will block, so we start a new thread to call it
		Thread run = new Thread(new Runnable() {
			@Override
			public void run() {
				log.debug("OIEngineMain.orbRun(), Entering the ORB event loop...\n");
				GlobalVars.orbRun();
			}
		}, "OIEngineMain.orbRun");
		run.start();
	}

	private static boolean initCorbaServers() {
		// init all corba servers for EMAS, GLID, IW, etc.
		try {
			// help to create context path for IWs to avoid the conflict between
			// IWs
			GlobalVars.createOI_IWContext();

			log.info("Init Corba Server IW...");
			CorbaServerIW.init();
			log.info("Init Corba Server IW...done");

			log.info("Init Corba Server EMAS...");
			CorbaServerEMAS.init();
			log.info("Init Corba Server EMAS... done");

			log.info("Init Corba Event Channel...");
			CorbaEventChannel.init();
			log.info("Init Corba Event Channel...done");

			log.info("Init Corba Server ST...");
			CorbaServerST.init();
			log.info("Init Corba Server ST... done");

			log.info("Init Corba Server ERS...");
			CorbaServerERS.init();
			log.info("Init Corba Server ERS... done");

			log.info("Init Corba Server EA...");
			CorbaServerEA.init();
			log.info("Init Corba Server EA... done");

			log.info("Init Corba Server GLIDE...");
			CorbaServerGLIDE.init();
			log.info("Init Corba Server GLIDE...done");

			// next corba servers only need in platform
			if (GlobalVars.isPlatformMode()) {
				log.info("Init Corba Server SYSAW...");
				CorbaServerSYSAW.init();
				log.info("Init Corba Server SYSAW... done");

				log.info("Init Corba Server DEM...");
				CorbaServerDEM.init();
				log.info("Init Corba Server DEM... done");

				log.info("Init Corba Server JEyes...");
				CorbaServerJEye.init();
				log.info("Init Corba Server JEyes... done");

				log.info("Init Corba Server ERP...");
				CorbaServerERP.init();
				log.info("Init Corba Server ERP... done");

				log.info("Init Corba Server Traffic Scan...");
				CorbaServerTrafficScan.init();
				log.info("Init Corba Server Traffic Scan...done");

				log.info("Init Corba Server TCS...");
				CorbaServerTCS.init();
				log.info("Init Corba Server TCS...done");

				log.info("Init Corba Server UMH...");
				CorbaServerUMH.init();
				log.info("Init Corba Server UMH... done");

				log.info("Init Corba Server KPE...");
				CorbaServerKPE.init();
				log.info("Init Corba Server KPE... done");

				log.info("Init Corba Server JEyes...");
				CorbaServerJEye3.init();
				log.info("Init Corba Server JEyes... done");

				log.info("Init Corba Server RIMSRO...");
				CorbaServerRIMSRO.init();
				log.info("Init Corba Server RIMSRO...done");

				if (RIMSGIS_Server.needInit()) {
					log.info("Init Server RIMSGIS...");
					if (RIMSGIS_Server.init()) {
						RIMSGIS_Server.start();
					} else {
						throw new Exception("Init RIMS GIS Server Failed");
					}
					log.info("Init Server RIMSGIS...done");
				}
			}

			// then run corba
			orbRun();
			return true;
		} catch (Exception e) {
			ErrorHandling.CorbaEventError(e);
			return false;
		}
	}

	private static void checkSubSystems() {
		log.info("checkSubSystems()");
		try {

			if (OIEngineMain._shutdown) {
				return;
			}

			log.debug("Check Name Server");
			if (!WatchDog_NameServer.isNameServerOK()) {
				log.error("==>Name Server KO");
				WatchDog_NameServer.waitTillNameServiceOK(); // wait until name
																// service is ok
																// agian
				GlobalVars.resetOrb();
				GlobalVars.init();
				OIEngineMain.initCorbaServers();
				WatchDog_NameServer.setNameServerOK(true);
				WatchDog_NameServer.init();
			} else {
				log.info("Name Server OK");
			}

			if (OIEngineMain._shutdown) {
				return;
			}

			log.debug("Check Event Channel");
			if (!CorbaEventChannel.isReady()) {
				log.error("==>Event Channel KO");
				CorbaEventChannel.init();
			} else {
				log.info("Event Channel OK");
			}

			if (OIEngineMain._shutdown) {
				return;
			}

			log.debug("Check CorbaClientEMAS2");
			if (!CorbaClientEMAS2.isReady()) {
				log.error("==>CorbaClientEMAS2 KO");
				if (CorbaClientEMAS2.init()) {
					ErrorHandling.EMAS2CorbaReady();
					IRHandling.synWithEMAS();
				}
			} else {
				CorbaClientEMAS2.OE_Ping();
				log.info("CorbaClientEMAS2 OK");
			}

			if (OIEngineMain._shutdown) {
				return;
			}

			log.debug("Check CorbaClientEMAS");
			if (!CorbaClientEMAS.isReady()) {
				log.error("==>CorbaClientEMAS KO");
				if (CorbaClientEMAS.init()) {
					ErrorHandling.EMASCorbaReady();
				}
			} else { // if ready, ping it
				CorbaClientEMAS.OE_Ping();
				log.info("CorbaClientEMAS OK");
			}

			if (OIEngineMain._shutdown) {
				return;
			}

			log.debug("Check DB");
			if (DB_Client.ping()) {
				SystemStatusHandling.DBLinkup();
				log.info("DB OK");
			} else {
				SystemStatusHandling.DBLinkDown();
				log.error("==>DB KO");
			}

			if (OIEngineMain._shutdown) {
				return;
			}

			log.debug("Check CorbaClientIWs");
			CorbaClientIWs.checkIWCorbaReady();
			log.debug("Check CorbaClientIWs Done");

			log.debug("Check ST Interface");
			if (!CorbaClientST.isReady()) {
				log.error("==>CorbaClientST KO");
				if (CorbaClientST.init()) {
					ErrorHandling.STInterfaceCorbaReady();
					IRHandling.synWithST();
				}
			} else {
				CorbaClientST.OS_Ping();
				log.info("ST Interface OK");
			}

			log.debug("Check CorbaClientGLIDE");

			// For Glide Testing only
			if (!CorbaClientGLIDE.isReady()) {
				log.error("==>CorbaClientGLIDE KO");
				if (CorbaClientGLIDE.init()) {
					ErrorHandling.GLIDECorbaReady();
				}
			} else {
				CorbaClientGLIDE.OG_Ping();
				log.info("CorbaClientGLIDE OK");
			}

			/***
			 * 19/12/2010 STERIA MTAN RP147 EA Enhancement
			 */
			log.debug("Check EA Interface");
			if (SystemStatusHandling.isEAInterfaceStatusGood()) {
				if (CorbaClientEA.OI_EA_Ping() == GlobalVars.RETURN_SUCCESS) {
					IRHandling.synWithEA();
					log.info("EA Interface OK");
				} else {
					log.warn("EA Interface OK, but ping returned FAIL");
				}
			} else {
				log.error("==>CorbaClientEA KO");
				if (CorbaClientEA.init()) {
					if (CorbaClientEA.OI_EA_Ping() == GlobalVars.RETURN_SUCCESS) {
						IRHandling.synWithEA();
					} else {
						log.warn("EA ping returned FAIL");
					}
				}
			}

			// fallback connection not ready does not affect platform operation,
			// instead, we re-try to init it
			if (OIEngineMain._shutdown) {
				return;
			}

			// other clients only need for platform
			if (GlobalVars.isPlatformMode()) {
				if (OIEngineMain._shutdown) {
					return;
				}

				log.debug("Check DEM");
				log.info("Check DEM is it restart be update IR = " + CorbaClientDEM.isRestartByUpdateIr());
				if (!CorbaClientDEM.isReady()) {
					log.error("==>DEM KO");
					if(!CorbaClientDEM.isRestartByUpdateIr()){
						if (CorbaClientDEM.init()) {
							ErrorHandling.DEMCorbaReady();
						}
					}
				} else {
					CorbaClientDEM.OD_Ping();
					log.info("DEM OK");
				}

				if (OIEngineMain._shutdown) {
					return;
				}

				log.debug("Check KPE Interface");
				if (!CorbaClientKPE.isReady()) {
					log.info("Check KPE Interface");
					if (CorbaClientKPE.init()) {
						ErrorHandling.KPEInterfaceCorbaReady();
					}
				} else {
					CorbaClientKPE.OK_Ping();
					log.info("KPE Interface OK");
				}

				if (OIEngineMain._shutdown) {
					return;
				}

				log.debug("Check UMH Interface");
				if (!CorbaClientUMH.isReady()) {
					log.error("==>UMH KO");
					if (CorbaClientUMH.init()) {
						ErrorHandling.UMHInterfaceCorbaReady();
					}
				} else {
					CorbaClientUMH.OU_Ping();
					log.info("UMH Interface OK");
				}

				if (OIEngineMain._shutdown) {
					return;
				}

				log.debug("Check ERS Interface");
				if (!CorbaClientERS.isReady()) {
					log.error("==>CorbaClientERS KO");
					if (CorbaClientERS.init()) {
						ErrorHandling.ERSInterfaceCorbaReady();
					}
				} else {
					CorbaClientERS.OI_ERS_Ping();
					log.info("ERS Interface OK");
				}

				if (OIEngineMain._shutdown) {
					return;
				}

				// fallback connection not ready does not affect platform
				// operation, instead, we re-try to init it
//				log.info("Check Fallback DB Connection");
//				if (!DB_Connection.isFallbackDBReady()) {
//					SystemStatusHandling.FallbackDBLinkDown();
//				} else {
//					if (DB_Client.ping_FB())
//						SystemStatusHandling.FallbackDBLinkup();
//					else
				// Since FB has been removed, let it up at all time
				SystemStatusHandling.FallbackDBLinkup();
//				}
//				log.info("Check Fallback DB Connection Done");

				if (OIEngineMain._shutdown) {
					return;
				}

			} // if(isPlatformMode())
		} // try
		catch (Exception e) {
			ErrorHandling.MiscError(e);
		}
	}

	private static void createStartTimeFile() throws IOException {
		File fStart = new File(Configs.getStartTimeFileName());
		if (fStart.exists()) {
			fStart.delete();

		}
		fStart.createNewFile();
		FileWriter w = new FileWriter(fStart);
		w.write(String.valueOf(System.currentTimeMillis() / 1000));
		w.close();
	}

	private static void createEndTimeFile() {
		try {
			File fEnd = new File(Configs.getEndTimeFileName());

			if (fEnd.exists()) {
				fEnd.delete();

			}
			fEnd.createNewFile();
			FileWriter w = new FileWriter(fEnd);
			w.write(String.valueOf(System.currentTimeMillis() / 1000));
			w.close();
		} catch (Exception e) {
			log.error(e);
		}
	}

	/**
	 * entry point of OIEngine
	 * 
	 * @param args String[], passed in as the name of properties file
	 */
	public static void main(String[] args) {
		if (args.length < 1) {
			log.error("Fatal Error, No PropertyFile Specified.");
			return;
		}

		/*
		 * try { ServerSocket serverSocket = new ServerSocket(11111); } catch
		 * (BindException exc) { // Another process is listening on that port. //
		 * Probably anoher instance of our app.
		 * System.out.println("Fatal error, Another OIE Instance is Active."); } catch
		 * (IOException exc) { // could not listen on that port for some other reason }
		 * 
		 * // If we get here, no other app is listening on the port, so // so no other
		 * instance of this app is running.
		 * 
		 * // When the app ends, the socket will be released
		 */

		new OIEngineMain(args[0]);
		Runn.createInstance(Configs.getTreadPoolSize());

		log.info("main() Start, args[0]=" + args[0]);

		// call GlobalVars.init() before any corba and database function
		log.debug("GlobalVars.init()...");
		if (!GlobalVars.init()) {
			log.error("Fatal Error, Init Global Variables Failed.");
			System.exit(0);
		}
		log.info("GlobalVars.init()... Done");

		log.info("OIE Server Startup...");

		// read database to init buffer
		try {
			log.info("createStartTimeFile()...");
			createStartTimeFile();
			log.info("createStartTimeFile()... Done");

			log.info("GlobalVars.initData()...");
			GlobalVars.initData();
			log.info("GlobalVars.initData()... Done");

			log.info("EALinkRecoveryPastDataHandling.init()...");
			EALinkRecoveryHandling.init();
			log.info("EALinkRecoveryPastDataHandling.init()... Done");

		} catch (IOException e) {
			log.error(e);
			System.exit(0);
		} catch (Exception e) {
			log.error("Fatal error, Initialize GlobalVars Failed.", e);
			GlobalVars.shutdownOrb(false);
			GlobalVars.clear();
			System.exit(0);
		}

		// init corba server and event channel
		log.info("initCorbaServers()...");
		if (!initCorbaServers()) {
			log.error("Fatal error, Initialize Corba Servers Failed.");
			GlobalVars.shutdownOrb(false);
			GlobalVars.clear();
			System.exit(0);
		}
		log.info("initCorbaServers()... Done");

		// Watch dog for naming server to see if the naming service is down
		// this function should be called after corba servers init finished
		try {
			log.info("WatchDog_NameServer.init()...");
			WatchDog_NameServer.init();
			log.info("WatchDog_NameServer.init()... Done");
		} catch (Exception e) {
			log.error("Fatal error, Initialize WatchDog Of Corba Server Failed.", e);
			GlobalVars.shutdownOrb(false);
			GlobalVars.clear();
			System.exit(0);
		}

		// loop to see if any client need to be initialized
		int sleepTime = Configs.getMainSleepTime();
		while (!OIEngineMain._shutdown) {
			try {
				checkSubSystems();
				PP_Executing_Buffer.removeOutdatedData(); // Nov. 26, 2004, Chen
															// Gang
				IP_Executing_Buffer.removeOutdatedData(); // Nov. 26, 2004, Chen
															// Gang
				log.info("checkSubSystems() End");
			} catch (Throwable e) {
				log.error("Error Encountered during the rountine checking for OIE status", e);
			}

			try {
				Thread.sleep(1000 * sleepTime);
			} catch (InterruptedException e) {
			}
		} // while

		// if shutdown OIE, shutdown orb
		GlobalVars.shutdownOrb(false);
		GlobalVars.clear();

		createEndTimeFile();
		System.exit(0); // This is to force kill all currently running threads.
	}
}
