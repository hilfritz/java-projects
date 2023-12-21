package itransport.oim.oie.ap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: One IR may have 2 ELS so one IR may have 2 AP, so OIE need to
 * merge this 2 AP togther before sending to IW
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

public class AP_Merge_Buffer {
	private Map<Integer, AP_Msg_Wrapper> _map = new HashMap<Integer, AP_Msg_Wrapper>(); // hold
																						// all
																						// ActionPlan
																						// item,
																						// key
																						// is
																						// either
																						// els1
																						// or
																						// els2

	private static Logger log = Logger.getLogger(AP_Merge_Buffer.class);

	/** add an action plan item into buffer */
	public synchronized void add(AP_Msg_Wrapper msg) {
		_map.put(new Integer(msg.getELSID()), msg);
	}

	/* delete an els id */
	public synchronized AP_Msg_Wrapper remove(int elsID) {
		return _map.remove(new Integer(elsID));
	}

	public void checkTimeout(int length) {
		List<AP_Msg_Wrapper> list = new LinkedList<AP_Msg_Wrapper>();
		synchronized (this) {
			Iterator<AP_Msg_Wrapper> it = _map.values().iterator();
			while (it.hasNext()) {
				AP_Msg_Wrapper msg = it.next();
				if (msg.timeout(length)) {
					log.info("AP_Receiving_Buffer.checkTimeout(), Merge Timeout For ELS ID=" + msg.getELSID()
							+ ", AP ID=" + msg.getAPID());
					list.add(msg);
					it.remove();
				}
			} // while
		} // synch

		while (list.size() > 0) {
			AP_Msg_Wrapper msg = list.remove(0);
			log.debug("AP_Receiving_Buffer.checkTimeout(), Inform IW Merge Timeout");
			APHandling.informIWAPMergeTimeout(msg.getIRID());
			log.debug("AP_Receiving_Buffer.checkTimeout(), Inform IW Merge Timeout End");
		}
	}

	public AP_Merge_Buffer() {
	}
}
