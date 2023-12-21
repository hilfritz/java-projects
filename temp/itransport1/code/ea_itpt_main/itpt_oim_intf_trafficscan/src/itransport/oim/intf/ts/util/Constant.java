package itransport.oim.intf.ts.util;

import itransport.oim.intf.ts.common.link.LinkITTS;
import itransport.oim.intf.ts.common.link.LinkOIEIT;

/**
 * <p>
 * Title: Constant
 * </p>
 * <p>
 * Description: Itransport and TrafficScan 3 Interface
 * </p>
 * Constant: Class containing constants used by TSInterface
 * <p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: CET Singapore Technologies
 * </p>
 * 
 * @author Tao Xuesong
 * @version 1.0
 */

public final class Constant {
	// Log Domain Name
	public final static String DOMAIN_NAME = "IT-TS3 INTERFACE";

	// Security Message JCU
	public final static byte[] JCU_SALT = { (byte) 0xd4, (byte) 0xa3, (byte) 0xff, (byte) 0x9e, (byte) 0x12,
			(byte) 0xc7, (byte) 0xd0, (byte) 0x84 };
	public final static String JCU_IDENTIFIER = "iTransport";
	public final static int JCU_ITERATION_COUNT = 20;

	// values associated with orb class
	public final static String ORB_INIT_REF = "ORBInitRef";
	public final static String INITIAL_REFERENCE = "NameService";

	// link type
	public final static String OIE_IT_LINK = LinkOIEIT.class.getName();
	public final static String IT_TS_LINK = LinkITTS.class.getName();

	// open or close alarm
	public final static short OPEN_ALARM = (short) 1;
	public final static short RELEASED_ALARM = (short) 0;

	// alarm-handling action codes
	public final static int OPEN_ALARM_ACTION = 0;
	public final static int RELEASE_ALARM_ACTION = 1;

	// filter status from TS: 0 not filtered, 1 filtered
	public final static short NONFILTERD_ALARM = 0;
	public final static short FILTERED_ALARM = 1;

	// JDBC Driver Type
	public final static String JDBC_THIN = "THIN";
	public final static String JDBC_OCI = "OCI";

	// simulated filter status from itpt: 1000 not filtered, 1001 filtered
	public final static short SIMULATE_NONFILTER = 1000;
	public final static short SIMULATE_FILTER = 1001;
}