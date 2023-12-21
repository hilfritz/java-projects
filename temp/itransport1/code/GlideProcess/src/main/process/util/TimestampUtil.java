package main.process.util;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TimestampUtil {
	static final SimpleDateFormat formatYYYYMMDDHH24MISS = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	static final int lenYYYYMMDDHH24MISS = 14;
	public static final String TIMESTAMP_FORMAT = "yyyyMMddHHmmss";

	private TimestampUtil() {

	}

	public static String convert(long timestampMillis) {
		return new SimpleDateFormat(TIMESTAMP_FORMAT).format(new Date(timestampMillis));
	}

	public static Long convertTimestamp(Timestamp value) {
		return value != null ? value.getTime() / 1000 : null;
	}

	public static Long convertTimestampMillis(Timestamp value) {
		return value != null ? value.getTime() : null;
	}

	public static Timestamp convertLong(Long value) {
		return value != null ? new Timestamp(value * 1000) : null;
	}

	public static Timestamp convertLongMillis(Long value) {
		return value != null ? new Timestamp(value) : null;
	}

	public static Timestamp now() {
		return new Timestamp(System.currentTimeMillis());
	}

	public static String convertToYYYYMMDDHH24MISS(Timestamp ts) {
		return formatYYYYMMDDHH24MISS.format(ts);

	}

	public static Timestamp convertYYYYMMDDHH24MISS(String str) {
		String ts = str.trim();
		if (ts == null || !(ts.length() == lenYYYYMMDDHH24MISS))
			return now();

		try {
			return TimestampUtil.convertLong(formatYYYYMMDDHH24MISS.parse(ts.substring(0, 8) + " " + ts.substring(8, 10)
					+ ":" + ts.substring(10, 12) + ":" + ts.substring(12, 14)).getTime() / 1000);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return now();

	}

	// hhmm format
	public static Timestamp convertHH24MI(String ts) {
		if (ts == null || ts.length() != 4)
			return now();
		return convertYYYYMMDDHH24MISS("20200101" + ts + "00");
	}

	public static String convertToHH24MI(Timestamp ts) {
		return convertToYYYYMMDDHH24MISS(ts).substring(9, 14).replace(":", "");

	}

	// yyyymmdd format
	public static Timestamp convertYYYYMMDD(String ts) {
		if (ts == null || ts.length() != 8)
			return now();
		return convertYYYYMMDDHH24MISS(ts + "000000");
	}

	public static String convertToYYYYMMDD(Timestamp ts) {
		return convertToYYYYMMDDHH24MISS(ts).substring(0, 8);
	}

}
