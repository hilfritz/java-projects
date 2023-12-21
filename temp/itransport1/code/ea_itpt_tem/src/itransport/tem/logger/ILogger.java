package itransport.tem.logger;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * Logger used for ILog rules. The java code must use directly the <code>LogFactory</code> to get a <code>Log</code>
 */
public final class ILogger {
	private static final Log LOG = LogFactory.getLog(ILogger.class);

	private ILogger() {
	}

	public static ILogger getLogger() {
		return new ILogger();
	}

	/**
	 * @deprecated 2009-10-19: use Log4J for log configuration
	 */
	public static void setLogLevel(final int level) {
		// empty method. kept for compatibility
	}

	/**
	 * @deprecated 2009-10-19: use Log4J for log configuration
	 */
	public static void setLogFilePath(final String path) {
		// empty method. kept for compatibility
	}

	public String getLogMessage(final String level, final String pkg, final String clazz, final String msg) {
		final SimpleDateFormat dateFm = new SimpleDateFormat("dd/MM/yyyy, HH:mm:ss");

		final StringBuffer strBuf = new StringBuffer(50);
		strBuf.append('[').append(pkg).append(']');
		strBuf.append('[').append(clazz).append(']');
		strBuf.append('[').append(level).append(']');
		strBuf.append('[').append(dateFm.format(new Date())).append("] ").append(msg);
		return strBuf.toString();
	}

	public void debug(final String pkg, final String clazz, final String msg) {
		final String logMsg = getLogMessage("DEBUG", pkg, clazz, msg);
		LOG.debug(logMsg);
	}

	public void error(final String pkg, final String clazz, final String msg) {
		final String logMsg = getLogMessage("ERROR", pkg, clazz, msg);
		LOG.error(logMsg);
	}

	public void warn(final String pkg, final String clazz, final String msg) {
		final String logMsg = getLogMessage("WARN", pkg, clazz, msg);
		LOG.warn(logMsg);
	}

	public void info(final String pkg, final String clazz, final String msg) {
		final String logMsg = getLogMessage("INFO", pkg, clazz, msg);
		LOG.info(logMsg);
	}

	public void test(final String pkg, final String clazz, final String msg) {
		final String logMsg = getLogMessage("TEST", pkg, clazz, msg);
		LOG.trace(logMsg);
	}

}
