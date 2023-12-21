package itransport.tem.ruleengine;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.solver.in;
import itransport.tem.common.TEMEvent;
import itransport.tem.common.emas.KPESign;
import itransport.tem.common.emas.LUSSign;
import itransport.tem.common.emas.TEPSign;
import itransport.tem.common.emas.TIDSign;
import itransport.tem.common.emas.TIPSign;
import itransport.tem.common.emas.TMDSign;
import itransport.tem.common.emas.TSPSign;
import itransport.tem.common.emas.TTDSign;
import itransport.tem.common.emas.TTPSign;
import itransport.tem.common.emas.intf.IVMSSign;
import itransport.tem.common.glide.ActiveSPLock;
import itransport.tem.common.tunnel.FMSSign;
import itransport.tem.constants.EventType;
import itransport.tem.constants.ExpresswayName;
import itransport.tem.constants.LocationCode;
import itransport.tem.constants.LocationType;
import itransport.tem.ime.TEMEngine;
import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.db.SimulatingLockPlan;
import itransport.tem.ruleengine.emasarterial.AVMSSign;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;

public class RuleEngine implements Runnable {

	private static final Log LOG = LogFactory.getLog(RuleEngine.class);
	private static ArrayList upgradedEway = new ArrayList();
	private static int highDsTimes;
	private static int dsSimulationType;
	private Thread runThread;
	private boolean threadFinished;
	private boolean isGetARIPPaused;
	private int planType;
	public boolean triggerGLIDE;
	public int count;
	private TEMEventDetail event;
	private TEMEventDetail event1;
	private TEMEventDetail event2;
	private TEMEventDetail event3;
	private int linkingScenarioNo;
	private TEMPlanDetail plan;
	private Vector eventVtr;
	private boolean singleEventHandled;
	private int irId;
	private boolean isGISEwayLayDataSyn;

	private String multiExitLD = "";
	private String multiExitLU = "";

	private int isLinkedIrNotInJunction = 0;

	static {
//		upgradedEway.add(ExpresswayName.AYE);
//		upgradedEway.add(ExpresswayName.CTE);
//		upgradedEway.add(ExpresswayName.PIE);
		upgradedEway.add(ExpresswayName.CTE);
		upgradedEway.add(ExpresswayName.TUN);
		upgradedEway.add(ExpresswayName.ECP);
		upgradedEway.add(ExpresswayName.AYE);
		upgradedEway.add(ExpresswayName.KJE);
	}

	public final void setIsLinkedIrNotInJunction(final int isLinkedIrNotInJunction) {
		this.isLinkedIrNotInJunction = isLinkedIrNotInJunction;
	}

	public final int getIsLinkedIrNotInJunction() {
		return this.isLinkedIrNotInJunction;
	}

	public void stop() {
		System.gc();
	}

	public RuleEngine(Vector eventVector, int IRID) {
		runThread = null;
		threadFinished = false;
		isGetARIPPaused = true;
		planType = 0;
		triggerGLIDE = false;
		count = 0;
		linkingScenarioNo = -99;
		eventVtr = new Vector();
		irId = -999;

		isGISEwayLayDataSyn = true;
		irId = IRID;
		try {
			plan = new TEMPlanDetail();
			// Prepare the events to pass to the JRules rule engine by setting
			// up the event field values
			EventProcessor evntProcess = new EventProcessor(eventVector, IRID);

			// get the events that have been set up
			event = evntProcess.getEvent();

			eventVtr = evntProcess.getEventVector();

			event1 = evntProcess.getEvent1();
			event2 = evntProcess.getEvent2();
			event3 = evntProcess.getEvent3();

			singleEventHandled = evntProcess.isSingleEventHandled();
			linkingScenarioNo = evntProcess.getLinkingScenarioNo();

			LOG.debug("linkingScenarioNo= " + linkingScenarioNo);
			if (event != null) {
				event.setKPEMultiEventType(-1);
			}

			if (event1 != null) {
				event1.setKPEMultiEventType(-1);
			}

			if (event2 != null) {
				event2.setKPEMultiEventType(-1);
			}

			/**
			 * WangDa added for MCE version
			 */
			if (event != null) {
				event.setMceMultiEventType(-1);
			}

			if (event1 != null) {
				event1.setMceMultiEventType(-1);
			}

			if (event2 != null) {
				event2.setKPEMultiEventType(-1);
			}

			// YL

			if (!singleEventHandled)

				if (TEMEngine.checkIntKPEPlan(event2, event1)) {

					int isFoUpAtgradeLinking = 0;
					int isEvent1AtGrade = 0;
					int isEvent2AtGrade = 0;

					if (event1.getLocDetail().equals("eac_50") && event2.getLocDetail().equals("eac_50")) {

						if ((event1.getDnPointKm() >= 1.31 && event1.getDnPointKm() <= 1.91
								&& event1.getLocDetail().equals("eac_50") && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
								&& (event2.getDnPointKm() >= 1.31 && event2.getDnPointKm() <= 1.91
										&& event2.getLocDetail().equals("eac_50") && (event2.getLocCode() == LocationCode.EA_FLY_OVER || event2
										.getLocCode() == LocationCode.EA_UNDERPASS))
								|| (event2.getDnPointKm() >= 1.31 && event2.getDnPointKm() <= 1.91
										&& event2.getLocDetail().equals("eac_50") && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
								&& (event1.getDnPointKm() >= 1.31 && event1.getDnPointKm() <= 1.91
										&& event1.getLocDetail().equals("eac_50") && (event1.getLocCode() == LocationCode.EA_FLY_OVER || event1
										.getLocCode() == LocationCode.EA_UNDERPASS))
								||

								(event1.getDnPointKm() >= 3.2 && event1.getDnPointKm() <= 3.77
										&& event1.getLocDetail().equals("eac_50") && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
								&& (event2.getDnPointKm() >= 3.2 && event2.getDnPointKm() <= 3.77
										&& event2.getLocDetail().equals("eac_50") && (event2.getLocCode() == LocationCode.EA_FLY_OVER || event2
										.getLocCode() == LocationCode.EA_UNDERPASS))
								||

								(event2.getDnPointKm() >= 3.2 && event2.getDnPointKm() <= 3.77
										&& event2.getLocDetail().equals("eac_50") && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
								&& (event1.getDnPointKm() >= 3.2 && event1.getDnPointKm() <= 3.77
										&& event1.getLocDetail().equals("eac_50") && (event1.getLocCode() == LocationCode.EA_FLY_OVER || event1
										.getLocCode() == LocationCode.EA_UNDERPASS))
								||

								(event1.getDnPointKm() >= 4.51 && event1.getDnPointKm() <= 5.18 && event1.getDir() == 2
										&& event1.getLocDetail().equals("eac_50") && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
								&& (event2.getDnPointKm() >= 4.51 && event2.getDnPointKm() <= 5.18
										&& event2.getDir() == 2 && event2.getLocDetail().equals("eac_50") && (event2
										.getLocCode() == LocationCode.EA_FLY_OVER || event2.getLocCode() == LocationCode.EA_UNDERPASS))
								||

								(event2.getDnPointKm() >= 4.51 && event2.getDnPointKm() <= 5.18 && event2.getDir() == 2
										&& event2.getLocDetail().equals("eac_50") && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
								&& (event1.getDnPointKm() >= 4.51 && event1.getDnPointKm() <= 5.18
										&& event1.getDir() == 2 && event1.getLocDetail().equals("eac_50") && (event1
										.getLocCode() == LocationCode.EA_FLY_OVER || event1.getLocCode() == LocationCode.EA_UNDERPASS))
								||

								(event1.getDnPointKm() >= 4.52 && event1.getDnPointKm() <= 5.31 && event1.getDir() == 1
										&& event1.getLocDetail().equals("eac_50") && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
								&& (event2.getDnPointKm() >= 4.52 && event2.getDnPointKm() <= 5.31
										&& event2.getDir() == 1 && event2.getLocDetail().equals("eac_50") && (event2
										.getLocCode() == LocationCode.EA_FLY_OVER || event2.getLocCode() == LocationCode.EA_UNDERPASS))
								||

								(event2.getDnPointKm() >= 4.52 && event2.getDnPointKm() <= 5.31 && event2.getDir() == 1
										&& event2.getLocDetail().equals("eac_50") && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
								&& (event1.getDnPointKm() >= 4.52 && event1.getDnPointKm() <= 5.31
										&& event1.getDir() == 1 && event1.getLocDetail().equals("eac_50") && (event1
										.getLocCode() == LocationCode.EA_FLY_OVER || event1.getLocCode() == LocationCode.EA_UNDERPASS))) {

							isFoUpAtgradeLinking = 1;
						}

					}

					if (event1.getLocDetail().equals("eac_51") && event2.getLocDetail().equals("eac_51")) {
						if ((event1.getDnPointKm() >= 7.79 && event1.getDnPointKm() <= 8.49
								&& event1.getLocDetail().equals("eac_51") && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
								&& (event2.getDnPointKm() >= 7.79 && event2.getDnPointKm() <= 8.49
										&& event2.getLocDetail().equals("eac_51") && (event2.getLocCode() == LocationCode.EA_FLY_OVER || event2
										.getLocCode() == LocationCode.EA_UNDERPASS))
								||

								(event2.getDnPointKm() >= 7.79 && event2.getDnPointKm() <= 8.49
										&& event2.getLocDetail().equals("eac_51") && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
								&& (event1.getDnPointKm() >= 7.79 && event1.getDnPointKm() <= 8.49
										&& event1.getLocDetail().equals("eac_51") && (event1.getLocCode() == LocationCode.EA_FLY_OVER || event1
										.getLocCode() == LocationCode.EA_UNDERPASS))
								||

								(event1.getDnPointKm() >= 9 && event1.getDnPointKm() <= 9.58
										&& event1.getLocDetail().equals("eac_51") && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
								&& (event2.getDnPointKm() >= 9 && event2.getDnPointKm() <= 9.58
										&& event2.getLocDetail().equals("eac_51") && (event2.getLocCode() == LocationCode.EA_FLY_OVER || event2
										.getLocCode() == LocationCode.EA_UNDERPASS))
								||

								(event2.getDnPointKm() >= 9 && event2.getDnPointKm() <= 9.58
										&& event2.getLocDetail().equals("eac_51") && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
								&& (event1.getDnPointKm() >= 9 && event1.getDnPointKm() <= 9.58
										&& event1.getLocDetail().equals("eac_51") && (event1.getLocCode() == LocationCode.EA_FLY_OVER || event1
										.getLocCode() == LocationCode.EA_UNDERPASS))
								||

								(event1.getDnPointKm() >= 15.46 && event1.getDnPointKm() <= 16.39
										&& event1.getLocDetail().equals("eac_51") && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
								&& (event2.getDnPointKm() >= 15.46 && event2.getDnPointKm() <= 16.39
										&& event2.getLocDetail().equals("eac_51") && (event2.getLocCode() == LocationCode.EA_FLY_OVER || event2
										.getLocCode() == LocationCode.EA_UNDERPASS))
								||

								(event2.getDnPointKm() >= 15.46 && event2.getDnPointKm() <= 16.39
										&& event2.getLocDetail().equals("eac_51") && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
								&& (event1.getDnPointKm() >= 15.46 && event1.getDnPointKm() <= 16.39
										&& event1.getLocDetail().equals("eac_51") && (event1.getLocCode() == LocationCode.EA_FLY_OVER || event1
										.getLocCode() == LocationCode.EA_UNDERPASS))
								||

								(event1.getDnPointKm() >= 17.62 && event1.getDnPointKm() <= 18.12
										&& event1.getLocDetail().equals("eac_51") && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
								&& (event2.getDnPointKm() >= 17.62 && event2.getDnPointKm() <= 18.12
										&& event2.getLocDetail().equals("eac_51") && (event2.getLocCode() == LocationCode.EA_FLY_OVER || event2
										.getLocCode() == LocationCode.EA_UNDERPASS))
								||

								(event2.getDnPointKm() >= 17.62 && event2.getDnPointKm() <= 18.12
										&& event2.getLocDetail().equals("eac_51") && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
								&& (event1.getDnPointKm() >= 17.62 && event1.getDnPointKm() <= 18.12
										&& event1.getLocDetail().equals("eac_51") && (event1.getLocCode() == LocationCode.EA_FLY_OVER || event1
										.getLocCode() == LocationCode.EA_UNDERPASS))) {

							isFoUpAtgradeLinking = 1;
						}
					}

					if (event1.getLocDetail().equals("eac_52") && event2.getLocDetail().equals("eac_52")) {
						if ((event1.getDnPointKm() >= 4.62 && event1.getDnPointKm() <= 6.57
								&& event1.getLocDetail().equals("eac_52") && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
								&& (event2.getDnPointKm() >= 4.62 && event2.getDnPointKm() <= 6.57
										&& event2.getLocDetail().equals("eac_52") && (event2.getLocCode() == LocationCode.EA_FLY_OVER || event2
										.getLocCode() == LocationCode.EA_UNDERPASS))
								||

								(event2.getDnPointKm() >= 4.62 && event2.getDnPointKm() <= 6.57
										&& event2.getLocDetail().equals("eac_52") && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
								&& (event1.getDnPointKm() >= 4.62 && event1.getDnPointKm() <= 6.57
										&& event1.getLocDetail().equals("eac_52") && (event1.getLocCode() == LocationCode.EA_FLY_OVER || event1
										.getLocCode() == LocationCode.EA_UNDERPASS))) {

							isFoUpAtgradeLinking = 1;
						}
					}

					if (event1.getLocDetail().equals("eac_56") && event2.getLocDetail().equals("eac_56")) {

						if (((((event1.getDnPointKm() >= 2.03 && event1.getDnPointKm() <= 7.73)
								|| (event1.getDnPointKm() >= 9.55 && event1.getDnPointKm() <= 10.12) || (event1
								.getDnPointKm() >= 14.93 && event1.getDnPointKm() <= 15.74))
								&& event1.getLocDetail().equals("eac_56") && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) && (((event2
								.getDnPointKm() >= 2.03 && event2.getDnPointKm() <= 7.73)
								|| (event2.getDnPointKm() >= 9.55 && event2.getDnPointKm() <= 10.12) || (event2
								.getDnPointKm() >= 14.93 && event2.getDnPointKm() <= 15.74))
								&& event2.getLocDetail().equals("eac_56") && (event2.getLocCode() == LocationCode.EA_FLY_OVER || event2
								.getLocCode() == LocationCode.EA_UNDERPASS)))

								||

								((((event2.getDnPointKm() >= 2.03 && event2.getDnPointKm() <= 7.73)
										|| (event2.getDnPointKm() >= 9.55 && event2.getDnPointKm() <= 10.12) || (event2
										.getDnPointKm() >= 14.93 && event2.getDnPointKm() <= 15.74))
										&& event2.getLocDetail().equals("eac_56") && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) && (((event1
										.getDnPointKm() >= 2.03 && event1.getDnPointKm() <= 7.73)
										|| (event1.getDnPointKm() >= 9.55 && event1.getDnPointKm() <= 10.12) || (event1
										.getDnPointKm() >= 14.93 && event1.getDnPointKm() <= 15.74))
										&& event1.getLocDetail().equals("eac_56") && (event1.getLocCode() == LocationCode.EA_FLY_OVER || event1
										.getLocCode() == LocationCode.EA_UNDERPASS)))) {
							isFoUpAtgradeLinking = 1;
						}
					}

					if (event1.getLocDetail().equals("eac_50") && event2.getLocDetail().equals("eac_50")) {

						// LOG.debug("event1.getDnPointKm()= " +
						// event1.getDnPointKm());
						// LOG.debug("event1.getLocDetail()= " +
						// event1.getLocDetail());

						if (((event1.getDnPointKm() >= 1.31 && event1.getDnPointKm() <= 1.91)
								|| (event1.getDnPointKm() >= 3.2 && event1.getDnPointKm() <= 3.77)
								|| ((event1.getDnPointKm() >= 4.51 && event1.getDnPointKm() <= 5.18) && event1.getDir() == 2) || ((event1
								.getDnPointKm() >= 4.52 && event1.getDnPointKm() <= 5.31) && event1.getDir() == 1))
								&& event1.getLocDetail().equals("eac_50")
								&& event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
							LOG.debug("event1 at grade");
							isEvent1AtGrade = 1;
						}
						if (((event2.getDnPointKm() >= 1.31 && event2.getDnPointKm() <= 1.91)
								|| (event2.getDnPointKm() >= 3.2 && event2.getDnPointKm() <= 3.77)
								|| ((event2.getDnPointKm() >= 4.51 && event2.getDnPointKm() <= 5.18) && event2.getDir() == 2) || ((event2
								.getDnPointKm() >= 4.52 && event2.getDnPointKm() <= 5.31) && event2.getDir() == 1))
								&& event2.getLocDetail().equals("eac_50")
								&& event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {

							isEvent2AtGrade = 1;
						}
					}

					if (event1.getLocDetail().equals("eac_51") && event2.getLocDetail().equals("eac_51")) {
						if (((event1.getDnPointKm() >= 7.79 && event1.getDnPointKm() <= 8.49)
								|| (event1.getDnPointKm() >= 9 && event1.getDnPointKm() <= 9.58)
								|| (event1.getDnPointKm() >= 15.46 && event1.getDnPointKm() <= 16.39) || (event1
								.getDnPointKm() >= 17.62 && event1.getDnPointKm() <= 18.12))
								&& event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
							isEvent1AtGrade = 1;
						}
						if (((event2.getDnPointKm() >= 7.79 && event2.getDnPointKm() <= 8.49)
								|| (event2.getDnPointKm() >= 9 && event2.getDnPointKm() <= 9.58)
								|| (event2.getDnPointKm() >= 15.46 && event2.getDnPointKm() <= 16.39) || (event2
								.getDnPointKm() >= 17.62 && event2.getDnPointKm() <= 18.12))
								&& event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
							isEvent2AtGrade = 1;
						}
					}

					if (event1.getLocDetail().equals("eac_52") && event2.getLocDetail().equals("eac_52")) {
						if ((event1.getDnPointKm() >= 4.62 && event1.getDnPointKm() <= 6.57)
								&& event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
							isEvent1AtGrade = 1;
						}
						if ((event2.getDnPointKm() >= 4.62 && event2.getDnPointKm() <= 6.57)
								&& event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
							isEvent2AtGrade = 1;
						}
					}

					/**
					 * WangDa modified for EA Phase 2
					 */
					if (event1.getLocDetail().equals("eac_56") && event2.getLocDetail().equals("eac_56")) {
						if (((event1.getDnPointKm() >= 2.03 && event1.getDnPointKm() <= 7.73)
								|| (event1.getDnPointKm() >= 9.55 && event1.getDnPointKm() <= 10.12) || (event1
								.getDnPointKm() >= 14.93 && event1.getDnPointKm() <= 15.74))
								&& event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
							isEvent1AtGrade = 1;
						}
						if (((event2.getDnPointKm() >= 2.03 && event2.getDnPointKm() <= 7.73)
								|| (event2.getDnPointKm() >= 9.55 && event2.getDnPointKm() <= 10.12) || (event2
								.getDnPointKm() >= 14.93 && event2.getDnPointKm() <= 15.74))
								&& event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
							isEvent2AtGrade = 1;
						}
					}

					event1.setKPEMultiEventType(1);
					if ((event1.getLocType() == LocationType.EMAS_ARTERIAL
							&& event2.getLocType() == LocationType.EMAS_ARTERIAL
							&& event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR
							&& event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR && isEvent1AtGrade == 0 && isEvent2AtGrade == 0)
							|| isFoUpAtgradeLinking == 1) {

						// only for shared equip display 1 page with 2 IRs info
						// case 1: 2 IRs happens on the same EAC
						// case 2: one IR on Flyover/Underpass, the other on
						// At-Grade Road

						// event2.setKPEMultiEventType(2);
						// event1.setMultiEventType(1);
						// event2.setMultiEventType(2);

						event2.setKPEMultiEventType(1);

						LOG.debug("111_setMultiEvent(true)");
					}

					else {
						event2.setKPEMultiEventType(1);
					}
				} else {
					event1.setKPEMultiEventType(0);
					event2.setKPEMultiEventType(0);
				}
		} catch (Exception exc) {
			LOG.error("Unexpected exception in Rule Engine " + exc.getMessage(), exc);
		}
	}

	public void generatePlan() {
		if (runThread == null) {
			runThread = new Thread(this);
			runThread.start();
		}
	}

	public void run() {
		try {
			if (planType == 0) {
				runNormal();
			} else if (planType == 1) {
				setFaxPagePhonePlan();
			} else if (planType == 2) {
				setTMDTIDTTDTSDPlan();
			} else if (planType == 3) {
				setAllPlanEway();
			}
		} catch (TEMException temEx) {
			LOG.error("Unable to run " + temEx.getMessage(), temEx);
		}
	}

	public void runNormal() {
		if (singleEventHandled) {
			LOG.debug("RuleEngine starts to generate plan. LinkScenariono=" + linkingScenarioNo + " Event[Irid="
					+ event.getIrId() + " LocType=" + event.getLocType() + " RoadName=" + event.getRoadName()
					+ " DnPoint=" + event.getDnPointKm() + " DangerType=" + event.getDangerType() + "]");
		} else {
			LOG.debug("RuleEngine starts to generate plan. LinkScenariono=" + linkingScenarioNo + " Event1[Irid="
					+ event1.getIrId() + " LocType=" + event1.getLocType() + " RoadName=" + event1.getRoadName()
					+ " DnPoint=" + event1.getDnPointKm() + "] Event2[Irid=" + event2.getIrId() + " LocType="
					+ event2.getLocType() + " RoadName=" + event2.getRoadName() + " DnPoint=" + event2.getDnPointKm()
					+ "]");
		}

		boolean send = false;
		try {
			if (TEMPpty.glideSimuOn) {
				int DSForPrint = DSSimulator.getDSSimulatedValue(count, highDsTimes, dsSimulationType);
				LOG.debug("Time:" + count);
				LOG.debug("DS:" + DSForPrint);
			}

			if (isNoPlan()) {
				sendPlan(TEMEngine.getStatusNoPlan());
			} else {
				Hashtable planLockStatusTable = new Hashtable();
				SimulatingLockPlan planStatus = new SimulatingLockPlan();

				if (TEMPpty.glideSimuOn) {
					planStatus.initialize();
				}

				if (!isFinished()) {
					if (singleEventHandled) {
						LOG.debug("single event processing...");

						singleEventProcess(planLockStatusTable, planStatus);
					} else if (!isFinished()
							&& (((TEMEvent) eventVtr.elementAt(0)).getLocType() == LocationType.ARTERIAL_ROAD || ((TEMEvent) eventVtr
									.elementAt(1)).getLocType() == LocationType.ARTERIAL_ROAD)) {
						LOG.debug("Arterial Rd IRs Processing...");

						ARLinkIRsProcess(planLockStatusTable);
						// STAN: changed the condition from locType != 2 to
						// include only eway and tunnel (0 and 1)
					} else if ((event1.getLocType() == LocationType.EXPRESSWAY || event1.getLocType() == LocationType.TUNNEL)
							&& (event2.getLocType() == LocationType.EXPRESSWAY || event2.getLocType() == LocationType.TUNNEL)) {
						boolean isEvent1OnCTEorTUN = event1.getRoadName().equalsIgnoreCase(ExpresswayName.CTE) || event1.getRoadName().equalsIgnoreCase(ExpresswayName.TUN);
						boolean isEvent2OnCTEorTUN = event2.getRoadName().equalsIgnoreCase(ExpresswayName.CTE) || event2.getRoadName().equalsIgnoreCase(ExpresswayName.TUN);
						boolean bothEventsOnCTEorTUN = isEvent1OnCTEorTUN && isEvent2OnCTEorTUN;
						if( (event1.getLocCode() == LocationCode.EWAY_MAIN_CARRIAGEWAY) && (event2.getLocCode() == LocationCode.EWAY_MAIN_CARRIAGEWAY)){
							if (event1.getRoadName().equalsIgnoreCase(event2.getRoadName())
									&& Math.abs(event1.getDnPointKm() - event2.getDnPointKm()) <= TEMPpty.alertZoneLengthMainWay
									&& event1.getType() == event2.getType()) {
								// STAN 25/05/2010: if the 2 IR are on the same
								// eway, have the same type of incident and are
								// within alert zone
								// fire rules ONCE for both IR (no merging of two
								// different plans)

								multiEventProcessSameTypeSameEway(event1, event2);
							} else if ( (event1.getRoadName().equalsIgnoreCase(event2.getRoadName()) || bothEventsOnCTEorTUN )
									&& upgradedEway.contains(event1.getRoadName()) ) {
								// Get plan for EMAS Full Graphic equipment (TIP/TEP/TTP/TSP)
								TEMPlanDetail plan = getPlanMultiEventDiffTypeSameEway(event1, event2);
								if (plan != null) {
									this.plan.addActionsToTEMPlan(plan);
								}

								// MultiEventType has been modified when getting plan for EE equipment (getPlanMultiEventDiffTypeSameEway)
								event1.setMultiEventType(0);
								event2.setMultiEventType(0);

								// Get plan for EMAS Full Text equipment (TID/TED/TMD/TTD/TSD)
								// Plan for EMAS Full Graphic equipment (TIP/TEP/TTP/TSP) are generated as well, since the IRs are process as single event individually.
								TEMPlanDetail subPlan = getPlanTwoIRsDirectMerge();
								if (subPlan != null) {
									// Filter out the single IR plans generated for EMAS Full Graphic equipment
									
									// Modified by Tian He on 22/10/2015
									// There is a case where the equipment affected by second IR; however, it is not included into the final plan.
									//subPlan.filterEEFromTEMPlan();
									subPlan.filterExistEEFromTEMPlan(this.plan);
									this.plan.addActionsToTEMPlan(subPlan);
								}

								sendPlan();
							} else {
								twoIRsDirectMerge();
							}
						}
						else{
							twoIRsDirectMerge();
						}
					} else if (event1.getLocType() == LocationType.EMAS_ARTERIAL
							|| event2.getLocType() == LocationType.EMAS_ARTERIAL) {
						// ST 26/07/2010 : added for RP147-EA
						if (linkingScenarioNo == 31) {
							// merge plan A and plan B
							send = true;
							twoEaIRsDirectMerge(send);
						} else if (linkingScenarioNo == 32) {
							// fire rules once for 2 IR
							send = true;
							multiEaEventsProcess(event1, event2, send);
						} else if (linkingScenarioNo == 33) {
							// merge all junction plans
							send = true;
							junctionIRsDirectMerge(this.eventVtr, send);
						} else if (linkingScenarioNo == 30 || linkingScenarioNo == 34) {
							// linkingScenario 30 = multiple IR involving a
							// junction Ir; incident + heavy traffic 33 +
							// 32
							// linkingScenario 34 = multiple IR involving a
							// junction Ir; 2 heavy traffic or 2 incidents
							// 33 + 31

							// modified by YL for linkingScenarioNo == 30 null
							// pointer exception
							// send = true;

							junctionIRsDirectMerge(linkingScenarioNo);
						} else if (linkingScenarioNo == 35) {
							send = true;
							multiEventsEacEwayDirectExitFullGraphic(event1, event2, send);
						} else if (linkingScenarioNo == 36) {
							send = true;
							multiEaEventsProcessForFullGraphic(event2, event1, send);
						} else if (linkingScenarioNo == 37) {
							send = true;
							multiEventsEacEwayExitThruCNFullGraphic(this.eventVtr, send);
						} else if (linkingScenarioNo == 38) {
							send = true;
							multiEventsEacOnCNEwayExitFullGraphic(this.eventVtr, send);
						}
					}
				}
				planLockStatusTable = null;
				planStatus = null;
			}
		} catch (Exception e) {
			LOG.error("Exception during TEM plan generation: " + e.getMessage(), e);
			sendPlan(TEMEngine.getStatusUnknownError());
		} finally {
			clearBuffer();
		}

		LOG.debug("RuleEngine completes plan generation");
	}

	public void setTMDTIDTTDTSDPlan() throws TEMException {
		if (singleEventHandled) {
			TEMRuleContext agent = new TEMRuleContext(event);

			plan = agent.getPlanForSingleEwayIR();
			// ST: 18/03/2010 added for memory leak error
			agent.retractAll();
			agent.end();

			agent = null;
		}
	}

	public void setFaxPagePhonePlan() throws TEMException {
		runNormal();
	}

	public void setAllPlanEway() throws TEMException {
	}

	private void twoIRsDirectMerge() {
		event1.setDnPointKmOfDnEvent(-1F);
		event1.setDnPointKmOfUpEvent(-1F);

		TEMRuleContext agent1 = new TEMRuleContext(event1);
		TEMPlanDetail plan1 = agent1.getPlanForSingleEwayTunnelIR();
		// ST: 18/03/2010 added for memory leak error

		LOG.debug("====================> Retracting agent");
		agent1.retractAll();
		agent1.end();

		agent1 = null;
		LOG.debug("====================> Agent retracted");

		event2.setDnPointKmOfDnEvent(-1F);
		event2.setDnPointKmOfUpEvent(-1F);

		TEMRuleContext agent2 = new TEMRuleContext(event2);
		TEMPlanDetail plan2 = agent2.getPlanForSingleEwayTunnelIR();

		// ST: 18/03/2010 added for memory leak error
		LOG.debug("====================> Retracting agent");
		agent2.retractAll();
		agent2.end();

		agent2 = null;
		LOG.debug("====================> Agent retracted");

		plan = getMergedPlansOnSameEway(plan1, plan2, event1.getLocType(), event2.getLocType());
		sendPlan(PlanChecker.getPlanStatus(plan));

	}

	// Duplication of method twoIRsDirectMerge() without the action of sending plan,
	// instead the generated plan is returned for further process.
	private TEMPlanDetail getPlanTwoIRsDirectMerge() {
		TEMPlanDetail plan = null;
		event1.setDnPointKmOfDnEvent(-1F);
		event1.setDnPointKmOfUpEvent(-1F);

		TEMRuleContext agent1 = new TEMRuleContext(event1);
		TEMPlanDetail plan1 = agent1.getPlanForSingleEwayTunnelIR();
		// ST: 18/03/2010 added for memory leak error

		LOG.debug("====================> Retracting agent");
		agent1.retractAll();
		agent1.end();

		agent1 = null;
		LOG.debug("====================> Agent retracted");

		event2.setDnPointKmOfDnEvent(-1F);
		event2.setDnPointKmOfUpEvent(-1F);

		TEMRuleContext agent2 = new TEMRuleContext(event2);
		TEMPlanDetail plan2 = agent2.getPlanForSingleEwayTunnelIR();

		// ST: 18/03/2010 added for memory leak error
		LOG.debug("====================> Retracting agent");
		agent2.retractAll();
		agent2.end();

		agent2 = null;
		LOG.debug("====================> Agent retracted");

		plan = getMergedPlansOnSameEway(plan1, plan2, event1.getLocType(), event2.getLocType());
		return plan;
	}

	private void twoEaIRsDirectMerge(boolean send) {
		event1.setDnPointKmOfDnEvent(-1F);
		event1.setDnPointKmOfUpEvent(-1F);

		TEMRuleContext agent1 = new TEMRuleContext(event1);
		TEMPlanDetail plan1 = null;

		if (event1.getLocType() == DataConfig.LOC_TYPE_EA) {
			plan1 = agent1.getPlanForSingleEaIR();
			LOG.debug("here is 1_plan1= " + plan1);
		} else {
			LOG.debug("here is 2");

			plan1 = agent1.getPlanForSingleEwayTunnelIR();
		}
		// ST: 18/03/2010 added for memory leak error

		LOG.debug("====================> Retracting agent");
		agent1.retractAll();
		agent1.end();

		agent1 = null;
		LOG.debug("====================> Agent retracted");

		event2.setDnPointKmOfDnEvent(-1F);
		event2.setDnPointKmOfUpEvent(-1F);

		TEMRuleContext agent2 = new TEMRuleContext(event2);
		TEMPlanDetail plan2 = null;
		if (event2.getLocType() == DataConfig.LOC_TYPE_EA) {
			plan2 = agent2.getPlanForSingleEaIR();
			LOG.debug("here is plan2= " + plan2);
		} else {
			LOG.debug("here is 4");
			plan2 = agent2.getPlanForSingleEwayTunnelIR();
			LOG.debug("plan2=" + plan2);
		}

		// ST: 18/03/2010 added for memory leak error
		LOG.debug("====================> Retracting agent");
		agent2.retractAll();
		agent2.end();

		agent2 = null;
		LOG.debug("====================> Agent retracted");

		plan = getMergedPlansOnSameEway(plan1, plan2, event1.getLocType(), event2.getLocType());

		LOG.debug("222_plan1= " + plan1);
		LOG.debug("222_plan2= " + plan2);

		if (send) {
			sendPlan(PlanChecker.getPlanStatus(plan));
		}
	}

	private class JunctionPlan {
		public final String key;
		public final TEMPlanDetail plan;
		public JunctionPlan(String key, TEMPlanDetail plan) { 
			this.key = key; 
			this.plan = plan; 
		} 
	}

	private void junctionIRsDirectMerge(Vector events, boolean send) throws TEMException {
		LOG.debug("junctionIRsDirectMerge start. Send - [" + send + "]");
		TEMPlanDetail planOld = null;
		int mainIrId = -1;
		TEMEventDetail mainIr = null;

		Hashtable plans = new Hashtable();
		for (int i = 0; i < events.size(); i++) {
			TEMEventDetail temEvent = (TEMEventDetail) events.get(i);
			if (temEvent.getDisplayLinkIrId() < 0) {
				mainIr = temEvent;
			}
		}

		int MAIN_count = 0;
		int CN_count = 0;
		int OPP_EAC_count = 0;
		int LR_count = 0;
		for (int i = 0; i < events.size(); i++) {
			TEMEventDetail temEvent = (TEMEventDetail) events.get(i);

			if (temEvent.getDisplayLinkIrId() > 0) {
				// Entao 20 May 2014
				// Copy lane blockage information from MainIR to SubIR, so that the plans generate will reflect the correct lane blocking status.
				temEvent.setLaneBlockage(mainIr.getLaneBlockage());
				mainIrId = temEvent.getDisplayLinkIrId();
			}
			LOG.debug("junctionIRsDirectMerge::Event" + i + " - [" + temEvent.toString() + "]");
			// temEvent.setDnPointKmOfDnEvent(-1F);

			JunctionPlan item = getPlanForSingleJunctionIR(temEvent);
			
			// All the case from the getPlanForSingleJunctionIR() function...
			String key = item.key;
			if(item.key.equalsIgnoreCase("MAIN")){
				key = key + MAIN_count;
				MAIN_count++;
			} else if (item.key.equalsIgnoreCase("CN")){
				key = key + CN_count;
				CN_count++;
			} else if (item.key.equalsIgnoreCase("OPP_EAC")){
				key = key + OPP_EAC_count;
				OPP_EAC_count++;
			} else if (item.key.equalsIgnoreCase("LR")){
				key = key + LR_count;
				LR_count++;
			}
			plans.put(key, item.plan);
		}

		// merge the plans
		Enumeration ePlan = plans.elements();
		while (ePlan.hasMoreElements()) {
			this.plan = (TEMPlanDetail) ePlan.nextElement();
			if (planOld != null) {
				this.plan = getMergedPlansOnSameEway(planOld, this.plan, DataConfig.LOC_TYPE_EA, DataConfig.LOC_TYPE_EA);
			}

			planOld = this.plan;
		}

		// Merge the actions for EE equipment into the final plan.
		// The action for the same equipment will be overwritten by the later action.
		// Thus the priority will be CN > LR > MAIN > OPP_EAC
		TEMPlanDetail mergedEEPlan = new TEMPlanDetail();
		Object item = null;
		
		// Merging OPP_EAC...
		for(int i=0 ; i<OPP_EAC_count; i++){
			String key = "OPP_EAC" + i;
			item = plans.get(key);
			if (item != null) {
				TEMPlanDetail eePlan = (TEMPlanDetail)item;
				mergedEEPlan.appendEEFromTEMPlan(eePlan);
			}
		}

		// Merging MAIN...
		for(int i=0 ; i<MAIN_count; i++){
			String key = "MAIN" + i;
			item = plans.get(key);
			if (item != null) {
				TEMPlanDetail eePlan = (TEMPlanDetail)item;
				mergedEEPlan.appendEEFromTEMPlan(eePlan);
			}
		}

		for(int i=0 ; i<LR_count; i++){
			String key = "LR" + i;
			item = plans.get(key);
			if (item != null) {
				TEMPlanDetail eePlan = (TEMPlanDetail)item;
				mergedEEPlan.appendEEFromTEMPlan(eePlan);
			}
		}

		for(int i=0 ; i<CN_count; i++){
			String key = "CN" + i;
			item = plans.get(key);
			if (item != null) {
				TEMPlanDetail eePlan = (TEMPlanDetail)item;
				mergedEEPlan.appendEEFromTEMPlan(eePlan);
			}
		}

		LOG.debug("Merged EE plan:" + mergedEEPlan.toString());

		// Filter out the actions generated for EMAS Enhancement (TT187) equipment (TIP/TEP/TTP/TSP).
		// Actions for EE equipment will be added by appending the mergedEEPlan above.
		this.plan.filterEEFromTEMPlan();

		this.plan.addActionsToTEMPlan(mergedEEPlan);
		this.plan.setIRID(mainIrId);
		if (send) {
			sendPlan(PlanChecker.getPlanStatus(this.plan));
		}
	}

	private JunctionPlan getPlanForSingleJunctionIR(final TEMEventDetail temEvent) {
		LOG.debug("getPlanForSingleJunctionIR start. IRID=" + temEvent.getIrId());
		TEMRuleContext agent = new TEMRuleContext(temEvent);
		TEMPlanDetail plan = null;
		plan = agent.getPlanForSingleEaIR();
		System.out.println(plan.toString());

		String key = "";
		if (temEvent.getLocCode() == LocationCode.EA_JUNCTION
				&& temEvent.getLocType() == LocationType.EMAS_ARTERIAL) {
			key = "MAIN";
		}

		if (temEvent.getLocCode() == LocationCode.EA_CONNECTING_ROAD
				&& temEvent.getLocType() == LocationType.EMAS_ARTERIAL) {
			key = "CN";
		}

		if (temEvent.getLocCode() == LocationCode.EA_MAIN_CORRIDOR
				&& temEvent.getLocType() == LocationType.EMAS_ARTERIAL) {
			key = "OPP_EAC";
		}

		if (temEvent.getLocCode() == LocationCode.EA_LEADING_ROAD
				&& temEvent.getLocType() == LocationType.EMAS_ARTERIAL) {
			key = "LR";
		}

		JunctionPlan item = new JunctionPlan (key, plan);

		LOG.debug("====================> Retracting agent");
		agent.retractAll();
		agent.end();

		agent = null;
		LOG.debug("====================> Agent retracted");
		return item;
	}

	private void junctionIRsDirectMerge(int linkingScenario) throws TEMException {
		TEMEventDetail temEvent = null;
		TEMEventDetail temEventMain = null;
		TEMEventDetail temEventOther = null;
		TEMPlanDetail planOld = null;
		boolean send = false;

		Vector subDisplayIRs = new Vector();

		// extract the subs IR from the junction IRs - get the combined plan for sub IRs only
		for (int i = 0; i < this.eventVtr.size(); i++) {
			temEvent = (TEMEventDetail) eventVtr.get(i);

			if (temEvent.getDisplayLinkIrId() > 0) {
				subDisplayIRs.add(temEvent);
			} else if (temEvent.getDisplayLinkIrId() < 0 && temEvent.getLinkIRID() < 0) {
				temEventMain = new TEMEventDetail(temEvent);
			} else if (temEvent.getLinkIRID() > 0) {
				temEventOther = new TEMEventDetail(temEvent);
			}
		}

		junctionIRsDirectMerge(subDisplayIRs, send);

		planOld = this.plan;
		System.out.println(planOld.toString());

		// LOG.debug("linkingScenario= " + linkingScenario);
		// run the multiple IR : main IR + Eway IR
		if (linkingScenario == 30) {
			// run once for the 2 IRs
			// set the multi type number of the event again
			// (don't know why they lost their multi event type value...)
			// this is used to define exit A, B, C, D

			temEventMain.setMultiEventType(1);
			temEventOther.setMultiEventType(2);

			multiEaEventsProcess(temEventMain, temEventOther, send);

		} else if (linkingScenario == 34) {
			// run twice for the two IRs
			twoEaIRsDirectMerge(send);
		}

		// merge the plans
		// 1-remove duplicate TID from junction plan
		Vector jTidList = planOld.getTIDSigns();
		Vector mTidList = plan.getTIDSigns();

		for (int j = 0; j < mTidList.size(); j++) {
			final IVMSSign mTid = (IVMSSign) mTidList.get(j);
			for (int k = 0; k < jTidList.size(); k++) {
				final IVMSSign jTid = (IVMSSign) jTidList.get(k);

				LOG.debug("mTid.getEqtSiteID()= " + mTid.getEqtSiteID());
				LOG.debug("jTid.getEqtSiteID()= " + jTid.getEqtSiteID());

				if (mTid.getEqtSiteID().equals(jTid.getEqtSiteID())) {
					jTidList.remove(k);
					break;
				}
			}
		}

		// 2-remove duplicate AVMS from other IR plan
		Vector jAvmsList = planOld.getAVMSSigns();
		Vector mAvmsList = plan.getAVMSSigns();

		for (int j = 0; j < jAvmsList.size(); j++) {
			final AVMSSign jAvms = (AVMSSign) jAvmsList.get(j);
			for (int k = 0; k < mAvmsList.size(); k++) {
				final AVMSSign mAvms = (AVMSSign) mAvmsList.get(k);

				LOG.debug("mAvms.getEqtSiteID()= " + mAvms.getEqtSiteID());
				LOG.debug("jAvms.getEqtSiteID()= " + jAvms.getEqtSiteID());

				if (mAvms.getEqtSiteID().equals(jAvms.getEqtSiteID())) {
					mAvmsList.remove(k);
					break;
				}
			}
		}

		// 3- merge the plan
		plan = getMergedPlansOnSameEway(planOld, plan, DataConfig.LOC_TYPE_EA, DataConfig.LOC_TYPE_EA);
		sendPlan(PlanChecker.getPlanStatus(plan));
	}

	private void ARLinkIRsProcess(Hashtable planLockStatusTable) {
		triggerGLIDE = true;
		int degSat = DSSimulator.getDSSimulatedValue(count, highDsTimes, dsSimulationType);
		LOG.debug("Time:" + count);
		LOG.debug("DS:" + degSat);

		try {
			TEMRuleContext agentFor2AR = new TEMRuleContext(event1, event2, count, planLockStatusTable);

			if (!isFinished()) {
				plan = agentFor2AR.getPlanForTwoIRonArterialRoad();

				if (TEMPpty.glideSimuOn) {
					SimulatingLockPlan simulatingLockPlan = new SimulatingLockPlan(plan);
					simulatingLockPlan.lockPlan();
				}

				sendPlan(PlanChecker.getPlanStatus(plan), TEMEngine.getIPImplementationStatus(irId), count);

				planLockStatusTable = agentFor2AR.getPlanLockStatusTable();

				LOG.debug("====================> Retracting agent");
				agentFor2AR.retractAll();
				agentFor2AR.end();
				agentFor2AR = null;
				LOG.debug("====================> Agent retracted");

				if (PlanChecker.getPlanStatus(plan) == 0) {
					if (!isFinished())
						Thread.sleep(TEMPpty.glideCheckIntv);
					count = count + 1;
				}
			}

		} catch (InterruptedException ie) {
			LOG.error("Error in arterial road rules " + count, ie);
		}
	}

	private void singleEventProcess(Hashtable planLockStatusTable, SimulatingLockPlan planStatus) {
		if (event.getLocType() == LocationType.EXPRESSWAY || event.getLocType() == LocationType.TUNNEL) {

			// EWAY/Tunnel Entrance
			if (event.getLocCode() != 2) {

				// Main Carriageway / Exit
				if ((event.getLocCode() == 0 || event.getLocCode() == 1)
						&& (event.isTotalClosure() && event.getLocCode() == 0 || event.getQLength() > TEMPpty.massJamLength)
						&& event.getType() != EventType.HEAVY_TRAFFIC && !isFinished()) {

					try {
						LOG.debug(String.valueOf(System.currentTimeMillis() + " Start new TEMRuleContext(...)"));
						TEMRuleContext agent = null;

						if (!isFinished()) {
							agent = new TEMRuleContext(event, count, planLockStatusTable);

							if (!isFinished()) {
								plan = agent.getPlanForARRelatedEwayIR();

								if (agent.isAffectingSite() && !isFinished()) {
									triggerGLIDE = true;

									if (TEMPpty.glideSimuOn) {
										SimulatingLockPlan simulatingLockPlan = new SimulatingLockPlan(plan);
										simulatingLockPlan.lockPlan();
									}

									sendPlan(PlanChecker.getPlanStatus(plan),
											TEMEngine.getIPImplementationStatus(irId), count);

									planLockStatusTable = agent.getPlanLockStatusTable();

									// ST: 18/03/2010 added for memory leak
									// error
									LOG.debug("====================> Retracting agent");
									agent.retractAll();
									agent.end();

									agent = null;
									LOG.debug("====================> Agent retracted");

									if (!isFinished()) {
										Thread.sleep(TEMPpty.glideCheckIntv);
									}

									count = count + 1;
								} else {
									sendPlan(PlanChecker.getPlanStatus(plan));
								}
							}
						}

					} catch (InterruptedException ie) {
						LOG.debug("Error in arterial road rules ", ie);
					}
				} else {
					TEMRuleContext agent = new TEMRuleContext(event);

					LOG.debug("event.congStatus = " + event.getCongtStatus());
					LOG.debug("Getting plan for single IR on Eway/Tunnel");
					plan = agent.getPlanForSingleEwayTunnelIR();

					// ST: 18/03/2010 added for memory leak error
					LOG.debug("====================> Retracting agent");

					agent.retractAll();
					agent.end();

					agent = null;

					LOG.debug("====================> Agent retracted");
					LOG.debug("Plan generated by ILOG: " + plan.toString());
					sendPlan(PlanChecker.getPlanStatus(plan));
				}
			} else if (!isFinished())
				try {
					TEMRuleContext agent = new TEMRuleContext(event, count, planLockStatusTable);
					TEMPlanDetail planTemp = null;

					if (!isFinished()) {
						planTemp = agent.getPlanForARRelatedEwayIR();

						if (agent.isAffectingSite() && event.getType() != EventType.HEAVY_TRAFFIC && !isFinished()) {

							triggerGLIDE = true;
							if (plan.getLUSSigns().size() > 0) {
								planTemp.addLUSSignVtr(plan.getLUSSigns());
							}
							if (plan.getTEDSigns().size() > 0) {
								planTemp.addTEDSignVtr(plan.getTEDSigns());
							}
							plan = planTemp;

							if (TEMPpty.glideSimuOn) {
								SimulatingLockPlan simulatingLockPlan = new SimulatingLockPlan(plan);
								simulatingLockPlan.lockPlan();
							}
							sendPlan(PlanChecker.getPlanStatus(plan), TEMEngine.getIPImplementationStatus(irId), count);
							planLockStatusTable = agent.getPlanLockStatusTable();

							// ST: 18/03/2010 added for memory leak error
							LOG.debug("====================> Retracting agent");
							agent.retractAll();
							agent.end();

							agent = null;
							LOG.debug("====================> Agent retracted");

							if (!isFinished())
								Thread.sleep(TEMPpty.glideCheckIntv);
							count = count + 1;
						} else {
							if (plan.getLUSSigns().size() > 0) {
								planTemp.addLUSSignVtr(plan.getLUSSigns());
							}
							if (plan.getTEDSigns().size() > 0) {
								planTemp.addTEDSignVtr(plan.getTEDSigns());
							}
							plan = planTemp;

							sendPlan(PlanChecker.getPlanStatus(plan));
						}
					}

				} catch (InterruptedException ie) {
					LOG.debug("Error in single event(on eway and tunnel at entrance) rules ", ie);
				}
		} else if (event.getLocType() == LocationType.ARTERIAL_ROAD && !isFinished()) {
			triggerGLIDE = true;

			try {
				TEMRuleContext agentSingAR = new TEMRuleContext(event, count, planLockStatusTable);
				if (!isFinished()) {
					plan = agentSingAR.getPlanForSingleArterialRoadIR();

					if (TEMPpty.glideSimuOn) {
						SimulatingLockPlan simulatingLockPlan = new SimulatingLockPlan(plan);
						simulatingLockPlan.lockPlan();
					}

					sendPlan(PlanChecker.getPlanStatus(plan), TEMEngine.getIPImplementationStatus(irId), count);

					planLockStatusTable = agentSingAR.getPlanLockStatusTable();

					if (PlanChecker.getPlanStatus(plan) != TEMEngine.getStatusNoPlan()) {
						LOG.debug("RuleEngine sleep for 15 mins");
						if (!isFinished()) {
							Thread.sleep(TEMPpty.glideCheckIntv);
						}
						count = count + 1;
						isGetARIPPaused = true;
					}
				}

				// ST: 18/03/2010 added for memory leak error
				agentSingAR.retractAll();
				agentSingAR.end();

				agentSingAR = null;
			} catch (InterruptedException ie) {

				LOG.debug("Error in arterial road rules", ie);
			}
			// ST: added for RP147-EA enhancement
		} else if (event.getLocType() == LocationType.EMAS_ARTERIAL && !isFinished()) {
			TEMRuleContext agentEA = new TEMRuleContext(event);
			LOG.debug("Getting plan for single IR on EMAS Arterial");

			// error here, check
			plan = agentEA.getPlanForSingleEaIR();

			agentEA.retractAll();
			agentEA.end();
			agentEA = null;

			LOG.debug("Plan generated by ILOG: " + plan.toString());
			sendPlan(PlanChecker.getPlanStatus(plan));

		} // end of RP147-EA enhancement
	}

	public void sendPlan() {
		if (planType == 0) {
			try {
				int planStatus = PlanChecker.getPlanStatus(plan);
				plan.setIRID(irId);
				if (planStatus == TEMEngine.getStatusNoPlan()) {
					LOG.debug("No plan proposed by TEM RuleEngine for IR:" + irId);
				}

				if (!isFinished()) {
					LOG.debug("Plan proposed by TEM RuleEngine for IR:" + irId);
					PlanChecker.displayResult(plan);
					TEMEngine.sendTEMPlan(plan, planStatus);
				}
			} catch (TEMException temEx) {
				LOG.debug("Error when sending plan ", temEx);
			}
		}
		clearBuffer();
	}

	public void sendPlan(int planStatus) {
		if (planType == 0) {
			try {
				plan.setIRID(irId);
				if (planStatus == TEMEngine.getStatusNoPlan()) {
					LOG.debug("No plan proposed by TEM RuleEngine for IR:" + irId);
				}

				if (!isFinished()) {
					LOG.debug("Plan proposed by TEM RuleEngine for IR:" + irId);
					PlanChecker.displayResult(plan);
					TEMEngine.sendTEMPlan(plan, planStatus);
				}
			} catch (TEMException temEx) {
				LOG.debug("Error when sending plan ", temEx);
			}
		}
		clearBuffer();
	}

	public void sendPlan(int planStatus, boolean isPreviousARIPImplemented, int count) {
		if (planType == 0) {
			try {
				plan.setIRID(irId);

				if (planStatus == TEMEngine.getStatusNoPlan()) {
					LOG.debug("No plan proposed by TEM RuleEngine for " + irId);
				}

				if (TEMPpty.glideSimuOn) {
					TEMEngine.sendTEMPlanWithGlideIP(plan, planStatus);
				} else if (count == 0) {
					TEMEngine.sendTEMPlanWithGlideIP(plan, planStatus);
					LOG.debug("time 0: RuleEngine send ARPlan");
				} else if (isPreviousARIPImplemented) {
					TEMEngine.sendTEMPlanWithGlideIP(plan, planStatus);
					LOG.debug(new StringBuffer("time ").append(count).append(": RuleEngine send ARPlan"));
				}
			} catch (TEMException temEx) {
				LOG.debug("Error when sending plan ", temEx);
			}
		}
	}

	public synchronized void setFinished(boolean newvalue) {
		threadFinished = newvalue;
	}

	public synchronized boolean isFinished() {
		return threadFinished;
	}

	public boolean isNoPlan() {
		boolean isNoPlan = false;
		if (!singleEventHandled) {
			if (eventVtr.size() == 2) {
				if (event1.getLocType() == LocationType.EXPRESSWAY && event2.getLocType() == LocationType.EXPRESSWAY) {
					if (event1.getLocType() == LocationType.ARTERIAL_ROAD
							&& event2.getLocType() == LocationType.ARTERIAL_ROAD) {
						isNoPlan = false;
					}

					if (ExpresswayName.KPE.equals(event1.getRoadName())
							|| ExpresswayName.KPE.equals(event2.getRoadName())) {
						isNoPlan = false;
					} else if (!TEMPpty.linkedIrTunExientChk
							&& event1.getLocType() == LocationType.TUNNEL
							&& event2.getLocType() == LocationType.TUNNEL
							&& (event1.getLocCode() != LocationCode.TUN_MAIN_CARRIAGEWAY || event2.getLocCode() != LocationCode.TUN_MAIN_CARRIAGEWAY)) {
						isNoPlan = true;
					} else if (!TEMPpty.linkedIrDirChk && event1.getDir() != event2.getDir()) {
						isNoPlan = true;
					} else if (!TEMPpty.linkedIrTotClsChk
							&& ((new Config()).getClosureStatus(event1) == 1 || (new Config()).getClosureStatus(event2) == 1)) {
						isNoPlan = true;
					} else if (event1.getType() != EventType.HEAVY_TRAFFIC
							&& event2.getType() != EventType.HEAVY_TRAFFIC
							&& !event1.getRoadName().equals(event2.getRoadName())
							&& event1.getLocCode() != 2
							&& (!ExpresswayName.AYE.equals(event1.getRoadName())
									&& !ExpresswayName.ECP.equals(event1.getRoadName()) || !ExpresswayName.AYE
									.equals(event2.getRoadName()) && !ExpresswayName.ECP.equals(event2.getRoadName()))) {
						isNoPlan = true;
					} else if (!TEMPpty.linkedIrSubNumTypeChk && event1.getType() == EventType.HEAVY_TRAFFIC
							&& event2.getType() == EventType.HEAVY_TRAFFIC
							&& !ExpresswayName.AYE.equals(event1.getRoadName())
							&& !ExpresswayName.ECP.equals(event1.getRoadName())
							&& !ExpresswayName.AYE.equals(event2.getRoadName())
							&& !ExpresswayName.ECP.equals(event2.getRoadName())) {
						isNoPlan = true;
					}
				}
			} else if (!TEMPpty.linkedIrSubNumTypeChk
					&& eventVtr.size() == 3
					&& event3 != null
					&& (event1.getType() == EventType.HEAVY_TRAFFIC || event2.getType() == EventType.HEAVY_TRAFFIC
							|| event3.getType() != EventType.HEAVY_TRAFFIC
							|| !ExpresswayName.AYE.equals(event1.getRoadName())
							&& !ExpresswayName.ECP.equals(event1.getRoadName())
							|| !ExpresswayName.AYE.equals(event2.getRoadName())
							&& !ExpresswayName.ECP.equals(event2.getRoadName()) || !ExpresswayName.AYE.equals(event3
							.getRoadName()) && !ExpresswayName.ECP.equals(event3.getRoadName()))) {
				isNoPlan = true;
			}
		}

		return isNoPlan;
	}

	public synchronized void activateREforARIP() {
		isGetARIPPaused = false;
		LOG.debug(" pause pauseThread(), wait for activating Tread to get AR IP");
		notify();
	}

	public void waiting() {
		while (isGetARIPPaused)
			try {
				synchronized (this) {
					LOG.debug("RuleEngine waiting...");
					wait();
				}
			} catch (InterruptedException ex) {
				LOG.error("InterruptedException in activateREforARIP: " + ex.getMessage(), ex);
			}
		LOG.debug("RuleEngine NOT waiting...");
	}

	public void clearBuffer() {
		event = null;
		event1 = null;
		event2 = null;
		event3 = null;
		plan = null;
		eventVtr = null;
	}

	public void setGISEwaylayoutDataSyn(boolean isGISEwaylayoutDataSyn) {
		this.isGISEwayLayDataSyn = isGISEwaylayoutDataSyn;
	}

	public boolean isGISEwaylayoutDataSyn() {
		return this.isGISEwayLayDataSyn;
	}

	// This method fires ONCE the rules for the two events and generate one plan
	// for both
	private void multiEventProcessSameTypeSameEway(final TEMEventDetail event1, final TEMEventDetail event2) {

		TEMRuleContext context = null;

		try {
			boolean isEaMultiple = false;
			context = new TEMRuleContext(event1, event2, isEaMultiple);
			plan = context.getPlanForTwoIRonSameEway();

			LOG.debug("Detail of plan for multi event same eway, same incident type within alert zone:");
			LOG.debug(plan.toString());
			// Empty working memory and agenda
			context.retractAll();
			context.end();

			sendPlan(PlanChecker.getPlanStatus(plan));

		} catch (final Exception e) {
			LOG.debug("Exception in getPlanForMultipleEvents = " + e.getMessage(), e);
		}
	}

	// This method fires ONCE the rules for the two events and generate one plan
	// for both
	private void multiEventProcessDiffTypeSameEway(final TEMEventDetail event1, final TEMEventDetail event2) {

		TEMRuleContext context = null;

		try {
			boolean isEaMultiple = false;
			context = new TEMRuleContext(event1, event2, isEaMultiple);

			LOG.debug("multiEventProcessDiffTypeSameEway Event1=" + event1);
			LOG.debug("multiEventProcessDiffTypeSameEway Event2=" + event2);
			LOG.debug("multiEventProcessDiffTypeSameEway isEaMultiple=" + isEaMultiple);

			plan = context.getPlanForTwoIRDiffTypeonSameEway();

			LOG.debug("Detail of plan for multi event same eway, different incident type within alert zone:");
			LOG.debug(plan.toString());
			// Empty working memory and agenda
			context.retractAll();
			context.end();

			sendPlan(PlanChecker.getPlanStatus(plan));

		} catch (final Exception e) {
			LOG.debug("Exception in getPlanForMultipleEvents = " + e.getMessage(), e);
		}
	}

	// Duplication of method multiEventProcessDiffTypeSameEway() without the action of sending plan,
	// instead the generated plan is returned for further process.
	private TEMPlanDetail getPlanMultiEventDiffTypeSameEway(final TEMEventDetail event1, final TEMEventDetail event2) {

		TEMRuleContext context = null;
		TEMPlanDetail plan = null;

		try {
			boolean isEaMultiple = false;
			context = new TEMRuleContext(event1, event2, isEaMultiple);

			LOG.debug("getPlanMultiEventDiffTypeSameEway Event1=" + event1);
			LOG.debug("getPlanMultiEventDiffTypeSameEway Event2=" + event2);
			LOG.debug("getPlanMultiEventDiffTypeSameEway isEaMultiple=" + isEaMultiple);

			plan = context.getPlanForTwoIRDiffTypeonSameEway();

			LOG.debug("Detail of plan for multi event same eway, different incident type within alert zone:");
			LOG.debug(plan.toString());
			// Empty working memory and agenda
			context.retractAll();
			context.end();

			return plan;
		} catch (final Exception e) {
			LOG.debug("Exception in getPlanMultiEventDiffTypeSameEway = " + e.getMessage(), e);
		}
		
		return null;
	}

	// This method fires ONCE the rules for the two EA events and generate one
	// plan for both
	private void multiEaEventsProcess(final TEMEventDetail event1, final TEMEventDetail event2, boolean send) {

		TEMRuleContext context = null;
		try {
			boolean isEaMultiple = true;
			context = new TEMRuleContext(event1, event2, isEaMultiple);

			LOG.debug("111_event1= " + event1);
			LOG.debug("111_event2= " + event2);
			LOG.debug("111_isEaMultiple= " + isEaMultiple);

			plan = context.getPlanForTwoEaIRs();
			// LOG.debug("plan= " + plan);

			LOG.debug("Detail of plan for multi EA event");
			// LOG.debug(plan.toString());
			// Empty working memory and agenda
			context.retractAll();
			context.end();

			if (send) {
				sendPlan(PlanChecker.getPlanStatus(plan));
			}
		} catch (final Exception e) {
			LOG.debug("Exception in getPlanForMultipleEvents = " + e.getMessage(), e);
		}
	}

	// YL added for EA full graphic design

	private void multiEaEventsProcessForFullGraphic(final TEMEventDetail event2, final TEMEventDetail event1,
			boolean send) {

		TEMRuleContext context = null;
		try {
			boolean isEaMultiple = true;
			context = new TEMRuleContext(event1, event2, isEaMultiple);

			LOG.debug("111_event1= " + event1);
			LOG.debug("111_event2= " + event2);
			LOG.debug("111_isEaMultiple= " + isEaMultiple);

			event1.setQLength();
			event2.setQLength();

			LOG.debug("event1.getQLength= " + event1.getQLength());
			LOG.debug("event2.getQLength= " + event2.getQLength());

			if (event1.getLocCode() != 3 && event1.getLocCode() != 3
					&& (event1.getLocDetail().equals(event2.getLocDetail())) && (event1.getDir() == event2.getDir())) {

				this.setIsLinkedIrNotInJunction(1);
			}

			LOG.debug("this.getIsLinkedIrNotInJunction()= " + this.getIsLinkedIrNotInJunction());

			float event1RefPoint = event1.getDnPointKm();
			float event2RefPoint = event2.getDnPointKm();

			plan = context.getPlanForTwoEaIRs(this.linkingScenarioNo);
			// LOG.debug("plan= " + plan);

			LOG.debug("Detail of plan for multi EA event");
			// LOG.debug(plan.toString());
			// Empty working memory and agenda
			context.retractAll();
			context.end();

			if (send) {
				sendPlan(PlanChecker.getPlanStatus(plan));
			}
		} catch (final Exception e) {
			LOG.debug("Exception in getPlanForMultipleEvents = " + e.getMessage(), e);
		}
	}

	/**
	 * Added to handle event on EAC with congestion spreading to EWAY direct exit
	 * 
	 */
	private void multiEventsEacEwayDirectExitFullGraphic(final TEMEventDetail event1, final TEMEventDetail event2,
			boolean send) {
		LOG.debug("Entering multiEventsEacEwayDirectExitFullGraphic.");

		TEMRuleContext context = null;
		try {
			boolean isEaMultiple = true;
			context = new TEMRuleContext(event1, event2, isEaMultiple);

			event1.setQLength();
			event2.setQLength();

			LOG.debug("event1.QLength[" + event1.getQLength() + "], event2.QLength= " + event2.getQLength());

			// if (event1.getLocCode() != 3 && event1.getLocCode() != 3
			// && (event1.getLocDetail().equals(event2.getLocDetail())) && (event1.getDir() == event2.getDir())) {
			//
			// this.setIsLinkedIrNotInJunction(1);
			// }
			//
			// LOG.debug("this.getIsLinkedIrNotInJunction()= " + this.getIsLinkedIrNotInJunction());

			plan = context.getPlanForEaIREwayDirectExit();

			// Empty working memory and agenda
			context.retractAll();
			context.end();

			if (send) {
				sendPlan(PlanChecker.getPlanStatus(plan));
			}
		} catch (final Exception e) {
			LOG.debug("Exception in multiEventsEacEwayDirectExitFullGraphic = " + e.getMessage(), e);
		}
	}

	/**
	 * Added to handle event on EAC with congestion spreading to EWAY through connecting road
	 * 
	 */
	private void multiEventsEacEwayExitThruCNFullGraphic(final Vector events, boolean send) {
		LOG.debug("Entering multiEventsEacEwayExitThruCNFullGraphic.");

		TEMRuleContext context = null;
		TEMEventDetail mainEvent = null;
		TEMPlanDetail planOld = null;
		Hashtable plans = new Hashtable();
		int mainIrId = -1;

		try {
			boolean isEaMultiple = true;
			String key = "";

			for (int i = 0; i < events.size(); i++) {
				TEMEventDetail temEvent = (TEMEventDetail) events.get(i);

				if (i <= 0) {
					mainEvent = temEvent;
					continue;
				}

				context = new TEMRuleContext(mainEvent, temEvent, isEaMultiple);

				if (temEvent.getDisplayLinkIrId() > 0 || temEvent.getLinkIRID() == -1) {
					mainIrId = temEvent.getDisplayLinkIrId();
				}

				if (temEvent.getLocCode() == LocationCode.EA_MAIN_CORRIDOR
						&& temEvent.getLocType() == LocationType.EMAS_ARTERIAL) {
					key = "MAIN";
				}

				if (temEvent.getLocCode() == LocationCode.EWAY_EXIT && temEvent.getLocType() == LocationType.EXPRESSWAY) {
					key = "EWAY" + i;
				}

				event1.setQLength();
				event2.setQLength();

				LOG.debug("event1.QLength[" + event1.getQLength() + "], event2.QLength= " + event2.getQLength());

				// if (event1.getLocCode() != 3 && event1.getLocCode() != 3
				// && (event1.getLocDetail().equals(event2.getLocDetail())) && (event1.getDir() == event2.getDir())) {
				//
				// this.setIsLinkedIrNotInJunction(1);
				// }
				//
				// LOG.debug("this.getIsLinkedIrNotInJunction()= " + this.getIsLinkedIrNotInJunction());

				plan = context.getPlanForEaIREwayExitThruCN();

				LOG.debug("Put " + key + " plan into list.");
				plans.put(key, plan);

				// Empty working memory and agenda
				context.retractAll();
				context.end();
				context = null;
			}

			// TODO:
			// merge the plans
			Enumeration ePlan = plans.elements();
			while (ePlan.hasMoreElements()) {
				plan = (TEMPlanDetail) ePlan.nextElement();

				// if (planOld != null) {
				// plan = getMergedPlansOnSameEway(planOld, plan, DataConfig.LOC_TYPE_EA, DataConfig.LOC_TYPE_EA);
				// }
				// planOld = plan;
			}

			plan.setIRID(mainIrId);

			if (send) {
				sendPlan(PlanChecker.getPlanStatus(plan));
			}

		} catch (final Exception e) {
			LOG.debug("Exception in multiEventsEacEwayExitThruCNFullGraphic = " + e.getMessage(), e);
		}
	}

	/**
	 * Added to handle event on EAC on connecting road with congestion spreading to EWAY
	 * 
	 */
	private void multiEventsEacOnCNEwayExitFullGraphic(final Vector events, boolean send) {
		LOG.debug("Entering multiEventsEacOnCNEwayExitFullGraphic.");

		TEMRuleContext context = null;
		TEMEventDetail mainEvent = null;
		TEMPlanDetail planOld = null;
		Hashtable plans = new Hashtable();
		int mainIrId = -1;

		try {
			boolean isEaMultiple = true;
			String key = "";

			for (int i = 0; i < events.size(); i++) {
				TEMEventDetail temEvent = (TEMEventDetail) events.get(i);

				if (i <= 0) {
					mainEvent = temEvent;
					continue;
				}

				context = new TEMRuleContext(mainEvent, temEvent, isEaMultiple);

				if (temEvent.getDisplayLinkIrId() > 0 || temEvent.getLinkIRID() == -1) {
					mainIrId = temEvent.getDisplayLinkIrId();
				}

				if (temEvent.getLocCode() == LocationCode.EA_MAIN_CORRIDOR
						&& temEvent.getLocType() == LocationType.EMAS_ARTERIAL) {
					key = "MAIN";
				}

				if (temEvent.getLocCode() == LocationCode.EWAY_EXIT && temEvent.getLocType() == LocationType.EXPRESSWAY) {
					key = "EWAY" + i;
				}

				event1.setQLength();
				event2.setQLength();

				LOG.debug("event1.QLength[" + event1.getQLength() + "], event2.QLength= " + event2.getQLength());

				// if (event1.getLocCode() != 3 && event1.getLocCode() != 3
				// && (event1.getLocDetail().equals(event2.getLocDetail())) && (event1.getDir() == event2.getDir())) {
				//
				// this.setIsLinkedIrNotInJunction(1);
				// }
				//
				// LOG.debug("this.getIsLinkedIrNotInJunction()= " + this.getIsLinkedIrNotInJunction());

				plan = context.getPlanForEaIRonCNSpreadToEwayExit();

				LOG.debug("Put " + key + " plan into list.");
				plans.put(key, plan);

				// Empty working memory and agenda
				context.retractAll();
				context.end();
				context = null;
			}

			// TODO:
			// merge the plans
			Enumeration ePlan = plans.elements();
			while (ePlan.hasMoreElements()) {
				plan = (TEMPlanDetail) ePlan.nextElement();

				if (planOld != null) {
					// plan = getMergedPlansOnSameEway(planOld, plan, DataConfig.LOC_TYPE_EA, DataConfig.LOC_TYPE_EA);
				}
				planOld = plan;

			}

			plan.setIRID(mainIrId);

			if (send) {
				sendPlan(PlanChecker.getPlanStatus(plan));
			}

		} catch (final Exception e) {
			LOG.debug("Exception in multiEventsEacOnCNEwayExitFullGraphic = " + e.getMessage(), e);
		}
	}

	// YL added for EA full graphic design multiple IRs

	public final String getMultiExitLU() { // Left Upstream
		return this.multiExitLU;
	}

	public final void setMultiExitLU(final String multiExitLU) {
		this.multiExitLU = multiExitLU;
	}

	/**
	 * Merging the EMAS Enhancement Equipments on the same EWAY
	 * 
	 * @param plan1
	 *            - the plan 1
	 * @param plan2
	 *            - the plan 2
	 * @return plan2
	 */
	public TEMPlanDetail mergingEEFullGraphicOnSameEway(TEMPlanDetail plan1, TEMPlanDetail plan2) {
		LOG.debug("Entering mergingEEFullGraphicOnSameEway.");

		if (event1 == null || event2 == null) {
			LOG.debug("Is not multiple events then return.");
			return plan2;
		}

		String eqtCtrlType1 = "";
		String eqtCtrlType2 = "";
		String eqtId1 = "";
		String eqtId2 = "";
		String msg1 = "";
		String msg2 = "";

		// Full Graphic
		final Vector tidSigns1 = plan1.getTIDSigns();
		final Vector tidSigns2 = plan2.getTIDSigns();
		for (int indx = 0; indx < tidSigns1.size(); indx++) {
			final IVMSSign vmsSign1 = (IVMSSign) tidSigns1.elementAt(indx);
			if (vmsSign1 instanceof TIDSign) {
				// LOG.debug("vms1 is TIDSign then continue.");
				continue;
			}

			final TIPSign tipSign1 = (TIPSign) vmsSign1;
			eqtId1 = tipSign1.getEqtSiteID();
			msg1 = tipSign1.getMsg();
			eqtCtrlType1 = tipSign1.getEqtCtrlType();
			LOG.debug("vms1 is TIPSign =" + eqtId1 + ", msg=" + msg1);

			int plan2j = -1;
			for (int subIndx = 0; subIndx < tidSigns2.size(); subIndx++) {
				final IVMSSign vmsSign2 = (IVMSSign) tidSigns2.elementAt(subIndx);
				if (vmsSign2 instanceof TIDSign) {
					// LOG.debug("vms2 is TIDSign then continue.");
					continue;
				}

				final TIPSign tipSign2 = (TIPSign) vmsSign2;
				eqtId2 = tipSign2.getEqtSiteID();
				msg2 = tipSign2.getMsg();
				eqtCtrlType2 = tipSign2.getEqtCtrlType();
				LOG.debug("vms2 is TIPSign =" + eqtId2 + ", msg=" + msg2);

				if (eqtCtrlType1.equalsIgnoreCase(eqtCtrlType2) && eqtId1.equalsIgnoreCase(eqtId2)) {
					LOG.debug("vms1 and vms2 are match =" + eqtId1);

					plan2j = subIndx;
					break;
				}
			}

			if (plan2j == -1) {
				plan2.addTIDSign((IVMSSign) tidSigns1.elementAt(indx));
				continue;
			}

			try {
				// event1 is main event
				if (event1.getLinkIRID() == -1) {
					LOG.debug("event1 is the main event.");

					final IVMSSign vmsSign2 = (IVMSSign) tidSigns2.elementAt(plan2j);
					if (vmsSign2 instanceof TIPSign) {
						final TIPSign tipSign = (TIPSign) vmsSign2;
						tipSign.setMsg(msg1);
					}
				}
				// event2 is main event
				// else if (event2.getLinkIRID() == -1) {
				// final IVMSSign vmsSign = (IVMSSign) tidSigns1.elementAt(indx);
				// if (vmsSign instanceof TIPSign) {
				// final TIPSign tipSign = (TIPSign) vmsSign;
				// tipSign.setMsg(msg2);
				// }
				// }
			} catch (TEMException exc) {
				LOG.debug("MergingEEFullGraphicOnSameEway plans error: " + exc.getMessage(), exc);
			}
		}

		return plan2;
	}

	public TEMPlanDetail getMergedPlansOnSameEway(TEMPlanDetail planA, TEMPlanDetail planB, int locTypeA, int locTypeB) {
		LOG.debug("Merging PlanA and PlanB");

		String eqtCtrlType1 = "";
		String eqtCtrlType2 = "";
		String eqtId1 = "";
		String eqtId2 = "";
		String msg1 = "";
		String msg2 = "";
		String msg11 = "";
		String msg12 = "";
		String msg21 = "";
		String msg22 = "";
		int indx1 = -1;
		int indx2 = -1;
		int pictoIndx1 = -1;
		int pictoIndx2 = -1;

		int mergeNo = -1;
		TEMPlanDetail plan1 = planA;
		TEMPlanDetail plan2 = planB;

		LOG.debug("planA= " + planA);
		LOG.debug("planB= " + planB);

		int locType1 = locTypeA;
		int locType2 = locTypeB;

		if (event1.getMultiEventLocType() == 2) {
			plan1 = planB;
			plan2 = planA;
			locType1 = locTypeB;
			locType2 = locTypeA;
		}
		int plan2j = -1;

		String finalMsg = "";

		int picCode1 = -1;
		int picCode2 = -1;

		String avmsPicCode1 = "";
		String avmsPicCode2 = "";
		String avmsColorCode1 = "";
		String avmsColorCode2 = "";
		String avmsTemplateId1 = "";
		String avmsTemplateId2 = "";
		String avmsDisplayMode1 = "";
		String avmsDisplayMode2 = "";
		String avmsToggleMode1 = "";
		String avmsToggleMode2 = "";

		int irId1 = 0;

		// EMAS Enhancement equipments merging
		plan2 = mergingEEFullGraphicOnSameEway(plan1, plan2);

		final Vector tidSigns1 = plan1.getTIDSigns();
		final Vector tidSigns2 = plan2.getTIDSigns();
		for (int indx = 0; indx < tidSigns1.size(); indx++) {
			final IVMSSign vmsSign1 = (IVMSSign) tidSigns1.elementAt(indx);
			if (vmsSign1 instanceof TIPSign) {
				continue;
			}

			final TIDSign tidSign1 = (TIDSign) vmsSign1;
			eqtId1 = tidSign1.getEqtSiteID();
			msg1 = tidSign1.getMsg();
			// ST december 2010: added for RP147-EA, need to toggle the pic codes
			picCode1 = tidSign1.getPicCode();
			eqtCtrlType1 = tidSign1.getEqtCtrlType();

			int subIndx = 0;
			do {
				if (subIndx >= tidSigns2.size()) {
					break;
				}

				final IVMSSign vmsSign2 = (IVMSSign) tidSigns2.elementAt(subIndx);
				if (vmsSign2 instanceof TIPSign) {
					subIndx++;
					continue;
				}

				final TIDSign tidSign2 = (TIDSign) vmsSign2;
				eqtId2 = tidSign2.getEqtSiteID();
				msg2 = tidSign2.getMsg();
				picCode2 = tidSign2.getPicCode();
				eqtCtrlType2 = tidSign2.getEqtCtrlType();

				plan2j = -1;

				if (eqtCtrlType1.equals(eqtCtrlType2) && eqtId1.equals(eqtId2)) {
					plan2j = subIndx;
					break;
				}

				subIndx++;
			} while (true);

			if (plan2j == -1) {
				plan2.addTIDSign((IVMSSign) tidSigns1.elementAt(indx));
				continue;
			}

			// ST december 2010: changed the logic of TID toggling for RP147-EA
			indx1 = msg1.indexOf("/");
			indx2 = msg2.indexOf("/");

			// msg1 is toggled
			if (indx1 != -1) {
				// msg2 is toggled too
				if (indx2 != -1) {
					// test if the two messages are the same

					if (msg1.equals(msg2)) {
						// will take plan 2
						continue;
					} else {
						// both msg are alr toggled (i.e exceed 2 pages)

						// if one of the IR is Eway IR, only take the Eway msg
						// for TID (Eway IR has priority)
						if ((locType1 == DataConfig.LOC_TYPE_OPEN_EWAY && locType2 == DataConfig.LOC_TYPE_EA)
								|| (locType2 == DataConfig.LOC_TYPE_OPEN_EWAY && locType1 == DataConfig.LOC_TYPE_EA)) {
							mergeNo = 10;
						} else {
							// otherwise extract jam msg of both msg (page 2 of msg1 and msg2)
							// and toggle only the jam msg
							mergeNo = 0;
						}
					}
				} else {
					// if one of the IR is Eway IR, only take the Eway msg for
					// TID (Eway IR has priority)
					if ((locType1 == DataConfig.LOC_TYPE_OPEN_EWAY && locType2 == DataConfig.LOC_TYPE_EA)
							|| (locType2 == DataConfig.LOC_TYPE_OPEN_EWAY && locType1 == DataConfig.LOC_TYPE_EA)) {
						mergeNo = 11;
					} else {
						// msg1 toggled, msg2 not toggled ==> merge page 2 of
						// msg 1 with the whole msg2
						mergeNo = 1;
					}
				}
			} else {
				// msg1 is not toggled

				if (indx2 != -1) {
					if ((locType1 == DataConfig.LOC_TYPE_OPEN_EWAY && locType2 == DataConfig.LOC_TYPE_EA)
							|| (locType2 == DataConfig.LOC_TYPE_OPEN_EWAY && locType1 == DataConfig.LOC_TYPE_EA)) {
						mergeNo = 12;

					} else {
						// msg2 is toggled ==> merge msg1 with page 2 of msg2
						mergeNo = 2;
					}
				} else {
					// msg2 is not toggled ==> merge the two plans
					mergeNo = 3;
				}
			}

			indx1 = msg1.indexOf(",");
			indx2 = msg2.indexOf(",");
			msg11 = msg1.substring(0, indx1);
			msg12 = msg1.substring(indx1 + 1);
			msg21 = msg2.substring(0, indx2);
			msg22 = msg2.substring(indx2 + 1);

			try {
				switch (mergeNo) {
					case 0: {
						// both msg 1 and msg 2 have 2 pages ==> toggle pages 2 only
						indx1 = msg11.indexOf("/");
						msg11 = msg11.substring(indx1 + 1);
						indx1 = msg12.indexOf("/");
						msg12 = msg12.substring(indx1 + 1);

						indx2 = msg21.indexOf("/");
						msg21 = msg21.substring(indx2 + 1);
						indx2 = msg22.indexOf("/");
						msg22 = msg22.substring(indx2 + 1);
					}
					break;
					case 10: {
						// Eway IR has priority, drop the EA msg
						if (locType1 == DataConfig.LOC_TYPE_OPEN_EWAY) {
							final IVMSSign vmsSign2 = (IVMSSign) tidSigns2.elementAt(plan2j);
							if (vmsSign2 instanceof TIDSign) {
								final TIDSign tidSign = (TIDSign) vmsSign2;
								tidSign.setMsg(msg1);
							}
						}
						continue;
					}
					case 1: {
						// msg 1 on 2 pages and msg 2 on 1 page ==> toggle pages 2 of msg1 with msg 2
						indx1 = msg11.indexOf("/");
						msg11 = msg11.substring(indx1 + 1);
						indx1 = msg12.indexOf("/");
						msg12 = msg12.substring(indx1 + 1);
					}
					break;

					case 11:
					case 12: {
						// Eway IR has priority, drop the EA msg
						if (locType1 == DataConfig.LOC_TYPE_OPEN_EWAY) {
							final IVMSSign vmsSign2 = (IVMSSign) tidSigns2.elementAt(plan2j);
							if (vmsSign2 instanceof TIDSign) {
								final TIDSign tidSign = (TIDSign) vmsSign2;
								tidSign.setMsg(msg1);
							}
						}
						continue;
					}

					case 2: {
						// msg1 on 1 page and msg2 on 2 pages ==> toggle msg1 with page 2 of msg 2

						// YL
						LOG.debug("merge number 2");

						indx2 = msg21.indexOf("/");
						msg21 = msg21.substring(indx2 + 1);
						indx2 = msg22.indexOf("/");
						msg22 = msg22.substring(indx2 + 1);
					}
					break;

					case 3:
					break;
				}

				finalMsg = String.valueOf(new StringBuffer(msg21).append("/").append(msg11).append(",").append(msg22)
						.append("/").append(msg12));

				final IVMSSign vmsSign2 = (IVMSSign) tidSigns2.elementAt(plan2j);
				if (vmsSign2 instanceof TIDSign) {
					final TIDSign tidSign = (TIDSign) vmsSign2;
					tidSign.setMsg(finalMsg);
				}

				// 08-03-2011 Added Jenny to fix TID pictogram
				if ((picCode1 != picCode2) && picCode1 != 8 && picCode2 != 8) {
					// ((TIDSign)
					// plan2.getTIDSigns().elementAt(plan2j)).setPicCode(picCode1
					// + "/" + picCode2);
					final IVMSSign vmsSign = (IVMSSign) tidSigns2.elementAt(plan2j);
					if (vmsSign instanceof TIDSign) {
						final TIDSign tidSign = (TIDSign) vmsSign;
						tidSign.setPicCode("4");
					}
				} else if ((picCode1 != picCode2) && picCode2 == 8) {
					final IVMSSign vmsSign = (IVMSSign) tidSigns2.elementAt(plan2j);
					if (vmsSign instanceof TIDSign) {
						final TIDSign tidSign = (TIDSign) vmsSign;
						tidSign.setPicCode(picCode1);
					}
				}

			} catch (TEMException exc) {
				LOG.debug("Merge plans error: " + exc.getMessage(), exc);
			}
		}

		String theMsg = "";
		// ST 26/07/2010: added for RP147-EA
		for (int indxa = 0; indxa < plan1.getAVMSSigns().size(); indxa++) {
			String finalAVMSCommand1 = "";
			String finalAVMSCommand2 = "";

			theMsg = "";
			eqtId1 = ((AVMSSign) plan1.getAVMSSigns().elementAt(indxa)).getEqtSiteID();
			msg1 = ((AVMSSign) plan1.getAVMSSigns().elementAt(indxa)).getMsg();
			avmsPicCode1 = ((AVMSSign) plan1.getAVMSSigns().elementAt(indxa)).getPicCode();
			// avmsColorCode1 = ((AVMSSign) plan1.getAVMSSigns().elementAt(indxa)).getColorCode();

			avmsColorCode1 = ((AVMSSign) plan1.getAVMSSigns().elementAt(indxa)).getColorCode();

			LOG.debug("avmsColorCode1= " + avmsColorCode1);

			avmsTemplateId1 = ((AVMSSign) plan1.getAVMSSigns().elementAt(indxa)).getTemplateId();
			avmsDisplayMode1 = ((AVMSSign) plan1.getAVMSSigns().elementAt(indxa)).getDisplayMode();
			avmsToggleMode1 = ((AVMSSign) plan1.getAVMSSigns().elementAt(indxa)).getToggleMode();
			int indxb = 0;
			do {
				if (indxb >= plan2.getAVMSSigns().size()) {
					break;
				}

				eqtId2 = ((AVMSSign) plan2.getAVMSSigns().elementAt(indxb)).getEqtSiteID();
				msg2 = ((AVMSSign) plan2.getAVMSSigns().elementAt(indxb)).getMsg();
				avmsPicCode2 = ((AVMSSign) plan2.getAVMSSigns().elementAt(indxb)).getPicCode();
				avmsColorCode2 = ((AVMSSign) plan2.getAVMSSigns().elementAt(indxb)).getColorCode();

				LOG.debug("avmsColorCode2= " + avmsColorCode2);

				avmsTemplateId2 = ((AVMSSign) plan2.getAVMSSigns().elementAt(indxb)).getTemplateId();
				avmsDisplayMode2 = ((AVMSSign) plan2.getAVMSSigns().elementAt(indxb)).getDisplayMode();
				avmsToggleMode2 = ((AVMSSign) plan2.getAVMSSigns().elementAt(indxb)).getToggleMode();
				plan2j = -1;

				if (eqtId1.equals(eqtId2)) {
					plan2j = indxb;
					break;
				}
				indxb++;
			} while (true);

			if (plan2j == -1) {
				// If only exist in Plan 1, add it to plan 2...
				plan2.addAVMSSign((AVMSSign) plan1.getAVMSSigns().elementAt(indxa));
				continue;
			}
			
			boolean isIdentical = finalAVMSCommand1 != null && finalAVMSCommand2!=null 
					&& finalAVMSCommand1.equalsIgnoreCase(finalAVMSCommand2);
			if(isIdentical){
				// Message is the same, don't need to merge...
				continue;
			}

			indx1 = msg1.indexOf(TEMPpty.msgPageDelimiter);
			indx2 = msg2.indexOf(TEMPpty.msgPageDelimiter);
			if (indx1 != -1 || indx2 != -1) {
				continue;
			}

			// indx1 = msg1.indexOf(TEMPpty.msgLineDelimiter);
			// indx2 = msg2.indexOf(TEMPpty.msgLineDelimiter);

			pictoIndx1 = avmsPicCode1.indexOf(TEMPpty.msgPageDelimiter);
			pictoIndx2 = avmsPicCode2.indexOf(TEMPpty.msgPageDelimiter);

			/*
			 * while (indx1 > -1 && indx2 > -1) { msg11 = msg1.substring(0, indx1); msg12 = msg1.substring(indx1 + 1);
			 * msg21 = msg2.substring(0, indx2); msg22 = msg2.substring(indx2 + 1);
			 * 
			 * theMsg = theMsg + String.valueOf(new StringBuffer(msg21).append(TEMPpty
			 * .msgPageDelimiter).append(msg11).append( TEMPpty.msgLineDelimiter));
			 * 
			 * msg1 = msg12; msg2 = msg22; indx1 = msg1.indexOf(TEMPpty.msgLineDelimiter); indx2 =
			 * msg2.indexOf(TEMPpty.msgLineDelimiter); } theMsg = theMsg + String.valueOf(new
			 * StringBuffer(msg2).append(TEMPpty.msgPageDelimiter ).append(msg1));
			 */

			// YL
			// theMsg = theMsg + String.valueOf(new
			// StringBuffer(msg2).append(TEMPpty.msgPageDelimiter).append(msg1));

			theMsg = theMsg + String.valueOf(new StringBuffer(msg1).append(TEMPpty.msgPageDelimiter).append(msg2));

			if (pictoIndx1 > -1) {
				avmsPicCode1 = avmsPicCode1.substring(0, pictoIndx1);
			}
			if (pictoIndx2 > -1) {
				avmsPicCode2 = avmsPicCode2.substring(0, pictoIndx2);
			}

			try {
				boolean haveAVMS = plan2.getAVMSSigns().size()!=0;
				if(haveAVMS)
				{
					((AVMSSign) plan2.getAVMSSigns().elementAt(plan2j)).setMsg(theMsg);
					((AVMSSign) plan2.getAVMSSigns().elementAt(plan2j)).setPicCode(avmsPicCode1 + TEMPpty.msgPageDelimiter
							+ avmsPicCode2);
					((AVMSSign) plan2.getAVMSSigns().elementAt(plan2j)).setColorCode(avmsColorCode1
							+ TEMPpty.msgPageDelimiter + avmsColorCode2);
	
					((AVMSSign) plan2.getAVMSSigns().elementAt(plan2j)).setTemplateId(avmsTemplateId1
							+ TEMPpty.msgPageDelimiter + avmsTemplateId2);
					((AVMSSign) plan2.getAVMSSigns().elementAt(plan2j)).setDisplayMode(avmsDisplayMode2);
					((AVMSSign) plan2.getAVMSSigns().elementAt(plan2j)).setToggleMode(avmsToggleMode2);
				}
			} catch (Exception exc) {
				LOG.debug("Merge plans error: " + exc.getMessage(), exc);
			}
		}
		// end add for RP147-EA

		for (int i = 0; i < plan1.getTMDSigns().size(); i++) {
			eqtId1 = ((TMDSign) plan1.getTMDSigns().elementAt(i)).getEqtSiteID();
			msg1 = ((TMDSign) plan1.getTMDSigns().elementAt(i)).getMsg();
			int indxb = 0;

			do {
				if (indxb >= plan2.getTMDSigns().size()) {
					break;
				}

				eqtId2 = ((TMDSign) plan2.getTMDSigns().elementAt(indxb)).getEqtSiteID();
				msg2 = ((TMDSign) plan2.getTMDSigns().elementAt(indxb)).getMsg();
				plan2j = -1;

				if (eqtId1.equals(eqtId2)) {
					plan2j = indxb;
					break;
				}
				indxb++;
			} while (true);

			if (plan2j == -1) {
				plan2.addTMDSign((TMDSign) plan1.getTMDSigns().elementAt(i));
				continue;
			}

			indx1 = msg1.indexOf("/");
			indx2 = msg2.indexOf("/");
			if (indx1 != -1 || indx2 != -1) {
				continue;
			}

			indx1 = msg1.indexOf(",");
			indx2 = msg2.indexOf(",");
			msg11 = msg1.substring(0, indx1);
			msg12 = msg1.substring(indx1 + 1);
			msg21 = msg2.substring(0, indx2);
			msg22 = msg2.substring(indx2 + 1);

			try {
				((TMDSign) plan2.getTMDSigns().elementAt(plan2j)).setMsg(String.valueOf(new StringBuffer(msg21)
						.append("/").append(msg11).append(",").append(msg22).append("/").append(msg12)));
			} catch (TEMException exc) {
				LOG.debug("Merge plans error: " + exc.getMessage(), exc);
			}
		}

		Vector ttdSigns1 = plan1.getTTDSigns();
		Vector ttdSigns2 = plan2.getTTDSigns();
		for (int i = 0; i < ttdSigns1.size(); i++) {
			final IVMSSign vmsSign1 = (IVMSSign) ttdSigns1.elementAt(i);
			if (vmsSign1 instanceof TTPSign) {
				continue;
			}

			final TTDSign ttdSign1 = (TTDSign) vmsSign1;
			eqtId1 = ttdSign1.getEqtSiteID();
			msg1 = ttdSign1.getMsg();
			eqtCtrlType1 = ttdSign1.getEqtCtrlType();

			plan2j = -1;
			int j = 0;
			do {
				if (j >= ttdSigns2.size()) {
					break;
				}

				final IVMSSign vmsSign2 = (IVMSSign) ttdSigns2.elementAt(j);
				if (vmsSign2 instanceof TTPSign) {
					j++;
					continue;
				}

				final TTDSign ttdSign2 = (TTDSign) vmsSign2;
				eqtId2 = ttdSign2.getEqtSiteID();
				msg2 = ttdSign2.getMsg();
				eqtCtrlType2 = ttdSign2.getEqtCtrlType();

				if (eqtCtrlType1.equals(eqtCtrlType2) && eqtId1.equals(eqtId2)) {
					plan2j = j;
					break;
				}

				j++;
			} while (true);

			if (plan2j == -1) {
				plan2.addTTDSign((IVMSSign) ttdSigns1.elementAt(i));
				continue;
			}

			msg12 = msg1.substring(msg1.indexOf("/") + 1);
			msg22 = msg2.substring(msg2.indexOf("/") + 1);
			if (!msg12.equals(msg22)) {
				continue;
			}
			indx1 = msg1.indexOf("/");
			indx2 = msg2.indexOf("/");
			msg11 = msg1.substring(0, indx1);
			msg21 = msg2.substring(0, indx2);
			if (msg11.equals(msg21)) {
				continue;
			}

			try {
				final String message = String.valueOf(new StringBuffer(msg21).append("/").append(msg11).append("/")
						.append(msg12));
				final IVMSSign vmsSign2 = (IVMSSign) ttdSigns2.elementAt(plan2j);
				if (vmsSign2 instanceof TTDSign) {
					final TTDSign ttdSign = (TTDSign) vmsSign2;
					ttdSign.setMsg(message);
				}
			} catch (TEMException exc) {
				LOG.debug("Merge plans error: " + exc.getMessage());
			}
		}

		for (int i = 0; i < plan1.getLUSSigns().size(); i++) {
			eqtId1 = ((LUSSign) plan1.getLUSSigns().elementAt(i)).getEqtSiteID();
			int j = 0;
			do {
				if (j >= plan2.getLUSSigns().size()) {
					break;
				}

				eqtId2 = ((LUSSign) plan2.getLUSSigns().elementAt(j)).getEqtSiteID();
				plan2j = -1;

				if (eqtId1.equals(eqtId2)) {
					plan2j = -2;
					break;
				}
				j++;
			} while (true);

			if (plan2j == -1) {
				plan2.addLUSSign((LUSSign) plan1.getLUSSigns().elementAt(i));
			}
		}

		// YL added for WVT FMS

		for (int i = 0; i < plan1.getFmsSignList().size(); i++) {
			if (event2.getRoadName().equals("WVT")) {
				eqtId1 = ((FMSSign) plan1.getFmsSignList().elementAt(i)).getEqtSiteID();
				msg1 = ((FMSSign) plan1.getFmsSignList().elementAt(i)).getMsg();
				// LOG.debug("YL1234_msg1= " + msg1);
				plan2j = -1;
				int j = 0;

				do {
					if (j >= plan2.getFmsSignList().size()) {
						break;
					}

					eqtId2 = ((FMSSign) plan2.getFmsSignList().elementAt(j)).getEqtSiteID();
					msg2 = ((FMSSign) plan2.getFmsSignList().elementAt(j)).getMsg();
					if (eqtId1.equals(eqtId2)) {
						plan2j = j;
						break;
					}

					j++;
				} while (true);

				if (plan2j == -1) {
					plan2.addFMSSign((FMSSign) plan1.getFmsSignList().elementAt(i));
					continue;
				}

				msg12 = msg1.substring(msg1.indexOf("/") + 1);
				msg22 = msg2.substring(msg2.indexOf("/") + 1);

				try {

					int evtTypeValue1 = 0;
					int evtTypeValue2 = 0;
					String evtType1 = null;
					String evtType2 = null;

					evtType1 = msg1.substring(0, 1);
					evtType2 = msg22.substring(0, 1);

					if (evtType1.equals("R")) {
						evtTypeValue1 = 7;
					}

					if (evtType1.equals("A")) {
						evtTypeValue1 = 6;
					}

					if (evtType1.equals("V")) {
						evtTypeValue1 = 41;
					}

					if (evtType1.equals("O") || evtType1.equals("F")) {
						evtTypeValue1 = 4;
					}

					if (evtType1.equals("H")) {
						evtTypeValue1 = 5;
					}

					if (evtType2.equals("R")) {
						evtTypeValue2 = 7;
					}

					if (evtType2.equals("A")) {
						evtTypeValue2 = 6;
					}

					if (evtType2.equals("V")) {
						evtTypeValue2 = 41;
					}

					if (evtType2.equals("O") || evtType2.equals("F")) {
						evtTypeValue2 = 4;
					}

					if (evtType2.equals("H")) {
						evtTypeValue2 = 5;
					}

					// ((FMSSign)
					// plan2.getFmsSignList().elementAt(plan2j)).setMsg(String.valueOf(new
					// StringBuffer(msg21).append(
					// "/").append(msg11).append("/").append(msg12)));

					((FMSSign) plan2.getFmsSignList().elementAt(plan2j)).setType("M");

					String eqtType1 = eqtId1.substring(0, 1);
					// LOG.debug("eqtType1= " + eqtType1);

					if (eqtType1.equals("E")) { // EVMS
						((FMSSign) plan2.getFmsSignList().elementAt(plan2j)).setMsg(String.valueOf(new StringBuffer(
								msg21).append("/").append(evtTypeValue1).append(",").append(msg1).append("/")
								.append(evtTypeValue2).append(",").append(msg22)));
					} else if (eqtType1.equals("A")) { // AVMS
						((FMSSign) plan2.getFmsSignList().elementAt(plan2j)).setMsg(String.valueOf(new StringBuffer(
								msg21).append("/").append(msg1).append("/").append(msg22)));
					}
				} catch (TEMException exc) {
					LOG.debug("Merge plans error: " + exc.getMessage());
				}

				if (!msg12.equals(msg22))
					continue;
				indx1 = msg1.indexOf("/");
				indx2 = msg2.indexOf("/");
				msg11 = msg1.substring(0, indx1);
				msg21 = msg2.substring(0, indx2);

				if (msg11.equals(msg21))
					continue;
				try {
					((FMSSign) plan2.getFmsSignList().elementAt(plan2j)).setMsg(String.valueOf(new StringBuffer(msg21)
							.append("/").append(msg11).append("/").append(msg12)));
				} catch (TEMException exc) {
					LOG.debug("Merge plans error: " + exc.getMessage());
				}
			}
		}

		// Full Graphic
		Vector tedSigns1 = plan1.getTEDSigns();
		Vector tedSigns2 = plan2.getTEDSigns();
		for (int i = 0; i < plan1.getTEDSigns().size(); i++) {
			final IVMSSign vmsSign1 = (IVMSSign) tedSigns1.elementAt(i);
			if (vmsSign1 instanceof TEPSign) {
				continue;
			}

			eqtId1 = vmsSign1.getEqtSiteID();
			eqtCtrlType1 = vmsSign1.getEqtCtrlType();

			int j = 0;
			do {
				if (j >= tedSigns2.size()) {
					break;
				}

				final IVMSSign vmsSign2 = (IVMSSign) tedSigns2.elementAt(j);
				if (vmsSign2 instanceof TEPSign) {
					j++;
					continue;
				}

				eqtId2 = vmsSign2.getEqtSiteID();
				eqtCtrlType2 = vmsSign2.getEqtCtrlType();

				plan2j = -1;
				if (eqtCtrlType1.equals(eqtCtrlType2) && eqtId1.equals(eqtId2)) {
					plan2j = -2;
					break;
				}

				j++;
			} while (true);

			if (plan2j == -1) {
				plan2.addTEDSign((IVMSSign) tedSigns1.elementAt(i));
			}
		}

		Vector tsdSigns1 = plan1.getTSDSigns();
		Vector tsdSigns2 = plan2.getTSDSigns();
		for (int i = 0; i < plan1.getTSDSigns().size(); i++) {
			final IVMSSign vmsSign1 = (IVMSSign) tsdSigns1.elementAt(i);
			if (vmsSign1 instanceof TSPSign) {
				continue;
			}

			eqtId1 = vmsSign1.getEqtSiteID();
			eqtCtrlType1 = vmsSign1.getEqtCtrlType();

			int j = 0;
			do {
				if (j >= tsdSigns2.size()) {
					break;
				}

				final IVMSSign vmsSign2 = (IVMSSign) tedSigns2.elementAt(j);
				if (vmsSign2 instanceof TSPSign) {
					j++;
					continue;
				}

				eqtId2 = vmsSign2.getEqtSiteID();
				eqtCtrlType2 = vmsSign2.getEqtCtrlType();
				plan2j = -1;

				if (eqtCtrlType1.equals(eqtCtrlType2) && eqtId1.equals(eqtId2)) {
					plan2j = -2;
					break;
				}

				j++;
			} while (true);

			if (plan2j == -1) {
				plan2.addTSDSign((IVMSSign) tsdSigns1.elementAt(i));
			}
		}

		KPESign kpesign1 = null;
		KPESign kpesign2 = null;
		if (plan1.getKPESignList().size() > 0) {
			kpesign1 = (KPESign) plan1.getKPESignList().elementAt(0);
		}
		if (plan2.getKPESignList().size() > 0) {
			kpesign2 = (KPESign) plan2.getKPESignList().elementAt(0);
		}
		if (kpesign1 != null && kpesign2 != null) {
			if (kpesign1.getMsgPriority() > kpesign2.getMsgPriority()) {
				plan2.getKPESignList().removeAllElements();
				plan2.addKPESign(kpesign1);
			}
		} else if (kpesign1 != null) {
			plan2.addKPESign(kpesign1);
		}

		/*YIJIA: add ActivePSLock for change req (propose glide site for incident on eway)
		for multiple IRs case*/
		for (int i = 0; i < plan1.getActiveSPLocks().size(); i++) {
			eqtId1 = ((ActiveSPLock) plan1.getActiveSPLocks().elementAt(i))
					.getEqtSiteID();
			
			boolean isUnique = true;
			Vector aspLocksForPlan2 = plan2.getActiveSPLocks();
			for (int j = 0; j < plan2.getActiveSPLocks().size(); j++) {
				eqtId2 = ((ActiveSPLock) aspLocksForPlan2.elementAt(j)).getEqtSiteID();
				if (eqtId1.equals(eqtId2)) {
					isUnique = false;
					break;
				}
			}
			if (isUnique) {
				plan2.addActiveSPLock((ActiveSPLock) plan1.getActiveSPLocks().elementAt(i));
			}
		}
		return plan2;
	}

	static {
		// times = TEMPpty.simulTimes;
		highDsTimes = TEMPpty.highDsTimes;
		dsSimulationType = TEMPpty.dsSimulType;
	}
}
