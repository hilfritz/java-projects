package itransport.oim.glideintf;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: GlideOIEConnector class is a client to oiengine, sends processed
 * messages to oiengine
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author Ravi
 * @version 1.0, 23 Jun 2003
 */

public class CorbaClientOIE {
	private static itransport.oim.oie.corba.GLIDE_OIE _gLIDE_OIE;
	private static boolean _ready;

	private static Logger _log = Logger.getLogger(CorbaClientOIE.class);

	public static boolean isReady() {
		return _ready;
	}

	public static void setReady(boolean ready) {

		_ready = ready;
	}

	/**
	 * Starts a new thread and Initialises Corba
	 */
	public static void init() {
		// may be in procees and _init may not be set, check for this
		connectToOIE();
		// inform oiengine about Scats connection
		informLinkStatus();
	}

	/**
	 * Connects to OIEngine
	 */
	public static void connectToOIE() {
		try {
			_log.info("Resolving OIEngine NamingService...");

			org.omg.CORBA.Object obj = GlobalVars.getORBForOIE().resolve_initial_references("NameService");
			org.omg.CosNaming.NamingContextExt ctx = org.omg.CosNaming.NamingContextExtHelper.narrow(obj);
			_log.info("Obtained Handle on OIE Naming Server");

			String fullname = Configs.getFullContextName();
			NameComponent[] ns_fullname = ctx.to_name(fullname);
			obj = ctx.resolve(ns_fullname);
			_gLIDE_OIE = itransport.oim.oie.corba.GLIDE_OIEHelper.narrow(obj);

			_gLIDE_OIE.GO_Ping();
			setReady(true);
			_log.info("OIEGLideClient Initialised");
		} catch (Exception e) {
			_log.error("OIEGLideClient not Initialised", e);
			setReady(false);
		}

	}

	/**
	 * Informs GlideScats Link Status to OIEngine
	 */
	public static void informLinkStatus() {
		// filter out first time, as glidescats link is not up yet
		if (GlideInterfaceLinksMonitor.isInit()) {
			// for subsequent oie up, inform the status of glidescats link
			if (!GlideInterfaceLinksMonitor.getCurrentLinkStatus()) {
				GO_GLIDELinkDown();
			} else {
				// inform oie glidescats link is up, with down duration if any
				long downTime = GlideInterfaceLinksMonitor.getLinkDownTime();
				int _linkDownDuration = 0;
				if (downTime > 0) {
					_linkDownDuration = (int) (System.currentTimeMillis() - downTime) / 1000;
				}
				CorbaClientOIE.GO_GLIDELinkUp(_linkDownDuration);
			}
		}
	}

	private static String processStruct(Object o) {
		return o.toString().replace("\n", "");
	}

	/**
	 * Sends New Alarms to OIEngine
	 * 
	 * @param alarm
	 * @return
	 */
	public static short GO_AlarmNew(itransport.Tech_Alarm_GLIDE alarm) {
		if (!isReady()) {
			_log.warn("GO_AlarmNew: OIEGlideModule not Ready...");
			return GlobalVars.FAILED;
		}

		short ret;
		_log.info("GO_AlarmNew() Start, alarm=" + processStruct(alarm));
		try {
			ret = _gLIDE_OIE.GO_AlarmNew(alarm);
			_log.info("GO_AlarmNew() End, ret=" + ret);
		} catch (Exception e) {
			_log.error("GO_AlarmNew() Failed", e);
			ret = GlobalVars.FAILED;
		}
		return ret;
	}

	/**
	 * Sends Acknowledged Alarms to OIEngine
	 * 
	 * @param alarm
	 * @return
	 */
	public static short GO_AlarmAck(itransport.Tech_Alarm_GLIDE alarm) {
		if (!isReady()) {
			_log.warn("GO_AlarmAck: OIEGlideModule not Ready...");
			return GlobalVars.FAILED;
		}

		short ret;
		_log.info("GO_AlarmAck() Start, alarm=" + processStruct(alarm));
		try {
			ret = _gLIDE_OIE.GO_AlarmAck(alarm);
			_log.info("GO_AlarmAck() End, ret=" + ret);
		} catch (Exception e) {
			_log.error("GO_AlarmAck() Failed", e);
			ret = GlobalVars.FAILED;
		}
		return ret;
	}

	/**
	 * Sends Cleared Alarms to OIEngine
	 * 
	 * @param alarm
	 * @return
	 */
	public static short GO_AlarmClear(itransport.Tech_Alarm_GLIDE alarm) {
		if (!isReady()) {
			_log.warn("GO_AlarmClear: OIEGlideModule not Ready...");
			return GlobalVars.FAILED;
		}

		short ret;
		_log.info("GO_AlarmClear() Start, alarm=" + processStruct(alarm));
		try {
			ret = _gLIDE_OIE.GO_AlarmClear(alarm);
			_log.info("GO_AlarmClear() End, ret=" + ret);
		} catch (Exception e) {
			_log.info("GO_AlarmClear() Failed", e);
			ret = GlobalVars.FAILED;
		}
		return ret;
	}

	/**
	 * Sends Detector Counts to OIEngine
	 * 
	 * @param detCounts
	 * @return
	 */
	public static short GO_DetectorCountEvent(itransport.SiteDetectorCountStruct detCounts) {
		if (!isReady()) {
			_log.warn("GO_DetectorCountEvent: OIEGlideModule not Ready...");
			return GlobalVars.FAILED;
		}

		short ret;
		_log.info("GO_DetectorCountEvent() Start, detCounts.length=" + detCounts.detCounts.length);
		try {
			ret = _gLIDE_OIE.GO_DetectorCountEvent(detCounts);
			_log.info("GO_DetectorCountEvent() End, ret=" + ret);
		} catch (Exception e) {
			_log.error("GO_DetectorCountEvent() Failed", e);
			ret = GlobalVars.FAILED;
		}
		return ret;
	}

	/**
	 * Sends StrategicMonitorData to OIEngine
	 * 
	 * @param sm
	 * @return
	 */
	public static short GO_StrategicMonitorEvent(itransport.RegionSMDStruct sm) {
		if (!isReady()) {
			_log.warn("GO_StrategicMonitorEvent: OIEGlideModule not Ready...");
			return GlobalVars.FAILED;
		}

		short ret;
		_log.info("GO_StrategicMonitorEvent() Start, sm=" + processStruct(sm));
		try {
			ret = _gLIDE_OIE.GO_StrategicMonitorEvent(sm);
			_log.info("GO_StrategicMonitorEvent() End, ret=" + ret);
		} catch (Exception e) {
			_log.error("GO_StrategicMonitorEvent() Failed", e);
			ret = GlobalVars.FAILED;
		}
		return ret;
	}

	/**
	 * Sends SitePlanStatus to OIEngine
	 * 
	 * @param spss
	 * @return
	 */
	public static short GO_SitePlanStatusEvent(itransport.SitePlanStatusStruct spss) {
		if (!isReady()) {
			_log.warn("GO_SitePlanStatusEvent: OIEGlideModule not Ready...");
			return GlobalVars.FAILED;
		}

		short ret;
		_log.info("GO_SitePlanStatusEvent() Start, spss=" + processStruct(spss));
		try {
			ret = _gLIDE_OIE.GO_SitePlanStatusEvent(spss);
			_log.info("GO_SitePlanStatusEvent() End, ret=" + ret);
		} catch (Exception e) {
			_log.error("GO_SitePlanStatusEvent() Failed", e);
			ret = GlobalVars.FAILED;
		}
		return ret;
	}

	/**
	 * Sends Unusaul Congestion to OIEngine
	 * 
	 * @param alerts
	 * @return
	 */
	public static short GO_UnusualCongestionEvent(itransport.Traffic_Alert_GLIDE[] alerts) {
		if (!isReady()) {
			_log.warn("GO_UnusualCongestionEvent: OIEGlideModule not Ready...");
			return GlobalVars.FAILED;
		}

		short ret;
		_log.info("GO_UnusualCongestionEvent() Start, alerts.length=" + alerts.length);
		try {
			ret = _gLIDE_OIE.GO_UnusualCongestionEvent(alerts);
			_log.info("GO_UnusualCongestionEvent() End, ret=" + ret);
		} catch (Exception e) {
			_log.info("GO_UnusualCongestionEvent() Failed", e);
			ret = GlobalVars.FAILED;
		}
		return ret;
	}

	/**
	 * Informs GlideScats LinkDown to OIEngine
	 * 
	 * @return
	 */
	public static short GO_GLIDELinkDown() {
		if (!isReady()) {
			_log.warn("GO_GLIDELinkDown: OIEGlideModule not Ready...");
			return GlobalVars.FAILED;
		}

		short ret;
		_log.info("GO_GLIDELinkDown() Start");
		try {
			ret = _gLIDE_OIE.GO_GLIDELinkDown();
			_log.info("GO_GLIDELinkDown() End, ret=" + ret);
		} catch (Exception e) {
			_log.error("GO_GLIDELinkDown() Failed", e);
			ret = GlobalVars.FAILED;
		}
		return ret;
	}

	/**
	 * Informs GlideScats LinkUp to OIEngine
	 * 
	 * @param down_duration
	 * @return
	 */
	public static short GO_GLIDELinkUp(int down_duration) {
		// inform only once for every linkup
		if (!isReady()) {
			_log.warn("GO_GLIDELinkUp: OIEGlideModule not Ready...");
			return GlobalVars.FAILED;
		}

		short ret;
		_log.info("GO_GLIDELinkUp() Start, down_duration=" + down_duration);
		try {
			ret = _gLIDE_OIE.GO_GLIDELinkUp(down_duration);
			_log.info("GO_GLIDELinkUp() End, ret=" + ret);
		} catch (Exception e) {
			_log.error("GO_GLIDELinkUp() Failed", e);
			ret = GlobalVars.FAILED;
		}
		return ret;
	}

	/**
	 * Pings OIEngine
	 * 
	 * @return
	 */
	public static short GO_Ping() {

		short ret;
		_log.debug("GO_Ping() Start");
		try {
			ret = _gLIDE_OIE.GO_Ping();
			setReady(true);
			_log.debug("GO_Ping() End");
		} catch (Exception e) {
			_log.error("GO_Ping() Failed", e);
			setReady(false);
			ret = GlobalVars.FAILED;
		}
		return ret;
	}

	/**
	 * Sends MapMatching Done Message to OIEngine
	 * 
	 * @return
	 */
	public static short GO_MapMatchingDone() {
		if (!isReady()) {
			_log.warn("GO_MapMatchingDone: OIEGlideModule not Ready...");
			return GlobalVars.FAILED;
		}

		short ret;
		_log.info("GO_MapMatchingDone() Start");
		try {
			ret = _gLIDE_OIE.GO_MapMatchingDone();
			_log.info("GO_MapMatchingDone() End, ret=" + ret);
		} catch (Exception e) {
			_log.info("GO_MapMatchingDone() Failed", e);
			ret = GlobalVars.FAILED;
		}
		return ret;
	}

	/**
	 * Inform OIE Site Split Plans are updated
	 * 
	 * @return
	 */
	public static short GO_SiteSplitPlansUpdated() {
		if (!isReady()) {
			_log.warn("GO_SiteSplitPlansUpdated: OIEGlideModule not Ready...");
			return GlobalVars.FAILED;
		}

		short ret;
		_log.info("GO_SiteSplitPlansUpdated() Start");
		try {
			ret = _gLIDE_OIE.GO_SiteSplitPlansUpdated();
			_log.info("GO_SiteSplitPlansUpdated() End, ret=" + ret);
		} catch (Exception e) {
			_log.info("GO_SiteSplitPlansUpdated() Failed", e);
			ret = GlobalVars.FAILED;
		}
		return ret;

	}
}
