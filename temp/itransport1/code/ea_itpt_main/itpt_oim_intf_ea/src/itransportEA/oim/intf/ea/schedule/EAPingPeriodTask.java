package itransportEA.oim.intf.ea.schedule;

import itransport.utils.run.Sched.SchedJob;
import itransportEA.oim.intf.ea.util.BeanFactory;
import itransportEA.oim.intf.ea.util.EAUtil;

/**
 * <p>
 * Title:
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
 * @version 1.0
 */

public class EAPingPeriodTask extends SchedJob {

	/**
	 * Execute the task to ping EA server
	 */
	@Override
	public void exec() {
		BeanFactory.getEAITClient().ping();

		// Inform OIE of EA status...
		EAUtil.updateEAStatusInOie();
	}
}