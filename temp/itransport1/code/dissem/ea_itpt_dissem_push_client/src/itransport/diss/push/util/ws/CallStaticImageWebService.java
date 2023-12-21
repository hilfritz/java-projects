package itransport.diss.push.util.ws;

import itransport.diss.push.client.intf.StaticImageCallbackInterface;
import itransport.diss.push.util.PushHelper;

import org.apache.log4j.Logger;

public class CallStaticImageWebService implements Runnable {
	private static Logger					log					= Logger.getLogger(CallStaticImageWebService.class);

	private StaticImageCallbackInterface	staticImageCallback	= null;
	private String							service				= null;
	private String							userName			= null;

	public CallStaticImageWebService(StaticImageCallbackInterface staticImageCallback, String service, String userName) {
		this.staticImageCallback = staticImageCallback;
		this.service = service;
		this.userName = userName;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleStaticImageDataPush(staticImageCallback, service, userName);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
