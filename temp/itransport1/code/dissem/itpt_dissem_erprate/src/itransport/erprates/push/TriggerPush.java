package itransport.erprates.push;

import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Properties;

//This class is used to trigger push events to Push Service in Application Server
public class TriggerPush implements Runnable {
	private static final String	PUSH_URL_KEY		= "PUSH_SERVICE_URL";
	private static final String	PUSH_STATIC_URL_KEY	= "PUSH_STATIC_SERVICE_URL";
	private static final String	PUSH_USERNAME_KEY	= "PUSH_SERVICE_USERNAME";
	private static final String	PUSH_PASSWORD_KEY	= "PUSH_SERVICE_PASSWORD";

	private static String		PUSH_URL			= null;
	private static String		PUSH_STATIC_URL		= null;
	private static String		PUSH_USERNAME		= null;
	private static String		PUSH_PASSWORD		= null;

	public static void configure(Properties prop) {
		PUSH_URL = prop.getProperty(PUSH_URL_KEY);
		PUSH_STATIC_URL = prop.getProperty(PUSH_STATIC_URL_KEY);
		PUSH_USERNAME = prop.getProperty(PUSH_USERNAME_KEY);
		PUSH_PASSWORD = prop.getProperty(PUSH_PASSWORD_KEY);
	}

	public void run() {
		pushErpRates();
		pushErpSchemeStaticFile();
	}

	private void pushErpRates() {
		try {
			URL url = new URL(PUSH_URL);
			HttpURLConnection con = (HttpURLConnection) url.openConnection();
			con.setDoInput(true);
			con.setDoOutput(true);
			con.setRequestMethod("POST");
			con.connect();

			OutputStreamWriter osw = new OutputStreamWriter(con.getOutputStream());
			osw.write("username=" + PUSH_USERNAME + "&password=" + PUSH_PASSWORD + "&trafficData=XML_EP");
			osw.flush();
			osw.close();

			InputStream in = con.getInputStream();
			in.close();

			con.disconnect();
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	private void pushErpSchemeStaticFile() {
		try {
			URL url = new URL(PUSH_STATIC_URL);
			HttpURLConnection con = (HttpURLConnection) url.openConnection();
			con.setDoInput(true);
			con.setDoOutput(true);
			con.setRequestMethod("POST");
			con.connect();

			OutputStreamWriter osw = new OutputStreamWriter(con.getOutputStream());
			osw.write("username=" + PUSH_USERNAME + "&password=" + PUSH_PASSWORD + "&filename=erpscheme.txt");
			osw.flush();
			osw.close();

			InputStream in = con.getInputStream();
			in.close();

			con.disconnect();
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

}
