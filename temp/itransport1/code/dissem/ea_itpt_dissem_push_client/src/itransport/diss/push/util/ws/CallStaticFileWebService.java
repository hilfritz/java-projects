package itransport.diss.push.util.ws;

import itransport.diss.push.client.intf.StaticFileCallbackInterface;
import itransport.diss.push.util.PushHelper;

import org.apache.log4j.Logger;

public class CallStaticFileWebService implements Runnable {
	private static Logger				log					= Logger.getLogger(CallStaticFileWebService.class);

	private StaticFileCallbackInterface	staticFileCallback	= null;
	private String						service				= null;
	private String						userName			= null;

	public CallStaticFileWebService(StaticFileCallbackInterface staticFileCallback, String service, String userName) {
		this.staticFileCallback = staticFileCallback;
		this.service = service;
		this.userName = userName;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleStaticFileDataPush(staticFileCallback, service, userName);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
