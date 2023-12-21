package itransport.tim.diss.push;

import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Properties;

//This class is used to trigger push events to TMC Push Service in Application Server
public class TriggerTmcPush implements Runnable {
	private static final String	TMC_PUSH_URL_KEY		= "TMC_PUSH_SERVICE_URL";
	private static final String	TMC_PUSH_USERNAME_KEY	= "TMC_PUSH_SERVICE_USERNAME";
	private static final String	TMC_PUSH_PASSWORD_KEY	= "TMC_PUSH_SERVICE_PASSWORD";

	private static String		tmcPushUrl				= null;
	private static String		tmcPushUsername			= null;
	private static String		tmcPushPassword			= null;

	private String				tmcType					= null;

	public static void configure(Properties prop) {
		tmcPushUrl = prop.getProperty(TMC_PUSH_URL_KEY);
		tmcPushUsername = prop.getProperty(TMC_PUSH_USERNAME_KEY);
		tmcPushPassword = prop.getProperty(TMC_PUSH_PASSWORD_KEY);
	}

	public TriggerTmcPush(String trafficData) {
		this.tmcType = trafficData;
	}

	public void run() {
		HttpURLConnection conn = null;
		try {
			URL url = new URL(tmcPushUrl);
			conn = (HttpURLConnection) url.openConnection();
			conn.setDoInput(true);
			conn.setDoOutput(true);
			conn.setRequestMethod("POST");
			conn.connect();

			OutputStreamWriter osw = new OutputStreamWriter(conn.getOutputStream());
			osw.write("username=" + tmcPushUsername + "&password=" + tmcPushPassword + "&tmcType=" + tmcType);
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
