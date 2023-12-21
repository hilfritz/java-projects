package itransport.tem.ime;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.List;
import java.util.StringTokenizer;
import java.util.Vector;

import oracle.jdbc.OracleResultSet;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.common.LinkTrafficData;
import itransport.tem.common.Queue;
import itransport.tem.common.TEMEvent;
import itransport.tem.common.TEMPlan;
import itransport.tem.common.emas.DelayCmd;
import itransport.tem.common.emas.LUSSign;
import itransport.tem.common.glide.ActiveSPLock;
import itransport.tem.common.glide.CLLock;
import itransport.tem.common.glide.LPLock;
import itransport.tem.common.glide.SPLock;
import itransport.tem.common.tunnel.FISSign;
import itransport.tem.common.tunnel.FMSSign;
import itransport.tem.constants.EquipmentType;
import itransport.tem.constants.EventType;
import itransport.tem.constants.ExpresswayName;
import itransport.tem.constants.LocationCode;
import itransport.tem.constants.LocationType;
import itransport.tem.db.DBConnect;
import itransport.tem.ruleengine.RuleEngine;
import itransport.tem.ruleengine.TEMEventDetail;
import itransport.tem.ruleengine.TEMPlanDetail;
import itransport.tem.ruleengine.db.EaRoadConfig;
import itransport.tem.ruleengine.db.EquipmentStatus;
import itransport.tem.ruleengine.db.EventMsgCode;
import itransport.tem.ruleengine.db.IncidentRecord;
import itransport.tem.ruleengine.db.Plan;
import itransport.tem.ruleengine.emasarterial.AVMSSign;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;

/**
 * Main class of Traffic Expert Engine.
 */
public class TEMEngine {

	private static final Log LOG = LogFactory.getLog(TEMEngine.class);

	private static final DataConfig DATA_CONFIG = DataConfig.getDataConfig();
	private static int statusNoUpdate = -4;
	private static int statusNoPlan = -6;
	private static int statusUndefined = -7;
	private static int statusWrongRequest = -8;
	private static int statusUnknownError = -11;

	private static Hashtable linkTrafficTbl = new Hashtable();
	private static Hashtable glideSMDTable = new Hashtable();
	private static Hashtable liveIRTable = new Hashtable();
	private static Hashtable liveIPTable = new Hashtable();
	private static Hashtable liveIRRunState = new Hashtable();
	private static Hashtable linkIRTable = new Hashtable();
	private static Hashtable displayLinkIRTable = new Hashtable();
	private static Hashtable liveEngineTable = new Hashtable();
	private static Hashtable activatedIPTable = new Hashtable();

	private static Queue newIRQ = new Queue();

	private static Queue activatedPlanQ = new Queue();
	private static int environment = 1;

	private static Hashtable caseIndexTbl = new Hashtable();
	private static Hashtable eventMsgCodeTbl = new Hashtable();
	private static Queue updatedIRQ = new Queue();
	private int statusInProg = 1;
	private int statusTimeOut = -5;

	private EventHandler eventHandlerThread;
	private static TEMEvent wrongEvent = new TEMEvent();
	private PlanHandler planHandlerThread;
	private WaveHandler waveHandlerThread;
	private static IMELinkDataHandler lkdataHandlerThread;

	// ST 18/08/2010: added for RP147
	// for IR coming from simulation GUI
	private static Hashtable simGuiIRTable = new Hashtable();

	// YL added to distinguish the junction IR and linked IR because they all has link_ir id
	private int isLinkedIrNotInJunction = 0;

	public TEMEngine(final int env) {
		// env = 1 ==> Live environment
		// env = 2 ==> Test environment
		DBConnect dbconnectLive = null;

		environment = env;

		if (env == 1) {
			LOG.debug("Instantiating TEM Engine in LIVE environment");
		} else if (env == 2) {
			LOG.debug("Instantiating TEM Engine in TEST environment");
		}

		try {
			dbconnectLive = establishLiveConnection();
			clearAllLiveBuffer();
			eventMsgCodeTbl = EventMsgCode.getAllEventMsgCodes();
			if (env == 1) {

				initLiveIRIPBufferFromDB(dbconnectLive);
				EquipmentStatus.initEqtStatusBefIPInDB(dbconnectLive);
				if (TEMPpty.shockwaveOn) {
					waveHandlerThread = new WaveHandler(TEMPpty.swMethod);
				}
			}
			createIndexTable();
			eventHandlerThread = new EventHandler();
			planHandlerThread = new PlanHandler();
			lkdataHandlerThread = new IMELinkDataHandler();
			LOG.debug("TEM Engine instantiated OK");
		} catch (Exception sqle) {
			LOG.error("Unable to initialise TEMEngine:" + sqle.getMessage(), sqle);
		} finally {
			try {
				endLiveConnection(dbconnectLive);
			} catch (Exception ex) {
				LOG.error("Unable to close Live connection " + ex.getMessage(), ex);
			}
		}
	}

	public static void clearAllLiveBuffer() {
		synchronized (liveIRTable) {
			LOG.trace("Clear liveIRTable.");
			liveIRTable.clear();
		}
		synchronized (liveIPTable) {
			LOG.trace("Clear liveIPTable.");
			liveIPTable.clear();
		}
		synchronized (linkIRTable) {
			LOG.trace("Clear linkIRTable.");
			linkIRTable.clear();
		}
		synchronized (liveEngineTable) {
			LOG.trace("Clear liveEngineTable.");
			liveEngineTable.clear();
		}
		synchronized (activatedIPTable) {
			LOG.trace("Clear activatedIPTable.");
			activatedIPTable.clear();
		}
		synchronized (linkTrafficTbl) {
			LOG.trace("Clear linkTrafficTable.");
			linkTrafficTbl.clear();
		}
		synchronized (glideSMDTable) {
			LOG.trace("Clear glideSMDTable.");
			glideSMDTable.clear();
		}
		synchronized (caseIndexTbl) {
			LOG.trace("Clear caseIndexTable.");
			caseIndexTbl.clear();
		}
		synchronized (eventMsgCodeTbl) {
			LOG.trace("Clear eventMsgCodeTable.");
			eventMsgCodeTbl.clear();
		}

		// clear the display link table
		synchronized (displayLinkIRTable) {
			LOG.trace("Clear displayLinkIRTable.");
			displayLinkIRTable.clear();
		}

		// clear the simgui IR table
		synchronized (simGuiIRTable) {
			LOG.trace("Clear simGuiIRTable.");
			simGuiIRTable.clear();
		}
	}

	public static int getDSOfGlideSMDFromTable(final String region, final int stratApp) {
		final String key = new StringBuffer().append(region).append("|").append(stratApp).toString();
		int degSat = 0;
		synchronized (glideSMDTable) {
			if (glideSMDTable.containsKey(key)) {
				degSat = Integer.parseInt((String) glideSMDTable.get(key));
				LOG.trace("Retrieving DS with Region & SA [" + key + "]. DS=" + degSat);
			} else {
				LOG.warn("Unable to get DS for Region & SA [" + key + "]. Returning DS=" + degSat);
			}
		}
		return degSat;
	}

	public static void addLinkTrafficDataToThread(final int[] linkIdArr, final float[] speedArr, final int[] volumeArr,
			final float[] occupancyArr) {
		clearCurrLinkDataBuffer();
		lkdataHandlerThread.setLinkTrafficDataArray(linkIdArr, speedArr, volumeArr, occupancyArr);
	}

	public static void addGlideSMDToThread(final String region, final int[] saArr, final int[] dsArr) {
		lkdataHandlerThread.setLinkDSArray(region, saArr, dsArr);
	}

	public static void clearCurrLinkDataBuffer() {

		linkTrafficTbl.clear();
	}

	public final void addLinkTrafficDataToTable(final LinkTrafficData newLinkTrafficData) {
		String keyIdTime = String.valueOf(new StringBuffer(newLinkTrafficData.getLinkID()).append("|").append(
				newLinkTrafficData.getTime()));
		synchronized (linkTrafficTbl) {
			linkTrafficTbl.put(keyIdTime, newLinkTrafficData);
			LOG.trace("Add Link Traffic Data =[" + keyIdTime + "] Vol=" + newLinkTrafficData.getVolume()
					+ " to linkTrafficTable, size=" + linkTrafficTbl.size());
		}
	}

	private static void addGlideSMDToTable(final String region, final int stratApp, final int degreeSat) {
		String key = String.valueOf(new StringBuffer(region).append("|").append(String.valueOf(stratApp)));
		String obj = String.valueOf(degreeSat);
		synchronized (glideSMDTable) {
			LOG.trace(new StringBuffer("Add GlideSMD with Region & SA [").append(key).append("] DS=").append(degreeSat)
					.append(" to glideSMDTable, size=").append(glideSMDTable.size()));
			glideSMDTable.put(key, obj);
		}
	}

	private class IMELinkDataHandler extends Thread {

		public synchronized void pauseThread(final boolean trueOrFalse) {
			isDataHandlerPaused = trueOrFalse;
			LOG.trace("IMELinkDataHandler thread paused. Set to " + isDataHandlerPaused);
			notify();
		}

		public synchronized void terminateThread(final boolean isTerminated) {
			isDataHandlerPaused = true;
			isDataHandlerTerminated = isTerminated;
			notify();
		}

		public void run() {
			LinkTrafficData linkData = null;
			do {
				if (!isDataHandlerTerminated && !isDataHandlerPaused) {
					if (linkId != null) {
						for (int i = 0; i < linkId.length; i++) {
							linkData = new LinkTrafficData(linkId[i], speed[i], volume[i], occ[i]);
							addLinkTrafficDataToTable(linkData);
						}
					}

					if (stratApp != null) {
						for (int j = 0; j < stratApp.length; j++) {
							addGlideSMDToTable(region1, stratApp[j], degreeSaturation[j]);

						}
					}

					isDataHandlerPaused = true;
					linkId = null;
					speed = null;
					volume = null;
					occ = null;
					region1 = "";
					stratApp = null;
					degreeSaturation = null;
				}

				while (isDataHandlerTerminated || isDataHandlerPaused) {
					try {
						synchronized (this) {
							wait();
						}
					} catch (InterruptedException intExc) {
						LOG.error("Exception in IMELinkDataHandler thread" + intExc.getMessage(), intExc);
					}
				}
			} while (true);
		}

		public synchronized void setLinkTrafficDataArray(final int[] newlinkid, final float[] newspd,
				final int[] newvol, final float[] newocc) {
			linkId = newlinkid;
			speed = newspd;
			volume = newvol;
			occ = newocc;
			int linkLength = 0;
			if (linkId != null) {
				linkLength = linkId.length;
			}
			LOG.trace(new StringBuffer("setLinkTrafficDataArray() called for IMELinkDataHandler. Size=")
					.append(linkLength));
			pauseThread(false);
		}

		public synchronized void setLinkDSArray(final String region, final int[] newSaArr, final int[] newDsArr) {
			try {
				region1 = region;
				stratApp = newSaArr;
				degreeSaturation = newDsArr;
				int newSaArrLength = 0;
				if (newSaArr != null) {
					newSaArrLength = newSaArr.length;
					LOG.trace(new StringBuffer("setLinkDSArray() called for IMELinkDataHandler. Size=")
							.append(newSaArr.length));
				}

				pauseThread(false);
			} catch (Exception e) {
				LOG.error("Error in setLinkDSArray(): " + e.getMessage(), e);
			}
		}

		private Thread thisThread;
		private boolean isDataHandlerTerminated;
		private boolean isDataHandlerPaused;
		private int[] linkId;
		private float[] speed;
		private int[] volume;
		private float[] occ;
		private int[] stratApp;
		private int[] degreeSaturation;
		private String region1;

		IMELinkDataHandler() {
			isDataHandlerTerminated = false;
			isDataHandlerPaused = true;
			region1 = "";
			if (thisThread == null) {
				LOG.trace("IMELinkDataHandler() Thread started ...");
				thisThread = new Thread(this, "IMELinkDataHandler");
				thisThread.start();
			}
		}
	}

	public static boolean checkAllLinkedIRCriteria(final TEMEvent curIR) {
		boolean isHandled = true;

		if (curIR.getLinkIRID() > 0) {
			TEMEvent mainIR = getIRFromLiveTable(curIR.getLinkIRID());
			if (mainIR != null) {

				// ST: added for RP147-EA
				// to be completed

				if ((mainIR.getLocType() == LocationType.EMAS_ARTERIAL || curIR.getLocType() == LocationType.EMAS_ARTERIAL)) {
					isHandled = checkLinkedIRWithEA(curIR, mainIR);
					if (!isHandled) {
						return isHandled;
					}
				} else {
					if (TEMPpty.linkedIrDirChk) {
						isHandled = checkLinkedIROnDiffDir(curIR, mainIR);
						if (!isHandled) {
							return isHandled;
						}
					}

					if (TEMPpty.linkedIrTunExientChk) {
						isHandled = checkLinkedIROnTunExiEnt(curIR, mainIR);
						if (!isHandled) {
							return isHandled;
						}
					}

					if (TEMPpty.linkedIrTotClsChk) {
						isHandled = checkLinkedIRTotClosure(curIR, mainIR);
						if (!isHandled) {
							return isHandled;
						}
					}

					isHandled = EquipmentStatus.checkLinkedIRNumTIDBetween(curIR, mainIR);
					if (!isHandled) {
						return isHandled;
					}

					if (TEMPpty.linkedIrSubNumTypeChk) {
						isHandled = checkMultipleLinkedIRType(curIR, mainIR);
						if (!isHandled) {
							return isHandled;
						}
					}

					int wrongReq = checkLinkStatusITkpe(curIR, mainIR);
					if (wrongReq > 0) {
						LOG.warn("IT-KPE related link wrong request number=" + wrongReq);
						return false;
					}
				}
			} else {
				LOG.debug(new StringBuffer("IRID=").append(curIR.getIrId()).append(
						" is a SubIR, no MainIR in buffer for linking criteria check. Treat as single event"));
			}
		} else {
			LOG.debug("Single IR, no need check linked IR criteria, handled by TEM");
		}
		return isHandled;
	}

	public static boolean checkAllLinkedIRCriteria(final TEMEvent curIR, final TEMEvent mainIR) {
		boolean isHandled = true;
		if (curIR.getLinkIRID() > 0) {
			if (mainIR != null) {

				// ST: added for RP147-EA
				// to be completed

				if ((mainIR.getLocType() == LocationType.EMAS_ARTERIAL || curIR.getLocType() == LocationType.EMAS_ARTERIAL)) {
					isHandled = checkLinkedIRWithEA(curIR, mainIR);
					if (!isHandled) {
						return isHandled;
					}
				} else {
					if (TEMPpty.linkedIrDirChk) {
						isHandled = checkLinkedIROnDiffDir(curIR, mainIR);
						if (!isHandled) {
							return isHandled;
						}
					}

					if (TEMPpty.linkedIrTunExientChk) {
						isHandled = checkLinkedIROnTunExiEnt(curIR, mainIR);
						if (!isHandled) {
							return isHandled;
						}
					}

					if (TEMPpty.linkedIrTotClsChk) {
						isHandled = checkLinkedIRTotClosure(curIR, mainIR);
						if (!isHandled) {
							return isHandled;
						}
					}

					isHandled = EquipmentStatus.checkLinkedIRNumTIDBetween(curIR, mainIR);
					if (!isHandled) {
						return isHandled;
					}

					if (TEMPpty.linkedIrSubNumTypeChk) {
						isHandled = checkMultipleLinkedIRType(curIR, mainIR);
						if (!isHandled) {
							return isHandled;
						}
					}

					int wrongReq = checkLinkStatusITkpe(curIR, mainIR);
					if (wrongReq > 0) {
						LOG.warn("IT-KPE related link wrong request number=" + wrongReq);
						return false;
					}
				}
			} else {
				LOG.debug(new StringBuffer("IRID=").append(curIR.getIrId()).append(
						" is a SubIR, no MainIR in buffer for linking criteria check. Treat as single event"));
			}
		} else {
			LOG.debug("Single IR, no need check linked IR criteria, handled by TEM");
		}
		return isHandled;
	}

	public static void addNewIRToQAndTable(final TEMEvent event) {
		addNewIRToQAndTable(event, true, event);
	}

	public static void addNewJunMainIRToQAndTable(final TEMEvent event) {
		addNewIRToQAndTable(event, false, null);
	}

	public static void addNewJunSubIRToQAndTable(final TEMEvent event) {
		addNewIRToQAndTable(event, false, null);
	}

	public static void addLastNewJunSubIRToQAndTable(final TEMEvent event, final TEMEvent mainEvent) {
		addNewIRToQAndTable(event, true, mainEvent);
	}

	public static void addNewIRToQAndTable(final TEMEvent event, final boolean lastIR, final TEMEvent mainEvent) {
		int irId = event.getIrId();
		LOG.debug(new StringBuffer("NEW IR: Add IRID= ").append(irId).append(" to New IR Queue and Table")
				.append(", Checking event type and status."));
		try {
			event.setDangerType(loadDangerTypeFromDatabase(event));

			if (checkEventType(event.getType()) == 1) {
				LOG.debug(new StringBuffer("== Checked IRID=").append(irId).append(
						" is new but is of non-handled type."));
				LOG.debug(new StringBuffer("Send empty IP for new IRID=[").append(irId).append("]").append(" IPID=")
						.append(statusUndefined));

				TEMPlan emptyIP = new TEMPlan(irId);
				sendTEMPlan(emptyIP, statusUndefined);

				LOG.debug("The event is logged into table DBO.HIST_TEM_EVENT");
			} else if (!checkAllLinkedIRCriteria(event)) {
				LOG.debug(new StringBuffer("== IRs linked wrongly, send empty IP for new IRID=[").append(irId)
						.append("]").append(" IPID=").append(statusWrongRequest));
				TEMPlan emptyIP = new TEMPlan(irId);

				sendTEMPlan(emptyIP, statusWrongRequest);
			} else if (!checkEventOver(irId, event.getVerifyState())) {
				LOG.debug(new StringBuffer(
						"== TEM not handling IR that is new and over at the same time. Send empty IP for new IRID=[")
						.append(irId).append("]").append(" IPID=").append(statusNoPlan));
				TEMPlan emptyIP = new TEMPlan(irId);
				sendTEMPlan(emptyIP, statusNoPlan);
			} else {
				LOG.debug(new StringBuffer("Check OK: Add new TEMEvent with IRID=[").append(irId).append("] to NewIRQ"));

				addIRToLiveTable(event);
				LOG.debug("The event is logged into table DBO.HIST_TEM_EVENT");

				// Put in newIRQ if it's the last IR and trigger TEMEngine to process
				if (lastIR) {
					if (mainEvent.getDisplayLinkIrId() < 0) {
						newIRQ.add(mainEvent);
					}
				}

				if (event.getLinkIRID() > 0) {
					addIRToLinkTable(event.getLinkIRID(), event.getIrId());
				}

				if (event.getDisplayLinkIrId() > 0) {
					addIRToDisplayLinkTable(event.getDisplayLinkIrId(), event.getIrId());
				}
			}

		} catch (Exception ce) {
			LOG.error("Error while adding IR to new IR Queue and table: " + ce.getMessage(), ce);
		}
	}

	public static void addIRToLiveTable(final TEMEvent temEvent) {
		String irId = String.valueOf(temEvent.getIrId());
		synchronized (liveIRTable) {
			liveIRTable.put(irId, temEvent);
			LOG.debug(new StringBuffer("Add TEMEvent with IRID=[").append(irId).append("] to liveIRTable. Size=")
					.append(liveIRTable.size()));
		}
	}

	public static int checkEventType(final int eventTypeID) {
		int isHandled = 1;
		int handledType = 0;
		for (StringTokenizer tk = new StringTokenizer(TEMPpty.handleIrEventTypes, ","); tk.hasMoreTokens();) {
			handledType = Integer.parseInt(tk.nextToken());
			if (eventTypeID == handledType) {
				isHandled = 2;
				LOG.debug(new StringBuffer("Checked Event type=").append(eventTypeID).append(", handled by TEM"));
				return isHandled;
			}
		}

		for (StringTokenizer tk = new StringTokenizer(TEMPpty.handleIrNonEventTypes, ","); tk.hasMoreTokens();) {
			handledType = Integer.parseInt(tk.nextToken());
			if (eventTypeID == handledType) {
				isHandled = 3;
				LOG.debug(new StringBuffer("Checked NonEvent type=").append(eventTypeID).append(", handled by TEM"));
				return isHandled;
			}
		}

		if (isHandled == 1) {
			LOG.debug(new StringBuffer("Checked Event or NonEvent type=").append(eventTypeID).append(
					" is not handled by TEM"));
		}
		return isHandled;
	}

	public static TEMEvent getIRFromLiveTable(final int irId) {
		TEMEvent temEvent = null;
		String key = String.valueOf(irId);
		synchronized (liveIRTable) {
			if (liveIRTable.containsKey(key)) {
				temEvent = (TEMEvent) liveIRTable.get(key);
				LOG.trace(new StringBuffer("Getting TEMEvent with IRID[").append(irId)
						.append("] from liveIRTable. Status=").append(temEvent.getVerifyState()));
			} else {
				LOG.trace(new StringBuffer("Getting TEMEvent with IRID[").append(irId).append(
						"] unsuccessful: not existing in liveIRTable."));
			}
		}
		return temEvent;
	}

	private static TEMSender sender = null;

	public static void setTEMSender(final TEMSender planSender) {
		LOG.info("TEM Plan sender is: " + planSender.getClass());
		sender = planSender;
	}

	private static void sendTEMPlan(final TEMPlan temPlan, final Vector plan) {
		boolean simIR = false;

		if (sender == null) {
			LOG.error("Unable to send IP Plan: no sender found.");
		} else {
			LOG.debug("==== Sending plan. Detail of the plan : ====");
			LOG.debug("\n " + temPlan.toString());

			// if the IR is not from SIM GUI, send it to TIM
			String key = String.valueOf(temPlan.getIRID());
			synchronized (simGuiIRTable) {
				if (simGuiIRTable.containsKey(key)) {
					simIR = true;
				}
			}
			if (simIR) {
				sender.sendPlanToSIM(temPlan, plan);
				clearBufferForSIM(key);
			} else {
				sender.sendPlan(temPlan, plan);
			}

			simIR = false;
			LOG.debug("==== End Sending plan ====");
		}

	}

	private static void sendTEMPlanWithGlideIP(final TEMPlan temPlan, final Vector plan) {
		boolean simIR = false;
		if (sender == null) {
			LOG.error("Unable to send IP Plan: no sender found.");
		} else {
			// if the IR is not from SIM GUI, send it to TIM
			String key = String.valueOf(temPlan.getIRID());
			synchronized (simGuiIRTable) {
				if (simGuiIRTable.containsKey(key)) {
					simIR = true;
				}
			}
			LOG.debug("==== Sending plan with Glide. Detail of the plan : ====");
			LOG.debug("\n " + temPlan.toString());
			if (simIR) {
				sender.sendPlanWithGlideIPToSIM(temPlan, plan);
				clearBufferForSIM(key);
			} else {
				sender.sendPlanWithGlideIP(temPlan, plan);
			}

			LOG.debug("==== End Sending plan with Glide ====");
			simIR = false;
		}

	}

	private static void clearBufferForSIM(String key) {
		// clean up the buffers
		synchronized (liveIRTable) {
			LOG.debug("Remove SIM GUI IR from live table.");
			liveIRTable.remove(key);
		}
		synchronized (liveIPTable) {
			LOG.debug("Remove SIM GUI IR from liveIPTable.");
			liveIPTable.remove(key);
		}
		synchronized (linkIRTable) {
			LOG.debug("Remove SIM GUI IR from linkIRTable.");
			linkIRTable.remove(key);
		}
		synchronized (liveEngineTable) {
			LOG.debug("Remove SIM GUI IR from liveEngineTable.");
			liveEngineTable.remove(key);
		}
		synchronized (activatedIPTable) {
			LOG.debug("Remove SIM GUI IR from activatedIPTable.");
			activatedIPTable.remove(key);
		}

		// clear the display link table
		synchronized (displayLinkIRTable) {
			LOG.debug("Clear displayLinkIRTable.");
			displayLinkIRTable.remove(key);
		}

		// clear the simgui IR table
		synchronized (simGuiIRTable) {
			LOG.debug("Clear simGuiIRTable.");
			simGuiIRTable.remove(key);
		}
	}

	public static void sendTEMPlan(final TEMPlan temPlan, final int ip_Status) {
		Vector vtrSortedActions = new Vector();
		String str = null;
		int intIRID = temPlan.getIRID();
		TEMEvent TEMEvent = null;
		int veriState = 4;
		Vector vtrRevertEqtID = new Vector();

		try {
			temPlan.setIpTime(System.currentTimeMillis());
			TEMEvent = getIRFromLiveTable(intIRID);
			if (TEMEvent != null) {
				veriState = TEMEvent.getVerifyState();
			}

			if (ip_Status == 0) {
				// if (TEMPpty.parallelRun.equalsIgnoreCase("ON")) {
				// Plan.setDbLink("");
				// }
				Plan.revertIP(temPlan, vtrRevertEqtID);
				vtrSortedActions = filterAndSortIPCmd(temPlan);
				updateBufferForLiveIP(temPlan);
				if (veriState == 4 || !temPlan.hasGlideActions()) {
					terminateRuleEngine(intIRID);
				}

			} else if (ip_Status == statusNoUpdate) {
				temPlan.setIPID(ip_Status);
				terminateRuleEngine(temPlan.getIRID());
			} else {
				temPlan.setIPID(ip_Status);
				terminateRuleEngine(temPlan.getIRID());
			}

			str = String.valueOf(new StringBuffer("IRID=").append(temPlan.getIRID()).append(", IPID=")
					.append(temPlan.getIPID()).append(", Num=").append(vtrSortedActions.size()));
			if (ip_Status == statusNoUpdate) {
				str = str.concat(",  No Updated IP");
			}

			else if (ip_Status == statusNoPlan) {
				str = str.concat(",  No IP Available");
			} else if (ip_Status == statusUndefined) {
				str = str.concat(",  Undefined within KB");
			} else if (ip_Status == statusWrongRequest) {
				str = str.concat(",  Wrong IR Request");
			}

			sendTEMPlan(temPlan, vtrSortedActions);
			liveIRRunState.put(String.valueOf(temPlan.getIRID()), "0");
		} catch (TEMException temEx) {
			LOG.error("Error with IP:" + temEx.getMessage(), temEx);

		}
	}

	// ST 09/2010: added for RP147-EA
	public static boolean checkLinkedIRWithEA(final TEMEvent subIR, final TEMEvent mainIR) {
		boolean isHandled = true;

		int mainIrType = mainIR.getType();
		int subIrType = subIR.getType();
		int mainIrLocCode = mainIR.getLocCode();
		int subIrLocCode = subIR.getLocCode();
		int mainIrLocType = mainIR.getLocType();
		int subIrLocType = subIR.getLocType();

		LOG.trace("EAC IR - check linking scenario");

		// Cases multiple IR involving a EA IR is considered linked correctly:
		// 1- IR 1 incident type <= 5 and IR 2 incident type =8
		//
		// b) EAC + Eway: for EAC 0, Eway must be BKE and PIE
		// c) CN + Eway: Cn related exit = eway Ir location
		// d) Eway + CN: connecting point of the CN is within Q (Q>0) or connecting point = dn point km (Q=0)
		// e) Eway + EAC: BKE and PIE Ir can be linked to EAC_0 only
		// f) CN + LR: connect point IR1 = connect point IR2 on same EAC
		// g) CN/LR + EAC: connecting point = EAC IR ref point
		// h) Junction + Eway: related exit to CN approach = Eway IR location (if no CN approach in the junction IR,
		// Eway Ir can't be linked)

		// 2- IR 1 incident type <= 5 and IR 2 incident type <=5
		// a) if same road,
		// IR2 has to be within AZ of IR1
		// or no gap between IR 1 Q end and start point of IR2
		// b) if on different road, no restriction (for the moment)

		// incident type + heavy traffic

		// YL added for full graphic design no linking scenario
		// -----Scenario A: one IR on EAC, the other at junction

		// can link 2 EAC IR on the same corridor

		LOG.trace("mainIR.getLocDetail()= " + mainIR.getLocDetail());
		LOG.trace("subIR.getLocDetail()= " + subIR.getLocDetail());
		LOG.trace("mainIR.getIrId()= " + mainIR.getIrId());
		LOG.trace("subIR.getIrId()= " + subIR.getIrId());

		// if (mainIR.getLocDetail()== subIR.getLocDetail()){
		//
		// LOG.trace("subIR.getIrId()= mainIR");
		// this.setIsLinkedIrNotInJunction (1);
		// }

		// -----Scenario D: One IR on ORR before Bartley Road East/Hougang Avenue 3 junction,
		// the other IR on ORR after Bartley Road East/Hougang Avenue 3 junction

		// if ((mainIR.getLocDetail().equals("eac_51")&& mainIR.getDir()==1 && mainIR.getDnPointKm()>= 5.62)
		// &&(subIR.getLocDetail().equals("eac_51")&& subIR.getDir()==1 && subIR.getDnPointKm()<= 5.62)
		//
		// || (mainIR.getLocDetail().equals("eac_51")&& mainIR.getDir()==1 && mainIR.getDnPointKm()<= 5.62)
		// &&(subIR.getLocDetail().equals("eac_51")&& subIR.getDir()==1 && subIR.getDnPointKm()>= 5.62)
		//
		// || (mainIR.getLocDetail().equals("eac_51")&& mainIR.getDir()==2 && mainIR.getDnPointKm()>= 5.62)
		// &&(subIR.getLocDetail().equals("eac_51")&& subIR.getDir()==2 && subIR.getDnPointKm()<= 5.62)
		//
		// || (mainIR.getLocDetail().equals("eac_51")&& mainIR.getDir()==2 && mainIR.getDnPointKm()<= 5.62)
		// &&(subIR.getLocDetail().equals("eac_51")&& subIR.getDir()==2 && subIR.getDnPointKm()>= 5.62)){
		//
		// LOG.trace("Linked IRs both on ORR, but on different sides of Hougang Ave 3 junction, not handled by TEM...");
		// isHandled = false;
		// return isHandled;
		// }

		// 2 IR on the same EAC, can link together

		if ((mainIrLocCode == 0 && subIrLocCode == 0) && (mainIR.getLocDetail().equals(subIR.getLocDetail()))) {

			isHandled = true;
			return isHandled;
		}

		// 1 IR on EAC, 1 IR on FO/UP
		// else if ((mainIrLocCode == 0 && (subIrLocCode == 6 || subIrLocCode == 7))
		// && (subIrLocCode == 0 && (mainIrLocCode == 6 || mainIrLocCode == 7))
		// && (mainIR.getLocDetail().equals(subIR.getLocDetail()))){
		//
		// isHandled = true;
		// return isHandled;
		//
		// }

		// else if (((mainIrLocCode == 3 && (subIrLocCode == 0 || subIrLocCode == 1 || subIrLocCode == 2)) &&
		// (subIR.getLinkIRID()== mainIR.getIrId()))
		// ||(((mainIrLocCode == 0 || mainIrLocCode == 1 || mainIrLocCode == 2) && subIrLocCode == 3) &&
		// (mainIR.getLinkIRID()== subIR.getIrId()))){
		// // 1 is junction IR, the other is normal IR
		// isHandled = true;
		// return isHandled;
		// }

		// else if ((mainIrLocCode == 3 && subIrLocCode == 0) ||(mainIrLocCode == 0 && subIrLocCode == 3)){
		// isHandled = true;
		// return isHandled;
		// }

		// -----Scenario B: one on EAC, the other on slip road
		// else if ((mainIrLocCode == 0 && (subIrLocCode == 4 || subIrLocCode == 5)
		// || subIrLocCode == 0 && (mainIrLocCode == 4 || mainIrLocCode == 5))){
		// isHandled = false;
		// return isHandled;
		// }

		// -----Scenario C: the 2 IRs on intersected EAC

		// else if ((mainIrLocCode == 0 && subIrLocCode == 0)
		// && (mainIR.getLocDetail()!= subIR.getLocDetail())){
		// isHandled = false;
		// return isHandled;
		// }

		else if (mainIrType <= 5 && subIrType == 8) {
			// leading road IR cannot be linked to Eway IR
			if ((mainIrLocType == LocationType.EMAS_ARTERIAL && mainIrLocCode == LocationCode.EA_LEADING_ROAD && subIrLocType == LocationType.EXPRESSWAY)
					|| (mainIrLocType == LocationType.EXPRESSWAY && subIrLocType == LocationType.EMAS_ARTERIAL && subIrLocCode == LocationCode.EA_LEADING_ROAD)) {
				isHandled = false;
				return isHandled;
			}

			// a) EAC IR + CN/Lr IR
			if (mainIrLocType == LocationType.EMAS_ARTERIAL
					&& mainIrLocCode == LocationCode.EA_MAIN_CORRIDOR
					&& subIrLocType == LocationType.EMAS_ARTERIAL
					&& (subIrLocCode == LocationCode.EA_CONNECTING_ROAD || subIrLocCode == LocationCode.EA_LEADING_ROAD)) {
				isHandled = checkEacWithCnLr(subIR, mainIR);
				if (!isHandled) {
					return isHandled;
				}
			}

			// a') CN/Lr IR + EAC IR
			if (mainIrLocType == LocationType.EMAS_ARTERIAL
					&& (mainIrLocCode == LocationCode.EA_CONNECTING_ROAD || mainIrLocCode == LocationCode.EA_LEADING_ROAD)
					&& subIrLocType == LocationType.EMAS_ARTERIAL && subIrLocCode == LocationCode.EA_MAIN_CORRIDOR) {
				isHandled = checkCnLrWithEac(subIR, mainIR);
				if (!isHandled) {
					return isHandled;
				}
			}

			// b) EAC + Eway / Eway + EAC
			if ((mainIrLocType == LocationType.EMAS_ARTERIAL && mainIrLocCode == LocationCode.EA_MAIN_CORRIDOR && subIrLocType == LocationType.EXPRESSWAY)
					|| (mainIrLocType == LocationType.EXPRESSWAY && subIrLocType == LocationType.EMAS_ARTERIAL && subIrLocCode == LocationCode.EA_MAIN_CORRIDOR)) {
				isHandled = checkEacWithEway(subIR, mainIR);
				if (!isHandled) {
					return isHandled;
				}
			}

			// c) CN + Eway
			if (mainIrLocType == LocationType.EMAS_ARTERIAL && mainIrLocCode == LocationCode.EA_CONNECTING_ROAD
					&& subIrLocType == LocationType.EXPRESSWAY) {
				isHandled = checkCnWithEway(subIR, mainIR);
				if (!isHandled) {
					return isHandled;
				}
			}

			// d) Eway + CN
			if (mainIrLocType == LocationType.EXPRESSWAY && subIrLocCode == LocationCode.EA_CONNECTING_ROAD
					&& subIrLocType == LocationCode.EA_JUNCTION) {
				isHandled = checkEwayWithCn(subIR, mainIR);
				if (!isHandled) {
					return isHandled;
				}
			}

			// e) Connecting + Leading
			if (mainIrLocType == LocationType.EMAS_ARTERIAL
					&& subIrLocType == LocationType.EMAS_ARTERIAL
					&& ((mainIrLocCode == LocationCode.EA_CONNECTING_ROAD && subIrLocCode == LocationCode.EA_LEADING_ROAD) || (mainIrLocCode == LocationCode.EA_LEADING_ROAD && subIrLocCode == LocationCode.EA_CONNECTING_ROAD))) {
				isHandled = checkCnWithLr(subIR, mainIR);
				if (!isHandled) {
					return isHandled;
				}
			}

			// f) Junction + Eway
			if (mainIrLocType == LocationType.EMAS_ARTERIAL && mainIrLocCode == LocationCode.EA_JUNCTION
					&& subIrLocType == LocationType.EXPRESSWAY) {
				isHandled = checkJuntionWithEway(subIR, mainIR);
				if (!isHandled) {
					return isHandled;
				}
			}

			// incident type + incident type
		} else if (mainIrType <= 5 && subIrType <= 5) {
			// if on the same road:
			// IR2 has to be within AZ of IR 1
			// no gap between Qend of IR1 and start point of IR2
			// ==> to be confirmed

			isHandled = true;

			// if on different roads, no restriction (?)
		}

		else {
			isHandled = false;
			return isHandled;
		}

		return isHandled;
	}

	public static boolean checkLinkedIROnDiffDir(final TEMEvent subIR, final TEMEvent mainIR) {
		boolean isHandled = true;
		if (subIR.getRoadName().equals(mainIR.getRoadName())) {
			if (subIR.getDir() != mainIR.getDir()) {
				isHandled = false;
				LOG.debug("Check: Linked IRs are on same road but diff directions, not handled by TEM");
				return isHandled;
			}
		} else if (subIR.getRoadName().equals("TUN") || mainIR.getRoadName().equals("TUN")) {
			if (subIR.getDir() != mainIR.getDir()) {
				isHandled = false;
				LOG.debug("Check: Linked IRs are on same road but diff directions, not handled by TEM");
				return isHandled;
			}
		} else {
			isHandled = true;
			LOG.debug("Check: Linked IRs are on diff roads (No dir check), handled by TEM");
			return isHandled;
		}
		LOG.debug("Check: Linked IRs are on same road & same dir, handled by TEM");
		return isHandled;
	}

	public static boolean checkLinkedIROnTunExiEnt(final TEMEvent subIR, final TEMEvent mainIR) {
		boolean isHandled = true;

		if (subIR.getLocType() == DataConfig.LOC_TYPE_TUNNEL
				&& (subIR.getLocCode() == LocationCode.TUN_EXIT || subIR.getLocCode() == LocationCode.TUN_ENTRANCE)) {
			isHandled = false;
			LOG.debug(new StringBuffer("Check: Sub IRID=").append(subIR.getIrId()).append(
					" is on tunnel exit or ent, not handled by TEM"));
			return isHandled;
		}

		if (mainIR.getLocType() == DataConfig.LOC_TYPE_TUNNEL
				&& (mainIR.getLocCode() == LocationCode.TUN_EXIT || mainIR.getLocCode() == LocationCode.TUN_ENTRANCE)) {
			isHandled = false;
			LOG.debug(new StringBuffer("Check: Main IRID=").append(mainIR.getIrId()).append(
					" is on tunnel exit or ent, not handled by TEM"));
			return isHandled;
		} else {
			LOG.debug("Check: none of linkedIRs & on tunnel exit or ent, handled by TEM");
			return isHandled;
		}
	}

	public static boolean checkLinkedIRTotClosure(final TEMEvent subIR, final TEMEvent mainIR) {
		boolean isHandled = true;
		String lane1To6 = "";
		int maxNumOfLanes = TEMPpty.laneBlockageSize;

		lane1To6 = subIR.getLaneBlockage().substring(maxNumOfLanes - 6, maxNumOfLanes);
		if (lane1To6.indexOf("1") < 0 && lane1To6.indexOf("4") < 0) {
			isHandled = false;
			LOG.debug(new StringBuffer("Check: Sub IRID=").append(subIR.getIrId()).append(
					" is having total closure, not handled by TEM"));
			return isHandled;
		}
		lane1To6 = mainIR.getLaneBlockage().substring(maxNumOfLanes - 6, maxNumOfLanes);
		if (lane1To6.indexOf("1") < 0 && lane1To6.indexOf("4") < 0) {
			isHandled = false;
			LOG.debug(new StringBuffer("Check: Main IRID=").append(mainIR.getIrId()).append(
					" is having total closure, not handled by TEM"));
			return isHandled;
		} else {
			LOG.debug("Check: none of linkedIRs is having total closure, handled by TEM");
			return isHandled;
		}
	}

	public static boolean checkMultipleLinkedIRType(final TEMEvent curIR, final TEMEvent mainIR) {
		boolean isHandled = true;
		int MAX_NUM_SUBIR = 2;
		int mainIRID = mainIR.getIrId();
		int curIRID = curIR.getIrId();
		int mainIR_Type = checkEventType(mainIR.getType());
		int curIR_Type = checkEventType(curIR.getType());
		Vector vtr_OtherSubIR = getLiveSubIRFromLinkTable(mainIRID);
		int count = 0;
		do {
			if (count >= vtr_OtherSubIR.size()) {
				break;
			}

			TEMEvent subir = (TEMEvent) vtr_OtherSubIR.elementAt(count);
			if (curIRID == subir.getIrId()) {
				vtr_OtherSubIR.removeElementAt(count);
				break;
			}
			count++;
		} while (true);

		if (vtr_OtherSubIR.size() >= MAX_NUM_SUBIR) {
			LOG.debug(new StringBuffer("Check: CurIR=[").append(curIRID)
					.append("] is a SubIR, too many SubIRs already belong to MainIR=[").append(mainIRID)
					.append("] , not handled by TEM"));
			isHandled = false;
			return isHandled;
		}

		if (mainIR_Type == EventType.ROADWORK || curIR_Type == EventType.ROADWORK) {
			LOG.debug(new StringBuffer("Check: MainIR=[").append(mainIRID).append("] or SubIR=[").append(curIRID)
					.append("] is a not handled type IR, not handled by TEM"));
			isHandled = false;
			return isHandled;
		}

		if (mainIR_Type == EventType.VEHICLE_BREAKDOWN) {
			if (curIR_Type == EventType.VEHICLE_BREAKDOWN) {
				String mainRd = mainIR.getRoadName();
				String subRd = curIR.getRoadName();

				if (mainRd.equals(ExpresswayName.AYE) && subRd.equals(ExpresswayName.ECP)
						|| mainRd.equals(ExpresswayName.ECP) && subRd.equals(ExpresswayName.AYE)
						|| mainRd.equals(subRd)) {
					LOG.debug(new StringBuffer("Check: MainIR=[").append(mainIRID).append(
							"] is a Non-Event Type IR, on same road or AYE/ECP. Handled by TEM"));
					isHandled = true;
					return isHandled;
				} else {
					LOG.debug(new StringBuffer("Check: MainIR=[").append(mainIRID).append(
							"] is a Non-Event Type IR but not on same road or AYE/ECP, not handled by TEM"));
					isHandled = false;
					return isHandled;
				}
			} else {
				LOG.debug(new StringBuffer("Check: MainIR=[").append(mainIRID)
						.append("] is a Non-Event Type IR but SubIR=[").append(curIRID)
						.append("] is Event Type, not handled by TEM"));
				isHandled = false;
				return isHandled;
			}
		}

		if (vtr_OtherSubIR.size() == 1) {
			TEMEvent subIR = (TEMEvent) vtr_OtherSubIR.elementAt(0);
			int othrSubIRType = checkEventType(subIR.getType());
			// STAN 27/05/2010: add a test on LOC_TYPE_EA
			if (othrSubIRType == curIR_Type
					&& (mainIR.getLocType() != DataConfig.LOC_TYPE_EA && mainIR.getLocCode() != LocationCode.EA_LEADING_ROAD)) {
				LOG.debug(new StringBuffer("Check: MainIR=[").append(mainIRID).append(
						"] is a Event Type, 2 Sub IRs of same type, not handled by TEM."));
				isHandled = false;
				return isHandled;
			} else {
				LOG.debug(new StringBuffer("Check: MainIR=[").append(mainIRID).append(
						"] is a Event Type, 1 Sub IR Non-Event, 1 Sub IR Event Type, handled by TEM."));
				isHandled = true;
				return isHandled;
			}
		} else {
			LOG.debug(new StringBuffer("Check: MainIR=[").append(mainIRID).append("] is a Event Type, SubIR=[")
					.append(curIRID).append("] can be Non-Event or Event Type, handled by TEM."));
			isHandled = true;
			return isHandled;
		}
	}

	public static int checkLinkStatusITkpe(final TEMEvent subIR, final TEMEvent mainIR) {
		int updn = EquipmentStatus.checkUpDnRelation(subIR, mainIR);
		if (updn == -1) {
			return 1;
		}
		String subRoadName = subIR.getRoadName();
		String mainRoadName = mainIR.getRoadName();

		int NOEVENT = 8;
		int mainType = mainIR.getType();
		int subType = subIR.getType();
		int mainLocCode = mainIR.getLocCode();
		int subLocCode = subIR.getLocCode();

		boolean isEventNoEvent = false;
		boolean isEventEvent = false;
		boolean isNoEventEvent = false;
		boolean isNoEventNoEvent = false;

		if (mainType != subType && subType == NOEVENT) {
			isEventNoEvent = true;
		} else if (mainType == NOEVENT && mainType == NOEVENT) {
			isNoEventNoEvent = true;
		} else if (mainType != NOEVENT && subType != NOEVENT) {
			isEventEvent = true;
		} else {
			isNoEventEvent = true;
		}

		if (subRoadName.equals(ExpresswayName.KPE) && mainRoadName.equals(ExpresswayName.KPE)
				|| !mainRoadName.equals(ExpresswayName.KPE) && !subRoadName.equals(ExpresswayName.KPE)) {

			if ((updn == 0 && mainLocCode == 0 && subLocCode == 2 && !EquipmentStatus.isKPEExitOrEntrance(subIR) || updn == 1
					&& mainLocCode == 2 && subLocCode == 0 && !EquipmentStatus.isKPEExitOrEntrance(mainIR))
					&& isEventEvent) {
				return 2;
			}

			if (mainRoadName.equals(subRoadName)
					&& (updn == 0 && mainLocCode == 2 && subLocCode == 0 || updn == 1 && subLocCode == 2
							&& mainLocCode == 0)) {
				return 5;
			}

			if (mainIR.isOnShoulder() && subLocCode == 2 && updn == 0 && isEventNoEvent) {
				return 6;
			}

			return updn != 1 || subLocCode != 2 || !EquipmentStatus.isKPEExitOrEntrance(subIR) || !isEventNoEvent ? 0
					: 7;
		}
		if (updn == 1 && isEventNoEvent && !EquipmentStatus.isKPEExitOrEntrance(subIR)) {
			return 22;
		}
		if (mainLocCode == 1 && subLocCode == 0 && updn == 0) {
			return 23;
		}
		if (subLocCode == 2 && updn == 0 && isEventNoEvent) {
			return 24;
		}
		if (updn == 0) {
			if (mainRoadName.equals(ExpresswayName.KPE)) {
				if (subLocCode == 2) {
					return 26;
				}
				if (mainLocCode == 0 && subLocCode == 2 && isEventNoEvent) {
					return 27;
				}
				if (mainLocCode == 1 && subLocCode == 2 && isEventEvent) {
					return 28;
				}
			} else {
				if (mainLocCode == 1 && subLocCode == 0 && isEventNoEvent) {
					return 31;
				}
				if (subLocCode == 2 && isEventNoEvent) {
					return 32;
				}

				if (mainLocCode == 1 && subLocCode != 2 && isEventNoEvent) {
					return 33;
				}
				if (mainLocCode == 0 && subLocCode == 2 && isEventEvent) {
					return 34;
				}
			}
		} else if (mainRoadName.equals(ExpresswayName.KPE)) {
			if (mainLocCode == 2 && isNoEventEvent) {
				return 51;
			}

			if (subLocCode != 2 && isEventNoEvent) {
				return 52;
			}
		} else if (mainLocCode != 1 && subLocCode == 0 && isEventNoEvent) {
			return 61;
		}
		return 0;
	}

	public static boolean checkEventOver(final int irId, final int status) {
		boolean isHandled = true;
		if (status == 4) {
			isHandled = false;
			LOG.debug(new StringBuffer("Check: IRID=").append(irId).append(". Status is OVER."));

			// ST: added for junction IR
			synchronized (displayLinkIRTable) {
				// if the ir id is found in the displayLinkIRTable as a key ==> main Ir
				if (displayLinkIRTable.containsKey(String.valueOf(irId))) {
					// main Ir is over, check the subIRs
					// if no congestion, set the status to OVER
					// or if has congestion and end time is populated, set the status to OVER
					Vector vSubIr = (Vector) displayLinkIRTable.get(String.valueOf(irId));
					String subIrId = "";
					int irIdInt = -1;
					for (int i = 0; i < vSubIr.size(); i++) {
						subIrId = (String) vSubIr.get(i);
						irIdInt = Integer.parseInt(subIrId);

						TEMEvent oldevent = getIRFromLiveTable(irIdInt);

						if (oldevent != null) {

							if (oldevent.getCongtStatus() == 0
									|| (oldevent.getCongtStatus() == 1 && oldevent.getCongtEndTime() > 0)) {
								try {
									oldevent.setVerifyState(4);
								} catch (TEMException e) {
									LOG.debug(new StringBuffer("Couldn't set sub display IR status to OVER (IR ID = ")
											.append(oldevent.getIrId()).append(")"));
								}

							}

							if (oldevent.getCongtStatus() == 1 && oldevent.getCongtEndTime() == 0) {
								// if has congestion and end time is not populated, change the IR to normal IR (not a
								// junction
								// IR)
								// convert the type to Heavy traffic

								try {
									oldevent.setType(8);
								} catch (TEMException e) {
									LOG.error("Couldn't set the event to Heavy traffic");
								}

							}

							addIRToLiveTable(oldevent);
							updatedIRQ.add(oldevent);
						}
					}
				} else {
					LOG.error("IR is new and over at the same time. Not handle by TEM");
				}
			}
		} else {
			isHandled = true;
			LOG.debug(new StringBuffer("Check: IRID=").append(irId).append(". Status not OVER."));
		}
		return isHandled;
	}

	public static void addIPToLiveTable(final TEMPlan TEMPlan) {
		String IRID = String.valueOf(TEMPlan.getIRID());
		synchronized (liveIPTable) {
			liveIPTable.put(IRID, TEMPlan);
			LOG.debug(new StringBuffer("Add TEMPlan with IRID=[").append(IRID).append("] IPID=")
					.append(TEMPlan.getIPID()).append(" to liveIPTable. Size=").append(liveIPTable.size()));
		}
	}

	private static void addIRToLinkTable(final int mainIRID, final int subIRID) {
		Vector vtr_SubIR = new Vector();
		String str_MainIR = String.valueOf(mainIRID);
		String str_SubIR = String.valueOf(subIRID);

		synchronized (linkIRTable) {
			if (linkIRTable.containsKey(str_MainIR)) {
				vtr_SubIR = (Vector) linkIRTable.get(str_MainIR);
				if (!vtr_SubIR.contains(str_SubIR)) {
					vtr_SubIR.addElement(str_SubIR);
					linkIRTable.put(str_MainIR, vtr_SubIR);
					LOG.debug(new StringBuffer("MainIRID=").append(str_MainIR).append(" , New SubIRID=")
							.append(str_SubIR).append(" to linkIRTable. Num of SubIR=").append(vtr_SubIR.size()));
				} else {
					LOG.debug(new StringBuffer("MainIRID=").append(str_MainIR).append(" , SubIRID=").append(str_SubIR)
							.append(" already added to linkIRTable. Num of SubIR=").append(vtr_SubIR.size()));
				}
			} else {
				vtr_SubIR.addElement(str_SubIR);
				linkIRTable.put(str_MainIR, vtr_SubIR);
				LOG.debug(new StringBuffer("Add New MainIRID=[").append(str_MainIR).append("], New SubIRID=[")
						.append(str_SubIR).append("] to linkIRTable."));
			}
		}
	}

	private static void addIRToDisplayLinkTable(final int mainIRID, final int subIRID) {
		Vector vtr_SubIR = new Vector();
		String str_MainIR = String.valueOf(mainIRID);
		String str_SubIR = String.valueOf(subIRID);

		synchronized (displayLinkIRTable) {
			if (displayLinkIRTable.containsKey(str_MainIR)) {
				vtr_SubIR = (Vector) displayLinkIRTable.get(str_MainIR);
				if (!vtr_SubIR.contains(str_SubIR)) {
					vtr_SubIR.addElement(str_SubIR);
					displayLinkIRTable.put(str_MainIR, vtr_SubIR);
					LOG.debug(new StringBuffer("MainIRID=").append(str_MainIR).append(" , New display IRID=")
							.append(str_SubIR).append(" to displayLinkIRTable. Num of SubIR=").append(vtr_SubIR.size()));
				} else {
					LOG.debug(new StringBuffer("MainIRID=").append(str_MainIR).append(" , display SubIRID=")
							.append(str_SubIR).append(" already added to displayLinkIRTable. Num of SubIR=")
							.append(vtr_SubIR.size()));
				}
			} else {
				vtr_SubIR.addElement(str_SubIR);
				displayLinkIRTable.put(str_MainIR, vtr_SubIR);
				LOG.debug(new StringBuffer("Add New MainIRID=[").append(str_MainIR).append("], New display SubIRID=[")
						.append(str_SubIR).append("] to displayLinkIRTable."));
			}
		}
	}

	private static Vector filterAndSortIPCmd(final TEMPlan temPlan) {
		Vector actions = new Vector();

		actions.addAll(temPlan.getFaxCmd());
		actions.addAll(temPlan.getPhoneCmd());
		actions.addAll(temPlan.getPageCmd());
		actions.addAll(temPlan.getTIDSigns());
		actions.addAll(temPlan.getTSDSigns());
		actions.addAll(temPlan.getTTDSigns());
		actions.addAll(temPlan.getTEDSigns());
		actions.addAll(temPlan.getTMDSigns());
		actions.addAll(temPlan.getLUSSigns());

		// ST 08/07/2010: for EA
		actions.addAll(temPlan.getAVMSSigns());

		// YL 20111129: for EAC affects WVT
		actions.addAll(temPlan.getFMSSigns());

		for (int i = 0; i < actions.size(); i++) {
			Action sort_act = (Action) actions.elementAt(i);
			sort_act.setCmdID(String.valueOf(i + 1));
			actions.setElementAt(sort_act, i);
		}

		Vector vfms = temPlan.getFmsSignList();

		for (int i = 0; i < vfms.size(); i++) {
			FMSSign fms = (FMSSign) vfms.elementAt(i);
			if (EquipmentType.TMD.equals(fms.getEqtCtrlType())) {
				actions.add(fms);
			}
		}

		for (int i = 0; i < vfms.size(); i++) {
			FMSSign fms = (FMSSign) vfms.elementAt(i);

			// YL
			if (EquipmentType.AVMS.equals(fms.getEqtCtrlType()) || EquipmentType.EVMS.equals(fms.getEqtCtrlType())) {
				actions.add(fms);
			}
		}

		Vector vfis = temPlan.getFisSignList();

		for (int i = 0; i < vfis.size(); i++) {
			FISSign fis = (FISSign) vfis.elementAt(i);
			if (EquipmentType.NES.equals(fis.getEqtCtrlType()) || EquipmentType.NLTS.equals(fis.getEqtCtrlType())) {
				actions.add(fis);
			}
		}

		actions.addAll(temPlan.getKPESignList());
		actions.addAll(temPlan.getCLLocks());
		actions.addAll(temPlan.getSPLocks());
		actions.addAll(temPlan.getActiveSPLocks());
		actions.addAll(temPlan.getLPLocks());
		actions.addAll(temPlan.getGreenWindowRequests());
		actions.addAll(temPlan.getDiversionPlans());
		actions.addAll(temPlan.getGActionLists());

		String roadName = "";
		int dir = 1;
		TEMEvent TEMEvent = getIRFromLiveTable(temPlan.getIRID());
		if (TEMEvent != null) {
			if (TEMEvent.getLinkIRID() > TEMPpty.notAppIrId) {
				TEMEvent main_TEMEvent = getIRFromLiveTable(TEMEvent.getLinkIRID());

				if (main_TEMEvent != null) {
					roadName = main_TEMEvent.getRoadName();
					dir = main_TEMEvent.getDir();
				} else {
					roadName = TEMEvent.getRoadName();
					dir = TEMEvent.getDir();
				}
			} else {
				roadName = TEMEvent.getRoadName();
				dir = TEMEvent.getDir();
			}
		}

		for (int i = 0; i < actions.size(); i++) {
			Action sort_act = (Action) actions.elementAt(i);
			sort_act.setCmdID(String.valueOf(i + 1));
			actions.setElementAt(sort_act, i);
		}

		sortIPCmdByDelay(actions);
		insertDelayCmdIntoIP(actions);
		sortIPCmdByLUS(actions);
		sortIPCmdByAvmsZoneType(actions);

		for (int i = 0; i < actions.size(); i++) {
			Action sort_act = (Action) actions.elementAt(i);
			sort_act.setCmdID(String.valueOf(i + 1));
			actions.setElementAt(sort_act, i);
		}

		sortIPCmdByEwayEqtKm(actions, roadName, dir);
		sortIPCmdByGLIDE(actions);

		for (int i = 0; i < actions.size(); i++) {
			Action sort_act = (Action) actions.elementAt(i);
			sort_act.setCmdID(String.valueOf(i + 1));
			actions.setElementAt(sort_act, i);
		}

		// For EMAS Enhancement
		// sortIPCmdByEqptTypeAndID(actions);
		sortIPCmdByEqptType(actions);

		return actions;
	}

	private static void updateBufferForLiveIP(final TEMPlan TEMPlan) {
		String IRID = String.valueOf(TEMPlan.getIRID());
		int IPID = 1;

		int relStatus = 0;
		Vector vtrLiveSubIRRemain = new Vector();
		Vector vtrIRIDForIPUpdate = new Vector();
		try {
			LOG.debug("Updating Buffer For LiveIP...");
			TEMEvent TEMEvent = getIRFromLiveTable(Integer.parseInt(IRID));
			if (TEMEvent != null) {
				relStatus = detIRRelationAndStatus(TEMEvent, vtrLiveSubIRRemain);

				vtrIRIDForIPUpdate.addElement(IRID);
				if (relStatus == 1 || relStatus == 2) {
					for (int i = 0; i < vtrLiveSubIRRemain.size(); i++) {
						TEMEvent subir = (TEMEvent) vtrLiveSubIRRemain.elementAt(i);
						vtrIRIDForIPUpdate.addElement(String.valueOf(subir.getIrId()));
					}

				} else if (relStatus == 3 || relStatus == 5) {
					String mainIRID = String.valueOf(TEMEvent.getLinkIRID());
					vtrIRIDForIPUpdate.addElement(mainIRID);
					for (int i = 0; i < vtrLiveSubIRRemain.size(); i++) {
						TEMEvent subir = (TEMEvent) vtrLiveSubIRRemain.elementAt(i);
						vtrIRIDForIPUpdate.addElement(String.valueOf(subir.getIrId()));
					}

				}
			} else {
				LOG.warn(new StringBuffer("Could not update liveIPTable for IRID=").append(IRID).append(
						": IR does not exist in buffer."));
			}
			TEMPlan prevplan = getIPFromLiveTable(Integer.parseInt(IRID));
			if (prevplan != null) {
				IPID = prevplan.getIPID() + 1;
				TEMPlan.setIPID(IPID);
			} else {
				TEMPlan.setIPID(IPID);
			}

			for (int i = 0; i < vtrIRIDForIPUpdate.size(); i++) {
				String strIRID = (String) vtrIRIDForIPUpdate.elementAt(i);
				if (strIRID.equals(IRID)) {
					addIPToLiveTable(TEMPlan);
					continue;
				}

				TEMPlan othir_plan = getIPFromLiveTable(Integer.parseInt(strIRID));
				if (othir_plan != null) {
					LOG.debug(new StringBuffer("Update IP of RelatedIRID=").append(strIRID).append(" IPID=")
							.append(othir_plan.getIPID()).append(" to liveIPTable"));
					othir_plan.clearActionVectors();
					othir_plan.addActionsToTEMPlan(TEMPlan);
					addIPToLiveTable(othir_plan);
				} else {
					LOG.debug(new StringBuffer("Did not update IP of RelatedIRID=").append(strIRID).append(
							" to liveIPTable. Not existing"));
				}
			}

		} catch (TEMException e) {
			LOG.error("Error in updating Buffer For Live IP: " + e.getMessage(), e);
		} finally {
			try {
				vtrLiveSubIRRemain = null;
				vtrIRIDForIPUpdate = null;
			} catch (Exception e) {
				LOG.error("Error in updating Buffer For Live IP: " + e.getMessage(), e);
			}
		}
	}

	public static int terminateRuleEngine(final int irid) {
		int SUCESS = 0;
		int FAILURE = -1;
		String IRID = String.valueOf(irid);
		int status;
		synchronized (liveEngineTable) {
			LOG.debug(new StringBuffer("After synchronized for IRID=[").append(IRID).append("] "));
			if (liveEngineTable.containsKey(IRID)) {
				Object engine = liveEngineTable.get(IRID);

				if (engine.getClass().getName().equals("itransport.tem.ruleengine.RuleEngine")) {

					RuleEngine ruleEngine = (RuleEngine) liveEngineTable.get(IRID);
					ruleEngine.setFinished(true);
					ruleEngine = null;
					liveEngineTable.remove(IRID);
					LOG.debug(new StringBuffer("@@@ Terminate previous RuleEngine for IRID=[").append(IRID)
							.append("] & remove from liveEngineTable_. Size=").append(liveEngineTable.size()));
					int flag = SUCESS;
					return flag;
				}
				LOG.error(new StringBuffer("Unknown Engine type for IRID=[").append(IRID).append("]"));
				int failFlag = FAILURE;
				return failFlag;
			}
			LOG.debug(new StringBuffer("No RuleEngine found for IRID=[").append(IRID).append(
					"] in liveEngineTable. No need to terminate."));
			status = FAILURE;
		}
		return status;
	}

	private static Vector getLiveSubIRFromLinkTable(final int mainIRID) {
		Vector vtr_liveSubIR = new Vector();
		String keyMainIR = String.valueOf(mainIRID);
		synchronized (linkIRTable) {
			if (linkIRTable.containsKey(keyMainIR)) {
				Vector vtr_subIRID = (Vector) linkIRTable.get(keyMainIR);
				for (int i = 0; i < vtr_subIRID.size(); i++) {
					String irid = (String) vtr_subIRID.elementAt(i);
					TEMEvent subIR = getIRFromLiveTable(Integer.parseInt(irid));
					if (subIR != null && subIR.getVerifyState() != 4 && subIR.getVerifyState() != 9) {
						vtr_liveSubIR.addElement(subIR);
						LOG.trace(new StringBuffer("Getting Live SubIR From LinkTable: Main IRID=").append(keyMainIR)
								.append(" LiveSubIR=").append(irid));
					}
				}

				LOG.trace(new StringBuffer("Getting Live SubIR From LinkTable: Main IRID=: Main IRID[")
						.append(keyMainIR).append("] from linkIRTable. Num Of LIVE SubIRs=")
						.append(vtr_liveSubIR.size()));
			} else {
				LOG.trace(new StringBuffer("Getting Live SubIR From LinkTable: No LIVE SubIRs with Main IRID[").append(
						keyMainIR).append("] from linkIRTable. Main IR not existing in buffer"));
			}
		}
		return vtr_liveSubIR;
	}

	private static Vector getLiveSubIRFromDisplayLinkTable(final int mainIRID) {
		Vector vtr_liveSubIR = new Vector();
		String keyMainIR = String.valueOf(mainIRID);
		synchronized (displayLinkIRTable) {
			if (displayLinkIRTable.containsKey(keyMainIR)) {
				Vector vtr_subIRID = (Vector) displayLinkIRTable.get(keyMainIR);
				for (int i = 0; i < vtr_subIRID.size(); i++) {
					String irid = (String) vtr_subIRID.elementAt(i);
					TEMEvent subIR = getIRFromLiveTable(Integer.parseInt(irid));
					if (subIR != null && subIR.getVerifyState() != 4 && subIR.getVerifyState() != 9) {
						vtr_liveSubIR.addElement(subIR);
						LOG.trace(new StringBuffer("Getting Live Sub display IR From LinkTable: Main IRID=")
								.append(keyMainIR).append(" LiveSubIR=").append(irid));
					}
				}

				LOG.trace(new StringBuffer("Getting Live Sub display IR From DisplayLinkTable: Main IRID=: Main IRID[")
						.append(keyMainIR).append("] from display linkIRTable. Num Of LIVE SubIRs=")
						.append(vtr_liveSubIR.size()));
			} else {
				LOG.trace(new StringBuffer(
						"Getting Live Sub display IR From DisplayLinkTable: No LIVE SubIRs with Main IRID[").append(
						keyMainIR).append("] from display linkIRTable. Main IR not existing in buffer"));
			}
		}
		return vtr_liveSubIR;
	}

	public static Hashtable getSimGuiIRTable() {
		return simGuiIRTable;
	}

	private static DBConnect establishHistConnection() throws SQLException {
		DBConnect dbconnectHist = null;
		try {
			LOG.trace("establishHistConnection");
			dbconnectHist = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLHist, TEMPpty.dbUserHist,
					TEMPpty.dbPasswordHist);
		} catch (SQLException e) {

			LOG.error("Exception in establishing connection to Hist database", e);
			throw e;
		}
		return dbconnectHist;
	}

	private static void endHistConnection(final DBConnect dbconnectHist) throws SQLException {
		try {
			if (dbconnectHist != null) {
				dbconnectHist.dbClose();
			}
		} catch (SQLException e) {
			LOG.error("Exception in ending connection to Hist database", e);
			throw e;
		}
	}

	public static int detIRRelationAndStatus(final TEMEvent temEvent, Vector vLiveSubRemain) {
		int relationStatus = 0;
		if (vLiveSubRemain == null) {
			vLiveSubRemain = new Vector();
		}
		int curIRID = temEvent.getIrId();
		int curIRStatus = temEvent.getVerifyState();
		int iMainIRID = temEvent.getLinkIRID();

		// no link IR ID
		if (iMainIRID <= TEMPpty.notAppIrId) {
			Vector vtrSubIR = getLiveSubIRFromLinkTable(temEvent.getIrId());
			// add in sub IR if there are any
			if (vtrSubIR.size() > 0) {
				vLiveSubRemain.addAll(vtrSubIR);
				if (curIRStatus == 4) {
					relationStatus = 1;
				} else {
					relationStatus = 2;
				}
			} else if (curIRStatus == 4) {
				relationStatus = 8;
			} else {
				relationStatus = 7;
			}

			// there is a link IR ID
		} else if (iMainIRID > TEMPpty.notAppIrId) {
			Vector vtrSubIR = getLiveSubIRFromLinkTable(iMainIRID);
			if (vtrSubIR.size() > 0) {
				for (int i = 0; i < vtrSubIR.size(); i++) {
					TEMEvent subTEMEvent = (TEMEvent) vtrSubIR.elementAt(i);
					if (curIRID != subTEMEvent.getIrId()) {
						vLiveSubRemain.addElement(subTEMEvent);
					}
				}

			}
			TEMEvent temMainIR = getIRFromLiveTable(iMainIRID);
			if (temMainIR == null) {
				if (curIRStatus == 4) {
					relationStatus = 4;
				} else {
					relationStatus = 6;
				}
			} else if (temMainIR.getVerifyState() == 4) {
				if (curIRStatus == 4) {
					relationStatus = 4;
				} else {
					relationStatus = 6;
				}
			} else if (curIRStatus == 4) {
				relationStatus = 3;
			} else {
				relationStatus = 5;
			}
		}
		String str = "";
		if (relationStatus == 1) {
			str = "MAIN_OVER";
		} else if (relationStatus == 2) {
			str = "MAIN_LIVE";
		} else if (relationStatus == 3) {
			str = "SUB_OVER_MAIN_LIVE";
		} else if (relationStatus == 4) {
			str = "SUB_OVER_MAIN_OVER";
		} else if (relationStatus == 5) {
			str = "SUB_LIVE_MAIN_LIVE";
		} else if (relationStatus == 6) {
			str = "SUB_LIVE_MAIN_OVER";
		} else if (relationStatus == 7) {
			str = "SINGLE_LIVE";
		} else if (relationStatus == 8) {
			str = "SINGLE_OVER";
		}
		LOG.debug(new StringBuffer(" detIRRelationAndStatus(): CurIR=").append(curIRID).append(" Status=").append(str)
				.append(" RemainingSub(excluding curIR)=").append(vLiveSubRemain.size()));
		return relationStatus;
	}

	public static int displayIrRelationStatus(final TEMEvent temEvent, Vector vLiveSubRemain) {
		int relationStatus = 0;
		if (vLiveSubRemain == null) {
			vLiveSubRemain = new Vector();
		}
		int curIRID = temEvent.getIrId();
		int curIRStatus = temEvent.getVerifyState();
		int displayMainIrId = temEvent.getDisplayLinkIrId();
		int linkMainIrId = temEvent.getLinkIRID();

		// no display link IR ID
		if (displayMainIrId <= TEMPpty.notAppIrId) {
			Vector vtrSubIR = getLiveSubIRFromDisplayLinkTable(temEvent.getIrId());

			// add in sub IR if there are any
			if (vtrSubIR.size() > 0) {
				vLiveSubRemain.addAll(vtrSubIR);
				if (curIRStatus == 4) {
					relationStatus = 1;
				} else {
					relationStatus = 2;
				}
			} else if (curIRStatus == 4) {
				relationStatus = 8;
			} else {
				relationStatus = 7;
			}

			// if there is a link ir id, check if it's a junction IR
			if (linkMainIrId > 0) {
				vtrSubIR = getLiveSubIRFromDisplayLinkTable(linkMainIrId);

				// add in sub IR if there are any
				if (vtrSubIR.size() > 0) {
					vLiveSubRemain.addAll(vtrSubIR);
				}
			}

			// there is a display link IR ID

		} else if (displayMainIrId > TEMPpty.notAppIrId) {
			Vector vtrSubIR = getLiveSubIRFromDisplayLinkTable(displayMainIrId);
			if (vtrSubIR.size() > 0) {
				for (int i = 0; i < vtrSubIR.size(); i++) {
					TEMEvent subTEMEvent = (TEMEvent) vtrSubIR.elementAt(i);
					if (curIRID != subTEMEvent.getIrId()) {
						vLiveSubRemain.addElement(subTEMEvent);
					}
				}
			}

			TEMEvent temMainIR = getIRFromLiveTable(displayMainIrId);
			if (temMainIR == null) {
				if (curIRStatus == 4) {
					relationStatus = 4;
				} else {
					relationStatus = 6;
				}
			} else if (temMainIR.getVerifyState() == 4) {
				if (curIRStatus == 4) {
					relationStatus = 4;
				} else {
					relationStatus = 6;
				}
			} else if (curIRStatus == 4) {
				relationStatus = 3;
			} else {
				relationStatus = 5;
			}
		}

		String str = "";
		if (relationStatus == 1) {
			str = "MAIN_OVER";
		} else if (relationStatus == 2) {
			str = "MAIN_LIVE";
		} else if (relationStatus == 3) {
			str = "SUB_OVER_MAIN_LIVE";
		} else if (relationStatus == 4) {
			str = "SUB_OVER_MAIN_OVER";
		} else if (relationStatus == 5) {
			str = "SUB_LIVE_MAIN_LIVE";
		} else if (relationStatus == 6) {
			str = "SUB_LIVE_MAIN_OVER";
		} else if (relationStatus == 7) {
			str = "SINGLE_LIVE";
		} else if (relationStatus == 8) {
			str = "SINGLE_OVER";
		}
		LOG.debug(new StringBuffer(" displayIRRelationAndStatus(): CurIR=").append(curIRID).append(" Status=")
				.append(str).append(" RemainingSub(excluding curIR)=").append(vLiveSubRemain.size()));
		return relationStatus;
	}

	public static boolean assignCmdStatus(final DBConnect dbconnLive, final TEMPlan temPlan, final Vector vtrRevertEqtID) {
		boolean isAllCMDStatusOD = false;
		String eqt_id = "";
		String type = "";
		String sys_id = "";
		String lastAttr = "";
		int currEventType = getIREventType(dbconnLive, temPlan.getIRID());
		int ctrOD = 0;
		int ctrAllCmds = 0;

		try {
			LOG.debug(new StringBuffer("Assigning CMD Status for IR=").append(temPlan.getIRID()));
			Hashtable eqtListInIP = temPlan.getAllEqtFromIP();
			temPlan.clearActionVectors();
			Action act = null;

			for (Enumeration en_Eqt = eqtListInIP.elements(); en_Eqt.hasMoreElements();) {
				act = (Action) en_Eqt.nextElement();
				eqt_id = act.getEqtSiteID();
				type = act.getEqtCtrlType();
				sys_id = act.getSysID();
				act.setCmdStatus(TEMPpty.ipCmdStatusDef);

				// ST 09/07/2010: for EA
				if (sys_id.equals("EA")) {
					ctrAllCmds++;
					lastAttr = EquipmentStatus.getCurrentEqtStatusFromDB(dbconnLive, eqt_id, type, sys_id);

					if (act.getCommandListNoDelay().equals(lastAttr)) {
						act.setCmdStatus(TEMPlan.getDuplicateCmdStatus());
						ctrOD++;
					}

					LOG.debug(new StringBuffer("  == EA EqtId=").append(eqt_id).append(" CurMsg=").append(lastAttr)
							.append(" PropMsg=").append(act.getCommandListNoDelay()).append(" CmdStatus=")
							.append(act.getCmdStatus()));
				}
				else if (sys_id.equals("EM") || sys_id.equals("EMAS")) {
					ctrAllCmds++;
					lastAttr = EquipmentStatus.getCurrentEqtStatusFromDB(dbconnLive, eqt_id, type, sys_id);

					if (act.getCommandListNoDelay().equals(lastAttr)) {
						act.setCmdStatus(TEMPlan.getDuplicateCmdStatus());
						ctrOD++;
					}

					LOG.debug(new StringBuffer("  == EM EqtId=").append(eqt_id).append(" CurMsg=").append(lastAttr)
							.append(" PropMsg=").append(act.getCommandListNoDelay()).append(" CmdStatus=")
							.append(act.getCmdStatus()));

					// Skip inserting EMAS Enhancement heavy traffic message if the last display mode = 1 or 3
					boolean isTIP = type.equals("TIP");
					boolean isHeavyTrafficIR = currEventType == EventType.HEAVY_TRAFFIC;
					boolean isTrafficTimeModePreviously = isTrafficTimeDisplayModePreviously(lastAttr, act.getCommandListNoDelay(), act, temPlan);
					boolean shouldDropped = isTIP && isHeavyTrafficIR && isTrafficTimeModePreviously;
					if(shouldDropped) {
						continue;
					}
				}
				else if (sys_id.equals("ST")) {
					ctrAllCmds++;
					lastAttr = EquipmentStatus.getCurrentEqtStatusFromDB(dbconnLive, eqt_id, type, sys_id);

					if (act.getCommandListNoDelay().equals(lastAttr)) {
						act.setCmdStatus(TEMPlan.getDuplicateCmdStatus());
						ctrOD++;
					}
					LOG.debug(new StringBuffer("  == ST EqtId=").append(eqt_id).append(" CurMsg=").append(lastAttr)
							.append(" PropMsg=").append(act.getCommandListNoDelay()).append(" CmdStatus=")
							.append(act.getCmdStatus()));
				}
				else if (sys_id.equals("GL")) {
					ctrAllCmds++;
				}

				temPlan.addActionObj(act);
			}

			if (ctrOD == ctrAllCmds) {
				isAllCMDStatusOD = true;
				LOG.debug(new StringBuffer("  == NumOfODCmds=TotalCmds=").append(ctrOD).append(
						". Current design is to still send IP to DEM"));
			} else {
				isAllCMDStatusOD = false;
				LOG.debug(new StringBuffer("  == NumOfODCmds=").append(ctrOD).append(", TotalCmds=").append(ctrAllCmds)
						.append(". Sending IP to DEM."));
			}
		} catch (Exception e) {
			LOG.error("Error in assignCmdStatus(): " + e.getMessage(), e);
		}

		return isAllCMDStatusOD;
	}

	/**
	 * TO drop EE heavy traffic TIP message if the previous display mode was 1 or 3
	 * ie:
	 * EM EqtId=amvms_v9110 CurMsg=0|0|0||0||,,, PropMsg=2|1|3|1412/1412|1|77777777077/77777777077,XXX|ACCIDENT
	 * at/ACCIDENT at,XXXX CmdStatus=OR
	 * 
	 * @param lastAttr
	 * @param propMsg
	 * @param tempPlan
	 */
	private static boolean isTrafficTimeDisplayModePreviously(String lastAttr, String propMsg, Action act, TEMPlan tempPlan) {
		LOG.debug("Entering isTrafficTimeDisplayModePreviously. eqptId=" + act.getEqtSiteID());

		if (lastAttr == null || lastAttr.length() <= 0 || propMsg == null || propMsg.length() <= 0) {
			LOG.debug("isTrafficTimeDisplayModePreviously is not heavy traffic or no message.");
		}

		int lastDisplayMode = -1;
		int propDisplayMode = -1;

		try {
			lastDisplayMode = Integer.parseInt(Character.toString(lastAttr.charAt(0)));
			propDisplayMode = Integer.parseInt(Character.toString(propMsg.charAt(0)));
		} catch (Exception nfe) {
			// do nothing
			LOG.error("Error in isTrafficTimeDisplayModePreviously()::: ", nfe);
		}

		//boolean isPreviouslyTravelTimeMode = lastDisplayMode == 1 || lastDisplayMode == 3;
		boolean isPreviouslyTravelTimeMode = lastAttr.contains("Est Time to");
		boolean currentlyProposeNoneTravelTimeMode = propDisplayMode == 2;
		
		if (isPreviouslyTravelTimeMode) {
			if (currentlyProposeNoneTravelTimeMode) {
				LOG.debug("HEAVY TRAFFIC TIP REMOVED [" + act.getEqtSiteID() + "]");

				return true;
			}
		}

		return false;
	}

	private static boolean isSameCtlType (final String type1, final String type2) {
		String value1 = type1;
		String value2 = type2;

		if (EquipmentType.TIP.equals(type1)) {
			value1 = EquipmentType.TID;
		} else if (EquipmentType.TEP.equals(type1)) {
			value1 = EquipmentType.TED;
		} else if (EquipmentType.TTP.equals(type1)) {
			value1 = EquipmentType.TTD;
		} else if (EquipmentType.TSP.equals(type1)) {
			value1 = EquipmentType.TSD;
		}

		if (EquipmentType.TIP.equals(type2)) {
			value2 = EquipmentType.TID;
		} else if (EquipmentType.TEP.equals(type2)) {
			value2 = EquipmentType.TED;
		} else if (EquipmentType.TTP.equals(type2)) {
			value2 = EquipmentType.TTD;
		} else if (EquipmentType.TSP.equals(type2)) {
			value2 = EquipmentType.TSD;
		}

		return value1.equals(value2);
	}

	private static void sortIPCmdByEqptType(final Vector vtr_ToSort) {
		// sort by equipment type
		Collections.sort(vtr_ToSort, new Comparator() {
			public int compare(final Object obj1, final Object obj2) {
				Action act1 = (Action) obj1;
				Action act2 = (Action) obj2;

				int value1 = 0;
				int value2 = 0;

				if (EquipmentType.TIP.equals(act1.getEqtCtrlType())) {
					value1 = 8;
				} else if (EquipmentType.TID.equals(act1.getEqtCtrlType())) {
					value1 = 8;
				} else if (EquipmentType.TMD.equals(act1.getEqtCtrlType())) {
					value1 = 7;
				} else if (EquipmentType.TEP.equals(act1.getEqtCtrlType())) {
					value1 = 6;
				} else if (EquipmentType.TED.equals(act1.getEqtCtrlType())) {
					value1 = 6;
				} else if (EquipmentType.TTP.equals(act1.getEqtCtrlType())) {
					value1 = 4;
				} else if (EquipmentType.TTD.equals(act1.getEqtCtrlType())) {
					value1 = 4;
				} else if (EquipmentType.TSP.equals(act1.getEqtCtrlType())) {
					value1 = 2;
				} else if (EquipmentType.TSD.equals(act1.getEqtCtrlType())) {
					value1 = 2;
				}

				if (EquipmentType.TIP.equals(act2.getEqtCtrlType())) {
					value2 = 8;
				} else if (EquipmentType.TID.equals(act2.getEqtCtrlType())) {
					value2 = 8;
				} else if (EquipmentType.TMD.equals(act1.getEqtCtrlType())) {
					value1 = 7;
				} else if (EquipmentType.TEP.equals(act2.getEqtCtrlType())) {
					value2 = 6;
				} else if (EquipmentType.TED.equals(act2.getEqtCtrlType())) {
					value2 = 6;
				} else if (EquipmentType.TTP.equals(act2.getEqtCtrlType())) {
					value2 = 4;
				} else if (EquipmentType.TTD.equals(act2.getEqtCtrlType())) {
					value2 = 4;
				} else if (EquipmentType.TSP.equals(act2.getEqtCtrlType())) {
					value2 = 2;
				} else if (EquipmentType.TSD.equals(act2.getEqtCtrlType())) {
					value2 = 2;
				}

				return value2 - value1;
			}
		});
	}

	/**
	 * Equipment list in IW should be arranged with order by equipment type: TIP, TID, TEP, TED, TTP, TTD
	 * for the same equipment type, equipment ID should be shown in descending order
	 * 
	 * @param vtr_ToSort
	 *            - vector to sort
	 */
	private static void sortIPCmdByEqptTypeAndID(final Vector vtr_ToSort) {
		LOG.debug("Sorting the order of IP commands based on equipment type and ID");

		int startIndex = -1;
		int endIndex = 0;

		// sort by equipment type, as to only sort the equipment type for EMAS
		sortIPCmdByEqptType(vtr_ToSort);

		// get index for EMAS equipment only
		for (int j = 0; j < vtr_ToSort.size(); j++) {
			Action act = (Action) vtr_ToSort.elementAt(j);

			String sysID = act.getSysID().trim();
			if ("EM".equals(sysID)) {
				if (startIndex < 0) {
					startIndex = j;
				}
				endIndex = j;
			}

			if (!sysID.equals("EM")) {
				continue;
			}
		}

		if (startIndex < 0) {
			startIndex = 0;
		}

		if (endIndex + 1 <= vtr_ToSort.size()) {
			// sort by equipment id
			Collections.sort(vtr_ToSort.subList(startIndex, endIndex + 1), new Comparator() {
				public int compare(final Object obj1, final Object obj2) {
					Action act1 = (Action) obj1;
					Action act2 = (Action) obj2;

					String eqptId1 = "";
					String eqpType1 = act1.getEqtCtrlType().trim();
					String eqtSiteID1 = act1.getEqtSiteID().trim();
					try {
						if (EquipmentType.TIP.equals(eqpType1) || EquipmentType.TEP.equals(eqpType1)
								|| EquipmentType.TTP.equals(eqpType1) || EquipmentType.TSP.equals(eqpType1)) {
							eqptId1 = eqtSiteID1.substring(eqtSiteID1.indexOf("_") + 1);
						} else {
							// need to add 1, because aattd_vXXXX
							eqptId1 = eqtSiteID1.substring(eqtSiteID1.indexOf("_") + 2);
						}
					} catch (IndexOutOfBoundsException iobe) {
						LOG.warn("Error on sortIPCmdByEqptTypeAndID() upon retrieving the index");
					}

					String eqptId2 = "";
					String eqpType2 = act2.getEqtCtrlType().trim();
					String eqtSiteID2 = act2.getEqtSiteID().trim();
					try {
						if (EquipmentType.TIP.equals(eqpType2) || EquipmentType.TEP.equals(eqpType2)
								|| EquipmentType.TTP.equals(eqpType2) || EquipmentType.TSP.equals(eqpType2)) {
							eqptId2 = eqtSiteID2.substring(eqtSiteID2.indexOf("_") + 1);
						} else {
							// need to add 1, because aattd_vXXXX
							eqptId2 = eqtSiteID2.substring(eqtSiteID2.indexOf("_") + 2);
						}
					} catch (IndexOutOfBoundsException iobe) {
						LOG.warn("Error on sortIPCmdByEqptTypeAndID() upon retrieving the index");
					}

					int value = 0;

					try {
						value = new Long(eqptId2).compareTo(new Long(eqptId1));
					} catch (Exception e) {
					}

					return value;
				}
			});
		}

		// sort again by equipment type
		sortIPCmdByEqptType(vtr_ToSort);

		vtr_ToSort.trimToSize();
	}

	private static void sortIPCmdByDelay(final Vector vtr_ToSort) {
		LOG.debug("Sorting the order of IP commands based on delay");
		Collections.sort(vtr_ToSort, new Comparator() {

			public int compare(final Object obj1, final Object obj2) {
				Action act1 = (Action) obj1;
				Action act2 = (Action) obj2;
				value = act1.getDelay() - act2.getDelay();
				return value;
			}

			int value;
			{
				value = 0;
			}
		});
		vtr_ToSort.trimToSize();
	}

	private static void insertDelayCmdIntoIP(final Vector actionsToSort) {
		LOG.debug("Inserting delay Cmd for different blocks of IP Cmds");

		int delayNext = 0;
		int delay = 0;
		String ctrType = "";
		int delayDiff = 0;
		Vector itActions = new Vector();
		Vector lusActions = new Vector();
		Vector tedActions = new Vector();
		Vector tmdActions = new Vector();
		Vector tidActions = new Vector();
		Vector tsdActions = new Vector();
		Vector ttdActions = new Vector();
		Vector glideActions = new Vector();

		// ST 08/07/2010: for EA
		Vector avmsActions = new Vector();
		Vector actionsCopy = (Vector) actionsToSort.clone();

		// YL 24/11/2011: for EAC affects WVT
		Vector FmsActions = new Vector();
		try {
			actionsToSort.clear();
			for (int i = 0; i < actionsCopy.size(); i++) {
				Action act = (Action) actionsCopy.elementAt(i);
				delay = act.getDelay();
				ctrType = act.getEqtCtrlType();

				if (i < actionsCopy.size() - 1) {
					Action nxtact = (Action) actionsCopy.elementAt(i + 1);
					delayNext = nxtact.getDelay();
				}

				if (ctrType.equals("FAX") || ctrType.equals("PAGE") || ctrType.equals("PHONE")) {
					itActions.add(act);
				} else if (ctrType.equals("LUS")) {
					lusActions.add(act);
				} else if (ctrType.equals("TED")) {
					tedActions.add(act);
				} else if (!TEMPpty.disabledExistingVMS && ctrType.equals("TMD")) {
					tmdActions.add(act);
				} else if (!TEMPpty.disabledExistingVMS && ctrType.equals("TID")
						|| EquipmentType.TIP.equalsIgnoreCase(ctrType)) {
					tidActions.add(act);
				} else if (!TEMPpty.disabledExistingVMS && ctrType.equals("TSD")
						|| EquipmentType.TSP.equalsIgnoreCase(ctrType)) {
					tsdActions.add(act);
				} else if (!TEMPpty.disabledExistingVMS && ctrType.equals("TTD")
						|| EquipmentType.TTP.equalsIgnoreCase(ctrType)) {
					ttdActions.add(act);
				} // ST 08/07/2010: for EA
				else if (ctrType.equals("RVMS") || ctrType.equals("CVMS")) {
					avmsActions.add(act);
				}

				// YL 27/11/2011: for EAC affects WVT
				// else if (ctrType.equals("EVMS") || ctrType.equals("AVMS")) {
				//
				// LOG.trace("yl2222_ctrlType= " + act.getEqtSiteID());
				// FmsActions.add(act);
				// }
				else {
					glideActions.add(act);
				}
				if (delay == delayNext && i != actionsCopy.size() - 1) {
					continue;
				}
				actionsToSort.addAll(itActions);
				actionsToSort.addAll(lusActions);
				actionsToSort.addAll(tedActions);
				actionsToSort.addAll(tmdActions);
				actionsToSort.addAll(tidActions);
				actionsToSort.addAll(ttdActions);
				actionsToSort.addAll(tsdActions);
				actionsToSort.addAll(glideActions);

				// ST 08/07/2010: for EA
				actionsToSort.addAll(avmsActions);

				// YL 24/11/2011: for EAC affects WVT
				// actionsToSort.addAll(FmsActions);
				// LOG.trace("yl2222_fmsAction= " + FmsActions.toString());

				itActions.clear();
				lusActions.clear();
				tedActions.clear();
				tmdActions.clear();
				tidActions.clear();
				ttdActions.clear();
				tsdActions.clear();

				// for EA
				avmsActions.clear();

				// YL 24/11/2011: for EAC affects WVT

				FmsActions.clear();

				if (i != actionsCopy.size() - 1) {
					delayDiff = delayNext - delay;

					DelayCmd delayAction = new DelayCmd(delayDiff);
					actionsToSort.addElement(delayAction);
				}
			}
			actionsToSort.trimToSize();
		} catch (TEMException temEx) {
			LOG.error("Error in insertDelayCmdIntoIP() " + temEx.getMessage(), temEx);
		}
	}

	private static void sortIPCmdByLUS(final Vector actionsToSort) {
		LOG.debug("Sorting the order of IP commands based on LUS");
		String ctrType = "";
		String sysID = "";
		int startIndex = -1;
		int endIndex = -1;

		for (int j = 0; j < actionsToSort.size(); j++) {
			Action act = (Action) actionsToSort.elementAt(j);
			ctrType = act.getEqtCtrlType().trim();
			sysID = act.getSysID().trim();
			if (!sysID.equals("DL") && ctrType.equals("LUS")) {
				if (startIndex < 0) {
					startIndex = j;
				}
				endIndex = j;
			}

			// YL - Chage || to && since previous || got null pointer error
			if ((sysID.equals("DL") && j == actionsToSort.size() - 1) && startIndex < endIndex) {
				Collections.sort(actionsToSort.subList(startIndex, endIndex + 1), new Comparator() {

					public int compare(final Object obj1, final Object obj2) {
						LUSSign act1 = (LUSSign) obj1;
						LUSSign act2 = (LUSSign) obj2;
						eqtID1 = act1.getEqtSiteID().trim();
						eqtID2 = act2.getEqtSiteID().trim();
						picCode1 = act1.getPicCode();
						picCode2 = act2.getPicCode();
						laneNum1 = Integer.parseInt(eqtID1.substring(eqtID1.length() - 1));
						laneNum2 = Integer.parseInt(eqtID2.substring(eqtID2.length() - 1));
						eqt1Info = TEMEngine.DATA_CONFIG.getEMASEqtInfo(eqtID1);
						// eqt1Info = new Vector();
						eqt2Info = TEMEngine.DATA_CONFIG.getEMASEqtInfo(eqtID2);
						// eqt2Info = new Vector();
						tkRdDirKm1 = new StringTokenizer((String) eqt1Info.firstElement(), "|");
						tkRdDirKm2 = new StringTokenizer((String) eqt2Info.firstElement(), "|");
						tkRdDirKm1.nextToken();
						tkRdDirKm2.nextToken();
						tkRdDirKm1.nextToken();
						tkRdDirKm2.nextToken();
						dir1 = Integer.parseInt(tkRdDirKm1.nextToken());
						dir2 = Integer.parseInt(tkRdDirKm2.nextToken());
						strKm1 = tkRdDirKm1.nextToken();
						strKm2 = tkRdDirKm2.nextToken();
						if (strKm1 == null) {
							eqtKm1 = -1F;
						} else {
							eqtKm1 = Float.parseFloat(strKm1);
						}
						if (strKm2 == null) {
							eqtKm2 = -1F;
						} else {
							eqtKm2 = Float.parseFloat(strKm2);
						}
						if (picCode1 != picCode2) {
							if (picCode1 == 0) {
								value = biggerPicCode;
							} else if (picCode1 == 1) {
								value = smallerPicCode;
							} else if (picCode1 == 2 && picCode2 == 0) {
								value = smallerPicCode;
							} else if (picCode1 == 2 && picCode2 == 1) {
								value = biggerPicCode;
							}
						} else if (laneNum1 != laneNum2) {
							if (laneNum1 < laneNum2) {
								value = smallerLane;
							} else if (laneNum1 > laneNum2) {
								value = biggerLane;
							}
						} else {
							if (dir1 != dir2) {
								LOG.error("Error in sorting: LUS having different dir within same zone & lane, "
										+ ". Please check eqtp config.");
							} else if (dir1 == 2) {
								smallerKm = -1;
								biggerKm = 1;
							} else if (dir1 == 1) {
								smallerKm = 1;
								biggerKm = -1;
							}
							if (eqtKm1 < eqtKm2) {
								value = smallerKm;
							} else if (eqtKm1 > eqtKm2) {
								value = biggerKm;
							} else if (eqtKm1 == eqtKm2) {
								value = 0;
							}
						}
						return value;
					}

					private String eqtID1;
					private String eqtID2;
					private Vector eqt1Info;
					private Vector eqt2Info;
					private String strKm1;
					private String strKm2;
					private StringTokenizer tkRdDirKm1;
					private StringTokenizer tkRdDirKm2;
					private int laneNum1;
					private int laneNum2;
					private float eqtKm1;
					private float eqtKm2;
					private int dir1;
					private int dir2;
					private int picCode1;
					private int picCode2;
					private int value;
					private int smallerPicCode;
					private int biggerPicCode;
					private int smallerLane;
					private int biggerLane;
					private int smallerKm;
					private int biggerKm;

					{
						value = 0;
						smallerPicCode = -1;
						biggerPicCode = 1;
						smallerLane = -1;
						biggerLane = 1;
						smallerKm = 0;
						biggerKm = 0;
					}
				});

				// end of YL
				startIndex = -1;
				endIndex = -1;
			}
		}
		actionsToSort.trimToSize();
	}

	private static void sortIPCmdByAvmsZoneType(final Vector actionsToSort) {
		LOG.debug("Sorting the order of IP commands based on AVMS Zone Type");
		String sysID = "";
		int startIndex = -1;
		int endIndex = -1;
		for (int j = 0; j < actionsToSort.size(); j++) {
			Action act = (Action) actionsToSort.elementAt(j);
			sysID = act.getSysID().trim();

			if (sysID.equals("EA")) {
				if (startIndex < 0) {
					startIndex = j;
				}
				endIndex = j;
			}

			if ((sysID.equals("EA") && (j == actionsToSort.size() - 1)) && (startIndex < endIndex)) {

				Collections.sort(actionsToSort.subList(startIndex, endIndex + 1), new Comparator() {

					public int compare(final Object obj1, final Object obj2) {
						AVMSSign act1 = (AVMSSign) obj1;
						AVMSSign act2 = (AVMSSign) obj2;
						zoneTypeCode1 = act1.getZoneTypeCode();
						zoneTypeCode2 = act2.getZoneTypeCode();
						dir1 = act1.getDir();
						dir2 = act2.getDir();

						eqtKm1 = act1.getKmMark();
						eqtKm2 = act2.getKmMark();

						// LOG.trace("vms_dir1= " + dir1);
						// LOG.trace("vms_dir2= " + dir2);

						if (zoneTypeCode1 < zoneTypeCode2) {
							value = smallerZoneTypeCode;
						} else if (zoneTypeCode1 > zoneTypeCode2) {
							value = biggerZoneTypeCode;
						} else if (zoneTypeCode1 == zoneTypeCode2) {
							if ((dir1 != dir2) && (zoneTypeCode1 != 1 && zoneTypeCode1 != 2 && zoneTypeCode1 != 3)) {
								value = 0;
							} else if (dir1 == 2) {
								smallerKm = -1;
								biggerKm = 1;
							} else if (dir1 == 1) {
								smallerKm = 1;
								biggerKm = -1;
							}
							if (eqtKm1 < eqtKm2) {
								// LOG.trace("eqtKm1 < eqtKm2: smallerKm= " + smallerKm);
								// LOG.trace("eqtKm1 < eqtKm2: biggerKm= " + biggerKm);
								value = smallerKm;
							} else if (eqtKm1 > eqtKm2) {
								// LOG.trace("eqtKm1 > eqtKm2: smallerKm= " + smallerKm);
								// LOG.trace("eqtKm1 > eqtKm2: biggerKm= " + biggerKm);
								value = biggerKm;
							} else if (eqtKm1 == eqtKm2) {
								value = 0;
							}
						}
						// LOG.trace("zoneTypeCode1= " + zoneTypeCode1);
						// LOG.trace("zoneTypeCode2= " + zoneTypeCode2);
						// LOG.trace("eqtKm1= " + eqtKm1);
						// LOG.trace("eqtKm2= " + eqtKm2);
						// LOG.trace("vms1_id= " + act1.getEqtSiteID());
						// LOG.trace("vms2_id= " + act2.getEqtSiteID());

						return value;
					}

					private int zoneTypeCode1;
					private int zoneTypeCode2;

					private int value;
					private int smallerZoneTypeCode;
					private int biggerZoneTypeCode;

					private float eqtKm1;
					private float eqtKm2;
					private int dir1;
					private int dir2;

					private int smallerKm;
					private int biggerKm;

					{
						value = 0;
						smallerZoneTypeCode = -1;
						biggerZoneTypeCode = 1;
						smallerKm = 0;
						biggerKm = 0;
					}
				});

				// end of YL
				startIndex = -1;
				endIndex = -1;
			}
		}
		actionsToSort.trimToSize();
	}

	private static void sortIPCmdByEwayEqtKm(final Vector vtrToSort, String mainEway, final int mainDir) {
		LOG.debug("Sorting the order of IP commands based on EMAS eqt location");

		sortIPCmdByEqptType(vtrToSort);

		String ctrType = "";
		String sysID = "";
		String eqtID = "";
		String nxtCtrType = "";
		int startIndex = -1;
		int endIndex = -1;
		if (mainEway.equals(ExpresswayName.TUN)) {
			mainEway = ExpresswayName.CTE;
		}

		final String main_eway = mainEway;
		final int main_dir = mainDir;
		final Vector vEqtRd = new Vector();

		// System.out.println("========full list");
		// for (int i = 0; i < vtrToSort.size(); i++){
		// Action item = (Action) vtrToSort.elementAt(i);
		// System.out.println(item.getEqtSiteID());
		// }

		for (int j = 0; j < vtrToSort.size(); j++) {
			Action act = (Action) vtrToSort.elementAt(j);
			ctrType = act.getEqtCtrlType().trim();
			sysID = act.getSysID().trim();

			if (j < vtrToSort.size() - 1) {
				Action nxtact = (Action) vtrToSort.elementAt(j + 1);
				nxtCtrType = nxtact.getEqtCtrlType().trim();
			} else {
				nxtCtrType = "";
			}

			// YL
			if (!sysID.equals("DL") && !ctrType.equals("LUS") && (sysID.equals("EM") || sysID.equals("EMAS"))) {
				if (startIndex < 0) {
					startIndex = j;
					vEqtRd.add(0, main_eway);
				}
				endIndex = j;
				eqtID = act.getEqtSiteID().trim();
				Vector v_EqtInfo = DATA_CONFIG.getEMASEqtInfo(eqtID);
				for (int m = 0; m < v_EqtInfo.size(); m++) {
					StringTokenizer temp_tk = new StringTokenizer((String) v_EqtInfo.elementAt(m), "|");
					temp_tk.nextToken();
					String temp_rd = temp_tk.nextToken();
					if (!vEqtRd.contains(temp_rd)) {
						vEqtRd.add(temp_rd);
					}
				}
			}

			if (!sysID.equals("DL") && j != vtrToSort.size() - 1 && isSameCtlType(ctrType, nxtCtrType)) {
				continue;
			}

			if (startIndex < endIndex) {
				List subList = vtrToSort.subList(startIndex, endIndex + 1);
				// System.out.println("========sorted list");
				// for (int i = 0; i < subList.size(); i++){
				// Action item = (Action) subList.get(i);
				// System.out.println(item.getEqtSiteID());
				// }

				sortListByEwayEqtKm(main_eway, main_dir, vEqtRd, subList);
			}

			startIndex = -1;
			endIndex = -1;
			vEqtRd.clear();
		}

		vtrToSort.trimToSize();
	}

	private static void sortListByEwayEqtKm(final String main_eway, final int main_dir, final Vector vEqtRd,
			List subList) {
		Collections.sort(subList, new Comparator() {

			public int compare(final Object obj1, final Object obj2) {
				Action act1 = (Action) obj1;
				Action act2 = (Action) obj2;
				eqtID1 = act1.getEqtSiteID().trim();
				eqtID2 = act2.getEqtSiteID().trim();
				eqt1Info = TEMEngine.DATA_CONFIG.getEMASEqtInfo(eqtID1);
				eqt2Info = TEMEngine.DATA_CONFIG.getEMASEqtInfo(eqtID2);
				int pos1 = 0;

				label0: do {
					label1: {
						if (pos1 >= eqt1Info.size()) {
							break label0;
						}

						tkRdDirKm1 = new StringTokenizer((String) eqt1Info.elementAt(pos1), "|");
						eqtType1 = tkRdDirKm1.nextToken();
						strRd1 = tkRdDirKm1.nextToken();

						if (strRd1.equals(ExpresswayName.TUN)) {
							// DataConfig dtConf1 = TEMEngine.dataConfig;
							strRd1 = ExpresswayName.CTE;
						}
						intDir1 = Integer.parseInt(tkRdDirKm1.nextToken());
						strKm1 = tkRdDirKm1.nextToken();
						// DataConfig dtConf2 = TEMEngine.dataConfig;

						if (!EquipmentType.TTP.equalsIgnoreCase(eqtType1) && !TEMPpty.disabledExistingVMS
								&& !EquipmentType.TTD.equalsIgnoreCase(eqtType1)) {
							// DataConfig dtConf3 = TEMEngine.dataConfig;
							break label1;
						}

						if(tkRdDirKm1.hasMoreTokens())
						tkRdDirKm1.nextToken();
						
						if(tkRdDirKm1.hasMoreTokens())
						{
						strRd1 = tkRdDirKm1.nextToken();
						}
						else
						{
							strRd1 = "";
						}
						// DataConfig _tmp4 = TEMEngine.dataConfig;
						if (strRd1.equals(ExpresswayName.TUN)) {
							// DataConfig _tmp5 = TEMEngine.dataConfig;
							strRd1 = ExpresswayName.CTE;
						}
					}

					if (strRd1.equals(main_eway) && intDir1 == main_dir) {
						break;
					}
					pos1++;
				} while (true);

				int pos2 = 0;

				label2: do {
					label3: {
						if (pos2 >= eqt2Info.size()) {
							break label2;
						}

						tkRdDirKm2 = new StringTokenizer((String) eqt2Info.elementAt(pos2), "|");
						eqtType2 = tkRdDirKm2.nextToken();
						strRd2 = tkRdDirKm2.nextToken();
						// DataConfig _tmp6 = TEMEngine.dataConfig;
						if (strRd2.equals(ExpresswayName.TUN)) {
							// DataConfig _tmp7 = TEMEngine.dataConfig;
							strRd2 = ExpresswayName.CTE;
						}
						intDir2 = Integer.parseInt(tkRdDirKm2.nextToken());
						strKm2 = tkRdDirKm2.nextToken();
						// DataConfig _tmp8 = TEMEngine.dataConfig;

						if (!EquipmentType.TTP.equalsIgnoreCase(eqtType2) && !TEMPpty.disabledExistingVMS
								&& !EquipmentType.TTD.equalsIgnoreCase(eqtType2)) {
							// DataConfig _tmp9 = TEMEngine.dataConfig;
							if (!EquipmentType.TTP.equalsIgnoreCase(eqtType1) && !TEMPpty.disabledExistingVMS
									&& !EquipmentType.TTD.equalsIgnoreCase(eqtType1)) {
								break label3;
							}
						}
						tkRdDirKm2.nextToken();
						strRd2 = tkRdDirKm2.nextToken();
						// DataConfig _tmp10 = TEMEngine.dataConfig;
						if (strRd2.equals(ExpresswayName.TUN)) {
							// DataConfig _tmp11 = TEMEngine.dataConfig;
							strRd2 = ExpresswayName.CTE;
						}
					}

					if (strRd2.equals(main_eway) && intDir2 == main_dir) {
						break;
					}

					pos2++;
				} while (true);

				if (strKm1 != null) {
					eqtKm1 = Float.parseFloat(strKm1);
				} else {
					eqtKm1 = 0.0F;
				}

				if (strKm2 != null) {
					eqtKm2 = Float.parseFloat(strKm2);
				} else {
					eqtKm2 = 0.0F;
				}

				int index1 = vEqtRd.indexOf(strRd1);
				int index2 = vEqtRd.indexOf(strRd2);
				int detDir = 0;

				if (index1 <= index2) {
					if (intDir1 == intDir2) {
						detDir = intDir1;
					} else {
						detDir = 2;
					}
				} else if (index1 > index2) {
					detDir = intDir2;
				}

				if (detDir == 2) {
					smallerKm = -1;
					biggerKm = 1;
					eqtKm1 = eqtKm1 + (100 * index1);
					eqtKm2 = eqtKm2 + (100 * index2);
				} else if (detDir == 1) {
					smallerKm = 1;
					biggerKm = -1;
					eqtKm1 = eqtKm1 - (100 * index1);
					eqtKm2 = eqtKm2 - (100 * index2);
				}

				if (eqtKm1 < eqtKm2) {
					value = smallerKm;
				} else if (eqtKm1 > eqtKm2) {
					value = biggerKm;
				} else if (eqtKm1 == eqtKm2) {
					value = 0;
				}

				return value;
			}

			String eqtID1;
			String eqtID2;
			Vector eqt1Info;
			Vector eqt2Info;
			StringTokenizer tkRdDirKm1;
			StringTokenizer tkRdDirKm2;
			String eqtType1;
			String eqtType2;
			String strKm1;
			String strKm2;
			String strRd1;
			String strRd2;
			int intDir1;
			int intDir2;
			float eqtKm1;
			float eqtKm2;
			int value;
			int smallerKm;
			int biggerKm;

			{
				value = 0;
				smallerKm = 0;
				biggerKm = 0;
			}
		});
	}

	private static void sortIPCmdByGLIDE(final Vector vtrToSort) {
		LOG.debug("Sorting the order of IP commands based on GLIDE site ID & eqt ctrl type");

		String sysID = "";

		int startIndex = -1;
		int endIndex = -1;
		final Vector vCtrType = new Vector();
		LPLock lpLock = new LPLock("0");
		vCtrType.add(lpLock.getEqtCtrlType());
		CLLock clLock = new CLLock("0");
		vCtrType.add(clLock.getEqtCtrlType());
		SPLock spLock = new SPLock("0");
		vCtrType.add(spLock.getEqtCtrlType());
		ActiveSPLock aps = new ActiveSPLock("0");
		vCtrType.add(aps.getEqtCtrlType());
		for (int j = 0; j < vtrToSort.size(); j++) {
			Action act = (Action) vtrToSort.elementAt(j);

			sysID = act.getSysID().trim();
			if (sysID.equals("GL")) {
				if (startIndex < 0) {
					startIndex = j;
				}
				endIndex = j;
			}
			if (!sysID.equals("DL") && j != vtrToSort.size() - 1) {
				continue;
			}
			if (startIndex < endIndex) {
				Collections.sort(vtrToSort.subList(startIndex, endIndex + 1), new Comparator() {

					public int compare(Object obj1, Object obj2) {
						Action act1 = (Action) obj1;
						Action act2 = (Action) obj2;
						strEqtID1 = act1.getEqtSiteID().trim();
						strEqtID2 = act2.getEqtSiteID().trim();
						eqtID1 = Integer.parseInt(strEqtID1);
						eqtID2 = Integer.parseInt(strEqtID2);
						ctrType1 = act1.getEqtCtrlType().trim();
						ctrType2 = act2.getEqtCtrlType().trim();
						if (eqtID1 != eqtID2) {
							if (eqtID1 < eqtID2)
								value = smallerSiteId;
							else if (eqtID1 > eqtID2)
								value = biggerSiteId;
						} else {
							int index_1 = vCtrType.indexOf(ctrType1);
							int index_2 = vCtrType.indexOf(ctrType2);
							value = index_1 - index_2;
						}
						return value;
					}

					String strEqtID1;
					String strEqtID2;
					int eqtID1;
					int eqtID2;
					String ctrType1;
					String ctrType2;
					int value;
					int smallerSiteId;
					int biggerSiteId;

					{
						value = 0;
						smallerSiteId = -1;
						biggerSiteId = 1;
					}
				});
			}
			startIndex = -1;
			endIndex = -1;
		}

		vtrToSort.trimToSize();
	}

	public static TEMPlan getIPFromLiveTable(final int IRID) {
		TEMPlan temPlan = null;
		String key = String.valueOf(IRID);

		synchronized (liveIPTable) {
			if (liveIPTable.containsKey(key)) {
				temPlan = (TEMPlan) liveIPTable.get(key);
				LOG.trace(new StringBuffer("Got successffully TEMPlan from IP LiveTable for IRID[").append(IRID)
						.append("] IP=").append(temPlan.getIPID()));
			} else {
				LOG.trace(new StringBuffer("TEMPlan for IRID[").append(IRID).append("] not existing in liveIPTable."));
			}

		}
		return temPlan;
	}

	private void initLiveIRIPBufferFromDB(final DBConnect dbconnectLive) throws SQLException {
		String queryIRCriteria = "";
		String queryIPCriteria = "";
		String queryIRList = "";
		Vector vtrLiveIR = new Vector();
		Vector vtrLiveIP = new Vector();
		Vector vtrActIP = new Vector();
		try {
			LOG.debug("Initialize Live IRIP Buffer From DB");
			queryIRCriteria = String.valueOf(new StringBuffer("TYPE IN(").append(TEMPpty.handleIrEventTypes)
					.append(",").append(TEMPpty.handleIrNonEventTypes).append(") AND "));
			queryIRCriteria = queryIRCriteria + "(VERI_STATE IN(1,3) OR ";
			queryIRCriteria = queryIRCriteria
					+ String.valueOf(new StringBuffer("(VERI_STATE=4 AND TEM_AP_STATUS IN(").append(statusInProg)
							.append(",").append(statusTimeOut).append(")))"));
			vtrLiveIR = loadEventsFromDatabase(queryIRCriteria, 1);
			queryIRList = "IR_ID IN(";
			for (int i = 0; i < vtrLiveIR.size(); i++) {
				TEMEvent TEMEvent = (TEMEvent) vtrLiveIR.elementAt(i);
				loadLiveIRTypeDetailFromDatabase(dbconnectLive, TEMEvent);
				addIRToLiveTable(TEMEvent);
				queryIRList = queryIRList + TEMEvent.getIrId() + ", ";
				if (TEMEvent.getLinkIRID() > 0) {
					addIRToLinkTable(TEMEvent.getLinkIRID(), TEMEvent.getIrId());
				}

				// ST: added for junction IR
				if (TEMEvent.getDisplayLinkIrId() > 0) {
					addIRToDisplayLinkTable(TEMEvent.getDisplayLinkIrId(), TEMEvent.getIrId());
				}
			}

			queryIRList = queryIRList.substring(0, queryIRList.length() - 2) + ") AND ";
			if (vtrLiveIR.size() > 0) {
				//queryIPCriteria = queryIRList;

				/*queryIPCriteria = String
						.valueOf(new StringBuffer(queryIRList)
								.append("GEN_DATE=(SELECT MAX(GEN_DATE) FROM DBO.HIST_TEM_PLAN maintbl2 WHERE maintbl2.IP_ID>0 AND maintbl.IR_ID=maintbl2.IR_ID)"));*/
				// Query rewritten by Su, as sub query return more than one row error
				queryIPCriteria = ", (SELECT IR_ID, MAX(GEN_DATE) GENDATE  FROM DBO.HIST_TEM_PLAN MAINTBL2  WHERE " 
								+queryIRList+" MAINTBL2.IP_ID>0  GROUP BY IR_ID   )MAINTBL3 WHERE MAINTBL."+queryIRList
								+" MAINTBL.IR_ID = MAINTBL3.IR_ID AND MAINTBL.GEN_DATE = MAINTBL3.GENDATE";
				vtrLiveIP = loadTEMPlanFromDatabase(queryIPCriteria, 4);
				for (int i = 0; i < vtrLiveIP.size(); i++) {
					TEMPlan TEMPlan = (TEMPlan) vtrLiveIP.elementAt(i);
					addIPToLiveTable(TEMPlan);
				}

				/*queryIPCriteria = queryIRList
						+ "IP_ID=(SELECT IP_ID FROM DBO.HIST_ACTIVATED_IP WHERE ACTIVATED_DATE=(SELECT MAX(ACTIVATED_DATE) FROM DBO.HIST_ACTIVATED_IP maintbl2 WHERE maintbl2.IP_ID>0 AND maintbl.IR_ID=maintbl2.IR_ID))  ORDER BY ACTIVATED_DATE ASC";*/
				// Query rewritten by Su, as sub query return more than one row error
				queryIPCriteria = " ,(SELECT IR_ID, MAX(ACTIVATED_DATE) ACTIVATEDDATE  FROM DBO.HIST_ACTIVATED_IP MAINTBL2  WHERE "
								+queryIRList+" MAINTBL2.IP_ID>0  GROUP BY IR_ID   )MAINTBL3 WHERE MAINTBL."+queryIRList
								+" MAINTBL.IR_ID = MAINTBL3.IR_ID AND MAINTBL.ACTIVATED_DATE = MAINTBL3.ACTIVATEDDATE";

				vtrActIP = loadTEMPlanFromDatabase(queryIPCriteria, 5);
				for (int i = 0; i < vtrActIP.size(); i++) {
					TEMPlan actIP = (TEMPlan) vtrActIP.elementAt(i);
					TEMEvent TEMEvent = getIRFromLiveTable(actIP.getIRID());
					TEMPlan prevActIP = getActivatedIPFromLiveTable(actIP.getIRID());
					Vector vtrLiveSubIRRemain = new Vector();
					int relStatus = detIRRelationAndStatus(TEMEvent, vtrLiveSubIRRemain);
					boolean isFirstImplementation = false;
					if (prevActIP == null) {
						isFirstImplementation = true;
					}
					updateBufferForActivatedIP(prevActIP, actIP, TEMEvent, isFirstImplementation, relStatus,
							vtrLiveSubIRRemain);
				}

			}
			LOG.debug(new StringBuffer("Initialize Live IRIP Buffer From DB: NumLiveIR=").append(liveIRTable.size())
					.append(", NumLiveIP=").append(liveIPTable.size()).append(", NumActIP=")
					.append(activatedIPTable.size()));
		} catch (Exception e) {

			LOG.error("Error in initLiveIRIPBufferFromDatabase(). " + e.getMessage(), e);
		}
	}

	private static int loadDangerTypeFromDatabase(TEMEvent temEvent) {
		LOG.debug("loadDangerTypeFromDatabase start. IrId=" + temEvent.getIrId() + " Type=" + temEvent.getType());
		DBConnect dbconnectLive = null;
		int dangerType = 2;
		try {
			dbconnectLive = establishLiveConnection();
			// clearAllLiveBuffer();
			OracleResultSet resultSet;
			int type;
			int irid;
			resultSet = null;
			String sqlString = null;
			type = temEvent.getType();
			irid = temEvent.getIrId();
			try {
				if (type == 0) {
					sqlString = "SELECT DANGER_TYPE FROM DBO.IR_ACC WHERE IR_ID=" + String.valueOf(irid);
					resultSet = dbconnectLive.executeQuery(sqlString);
					if (resultSet.next()) {
						dangerType = resultSet.getNUMBER(1).intValue();
					}
				}
			} catch (Exception e) {
				LOG.error("Error in loadDangerTypeFromDatabase(). " + e.getMessage());
				throw new Exception(e.getMessage());
			} finally {
				try {
					if (resultSet != null) {
						resultSet.close();
					}
				} catch (Exception e) {
					LOG.error("Error in loadLiveIRTypeDetailFromDatabase(). " + e.getMessage(), e);
				}
			}
		} catch (Exception sqle) {
			LOG.error("Unable to retrieve danger type from database:" + sqle.getMessage(), sqle);
		} finally {
			try {
				endLiveConnection(dbconnectLive);
			} catch (Exception ex) {
				LOG.error("Unable to close Live connection " + ex.getMessage(), ex);
			}
		}

		LOG.debug("loadDangerTypeFromDatabase. IrId=" + temEvent.getIrId() + " DangerType=" + dangerType);
		return dangerType;
	}

	private class PlanHandler extends Thread {

		public void stopThread() {
			LOG.debug("stopThread() called for PlanHandler of TEMEngine.");
			continueToRunPlanHandler = false;
		}

		public void run() {
			LOG.debug("Plan Handler Thread started.....");
			int tempIRID = -99;

			boolean isFirstActivation = false;
			DBConnect dbconnHist = null;
			DBConnect dbconnLive = null;
			TEMPlan curActIP = null;
			TEMPlan prevActIP = null;
			TEMEvent temEvent = null;

			try {

				Vector vtrLiveSubIRRemain = new Vector();
				while (continueToRunPlanHandler) {
					curActIP = (TEMPlan) activatedPlanQ.get();

					if (curActIP != null) {
						LOG.debug(new StringBuffer("Get ActIP, IRID=[").append(curActIP.getIRID()).append("] IPID=")
								.append(curActIP.getIPID()).append(" from ActivatedPlanQ"));

						prevActIP = getActivatedIPFromLiveTable(curActIP.getIRID());

						isFirstActivation = false;
						dbconnHist = establishHistConnection();
						dbconnLive = establishLiveConnection();
						if (prevActIP != null) {
							if (prevActIP.getIPID() >= curActIP.getIPID()) {
								isFirstActivation = false;
							} else {
								isFirstActivation = true;
							}
						} else {
							isFirstActivation = true;
						}

						temEvent = getIRFromLiveTable(curActIP.getIRID());

						vtrLiveSubIRRemain.clear();
						int relStatus = 8;
						if (temEvent != null) {
							relStatus = detIRRelationAndStatus(temEvent, vtrLiveSubIRRemain);
						}
						updateBufferForActivatedIP(prevActIP, curActIP, temEvent, isFirstActivation, relStatus,
								vtrLiveSubIRRemain);
						updateDeleteRevertedEqtFromEqtStatusBefIP(dbconnLive, curActIP, temEvent, relStatus,
								vtrLiveSubIRRemain);
						if (isFirstActivation) {
							curActIP.computeCIAndUpdateToDB(dbconnHist, dbconnLive);
						} else {
							LOG.debug(new StringBuffer("No need compute CI because not first implemention of IRID=")
									.append(curActIP.getIRID()).append(", IPID=").append(curActIP.getIPID()));
						}

						endLiveConnection(dbconnLive);
						endHistConnection(dbconnHist);

					} else if (wrongEvent.getIrId() != tempIRID && wrongEvent.getVerifyState() == 4) {
						// No Activated ActionPlan available from TEMIntf
						dbconnLive = establishLiveConnection();
						EquipmentStatus.deleteEqtStatusBefIPFromDB(dbconnLive, wrongEvent.getIrId());
						endLiveConnection(dbconnLive);
						tempIRID = wrongEvent.getIrId();
					}
					try {
						// ST : memory leak error test
						dbconnLive = null;
						dbconnHist = null;
						Thread.sleep(TEMPpty.planHandlerSleepCycle);
						// LOG.info("PLAN Handler: TEM is still working but currently sleeping for "
						// + TEMPpty.planHandlerSleepCycle + " ms");
					} catch (InterruptedException ie) {
						LOG.error("Exception in thread sleeping:" + ie.getMessage(), ie);
					}
				}
			} catch (Exception exc) {
				LOG.error("Error in PlanHandler():" + exc.getMessage(), exc);
			}
			LOG.debug("PlanHandler in TEMEngine Terminated.");
		}

		private Thread thisThread;
		private boolean continueToRunPlanHandler;

		PlanHandler() {
			continueToRunPlanHandler = true;
			if (thisThread == null) {
				thisThread = new Thread(this, "Plan Handler");
				thisThread.start();
			}
		}
	}

	private class EventHandler extends Thread {

		public void stopThread() {
			LOG.debug("stopThread() called for EventHandler of TEMEngine.");
			continueToRunEventHandler = false;
		}

		public void run() {
			LOG.debug("Event Handler Thread started...");
			TEMEvent temEvent = null;
			Vector vtr_TEMEvent1 = new Vector();
			Vector vtr_TEMEvent2 = new Vector();
			TEMPlan emptyIP = null;

			while (continueToRunEventHandler) {
				temEvent = (TEMEvent) newIRQ.get();
				try {
					if (temEvent != null) {
						LOG.debug(new StringBuffer("Get the new Event, IRID=[").append(temEvent.getIrId()).append(
								"] from NewIRQ"));
						if (environment == 1 && temEvent.getIrId() < TEMPpty.minSimIrID) {
							insertEventIntoDatabase(temEvent, 4);
						}

						vtr_TEMEvent1.clear();
						vtr_TEMEvent1 = getTEMEventVectorFromTable(temEvent);

						if (vtr_TEMEvent1.size() > 0) {
							callRuleEngine(temEvent.getIrId(), vtr_TEMEvent1);
						} else {
							LOG.debug("Vector of events to handle is empty. Send empty IP to revert");
							emptyIP = new TEMPlan(temEvent.getIrId());
							sendTEMPlan(emptyIP, 0);
						}
					}
				} catch (Exception e) {
					LOG.error("Error while handling new event:" + e.getMessage(), e);
				}

				temEvent = (TEMEvent) updatedIRQ.get();
				try {
					if (temEvent != null) {
						LOG.debug(new StringBuffer("Get the updated Event, IRID=[").append(temEvent.getIrId()).append(
								"] from UpdatedIRQ"));
						if (temEvent.getVerifyState() == 9) {
							updateBufferForFinishIR(temEvent.getIrId());
						} else {
							if (environment == 1 && temEvent.getIrId() < TEMPpty.minSimIrID) {
								updateEventIntoDatabase(temEvent, 4);
							}

							vtr_TEMEvent2.clear();
							vtr_TEMEvent2 = getTEMEventVectorFromTable(temEvent);
							if (vtr_TEMEvent2.size() > 0) {
								callRuleEngine(temEvent.getIrId(), vtr_TEMEvent2);
							} else {
								LOG.debug("Empty vector of events to handle. Send empty IP to revert");
								emptyIP = new TEMPlan(temEvent.getIrId());
								sendTEMPlan(emptyIP, 0);
							}
						}
					}
				} catch (Exception exc) {
					LOG.error("Error while handling updated event: " + exc.getMessage(), exc);
				}
				try {
					Thread.sleep(TEMPpty.evtHandlerSleepCycle);
					// LOG.info("EVENT Handler: TEM is still working but currently sleeping for "
					// + TEMPpty.evtHandlerSleepCycle + " ms");
				} catch (InterruptedException ie) {
					LOG.error("Exception in EventHandler thread while sleeping:" + ie.getMessage());
				}
			}

			LOG.debug("EventHandler in TEMEngine Terminated.");
		}

		private Thread thisThread;
		private boolean continueToRunEventHandler;

		EventHandler() {
			continueToRunEventHandler = true;
			if (thisThread == null) {
				thisThread = new Thread(this, "Event Handler");
				thisThread.start();
			}
		}
	}

	public static void updateBufferForFinishIR(final int curIrId) {
		DBConnect dbconLive = null;
		try {
			LOG.debug("Update Buffer For Finish IR");
			TEMEvent temEvent = getIRFromLiveTable(curIrId);
			if (temEvent != null) {
				int iMainIRID = temEvent.getLinkIRID();
				int veriState = temEvent.getVerifyState();
				Vector vtrLiveSubIRRemain = new Vector();
				int relStatus = detIRRelationAndStatus(temEvent, vtrLiveSubIRRemain);
				if (veriState == 4) {
					removeIRFromLiveTable(curIrId);
					removeIPFromLiveTable(curIrId);
					if (vtrLiveSubIRRemain.size() == 0) {
						if (relStatus == 4 || relStatus == 3) {
							removeMainIRFromLinkTable(iMainIRID);
						} else {
							removeMainIRFromLinkTable(curIrId);
						}
					}

					// ST: added for junction IR
					if (displayLinkIRTable.containsKey(String.valueOf(curIrId))) {
						// remove all subIRs from Live table
						Vector vtrSubIR = (Vector) displayLinkIRTable.get(String.valueOf(curIrId));
						String irId = "";
						int irIdInt = -1;
						for (int i = 0; i < vtrSubIR.size(); i++) {
							irId = (String) vtrSubIR.get(i);
							irIdInt = Integer.parseInt(irId);
							removeIRFromLiveTable(irIdInt);
							removeIPFromLiveTable(irIdInt);
						}
						removeMainIRFromDisplayLinkTable(curIrId);
					}

					dbconLive = establishLiveConnection();
					EquipmentStatus.deleteEqtStatusBefIPFromDB(dbconLive, curIrId);
					removeIRRunState(curIrId);
				}
			} else {
				LOG.debug(new StringBuffer("Could not update liveIRTable for related IRs of IRID=").append(curIrId)
						.append(". IR does not exist in buffer."));
				removeIRFromLiveTable(curIrId);
			}
			LOG.debug("End updateBufferForFinishIR()");
		} catch (Exception exc) {
			LOG.error("Error in updateBufferForFinishIR(): " + exc.getMessage(), exc);
		} finally {
			try {
				endLiveConnection(dbconLive);
			} catch (Exception exception) {

				LOG.error("Error in updateBufferForFinishIR(): " + exception.getMessage(), exception);
			}
		}

	}

	public static void callRuleEngine(final int irId, final Vector vtrTEMEvent1) {
		try {
			LOG.debug(new StringBuffer("Call Rule Engine for IR [").append(irId).append(
					"] will be handled by RuleEngine"));
			terminatePreviousRuleEngine(irId);
			RuleEngine ruleEngine = new RuleEngine(vtrTEMEvent1, irId);
			addRuleEngineToLiveTable(irId, ruleEngine);
			ruleEngine.generatePlan();
		} catch (Exception exc) {

			LOG.error("Call Rule Engine() for IR=[" + irId + "], terminate & remove engine: " + exc.getMessage(), exc);
			terminatePreviousRuleEngine(irId);
		}
	}

	public static boolean checkIntKPEPlan(final TEMEventDetail subIr, final TEMEventDetail mainIr) {
		String subRoadName = subIr.getRoadName();
		String mainRoadName = mainIr.getRoadName();
		String kpe = "KPE";

		boolean isOK = false;

		if (subRoadName.equals(kpe) && mainRoadName.equals(kpe)) {
			isOK = false;
		}

		if (subRoadName.equals(mainRoadName)) {
			isOK = (subIr.getLocCode() != 2 || !EquipmentStatus.isKPEExitOrEntrance(subIr))
					&& (mainIr.getLocCode() != 2 || !EquipmentStatus.isKPEExitOrEntrance(mainIr));
		} else {
			isOK = false;
		}

		return isOK;
	}

	/**
	 * Check whether 2 MCE events are handled
	 * 
	 * @author WangDa
	 * @param subIr
	 * @param mainIr
	 * @return
	 */
	public static boolean checkIntMCEPlan(final TEMEventDetail subIr, final TEMEventDetail mainIr) {
		String subRoadName = subIr.getRoadName();
		String mainRoadName = mainIr.getRoadName();
		String mce = "MCE";

		boolean isOK = false;

		if (subRoadName.equals(mce) && mainRoadName.equals(mce)) {
			isOK = false;
		}

		if (subRoadName.equals(mainRoadName)) {
			isOK = (subIr.getLocCode() != 2 || !EquipmentStatus.isMCEExitOrEntrance(subIr))
					&& (mainIr.getLocCode() != 2 || !EquipmentStatus.isMCEExitOrEntrance(mainIr));
		} else {
			isOK = false;
		}

		return isOK;
	}

	public static boolean getIPImplementationStatus(final int irId) {
		boolean isImplemented = false;

		TEMPlan propIP = getIPFromLiveTable(irId);
		TEMPlan actIP = getActivatedIPFromLiveTable(irId);
		if (propIP != null && actIP != null) {
			if (propIP.getIPID() == actIP.getIPID()) {
				isImplemented = true;
				LOG.debug(new StringBuffer("Getting IP Implementation Status for IRID=[").append(irId).append("]. IP=")
						.append(propIP.getIPID()).append(" Implemented=").append(isImplemented));
			}
		} else {
			LOG.debug(new StringBuffer("Getting IP Implementation Status for IRID=[").append(irId)
					.append("]. IP does not exist in buffer. Assume Implemented=").append(isImplemented));
		}
		return isImplemented;
	}

	public static void sendTEMPlanWithGlideIP(final TEMPlanDetail plan, final int planStatus) {
		Vector vtrSortedActions = new Vector();
		String str = null;
		int intIRID = plan.getIRID();
		TEMEvent TEMEvent = null;
		int veriState = 4;
		Vector vtrRevertEqtID = new Vector();

		try {
			plan.setIpTime(System.currentTimeMillis());
			TEMEvent = getIRFromLiveTable(intIRID);
			if (TEMEvent != null) {
				veriState = TEMEvent.getVerifyState();
			}
			if (planStatus == 0) {
				// if (TEMPpty.parallelRun.equalsIgnoreCase("ON")) {
				// Plan.setDbLink("");
				// }
				Plan.revertIP(plan, vtrRevertEqtID);
				vtrSortedActions = filterAndSortIPCmd(plan);
				updateBufferForLiveIP(plan);
				if (veriState == 4 || !plan.hasGlideActions()) {
					terminatePreviousRuleEngine(intIRID);
				}
			} else if (planStatus == statusNoUpdate) {
				plan.setIPID(planStatus);
				terminatePreviousRuleEngine(plan.getIRID());
			} else {
				plan.setIPID(planStatus);
				terminatePreviousRuleEngine(plan.getIRID());
			}

			str = String.valueOf(new StringBuffer("IRID=").append(plan.getIRID()).append(", IPID=")
					.append(plan.getIPID()).append(", Num=").append(vtrSortedActions.size()));
			if (planStatus == statusNoUpdate) {
				str = String.valueOf(str).concat(",  No Updated IP");
			} else if (planStatus == statusNoPlan) {
				str = String.valueOf(str).concat(",  No IP Available");
			} else if (planStatus == statusUndefined) {
				str = String.valueOf(str).concat(",  Undefined within KB");
			} else if (planStatus == statusWrongRequest) {
				str = String.valueOf(str).concat(",  Wrong IR Request");
			}

			sendTEMPlanWithGlideIP(plan, vtrSortedActions);
			liveIRRunState.put(String.valueOf(plan.getIRID()), "0");
		} catch (TEMException temEx) {
			LOG.error("Error with IP: " + temEx.getMessage(), temEx);

		}

	}

	private static void removeIPFromLiveTable(final int irId) {
		String key = String.valueOf(irId);
		synchronized (liveIPTable) {
			if (liveIPTable.containsKey(key)) {
				liveIPTable.remove(key);
				LOG.debug(new StringBuffer("Remove IP of IRID=").append(irId)
						.append(" from liveIPTable as status is OVER. Size=").append(liveIPTable.size()));
			} else {
				LOG.debug(new StringBuffer("Attempted to remove non-existant IP of IRID=").append(irId).append(
						" from liveIPTable."));
			}
		}
	}

	private static void removeIRFromLiveTable(final int irId) {
		String key = String.valueOf(irId);
		synchronized (liveIRTable) {
			if (liveIRTable.containsKey(key)) {
				liveIRTable.remove(key);
				LOG.debug(new StringBuffer("Remove IRID=").append(irId)
						.append(" from liveIRTable as status is OVER. Size=").append(liveIRTable.size()));
			} else {
				LOG.debug(new StringBuffer("Attempted to remove non-existant IR=").append(irId).append(
						" from liveIRTable."));
			}
		}
	}

	private static void removeMainIRFromLinkTable(final int mainIRID) {
		String key = String.valueOf(mainIRID);
		synchronized (linkIRTable) {
			if (linkIRTable.containsKey(key)) {
				linkIRTable.remove(key);
				LOG.debug(new StringBuffer("Remove Main IRID=").append(mainIRID)
						.append(" from linkIRTable as status is OVER. All Sub IR treated as single events. Size=")
						.append(linkIRTable.size()));
			}
		}
	}

	private static void removeMainIRFromDisplayLinkTable(final int mainIRID) {
		String key = String.valueOf(mainIRID);
		synchronized (displayLinkIRTable) {
			if (displayLinkIRTable.containsKey(key)) {
				displayLinkIRTable.remove(key);
				LOG.debug(new StringBuffer("Remove Main IRID=").append(mainIRID)
						.append(" from display linkIRTable as status is OVER. Size=").append(displayLinkIRTable.size()));
			}
		}
	}

	private static void removeIRRunState(final int mainIRID) {
		String key = String.valueOf(mainIRID);
		synchronized (liveIRRunState) {
			if (liveIRRunState.containsKey(key)) {
				liveIRRunState.remove(key);
				LOG.debug(new StringBuffer("Remove Running Status for IRID=").append(mainIRID)
						.append(" from liveIRRunState as status is OVER. Size=").append(liveIRRunState.size()));
			}
		}
	}

	private static void addRuleEngineToLiveTable(final int irid, final RuleEngine ruleEngine) {
		String IRID = String.valueOf(irid);
		synchronized (liveEngineTable) {
			liveEngineTable.put(IRID, ruleEngine);
			LOG.debug(new StringBuffer("Add RuleEngine with IR ID=[").append(IRID)
					.append("] to liveEngineTable. Size=").append(liveEngineTable.size()));
		}
	}

	public static void addUpdatedIRToQAndTable(final TEMEvent temEvent) {
		addUpdatedIRToQAndTable(temEvent, true);
	}

	public static void addUpdatedJunMainIRToQAndTable(final TEMEvent temEvent) {
		addUpdatedIRToQAndTable(temEvent, false);
	}

	public static void addUpdatedJunSubIRToQAndTable(final TEMEvent temEvent) {
		addUpdatedIRToQAndTable(temEvent, false);
	}

	public static void addLastUpdatedJunSubIRToQAndTable(final TEMEvent temEvent) {
		addUpdatedIRToQAndTable(temEvent, true);
	}

	public static void addUpdatedIRToQAndTable(final TEMEvent temEvent, boolean lastIR) {
		LOG.debug(new StringBuffer("UPDATED IR: add Updated IR To Queue And Table... IR_ID=" + temEvent.getIrId()));

		int irId = temEvent.getIrId();
		try {
			temEvent.setDangerType(loadDangerTypeFromDatabase(temEvent));
			TEMEvent temEventMain = temEvent;
			int ipIrId = irId;

			if (temEvent.getDisplayLinkIrId() > 0) {
				ipIrId = temEvent.getDisplayLinkIrId();
				temEventMain = (TEMEvent) getIRFromLiveTable(ipIrId);
			}
			TEMEvent oldevent = getIRFromLiveTable(irId);
			if (oldevent == null) {
				LOG.debug(new StringBuffer("UPDATED IR: add Updated IR To Queue And Table for IRID=").append(irId)
						.append(", but not found in buffer, treat as New IR instead ==> add to NEW IR queue."));
				addNewIRToQAndTable(temEvent);
			} else {
				LOG.debug(new StringBuffer("UPDATED IR: add Updated IR To Queue And Table for IRID=").append(irId)
						.append(". TEMEngine starts checking event type and status."));
				if (checkEventType(temEvent.getType()) == 1) {
					LOG.debug(new StringBuffer("Send empty IP for updated IRID=[").append(irId).append("]")
							.append(" STATUS=").append(statusUndefined));
					TEMPlan emptyIP = new TEMPlan(irId);
					sendTEMPlan(emptyIP, statusUndefined);
				} else if (!checkAllLinkedIRCriteria(temEvent)) {
					LOG.debug(new StringBuffer(
							"UPDATED IR: IRs linked wrongly: not handled by TEM. Send empty IP for new IRID=[")
							.append(irId).append("]").append(" IPID=").append(statusWrongRequest));
					TEMPlan emptyIP = new TEMPlan(irId);
					sendTEMPlan(emptyIP, statusWrongRequest);
				} else if (!checkEventUpdateFields(temEvent)) {
					addIRToLiveTable(temEvent);
					// ST: added for RP147-EA
					// the ip is tight to the main ir in junction IRs
					TEMPlan prevIP = getIPFromLiveTable(ipIrId);
					String status = "0";
					if (liveIRRunState.containsKey(String.valueOf(irId))) {
						status = (String) liveIRRunState.get(String.valueOf(irId));
					}
					if (prevIP != null && status.equals("0")) {
						LOG.debug(new StringBuffer("UPDATED IR: No updated fields. Send empty IP for IRID=[")
								.append(irId).append("]").append(" STATUS=").append(statusNoUpdate));
						TEMPlan emptyIP = new TEMPlan(ipIrId);
						sendTEMPlan(emptyIP, statusNoUpdate);
					} else {
						LOG.warn(new StringBuffer("UPDATED IR: No updated fields, but unable to get prev IP for IRID=[")
								.append(irId)
								.append("]. IP not in buffer or still in progress of generation. Terminate & regenerate"));
						// for junctions IR

						terminatePreviousRuleEngine(ipIrId);

						if (lastIR) {
							updatedIRQ.add(temEventMain);
						}
					}
				} else if (!checkEventOver(irId, temEvent.getVerifyState())) {
					LOG.debug(new StringBuffer("UPDATED IR: Event OVER. Add Updated TEMEvent with IRID=[").append(irId)
							.append("] to UpdatedIRQ."));
					addIRToLiveTable(temEvent);

					if (lastIR) {
						updatedIRQ.add(temEventMain);
					}
				} else {
					LOG.debug(new StringBuffer("UPDATED IR: All Checks Ok. Add Updated TEMEvent with IRID=[").append(
							irId).append("] to UpdatedIRQ."));
					liveIRRunState.put(String.valueOf(irId), "1");
					addIRToLiveTable(temEvent);
					
					if (lastIR) {
						updatedIRQ.add(temEventMain);
					}

					Vector vtrLiveSubIRRemain = new Vector();
					int relStatus = detIRRelationAndStatus(temEvent, vtrLiveSubIRRemain);
					if (relStatus == 5) {
						addIRToLinkTable(temEvent.getLinkIRID(), temEvent.getIrId());
					}

					// addIRToDisplayLinkTable(temEvent.getDisplayLinkIrId(), temEvent.getIrId());

				}
			}
		} catch (Exception ce) {
			LOG.error("Unable to addUpdatedIRToQAndTable(): " + ce.getMessage(), ce);
		}

	}

	public static boolean checkEventUpdateFields(final TEMEvent updatedEvent) {
		boolean isHandled = false;
		int IRID = updatedEvent.getIrId();
		TEMEvent oldEvent = getIRFromLiveTable(IRID);
		if (oldEvent != null) {
			if (oldEvent.getType() != updatedEvent.getType()
					|| oldEvent.getTypeDetail() != updatedEvent.getTypeDetail()
					|| oldEvent.getDangerType() != updatedEvent.getDangerType()
					|| oldEvent.getLocType() != updatedEvent.getLocType()
					|| oldEvent.getLocCode() != updatedEvent.getLocCode()
					|| !oldEvent.getLocDetail().equals(updatedEvent.getLocDetail())
					|| !oldEvent.getRoadName().equals(updatedEvent.getRoadName())
					|| oldEvent.getDir() != updatedEvent.getDir()
					|| oldEvent.getDnPointKm() != updatedEvent.getDnPointKm()
					|| oldEvent.getUpPointKm() != updatedEvent.getUpPointKm()
					|| oldEvent.getDnNodeID() != updatedEvent.getDnNodeID()
					|| oldEvent.getUpNodeID() != updatedEvent.getUpNodeID()
					|| oldEvent.getLinkIRID() != updatedEvent.getLinkIRID()
					|| !oldEvent.getLaneBlockage().equals(updatedEvent.getLaneBlockage())
					|| oldEvent.getCongtStatus() != updatedEvent.getCongtStatus()
					|| oldEvent.getEwayCongtEndPointKm() != updatedEvent.getEwayCongtEndPointKm()
					|| oldEvent.getVerifyState() != updatedEvent.getVerifyState()
					|| oldEvent.getWreckageRemovalTime() != updatedEvent.getWreckageRemovalTime()
					|| oldEvent.getEndTime() != updatedEvent.getEndTime()
					|| oldEvent.getCongtEndTime() != updatedEvent.getCongtEndTime()) {
				isHandled = true;
				LOG.debug(new StringBuffer("Check: IRID=").append(IRID).append(" has updated fields, generate new IP"));
				if (oldEvent.getLinkIRID() != updatedEvent.getLinkIRID()) {
					int oldMainIR = oldEvent.getLinkIRID();
					int subIR = updatedEvent.getIrId();
					LOG.debug(new StringBuffer("MainIR changed from Old IRID=").append(oldMainIR)
							.append(" to New IRID=").append(updatedEvent.getLinkIRID())
							.append(" , updating linkIRTable"));
					if (oldMainIR > TEMPpty.notAppIrId) {
						removeSubIRFromLinkTable(oldMainIR, subIR);
					}
				}
				return isHandled;
			}
			Vector vtrLiveSubIRRemain = new Vector();
			int relStatus = detIRRelationAndStatus(updatedEvent, vtrLiveSubIRRemain);
			TEMPlan curIR_prevIP = getIPFromLiveTable(IRID);
			if (curIR_prevIP != null) {
				if (curIR_prevIP.hasGlideActions()) {
					isHandled = true;
					LOG.debug(new StringBuffer(
							"No updated fields. But PrevIP contains Glide eqt, must regenerate IP for IRID=[").append(
							IRID).append("]"));
					return isHandled;
				}
				if (relStatus == 2 || relStatus == 5 || relStatus == 6) {
					if (relStatus == 5 || relStatus == 6) {
						TEMPlan mainIR_IP = getIPFromLiveTable(updatedEvent.getLinkIRID());
						if (mainIR_IP != null) {
							if (curIR_prevIP.getIpTime() < mainIR_IP.getIpTime()) {
								isHandled = true;
								LOG.debug(new StringBuffer("No updated fields. But CurIR=[").append(IRID)
										.append("] IPTime=").append(curIR_prevIP.getIpTime())
										.append(" is earlier than Main IR=").append(mainIR_IP.getIRID())
										.append(" IPTime=").append(mainIR_IP.getIpTime())
										.append(". Must regenerate IP"));
								return isHandled;
							}
						} else {
							isHandled = true;
							LOG.warn(new StringBuffer("No updated fields. But no MainIR's IP found for IRID=").append(
									IRID).append(" for checking related IP. Assume must generate IP"));
							return isHandled;
						}
					}
					int cpt = 0;
					do {
						if (cpt >= vtrLiveSubIRRemain.size()) {
							break;
						}
						TEMEvent other_IR = (TEMEvent) vtrLiveSubIRRemain.elementAt(cpt);
						TEMPlan otherIR_IP = getIPFromLiveTable(other_IR.getIrId());
						if (otherIR_IP != null) {
							if (curIR_prevIP.getIpTime() < otherIR_IP.getIpTime()) {
								isHandled = true;
								LOG.debug(new StringBuffer("No updated fields. But CurIR=[").append(IRID)
										.append("] IPTime=").append(curIR_prevIP.getIpTime())
										.append(" is earlier than Sub IR=").append(otherIR_IP.getIRID())
										.append(" IPTime=").append(otherIR_IP.getIpTime())
										.append(". Must regenerate IP"));
								break;
							}
						} else {
							isHandled = true;
							LOG.warn(new StringBuffer("No updated fields. But no SubIR's IP found for IRID=").append(
									IRID).append(" for checking related IP. Assume must generate IP"));
							break;
						}
						cpt++;
					} while (true);
					return isHandled;
				}
			} else {
				isHandled = true;
				LOG.warn(new StringBuffer("No updated fields. But no prevIP for IRID=").append(IRID).append(
						" found for checking Glide & related IP. Assume must generate IP"));
				return isHandled;
			}
		} else {
			isHandled = true;
			LOG.warn(new StringBuffer("No previous IRID=").append(IRID).append(
					" found for comparing updated fields. Assume must generate IP"));
			return isHandled;
		}
		if (!isHandled) {
			LOG.debug(new StringBuffer("Checked IRID=").append(IRID).append(
					" has no updated fields affecting IP. Send empty IP"));
		}
		return isHandled;
	}

	private static void removeSubIRFromLinkTable(final int mainIr, final int subIr) {
		String key = String.valueOf(mainIr);
		String str_subIRID = String.valueOf(subIr);
		synchronized (linkIRTable) {
			if (linkIRTable.containsKey(key)) {
				Vector vtr_SubIR = (Vector) linkIRTable.get(key);
				if (vtr_SubIR.contains(str_subIRID)) {
					vtr_SubIR.removeElement(str_subIRID);
					if (vtr_SubIR.size() > 0) {
						linkIRTable.put(key, vtr_SubIR);

					} else {
						linkIRTable.remove(key);

					}
				}
			}
		}

	}

	private static void removeSubIRFromDisplayLinkTable(final int mainIr, final int subIr) {
		String key = String.valueOf(mainIr);
		String str_subIRID = String.valueOf(subIr);
		synchronized (displayLinkIRTable) {
			if (displayLinkIRTable.containsKey(key)) {
				Vector vtr_SubIR = (Vector) displayLinkIRTable.get(key);
				if (vtr_SubIR.contains(str_subIRID)) {
					vtr_SubIR.removeElement(str_subIRID);
					if (vtr_SubIR.size() > 0) {
						displayLinkIRTable.put(key, vtr_SubIR);

					} else {
						displayLinkIRTable.remove(key);

					}
				}
			}
		}

	}

	public static void addFinishedIRToQ(final TEMEvent finishTEMEvent) {
		int IRID = finishTEMEvent.getIrId();
		LOG.debug(new StringBuffer("Add Finished IR To Q for IRID=").append(IRID));
		try {
			TEMEvent oldevent = getIRFromLiveTable(IRID);
			// Check if IR handled by TEM previously
			if (oldevent != null) {
				updatedIRQ.add(finishTEMEvent);
			} else {
				LOG.debug("IR not handled by TEM previously, no need to process.");
				
				// Even not supported IR also need to ensure that the Eqt_Status_Bef_IP is cleaned after it is finished.
				DBConnect dbconLive = null;
				try {
					dbconLive = establishLiveConnection();
					EquipmentStatus.deleteEqtStatusBefIPFromDB(dbconLive, IRID);
				} catch (Exception e) {
					LOG.error("addFinishedIRToQ(): Error when clenaing Eqt_Status_Bef_IP for Not Supported IR Type.", e);
				}finally{
					try {
						endLiveConnection(dbconLive);
					} catch (Exception exception) {

						LOG.error("Error in addFinishedIRToQ() releasing DB connection. ", exception);
					}
				}
			}
		} catch (Exception ce) {
			LOG.error("Unable to add finished IR To Q : " + ce.getMessage(), ce);
		}

	}

	public static void addActivatedPlanQ(final TEMPlan temPlan) {
		activatedPlanQ.add(temPlan);

	}

	public static int terminatePreviousRuleEngine(final int irId) {
		int success = 0;
		int failure = -1;
		String strIrId = String.valueOf(irId);

		synchronized (liveEngineTable) {
			LOG.debug(new StringBuffer("After synchronized for IRID=[").append(strIrId).append("] "));
			if (liveEngineTable.containsKey(strIrId)) {

				RuleEngine ruleEngine = (RuleEngine) liveEngineTable.get(strIrId);
				ruleEngine.setFinished(true);
				ruleEngine = null;
				liveEngineTable.remove(strIrId);
				LOG.debug(new StringBuffer("Previous rule engine terminated for IRID=[").append(strIrId)
						.append("] & remove from liveEngineTable. Size=").append(liveEngineTable.size()));

				return success;

			}
			LOG.debug(new StringBuffer("No rule engine found for IRID=[").append(strIrId).append(
					"]. No need to terminate."));

		}

		return failure;
	}

	public final boolean reloadBufferAftDBChange() {
		DBConnect dbconnectLive = null;
		try {

			dbconnectLive = establishLiveConnection();
			eventMsgCodeTbl = EquipmentStatus.initEventMsgCodesFromDatabase(dbconnectLive);
			if (environment == 1 && TEMPpty.shockwaveOn) {
				waveHandlerThread = null;
				waveHandlerThread = new WaveHandler(TEMPpty.swMethod);
			}
			createIndexTable();
			DataConfig.reloadDataConfig();

		} catch (Exception sqle) {
			LOG.error("Unable to reload buffer for TEM Engine:" + sqle.getMessage(), sqle);
			return false;
		} finally {
			try {
				endLiveConnection(dbconnectLive);
			} catch (Exception temEx) {
				LOG.error("Error in TEM Engine : " + temEx.getMessage(), temEx);

			}
		}
		return true;
	}

	private static DBConnect establishLiveConnection() throws SQLException {
		DBConnect dbconnectLive = null;
		try {
			LOG.trace("establishLiveConnection");
			dbconnectLive = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLLive, TEMPpty.dbUserLive,
					TEMPpty.dbPasswordLive);
		} catch (SQLException e) {
			LOG.error("Exception in establishing connection to live database", e);
			throw e;
		}
		return dbconnectLive;
	}

	private static void endLiveConnection(final DBConnect dbconnectLive) throws SQLException {
		try {
			if (dbconnectLive != null) {
				dbconnectLive.dbClose();
			}
		} catch (SQLException e) {
			LOG.error("Exception in ending connection to live database", e);
			throw e;
		}
	}

	public final void stopTEMEngineClearBuffer() {
		LOG.debug("Stop TEM Engine and clear buffer");
		if (eventHandlerThread != null) {
			eventHandlerThread.stopThread();
		}
		if (planHandlerThread != null) {
			planHandlerThread.stopThread();
		}
		if (lkdataHandlerThread != null) {
			lkdataHandlerThread.terminateThread(true);
		}
		if (waveHandlerThread != null) {
			waveHandlerThread.stopThread();
		}
		clearAllLiveBuffer();
		eventHandlerThread = null;
		planHandlerThread = null;
		lkdataHandlerThread = null;
		waveHandlerThread = null;
		liveIRTable = null;
		liveIPTable = null;
		linkIRTable = null;
		displayLinkIRTable = null;
		liveEngineTable = null;
		activatedIPTable = null;
		linkTrafficTbl = null;
		glideSMDTable = null;
		caseIndexTbl = null;
		eventMsgCodeTbl = null;
		newIRQ = null;
		updatedIRQ = null;
		activatedPlanQ = null;

		// for rp147
		simGuiIRTable = null;
	}

	private Vector loadEventsFromDatabase(final String queryIRCriteria, final int idOfTableToBeUsed)
			throws TEMException {
		Vector events = new Vector();
		events = IncidentRecord.loadEventsFromDatabase(queryIRCriteria, idOfTableToBeUsed);

		return events;
	}

	private static void updateBufferForActivatedIP(final TEMPlan prevActIP, final TEMPlan curActIP,
			final TEMEvent TEMEvent, final boolean isFirstActivation, final int relStatus,
			final Vector vtrLiveSubIRRemain) {
		String IRID = String.valueOf(curActIP.getIRID());
		Vector vtrIRIDForIPUpdate = new Vector();
		LOG.debug("Updating Buffer For Activated IP...");
		int veriState = 4;
		vtrIRIDForIPUpdate.addElement(IRID);
		if (TEMEvent != null) {
			veriState = TEMEvent.getVerifyState();
			int iMainIRID = TEMEvent.getLinkIRID();
			if (relStatus == 1 || relStatus == 2) {
				for (int i = 0; i < vtrLiveSubIRRemain.size(); i++) {
					TEMEvent subir = (TEMEvent) vtrLiveSubIRRemain.elementAt(i);
					vtrIRIDForIPUpdate.addElement(String.valueOf(subir.getIrId()));
				}

			} else if (relStatus == 3 || relStatus == 5) {
				vtrIRIDForIPUpdate.addElement(String.valueOf(iMainIRID));
				for (int i = 0; i < vtrLiveSubIRRemain.size(); i++) {
					TEMEvent subir = (TEMEvent) vtrLiveSubIRRemain.elementAt(i);
					vtrIRIDForIPUpdate.addElement(String.valueOf(subir.getIrId()));
				}

			}
		} else {
			LOG.warn(new StringBuffer("Could not update activatedIPTable for related IRs of IRID=").append(IRID)
					.append(": IR does not exist in buffer."));
		}
		for (int i = 0; i < vtrIRIDForIPUpdate.size(); i++) {
			String strIRID = (String) vtrIRIDForIPUpdate.elementAt(i);
			if (strIRID.equals(IRID)) {
				if (veriState == 4) {
					removeActivatedIPFromLiveTable(Integer.parseInt(IRID));
					continue;
				}
				if (isFirstActivation) {
					addActivatedIPToLiveTable(curActIP);
				} else {
					updateActivatedIPToLiveTable(prevActIP, curActIP);
				}
				continue;
			}
			TEMPlan othir_ActIP = getActivatedIPFromLiveTable(Integer.parseInt(strIRID));
			if (othir_ActIP != null) {
				updateActivatedIPToLiveTable(othir_ActIP, curActIP);
				continue;
			}
			LOG.debug(new StringBuffer("Insert DUMMY ActIP of RelatedIRID=").append(strIRID).append(
					" to activatedIPTable"));
			try {
				othir_ActIP = new TEMPlan(Integer.parseInt(strIRID));
				updateActivatedIPToLiveTable(othir_ActIP, curActIP);
				continue;
			} catch (Exception e) {
				LOG.error("Could not insert DUMMY ActIP to activatedIPTable: " + e.getMessage(), e);

				i++;
			}
		}

		LOG.debug("End Updating Buffer For Activated IP)");
	}

	private static void addActivatedIPToLiveTable(final TEMPlan temPlan) {
		String IRID = String.valueOf(temPlan.getIRID());
		synchronized (activatedIPTable) {
			activatedIPTable.put(IRID, temPlan);
			Date udate = new Date(temPlan.getIpTime());
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd-HHmm");
			LOG.debug(new StringBuffer("Add ActIP with IRID=[").append(IRID).append("], IPID=")
					.append(temPlan.getIPID()).append(" Date=").append(dateFormat.format(udate))
					.append(" to activatedIPTable. Size=").append(activatedIPTable.size()));
		}
	}

	private static void updateActivatedIPToLiveTable(final TEMPlan oriActIP, final TEMPlan curActIP) {
		String IRID = String.valueOf(oriActIP.getIRID());
		oriActIP.updateAcceptedCmdsToTbl(curActIP);
		oriActIP.setIpTime(curActIP.getIpTime());
		synchronized (activatedIPTable) {
			activatedIPTable.put(IRID, oriActIP);
			Date udate = new Date(oriActIP.getIpTime());
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd-HHmm");
			LOG.debug(new StringBuffer("Updating ActIP with IRID=[").append(IRID).append("], IPID=")
					.append(oriActIP.getIPID()).append(" Date=").append(dateFormat.format(udate))
					.append(" to activatedIPTable. Size=").append(activatedIPTable.size()));
		}
	}

	private static void removeActivatedIPFromLiveTable(final int IRID) {
		String key = String.valueOf(IRID);
		synchronized (activatedIPTable) {
			activatedIPTable.remove(key);
			LOG.debug(new StringBuffer("Remove Activated Plan with IRID=[").append(IRID).append("] Size=")
					.append(activatedIPTable.size()));
		}
	}

	private static TEMPlan getActivatedIPFromLiveTable(final int irId) {
		String key = String.valueOf(irId);
		TEMPlan plan = null;
		synchronized (activatedIPTable) {
			if (activatedIPTable.containsKey(key)) {
				plan = (TEMPlan) activatedIPTable.get(key);
				LOG.debug(new StringBuffer("Get successfully activated IP From Live Table: IRID[").append(irId)
						.append("], IP=").append(plan.getIPID()).append(" from activatedIPTable."));
			} else {
				LOG.debug(new StringBuffer("Get activated IP From Live Table for IRID[").append(irId).append(
						"] not existing in activatedIPTable."));
			}
		}
		return plan;
	}

	private Vector loadTEMPlanFromDatabase(final String queryIPCriteria, final int idOfTheTableToBeUsed)
			throws TEMException {
		return IncidentRecord.loadTEMPlanFromDatabase(queryIPCriteria, idOfTheTableToBeUsed);
	}

	private void loadLiveIRTypeDetailFromDatabase(final DBConnect dbconnectLive, final TEMEvent temEvent)
			throws Exception {
		IncidentRecord.loadLiveIRTypeDetailFromDatabase(dbconnectLive, temEvent);

	}

	public static void insertEventIntoDatabase(final TEMEvent TEMEvent, final int idOfTheTableToBeUsed)
			throws TEMException {
		IncidentRecord.insertEventIntoDatabase(TEMEvent, idOfTheTableToBeUsed);

	}

	public static void updateEventIntoDatabase(final TEMEvent TEMEvent, final int idOfTheTableToBeUsed)
			throws TEMException {
		IncidentRecord.updateEventIntoDatabase(TEMEvent, idOfTheTableToBeUsed);

	}

	// TODO reconsider rewrite this method (isolate db access)
	public static boolean isKPEExitOrEntrance(final TEMEvent incidentRec) {
		String ewayLayout = "DBO.EWAY_LAYOUT";
		DBConnect dbconnect = null;
		OracleResultSet result = null;
		int count = -1;

		if (incidentRec.getRoadName().equals(ExpresswayName.KPE) && incidentRec.getLocCode() != 0) {
			return true;
		}

		if (incidentRec.getLocCode() == 0) {
			return false;
		}

		String sqlString;
		if (incidentRec.getLocCode() == 2) {
			sqlString = String.valueOf(new StringBuffer("select count(*) COUNT from ").append(ewayLayout)
					.append(" where instr(asso_eway,'KPE')>0 and obj_id='").append(incidentRec.getLocDetail())
					.append("'"));
		} else {
			sqlString = String.valueOf(new StringBuffer("select count(*) COUNT from ").append(ewayLayout).append(" a,")
					.append(ewayLayout).append(" b where b.road_name='KPE' and b.asso_eway like '%")
					.append(incidentRec.getRoadName()).append("/").append(incidentRec.getDir())
					.append("/'||a.ref_point||'%' and a.obj_id='").append(incidentRec.getLocDetail()).append("'"));
		}
		try {
			dbconnect = establishLiveConnection();
			if (dbconnect != null) {
				result = dbconnect.executeQuery(sqlString);
			}
			while (result.next()) {
				count = result.getNUMBER("COUNT").intValue();
			}
			if (result != null) {
				result.close();
			}
			endLiveConnection(dbconnect);
		} catch (SQLException sqle) {
			LOG.error("Unable to retrieve Eway Layout data in checkIntKPEPlan: " + sqle.getMessage());
		}
		return count == 1;
	}

	private Vector getTEMEventVectorFromTable(final TEMEvent currentIR) {
		Vector vtrTEMEvent = new Vector();
		int curIRID = currentIR.getIrId();
		String strPrint = "";
		try {
			TEMEvent curTEMEvent = new TEMEvent(currentIR);
			Vector vtrLiveSubIRRemain = new Vector();
			Vector vtrDisplaySubIr = new Vector();
			int relStatus = detIRRelationAndStatus(curTEMEvent, vtrLiveSubIRRemain);

			// ST: added for junction IR
			int displayStatus = displayIrRelationStatus(curTEMEvent, vtrDisplaySubIr);

			Vector vtrAllLiveSubIR = new Vector();
			if (curTEMEvent.getDisplayLinkIrId() == -1) {
				if (relStatus == 5 || relStatus == 3) {
					int mainIRID = curTEMEvent.getLinkIRID();
					TEMEvent tmpIR = getIRFromLiveTable(mainIRID);
					TEMEvent temMainIR = new TEMEvent(tmpIR);
					if (temMainIR != null) {
						vtrTEMEvent.add(0, temMainIR);
						LOG.debug(new StringBuffer("== Current IR=[").append(curIRID)
								.append("] is SubIR, adding MainIRID=").append(mainIRID).append(" to list, size=")
								.append(vtrTEMEvent.size()));
					} else {
						LOG.warn(new StringBuffer("== Current IR=[").append(curIRID).append("] is SubIR, MainIR=")
								.append(mainIRID)
								.append(" still LIVE but not found in liveIRTable, handle as single event."));
					}
					vtrAllLiveSubIR = getLiveSubIRFromLinkTable(mainIRID);
				} else if (relStatus == 4) {
					int mainIRID = curTEMEvent.getLinkIRID();
					LOG.debug(new StringBuffer("== Current IR=[").append(curIRID)
							.append("] is SubIR OVER, not adding MainIRID=").append(mainIRID)
							.append(" to list because OVER"));
					vtrAllLiveSubIR = getLiveSubIRFromLinkTable(mainIRID);
				} else if (relStatus == 6) {
					int mainIRID = curTEMEvent.getLinkIRID();
					LOG.debug(new StringBuffer("== Current IR=[").append(curIRID)
							.append("] is SubIR LIVE, not adding MainIRID=").append(mainIRID)
							.append(" to list because OVER"));
					vtrAllLiveSubIR.addElement(curTEMEvent);
				} else if (relStatus == 2) {
					vtrTEMEvent.add(0, curTEMEvent);
					LOG.debug(new StringBuffer("== Current IR=[").append(curIRID)
							.append("] is MainIR, add to list, size=").append(vtrTEMEvent.size()));
					vtrAllLiveSubIR = getLiveSubIRFromLinkTable(curIRID);
				} else if (relStatus == 1) {
					LOG.debug(new StringBuffer("== Current IR=[").append(curIRID).append(
							"] is MainIR OVER, not adding to list."));
					vtrAllLiveSubIR = getLiveSubIRFromLinkTable(curIRID);
				} else if (relStatus == 7) {
					vtrTEMEvent.addElement(curTEMEvent);
					LOG.debug(new StringBuffer("== Current IR=[").append(curIRID)
							.append("] is handled as single event. List size=").append(vtrTEMEvent.size()));
				} else {
					LOG.debug(new StringBuffer("== Current IR=[").append(curIRID).append(
							"] is handled as single event OVER."));
				}
				if (vtrAllLiveSubIR.size() > 0) {
					Collections.sort(vtrAllLiveSubIR, new Comparator() {

						public int compare(final Object o1, final Object o2) {
							TEMEvent evt1 = (TEMEvent) o1;
							TEMEvent evt2 = (TEMEvent) o2;
							intType1 = TEMEngine.checkEventType(evt1.getType());
							intType2 = TEMEngine.checkEventType(evt2.getType());
							if (intType1 == 2 && intType2 == 3) {
								value = -1;
							} else if (intType1 == 3 && intType2 == 2) {
								value = 1;
							}
							TEMEngine.LOG.trace(new StringBuffer("IR1=").append(evt1.getIrId()).append(" IR2=")
									.append(evt2.getIrId()).append(" Type=").append(evt1.getType()).append(" ")
									.append(evt2.getType()).append(" value=").append(value));
							return value;
						}

						int intType1;
						int intType2;
						int value;

						{
							value = 0;
						}
					});
					for (int i = 0; i < vtrAllLiveSubIR.size(); i++) {
						TEMEvent subIR = new TEMEvent((TEMEvent) vtrAllLiveSubIR.elementAt(i));
						vtrTEMEvent.addElement(subIR);
						strPrint = strPrint + String.valueOf(subIR.getIrId()) + ",";
					}

					LOG.debug(new StringBuffer(" Get TEM Events: Current IR=[").append(curIRID)
							.append("], add to list (in order)=").append(strPrint).append(", size=")
							.append(vtrTEMEvent.size()));
				}
			}

			// ST: added for junction EA IR
			if (displayStatus == 5 || displayStatus == 3) {
				int mainIRID = curTEMEvent.getDisplayLinkIrId();
				TEMEvent tmpIR = getIRFromLiveTable(mainIRID);
				TEMEvent temMainIR = new TEMEvent(tmpIR);
				if (temMainIR != null) {
					vtrTEMEvent.add(0, temMainIR);
					LOG.debug(new StringBuffer("== Current IR=[").append(curIRID)
							.append("] is SubIR, adding MainIRID=").append(mainIRID).append(" to list, size=")
							.append(vtrTEMEvent.size()));
				} else {
					LOG.warn(new StringBuffer("== Current IR=[").append(curIRID).append("] is SubIR, MainIR=")
							.append(mainIRID)
							.append(" still LIVE but not found in liveIRTable, handle as single event."));
				}
				vtrDisplaySubIr = getLiveSubIRFromDisplayLinkTable(mainIRID);
			} else if (displayStatus == 4) {
				int mainIRID = curTEMEvent.getDisplayLinkIrId();
				LOG.debug(new StringBuffer("== Current IR=[").append(curIRID)
						.append("] is SubIR OVER, not adding MainIRID=").append(mainIRID)
						.append(" to list because OVER"));
				vtrDisplaySubIr = getLiveSubIRFromDisplayLinkTable(mainIRID);
			} else if (displayStatus == 6) {
				int mainIRID = curTEMEvent.getDisplayLinkIrId();
				LOG.debug(new StringBuffer("== Current IR=[").append(curIRID)
						.append("] is SubIR LIVE, not adding MainIRID=").append(mainIRID)
						.append(" to list because OVER"));
				vtrDisplaySubIr.addElement(curTEMEvent);
			} else if (displayStatus == 2) {
				// if rel status == 2, the main IR has already been added
				if (relStatus != 2)
					vtrTEMEvent.add(0, curTEMEvent);
				LOG.debug(new StringBuffer("== Current IR=[").append(curIRID).append("] is MainIR, add to list, size=")
						.append(vtrTEMEvent.size()));
				vtrDisplaySubIr = getLiveSubIRFromDisplayLinkTable(curIRID);
			} else if (displayStatus == 1) {
				LOG.debug(new StringBuffer("== Current IR=[").append(curIRID).append(
						"] is MainIR OVER, not adding to list."));
				vtrDisplaySubIr = getLiveSubIRFromDisplayLinkTable(curIRID);
			}
			if (vtrDisplaySubIr.size() > 0) {
				Collections.sort(vtrDisplaySubIr, new Comparator() {

					public int compare(final Object o1, final Object o2) {
						TEMEvent evt1 = (TEMEvent) o1;
						TEMEvent evt2 = (TEMEvent) o2;
						intType1 = TEMEngine.checkEventType(evt1.getType());
						intType2 = TEMEngine.checkEventType(evt2.getType());
						if (intType1 == 2 && intType2 == 3) {
							value = -1;
						} else if (intType1 == 3 && intType2 == 2) {
							value = 1;
						}
						TEMEngine.LOG.trace(new StringBuffer("IR1=").append(evt1.getIrId()).append(" IR2=")
								.append(evt2.getIrId()).append(" Type=").append(evt1.getType()).append(" ")
								.append(evt2.getType()).append(" value=").append(value));
						return value;
					}

					int intType1;
					int intType2;
					int value;

					{
						value = 0;
					}
				});
				for (int i = 0; i < vtrDisplaySubIr.size(); i++) {
					TEMEvent subIR = new TEMEvent((TEMEvent) vtrDisplaySubIr.elementAt(i));
					vtrTEMEvent.addElement(subIR);
					strPrint = strPrint + String.valueOf(subIR.getIrId()) + ",";
				}

				LOG.debug(new StringBuffer(" Get TEM Events: Current IR=[").append(curIRID)
						.append("], add to list (in order)=").append(strPrint).append(", size=")
						.append(vtrTEMEvent.size()));
			}

		} catch (Exception except) {
			LOG.debug("Exception while getting TEM Events : " + except.getMessage(), except);

		}
		return vtrTEMEvent;
	}

	private void createIndexTable() {
		// TODO Auto-generated method stub
		// this method creates CaseIndexTable from Special Cases
		// to be replaced by IR

	}

	private static synchronized void updateDeleteRevertedEqtFromEqtStatusBefIP(final DBConnect dbconnect,
			final TEMPlan curActIP, final TEMEvent temEvent, final int relStatus, final Vector vLiveSubIRRemain) {
		String sqlUpdate = "";
		String curAndRelatedIRID = "";
		Vector vtrRevertEqtID = new Vector();

		String eqt_id = "";
		Action action = null;

		int curIrId = temEvent.getIrId();
		int IRStatus = temEvent.getVerifyState();

		try {
			Thread.sleep(3000L);
			LOG.trace("Sleeping 1000 miliseconds, waiting for OIE inserting records into eqt_status_be_ip...");
		} catch (InterruptedException ie) {
			LOG.error("Exception in thread sleeping:" + ie.getMessage());
		}

		try {
			TEMPlan propIP = getIPFromLiveTable(curIrId);

			if (propIP != null) {
				vtrRevertEqtID = propIP.getVtrRevertedEqtID();
				LOG.debug("Proposed reverted eqt size=" + vtrRevertEqtID.size());

				for (int i = 0; i < vtrRevertEqtID.size(); i++) {
					LOG.trace("Proposed reverted eqtID=" + vtrRevertEqtID.elementAt(i));
				}

				if (vtrRevertEqtID.size() > 0) {
					curAndRelatedIRID = curIrId + (",");
					if (relStatus != 6 && relStatus != 4) {
						for (int m = 0; m < vLiveSubIRRemain.size(); m++) {
							TEMEvent subIr = (TEMEvent) vLiveSubIRRemain.elementAt(m);
							String subIrid = String.valueOf(subIr.getIrId());
							curAndRelatedIRID = curAndRelatedIRID + subIrid + (",");
						}

					}
					if (relStatus == 3 || relStatus == 5) {
						String mainIRID = String.valueOf(temEvent.getLinkIRID());
						curAndRelatedIRID = curAndRelatedIRID + mainIRID + (",");
					}
					curAndRelatedIRID = curAndRelatedIRID.substring(0, curAndRelatedIRID.length() - 1);
				}
				Enumeration en_Eqt = curActIP.getAllAcceptedEqtFromIP().elements();

				LOG.trace("Accepted Equipments: " + curActIP.getAllAcceptedEqtFromIP().size());
				do {
					if (!en_Eqt.hasMoreElements()) {
						break;
					}

					action = (Action) en_Eqt.nextElement();
					eqt_id = action.getEqtSiteID();
					if (vtrRevertEqtID.contains(eqt_id)) {
						if (IRStatus != 4) {
							sqlUpdate = "UPDATE DBO.EQT_STATUS_BEF_IP SET (LAST_ATTR_VALUE,LAST_CL,LAST_SP,LAST_LP,LAST_OP)=(select LAST_ATTR_VALUE,LAST_CL,LAST_SP,LAST_LP,LAST_OP from ";
							sqlUpdate = sqlUpdate
									+ String.valueOf(new StringBuffer("DBO.EQT_STATUS_BEF_IP where EQUIP_ID='")
											.append(eqt_id).append("' AND IR_ID=").append(curActIP.getIRID())
											.append(" and rownum=1 "));
							sqlUpdate = sqlUpdate
									+ String.valueOf(new StringBuffer(
											" AND execute_time=(SELECT MIN(execute_time) FROM DBO.EQT_STATUS_BEF_IP WHERE EQUIP_ID='")
											.append(eqt_id).append("' AND IR_ID=").append(curActIP.getIRID())
											.append("))"));
							sqlUpdate = sqlUpdate
									+ String.valueOf(new StringBuffer(" WHERE EQUIP_ID='").append(eqt_id)
											.append("' AND IR_ID not in (").append(curAndRelatedIRID)
											.append(") AND EXECUTE_TIME=(select min(a.execute_time) from "));
							sqlUpdate = sqlUpdate
									+ String.valueOf(new StringBuffer(
											"DBO.EQT_STATUS_BEF_IP a, DBO.EQT_STATUS_BEF_IP b where a.ir_id not in (")
											.append(curAndRelatedIRID).append(") and b.ir_id=")
											.append(curActIP.getIRID()).append(" and a.execute_time>b.execute_time)"));
							LOG.trace(new StringBuffer(
									"Try to update records for the IR later than current and related IR:")
									.append(curAndRelatedIRID).append(", eqtID=").append(eqt_id));

							dbconnect.executeUpdate(sqlUpdate);

						}
						sqlUpdate = "DELETE FROM DBO.EQT_STATUS_BEF_IP";
						sqlUpdate = sqlUpdate
								+ String.valueOf(new StringBuffer(" WHERE EQUIP_ID='").append(eqt_id)
										.append("' AND IR_ID IN (").append(curAndRelatedIRID).append(")"));

						dbconnect.executeUpdate(sqlUpdate);

						LOG.debug(new StringBuffer("Delete from EqtStatusBefIP: EqtId=").append(eqt_id).append(", IR=")
								.append(curAndRelatedIRID).append(" as it is reverted"));

					}
				} while (true);
			}
		} catch (Exception sqle) {
			LOG.error("Error in UpdateDeleteRevertedEqtFromEqtStatusBefIP():" + sqle.getMessage(), sqle);
		} finally {
			try {
				dbconnect.commit();

			} catch (SQLException fe) {
				LOG.error(
						"Error with End DB Connection at updateDeleteRevertedEqtFromEqtStatusBefIP() "
								+ fe.getMessage(), fe);
			}
		}
		vtrRevertEqtID = null;
		sqlUpdate = null;
	}

	public static Hashtable getLiveIRTable() {
		return liveIRTable;
	}

	public static Hashtable getLiveIPTable() {
		return liveIPTable;
	}

	public static Hashtable getLiveIRRunState() {
		return liveIRRunState;
	}

	public static void setLiveIRTable(final Hashtable liveIRTable) {
		TEMEngine.liveIRTable = liveIRTable;
	}

	public static void setLiveIPTable(final Hashtable liveIPTable) {
		TEMEngine.liveIPTable = liveIPTable;
	}

	public static void setLiveIRRunState(final Hashtable liveIRRunState) {
		TEMEngine.liveIRRunState = liveIRRunState;
	}

	public static Hashtable getActivatedIPTable() {
		return activatedIPTable;
	}

	public static void setActivatedIPTable(final Hashtable activatedIPTable) {
		TEMEngine.activatedIPTable = activatedIPTable;
	}

	public static int getStatusNoPlan() {
		return statusNoPlan;
	}

	public static void setStatusNoPlan(final int statusNoPlan) {
		TEMEngine.statusNoPlan = statusNoPlan;
	}

	public static int getStatusUnknownError() {
		return statusUnknownError;
	}

	public static void setStatusUnknownError(final int statusUnknownErr) {
		statusUnknownError = statusUnknownErr;
	}

	public static int getStatusNoUpdate() {
		return statusNoUpdate;
	}

	public static int getStatusUndefined() {
		return statusUndefined;
	}

	public static int getStatusWrongRequest() {
		return statusWrongRequest;
	}

	public final int getStatusInProg() {
		return statusInProg;
	}

	public final int getStatusTimeOut() {
		return statusTimeOut;
	}

	public static void setStatusNoUpdate(final int statusNoUpdate) {
		TEMEngine.statusNoUpdate = statusNoUpdate;
	}

	public static void setStatusUndefined(final int statusUndefined) {
		TEMEngine.statusUndefined = statusUndefined;
	}

	public static void setStatusWrongRequest(final int statusWrongRequest) {
		TEMEngine.statusWrongRequest = statusWrongRequest;
	}

	public final void setStatusInProg(final int statusInProg) {
		this.statusInProg = statusInProg;
	}

	public final void setStatusTimeOut(final int statusTimeOut) {
		this.statusTimeOut = statusTimeOut;
	}

	private static boolean checkEacWithCnLr(final TEMEvent subIR, final TEMEvent mainIR) {

		int subIrLocCode = subIR.getLocCode();
		DBConnect dbLive = null;
		ResultSet rsSet = null;
		String subRdType = "";
		String sqlStr = "";
		boolean isHandled = true;

		try {
			dbLive = establishLiveConnection();

			if (subIrLocCode == 1) {
				subRdType = "CN";
			} else if (subIrLocCode == 2) {
				subRdType = "LR";
			}

			// no Q: check if the connecting point must be equal to IR1 ref point
			if (mainIR.getEwayCongtEndPointKm() <= 0) {
				isHandled = checkCnLrWithEac(mainIR, subIR);

				// Q>0: the connecting point must be within queue
			} else {
				// get the connecting point of the connecting rd/leading road
				sqlStr = "SELECT REF_POINT FROM EAC_OBJECT_LAYOUT WHERE UPPER(OBJ_NAME) = '"
						+ subIR.getRoadName().toUpperCase()
						+ "' AND OBJ_TYPE = '"
						+ subRdType
						+ "'"
						+ " AND OBJ_LOCATION_ID = (SELECT distinct EAC_ID FROM EAC_ROAD_CONFIG WHERE UPPER(ROAD_NAME) = '"
						+ mainIR.getRoadName().toUpperCase() + "') AND DIR in (" + mainIR.getDir() + ",0)";

				LOG.debug("checkEacWithCnLr sql=" + sqlStr);
				rsSet = dbLive.executeQuery(sqlStr);
				if (rsSet.next()) {
					float refPt = rsSet.getFloat("REF_POINT");
					if (mainIR.getDir() == 1
							&& (mainIR.getDnPointKm() < refPt || mainIR.getEwayCongtEndPointKm() > refPt)) {
						isHandled = false;
					} else if (mainIR.getDir() == 2
							&& (mainIR.getDnPointKm() > refPt || mainIR.getEwayCongtEndPointKm() < refPt)) {
						isHandled = false;
					}
				} else {
					isHandled = false;
				}
			}

		} catch (SQLException sqlExc) {
			LOG.error("SQLException during linked IRs (with EA) checking " + sqlExc);
		} finally {
			try {
				endLiveConnection(dbLive);

				if (rsSet != null) {
					rsSet.close();
				}
			} catch (SQLException exc) {
				LOG.error("Exception when ending the live connection " + exc);
			}
		}
		return isHandled;
	}

	private static boolean checkCnLrWithEac(final TEMEvent subIR, final TEMEvent mainIR) {

		int mainIrLocCode = mainIR.getLocCode();
		DBConnect dbLive = null;
		ResultSet rsSet = null;
		String mainRdType = "";
		String sqlStr = "";
		boolean isHandled = true;

		try {
			dbLive = establishLiveConnection();

			if (mainIrLocCode == 1) {
				mainRdType = "CN";
			} else if (mainIrLocCode == 2) {
				mainRdType = "LR";
			}

			// connecting point must be equal to IR1 ref point

			sqlStr = "SELECT COUNT(1) cnt FROM EAC_OBJECT_LAYOUT WHERE UPPER(OBJ_NAME) = '" + mainIR.getRoadName()
					+ "' AND (DIR = 1 OR DIR = 0) AND OBJ_TYPE = '" + mainRdType + "' AND REF_POINT = "
					+ subIR.getDnPointKm()
					+ " AND OBJ_LOCATION_ID = (SELECT distinct EAC_ID FROM EAC_ROAD_CONFIG WHERE UPPER(ROAD_NAME) = '"
					+ subIR.getRoadName() + "')";

			LOG.debug("checkCnLrWithEac=" + sqlStr);
			rsSet = dbLive.executeQuery(sqlStr);
			if (rsSet.next()) {
				if (rsSet.getInt("cnt") == 0) {
					isHandled = false;
				}
			} else {
				isHandled = false;
			}

		} catch (SQLException sqlExc) {
			LOG.error("SQLException during linked IRs (with EA) checking " + sqlExc);
		} finally {
			try {
				endLiveConnection(dbLive);

				if (rsSet != null) {
					rsSet.close();
				}
			} catch (SQLException exc) {
				LOG.error("Exception when ending the live connection " + exc);
			}
		}
		return isHandled;
	}

	private static boolean checkEacWithEway(final TEMEvent subIR, final TEMEvent mainIR) {

		DBConnect dbLive = null;
		ResultSet rsSet = null;
		String sqlStr = "";
		String eway = "";
		String eacRoadname = "";
		boolean isHandled = true;

		try {
			dbLive = establishLiveConnection();
			// Eway must be one of the associated road of the EAC

			if (subIR.getLocType() == LocationType.EXPRESSWAY) {
				eway = subIR.getRoadName();
			} else if (mainIR.getLocType() == LocationType.EXPRESSWAY) {
				eway = mainIR.getRoadName();
			}

			if (subIR.getLocType() == LocationType.EMAS_ARTERIAL) {
				eacRoadname = subIR.getRoadName();
			} else if (mainIR.getLocType() == LocationType.EMAS_ARTERIAL) {
				eacRoadname = mainIR.getRoadName();
			}

			sqlStr = "SELECT COUNT(1) cnt FROM EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = (SELECT DISTINCT EAC_ID FROM EAC_ROAD_CONFIG WHERE UPPER(ROAD_NAME) = '"
					+ eacRoadname.toUpperCase() + "') AND ASSOC_REF_ROAD = '" + eway + "'";

			LOG.trace("infoOnly_sqlStr= " + sqlStr);

			rsSet = dbLive.executeQuery(sqlStr);
			if (rsSet.next()) {
				if (rsSet.getInt("cnt") == 0) {
					isHandled = false;
				}
			} else {
				isHandled = false;
			}

		} catch (SQLException sqlExc) {
			LOG.error("SQLException during linked IRs (with EA) checking " + sqlExc);
		} finally {
			try {
				endLiveConnection(dbLive);

				if (rsSet != null) {
					rsSet.close();
				}
			} catch (SQLException exc) {
				LOG.error("Exception when ending the live connection " + exc);
			}
		}
		return isHandled;
	}

	private static boolean checkCnWithEway(final TEMEvent subIR, final TEMEvent mainIR) {

		DBConnect dbLive = null;
		ResultSet rsSet = null;
		String sqlStr = "";
		boolean isHandled = true;
		String ewayLocDetail = "";
		String cnRoadName = "";

		try {
			dbLive = establishLiveConnection();
			ewayLocDetail = subIR.getLocDetail();
			cnRoadName = mainIR.getRoadName();

			if (ewayLocDetail != null && ewayLocDetail.length() > 0) {
				sqlStr = "SELECT COUNT(1) cnt FROM EAC_OBJECT_LAYOUT WHERE ASSOC_REF_POINT LIKE '%" + ewayLocDetail
						+ "%' AND UPPER(OBJ_NAME) = '" + cnRoadName.toUpperCase() + "'";

				rsSet = dbLive.executeQuery(sqlStr);
				if (rsSet.next()) {
					if (rsSet.getInt("cnt") == 0) {
						isHandled = false;
					}
				} else {
					isHandled = false;
				}
			} else {
				isHandled = false;
			}

		} catch (SQLException sqlExc) {
			LOG.error("SQLException during linked IRs (with EA) checking " + sqlExc);
		} finally {
			try {
				endLiveConnection(dbLive);

				if (rsSet != null) {
					rsSet.close();
				}
			} catch (SQLException exc) {
				LOG.error("Exception when ending the live connection " + exc);
			}
		}
		return isHandled;

	}

	private static boolean checkEwayWithCn(final TEMEvent subIR, final TEMEvent mainIR) {
		DBConnect dbLive = null;
		ResultSet rsSet = null;
		ResultSet rsSet2 = null;
		String sqlStr = "";
		boolean isHandled = true;
		String objId = "";
		float qEnd = 0.00f;
		String cnRoadName = "";

		try {
			dbLive = establishLiveConnection();

			qEnd = mainIR.getEwayCongtEndPointKm();

			cnRoadName = subIR.getRoadName();

			// if the Eway IR is at entrance of Eway, the loc detail must be one of the cn assoc ref point
			if (mainIR.getLocType() == LocationType.EXPRESSWAY && mainIR.getLocCode() == LocationCode.EWAY_ENTRANCE) {
				isHandled = checkCnWithEway(mainIR, subIR);

				// if the Eway IR is on main carriageway or exit,
			} else if (mainIR.getLocType() == LocationType.EXPRESSWAY
					&& (mainIR.getLocCode() == LocationCode.EWAY_MAIN_CARRIAGEWAY || mainIR.getLocCode() == LocationCode.EWAY_EXIT)) {
				// if Q>0, the cn connecting point must be within the Q
				if (qEnd > 0) {
					String rel1 = "";
					String rel2 = "";

					if (mainIR.getDir() == 1) {
						rel1 = "<=";
						rel2 = ">=";
					} else {
						rel1 = ">=";
						rel2 = "<=";
					}

					sqlStr = "SELECT EL.OBJ_ID FROM EWAY_LAYOUT EL WHERE EL.DIR = " + mainIR.getDir()
							+ " AND UPPER(EL.ROAD_NAME) = '" + mainIR.getRoadName() + "' AND EL.REF_POINT " + rel1
							+ mainIR.getDnPointKm() + " AND EL.REF_POINT " + rel2 + qEnd
							+ " AND EL.OBJ_TYPE in ('ENT', 'EXI')";

					rsSet = dbLive.executeQuery(sqlStr);

					isHandled = false;
					while (rsSet.next()) {
						objId = rsSet.getString("OBJ_ID");
						sqlStr = "SELECT COUNT(1) cnt FROM EAC_OBJECT_LAYOUT WHERE UPPER(OBJ_NAME) =  '" + cnRoadName
								+ "' AND ASSOC_REF_POINT LIKE '%" + objId + "%'";
						rsSet2 = dbLive.executeQuery(sqlStr);
						if (rsSet2.next()) {
							if (rsSet2.getInt("cnt") > 0) {
								isHandled = true;
								break;
							}
						}
					}
				} else {
					// if Q=0, wrong linkage
					isHandled = false;
				}

			} else {
				isHandled = false;
			}

		} catch (SQLException sqlExc) {
			LOG.error("SQLException during linked IRs (with EA) checking " + sqlExc);
		} finally {
			try {
				endLiveConnection(dbLive);

				if (rsSet != null) {
					rsSet.close();
				}

				if (rsSet2 != null) {
					rsSet2.close();
				}
			} catch (SQLException exc) {
				LOG.error("Exception when ending the live connection " + exc);
			}
		}
		return isHandled;

	}

	private static boolean checkCnWithLr(final TEMEvent subIR, final TEMEvent mainIR) {

		DBConnect dbLive = null;
		ResultSet rsSet = null;
		String sqlStr = "";
		boolean isHandled = true;
		String cnName = "";
		String lrName = "";
		int mainLocCode = -1;
		EaRoadConfig cn = null;
		EaRoadConfig lr = null;
		int mainDir = -1;
		int subDir = -1;
		String cnOriginName = "";
		String cnDestinationName = "";
		String lrOriginName = "";
		String lrDestinationName = "";

		try {
			dbLive = establishLiveConnection();

			mainLocCode = mainIR.getLocCode();

			if (mainLocCode == 1) {
				cnName = mainIR.getRoadName();
				lrName = subIR.getRoadName();

			} else {
				cnName = subIR.getRoadName();
				lrName = mainIR.getRoadName();
			}

			// get the cn and lr details
			cn = (EaRoadConfig) DATA_CONFIG.getEaRoadConfig().get(cnName.toUpperCase() + "|1|CN");
			lr = (EaRoadConfig) DATA_CONFIG.getEaRoadConfig().get(lrName.toUpperCase() + "|1|LR");

			mainDir = mainIR.getDir();
			subDir = subIR.getDir();

			// main is the connecting road
			if (mainLocCode == 1) {
				if (mainDir == 1) {
					cnOriginName = cn.getOriginName();
					cnDestinationName = cn.getDirName();
				} else {
					cnOriginName = cn.getDirName();
					cnDestinationName = cn.getOriginName();
				}

				if (subDir == 1) {
					lrOriginName = lr.getOriginName();
					lrDestinationName = lr.getDirName();
				} else {
					lrOriginName = lr.getDirName();
					lrDestinationName = lr.getOriginName();
				}
			} else {
				// main is the leading road
				if (mainDir == 1) {
					lrOriginName = lr.getOriginName();
					lrDestinationName = lr.getDirName();
				} else {
					lrOriginName = lr.getDirName();
					lrDestinationName = lr.getOriginName();
				}

				if (subDir == 1) {
					cnOriginName = cn.getOriginName();
					cnDestinationName = cn.getDirName();
				} else {
					cnOriginName = cn.getDirName();
					cnDestinationName = cn.getOriginName();
				}
			}

			if (lrDestinationName.equals(cnOriginName) || lrOriginName.equals(cnDestinationName)) {
				isHandled = true;
			} else {
				isHandled = false;

			}

			// for CN + LR multiple IR, the CN must be a direct road to the LR and vice versa
			if (isHandled) {
				isHandled = false;
				sqlStr = "SELECT count(1) cnt FROM EAC_OBJECT_LAYOUT e1, EAC_OBJECT_LAYOUT e2 WHERE e1.OBJ_LOCATION_ID = e2.OBJ_LOCATION_ID	AND e1.OBJ_NAME = '"
						+ cnName
						+ "' AND e2.OBJ_NAME = '"
						+ lrName
						+ "' AND e1.REF_POINT = e2.REF_POINT AND e1.DIR = e2.DIR";
				rsSet = dbLive.executeQuery(sqlStr);

				if (rsSet.next()) {
					if (rsSet.getInt("cnt") > 0) {
						isHandled = true;
					}
				}
			}

		} catch (SQLException sqlExc) {
			LOG.error("SQLException during linked IRs (with EA) checking " + sqlExc);
		} finally {
			try {
				endLiveConnection(dbLive);

				if (rsSet != null) {
					rsSet.close();
				}
			} catch (SQLException exc) {
				LOG.error("Exception when ending the live connection " + exc);
			}
		}
		return isHandled;

	}

	private static boolean checkJuntionWithEway(final TEMEvent subIR, final TEMEvent mainIR) {
		boolean isHandled = true;
		boolean hasCn = false;
		TEMEvent temEvnt = null;

		String subIrId = "";

		// check if the junction IR has a connecting road approach
		Vector vJctSubIRs = (Vector) displayLinkIRTable.get(String.valueOf(mainIR.getIrId()));

		if (vJctSubIRs != null && vJctSubIRs.size() > 0) {

			for (int indx = 0; indx < vJctSubIRs.size(); indx++) {
				subIrId = (String) vJctSubIRs.get(indx);
				temEvnt = (TEMEvent) liveIRTable.get(subIrId);
				if (temEvnt.getLocCode() == 1) {
					hasCn = true;

					// check in the Eway loc detail in one of the cn ref point
					isHandled = checkCnWithEway(subIR, temEvnt);
					if (isHandled) {
						return isHandled;
					}
				}
			}

			if (!hasCn) {
				// 26/11/2010: linkage of junction IR and eway IR on main carriageway (loc code =0) is accepted for the
				// moment. LTA to confirm about the linkage conditions later...
				isHandled = true;
			}
		} else {
			// 26/11/2010: linkage of junction IR and eway IR on main carriageway (loc code =0) is accepted for the
			// moment. LTA to confirm about the linkage conditions later...
			isHandled = true;
		}

		return isHandled;
	}
	
	public static int getIREventType(final DBConnect dbconnLive, final int IR_ID){
		boolean invalidIRID = IR_ID<=0;
		if(invalidIRID){
			// Invalid IR ID given.
			return -1;
		}
		
		int eventType = -1;
		ResultSet rsSet = null;
		String query = "select type from dbo.ir where ir_id = "+IR_ID;

		try {
			rsSet = dbconnLive.executeQuery(query);
			
			if (rsSet.next()) {
				eventType = rsSet.getInt("type");
			}
		} catch (SQLException e) {
			LOG.error(e);
			eventType = -1;
		}
		
		return eventType;
	}

	public DataConfig getDataConfig() {
		return DATA_CONFIG;
	}

}
