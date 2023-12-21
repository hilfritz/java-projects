package itransport.tpeg.util.ws;

import itransport.tpeg.client.intf.TechnicalAlarmCallbackInterface;
import itransport.tpeg.util.PushHelper;

import org.apache.log4j.Logger;

public class CallTechnicalAlarmWebService implements Runnable {
	private static Logger					log						= Logger.getLogger(CallTechnicalAlarmWebService.class);

	private TechnicalAlarmCallbackInterface	technicalAlarmCallback	= null;
	private String							tpegType				= null;

	public CallTechnicalAlarmWebService(TechnicalAlarmCallbackInterface technicalAlarmCallback, String tpegType) {
		this.technicalAlarmCallback = technicalAlarmCallback;
		this.tpegType = tpegType;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleTechnicalAlarmPush(technicalAlarmCallback, tpegType);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
