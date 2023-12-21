package itransport.twitter;

import itransport.twitter.client.ConnectingClient;
import itransport.twitter.server.ListeningServer;
import itransport.twitter.utils.TwitterConfigs;

import org.apache.log4j.Logger;

public class TwitterService {
	private static final Logger	log	= Logger.getLogger(TwitterService.class);

	public static void main(String args[]) {

		try {
			if (args.length == 1) {
				TwitterConfigs.init(args[0]);
				ConnectingClient.init();
				ListeningServer.init();
			} else {
				System.out.println("Please pass in 1 parameter for properties file location");
			}
		} catch (Exception ex) {
			log.error("Failed to Start TwitterService", ex);
			System.exit(1);
		}

	}
}
