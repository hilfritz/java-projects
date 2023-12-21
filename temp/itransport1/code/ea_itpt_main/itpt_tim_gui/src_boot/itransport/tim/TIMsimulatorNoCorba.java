package itransport.tim;

import itransport.tcserver.wstrafinfo.WebServerTrafInfoCons;
import itransport.tim.common.TiHubCommon;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.utils.TiHubConstant;
import itransport.tim.utils.TiHubErrorLogger;
import itransport.tim.utils.TiHubErrorQueue;
import itransport.tim.utils.TiHubUtility;

public class TIMsimulatorNoCorba {

	/** default constructor */
	public TIMsimulatorNoCorba() {
	}

	// Main method
	public static void main(final String[] args) {
		try {
			System.out.println("Starting TiHub (simulator for EA)...");
			TiHubCommon.setErrorLog(new TiHubErrorQueue());
			TiHubCommon.getErrorLog().write("TI-HUB app started (simulator)... ");

			// ST 05/01/2010: init TiHubObjectQueue()
			TiHubCommon.setDissDispatchIncidentList(new TiHubObjectQueue());

			if (args.length < 3) {
				System.out
						.println("Usage: i-transport.tim.TIMsimulator <TiHub property file name> <Error log dir> <path of data folder>");
				System.exit(0);
			}

			TiHubCommon.setPropertyFile(args[0]);
			TiHubCommon.setErrorLogDir(args[1]);

			TiHubUtility.setTimeZone();

			// error log
			new TiHubErrorLogger().start();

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
					TiHubCommon.getErrorLog().write("SEND_TRAFFICDATA_TO_DISSEM is disabled, not sending to Dissem",
							TiHubConstant.getWriteIntoLogFileFlag());
				}
				if (TiHubConstant.getEmasBlocked().equals("Y")) {
					TiHubCommon.getErrorLog().write("Traffic Measure: EMAS blocked, not sending to Dissem",
							TiHubConstant.getWriteIntoLogFileFlag());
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

			TiHubCommon.getErrorLog().write("Start TiHubMappingUpdateThread");
			new TiHubMappingUpdateThread().start();

			TiHubCommon.getErrorLog().write("Start TiHubWriteActivatedIPThread");
			new TiHubWriteActivatedIPThread().start();

			TiHubCommon.getErrorLog().write("Start TiHubWriteERPDataThread");
			new TiHubWriteERPDataThread().start();

			TiHubCommon.getErrorLog().write("Start TiHubWriteGLIDEDetectorDataThread");
			new TiHubWriteGLIDEDetectorDataThread().start();

			TiHubCommon.getErrorLog().write("Start TiHubWriteIPThread");
			new TiHubWriteIPThread().start();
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

			// start the thread to read data from folder
			new TIMsimulatorThread().start(args[2]);

			TiHubCommon.getErrorLog().write("== TIHUB SIMULATOR STARTED ==\n\n\n");
			System.out.println("== TIHUB SIMULATOR STARTED ==");
		} catch (final Exception e) {
			TiHubCommon.getErrorLog().write(e);

		}
	}
}
