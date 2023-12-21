package itransport.tpeg.logic;

import itransport.tpeg.dataobject.TpegUserDO;
import itransport.tpeg.db.TpegDAO;
import itransport.tpeg.logging.LogPushFailures;
import itransport.tpeg.utils.TpegPushConfigs;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;

import org.apache.log4j.Logger;

/**
 * This thread will handle the pushing of TPEG Type to subscribed users
 * 
 * @author kokkuan.ang
 * 
 */
public class TpegPushThread implements Runnable {
	private static final Logger	log				= Logger.getLogger(TpegPushThread.class);
	private static final String	URL_TEMPLATE	= TpegPushConfigs.getClientURL();

	private TpegUserDO			user			= null;
	private String				tpegType			= null;

	public TpegPushThread(TpegUserDO user, String tpegType) {
		this.user = user;
		this.tpegType = tpegType;
	}

	/**
	 * Start to push the TPEG Type to subscribed user
	 */
	public void push() {
		new Thread(this).start();
	}

	@Override
	public void run() {
		int maxTries = 3;
		int tries = 1;
		int retryInterval = TpegPushConfigs.getPushRetryInterval();
		String httpArgument = "tpegType=" + tpegType;
		String output = null;

		// Keep trying to push the data until hitting the max retry limit
		while (tries <= maxTries) {

			HttpURLConnection conn = null;
			try {
				// Try to connect to client
				conn = getConnection(tries, user.getUserName(), user.getIpAddress(), user.getPortNo(), tpegType);
				if (conn == null) {
					TpegDAO.setTpegUserLastConnFailure(user.getUserId());
					// Client not running, do not retry
					break;
				} else {
					TpegDAO.clearTpegUserLastConnFailure(user.getUserId());
				}

				// Only proceed if able to connect to client
				output = pushToClient(conn, httpArgument, tries);

				// Fail to push
				if (output == null) {

					// Wait as per configured interval
					try {
						log.debug("pushToClient(" + httpArgument + "): returns null on try - " + tries);
						tries++;
						Thread.sleep(retryInterval * 1000);
					} catch (Exception e) {
						log.error(e);
					}
				} else {
					log.debug("output returned: " + output);
					break;
				}
			} catch (Exception e) {
				log.error(e);
			} finally {
				if (conn != null) {
					conn.disconnect();
				}
			}

		}
	}

	/**
	 * Try to send the push event to client
	 * 
	 * @param conn
	 * @param httpArgument
	 * @param tries
	 * @return
	 */
	private String pushToClient(HttpURLConnection conn, String httpArgument, int tries) {
		String output = null;
		try {
			if (conn != null) {
				OutputStreamWriter out = new OutputStreamWriter(conn.getOutputStream());
				out.write(httpArgument);
				out.flush();
				out.close();

				// Client will return Done if received successfully
				BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
				output = reader.readLine();
				reader.close();
			}
		} catch (Exception ex) {
			LogPushFailures.logFailToPushToClient(tries, httpArgument, user.getIpAddress(), user.getUserName(), ex);
			log.error("Error in pushToClient", ex);
		}

		return output;
	}

	/**
	 * Try to get HTTP connection to client
	 * 
	 * @param tries
	 * @param username
	 * @param userIp
	 * @param portNo
	 * @param tpegType
	 * @return
	 * @throws Exception
	 */
	private static HttpURLConnection
			getConnection(int tries, String username, String userIp, int portNo, String tpegType) throws Exception {
		HttpURLConnection con = null;
		String generatedClientUrl = null;
		try {
			generatedClientUrl = URL_TEMPLATE.replace("USER_IP", userIp).replace("PORT_NO", "" + portNo);
			URL url = new URL(generatedClientUrl);
			con = (HttpURLConnection) url.openConnection();
			con.setDoInput(true);
			con.setDoOutput(true);
			con.setRequestMethod("POST");
			con.connect();
		} catch (Exception ex) {
			LogPushFailures.logFailToConnectToClient(tries, username, tpegType, generatedClientUrl, ex);
			return null;
		}
		return (con);
	}
}
