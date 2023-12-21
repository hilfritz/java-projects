package itransport.oim.intf.emas;

import java.io.IOException;
import java.util.Properties;

import org.apache.log4j.Logger;

import itransport.utils.PropertiesUtil;

/**
 * <p>
 * Title: EMAS Interface
 * </p>
 * <p>
 * Description: Interface between EMAS and OI engine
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

public class Configs {
	private static Logger log = Logger.getLogger(Configs.class);
	private final static int C_PERIO_CHECK = 30; // 30 seconds
	private final static int C_TIMEOUT_CHECK = 30; // 30 seconds

	private final static int C_DELAY_STDBY = 300; // 300 seconds
	private final static int C_PERIO_HORO = 36000; // seconds
	private final static int C_PERIO_CONNECT = 30; // 30 seconds

	private final static int C_TIMEOUT_ACK_CC = 30; // 30 seconds
	private final static int C_TIMEOUT_ACK_FE = 30; // 30 seconds

	private final static int DEFAULT_RT_ATTRIBUTE_BUFFER_SIZE = 5000;
	private final static int DEFAULT_RT_ATTRIBUTE_BATCH_SIZE = 100;

	private final static int DEFAULT_PMCS_BUFFER_SIZE = 5000;
	private final static int DEFAULT_PMCS_BATCH_SIZE = 100;
	private final static int Default_To_EMAS_Queue_Buffer_SIZE = 1000;

	private static Properties _p = new Properties();

	private static int parseInt(String value, int defaultValue) {
		try {
			return Integer.parseInt(value);
		} catch (Exception e) {
			log.error("Error, default value will be used. error msg:", e);
			return defaultValue;
		}
	}

	public static int getMain_Thread_Sleep_Time() {
		String temp = _p.getProperty("Main_Thread_Sleep_Time");
		return parseInt(temp, 8);
	}

	public static int getC_PERIO_CHECK() {
		String temp = _p.getProperty("C_PERIO_CHECK");
		return parseInt(temp, C_PERIO_CHECK);
	}

	public static int getC_TIMEOUT_CHECK() {
		String temp = _p.getProperty("C_TIMEOUT_CHECK");
		return parseInt(temp, C_TIMEOUT_CHECK);
	}

	public static int getC_DELAY_STDBY() {
		String temp = _p.getProperty("C_DELAY_STDBY");
		return parseInt(temp, C_DELAY_STDBY);
	}

	public static int getC_PERIO_HORO() {
		String temp = _p.getProperty("C_PERIO_HORO");
		return parseInt(temp, C_PERIO_HORO);
	}

	public static int getC_PERIO_CONNECT() {
		String temp = _p.getProperty("C_PERIO_CONNECT");
		return parseInt(temp, C_PERIO_CONNECT);
	}

	public static int getC_TIMEOUT_ACK_CC() {
		String temp = _p.getProperty("C_TIMEOUT_ACK_CC");
		return parseInt(temp, C_TIMEOUT_ACK_CC);
	}

	public static int getC_TIMEOUT_ACK_FE() {
		String temp = _p.getProperty("C_TIMEOUT_ACK_FE");
		return parseInt(temp, C_TIMEOUT_ACK_FE);
	}

	public static String getEMASAddress() {
		return _p.getProperty("EMASAddress");
	}

	public static int getEMASPort() {
		String port = _p.getProperty("EMASPort");
		return Integer.parseInt(port);
	}

	public static String getNameServerAddress() {
		String host = System.getProperty("NameServerAddress");
		if (host == null) {
			host = _p.getProperty("NameServerAddress");
		}
		return host;
	}

	public static String getNameServerPort() {
		String port = System.getProperty("NameServerPort");
		if (port == null) {
			port = _p.getProperty("NameServerPort");
		}
		return port;
	}

	public static String getMyMachineCode() {
		return _p.getProperty("MyMachineCode");
	}

	public static String getEMASMachineCode() {
		return _p.getProperty("EMASMachineCode");
	}

	public final static String getProjectContextName() {
		return _p.getProperty("ProjectContextName");
	}

	public final static String getEMASContextName() {
		return _p.getProperty("EMASContextName");
	}

	public final static String getOIEMASInterfaceName() {
		return _p.getProperty("OIEMASInterfaceName");
	}

	public final static String getOIContextName() {
		return _p.getProperty("OIContextName");
	}

	public final static String getEMASOIInterfaceName() {
		return _p.getProperty("EMASOIInterfaceName");
	}

	public static String getORBInitRef() {
		String host = getNameServerAddress();
		String port = getNameServerPort();
		return "NameService=corbaloc:iiop:" + host + ":" + port + "/NameService";
	}

	public static int getRT_ATTRIBUTE_BUFFER_SIZE() {
		String s = _p.getProperty("RT_ATTRIBUTE_BUFFER_SIZE");
		return parseInt(s, DEFAULT_RT_ATTRIBUTE_BUFFER_SIZE);
	}

	public static int getRT_ATTRIBUTE_BATCH_SIZE() {
		String s = _p.getProperty("RT_ATTRIBUTE_BATCH_SIZE");
		return parseInt(s, DEFAULT_RT_ATTRIBUTE_BATCH_SIZE);
	}

	public static int getPMCS_BUFFER_SIZE() {
		String s = _p.getProperty("PMCS_BUFFER_SIZE");
		return parseInt(s, DEFAULT_PMCS_BUFFER_SIZE);
	}

	public static int getPMCS_BATCH_SIZE() {
		String s = _p.getProperty("PMCS_BATCH_SIZE");
		return parseInt(s, DEFAULT_PMCS_BATCH_SIZE);
	}

	public static int getTo_EMAS_Queue_Buffer_SIZE() {
		String s = _p.getProperty("To_EMAS_Queue_Buffer_SIZE");
		return parseInt(s, Default_To_EMAS_Queue_Buffer_SIZE);
	}

	private Configs() {
	}

	public static boolean loadProperties(String fileName) {
		try {
			PropertiesUtil.initApplicationProperties(fileName, _p);
			return true;
		} catch (IOException e) {
			log.error("Fatal Error, Can not Read Properties File", e);
		}
		return false;
	}

	public static int getName_Server_Checking_Period() {
		String temp = _p.getProperty("Name_Server_Checking_Period", "60");
		return parseInt(temp, 60);
	}

	public static String getEndTimeFileName() {
		String temp = _p.getProperty("EndTimeFileName", "./emasendtime");
		return temp;
	}

	public static String getStartTimeFileName() {
		String temp = _p.getProperty("StartTimeFileName", "./emasstarttime");
		return temp;
	}

	public static int getPMCS_Value_Threshold() {
		String temp = _p.getProperty("PMCS_Value_Threshold", "20");
		return parseInt(temp, 20);
	}

	public static int getPMCS_Time_Threshold() {
		String temp = _p.getProperty("PMCS_Time_Threshold", "10");
		return parseInt(temp, 10);
	}

	public static int getMSG_BUFFER_SIZE() {
		String temp = _p.getProperty("MSG_BUFFER_SIZE", "5000");
		return parseInt(temp, 5000);
	}

	public static int getAlivePrintIntervel() {
		String temp = _p.getProperty("AlivePrintIntervel", "10");
		return parseInt(temp, 10);
	}

	// test Configs class
//	public static void main(String[] args) {
//		// testing sort of Arrays class
//		Integer[] i = new Integer[] { new Integer(2), new Integer(3), new Integer(100), new Integer(0), new Integer(-1) };
//
//		Arrays.sort(i);
//
//		// test changing one char in a string to int
//		String temp = "123";
//		byte[] barray = temp.getBytes();
//		char[] carray = temp.toCharArray();
//		int itemp = Integer.parseInt(carray[0] + "");
//
//		// test read properties file
//		File f = new File(".");
//		log.debug(f.getAbsolutePath());
//		Configs.loadProperties(args[0]);
//		Enumeration e = Configs._p.propertyNames();
//		while (e.hasMoreElements()) {
//			String name = (String) e.nextElement();
//			String value = _p.getProperty(name);
//			log.debug("name:" + name + ";value:" + value);
//		}
//
//		// test time transfer between long and Date
//		Date d = new Date();
//		log.debug("cur time is:" + d.toString());
//		String s = MsgComposer.dateToString(d.getTime());
//		log.debug("after transfered by MsgComposer:" + s);
//
//		StringTokenizer st = new StringTokenizer(s, "|");
//
//		String date = st.nextToken();
//		String time = st.nextToken();
//		try {
//			long dl = MsgParser.parseDate(date, time);
//			Date dtemp = new Date(dl);
//			log.debug("after transfer by MsgParser, curtime=" + dtemp.toString());
//		} catch (WrongMsgFormatException ex) {
//			log.error(ex);
//		}
//
//	}

}
