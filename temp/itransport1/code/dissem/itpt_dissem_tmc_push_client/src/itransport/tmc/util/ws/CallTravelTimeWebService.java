package itransport.tmc.util.ws;

import itransport.tmc.client.intf.TravelTimeCallbackInterface;
import itransport.tmc.util.PushHelper;

import org.apache.log4j.Logger;

public class CallTravelTimeWebService implements Runnable {
	private static Logger				log					= Logger.getLogger(CallTravelTimeWebService.class);

	private TravelTimeCallbackInterface	travelTimeCallback	= null;
	private String						tmcType				= null;

	public CallTravelTimeWebService(TravelTimeCallbackInterface travelTimeCallback, String tmcType) {
		this.travelTimeCallback = travelTimeCallback;
		this.tmcType = tmcType;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleTravelTimePush(travelTimeCallback, tmcType);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
