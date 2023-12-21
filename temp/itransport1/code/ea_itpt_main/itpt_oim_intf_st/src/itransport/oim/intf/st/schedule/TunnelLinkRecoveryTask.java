package itransport.oim.intf.st.schedule;

import itransport.oim.intf.st.util.BeanFactory;
import itransport.oim.intf.st.util.Constant.Tunnel;
import itransport.utils.run.Sched.SchedJob;

import java.util.Date;

import org.apache.log4j.Logger;

public class TunnelLinkRecoveryTask extends SchedJob {

	private final Logger log = Logger.getLogger(this.getClass());

	private final Tunnel tunnel;

	public TunnelLinkRecoveryTask(Tunnel tunnel) {
		this.tunnel = tunnel;
	}

	@Override
	public void exec() {

		log.info("Starting tunnel link recovery task ...");
		BeanFactory.getSTITClient().get_Past_Equipment_Status(tunnel, new Date());
	}

}