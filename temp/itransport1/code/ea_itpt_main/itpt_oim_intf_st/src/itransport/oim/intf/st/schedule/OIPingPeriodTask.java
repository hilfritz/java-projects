package itransport.oim.intf.st.schedule;

import itransport.oim.intf.st.util.BeanFactory;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title: OIPingPeriodTask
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

public class OIPingPeriodTask extends SchedJob {

	/**
	 * Execute the task to ping ST Stub
	 */
	@Override
	public void exec() {
		BeanFactory.getOIEITClient().ping();
	}
}