package itransport.tpeg.util.ws;

import itransport.tpeg.client.intf.RoadworkCallbackInterface;
import itransport.tpeg.util.PushHelper;

import org.apache.log4j.Logger;

public class CallRoadworkWebService implements Runnable {
	private static Logger				log					= Logger.getLogger(CallRoadworkWebService.class);

	private RoadworkCallbackInterface	roadworkCallback	= null;
	private String						tpegType			= null;

	public CallRoadworkWebService(RoadworkCallbackInterface roadworkCallback, String tpegType) {
		this.roadworkCallback = roadworkCallback;
		this.tpegType = tpegType;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleRoadworkPush(roadworkCallback, tpegType);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
