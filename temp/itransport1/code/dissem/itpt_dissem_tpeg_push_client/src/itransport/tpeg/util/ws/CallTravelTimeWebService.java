package itransport.tpeg.util.ws;

import itransport.tpeg.client.intf.TravelTimeCallbackInterface;
import itransport.tpeg.util.PushHelper;

import org.apache.log4j.Logger;

public class CallTravelTimeWebService implements Runnable {
	private static Logger				log					= Logger.getLogger(CallTravelTimeWebService.class);

	private TravelTimeCallbackInterface	travelTimeCallback	= null;
	private String						tpegType			= null;

	public CallTravelTimeWebService(TravelTimeCallbackInterface travelTimeCallback, String tpegType) {
		this.travelTimeCallback = travelTimeCallback;
		this.tpegType = tpegType;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleTravelTimePush(travelTimeCallback, tpegType);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
