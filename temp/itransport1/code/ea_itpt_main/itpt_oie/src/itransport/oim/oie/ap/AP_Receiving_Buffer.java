package itransport.oim.oie.ap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.structAPCmd;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: When OI get AP start msg from EMAS, the msg will be hold in this
 * buffer untill an AP End Msg got. it means the receiving process of an AP
 * finished and can be sent to IW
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

public class AP_Receiving_Buffer {
	private Map<String, AP_Msg_Wrapper> _map = new HashMap<String, AP_Msg_Wrapper>();

	private static Logger log = Logger.getLogger(AP_Receiving_Buffer.class);

	public synchronized boolean contains(int els_id, int ap_id) {
		String key = AP_Msg_Wrapper.getID(els_id, ap_id);
		return _map.containsKey(key);
	}

	public synchronized void start(int els_id, int ap_id, int ir_id, short numControl, short numFax, short numPaging,
			short numPhone) throws Exception {
		String key = AP_Msg_Wrapper.getID(els_id, ap_id);
		if (_map.containsKey(key)) {
			throw new Exception("AP Start Msg Duplicated For ELS ID=" + els_id + ", ap_id=" + ap_id);
		}
		AP_Msg_Wrapper msg = new AP_Msg_Wrapper(els_id, ap_id, ir_id, numControl, numFax, numPaging, numPhone);
		_map.put(msg.getID(), msg);
	}

	public synchronized void addFax(int els_id, int ap_id, structAPCmd cmd) throws Exception {
		String key = AP_Msg_Wrapper.getID(els_id, ap_id);
		AP_Msg_Wrapper msg = _map.get(key);
		if (msg != null) {
			msg.addFax(cmd);
		} else {
			throw new Exception("No AP Found For ELS ID=" + els_id + ", ap_id=" + ap_id);
		}
	}

	public synchronized void addPage(int els_id, int ap_id, structAPCmd cmd) throws Exception {
		String key = AP_Msg_Wrapper.getID(els_id, ap_id);
		AP_Msg_Wrapper msg = _map.get(key);
		if (msg != null) {
			msg.addPage(cmd);
		} else {
			throw new Exception("No AP Found For ELS ID=" + els_id + ", ap_id=" + ap_id);
		}
	}

	public synchronized void addPhone(int els_id, int ap_id, structAPCmd cmd) throws Exception {
		String key = AP_Msg_Wrapper.getID(els_id, ap_id);
		AP_Msg_Wrapper msg = _map.get(key);
		if (msg != null) {
			msg.addPhone(cmd);
		} else {
			throw new Exception("No AP Found For ELS ID=" + els_id + ", ap_id=" + ap_id);
		}
	}

	public synchronized void addCtrl(int els_id, int ap_id, structAPCmd cmd) throws Exception {
		String key = AP_Msg_Wrapper.getID(els_id, ap_id);
		AP_Msg_Wrapper msg = _map.get(key);
		if (msg != null) {
			msg.addCtrl(cmd);
		} else {
			throw new Exception("No AP Found For ELS ID=" + els_id + ", ap_id=" + ap_id);
		}
	}

	public synchronized AP_Msg_Wrapper end(int els_id, int ap_id) throws Exception {
		String key = AP_Msg_Wrapper.getID(els_id, ap_id);
		AP_Msg_Wrapper msg = _map.remove(key);
		if (msg != null) {
			return msg;
		} else {
			throw new Exception("No AP Found For ELS ID=" + els_id + ", ap_id=" + ap_id);
		}
	}

	public void checkTimeout(int length) {
		List<AP_Msg_Wrapper> list = new LinkedList<AP_Msg_Wrapper>();
		synchronized (this) {
			Iterator<AP_Msg_Wrapper> it = _map.values().iterator();
			while (it.hasNext()) {
				AP_Msg_Wrapper msg = it.next();
				if (msg.timeout(length)) {
					log.info("AP_Receiving_Buffer.checkTimeout(), Receiving Timeout Found For ELS ID=" + msg.getELSID()
							+ ", AP ID=" + msg.getAPID());
					list.add(msg);
					it.remove();
				}
			} // while
		} // synch

		while (list.size() > 0) {
			AP_Msg_Wrapper msg = list.remove(0);
			log.debug("AP_Receiving_Buffer.checkTimeout(), Inform IW Receiving Timeout");
			APHandling.informIWAPReceiveTimeout(msg.getIRID());
			log.debug("AP_Receiving_Buffer.checkTimeout(), Inform IW Receiving Timeout End");
		}
	}

	public synchronized void remove(int els_id) {
		Iterator<AP_Msg_Wrapper> it = _map.values().iterator();
		while (it.hasNext()) {
			AP_Msg_Wrapper msg = it.next();
			if (msg.getELSID() == els_id) {
				it.remove();
			}
		}
	}

}
