package itransport.diss.push.server;

import itransport.diss.push.stub.DissemWsStub.KeepAlive;
import itransport.diss.push.util.ConfigLoader;
import itransport.diss.push.util.DissemServerUtil;

import java.util.Timer;
import java.util.TimerTask;

import org.apache.log4j.Logger;

public class ClientKeepAlive extends TimerTask {
	private static Logger	log	= Logger.getLogger(ClientKeepAlive.class);

	public void startKeepAlive() {
		Timer timer = new Timer(true);

		// Trigger every 30mins
		timer.scheduleAtFixedRate(this, 30 * 60 * 1000, 30 * 60 * 1000);
	}

	@Override
	public void run() {
		try {
			log.info("Triggering Keep Alive to Dissem Server");
			KeepAlive param = new KeepAlive();
			param.setUsername(ConfigLoader.getUsername());
			param.setPassword(ConfigLoader.getPassword());

			DissemServerUtil.getDissemWsStub().keepAlive(param);
		} catch (Exception e) {
			log.warn("Error in Keep Alive", e);
		}
	}
}
