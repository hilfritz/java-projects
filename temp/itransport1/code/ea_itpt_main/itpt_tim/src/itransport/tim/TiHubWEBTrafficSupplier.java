package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to disseminate fused traffic data to
 * Web Server,Dissemination Server at the specified interval.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import java.util.ArrayList;
import java.util.Calendar;

import org.apache.log4j.Logger;

import itransport.tim.common.TiHubCommon;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.utils.TiHubConstant;

public class TiHubWEBTrafficSupplier implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubWEBTrafficSupplier.class);
	
	private final int _delay;
	private long _endTime, _currTime;

	// private ArrayList linkData_ = null;
	// private ArrayList linkData_ = new ArrayList();

	public static void main(final String[] argv) {
		final int delay = TiHubConstant.getDelay(TiHubConstant.getDataDisseminateInterval());
		new TiHubWEBTrafficSupplier(delay).start();
	}

	/** constructor */
	public TiHubWEBTrafficSupplier(final int delay) {
		this._delay = delay;
	}

	/** thread starts here */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		// wait till the interval
		try {
			Thread.sleep(this._delay);
		} catch (final Exception se) {
			// se.printStackTrace();
			log.error(se);
			// TiHubCommon.getErrorLog().write("TiHubTrafficSupplier.run "+se.toString());
		}
		while (true) {// send data out
			sendData();
			this._endTime = TiHubConstant.getRelativeDelay(TiHubConstant.getDataDisseminateInterval());
			this._currTime = Calendar.getInstance().getTime().getTime();
			try {
				Thread.sleep(this._endTime - this._currTime);
			} catch (final Exception te) {
				// te.printStackTrace();
				log.error(te);
				// TiHubCommon.getErrorLog().write("TiHubTrafficSupplier.run "+te.toString());
			}
			// need to check sleep time again as it will wake up earlier according to the monitoring
			this._currTime = System.currentTimeMillis();
			if ((this._endTime - this._currTime) >= 1000) // wake up earlier more than/equal to 1 second
			{
				try {
					Thread.sleep(this._endTime - this._currTime);
				} catch (final Exception te) {
					// te.printStackTrace();
					log.error(te);
					// TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficData.run "+te.toString());
				}
			} else if ((this._currTime - this._endTime) >= 1000) // wake up late more than/equal to 1 second
			{
				try {
					Thread.sleep((this._endTime + TiHubConstant.getDataDisseminateInterval() * 60000) - this._currTime);
				} catch (final Exception te) {
					// te.printStackTrace();
					log.error(te);
					// TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficData.run "+te.toString());
				}
			}
		}
	}

	/** send traffic information to dissemination channel */
	public void sendData() {
		// log.info("TiHubTrafficSupplier thread started at " + Calendar.getInstance().getTime().toString());
		log.info(
				"TiHubWEBTrafficSupplier thread started at " + Calendar.getInstance().getTime().toString());
		// linkData_ = new ArrayList();
		// send fused data to Web server
		if (TiHubCommon.isSendWebFlag()) {
			ArrayList linkData_ = new ArrayList();
			TiHubCurrTrafficInfo.getLinkDataForWeb(linkData_);
			if (linkData_.size() != 0) {
				// if (TiHubConstant.isSendWebFlag())
				// {
				sendWebTrafficData(linkData_);
				// }
			}
			linkData_ = null;
		}
		// linkData_ = new ArrayList();
		// TiHubCurrTrafficInfo.getLinkDataForTelcom(linkData_);
		// if (linkData_.size()!=0)
		// {
		// if (TiHubApp._sendTelecomFlag)
		// {
		// sendTelecomTrafficData();
		// }
		// }
	}

	/** send traffic data to Map servlet */
	public void sendWebTrafficData(final ArrayList linkData) {
		int[] id_val = null;
		int[] speed_val = null;

		try {
			id_val = (int[]) linkData.get(TiHubCurrTrafficInfo.ID_INDEX);
			speed_val = (int[]) linkData.get(TiHubCurrTrafficInfo.LINK_SPEED_INDEX);
			final int no_web = TiHubConstant.getNoWebServer();
			boolean send_flag = false;
			for (int i = 0; i < no_web; i++) {
				if (TiHubCommonCorba.getWebServerTrafInfoCons()[i] != null) {
					try {
						log.info("start send traffic data to web server:" + id_val.length);
						TiHubCommonCorba.getWebServerTrafInfoCons()[i].updateCurrentTrafficInfo(id_val, speed_val);
						log.info("end send traffic data to web server");
						send_flag = true;
					} catch (final Exception cf) {
						log.error(cf);
						TiHubCommonCorba.getWebServerTrafInfoCons()[i] = null;
					}
				}
			}
			if (send_flag) {
				// update GUI
				// log.info("will update GUI of sending data to web");
				TiHubUserInterface.setInfoConTime(TiHubUserInterface.WEB, System.currentTimeMillis());
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubTrafficSupplier.sendWebTrafficData "+e.toString());
		} finally {
			id_val = null;
			speed_val = null;
		}
	}

	// public void sendTelecomTrafficData()
	// {
	// try
	// {
	// int[] id_val = (int[]) linkData_.get(TiHubCurrTrafficInfo.ID_INDEX);
	// int[] speed_val = (int[]) linkData_.get(TiHubCurrTrafficInfo.LINK_SPEED_INDEX);
	// int[] vol_val = (int[]) linkData_.get(TiHubCurrTrafficInfo.LINK_VOL_INDEX);
	// if (TiHubApp._TELECOM_server == null)
	// {
	// TiHubVBJUtility.getTelecomCorbaServer();
	// }
	// if (TiHubApp._TELECOM_server == null)
	// {
	// log.info("Get Telecom CORBA Server not success");
	// }
	// else
	// {
	// try
	// {
	// TiHubApp._TELECOM_server.updateCurrentTrafficInfo(id_val, speed_val,vol_val);
	// //update GUI
	// TiHubUserInterface.setInfoConTime(TiHubUserInterface.TELECOM,System.currentTimeMillis());
	// }
	// catch(Exception cf)
	// {
	// cf.printStackTrace();
	// TiHubApp._TELECOM_server = null;
	// TiHubCommon.getErrorLog().write("TiHubTrafficSupplier.sendTelecomTrafficData (send to telecom) "+cf.toString());
	// }
	// }
	// }
	// catch(Exception e)
	// {
	// e.printStackTrace();
	// TiHubCommon.getErrorLog().write("TiHubTrafficSupplier.sendTelecomTrafficData "+e.toString());
	// }
	// }
}