package itransport.tim;

import java.util.Calendar;

import org.apache.log4j.Logger;

import itransport.tim.common.TiHubCommon;
import itransport.tim.common.TiHubCommonCorba;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author not attributable
 * @version 1.0
 */

public class TiHubDeleteIRThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubDeleteIRThread.class);
	
	int irID;

	public TiHubDeleteIRThread(final int ir_id) {
		this.irID = ir_id;
	}

	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	public void run() {
		log.info(
				"TiHubDeleteIR thread started at " + Calendar.getInstance().getTime().toString());
		if (TiHubCommon.isSendWebFlag()) {
			sendWebDeleteIR();
		}
		if (TiHubCommon.isSendDisseminationFlag()) {
			sendDissDeleteIR();
		}
	}

	private void sendWebDeleteIR() {
		if (TiHubCommon.isSendWebFlag() && TiHubCommon.isSendDissIR()) {
			for (int i = 0; i < TiHubCommonCorba.getWebServerTrafInfoCons().length; i++) {
				if (TiHubCommonCorba.getWebServerTrafInfoCons()[i] != null) {
					try {
						log.info("before send incident to web --delete IR:" + this.irID);
						TiHubCommonCorba.getWebServerTrafInfoCons()[i].DeleteIR("EM" + this.irID);
						log.info("after send incident to web -- delete IR:" + this.irID);
					} catch (final Exception cf) {
						log.error(cf);
						TiHubCommonCorba.getWebServerTrafInfoCons()[i] = null;
					}

				}
			}
		}
	}

	private void sendDissDeleteIR() {
		if (TiHubCommon.isSendDisseminationFlag() && TiHubCommon.isSendDissIR()) {
			if (TiHubCommonCorba.getDISSServer() != null) {
				try {
					log.info("start DD_Delete_IR:" + this.irID);
					TiHubCommonCorba.getDISSServer().DD_Delete_IR(this.irID);
					log.info("end DD_Delete_IR:" + this.irID);
				} catch (final Exception cf) {
					log.error(cf);
					TiHubCommonCorba.setDISSServer(null);
				}
			}
		}
	}
}