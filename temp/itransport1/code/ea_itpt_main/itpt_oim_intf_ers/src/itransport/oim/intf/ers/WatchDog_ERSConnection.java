package itransport.oim.intf.ers;

import org.apache.log4j.Logger;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2007</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class WatchDog_ERSConnection {
	private static Logger log = Logger.getLogger(WatchDog_ERSConnection.class);

	public static void init() {
		Thread d = new Thread("WatchDog_ERSConnection") {
			int sleepTime = Configs.getERS_CONN_Checking_Period();

			public void run() {

				while (!GlobalVars.exit) {
					try {
						sleep(sleepTime * 1000L);
						log.info("WatchDog_ERSConnection starts");
						long interval = System.currentTimeMillis() - GlobalVars._lastMsgArriveTime;
						// -- ckc on 14 Jul 2010: original code is not even reading this value.
						// the timeout was hardcoded as 60 secs
						//           if(interval > 60 * 1000L){
						if(interval > Configs.getERSConnTimeoutInterval() * 1000L){

							ERSSocketServer._isReady = false;
							//GlobalVars._hasInformDownStatus = false;
							//GlobalVars._hasInformUpStatus = false;
							GlobalVars._incomingData = false;
							log.info("WatchDog_ERSConnection end, server Time out (no incoming data)");
						}else{
							log.info("WatchDog_ERSConnection end");
						}

					}
					catch (InterruptedException ex) {
					}catch (Exception e) {
					}
				}
			}
		};
		d.start();
	}

}