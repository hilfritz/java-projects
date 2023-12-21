package itransport.oim.intf.emas;

import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.EMASTrafficMeasure;

/**
 * <p>
 * Title: EMAS Interface
 * </p>
 * <p>
 * Description: The buffer to hold all msg come from EMAS (except PMCS and RT
 * attribute)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class MsgBuffer {
	private static Logger log = Logger.getLogger(MsgBuffer.class);

	private static List<EMASTrafficMeasure> alMeasure = new LinkedList<EMASTrafficMeasure>();
	private static GuardedQueue _buffer = new GuardedQueue(Configs.getMSG_BUFFER_SIZE());

	private static int getMeasureNum() {
		synchronized (alMeasure) {
			return alMeasure.size();
		}
	}

	public static void reset() {
		_buffer.clear();
		GlobalVars.resetNumOther();
		synchronized (alMeasure) {
			alMeasure.clear();
		}
	}

	public static void put(String msg) {
		_buffer.put(msg);
		GlobalVars.incNumOther();
	}

	public static void start() {
		Thread d = new Thread("MsgBuffer") {
			@Override
			public void run() {
				log.debug("MsgBuffer starts");
				while (!GlobalVars.exit) {
					String msg = (String) _buffer.get(); // block until msg got
					GlobalVars.decNumOther();

					if (msg == null) {
						log.info("MsgBuffer, msg=null");
						continue; // a null msg gives a chance to exit block and check GlobalVars.exit
					}
					try {
						log.info("MsgBuffer, send to OIE, msg=" + msg);
						sendToOIE(msg);
					} catch (org.omg.CORBA.DATA_CONVERSION e) {
						log.error(e);
					} catch (Exception e) {
						log.error("MsgBuffer, Exception Caught, msg=" + msg, e);
						// SocketWrapper.setReady(false);
					}
				} // while(true)
				log.debug("MsgBuffer ends");
			} // run()
		};
		d.start();
	}

	private static void sendToOIE(String s) throws WrongMsgTypeException, Exception {
		int type = MsgParser.getType(s);
		int numOther = GlobalVars.getNumOther();

		// call corresponding corba function if necessary
		try {
			// any msg, we set time
			GlobalVars.lastMsgArriveTime = System.currentTimeMillis();
			switch (type) {
			case MsgParser.Ping: // do nothing
				log.info("EM=>IT: Ping from EMAS " + numOther);
				break;
			case MsgParser.Time: // to modify system time--Changed to ignore, May 11, 2005
				log.info("EM=>IT: Time msg, ignored " + numOther);// Modify System Time:" + s);
				// Time_Msg(s);
				break;
			case MsgParser.RT_Attribute_Initialization_Request:
				log.info("EM=>IT: RT attr init request, do nothing " + numOther);
				break;
			case MsgParser.RT_Attribute_Value:
				log.info("EM=>IT: RT attr " + numOther);
				RTAttributeBuffer.put(s);
				break;
			case MsgParser.End_of_RT_attribute_Value_Initialization:
				log.info("EM=>IT: End of RT attr " + numOther);
				RTAttributeBuffer.put(s);
				PMCSBuffer.put(s);
				break;
			case MsgParser.Traffic_Alert:
				log.info("EM=>IT: Traffic alert " + numOther);
				Traffic_Alert(s);
				break;
			case MsgParser.Technical_Alarm:
				log.info("EM=>IT: Tech alarm " + numOther);
				Technical_Alarm(s);
				break;
			case MsgParser.Acknowledge_Remote_Control_from_FELS:
				log.info("EM=>IT: FELS Ack " + numOther);
				Acknowledge_Remote_Control_from_FELS(s);
				break;
			case MsgParser.Acknowledge_Remote_Control_from_EMAS:
				log.info("EM=>IT: CCS Ack " + numOther);
				Acknowledge_Remote_Control_from_EMAS(s);
				break;
			case MsgParser.One_Min_Traffic_Measures:// 13
				log.info("EM=>IT: 1min measure " + numOther + ", measure num=" + getMeasureNum());
				One_Min_Traffic_Measures(s);
				break;
			case MsgParser.End_of_One_min_Traffic_Measures_Transmission:
				log.info("EM=>IT: 1min measure end" + numOther);
				End_of_One_min_Traffic_Measures_Transmission(s);
				break;
			case MsgParser.PMCS_Measure:
				log.info("EM=>IT: PMCS " + numOther);
				PMCSBuffer.put(s);
				break;
			case MsgParser.Travel_Time:
				log.info("EM=>IT: Travel time, send to OIE " + numOther);
				Travel_Time(s);
				break;
			case MsgParser.Traffic_Level:
				log.info("EM=>IT: Traffic level, do nothing " + numOther);
				// Traffic_Level(s);
				break;
			case MsgParser.Avalanche_Filtering_Acknowledgement:
				log.info("EM=>IT: Avalanche filter Ack " + numOther);
				Avalanche_Filtering_Acknowledgement(s);
				break;
			case MsgParser.CLAID_Control_Acknowledgement:
				log.info("EM=>IT: CLAID Ack " + numOther);
				CLAID_Control_Acknowledgement(s);
				break;
			case MsgParser.APSTART_MESSAGE: // =25;
				log.info("EM=>IT: AP start " + numOther);
				APSTART_MESSAGE(s);
				break;
			case MsgParser.REMOTE_CONTROL_REQUEST_MESSAGE: // =26;
				log.info("EM=>IT: AP RC " + numOther);
				REMOTE_CONTROL_REQUEST_MESSAGE(s);
				break;
			case MsgParser.FAX_REQUEST_MESSAGE: // =27;
				log.info("EM=>IT: AP fax " + numOther);
				FAX_REQUEST_MESSAGE(s);
				break;
			case MsgParser.PAGING_REQUEST_MESSAGE: // =28;
				log.info("EM=>IT: APpaging " + numOther);
				PAGING_REQUEST_MESSAGE(s);
				break;
			case MsgParser.PHONE_REQUEST_MESSAGE: // =29;
				log.info("EM=>IT: AP phone " + numOther);
				PHONE_REQUEST_MESSAGE(s);
				break;
			case MsgParser.APEND_MESSAGE: // =30;
				log.info("EM=>IT: AP end " + numOther);
				APEND_MESSAGE(s);
				break;
			// case MsgParser.RQACKNOWLEDGE_MESSAGE: //=31;corba client won't get this msg
			// break;
			default:
				log.warn("EM=>IT: Unknown msg " + numOther);
				throw new WrongMsgTypeException("Wrong msg got, msg=" + s);
			}
		} catch (Exception e) {
			throw e;
		}
	}

	private static void Traffic_Alert(String s) throws Exception {
		try {
			String[] cmd = MsgParser.parseMsg(s);
			// cmd[4] should be:dd/mm/yyyy, cmd[5] should be:hh:mm:ss
			long datetime = MsgParser.parseDate(cmd[4], cmd[5]);
			CorbaClientOI.EO_Traffic_Alert(datetime, cmd[6], cmd[7], cmd[8]);
		} catch (Exception e) {
			throw e;
		}
	}

	private static void Technical_Alarm(String s) throws Exception {
		try {
			String[] cmd = MsgParser.parseMsg(s);
			long datetime = MsgParser.parseDate(cmd[4], cmd[5]);
			String alarmCode = cmd[7];
			CorbaClientOI.EO_Technical_Alarm(datetime, cmd[6], alarmCode, cmd[8]);
		} catch (Exception e) {
			throw e;
		}
	}

	private static void Acknowledge_Remote_Control_from_FELS(String s) throws Exception {
		try {
			String[] cmd = MsgParser.parseMsg(s);
			short ackcodeFELS = MsgParser.parseShort(cmd[5]);
			// change emas control id (cmd[4]) to oi control id
			String cmd_id = Control_ID_Mapping.changeBackToOIID(cmd[4]);
			CorbaClientOI.EO_Remote_Control_FELS_ACK(cmd_id, ackcodeFELS);
		} catch (Exception e) {
			throw e;
		}
	}

	private static void Acknowledge_Remote_Control_from_EMAS(String s) throws Exception {
		try {
			String[] cmd = MsgParser.parseMsg(s);
			short ackcodeEMAS = MsgParser.parseShort(cmd[5]);
			// change emas control id (cmd[4]) to oi control id
			String cmd_id = Control_ID_Mapping.changeBackToOIID(cmd[4]);
			CorbaClientOI.EO_Remote_Control_CCS_ACK(cmd_id, ackcodeEMAS);
		} catch (Exception e) {
			throw e;
		}
	}

	private static void One_Min_Traffic_Measures(String s) throws Exception {
		try {
			String[] cmd = MsgParser.parseMsg(s);
			EMASTrafficMeasure tm = MsgParser.parseTrafficMeasure(cmd);
			synchronized (alMeasure) {
				alMeasure.add(tm);
			}
		} catch (Exception e) {
			throw e;
		}

	}

	private static void End_of_One_min_Traffic_Measures_Transmission(String s) throws Exception {
		EMASTrafficMeasure[] sequence = null;
		String[] cmd = MsgParser.parseMsg(s);

		synchronized (alMeasure) {
			sequence = alMeasure.toArray(new EMASTrafficMeasure[0]);
			alMeasure.clear();
		}

		try {
			CorbaClientOI.EO_Traffic_Measure(cmd[6], sequence);
		} catch (Exception e) {
			throw e;
		}
	}

//	private static void Time_Msg(String s) throws WrongMsgFormatException {
//		//to modify system time
//		SimpleDateFormat winDateFormat = new SimpleDateFormat("dd/MM/yyyy");
//		SimpleDateFormat winTimeFormat = new SimpleDateFormat("HH:mm:ss");
//
//		SimpleDateFormat unixTimeFormat = new SimpleDateFormat("MMddHHmmyyyy.ss");
//
//		String[] cmd = MsgParser.parseMsg(s);
//		if (cmd.length != 6) {
//			throw new WrongMsgFormatException("Time Msg Format Wrong");
//		}
//		long date = MsgParser.parseDate(cmd[4], cmd[5]);
//		Date d = new Date(date);
//
//		String osName = System.getProperty("os.name");
//		log.info("OS Name:" + osName);
//
//		try {
//			if (osName.equalsIgnoreCase("SunOS")) { //solaris
//				String unixDate = unixTimeFormat.format(d);
//				Process proc = Runtime.getRuntime().exec("date " + unixDate);
//				log.info("After Changing date: " + new Date());
//			}
//			else { //windows system
//				Calendar c = GregorianCalendar.getInstance();
//				c.setTime(d);
//				//        //call native API, please make sure the WinTime.dll can be found in path
//				//        try{
//				//          log.info("Use native API to ajust system time");
//				//          WinTime.setLocalTime(c.get(c.YEAR), c.get(c.MONTH),
//				//                               c.get(c.DAY_OF_MONTH), c.get(c.HOUR_OF_DAY),
//				//                               c.get(c.MINUTE), c.get(c.SECOND));
//				//        }
//				//        catch(UnsatisfiedLinkError e){
//				//          log.info("Cannot load WinTime.dll, please make sure it can be found in path.");
//				log.info("To Use cmd /c date  and cmd /c time to ajust system time");
//
//				String winDate = winDateFormat.format(d);
//				String winTime = winTimeFormat.format(d);
//
//				Process proc = Runtime.getRuntime().exec("cmd /c date " + winDate);
//				proc = Runtime.getRuntime().exec("cmd /c time " + winTime);
//				//        }
//			}
//		}
//		catch (IOException e) {
//			log.error(e);
//		}
//	}

	// private static void Traffic_Level(String s) throws Exception {
	// String[] cmd = MsgParser.parseMsg(s);
	// //cmd 0--length,1--type,2--sender,3--receiver,4--date, 5--time
	// //6--counting station id, 7--traffic level (number of occupy rate),
	// //8--traffic level (nubmer based on speed)
	// if (cmd.length != 9) {
	// throw new WrongMsgFormatException("Travel Time Msg Error");
	// }
	// MsgParser.parseDate(cmd[4], cmd[5]);
	// int traffic_level1 = MsgParser.parseInt(cmd[7]);
	// int traffic_level2 = MsgParser.parseInt(cmd[8]);
	// }
	//
	// private static void Travel_Time(String s) throws Exception {
	// String[] cmd = MsgParser.parseMsg(s);
	// //cmd 0--length,1--type,2--sender,3--receiver,4--date, 5--time
	// //6--dsc, 7--travel time (in minute), 8--delay (in minutes)
	// if (cmd.length != 9) {
	// throw new WrongMsgFormatException("Travel Time Msg Error");
	// }
	// MsgParser.parseDate(cmd[4], cmd[5]);
	// int travel_time = MsgParser.parseInt(cmd[7]);
	// int delay = MsgParser.parseInt(cmd[8]);
	//
	// }

	private static void Avalanche_Filtering_Acknowledgement(String s) throws Exception {
		String[] cmd = MsgParser.parseMsg(s);
		try {
			// change emas control id (cmd[4]) to oi control id
			String cmd_id = Control_ID_Mapping.changeBackToOIID(cmd[4]);
			CorbaClientOI.EO_Avalanche_Filtering_ACK(cmd_id, MsgParser.parseShort(cmd[5]));
		} catch (Exception e) {
			throw e;
		}
	}

	private static void CLAID_Control_Acknowledgement(String s) throws Exception {
		String[] cmd = MsgParser.parseMsg(s);
		short ackcode = MsgParser.parseShort(cmd[5]);
		try {
			// change emas control id (cmd[4]) to oi control id
			String cmd_id = Control_ID_Mapping.changeBackToOIID(cmd[4]);
			CorbaClientOI.EO_CLAID_Control_ACK(cmd_id, ackcode);
		} catch (Exception e) {
			throw e;
		}
	}

	private static void APSTART_MESSAGE(String s) throws Exception {
		String[] cmd = MsgParser.parseMsg(s);
		int apID = MsgParser.parseInt(cmd[4]);
		int elsID = MsgParser.parseInt(cmd[5]);
		short numControl = MsgParser.parseShort(cmd[6]);
		short numFax = MsgParser.parseShort(cmd[7]);
		short numPaging = MsgParser.parseShort(cmd[8]);
		short numPhone = MsgParser.parseShort(cmd[9]);

		CorbaClientOI.EO_AP_Start(elsID, apID, numControl, numFax, numPaging, numPhone);
	}

	private static void REMOTE_CONTROL_REQUEST_MESSAGE(String s) throws Exception {

		String[] cmd = MsgParser.parseMsg(s);
		int apID = MsgParser.parseInt(cmd[4]);
		int elsID = MsgParser.parseInt(cmd[5]);
		String requestID = cmd[6];
		String equipInst = cmd[7];
		String attr = cmd[8];
		String v = cmd[9];

		CorbaClientOI.EO_AP_Ctrl_Msg(elsID, apID, requestID, equipInst, attr, v);
	}

	private static void FAX_REQUEST_MESSAGE(String s) throws Exception {

		String[] cmd = MsgParser.parseMsg(s);
		int apID = MsgParser.parseInt(cmd[4]);
		int elsID = MsgParser.parseInt(cmd[5]);
		String requestID = cmd[6];
		String firstName = cmd[7];
		String lastName = cmd[8];
		String groupName = cmd[9];
		String faxNumber = cmd[10];

		CorbaClientOI.EO_AP_Fax_Msg(elsID, apID, requestID, firstName, lastName, groupName, faxNumber);
	}

	private static void PAGING_REQUEST_MESSAGE(String s) throws Exception {
		String[] cmd = MsgParser.parseMsg(s);
		int apID = MsgParser.parseInt(cmd[4]);
		int elsID = MsgParser.parseInt(cmd[5]);
		String requestID = cmd[6];
		String firstName = cmd[7];
		String lastName = cmd[8];
		String pagerNumber = cmd[9];
		String msg = cmd[10];

		CorbaClientOI.EO_AP_Pager_Msg(elsID, apID, requestID, firstName, lastName, pagerNumber, msg);

	}

	private static void PHONE_REQUEST_MESSAGE(String s) throws Exception {

		String[] cmd = MsgParser.parseMsg(s);
		int apID = MsgParser.parseInt(cmd[4]);
		int elsID = MsgParser.parseInt(cmd[5]);
		String requestID = cmd[6];
		String firstName = cmd[7];
		String lastName = cmd[8];
		String phoneNumber = cmd[9];
		String groupName = cmd[10];

		CorbaClientOI.EO_AP_Phone_Msg(elsID, apID, requestID, firstName, lastName, phoneNumber, groupName);
	}

	private static void APEND_MESSAGE(String s) throws Exception {
		String[] cmd = MsgParser.parseMsg(s);
		int apID = MsgParser.parseInt(cmd[4]);
		int elsID = MsgParser.parseInt(cmd[5]);
		CorbaClientOI.EO_AP_End(elsID, apID);
	}

	public static void Travel_Time(String s) throws Exception {
		try {
			String[] cmd = MsgParser.parseMsg(s);

			long datetime = MsgParser.parseDate(cmd[4], cmd[5]);
			int ODID = Integer.parseInt(cmd[6]);
			int travelTime = Integer.parseInt(cmd[7]);
			int delay = Integer.parseInt(cmd[8]);

			itransport.TravelTimeData data = new itransport.TravelTimeData(ODID, (byte) travelTime, (byte) 0,
					(short) delay, datetime);

			log.debug("MsgBuffer.Travel_Time. data= " + data);
			TravelTimeBuffer.add(data);
		} catch (Exception e) {
			throw e;
		}
	}

}
