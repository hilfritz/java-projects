package itransport.tmc.util.ws;

import itransport.tmc.client.intf.PgsCallbackInterface;
import itransport.tmc.util.PushHelper;

import org.apache.log4j.Logger;

public class CallPgsWebService implements Runnable {
	private static Logger			log			= Logger.getLogger(CallPgsWebService.class);

	private PgsCallbackInterface	pgsCallback	= null;
	private String					tmcType		= null;

	public CallPgsWebService(PgsCallbackInterface pgsCallback, String tmcType) {
		this.pgsCallback = pgsCallback;
		this.tmcType = tmcType;
	}

	@Override
	public void run() {
		try {
			PushHelper.handlePgsPush(pgsCallback, tmcType);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
