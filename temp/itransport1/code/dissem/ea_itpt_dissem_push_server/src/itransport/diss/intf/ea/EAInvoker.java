package itransport.diss.intf.ea;

import itransport.diss.intf.db.MySqlDAO;
import itransport.diss.logic.LogPushFailures;
import itransport.diss.util.ConfigReader;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Date;
import org.apache.log4j.Logger;

/**
 * External Agency Invoker
 */
public class EAInvoker {
	private static Logger							log						= Logger.getLogger(EAInvoker.class);
	private static final String						URL_TEMPLATE			= ConfigReader.getEaClientUrl();

	private static HttpURLConnection getConnection(int tries, String username, String userIp, int portNo,
													String trafficData) throws Exception {
		HttpURLConnection con = null;
		String generatedClientUrl = null;
		try {
			generatedClientUrl = URL_TEMPLATE.replace("USER_IP", userIp).replace("PORT_NO", "" + portNo);
			URL url = new URL(generatedClientUrl);
			con = (HttpURLConnection) url.openConnection();
			con.setConnectTimeout(10000);
			con.setReadTimeout(20000);
			con.setDoInput(true);
			con.setDoOutput(true);
			con.setRequestMethod("POST");
			con.connect();
		} catch (Exception ex) {
			LogPushFailures.logFailToConnectToClient(tries, username, trafficData, generatedClientUrl, ex);
			return null;
		}
		return (con);
	}

	public static String executeFunction(String trafficData, String userName, String userIp, int portNo) {
		int maxTries = 3;
		int tries = 1;
		int retryInterval = ConfigReader.getRetryPushInterval();
		String argsS = "trafficData=" + trafficData + "&userName=" + userName;
		String output = null;

		long s1 = (new Date()).getTime();

		// Keep trying to push the data until hitting the max retry limit
		while (tries <= maxTries) {

			HttpURLConnection conn = null;
			try {
				// Try to connect to client
				conn = getConnection(tries, userName, userIp, portNo, trafficData);
				if (conn == null) {
					MySqlDAO.setLastFailure(userName);
					// Client not running, do not retry
					break;
				} else {
					MySqlDAO.clearLastFailure(userName);
				}

				// Only proceed if able to connect to client
				output = executeFunction(conn, argsS, tries, userIp, userName, portNo);

				// Fail to push
				if (output == null) {

					// Do not retry if trying to send traffic data
					if (isTrafficData(trafficData)) {
						break;
					}

					// Wait as per configured interval
					try {
						log.debug("DBConnector.executeFunction(" + argsS + "): returns null on try - " + tries);
						tries++;
						Thread.sleep(retryInterval * 1000);
					} catch (Exception e) {
						e.printStackTrace();
					}
				} else {
					log.debug("output returned: " + output);
					break;
				}
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				if (conn != null) {
					conn.disconnect();
				}
			}

		}

		long s2 = (new Date()).getTime();
		long processingTimeL = s2 - s1;
		log.debug("DBConnector.executeFunction(" + argsS + ") : " + processingTimeL + " miliseconds");

		return output;
	}

	private static String executeFunction(HttpURLConnection conn, String argsS, int tries, String userIp, String username, int portNo) {
		String output = null;
		OutputStreamWriter osw = null;
		BufferedReader reader = null;
		
		try {
			if (conn != null) {
				osw = new OutputStreamWriter(conn.getOutputStream());
				osw.write(argsS);
				osw.flush();
				osw.close();

				// Client will return Done if received successfully
				reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
				output = reader.readLine();
				reader.close();
			}
		} catch (Exception ex) {
			LogPushFailures.logFailToPushToClient(tries, argsS, userIp, username, ex);
			ex.printStackTrace();
		}
		finally{			//WangDa added to fix out-of-memory issue
			try {
				osw.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			try {
				reader.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

		return output;
	}

	private static boolean isTrafficData(String trafficData) {
		trafficData = trafficData == null ? "" : trafficData;
		return trafficData.startsWith("XML_TD");
	}
}
