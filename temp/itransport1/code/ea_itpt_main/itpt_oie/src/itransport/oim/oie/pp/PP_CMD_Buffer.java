package itransport.oim.oie.pp;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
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
 * Description: The class is used to hold all CMDs of PPs activated by IW users,
 * so we can check the acknowledges from CCS and FELS, check timeout
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */

public class PP_CMD_Buffer {
	private static Logger log = Logger.getLogger(PP_CMD_Buffer.class);
	private final Map<String, PP_CMD_Info> _buffer = new HashMap<String, PP_CMD_Info>();

	private void checkTimeout() {
		List<PP_CMD_Info> list = new LinkedList<PP_CMD_Info>();
		synchronized (_buffer) {
			Iterator<PP_CMD_Info> it = _buffer.values().iterator();
			while (it.hasNext()) {
				PP_CMD_Info info = it.next();
				if (!info.isAcknowleged()) {
					if (info.checkTimeOut(Configs.getEMAS_RC_CCS_ACK_TIMEOUT(), Configs.getEMAS_RC_FELS_ACK_TIMEOUT(),
							Configs.getEMAS_RC_EA_ACK_TIMEOUT())) {
						log.debug("Predefined_Plan_Buffer, Timeout Found For PP CMD ID=" + info._cmd_id);
						list.add(info);
						it.remove(); // ConcurrentModificationException if use:
						// _buffer.remove(key);
					}
				}
			} // while
		} // synch

		while (list.size() > 0) {
			PP_CMD_Info info = list.remove(0);
			info.setTimeOut();
			info.replyAckToIW();
		}
	}

	public void add(String cmd_id, PP_CMD_Info info) {
		synchronized (_buffer) {
			_buffer.put(cmd_id, info);
		}
	}

	public PP_CMD_Info get(String cmd_id) {
		synchronized (_buffer) {
			return _buffer.get(cmd_id);
		}
	}

	public synchronized void delete(String cmd_id) {
		_buffer.remove(cmd_id);
	}

	public boolean exists(String cmd_id) {
		synchronized (_buffer) {
			return _buffer.containsKey(cmd_id);
		}
	}

	private static PP_CMD_Buffer instance = null;

	private PP_CMD_Buffer() {

	}

	public synchronized static PP_CMD_Buffer getInstance() {
		if (instance == null) {
			instance = new PP_CMD_Buffer();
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
