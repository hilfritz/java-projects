package itransport.tmc.util.ws;

import itransport.tmc.client.intf.TrafficSpeedCallbackInterface;
import itransport.tmc.util.PushHelper;

import org.apache.log4j.Logger;

public class CallTrafficSpeedWebService implements Runnable {
	private static Logger					log						= Logger.getLogger(CallTrafficSpeedWebService.class);

	private TrafficSpeedCallbackInterface	trafficSpeedCallback	= null;
	private String							tmcType					= null;

	public CallTrafficSpeedWebService(TrafficSpeedCallbackInterface trafficSpeedCallback, String tmcType) {
		this.trafficSpeedCallback = trafficSpeedCallback;
		this.tmcType = tmcType;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleTrafficSpeedPush(trafficSpeedCallback, tmcType);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
