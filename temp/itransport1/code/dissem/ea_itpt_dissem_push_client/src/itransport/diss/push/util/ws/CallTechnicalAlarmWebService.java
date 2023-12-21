package itransport.diss.push.util.ws;

import itransport.diss.push.client.intf.TechnicalAlarmCallbackInterface;
import itransport.diss.push.util.PushHelper;

import org.apache.log4j.Logger;

public class CallTechnicalAlarmWebService implements Runnable {
	private static Logger					log						= Logger.getLogger(CallTechnicalAlarmWebService.class);

	private TechnicalAlarmCallbackInterface	technicalAlarmCallback	= null;
	private String							service					= null;
	private String							userName				= null;

	public CallTechnicalAlarmWebService(TechnicalAlarmCallbackInterface technicalAlarmCallback,
										String service,
										String userName) {
		this.technicalAlarmCallback = technicalAlarmCallback;
		this.service = service;
		this.userName = userName;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleTechnicalAlarmPush(technicalAlarmCallback, service, userName);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}
}
