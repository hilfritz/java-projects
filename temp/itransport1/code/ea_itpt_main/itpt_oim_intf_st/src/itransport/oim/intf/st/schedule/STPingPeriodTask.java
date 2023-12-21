package itransport.oim.intf.st.schedule;

import itransport.oim.intf.st.util.BeanFactory;
import itransport.oim.intf.st.util.STUtil;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title:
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

public class STPingPeriodTask extends SchedJob {

	/**
	 * Execute the task to ping ST server
	 */
	@Override
	public void exec() {
		BeanFactory.getSTITClient().ping();

		// Inform OIE of ST status...
		STUtil.updateSTStatusInOie();
	}
}