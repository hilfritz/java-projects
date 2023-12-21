package itransport.tim.diss.push;

import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Properties;

//This class is used to trigger push events to Push Service in Application Server
public class TriggerPush implements Runnable {
	private static final String	PUSH_URL_KEY		= "PUSH_SERVICE_URL";
	private static final String	PUSH_USERNAME_KEY	= "PUSH_SERVICE_USERNAME";
	private static final String	PUSH_PASSWORD_KEY	= "PUSH_SERVICE_PASSWORD";

	private static String		pushUrl				= null;
	private static String		pushUsername		= null;
	private static String		pushPassword		= null;

	private String				trafficData			= null;

	public static void configure(Properties prop) {
		pushUrl = prop.getProperty(PUSH_URL_KEY);
		pushUsername = prop.getProperty(PUSH_USERNAME_KEY);
		pushPassword = prop.getProperty(PUSH_PASSWORD_KEY);
	}

	public TriggerPush(String trafficData) {
		this.trafficData = trafficData;
	}

	public void run() {
		HttpURLConnection conn = null;
		try {
			URL url = new URL(pushUrl);
			conn = (HttpURLConnection) url.openConnection();
			conn.setDoInput(true);
			conn.setDoOutput(true);
			conn.setRequestMethod("POST");
			conn.connect();

			OutputStreamWriter osw = new OutputStreamWriter(conn.getOutputStream());
			osw.write("username=" + pushUsername + "&password=" + pushPassword + "&trafficData=" + trafficData);
			osw.flush();
			osw.close();

			InputStream in = conn.getInputStream();
			in.close();
		} catch (Exception ex) {
			ex.printStackTrace();
		} finally {
			if (conn != null) {
				conn.disconnect();
			}
		}
	}

}
