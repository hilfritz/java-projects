package itransport.tim.gui;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is the TI-Hub main thread.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang DongYun
 * @version 1.0
 */

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.UIManager;

import itransport.sysaw.corba.SYS_TIMImpl;
import itransport.tcserver.wstrafinfo.WebServerTrafInfoCons;
import itransport.tim.TiHubCorbaServerThread;
import itransport.tim.TiHubDISSDispatchIncidentSupplier;
import itransport.tim.TiHubDISSEaTrafficSupplier;
import itransport.tim.TiHubDISSIncidentSupplier;
import itransport.tim.TiHubDISSPgsCmsSupplier;
import itransport.tim.TiHubDISSTrafficSupplier;
import itransport.tim.TiHubEaTTSupplier;
import itransport.tim.TiHubEaTravelTimeThread;
import itransport.tim.TiHubEstiTrafficSupplier;
import itransport.tim.TiHubFusedDataToKPEThread;
import itransport.tim.TiHubFusedSpeedToEAThread;
import itransport.tim.TiHubMappingUpdateThread;
import itransport.tim.TiHubMonitorDISSThread;
import itransport.tim.TiHubMonitorSIMThread;
import itransport.tim.TiHubMonitorTEMThread;
import itransport.tim.TiHubMonitorWEBThread;
import itransport.tim.TiHubNSMonitorThread;
import itransport.tim.TiHubObjectQueue;
import itransport.tim.TiHubRemoveIPAPThread;
import itransport.tim.TiHubSendIncidentThread;
import itransport.tim.TiHubSendJuncIncidentThread;
import itransport.tim.TiHubSendObjectToSIMThread;
import itransport.tim.TiHubSocket;
import itransport.tim.TiHubSocketWriter;
import itransport.tim.TiHubTSTrafficMeasureDataThread;
import itransport.tim.TiHubTTSupplier;
import itransport.tim.TiHubTravelTimeThread;
import itransport.tim.TiHubUpdateEstiTrafficDataThread;
import itransport.tim.TiHubUserInterface;
import itransport.tim.TiHubWEBIncidentSupplier;
import itransport.tim.TiHubWEBTrafficSupplier;
import itransport.tim.TiHubWriteActivatedIPThread;
import itransport.tim.TiHubWriteCurrDBThread;
import itransport.tim.TiHubWriteERPDataThread;
import itransport.tim.TiHubWriteGLIDEDetectorDataThread;
import itransport.tim.TiHubWriteHistTrafficDataThread;
import itransport.tim.TiHubWriteIPThread;
import itransport.tim.TiHubWriteTSDataThread;
import itransport.tim.common.TiHubCommon;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.dem.corba.OIE_DEMImpl;
import itransport.tim.dem.corba.TEM_DEMImpl;
import itransport.tim.incident.IncidentDataSynchronization;
import itransport.tim.nea.TiHubNEA24HrForeCastThread;
import itransport.tim.nea.TiHubNEA2HrNowCastThread;
import itransport.tim.nea.TiHubNEA4DaysOutlookThread;
import itransport.tim.nea.TiHubNEAAmbientPSIThread;
import itransport.tim.nea.TiHubNEAWeatherDataThread;
import itransport.tim.pub.PubCCTVInfoSynchronizationThread;
import itransport.tim.sms.TiHubUMHSMSInDataThread;
import itransport.tim.utils.TiHubConstant;
import itransport.tim.utils.TiHubUtility;
import itransport.tim.visibroker.TiHubVBJUtility;

import org.apache.log4j.Logger;

public class TiHubApp {
	private static final Logger log = Logger.getLogger(TiHubApp.class);
	
	private static boolean packFrame = false;

	public static boolean isPackFrame() {
		return packFrame;
	}

	public static void setPackFrame(final boolean packFrame) {
		TiHubApp.packFrame = packFrame;
	}

	/** default constructor */
	public TiHubApp() {
	}

	/** init the TI-Hub GUI */
	public static void init() {

		final TiHubFrame frame = new TiHubFrame();

		// Container panel = new DEMUserInterface();
		// frame.getContentPane().add(panel,BorderLayout.CENTER);
		// frame.getContentPane().add(DEMUserInterface.getUserInterface(), BorderLayout.CENTER);
		// Container panel = new TestPanel();
		// panel.add(new JLabel("BullsEye!", SwingConstants.CENTER), BorderLayout.CENTER);
		// frame.getContentPane().add(panel, BorderLayout.CENTER);

		frame.getContentPane().add(TiHubUserInterface.getUserInterface(), BorderLayout.CENTER);

		// Validate frames that have preset sizes
		// Pack frames that have useful preferred size info, e.g. from their layout

		if (packFrame) {
			frame.pack();
		} else {
			frame.validate();
		}

		// Center the window

		final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		final Dimension frameSize = frame.getSize();
		if (frameSize.height > screenSize.height) {
			frameSize.height = screenSize.height;
		}
		if (frameSize.width > screenSize.width) {
			frameSize.width = screenSize.width;
		}
		frame.setLocation((screenSize.width - frameSize.width) / 2, (screenSize.height - frameSize.height) / 2);
		frame.setVisible(true);

	}

	// Main method
	public static void main(final String[] args) {
		try {
			log.info("******************************");
			log.info("Starting TI-HUB app ....");
			log.info("******************************");

			// ST 05/01/2010: init TiHubObjectQueue()
			TiHubCommon.setDissDispatchIncidentList(new TiHubObjectQueue());

			// TiHubCommon.setErrorLog(new TiHubErrorQueue());
			// TiHubCommon.getErrorLog().write("TI-HUB app restarted");
			if (args.length < 1) {
				log.info("Usage: i-transprot.tim.TiHubApp <TiHub property file name>");
				System.exit(0);
			}

			TiHubCommon.setPropertyFile(args[0]);

			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
			TiHubApp.init();
			TiHubUtility.setTimeZone();

			TiHubCommonCorba.setWebServerTrafInfoCons(new WebServerTrafInfoCons[TiHubConstant.getNoWebServer()]);
			for (int i = 0; i < TiHubConstant.getNoWebServer(); i++) {
				TiHubCommonCorba.getWebServerTrafInfoCons()[i] = null;
			}

			int delay = TiHubConstant.getDelay(TiHubConstant.getDataDisseminateInterval());
			new TiHubWEBTrafficSupplier(delay).start();

			if (TiHubConstant.getSendTrafficDataToDissem().equals("Y")) {

				new TiHubDISSTrafficSupplier(delay).start();
			} else {
				if (TiHubConstant.getSendTrafficDataToDissem().equals("N")) {
					log.info("SEND_TRAFFICDATA_TO_DISSEM is disabled, not sending to Dissem");
				}
				if (TiHubConstant.getEmasBlocked().equals("Y")) {
					log.info("Traffic Measure: EMAS blocked, not sending to Dissem");
				}
			}
			log.info("TiHubTrafficSupplier delay: " + delay / 1000 + " seconds");

			// delay = TiHubConstant.getDelay(TiHubConstant.getTEMDataInterval());
			// ST 07/07/2010: TEM traffic supplier was used for AID. No more in use
			// new TiHubTEMTrafficSupplier(delay).start();
			// log.info("TiHubTEMTrafficSupplier delay: " + delay / 1000 + " seconds");
			delay = TiHubConstant.getDelay(TiHubConstant.getFusedDataCurrStoreInterval());
			new TiHubWriteCurrDBThread(delay).start();

			log.info("TiHubWriteCurrDB delay: " + delay / 1000 + " seconds");
			delay = TiHubConstant.getDelay(TiHubConstant.getIncidentPeriod());
			new TiHubWEBIncidentSupplier(delay).start();

			new TiHubDISSIncidentSupplier(delay).start();
			log.info("TiHubIncidentSupplier delay: " + delay / 1000 + " seconds");

			delay = TiHubConstant.getDelay(TiHubConstant.getFusedDataStoreInterval());
			new TiHubWriteHistTrafficDataThread(delay).start();

			if (TiHubConstant.getEstiamteThreadRunning()) {
				new TiHubUpdateEstiTrafficDataThread(delay).start();
				log.info("TiHubUpdateEstiTrafficDataThread delay: " + delay / 1000 + " seconds");
				delay = TiHubConstant.getDelay(TiHubConstant.getEstDataUpdatePeriod());
				new TiHubEstiTrafficSupplier(delay).start();
				log.info("TiHubEstiTrafficSupplier delay: " + delay / 1000 + " seconds");
			}

			log.info("Start TiHubMappingUpdateThread");
			new TiHubMappingUpdateThread().start();

			// log.info("TiHubMappingUpdateThread delay: "+delay/1000+" seconds");
			log.info("Start TiHubWriteActivatedIPThread");
			new TiHubWriteActivatedIPThread().start();

			// new TiHubWriteEMASDataThread().start();
			log.info("Start TiHubWriteERPDataThread");
			new TiHubWriteERPDataThread().start();

			log.info("Start TiHubWriteGLIDEDetectorDataThread");
			new TiHubWriteGLIDEDetectorDataThread().start();
			// new TiHubWriteGLIDESMDThread().start();

			log.info("Start TiHubWriteIPThread");
			new TiHubWriteIPThread().start();
			// new TiHubWriteJEYESDataThread().start();
			log.info("Start TiHubWriteTSDataThread");
			new TiHubWriteTSDataThread().start();
			
			log.info("Start TiHubTSTrafficMeasureDataThread");
			new TiHubTSTrafficMeasureDataThread().start();

			log.info("Start TiHubSendIncidentThread");
			new TiHubSendIncidentThread().start();

			// ST 17/08/2010: added for RP147
			log.info("Start TiHubSendJuncIncidentThread");
			new TiHubSendJuncIncidentThread().start();

			log.info("Start TiHubSendObjectToSIMThread");
			new TiHubSendObjectToSIMThread().start();
			// socket

			log.info("Start TiHubSocket");
			new TiHubSocket().start();

			log.info("Start TiHubSocketWriter");
			new TiHubSocketWriter().start();
			// remove TEM plan & activated plan from hist DB for all the simulated IR

			log.info("Start TiHubRemoveIPAPThread");
			new TiHubRemoveIPAPThread(0).start();
			// added for KPE
			log.info("Start TiHubTravelTimeThread (for KPE)");
			new TiHubTravelTimeThread().start();

			log.info("Start TiHubTTSupplier (for KPE)");
			new TiHubTTSupplier().start();

			log.info("Start TiHubFusedDataToKPEThread");
			new TiHubFusedDataToKPEThread().start();

			//

			// added by WDY on 20090625 for MJR#134
			log.info("Start TiHubDISSDispatchIncidentSupplier");
			new TiHubDISSDispatchIncidentSupplier().start();
			//

			// ST 22/09/2010: added for RP147-EA
			log.info("Start TiHubEATravelTimeThread");
			new TiHubEaTravelTimeThread().start();

			log.info("Start TiHubEATTSupplier");
			new TiHubEaTTSupplier().start();

			log.info("Start TiHubFusedDataToEAThread");
			new TiHubFusedSpeedToEAThread().start();

			if (TiHubConstant.getSendTrafficDataToDissem().equals("Y") && TiHubConstant.getEaBlocked().equals("N")) {
				delay = TiHubConstant.getDelay(TiHubConstant.getEaDataDisseminateInterval());
				new TiHubDISSEaTrafficSupplier(delay).start();
			} else {
				if (TiHubConstant.getSendTrafficDataToDissem().equals("N")) {
					log.info("SEND_TRAFFICDATA_TO_DISSEM is disabled, not sending to Dissem");
				}
				if (TiHubConstant.getEaBlocked().equals("Y")) {
					log.info("Traffic Measure: EA blocked, not sending to Dissem");
				}

			}

			// init the pgs area table
			TiHubCommon.initPgsAreas();
			log.info("Start TiHubDISSPgsCmsSupplier");

			if (TiHubConstant.getSendPGSInfoToDissem().equals("Y")) {

				delay = TiHubConstant.getDelay(TiHubConstant.getPgsInterval());
				new TiHubDISSPgsCmsSupplier(delay).start();
			} else {
				log.info("PGS Info: SEND_PGSINFO_TO_DISSEM is disabled, not sending to Dissem");
			}
			
			if (TiHubConstant.isNEAMQRetrieval()) {
				log.info("Start TiHubNEAWeatherDataThread and TiHubNEAAmbientPSIThread");
				new TiHubNEAWeatherDataThread().start();
				new TiHubNEAAmbientPSIThread().start();
				new TiHubNEA4DaysOutlookThread().start();
				new TiHubNEA2HrNowCastThread().start();
				new TiHubNEA24HrForeCastThread().start();
			} else {
				log.info("NEA MQ Retrieval is disabled");
			}
			
			if(TiHubConstant.isPUB_CCTV_SYNC_ENABLE()){
				log.info("Start PubCCTVInfoSynchronizationThread.");
				new PubCCTVInfoSynchronizationThread().start();
			} else {
				log.info("PubCCTVInfoSynchronizationThread is disabled.");
			}
			
			log.info("Start TiHubUMHSMSInDataThread.");
			new TiHubUMHSMSInDataThread().start();

			log.info("Start IncidentSync");
			new IncidentDataSynchronization().start();
			
			// initialize the orb
			log.info("Initialize the orb");

			TiHubVBJUtility.getOrb();
			// init naming service
			log.info("Initialize the naming service");
			TiHubVBJUtility.initNameService();
			// obtain the reference of poa
			log.info("Obtain the reference of poa");

			TiHubCommonCorba.setRootPoa(org.omg.PortableServer.POAHelper.narrow(TiHubCommonCorba.getOrb()
					.resolve_initial_references("RootPOA")));
			log.info("Create policies");

			final org.omg.CORBA.Policy[] my_policies = { TiHubCommonCorba.getRootPoa().create_lifespan_policy(
					org.omg.PortableServer.LifespanPolicyValue.PERSISTENT) };
			// create a new poa
			log.info("Create new POA");
			final org.omg.PortableServer.POA my_poa = TiHubCommonCorba.getRootPoa().create_POA("tihub_poa",
					TiHubCommonCorba.getRootPoa().the_POAManager(), my_policies);

			// for OIE_DEM interface
			log.info("Create OIE_DEM interface");
			final OIE_DEMImpl my_oie_servant = new OIE_DEMImpl();
			my_poa.activate_object(my_oie_servant);
			TiHubCommonCorba.setMyOIEObj(my_oie_servant._this(TiHubCommonCorba.getOrb()));

			// for TEM_DEM interface
			log.info("Create TEM_DEM interface");
			final TEM_DEMImpl my_tem_servant = new TEM_DEMImpl();
			my_poa.activate_object(my_tem_servant);
			TiHubCommonCorba.setMyTEMObj(my_tem_servant._this(TiHubCommonCorba.getOrb()));

			// for SYS_DEM interface
			log.info("Create SYS_DEM interface");
			final SYS_TIMImpl my_sys_servant = new SYS_TIMImpl();
			my_poa.activate_object(my_sys_servant);
			TiHubCommonCorba.setMySysObj(my_sys_servant._this(TiHubCommonCorba.getOrb()));

			// init corba server
			log.info("Init corba server");
			TiHubCommonCorba.setCorbaServer(new TiHubCorbaServerThread());
			TiHubCommonCorba.getCorbaServer().start();

			// Naming Service monitor
			log.info("Init Naming Service monitor");
			new TiHubNSMonitorThread().start();
			// TEM Corba service monitor
			log.info("Init TEM Corba service monitor");
			new TiHubMonitorTEMThread().start();
			// SIM Corba service monitor
			log.info("Init SIM Corba service monitor");
			new TiHubMonitorSIMThread().start();
			// DISS Corba service monitor
			log.info("Init DISS Corba service monitor");
			new TiHubMonitorDISSThread().start();
			// WEB Corba service monitor
			log.info("Init WEB Corba service monitor");
			new TiHubMonitorWEBThread().start();

			log.info("===========================");
			log.info("== TIHUB STARTED ==");
			log.info("===========================");
		} catch (final Exception e) {
			log.error(e);

		}
	}
}