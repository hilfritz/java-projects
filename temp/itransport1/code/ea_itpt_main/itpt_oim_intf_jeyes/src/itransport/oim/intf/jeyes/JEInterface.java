package itransport.oim.intf.jeyes;

import org.apache.log4j.Logger;

/**Chen Gang
 * <p>Title: </p>
 * <p>Description: The Main class of JEye interface</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: </p>
 * @author Chen Gang
 * @version 1.0
 */

public class JEInterface {

	private static Logger log = Logger.getLogger(JEInterface.class);
	public static void main(String[] args) {

		if (args.length != 1) {
			log.error("Usage: java itransport.oim.intf.jeyes.Main <properties_file_name>");
			System.exit(0);
		}

		//init orb
		Configs.loadProperties(args[0]);


		
		try {
			GlobalVars.init();

			// init DB pools
			DB_JEyesEquipment.init();
		}
		catch (Exception e) {
			log.error("Main(), Fatal error, Program Init Failed, exit",e);
			System.exit(0);
		}

		int sleepTime = Configs.getMainSleepTime() * 1000;
		//init corba server
		try {
			if (CorbaServerJEye.init()) {
				log.info("Main(), Corba Server Init Successed");
			}
			else {
				log.info(
						"Main(), Fatal Error, Init CorbaServer Failed, Program Exit");
				System.exit(0);
			}
		}
		catch (Exception e) {
			log.error("Main(), Fatal error, Program Init Failed, exit",e);
			System.exit(0);
		}

		//first to update JEye asset list
		DB_JEyesEquipment.update();

		//then to schedule the following updating date
		DB_JEyesEquipment.scheduleUpdate();

		while (true) {
			//init corba client
			if (!CorbaClientOI.isReady()) {
				CorbaClientOI.init();
				if (CorbaClientOI.isReady()){
					log.info("Main(), CorbaClientOI Init Successed");
					AlarmHandling.mergeAndSend();
				}
				else{
					log.info("Main(), CorbaClientOI Init Failed, Try Again");
				}
			}
			else { //keep calling eo_ping()
				CorbaClientOI.J3O_Ping(GlobalVars.getJEyeStatus());
			}

			UserValidator.removeTimeoutSessionID();

			//sleep for a while
			try {
				//main thread should check more frequently than other threads
				Thread.sleep(sleepTime);
			}
			catch (InterruptedException e) {
			}
		} //while
	}
}
