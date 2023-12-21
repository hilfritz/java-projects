package itransport.image;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class HouseKeepingLog {
	private static PrintWriter _logWriter = null;

	private static SimpleDateFormat _logTime = new SimpleDateFormat("yyyy_MM_dd HH:mm:ss");

	private static boolean _changeFileName = false;

	public void EmasLog() {
	}

	public static void start() {
		init();
		Thread d = new Thread() {
			public void run() {
				while (true) {
					long sleepTime = HouseKeepingLog.timeLeftToday();
					try {
						sleep(sleepTime);
					} catch (InterruptedException interruptedException) {
					}
					HouseKeepingLog._changeFileName = true;
				}
			}
		};
		d.start();
	}

	public static void logString(Object msg) {
		if (_changeFileName)
			init();
		if (HouseKeeping._logFlag)
			if (msg instanceof String) {
				_logWriter.println(String.valueOf(_logTime.format(new Date())) + ", " + (String) msg);
				_logWriter.flush();
			} else if (msg instanceof Exception) {
				((Exception) msg).printStackTrace(_logWriter);
				_logWriter.flush();
			}
	}

	private static void init() {
		if (_logWriter != null)
			_logWriter.close();
		String fname = getFileName();
		try {
			_logWriter = new PrintWriter(new FileWriter(fname, true));
			_changeFileName = false;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static String getFileName() {
		Date d = new Date();
		SimpleDateFormat df = new SimpleDateFormat("yyyy_MM_dd");
		String middle = df.format(d);
		return String.valueOf(HouseKeeping._log_dir) + "/Delete_" + middle + ".log";
	}

	private static long timeLeftToday() {
		Calendar cal = Calendar.getInstance();
		int h = cal.get(11);
		int m = cal.get(12);
		int s = cal.get(13);
		int ms = cal.get(14);
		return ((((24 - h) * 60 - m) * 60 - s) * 1000 - ms);
	}
}