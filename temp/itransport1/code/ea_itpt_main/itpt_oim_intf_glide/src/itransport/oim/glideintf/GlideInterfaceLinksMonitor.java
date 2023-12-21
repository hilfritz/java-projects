package itransport.oim.glideintf;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Monitors Links between Glide&OIE and Glide&Scats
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

public class GlideInterfaceLinksMonitor {

	private static boolean _init;
	private static Logger _log = Logger.getLogger(GlideInterfaceLinksMonitor.class);
	private static long _scatsLinkDownTime;
	private static long _scatsLinkUpTime;
	private static long _scatsMessageTime;
	private static boolean _scatsLinkStatus;
	private static boolean _oieLinkStatus;
	private static long _oieLinkDownTime;

	public GlideInterfaceLinksMonitor() {
	}

	public static boolean isInit() {
		return _init;
	}

	public static void setInit(boolean init) {
		_init = init;
	}

	/**
	 * Returns GlideScats LinkDown Time
	 * 
	 * @return
	 */
	public static long getLinkDownTime() {
		return _scatsLinkDownTime;
	}

	/**
	 * Sets GlideScats LinkDown Time
	 * 
	 * @param linkDownTime
	 */
	public static void setLinkDownTime(long linkDownTime) {
		// if status is true then set time to avoid repeated setting of down time
		if (_scatsLinkStatus) {
			_scatsLinkDownTime = linkDownTime;
		}
	}

	/**
	 * Returns GlideScats LinkUp Time
	 * 
	 * @return
	 */
	public static long getLinkUpTime() {
		return _scatsLinkUpTime;
	}

	/**
	 * Sets GlideScats LinkUp Time
	 * 
	 * @param linkUpTime
	 */
	public static void setLinkUpTime(long linkUpTime) {
		_scatsLinkUpTime = linkUpTime;
	}

	/**
	 * Returns most recent time that GlideInterface received message from Scats
	 * 
	 * @return
	 */
	public static long getLatestMessageTime() {
		return _scatsMessageTime;
	}

	/**
	 * Sets most recent time of message received from Scats
	 * 
	 * @param latestMessageTime
	 */
	public static void setLatestMessageTime(long latestMessageTime) {
		_scatsMessageTime = latestMessageTime;
	}

	/**
	 * Returns current GlideScats Link Status
	 * 
	 * @return
	 */
	public static boolean getCurrentLinkStatus() {
		return _scatsLinkStatus;
	}

	/**
	 * Sets current GlideScats Link status
	 * 
	 * @param status
	 */
	public static void setCurrentLinkStatus(boolean status) {
		_scatsLinkStatus = status;
	}

	/**
	 * Initialises Links Monitor
	 */
	public static void init() {
		// set the message time as current time
		_log.info("Starting Interface Link Monitor...");
		Thread monitor = new Thread(new Runnable() {
			@Override
			public void run() {
				monitorLinks();
			}
		});
		monitor.start();
	}

	/**
	 * Starts Monitoring Links
	 */
	public static void monitorLinks() {

		_scatsMessageTime = System.currentTimeMillis();
		_log.info("Interface Link Monitor Started");
		_scatsLinkStatus = true;
		_oieLinkStatus = true;
		_init = true;
		while (true) {
			// monitor glidescats link
			try {
				monitorScatsLink();
			} catch (Exception e) {
				_log.error(e);
			}
			// monitor glideoie link
			try {
				monitorOIELink();
			} catch (Exception e) {
				_log.error(e);
			}
			// monitor links at every 10 seconds
			try {
				Thread.sleep(Configs.getLinksMonitorPeriod() * 1000);
			} catch (InterruptedException ie) {
				_log.error(ie);
			}
		}
	}

	/**
	 * Monitors GlideScats Link
	 */
	public static void monitorScatsLink() {

		long timeDifference = (System.currentTimeMillis() - _scatsMessageTime) / 1000;
		if (timeDifference >= Configs.getScatsMessageTimeLimit()) {
			_log.info("No Data From SCATS For 2 min, Checking LinkStatus with getRegionList()");
			SCATS.StringSeqHolder regionNames = new SCATS.StringSeqHolder();
			short result = CorbaClientScats.getRegionList(regionNames);
			if (result == GlobalVars.SUCCESS) {
				_log.info("getRegionList() Function Success :GlideScats Link Status OK...");
			} else {
				_log.warn("getRegionList() Function Failed: GlideScats Link Down");
				handleScatsLinkDown();
			}
			// once checked set the latest message time to current time
			_scatsMessageTime = System.currentTimeMillis();
		} else {
			if (CorbaClientScats.isReady()) {
				_log.info("GlideScats Link Status OK...");
			} else {
				_log.warn("GlideScats Link Down");
			}
		}
	}

	/**
	 * Monitors GLideOIE Link
	 */
	public static void monitorOIELink() {
		short result = CorbaClientOIE.GO_Ping();
		if (result == GlobalVars.SUCCESS) {
			_oieLinkStatus = true;
			_log.info("GlideOIE Link Status OK");
		} else {
			_log.warn("GlideOIE Link Down...");
			checkForShutDown();
			_oieLinkStatus = false;
		}

	}

	/**
	 * Checks Whether OIE is down for 5 min (configurable), if then calls for
	 * GlideInterface to shut down
	 */
	public static void checkForShutDown() {
		if (_oieLinkStatus) {
			_oieLinkDownTime = System.currentTimeMillis();
		} else {
			if ((System.currentTimeMillis() - _oieLinkDownTime) / 1000 > Configs.getGlideOIERetryPeriod()) {
				_log.warn("No Response From OIEngine...");
				GlideInterface.shutDown();
			}
		}
	}

	/**
	 * Sets link status, down time and informs oiengine if GlideScats Link is down
	 */
	public static void handleScatsLinkDown() {
		// check whether the link status is already set to false, if don't do it again
		if (_scatsLinkStatus) {
			// set current link status and down time
			setCurrentLinkStatus(false);
			_scatsLinkDownTime = System.currentTimeMillis();
			// set the scats connector to false
			CorbaClientScats.setReady(false);
			// set the validation to false
			// inform oi engine
			CorbaClientOIE.GO_GLIDELinkDown();
		}
	}

}
