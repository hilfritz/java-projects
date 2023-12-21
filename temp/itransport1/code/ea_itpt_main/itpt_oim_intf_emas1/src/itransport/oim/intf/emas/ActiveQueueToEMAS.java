package itransport.oim.intf.emas;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: EMAS Interface
 * </p>
 * <p>
 * Description: All Messages got from OI Engine will be put in buffer
 * (GuaredQueue). This class has a seperate thread to read msg from the buffer
 * and write to EMAS through socket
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

public class ActiveQueueToEMAS {
	private static GuardedQueue _buffer = new GuardedQueue(Configs.getTo_EMAS_Queue_Buffer_SIZE());
	private static Logger log = Logger.getLogger(ActiveQueueToEMAS.class);

	static private boolean _bStarted = false;

	// call this function to send msg to EMAS
	public static void put(String msg) {
		// log the msg comes from EMAS to OI Engine
		_buffer.put(msg); // may be block if buffer full
	}

	public static void toClose() {
		_buffer.put(null); // put a null means to exit thread
	}

	public static void reset() {
		_buffer.clear();
	}

	public static void start() {

		Thread d = new Thread(new Runnable() {
			@Override
			public void run() {
				log.info("ActiveQueueToEMAS Thread starts");
				while (!GlobalVars.exit) {
					if (SocketWrapper.isReady()) {
						String msg = (String) _buffer.get(); // msg from a OI put in a queue, get it (may be blocked)
						if (msg != null) {
							try {
								SocketWrapper.writeln(msg); // write msg to emas
								log.info("ActiveQueueToEMAS Thread, IT=>EM: " + msg); // todo remove after debug
							} catch (Exception e) {
								log.error("ActiveQueueToEMAS Thread, Exception Caught, Will Close Socket");
								SocketWrapper.setReady(false);
								log.error(e);
								waitaWhile();
							}
						}
					} else {
						// if socket is not ready, wait a while
						waitaWhile();
					}
				} // while !GlobalVars.exit
				log.info("ActiveQueueToEMAS Thread ends");
			} // run
		}, "ActiveQueueToEMAS");
		_bStarted = true;
		d.start();
	}

	public static boolean isStarted() {
		return _bStarted;
	}

	private static void waitaWhile() {
		try {
			// main thread should check more frequently than other threads
			Thread.sleep(1 * 1000);
		} catch (InterruptedException e) {
		}
	}

}
