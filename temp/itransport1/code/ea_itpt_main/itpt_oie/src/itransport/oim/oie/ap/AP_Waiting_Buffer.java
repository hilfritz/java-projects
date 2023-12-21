package itransport.oim.oie.ap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.oim.oie.ir.IR_Item;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: When OI send out AP Request Msg to EMAS, the els id, ir id and
 * their relationship will put in this buffer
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
class AP_Waiting_Wrapper {
	int _els_id;
	int _ir_id;
	long _start_time;

	AP_Waiting_Wrapper(int els_id, int ir_id) {
		_els_id = els_id;
		_ir_id = ir_id;
		_start_time = System.currentTimeMillis();
	}

	int getELSID() {
		return _els_id;
	}

	int getIRID() {
		return _ir_id;
	}

	boolean timeout(int length) {
		long term = System.currentTimeMillis() - _start_time;
		return (term / 1000 > length);
	}
}

public class AP_Waiting_Buffer {
	// hold all ELS that expecting AP
	private Map<Integer, AP_Waiting_Wrapper> _els_waiting = new HashMap<Integer, AP_Waiting_Wrapper>();

	private Logger log = Logger.getLogger(this.getClass());

	// when an IR send to EMAS and expecting an AP, put it here so we know if
	// the AP timeout
	public void addWaitingELS_ID(int els_id, int ir_id) {
		synchronized (_els_waiting) {
			Integer temp = new Integer(els_id);
			_els_waiting.put(temp, new AP_Waiting_Wrapper(els_id, ir_id));
		}
	}

	// get waiting ir id for an els id
	public int getWaitingIRID(int els_id) {
		synchronized (_els_waiting) {
			Integer temp = new Integer(els_id);
			AP_Waiting_Wrapper wrapper = _els_waiting.get(temp);
			if (wrapper != null) {
				return wrapper.getIRID();
			} else {
				return IR_Item.INVALIDE_IR_ID;
			}
		}
	}

	public int remove(int els_id) {
		synchronized (_els_waiting) {
			Integer temp = new Integer(els_id);
			AP_Waiting_Wrapper wrapper = _els_waiting.remove(temp);
			if (wrapper != null) {
				return wrapper.getIRID();
			} else {
				return IR_Item.INVALIDE_IR_ID;
			}
		}
	}

	// check time out for IP request, if an request time out, we remove the ir
	// id from the waiting list
	public void checkTimeout(int len) {
		List<Integer> list = new LinkedList<Integer>();
		synchronized (_els_waiting) {
			Iterator<AP_Waiting_Wrapper> it = _els_waiting.values().iterator();
			while (it.hasNext()) {
				try {
					AP_Waiting_Wrapper wrapper = it.next();
					if (wrapper.timeout(len)) {
						log.info("AP_Waiting_Buffer.checkTimeout(), Receiving Timeout Found For ELS ID="
								+ wrapper.getELSID());
						it.remove();
						list.add(new Integer(wrapper.getIRID()));
					}
				} catch (Exception e) {
					ErrorHandling.MiscError(e);
				}
			} // while
		} // synchrinozied

		Integer[] ir_id = list.toArray(new Integer[0]);
		for (int i = 0; i < ir_id.length; i++) {
			log.debug(
					"AP_Waiting_Buffer.checkTimeout(), Inform IW Waiting Timeout Start, IR ID=" + ir_id[i].intValue());
			APHandling.informIWAPReceiveTimeout(ir_id[i].intValue());
			log.debug("AP_Waiting_Buffer.checkTimeout(), Inform IW Waiting Timeout End");
		}
	}

	public AP_Waiting_Buffer() {
	}
}
