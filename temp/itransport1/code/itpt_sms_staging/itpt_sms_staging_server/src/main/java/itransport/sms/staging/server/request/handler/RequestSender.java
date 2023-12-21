package itransport.sms.staging.server.request.handler;

import java.net.URL;
import java.net.URLEncoder;
import javax.net.ssl.HttpsURLConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import itransport.sms.staging.common.util.BinaryHelper;

public class RequestSender {
	private final Logger logger = LoggerFactory.getLogger(RequestSender.class);

	private static RequestSender instance = null;

	public RequestSender() {
		initHTTPSSetting();
	}

	public void initHTTPSSetting() {
		logger.info("initHTTPSSetting() - start");
		System.setProperty("javax.net.ssl.trustStore", "../data/MOOBICAST.truststore");
		System.setProperty("javax.net.ssl.trustStoreType", "jks");
		System.setProperty("javax.net.ssl.trustStorePassword", "S66wkZhtb7Ej15K1");
		System.setProperty("https.protocols", "TLSv1,TLSv1.1,TLSv1.2");
		HttpsURLConnection.setDefaultHostnameVerifier(new javax.net.ssl.HostnameVerifier() {
			public boolean verify(String hostname, javax.net.ssl.SSLSession sslSession) {
				return true;
			}
		});
		logger.info("initHTTPSSetting() - end");
	}

	public static RequestSender getInstance() {
		if (instance == null) {
			instance = new RequestSender();
		}
		return instance;
	}

	public int sendMsgToMoobiCast(String number, String message, String key, String name, String toUrl) {
		logger.info("Sending msg to MoobiCast - start");
		int respondeCode = -1;
		
		try {
			String encodedMSG = URLEncoder.encode(message, "UTF-8");
			String sendingURL = toUrl + key + "?to=" + number + "&from=" + name + "&message=" + encodedMSG;

			logger.info("Sending url is: " + sendingURL);

			URL url = new URL(sendingURL);
			HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
			
			String authPropStr = "lim_chyi_dar@lta.gov.sg:akt008$$";
			String encoding = BinaryHelper.binaryToBase64Encode(authPropStr.getBytes());
			
			conn.setDoOutput(true);
			conn.setRequestMethod("GET");
			conn.setRequestProperty("Authorization", "Basic " + encoding);
			
			respondeCode = conn.getResponseCode();
			
			if (respondeCode != 200) {
				logger.warn("Failed : HTTP error code : " + conn.getResponseCode());
			}

			conn.disconnect();

		} catch (Exception ex) {
			logger.error("Exception when send sms request to MoobiCast", ex);
		}

		logger.info("Sending msg to MoobiCast - end");

		return respondeCode;
	}
}
