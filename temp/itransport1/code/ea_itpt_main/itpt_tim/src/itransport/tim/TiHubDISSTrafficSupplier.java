package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to disseminate dispatch incident to 
 * Dissemination Server in real-time.</p>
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

public class TiHubDISSTrafficSupplier implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubDISSTrafficSupplier.class);
	
	private final int _delay;
	private long _endTime, _currTime;

	// private ArrayList linkData_ = null;
	// private ArrayList linkData_ = new ArrayList();

	public static void main(final String[] argv) {
		final int delay = TiHubConstant.getDelay(TiHubConstant.getDataDisseminateInterval());
		new TiHubDISSTrafficSupplier(delay).start();
	}

	/** constructor */
	public TiHubDISSTrafficSupplier(final int delay) {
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
				"TiHubDISSTrafficSupplier thread started at " + Calendar.getInstance().getTime().toString());
		// linkData_ = new ArrayList();
		if (TiHubCommon.isSendDisseminationFlag()) {
			ArrayList linkData_ = new ArrayList();
			TiHubCurrTrafficInfo.getLinkDataForDisse(linkData_);
			log.debug("Start send Traffic Data to Dissem: size=" + linkData_.size());

			if (linkData_.size() != 0) {
				// if (TiHubCommon.isSendDisseminationFlag())
				// {
				sendDisseminationTrafficData(linkData_);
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
	/** send traffic data to dissemination application */
	private void sendDisseminationTrafficData(final ArrayList linkData) {
		int[] id_val = null;
		int[] speed_val = null;
		int[] vol_val = null;
		// indicate if it's a EA link (type=3) or a Eway link (type=0) or arterial road link (type=1)
		int[] link_type = null;

		try {
			id_val = (int[]) linkData.get(TiHubCurrTrafficInfo.ID_INDEX);
			speed_val = (int[]) linkData.get(TiHubCurrTrafficInfo.LINK_SPEED_INDEX);
			vol_val = (int[]) linkData.get(TiHubCurrTrafficInfo.LINK_VOL_INDEX);
			link_type = (int[]) linkData.get(TiHubCurrTrafficInfo.LINK_TYPE_INDEX);

			log.debug("Received " + id_val.length + " link data. Sending to Dissem...");

			if (TiHubCommonCorba.getDISSServer() != null) {
				try {
					log.info("start DD_CurrentTrafficInfo:" + id_val.length);
					TiHubCommonCorba.getDISSServer().DD_CurrentTrafficInfo(id_val, speed_val, vol_val, link_type);
					log.info("end DD_CurrentTrafficInfo");
					// update GUI
					TiHubUserInterface.setInfoConTime(TiHubUserInterface.DISSE, System.currentTimeMillis());
				} catch (final Exception cf) {
					log.error(cf);
					TiHubCommonCorba.setDISSServer(null);
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubTrafficSupplier.sendDisseminationTrafficData "+e.toString());
		} finally {
			id_val = null;
			speed_val = null;
			vol_val = null;
		}
	}
}