package itransport.oim.oie.ip;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.GuardedQueue;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: This class only used for testing IP. If OIE configuration file
 * set IPSendout=false, then all IP activation will not send any command to
 * neither EMAS nor GLIDE, instead, for testing purpose, all command will be
 * write into a log file using this logger. In normal situation, IPSendout=true
 * will be set and all IP command will send out so this class will not be used.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.5
 */

public class IP_Logger {
	private static Logger log = Logger.getLogger(IP_Logger.class);
	private static GuardedQueue _buffer = new GuardedQueue(500);
	public static PrintWriter _logWriter = null;
	private static SimpleDateFormat _dfLog = new SimpleDateFormat("yyyy_MM_dd HH:mm:ss");

	private static boolean _ready = false;
	private static boolean _continue = true;
	private static boolean _changeFileName = false;

	public static void logToFile(String msg) {
		log.info(msg);
		_buffer.put(_dfLog.format(new Date()) + ", " + msg);
	}

	public static void logToFile(Exception e) {
		log.error(e);
		_buffer.put(_dfLog.format(new Date()) + ", " + e.getMessage());
		_buffer.put(e);
	}

	public static void logToFile(String msg, Exception e) {
		log.error(msg, e);

		_buffer.put(_dfLog.format(new Date()) + ", " + msg);
		_buffer.put(e);
	}

	public static void end() {
		_continue = false;
	}

	// return the milliseconds left in this day
	private static long timeLeftToday() {
		Calendar cal = Calendar.getInstance();
		int h = cal.get(Calendar.HOUR_OF_DAY);
		int m = cal.get(Calendar.MINUTE);
		int s = cal.get(Calendar.SECOND);
		int ms = cal.get(Calendar.MILLISECOND);
		return (((24L - h) * 60L - m) * 60L - s) * 1000L - ms;
	}

	// create a file name according to the date
	private static String getFileName() {
		Date d = new Date();
		SimpleDateFormat df = new SimpleDateFormat("yyyy_MM_dd");
		String prefix = Configs.getIPLogFilePrefix();
		String suffix = Configs.getIPLogFileSuffix();
		String middle = df.format(d);
		return prefix + middle + suffix;
	}

	private static void init() {
		if (_logWriter != null) {
			_logWriter.close();
		}

		String fname = getFileName();
		try {
			_logWriter = new PrintWriter(new BufferedWriter(new FileWriter(fname, true)));
			_ready = true;
			_changeFileName = false;
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
	}

	public static void start() {
		init();
		if (_ready) {
			Thread d = new Thread(new Runnable() {
				@Override
				public void run() {
					while (_continue) {
						if (_changeFileName) { // if file name need change, get
												// it so we can log to a
												// different file every day
							init();

							// to write msg or exception to log file
						}
						try {
							Object msg = _buffer.get();
							if (msg instanceof String) {
								_logWriter.println(msg); // write string to log
															// file
								_logWriter.flush();
							} else if (msg instanceof Exception) {
								((Exception) msg).printStackTrace(_logWriter);
								_logWriter.flush(); // write exception to log
													// file
							}
						} catch (Exception e) {
							log.error("Error:", e);
						}
					} // while
					_logWriter.close();
					_ready = false;
				}
			}, "IP_Logger1");
			// start the writer thread
			d.start();

			Thread d2 = new Thread("IP_Logger2") {
				@Override
				public void run() {
					while (_continue) {
						long sleepTime = timeLeftToday();
						try {
							sleep(sleepTime);
							// tell writer thread that it is time to change file
							// name
							_changeFileName = true;
						} catch (InterruptedException ex) {
						}
					}
				}
			};
			d2.start();
		}
	}

}
