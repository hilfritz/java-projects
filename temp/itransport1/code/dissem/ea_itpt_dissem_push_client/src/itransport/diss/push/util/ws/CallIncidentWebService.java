package itransport.diss.push.util.ws;

import itransport.diss.push.client.intf.IncidentCallbackInterface;
import itransport.diss.push.util.PushHelper;

import org.apache.log4j.Logger;

public class CallIncidentWebService implements Runnable {
	private static Logger				log					= Logger.getLogger(CallIncidentWebService.class);

	private IncidentCallbackInterface	incidentCallback	= null;
	private String						service				= null;
	private String						userName			= null;

	public CallIncidentWebService(IncidentCallbackInterface incidentCallback, String service, String userName) {
		this.incidentCallback = incidentCallback;
		this.service = service;
		this.userName = userName;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleIncidentPush(incidentCallback, service, userName);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
