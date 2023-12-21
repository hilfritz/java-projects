package itransport.oim.oie.ip;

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
 * Description: This buffer used to hold all cmds for any IP. When an ack msg
 * from back from EMAS, OI checks in a) EMAS remote control buffer
 * (EMAS_RC_Buffer) b) Predefined plan buffer (Predefined_Plan_Buffer) and c)
 * this buffer to see if the cmd is a part of an IP or PP or a manual remote
 * control, and to save FLES or CCS ack and time out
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

public class IP_CMD_Buffer {
	private static Logger log = Logger.getLogger(IP_CMD_Buffer.class);
	private final Map<String, IP_CMD_Info> _buffer = new HashMap<String, IP_CMD_Info>();

	private void checkTimeout() {
		List<IP_CMD_Info> list = new LinkedList<IP_CMD_Info>();
		synchronized (this) {
			Iterator<IP_CMD_Info> it = _buffer.values().iterator();
			while (it.hasNext()) {
				IP_CMD_Info ip_cmd = it.next();
				if (!ip_cmd.isAcknowleged()) {
					if (ip_cmd.checkTimeOut(Configs.getEMAS_RC_CCS_ACK_TIMEOUT(), Configs.getEMAS_RC_FELS_ACK_TIMEOUT(),
							Configs.getEMAS_RC_EA_ACK_TIMEOUT())) {
						log.debug("IP_CMD_Buffer, Timeout Found For IP CMD ID=" + ip_cmd._cmd_id);
						list.add(ip_cmd);
						it.remove(); // ConcurrentModificationException if use:
										// _buffer.remove(cmd_id);
					}
				}
			} // while
		} // synch

		while (list.size() > 0) {
			IP_CMD_Info ip_cmd = list.remove(0);
			ip_cmd.setTimeOut();
			ip_cmd.replyAckToIW();
		}
	}

	public synchronized void add(String cmd_id, IP_CMD_Info ip_cmd) {
		_buffer.put(cmd_id, ip_cmd);
	}

	public synchronized IP_CMD_Info get(String cmd_id) {
		return _buffer.get(cmd_id);
	}

	public synchronized void delete(String cmd_id) {
		_buffer.remove(cmd_id);
	}

	public synchronized boolean exists(String cmd_id) {
		return _buffer.containsKey(cmd_id);
	}

	private static IP_CMD_Buffer instance = null;

	private IP_CMD_Buffer() {
	}

	public synchronized static IP_CMD_Buffer getInstance() {
		if (instance == null) {
			instance = new IP_CMD_Buffer();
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
