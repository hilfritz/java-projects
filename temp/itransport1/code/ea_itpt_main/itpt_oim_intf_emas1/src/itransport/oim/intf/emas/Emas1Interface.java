package itransport.oim.intf.emas;

import java.io.File;
import java.io.FileWriter;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: EMAS Interface
 * </p>
 * <p>
 * Description: Main class of EMAS Interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.5
 */

public class Emas1Interface {
	private static Logger log = Logger.getLogger(Emas1Interface.class);

	public Emas1Interface() {
	}

	private static void waitaWhile() {
		int temp = Configs.getMain_Thread_Sleep_Time();
		try {
			// main thread should check more frequently than other threads
			Thread.sleep(temp * 1000);
		} catch (InterruptedException e) {
		}
	}

	public static void main(String[] args) {
		if (args.length != 1) {
			log.error("Usage: itransport.oim.emasintf.Main properties_file_name");
			System.exit(0);
		}

		try {
			// init orb
			Configs.loadProperties(args[0]);
			GlobalVars.initORB();

			// record start time in file
			File fStart = new File(Configs.getStartTimeFileName());
			if (fStart.exists())
				fStart.delete();

			fStart.createNewFile();
			FileWriter w = new FileWriter(fStart);
			w.write(String.valueOf(System.currentTimeMillis() / 1000));
			w.close();

			// init corba server
			CorbaServerOI.init(); // begin corba server
			if (CorbaServerOI.isReady())
				log.info("Main(), Corba Server Init Successed");
			else {
				log.error("Main(), Fatal Error, Init CorbaServer Failed, Program Exit");
				System.exit(0);
			}

			// init buffer
			RTAttributeBuffer.start();
			PMCSBuffer.start();
			MsgBuffer.start();
		} catch (Exception e) {
			log.error("Fatal error, Program Init Failed, exit.", e);
			System.exit(0);
		}

		// init watch dog to monitor if name server is dowon
		WatchDog_NamingServer.init();

		MsgDispatcher.start();
		ActiveQueueToEMAS.start(); // buffer size set to 10000
		TimerCheck.start();
		TimerPing.start();

		while (!GlobalVars.exit) {
			if (!WatchDog_NamingServer.isReady()) {
				GlobalVars.resetORB();
				GlobalVars.emasLinkDown("Main(), Name Service Checking");
				GlobalVars.initORB();
				CorbaServerOI.init();
				if (CorbaServerOI.isReady()) {
					log.info("Main(), Re-Init CorbaServer Success");
				} else {
					log.error("Main(), Re-Init CorbaServer Failed, Try Again");
					waitaWhile();
					continue;
				}
			}

			// init corba client
			if (!CorbaClientOI.isReady()) {
				GlobalVars.emasLinkDown("Main(), CorbaClientOI Checking");
				CorbaClientOI.init();
				if (CorbaClientOI.isReady())
					log.info("Main(), CorbaClientOI Init Successed");
				else {
					log.error("Main(), CorbaClientOI Init Failed, Try Again");
					waitaWhile();
					continue;
				}
			} else { // keep calling eo_ping() in case OI shutdown
				try {
					CorbaClientOI.EO_Ping();
				} catch (Exception e) {
					log.error("Main(), EO_Ping() Failed, To Shutdown Socket and Init CorbaClientOI Again.");
					GlobalVars.emasLinkDown("Main(), CorbaClientOI.EO_Ping");
					continue;
				}
			}

			if (!SocketWrapper.isReady()) {
				GlobalVars.emasLinkDown("Main(), Socket Ready Checking");
				if (!SocketWrapper.init()) {
					waitaWhile();
					continue;
				}
			}

			if (!MsgDispatcher.isEstablished()) {
				if (MsgDispatcher.establishConn()) {
					log.info("Main(), Connection Established Success");
				} else {
					log.error("Main(), Establish Connection Failed, To Close Socket");
					GlobalVars.emasLinkDown("Main(), Establish Checking");
				}
			}

			if (TimerCheck.isTimeout()) {
				log.error("Main(), Socket Time Out. To Close Socket");
				GlobalVars.emasLinkDown("Main(), Time Out Checking");
			}

			// sleep for a while
			waitaWhile();
		} // while

		// and exit queues
		ActiveQueueToEMAS.toClose();
		// shut down socket
		GlobalVars.emasLinkDown("Main(), Main Thread Exit");

		// put a null msg into RT attribute buffer and PMCS buffer
		PMCSBuffer.put(null);
		RTAttributeBuffer.put(null);
		MsgBuffer.put(null);

		// shut down orb
		GlobalVars.resetORB();
		log.info("Main(), Main Thread Ends");
		// end logger

		// record end time in file
		try {
			File fEnd = new File(Configs.getEndTimeFileName());
			if (fEnd.exists())
				fEnd.delete();

			fEnd.createNewFile();
			FileWriter w = new FileWriter(fEnd);
			w.write(String.valueOf(System.currentTimeMillis() / 1000));
			w.close();
		} catch (Exception e) {
			log.error(e);
		}

		System.exit(0);
	}
}
