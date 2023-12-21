package itransport.oim.oie.corba.client;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;

import itransport.FgVmsBitmap;
import itransport.RegionSADSStruct;
import itransport.Tech_Alarm_GLIDE;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.util.sys.System_ID;
import itransport.tim.dem.corba.OIE_DEM;
import itransport.tim.dem.corba.OIE_DEMHelper;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Wrapper class of oie_dem interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */

public class CorbaClientDEM {
	private static OIE_DEM _intf = null;
	private static boolean _ready = false;
	private static boolean _restartByUpdateIR = false;
	private static Logger log = Logger.getLogger(CorbaClientDEM.class);

	public static boolean isReady() {
		return _ready;
	}
	
	public static boolean isRestartByUpdateIr() {
		return _restartByUpdateIR;
	}
	
	public static void setReady(boolean ready) {
		_ready = ready;
	}

	public static boolean init() {

		String fullname = null;
		try {
			if (!_ready) {
				fullname = Configs.getProjectContextName() + "/"
						+ Configs.getDEMContextName() + "/"
						+ Configs.getOI_DEMInterfaceName(); // interface name
				log.info("Init CorbaClientDEM, fullname=" + fullname);

				NamingContextExt context = GlobalVars.getNamingContext();
				NameComponent[] ns_fullname = context.to_name(fullname);
				org.omg.CORBA.Object obj = context.resolve(ns_fullname);

				_intf = OIE_DEMHelper.narrow(obj);
				_intf.OD_Ping();
				_ready = true; // if init success
				log.info("Init CorbaClientDEM Success:" + fullname);
				return _ready;
			} else
				return _ready;
		} catch (Exception e) {
			_ready = false;
			ErrorHandling.CorbaClientInitError(System_ID.DEM,
					"Init CorbaClientDEM Failed, Try Again");
			return _ready;
		}
	}

	// public static boolean OD_RIMS_RO_Real_Time(itransport.Ro inc_list) {
	// log.info("OD_EMAS_Traffic_Measure() Start, Data=" + list.length);
	// if (!_ready) {
	// log.warn("OD_EMAS_Traffic_Measure(), CorbaClientDEM not Ready");
	// return false;
	// }
	//
	// try {
	// boolean ret = _intf.OD_EMAS_Traffic_Measure(list);
	// log.info("OD_EMAS_Traffic_Measure() End, ret=" + ret);
	// return ret;
	// } catch (Exception e) {
	// ErrorHandling.DEMCorbaError(e);
	// _ready = false;
	// return false;
	// }
	// }

	public static boolean OD_EMAS_Traffic_Measure(
			itransport.EMASTrafficMeasure[] list) {
		log.info("OD_EMAS_Traffic_Measure() Start, list.length=" + list.length);
		if (!_ready) {
			log.warn("OD_EMAS_Traffic_Measure(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_EMAS_Traffic_Measure(list);
			log.info("OD_EMAS_Traffic_Measure() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_EMAS_VMS_Message(java.lang.String eqt_id,
			java.lang.String attr_type, java.lang.String msg) {
		// be called from RTAttribute handling
		log.info("OD_EMAS_VMS_Message() Start, eqt_id=" + eqt_id
				+ ", attr_type=" + attr_type + ", msg=" + msg);
		if (!_ready) {
			log.warn("OD_EMAS_VMS_Message(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_EMAS_VMS_Message(eqt_id, attr_type, msg);
			log.info("OD_EMAS_VMS_Message() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_JE1_Traffic_Measure(
			itransport.JE1TrafficMeasure[] je_list) {
		log.info("OD_JE1_Traffic_Measure() Start, je_list.length="
				+ je_list.length);
		if (!_ready) {
			log.warn("OD_JE1_Traffic_Measure(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_JE1_Traffic_Measure(je_list);
			log.info("OD_JE1_Traffic_Measure() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_ERP_Traffic_Measure(
			itransport.ERPTrafficMeasure[] erp_list) {
		log.info("OD_ERP_Traffic_Measure() Start, erp_list.length="
				+ erp_list.length);
		if (!_ready) {
			log.warn("OD_ERP_Traffic_Measure(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_ERP_Traffic_Measure(erp_list);
			log.info("OD_ERP_Traffic_Measure() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_TrafficScan_Traffic_Measure(
			itransport.TSTrafficMeasure[] ts_list) {
		log.info("OD_TrafficScan_TrafficMeasure() Start, ts_list.length="
				+ ts_list.length);
		if (!_ready) {
			log.warn("OD_TrafficScan_Traffic_Measure(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_TrafficScan_Traffic_Measure(ts_list);
			log.info("OD_TrafficScan_Traffic_Measure() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_GLIDE_DS(RegionSADSStruct ds_info) {
		// be called from CorbaSesrverGLIDE.GO_StrategicMonitorEvent()
		// log.info("OD_GLIDE_DS() Start, ds_info=" + ds_info.toString());
		// version 6.33
		log.info("OD_GLIDE_DS() Start. RegionName=" + ds_info.RegionName);
		if (!_ready) {
			log.warn("OD_GLIDE_DS(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_GLIDE_DS(ds_info);
			log.info("OD_GLIDE_DS() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	/**
	 * Send Link Volume and Dectector Volume within a site Yang xiaobo
	 * 01/05/2006 modified
	 * 
	 * @param time
	 * @param site_id
	 * @param stie_info
	 * @return
	 */

	public static boolean OD_GLIDE_DETECTOR_COUNT(long time, int site_id,
			itransport.SiteVolStruct[] site_info,
			itransport.DetectorCountStruct[] detector_info) {
		// be called from DetectorCountEventHandling
		log.info("OD_GLIDE_DETECTOR_COUNT() Start. time=" + time + ", site_id="
				+ site_id + ", site_info.length=" + site_info.length
				+ ", detector_info.length=" + detector_info.length);
		if (!_ready) {
			log.warn("OD_GLIDE_DETECTOR_COUNT(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_GLIDE_DETECTOR_COUNT(time, site_id,
					site_info, detector_info);
			log.info("OD_GLIDE_DETECTOR_COUNT() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_RIMS_RO(itransport.structincident[] inc_list) {
		log.info("OD_RIMS_RO() Start, inc_list.length=" + inc_list.length);
		if (!_ready) {
			log.warn("OD_RIMS_RO(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_RIMS_RO(inc_list);
			log.info("OD_RIMS_RO() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	// added by wangdy on 20040827 for LTA change request
	public static boolean OD_RIMS_RO_Planned(
			itransport.structincident[] inc_list) {
		log.info("OD_RIMS_RO_Planed() Start, inc_list.length="
				+ inc_list.length);
		if (!_ready) {
			log.warn("OD_RIMS_RO_Planed(), CorbaClientDEM not Ready");
			return false;
		}
		try {
			boolean ret = _intf.OD_RIMS_RO_Planned(inc_list);
			log.info("OD_RIMS_RO()_Planed End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	// added by wangdy on 20040827 for LTA change request
	public static boolean OD_RIMS_RW_RealTime(
			itransport.structroadworkreal[] inc_list) {
		log.info("OD_RIMS_RW_RealTime() Start, inc_list.length="
				+ inc_list.length);
		if (!_ready) {
			log.warn("OD_RIMS_RW_RealTime(), CorbaClientDEM not Ready");
			return false;
		}
		try {
			boolean ret = _intf.OD_RIMS_RW_RealTime(inc_list);
			log.info("OD_RIMS_RW_RealTime End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_Partial_IR_Update(
			itransport.structPartialIR partialIR) {
		log.info("OD_Partial_IR_Update() Start, IR_ID=" + partialIR.id
				+ ", VERI_STATE=" + partialIR.veri_state + ", VERI_STATE="
				+ (partialIR.veri_state == 4));
		int count = 0;
		int maxTry = 3;
		if (partialIR.veri_state == 4) {
			while (count < maxTry) {
				// log.warn("OD_Partial_IR_Update(), CorbaClientDEM not Ready");
				if (!_ready) {
					log.warn("OD_Partial_IR_Update(), CorbaClientDEM not Ready, fail="
							+ count);
					// return false;
					count++;
					_restartByUpdateIR = true;
					log.info("Check DEM is it restart be update IR = " + isRestartByUpdateIr());
					if (init()) {
						ErrorHandling.DEMCorbaReady();
					}
					_restartByUpdateIR = false;
					if (count == maxTry) {
						log.warn("OD_Partial_IR_Update(), CorbaClientDEM not Ready, maxTry="
								+ count);
						return false;
					}
				} else {
					break;
				}
			}
		} else {
			if (!_ready) {
				log.warn("OD_Partial_IR_Update(), CorbaClientDEM not Ready, IR_ID=" + partialIR.id);
				return false;
			}
		}
		
		try {
			boolean ret = _intf.OD_Partial_IR_Update(partialIR);
			log.info("OD_Partial_IR_Update() End, ret=" + ret + ", IR_ID="
					+ partialIR.id);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_Partial_IR_Finish(
			itransport.structPartialIR partialIR) {
		log.info("OD_Partial_IR_Finish() Start, IR_ID=" + partialIR.id);
		if (!_ready) {
			log.warn("OD_Partial_IR_Finish(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_Partial_IR_Finish(partialIR);
			log.info("OD_Partial_IR_Finish() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_Partial_IR_New(itransport.structPartialIR partialIR) {
		log.info("OD_Partial_IR_New() Start. IR_ID=" + partialIR.id);
		if (!_ready) {
			log.warn("OD_Partial_IR_New(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			if (partialIR.id > 0) {
				boolean ret = _intf.OD_Partial_IR_New(partialIR);
				log.info("OD_Partial_IR_New() End, ret=" + ret);
				return ret;
			} else {
				return false;
			}

		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_Partial_IRList_New(itransport.structPartialIR[] inc) {
		if (inc == null) {
			log.warn("OD_Partial_IRList_New(), inc=null");
			return false;
		}

		if (inc.length == 0) {
			log.warn("OD_Partial_IRList_New(), inc.length=0");
			return false;
		}

		log.info("OD_Partial_IRList_New() Start. IR_ID=" + inc[0].id);

		if (!_ready) {
			log.warn("OD_Partial_IRList_New(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_Partial_IRList_New(inc);
			log.info("OD_Partial_IRList_New() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_Partial_IRList_Finish(
			itransport.structPartialIR[] inc) {
		if (inc == null) {
			log.warn("OD_Partial_IRList_Finish(), inc=null");
			return false;
		}

		if (inc.length == 0) {
			log.warn("OD_Partial_IRList_Finish(), inc.length=0");
			return false;
		}

		log.info("OD_Partial_IRList_Finish() Start, IR_ID=" + inc[0].id);
		if (!_ready) {
			log.warn("OD_Partial_IRList_Finish(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_Partial_IRList_Finish(inc);
			log.info("OD_Partial_IRList_Finish() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_Partial_IRList_Update(
			itransport.structPartialIR[] inc) {
		if (inc == null) {
			log.warn("OD_Partial_IRList_Update(), inc=null");
			return false;
		}

		if (inc.length == 0) {
			log.warn("OD_Partial_IRList_Update(), inc.length=0");
			return false;
		}

		log.info("OD_Partial_IRList_Update() Start, IR_ID=" + inc[0].id);
		if (!_ready) {
			log.warn("OD_Partial_IRList_Update(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_Partial_IRList_Update(inc);
			log.info("OD_Partial_IRList_Update() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_GLIDE_Tech_Alarm(Tech_Alarm_GLIDE alarm) {
		log.info("OD_GLIDE_Tech_Alarm() Start, Alarm_ID=" + alarm.alarm_id);
		if (!_ready) {
			log.warn("OD_GLIDE_Tech_Alarm(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_GLIDE_Tech_Alarm(alarm);
			log.info("OD_GLIDE_Tech_Alarm() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_Activated_IP(int ir_id, int ip_id,
			long activated_date, itransport.structIPCmd[] cmd) {
		// called from IRHandling.handleIPActivate() when an IP begin to execute
		log.info("OD_Activated_IP() Start, IR_ID=" + ir_id + ", IP_ID=" + ip_id
				+ ", activated_date=" + activated_date + ", cmd=" + cmd.length);
		if (!_ready) {
			log.warn("OD_Activated_IP(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_Activated_IP(ir_id, ip_id, activated_date,
					cmd);
			log.info("OD_Activated_IP() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public boolean OD_JE3_Map_Upload_Notification(java.lang.String[] shape_file) {
		// After receiving map update notification from J-Eyes III, via J-Eyes
		// III Interface
		log.info("OD_JE3_map_Upload_Notification() Start, shape_file.length="
				+ shape_file.length);
		if (!_ready) {
			log.warn("OD_JE3_Map_Upload_Notification(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_JE3_Map_Upload_Notification(shape_file);
			log.info("OD_JE3_Map_Upload_Notification() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_RIMS_Map_Ready(itransport.structPoint[] points,
			java.lang.String[] layer_name, java.lang.String transmit_date) {
		// todo--pending When OI engine receives the map ready message from RIM
		// GIS Interface
		log.info("OD_RIMS_Map_Ready() Start, points.length=" + points.length
				+ ", layer_name.length=" + layer_name.length + "transmit_date="
				+ transmit_date);
		if (!_ready) {
			log.warn("OD_RIMS_Map_Ready(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_RIMS_Map_Ready(points, layer_name,
					transmit_date);
			log.info("OD_RIMS_Map_Ready() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_RIMS_Map_Upload_Adhoc_Req_Ack(byte msg_type) {
		log.info("OD_RIMS_Map_Upload_Adhoc_Req_Ack() Start. msg_type="
				+ msg_type);
		if (!_ready) {
			log.warn("OD_RIMS_Map_Upload_Adhoc_Req_Ack(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_RIMS_Map_Upload_Adhoc_Req_Ack(msg_type);
			log.info("OD_RIMS_Map_Upload_Adhoc_Req_Ack() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_Need_IP(boolean flag) {
		// When OI engine receives request from CCM to switch on/off TEM
		log.info("OD_Need_IP() Start. flag=" + flag);
		if (!_ready) {
			log.warn("OD_Need_IP(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_Need_IP(flag);
			log.info("OD_Need_IP() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	// return value: 0, AID on; 1, AID off; 2, AID false (property file set to
	// false); 3, TEM down
	// ewayFlag: true, expressway; false, arterial road
	// public static int OD_Get_AID_Status(boolean ewayFlag) {
	// //When OI engine receives request from CCM to switch on/off TEM
	// log.debug("CorbaClientDEM.OD_Get_AID_Status() Start.");
	// if (!_ready) {
	// log.warn("OD_Get_AID_Status(), CorbaClientDEM not Ready");
	// return GlobalVars.RETURN_FAILED;
	// }
	//
	// try {
	// int ret=_intf.OD_Get_AID_Status(ewayFlag);
	// log.debug("OD_Get_AID_Status() End, ret="+ret);
	// return ret;
	// }
	// catch (Exception e) {
	// ErrorHandling.DEMCorbaError(e);
	// _ready = false;
	// return GlobalVars.RETURN_FAILED;
	// }
	// }

	// return value: 0, success; 1, status equal; 2, cannot change; 3, TEM down
	// ewayFlag: true, expressway; false, arterial road
	// status: true, on; false, off
	public static int OD_Set_AID_Status(boolean ewayFlag, boolean status) {
		log.info("OD_Set_AID_Status() Start. Status=" + status + ", Eway="
				+ ewayFlag);
		if (!_ready) {
			log.warn("OD_Set_AID_Status(), CorbaClientDEM not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OD_Set_AID_Status(ewayFlag, status);
			log.info("OD_Set_AID_Status() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static boolean OD_SystemStatus(java.lang.String system_id,
			boolean flag) {
		// when emas or glide link down/up, call this function
		log.info("OD_SystemStatus() Start. System_id=" + system_id + ", flag="
				+ flag);
		if (!_ready) {
			log.warn("OD_SystemStatus(), CorbaClientDEM not Ready");
			return false;
		}
		try {
			boolean ret = _intf.OD_SystemStatus(system_id, flag);
			log.info("OD_SystemStatus() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	// public static boolean OD_TSM_Fault(itransport.TSMFault fault, int
	// site_id, int node_id) {
	// log.info("OD_TSM_Fault() Start. fault=" + fault.toString());
	// if (!_ready) {
	// log.warn("OD_TSM_Fault(), CorbaClientDEM not Ready");
	// return false;
	// }
	// try {
	// boolean ret = _intf.OD_TSM_Fault(fault, site_id, node_id);
	// log.info("OD_TSM_Fault() End, ret=" + ret);
	// return ret;
	// }
	// catch (Exception e) {
	// ErrorHandling.DEMCorbaError(e);
	// _ready = false;
	// return false;
	// }
	// }

	public static int OD_Ping() {
		log.debug("OD_Ping() Start");
		if (!_ready) {
			log.warn("OD_Ping(), CorbaClientDEM not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			// return value: 0, all down; 1, TEM down but SIM up; 2, TEM up on
			// but SIM down; 3, all up
			int ret = _intf.OD_Ping();
			log.debug("OD_Ping() End, ret=" + ret);
			if ((ret & 0x01) == 0) {
				log.warn("OD_Ping(), SIM down.");
				SystemStatusHandling.SimulateLinkDown();
			} else {
				SystemStatusHandling.SimulateLinkup();
			}
			if ((ret & 0x02) == 0) {
				log.warn("OD_Ping(), TEM down.");
				SystemStatusHandling.TEMLinkDown();
			} else {
				SystemStatusHandling.TEMLinkup();
			}
			return GlobalVars.RETURN_SUCCESS;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OD_IP_Manual(boolean manual, int ir_id) {
		log.info("OD_IP_Manual() Start, IR_ID=" + ir_id + ", manual=" + manual);
		if (!_ready) {
			log.warn("OD_IP_Manual(), CorbaClientDEM not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			int ret = _intf.OD_IP_Manual(manual, ir_id);
			log.info("OD_IP_Manual() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OD_UMH_WO(itransport.UMH_ITPT_WO wo, int site_id,
			int node_id) {
		log.info("OD_UMH_WO() Start, site_id=" + site_id + ", node_id="
				+ node_id + ", Work_Order_ID=" + wo.Work_Order_ID);
		if (!_ready) {
			log.warn("OD_UMH_WO(), CorbaClientDEM not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			boolean ret = _intf.OD_UMH_WO(wo, site_id, node_id);
			log.info("OD_UMH_WO() End, site_id=" + site_id + ", node_id="
					+ node_id + ", Work_Order_ID=" + wo.Work_Order_ID + " ret="
					+ ret);
			return ret ? GlobalVars.RETURN_SUCCESS : GlobalVars.RETURN_FAILED;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	// added by Wang Dongyun on 02/03/2005 for KPE
	public static int OD_KPE_MCE_Traffic_Measure(
			itransport.KPEMCETrafficMeasure[] data) {
		log.info("OD_KPE_Traffic_Measure() Start, size=" + data.length);
		if (!_ready) {
			log.warn("OD_KPE_Traffic_Measure(), CorbaClientDEM not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			boolean ret = _intf.OD_KPE_MCE_Traffic_Measure(data);
			log.info("OK_KPE_Traffic_Measure() End");
			return ret ? GlobalVars.RETURN_SUCCESS : GlobalVars.RETURN_FAILED;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * Send Short Tunnel Traffic Data to DEM
	 * 
	 * @param data
	 * @return
	 */
	public static int OD_ST_Traffic_Measure(itransport.STTrafficMeasure[] data) {

		log.info("OD_ST_Traffic_Measure() Start, size=" + data.length);
		if (!_ready) {
			log.warn("OD_ST_Traffic_Measure(), CorbaClientDEM not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			boolean ret = _intf.OD_ST_Traffic_Measure(data);
			log.info("OD_ST_Traffic_Measure() End");
			return ret ? GlobalVars.RETURN_SUCCESS : GlobalVars.RETURN_FAILED;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			log.warn("OD_ST_Traffic_Measure() Exception,  data :"
					+ data.toString());
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OD_KPE_MCE_VMS_Message(String equipmentID, String attri,
			String message) {
		log.info("OD_KPE_VMS_Message() Start, Eqt_ID=" + equipmentID
				+ ", Attr=" + attri + ", Msg=" + message);
		if (!_ready) {
			log.warn("OD_KPE_VMS_Message(), CorbaClientKPE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			boolean ret = _intf.OD_KPE_MCE_VMS_Message(equipmentID, attri,
					message);
			log.info("OK_KPE_VMS_Message() End, Eqt_ID=" + equipmentID);
			return ret ? GlobalVars.RETURN_SUCCESS : GlobalVars.RETURN_FAILED;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * 
	 * @param manual
	 * @param ir_id
	 * @return version 6.13
	 */
	public static int OD_IR_RemoveFromWeb(int ir_id) {
		log.info("OD_IR_RemoveFromWeb() Start, ir_id=" + ir_id);
		if (!_ready) {
			log.warn("OD_IR_RemoveFromWeb(), CorbaClientDEM not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			boolean ret = _intf.OD_Delete_IR(ir_id);
			log.info("OD_IR_RemoveFromWeb() End, ret=" + ret);
			return ret ? GlobalVars.RETURN_SUCCESS : GlobalVars.RETURN_FAILED;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}

	}

	public static int OD_ST_VMS_Message(java.lang.String eqt_id,
			java.lang.String attr_type, java.lang.String msg) {

		log.info("OD_ST_VMS_Message() Start, eqt_id=" + eqt_id + ", attr_type="
				+ attr_type + ", msg=" + msg);
		if (!_ready) {
			log.warn("OD_ST_VMS_Message(), CorbaClientDEM not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			boolean ret = _intf.OD_ST_VMS_Message(eqt_id, attr_type, msg);
			log.info("OD_ST_VMS_Message() End, ret=" + ret);
			return ret ? GlobalVars.RETURN_SUCCESS : GlobalVars.RETURN_FAILED;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static boolean OD_EA_Traffic_Measure(
			itransport.ea.EATrafficMeasure[] list) {
		log.info("OD_EA_Traffic_Measure() Start, Data=" + list.length);
		if (!_ready) {
			log.warn("OD_EA_Traffic_Measure(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_EA_Traffic_Measure(list);
			log.info("OD_EA_Traffic_Measure() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_EA_Adjusted_Speed(
			itransport.ea.EAAdjustedSpeedData[] list) {
		log.info("OD_EA_Adjusted_Speed() Start, Data=" + list.length);
		if (!_ready) {
			log.warn("OD_EA_Traffic_Measure(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_EA_Adjusted_Speed(list);
			log.info("OD_EA_Adjusted_Speed() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_CMS(itransport.ea.CMSInfo[] list) {
		log.info("OD_CMS() Start, Data=" + list.length);
		if (!_ready) {
			log.warn("OD_CMS(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_CMS(list);
			log.info("OD_CMS() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_EA_TT(itransport.ea.TravelTime[] list) {
		log.info("OD_EA_TT() Start, Data=" + list.length);
		if (!_ready) {
			log.warn("OD_EA_TT(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_EA_TT(list);
			log.info("OD_EA_TT() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_FG_VMS_BITMAP(FgVmsBitmap[] images) {
		log.info("OD_FG_VMS_BITMAP() Start, images=" + images.length);
		if (!_ready) {
			log.warn("OD_FG_VMS_BITMAP(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_FG_VMS_BITMAP(images);
			log.info("OD_FG_VMS_BITMAP() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static boolean OD_TCS_Traffic_Measure(
			itransport.TCSTrafficMeasure[] tcs_list) {
		log.info("OD_TCS_Traffic_Measure() Start");
		if (!_ready) {
			log.warn("OD_TCS_Traffic_Measure(), CorbaClientDEM not Ready");
			return false;
		}

		try {
			boolean ret = _intf.OD_TCS_Traffic_Measure(tcs_list);
			log.info("OD_TCS_Traffic_Measure() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return false;
		}
	}

	public static int OD_Restart_Visinotify() {
		log.info("OD_Restart_Visinotify() Start");
		if (!_ready) {
			log.warn("OD_Restart_Visinotify(), CorbaClientDEM not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OD_Restart_Visinotify();
			log.info("OD_Restart_Visinotify() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OD_SMS_Request(String SMSNumber, String SMSContent) {
		log.info("OD_SMS_Request() Start");
		if (!_ready) {
			log.warn("OD_SMS_Request(), CorbaClientDEM not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OD_SMS_Request(SMSNumber, SMSContent);
			log.info("OD_SMS_Request() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OD_SMS_Link_Status() {
		log.info("OD_SMS_Link_Status() Start");
		if (!_ready) {
			log.warn("OD_SMS_Link_Status(), CorbaClientDEM not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OD_SMS_Link_Status();
			log.info("OD_SMS_Link_Status() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.DEMCorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}
}
