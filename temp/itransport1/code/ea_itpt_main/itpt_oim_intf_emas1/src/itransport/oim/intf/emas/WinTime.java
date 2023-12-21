package itransport.oim.intf.emas;

import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

public class WinTime {
	private static Logger log = Logger.getLogger(WinTime.class);

	private native static void setTime(int yyyy, int mon, int day, int hh, int mm, int ss);

	private static boolean _loaded = false;

	public static void setLocalTime(int yyyy, int mon, int day, int hh, int mm, int ss)
			throws java.lang.UnsatisfiedLinkError {
		if (!_loaded) {
			// WinTime.dll must exists in path dir, for exampel in JAVA_HOME/bin/
			System.loadLibrary("WinTime");
			_loaded = true;
		}
		if (_loaded) {
			setTime(yyyy, mon, day, hh, mm, ss);
		}
	}

	public WinTime() {
	}

	// customized sokenizer, to seperate string into array
	private static String[] getLines(String s) {
		List<String> list = new LinkedList<String>();
		StringBuffer sb = new StringBuffer("");
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (c != ',') {
				sb.append(c);
			} else { // a new line (maybe empty)
				list.add(sb.toString());
				sb = new StringBuffer();
			}
		}
		return list.toArray(new String[0]);
	}

//	public static void main(String[] args) {
//		//decrease time to multiple of 5min
//		long five_min=System.currentTimeMillis()/(1000*60*5);
//		long time=1000*60*5*five_min;
//
//		String stemp = ",,,";
//		String[] temp = getLines(stemp);
//
//		//try treemap
//		Map map = new TreeMap();
//		map.put(new Integer(3), "three");
//		map.put(new Integer(1), "one");
//		map.put(new Integer(30), "thirty");
//		map.put(new Integer(13), "thirteen");
//		map.put(new Integer(4), "four");
//		String[] result = (String[]) map.values().toArray(new String[0]);
//		Iterator it=map.entrySet().iterator();
//		while(it.hasNext()){
//			Map.Entry entry=(Map.Entry)it.next();
//			Integer i=(Integer)entry.getKey();
//			String v=(String)entry.getValue();
//			System.out.println("Key="+i+", Value="+v);
//		}
//
//		java.util.Calendar c = new java.util.GregorianCalendar();
//		TimeZone tz = TimeZone.getTimeZone("GMT");
//		c.setTimeZone(tz);
//
//		Properties p = System.getProperties();
//		it = p.entrySet().iterator();
//		while (it.hasNext()) {
//			Map.Entry en = (Map.Entry) it.next();
//			System.out.println(en.getKey().toString() + "," + en.getValue());
//		}
//		//to see what is time of 0 (zero) (answer: 01/01/1970 08:00)
//		Date dt = c.getTime();
//		dt.setTime(0);
//		System.out.println(dt.toString());
//
//		//to see if time of 1/1/1970 08:00 changed to 0 (yes)
//		SimpleDateFormat format2 = new SimpleDateFormat("dd_MM_yyyy"); // HH:mm");
//		try {
//			Date d1970 = format2.parse("01_01_1970"); // 08:00");
//			System.out.println(d1970.toString() + "," + d1970.getTime());
//
//			System.out.println(format2.format(d1970));
//
//		}
//		catch (ParseException e) {
//			log.error(e);
//		}
//
//		int y = c.get(c.YEAR);
//		int m = c.get(c.MONTH);
//		int d = c.get(c.DAY_OF_MONTH);
//		int h = c.get(c.HOUR_OF_DAY);
//		int min = c.get(c.MINUTE);
//		int s = c.get(c.SECOND);
//		WinTime.setLocalTime(y, m, d, h, min, s);
//	}
}
