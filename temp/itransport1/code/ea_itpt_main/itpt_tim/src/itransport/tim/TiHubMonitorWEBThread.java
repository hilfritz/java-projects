package itransport.tim;

/**
 * <p>Title: </p>
 * <p>Description: This class is used to monitor the CORBA services of 
 * Web.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang DongYun
 * @version 1.0
 */

import org.apache.log4j.Logger;

import itransport.tim.common.TiHubCommon;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.dem.corba.OIE_DEMImpl;
import itransport.tim.utils.TiHubConstant;
import itransport.tim.visibroker.TiHubVBJUtility;

public class TiHubMonitorWEBThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubMonitorWEBThread.class);
	
	int pingInterval = 0;
	// added by Wang Dongyun on 26/04/2005 for KPE
	boolean[] web_pre_flag;
	int noWeb = 0;

	//
	/** default constructor */
	public TiHubMonitorWEBThread() {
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
		// added by Wang Dongyun on 26/04/2005 for KPE
		this.noWeb = TiHubConstant.getNoWebServer();
		this.web_pre_flag = new boolean[this.noWeb];
		for (int i = 0; i < this.noWeb; i++) {
			this.web_pre_flag[i] = false;
		}
		//
		while (true) {
			try {
				// Thread.sleep(5000);
				Thread.sleep(this.pingInterval);
			} catch (final Exception timeout) {
			}
			// check Web CORBA Server
			checkWebCorbaServer();
		}
	}

	/** check if Map Servlet Corba server is OK */
	private void checkWebCorbaServer() {
		if (TiHubCommon.isSendWebFlag()) {
			for (int i = 0; i < this.noWeb; i++) {
				try {
					if (TiHubCommonCorba.getWebServerTrafInfoCons()[i] == null) {
						TiHubVBJUtility.getWebCorbaServer(i);
					} else {
						TiHubCommonCorba.getWebServerTrafInfoCons()[i].Ping();
						log.info("Ping() to Web");
						OIE_DEMImpl.updateWEBCorbaStatus(true);
						if (!this.web_pre_flag[i]) {
							this.web_pre_flag[i] = true;
							log.info(
									"System_Status to web start: KPE," + OIE_DEMImpl.isKPEStatus_());
							TiHubCommonCorba.getWebServerTrafInfoCons()[i].System_Status("KPE/MCE", OIE_DEMImpl
									.isKPEStatus_());
							log.info(
									"System_Status to web end: KPE," + OIE_DEMImpl.isKPEStatus_());
						}
					}
				} catch (final Exception e) {
					log.error(e);
					TiHubCommonCorba.setWebServerTrafInfoCons(null);
					this.web_pre_flag[i] = false;
					OIE_DEMImpl.updateWEBCorbaStatus(false);
				}
			}
		}
	}
}