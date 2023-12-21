package com.tim.simulator.utils;

/**
 * <p>Title: TI-Hub application</p>
 * <p>Description: This class is used for object queue between supplier and comsummer application.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dongyun
 * @version 1.0
 */

import java.util.LinkedList;

import org.apache.log4j.Logger;

public class TiHubObjectQueue {
	private static final Logger log = Logger.getLogger(TiHubObjectQueue.class);
	
	private final LinkedList _obj = new LinkedList();

	/** default constructor */
	public TiHubObjectQueue() {
	}

	/** put object in the queue */
	public synchronized void put(final Object obj) {
		this._obj.add(obj);
		if (this._obj.size() == 1) {
			notifyAll();
		}
	}

	/** get the first object from the queue */
	public synchronized Object get() {
		if (this._obj.size() == 0) {
			try {
				wait();
			} catch (final InterruptedException e) {
				// e.printStackTrace();
				log.error(e);
				// TiHubCommon.getErrorLog().write("TiHubObjectQueue.get "+e.toString());
			}
		}
		// return (Object)_obj.getFirst();
		return this._obj.removeFirst();
	}

	/** remove the first object from the queue */
	public synchronized void remove() {
		try {
			this._obj.removeFirst();
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubObjectQueue.remove "+e.toString());
		}
	}
}