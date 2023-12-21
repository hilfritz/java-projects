package itransport.oim.intf.emas;

import java.util.Date;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContext;
import org.omg.CosNaming.NamingContextExt;
import org.omg.PortableServer.POA;

import itransport.KpeTravelTimeData;
import itransport.RemoteControl;
import itransport.TravelTimeData;
import itransport.oim.emasintf.corba.OI_EMAS_Interface;
import itransport.oim.emasintf.corba.OI_EMAS_InterfaceHelper;
import itransport.oim.emasintf.corba.OI_EMAS_InterfacePOA;

/**
 * <p>
 * Title: EMAS Interface
 * </p>
 * <p>
 * Description: The Corba Server is called by OI. After msg got from OI Engine,
 * it put the msg into a queue (ActiveQueueToEMAS) for being read by other
 * thread to send to EMAS
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.5
 */

public class CorbaServerOI extends OI_EMAS_InterfacePOA {
	private static Logger log = Logger.getLogger(CorbaServerOI.class);
	private static boolean _ready = false;

	public static boolean isReady() {
		return _ready;
	}

	public static void init() {
		try {
			POA my_poa = GlobalVars.getPOA("OI_EMAS_Interface_poa");
			CorbaServerOI servant = new CorbaServerOI();

			// Decide on the ID for the servant
			byte[] ap_id = my_poa.activate_object(servant);
			OI_EMAS_Interface ap = OI_EMAS_InterfaceHelper.narrow(my_poa.id_to_reference(ap_id));

			// get naming context
			NamingContextExt rootContext = GlobalVars.getNamingContext();

			// resolve project context
			String name1 = Configs.getProjectContextName();
			NamingContext context1 = GlobalVars.bindContext(rootContext, name1);

			// resolve intermidiate context
			String name2 = Configs.getEMASContextName();
			NamingContext context2 = GlobalVars.bindContext(context1, name2);

			// then we bind our interface
			String interfaceName = Configs.getOIEMASInterfaceName();
			NameComponent[] ns_name = { new NameComponent(interfaceName, "") };
			context2.rebind(ns_name, ap);

			// activate servant
			my_poa.the_POAManager().activate();
			_ready = true;
			runOrb();
		} catch (Exception e) {
			_ready = false;
			log.error(e);
		}
	}

	private static void runOrb() {
		Thread d = new Thread(new Runnable() {
			@Override
			public void run() {
				log.debug("Entering the ORB event loop...");
				GlobalVars.orb.run();
				log.debug("runOrb() exits");
			}
		}, "CorbaServerOI");
		d.start();
	}

	@Override
	public int OE_Traffic_Alert_ACK(long DetectDate, java.lang.String EquipmentId, java.lang.String TrafficAlertCode,
			short TrafficAlertStatus) {
		String msg = MsgComposer.Traffic_Alert_ACK(DetectDate, EquipmentId, TrafficAlertCode, TrafficAlertStatus);
		ActiveQueueToEMAS.put(msg);
		return 0;
	}

	@Override
	public int OE_Ping() {
		if (MsgDispatcher.isEstablished()) {
			log.info("OE_Ping, OK (100)");
			return 100;
		} else {
			log.warn("OE_Ping, KO (99)");
			return 99;
		}
	}

	@Override
	public int OE_SelfPing() {
		log.debug("OE_SelfPing");
		return 1; // do nothing, just let client know I am still alive
	}

	@Override
	public void OE_ShutDown() {
		log.info("OE_ShutDown, program will shut down");
		ActiveQueueToEMAS.put(null);
		GlobalVars.setExit(true);
		SocketWrapper.close("OE_ShutDown");
	}

	@Override
	public int OE_Technical_Alarm_ACK(long DetectDate, java.lang.String EquipmentId, java.lang.String AlertCode) {
		log.info("OE_Technical_Alarm_ACK() Start, DetectDate=" + new Date(DetectDate) + ", EquipmentId=" + EquipmentId
				+ ", AlertCode=" + AlertCode);
		String msg = MsgComposer.Technical_Alarm_ACK(DetectDate, EquipmentId, AlertCode);
		ActiveQueueToEMAS.put(msg);
		log.info("OE_Technical_Alarm_ACK() End, msg=" + msg);
		return 0;
	}

	@Override
	public int OE_Remote_Control(java.lang.String CommandId, java.lang.String EquipmentId,
			java.lang.String RemoteControlType, java.lang.String Value) {
		log.info("OE_Remote_Control() Start, CommandId=" + CommandId + ", EquipmentId=" + EquipmentId
				+ ", RemoteControlType=" + RemoteControlType + ", Value=" + Value);
		String msg = MsgComposer.Remote_Control(CommandId, EquipmentId, RemoteControlType, Value);
		ActiveQueueToEMAS.put(msg);
		log.info("OE_Remote_Control() End, msg=" + msg);
		return 0;
	}

	@Override
	public int OE_Default_Remote_Control(java.lang.String CommandId, java.lang.String EquipmentId,
			java.lang.String RemoteControlType) {
		log.info("OE_Default_Remote_Control() Start, CommandId=" + CommandId + ", EquipmentId=" + EquipmentId
				+ ", RemoteControlType=" + RemoteControlType);
		String msg = MsgComposer.Default_Remote_Control(CommandId, EquipmentId, RemoteControlType);
		ActiveQueueToEMAS.put(msg);
		log.info("OE_Default_Remote_Control() End, msg=" + msg);
		return 0;
	}

	@Override
	public int OE_Strategy_Activation(java.lang.String StrategyId, java.lang.String StrategyActivationCode,
			java.lang.String Value) {
		log.info("OE_Strategy_Activation() Start, StrategyId=" + StrategyId + ", StrategyActivationCode="
				+ StrategyActivationCode + ", Value=" + Value);
		String msg = MsgComposer.Strategy_Activation(StrategyId, StrategyActivationCode, Value);
		ActiveQueueToEMAS.put(msg);
		log.info("OE_Default_Remote_Control() End, msg=" + msg);
		return 0;
	}

	@Override
	public int OE_Avalanche_Filtering(java.lang.String cmd_id, short ventilation, short doorAndStair, short airCon,
			short light, short drainage, short powerControl, short communication, short fire) {
		log.info("OE_Avalanche_Filtering() Start, cmd_id=" + cmd_id + ", ventilation=" + ventilation + ", doorAndStair="
				+ doorAndStair + ", airCon=" + airCon + ", light=" + light + ", drainage=" + drainage
				+ ", powerControl=" + powerControl + ", communication=" + communication + ", fire=" + fire);
		String msg = MsgComposer.Avalanche_Filtering(cmd_id, ventilation, doorAndStair, airCon, light, drainage,
				powerControl, communication, fire);
		ActiveQueueToEMAS.put(msg);
		log.info("OE_Avalanche_Filtering() End, msg=" + msg);
		return 0;
	}

	@Override
	public int OE_CLAID_Control(java.lang.String CommandIdentifier, java.lang.String CountingStationId,
			java.lang.String ControlValue) {
		log.info("OE_CLAID_Control() Start, CommandIdentifier=" + CommandIdentifier + ", CountingStationId="
				+ CountingStationId + ", ControlValue=" + ControlValue);
		String msg = MsgComposer.CLAID_Control(CommandIdentifier, CountingStationId, ControlValue);
		ActiveQueueToEMAS.put(msg);
		log.info("OE_CLAID_Control() End, msg=" + msg);
		return 0;
	}

	@Override
	public int OE_Launch_Scenario(int reference_id, java.lang.String scenario_name) {
		log.info("OE_Launch_Scenario() Start, reference_id=" + reference_id + ", scenario_name=" + scenario_name);
		String msg = MsgComposer.Launch_Scenario(reference_id, scenario_name);
		ActiveQueueToEMAS.put(msg);
		log.info("OE_Launch_Scenario() End, msg=" + msg);
		return 0;
	}

	@Override
	public int OE_APRequest(int els_id) {
		log.info("OE_APRequest() Start, els_id=" + els_id);
		String machine_code = Configs.getMyMachineCode();
		String msg = MsgComposer.APRequest(els_id, machine_code);
		ActiveQueueToEMAS.put(msg);
		log.info("OE_APRequest() End, msg=" + msg);
		return 0;
	}

	@Override
	public int OE_APAck(int ap_id, int els_id, String req_id, String status) {
		log.info("OE_APAck() Start, ap_id=" + ap_id + ", els_id=" + els_id + ", req_id=" + req_id + ", status="
				+ status);
		String msg = MsgComposer.APAckMsg(ap_id, els_id, req_id, status);
		ActiveQueueToEMAS.put(msg);
		log.info("OE_APAck() End, msg=" + msg);
		return 0;
	}

	@Override
	public int OE_EA_TravelTime(TravelTimeData[] ttList) {
		log.info("OE_EA_TravelTime() Start, ttList.length=" + ttList);
		for (int i = 0; i < ttList.length; i++) {
			String msg = MsgComposer.EATravelTimeMsg(ttList[i]);
			ActiveQueueToEMAS.put(msg);
			log.info("OE_EA_TravelTime, msg=" + msg);
		}
		log.info("OE_EA_TravelTime() End");
		return 0;
	}

	@Override
	public int OE_ELS_ID_Update(int els_id) {
		log.info("OE_ELS_ID_Update() Start, els_id=" + els_id);
		String msg = MsgComposer.ELSIDUpdate(els_id);
		ActiveQueueToEMAS.put(msg);
		log.info("OE_ELS_ID_Update() End, msg=" + msg);
		return 0;
	}

	@Override
	public int OE_Full_Graphic_Remote_Control(String CommandId, RemoteControl data) {
		log.info("OE_Full_Graphic_Remote_Control() Start, CommandId=" + CommandId + ", data.equipID=" + data.equipID
				+ ", data.cmdCode=" + data.cmdCode);
		String msg = MsgComposer.Full_Graphic_Remote_Control(CommandId, data);
		ActiveQueueToEMAS.put(msg);
		log.info("OE_Full_Graphic_Remote_Control() End, msg=" + msg);
		return 0;
	}

//	public static void main(String[] args) {
//		Configs.loadProperties(args[0]);
//		GlobalVars.initORB();
//		try {
//			CorbaServerOI.init();
//			log.info("Corba Server Init Successed");
//			CorbaServerOI.runOrb();
//		}
//		catch (Exception e) {
//			log.error("Corba Server Init failed");
//		}
//	}

	@Override
	public int OE_KPE_TravelTime(KpeTravelTimeData[] ttList) {
		log.info("OE_KPE_TravelTime() Start, ttList.length=" + ttList);
		Date date = new Date();
		for (int i = 0; i < ttList.length; i++) {
			String msg = MsgComposer.KPETravelTimeMsg(date, ttList[i]);
			ActiveQueueToEMAS.put(msg);
			log.info("OE_KPE_TravelTime, msg=" + msg);
		}
		log.info("OE_KPE_TravelTime() End");
		return 0;
	}

}
