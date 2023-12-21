package com.tim.simulator.utils;

/**
 * <p>Title: TI-Hub application</p>
 * <p>Description: This class is used for socket message queue between TI-Hub application and GIS-admin application.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dongyun
 * @version 1.0
 */

import java.util.LinkedList;

import org.apache.log4j.Logger;

public class TiHubSocketQueue {
	private static final Logger log = Logger.getLogger(TiHubSocketQueue.class);
	
	private final LinkedList _msg = new LinkedList();

	/** default constructor */
	public TiHubSocketQueue() {
	}

	/** put socket messasge in the queue */
	public synchronized void put(final String msg) {
		this._msg.add(msg);
		if (this._msg.size() == 1) {
			notifyAll();
		}
	}

	/** get socket message from the queue */
	public synchronized String get() {
		// if (_msg.size()==0)
		while (this._msg.size() == 0) {
			try {
				wait();
			} catch (final InterruptedException e) {
				// e.printStackTrace();
				log.error(e);
				// TiHubCommon.getErrorLog().write("TiHubSocketQueue.get "+e.toString());
			}
		}
		// return (String)_msg.getFirst();
		return (String) this._msg.removeFirst();
	}

	/** remove the socket message from the queue */
	public synchronized void remove() {
		try {
			this._msg.removeFirst();
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubSocketQueue.remove "+e.toString());
		}
	}
}