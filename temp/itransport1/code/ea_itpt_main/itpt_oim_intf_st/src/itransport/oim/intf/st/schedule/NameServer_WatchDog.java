package itransport.oim.intf.st.schedule;

import itransport.oim.intf.st.util.CorbaUtil;
import itransport.oim.intf.st.util.STProperties;
import itransport.oim.intf.st.util.STUtil;
import itransport.oim.intf.st.util.ServiceLocator;
import itransport.utils.NamingService;
import itransport.utils.run.Sched.SchedJob;
import itransportITPMS.ITPMS_itransport_InterfaceHelper;

import org.apache.log4j.Logger;
import org.omg.CORBA.BAD_PARAM;
import org.omg.CORBA.OBJECT_NOT_EXIST;

/**
 * <p>
 * Title: NameServer_WatchDog
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Huang Bo
 * @version 1.0
 */

public class NameServer_WatchDog extends SchedJob {

	private final Logger log = Logger.getLogger(this.getClass());

	/**
	 * Execute the task
	 */
	@Override
	public void exec() {
		this.log.info("[NameServer_WatchDog] starting...");
		try {
			if (STUtil.isST_NameServer_Status()) {
				NamingService _st_service = CorbaUtil.getSTNamingService();
				ITPMS_itransport_InterfaceHelper.narrow(_st_service.lookup(STProperties.getNamingContext()));

				STUtil.setST_NameServer_Status(true);
			} else {
				// Try to Restart the EA Server
				ServiceLocator.getInstance().clear();
				new Thread(new Runnable() {
					@Override
					public void run() {
						try {
							CorbaUtil.destroySTNaming();
							CorbaUtil.getSTNamingService().register();
							STUtil.setST_NameServer_Status(true);
							CorbaUtil.getSTNamingService().run();
						} catch (Exception ex) {
							log.error("ST Server restart error", ex);
							STUtil.setST_NameServer_Status(false);
						}
					}
				}).start();
			}
		} catch (BAD_PARAM ex) {
			log.warn("ST NamingServer Down : " + ex.getMessage());
			STUtil.setST_NameServer_Status(false);
		} catch (OBJECT_NOT_EXIST ex) {
			log.warn("ST NamingServer Down : " + ex.getMessage());
			STUtil.setST_NameServer_Status(false);
		} catch (Exception ex) {
			log.warn("ST NamingServer Down...", ex);
			STUtil.setST_NameServer_Status(false);
		}

		// Inform OIE of ST status...
		STUtil.updateSTStatusInOie();
		this.log.info("[NameServer_WatchDog]  Ended");
	}
}