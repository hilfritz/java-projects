package itransport.tmc.util.ws;

import itransport.tmc.client.intf.EATravelTimeCallbackInterface;
import itransport.tmc.util.PushHelper;

import org.apache.log4j.Logger;

public class CallEATravelTimeWebService implements Runnable {
	private static Logger				log					= Logger.getLogger(CallEATravelTimeWebService.class);

	private EATravelTimeCallbackInterface	eaTravelTimeCallback	= null;
	private String							tmcType				= null;

	public CallEATravelTimeWebService(EATravelTimeCallbackInterface eaTravelTimeCallback, String tmcType) {
		this.eaTravelTimeCallback = eaTravelTimeCallback;
		this.tmcType = tmcType;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleEATravelTimePush(eaTravelTimeCallback, tmcType);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
