package itransport.oim.oie.intf.ea;

import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.db.his.DB_His_Traffic_Measure;
import itransport.oim.oie.db.ope.DB_EA_LINK_RECOVERY;
import itransport.oim.oie.ir.IRHandling;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.equipment.EquipmentHandling;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransportEA.EquipStatusDataSeqHolder;

/**
 * This class will handle retrieval of past data for EA Link Recovery
 * 
 * @author kokkuan.ang
 * 
 */
public class EALinkRecoveryHandling {
	private static Logger log = Logger.getLogger(EALinkRecoveryHandling.class);

	private static EAPastDataThread eaPastTechAlarmThread = new EAPastDataThread(
			GlobalVars.EA_PAST_DATA_TYPE_TECH_ALARM);
	private static EAPastDataThread eaPastTrafficAlertThread = new EAPastDataThread(
			GlobalVars.EA_PAST_DATA_TYPE_TRAFFIC_ALERT);
	private static EAPastDataThread eaPastVMSMsgThread = new EAPastDataThread(GlobalVars.EA_PAST_DATA_TYPE_VMS_MSG);
	private static EAPastDataThread eaPastTravelTimeThread = new EAPastDataThread(
			GlobalVars.EA_PAST_DATA_TYPE_TRAVEL_TIME);

	private static EAPastDataThread tfelsPastTrafficMeasureThread = new EAPastDataThread(
			GlobalVars.EA_PAST_DATA_TYPE_TRAFFIC_MEASURE);

	private static EAPastDataThread pgsPastTechAlarmThread = new EAPastDataThread(
			GlobalVars.EA_PAST_DATA_TYPE_TECH_ALARM);
	private static EAPastDataThread pgsPastCarparkDataThread = new EAPastDataThread(
			GlobalVars.EA_PAST_DATA_TYPE_CARPARK_DATA);

	private static EAPastDataThread rcsPastTechAlarmThread = new EAPastDataThread(
			GlobalVars.EA_PAST_DATA_TYPE_TECH_ALARM);

	private static Thread eaLinkThread = null;
	private static Thread pgsLinkThread = null;
	private static Thread rcsLinkThread = null;
	private static Thread tfelsLinkThread = null;

	private static boolean isFallbackStarting = false;

	/**
	 * Only call once to initialize at start of program
	 * 
	 * @param lastFailureDate
	 */
	public static void init() {

//		if (GlobalVars.isFallbackMode()) {
//			isFallbackStarting = true;
//
//		} else
		if (GlobalVars.isPlatformMode()) {
			// Check the starting dates for the link recovery module....
			Date eaFailureDate = DB_EA_LINK_RECOVERY.getEaLinkFailureDate();
			Date pgsFailureDate = DB_EA_LINK_RECOVERY.getPgsLinkFailureDate();
			Date rcsFailureDate = DB_EA_LINK_RECOVERY.getRcsLinkFailureDate();
			Date tfelsFailureDate = DB_EA_LINK_RECOVERY.getTfelsLinkFailureDate();

			Date estimatedFailureDate = null;
			try {
				estimatedFailureDate = new Date(DB_His_Traffic_Measure.getLastestEADate());
			} catch (Exception ex) {
				log.error("Get Hist traffic measure issue");
				ErrorHandling.DBError(ex);
				return;
			}

			// If the failure dates are missing, we get the date of the latest
			// traffic measure
			if (eaFailureDate == null) {
				eaFailureDate = estimatedFailureDate;
				DB_EA_LINK_RECOVERY.setEaLinkFailureDate(eaFailureDate);
			}
			if (pgsFailureDate == null) {
				pgsFailureDate = eaFailureDate;
				DB_EA_LINK_RECOVERY.setPgsLinkFailureDate(pgsFailureDate);
			}
			if (rcsFailureDate == null) {
				rcsFailureDate = eaFailureDate;
				DB_EA_LINK_RECOVERY.setRcsLinkFailureDate(rcsFailureDate);
			}
			if (tfelsFailureDate == null) {
				tfelsFailureDate = eaFailureDate;
				DB_EA_LINK_RECOVERY.setTfelsLinkFailureDate(tfelsFailureDate);
			}

			log.debug("EA Link Last Failure Date from DB: " + eaFailureDate);
			log.debug("PGS Link Last Failure Date from DB: " + pgsFailureDate);
			log.debug("RCS Link Last Failure Date from DB: " + rcsFailureDate);
			log.debug("TFELS Link Last Failure Date from DB: " + tfelsFailureDate);
		}

	}

	/**
	 * Call this method when finish receiving PGS
	 */
	public static void receivedPGS() {
		try {
			pgsPastCarparkDataThread.haveRecievedCarparkData();
		} catch (Exception ex) {
			log.warn(ex);
		}
	}

	/**
	 * Call this method when finish receiving Traffic Measure
	 */
	public static void receivedTrafficMeasure() {
		try {
			tfelsPastTrafficMeasureThread.haveRecievedTrafficMeasure();
		} catch (Exception ex) {
			log.warn(ex);
		}
	}

	/**
	 * Call this method when EA Link is up
	 */
	public static void eaLinkUp() {

		try {
			// Only handle if the link status have changes
			log.info("EA Link Recovery: down -> up");
			handleEaLinkRecovery();
		} catch (Exception ex) {
			log.warn(ex);
		}
	}

	/**
	 * Call this method when EA Link is down
	 */
	public static void eaLinkDown() {

		try {
			// Only handle if the EA link status is up
			log.warn("EA Link Recovery: up -> down");
			Date startDate = new Date();

			// Store the current failure date into database, if no date
			// exist in database
			Date eaFailure = DB_EA_LINK_RECOVERY.getEaLinkFailureDate();

			if (eaFailure == null || startDate.before(eaFailure)) {
				DB_EA_LINK_RECOVERY.setEaLinkFailureDate(startDate);

				// Store PGS failure date
				if (SystemStatusHandling.isPGSStatusGood()) {
					DB_EA_LINK_RECOVERY.setPgsLinkFailureDate(startDate);
				}

				// Store RCS failure date
				if (SystemStatusHandling.isRCSStatusGood()) {
					DB_EA_LINK_RECOVERY.setRcsLinkFailureDate(startDate);
				}

				// Store TFELS failure date
				if (SystemStatusHandling.isTFELSStatusGood()) {
					DB_EA_LINK_RECOVERY.setTfelsLinkFailureDate(startDate);
				}
			}

			if (eaLinkThread != null) {
				eaLinkThread.interrupt();
				eaLinkThread = null;
			}
			if (pgsLinkThread != null) {
				pgsLinkThread.interrupt();
				pgsLinkThread = null;
			}
			if (rcsLinkThread != null) {
				rcsLinkThread.interrupt();
				rcsLinkThread = null;
			}
			if (tfelsLinkThread != null) {
				tfelsLinkThread.interrupt();
				tfelsLinkThread = null;
			}
		} catch (Exception ex) {
			log.warn(ex);
		}
	}

	/**
	 * Call this method when PGS Link is up
	 */
	public static void pgsLinkUp(Date startDate) {

		try {
			if (GlobalVars.isPlatformMode()) {
				// Start recovery
				log.info("PGS Link Recovery: down -> up");
				pgsLinkThread = startPgsLinkRecoveryThread(startDate);
				pgsLinkThread.setDaemon(true);
				pgsLinkThread.start();
			}
		} catch (Exception ex) {
			log.warn(ex);
		}
	}

	/**
	 * Call this method when PGS Link is down
	 */
	public static void pgsLinkDown(Date startDate) {

		try {
			// Only handle when previous pgs link status is up
			log.warn("PGS Link Recovery: up -> down");
			// Store the current failure date into database, if no date
			// exist in database
			Date pgsFailure = DB_EA_LINK_RECOVERY.getPgsLinkFailureDate();
			if (pgsFailure == null || startDate.before(pgsFailure)) {
				DB_EA_LINK_RECOVERY.setPgsLinkFailureDate(startDate);
			}

			if (pgsLinkThread != null) {
				pgsLinkThread.interrupt();
				pgsLinkThread = null;
			}
		} catch (Exception ex) {
			log.warn(ex);
		}
	}

	/**
	 * Call this method when RCS Link is up
	 */
	public static void rcsLinkUp(Date startDate) {

		try {
			if (GlobalVars.isPlatformMode()) {
				// Start recovery
				log.info("RCS Link Recovery: down -> up");
				rcsLinkThread = startRcsLinkRecoveryThread(startDate);
				rcsLinkThread.setDaemon(true);
				rcsLinkThread.start();
			}
		} catch (Exception ex) {
			log.warn(ex);
		}
	}

	/**
	 * Call this method when RCS Link is down
	 */
	public static void rcsLinkDown(Date startDate) {

		try {
			// Only handle when previous rcs link status is up
			log.warn("RCS Link Recovery: up -> down");
			// Store the current failure date into database, if no date
			// exist in database
			Date rcsFailure = DB_EA_LINK_RECOVERY.getRcsLinkFailureDate();
			if (rcsFailure == null || startDate.before(rcsFailure)) {
				DB_EA_LINK_RECOVERY.setRcsLinkFailureDate(startDate);
			}

			if (rcsLinkThread != null) {
				rcsLinkThread.interrupt();
				rcsLinkThread = null;
			}
		} catch (Exception ex) {
			log.warn(ex);
		}
	}

	/**
	 * Call this method when TFELS Link is up
	 */
	public static void tfelsLinkUp(Date startDate) {

		try {
			if (GlobalVars.isPlatformMode()) {
				// Start recovery
				log.info("TFELS Link Recovery: down -> up");
				tfelsLinkThread = startTfelsLinkRecoveryThread(startDate);
				tfelsLinkThread.setDaemon(true);
				tfelsLinkThread.start();
			}
		} catch (Exception ex) {
			log.warn(ex);
		}
	}

	/**
	 * Call this method when TFELS Link is down
	 */
	public static void tfelsLinkDown(Date startDate) {

		try {
			// Only handle when previous TFELS link status is up
			log.warn("TFELS Link Recovery: up -> down");
			// Store the current failure date into database, if no date
			// exist in database
			Date tfelsFailure = DB_EA_LINK_RECOVERY.getTfelsLinkFailureDate();
			if (tfelsFailure == null || startDate.before(tfelsFailure)) {
				DB_EA_LINK_RECOVERY.setTfelsLinkFailureDate(startDate);
			}
			if (tfelsLinkThread != null) {
				tfelsLinkThread.interrupt();
				tfelsLinkThread = null;
			}
		} catch (Exception ex) {
			log.warn(ex);
		}
	}

	/**
	 * This method is used to breakdown the start and end dates into periods of 1
	 * day. Milliseconds and seconds are ignored.
	 * 
	 * @param originalStartDate
	 * @param originalEndDate
	 * @return
	 */
	private static LinkedHashMap<Date, Date> getBreakDownDates(Date originalStartDate, Date originalEndDate) {
		LinkedHashMap<Date, Date> output = new LinkedHashMap<Date, Date>();

		// Only get the breakdown dates if the start/end dates are valid
		if (originalEndDate.after(originalStartDate)) {
			Date processStartDate = originalStartDate;

			while (true) {
				// //If we have finally processed til the end date, we can stop
				// generating the breakdown dates

				// Add 1 day to the start date
				Calendar cal = Calendar.getInstance();
				cal.setTime(processStartDate);
				cal.add(Calendar.DAY_OF_MONTH, 1);
				cal.set(Calendar.HOUR_OF_DAY, 0);
				cal.clear(Calendar.MINUTE);
				cal.clear(Calendar.SECOND);
				cal.add(Calendar.MINUTE, -1);

				Calendar cal2 = Calendar.getInstance();
				cal2.setTime(originalEndDate);

				// If the start date is still before the end date
				if (cal.before(cal2)) {
					// Insert the break down date
					output.put(processStartDate, cal.getTime());
					// Set the start date to the previous end date
					cal.add(Calendar.MINUTE, 1);
					processStartDate = cal.getTime();
				} else {
					// Insert the break down date
					output.put(processStartDate, cal2.getTime());
					// //Set the start date to the previous end date
					// processStartDate = cal2.getTime();
					break;
				}
			}
		}

		return output;
	}

	/**
	 * Handle PGS Link recovery Get Past Tech Alarm, Equipment Status All Poll, Past
	 * PGS from EA
	 */
	private static void handlePgsLinkRecovery(Date recoveryDate) {
		// Get the failure date from database
		Date failureDate = DB_EA_LINK_RECOVERY.getPgsLinkFailureDate();
		// If there is failure date in database
		if (failureDate != null) {
			// Clear the failure date in database
			DB_EA_LINK_RECOVERY.clearPgsLinkFailureDate();

			// Start getting past PGS
			// Stop the current thread if they are still running
			if (!pgsPastCarparkDataThread.isIdle())
				pgsPastCarparkDataThread.stop();
			if (!pgsPastTechAlarmThread.isIdle())
				pgsPastTechAlarmThread.stop();

			// Breakdown the dates by day
			LinkedHashMap<Date, Date> startEndDates = getBreakDownDates(failureDate, recoveryDate);

			pgsPastTechAlarmThread.getPastData(failureDate, recoveryDate, new String[] { GlobalVars.ITS_PGS });
			pgsPastCarparkDataThread.getPastData(startEndDates);

			// Get Equip Status
			itransportEA.EquipStatusDataSeqHolder equipStatusList = new EquipStatusDataSeqHolder();
			int ret = CorbaClientEA.OI_EA_Equip_StatusAll_Poll(GlobalVars.ITS_PGS, equipStatusList);
			if (ret == GlobalVars.RETURN_SUCCESS) {
				log.debug("Number of Equip Status from PGS: " + equipStatusList.value.length);
				EquipmentHandling.processEqtStatus_EA(equipStatusList.value);
			}
		}
	}

	/**
	 * Handle RCS Link recovery Get Past Tech Alarm from EA
	 */
	private static void handleRcsLinkRecovery(Date recoveryDate) {
		// Get the failure date from database
		Date failureDate = DB_EA_LINK_RECOVERY.getRcsLinkFailureDate();
		// If there is failure date in database
		if (failureDate != null) {
			// Clear the failure date in database
			DB_EA_LINK_RECOVERY.clearRcsLinkFailureDate();

			// Start getting past RCS
			// Stop the current thread if they are still running
			if (!rcsPastTechAlarmThread.isIdle())
				rcsPastTechAlarmThread.stop();

			rcsPastTechAlarmThread.getPastData(failureDate, recoveryDate, new String[] { GlobalVars.ITS_RCS });
		}
	}

	/**
	 * Handle TFELS Link recovery Get Past Traffic Data from EA
	 */
	private static void handleTfelsLinkRecovery(Date recoveryDate) {
		// Get the failure date from database
		Date failureDate = DB_EA_LINK_RECOVERY.getTfelsLinkFailureDate();

		// If there is failure date in database
		if (failureDate != null) {
			// Clear the failure date in database
			DB_EA_LINK_RECOVERY.clearTfelsLinkFailureDate();

			// Start getting past TFELS
			// Stop the current thread if they are still running
			if (!tfelsPastTrafficMeasureThread.isIdle())
				tfelsPastTrafficMeasureThread.stop();

			// Breakdown the dates by day
			LinkedHashMap<Date, Date> startEndDates = getBreakDownDates(failureDate, recoveryDate);
			tfelsPastTrafficMeasureThread.getPastData(startEndDates);
		}
	}

	/**
	 * Handle EA Link recovery Get Past Tech Alarm, Past Traffic Alert, Past Travel
	 * Time, Past Traffic Measure, Past PGS from EA Wait for 1 hour first before
	 * starting to retrieve the past data from EA
	 */
	private static void handleEaLinkRecovery() {

		EA_GLIDE_SitePlan_Set.sendSitePlanSet();

		if (pgsLinkThread != null) {
			pgsLinkThread.interrupt();
			pgsLinkThread = null;
		}
		if (tfelsLinkThread != null) {
			tfelsLinkThread.interrupt();
			tfelsLinkThread = null;
		}

		// Plateform mode
		if (GlobalVars.isPlatformMode()) {

			Date recoveryDate = new Date();
			Thread thread = startEaLinkRecoveryPlateformThread(recoveryDate);
			thread.setDaemon(true);
			thread.start();
			eaLinkThread = thread;

			// Fallback
		} else if (isFallbackStarting) {
			Thread thread = startEaLinkRecoveryFallbackThread();
			thread.setDaemon(true);
			thread.start();
			eaLinkThread = thread;
			isFallbackStarting = false;
		}
	}

	private static Thread startEaLinkRecoveryPlateformThread(final Date recoveryDate) {
		Thread thread = new Thread(new Runnable() {

			@Override
			public void run() {
				int sleepMins = Configs.getEaLinkRecoverySleepMins();
				try {
					log.info("Start thread for EA Link Recovery (plateform)");
					log.info("Sleep for " + sleepMins + " mins");
					Thread.sleep(sleepMins * 60 * 1000);
					log.info("Awake after " + sleepMins + " mins");

					// Get Failure Dates
					Date eaFailureDate = DB_EA_LINK_RECOVERY.getEaLinkFailureDate();
					DB_EA_LINK_RECOVERY.clearEaLinkFailureDate();

					Date pgsFailureDate = null;
					if (SystemStatusHandling.isPGSStatusGood()) {
						pgsFailureDate = DB_EA_LINK_RECOVERY.getPgsLinkFailureDate();
						DB_EA_LINK_RECOVERY.clearPgsLinkFailureDate();
					}

					Date tfelsFailureDate = null;
					if (SystemStatusHandling.isTFELSStatusGood()) {
						tfelsFailureDate = DB_EA_LINK_RECOVERY.getTfelsLinkFailureDate();
						DB_EA_LINK_RECOVERY.clearTfelsLinkFailureDate();
					}

					// Start getting past Datas
					// Stop the current thread if they are still running
					// Stop the current thread if they are still running
					if (tfelsFailureDate != null) {
						if (!tfelsPastTrafficMeasureThread.isIdle())
							tfelsPastTrafficMeasureThread.stop();
						// Breakdown the dates by day
						LinkedHashMap<Date, Date> tfelsStartEndDates = getBreakDownDates(tfelsFailureDate,
								recoveryDate);

						tfelsPastTrafficMeasureThread.getPastData(tfelsStartEndDates);
					}
					if (eaFailureDate != null) {
						if (!eaPastTechAlarmThread.isIdle())
							eaPastTechAlarmThread.stop();
						if (!eaPastTrafficAlertThread.isIdle())
							eaPastTrafficAlertThread.stop();
						if (!eaPastTravelTimeThread.isIdle())
							eaPastTravelTimeThread.stop();
						if (!eaPastVMSMsgThread.isIdle())
							eaPastVMSMsgThread.stop();

						eaPastTechAlarmThread.getPastData(eaFailureDate, recoveryDate,
								new String[] { GlobalVars.ITS_EA });
						eaPastTrafficAlertThread.getPastData(eaFailureDate, recoveryDate);
						eaPastTravelTimeThread.getPastData(eaFailureDate, recoveryDate);
						eaPastVMSMsgThread.getPastData(eaFailureDate, recoveryDate);
					}

					if (pgsFailureDate != null) {
						if (!pgsPastTechAlarmThread.isIdle())
							pgsPastTechAlarmThread.stop();
						if (!pgsPastCarparkDataThread.isIdle())
							pgsPastCarparkDataThread.stop();

						// Breakdown the dates by day
						LinkedHashMap<Date, Date> pgsStartEndDates = getBreakDownDates(pgsFailureDate, recoveryDate);

						pgsPastTechAlarmThread.getPastData(pgsFailureDate, recoveryDate,
								new String[] { GlobalVars.ITS_PGS });
						pgsPastCarparkDataThread.getPastData(pgsStartEndDates);
					}

				} catch (InterruptedException e) {
					log.warn("Thread is interrupted during " + sleepMins + " mins sleep.", e);
				}
			}
		});
		thread.setDaemon(true);
		return thread;
	}

	private static Thread startEaLinkRecoveryFallbackThread() {
		Thread thread = new Thread(new Runnable() {

			@Override
			public void run() {
				log.info("Start thread for EA Link Recovery (fallback)");
				// Init IR from EA
				IRHandling.initCurrentIRBufferFromEA();
			}
		});
		thread.setDaemon(true);
		return thread;
	}

	private static Thread startPgsLinkRecoveryThread(final Date recoveryDate) {
		Thread thread = new Thread(new Runnable() {

			@Override
			public void run() {
				int sleepMins = Configs.getEaLinkRecoverySleepMins();
				try {
					log.info("Start thread for PGS Link Recovery");
					log.info("Sleep for " + sleepMins + " mins");
					Thread.sleep(sleepMins * 60 * 1000);
					log.info("Awake after " + sleepMins + " mins");

					handlePgsLinkRecovery(recoveryDate);

				} catch (InterruptedException e) {
					log.warn("PGS Link Recovery Thread is interrupted during " + sleepMins + " mins sleep.", e);
				}
			}
		});
		thread.setDaemon(true);
		return thread;
	}

	private static Thread startRcsLinkRecoveryThread(final Date recoveryDate) {
		Thread thread = new Thread(new Runnable() {

			@Override
			public void run() {
				int sleepMins = Configs.getEaLinkRecoverySleepMins();
				try {
					log.info("Start thread for RCS Link Recovery");
					log.info("Sleep for " + sleepMins + " mins");
					Thread.sleep(sleepMins * 60 * 1000);
					log.info("Awake after " + sleepMins + " mins");

					handleRcsLinkRecovery(recoveryDate);

				} catch (InterruptedException e) {
					log.warn("RCS Link Recovery Thread is interrupted during " + sleepMins + " mins sleep.", e);
				}
			}
		});
		thread.setDaemon(true);
		return thread;
	}

	private static Thread startTfelsLinkRecoveryThread(final Date recoveryDate) {
		Thread thread = new Thread(new Runnable() {

			@Override
			public void run() {
				int sleepMins = Configs.getEaLinkRecoverySleepMins();
				try {
					log.info("Start thread for TFELS Link Recovery");
					log.info("Sleep for " + sleepMins + " mins");
					Thread.sleep(sleepMins * 60 * 1000);
					log.info("Awake after " + sleepMins + " mins");

					handleTfelsLinkRecovery(recoveryDate);

				} catch (InterruptedException e) {
					log.warn("TFELS Link Recovery Thread is interrupted during " + sleepMins + " mins sleep.", e);
				}
			}
		});
		thread.setDaemon(true);
		return thread;
	}
}
