package itransport.tpeg.util;

import itransport.tpeg.client.CallbackInterfaces;
import itransport.tpeg.client.file.EATravelTimeToFileCallback;
import itransport.tpeg.client.file.IncidentToFileCallback;
import itransport.tpeg.client.file.PlannedRoadworkToFileCallback;
import itransport.tpeg.client.file.RoadworkToFileCallback;
import itransport.tpeg.client.file.TechnicalAlarmToFileCallback;
import itransport.tpeg.client.file.TrafficSpeedToFileCallback;
import itransport.tpeg.client.file.TravelTimeToFileCallback;
import itransport.tpeg.ws.TpegWsStub;
import itransport.tpeg.ws.TpegWsStub.ClientLogin;

import java.rmi.RemoteException;

import org.apache.axis2.AxisFault;
import org.apache.axis2.client.ServiceClient;
import org.apache.axis2.context.ConfigurationContext;
import org.apache.axis2.transport.http.HTTPConstants;
import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.MultiThreadedHttpConnectionManager;
import org.apache.commons.httpclient.params.HttpConnectionManagerParams;
import org.apache.log4j.Logger;

public class TpegServerUtil {
	private static Logger		log			= Logger.getLogger(TpegServerUtil.class);

	private static TpegWsStub	tpegWsStub	= null;

	static {
		try {
			tpegWsStub = new TpegWsStub();
			tpegWsStub._getServiceClient().getOptions().setProperty(HTTPConstants.SO_TIMEOUT, 90000);
			updateStub(100, 25);
		} catch (AxisFault e) {
			log.error("Error in creating web service stub: " + e.getMessage(), e);
		}
	}

	public static TpegWsStub getTpegWsStub() {
		return tpegWsStub;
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
		ServiceClient serviceClient = tpegWsStub._getServiceClient();
		ConfigurationContext context = serviceClient.getServiceContext().getConfigurationContext();
		context.setProperty(HTTPConstants.CACHED_HTTP_CLIENT, httpClient);
	}

	public static void loginToTpegServer(String username, String password, CallbackInterfaces callbackInterfaces) {

		try {
			ClientLogin param = new ClientLogin();
			param.setUsername(username);
			param.setPassword(password);
			String[] resultsFromServer = tpegWsStub.clientLogin(param).get_return();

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
			log.error("Error when logining to TPEG Server: " + e.getMessage(), e);
		}
	}

	public static CallbackInterfaces generateDefaultCallbackInterfaces() {
		CallbackInterfaces callbackInterfaces = new CallbackInterfaces();

		callbackInterfaces.setIncidentCallback(new IncidentToFileCallback());
		callbackInterfaces.setTrafficSpeedCallback(new TrafficSpeedToFileCallback());
		callbackInterfaces.setTechnicalAlarmCallback(new TechnicalAlarmToFileCallback());
		callbackInterfaces.setTravelTimeCallback(new TravelTimeToFileCallback());
		callbackInterfaces.setRoadworkCallback(new RoadworkToFileCallback());
		callbackInterfaces.setPlannedRoadworkCallback(new PlannedRoadworkToFileCallback());
		callbackInterfaces.setEATravelTimeCallback(new EATravelTimeToFileCallback());
		return callbackInterfaces;
	}

}
