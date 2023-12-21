package itransport.oim.oie.intf.emas;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.Configs;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The buffer to hold all T3 cmd sent out to EMAS so OIE can know
 * if there is time out for every cmd. Only used when switch from platform mode
 * to fallback mode
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class T3_CMD_Buffer {
	private static Logger log = Logger.getLogger(T3_CMD_Buffer.class);

	private final Map<String, T3_CMD_Info> _buffer = new HashMap<String, T3_CMD_Info>();

	private synchronized void checkTimeout() {
		Iterator<T3_CMD_Info> it = _buffer.values().iterator();
		while (it.hasNext()) {
			T3_CMD_Info info = it.next();
			if (!info.isAcknowleged()) {
				if (info.checkTimeOut(Configs.getEMAS_RC_CCS_ACK_TIMEOUT(), Configs.getEMAS_RC_FELS_ACK_TIMEOUT())) {
					log.debug("T3_CMD_Buffer, Timeout Found For T3 CMD =" + info.toString());
					info.setTimeOut();
					info.saveAckStatus();
					it.remove(); // ConcurrentModificationException if use:
					// _buffer.remove(cmd_id);
				}
			}
		} // while
	}

	public synchronized void add(String cmd_id, T3_CMD_Info ap_cmd) {
		_buffer.put(cmd_id, ap_cmd);
	}

	public synchronized T3_CMD_Info get(String cmd_id) {
		return _buffer.get(cmd_id);
	}

	public synchronized void delete(String cmd_id) {
		_buffer.remove(cmd_id);
	}

	public synchronized boolean exists(String cmd_id) {
		return _buffer.containsKey(cmd_id);
	}

	private static T3_CMD_Buffer instance = null;

	private T3_CMD_Buffer() {
	}

	public synchronized static T3_CMD_Buffer getInstance() {
		if (instance == null) {
			instance = new T3_CMD_Buffer();
		}
		return instance;
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			getInstance().checkTimeout();
		}
	}

}
