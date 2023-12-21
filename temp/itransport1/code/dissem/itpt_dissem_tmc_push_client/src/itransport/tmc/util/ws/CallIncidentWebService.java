package itransport.tmc.util.ws;

import itransport.tmc.client.intf.IncidentCallbackInterface;
import itransport.tmc.util.PushHelper;

import org.apache.log4j.Logger;

public class CallIncidentWebService implements Runnable {
	private static Logger				log					= Logger.getLogger(CallIncidentWebService.class);

	private IncidentCallbackInterface	incidentCallback	= null;
	private String						tmcType				= null;

	public CallIncidentWebService(IncidentCallbackInterface incidentCallback, String tmcType) {
		this.incidentCallback = incidentCallback;
		this.tmcType = tmcType;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleIncidentPush(incidentCallback, tmcType);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
