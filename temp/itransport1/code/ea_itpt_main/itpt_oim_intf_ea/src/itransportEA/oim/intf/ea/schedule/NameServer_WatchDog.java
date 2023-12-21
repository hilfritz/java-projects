package itransportEA.oim.intf.ea.schedule;

import org.apache.log4j.Logger;

import itransport.utils.NamingService;
import itransport.utils.run.Sched.SchedJob;
import itransportEA.EA_itransport_InterfaceHelper;
import itransportEA.oim.intf.ea.util.CorbaUtil;
import itransportEA.oim.intf.ea.util.EAProperties;
import itransportEA.oim.intf.ea.util.EAUtil;
import itransportEA.oim.intf.ea.util.ServiceLocator;

/**
 * <p>
 * Title: NameServer WatchDog
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010
 * </p>
 * <p>
 * Company: Steria Asia Pte Ltd
 * </p>
 * 
 * @author Rong Ji Lim
 * @version 0.1
 */

public class NameServer_WatchDog extends SchedJob {

	private static Logger logger = Logger.getLogger(NameServer_WatchDog.class);

	/**
	 * Execute the task
	 */
	@Override
	public void exec() {
		logger.info("Starting...");

		try {
			if (EAUtil.isEA_NameServer_Status()) {
				NamingService _st_service = CorbaUtil.getEANamingService();
				EA_itransport_InterfaceHelper.narrow(_st_service.lookup(EAProperties.getNamingContext()));

				EAUtil.setEA_NameServer_Status(true);
			} else {
				// Try to Restart the EA Server
				ServiceLocator.getInstance().clear();
				new Thread(new Runnable() {
					@Override
					public void run() {
						try {
							CorbaUtil.destroyEANaming();
							CorbaUtil.getEANamingService().register();
							EAUtil.setEA_NameServer_Status(true);
							CorbaUtil.getEANamingService().run();
						} catch (Exception ex) {
							logger.error("EA Server restart error", ex);
							EAUtil.setEA_NameServer_Status(false);
						}
					}
				}).start();
			}
		} catch (Exception ex) {
			logger.warn("EA NamingServer Down...", ex);
			EAUtil.setEA_NameServer_Status(false);
		}

		// Inform OIE of EA status...
		EAUtil.updateEAStatusInOie();

		logger.info("Ended");
	}
}