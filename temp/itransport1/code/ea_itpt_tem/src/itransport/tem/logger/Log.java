package itransport.tem.logger;

import org.apache.commons.logging.LogFactory;

public class Log {
	private static final org.apache.commons.logging.Log LOG = LogFactory.getLog(Log.class);

	public static void print(final boolean ilogMaintain, final String msg) {
		if (ilogMaintain) {
			LOG.info(msg);
		}
	}

	public static void print(final boolean ilogMaintain, final int msg) {
		print(ilogMaintain, Integer.toString(msg));
	}

	public static void print(final boolean ilogMaintain, final boolean msg) {
		// for java > 1.3.1
		// print(ilogMaintain, Boolean.toString(msg));

		// java 1.3.1
		print(ilogMaintain, new Boolean(msg));
	}

	public static void print(final boolean ilogMaintain, final char msg) {
		print(ilogMaintain, "(char) " + msg);
	}

	public static void print(final boolean ilogMaintain, final float msg) {
		print(ilogMaintain, Float.toString(msg));
	}

	public static void print(final boolean ilogMaintain, final double msg) {
		print(ilogMaintain, Double.toString(msg));
	}

	public static void print(final boolean ilogMaintain, final long msg) {
		print(ilogMaintain, Long.toString(msg));
	}

	public static void print(final boolean ilogMaintain, final Object msg) {
		if (msg == null) {
			print(ilogMaintain, "null");
		} else {
			print(ilogMaintain, msg.toString());
		}
	}
}