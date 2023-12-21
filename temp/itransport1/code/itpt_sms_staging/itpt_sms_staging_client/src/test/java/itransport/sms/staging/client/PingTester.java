package itransport.sms.staging.client;

import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.net.ssl.HttpsURLConnection;

public class PingTester implements Runnable {
	private String urlPingStr = "https://localhost:9443/v1/SMSRequest/ping/";
	//private String urlPingStr = "https://localhost:9443/v1/check/ping";
	private String userId = "";
	
	private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
	
	public PingTester() {
		
	}

	public void setUser(String userId) {
		this.userId = userId;
	}

	@Override
	public void run() {
		try {
			URL url = new URL(urlPingStr + userId);
			HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
			Date date = new Date();
			System.out.println("ping from " + userId + " ; Time: " +  sdf.format(date));
			conn.setDoOutput(true);
			conn.setRequestMethod("GET");

			if (conn.getResponseCode() != 200) {
				System.out.println("Failed : HTTP error code : " + conn.getResponseCode());
			}

			conn.disconnect();
		} catch (Exception ex) {
			System.out.println("Exception when ping to Server" + ex);
		}
	}
}
