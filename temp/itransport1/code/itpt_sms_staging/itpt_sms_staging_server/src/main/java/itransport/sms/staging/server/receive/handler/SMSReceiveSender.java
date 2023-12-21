package itransport.sms.staging.server.receive.handler;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class SMSReceiveSender {
	private final Logger logger = LoggerFactory.getLogger(SMSReceiveSender.class);

	private static SMSReceiveSender instance = null;
	
	public static SMSReceiveSender getInstance() {
		if (instance == null) {
			instance = new SMSReceiveSender();
		}
		return instance;
	}
	
	public boolean sendReceivedMsgToClient(String userIP, String message) {
		if (userIP != null) {
			try {
				String encodedMsg = URLEncoder.encode(message, "UTF-8");
				StringBuffer sendUrlbf = new StringBuffer("http://");
				sendUrlbf.append(userIP);
				sendUrlbf.append("/receivesms");
				sendUrlbf.append("?tar_msg=").append(encodedMsg);

				String sendUrl = sendUrlbf.toString();

				logger.info("Sending to client: " + userIP + " with URL: " + sendUrl.toString());

				URL url = new URL(sendUrl);
				HttpURLConnection conn = (HttpURLConnection) url.openConnection();

				int responseCode = conn.getResponseCode();
				BufferedReader br;
				StringBuilder sb = new StringBuilder();

				if (200 <= responseCode && responseCode <= 299) {
					br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
				} else {
					br = new BufferedReader(new InputStreamReader(conn.getErrorStream()));
				}

				String output;
				while ((output = br.readLine()) != null) {
					sb.append(output);

				}

				logger.info("client response is: code-" + responseCode + " message-" + sb.toString());

				if (sb.toString().compareToIgnoreCase("receiveOK") == 0) {
					return true;
				} else {
					return false;
				}
			} catch (Exception ex) {
				logger.error("Error when sening received message to Client", ex);
				return false;
			}

		} else {
			logger.error("No Receiving IP provided!");
			return false;
		}
	}
}
