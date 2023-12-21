package itransport.tim;

/**
 * <p>Title: </p>
 * <p>Description: This class is used to get IR from IR buffer and send it to SIM.
 * At the same time, it will convert the IR to the spcified format and store it
 * to Dissem IR list and Web IR list.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang DongYun
 * @version 1.0
 */

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.StringTokenizer;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.structDisseIncident;
import itransport.structPartialIR;
import itransport.structincident;
import itransport.tim.common.TiHubCommon;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.misc.IncidentObject;
import itransport.tim.misc.TiHubCanning;
import itransport.tim.utils.TiHubConstant;

public class TiHubSendJuncIncidentThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubSendJuncIncidentThread.class);
	
	/** default constructor */
	public TiHubSendJuncIncidentThread() {
	}

	/** starts this thread */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main proces of the thread */
	public void run() {
		Vector incObjList = new Vector();
		ArrayList structList = new ArrayList();
		while (true) {

			try {
				// Prevent 100% CPU usage
				Thread.sleep(50);
			} catch (Exception ex) {

			}
			
			synchronized (TiHubCommon.getSendIncidentJctList()) {
				incObjList.addAll(TiHubCommon.getSendIncidentJctList());
				TiHubCommon.getSendIncidentJctList().clear();
			}

			try {
				String msg = null;
				// send incident to SIM
				TiHubSendIncidentObject incObj = null;

				for (int i = 0; i < incObjList.size(); i++) {
					structList.add(((TiHubSendIncidentObject) incObjList.get(i))._inc);
				}

				for (int i = 0; i < incObjList.size(); i++) {
					incObj = (TiHubSendIncidentObject) incObjList.get(i);
					if (!incObj._inc.simulate_flag && (incObj._inc.veri_state != 0)
							&& TiHubCommon.isSendSimulationFlag()) { // not simulated
						// put to SIM buffer
						TiHubCommon.getSIMObjectList().put(incObj);
					}

					// added by Wang Dongyun on 20090527 for MJR #134, put the dispatch incident to the list
					msg = TiHubCanning.canMsg((structPartialIR[]) structList.toArray(new structPartialIR[0])); // can
					// message

					if (!incObj._inc.simulate_flag && (msg != null)
							&& ((incObj._inc.dispatch_vrs_time > 0) || (incObj._inc.dispatch_ltm_time > 0))) {
						final structDisseIncident diss_dispatch_ir = new structDisseIncident(incObj._inc.id,
								incObj._inc.zone_id, incObj._inc.type, incObj._inc.sdt_date, incObj._inc.edt_date,
								incObj._inc.dir, incObj._inc.road_name, incObj._inc.up_point, incObj._inc.dn_point,
								incObj._inc.up_link_id, incObj._inc.dn_link_id, incObj._inc.start_x_coor,
								incObj._inc.start_y_coor, incObj._inc.end_x_coor, incObj._inc.end_y_coor,
								incObj._inc.up_node_id, incObj._inc.dn_node_id, incObj._inc.up_node_desc,
								incObj._inc.dn_node_desc, incObj._inc.dist_to_upnode, incObj._inc.loc_type,
								incObj._inc.loc_code, incObj._inc.loc_detail, incObj._inc.lane_blockage,
								incObj._inc.source, incObj._inc.congt_status, incObj._inc.congt_sdt_date,
								incObj._inc.congt_end_date, incObj._inc.q_end_point, incObj._inc.q_end_x_coor,
								incObj._inc.q_end_y_coor, incObj._inc.time_of_removal, incObj._inc.type_detail,
								incObj._inc.fatal_no, incObj._inc.serious_no, incObj._inc.slight_no,
								incObj._inc.comments, incObj._inc.veri_state, incObj._inc.dispatch_vrs_time,
								incObj._inc.dispatch_ltm_time, incObj._inc.display_link_id, incObj._inc.nb_of_veh,
								incObj._inc.important, incObj._inc.up_site_id, incObj._inc.dn_site_id, incObj._inc.cause,
								incObj._inc.dist_to_link_upnode, incObj._inc.congEndLocation,
								incObj._inc.other_source, incObj._inc.cam_id, incObj._inc.max_q_length,
								incObj._inc.tunnel_x, incObj._inc.tunnel_y, incObj._inc.fax_comments);
						// only put the main IR
						if (incObj._inc.loc_type == 3 && incObj._inc.loc_code == 3) {
							TiHubCommon.getDissDispatchIncidentList().put(new IncidentObject(diss_dispatch_ir, msg));
						}
					}
					//

					// added by Wang Dongyun on 20081015 for filtering IR blocked for sending to Dissem & Interactive
					// map
					if (isBlocked(incObj._inc.type)) {
						continue;
					}
					// end added

					if (!incObj._inc.simulate_flag) { // not simulated
						// msg = TiHubCanning.canMsg(incObj._inc); //can message
						// //add to dissemination server incident list
						if ((msg != null) && TiHubCommon.isSendDisseminationFlag() && TiHubCommon.isSendDissIR()
								&& (incObj._inc.veri_state != 0)) {
							if (!(incObj._inc.road_name.equalsIgnoreCase("KPE") || incObj._inc.road_name.equalsIgnoreCase("MCE"))
									|| ((incObj._inc.road_name.equalsIgnoreCase("KPE") || incObj._inc.road_name.equalsIgnoreCase("MCE"))
											&& TiHubConstant.getKPEIRVMSDisplay())) {
								final structDisseIncident diss_ir = new structDisseIncident(incObj._inc.id,
										incObj._inc.zone_id, incObj._inc.type, incObj._inc.sdt_date,
										incObj._inc.edt_date, incObj._inc.dir, incObj._inc.road_name,
										incObj._inc.up_point, incObj._inc.dn_point, incObj._inc.up_link_id,
										incObj._inc.dn_link_id, incObj._inc.start_x_coor, incObj._inc.start_y_coor,
										incObj._inc.end_x_coor, incObj._inc.end_y_coor, incObj._inc.up_node_id,
										incObj._inc.dn_node_id, incObj._inc.up_node_desc, incObj._inc.dn_node_desc,
										incObj._inc.dist_to_upnode, incObj._inc.loc_type,
										incObj._inc.loc_code,
										incObj._inc.loc_detail,
										incObj._inc.lane_blockage,
										incObj._inc.source,
										incObj._inc.congt_status,
										incObj._inc.congt_sdt_date,
										incObj._inc.congt_end_date,
										incObj._inc.q_end_point,
										incObj._inc.q_end_x_coor,
										incObj._inc.q_end_y_coor,
										incObj._inc.time_of_removal,
										incObj._inc.type_detail,
										incObj._inc.fatal_no,
										// incObj._inc.serious_no, incObj._inc.slight_no);
										// incObj._inc.serious_no, incObj._inc.slight_no,incObj._inc.comments); //for
										// mediacorp
										incObj._inc.serious_no, incObj._inc.slight_no, incObj._inc.comments,
										incObj._inc.veri_state, incObj._inc.dispatch_vrs_time,
										incObj._inc.dispatch_ltm_time, incObj._inc.display_link_id,
										incObj._inc.nb_of_veh, incObj._inc.important,
										incObj._inc.up_site_id, incObj._inc.dn_site_id, incObj._inc.cause,
										incObj._inc.dist_to_link_upnode, incObj._inc.congEndLocation,
										incObj._inc.other_source, incObj._inc.cam_id, incObj._inc.max_q_length,
										incObj._inc.tunnel_x, incObj._inc.tunnel_y, incObj._inc.fax_comments); // amended
								// on
								// 20090506
								// for LTA MJR #134

								// ST october 2010: add the incident to the dissem list if all flags ok
								if (TiHubCommonCorba.sendToDissem(diss_ir)) {
									// only put the main IR
									if (incObj._inc.loc_type == 3 && incObj._inc.loc_code == 3) {
										TiHubCurrTrafficInfo._Diss_IncidentList.put("" + incObj._inc.id,
												new IncidentObject(diss_ir, msg));
									}
								}

							}
							// log.info("IR ID: "+incObj._inc.id+" will be send to Dissemination server");
						}
						if ((msg != null) && TiHubCommon.isSendWebFlag() && TiHubCommon.isSendDissIR()
								&& (incObj._inc.veri_state != 0)) // amended on 20090506 for only not notified IR will
						// sent
						// to
						// WEB, MJR #134
						{// add to web server incident list
							if (!(incObj._inc.road_name.equalsIgnoreCase("KPE") || incObj._inc.road_name.equalsIgnoreCase("MCE"))
									|| ((incObj._inc.road_name.equalsIgnoreCase("KPE") || incObj._inc.road_name.equalsIgnoreCase("MCE"))
											&& TiHubConstant.getKPEIRVMSDisplay())) {
								final structincident incident = new structincident();
								incident.num = "EM" + incObj._inc.id;
								incident.typ = "" + incObj._inc.type;
								incident.sdt_date = getDate(incObj._inc.sdt_date);
								incident.sdt_time = getTime(incObj._inc.sdt_date);
								if (!incObj._inc.congt_status) { // no congestion casused
									incident.edt_date = getDate(incObj._inc.edt_date);
									incident.edt_time = getTime(incObj._inc.edt_date);
								} else { // caused congestion
									if ((incObj._inc.edt_date == 0) && (incObj._inc.congt_end_date == 0)) { // incident
										// and
										// congestion are
										// not over
										incident.edt_date = 0;
										incident.edt_time = 0;
									} else if ((incObj._inc.edt_date == 0) && (incObj._inc.congt_end_date != 0)) { // incident
										// not over
										// but
										// congestion
										// over
										incident.edt_date = 0;
										incident.edt_time = 0;
									} else if ((incObj._inc.edt_date != 0) && (incObj._inc.congt_end_date == 0)) { // incident
										// over but
										// congestion
										// not over
										incident.edt_date = 0;
										incident.edt_time = 0;
									} else { // both incident and congestion are over, use the latest one
										if (incObj._inc.edt_date >= incObj._inc.congt_end_date) {
											incident.edt_date = getDate(incObj._inc.edt_date);
											incident.edt_time = getTime(incObj._inc.edt_date);
										} else {
											incident.edt_date = getDate(incObj._inc.congt_end_date);
											incident.edt_time = getTime(incObj._inc.congt_end_date);
										}
									}
								}
								incident.ori = "" + incObj._inc.source;
								incident.ver = "" + incObj._inc.veri_state;
								incident.road_name = incObj._inc.road_name;
								incident.upid1 = incObj._inc.up_link_id;
								incident.dnid1 = incObj._inc.dn_link_id;
								incident.upid2 = 0;
								incident.dnid2 = 0;
								incident.ptz = "";
								incident.ptzpos = "";
								incident.ld1 = incObj._inc.lane_blockage;
								incident.ld2 = "";
								incident.comm = "";
								incident.cnum = 0;
								incident.others = "";
								// only put the main IR
								if (incObj._inc.loc_type == 3 && incObj._inc.loc_code == 3) {
									TiHubCurrTrafficInfo._Web_IncidentList.put("" + incObj._inc.id, new IncidentObject(
											incident, msg));
								}

							}
						}
					}
				}
			} catch (final Exception e) {

				log.error(e);

			} finally {

				incObjList.clear();
				structList.clear();
			}
		}
	}

	/** convert time to integer format "YYYYMMDD" */
	private int getDate(final long time) {
		if (time == 0) {
			return 0;
		}
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date(time));
		final int year = cal.get(Calendar.YEAR);
		String str = "" + year;
		final int month = cal.get(Calendar.MONTH) + 1;
		if (month < 10) {
			str += "0" + month;
		} else {
			str += month;
		}
		final int day = cal.get(Calendar.DAY_OF_MONTH);
		if (day < 10) {
			str += "0" + day;
		} else {
			str += day;
		}
		final int ymd = Integer.parseInt(str);
		cal = null;
		str = null;
		return ymd;
	}

	/** convert time to integer format "HMM" */
	private int getTime(final long time) {
		if (time == 0) {
			return 0;
		}
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date(time));

		final int hr = cal.get(Calendar.HOUR_OF_DAY);
		String str = "" + hr;
		final int min = cal.get(Calendar.MINUTE);
		if (min < 10) {
			str += "0" + min;
		} else {
			str += min;
		}
		final int hms = Integer.parseInt(str);
		cal = null;
		str = null;
		return hms;
	}

	// added by Wang Dongyun on 20081015 for filtering IR blocked for sending to Dissem & Interactive map
	private boolean isBlocked(final byte irType) {
		boolean flag = false;
		String temp = null, sType = null, irBlockage = null;
		;

		sType = "" + irType;
		// log.info("input IR type:"+irType);
		irBlockage = TiHubConstant.getIRBlockage();
		// log.info("IR blocakge:"+irBlockage);
		if (irBlockage.indexOf("_") == -1) // not contail "_"
		{
			if (sType.equalsIgnoreCase(irBlockage)) {
				flag = true;
			}
		} else // contain "_"
		{
			final StringTokenizer st = new StringTokenizer(TiHubConstant.getIRBlockage(), "_");
			while (st.hasMoreTokens()) {
				temp = st.nextToken();
				if (sType.equalsIgnoreCase(temp)) {
					flag = true;
					break;
				}
			}
		}
		log.info("IR block status:" + flag);

		return flag;
	}
	// end added
}