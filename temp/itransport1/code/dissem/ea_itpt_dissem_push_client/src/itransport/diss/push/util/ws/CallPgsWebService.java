package itransport.diss.push.util.ws;

import itransport.diss.push.client.intf.PGSCallbackInterface;
import itransport.diss.push.util.PushHelper;

import org.apache.log4j.Logger;

public class CallPgsWebService implements Runnable {

	private static Logger			log						= Logger.getLogger(CallPgsWebService.class);

	private PGSCallbackInterface	pgsCallbackInterface	= null;
	private String					service					= null;
	private String					userName				= null;

	public CallPgsWebService(PGSCallbackInterface pgsCallbackInterface, String service, String userName) {
		this.pgsCallbackInterface = pgsCallbackInterface;
		this.service = service;
		this.userName = userName;
	}

	@Override
	public void run() {
		try {
			PushHelper.handlePgsPush(pgsCallbackInterface, service, userName);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}
}
