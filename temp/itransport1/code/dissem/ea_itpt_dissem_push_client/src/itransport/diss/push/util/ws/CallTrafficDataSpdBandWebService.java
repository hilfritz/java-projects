package itransport.diss.push.util.ws;

import itransport.diss.push.client.intf.TrafficDataSpdBandCallbackInterface;
import itransport.diss.push.util.PushHelper;

import org.apache.log4j.Logger;

public class CallTrafficDataSpdBandWebService implements Runnable {
	private static Logger						log							= Logger.getLogger(CallTrafficDataSpdBandWebService.class);

	private TrafficDataSpdBandCallbackInterface	trafficDataSpdBandCallback	= null;
	private String								service						= null;
	private String								userName					= null;

	public CallTrafficDataSpdBandWebService(TrafficDataSpdBandCallbackInterface trafficDataSpdBandCallback,
											String service,
											String userName) {
		this.trafficDataSpdBandCallback = trafficDataSpdBandCallback;
		this.service = service;
		this.userName = userName;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleTrafficDataSpdBandPush(trafficDataSpdBandCallback, service, userName);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}
}
