package itransport.tim;

/**
 * <p>Title: </p>
 * <p>Description: This class is used to send the status of KPE or KPE interface
 * to the Dissemination server and Web server. So that they can delete old incidents.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang DongYun
 * @version 1.0
 */

import org.apache.log4j.Logger;

import itransport.tim.common.TiHubCommon;
import itransport.tim.common.TiHubCommonCorba;

public class TiHubSendingStatusThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubSendingStatusThread.class);
	
	private final String _systemID;
	private final boolean _status;

	public static void main(final String[] argv) {
		new TiHubSendingStatusThread("kpe/mce", false).start();
	}

	/** constructor */
	public TiHubSendingStatusThread(final String systemID, final boolean status) {
		this._systemID = systemID;
		this._status = status;
	}

	/** starts this thread */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		if (TiHubCommon.isSendDisseminationFlag()) {
			sendStatusToDiss();
		}
		if (TiHubCommon.isSendWebFlag()) {
			sendStatusToWeb();
		}
	}

	/** send external system status to Map Servlet */
	public void sendStatusToWeb() {
		for (int i = 0; i < TiHubCommonCorba.getWebServerTrafInfoCons().length; i++) {
			if (TiHubCommonCorba.getWebServerTrafInfoCons()[i] != null) {
				try {
					log.info("send system stauts to web start");
					TiHubCommonCorba.getWebServerTrafInfoCons()[i].System_Status(this._systemID, this._status);
					log.info("send system stauts to web end");
				} catch (final Exception cf) {
					log.error(cf);
					TiHubCommonCorba.getWebServerTrafInfoCons()[i] = null;
				}
			}
		}
	}

	/** send external system status to Dissemination application */
	public void sendStatusToDiss() {
		if (TiHubCommonCorba.getDISSServer() != null) {
			try {
				log.info("send system stauts to Diss start");
				TiHubCommonCorba.getDISSServer().DD_System_Status(this._systemID, this._status);
				log.info("send system stauts to Diss end");
			} catch (final Exception cf) {
				log.error(cf);
				TiHubCommonCorba.setDISSServer(null);
			}
		}
	}
}