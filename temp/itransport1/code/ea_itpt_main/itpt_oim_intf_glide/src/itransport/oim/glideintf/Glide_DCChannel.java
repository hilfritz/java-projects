package itransport.oim.glideintf;

import org.apache.log4j.Logger;
import org.omg.CosNotifyComm.StructuredPullSupplier;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Recieves Detector Counts From Scats and Send to OIEngine
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author Ravi
 * @version 1.0, 12 Jun 2003
 */

public class Glide_DCChannel {

	private static boolean _ready = false;

	private static boolean _sendDetCounts;
	private static StructuredPullSupplier pullSupplier = null;

	private static Logger _log = Logger.getLogger(Glide_DCChannel.class);

	private static GuardedQueue _queue = new GuardedQueue(1000);
	private static Thread dcThread = new Thread() {
		@Override
		public void run() {
			while (true) {
				itransport.SiteDetectorCountStruct detCounts = (itransport.SiteDetectorCountStruct) _queue.get(); // get

				short result = CorbaClientOIE.GO_DetectorCountEvent(detCounts); // and send to OIE
				if (result == GlobalVars.SUCCESS) {
					_log.debug("Send DetCounts to OIEngine For Site :" + detCounts.siteId);
				} else {
					_log.error("Failed, Send DetCounts to OIEngine For Site :" + detCounts.siteId);
				}
			} // while
		}
	};
	static {
		dcThread.start();
	}

	public Glide_DCChannel() {
	}

	private static void pullDetectorCounts() {

		// not needed as it comes every 15 minutes, to avoid any delay in pull
		// GlideInterfaceLinksMonitor.setLatestMessageTime(System.currentTimeMillis());
		// Somehow all detector counts are not pushed through channel by scats,
		// so use pull consumer, glideinterface will pull det counts-23/06/04
		// public void push(org.omg.CORBA.Any data) throws Disconnected {
		while (_ready) {
			try {
				org.omg.CORBA.Any data = pullSupplier.pull_structured_event().remainder_of_body;
				SCATS.SiteDetectorCountStruct det = SCATS.SiteDetectorCountStructHelper.extract(data); // *YL* 041201

				_log.debug("DetCounts Recieved For Site : " + det.siteId);

				itransport.DetectorCountStruct[] glide_det_count = new itransport.DetectorCountStruct[det.detCounts.length];
				for (int i = 0; i < det.detCounts.length; i++) {
					_log.debug("\tDet ID: " + det.detCounts[i].detId);
					_log.debug("\tDet Count: " + det.detCounts[i].detCount);

					// Build data and transform the count from UNSIGNED SHORT to an integer value
					// -1 unsigned short is in fact 65535
					int count = ((det.detCounts[i].detCount << 1) >> 1) & 0xffff;
					if (count == 65535) {
						count = 2047;

					} else if (count == 65534) {
						count = 2046;

					} else if (count > 2047) {
						_log.warn("Detector count value should not be higher then 2047 !!! Recieved : " + count);
						count = 2046;
					}
					glide_det_count[i] = new itransport.DetectorCountStruct(det.detCounts[i].detId, (short) count);

				}

				itransport.SiteDetectorCountStruct glide_det = new itransport.SiteDetectorCountStruct(det.siteId,
						glide_det_count); // *YL* 041201
				if (_sendDetCounts) {
					_queue.put(glide_det); // put into buffer
				}
			} catch (Exception e) {
				_log.error("Error in pullDetectorCounts", e);
				disconnect();
			}
		}
	}

	public static boolean isReady() {
		return _ready;
	}

	/**
	 * Starts a thread to monitor incoming detector counts
	 */
	public static void init() {
		if (Configs.sendDetCountsToOIE().equals("true")) {
			_sendDetCounts = true;
		}

		try {
			pullSupplier = CorbaChannelUtil.createStructuredProxyPullSupplier("DetectorCountEventChannel");

			_ready = true;
			if (_ready) {
				Thread detchannel = new Thread(new Runnable() {
					@Override
					public void run() {
						pullDetectorCounts();
					}
				});
				detchannel.start();
			}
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
