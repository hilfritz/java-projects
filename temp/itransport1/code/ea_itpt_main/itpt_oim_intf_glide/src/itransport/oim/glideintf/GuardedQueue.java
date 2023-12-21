package itransport.oim.glideintf;

import java.util.LinkedList;
import java.util.List;

/**
 * <p>
 * Title: GuardedQueue
 * </p>
 * <p>
 * Description: A FIFO implemented with LinkedList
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
	private List<Object> _al = new LinkedList<Object>();
	private int _max;

	public synchronized void put(Object msg) {
		while (_al.size() == _max) {
			try {
				wait();
			} catch (InterruptedException ex) {
			}
		} // while
		_al.add(msg);
		if (_al.size() == 1) { // notify when there may be some one waiting
			notifyAll();
		}
	}

	public synchronized Object get() {
		while (_al.size() == 0) {
			try {
				wait();
			} catch (InterruptedException e) {
			}
		}
		Object temp = _al.remove(0);
		if (_al.size() == _max - 1) {
			notifyAll();
		}
		return temp;
	}

	public GuardedQueue(int max) {
		if (max < 500) {
			_max = 500; // make sure size of the buffer is at least 500
		} else {
			_max = max;
		}
	}
}
