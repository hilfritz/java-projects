package itransport.diss.push.util;

import itransport.diss.push.client.CallbackInterfaces;
import itransport.diss.push.client.file.ERPRateToFileCallback;
import itransport.diss.push.client.file.FullGraphicVMSToFileCallback;
import itransport.diss.push.client.file.IncidentToFileCallback;
import itransport.diss.push.client.file.PGSToFileCallback;
import itransport.diss.push.client.file.PlannedRoadOpeningToFileCallback;
import itransport.diss.push.client.file.RoadOpeningToFileCallback;
import itransport.diss.push.client.file.StaticFileToFileCallback;
import itransport.diss.push.client.file.StaticImageToFileCallback;
import itransport.diss.push.client.file.TechnicalAlarmToFileCallback;
import itransport.diss.push.client.file.TrafficDataSpdBandToFileCallback;
import itransport.diss.push.client.file.TrafficDataSpdToFileCallback;
import itransport.diss.push.client.file.TrafficDataTimeToFileCallback;
import itransport.diss.push.client.file.TrafficDataToFileCallback;
import itransport.diss.push.client.file.TrafficDataVolToFileCallback;
import itransport.diss.push.client.file.TravelTimeEaToFileCallback;
import itransport.diss.push.client.file.TravelTimeToFileCallback;
import itransport.diss.push.client.file.VMSToFileCallback;
import itransport.diss.push.stub.DissemWsStub;
import itransport.diss.push.stub.DissemWsStub.VerifyLogin;

import java.rmi.RemoteException;
import java.util.Arrays;

import org.apache.axis2.AxisFault;
import org.apache.axis2.client.ServiceClient;
import org.apache.axis2.client.Stub;
import org.apache.axis2.context.ConfigurationContext;
import org.apache.axis2.transport.http.HTTPConstants;
import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.MultiThreadedHttpConnectionManager;
import org.apache.commons.httpclient.params.HttpConnectionManagerParams;
import org.apache.log4j.Logger;

public class DissemServerUtil {
	private static Logger		log				= Logger.getLogger(DissemServerUtil.class);

	private static DissemWsStub	dissemWsStub	= null;

	static {
		try {
			dissemWsStub = new DissemWsStub();
			updateStub(dissemWsStub, 100, 50);
			dissemWsStub._getServiceClient().getOptions().setProperty(ServiceClient.AUTO_OPERATION_CLEANUP, false);
			dissemWsStub._getServiceClient().getOptions().setProperty(HTTPConstants.SO_TIMEOUT, 90000);
			dissemWsStub._getServiceClient().getOptions().setProperty(HTTPConstants.CONNECTION_TIMEOUT, 90000);
		} catch (AxisFault e) {
			log.error("Error in creating web service stub: " + e.getMessage(), e);
		}
	}

	public static void loginToDissemServer(String username, String password, CallbackInterfaces callbackInterfaces) {

		try {
			VerifyLogin param = new VerifyLogin();
			param.setUsername(username);
			param.setPassword(password);
			String[] resultsFromServer = dissemWsStub.verifyLogin(param).get_return();

			boolean isValidLogin = false;

			if (resultsFromServer != null && resultsFromServer.length > 0) {
				isValidLogin = Boolean.parseBoolean(resultsFromServer[0]);

				// Remove first element which is the result of login attempt
				resultsFromServer = Arrays.copyOfRange(resultsFromServer, 1, resultsFromServer.length);
			}

			// If login not valid, do not call web service
			if (isValidLogin) {

				// The rest of the list contains the services subscribed by the
				// user
				for (String service : resultsFromServer) {
					// Try to trigger web service based on service
					PushHelper.triggerWebServiceBasedOnService(callbackInterfaces, service, username);
				}

			} else {
				log.warn("User is not authorised to receive traffic data.");
			}
		} catch (RemoteException e) {
			log.error("Error when logining to Dissem Server: " + e.getMessage(), e);
		}
	}

	public static DissemWsStub getDissemWsStub() {
		return dissemWsStub;
	}

	private static void updateStub(Stub stub, int maxTotal, int maxPerHost) {
		MultiThreadedHttpConnectionManager httpConnectionManager = new MultiThreadedHttpConnectionManager();

		HttpConnectionManagerParams params = httpConnectionManager.getParams();
		if (params == null) {
			params = new HttpConnectionManagerParams();
		}
		params.setMaxTotalConnections(maxTotal);
		params.setDefaultMaxConnectionsPerHost(maxPerHost);
		params.setConnectionTimeout(90000);
		params.setSoTimeout(90000);
		httpConnectionManager.setParams(params);

		HttpClient httpClient = new HttpClient(httpConnectionManager);
		ServiceClient serviceClient = stub._getServiceClient();
		ConfigurationContext context = serviceClient.getServiceContext().getConfigurationContext();
		context.setProperty(HTTPConstants.CACHED_HTTP_CLIENT, httpClient);
	}

	// This method will generate CallbackInterfaces with default callback
	// populated
	public static CallbackInterfaces generateDefaultCallbackInterfaces() {
		CallbackInterfaces callbackInterfaces = new CallbackInterfaces();

		callbackInterfaces.setIncidentCallback(new IncidentToFileCallback());
		callbackInterfaces.setTrafficDataCallback(new TrafficDataToFileCallback());
		callbackInterfaces.setTrafficDataVolCallback(new TrafficDataVolToFileCallback());
		callbackInterfaces.setTrafficDataTimeCallback(new TrafficDataTimeToFileCallback());
		callbackInterfaces.setTrafficDataSpdCallback(new TrafficDataSpdToFileCallback());
		callbackInterfaces.setTrafficDataSpdBandCallback(new TrafficDataSpdBandToFileCallback());
		callbackInterfaces.setErpRateCallback(new ERPRateToFileCallback());
		callbackInterfaces.setTechnicalAlarmCallback(new TechnicalAlarmToFileCallback());
		callbackInterfaces.setRoadOpeningCallback(new RoadOpeningToFileCallback());
		callbackInterfaces.setPlannedRoadOpeningCallback(new PlannedRoadOpeningToFileCallback());
		callbackInterfaces.setTravelTimeCallback(new TravelTimeToFileCallback());
		callbackInterfaces.setVmsCallback(new VMSToFileCallback());
		callbackInterfaces.setPgsCallbackInterface(new PGSToFileCallback());
		callbackInterfaces.setStaticFileCallback(new StaticFileToFileCallback());
		callbackInterfaces.setStaticImageCallback(new StaticImageToFileCallback());
		callbackInterfaces.setTravelTimeEaCallback(new TravelTimeEaToFileCallback());
		callbackInterfaces.setFgvmsCallback(new FullGraphicVMSToFileCallback());

		return callbackInterfaces;
	}
}
