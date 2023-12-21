package itransport.oim.glideintf;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;
import org.omg.CosNotifyComm.StructuredPullSupplier;

import SCATS.SMStruct;
import SCATS.SMStructHelper;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Receives Strategic Monitor Data From Scats and Sends to OIEngine
 * after Processing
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

public class Glide_SMChannel {

	private static boolean _ready = false;
	private static int _timesSMD;

	private static Logger _log = Logger.getLogger(Glide_SMChannel.class);

	private static Hashtable<String, Integer> _smdLogTable;

	// to enable/disable printing to screen
	private static StructuredPullSupplier pullSupplier = null;

	private static GuardedQueue _queue = new GuardedQueue(1000);
	private static Thread smThread = new Thread() {
		@Override
		public void run() {
			while (true) {
				flushSMDToOIE();
			}
		}
	};
	static {
		smThread.start();
	}

	public Glide_SMChannel() {
	}

	/**
	 * Flushes All SMDs to OIE
	 */
	public static void flushSMDToOIE() {
		short _salkNo;
		byte _saLevelDS;
		int _siteId;
		int _phaseTime;
		int _saLevelVO;

		SMStruct smStruct = (SMStruct) _queue.get();
		List<itransport.LinkSAVStruct> list = new LinkedList<itransport.LinkSAVStruct>();

		_log.debug("\tSMD Recieved from Scats :" + smStruct.toString());

		String _region = smStruct.regionName;
		byte _subSystemNo = smStruct.header.ssNo;
		byte _systemPlanNo = getSystemPlanNo(smStruct.header.byte9);
		byte _linkPlanNo = getLinkPlanNo(smStruct.header.byte9);
		short _nominalCycleTime = smStruct.header.nomCL;
		long _smdDateTime = getSMDDateTime(smStruct.header.byte3, smStruct.header.byte4, smStruct.header.byte5,
				smStruct.header.byte6, smStruct.header.byte7);

		_log.debug("\t SMD Recieved For Region :" + _region + " and SubSys :" + _subSystemNo);

		_log.debug("\t SMD Details :" + smStruct.toString());

		int size = 0;
		int salkLength = smStruct.salkData.length;
		for (int j = 0; j < salkLength; j++) {
			byte saorlk = getSALK(smStruct.salkData[j].byte6);
			byte sgroup = getSignalGroup(smStruct.salkData[j].byte7);
			if ((saorlk == 0) && (sgroup == 0)) {
				size = size + 1;
			}
		}
		itransport.SADSStruct[] sads = new itransport.SADSStruct[size];
		_log.debug("\t Date and Time of SMD :" + new java.util.Date(_smdDateTime));
		_log.debug("\t Length of SMLK :" + salkLength);
		_log.debug("\t Size of SADSStruct :" + size);
		_log.debug("\t Cycle Time :" + _nominalCycleTime);
		_log.debug("\t Sub System :" + _subSystemNo);

		// Build the structure to be send to oiengine
		int filter = 0;
		String key = _region + "_" + _subSystemNo;
		boolean _linkSaVs = checkForOccurence(key);

		for (int i = 0; i < salkLength; i++) {

			byte saorlk = getSALK(smStruct.salkData[i].byte6);
			byte sgroup = getSignalGroup(smStruct.salkData[i].byte7);
			_log.debug("\t SA/LK Record " + (i + 1));
			if ((saorlk == 0) && (sgroup == 0)) {
				_siteId = smStruct.salkData[i].siteId;
				_salkNo = smStruct.salkData[i].salkNo;
				_phaseTime = smStruct.salkData[i].phaseTime;
				if (_phaseTime < 0) {
					_phaseTime = 256 + _phaseTime;
				}
				String bitMask = getBitMask(smStruct.salkData[i].byte1);

				// calculate worst DS and and salevel VO
				_saLevelVO = 0;
				_saLevelDS = 0;
				float _tempSaVo = 0.0f;
				int lastLinkId = 0;
				int laneLength = smStruct.salkData[i].laneData.length;

				for (int k = 0; k < laneLength; k++) {
					byte currentDS = smStruct.salkData[i].laneData[k].ds;
					if (currentDS > _saLevelDS) {
						_saLevelDS = currentDS;
					}
					if (_linkSaVs) {
						int vo = getVoVk(smStruct.salkData[i].laneData[k].volume);
						int detLinkId = getDetLinkId(_region, _salkNo, k);
						float VO = vo * ((float) _nominalCycleTime / _phaseTime);
						if (detLinkId > 0) {
							if (detLinkId != lastLinkId) {
								// first record
								if (k == 0) {
									if (laneLength - k == 1) {
										itransport.LinkSAVStruct sa = new itransport.LinkSAVStruct(detLinkId,
												(byte) _salkNo, (int) VO);
										list.add(sa);
										// saveLinkStruct(linkVector, detLinkId, _salkNo, VO);
									}
								} else {
									// means last cycle is end of link structure
									if (lastLinkId > 0) {
										itransport.LinkSAVStruct sa = new itransport.LinkSAVStruct(lastLinkId,
												(byte) _salkNo, (int) _tempSaVo);
										list.add(sa);
										// saveLinkStruct(linkVector, lastLinkId, _salkNo, _tempSaVo);
									}
									// if it is the one & last record for this sa
									if (laneLength - k == 1) {
										itransport.LinkSAVStruct sa = new itransport.LinkSAVStruct(detLinkId,
												(byte) _salkNo, (int) VO);
										list.add(sa);
										// saveLinkStruct(linkVector, detLinkId, _salkNo, VO);
									}
								}
								_tempSaVo = VO;
							} // detlinkId
							else {
								_tempSaVo = _tempSaVo + VO;
								// if it is a last record in the lane construct link volume
								if (laneLength - k == 1) {
									itransport.LinkSAVStruct sa = new itransport.LinkSAVStruct(detLinkId,
											(byte) _salkNo, (int) _tempSaVo);
									list.add(sa);
									// saveLinkStruct(linkVector, detLinkId, _salkNo, _tempSaVo);
								}
							}
							lastLinkId = detLinkId;
						} else {
							// may be LinkId is zero for same sa for different det
							if (lastLinkId > 0) {
								itransport.LinkSAVStruct sa = new itransport.LinkSAVStruct(lastLinkId, (byte) _salkNo,
										(int) _tempSaVo);
								list.add(sa);
								// saveLinkStruct(linkVector, lastLinkId, _salkNo, _tempSaVo);
								// set last LinkId to zero
								lastLinkId = 0;
							}
						}
					} // if check for occurence
				} // inner for
				_saLevelVO = (int) _tempSaVo;
				if (_log.isDebugEnabled()) {
					_log.debug("\t\t BitMaskOfLanes :" + bitMask);
					_log.debug("\t\t SALKNO :" + _salkNo);
					_log.debug("\t\t SiteId :" + _siteId);
					_log.debug("\t\t PhaseTime :" + _phaseTime);
					_log.debug("\t\t Worst DS :" + _saLevelDS);
					if (_linkSaVs) {
						_log.debug("\t\t VO SUM For Statstical :" + _saLevelVO);
					}
				}

				// sads structure
				sads[filter] = new itransport.SADSStruct((byte) _salkNo, _saLevelDS);
				filter = filter + 1;
			} // saorlk condition
		} // outer for

		itransport.LinkSAVStruct[] link = list.toArray(new itransport.LinkSAVStruct[0]);

		itransport.SSSMDStruct[] sssMD = new itransport.SSSMDStruct[1];
		sssMD[0] = new itransport.SSSMDStruct(_subSystemNo, _systemPlanNo, _linkPlanNo, _nominalCycleTime, sads, link);
		// construct itransport RegionSMDStruct
		itransport.RegionSMDStruct sm = new itransport.RegionSMDStruct(_region, _smdDateTime, sssMD);
		short result = CorbaClientOIE.GO_StrategicMonitorEvent(sm);

		if (_log.isDebugEnabled()) {
			_log.debug("GI Sending SMD to OIE :" + sm.toString());
			if (result == GlobalVars.SUCCESS) {
				_log.debug("Sending SMD to OIEngine  Success");
			}
		}
		list.clear();
	}

	/**
	 * Checks how many times current ucd occured and retruns true if it is 6th time
	 * 
	 * @param key
	 * @return
	 */
	public static boolean checkForOccurence(String key) {
		boolean _linkSaVs = false;
		if (_smdLogTable.containsKey(key)) {
			// get the number of occurences
			Integer num = (_smdLogTable.get(key));
			int numTimes = num.intValue();
			int occured = numTimes + 1;
			if (occured == _timesSMD) {
				// with this it is 6, return true and remove this from table
				_log.info("SMD Occured 6 times For this Region & SubSystem");
				_smdLogTable.remove(key);
				_linkSaVs = true;
			} else {
				_smdLogTable.put(key, new Integer(occured));
			}
		} else {
			// add this as new key
			_smdLogTable.put(key, new Integer(1));
			_linkSaVs = false;
		}
		return _linkSaVs;
	}

	/**
	 * Converts binary value to int value and returns the int value to caller
	 * 
	 * @param decimal
	 * @param req
	 * @return
	 */
	public static String getValue(byte decimal, int req) {
		if ((req >= 0) && (req <= 8)) {
			decimal = (byte) (decimal & (0xff >> (8 - req)));
		}
		if ((decimal & 0x80) == 0) {
			return "" + decimal;
		} else {
			return "" + (256 + decimal);
		}
	}

	/**
	 * Returns the bitmask of lanes
	 * 
	 * @param bitMask
	 * @return
	 */
	public static String getBitMask(byte bitMask) {
		String mask = "";
		mask = Integer.toBinaryString(bitMask & 0x0F);
		return mask;
	}

	/**
	 * Process binary data and returns int value as the system plan number
	 */

	public static byte getSystemPlanNo(byte nine) {
		return (byte) ((nine & 0x0F) + 1);
	}

	/**
	 * Process binary data and returns int value as the link plan number
	 */
	public static byte getLinkPlanNo(byte nine) {
		return (byte) (((nine & 0x70) >> 4) + 1);
	}

	/**
	 * Returns Strategic Approach value
	 * 
	 * @param six
	 * @return
	 */
	public static byte getSALK(byte six) {
		return (byte) ((six & 0x20) >> 6);
	}

	public static byte getSignalGroup(byte seven) {
		return (byte) ((seven & 0x80) >> 7);
	}

	public static int getVoVk(short bitMask) {
		return (bitMask & 0xFF);
	}

	/**
	 * Gets linkId for corresnponding det based on SA,Region from InterfaceBuffer
	 * 
	 * @param region
	 * @param salkNo
	 * @param k
	 * @return
	 */
	public static int getDetLinkId(String region, short salkNo, int k) {

		// Number of Detectors and VO's and their order must and should be same
		Integer[] det_ids = GlideInterfaceBuffer.getDetIds(region, salkNo);
		byte det = 0;
		if (det_ids.length > k) {
			Integer detector = det_ids[k];
			// need to check for null, because of inconsistencies in detectors
			if (detector != null) {
				det = (byte) detector.intValue();
			}
		}
		int detLinkId = 0;
		if (det > 0) {
			detLinkId = GlideInterfaceBuffer.getDetLinkId(region, salkNo, det);
		}
		if (_log.isDebugEnabled()) { // *YL* 041202
			_log.debug("\t LinkId For SALK :" + salkNo + " and Detector:" + det + " is " + detLinkId);
		}
		return detLinkId;
	}

	/**
	 * Returns SMD Date and Time
	 * 
	 * @param year
	 * @param month
	 * @param day
	 * @param hour
	 * @param min
	 * @return
	 */
	public static long getSMDDateTime(byte year, byte month, byte day, byte hour, byte min) {

		return getLongFormatDate(year, getValue(month, 4), getValue(day, 5), getValue(hour, 5), getValue(min, 6));
	}

	/**
	 * Returns Date&Time in long format
	 * 
	 * @param year
	 * @param month
	 * @param day
	 * @param hour
	 * @param min
	 * @return
	 */
	public static long getLongFormatDate(int year, String month, String day, String hour, String min) {
		long formatedDate = 0;
		String sec = "00";

		year = year + 1900;
		if (month.length() < 2) {
			month = "0" + month;
		}
		if (day.length() < 2) {
			day = "0" + day;
		}
		if (hour.length() < 2) {
			hour = "0" + hour;
		}
		if (min.length() < 2) {
			min = "0" + min;
		}

		try {
			formatedDate = getDateTime(day + month + year + hour + min + sec);
		} catch (Exception e) {
			_log.error(e);
		}
		return formatedDate;
	}

	/**
	 * Converts Date&Time from String to Long and returns
	 * 
	 * @param rptDate
	 * @return
	 */
	public static long getDateTime(String rptDate) { // ddmmyyyyhhmmss
		SimpleDateFormat df = new SimpleDateFormat("ddMMyyyyHHmmss");
		try {
			return df.parse(rptDate).getTime();
		} catch (ParseException e) {
			_log.error(e);
			return 0L;
		}
	}

	public static boolean isReady() {
		return _ready;
	}

	/**
	 * Starts a thread to monitor incoming ucds
	 */
	public static void init() {
		_timesSMD = Configs.getSMDOccurence();
		_smdLogTable = new Hashtable<String, Integer>();

		try {
			pullSupplier = CorbaChannelUtil.createStructuredProxyPullSupplier("StrategicMonitorEventChannel");

			_ready = true;
			if (_ready) {
				Thread smdchannelThread = new Thread(new Runnable() {
					@Override
					public void run() {
						// public void push(org.omg.CORBA.Any data) throws Disconnected {
						while (_ready) {
							try {
								org.omg.CORBA.Any data = pullSupplier.pull_structured_event().remainder_of_body;
								// set the current message time
								GlideInterfaceLinksMonitor.setLatestMessageTime(System.currentTimeMillis());
								SMStruct smStruct = SMStructHelper.extract(data); // *YL* 041201
								_queue.put(smStruct);
							} catch (Exception e) {
								_log.error("Error in pull_structured_event", e);
								disconnect();
							}
						}
					}
				});
				smdchannelThread.start();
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
