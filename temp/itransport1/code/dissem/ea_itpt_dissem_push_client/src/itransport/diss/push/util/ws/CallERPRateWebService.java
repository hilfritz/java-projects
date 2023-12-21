package itransport.diss.push.util.ws;

import itransport.diss.push.client.intf.ERPRateCallbackInterface;
import itransport.diss.push.util.PushHelper;

import org.apache.log4j.Logger;

public class CallERPRateWebService implements Runnable {
	private static Logger				log				= Logger.getLogger(CallERPRateWebService.class);

	private ERPRateCallbackInterface	erpRateCallback	= null;
	private String						service			= null;
	private String						userName		= null;

	public CallERPRateWebService(ERPRateCallbackInterface erpRateCallback, String service, String userName) {
		this.erpRateCallback = erpRateCallback;
		this.service = service;
		this.userName = userName;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleERPRatePush(erpRateCallback, service, userName);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}
}
