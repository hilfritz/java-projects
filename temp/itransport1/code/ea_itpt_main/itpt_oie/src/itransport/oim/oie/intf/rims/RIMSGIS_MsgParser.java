package itransport.oim.oie.intf.rims;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

import itransport.structPoint;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class parses formated string comes from RIMSGIS into
 * structured data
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
class WrongMsgFormatException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public WrongMsgFormatException(String s) {
		super(s);
	}
}

public class RIMSGIS_MsgParser {
	// parse a string which seperated by "|"
	private static String[] parse(String s) {
		List<String> list = new LinkedList<String>();
		StringBuffer sb = new StringBuffer("");

		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) != '|') {
				sb.append(s.charAt(i));
			} else { // a section ends and a new section begins
				list.add(sb.toString());
				sb = new StringBuffer("");
			}
		}

		if (sb.length() > 0) { // this string must not ends with "|"
			list.add(sb.toString());
		}
		return list.toArray(new String[0]);
	}

	// parse a string which consists Name=Value, which seperated by "|"
	public static Map<String, String> parsePairs(String msg) throws WrongMsgFormatException {
		msg.trim();
		String[] msgs = parse(msg);
		Map<String, String> map = new HashMap<String, String>();

		for (int i = 0; i < msgs.length; i++) {
			int index = msgs[i].indexOf("=");
			if (index != -1) {
				String key = msgs[i].substring(0, index);
				String value = msgs[i].substring(index + 1);
				map.put(key, value);
			} else {
				throw new WrongMsgFormatException("= Missed, Msg=" + msgs[i]);
			}
		}
		return map;
	}

	public static itransport.structPoint[] parsePoints(String msg) throws WrongMsgFormatException {
		msg = msg.trim().substring(1, msg.length() - 1);

		msg = msg.replace('(', '|');
		msg = msg.replace(')', '|');
		msg = msg.replace(',', '|');

		StringTokenizer st = new StringTokenizer(msg, "|");
		List<structPoint> list = new LinkedList<structPoint>();
		while (st.hasMoreTokens()) {
			try {
				double x = Double.parseDouble(st.nextToken());
				double y = Double.parseDouble(st.nextToken());
				list.add(new itransport.structPoint(x, y));
			} catch (Exception e) {
				throw new WrongMsgFormatException(e.getMessage() + ", Msg=" + msg);
			}
		}
		return list.toArray(new itransport.structPoint[0]);

	}

	public static String[] parseLayerNames(String msg) throws WrongMsgFormatException {
		msg = msg.trim().substring(1, msg.length() - 1);
		StringTokenizer st = new StringTokenizer(msg, ",");
		List<String> list = new LinkedList<String>();
		while (st.hasMoreTokens()) {
			String temp = st.nextToken();
			list.add(temp.trim());
		}
		return list.toArray(new String[0]);
	}

}
