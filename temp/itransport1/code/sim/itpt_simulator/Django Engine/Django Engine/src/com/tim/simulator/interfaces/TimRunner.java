/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tim.simulator.interfaces;

import com.tim.simulator.connectivity.SocketConnectivity;
import com.tim.simulator.threads.TiHubCorbaServerThread;
import com.tim.simulator.threads.TiHubMonitorTEMThread;
import com.tim.simulator.threads.TiHubNSMonitorThread;
import com.tim.simulator.utils.TiHubConstant;
import com.tim.simulator.utils.TiHubObjectQueue;
import com.tim.simulator.utils.TiHubUtility;
import com.tim.simulator.visibroker.TEM_DEMImpl;
import com.tim.simulator.visibroker.TiHubCommon;
import com.tim.simulator.visibroker.TiHubCommonCorba;
import com.tim.simulator.visibroker.TiHubVisibroker;
import org.apache.log4j.Logger;

/**
 *
 * @author harvy.torres
 */
public class TimRunner {
    
    private static final Logger log = Logger.getLogger(TimRunner.class);
    
    public static void main(String[] args){
        TiHubCommon.setPropertyFile(args[0]);
        startTimRunning(args);
    }
            
    public static void startTimRunning(String[] args){
        
        try {
			log.info("+++++++++++++++++++++++++++++++++");
			log.info("TIM SIMULATOR app started (simulator)....");
			log.info("+++++++++++++++++++++++++++++++++");

			// ST 05/01/2010: init TiHubObjectQueue()
//			TiHubCommon.setDissDispatchIncidentList(new TiHubObjectQueue());
                        
			// UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
			// TiHubApp.init();
			TiHubUtility.setTimeZone();

//			int delay = TiHubConstant.getDelay(TiHubConstant.getDataDisseminateInterval());
	
//			log.info("TiHubTrafficSupplier delay: " + delay / 1000 + " seconds");
//
//			// delay = TiHubConstant.getDelay(TiHubConstant.getTEMDataInterval());
//			// ST 07/07/2010: TEM traffic supplier was used for AID. No more in use
//			// new TiHubTEMTrafficSupplier(delay).start();
//			// log.info("TiHubTEMTrafficSupplier delay: " + delay / 1000 + " seconds");
//			delay = TiHubConstant.getDelay(TiHubConstant.getFusedDataCurrStoreInterval());
//			new TiHubWriteCurrDBThread(delay).start();
//
//			log.info("TiHubWriteCurrDB delay: " + delay / 1000 + " seconds");
//			delay = TiHubConstant.getDelay(TiHubConstant.getIncidentPeriod());
//			new TiHubWEBIncidentSupplier(delay).start();
//
//			new TiHubDISSIncidentSupplier(delay).start();
//			log.info("TiHubIncidentSupplier delay: " + delay / 1000 + " seconds");
//
//			delay = TiHubConstant.getDelay(TiHubConstant.getFusedDataStoreInterval());
//			new TiHubWriteHistTrafficDataThread(delay).start();
//
//			if (TiHubConstant.getEstiamteThreadRunning()) {
//				new TiHubUpdateEstiTrafficDataThread(delay).start();
//				log.info("TiHubUpdateEstiTrafficDataThread delay: " + delay / 1000 + " seconds");
//				delay = TiHubConstant.getDelay(TiHubConstant.getEstDataUpdatePeriod());
//				new TiHubEstiTrafficSupplier(delay).start();
//				log.info("TiHubEstiTrafficSupplier delay: " + delay / 1000 + " seconds");
//			}
//
//			log.info("Start TiHubMappingUpdateThread");
//			new TiHubMappingUpdateThread().start();
//
//			// log.info("TiHubMappingUpdateThread delay: "+delay/1000+" seconds");
//			log.info("Start TiHubWriteActivatedIPThread");
//			new TiHubWriteActivatedIPThread().start();
//
//			// new TiHubWriteEMASDataThread().start();
//			log.info("Start TiHubWriteERPDataThread");
//			new TiHubWriteERPDataThread().start();
//
//			log.info("Start TiHubWriteGLIDEDetectorDataThread");
//			new TiHubWriteGLIDEDetectorDataThread().start();
//			// new TiHubWriteGLIDESMDThread().start();
//
//			log.info("Start TiHubWriteIPThread");
//			new TiHubWriteIPThread().start();
//			// new TiHubWriteJEYESDataThread().start();
//			log.info("Start TiHubWriteTSDataThread");
//			new TiHubWriteTSDataThread().start();
//			
//			log.info("Start TiHubTSTrafficMeasureDataThread");
//			new TiHubTSTrafficMeasureDataThread().start();
//
//			log.info("Start TiHubSendIncidentThread");
//			new TiHubSendIncidentThread().start();
//
//
//			log.info("Start TiHubRemoveIPAPThread");
//			new TiHubRemoveIPAPThread(0).start();
//			// added for KPE
//			log.info("Start TiHubTravelTimeThread (for KPE)");
//			new TiHubTravelTimeThread().start();
//
//			log.info("Start TiHubTTSupplier (for KPE)");
//			new TiHubTTSupplier().start();
//
//			log.info("Start TiHubFusedDataToKPEThread");
//			new TiHubFusedDataToKPEThread().start();
//
//			//
//
//			// added by WDY on 20090625 for MJR#134
//			log.info("Start TiHubDISSDispatchIncidentSupplier");
//			new TiHubDISSDispatchIncidentSupplier().start();
//			//
//
//			// ST 22/09/2010: added for RP147-EA
//			log.info("Start TiHubEATravelTimeThread");
//			new TiHubEaTravelTimeThread().start();
//
//			log.info("Start TiHubEATTSupplier");
//			new TiHubEaTTSupplier().start();
//
//			log.info("Start TiHubFusedDataToEAThread");
//			new TiHubFusedSpeedToEAThread().start();
//
//			if (TiHubConstant.getSendTrafficDataToDissem().equals("Y") && TiHubConstant.getEaBlocked().equals("N")) {
//				delay = TiHubConstant.getDelay(TiHubConstant.getEaDataDisseminateInterval());
//				new TiHubDISSEaTrafficSupplier(delay).start();
//			} else {
//				if (TiHubConstant.getSendTrafficDataToDissem().equals("N")) {
//					log.info("SEND_TRAFFICDATA_TO_DISSEM is disabled, not sending to Dissem");
//				}
//				if (TiHubConstant.getEaBlocked().equals("Y")) {
//					log.info("Traffic Measure: EA blocked, not sending to Dissem");
//				}
//
//			}


			// initialize the orb
			log.info("Initialize the orb");
			TiHubVisibroker.getOrb();
                        
			// init naming service
			log.info("Initialize the naming service");
			TiHubVisibroker.initNameService();
			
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
//			log.info("Create OIE_DEM interface");
//			final OIE_DEMImpl my_oie_servant = new OIE_DEMImpl();
//			my_poa.activate_object(my_oie_servant);
//			TiHubCommonCorba.setMyOIEObj(my_oie_servant._this(TiHubCommonCorba.getOrb()));

			// for TEM_DEM interface
			log.info("Create TEM_DEM interface");
			final TEM_DEMImpl my_tem_servant = new TEM_DEMImpl();
			my_poa.activate_object(my_tem_servant);
			TiHubCommonCorba.setMyTEMObj(my_tem_servant._this(TiHubCommonCorba.getOrb()));

//			// for SYS_DEM interface
//			log.info("Create SYS_DEM interface");
//			final SYS_TIMImpl my_sys_servant = new SYS_TIMImpl();
//			my_poa.activate_object(my_sys_servant);
//			TiHubCommonCorba.setMySysObj(my_sys_servant._this(TiHubCommonCorba.getOrb()));

			// init corba server
			log.info("Init corba server");
			TiHubCommonCorba.setCorbaServer(new TiHubCorbaServerThread());
			TiHubCommonCorba.getCorbaServer().start();

			// Naming Service monitor
			log.info("Init Naming Service monitor");
//			new TiHubNSMonitorThread().start();
			// TEM Corba service monitor
			log.info("Init TEM Corba service monitor");
			new TiHubMonitorTEMThread().start();
			// SIM Corba service monitor
//			log.info("Init SIM Corba service monitor");
//			new TiHubMonitorSIMThread().start();
//			// DISS Corba service monitor
//			log.info("Init DISS Corba service monitor");
//			new TiHubMonitorDISSThread().start();
//			// WEB Corba service monitor
//			log.info("Init WEB Corba service monitor");
//			new TiHubMonitorWEBThread().start();

			// start the thread to read data from folder
//			new TIMsimulatorThread().start(args[1]);

                        log.info("Initializing for Socket Server");
                        SocketConnectivity.startSocketServer();
                        
			log.info("== TIHUB SIMULATOR STARTED ==\n\n\n");

		} catch (final Exception e) {
			log.error("Error", e);
		}
        
    }

		
}
