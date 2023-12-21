package itransport.oim.intf.st.schedule;

import itransport.oim.intf.st.util.BeanFactory;
import itransport.oim.intf.st.util.Constant;
import itransport.utils.run.Sched.SchedJob;
import itransportITPMS.longSeqHolder;

import org.apache.log4j.Logger;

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
 * Company:
 * </p>
 * 
 * @author not attributable
 * @version 1.0
 */

public class RBBI_MSG_PeriodTask extends SchedJob {

	private final Logger log = Logger.getLogger(this.getClass());

	@Override
	public void exec() {
		try {
			this.log.info("executeTask() Starting...");

			if (!BeanFactory.getOIEITClient().isConnected() || !BeanFactory.getSTITClient().isConnected()) {
				this.log.info("executeTask() OI_IT_Link down!");
				return;
			}
			final String execID = System.currentTimeMillis() + "";
			final String[] equipIDList = { "RBBI_00_00001", "RBIW_01_00001", "RBBI_02_00001" };
			final String[] cmdCodeList = { Constant.CC_GET_REC_MSG, Constant.CC_GET_REC_MSG };
			final String[] ctrlValueList = { " ", " " };
			final longSeqHolder retList = new longSeqHolder();

			final int result = BeanFactory.getSTITClient().send_Remote_Control(execID, equipIDList, cmdCodeList,
					ctrlValueList, retList);

			this.log.info("executeTask() done. <" + result + ">");
		} catch (final Exception ex) {
			String errMsg = " executeTask() Failed, IT-ST Link Down";
			log.error(errMsg, ex);
		}
	}
}