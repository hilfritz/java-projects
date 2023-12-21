package itransport.diss.push.util.ws;

import itransport.diss.push.client.intf.VMSCallbackInterface;
import itransport.diss.push.util.PushHelper;

import org.apache.log4j.Logger;

public class CallVMSWebService implements Runnable {
	private static Logger			log			= Logger.getLogger(CallVMSWebService.class);

	private VMSCallbackInterface	vmsCallback	= null;
	private String					service		= null;
	private String					userName	= null;

	public CallVMSWebService(VMSCallbackInterface vmsCallback, String service, String userName) {
		this.vmsCallback = vmsCallback;
		this.service = service;
		this.userName = userName;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleVMSPush(vmsCallback, service, userName);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
