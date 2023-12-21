package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to disseminate CMS info to
 * Dissemination Server every 1mn.</p>
 * <p>Company: Steria Asia Pte Ltd</p>
 * @author: ST
 * @version 1.0
 */

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Enumeration;

import org.apache.log4j.Logger;

import itransport.ea.PGSInfoData;
import itransport.tim.common.TiHubCommon;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.utils.TiHubConstant;

public class TiHubDISSPgsCmsSupplier implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubDISSPgsCmsSupplier.class);
	
	private final int _delay;
	private long _endTime, _currTime;

	public static void main(final String[] argv) {
		final int delay = TiHubConstant.getDelay(TiHubConstant.getPgsInterval());
		new TiHubDISSPgsCmsSupplier(delay).start();
	}

	/** constructor */
	public TiHubDISSPgsCmsSupplier(final int delay) {
		this._delay = delay;
	}

	/** thread starts here */
	public void start() {
		log.info(
				"TiHubDISSPgsCmsSupplier thread started at " + Calendar.getInstance().getTime().toString());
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
			this._endTime = TiHubConstant.getRelativeDelay(TiHubConstant.getPgsInterval());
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
					Thread.sleep((this._endTime + TiHubConstant.getPgsInterval() * 60000) - this._currTime);
				} catch (final Exception te) {
					log.error(te);
				}
			}
		}
	}

	/** send traffic information to dissemination channel */
	public void sendData() {

		if (TiHubCommon.isSendDisseminationFlag()) {
			if (TiHubCurrTrafficInfo.getDissCMSList().size() != 0) {
				sendPgsCmsData();
			}
		}
	}

	/** send EA VMS message to Dissemination application */
	// ST 11/08/2010: added for RP147 - EA
	private void sendPgsCmsData() {
		boolean send_flag = false;
		ArrayList cmsInfoList = new ArrayList();
		Enumeration enu = TiHubCurrTrafficInfo.getDissCMSList().keys();
		PGSInfoData pgs = null;

		try {
			while (enu.hasMoreElements()) {
				pgs = (PGSInfoData) TiHubCurrTrafficInfo.getDissCMSList().remove(enu.nextElement());
				cmsInfoList.add(pgs);
			}

			if (cmsInfoList.size() != 0) {

				log.debug("Received " + cmsInfoList.size() + " PGS Info. Sending to Dissem...");

				if (TiHubCommonCorba.getDISSServer() != null) {
					try {
						log.info("start DD_CMS_Info:" + cmsInfoList.size());
						TiHubCommonCorba.getDISSServer().DD_PGS_Info(
								(PGSInfoData[]) cmsInfoList.toArray(new PGSInfoData[0]));
						log.info("end DD_CMS_Info:" + cmsInfoList.size());
						send_flag = true;
					} catch (final Exception cf) {
						log.error(cf);
						TiHubCommonCorba.setDISSServer(null);
					}
				}
				if (send_flag) {
					// update GUI
					// ST 11/08/2010: for EA VMS, use the same section as current EMAS/KPE VMS
					TiHubUserInterface.setExtSysOtherTime(TiHubUserInterface.PGS_VMS, System.currentTimeMillis());
				}
			}
		} catch (final Exception e) {
			log.error(e);
		} finally {
			enu = null;
		}
	}
}