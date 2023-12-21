package itransport;

import itransport.diss.push.server.DissemPushListeningServer;

import org.apache.log4j.Logger;

public class DefaultServer {
	private static Logger	log	= Logger.getLogger(DefaultServer.class);

	public static void main(String[] args) {
		try {
			log.info("Starting Default Server");
			DissemPushListeningServer server = new DissemPushListeningServer();
			server.start();
		} catch (Exception e) {
			log.error("Error in main program", e);
		}
	}

}
