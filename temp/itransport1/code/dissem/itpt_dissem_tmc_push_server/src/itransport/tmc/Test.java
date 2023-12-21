package itransport.tmc;

import itransport.tmc.dataobject.TmcIncidentDO;
import itransport.tmc.utils.TmcUtil;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Test {

	public static void main(String[] args) {
		TmcIncidentDO incident = new TmcIncidentDO();
		incident.setLaneBlockage("29999991212");
		HashMap<String, String> lanesBlockage = TmcUtil.generateLaneBlockageTmcEvents(incident);
		Set<Entry<String, String>> values = lanesBlockage.entrySet();
		Iterator<Entry<String, String>> it = values.iterator();

		while (it.hasNext()) {
			Map.Entry<String, String> entry = (Map.Entry<String, String>) it.next();
			System.out.println("Event=" + entry.getKey() + ", Q=" + entry.getValue());
		}
	}
}
