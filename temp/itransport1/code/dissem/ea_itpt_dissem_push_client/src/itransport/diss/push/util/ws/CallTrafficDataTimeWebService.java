package itransport.diss.push.util.ws;

import itransport.diss.push.client.intf.TrafficDataTimeCallbackInterface;
import itransport.diss.push.util.PushHelper;

import org.apache.log4j.Logger;

public class CallTrafficDataTimeWebService implements Runnable {
	private static Logger						log						= Logger.getLogger(CallTrafficDataTimeWebService.class);

	private TrafficDataTimeCallbackInterface	trafficDataTimeCallback	= null;
	private String								service					= null;
	private String								userName				= null;

	public CallTrafficDataTimeWebService(	TrafficDataTimeCallbackInterface trafficDataTimeCallback,
											String service,
											String userName) {
		this.trafficDataTimeCallback = trafficDataTimeCallback;
		this.service = service;
		this.userName = userName;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleTrafficDataTimePush(trafficDataTimeCallback, service, userName);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
