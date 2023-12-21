package itransport.oim.glideintf;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Reads CM,RC & VAX down and up times and updates in to database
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

public class GlideEventLogReader {

	private static Logger _log = Logger.getLogger(GlideEventLogReader.class);
	private static Vector<String> _systemDownUP;
	private static SimpleDateFormat sdf;
	private static java.util.Date date;
	private static Hashtable<String, Date> _healthStatusTable;

	public GlideEventLogReader() {
	}

	/**
	 * Do Initial Task
	 */
	public static void init() {
		sdf = new SimpleDateFormat("yyyyMMddHHmmss");
		_healthStatusTable = new Hashtable<String, Date>();
	}

	/**
	 * Handles EventData Received From GlideDBHistoryFiles class
	 * 
	 * @param events
	 * @param inputDate
	 */
	public static void handleEventData(String events, String inputDate) {

		boolean record = true;
		_systemDownUP = new Vector<String>();
		// construct date to check the data
		String eventDate = getEventDate(inputDate);
		while (record) {
			int index = events.indexOf(eventDate, 1);
			if (index > 0) {
				processEventData(events, index);
				// get the the remaining String
				events = events.substring(index);
			} else {
				_log.info("End of System Health Status For the Date:" + inputDate + "\n");
				record = false;
			}
		} // while
		try {
			processSystemStatus();
		} catch (Exception e) {
			_log.error("processSystemStatus():", e);
		}
	}

	/**
	 * Returns Event Date in desired format
	 * 
	 * @param eventDate
	 * @return
	 */
	public static String getEventDate(String eventDate) {

		int year = Integer.parseInt(eventDate.substring(0, 4)) - 1900;
		String month = eventDate.substring(4, 6);
		if (Integer.parseInt(month) < 10) {
			month = month.substring(1);
		}
		String day = eventDate.substring(6);
		if (Integer.parseInt(day) < 10) {
			day = day.substring(1);
		}
		return year + " " + month + " " + day;
	}

	/**
	 * Process Systems Up and Down Event Data
	 * 
	 * @param events
	 * @param index
	 */
	public static void processEventData(String events, int index) {

		String eventRecord = events.substring(0, index);
		// filter out to make processing
		int system = eventRecord.indexOf("31");
		if (system > 14 && system < 19) {
			_log.info("System Health Status: " + eventRecord);
			// there can be more than one system failures, save in to vector
			_systemDownUP.addElement(eventRecord);
		}
	}

	/**
	 * Process data to find out System and its Up&Down time
	 */
	public static void processSystemStatus() {

		for (int i = 0; i < _systemDownUP.size(); i++) {
			String status = _systemDownUP.elementAt(i);
			// first of all get the date
			StringTokenizer tokens = new StringTokenizer(status, " ");
			int year = 1900 + Integer.parseInt(tokens.nextToken());
			String month = tokens.nextToken();
			if (Integer.parseInt(month) < 10) {
				month = "0" + month;
			}
			String day = tokens.nextToken();
			if (Integer.parseInt(day) < 10) {
				day = "0" + day;
			}
			String hour = tokens.nextToken();
			if (Integer.parseInt(hour) < 10) {
				hour = "0" + hour;
			}
			String min = tokens.nextToken();
			if (Integer.parseInt(min) < 10) {
				min = "0" + min;
			}
			String sec = tokens.nextToken();
			if (Integer.parseInt(sec) < 10) {
				sec = "0" + sec;
			}
			String dateString = year + month + day + hour + min + sec;
			// System.out.println("SystemStatus dateString: "+dateString);
			try {
				date = sdf.parse(dateString);
			} catch (Exception e) {
				_log.error(e);
			}
			_log.info("Date and Time of System Status:" + date);
			String recordType = tokens.nextToken();
			// confirm its system status, then only process and save
			if (recordType.equals("31")) {
				String downUP = tokens.nextToken();
				// maximum of 4 characters of the system like VAX,CMS,RC1,RC11..
				String ch7 = getAscii(tokens.nextToken());
				String ch8 = getAscii(tokens.nextToken());
				String ch9 = getAscii(tokens.nextToken());
				String ch10 = getAscii(tokens.nextToken());
				String sys = (ch7 + ch8 + ch9 + ch10).trim();
				_log.info("Alarm For System: " + sys);
				if (downUP.equals("0")) {
					_log.info("Alarm Type : Carrier Failure");
				} else if (downUP.equals("1")) {
					_log.info("Alarm Type : Carrier OK");
				} else if (downUP.equals("2")) {
					_log.info("Alarm Type : Watchdog Failure");
				} else if (downUP.equals("3")) {
					_log.info("Alarm Type : Watchdog OK");
				} else if (downUP.equals("4")) {
					_healthStatusTable.put(sys, date);
					_log.info("Alarm Type : Communication Failure - unreachable");
				} else if (downUP.equals("5")) {
					_log.info("Alarm Type : Communication OK - reachable");
					// once it is up, then check if down is there in hash
					if (_healthStatusTable.containsKey(sys)) {
						// save down ups in to db
						saveSystemStatusToDB(sys, date);
						// update system status table
						_healthStatusTable.remove(sys);
					}
				}
			}
		}
	}

	/**
	 * Return Ascii value of string
	 * 
	 * @param name
	 * @return
	 */
	public static String getAscii(String name) {
		return String.valueOf((char) Integer.parseInt(name));
	}

	/**
	 * Saves System Name and its Up&Down times in to database
	 * 
	 * @param sys
	 * @param upDate
	 */
	public static void saveSystemStatusToDB(String sys, java.util.Date upDate) {
		java.util.Date downDate = _healthStatusTable.get(sys);
		_log.info("Saving System Status into Database : System: " + sys + ",DownDate: " + downDate + ", UpDate: "
				+ upDate + "\n");
		String query = "insert into DBO.HIST_HEALTH_STATUS (SYS_ID,DOWN_TIME,UP_TIME) values (?,?,?)";
		Connection histConn = null;
		PreparedStatement ps = null;
		try {

			histConn = DB_Connection.getHistoryConnection(false);
			ps = histConn.prepareStatement(query);
			ps.setString(1, sys);
			ps.setTimestamp(2, new Timestamp(downDate.getTime()));
			ps.setTimestamp(3, new Timestamp(upDate.getTime()));
			ps.executeUpdate();
			DB_Connection.commit(histConn);
		} catch (SQLException e) {
			_log.error(e);
		} finally {
			DB_Connection.close(histConn);
			DB_Connection.close(ps);
		}
	}

}
