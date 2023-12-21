package itransport.oim.oie.intf.emas;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.Configs;
/**
 * <p>Title: </p>
 * <p>Description: When any EMAS avalanche control sent to EMAS, OI will put the control item
 * in the buffer for getting ack back and judgement of time out</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET</p>
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 * @see EMAS_Avalanche_Item
 */
import itransport.utils.run.Sched.SchedJob;

public class EMAS_Avalanche_Buffer {
	private static Logger log = Logger.getLogger(EMAS_Avalanche_Buffer.class);

	private EMAS_Avalanche_Item _currentAvalancheFiltering = null;
	private final Map<String, EMAS_Avalanche_Item> _map = new HashMap<String, EMAS_Avalanche_Item>();

	private static EMAS_Avalanche_Buffer instance = null;

	private EMAS_Avalanche_Buffer() {
		// when oi engine starts, current avalanche filering set to default
		// when any avalanchen filtering settng get acknowleged, it will become
		// current
		_currentAvalancheFiltering = EMAS_Avalanche_Item.getDefaultItem();

	}

	public synchronized static EMAS_Avalanche_Buffer getInstance() {
		if (instance == null) {
			instance = new EMAS_Avalanche_Buffer();
		}
		return instance;
	}

	private void checkTimeout() {
		List<EMAS_Avalanche_Item> list = new LinkedList<EMAS_Avalanche_Item>();
		synchronized (this) {
			Iterator<EMAS_Avalanche_Item> it = _map.values().iterator();
			while (it.hasNext()) {
				EMAS_Avalanche_Item item = it.next();
				if (!item.isAcknowledged()) {
					if (item.checkTimeOut(Configs.getEMAS_RC_CCS_ACK_TIMEOUT(),
							Configs.getEMAS_RC_FELS_ACK_TIMEOUT())) {
						log.debug("Timeout Found for Avalanche Control:" + item.toString());
						item.setTimeOut();
						it.remove();
						list.add(item);
					}
				}
			} // while
		} // synchronized

		while (list.size() > 0) {
			EMAS_Avalanche_Item item = list.remove(0);
			item.informCCM();
		}
	}

	public synchronized void add(EMAS_Avalanche_Item item) {
		_map.put(item.getID(), item);
	}

	public synchronized void delete(String ID) {
		_map.remove(ID);
	}

	public synchronized EMAS_Avalanche_Item getItem(String ID) {
		return _map.get(ID);
	}

	public synchronized void setCurrentAvalancheFiltering(EMAS_Avalanche_Item item) {
		_currentAvalancheFiltering = item;
	}

	public synchronized EMAS_Avalanche_Item getCurrentAvalancheFiltering() {
		return _currentAvalancheFiltering;
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			getInstance().checkTimeout();
		}
	}
}
