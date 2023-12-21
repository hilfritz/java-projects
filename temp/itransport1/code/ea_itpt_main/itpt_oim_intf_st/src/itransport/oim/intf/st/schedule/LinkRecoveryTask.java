package itransport.oim.intf.st.schedule;

import itransport.oim.intf.st.util.BeanFactory;
import itransport.oim.intf.st.util.Constant.Tunnel;
import itransport.oim.intf.st.util.STProperties;
import itransport.oim.intf.st.util.STUtil;
import itransport.utils.run.Sched.SchedJob;

import java.util.Date;

import org.apache.log4j.Logger;

public class LinkRecoveryTask extends SchedJob {

	private final Logger log = Logger.getLogger(this.getClass());

	@Override
	public void exec() {

		Date linkDownDetected = STUtil.getDateLinkDownDetection();
		if (linkDownDetected == null) {
			linkDownDetected = new Date();
		}
		log.info("Starting link recovery task. Link down detection time :");
		final short mode = STProperties.getRunningMode();
		BeanFactory.getSTITClient().sendCtrlMode(mode);
		for (Tunnel tunnel : Tunnel.values()) {
			BeanFactory.getSTITClient().get_Past_Equipment_Status(tunnel, linkDownDetected);
			BeanFactory.getSTITClient().get_Past_PlantReading(tunnel, linkDownDetected);
		}
		BeanFactory.getSTITClient().get_Past_TrafficMeasure(linkDownDetected);

		STUtil.clearDateLinkDownDetection();
	}

}