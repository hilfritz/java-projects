package itransportEA.oim.intf.ea.schedule;

import org.apache.log4j.Logger;

import itransport.utils.run.Sched.SchedJob;
import itransportEA.TravelTimeData;
import itransportEA.oim.intf.ea.buffer.TravelTimeManager;
import itransportEA.oim.intf.ea.corba.client.EAClient;
import itransportEA.oim.intf.ea.util.BeanFactory;
import itransportEA.oim.intf.ea.util.Constant;

/**
 * Send EMAS Travel Time to EA in 5 mins interval
 * 
 * @author mindy.tan
 * 
 */
public class Travel_Time_Update_Task extends SchedJob {

	private final EAClient _client = BeanFactory.getEAITClient();
	private final TravelTimeManager manager = BeanFactory.getTravelTimeManager();

	private final Logger logger = Logger.getLogger(this.getClass());

	@Override
	public void exec() {

		if (_client.isConnected()) {

			try {
				TravelTimeData[] list = manager.getList();
				logger.info("SendTravelTime(), START. list size=" + list.length);

				int ret = _client.send_TravelTime_Update(list);
				logger.info("SendTravelTime(), END. ret=" + ret);

				if (ret == Constant.SUCCESS) {
					manager.clear();
					logger.info("SendTravelTime(), END.Successful. Clear buffer");
				}
			} catch (Exception e) {
				logger.error("Error sending travel time message", e);
			}
		} else {
			logger.warn("OI_IT_Link is down()");
		}
	}

}
