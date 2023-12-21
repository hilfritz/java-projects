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

public class TimerPing {
	private static Logger log = Logger.getLogger(TimerPing.class);
	private static String _pingMsg;
	private static boolean _bStarted = false;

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

	public static void start() {
		_pingMsg = MsgComposer.getPingMsg(Configs.getMyMachineCode(), Configs.getEMASMachineCode());

		Thread d = new Thread(new Runnable() {
			@Override
			public void run() {
				log.info("TimerPing, Thread Starts");
				while (!GlobalVars.exit) {
					waitaWhile();
					if (MsgDispatcher.isEstablished()) {
						log.info("TimerPing, put ping message, pingMsg=" + _pingMsg);
						ActiveQueueToEMAS.put(_pingMsg);
					} // if established
				}
				log.info("TimerPing, Thread Ends");
			} // run
		}, "TimerPing");
		_bStarted = true;
		d.start();
	}
}
