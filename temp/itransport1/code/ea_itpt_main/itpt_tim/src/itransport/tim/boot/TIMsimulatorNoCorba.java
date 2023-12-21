package itransport.tim.boot;

import itransport.tcserver.wstrafinfo.WebServerTrafInfoCons;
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

import org.apache.log4j.Logger;

public class TIMsimulatorNoCorba {
	private static final Logger log = Logger.getLogger(TIMsimulatorNoCorba.class);

	/** default constructor */
	public TIMsimulatorNoCorba() {
	}

	// Main method
	public static void main(final String[] args) {
		try {
			log.info("Starting TiHub (simulator for EA)...");
			log.info("TI-HUB app started (simulator)... ");

			// ST 05/01/2010: init TiHubObjectQueue()
			TiHubCommon.setDissDispatchIncidentList(new TiHubObjectQueue());

			if (args.length < 2) {
				log.info("Usage: i-transport.tim.TIMsimulator <TiHub property file name> <path of data folder>");
				System.exit(0);
			}

			TiHubCommon.setPropertyFile(args[0]);

			TiHubUtility.setTimeZone();

			// start all the threads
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

			delay = TiHubConstant.getDelay(TiHubConstant.getFusedDataCurrStoreInterval());
			new TiHubWriteCurrDBThread(delay).start();

			delay = TiHubConstant.getDelay(TiHubConstant.getIncidentPeriod());
			new TiHubWEBIncidentSupplier(delay).start();

			new TiHubDISSIncidentSupplier(delay).start();

			delay = TiHubConstant.getDelay(TiHubConstant.getFusedDataStoreInterval());
			new TiHubWriteHistTrafficDataThread(delay).start();

			if (TiHubConstant.getEstiamteThreadRunning()) {
				new TiHubUpdateEstiTrafficDataThread(delay).start();
				delay = TiHubConstant.getDelay(TiHubConstant.getEstDataUpdatePeriod());
				new TiHubEstiTrafficSupplier(delay).start();
			}

			log.info("Start TiHubMappingUpdateThread");
			new TiHubMappingUpdateThread().start();

			log.info("Start TiHubWriteActivatedIPThread");
			new TiHubWriteActivatedIPThread().start();

			log.info("Start TiHubWriteERPDataThread");
			new TiHubWriteERPDataThread().start();

			log.info("Start TiHubWriteGLIDEDetectorDataThread");
			new TiHubWriteGLIDEDetectorDataThread().start();

			log.info("Start TiHubWriteIPThread");
			new TiHubWriteIPThread().start();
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
			
			log.info("Start IncidentSync");
			new IncidentDataSynchronization().start();
			
			log.info("Start TiHubUMHSMSInDataThread.");
			new TiHubUMHSMSInDataThread().start();

			// start the thread to read data from folder
			new TIMsimulatorThread().start(args[1]);

			log.info("== TIHUB SIMULATOR STARTED ==\n\n\n");
		} catch (final Exception e) {
			log.error("Error", e);
		}
	}
}
