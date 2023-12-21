package itransport.tmc.util.ws;

import itransport.tmc.client.intf.LocationTableCallbackInterface;
import itransport.tmc.util.PushHelper;

import org.apache.log4j.Logger;

public class CallLocationTableWebService implements Runnable {
	private static Logger					log						= Logger.getLogger(CallLocationTableWebService.class);

	private LocationTableCallbackInterface	locationTableCallback	= null;
	private String							tmcType					= null;

	public CallLocationTableWebService(LocationTableCallbackInterface locationTableCallback, String tmcType) {
		this.locationTableCallback = locationTableCallback;
		this.tmcType = tmcType;
	}

	@Override
	public void run() {
		try {
			PushHelper.handleLocationTablePush(locationTableCallback, tmcType);
		} catch (Exception e) {
			log.error("Error in calling web service: " + e.getMessage(), e);
		}
	}

}
