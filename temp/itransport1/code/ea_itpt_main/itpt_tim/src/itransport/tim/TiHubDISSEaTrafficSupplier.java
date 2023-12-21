package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to disseminate EA traffic measures 
 * Dissemination Server </p>
 * @author: ST
 * @version 1.0
 */

import java.util.ArrayList;
import java.util.Calendar;

import org.apache.log4j.Logger;

import itransport.tim.common.TiHubCommon;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.utils.TiHubConstant;

public class TiHubDISSEaTrafficSupplier implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubDISSEaTrafficSupplier.class);
	
	private final int _delay;
	private long _endTime, _currTime;

	public static void main(final String[] argv) {
		final int delay = TiHubConstant.getDelay(TiHubConstant.getEaDataDisseminateInterval());
		new TiHubDISSEaTrafficSupplier(delay).start();
	}

	/** constructor */
	public TiHubDISSEaTrafficSupplier(final int delay) {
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
			log.error(se);
		}
		while (true) {// send data out
			sendData();
			this._endTime = TiHubConstant.getRelativeDelay(TiHubConstant.getEaDataDisseminateInterval());
			this._currTime = Calendar.getInstance().getTime().getTime();
			try {
				Thread.sleep(this._endTime - this._currTime);
			} catch (final Exception te) {
				log.error(te);
			}
			// need to check sleep time again as it will wake up earlier according to the monitoring
			this._currTime = System.currentTimeMillis();
			if ((this._endTime - this._currTime) >= 1000) // wake up earlier more than/equal to 1 second
			{
				try {
					Thread.sleep(this._endTime - this._currTime);
				} catch (final Exception te) {
					log.error(te);
				}
			} else if ((this._currTime - this._endTime) >= 1000) // wake up late more than/equal to 1 second
			{
				try {
					Thread.sleep((this._endTime + TiHubConstant.getEaDataDisseminateInterval() * 60000)
							- this._currTime);
				} catch (final Exception te) {
					log.error(te);
				}
			}
		}
	}

	/** send traffic information to dissemination channel */
	public void sendData() {
		log.info(
				"TiHubEaDISSTrafficSupplier thread started at " + Calendar.getInstance().getTime().toString());
		if (TiHubCommon.isSendDisseminationFlag()) {
			ArrayList linkData_ = new ArrayList();
			TiHubCurrTrafficInfo.getEaLinkDataForDisse(linkData_);
			log.debug("Start send Ea Traffic Data to Dissem: size=" + linkData_.size());
			if (linkData_.size() != 0) {
				sendDisseminationEaTrafficData(linkData_);
			}
			linkData_ = null;
		}

	}

	/** send ea traffic data to dissemination application */
	private void sendDisseminationEaTrafficData(final ArrayList linkData) {
		int[] id_val = null;
		int[] speed_val = null;
		int[] vol_val = null;
		// indicate if it's a EA link (type=3) or a EMAS link (type=0) or arterial road link (type=1)
		int[] link_type = null;

		try {

			id_val = (int[]) linkData.get(TiHubCurrTrafficInfo.ID_INDEX);
			speed_val = (int[]) linkData.get(TiHubCurrTrafficInfo.LINK_SPEED_INDEX);
			vol_val = (int[]) linkData.get(TiHubCurrTrafficInfo.LINK_VOL_INDEX);
			link_type = (int[]) linkData.get(TiHubCurrTrafficInfo.LINK_TYPE_INDEX);

			log.debug("Received " + id_val.length + " EA link data. Sending to Dissem...");

			if (TiHubCommonCorba.getDISSServer() != null) {
				try {
					log.info("start DD_EaCurrentTrafficInfo:" + id_val.length);
					TiHubCommonCorba.getDISSServer().DD_CurrentTrafficInfo(id_val, speed_val, vol_val, link_type);
					log.info("end DD_EaCurrentTrafficInfo");
					// update GUI
					TiHubUserInterface.setInfoConTime(TiHubUserInterface.DISSE, System.currentTimeMillis());
				} catch (final Exception cf) {
					log.error(cf);
					TiHubCommonCorba.setDISSServer(null);
				}
			}
		} catch (final Exception e) {
			log.error(e);
		} finally {
			id_val = null;
			speed_val = null;
			vol_val = null;
		}
	}
}