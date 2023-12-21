package itransport.diss.push.util.ws;

import itransport.diss.push.client.intf.TravelTimeCallbackInterface;
import itransport.diss.push.util.PushHelper;

import org.apache.log4j.Logger;

public class CallTravelTimeWebService implements Runnable {
	private static Logger				log					= Logger.getLogger(CallTravelTimeWebService.class);

	private TravelTimeCallbackInterface	travelTimeCallback	= null;
	private String						service				= null;
	private String						userName			= null;

	public CallTravelTimeWebService(TravelTimeCallbackInterface travelTimeCallback, String service, String userName) {
		this.travelTimeCallback = travelTimeCallback;
		this.service = service;
		this.userName = userName;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleTravelTimePush(travelTimeCallback, service, userName);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}
}
