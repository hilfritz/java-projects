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

import itransport.structroadworkreal;
import itransport.tim.common.TiHubCommonCorba;

import org.apache.log4j.Logger;

public class TiHubSendDissRoadRealTimeThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubSendDissRoadRealTimeThread.class);
	
	private structroadworkreal[] _inc;
	private String[] _msg;

	public static void main(final String[] argv) {
		final structroadworkreal[] temp = new structroadworkreal[1];
		// temp[0]=new
		// structincident("RM1","Road Opening",System.currentTimeMillis(),0,"","","Jurong Town Hall Rd",0,0,0,0,"","","","","",0,"");
		final String[] temp1 = new String[1];
		temp1[0] = "test";
		new TiHubSendDissRoadRealTimeThread(temp, temp1, false).start();
	}

	/** constructor */
	public TiHubSendDissRoadRealTimeThread(final structroadworkreal[] inc, final String[] msg, final boolean plannedFlag) {
		this._inc = inc;
		this._msg = msg;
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
				log.info("start DD_RoadWorkRealTimeList");
				TiHubCommonCorba.getDISSServer().DD_RoadWorkRealTimeList(this._inc, this._msg);
				log.info("end DD_RoadWorkRealTimeList");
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