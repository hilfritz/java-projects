package itransport.tmc;

import itransport.tmc.server.TmcPushListeningServer;

import org.apache.log4j.Logger;

public class TmcDefaultServer {
	private static Logger	log	= Logger.getLogger(TmcDefaultServer.class);

	public static void main(String[] args) {
		try {
			log.info("Starting Tmc Default Server");
			TmcPushListeningServer server = new TmcPushListeningServer();
			server.start();
		} catch (Exception e) {
			log.error("Error in TmcDefaultServer main program", e);
		}
	}

}
