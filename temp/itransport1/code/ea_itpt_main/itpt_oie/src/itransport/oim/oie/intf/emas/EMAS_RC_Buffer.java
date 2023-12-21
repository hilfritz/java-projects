package itransport.oim.oie.intf.emas;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Any remote control OIE sent out to EMAS will be saved in this
 * buffer for Ack and timeout handling. This class has a seperated thread to
 * find timeout control item and inform the corresponding IW if there is any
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

public class EMAS_RC_Buffer {
	private static Logger log = Logger.getLogger(EMAS_RC_Buffer.class);
	private final Map<String, EMAS_RC_Base> _map = new HashMap<String, EMAS_RC_Base>();

	private void checkTimeout() {
		List<EMAS_RC_Base> list = new LinkedList<EMAS_RC_Base>();
		synchronized (this) {
			Iterator<EMAS_RC_Base> it = _map.values().iterator();
			while (it.hasNext()) {
				EMAS_RC_Base item = it.next();
				if (!item.isAcknowledged()) {

					if (item.checkTimeOut(Configs.getEMAS_RC_CCS_ACK_TIMEOUT(),
							Configs.getEMAS_RC_FELS_ACK_TIMEOUT())) {
						log.debug("Timeout Found for control:" + item.toString());
						it.remove();
						list.add(item);
					}

				}

				if (!item.isEAAcknowledged()) {
					if (item.checkEATimeOut(Configs.getEMAS_RC_EA_ACK_TIMEOUT())) {
						log.debug("EA Timeout Found for control:" + item.toString());
						it.remove();
						list.add(item);
					}
				}
			} // while
		} // synchronized

		while (list.size() > 0) {
			EMAS_RC_Base item = list.remove(0);
			item.setTimeOut();
			item.saveAckStatus();
			item.informCCM();
			item.informCCM_EA();
		}
	}

	public synchronized void add(EMAS_RC_Base item) {
		_map.put(item.getID(), item);
	}

	public synchronized boolean exists(String cmd_id) {
		return _map.containsKey(cmd_id);
	}

	public synchronized void delete(String ID) {
		_map.remove(ID);
	}

	public synchronized EMAS_RC_Base getItem(String ID) {
		return _map.get(ID);
	}

	private static EMAS_RC_Buffer instance = null;

	private EMAS_RC_Buffer() {
	}

	public synchronized static EMAS_RC_Buffer getInstance() {
		if (instance == null) {
			instance = new EMAS_RC_Buffer();
		}
		return instance;
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			try {
				getInstance().checkTimeout();

			} catch (Exception e) { // do nothing here
				ErrorHandling.MiscError(e);
			}
		}
	}

}
