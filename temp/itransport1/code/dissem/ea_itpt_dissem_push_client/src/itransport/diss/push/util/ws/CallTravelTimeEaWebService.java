package itransport.diss.push.util.ws;

import itransport.diss.push.client.intf.TravelTimeEaCallbackInterface;
import itransport.diss.push.util.PushHelper;

import org.apache.log4j.Logger;

public class CallTravelTimeEaWebService implements Runnable {
	private static Logger					log						= Logger.getLogger(CallTravelTimeEaWebService.class);

	private TravelTimeEaCallbackInterface	travelTimeEaCallback	= null;
	private String							service					= null;
	private String							userName				= null;

	public CallTravelTimeEaWebService(	TravelTimeEaCallbackInterface travelTimeEaCallback,
										String service,
										String userName) {
		this.travelTimeEaCallback = travelTimeEaCallback;
		this.service = service;
		this.userName = userName;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleTravelTimeEaPush(travelTimeEaCallback, service, userName);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}
}
