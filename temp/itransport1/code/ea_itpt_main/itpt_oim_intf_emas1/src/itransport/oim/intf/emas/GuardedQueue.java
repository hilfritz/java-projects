package itransport.oim.intf.emas;

import java.util.concurrent.ArrayBlockingQueue;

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

public class GuardedQueue {
	private static Logger log = Logger.getLogger(GuardedQueue.class);

	private ArrayBlockingQueue<Object> _al = null;
	private int _max;

	public void clear() {
		_al.clear();
	}

	public void put(Object msg) {
		try {
			_al.put(msg);
		} catch (InterruptedException e) {
			log.error("Error when inserting msg to buffer: ", e);
		}
	}

	public Object get() {
		while (true) {
			try {
				return _al.take();
			} catch (InterruptedException e) {
				log.error("Error when trying to retrieve msg from buffer, Retry: ", e);
			}
		}
	}

	public GuardedQueue(int max) {
		if (max < 500) {
			log.warn("GuardedQueue Size should >=500");
			_max = 500; // make sure size of the buffer is at least 200
		} else {
			_max = max;
		}
		_al = new ArrayBlockingQueue<Object>(_max);
	}
}
