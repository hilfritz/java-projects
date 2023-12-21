package itransport.tem.temintf;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.demtem.corba.DEM_TEM;
import itransport.tem.demtem.corba.DEM_TEMHelper;
import itransport.tem.utils.TEMPpty;

public class MonitorNSThread implements Runnable {
	private static final Log LOG = LogFactory.getLog(MonitorNSThread.class);

	public MonitorNSThread() {
	}

	public void start() {
		Thread d = new Thread(this, "MonitorNSThread");
		d.start();
	}

	public void run() {
		DEM_TEM sa = null;
		org.omg.CORBA.Object obj = null;
		do {
			try {
				Thread.sleep(TEMPpty.nameSrvPingCycle);
			} catch (Exception timeout) {
				LOG.error("Exception caught: " + timeout.getMessage(), timeout);
			}
			try {
				String name = String.valueOf(new StringBuffer(TEMPpty.diNameLvl1).append(TEMPpty.diNameLvl2).append(
						TEMPpty.diNameLvl3));
				obj = TEMIntf.intfContext.resolve_str(name);
				sa = DEM_TEMHelper.narrow(obj);
				sa.DI_Ping();
				LOG.info("DI_ping()");
			} catch (Exception exc) {
				TEMIntf.corbaServer.stop();
				TEMIntf.corbaServer = new CorbaServerDEM();
				TEMIntf.initNameService(TEMPpty.nameService);
				TEMIntf.corbaServer.start();
			}
		} while (true);
	}

}
