package itransport.diss.push.util.ws;

import itransport.diss.push.client.intf.FullGraphicVMSCallbackInterface;
import itransport.diss.push.client.intf.VMSCallbackInterface;
import itransport.diss.push.util.PushHelper;

import org.apache.log4j.Logger;

/**
 * 
 * @author dwang
 *
 */
public class CallFullGraphicVMSWebService implements Runnable {
	private static Logger			log			= Logger.getLogger(CallFullGraphicVMSWebService.class);

	private FullGraphicVMSCallbackInterface	fgvmsCallback	= null;
	private String							service		= null;
	private String							userName	= null;

	public CallFullGraphicVMSWebService(FullGraphicVMSCallbackInterface fgvmsCallback, String service, String userName) {
		this.fgvmsCallback = fgvmsCallback;
		this.service = service;
		this.userName = userName;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleFullGraphicVMSPush(fgvmsCallback, service, userName);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
