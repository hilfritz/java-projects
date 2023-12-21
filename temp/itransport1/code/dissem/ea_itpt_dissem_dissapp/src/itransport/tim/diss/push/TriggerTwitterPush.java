package itransport.tim.diss.push;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.HashMap;
import java.util.Properties;

//This class is used to trigger push events to Twitter Service
public class TriggerTwitterPush implements Runnable {
	private static final String		TWITTER_SERVICE_IP_KEY		= "TWITTER_SERVICE_IP";
	private static final String		TWITTER_SERVICE_PORT_KEY	= "TWITTER_SERVICE_PORT";

	private static String			ipAddress					= null;
	private static int				port						= -1;

	private HashMap<String, Object>	data						= new HashMap<String, Object>();

	public static void configure(Properties prop) {
		ipAddress = prop.getProperty(TWITTER_SERVICE_IP_KEY);
		port = Integer.parseInt(prop.getProperty(TWITTER_SERVICE_PORT_KEY));
	}

	public TriggerTwitterPush(HashMap<String, Object> data) {
		this.data = data;
	}

	public void run() {
		Socket socket = null;
		ObjectOutputStream out = null;

		try {
			socket = new Socket(ipAddress, port);
			out = new ObjectOutputStream(new BufferedOutputStream(socket.getOutputStream()));

			out.writeObject(data);
			out.flush();
		} catch (Exception ex) {
			ex.printStackTrace();
		} finally {
			if (out != null) {
				try {
					out.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}

			if (socket != null) {
				try {
					socket.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
	}

}
