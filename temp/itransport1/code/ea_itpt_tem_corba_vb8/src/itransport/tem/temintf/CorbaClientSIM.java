package itransport.tem.temintf;

import java.util.Date;
import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

import itransport.structIPCmd;
import itransport.structSIMIR;
import itransport.sim.structSIMIRIP;
import itransport.sim.corba.TEM_SIM;
import itransport.sim.corba.TEM_SIMHelper;
import itransport.tem.utils.TEMPpty;

public class CorbaClientSIM {

	private static final Log LOG = LogFactory.getLog(CorbaClientSIM.class);
	private static TEMPpty ppty;
	private static TEM_SIM sim_obj = null;
	private static boolean _ready;

	public CorbaClientSIM() {
		LOG.debug("Instantiate CorbaClientSIM()....");
		try {
			init();
		} catch (Exception e) {
			LOG.error("Error in obtaining SIM corba object:" + e.getMessage(), e);
		}
	}

	private void CorbaClientSIM() {
	}

	public static void main(String args[]) {
		String property_filename[] = new String[args.length];
		property_filename = args;
		ppty = new TEMPpty(property_filename);
	}

	public static boolean isReady() {
		return _ready;
	}

	public static boolean init() throws Exception {
		String name = String.valueOf(new StringBuffer(TEMPpty.isNameLvl1).append(TEMPpty.isNameLvl2).append(
				TEMPpty.isNameLvl3));
		try {
			LOG.debug("Initialising ORB...");
			String ORBInitRef = "NameService=corbaloc:iiop:";
			ORBInitRef = ORBInitRef
					+ String.valueOf(new StringBuffer(TEMPpty.nameServerAddress).append(":").append(
							TEMPpty.nameServerPort).append("/").append(TEMPpty.nameService));
			Properties orbPpty = new Properties();
			orbPpty.put("ORBInitRef", ORBInitRef);
			ORB orb = ORB.init(((String[]) (null)), orbPpty);
			LOG.debug("Registering with Naming Service...");
			org.omg.CORBA.Object obj = orb.resolve_initial_references(TEMPpty.nameService);
			NamingContextExt context = NamingContextExtHelper.narrow(obj);
			LOG.debug("Resolving Name:" + name);
			obj = context.resolve_str(name);
			LOG.debug("Object Resolved");
			sim_obj = TEM_SIMHelper.narrow(obj);
			_ready = true;
			LOG.debug("Successful in obtaining SIM Corba object.TEM ready to send data to SIM.");
		} catch (Exception e) {
			LOG.debug("Error in obtaining SIM corba object:" + e.getMessage(), e);
			throw e;
		}
		return _ready;
	}

	public static boolean sendSIMRequest(int req_id, String req_type, long start_time, int duration, int Range_length,
			String linkidlist, String irlengthlist, String disttoupnodelist, String zoneIDList, structSIMIR inc,
			structIPCmd tem_ip[]) {
		boolean isOK;
		try {

			if (!_ready) {
				LOG.debug("CorbaClientSIM not Ready");
				throw new Exception("CorbaClientSIM not Ready");
			}
			isOK = sim_obj.IS_SIMRequest(req_id, req_type, start_time, duration, Range_length, linkidlist,
					irlengthlist, disttoupnodelist, zoneIDList, inc, tem_ip);
			LOG.debug(" Type=" + req_type);
			LOG.debug(" Time=" + (new Date(start_time)).toString());
			LOG.debug(new StringBuffer(" Range=").append(Range_length).append(" m"));
			LOG.debug(new StringBuffer(" Duration=").append(duration).append(" min"));
			LOG.debug(" LinkIDList=" + linkidlist);
			LOG.debug(" IRLengthList=" + irlengthlist);
			LOG.debug(" DistToUpnodeList=" + disttoupnodelist);
			LOG.debug(" ZoneID=" + zoneIDList);
			String str = " IRID=" + inc.id;
			str = str + "Type=" + inc.type;
			str = str + "StartDate=" + (new Date(inc.sdt_date)).toString();
			str = str + "EndDate=" + (new Date(inc.edt_date)).toString();
			str = str + "UpPt=" + inc.up_point;
			str = str + "DnPt=" + inc.dn_point;
			LOG.debug(str);
			str = "  UpLink=" + inc.up_link_id;
			str = str + "DnLink=" + inc.dn_link_id;
			str = str + "UpNode=" + inc.up_node_id;
			str = str + "DnNode=" + inc.dn_node_id;
			str = str + "LocType=" + inc.loc_type;
			str = str + "LocCode=" + inc.loc_code;
			LOG.debug(str);
			str = "  Rd=" + inc.road_name;
			str = str + "Veri=" + inc.veri_state;
			str = str + "Lane=" + inc.lane_blockage;
			str = str + "DistToUpnode=" + inc.dist_to_link_upnode;
			LOG.debug(str);
			str = "  Congt=" + inc.congt_status;
			str = str + "CongtStart=" + (new Date(inc.congt_sdt_date)).toString();
			str = str + "CongtEnd=" + (new Date(inc.congt_edt_date)).toString();
			str = str + "QEnd=" + inc.q_end_point;
			LOG.debug(str);
			str = "  TimeRemove=" + (new Date(inc.time_of_removal)).toString();
			str = str + "TypeDetail=" + inc.type_detail;
			str = str + "Visi=" + inc.visibility;
			str = str + "Dir=" + inc.dir;
			str = str + "LocDet=" + inc.loc_detail;
			str = str + "Cause=" + inc.cause;
			LOG.debug(str);
			for (int i = 0; i < tem_ip.length; i++) {
				structIPCmd ipcmd = tem_ip[i];
				str = " IPCmdID=" + ipcmd.cmd_id;
				str = str + "Sys=" + ipcmd.sys_id;
				str = str + "EqtType=" + ipcmd.eqt_ctrl_type;
				str = str + "EqtID=" + ipcmd.eqt_site_id;
				str = str + "Cmd=" + ipcmd.cmd_parameter_list;
				str = str + "OpeStatus=" + ipcmd.eqt_ope_status;
				str = str + " TagStatus=" + ipcmd.eqt_tagging_status;
				str = str + "CmdStatus=" + ipcmd.cmd_status;
				str = str + "Ack=" + ipcmd.ack;
				LOG.debug(str);
			}

			LOG.debug("************ end sendSIMRequest() ************");
		} catch (Exception e) {
			isOK = false;
			LOG.debug("Error in sending requests to SIM. SIM may be down, Max retries=" + TEMPpty.corbaRetryTimes, e);
			int ctrTries = 1;
			do {
				if (ctrTries > TEMPpty.corbaRetryTimes)
					break;
				try {
					LOG.debug("Retrying to get DEM Corba Server Object, Num of tries=" + ctrTries);
					init();
					isOK = sim_obj.IS_SIMRequest(req_id, req_type, start_time, duration, Range_length, linkidlist,
							irlengthlist, disttoupnodelist, zoneIDList, inc, tem_ip);
					LOG.debug(" Type=" + req_type);
					LOG.debug(" Time=" + new Date(start_time).toString());
					LOG.debug(new StringBuffer(" Range=").append(Range_length).append(" m"));
					LOG.debug(new StringBuffer(" Duration=").append(duration).append(" min"));
					LOG.debug(" LinkIDList=" + linkidlist);
					LOG.debug(" IRLengthList=" + irlengthlist);
					LOG.debug(" DistToUpnodeList=" + disttoupnodelist);
					LOG.debug(" ZoneID=" + zoneIDList);
					String str = " IRID=" + inc.id;
					str = str + " Type=" + inc.type;
					str = str + "StartDate=" + (new Date(inc.sdt_date)).toString();
					str = str + "EndDate=" + (new Date(inc.edt_date)).toString();
					str = str + "UpPt=" + inc.up_point;
					str = str + "DnPt=" + inc.dn_point;
					LOG.debug(str);
					str = "  UpLink=" + inc.up_link_id;
					str = str + "DnLink=" + inc.dn_link_id;
					str = str + "UpNode=" + inc.up_node_id;
					str = str + "DnNode=" + inc.dn_node_id;
					str = str + "LocType=" + inc.loc_type;
					str = str + "LocCode=" + inc.loc_code;
					LOG.debug(str);
					str = "  Rd=" + inc.road_name;
					str = str + "Veri=" + inc.veri_state;
					str = str + "Lane=" + inc.lane_blockage;
					str = str + "DistToUpnode=" + inc.dist_to_link_upnode;
					LOG.debug(str);
					str = "  Congt=" + inc.congt_status;
					str = str + "CongtStart=" + (new Date(inc.congt_sdt_date)).toString();
					str = str + "CongtEnd=" + (new Date(inc.congt_edt_date)).toString();
					str = str + "QEnd=" + inc.q_end_point;
					LOG.debug(str);
					str = "  TimeRemove=" + (new Date(inc.time_of_removal));
					str = str + "TypeDetail=" + inc.type_detail;
					str = str + "Visi=" + inc.visibility;
					str = str + "Dir=" + inc.dir;
					str = str + "LocDet=" + inc.loc_detail;
					str = str + "Cause=" + inc.cause;
					LOG.debug(str);
					for (int i = 0; i < tem_ip.length; i++) {
						structIPCmd ipcmd = tem_ip[i];
						str = " IPCmdID=" + ipcmd.cmd_id;
						str = str + "Sys=" + ipcmd.sys_id;
						str = str + "EqtType=" + ipcmd.eqt_ctrl_type;
						str = str + "EqtID=" + ipcmd.eqt_site_id;
						str = str + "Cmd=" + ipcmd.cmd_parameter_list;
						str = str + "OpeStatus=" + ipcmd.eqt_ope_status;
						str = str + "TagStatus=" + ipcmd.eqt_tagging_status;
						str = str + " CmdStatus=" + ipcmd.cmd_status;
						str = str + "Ack=" + ipcmd.ack;
						LOG.debug(str);
					}

					LOG.debug("************ end sendSIMRequest() ************");
					break;
				} catch (Exception retryex) {
					LOG.error("Error in sendSIMRequest:" + retryex.getMessage(), retryex);
					ctrTries++;
					try {
						Thread.sleep(TEMPpty.corbaRetryCycle);
					} catch (Exception timeout) {
						LOG.error("timeout in sendSIMRequest:" + timeout.getMessage(), timeout);
					}
				}
			} while (true);
		}
		return isOK;
	}

	public static boolean sendMSIMRequest(int req_id, String req_type, long start_time, int duration, int Range_length,
			String linkidlist, String irlengthlist, String disttoupnodelist, structSIMIR inc_list[],
			structSIMIRIP tem_ip_list[]) {
		boolean isOK;
		try {
			if (!_ready) {
				LOG.debug("CorbaClientSIM not Ready");
				throw new Exception("CorbaClientSIM not Ready");
			}
			LOG.debug(new StringBuffer("**** sendMSIMRequest(): ReqID=").append(req_id).append(" ****"));
			LOG.debug(" Type=" + req_type);
			LOG.debug(" Time=" + (new Date(start_time)).toString());
			LOG.debug(new StringBuffer(" Range=").append(Range_length).append(" m"));
			LOG.debug(new StringBuffer(" Duration=").append(duration).append(" min"));
			LOG.debug(" LinkIDList=" + linkidlist);
			LOG.debug(" IRLengthList=" + irlengthlist);
			LOG.debug(" DistToUpnodeList=" + disttoupnodelist);
			LOG.debug(" Num Of IR=" + inc_list.length);
			LOG.debug(" Num Of IP=" + tem_ip_list.length);
			for (int i = 0; i < inc_list.length; i++) {
				structSIMIR inc = inc_list[i];
				String str = "IRID=" + inc.id;
				str = str + "Type=" + inc.type;
				str = str + "StartDate=" + (new Date(inc.sdt_date).toString());
				str = str + "EndDate=" + (new Date(inc.edt_date).toString());
				str = str + "UpPt=" + inc.up_point;
				str = str + "DnPt=" + inc.dn_point;
				LOG.debug(str);
				str = " UpLink=" + inc.up_link_id;
				str = str + "DnLink=" + inc.dn_link_id;
				str = str + "UpNode=" + inc.up_node_id;
				str = str + "DnNode=" + inc.dn_node_id;
				str = str + "LocType=" + inc.loc_type;
				str = str + "LocCode=" + inc.loc_code;
				LOG.debug(str);
				str = " Rd=" + inc.road_name;
				str = str + "Veri=" + inc.veri_state;
				str = str + "Lane=" + inc.lane_blockage;
				str = str + "DistToUpnode=" + inc.dist_to_link_upnode;
				LOG.debug(str);
				str = " Congt=" + inc.congt_status;
				str = str + "CongtStart=" + (new Date(inc.congt_sdt_date)).toString();
				str = str + "CongtEnd=" + String.valueOf(new Date(inc.congt_edt_date));
				str = str + "QEnd=" + inc.q_end_point;
				LOG.debug(str);
				str = " TimeRemove=" + String.valueOf(new Date(inc.time_of_removal));
				str = str + "TypeDetail=" + inc.type_detail;
				str = str + "Visi=" + inc.visibility;
				str = str + "Dir=" + inc.dir;
				str = str + "LocDet=" + inc.loc_detail;
				str = str + "Cause=" + inc.cause;
				LOG.debug(str);
			}

			for (int j = 0; j < tem_ip_list.length; j++) {
				structSIMIRIP ip = tem_ip_list[j];
				String str = " IRID=" + ip.ir_id;
				str = str + "IPID=" + j;
				LOG.debug(str);
				structIPCmd tem_ip[] = ip.tem_ip;
				for (int i = 0; i < tem_ip.length; i++) {
					structIPCmd ipcmd = tem_ip[i];
					str = "   IPCmdID=" + ipcmd.cmd_id;
					str = str + "  Sys=" + ipcmd.sys_id;
					str = str + "  EqtType=" + ipcmd.eqt_ctrl_type;
					str = str + "  EqtID=" + ipcmd.eqt_site_id;
					str = str + "   Cmd=" + ipcmd.cmd_parameter_list;
					str = str + "  OpeStatus=" + ipcmd.eqt_ope_status;
					str = str + "  TagStatus=" + ipcmd.eqt_tagging_status;
					str = str + "  CmdStatus=" + ipcmd.cmd_status;
					str = str + "  Ack=" + ipcmd.ack;
					LOG.debug(str);
				}

			}

			LOG.debug("**** end sendMSIMRequest() ****");
			isOK = sim_obj.IS_MSIMRequest(req_id, req_type, start_time, duration, Range_length, linkidlist,
					irlengthlist, disttoupnodelist, disttoupnodelist, inc_list, tem_ip_list);
		} catch (Exception e) {
			LOG.debug("Failed to send simulation request to SIM " + e.getMessage(), e);
			isOK = false;
			int ctrTries = 1;
			do {
				if (ctrTries > TEMPpty.corbaRetryTimes)
					break;
				try {
					init();
					isOK = sim_obj.IS_MSIMRequest(req_id, req_type, start_time, duration, Range_length, linkidlist,
							irlengthlist, disttoupnodelist, disttoupnodelist, inc_list, tem_ip_list);
					LOG.debug("**** end sendMSIMRequest() ****");
					break;
				} catch (Exception retryex) {
					LOG.error("Exception in sendMSIMRequest:" + retryex.getMessage(), retryex);
					ctrTries++;
					LOG.debug("Retrying to get DEM Corba Server Object, Num of tries=" + ctrTries);
					try {
						Thread.sleep(TEMPpty.corbaRetryCycle);
					} catch (Exception timeout) {
						LOG.error("timeout in sendMSIMRequest:" + timeout.getMessage(), timeout);
					}
				}
			} while (true);
		}
		return isOK;
	}

}
