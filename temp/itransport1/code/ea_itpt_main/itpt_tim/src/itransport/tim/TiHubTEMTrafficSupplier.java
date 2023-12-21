package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to disseminate fused traffic data to the
 * Inference Module.</p>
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
import itransport.tim.dem.corba.OIE_DEMImpl;
import itransport.tim.utils.TiHubConstant;

public class TiHubTEMTrafficSupplier implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubTEMTrafficSupplier.class);
	
	private final int _delay;
	private long _endTime, _currTime;

	public static void main(final String[] argv) {
		final int delay = TiHubConstant.getDelay(TiHubConstant.getTEMDataInterval());
		new TiHubTEMTrafficSupplier(delay).start();
	}

	/** constructor */
	public TiHubTEMTrafficSupplier(final int delay) {
		this._delay = delay;
	}

	/** thread starts here */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		// waiting for the time interval
		try {
			Thread.sleep(this._delay);
		} catch (final Exception se) {
			// se.printStackTrace();
			log.error(se);
		}
		// send fused data to TEM
		while (true) {
			if (TiHubCommon.isSendInferenceFlag()) {// send traffic data to TEM
				updateTEMData();
			}
			this._endTime = TiHubConstant.getRelativeDelay(TiHubConstant.getTEMDataInterval());
			this._currTime = Calendar.getInstance().getTime().getTime();
			try {
				Thread.sleep(this._endTime - this._currTime);
			} catch (final Exception te) {
				// te.printStackTrace();
				log.error(te);
				// TiHubCommon.getErrorLog().write("TiHubTEMTrafficSupplier.run "+te.toString());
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

				}
			} else if ((this._currTime - this._endTime) >= 1000) // wake up late more than/equal to 1 second
			{
				try {
					Thread.sleep((this._endTime + TiHubConstant.getTEMDataInterval() * 60000) - this._currTime);
				} catch (final Exception te) {

					log.error(te);

				}
			}
		}
	}

	/** send fused data to TEM */
	private void updateTEMData() {
		int[] id_val = null, vol_val = null;
		float[] speed_val = null, occ_val = null;
		ArrayList _corrLinkData = new ArrayList();
		try {
			// send fused traffic data to TEM
			log.info(
					"TiHubTEMTrafficSupplier thread started at " + Calendar.getInstance().getTime().toString());
			TiHubCurrTrafficInfo.getLinkDataForInf(_corrLinkData);
			if (_corrLinkData.size() == 0) {
				return;
			}
			id_val = (int[]) _corrLinkData.get(TiHubCurrTrafficInfo.ID_INDEX);
			speed_val = (float[]) _corrLinkData.get(TiHubCurrTrafficInfo.LINK_SPEED_INDEX);
			vol_val = (int[]) _corrLinkData.get(TiHubCurrTrafficInfo.LINK_VOL_INDEX);
			occ_val = (float[]) _corrLinkData.get(TiHubCurrTrafficInfo.LINK_OCC_INDEX);
			_corrLinkData = null;

			if (TiHubCommonCorba.getTEMServer() == null) {
				OIE_DEMImpl.updateTEMCorbaStatus(false);
				log.warn("get TEM CORBA Server not success");

			} else { // TEM CORBA Server success
				try {
					// send traffic data to Traffic Expert Module
					log.info("start DI_CurrentTrafficInfo size:" + id_val.length);
					// ST: used for AID, no more in use anymore
					// TiHubCommonCorba.getTEMServer().DI_CurrentTrafficInfo(id_val, speed_val, vol_val, occ_val);
					log.info("end DI_CurrentTrafficInfo size:" + id_val.length);
					// update GUI
					TiHubUserInterface.setInfoConTime(TiHubUserInterface.INF_TRF_DATA, System.currentTimeMillis());
					OIE_DEMImpl.updateTEMCorbaStatus(true);
					// TiHubCommon.getErrorLog().write("send TEM traffic data "+id_val.length+ " records");
				} catch (final Exception cf) {
					// cf.printStackTrace();
					log.error(cf);
					TiHubCommonCorba.setTEMServer(null);
					OIE_DEMImpl.updateTEMCorbaStatus(false);
					// TiHubCommon.getErrorLog().write("TiHubTEMTrafficSupplier.updateTEMData (send to TEM) " +
					// cf.toString());
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubTEMTrafficSupplier.updateTEMData "+e.toString());
		} finally {
			id_val = null;
			vol_val = null;
			speed_val = null;
			occ_val = null;
		}
	}
}