package itransport.oim.oie.corba.client;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Wrapper class to hold CorbaClientIW in a Map. A CORBA client of
 * an IW will be kept in this buffer after the operator log-in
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
 * @see CorbaClientIWs
 */

class CorbaClientIWsBuffer {
	private Map<String, CorbaClientIW> _map = new HashMap<String, CorbaClientIW>();

	public synchronized CorbaClientIW getCorbaClient(String iw_id) {
		return _map.get(iw_id);
	}

	public synchronized void add(String iw_id, CorbaClientIW iwclient) {
		_map.put(iw_id, iwclient);
	}

	public synchronized void delete(String iw_id) {
		_map.remove(iw_id);
	}

	public CorbaClientIWsBuffer() {
	}
}
