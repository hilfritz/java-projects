package itransport.oim.intf.ts.util;

import itransport.library.crypto.JCU;
import itransport.library.util.AbstractRunnable;
import itransport.oim.intf.ts.TSInterface;
import itransport.utils.PropertiesUtil;

import java.util.Properties;

import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Itransport and TrafficScan 3 Interface
 * </p>
 * util class, common function used by TSInterface
 * <p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: CET Singapore Technologies
 * </p>
 * 
 * @author Tao Xuesong
 * @version 1.0
 */

public class ITTSUtil {
	private static Logger log = Logger.getLogger(ITTSUtil.class);

	private ITTSUtil() {
	}

	// lock object for link initialization first ping timeout
	private final static java.lang.Object _lockFirstPingTimeout = new java.lang.Object();
	// lock object for checking ping timeout
	private final static java.lang.Object _lockPingTimeout = new java.lang.Object();
	// lock object for checking No Traffic Measure data timeout
	private final static java.lang.Object _lockNoTrafficMeasureDataTimeout = new java.lang.Object();

	private final static JCU _jcu = new JCU(Constant.JCU_IDENTIFIER, Constant.JCU_SALT, Constant.JCU_ITERATION_COUNT); // JCU

	private static boolean _wait = true;

	public static void setWait(boolean status) {
		_wait = status;
	}

	public static boolean isWait() {
		return _wait;
	}

	/**
	 * decryption of the string passed in
	 * 
	 * @param original
	 *            String
	 * @return String
	 * */
	public static String decrypt(String original) {
		try {
			return _jcu.decrypt(original);
		} catch (Exception ex) {
			log.error("Decrypt Error.", ex);
			return null;
		}
	}

	/**
	 * return an initialized IT ORB object
	 * 
	 * @return ORB
	 * */
	public static ORB initITORB() {
		Properties props = new Properties();
		log.debug("ITPT ORB Init Reference: " + PropertiesTSIntf.getNameServerITPTORBInitRef());
		props.put(Constant.ORB_INIT_REF, PropertiesTSIntf.getNameServerITPTORBInitRef());
		props.putAll(PropertiesUtil.getVbrokerProperties());
		ORB _orb = ORB.init((String[]) null, props);
		return _orb;
	}

	/**
	 * return an initialized TS ORB object
	 * 
	 * @return ORB
	 * */
	public static ORB initTSORB() {
		Properties props = new Properties();
		log.debug("TS ORB Init Reference: " + PropertiesTSIntf.getNameServerTSORBInitRef());
		props.put(Constant.ORB_INIT_REF, PropertiesTSIntf.getNameServerTSORBInitRef());
		props.putAll(PropertiesUtil.getVbrokerProperties());

		ORB _orb = ORB.init((String[]) null, props);
		return _orb;
	}

	/**
	 * check whether "time" value has timed out. return TRUE if duration betwen current time & "time" is longer than
	 * "timeout"
	 * 
	 * @param start
	 *            long
	 * @param timeout
	 *            long
	 * @return boolean
	 * */
	public static boolean isTimedOut(long time, long timeout) {
		return ((System.currentTimeMillis() - time) > timeout);
	}

	/**
	 * start a new thread based on the runnable passed in
	 * 
	 * @param runnable
	 *            AbstractThread
	 * */
	public static void startThread(AbstractRunnable runnable) {
		if (runnable == null) {
			return;
		}

		Thread thread = new Thread(runnable);
		thread.start();
	}

	/**
	 * stop a running thread based on the runnable passed in
	 * 
	 * @param runnable
	 *            AbstractThread
	 * */
	public static void stopThread(AbstractRunnable runnable) {
		if (runnable == null) {
			return;
		}
		runnable.stop();
	}

	/**
	 * make a running thread waiting
	 * 
	 * @param runnable
	 *            AbstractThread
	 * */
	public static void startThreadWaiting(AbstractRunnable runnable) {
		if (runnable == null) {
			return;
		}
		runnable.setWaiting(true);
	}

	/**
	 * make a waiting thread running
	 * 
	 * @param runnable
	 *            AbstractThread
	 * */
	public static void stopThreadWaiting(AbstractRunnable runnable) {
		if (runnable == null) {
			return;
		}
		runnable.stopWaiting();
	}

	/**
	 * start thread in this system
	 * */
	public static void startThreads() {
		log.info("System threads starting...");
		/*
		 * startThread(linkStatusCheck); startThread(monitor); startThread(cAlarmListener); startThread(idleCheck);
		 * startThread(nsCheck);
		 */
		startThread(BeanFactory.getRunnableExtLinkStatusMonitor());
		// startThread(BeanFactory.getMonitorThread());
		startThread(BeanFactory.getRunnableBufferedTSAlarmDispatcher());
		startThread(BeanFactory.getRunnableTrafficMeasureDataTimeoutCheck());
		startThread(BeanFactory.getRunnableNamingServiceMonitor());
		startThread(BeanFactory.getRunnableTSITPingTimeoutCheck());
		// startThread(BeanFactory.getOIEITLinkCheckThread());
	}

	/**
	 * make all waiting thread running
	 * */
	public static void stopThreadsWaiting() {
		log.info("System threads wait over.");
		stopThreadWaiting(BeanFactory.getRunnableExtLinkStatusMonitor());
		stopThreadWaiting(BeanFactory.getRunnableBufferedTSAlarmDispatcher());
		stopThreadWaiting(BeanFactory.getRunnableTrafficMeasureDataTimeoutCheck());
		stopThreadWaiting(BeanFactory.getRunnableNamingServiceMonitor());
		stopThreadWaiting(BeanFactory.getRunnableTSITPingTimeoutCheck());
	}

	/**
	 * make all running thread waiting
	 * */
	public static void startThreadsWaiting() {
		log.info("System threads start waiting.");
		startThreadWaiting(BeanFactory.getRunnableExtLinkStatusMonitor());
		startThreadWaiting(BeanFactory.getRunnableBufferedTSAlarmDispatcher());
		startThreadWaiting(BeanFactory.getRunnableTrafficMeasureDataTimeoutCheck());
		startThreadWaiting(BeanFactory.getRunnableNamingServiceMonitor());
		startThreadWaiting(BeanFactory.getRunnableTSITPingTimeoutCheck());
	}

	/**
	 * stop running threads in this system
	 * */
	public static void stopThreads() {
		log.info("System threads stopping...");
		stopThread(BeanFactory.getRunnableExtLinkStatusMonitor());
		// stopThread(BeanFactory.getMonitorThread());
		stopThread(BeanFactory.getRunnableBufferedTSAlarmDispatcher());
		stopThread(BeanFactory.getRunnableTrafficMeasureDataTimeoutCheck());
		stopThread(BeanFactory.getRunnableNamingServiceMonitor());
		stopThread(BeanFactory.getRunnableTSITPingTimeoutCheck());
		stopThread(BeanFactory.getRunnableIntLinkStatusMonitor());
		log.info("System threads stopped.");
	}

	/**
	 * restart all stopped system threads
	 * */
	public static void restartThreads() {
		log.info("System threads restarting...");
		BeanFactory.getRunnableExtLinkStatusMonitor().restart();
		startThread(BeanFactory.getRunnableExtLinkStatusMonitor());

		BeanFactory.getRunnableBufferedTSAlarmDispatcher().restart();
		startThread(BeanFactory.getRunnableBufferedTSAlarmDispatcher());

		BeanFactory.getRunnableTrafficMeasureDataTimeoutCheck().restart();
		startThread(BeanFactory.getRunnableTrafficMeasureDataTimeoutCheck());

		BeanFactory.getRunnableNamingServiceMonitor().restart();
		startThread(BeanFactory.getRunnableNamingServiceMonitor());

		BeanFactory.getRunnableTSITPingTimeoutCheck().restart();
		startThread(BeanFactory.getRunnableTSITPingTimeoutCheck());

		BeanFactory.getRunnableIntLinkStatusMonitor().restart();
		startThread(BeanFactory.getRunnableIntLinkStatusMonitor());
		log.info("System threads restarted.");
	}

	/**
	 * start a new thread to rebuild OIE_IT_LINK and IT_TS_LINK up
	 * */
	public static void startupThread() {
		new Thread(new Runnable() {
			@Override
			public void run() {
				TSInterface.setupTSIntfConns();
			}
		}).start();
	}

	/**
	 * start a new thread to rebuild IT_TS_LINK up
	 * */
	public static void startupITTSLinkThread() {
		new Thread(new Runnable() {
			@Override
			public void run() {
				TSInterface.setupITTSLink();
			}
		}).start();
	}

	/**
	 * get lock object
	 * 
	 * @return java.lang.Object
	 * */
	public static java.lang.Object getLockFirstPingTimeout() {
		return _lockFirstPingTimeout;
	}

	/**
	 * get lock object for checking ping timeout
	 * 
	 * @return java.lang.Object
	 * */
	public static java.lang.Object getLockPingTimeout() {
		return _lockPingTimeout;
	}

	/**
	 * get lock object for checking no traffic measure
	 * 
	 * @return java.lang.Object
	 * */
	public static java.lang.Object getLockNoTrafficMeasureData() {
		return _lockNoTrafficMeasureDataTimeout;
	}
}