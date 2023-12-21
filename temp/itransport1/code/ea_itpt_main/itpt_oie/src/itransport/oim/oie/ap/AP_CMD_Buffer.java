package itransport.oim.oie.ap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.Configs;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: This class holds all command in executed AP, it has a seperated
 * Buffer to check if there is any timeout for every command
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
 * @see APHandling
 */

public class AP_CMD_Buffer {

	private final Map<String, AP_CMD_Info> _buffer = new HashMap<String, AP_CMD_Info>();

	private final Logger log = Logger.getLogger(this.getClass());

	private void checkTimeout() {
		List<AP_CMD_Info> list = new ArrayList<AP_CMD_Info>();
		synchronized (this) {
			Iterator<AP_CMD_Info> it = _buffer.values().iterator();
			while (it.hasNext()) {
				AP_CMD_Info ap_cmd = it.next();
				if (!ap_cmd.isAcknowleged()) {
					if (ap_cmd.checkTimeOut(Configs.getEMAS_RC_CCS_ACK_TIMEOUT(),
							Configs.getEMAS_RC_FELS_ACK_TIMEOUT())) {
						log.info("AP_CMD_Buffer, Timeout Found For AP CMD =" + ap_cmd._ap_id);
						list.add(ap_cmd);
						it.remove(); // ConcurrentModificationException if use:
										// _buffer.remove(cmd_id);
					}
				}
			} // while
		} // synch

		while (list.size() > 0) {
			AP_CMD_Info ap_cmd = list.remove(0);
			ap_cmd.setTimeOut();
			ap_cmd.saveAckStatus();
			ap_cmd.replyToIW();
		}
	}

	public synchronized void add(String cmd_id, AP_CMD_Info ap_cmd) {
		_buffer.put(cmd_id, ap_cmd);
	}

	public synchronized AP_CMD_Info get(String cmd_id) {
		return _buffer.get(cmd_id);
	}

	public synchronized void delete(String cmd_id) {
		_buffer.remove(cmd_id);
	}

	public synchronized boolean exists(String cmd_id) {
		return _buffer.containsKey(cmd_id);
	}

	private static AP_CMD_Buffer instance = null;

	private AP_CMD_Buffer() {
	}

	public synchronized static AP_CMD_Buffer getInstance() {
		if (instance == null) {
			instance = new AP_CMD_Buffer();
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
