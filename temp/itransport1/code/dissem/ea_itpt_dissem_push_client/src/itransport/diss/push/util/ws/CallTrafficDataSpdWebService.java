package itransport.diss.push.util.ws;

import itransport.diss.push.client.intf.TrafficDataSpdCallbackInterface;
import itransport.diss.push.util.PushHelper;

import org.apache.log4j.Logger;

public class CallTrafficDataSpdWebService implements Runnable {
	private static Logger					log						= Logger.getLogger(CallTrafficDataSpdWebService.class);

	private TrafficDataSpdCallbackInterface	trafficDataSpdCallback	= null;
	private String							service					= null;
	private String							userName				= null;

	public CallTrafficDataSpdWebService(TrafficDataSpdCallbackInterface trafficDataSpdCallback,
										String service,
										String userName) {
		this.trafficDataSpdCallback = trafficDataSpdCallback;
		this.service = service;
		this.userName = userName;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleTrafficDataSpdPush(trafficDataSpdCallback, service, userName);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}
}
