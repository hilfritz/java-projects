package itransport.tpeg;

import itransport.tpeg.server.TpegPushListeningServer;

import org.apache.log4j.Logger;

public class TpegDefaultServer {
	private static Logger	log	= Logger.getLogger(TpegDefaultServer.class);

	public static void main(String[] args) {
		try {
			log.info("Starting TPEG Default Server");
			TpegPushListeningServer server = new TpegPushListeningServer();
			server.start();
		} catch (Exception e) {
			log.error("Error in TpegDefaultServer main program", e);
		}
	}

}
