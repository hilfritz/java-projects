package itransport.oim.oie.corba.client;

import java.util.Date;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;

import itransport.KpeTravelTimeData;
import itransport.RemoteControl;
import itransport.TravelTimeData;
import itransport.oim.emasintf.corba.OI_EMAS_Interface;
import itransport.oim.emasintf.corba.OI_EMAS_InterfaceHelper;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.util.sys.System_ID;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Wrapper class of oie_emas interface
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

public class CorbaClientEMAS {
	private static OI_EMAS_Interface _intf = null;
	private static boolean _ready = false;

	private static Logger log = Logger.getLogger(CorbaClientEMAS.class);

	public static boolean isReady() {
		return _ready;
	}

	public static void setReady(boolean ready) {
		if (_ready && ready == false) {
			log.warn(new Exception("EMAS Interface1 not Ready"));
		}
		_ready = ready;
	}

	public static boolean init() {
		String fullname = null;
		try {
			NamingContextExt context = GlobalVars.getNamingContext();

			// we can also resolve the name in one step:
			fullname = Configs.getProjectContextName() + "/" + Configs.getEMASContextName() + "/"
					+ Configs.getOI_EMASInterfaceName();
			log.info("Init CorbaClientEMAS, fullname=" + fullname);

			NameComponent[] ns_fullname = context.to_name(fullname);
			org.omg.CORBA.Object obj = context.resolve(ns_fullname);

			_intf = OI_EMAS_InterfaceHelper.narrow(obj);
			_intf.OE_Ping();
			_ready = true;
			log.info("Init CorbaClientEMAS success:" + fullname);
		} catch (Exception e) {
			setReady(false);
			ErrorHandling.CorbaClientInitError(System_ID.EMAS_INTERFACE1, "Init CorbaClientEMAS Failed, Try Again");
		}
		return _ready;
	}

	/**
	 * Modified by Yang xiaobo 01/05/2006 Do not set Emas Equip Down when detect
	 * EMAS down. SystemStatusHandling.EMAS_Linkdown(false);
	 * 
	 * @return
	 */

	public static int OE_Ping() {
		if (!isReady()) {
			log.warn("OE_Ping(), CorbaClientEMAS not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_Ping();
			if (ret == GlobalVars.STATUS_EMAS_OK) { // emas link is ok
				log.debug("OE_Ping(), ret=" + ret);
				SystemStatusHandling.EMAS_Linkup();
			} else if (ret == GlobalVars.STATUS_EMAS_BAD) {
				log.warn("OE_Ping(), ret=" + ret);
				SystemStatusHandling.EMAS_Linkdown(false);
			}
			return GlobalVars.RETURN_SUCCESS;
		} catch (Exception e) {
			ErrorHandling.EMASCorbaError(e);
			setReady(false);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static void OE_ShutDown() {
		log.info("OE_ShutDown() Start");
		// to shut down EMAS Interface
		try {
			_intf.OE_ShutDown();
			log.info("OE_ShutDown() End");
		} catch (Exception e) {
			ErrorHandling.EMASCorbaException(e);
		}
	}

	public static int OE_Traffic_Alert_ACK(long DetectDate, java.lang.String eqt_id, java.lang.String TrafficAlertCode,
			short TrafficAlertStatus) {
		log.info("OE_Traffic_Alert_ACK() Start, eqtID=" + eqt_id + ", DetectDate=" + new Date(DetectDate)
				+ ", TrafficAlertCode=" + TrafficAlertCode + ", TrafficAlertStatus=" + TrafficAlertStatus);
		if (!isReady()) {
			log.warn("OE_Traffic_Alert_ACK(), CorbaClientEMAS not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		Date startDate = new Date();
		try {
			int ret = _intf.OE_Traffic_Alert_ACK(DetectDate, eqt_id, TrafficAlertCode, TrafficAlertStatus);
			log.info("OE_Traffic_Alert_ACK() End, ret=" + ret);
			return ret;

		} catch (Exception e) {
			Date endDate = new Date();
			log.error("OE_Traffic_Alert_ACK Error, startDate=" + startDate + ", endDate=" + endDate + ", eqtID="
					+ eqt_id + ", trafficAlertCode=" + TrafficAlertCode + ", trafficAlertStatus=" + TrafficAlertStatus);

			ErrorHandling.EMASCorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OE_Technical_Alarm_ACK(long DetectDate, java.lang.String eqt_id, java.lang.String AlarmCode) {

		log.info("OE_Technical_Alarm_ACK() Start, eqtID=" + eqt_id + ", AlarmCode=" + AlarmCode);
		if (!isReady()) {
			log.warn("OE_Technical_Alarm_ACK(), CorbaClientEMAS not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_Technical_Alarm_ACK(DetectDate, eqt_id, AlarmCode);
			log.info("OE_Technical_Alarm_ACK() End, ret=" + ret);
			return ret;

		} catch (Exception e) {
			ErrorHandling.EMASCorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OE_Remote_Control(java.lang.String cmd_id, java.lang.String EquipmentId,
			java.lang.String RemoteControlType, java.lang.String Value) {
		log.info("OE_Remote_Control() Start, cmd_ID=" + cmd_id + ", EquipmentId=" + EquipmentId + ", RemoteControlType="
				+ RemoteControlType + ", Value=" + Value);
		if (!isReady()) {
			log.warn("OE_Remote_Control(), CorbaClientEMAS not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_Remote_Control(cmd_id, EquipmentId, RemoteControlType, Value);
			log.info("OE_Remote_Control() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EMASCorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OE_Default_Remote_Control(java.lang.String cmd_id, java.lang.String EquipmentId,
			java.lang.String RemoteControlType) {
		log.info("OE_Default_Remote_Control() Start, cmd_ID=" + cmd_id + ", EquipmentId=" + EquipmentId
				+ ", RemoteControlType=" + RemoteControlType);
		if (!isReady()) {
			log.warn("OE_Default_Remote_Control(), CorbaClientEMAS not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_Default_Remote_Control(cmd_id, EquipmentId, RemoteControlType);
			log.info("OE_Default_Remote_Control() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EMASCorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OE_Strategy_Activation(java.lang.String StrategyId, java.lang.String StrategyActivationCode,
			java.lang.String Value) {
		log.info("OE_Strategy_Activation() Start, StrategyId=" + StrategyId + ", StrategyActivationCode="
				+ StrategyActivationCode + ", Value=" + Value);
		if (!isReady()) {
			log.warn("OE_Strategy_Activation(), CorbaClientEMAS not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_Strategy_Activation(StrategyId, StrategyActivationCode, Value);
			log.info("OE_Strategy_Activation() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EMASCorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OE_Avalanche_Filtering(java.lang.String cmd_id, short ventilation, short doorAndStair,
			short airCon, short light, short drainage, short powerControl, short communication, short fire) {
		log.info("OE_Avalanche_Filtering() Start, cmd_ID=" + cmd_id + ", ventilation=" + ventilation + ", doorAndStair="
				+ doorAndStair + ", airCon=" + airCon + ", light=" + light + ", drainage=" + drainage
				+ ", powerControl=" + powerControl + ", communication=" + communication + ", fire=" + fire);
		if (!isReady()) {
			log.warn("OE_Avalanche_Filtering(), CorbaClientEMAS not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_Avalanche_Filtering(cmd_id, ventilation, doorAndStair, airCon, light, drainage,
					powerControl, communication, fire);
			log.info("OE_Avalanche_Filtering() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EMASCorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OE_CLAID_Control(java.lang.String cmd_id, java.lang.String CountingStationId,
			java.lang.String ControlValue) {
		log.info("OE_CLAID_Control() Start, cmd_ID=" + cmd_id + ", CountingStationId=" + CountingStationId
				+ ", ControlValue=" + ControlValue);
		if (!isReady()) {
			log.warn("OE_CLAID_Control(), CorbaClientEMAS not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_CLAID_Control(cmd_id, CountingStationId, ControlValue);
			log.info("OE_CLAID_Control() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EMASCorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OE_Launch_Scenario(int ref_id, String scn_name) {
		log.info("OE_Launch_Scenario() Start, ref_id=" + ref_id + ", scn_name=" + scn_name);
		if (!isReady()) {
			log.warn("OE_Launch_Scenario(), CorbaClientEMAS not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_Launch_Scenario(ref_id, scn_name);
			log.info("OE_Launch_Scenario() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EMASCorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OE_APRequest(int els_id) {
		log.info("OE_APRequest() Start, els_id=" + els_id);
		if (!isReady()) {
			log.warn("OE_APRequest(), CorbaClientEMAS not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_APRequest(els_id);
			log.info("OE_APRequest() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EMASCorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OE_APAck(int ap_id, int els_id, String req_id, String status) {
		log.info("OE_APAck() Start, ap_id=" + ap_id + ", els_id=" + els_id + ", req_id=" + req_id + ", status="
				+ status);
		if (!isReady()) {
			log.warn("OE_APAck(), CorbaClientEMAS not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_APAck(ap_id, els_id, req_id, status);
			log.info("OE_APAck() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EMASCorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OE_EA_TravelTime(TravelTimeData[] ttList) {
		log.info("OE_EA_TravelTime() Start, ttList.length=" + ttList.length);
		if (!isReady()) {
			log.warn("OE_EA_TravelTime(), CorbaClientEMAS not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_EA_TravelTime(ttList);
			log.info("OE_EA_TravelTime() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EMASCorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OE_ELS_ID_Update(int els_id) {
		log.info("OE_ELS_ID_Update() Start, els_id=" + els_id);
		if (!isReady()) {
			log.warn("OE_ELS_ID_Update(), CorbaClientEMAS not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_ELS_ID_Update(els_id);
			log.info("OE_ELS_ID_Update() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EMASCorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OE_Full_Graphic_Remote_Control(String CommandId, RemoteControl data) {
		log.info("OE_Full_Graphic_Remote_Control() Start, CommandId=" + CommandId + ", data.equipID=" + data.equipID);
		if (!isReady()) {
			log.warn("OE_Full_Graphic_Remote_Control(), CorbaClientEMAS not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_Full_Graphic_Remote_Control(CommandId, data);
			log.info("OE_Full_Graphic_Remote_Control() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EMASCorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OE_KPE_TravelTime(KpeTravelTimeData[] ttList) {
		log.info("OE_KPE_TravelTime() Start, ttList.length=" + ttList.length);
		if (!isReady()) {
			log.warn("OE_KPE_TravelTime(), CorbaClientEMAS not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OE_KPE_TravelTime(ttList);
			log.info("OE_KPE_TravelTime() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EMASCorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}
}
