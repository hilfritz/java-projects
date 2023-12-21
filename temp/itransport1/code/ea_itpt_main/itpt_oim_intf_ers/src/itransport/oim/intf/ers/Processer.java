package itransport.oim.intf.ers;

import itransport.Tech_Alarm_ERS;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

import org.apache.log4j.Logger;
/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2007</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class Processer {

	private static Logger log = Logger.getLogger(Processer.class);

	public static String processERSMsg(String msg){
		String returnMsg = "error";
		String[] message = MsgParser.getERSData(msg);
		// 1 : seq_id, 3 : type, 5 : time
		String seq_id = message[1];
		String type = message[3];
		String time = message[5];

		if(type.equalsIgnoreCase("alarm")){
			//1. convert ERS alarm
			Tech_Alarm_ERS[] alarm = alarmConvertor(msg);
			//2. send to OIE
			for(int i=0; i< alarm.length; i++){
				CorbaClientOI.ERS_OI_Alarm(alarm[i]);
			}

			//3. return msg to ERS
			returnMsg = MsgParser.writeXML(seq_id, "alarmack",System.currentTimeMillis());
			//returnMsg = "alarmack";
		}
		else if(type.equalsIgnoreCase("heartbeat")){
			returnMsg = "hearbeat";
		}
		else if(type.equalsIgnoreCase("status")){
			String sign_id = MsgParser.getSignID(msg);
			String value = MsgParser.getType(msg);
			String detTime = MsgParser.getTime(msg);

			// get Time
			long timestamp = System.currentTimeMillis();
			try{
				//timestamp = Long.parseLong(detTime);
				timestamp = convertTime(detTime);
			}catch(NumberFormatException e){
			}
			// convert status
			String status;
			if(value.length()<=1){ // 1002
				status = "1"; // on
			}else{
				status = "0"; // off
			}

			//1. update GIS DB and Hist
			if(DBAdapter.updateGIS(sign_id, status)>0){
				DBAdapter.insertHIST(sign_id,timestamp,status);
			}

			//3. inform OIE to refresh GIS
			int result = CorbaClientOI.ERS_OI_Equip_Refresh(sign_id);

			//3. return msg to ERS
			if(result == GlobalVars.RETURN_SUCCESS){
				returnMsg = MsgParser.writeXML(seq_id, "statusack",System.currentTimeMillis());
			}
			else{
				returnMsg = "statusack";
			}

		}
		else{

		}
		return returnMsg;
	}

	private static Tech_Alarm_ERS[] alarmConvertor(String msg){
		Tech_Alarm_ERS[] alarmlist;
		String sign_id = MsgParser.getSignID(msg);
		String type = MsgParser.getType(msg);
		String message = MsgParser.getMessage(msg);

		int sta = Integer.parseInt(type);// check alarm status

		if(sta < 10){ // close alarm - maybe need to close 2 alarm 11xx and 10xx
			Tech_Alarm_ERS alarm_10xx = new Tech_Alarm_ERS();
			Tech_Alarm_ERS alarm_11xx = new Tech_Alarm_ERS();
			//pass alarm value from ERS
			alarm_10xx = setAlarmValue(alarm_10xx,msg,sign_id);
			alarm_11xx = setAlarmValue(alarm_11xx,msg,sign_id);

			// set default values
			alarm_10xx = setDefaultValue(alarm_10xx, true);
			alarm_11xx = setDefaultValue(alarm_11xx, true);

			if(sta == 7 || sta == 8){ //need check database
				String alarm_10xx_id = "ERS_"+sign_id+"_100"+sta;
				String alarm_11xx_id = "ERS_"+sign_id+"_110"+sta;

				int num1 = DBAdapter.checkERSTechAlarm(alarm_10xx_id);
				int num2 = DBAdapter.checkERSTechAlarm(alarm_11xx_id);

				if((num1 > 0 && num2 > 0) ||(num1 <= 0 && num2 <= 0)){
					alarmlist = new Tech_Alarm_ERS[2];
					alarm_10xx.alarmCode = "100" + type;
					alarm_10xx.problem_code = "100" + type;
					alarmlist[0] = alarm_10xx;

					alarm_11xx.alarmCode = "110" + type;
					alarm_11xx.problem_code = "110" + type;
					alarmlist[1] = alarm_11xx;

				}else if(num1 > 0 && num2 <= 0){
					alarmlist = new Tech_Alarm_ERS[1];
					alarm_10xx.alarmCode = "100" + type;
					alarm_10xx.problem_code = "100" + type;
					alarmlist[0] = alarm_10xx;

				}else{
					alarmlist = new Tech_Alarm_ERS[1];
					alarm_11xx.alarmCode = "110" + type;
					alarm_11xx.problem_code = "110" + type;
					alarmlist[0] = alarm_11xx;
				}

			}
			else{
				alarm_10xx.alarmCode = "100" + type;
				alarm_10xx.problem_code = "100" + type;
				alarmlist = new Tech_Alarm_ERS[1];
				alarmlist[0] = alarm_10xx;
			}
		}


		else{ // open alarm
			alarmlist = new Tech_Alarm_ERS[1];
			Tech_Alarm_ERS alarm = new Tech_Alarm_ERS();
			long time;
			try{
				//time = Long.parseLong(MsgParser.getTime(msg));
				time = convertTime(MsgParser.getTime(msg));
			}catch(NumberFormatException e){
				time = System.currentTimeMillis();
			}
			//values passed from ERS
			alarm.alarmCode = type; // from ERS
			alarm.detectDate = time; // from ERS
			alarm.failure_class = "";
			alarm.equipmentId = sign_id; // from ERS
			alarm.problem_code = type; // from ERS
			alarm.status = "1"; //open

			// set default values
			alarm = setDefaultValue(alarm, false);

			alarmlist[0] = alarm;
		}

		return alarmlist;
		/*
     Tech_Alarm_ERS alarm = new Tech_Alarm_ERS();
     long time;

     try{
       //time = Long.parseLong(MsgParser.getTime(msg));
       time = convertTime(MsgParser.getTime(msg));
     }catch(NumberFormatException e){
       time = System.currentTimeMillis();
     }

     //values passed from ERS
     alarm.alarmCode = type;           // from ERS
     alarm.detectDate = time;          // from ERS
     alarm.failure_class = "";
     alarm.equipmentId = sign_id;      // from ERS
     alarm.problem_code = type;         // from ERS



     if(sta < 10){
       alarm.status = "2"; //close
       alarm.alarmCode = "100"+type;
       alarm.problem_code = "100"+type;
     }
     else{
       alarm.status = "1"; //open
     }


     // set default values
     alarm.alarm_id = "";
     alarm.userId = "";
     // alarm.zoneId = 7; // ERS Zone ID
     // T_Alarm.ackDate = System.currentTimeMillis();

     if (sta < 10)
       alarm.clearDate = System.currentTimeMillis();


     alarm.freeText = "";
     alarm.desc = "";
     alarm.UMH_send_flag = "";
     //alarm.report_time = System.currentTimeMillis();
     alarm.work_order_priority = 0;
     alarm.reported_failure_class = "";
     alarm.remarks = "";
     alarm.reported_by = "";
     alarm.caller_name = "";
     alarm.caller_contact_no = "";
     //alarm.caller_time = System.currentTimeMillis();
     alarm.cso_name = "";
     alarm.dup = false;

     return alarm;
		 */
	}

	public static String processAlarmAck(long time,
			String sign_id,
			String type,
			String message){
		String seq_id = GlobalVars.getSeqNum()+"";
		String msg_type = "userack";
		message = "IW user";
		String msg = MsgParser.writeXML(seq_id,msg_type,time,sign_id,type,message);
		log.info("Processer::processAlarmAck() -> "+msg);
		return msg;
	}

	// status == true -> close
	public static Tech_Alarm_ERS getERSLinkAlarm(boolean status){
		Tech_Alarm_ERS alarm = new Tech_Alarm_ERS();


		alarm.equipmentId = "ERS_IT_CLNK";
		alarm.alarmCode = "ERS_LNK";
		alarm.detectDate = System.currentTimeMillis();
		alarm.failure_class = "ERS_LNK";
		if (status) {
			alarm.status = "2"; //close -> link up
			alarm.clearDate = System.currentTimeMillis();
		}
		else{
			alarm.status = "1"; //open  -> link down
		}

		alarm.problem_code = "ERS_LNK";


		// set default values
		alarm.alarm_id = "";
		alarm.userId = "";
		//alarm.zoneId = 7; // ERS Zone ID
		// T_Alarm.ackDate = System.currentTimeMillis();

		alarm.freeText = "";
		alarm.desc = "";
		alarm.UMH_send_flag = "";
		//alarm.report_time = System.currentTimeMillis();
		alarm.work_order_priority = 0;
		alarm.reported_failure_class = "";
		alarm.remarks = "";
		alarm.reported_by = "";
		alarm.caller_name = "";
		alarm.caller_contact_no = "";
		//alarm.caller_time = System.currentTimeMillis();
		alarm.cso_name = "";
		alarm.dup = false;

		return alarm;

	}

	private static long convertTime(String time) {
		try {
			int year = Integer.parseInt(time.substring(0, 4));
			int month = Integer.parseInt(time.substring(4, 6));
			int day = Integer.parseInt(time.substring(6, 8));
			int hour = Integer.parseInt(time.substring(8, 10));
			int min = Integer.parseInt(time.substring(10, 12));
			int second = Integer.parseInt(time.substring(12, 14));
			Calendar cal = Calendar.getInstance();

			cal.set(year, month - 1, day, hour, min, second);
			return cal.getTimeInMillis();

		}
		catch (Exception e) {
			log.info("Processer::convertTime(" + time + ") fail, ",e);
			return System.currentTimeMillis();
		}

	}

	public static String convertTime(long time){
		String[] ids = TimeZone.getAvailableIDs(+8 * 60 * 60 * 1000);
		SimpleTimeZone pdt = new SimpleTimeZone(+8 * 60 * 60 * 1000, ids[0]);
		//ver 0.2
		//pdt.setStartRule(Calendar.APRIL, 1, Calendar.SUNDAY, 2 * 60 * 60 * 1000);
		//pdt.setEndRule(Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * 60 * 60 * 1000);

		Calendar calendar = new GregorianCalendar(pdt);
		calendar.setTimeInMillis(time);
		int year = calendar.get(Calendar.YEAR);
		int month = calendar.get(Calendar.MONTH)+1;
		int day = calendar.get(Calendar.DAY_OF_MONTH);
		int hour = calendar.get(Calendar.HOUR_OF_DAY);
		int min = calendar.get(Calendar.MINUTE);
		int sec = calendar.get(Calendar.SECOND);

		String value = appendTime(year) +
		appendTime(month) +
		appendTime(day) +
		appendTime(hour) +
		appendTime(min) +
		appendTime(sec);

		return value;

	}

	private static String appendTime(int value){
		if(value < 10)
			return "0"+value;
		else
			return value+"";
	}

	private static Tech_Alarm_ERS setDefaultValue(Tech_Alarm_ERS alarm, boolean _closed){
		// set default values
		alarm.alarm_id = "";
		alarm.userId = "";

		if(_closed)
			alarm.clearDate = System.currentTimeMillis(); // for closed alarm only

		alarm.freeText = "";
		alarm.desc = "";
		alarm.UMH_send_flag = "";
		//alarm.report_time = System.currentTimeMillis();
		alarm.work_order_priority = 0;
		alarm.reported_failure_class = "";
		alarm.remarks = "";
		alarm.reported_by = "";
		alarm.caller_name = "";
		alarm.caller_contact_no = "";
		//alarm.caller_time = System.currentTimeMillis();
		alarm.cso_name = "";
		alarm.dup = false;
		return alarm;

	}

	private static Tech_Alarm_ERS setAlarmValue(Tech_Alarm_ERS alarm,
			String msg,
			String sign_id){
		long time;

		try {
			//time = Long.parseLong(MsgParser.getTime(msg));
			time = convertTime(MsgParser.getTime(msg));
		}
		catch (NumberFormatException e) {
			time = System.currentTimeMillis();
		}

		//values passed from ERS
		alarm.detectDate = time; // from ERS
		alarm.failure_class = "";
		alarm.equipmentId = sign_id; // from ERS
		alarm.status = "2"; //close

		return alarm;

	}






}