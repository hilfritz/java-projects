package itransport.oim.intf.emas;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import itransport.KpeTravelTimeData;
import itransport.RemoteControl;
import itransport.TravelTimeData;
import itransport.oim.intf.emas.xml.EmasXmlGenerator;

/**
 * <p>
 * Title: EMAS Interface
 * </p>
 * <p>
 * Description: This class transfer structured data into string with specified
 * format defined in ICD1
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

public class MsgComposer {
	private static DecimalFormat _dataFormat2 = new DecimalFormat("00"); // used to format msg type
	private static SimpleDateFormat _dfDate = new SimpleDateFormat("dd/MM/yyyy|HH:mm:ss");
	private static SimpleDateFormat dateNoSecondsFormat = new SimpleDateFormat("dd/MM/yyyy|HH:mm");

	public static String dateToString(long d) {
		synchronized (_dfDate) {
			Date date = new Date(d);
			return _dfDate.format(date);
		}
	}

	public static String dateToStringNoSeconds(long d) {
		synchronized (dateNoSecondsFormat) {
			Date date = new Date(d);
			return dateNoSecondsFormat.format(date);
		}
	}

	public static String getMsgHeader(int msgID) {
		return _dataFormat2.format(msgID) + Configs.getMyMachineCode() // sender
				+ Configs.getEMASMachineCode(); // receiver
	}

	public static String addLength(String msg, String header) {
		int len = msg.length() + 1; // because a '\n' will be added while write to EMAS
		return String.format("%04X", len) + header + msg;
	}

	public static String Traffic_Alert_ACK(long DetectDate, String EquipmentId, String TrafficAlertCode,
			short trafficAlertStatus) {

		String header = getMsgHeader(MsgParser.Acknowledge_Traffic_Alert);
		String dt = dateToString(DetectDate);

		StringBuffer msg = new StringBuffer();
		msg.append('|');
		msg.append(dt);
		msg.append('|');
		msg.append(EquipmentId);
		msg.append('|');
		msg.append(TrafficAlertCode + "_" + trafficAlertStatus);
		msg.append('|');

		return addLength(msg.toString(), header);
	}

	public static String Technical_Alarm_ACK(long DetectDate, String EquipmentId, String AlarmCode) {
		String header = getMsgHeader(MsgParser.Acknowledge_Technical_Alarm);
		String dt = dateToString(DetectDate);

		StringBuffer msg = new StringBuffer();
		msg.append('|');
		msg.append(dt);
		msg.append('|');
		msg.append(EquipmentId);
		msg.append('|');
		msg.append(AlarmCode);
		msg.append('|');

		return addLength(msg.toString(), header);

	}

	public static String Remote_Control(String cmd_id, String EquipmentId, String RemoteControlType, String Value) {
		// change control id to emas control id
		String to_emas_id = Control_ID_Mapping.getToEMASID(cmd_id, EquipmentId);

		String header = getMsgHeader(MsgParser.Remote_Control_Message);

		StringBuffer msg = new StringBuffer();
		msg.append('|');
		msg.append(to_emas_id);
		msg.append('|');
		msg.append(EquipmentId);
		msg.append('|');
		msg.append(RemoteControlType);
		msg.append('|');
		msg.append(Value);
		msg.append('|');
		return addLength(msg.toString(), header);

	}

	public static String Default_Remote_Control(String cmd_id, String EquipmentId, String RemoteControlType) {
		// change control id to emas control id
		String to_emas_id = Control_ID_Mapping.getToEMASID(cmd_id, EquipmentId);

		String header = getMsgHeader(MsgParser.Default_Remote_Control_Message);

		StringBuffer msg = new StringBuffer();
		msg.append('|');
		msg.append(to_emas_id);
		msg.append('|');
		msg.append(EquipmentId);
		msg.append('|');
		msg.append(RemoteControlType);
		msg.append('|');
		return addLength(msg.toString(), header);
	}

	public static String Strategy_Activation(String StrategyId, String StrategyActivationCode, String Value) {
		String header = getMsgHeader(MsgParser.Strategy_Activation);
		StringBuffer msg = new StringBuffer();
		msg.append('|');
		msg.append(StrategyId);
		msg.append('|');
		msg.append(StrategyActivationCode);
		msg.append('|');
		msg.append(Value);
		msg.append('|');

		return addLength(msg.toString(), header);

	}

	public static String Avalanche_Filtering(String cmd_id, short ventilation, short doorAndStair, short airCon,
			short light, short drainage, short powerControl, short communication, short fire) {
		// change control id to emas control id
		String to_emas_id = Control_ID_Mapping.getToEMASID(cmd_id, "xxflt"); // for avalanche filter, not class id, so
																				// we just use "flt"

		String header = getMsgHeader(MsgParser.Avalanche_Filtering);
		StringBuffer msg = new StringBuffer();
		msg.append('|');
		msg.append(to_emas_id);
		msg.append('|');
		msg.append(ventilation);
		msg.append('|');
		msg.append(doorAndStair);
		msg.append('|');
		msg.append(airCon);
		msg.append('|');
		msg.append(light);
		msg.append('|');
		msg.append(drainage);
		msg.append('|');
		msg.append(powerControl);
		msg.append('|');
		msg.append(communication);
		msg.append('|');
		msg.append(fire);
		msg.append('|');

		return addLength(msg.toString(), header);
	}

	public static String CLAID_Control(String cmd_id, String CountingStationId, String ControlValue) {
		// change control id to emas control id
		String to_emas_id = Control_ID_Mapping.getToEMASID(cmd_id, "xxwcs"); // class id of claid control is "wcs"

		String header = getMsgHeader(MsgParser.CLAID_Control);
		StringBuffer msg = new StringBuffer();
		msg.append('|');
		msg.append(to_emas_id);
		msg.append('|');
		msg.append(CountingStationId);
		msg.append('|');
		msg.append(ControlValue);
		msg.append('|');
		return addLength(msg.toString(), header);
	}

	public static String Launch_Scenario(int reference_id, String scenario_name) {
		String header = getMsgHeader(MsgParser.Launching_Scenario);
		StringBuffer msg = new StringBuffer();
		msg.append('|');
		msg.append(reference_id);
		msg.append('|');
		msg.append(scenario_name);
		msg.append('|');
		return addLength(msg.toString(), header);
	}

	public static String APAckMsg(int ap_id, int els_id, String req_id, String status) {
		String header = getMsgHeader(MsgParser.RQACKNOWLEDGE_MESSAGE);
		StringBuffer msg = new StringBuffer();
		msg.append('|');
		msg.append(ap_id);
		msg.append('|');
		msg.append(els_id);
		msg.append('|');
		msg.append(req_id);
		msg.append('|');
		msg.append(status);
		msg.append('|');
		return addLength(msg.toString(), header);
	}

	public static String APRequest(int els_id, String machine_code) {
		String header = getMsgHeader(MsgParser.APREQUEST_MESSAGE);
		StringBuffer msg = new StringBuffer();
		msg.append('|');
		msg.append(els_id);
		msg.append('|');
		msg.append(machine_code);
		msg.append('|');
		return addLength(msg.toString(), header);
	}

	public static String EATravelTimeMsg(TravelTimeData data) {

		String header = getMsgHeader(MsgParser.TRAVEL_TIME_MESSAGE);
		String dt = dateToStringNoSeconds(data.timeStamp);

		StringBuffer msg = new StringBuffer();
		msg.append('|');
		msg.append(dt);
		msg.append('|');
		msg.append("EA," + data.ODID);
		msg.append('|');
		msg.append((float) data.travelTime);
		msg.append('|');
		msg.append(data.confidenceLevel);
		msg.append('|');
		msg.append(data.measureType);
		msg.append('|');

		return addLength(msg.toString(), header);
	}

	public static String ELSIDUpdate(int els_id) {
		String header = getMsgHeader(MsgParser.ELS_ID_UPDATE_MESSAGE);
		StringBuffer msg = new StringBuffer();
		msg.append('|');
		msg.append(els_id);
		msg.append('|');
		return addLength(msg.toString(), header);
	}

	public static String getRTAttributeInitRequestMsg(String sender, String receiver) {
		String temp = "000102"; // body len=0001, msg type=02
		return (temp + sender + receiver);
	}

	public static String getPingMsg(String sender, String receiver) {
		String temp = "000100"; // body len=0001, msg type=00
		return (temp + sender + receiver);
	}

	public static String Full_Graphic_Remote_Control(String CommandId, RemoteControl data) {
		// change control id to emas control id
		String to_emas_id = Control_ID_Mapping.getToEMASID(CommandId, data.equipID);

		String header = getMsgHeader(MsgParser.Remote_Control_Message);

		StringBuffer msg = new StringBuffer();
		msg.append('|');
		msg.append(to_emas_id);
		msg.append('|');
		msg.append(data.equipID);
		msg.append('|');
		msg.append(data.cmdCode);
		msg.append('|');
		msg.append(EmasXmlGenerator.generateXml(data.cmdvalue));
		msg.append('|');
		return addLength(msg.toString(), header);
	}

	public static String KPETravelTimeMsg(Date date, KpeTravelTimeData kpeTravelTimeData) {
		String header = getMsgHeader(MsgParser.TRAVEL_TIME_MESSAGE);
		String dt = dateToStringNoSeconds(date.getTime());

		StringBuffer msg = new StringBuffer();
		msg.append('|');
		msg.append(dt);
		msg.append('|');
		msg.append("KPE/MCE," + kpeTravelTimeData.origin + "," + kpeTravelTimeData.destination);
		msg.append('|');
		msg.append((float) kpeTravelTimeData.travelTime);
		msg.append('|');
		msg.append(1);
		msg.append('|');
		msg.append(1);
		msg.append('|');

		return addLength(msg.toString(), header);
	}

//  public static void main(String[] args){
//    long d=System.currentTimeMillis();
//    long term=d;
//
//    for(int i=0;i<10000;i++)
//      dateToString(d);
//    term=System.currentTimeMillis()-d;
//    System.out.println("11111="+term);
//  }
}
