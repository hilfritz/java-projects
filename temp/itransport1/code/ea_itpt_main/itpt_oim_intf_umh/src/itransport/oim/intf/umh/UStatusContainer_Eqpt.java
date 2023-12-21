package itransport.oim.intf.umh;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Properties;

import org.omg.CORBA.SystemException;

/**
 * <p>
 * Title: UMH Interface
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2004
 * </p>
 * <p>
 * Company: ST Electronics (Info-Comm Systems) Pte Ltd
 * </p>
 * 
 * @author Tok Meng Yong
 * @version 6.2
 */

public class UStatusContainer_Eqpt extends UStatusContainer {

	private static ULogger _log = ULogger.getLogger(UStatusContainer_Eqpt.class);
	// default values for eqpt code (also double up as the keys for initialising the eqpt code values from a Properties
	// object)
	protected static String eqpStatusCode_emasi = "emasi";
	protected static String eqpStatusCode_emas = "emas";
	protected static String eqpStatusCode_glidei = "glidei";
	protected static String eqpStatusCode_glide = "glide";
	protected static String eqpStatusCode_emasLink = "EMASLINK";
	protected static String eqpStatusCode_glideLink = "GLIDELINK";
	protected static String eqpStatusCode_sms = "SMSSERVICE";
	protected static String eqpStatusCode_staging = "STAGING";
	protected static String eqpStatusCode_eaLink = "EALINK";
	protected static String eqpStatusCode_pgsLink = "PGSLINK";
	protected static String eqpStatusCode_ea = "ea";
	protected static String eqpStatusCode_pgs = "pgs";
	protected static String eqpStatusCode_eai = "eai";
	protected static String eqpStatusCode_stLink = "STLINK";
	protected static String eqpStatusCode_st = "st";
	protected static String eqpStatusCode_sti = "sti";
	protected static String eqpStatusCode_tcsLink = "TCSLINK";

	// default interval(msec) between each reception of staging server status
	protected static final long DEF_STGSVRSTATUS_INTERVAL = 3000L;

	protected final Hashtable<String, Boolean> _lastStatusSent = new Hashtable<String, Boolean>(); // store the last
																									// status sent to
																									// UMH

	public UStatusContainer_Eqpt() {
	}

	public void initEqptCode(Properties props) {
		eqpStatusCode_emasi = (props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_EMASINTLINK, eqpStatusCode_emasi));
		eqpStatusCode_emas = (props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_EMASEXTLINK, eqpStatusCode_emas));
		eqpStatusCode_glidei = (props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_GLIDEINTLINK, eqpStatusCode_glidei));
		eqpStatusCode_glide = (props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_GLIDEEXTLINK, eqpStatusCode_glide));
		eqpStatusCode_emasLink = (props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_EMASLINK, eqpStatusCode_emasLink));
		eqpStatusCode_glideLink = (props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_GLIDELINK, eqpStatusCode_glideLink));
		eqpStatusCode_sms = (props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_SMSSERVICE, eqpStatusCode_sms));
		eqpStatusCode_staging = (props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_STAGING, eqpStatusCode_staging));
		eqpStatusCode_eaLink = (props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_EALINK, eqpStatusCode_eaLink));
		eqpStatusCode_eai = (props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_EAINTLINK, eqpStatusCode_eai));
		eqpStatusCode_ea = (props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_EAEXTLINK, eqpStatusCode_ea));
		eqpStatusCode_pgsLink = (props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_PGSLINK, eqpStatusCode_pgsLink));
		eqpStatusCode_pgs = (props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_PGSEXTLINK, eqpStatusCode_pgs));
		eqpStatusCode_tcsLink = (props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_TCSLINK, eqpStatusCode_tcsLink));
	}

	/**
	 * Clear all status information from the underlying hashtable, so that incoming status for each equipment will be
	 * treated as initial status Currently same implementation as clear()
	 */
	protected synchronized void resetInitStatusSending() {
		_hashtable.clear();
		_lastStatusSent.clear();
		_log.debug("", "****************InitStatusSending flag reset*****************", 0);
	}

	/**
	 * Keeps track of the last status for each equipment that has been sent to UMH Will be invoked when
	 * ITPT_UMH_EQPSTATUS is executed successfully
	 * 
	 * @param map
	 *            list of status just sent to UMH
	 */
	public synchronized void updateLastSentStatus(Map map) {
		_lastStatusSent.putAll(map);
	}

	/**
	 * Update the status of the list of monitored equipment, and add to send buffer if status has changed or initial
	 * status is received
	 * 
	 * @param map
	 *            Map object containing a list of status received
	 */
	public synchronized void updateStatus(Map map) {
		// check whether receiving initial status for EMAS link, GLIDE link, SMS service, Staging Server
		boolean initStatus_EMASLINK = isInitStatus(eqpStatusCode_emasLink);
		boolean initStatus_GLIDELINK = isInitStatus(eqpStatusCode_glideLink);
		boolean initStatus_SMSSERVICE = isInitStatus(eqpStatusCode_sms);
		boolean initStatus_STAGING = isInitStatus(eqpStatusCode_staging);
		boolean initStatus_EALINK = isInitStatus(eqpStatusCode_eaLink);
		boolean initStatus_PGSLINK = isInitStatus(eqpStatusCode_pgsLink);
		boolean initStatus_STLINK = isInitStatus(eqpStatusCode_stLink);
		boolean initStatus_TCSLINK = isInitStatus(eqpStatusCode_tcsLink);

		_log.debug("", "Content of StatusContainerEqpt: " + _hashtable.toString(), 1111);
		_log.debug("", "Content of LastStatusSent: " + _lastStatusSent.toString(), 1111);

		// get old combined status for EMAS link, GLIDE link, SMS service, Staging Server
		String[] keys_EMASLINK = { eqpStatusCode_emas, eqpStatusCode_emasi }; // constituent status for EMAS link
																				// combined status
		String[] keys_GLIDELINK = { eqpStatusCode_glide, eqpStatusCode_glidei }; // constituent status for GLIDE link
																					// combined status
		String[] keys_SMSSERVICE = { eqpStatusCode_sms }; // constituent status for SMS service combined status
		String[] keys_STAGING = { eqpStatusCode_staging }; // constituent status for Staging server combined status
		String[] keys_EALINK = { eqpStatusCode_ea, eqpStatusCode_eai };
		String[] keys_PGSLINK = { eqpStatusCode_pgs, eqpStatusCode_eai };
		String[] keys_STLINK = { eqpStatusCode_st, eqpStatusCode_sti };
		String[] keys_TCSLINK = { eqpStatusCode_tcsLink };
		boolean oldStatus_EMASLINK = getCombinedStatus(keys_EMASLINK);
		boolean oldStatus_GLIDELINK = getCombinedStatus(keys_GLIDELINK);
		boolean oldStatus_SMSSERVICE = getCombinedStatus(keys_SMSSERVICE);
		boolean oldStatus_STAGING = getCombinedStatus(keys_STAGING);
		boolean oldStatus_EALINK = getCombinedStatus(keys_EALINK);
		boolean oldStatus_PGSLINK = getCombinedStatus(keys_PGSLINK);
		boolean oldStatus_STLINK = getCombinedStatus(keys_STLINK);
		boolean oldStatus_TCSLINK = getCombinedStatus(keys_TCSLINK);

		// insert new set of status
		_hashtable.putAll(map);
		_log.debug("", "Put into StatusContainerEqpt: " + map.toString(), 1111);
		_log.debug("", "Content of StatusContainerEqpt: " + _hashtable.toString(), 1111);

		// get current combined status for EMAS link, GLIDE link, SMS service, Staging Server
		boolean curStatus_EMASLINK = getCombinedStatus(keys_EMASLINK);
		boolean curStatus_GLIDELINK = getCombinedStatus(keys_GLIDELINK);
		boolean curStatus_SMSSERVICE = getCombinedStatus(keys_SMSSERVICE);
		boolean curStatus_STAGING = getCombinedStatus(keys_STAGING);
		boolean curStatus_EALINK = getCombinedStatus(keys_EALINK);
		boolean curStatus_PGSLINK = getCombinedStatus(keys_PGSLINK);
		boolean curStatus_STLINK = getCombinedStatus(keys_STLINK);
		boolean curStatus_TCSLINK = getCombinedStatus(keys_TCSLINK);

		// get current tristate combined status for EMAS link, GLIDE link, SMS service, Staging Server
		TriState curStatus_TriState_EMASLINK = getCombinedTriStateStatus(keys_EMASLINK);
		TriState curStatus_TriState_GLIDELINK = getCombinedTriStateStatus(keys_GLIDELINK);
		TriState curStatus_TriState_SMSSERVICE = getCombinedTriStateStatus(keys_SMSSERVICE);
		TriState curStatus_TriState_STAGING = getCombinedTriStateStatus(keys_STAGING);
		TriState curStatus_TriState_EALINK = getCombinedTriStateStatus(keys_EALINK);
		TriState curStatus_TriState_PGSLINK = getCombinedTriStateStatus(keys_PGSLINK);
		TriState curStatus_TriState_STLINK = getCombinedTriStateStatus(keys_STLINK);
		TriState curStatus_TriState_TCSLINK = getCombinedTriStateStatus(keys_TCSLINK);

		// update combined status for EMAS link, GLIDE link if ext or int link status is received
		if (!TriState.isUndefined(curStatus_TriState_EMASLINK))
			_hashtable.put(eqpStatusCode_emasLink, Boolean.valueOf(curStatus_EMASLINK));
		if (!TriState.isUndefined(curStatus_TriState_GLIDELINK))
			_hashtable.put(eqpStatusCode_glideLink, Boolean.valueOf(curStatus_GLIDELINK));
		if (!TriState.isUndefined(curStatus_TriState_EALINK))
			_hashtable.put(eqpStatusCode_eaLink, Boolean.valueOf(curStatus_EALINK));
		if (!TriState.isUndefined(curStatus_TriState_PGSLINK))
			_hashtable.put(eqpStatusCode_pgsLink, Boolean.valueOf(curStatus_PGSLINK));
		if (!TriState.isUndefined(curStatus_TriState_STLINK))
			_hashtable.put(eqpStatusCode_stLink, Boolean.valueOf(curStatus_STLINK));

		// analyse current set of status for all equipment & determine whether there is a need to send status to UMH
		int statusCount = 8; // currently only 4 types of equipment status are monitored
		StatusHolder[] statusHolders = new StatusHolder[statusCount];
		statusHolders[0] = new StatusHolder(eqpStatusCode_emasLink, curStatus_TriState_EMASLINK, initStatus_EMASLINK,
				(oldStatus_EMASLINK ^ curStatus_EMASLINK));
		statusHolders[1] = new StatusHolder(eqpStatusCode_glideLink, curStatus_TriState_GLIDELINK,
				initStatus_GLIDELINK, (oldStatus_GLIDELINK ^ curStatus_GLIDELINK));
		statusHolders[2] = new StatusHolder(eqpStatusCode_sms, curStatus_TriState_SMSSERVICE, initStatus_SMSSERVICE,
				(oldStatus_SMSSERVICE ^ curStatus_SMSSERVICE));
		statusHolders[3] = new StatusHolder(eqpStatusCode_staging, curStatus_TriState_STAGING, initStatus_STAGING,
				(oldStatus_STAGING ^ curStatus_STAGING));
		statusHolders[4] = new StatusHolder(eqpStatusCode_eaLink, curStatus_TriState_EALINK, initStatus_EALINK,
				(oldStatus_EALINK ^ curStatus_EALINK));
		statusHolders[5] = new StatusHolder(eqpStatusCode_pgsLink, curStatus_TriState_PGSLINK, initStatus_PGSLINK,
				(oldStatus_PGSLINK ^ curStatus_PGSLINK));
		statusHolders[6] = new StatusHolder(eqpStatusCode_stLink, curStatus_TriState_STLINK, initStatus_STLINK,
				(oldStatus_STLINK ^ curStatus_STLINK));
		statusHolders[7] = new StatusHolder(eqpStatusCode_tcsLink, curStatus_TriState_TCSLINK, initStatus_TCSLINK,
				(oldStatus_TCSLINK ^ curStatus_TCSLINK));

		HashMap statusSent = handleStatus(statusHolders);
		if (statusSent.size() > 0)
			_log.debug("", "Status to send to UMH = " + statusSent.toString(), 0);
	}

	/**
	 * Handle the list of status received, add to send buffer if status have changed or initial status is received.
	 * Update existing status in buffer if the initial status is still in the buffer
	 * 
	 * @param statusHolders
	 *            array of StatusHolders containing information on the status that are received
	 * @return hashmap containing the status that have changed (i.e. initial status, up->down, down->up)
	 */
	protected HashMap handleStatus(StatusHolder[] statusHolders) {
		HashMap statusSent = new HashMap();
		int statusCount = statusHolders.length;
		for (int i = 0; i < statusCount; i++) {
			_log.debug("", statusHolders[i].toString(), 1111);
			try {
				if ((!TriState.isUndefined(statusHolders[i].currentStatus))
						&& ((statusHolders[i].initStatus) || (statusHolders[i].statusChanged))) {
					itransport.oim.intf.umh.corba.EqptStatus eqpStatus = new itransport.oim.intf.umh.corba.EqptStatus();
					eqpStatus.DetDateTime = System.currentTimeMillis();
					eqpStatus.EqptCode = statusHolders[i].eqpStatusCode;
					eqpStatus.Status = (TriState.isTrue(statusHolders[i].currentStatus) ? true : false);

					if (!_lastStatusSent.containsKey(statusHolders[i].eqpStatusCode)) {
						// status for the eqpt has not been sent to UMH yet, may be in the buffer
						ULocator.getInstance().bufferManager.getDBBufferOutEqpStatus().conditionalPutInitial(eqpStatus);
					} else {
						// status for the eqpt has been sent to UMH prior to this
						ULocator.getInstance().bufferManager.getDBBufferOutEqpStatus().conditionalPut(eqpStatus);
					}
					statusSent.put(statusHolders[i].eqpStatusCode, Boolean.valueOf(eqpStatus.Status));
				}
			} catch (SQLException ex) {
				_log.exception(ex);
			}
		}
		return statusSent;
	}

	/**
	 * Get the TriState status of the specified equipment
	 * 
	 * @param key
	 *            equipment code whose status is to be fetched
	 * @return TriState object containing the current state of the specified equipment
	 */
	public synchronized TriState getStatus(String key) {
		Object value = null;
		try {
			value = super.getValue(key);
		} catch (KeyNotFoundException ex1) {
			// expected exception when key is not found in hashtable, i.e. when the status has not been updated prior to
			// this
		} catch (Exception ex) {
			_log.warn("Get current equipment status error. EqpCode=" + key, ex.toString(), 0);
			_log.exception(ex);
		}
		return (value == null) ? TriState.UNDEFINED : (((Boolean) value).booleanValue() ? TriState.TRUE
				: TriState.FALSE);
	}

	public void startThreadSendStgSvrStatus() {
		long stgSvrStatusInterval = UConfigs.getStgSvrStatusInterval();
		stgSvrStatusInterval = (stgSvrStatusInterval > 0) ? stgSvrStatusInterval : DEF_STGSVRSTATUS_INTERVAL;
		new Thread(new RunnableSendDownStatus(eqpStatusCode_staging, stgSvrStatusInterval)).start();
	}

	/**
	 * <p>
	 * Title: UMH Interface - RunnableSendDownStatus
	 * </p>
	 * <p>
	 * Description: Thread for sending eqpt down status to UMH if eqpt status is not received for 2 cycles
	 * </p>
	 * <p>
	 * Copyright: Copyright (c) 2004
	 * </p>
	 * <p>
	 * Company: ST Electronics (Info-Comm Systems) Pte Ltd
	 * </p>
	 * 
	 * @author Tok Meng Yong
	 * @version 6.2
	 */
	class RunnableSendDownStatus implements Runnable {
		private String _eqpStatusCode = "";
		private long _interval = 0;

		public RunnableSendDownStatus(String eqpStatusCode, long interval) {
			_eqpStatusCode = eqpStatusCode;
			_interval = interval;
		}

		@Override
		public void run() {
			try {
				Thread.currentThread();
				Thread.sleep(2 * _interval);
			} catch (InterruptedException ex) {
			}

			if ((!_lastStatusSent.containsKey(_eqpStatusCode)) && (!_hashtable.containsKey(_eqpStatusCode))) {
				new Thread(new Runnable() {
					@Override
					public void run() {
						HashMap map = new HashMap();
						map.put(_eqpStatusCode, Boolean.valueOf(false));
						UStatusManager.getInstance().setEqptStatus(map);
						if (_eqpStatusCode.compareTo(eqpStatusCode_staging) == 0) {
							String id = _log.getFormattedIncidentID();
							try {
								UCorbaManager_New.getInstance().getCorbaClientOIE()
										.UO_Stagging_Server_Status(id, false);
							} catch (Exception ex) {
								_log.warn(ex.toString(), id + " UO_Stagging_Server_Status() error", 0);
								_log.exception(ex);
								if (ex instanceof SystemException)
									new Thread(new Runnable() {
										@Override
										public void run() {
											ULinkManager.getInstance().handleIntLinkFailure();
										}
									}).start();
								return;
							}
						}
					}
				}).start();
			}
		}
	}
}