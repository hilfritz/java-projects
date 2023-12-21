package itransport.tim.diss.push;

import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Properties;

//This class is used to trigger push events to TPEG Push Service in Application Server
public class TriggerTpegPush implements Runnable {
	private static final String	TPEG_PUSH_URL_KEY		= "TPEG_PUSH_SERVICE_URL";
	private static final String	TPEG_PUSH_USERNAME_KEY	= "TPEG_PUSH_SERVICE_USERNAME";
	private static final String	TPEG_PUSH_PASSWORD_KEY	= "TPEG_PUSH_SERVICE_PASSWORD";

	private static String		tpegPushUrl				= null;
	private static String		tpegPushUsername		= null;
	private static String		tpegPushPassword		= null;

	private String				tpegType				= null;

	public static void configure(Properties prop) {
		tpegPushUrl = prop.getProperty(TPEG_PUSH_URL_KEY);
		tpegPushUsername = prop.getProperty(TPEG_PUSH_USERNAME_KEY);
		tpegPushPassword = prop.getProperty(TPEG_PUSH_PASSWORD_KEY);
	}

	public TriggerTpegPush(String trafficData) {
		this.tpegType = trafficData;
	}

	public void run() {
		HttpURLConnection conn = null;
		try {
			URL url = new URL(tpegPushUrl);
			conn = (HttpURLConnection) url.openConnection();
			conn.setDoInput(true);
			conn.setDoOutput(true);
			conn.setRequestMethod("POST");
			conn.connect();

			OutputStreamWriter osw = new OutputStreamWriter(conn.getOutputStream());
			osw.write("username=" + tpegPushUsername + "&password=" + tpegPushPassword + "&tpegType=" + tpegType);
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
