package itransport.dissem.nea.client.web.task;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import org.apache.log4j.Logger;

import itransport.dissem.nea.client.util.Configs;
import itransport.dissem.nea.client.util.NEAIntfConstant;
import itransport.utils.run.Sched.SchedJob;

public abstract class NEAWebserviceAccessorJob extends SchedJob {
	protected Logger log = Logger.getLogger(this.getClass());

	protected abstract String getDataSetKey();

	protected abstract String getAccessorName();

	protected abstract void processRespond(String respond) throws Exception;

	protected String getRequestMethod() {
		return "GET";
	}

	@Override
	public void exec() {
		boolean success = false;
		Integer failureRetryInterval = null;
		while (!success) {
			try {
				log.info(getAccessorName() + " Start...");
				String URL = getURL();
				int timeout = Integer
						.valueOf(Configs
								.getStringProperty(NEAIntfConstant.CONST_KEY_NEA_URL_CONNECT_TIMEOUT));
				failureRetryInterval = Integer
						.valueOf(Configs
								.getStringProperty(NEAIntfConstant.CONST_KEY_NEA_URL_EXCEPTION_RETRY_TIME));
				URL obj = new URL(URL);

				HttpURLConnection con = (HttpURLConnection) obj
						.openConnection();
				con.setReadTimeout(timeout);
				con.setConnectTimeout(timeout);

				con.setRequestMethod(getRequestMethod());

				log.info("Sending [" + getRequestMethod()
						+ "] request to URL : " + URL);

				int respondCode = con.getResponseCode();

				log.info("Response Code : " + respondCode);

				boolean invalidResponse = respondCode != 200;
				if (invalidResponse) {
					// Handling invalid Respond
					InputStream errorStream = null;
					try {
						errorStream = con.getErrorStream();
						String errorDetails = readStream(errorStream);
						throw new Exception("HTTP ERROR [" + respondCode
								+ "] \r\n" + errorDetails);
					} catch (Exception e) {
						log.error("Error when reading Error .", e);
						throw e;
					} finally {
						try {
							errorStream.close();
						} catch (Exception e) {
							log.error("Failed to close Error InputStream...", e);
						} finally {
							errorStream = null;
						}
					}
				} else {
					// Handling Valid Respond...
					String respond = null;
					InputStream respondStream = null;
					try {
						respondStream = con.getInputStream();
						respond = readStream(respondStream);
					} finally {
						try {
							respondStream.close();
						} catch (Exception e) {
							log.error("Failed to close Respond InputStream...",
									e);
						} finally {
							respondStream = null;
						}
					}
					log.info("Respond = " + respond);
					processRespond(respond);
					log.info(getAccessorName() + " processRespond() done!");
				}
				log.info(getAccessorName() + " End...");
				success = true;
			} catch (Exception e) {
				log.error("Error retrieving NEA Webservice - "
						+ getAccessorName(), e);
				log.error("Sleeping for " + failureRetryInterval
						+ "ms and retry again.");
				try {
					Thread.sleep(failureRetryInterval);
				} catch (Exception e1) {
					log.error("Error when sleeping this thread.", e);
				}
			}
		}
	}

	private String getURL() {
		String URLFormat = Configs
				.getStringProperty(NEAIntfConstant.CONST_KEY_NEA_URL_FORMAT);
		String KeyReference = Configs
				.getStringProperty(NEAIntfConstant.CONST_KEY_NEA_URL_KEY_REFERENCE);
		String DataSet = getDataSet();
		if (URLFormat == null) {
			throw new IllegalArgumentException(
					NEAIntfConstant.CONST_KEY_NEA_URL_FORMAT
							+ " is not configured.");
		}
		if (KeyReference == null) {
			throw new IllegalArgumentException(
					NEAIntfConstant.CONST_KEY_NEA_URL_KEY_REFERENCE
							+ " is not configured.");
		}
		if (DataSet == null) {
			throw new IllegalArgumentException(getDataSetKey()
					+ " is not configured.");
		}

		return String.format(URLFormat, DataSet, KeyReference);
	}

	private String readStream(InputStream inputStream) throws IOException {
		BufferedReader reader = null;
		InputStreamReader ISReader = null;
		StringBuffer response = new StringBuffer();
		try {
			ISReader = new InputStreamReader(inputStream);
			reader = new BufferedReader(ISReader);
			String inputLine;

			while ((inputLine = reader.readLine()) != null) {
				response.append(inputLine);
			}
		} finally {
			try {
				reader.close();
			} catch (Exception e) {
				log.error("BufferedReader cannot be close.", e);
			}
			try {
				ISReader.close();
			} catch (Exception e) {

				log.error("InputStreamReader cannot be close.", e);
			}
		}
		return response.toString();
	}

	protected String getDataSet() {
		return Configs.getStringProperty(getDataSetKey());
	}

}
