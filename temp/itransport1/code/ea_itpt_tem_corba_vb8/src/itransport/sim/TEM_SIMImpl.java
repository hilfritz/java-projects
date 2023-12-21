package itransport.sim;

import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.structIPCmd;
import itransport.structSIMIR;
import itransport.sim.corba.TEM_SIMPOA;
import itransport.tem.logger.ILogger;

// Referenced classes of package itransport.sim:
//            CorbaClientTEM, structSIMIRIP

public class TEM_SIMImpl extends TEM_SIMPOA {
	private static final Log LOG = LogFactory.getLog(TEM_SIMImpl.class);

	public TEM_SIMImpl() {
	}

	public boolean IS_SIMRequest(int req_id, String req_type, long start_time, int duration, int Range_length,
			String linkid_list, String irlength_list, String disttoupnode_list, String zoneidlist, structSIMIR inc,
			structIPCmd tem_ip[]) {
		boolean result = false;
		try {
			if (req_type.equals("AEI") || req_type.equals("SIP")) {
				displaySIMRequest(req_id, req_type, start_time, duration, Range_length, linkid_list, irlength_list,
						disttoupnode_list, zoneidlist, inc, tem_ip);
				try {
					Thread.sleep(30000L);
				} catch (Exception e) {
					LOG.error("Exception caught: " + e.getMessage(), e);
				}
				sendFictitiousResponseToTEM(req_id, req_type);
				result = true;
			} else {
				log_.warn("sim", "TEM_SIMImpl", "Unknown sim request");
				result = false;
			}
		} catch (Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		return result;
	}

	public boolean IS_MSIMRequest(int req_id, String req_type, long start_time, int duration, int Range_length,
			String linkid_list, String irlength_list, String disttoupnode_list, structSIMIR inc_list[],
			structSIMIRIP tem_ip_list[]) {
		boolean result = false;
		try {
			String zoneIDList = "1,2,3,4,5";
			for (int i = 0; i < inc_list.length; i++)
				if (req_type.equals("AEI") || req_type.equals("SIP")) {
					displaySIMRequest(req_id, req_type, start_time, duration, Range_length, linkid_list, irlength_list,
							disttoupnode_list, zoneIDList, inc_list[i], tem_ip_list[i].tem_ip);
					sendFictitiousResponseToTEM(req_id, req_type);
					result = true;
				} else {
					log_.debug("sim", "TEM_SIMImpl", "unknown sim request");
					result = false;
				}

		} catch (Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		return result;
	}

	private void displaySIMRequest(int req_id, String type, long stime, int duration, int range_length,
			String linkid_list, String irlength_list, String disttoupnode_list, String zoneIDList, structSIMIR inc,
			structIPCmd tem_ip[]) {
		log_.debug("sim", "TEM_SIMImpl", "======= Request for Simulation from TEM =======");
		log_.debug("sim", "TEM_SIMImpl", "  Request id:".concat(String.valueOf(String.valueOf(req_id))));
		log_.debug("sim", "TEM_SIMImpl", "  Request type:".concat(String.valueOf(String.valueOf(type))));
		log_.debug("sim", "TEM_SIMImpl", "  Sim start time:".concat(String.valueOf(String.valueOf((new Date(stime))
				.toString()))));
		log_.debug("sim", "TEM_SIMImpl", "  Sim duration:".concat(String.valueOf(String.valueOf(duration))));
		log_.debug("sim", "TEM_SIMImpl", "  Sim range_length:".concat(String.valueOf(String.valueOf(range_length))));
		log_.debug("sim", "TEM_SIMImpl", "  LinkID List:".concat(String.valueOf(String.valueOf(linkid_list))));
		log_.debug("sim", "TEM_SIMImpl", "  IRLength List:".concat(String.valueOf(String.valueOf(irlength_list))));
		log_.debug("sim", "TEM_SIMImpl", "  DistToUpnode List:".concat(String
				.valueOf(String.valueOf(disttoupnode_list))));
		log_.debug("sim", "TEM_SIMImpl", "  ZoneID:".concat(String.valueOf(String.valueOf(zoneIDList))));
		log_.debug("sim", "TEM_SIMImpl", "  Sim IR_ID:".concat(String.valueOf(String.valueOf(inc.id))));
		for (int i = 0; i < tem_ip.length; i++) {
			log_.debug("sim", "TEM_SIMImpl", "  IP cmd_id:".concat(String.valueOf(String.valueOf(tem_ip[i].cmd_id))));
			log_.debug("sim", "TEM_SIMImpl", "  IP sys_id:".concat(String.valueOf(String.valueOf(tem_ip[i].sys_id))));
			log_.debug("sim", "TEM_SIMImpl", "  IP eqt_ctrl_type:".concat(String.valueOf(String
					.valueOf(tem_ip[i].eqt_ctrl_type))));
			log_.debug("sim", "TEM_SIMImpl", "  IP eqt_site_id:".concat(String.valueOf(String
					.valueOf(tem_ip[i].eqt_site_id))));
			log_.debug("sim", "TEM_SIMImpl", "  IP cmd_parameter_list:".concat(String.valueOf(String
					.valueOf(tem_ip[i].cmd_parameter_list))));
			log_.debug("sim", "TEM_SIMImpl", "  IP ack:".concat(String.valueOf(String.valueOf(tem_ip[i].ack))));
		}

		log_.debug("sim", "TEM_SIMImpl", "======= End Request for Simulation from TEM =======");
	}

	private void sendFictitiousResponseToTEM(int req_id, String reqType) {
		try {
			log_.debug("sim", "TEM_SIMImpl", "======= Send Fictitious Sim Results to TEM =======");
			CorbaClientTEM corba_tem = new CorbaClientTEM();
			if (reqType.equals("AEI")) {
				float aveSpd = 11.2F;
				int aveDelay = 3;
				int aveDensity = 44;
				String name[] = { "ADAM ROAD", "ALEXANDRA ROAD" };
				float q[] = { 3.2F, 2.1F };
				corba_tem.sendEventImpact(req_id, System.currentTimeMillis(), aveSpd, aveDelay, aveDensity, name, q);
			} else if (reqType.equals("SIP")) {
				float aveSpd = 11.2F;
				int aveDelay = 33;
				int aveDensity = 44;
				int timeToRestoreLOS = 55;
				String name[] = { "ADAM ROAD", "ALEXANDRA ROAD" };
				corba_tem.sendIPMOE(req_id, System.currentTimeMillis(), aveSpd, aveDelay, aveDensity, timeToRestoreLOS,
						name);
			} else {
				log_.error("sim", "TEM_SIMImpl", "Unknown Request Type");
			}
			log_.debug("sim", "TEM_SIMImpl", "======= End Sending Fictitious Sim Results to TEM =======");
		} catch (Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}

	public static void main(String args1[]) {
	}

	private static final ILogger log_ = ILogger.getLogger();
	private static final String pkg_ = "sim";
	private static final String class_ = "TEM_SIMImpl";

	public boolean IS_MSIMRequest(int reqId, String reqType, long startTime, int duration, int Range_length,
			String linkidList, String irlengthList, String disttoupnodeList, String zoneidList, structSIMIR[] incList,
			structSIMIRIP[] temIpList) {
		// TODO Auto-generated method stub
		return false;
	}

	public boolean IS_IP(int irId, int ipId, long genDate, structIPCmd[] cmdList, int glideRelatedIPFlag) {
		// TODO Auto-generated method stub
		return false;
	}

}
