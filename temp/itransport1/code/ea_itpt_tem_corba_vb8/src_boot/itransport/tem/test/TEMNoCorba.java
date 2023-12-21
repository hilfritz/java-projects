package itransport.tem.test;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.rules.dbms.IlrDbDataSource;
import itransport.structTEMIR;
import itransport.tem.common.TEMEvent;
import itransport.tem.demtem.corba.DEM_TEMImpl;
import itransport.tem.ime.TEMEngine;
import itransport.tem.ruleengine.TEMEventDetail;
import itransport.tem.ruleengine.TestIRRP147;
import itransport.tem.ruleengine.TestTEMEventSelection;
import itransport.tem.ruleengine.db.DbSource;
import itransport.tem.ruleengine.db.TEMPlanDBSender;
import itransport.tem.utils.TEMPpty;

public class TEMNoCorba {

	private static final Log LOG = LogFactory.getLog(TEMNoCorba.class);
	private static IlrDbDataSource myDbSource = null;
	public static TEMEngine engineTEM = null;
	public static IRHandler irHandler = null;

	public static void main(String[] args) {

		int environment = 1; // live environment

		try {
			LOG.debug("Starting TEM no CORBA...");
			String property_filename[] = new String[args.length];
			property_filename = args;
			TEMPpty temPpty = new TEMPpty(property_filename);

			// start the engine
			LOG.debug("Starting TEM engine...");
			engineTEM = new TEMEngine(environment);

			// set the plan sender to be into the database (IP_TEM)
			TEMEngine.setTEMSender(new TEMPlanDBSender());

			irHandler = new TEMNoCorba().new IRHandler();

		} catch (Exception temEx) {
			LOG.error("Exception in TEMNoCorba Interface " + temEx.getMessage(), temEx);
		}

	}

	public static synchronized void stopEngines() {
		LOG.debug("Stopping TEM engine....");
		if (engineTEM != null) {
			engineTEM.stopTEMEngineClearBuffer();
		}

		if (irHandler != null) {
			irHandler.stopThread();
		}

	}

	public static structTEMIR constructTEMIR(TEMEvent evnt) {

		// Get structTEMIR object

		float qEndPoint = 0;
		long timeOfRemoval = 0;
		boolean congtStatus = false;

		if (evnt.getCongtStatus() == 1) {
			congtStatus = true;
		}

		structTEMIR struct = new structTEMIR(evnt.getIrId(), Byte.parseByte(String.valueOf(evnt.getType())), evnt
				.getStartTime(), evnt.getEndTime(), Byte.parseByte(String.valueOf(evnt.getDir())), evnt.getRoadName(),
				evnt.getUpPointKm(), evnt.getDnPointKm(), evnt.getUpNodeID(), evnt.getDnNodeID(), evnt.getUpSiteID(),
				evnt.getDnSiteID(), Byte.parseByte(String.valueOf(evnt.getLocType())), Byte.parseByte(String
						.valueOf(evnt.getLocCode())), evnt.getLocDetail(), Byte.parseByte(String.valueOf(evnt
						.getVerifyState())), evnt.getLaneBlockage(), evnt.getLinkIRID(), congtStatus, evnt
						.getCongtStartTime(), evnt.getCongtEndTime(), evnt.getEwayCongtEndPointKm(), timeOfRemoval,
				Byte.parseByte(String.valueOf(evnt.getTypeDetail())), evnt.getDisplayLinkIrId(), evnt.getNbOfVehicle(),
				evnt.getImportantFlag());
		return struct;

	}

	private class IRHandler extends Thread {

		private Thread thisThread;
		private boolean continueToRunIRHandler;
		private Timestamp lastRunDate;

		public void stopThread() {
			LOG.debug("stopThread() called for IRHandler of TEMNoCorba.");
			continueToRunIRHandler = false;
		}

		public void run() {
			LOG.debug("IR Handler Thread started...");
			Vector listIR = null;
			// TestIRRP147 irRp147 = new TestIRRP147();
			myDbSource = new DbSource().getDbSource();

			while (continueToRunIRHandler) {
				try {

					Date today = new Date();
					final long oneDay = 1000 * 60 * 60 * 24;
					if (lastRunDate == null) {
						// lastRunDate = new Timestamp(today.getTime() - oneDay);
						lastRunDate = new Timestamp(today.getTime());
					}

					TestIRRP147 irRp147 = new TestIRRP147(myDbSource);

					// load objects from IR_RP147
					listIR = irRp147.loadObjects(new TestTEMEventSelection(), true, lastRunDate);

					for (int i = 0; i < listIR.size(); i++) {
						final TestIRRP147 theIR = (TestIRRP147) listIR.get(i);
						TEMEventDetail theEvent = new TEMEventDetail(theIR.getTEMEvent());
						DEM_TEMImpl demTem = new DEM_TEMImpl();

						structTEMIR struct = constructTEMIR(theEvent);

						if (theIR.getIuoFlag().equalsIgnoreCase("I")) {
							demTem.DI_IR_New(struct);
						} else if (theIR.getIuoFlag().equalsIgnoreCase("U") || theIR.getIuoFlag().equalsIgnoreCase("O")) {
							demTem.DI_IR_Update(struct);

							if (theIR.getIuoFlag().equalsIgnoreCase("O")) {
								demTem.DI_IR_Finish(theIR.getIRID());
							}
							// } else if (theIR.getIuoFlag().equalsIgnoreCase("O")) {
							// demTem.DI_IR_Finish(theIR.getIRID());
						} else {
							LOG.error("Unable to generate plan for IR " + theIR.getIRID() + " IOU flag inconsistent");
						}
					}

					if (listIR.size() > 0) {
						// get the latest IR date
						final TestIRRP147 theIR = (TestIRRP147) listIR.lastElement();
						lastRunDate = theIR.getInsertDatetime();
					}

				} catch (Exception exc) {
					LOG.error("Error in thread IRHandler");
				}

				try {
					if (myDbSource != null) {
						myDbSource.reset();
						myDbSource.disconnect();
					}
					Thread.sleep(10000);
					myDbSource.connect();

				} catch (SQLException se) {
					LOG.error("SQLException in IRHandler thread while sleeping:" + se.getMessage());
				} catch (InterruptedException ie) {
					LOG.error("Exception in IRHandler thread while sleeping:" + ie.getMessage());

				}
			}
			LOG.debug("IRHandler in TEMNoCorba Terminated.");
		}

		IRHandler() {
			continueToRunIRHandler = true;
			if (thisThread == null) {
				thisThread = new Thread(this, "IR Handler");
				thisThread.start();
			}
		}
	}
}
