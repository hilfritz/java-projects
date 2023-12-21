package itransport.diss.push.util.ws;

import itransport.diss.push.client.intf.RoadOpeningCallbackInterface;
import itransport.diss.push.util.PushHelper;

import org.apache.log4j.Logger;

public class CallRoadOpeningWebService implements Runnable {
	private static Logger					log					= Logger.getLogger(CallRoadOpeningWebService.class);

	private RoadOpeningCallbackInterface	roadOpeningCallback	= null;
	private String							service				= null;
	private String							userName			= null;

	public CallRoadOpeningWebService(RoadOpeningCallbackInterface roadOpeningCallback, String service, String userName) {
		this.roadOpeningCallback = roadOpeningCallback;
		this.service = service;
		this.userName = userName;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleRoadOpeningPush(roadOpeningCallback, service, userName);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}
}
