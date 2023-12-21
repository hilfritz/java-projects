package itransport.tim;

/**
 * <p>Title: </p>
 * <p>Description: This class is used to send CORBA object to SIM</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang DongYun
 * @version 1.0
 */

import org.apache.log4j.Logger;

import itransport.tim.common.TiHubCommon;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.misc.IncidentObject;

public class TiHubDISSDispatchIncidentSupplier implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubDISSDispatchIncidentSupplier.class);
	
	/** default constructor */
	public TiHubDISSDispatchIncidentSupplier() {
	}

	/** starts this thread */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main proces of the thread */
	public void run() {
		IncidentObject obj = null;

		while (true) {
			obj = (IncidentObject) TiHubCommon.getDissDispatchIncidentList().get();
			if (TiHubCommonCorba.getDISSServer() != null) {
				try {
					log.info("start DD_DispatchIncident");
					TiHubCommonCorba.getDISSServer().DD_DispatchIncident(obj.getDissIncident(), obj.getMsg());
					log.info("end DD_DispatchIncident");
				} catch (final Exception cf) {
					log.error(cf);
					TiHubCommonCorba.setDISSServer(null);
				}
			}
		}// end of while
	}
}