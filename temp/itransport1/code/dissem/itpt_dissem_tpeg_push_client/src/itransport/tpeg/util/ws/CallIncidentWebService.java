package itransport.tpeg.util.ws;

import itransport.tpeg.client.intf.IncidentCallbackInterface;
import itransport.tpeg.util.PushHelper;

import org.apache.log4j.Logger;

public class CallIncidentWebService implements Runnable {
	private static Logger				log					= Logger.getLogger(CallIncidentWebService.class);

	private IncidentCallbackInterface	incidentCallback	= null;
	private String						tpegType			= null;

	public CallIncidentWebService(IncidentCallbackInterface incidentCallback, String tpegType) {
		this.incidentCallback = incidentCallback;
		this.tpegType = tpegType;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleIncidentPush(incidentCallback, tpegType);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
