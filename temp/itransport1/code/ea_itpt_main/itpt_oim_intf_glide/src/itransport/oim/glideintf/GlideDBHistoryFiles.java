package itransport.oim.glideintf;

import java.text.SimpleDateFormat;
import java.util.Calendar;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Reads History Files From Scats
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

public class GlideDBHistoryFiles {

	private static final String DATE_FORMAT = "yyyyMMdd";
	private static short _eventLogLength = 1024;

	private static Logger _log = Logger.getLogger(GlideDBHistoryFiles.class);

	public GlideDBHistoryFiles() {
	}

	/**
	 * Reads eventlog history data of each day and passes to GlideEventLogReader for
	 * further processing
	 */
	public static void init() {
		// If the connection is down during weekly config, stop calling functions
		if (!CorbaClientScats.isReady()) {
			return;
		}
		// initialise eventLogReader
		GlideEventLogReader.init();
		int _eventLogPeriod = Configs.getEventLogPeriod();
		_eventLogLength = (short) Configs.getEventLogOffset();
		Calendar cal = Calendar.getInstance();
		long now = cal.getTime().getTime();
		java.util.Date date = new java.util.Date(now);
		SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT);

		for (int i = _eventLogPeriod; i > 0; i--) {
			// day by day
			long eventLogTime = now - i * 24 * 60 * 60 * 1000;
			date.setTime(eventLogTime);
			String eventLogDateStr = sdf.format(date);
			// String eventLogDateStr ="20030930";
			String eventLogString = getEventLogString(eventLogDateStr);
			if (eventLogString.length() > 0) {
				GlideEventLogReader.handleEventData(eventLogString, eventLogDateStr);
			}
		}
	}

	/**
	 * Reads total record of specific day and returns total record of that day
	 * 
	 * @param dateString
	 * @return
	 */
	public static String getEventLogString(String dateString) {

		SCATS.OctetSeqHolder data = new SCATS.OctetSeqHolder();
		org.omg.CORBA.IntHolder osErrorCode = new org.omg.CORBA.IntHolder();
		// loop is needed to read total record, as each call only brings 10240 bytes
		int _eventLogOffset = 1;
		String _eventLogString = "";
		int result = -1;
		boolean read = true;
		StringBuffer buf = new StringBuffer();
		while (read) {
			try {
				result = CorbaClientScats.readScatsEventLogFile(dateString, _eventLogOffset, _eventLogLength, data,
						osErrorCode);
				if (result == GlobalVars.SUCCESS) {
					for (int i = 0; i < data.value.length; i++) {
						buf.append(data.value[i] + " ");
					}
				} else {
					read = false;
				}
			} catch (Exception e) {
				_log.error("readScatsEventLogFile():", e);
			}
			_eventLogOffset = _eventLogOffset + _eventLogLength;
			if (buf.length() > 4500000) {
				// Exceeding string buffer capacity and throwing an exception if buf.length
				// exceeds 9437182, so reconstruct the new buffer
				_eventLogString = _eventLogString + buf.toString();
				buf = new StringBuffer();
			}
		}
		return _eventLogString;
	}

}
