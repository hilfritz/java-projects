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

import itransport.structSIMIR;
import itransport.tim.common.TiHubCommon;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.dem.corba.OIE_DEMImpl;

public class TiHubSendObjectToSIMThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubSendObjectToSIMThread.class);
	
	/** default constructor */
	public TiHubSendObjectToSIMThread() {
	}

	/** starts this thread */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main proces of the thread */
	public void run() {
		Object obj = null;
		TiHubActivatedIPObject ipObj = null;
		TiHubSendIncidentObject incObj = null;

		while (true) {
			obj = TiHubCommon.getSIMObjectList().get();
			if (TiHubCommonCorba.getSIMServer() == null) {
				log.warn("get SIM CORBA Server not success");
				OIE_DEMImpl.updateSIMCorbaStatus(false);
			} else { // get TEM CORBA Server success
				try {
					if (obj instanceof TiHubActivatedIPObject) {// send activated IP to SIM
						ipObj = (TiHubActivatedIPObject) obj;
						log.info("start DS_Activated_IP:" + ipObj._irId);
						TiHubCommonCorba.getSIMServer().DS_Activated_IP(ipObj._irId, ipObj._ipId, ipObj._activatedDate,
								ipObj._activatedIp);
						log.info("end DS_Activated_IP:" + ipObj._irId);
						TiHubUserInterface.setInfoConSIMTime(TiHubUserInterface.IP_SIM, System.currentTimeMillis());
					} else if (obj instanceof TiHubSendIncidentObject) {// send IR to SIM
						incObj = (TiHubSendIncidentObject) obj;
						// for KPE entrance/exit, the road name must change to i-transport road name (stored in
						// up_node_desc field) for SIM
						structSIMIR sim_ir = null;
						if (incObj._inc.road_name.equalsIgnoreCase("KPE")
								&& (incObj._inc.loc_code != TiHubVars.CARRIAGEWAY)
								&& (incObj._inc.up_node_desc.length() > 0)) {
							sim_ir = new structSIMIR(incObj._inc.id, incObj._inc.type, incObj._inc.sdt_date,
									incObj._inc.edt_date, incObj._inc.up_point, incObj._inc.dn_point,
									incObj._inc.up_link_id, incObj._inc.dn_link_id, incObj._inc.up_node_id,
									incObj._inc.dn_node_id, incObj._inc.loc_type, incObj._inc.loc_code,
									incObj._inc.up_node_desc, incObj._inc.veri_state, incObj._inc.lane_blockage,
									incObj._inc.dist_to_link_upnode, incObj._inc.congt_status,
									incObj._inc.congt_sdt_date, incObj._inc.congt_end_date, incObj._inc.q_end_point,
									incObj._inc.time_of_removal, incObj._inc.type_detail, incObj._inc.visibility,
									incObj._inc.dir, incObj._inc.loc_detail, incObj._inc.cause,
									incObj._inc.display_link_id, incObj._inc.nb_of_veh, incObj._inc.important);
						} else {
							sim_ir = new structSIMIR(incObj._inc.id, incObj._inc.type, incObj._inc.sdt_date,
									incObj._inc.edt_date, incObj._inc.up_point, incObj._inc.dn_point,
									incObj._inc.up_link_id, incObj._inc.dn_link_id, incObj._inc.up_node_id,
									incObj._inc.dn_node_id, incObj._inc.loc_type, incObj._inc.loc_code,
									incObj._inc.road_name, incObj._inc.veri_state, incObj._inc.lane_blockage,
									incObj._inc.dist_to_link_upnode, incObj._inc.congt_status,
									incObj._inc.congt_sdt_date, incObj._inc.congt_end_date, incObj._inc.q_end_point,
									incObj._inc.time_of_removal, incObj._inc.type_detail, incObj._inc.visibility,
									incObj._inc.dir, incObj._inc.loc_detail, incObj._inc.cause,
									incObj._inc.display_link_id, incObj._inc.nb_of_veh, incObj._inc.important);
						}
						if (incObj._flag) { // new incident
							log.info("start DS_IR_New:" + sim_ir.id);
							TiHubCommonCorba.getSIMServer().DS_IR_New(sim_ir);
							log.info("end DS_IR_New:" + sim_ir.id);
						} else {
							log.info("start DS_IR_Update:" + sim_ir.id);
							TiHubCommonCorba.getSIMServer().DS_IR_Update(sim_ir);
							log.info("end DS_IR_Update:" + sim_ir.id);
						}
						// update GUI
						TiHubUserInterface.setInfoConIncTime(TiHubUserInterface.SIMINC, System.currentTimeMillis());
					} else if (obj instanceof Integer) {// send IR finish to SIM
						final int irID = ((Integer) obj).intValue();
						log.info("start DS_IR_Finish:" + irID);
						TiHubCommonCorba.getSIMServer().DS_IR_Finish(irID);
						log.info("end DS_IR_Finish:" + irID);
					}
					OIE_DEMImpl.updateSIMCorbaStatus(true);
				} catch (final Exception cf) {
					log.error(cf);
					TiHubCommonCorba.setSIMServer(null);
					OIE_DEMImpl.updateSIMCorbaStatus(false);
				}
			}
		}// end of while
	}
}