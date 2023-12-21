package itransport.tim;

import itransport.sysaw.corba.SYS_TIMImpl;
import itransport.tcserver.wstrafinfo.WebServerTrafInfoCons;
import itransport.tim.common.TiHubCommon;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.dem.corba.OIE_DEMImpl;
import itransport.tim.dem.corba.TEM_DEMImpl;
import itransport.tim.utils.TiHubConstant;
import itransport.tim.utils.TiHubErrorLogger;
import itransport.tim.utils.TiHubErrorQueue;
import itransport.tim.utils.TiHubUtility;
import itransport.tim.visibroker.TiHubVBJUtility;

public class TIMsimulator {

	/** default constructor */
	public TIMsimulator() {
	}

	// Main method
	public static void main(final String[] args) {
	

		try {
			TiHubCommon.setErrorLog(new TiHubErrorQueue());
			TiHubCommon.getErrorLog().write("+++++++++++++++++++++++++++++++++");
			TiHubCommon.getErrorLog().write("TI-HUB app started (simulator)....");
			TiHubCommon.getErrorLog().write("+++++++++++++++++++++++++++++++++");

			// ST 05/01/2010: init TiHubObjectQueue()
			TiHubCommon.setDissDispatchIncidentList(new TiHubObjectQueue());

			TiHubCommon.setPropertyFile(args[0]);
			TiHubCommon.setErrorLogDir(args[1]);

			// UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
			// TiHubApp.init();
			TiHubUtility.setTimeZone();

			// error log
			new TiHubErrorLogger().start();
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
					TiHubCommon.getErrorLog().write("SEND_TRAFFICDATA_TO_DISSEM is disabled, not sending to Dissem",
							TiHubConstant.getWriteIntoLogFileFlag());
				}
				if (TiHubConstant.getEmasBlocked().equals("Y")) {
					TiHubCommon.getErrorLog().write("Traffic Measure: EMAS blocked, not sending to Dissem",
							TiHubConstant.getWriteIntoLogFileFlag());
				}
			}
			System.out.println("TiHubTrafficSupplier delay: " + delay / 1000 + " seconds");

			// delay = TiHubConstant.getDelay(TiHubConstant.getTEMDataInterval());
			// ST 07/07/2010: TEM traffic supplier was used for AID. No more in use
			// new TiHubTEMTrafficSupplier(delay).start();
			// System.out.println("TiHubTEMTrafficSupplier delay: " + delay / 1000 + " seconds");
			delay = TiHubConstant.getDelay(TiHubConstant.getFusedDataCurrStoreInterval());
			new TiHubWriteCurrDBThread(delay).start();

			System.out.println("TiHubWriteCurrDB delay: " + delay / 1000 + " seconds");
			delay = TiHubConstant.getDelay(TiHubConstant.getIncidentPeriod());
			new TiHubWEBIncidentSupplier(delay).start();

			new TiHubDISSIncidentSupplier(delay).start();
			System.out.println("TiHubIncidentSupplier delay: " + delay / 1000 + " seconds");

			delay = TiHubConstant.getDelay(TiHubConstant.getFusedDataStoreInterval());
			new TiHubWriteHistTrafficDataThread(delay).start();

			if (TiHubConstant.getEstiamteThreadRunning()) {
				new TiHubUpdateEstiTrafficDataThread(delay).start();
				System.out.println("TiHubUpdateEstiTrafficDataThread delay: " + delay / 1000 + " seconds");
				delay = TiHubConstant.getDelay(TiHubConstant.getEstDataUpdatePeriod());
				new TiHubEstiTrafficSupplier(delay).start();
				System.out.println("TiHubEstiTrafficSupplier delay: " + delay / 1000 + " seconds");
			}

			TiHubCommon.getErrorLog().write("Start TiHubMappingUpdateThread");
			new TiHubMappingUpdateThread().start();

			// System.out.println("TiHubMappingUpdateThread delay: "+delay/1000+" seconds");
			TiHubCommon.getErrorLog().write("Start TiHubWriteActivatedIPThread");
			new TiHubWriteActivatedIPThread().start();

			// new TiHubWriteEMASDataThread().start();
			TiHubCommon.getErrorLog().write("Start TiHubWriteERPDataThread");
			new TiHubWriteERPDataThread().start();

			TiHubCommon.getErrorLog().write("Start TiHubWriteGLIDEDetectorDataThread");
			new TiHubWriteGLIDEDetectorDataThread().start();
			// new TiHubWriteGLIDESMDThread().start();

			TiHubCommon.getErrorLog().write("Start TiHubWriteIPThread");
			new TiHubWriteIPThread().start();
			// new TiHubWriteJEYESDataThread().start();
			TiHubCommon.getErrorLog().write("Start TiHubWriteTSDataThread");
			new TiHubWriteTSDataThread().start();
			
			TiHubCommon.getErrorLog().write("Start TiHubTSTrafficMeasureDataThread");
			new TiHubTSTrafficMeasureDataThread().start();

			TiHubCommon.getErrorLog().write("Start TiHubSendIncidentThread");
			new TiHubSendIncidentThread().start();

			// ST 17/08/2010: added for RP147
			TiHubCommon.getErrorLog().write("Start TiHubSendJuncIncidentThread");
			new TiHubSendJuncIncidentThread().start();

			TiHubCommon.getErrorLog().write("Start TiHubSendObjectToSIMThread");
			new TiHubSendObjectToSIMThread().start();
			// socket

			TiHubCommon.getErrorLog().write("Start TiHubSocket");
			new TiHubSocket().start();

			TiHubCommon.getErrorLog().write("Start TiHubSocketWriter");
			new TiHubSocketWriter().start();
			// remove TEM plan & activated plan from hist DB for all the simulated IR

			TiHubCommon.getErrorLog().write("Start TiHubRemoveIPAPThread");
			new TiHubRemoveIPAPThread(0).start();
			// added for KPE
			TiHubCommon.getErrorLog().write("Start TiHubTravelTimeThread (for KPE)");
			new TiHubTravelTimeThread().start();

			TiHubCommon.getErrorLog().write("Start TiHubTTSupplier (for KPE)");
			new TiHubTTSupplier().start();

			TiHubCommon.getErrorLog().write("Start TiHubFusedDataToKPEThread");
			new TiHubFusedDataToKPEThread().start();

			//

			// added by WDY on 20090625 for MJR#134
			TiHubCommon.getErrorLog().write("Start TiHubDISSDispatchIncidentSupplier");
			new TiHubDISSDispatchIncidentSupplier().start();
			//

			// ST 22/09/2010: added for RP147-EA
			TiHubCommon.getErrorLog().write("Start TiHubEATravelTimeThread");
			new TiHubEaTravelTimeThread().start();

			TiHubCommon.getErrorLog().write("Start TiHubEATTSupplier");
			new TiHubEaTTSupplier().start();

			TiHubCommon.getErrorLog().write("Start TiHubFusedDataToEAThread");
			new TiHubFusedSpeedToEAThread().start();

			if (TiHubConstant.getSendTrafficDataToDissem().equals("Y") && TiHubConstant.getEaBlocked().equals("N")) {
				delay = TiHubConstant.getDelay(TiHubConstant.getEaDataDisseminateInterval());
				new TiHubDISSEaTrafficSupplier(delay).start();
			} else {
				if (TiHubConstant.getSendTrafficDataToDissem().equals("N")) {
					TiHubCommon.getErrorLog().write("SEND_TRAFFICDATA_TO_DISSEM is disabled, not sending to Dissem",
							TiHubConstant.getWriteIntoLogFileFlag());
				}
				if (TiHubConstant.getEaBlocked().equals("Y")) {
					TiHubCommon.getErrorLog().write("Traffic Measure: EA blocked, not sending to Dissem",
							TiHubConstant.getWriteIntoLogFileFlag());
				}

			}

			// init the pgs area table
			TiHubCommon.initPgsAreas();
			TiHubCommon.getErrorLog().write("Start TiHubDISSPgsCmsSupplier");

			if (TiHubConstant.getSendPGSInfoToDissem().equals("Y")) {

				delay = TiHubConstant.getDelay(TiHubConstant.getPgsInterval());
				new TiHubDISSPgsCmsSupplier(delay).start();
			} else {
				TiHubCommon.getErrorLog().write("PGS Info: SEND_PGSINFO_TO_DISSEM is disabled, not sending to Dissem",
						TiHubConstant.getWriteIntoLogFileFlag());
			}

			// initialize the orb
			TiHubCommon.getErrorLog().write("Initialize the orb");

			TiHubVBJUtility.getOrb();
			// init naming service
			TiHubCommon.getErrorLog().write("Initialize the naming service");
			TiHubVBJUtility.initNameService();
			// obtain the reference of poa
			TiHubCommon.getErrorLog().write("Obtain the reference of poa");

			TiHubCommonCorba.setRootPoa(org.omg.PortableServer.POAHelper.narrow(TiHubCommonCorba.getOrb()
					.resolve_initial_references("RootPOA")));
			TiHubCommon.getErrorLog().write("Create policies");

			final org.omg.CORBA.Policy[] my_policies = { TiHubCommonCorba.getRootPoa().create_lifespan_policy(
					org.omg.PortableServer.LifespanPolicyValue.PERSISTENT) };
			// create a new poa
			TiHubCommon.getErrorLog().write("Create new POA");
			final org.omg.PortableServer.POA my_poa = TiHubCommonCorba.getRootPoa().create_POA("tihub_poa",
					TiHubCommonCorba.getRootPoa().the_POAManager(), my_policies);

			// for OIE_DEM interface
			TiHubCommon.getErrorLog().write("Create OIE_DEM interface");
			final OIE_DEMImpl my_oie_servant = new OIE_DEMImpl();
			my_poa.activate_object(my_oie_servant);
			TiHubCommonCorba.setMyOIEObj(my_oie_servant._this(TiHubCommonCorba.getOrb()));

			// for TEM_DEM interface
			TiHubCommon.getErrorLog().write("Create TEM_DEM interface");
			final TEM_DEMImpl my_tem_servant = new TEM_DEMImpl();
			my_poa.activate_object(my_tem_servant);
			TiHubCommonCorba.setMyTEMObj(my_tem_servant._this(TiHubCommonCorba.getOrb()));

			// for SYS_DEM interface
			TiHubCommon.getErrorLog().write("Create SYS_DEM interface");
			final SYS_TIMImpl my_sys_servant = new SYS_TIMImpl();
			my_poa.activate_object(my_sys_servant);
			TiHubCommonCorba.setMySysObj(my_sys_servant._this(TiHubCommonCorba.getOrb()));

			// init corba server
			TiHubCommon.getErrorLog().write("Init corba server");
			TiHubCommonCorba.setCorbaServer(new TiHubCorbaServerThread());
			TiHubCommonCorba.getCorbaServer().start();

			// Naming Service monitor
			TiHubCommon.getErrorLog().write("Init Naming Service monitor");
			new TiHubNSMonitorThread().start();
			// TEM Corba service monitor
			TiHubCommon.getErrorLog().write("Init TEM Corba service monitor");
			new TiHubMonitorTEMThread().start();
			// SIM Corba service monitor
			TiHubCommon.getErrorLog().write("Init SIM Corba service monitor");
			new TiHubMonitorSIMThread().start();
			// DISS Corba service monitor
			TiHubCommon.getErrorLog().write("Init DISS Corba service monitor");
			new TiHubMonitorDISSThread().start();
			// WEB Corba service monitor
			TiHubCommon.getErrorLog().write("Init WEB Corba service monitor");
			new TiHubMonitorWEBThread().start();

			// start the thread to read data from folder
			new TIMsimulatorThread().start(args[2]);

			TiHubCommon.getErrorLog().write("== TIHUB SIMULATOR STARTED ==\n\n\n");
			System.out.println("== TIHUB SIMULATOR STARTED ==");

		} catch (final Exception e) {
			TiHubCommon.getErrorLog().write(e);

		}
	}
}
