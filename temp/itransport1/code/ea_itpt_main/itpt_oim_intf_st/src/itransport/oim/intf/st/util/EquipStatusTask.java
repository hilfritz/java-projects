package itransport.oim.intf.st.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Timer;
import java.util.TimerTask;

import org.apache.log4j.Logger;

public class EquipStatusTask extends TimerTask {
	private static Logger					log					= Logger.getLogger(EquipStatusTask.class);

	private static final Timer				timer				= new Timer(true);
	private static final Map<String, Date>	equipIdTimestamp	= Collections.synchronizedMap(new HashMap<String, Date>());

	public static void init() {
		try {
			timer.schedule(new EquipStatusTask(), 10 * 1000, 1 * 1000);
		} catch (Exception ex) {
			log.error("Error in EquipStatusTask.init", ex);
		}
	}

	@Override
	public void run() {
		try {
			ArrayList<String> equipIdsToBeSent = new ArrayList<String>();

			synchronized (equipIdTimestamp) {
				Iterator<Entry<String, Date>> it = equipIdTimestamp.entrySet().iterator();

				Date currentDate = new Date();
				while (it.hasNext()) {
					Entry<String, Date> entry = it.next();

					if (currentDate.getTime() - entry.getValue().getTime() >= STProperties.getEquipStatusTaskBufferThreshold()) {
						equipIdsToBeSent.add(entry.getKey());
						it.remove();
					}
				}

				if (equipIdsToBeSent.size() > 0) {
					log.info("After removal for sending, equipIdTimestamp.size=" + equipIdTimestamp.size()
								+ " equipIdsToBeSent.size=" + equipIdsToBeSent.size());
					BeanFactory.getOIEITClient().refresh_GIS(equipIdsToBeSent.toArray(new String[0]));
				}
			}

		} catch (Exception ex) {
			log.error("Error in EquipStatusTask.run", ex);
		}
	}

	public static void addEquipment(String equipId) {
		if (!equipIdTimestamp.containsKey(equipId)) {
			Date currentDate = new Date();
			log.info("equipIdTimestamp.addEquipment, " + equipId + "=" + currentDate);
			equipIdTimestamp.put(equipId, currentDate);
		}
		//return Constant.SUCCESS;
	}
}
