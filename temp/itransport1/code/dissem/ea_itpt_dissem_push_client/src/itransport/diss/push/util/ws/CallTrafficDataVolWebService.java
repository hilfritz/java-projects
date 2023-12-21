package itransport.diss.push.util.ws;

import itransport.diss.push.client.intf.TrafficDataVolCallbackInterface;
import itransport.diss.push.util.PushHelper;

import org.apache.log4j.Logger;

public class CallTrafficDataVolWebService implements Runnable {
	private static Logger					log						= Logger.getLogger(CallTrafficDataVolWebService.class);

	private TrafficDataVolCallbackInterface	trafficDataVolCallback	= null;
	private String							service					= null;
	private String							userName				= null;

	public CallTrafficDataVolWebService(TrafficDataVolCallbackInterface trafficDataVolCallback,
										String service,
										String userName) {
		this.trafficDataVolCallback = trafficDataVolCallback;
		this.service = service;
		this.userName = userName;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleTrafficDataVolPush(trafficDataVolCallback, service, userName);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}
}
