package itransport.oim.glideintf;

import org.apache.log4j.Logger;
import org.omg.CosNotifyComm.StructuredPullSupplier;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Receives SitePlanStatus From Scats and Send to OIEngine after
 * Processing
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

public class Glide_SPSChannel {

	private static boolean _ready = false;

	private static StructuredPullSupplier pullSupplier = null;

	private static Logger _log = Logger.getLogger(Glide_SPSChannel.class);

	private static GuardedQueue _queue = new GuardedQueue(1000);
	private static Thread spsThread = new Thread() {
		@Override
		public void run() {
			while (true) {
				flushSitePlanStatusToOIE();
			}
		}
	};
	static {
		spsThread.start();
	}

	/**
	 * Flushes Site Plan Status to OIE
	 */
	public static void flushSitePlanStatusToOIE() {
		SCATS.SitePlanStatusStruct plan = (SCATS.SitePlanStatusStruct) _queue.get();
		_log.debug("SitePlanStatus Recieved For Site: " + plan.siteId);
		itransport.SitePlanStatusStruct glide_plan = new itransport.SitePlanStatusStruct(plan.siteId, plan.planNos,
				plan.planNos, plan.locks);
		_log.info("GI Sending SitePlanStatus to OIE: " + glide_plan.toString().replace("\n", ""));
		short result = CorbaClientOIE.GO_SitePlanStatusEvent(glide_plan);
		if (result == GlobalVars.SUCCESS) {
			_log.debug("Sending SitePlanStatus to OIEngine  Success");
		}
	}

	public static boolean isReady() {
		return _ready;
	}

	/**
	 * Starts a thread to monitor incoming site plan status
	 */
	public static void init() {
		try {
			pullSupplier = CorbaChannelUtil.createStructuredProxyPullSupplier("SitePlanStatusEventChannel");

			_ready = true;
			if (_ready) {
				Thread d = new Thread(new Runnable() {
					@Override
					public void run() {
						while (_ready) {
							try {
								org.omg.CORBA.Any data = pullSupplier.pull_structured_event().remainder_of_body;
								// set the current message time
								GlideInterfaceLinksMonitor.setLatestMessageTime(System.currentTimeMillis());
								SCATS.SitePlanStatusStruct plan = SCATS.SitePlanStatusStructHelper.extract(data); // *YL*
																													// 041201
								_queue.put(plan);
							} catch (Exception e) {
								_log.error("Error in pull_structured_event", e);
								disconnect();
							}
						}
					}
				});
				d.start();
			} // if
		} catch (Exception e) {
			_log.error("Error in createStructuredProxyPullSupplier", e);
			disconnect();
		}
	}

	private static void disconnect() {
		_ready = false;
		CorbaChannelUtil.cleanup(pullSupplier);
	}

}
