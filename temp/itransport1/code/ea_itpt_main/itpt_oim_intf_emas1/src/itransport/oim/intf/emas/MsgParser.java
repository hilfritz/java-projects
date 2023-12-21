package itransport.oim.intf.emas;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import itransport.EMASTrafficMeasure;

/**
 * <p>
 * Title: EMAS Interface
 * </p>
 * <p>
 * Description: Parse Msg comes from EMAS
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
class WrongMsgTypeException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public WrongMsgTypeException(String s) {
		super(s);
	}
}

class WrongMsgFormatException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public WrongMsgFormatException(String s) {
		super(s);
	}
}

public class MsgParser {
	public final static int Ping = 00;
	public final static int Time = 01;
	public final static int RT_Attribute_Initialization_Request = 02;
	public final static int RT_Attribute_Value = 03;
	public final static int End_of_RT_attribute_Value_Initialization = 04;
	public final static int Traffic_Alert = 05;
	public final static int Acknowledge_Traffic_Alert = 06;
	public final static int Technical_Alarm = 07;
	public final static int Acknowledge_Technical_Alarm = 8;
	public final static int Remote_Control_Message = 9;
	public final static int Default_Remote_Control_Message = 10;
	public final static int Acknowledge_Remote_Control_from_FELS = 11;
	public final static int Acknowledge_Remote_Control_from_EMAS = 12;
	public final static int One_Min_Traffic_Measures = 13;
	public final static int End_of_One_min_Traffic_Measures_Transmission = 14;
	public final static int PMCS_Measure = 15;
	public final static int Travel_Time = 16;
	public final static int Traffic_Level = 17;
	public final static int Launching_Scenario = 18;
	public final static int Strategy_Activation = 19;
	public final static int Avalanche_Filtering = 20;
	public final static int Avalanche_Filtering_Acknowledgement = 21;
	public final static int CLAID_Control = 22;
	public final static int CLAID_Control_Acknowledgement = 23;
	public final static int APREQUEST_MESSAGE = 24;
	public final static int APSTART_MESSAGE = 25;
	public final static int REMOTE_CONTROL_REQUEST_MESSAGE = 26;
	public final static int FAX_REQUEST_MESSAGE = 27;
	public final static int PAGING_REQUEST_MESSAGE = 28;
	public final static int PHONE_REQUEST_MESSAGE = 29;
	public final static int APEND_MESSAGE = 30;
	public final static int RQACKNOWLEDGE_MESSAGE = 31;
	public final static int TRAVEL_TIME_MESSAGE = 32;
	public final static int ELS_ID_UPDATE_MESSAGE = 33;
	public final static int INVALID_MESSAGE = 100;

	private static DecimalFormat _dataFormat2 = new DecimalFormat("00"); // used to format msg type
	private static String _myMachineCode = Configs.getMyMachineCode();

	public static String getMsgHeader(int msgID) {
		return _dataFormat2.format(msgID) + _myMachineCode// sender
				+ Configs.getEMASMachineCode(); // receiver
	}

	public static short parseShort(String s) throws WrongMsgFormatException {
		if (s.equals("")) {
			return -1;
		} else {
			try {
				int temp = Integer.parseInt(s);
				return (short) temp;
			} catch (Exception e) {
				throw new WrongMsgFormatException(e.getMessage());
			}
		}
	}

	public static int parseInt(String s) throws WrongMsgFormatException {
		if (s.equals("")) {
			return -1;
		} else {
			try {
				int temp = Integer.parseInt(s);
				return temp;
			} catch (Exception e) {
				throw new WrongMsgFormatException(e.getMessage());
			}
		}
	}

	// return the count of a specific char in a string
	public static int countOf(String source, char ch) {
		int count = 0;
		for (int i = 0; i < source.length(); i++)
			if (source.charAt(i) == ch)
				count++;
		return count;
	}

	public static long parseDate(String ddmmyyyy, String hhmmss) throws WrongMsgFormatException {
		SimpleDateFormat format1 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		SimpleDateFormat format2 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Date d = null;

		try {
			d = format2.parse(ddmmyyyy + " " + hhmmss);
			return d.getTime();
		} catch (ParseException e) {
			try {
				d = format1.parse(ddmmyyyy + " " + hhmmss);
				return d.getTime();
			} catch (ParseException ex) {
				throw new WrongMsgFormatException(e.getMessage());
			}
		}
	}

	// June 09, 2004, Chen Gang, especially for alert time, must be dd/MM/yyyy
	// HH:mm:ss
	// because EMAS alert use detect time as key to remove an alert when it is acked
//  public static long parseDate_Alert(String ddmmyyyy, String hhmmss) throws
//      WrongMsgFormatException {
//    SimpleDateFormat format1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//    Date d = null;
//
//    try {
//      d = format1.parse(ddmmyyyy + " " + hhmmss);
//      return d.getTime();
//    }
//    catch (ParseException e) {
//      throw new WrongMsgFormatException(e.getMessage());
//    }
//  }
	// End of June 09, 2004, Chen Gang

//  public static long parseDate(String ddmmyyyy, String hhmmss) throws
//      WrongMsgFormatException {
//    //ddmmyyyy should be in format: dd/mm/yyyy
//    try {
//      StringTokenizer st = new StringTokenizer(ddmmyyyy, "/");
//      short DD = parseShort(st.nextToken());
//      short MM = parseShort(st.nextToken());
//      short YYYY = parseShort(st.nextToken());
//
//      //hhmmss should be in format: hh:mm:ss or hh:mm
//      st = new StringTokenizer(hhmmss, ":");
//      short hh = parseShort(st.nextToken());
//      short mm = parseShort(st.nextToken());
//      short ss = 30;
//      if (st.hasMoreTokens())
//        ss = parseShort(st.nextToken());
//
//      Calendar cal = GregorianCalendar.getInstance();
//      //month value is 0-based. e.g., 0 for Jan. so we use MM-1 to set month
//      cal.set(YYYY, MM - 1, DD, hh, mm, ss);
//      Date date = cal.getTime();
//      return date.getTime();
//    }
//    catch (Exception e) {
//      throw new WrongMsgFormatException(e.getMessage());
//    }
//  }

	public static EMASTrafficMeasure parseTrafficMeasure(String[] cmd) throws WrongMsgFormatException {
		try {
			long datetime = parseDate(cmd[4], cmd[5]);
			String stationID = cmd[6];
			int linkID = 0; // this linkID will be filled in OI Engine
			// if some measure not avaiable:
			short flow = parseShort(cmd[7]);
			short rate = parseShort(cmd[8]);
			short speed = parseShort(cmd[9]);
			short headway = parseShort(cmd[10]);
			short delay = parseShort(cmd[11]);
			short vlen = parseShort(cmd[12]);

			short class1 = parseShort(cmd[13]);
			short class2 = parseShort(cmd[14]);
			short class3 = parseShort(cmd[15]);
			short class4 = parseShort(cmd[16]);
			short class5 = parseShort(cmd[17]);

			EMASTrafficMeasure tm = new EMASTrafficMeasure(linkID, datetime, stationID, flow, rate, speed, headway,
					delay, vlen, class1, class2, class3, class4, class5);
			return tm;
		} catch (Exception ex) {
			throw new WrongMsgFormatException(ex.getMessage());
		}
	}

	public static void checkMsgLength(String len, String msg) throws WrongMsgFormatException {

		// Message length is in Hexadecimal
		int temp = Integer.parseInt(len, 16);
		if (temp != msg.length() - 4 - 2 - 2 - 2 + 1) { // 4:len, 2:type, 2:sender, 2: receiver, 1: '\n'

			// GlobalVars.trace("length wrong:"+msg);
			throw new WrongMsgFormatException("Wrong Length of Message:" + msg);
		}
	}

	public static void checkMsgReceiver(String receiver, String msg) throws WrongMsgFormatException {
		if (!receiver.equals(_myMachineCode)) {
			throw new WrongMsgFormatException("Wrong Receiver of Message:" + msg);
		}
	}

	public static String[] parseMsg(String s) throws WrongMsgFormatException {
		List<String> al = new ArrayList<String>();
		StringBuffer sb = new StringBuffer("");
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) != '|') {
				sb.append(s.charAt(i));
			} else { // a section ends and a new section begins
				al.add(sb.toString());
				sb = new StringBuffer("");
			}
		}
		if (sb.length() > 0) { // this string must not ends with "|"
			al.add(sb.toString());
		}
		String[] ret = new String[al.size() + 3];
		ret[0] = s.substring(0, 4); // msg length
		try {
			Integer.parseInt(ret[0], 16);
			ret[1] = s.substring(4, 6); // msg type of the msg
			ret[2] = s.substring(6, 8); // sender of the msg
			ret[3] = s.substring(8, 10); // receiver of the msg

			checkMsgLength(ret[0], s);
			checkMsgReceiver(ret[3], s);

			for (int i = 1; i < al.size(); i++) {
				ret[3 + i] = al.get(i);
			}
			return ret;
		} catch (Exception e) {
			throw new WrongMsgFormatException(e.getMessage() + ", Msg=" + s);
		}
	}

	public static int getType(String s) throws WrongMsgFormatException {
		try {
			// char 3-4 is msg type
			String temp = s.substring(4, 6);
			return Integer.parseInt(temp);
		} catch (Exception e) {
			throw new WrongMsgFormatException(e.getMessage());
		}
	}

	public static int getBodyLen(String s) throws WrongMsgFormatException {
		try {
			// first 3 chars are length of msg body, in Hex
			String temp = s.substring(0, 4);
			return Integer.parseInt(temp, 16);
		} catch (Exception e) {
			throw new WrongMsgFormatException(e.getMessage());
		}
	}

	public static String getSender(String s) {
		// char 5-6 is sender
		return s.substring(6, 8);
	}

	public static String getReceiver(String s) {
		// char 7-8 is receiver
		return s.substring(8, 10);
	}

	public static boolean isPingMsg(String s) throws WrongMsgFormatException {
		int type = MsgParser.getType(s);
		return (MsgParser.Ping == type);
	}

	public static boolean isTimeMsg(String s) throws WrongMsgFormatException {
		int type = MsgParser.getType(s);
		return (type == MsgParser.Time);
	}

	public static boolean isRTAttributeValueMsg(String s) throws WrongMsgFormatException {
		int type = MsgParser.getType(s);
		return (type == MsgParser.RT_Attribute_Value);
	}

	public static boolean isPMCSMeasureMsg(String s) throws WrongMsgFormatException {
		int type = MsgParser.getType(s);
		return (type == MsgParser.PMCS_Measure);
	}

	public static boolean isEndofRTAttributeValueInitMsg(String s) throws WrongMsgFormatException {
		int type = MsgParser.getType(s);
		return (type == MsgParser.End_of_RT_attribute_Value_Initialization);
	}

	// valid char in emas msg: 9(\t),10(\n), 13(\r) and 32-127
//  private static boolean invalidChars(String s){
//    byte[] b=s.getBytes();
//    for(int i=0;i<b.length;i++)
//      if(( b[i]<32 || b[i]>127 ) && !(b[i]==9 || b[i]==10 || b[i]==13) )
//        return true;
//    return false;
//  }

	// return true if invalid char in emas msg: not one of 9(\t),10(\n), 13(\r) and
	// 32-127
//  private static boolean invalidChars(String s){
//    for(int i=0;i<s.length();i++){
//      char temp = s.charAt(i);
//      if((temp>=(char)0x0020) && (temp<(char)0x007F)
//           || temp == (char)0x0009 || temp==(char)0x000A || temp == (char)0x000D)
//          continue;
//      else
//        return true;
//    }
//    return false;
//  }
//
//  //remove invalid msg in list and return these invalid msg as a string[]
//  public static String[] removeInvalidMsg(List data){
//    List ret=new LinkedList();
//    Iterator it=data.iterator();
//    while(it.hasNext()){
//      String msg=(String)it.next();
//      if(MsgParser.invalidChars(msg)){
//        it.remove();
//        ret.add(msg);
//      }
//    }
//    return (String[])ret.toArray(new String[0]);
//  }

//  public static void main(String[] args) {
//    long cur=System.currentTimeMillis();
//    for(int i=0;i<10000;i++){
//      try {
//        parseDate("30122004", "23:59:01");
//      }
//      catch (WrongMsgFormatException ex2) {
//      }
//    }
//    System.out.println("Parse Time="+(System.currentTimeMillis()-cur));
//
//    String fname = "../nouse.txt";
//    java.io.FileWriter fwriter = null;
//
//    try {
//      fwriter = new java.io.FileWriter(fname);
//      fwriter.write("0");
//
//    }
//    catch (java.io.IOException e) {
//      e.printStackTrace();
//    }
//    finally {
//      try {
//        fwriter.close();
//      }
//      catch (java.io.IOException e) {
//        e.printStackTrace();
//      }
//    }
//
//    try {
//      fwriter = new java.io.FileWriter(fname);
//      fwriter.write("1");
//
//    }
//    catch (java.io.IOException e) {
//      e.printStackTrace();
//    }
//    finally {
//      try {
//        fwriter.close();
//      }
//      catch (java.io.IOException e) {
//        e.printStackTrace();
//      }
//    }
//
//
//
//
//    byte[] b=new byte[256];
//    for(int i=0;i<b.length;i++)
//      b[i]=(byte)i;
//    String s=new String(b);
//    for(int i=0;i<s.length();i++){
//      char temp=s.charAt(i);
//      if((temp>=(char)0x0020) && (temp<(char)0x007F)
//           || temp == (char)0x0009 || temp==(char)0x000A || temp == (char)0x000D)
//        System.out.println("valid char="+temp);
//      else
//        System.out.println("invalid char"+i+","+temp);
//    }
//
//
//    Calendar cal=Calendar.getInstance();
//    Date dt=cal.getTime();
//    System.out.println(dt.getTime());
//    try {
//      Thread.sleep(30);
//    }
//    catch (InterruptedException ex1) {
//    }
//    System.out.println(dt.getTime());
//
//    dt=Calendar.getInstance().getTime();
//    System.out.println(dt.getTime());
//    System.out.println(System.currentTimeMillis());
//
//    SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy|HH:mm:ss");
//    long d = 0L; //14/10/2002 10:08
//    try {
//      d = parseDate("14/10/2002", "10:08"); //"23/09/2003","1:12:23");
//    }
//    catch (WrongMsgFormatException ex) {
//      System.out.println(ex.getMessage());
//    }
//    System.out.println(new Date(d).toString());
//    System.out.println("After format:" + f.format(new Date(d)));
//  }
}
