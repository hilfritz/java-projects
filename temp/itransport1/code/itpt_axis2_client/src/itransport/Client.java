package itransport;

import org.apache.axis2.client.ServiceClient;
import org.apache.axis2.context.ConfigurationContext;
import org.apache.axis2.transport.http.HTTPConstants;
import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.MultiThreadedHttpConnectionManager;
import org.apache.commons.httpclient.params.HttpConnectionManagerParams;
import org.apache.log4j.Logger;

public class Client {
	private static final Logger		log			= Logger.getLogger(Client.class);
	private static AxisPushWsStub	pushStub	= null;

	public static void main(String[] args) {
		try {
			pushStub = new AxisPushWsStub();
			pushStub._getServiceClient().getOptions().setProperty(HTTPConstants.SO_TIMEOUT, 90000);
			MultiThreadedHttpConnectionManager httpConnectionManager = new MultiThreadedHttpConnectionManager();

			HttpConnectionManagerParams params = httpConnectionManager.getParams();
			if (params == null) {
				params = new HttpConnectionManagerParams();
			}
			params.setMaxTotalConnections(100);
			params.setDefaultMaxConnectionsPerHost(25);
			httpConnectionManager.setParams(params);

			HttpClient httpClient = new HttpClient(httpConnectionManager);
			ServiceClient serviceClient = pushStub._getServiceClient();
			ConfigurationContext context = serviceClient.getServiceContext().getConfigurationContext();
			context.setProperty(HTTPConstants.CACHED_HTTP_CLIENT, httpClient);

			while (true) {
				try {
					log.info("Start 3secs sleep");
					Thread.sleep(3000);
					log.info("End 3secs sleep");
					log.info("Getting 5 XML and 10 Image from Server");

					new Thread(new XmlThread(pushStub)).start();
					new Thread(new XmlThread(pushStub)).start();
					new Thread(new XmlThread(pushStub)).start();
					new Thread(new XmlThread(pushStub)).start();
					new Thread(new XmlThread(pushStub)).start();

					new Thread(new ImageThread(pushStub)).start();
					new Thread(new ImageThread(pushStub)).start();
					new Thread(new ImageThread(pushStub)).start();
					new Thread(new ImageThread(pushStub)).start();
					new Thread(new ImageThread(pushStub)).start();
					new Thread(new ImageThread(pushStub)).start();
					new Thread(new ImageThread(pushStub)).start();
					new Thread(new ImageThread(pushStub)).start();
					new Thread(new ImageThread(pushStub)).start();
					new Thread(new ImageThread(pushStub)).start();
					
					new Thread(new HousekeepThread()).start();
				} catch (Exception ex) {
					log.error("Error in loop!", ex);
				}
			}

		} catch (Exception ex) {
			log.error("Error in main!", ex);
		}
	}

}
