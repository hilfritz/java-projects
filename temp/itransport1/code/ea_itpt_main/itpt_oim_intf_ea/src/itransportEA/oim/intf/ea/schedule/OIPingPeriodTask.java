package itransportEA.oim.intf.ea.schedule;

import itransport.utils.run.Sched.SchedJob;
import itransportEA.oim.intf.ea.util.BeanFactory;

/**
 * <p>
 * Title: OIPingPeriodTask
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

public class OIPingPeriodTask extends SchedJob {

	/**
	 * Execute the task to ping OIE Stub
	 */
	@Override
	public void exec() {
		BeanFactory.getOIEITClient().ping();
	}
}