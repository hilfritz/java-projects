package itransport.tpeg.util.ws;

import itransport.tpeg.client.intf.PlannedRoadworkCallbackInterface;
import itransport.tpeg.util.PushHelper;

import org.apache.log4j.Logger;

public class CallPlannedRoadworkWebService implements Runnable {
	private static Logger						log						= Logger.getLogger(CallPlannedRoadworkWebService.class);

	private PlannedRoadworkCallbackInterface	plannedRoadworkCallback	= null;
	private String								tpegType				= null;

	public CallPlannedRoadworkWebService(PlannedRoadworkCallbackInterface plannedRoadworkCallback, String tpegType) {
		this.plannedRoadworkCallback = plannedRoadworkCallback;
		this.tpegType = tpegType;
	}

	@Override
	public void run() {
		try {
			PushHelper.handlePlannedRoadworkPush(plannedRoadworkCallback, tpegType);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
