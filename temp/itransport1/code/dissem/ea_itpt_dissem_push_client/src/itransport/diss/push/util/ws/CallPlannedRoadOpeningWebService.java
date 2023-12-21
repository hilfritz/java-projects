package itransport.diss.push.util.ws;

import itransport.diss.push.client.intf.PlannedRoadOpeningCallbackInterface;
import itransport.diss.push.util.PushHelper;

import org.apache.log4j.Logger;

public class CallPlannedRoadOpeningWebService implements Runnable {
	private static Logger						log							= Logger.getLogger(CallPlannedRoadOpeningWebService.class);

	private PlannedRoadOpeningCallbackInterface	plannedRoadOpeningCallback	= null;
	private String								service						= null;
	private String								userName					= null;

	public CallPlannedRoadOpeningWebService(PlannedRoadOpeningCallbackInterface plannedRoadOpeningCallback,
											String service,
											String userName) {
		this.plannedRoadOpeningCallback = plannedRoadOpeningCallback;
		this.service = service;
		this.userName = userName;
	}

	@Override
	public void run() {
		try {
			PushHelper.handlePlannedRoadOpeningPush(plannedRoadOpeningCallback, service, userName);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}
}
