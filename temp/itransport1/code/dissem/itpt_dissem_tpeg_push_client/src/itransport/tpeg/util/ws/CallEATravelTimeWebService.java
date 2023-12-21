package itransport.tpeg.util.ws;

import itransport.tpeg.client.intf.EATravelTimeCallbackInterface;
import itransport.tpeg.util.PushHelper;

import org.apache.log4j.Logger;

public class CallEATravelTimeWebService implements Runnable {
	private static Logger				log					= Logger.getLogger(CallEATravelTimeWebService.class);

	private EATravelTimeCallbackInterface	eaTravelTimeCallback	= null;
	private String							tpegType				= null;

	public CallEATravelTimeWebService(EATravelTimeCallbackInterface eaTravelTimeCallback, String tpegType) {
		this.eaTravelTimeCallback = eaTravelTimeCallback;
		this.tpegType = tpegType;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleEATravelTimePush(eaTravelTimeCallback, tpegType);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
