package com.tim.simulator.threads;

/**
 * <p>Title: </p>
 * <p>Description: This class is used to monitor the CORBA services of TEM, SIM,
 * Dissem and Web.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang DongYun
 * @version 1.0
 */

import org.apache.log4j.Logger;

import itransport.tem.demtem.corba.DEM_TEMHelper;
import com.tim.simulator.visibroker.TiHubCommon;
import com.tim.simulator.visibroker.TiHubCommonCorba;
import com.tim.simulator.utils.TiHubConstant;

public class TiHubMonitorTEMThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubMonitorTEMThread.class);
	
	boolean tem_pre_flag = false;
	int pingInterval = 0;

	/** default constructor */
	public TiHubMonitorTEMThread() {
		// convert the interval from secnods to milli-seconds
		this.pingInterval = TiHubConstant.getPingInterval() * 1000;
	}

	/** thread starts here */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		while (true) {
			try {
                            // Thread.sleep(5000);
                            Thread.sleep(this.pingInterval);
			} catch (final Exception timeout) {
			}
			// check TEM CORBA Server
			checkTEMCorbaserver();
		}
	}

	/** check TEM Corba server is OK */
	private void checkTEMCorbaserver() {
            org.omg.CORBA.Object obj = null;
            
            log.info("Get TEM Server:"+TiHubCommonCorba.getTEMServer());
            
            if (TiHubCommon.isSendInferenceFlag()) {
                try {
                    if (TiHubCommonCorba.getTEMServer() == null) {          
                        obj = TiHubCommonCorba.getCorbaContext().resolve_str(TiHubConstant.getDEMTEMNamingService());
                        TiHubCommonCorba.setTEMServer(DEM_TEMHelper.narrow(obj));
                    } else {
                        log.info("Get TEM Server:"+TiHubCommonCorba.getTEMServer());
                        TiHubCommonCorba.getTEMServer().DI_Ping();
                        log.info("DI_Ping()");
//					OIE_DEMImpl.updateTEMCorbaStatus(true);
                        if (!this.tem_pre_flag) {
                                this.tem_pre_flag = true;
//						OIE_DEMImpl.resendTEMStatus();
                        }
                    }
                    
//                    TiHubCommon.setSendInferenceFlag(false);
                } catch (Exception e) {
                    e.printStackTrace();
                    log.error(e);
//                    TiHubCommonCorba.setTEMServer(null);
//				OIE_DEMImpl.updateTEMCorbaStatus(false);
                    if (this.tem_pre_flag) {
                            this.tem_pre_flag = false;
//					OIE_DEMImpl.resendTEMStatus();
                    }
                }
            }
	}
}