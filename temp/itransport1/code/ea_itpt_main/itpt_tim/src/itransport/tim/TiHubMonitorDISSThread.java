package itransport.tim;

/**
 * <p>Title: </p>
 * <p>Description: This class is used to monitor the CORBA services of 
 * Dissem. </p>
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

public class TiHubMonitorDISSThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubMonitorDISSThread.class);
	
	int pingInterval = 0;
	// added by Wang Dongyun on 26/04/2005 for KPE
	boolean dissem_pre_flag = false;

	//
	/** default constructor */
	public TiHubMonitorDISSThread() {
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
		while (true) {
			try {
				// Thread.sleep(5000);
				Thread.sleep(this.pingInterval);
			} catch (final Exception timeout) {
			}
			// added by Wang Dongyun on 26/04/2005 for KPE
			// check Dissem CORBA Server
			checkDissemCorbaServer();
		}
	}

	/**
	 * check if Dissem Corba server is OK added by Wang Dongyun on 26/04/2005 for KPE
	 */
	private void checkDissemCorbaServer() {
		if (TiHubCommon.isSendDisseminationFlag()) {
			try {
				if (TiHubCommonCorba.getDISSServer() == null) {
					TiHubVBJUtility.getDISSCorbaServer();
				} else {

					TiHubCommonCorba.getDISSServer().DD_Ping();
					log.info("DD_Ping()");
					OIE_DEMImpl.updateDissemCorbaStatus(true);
					if (!this.dissem_pre_flag) {
						this.dissem_pre_flag = true;
						log.info("DD_System_Status start: KPE," + OIE_DEMImpl.isKPEStatus_());
						TiHubCommonCorba.getDISSServer().DD_System_Status("KPE/MCE", OIE_DEMImpl.isKPEStatus_());
						log.info("DD_System_Status end: KPE," + OIE_DEMImpl.isKPEStatus_());
					}
				}
			} catch (final Exception e) {
				log.error(e);
				TiHubCommonCorba.setDISSServer(null);
				this.dissem_pre_flag = false;
				OIE_DEMImpl.updateDissemCorbaStatus(false);
			}
		}
	}
}