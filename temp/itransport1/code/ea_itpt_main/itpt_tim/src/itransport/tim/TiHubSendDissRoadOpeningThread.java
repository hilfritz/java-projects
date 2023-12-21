package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to send road opening information to the 
 * Dissemination Server.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import itransport.structincident;
import itransport.tim.common.TiHubCommonCorba;

import org.apache.log4j.Logger;

public class TiHubSendDissRoadOpeningThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubSendDissRoadOpeningThread.class);
	
	private structincident[] _inc;
	private String[] _msg;
	private final boolean _plannedFlag;

	public static void main(final String[] argv) {
		final structincident[] temp = new structincident[1];
		// temp[0]=new
		// structincident("RM1","Road Opening",System.currentTimeMillis(),0,"","","Jurong Town Hall Rd",0,0,0,0,"","","","","",0,"");
		final String[] temp1 = new String[1];
		temp1[0] = "test";
		new TiHubSendDissRoadOpeningThread(temp, temp1, false).start();
	}

	/** constructor */
	public TiHubSendDissRoadOpeningThread(final structincident[] inc, final String[] msg, final boolean plannedFlag) {
		this._inc = inc;
		this._msg = msg;
		this._plannedFlag = plannedFlag;
	}

	/** starts this thread */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** send road opening to the Dissemination Server */
	public void run() {
		// log.info("send to Diss server rims road opening thread started");
		log.info("send to Diss server rims road opening thread started");
		if (TiHubCommonCorba.getDISSServer() != null) {
			try {
				if (this._plannedFlag) {
					log.info("start DD_RIMSRoadOpeningPlannedList");
					TiHubCommonCorba.getDISSServer().DD_RIMSRoadOpeningPlannedList(this._inc, this._msg);
					log.info("end DD_RIMSRoadOpeningPlannedList");
				} else {
					log.info("start DD_RIMSRoadOpeningList");
					TiHubCommonCorba.getDISSServer().DD_RIMSRoadOpeningList(this._inc, this._msg);
					log.info("end DD_RIMSRoadOpeningList");
				}
				TiHubUserInterface.setInfoConIncTime(TiHubUserInterface.DISSINC, System.currentTimeMillis());
			} catch (final Exception cf) {
				log.error(cf);
				TiHubCommonCorba.setDISSServer(null);
			}
		}
		this._inc = null;
		this._msg = null;
	}
}