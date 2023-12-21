package itransport.tmc.util;

import itransport.tmc.client.CallbackInterfaces;
import itransport.tmc.client.file.EATravelTimeToFileCallback;
import itransport.tmc.client.file.IncidentToFileCallback;
import itransport.tmc.client.file.LocationTableToFileCallback;
import itransport.tmc.client.file.PgsToFileCallback;
import itransport.tmc.client.file.TechnicalAlarmToFileCallback;
import itransport.tmc.client.file.TrafficSpeedToFileCallback;
import itransport.tmc.client.file.TravelTimeToFileCallback;
import itransport.tmc.ws.TmcWsStub;
import itransport.tmc.ws.TmcWsStub.ClientLogin;

import java.rmi.RemoteException;

import org.apache.axis2.AxisFault;
import org.apache.axis2.client.ServiceClient;
import org.apache.axis2.context.ConfigurationContext;
import org.apache.axis2.transport.http.HTTPConstants;
import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.MultiThreadedHttpConnectionManager;
import org.apache.commons.httpclient.params.HttpConnectionManagerParams;
import org.apache.log4j.Logger;

public class TmcServerUtil {
	private static Logger		log			= Logger.getLogger(TmcServerUtil.class);

	private static TmcWsStub	tmcWsStub	= null;

	static {
		try {
			tmcWsStub = new TmcWsStub();
			tmcWsStub._getServiceClient().getOptions().setProperty(HTTPConstants.SO_TIMEOUT, 90000);
			updateStub(100, 25);
		} catch (AxisFault e) {
			log.error("Error in creating web service stub: " + e.getMessage(), e);
		}
	}

	public static TmcWsStub getTmcWsStub() {
		return tmcWsStub;
	}

	private static void updateStub(int maxTotal, int maxPerHost) {
		MultiThreadedHttpConnectionManager httpConnectionManager = new MultiThreadedHttpConnectionManager();

		HttpConnectionManagerParams params = httpConnectionManager.getParams();
		if (params == null) {
			params = new HttpConnectionManagerParams();
		}
		params.setMaxTotalConnections(maxTotal);
		params.setDefaultMaxConnectionsPerHost(maxPerHost);
		httpConnectionManager.setParams(params);

		HttpClient httpClient = new HttpClient(httpConnectionManager);
		ServiceClient serviceClient = tmcWsStub._getServiceClient();
		ConfigurationContext context = serviceClient.getServiceContext().getConfigurationContext();
		context.setProperty(HTTPConstants.CACHED_HTTP_CLIENT, httpClient);
	}

	public static void loginToTmcServer(String username, String password, CallbackInterfaces callbackInterfaces) {

		try {
			ClientLogin param = new ClientLogin();
			param.setUsername(username);
			param.setPassword(password);
			String[] resultsFromServer = tmcWsStub.clientLogin(param).get_return();

			boolean isValidLogin = false;

			// Check if login pass
			if (resultsFromServer != null && resultsFromServer.length > 0 && resultsFromServer[0] != null) {
				isValidLogin = true;
			}

			// If login valid, then start to call web service
			if (isValidLogin) {

				// The rest of the list contains the services subscribed by the
				// user
				for (String service : resultsFromServer) {
					// Try to trigger web service based on service
					PushHelper.triggerWebServiceBasedOnService(callbackInterfaces, service);
				}

			} else {
				log.warn("User is not authorised to receive traffic data.");
			}
		} catch (RemoteException e) {
			log.error("Error when logining to TMC Server: " + e.getMessage(), e);
		}
	}

	public static CallbackInterfaces generateDefaultCallbackInterfaces() {
		CallbackInterfaces callbackInterfaces = new CallbackInterfaces();

		callbackInterfaces.setIncidentCallback(new IncidentToFileCallback());
		callbackInterfaces.setTrafficSpeedCallback(new TrafficSpeedToFileCallback());
		callbackInterfaces.setTechnicalAlarmCallback(new TechnicalAlarmToFileCallback());
		callbackInterfaces.setTravelTimeCallback(new TravelTimeToFileCallback());
		callbackInterfaces.setEATravelTimeCallback(new EATravelTimeToFileCallback());
		callbackInterfaces.setPgsCallback(new PgsToFileCallback());
		callbackInterfaces.setLocationTableCallback(new LocationTableToFileCallback());

		return callbackInterfaces;
	}

}
