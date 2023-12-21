package com.tim.simulator.threads;

/**
 * <p>Title: </p>
 * <p>Description: This class is used to monitor the status of Naming Service.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang DongYun
 * @version 1.0
 */

import com.tim.simulator.visibroker.TiHubCommonCorba;
import itransport.tim.dem.corba.OIE_DEM;
import itransport.tim.dem.corba.OIE_DEMHelper;
import com.tim.simulator.utils.TiHubConstant;
import com.tim.simulator.visibroker.TiHubVisibroker;

import org.apache.log4j.Logger;

public class TiHubNSMonitorThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubNSMonitorThread.class);
	
	/** default constructor */
	public TiHubNSMonitorThread() {
	}

	/** thread starts here */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/**
	 * main process of the thread check if naming service is OK
	 */
	public void run() {
		OIE_DEM sa = null;
		org.omg.CORBA.Object obj = null;
		while (true) {
			try {
				Thread.sleep(10000);
			} catch (final Exception timeout) {
			}
			try {

				obj = TiHubCommonCorba.getCorbaContext().resolve_str(TiHubConstant.getOIEDEMNamingService());
				sa = OIE_DEMHelper.narrow(obj);
				sa.OD_Ping();
				// log.info("OD_Ping()");
				log.info("Self_Ping()");
			} catch (final Exception e) {
				log.error("TiHubNSMonitor.run: Naming service down", e);
				// log.info("Naming service down");
				// e.printStackTrace();
				// re-init Naming Service

				TiHubCommonCorba.setCorbaServer(new TiHubCorbaServerThread());
				TiHubVisibroker.initNameService();
				TiHubCommonCorba.getCorbaServer().start();
			}
		}
	}
}