package itransport.oim.glideintf;

import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;
import org.omg.CosNotifyComm.StructuredPullSupplier;

import SCATS.RegionUCDStruct;
import SCATS.RegionUCDStructHelper;
import itransport.Traffic_Alert_GLIDE;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Receives UCD From Scats, Process Scats UCD and Sends to OIEngine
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

public class Glide_UCMChannel {

	private static Hashtable<String, Long> _ucdStore;
	private static Hashtable<String, Integer> _ucdTimes;
	private static boolean _ready = false;

	// ucd variables
	private static char _direction = ' ';
	private static byte _duration;
	private static int _minuteFlags;

	private static Logger _log = Logger.getLogger(Glide_UCMChannel.class);

	private static StructuredPullSupplier pullSupplier = null;

	private static GuardedQueue _queue = new GuardedQueue(1000);
	private static Thread ucdThread = new Thread() {
		@Override
		public void run() {
			while (true) {
				flushUCDToOIE();
			}
		}
	};
	static {
		ucdThread.start();
	}

	public Glide_UCMChannel() {
	}

	/**
	 * Flushes All Alarms to OIE
	 */
	public static void flushUCDToOIE() {
		byte _ssNo;
		int _saNo;

		RegionUCDStruct rucd = (RegionUCDStruct) _queue.get();
		// Vector ucdVector=new Vector();
		List<Traffic_Alert_GLIDE> ucdList = new LinkedList<Traffic_Alert_GLIDE>();
		// check whether this ucd has got any data
		if (rucd.ucdData.length > 0) {
			String _region = rucd.regionName;
			_log.debug("Recieved UCD From Scats For Region: " + _region);
			for (int i = 0; i < rucd.ucdData.length; i++) {
				_log.info("UCD Alert: " + rucd.ucdData[i].toString().replace("\n", ""));
				_ssNo = rucd.ucdData[i].ssNo;
				_saNo = rucd.ucdData[i].saNo;
				int _siteId = rucd.ucdData[i].siteId;
				_direction = rucd.ucdData[i].direction;
				_duration = rucd.ucdData[i].duration;
				_minuteFlags = rucd.ucdData[i].minuteFlags;
				if (_saNo < 0) {
					_saNo = 256 + _saNo;
				}
				String key = _siteId + "_" + _saNo + "_" + _direction;

				if (checkForOccurence(key)) {
					Hashtable<Integer, Integer> _linkIdAngleTable = GlideInterfaceBuffer.getLinkIdAngleTable();
					Integer[] link_ids = GlideInterfaceBuffer.getLinkIds(_region, _saNo);
					_log.debug("\tNumber of LinkIds: " + link_ids.length);

					if (_direction == 'X') {
						handleDirectionX(_region, _ssNo, _saNo, _siteId, link_ids, key, ucdList);
					} else {
						handleDirectionNSEW(_region, _ssNo, _saNo, _siteId, _linkIdAngleTable, link_ids, key, ucdList);
					}
				} // check for occurence
			} // for
		} // check for ucd data
			// send to oiengine
		sendToOIEngine(ucdList);
		ucdList.clear();
	}

	/**
	 * 
	 * @param key
	 * @return
	 */
	public static boolean checkForOccurence(String key) {

		boolean sendToOIE = false;
		if (_ucdStore.containsKey(key)) {
			// check whether current and last time difference is in limit
			long lastTime = (_ucdStore.get(key)).longValue();
			long presentTime = System.currentTimeMillis();
			if ((presentTime - lastTime) / 1000 < Configs.getUCDFrequency()) {
				sendToOIE = getUCDStatus(key);
			} else {
				if (_log.isDebugEnabled()) {
					_log.debug("UCD Alert: " + key + " Occured after TimeLapse" + "with CurrentTime: " + presentTime
							+ "and LastTime: " + lastTime);
				}
				updateUCDBuffer(key, 1);
			}
		} else {
			updateUCDBuffer(key, 1); // a new alert
		}
		return sendToOIE;

	}

	public static void updateUCDBuffer(String key, int num) {
		if (_log.isDebugEnabled()) {
			_log.debug("UCD Alert:" + key + " Occured: " + num + " time(s)");
		}
		_ucdStore.put(key, new Long(System.currentTimeMillis()));
		_ucdTimes.put(key, new Integer(num));
	}

	public static boolean getUCDStatus(String key) {

		boolean toOIE = false;
		// check how many times this ucd occured
		int occured = ((_ucdTimes.get(key)).intValue()) + 1;
		if (occured == Configs.getUCDOccurence()) {
			// with this it is reached limit, return true and remove from store
			if (_log.isInfoEnabled()) {
				_log.info("UCD Alert: " + key + " Occured " + occured + " times and Sending to OIE");
			}
			_ucdStore.remove(key);
			_ucdTimes.remove(key);
			toOIE = true;
		} else {
			// if it still not reached limit, update ucdStore and ucdTimes
			updateUCDBuffer(key, occured);
		}
		return toOIE;
	}

	public static void handleDirectionX(String _region, byte _ssNo, int _saNo, int _siteId, Integer[] linkIds,
			String key, List<itransport.Traffic_Alert_GLIDE> ucdList) {
		int matchingLinkId = 0;
		int tempLinkId = -1;
		for (int j = 0; j < linkIds.length; j++) {
			matchingLinkId = linkIds[j].intValue();
			if (matchingLinkId > 0 && matchingLinkId != tempLinkId) {
				itransport.Traffic_Alert_GLIDE ucd = getUCDMatch(_region, _ssNo, _saNo, _siteId, matchingLinkId);
				ucdList.add(ucd);
				tempLinkId = matchingLinkId;
			} else {
				if (_log.isInfoEnabled()) { // *YL* 041202
					_log.info("No Matching LinkId for UCDKey: " + key + " , discarding alert");
				}
			}
		} // for
	}

	public static void handleDirectionNSEW(String _region, byte _ssNo, int _saNo, int _siteId,
			Hashtable<Integer, Integer> _linkIdAngleTable, Integer[] linkIds, String key,
			List<itransport.Traffic_Alert_GLIDE> ucdList) {
		int matchingLinkId = 0;
		matchingLinkId = getMatchingLinkId(_linkIdAngleTable, linkIds, _direction);
		if (matchingLinkId > 0) {
			itransport.Traffic_Alert_GLIDE ucd = getUCDMatch(_region, _ssNo, _saNo, _siteId, matchingLinkId);
			ucdList.add(ucd);
		} else {
			if (_log.isInfoEnabled()) { // *YL* 041202
				_log.info("No Matching LinkId for UCDKey: " + key + " , discarding alert");
			}
		}
	}

	public static int getMatchingLinkId(Hashtable<Integer, Integer> _linkIdAngleTable, Integer[] linkIds,
			char direction) {
		int matchingLinkId = 0;

		for (int j = 0; j < linkIds.length; j++) {
			int link_id = linkIds[j].intValue();
			if (_log.isDebugEnabled()) { // *YL* 041202
				_log.debug("\tBuffered LinkId: " + link_id);
				// get the angle for this link_id, to check with direction
			}
			Integer integerAngle = new Integer(0);
			if (_linkIdAngleTable.containsKey(new Integer(link_id))) {
				integerAngle = _linkIdAngleTable.get(new Integer(link_id));
			}
			int angle = integerAngle.intValue();
			if (_log.isDebugEnabled()) { // *YL* 041202
				_log.debug("\tBuffered Angle: " + angle);

			}
			if (direction == 'S') {
				if ((angle >= 45) && (angle <= 135)) {
					matchingLinkId = link_id;
				}
			} else if (direction == 'W') {
				if ((angle >= 135) && (angle <= 225)) {
					matchingLinkId = link_id;
				}
			} else if (direction == 'N') {
				if ((angle >= 225) && (angle <= 315)) {
					matchingLinkId = link_id;
				}
			} else if (direction == 'E') {
				if ((angle >= 315) || (angle <= 45)) {
					matchingLinkId = link_id;
				}
			}
		}
		return matchingLinkId;
	}

	public static itransport.Traffic_Alert_GLIDE getUCDMatch(String _region, byte _ssNo, int _saNo, int _siteId,
			int linkIdMatch) {
		// return _region + "_" + _ssNo + "_" + _saNo + "_" +_siteId + "_"+ _direction+
		// "_" + _duration + "_" +String.valueOf(_minuteFlags) + "_" +linkIdMatch;
		return new itransport.Traffic_Alert_GLIDE("", "", System.currentTimeMillis(), (byte) 0, 0, _region, _ssNo,
				(short) _saNo, _siteId, String.valueOf(_direction).charAt(0), _duration, String.valueOf(_minuteFlags),
				linkIdMatch, "", ' ');

	}

	public static void sendToOIEngine(List<itransport.Traffic_Alert_GLIDE> ucdList) {
		int ucdSize = ucdList.size();
		if (ucdSize > 0) {
			if (_log.isDebugEnabled()) { // *YL* 041202
				_log.debug("\tNumber of UCD's to OIE: " + ucdSize);
			}
			try {
				itransport.Traffic_Alert_GLIDE[] alerts = ucdList.toArray(new itransport.Traffic_Alert_GLIDE[0]);

				short result = CorbaClientOIE.GO_UnusualCongestionEvent(alerts);
				if (result == GlobalVars.SUCCESS) {
					_log.info("Sending UCD to OIEngine Success");
				}
			} catch (Exception e) {
				_log.error(e);
			}
		}
	}

	public static boolean isReady() {
		return _ready;
	}

	/**
	 * Starts a thread to monitor incoming ucds
	 */
	public static void init() {
		_ucdStore = new Hashtable<String, Long>();
		_ucdTimes = new Hashtable<String, Integer>();

		try {
			pullSupplier = CorbaChannelUtil.createStructuredProxyPullSupplier("UnusualCongestionEventChannel");

			_ready = true;
			if (_ready) {
				Thread d = new Thread(new Runnable() {
					@Override
					public void run() {
						while (_ready) {
							try {
								org.omg.CORBA.Any data = pullSupplier.pull_structured_event().remainder_of_body;
								GlideInterfaceLinksMonitor.setLatestMessageTime(System.currentTimeMillis());
								RegionUCDStruct rucd = RegionUCDStructHelper.extract(data); // *YL* 041201
								_queue.put(rucd);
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
