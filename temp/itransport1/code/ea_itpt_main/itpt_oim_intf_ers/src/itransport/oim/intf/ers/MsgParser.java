package itransport.oim.intf.ers;

import java.util.StringTokenizer;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2007</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class MsgParser {

  private static String startTag_signid = "<signid>";
  private static String endTag_signid = "</signid>";
  private static String startTag_timestamp = "<timestamp>";
  private static String endTag_timestamp = "</timestamp>";
  private static String startTag_type = "<type>";
  private static String endTag_type = "</type>";
  private static String startTag_message = "<message>";
  private static String endTag_message = "</message>";

  public MsgParser() {
  }

  // 1 : seq_id
  // 3 : type
  // 5 : time
  public static String[] getERSData(String message) {
    StringTokenizer st = new StringTokenizer(message, "\"");

    String[] ersdata = new String[7];
    int index = 0;

    while (st.hasMoreTokens()) {
      ersdata[index] = st.nextToken();
      index++;
    }

    return ersdata;
  }

  public static String getSignID(String m) {
    StringBuffer message = new StringBuffer(m);
    String signID = "NoData";
    if (message.indexOf(startTag_signid) >= 0) {
      int start_sign = message.indexOf(startTag_signid) +
          startTag_signid.length();
      int end_sign = message.indexOf(endTag_signid);
      signID = message.substring(start_sign, end_sign);
    }
    return signID;
  }

  public static String getTime(String m) {
    StringBuffer message = new StringBuffer(m);
    String time = "NoData";
    if (message.indexOf(startTag_timestamp) >= 0) {
      int start_timestamp = message.indexOf(startTag_timestamp) +
          startTag_timestamp.length();
      int end_timestamp = message.indexOf(endTag_timestamp);
      time = message.substring(start_timestamp, end_timestamp);
    }
    return time;
  }

  public static String getType(String m) {
    StringBuffer message = new StringBuffer(m);
    String type = "NoData";
    if (message.indexOf(startTag_type) >= 0) {
      int start_type = message.indexOf(startTag_type) + startTag_type.length();
      int end_type = message.indexOf(endTag_type);
      type = message.substring(start_type, end_type);
    }
    return type;
  }

  public static String getMessage(String m) {
    StringBuffer message = new StringBuffer(m);
    String msg = "NoData";
    if (message.indexOf(startTag_message) >= 0) {
      int start_msg = message.indexOf(startTag_message) +
          startTag_message.length();
      int end_msg = message.indexOf(endTag_message);
      msg = message.substring(start_msg, end_msg);
    }
    return msg;
  }

  public static String writeXML(String seq_id, String type, long timestamp) {
    //type = "alarmack" or "statusack"
    String time = Processer.convertTime(timestamp);

    String xmlMsg = "<ersdata seq_id=\"" + seq_id +
        "\" type=\"" + type +
        "\" ts=\"" + time + "\"/>\r\n";
    return xmlMsg;
  }

  public static String writeXML(String seq_id,
                                String ersType,
                                long timestamp,
                                String sign_id,
                                String type,
                                String message) {
    //type = "userack"
    String time = Processer.convertTime(timestamp);

    String xmlMessage = "<ersdata seq_id=\"" + seq_id +
        "\" type=\"" + ersType +
        "\" ts=\"" + time + "\">" +
        "<signid>" + sign_id + "</signid>" +
        "<type>" + type + "</type>" +
        "<message>" + message + "</message>" +
        "</ersdata>\r\n";
    return xmlMessage;
  }

}