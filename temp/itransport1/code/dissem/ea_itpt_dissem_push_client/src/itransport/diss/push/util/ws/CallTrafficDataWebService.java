package itransport.diss.push.util.ws;

import itransport.diss.push.client.intf.TrafficDataCallbackInterface;
import itransport.diss.push.util.PushHelper;

import org.apache.log4j.Logger;

public class CallTrafficDataWebService implements Runnable {
	private static Logger					log					= Logger.getLogger(CallTrafficDataWebService.class);

	private TrafficDataCallbackInterface	trafficDataCallback	= null;
	private String							service				= null;
	private String							userName			= null;

	public CallTrafficDataWebService(TrafficDataCallbackInterface trafficDataCallback, String service, String userName) {
		this.trafficDataCallback = trafficDataCallback;
		this.service = service;
		this.userName = userName;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleTrafficDataPush(trafficDataCallback, service, userName);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
