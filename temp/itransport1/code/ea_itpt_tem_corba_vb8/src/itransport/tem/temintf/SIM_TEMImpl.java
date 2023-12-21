package itransport.tem.temintf;

import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.structTEMIR;
import itransport.tem.common.TEMEvent;
import itransport.tem.ime.TEMEngine;
import itransport.tem.ime.TEMException;
import itransport.tem.logger.ILogger;
import itransport.tem.temintf.corba.SIM_TEMPOA;
import itransport.tem.utils.TEMPpty;

public class SIM_TEMImpl extends SIM_TEMPOA {
	private static final Log LOG = LogFactory.getLog(SIM_TEMImpl.class);
	private static final ILogger log = ILogger.getLogger();
	private static final String pkg_ = "temintf";
	private static final String class_ = "SIM_TEMImpl";

	public SIM_TEMImpl() {
	}

	public boolean SI_EventImpact(int sim_id, long sim_end_time, float ave_speed, int ave_delay, int ave_density,
			String Road_Name[], float Q_Length[]) {
		log.debug("temintf", "SIM_TEMImpl", String.valueOf(String.valueOf((new StringBuffer(
				"============ SI_EventImpact(): ReqID=")).append(sim_id).append(" ============"))));
		log.test("temintf", "SIM_TEMImpl", "  EndTime=".concat(String.valueOf(String.valueOf((new Date(sim_end_time))
				.toString()))));
		log.test("temintf", "SIM_TEMImpl", "  Speed=".concat(String.valueOf(String.valueOf(ave_speed))));
		log.test("temintf", "SIM_TEMImpl", "  Delay=".concat(String.valueOf(String.valueOf(ave_delay))));
		log.test("temintf", "SIM_TEMImpl", "  Density=".concat(String.valueOf(String.valueOf(ave_density))));
		log.test("temintf", "SIM_TEMImpl", "  Num of Affected Rds=".concat(String.valueOf(String
				.valueOf(Road_Name.length))));
		for (int i = 0; i < Road_Name.length; i++)
			log.test("temintf", "SIM_TEMImpl", "  Rd=".concat(String.valueOf(String.valueOf(Road_Name[i]))));

		try {
			SIMEventImpact imp = new SIMEventImpact(sim_end_time, ave_speed, ave_delay, ave_density, Road_Name,
					Q_Length);
			SIMHandler.updateEventImpactBuffer(sim_id, imp);
			log.debug("temintf", "SIM_TEMImpl", "============ end SI_EventImpact(): ============");
			boolean flag = true;
			return flag;
		} catch (Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			log.error("temintf", "SIM_TEMImpl", "SI_EventImpact(): ".concat(String.valueOf(String.valueOf(e
					.getMessage()))));
			boolean flag1 = false;
			return flag1;
		}
	}

	public boolean SI_ActionPlanMOE(int sim_id, long sim_end_time, float ave_speed, int ave_delay, int ave_density,
			int time_restore_los, String Road_Name[]) {
		boolean _result = false;
		log.debug("temintf", "SIM_TEMImpl", String.valueOf(String.valueOf((new StringBuffer(
				"============ SI_ActionPlanMOE(): ReqID=")).append(sim_id).append(" ============"))));
		log.test("temintf", "SIM_TEMImpl", "  EndTime=".concat(String.valueOf(String.valueOf((new Date(sim_end_time))
				.toString()))));
		log.test("temintf", "SIM_TEMImpl", "  Speed=".concat(String.valueOf(String.valueOf(ave_speed))));
		log.test("temintf", "SIM_TEMImpl", "  Delay=".concat(String.valueOf(String.valueOf(ave_delay))));
		log.test("temintf", "SIM_TEMImpl", "  Density=".concat(String.valueOf(String.valueOf(ave_density))));
		log.test("temintf", "SIM_TEMImpl", "  Num of Affected Rds=".concat(String.valueOf(String
				.valueOf(Road_Name.length))));
		for (int i = 0; i < Road_Name.length; i++)
			log.test("temintf", "SIM_TEMImpl", "  Rd=".concat(String.valueOf(String.valueOf(Road_Name[i]))));

		try {
			SIMIPMOE moe = new SIMIPMOE(sim_end_time, ave_speed, ave_delay, ave_density, time_restore_los, Road_Name);
			SIMHandler.updateIPMOEBuffer(sim_id, moe);
			log.debug("temintf", "SIM_TEMImpl", "============ end SI_ActionPlanMOE(): ============");
			_result = true;
		} catch (Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
			log.error("temintf", "SIM_TEMImpl", "SI_EventImpact(): ".concat(String.valueOf(String.valueOf(e
					.getMessage()))));
		}
		return _result;
	}

	public boolean SI_IP_request(structTEMIR inc) {
		try {
			LOG.debug("Start SI_IP_request");
			TEMEvent temEvent = constructEvent(inc);

			if (temEvent != null) {
				String irId = String.valueOf(temEvent.getIrId());
				synchronized (TEMEngine.getSimGuiIRTable()) {
					TEMEngine.getSimGuiIRTable().put(irId, temEvent);
					LOG.debug(new StringBuffer("Add TEMEvent with IRID=[").append(irId).append(
							"] to liveIRTable. Size=").append(TEMEngine.getSimGuiIRTable().size()));
				}
				TEMEngine.addNewIRToQAndTable(temEvent);
			}
		} catch (Exception e) {
			LOG.error("DI_IR_New(): inc=" + inc.id + " " + e.getMessage(), e);
			return false;
		}
		LOG.debug(new StringBuffer("== End of SI_IP_request IR=").append(inc.id).append(" == "));
		return true;
	}

	private TEMEvent constructEvent(structTEMIR inc) {
		TEMEvent temevent = null;
		try {
			temevent = new TEMEvent();
			temevent.setIRID(inc.id);
			temevent.setType(inc.type);
			temevent.setStartTime(inc.sdt_date);
			temevent.setEndTime(inc.edt_date);
			temevent.setDir(inc.dir);
			temevent.setRoadName(inc.road_name);
			if (inc.up_point <= -99F) {
				temevent.setUpPointKm(TEMPpty.notAppKm);
			} else {
				temevent.setUpPointKm(inc.up_point);
			}
			if (inc.dn_point <= -99F) {
				temevent.setDnPointKm(TEMPpty.notAppKm);

			} else {
				temevent.setDnPointKm(inc.dn_point);
			}

			if (inc.up_node_id <= 0) {
				temevent.setUpNodeID(TEMPpty.notAppNodeId);
			} else {
				temevent.setUpNodeID(inc.up_node_id);
			}

			if (inc.up_site_id <= 0) {
				temevent.setUpSiteID(TEMPpty.notAppSiteId);
			} else {
				temevent.setUpSiteID(inc.up_site_id);
			}

			if (inc.dn_node_id <= 0) {
				temevent.setDnNodeID(TEMPpty.notAppNodeId);
			} else {
				temevent.setDnNodeID(inc.dn_node_id);
			}

			if (inc.dn_site_id <= 0) {
				temevent.setDnSiteID(TEMPpty.notAppSiteId);
			} else {
				temevent.setDnSiteID(inc.dn_site_id);
			}

			temevent.setLocType(inc.loc_type);
			temevent.setLocCode(inc.loc_code);
			temevent.setLocDetail(inc.loc_detail);
			temevent.setVerifyState(inc.veri_state);
			temevent.setLaneBlockage(inc.lane_blockage);
			if (inc.congt_status) {
				temevent.setCongtStatus(1);
				temevent.setEwayCongtEndPointKm(inc.q_end_point);
			} else {
				temevent.setCongtStatus(0);
				temevent.setEwayCongtEndPointKm(TEMPpty.notAppKm);
			}
			temevent.setCongtStartTime(inc.congt_sdt_date);
			temevent.setCongtEndTime(inc.congt_edt_date);
			temevent.setWreckageRemovalTime(inc.time_of_removal);
			if (inc.cause <= 0) {
				temevent.setLinkIRID(TEMPpty.notAppIrId);
			} else {
				temevent.setLinkIRID(inc.cause);
			}
			temevent.setTypeDetail(inc.type_detail);

			// ST 07/07/2010: map the display link, the nb of veh and the important flag
			temevent.setDisplayLinkIrId(inc.display_link_id);
			temevent.setNbOfVehicle(inc.nb_of_veh);
			temevent.setImportantFlag(inc.important);

		} catch (TEMException ex) {
			LOG.error("constructEvent(): " + ex.getMessage(), ex);
			return null;
		}
		return temevent;
	}

}
