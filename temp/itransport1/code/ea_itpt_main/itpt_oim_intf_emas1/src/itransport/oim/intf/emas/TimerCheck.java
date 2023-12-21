package itransport.oim.intf.emas;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: EMAS Interface
 * </p>
 * <p>
 * Description: Interface between EMAS and OI engine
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

public class TimerCheck {
	private static Logger log = Logger.getLogger(TimerCheck.class);
	private static boolean _bStarted = false;
	private static boolean _timeout = false;

	private static void waitaWhile() {
		try {
			// main thread should check more frequently than other threads
			Thread.sleep(Configs.getC_PERIO_CHECK() * 1000);
		} catch (InterruptedException e) {
		}
	}

	public static boolean isStarted() {
		return _bStarted;
	}

	public static boolean isTimeout() {
		return _timeout;
	}

	public static void setTimeout(boolean value) {
		_timeout = value;
	}

	public static void start() {
		_timeout = false;
		Thread d = new Thread(new Runnable() {
			@Override
			public void run() {
				long timeout = Configs.getC_PERIO_CHECK() + Configs.getC_TIMEOUT_CHECK();
				log.info("TimerCheck, Thread Starts");
				while (!GlobalVars.exit) {
					waitaWhile();
					log.info("TimerCheck, Buffer RT=" + GlobalVars.getNumRT() + ", PMCS=" + GlobalVars.getNumPMCS()
							+ ", Other=" + GlobalVars.getNumOther());
					if (MsgDispatcher.isEstablished()) {
						long interval = (System.currentTimeMillis() - GlobalVars.lastMsgArriveTime) / 1000;
						if (interval > timeout) {
							log.warn("TimerCheck, Timeout Found, Will Close Socket");
							_timeout = true;
						}
					} // if established
				}
				log.info("TimerCheck, Thread Ends");
			} // run
		}, "Timer");
		_bStarted = true;
		d.start();
	}
}
