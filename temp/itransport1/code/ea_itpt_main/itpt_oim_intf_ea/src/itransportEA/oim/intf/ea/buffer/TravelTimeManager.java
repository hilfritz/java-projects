package itransportEA.oim.intf.ea.buffer;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.apache.log4j.Logger;

import itransportEA.TravelTimeData;

public class TravelTimeManager {

	private Map<Integer, TravelTimeData> _buffer = new HashMap<Integer, TravelTimeData>();

	private static Logger logger = Logger.getLogger(TravelTimeManager.class);

	public synchronized void add(TravelTimeData[] travelTimeDataList) {
		for (TravelTimeData data : travelTimeDataList)
			_buffer.put(new Integer(data.ODID), data);
	}

	public TravelTimeData get(Integer odid) {
		return _buffer.get(odid);
	}

	public Map<Integer, TravelTimeData> getBuffer() {
		return _buffer;
	}

	public TravelTimeData[] getList() {
		Iterator<Integer> key = _buffer.keySet().iterator();

		TravelTimeData[] list = new TravelTimeData[_buffer.size()];

		for (int i = 0; i < list.length; i++) {
			if (key.hasNext()) {
				list[i] = _buffer.get(key.next());
			}

			logger.debug("[TravelTimeManager] getList(),data=" + list[i].toString());
		}

		return list;
	}

	public synchronized void clear() {
		_buffer.clear();
	}
}
