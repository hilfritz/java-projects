package itransport.tim;

/**
 * <p>Title: </p>
 * <p>Description: This class is used to monitor the CORBA services of SIM
 * </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang DongYun
 * @version 1.0
 */

import org.apache.log4j.Logger;
import org.omg.CosNaming.NamingContextPackage.NotFound;

import itransport.sim.demsim.corba.DEM_SIMHelper;
import itransport.tim.common.TiHubCommon;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.dem.corba.OIE_DEMImpl;
import itransport.tim.utils.TiHubConstant;

public class TiHubMonitorSIMThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubMonitorSIMThread.class);
	
	boolean sim_pre_flag = false;
	int pingInterval = 0;

	/** default constructor */
	public TiHubMonitorSIMThread() {
		// convert the interval from secnods to milli-seconds
		this.pingInterval = TiHubConstant.getPingInterval() * 1000;
	}

	/** thread starts here */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main proces of the thread */
	public void run() {
		while (true) {
			try {
				// Thread.sleep(5000);
				Thread.sleep(this.pingInterval);
			} catch (final Exception timeout) {
			}
			// check SIM CORBA Server
			checkSIMCorbaServer();
		}
	}

	/** check if SIM Corba Server is OK */
	private void checkSIMCorbaServer() {
		org.omg.CORBA.Object obj = null;

		if (TiHubCommon.isSendSimulationFlag()) {
			try {

				if (TiHubCommonCorba.getSIMServer() == null) {
					obj = TiHubCommonCorba.getCorbaContext().resolve_str(TiHubConstant.getDEMSIMNamingService());
					TiHubCommonCorba.setSIMServer(DEM_SIMHelper.narrow(obj));
				} else {
					TiHubCommonCorba.getSIMServer().DS_Ping();
					log.info("DS_Ping()");
					OIE_DEMImpl.updateSIMCorbaStatus(true);
					if (!this.sim_pre_flag) {
						this.sim_pre_flag = true;
						OIE_DEMImpl.resendSIMStatus();
					}
				}
			} catch (final Exception e) {
				log.error(e);
				TiHubCommonCorba.setSIMServer(null);
				OIE_DEMImpl.updateSIMCorbaStatus(false);
				if (this.sim_pre_flag) {
					this.sim_pre_flag = false;
					OIE_DEMImpl.resendSIMStatus();
				}
			}
		}
	}
}