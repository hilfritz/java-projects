package itransport.tpeg.util.ws;

import itransport.tpeg.client.intf.TrafficSpeedCallbackInterface;
import itransport.tpeg.util.PushHelper;

import org.apache.log4j.Logger;

public class CallTrafficSpeedWebService implements Runnable {
	private static Logger					log						= Logger.getLogger(CallTrafficSpeedWebService.class);

	private TrafficSpeedCallbackInterface	trafficSpeedCallback	= null;
	private String							tpegType				= null;

	public CallTrafficSpeedWebService(TrafficSpeedCallbackInterface trafficSpeedCallback, String tpegType) {
		this.trafficSpeedCallback = trafficSpeedCallback;
		this.tpegType = tpegType;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleTrafficSpeedPush(trafficSpeedCallback, tpegType);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
