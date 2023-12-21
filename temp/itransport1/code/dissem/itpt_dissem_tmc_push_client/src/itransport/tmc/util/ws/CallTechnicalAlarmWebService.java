package itransport.tmc.util.ws;

import itransport.tmc.client.intf.TechnicalAlarmCallbackInterface;
import itransport.tmc.util.PushHelper;

import org.apache.log4j.Logger;

public class CallTechnicalAlarmWebService implements Runnable {
	private static Logger					log						= Logger.getLogger(CallTechnicalAlarmWebService.class);

	private TechnicalAlarmCallbackInterface	technicalAlarmCallback	= null;
	private String							tmcType					= null;

	public CallTechnicalAlarmWebService(TechnicalAlarmCallbackInterface technicalAlarmCallback, String tmcType) {
		this.technicalAlarmCallback = technicalAlarmCallback;
		this.tmcType = tmcType;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleTechnicalAlarmPush(technicalAlarmCallback, tmcType);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
