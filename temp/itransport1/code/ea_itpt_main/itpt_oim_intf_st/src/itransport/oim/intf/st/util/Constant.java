package itransport.oim.intf.st.util;

import itransport.ST_VMS_Type;

import javax.management.InvalidAttributeValueException;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Huang Bo
 * @version 1.0
 */

public final class Constant {

	private static Logger log = Logger.getLogger(Constant.class);

	private Constant() {
	}

	public enum Tunnel {
		FCT("0", (byte) 81, 10l), WVT("1", (byte) 82, 11l), SGT("2", (byte) 83, 13l); //Modified by Zhenbiao for SGT version
		private String id;
		private byte zoneid;
		private long expCode;

		public String getID() {
			return this.id;
		}

		public byte getZoneID() {
			return this.zoneid;
		}

		public long getExpCode() {
			return this.expCode;
		}

		private Tunnel(String id, byte zoneid, long expCode) {
			this.id = id;
			this.zoneid = zoneid;
			this.expCode = expCode;
		}
	}

	// Traffic measure intervals
	public static int INTERVAL_ONE_MIN = 1;
	public static int INTERVAL_FIVE_MIN = 5;

	// orb class associated values
	public final static String ORB_INIT_REF = "ORBInitRef";
	public final static String INITIAL_REFERENCE = "NameService";

	// return result : 0 for success
	public final static short SUCCESS = 0;
	// Internal reply result 0 or 1
	public final static short FAILURE = -1; //

	// external reply result
	public final static short FAILURE_DATA_FORMAT = 1;
	public final static short FAILURE_INVALID_RANGE = 2;
	public final static short FAILURE_FUN_CALL = 3;
	public final static short FAILURE_SYSTEM = 4;
	public final static short FAILURE_REFER_NO = 5;

	// ST-related GIS_XXX table equipment id prefix (Equip Type)
	public static final String PREFIX_AVMS = "AVMS";
	public static final String PREFIX_EVMS = "EVMS";
	public static final String PREFIX_TMD = "TMD";

	public static final String PREFIX_TSS = "TS";
	public static final String PREFIX_LUS = "LUS";
	public static final String PREFIX_RBBI = "RBBI";
	public static final String PREFIX_RBIW = "RBIW";
	public static final String PREFIX_DLY = "DLY";
	public static final String PREFIX_JFN = "JFN";
	public static final String PREFIX_ACM = "ACM";
	public static final String PREFIX_GEN = "GEN";
	public static final String PREFIX_JFNG = "JFNG";
	public static final String PREFIX_FAF = "FAF";
	public static final String PREFIX_IASC = "IASC";
	public static final String PREFIX_DRTM = "DRTM";
	public static final String PREFIX_ETS = "ETS";

	public static final String EQUIP_ID_SEPERATOR = "_";

	// ST related GIS statusCode
	public static final String STATUS_GET_DISP_MSG = "GET_DISP_MSG";
	public static final String STATUS_GET_DIM_LVL = "GET_DIM_LVL";
	public static final String STATUS_DISP_ASP = "DISP_ASP";
	public static final String STATUS_DIRECTION = "DIRECTION";
	public static final String STATUS_CMD_STATE = "CMD-STATE";
	public static final String STATUS_GET_HOOK_STAT = "GET_HOOK_STAT";
	public static final String STATUS_GET_DIS_ALM = "GET_DIS_ALM";
	public static final String STATUS_DOOR_ALARM_TIME = "DOOR-ALARM-TIME-STATUS";
	public static final String STATUS_MSG_LIST = "MSG_LIST";

	public static final String MESSAGE_PAGE_SEPERATOR = "/";
	public static final String MESSAGE_LINE_SEPERATOR = "|";
	public static final String EQUIP_MSG_SEPERATOR = ",";
	public static final int MESSAGE_PAGE_MAX = 10;

	// Command code
	public static final String CC_RES_CONT_RH = "RES-CONT-RH";
	public static final String CC_RES_MAINT_RH = "RES-MAINT-RH";
	public static final String CC_AC_STATE = "AC-STATE";
	public static final String CC_STATE = "STATE";
	public static final String CC_DOWN_GPR_MSG = "DOWN_GRP_MSG";
	public static final String CC_DISP_TXT_MSG = "DISP_TXT_MSG";
	public static final String CC_DISP_AH_MSG = "DISP_AH_MSG";
	public static final String CC_SET_DIM_LVL = "SET_DIM_LVL";
	public static final String CC_DIRECTION = "DIRECTION";
	public static final String CC_CTRL_MODE = "CTRL-MODE";
	public static final String CC_DISP_ASP = "DISP_ASP";
	public static final String CC_GET_REC_MSG = "GET_REC_MSG";
	public static final String CC_PLY_MSG = "PLY_MSG";
	public static final String CC_STOP_PLAY = "STOP_PLAY";
	public static final String CC_SET_DIS_ALM = "SET_DIS_ALM";
	public static final String CC_DOOR_ALARM_TIME = "DOOR-ALARM-TIME";
	

	public static final String CMD_VALUE_SEPERATOR = ",";

	// Reading Code (Plant reading)
	public static final String READING_MAINT_RH = "MAINT-RH";

	// IR TYPE
	public static final int TYPE_ACCIDENT = 0;
	public static final int TYPE_ROAD_WORK = 1;
	public static final int TYPE_VEH_BREAKDOWN = 3;
	public static final int TYPE_WEATHER = 4;
	public static final int TYPE_OBSTACLE = 5;
	public static final int TYPE_ROAD_BLOCK = 7;
	public static final int TYPE_SLOW_TRAFFIC = 8;
	public static final int TYPE_MISCELLANEOUS = 9;
	public static final int TYPE_DIVERSION = 11;
	public static final int TYPE_UNATTENDED_VEH = 14;
	// // ******** KPE IR TYPE *********************
	public static final int TYPE_FIRE = 15;
	public static final int TYPE_PLANT_FAILURE = 16;
	public static final int TYPE_REVERSE_FLOW = 17;

	// location code
	public static final int MAIN_CARRIAGEWAY = 0; // main carriageway
	public static final int EXIT = 1; // exit
	public static final int ENTRANCE = 2; // entrance

	// location Type
	public static final int EXPRESSWAY = 0; // expressway
	public static final int TUNNEL = 1; // tunnel

	// // milliseconds
	public final static long SECOND_MILLISECONDS = 1000L;
	public final static long MINUTE_MILLISECONDS = 60 * SECOND_MILLISECONDS;
	public final static long HOUR_MILLISECONDS = 60 * MINUTE_MILLISECONDS;
	public final static long DAY_MILLISECONDS = 24 * HOUR_MILLISECONDS;
	//
	// // get past data actioon
	public final static int PAST_TRAFFIC_MEASURE = 1;
	public final static int PAST_EQUIP_STATUS = 2;
	public final static int PAST_PLANT_READING = 3;
	public final static int PAST_IBMS_MESSAGE = 4;
	//
	// // plant reading filtering - threshold
	public final static int DEFAULT_THRESHOLD_FILTER_INTERVAL = 1; // 1 min
	public final static int DEFAULT_THRESHOLD_VALUE = 30; // 30%

	// Security Message JCU
	public final static byte[] JCU_SALT = { (byte) 0xd4, (byte) 0xa3, (byte) 0xff, (byte) 0x9e, (byte) 0x12,
			(byte) 0xc7, (byte) 0xd0, (byte) 0x84 };
	public final static String JCU_IDENTIFIER = "iTransport";
	public final static int JCU_ITERATION_COUNT = 20;

	// predefined plan Type
	public final static int PREDEF_PLAN_TYPE_ST = 3;

	// VMS duration
	public final static int DEFAULT_VMS_DURATION = 3;

	public final static int MAX_DB_CONN_POOL_SIZE = 20;
	
	// RBBI status
	public final static int RBBI_NO_PLAYING_STATUS = 1;
	public final static int RBBI_PLAYING_STATUS = 2;
	public final static int RBBI_FCT_EMPTY_MSG_ID = 0;
	public final static int RBBI_WVT_EMPTY_MSG_ID = 0;
	public final static int RBBI_SGT_EMPTY_MSG_ID = 0;

	/**
	 * Get the tunnel ID based on the equipment ID using the following rule :
	 * 
	 * @param equipID
	 *            Equipment ID will be in the format ZZZZ_XX_YYYYY, where : - ZZZZ represents the equipment type (may be
	 *            3 or 4 characters) - XX represents the tunnel ID (valid value range is from 00 to 99; FCT is "00" /
	 *            WVT: "01") - YYYYY represents a number at ITPMS that uniquely identifies each equipment belonging to a
	 *            particular equipment type.
	 * @return tunnelID
	 */
	public static String getTunnelID(String equipID) throws InvalidAttributeValueException {
		try {
			if (equipID != null) {
				String[] temp = equipID.split("_");
				if (temp.length == 3) {
					Tunnel tun = getTunnel(temp[1]);
					if (tun != null) {
						return tun.getID();
					}
				}
			}
		} catch (InvalidAttributeValueException e) {
			throw e;
		} catch (Exception e) {
			log.error("Error:", e);
		}
		throw new InvalidAttributeValueException("The equipID value '" + equipID
				+ "' is invalid. It must use the pattern :'XXXX_[tunnelId]_YYYYY");
	}

	public static Tunnel getTunnel(String tunnelID) throws InvalidAttributeValueException {
		if (tunnelID != null) {
			try {
				for (Tunnel tunnel : Tunnel.values()) {
					if (Integer.parseInt(tunnel.getID()) == Integer.parseInt(tunnelID)) {
						return tunnel;
					}
				}
			} catch (Exception e) {
				log.error("Error:", e);
			}
		}
		throw new InvalidAttributeValueException("The tunnelID value '" + tunnelID + "' is invalid.");
	}

	/**
	 * Get the zone ID based on the tunnel ID
	 * 
	 * @param tunnelID
	 * @return zoneID : 81 for FCT or 82 for WVT or 83 for SGT
	 */
	public static Byte getZoneID(String tunnelID) throws InvalidAttributeValueException {
		Tunnel tun = getTunnel(tunnelID);
		if (tun != null) {
			return tun.getZoneID();
		}

		return null;
	}

	/**
	 * Get the zone ID based on expressway code
	 * 
	 * @param expCode
	 * @return zoneID : 81 for FCT or 82 for WVT or 83 for SGT
	 */
	public static Byte getZoneID(long expCode) {
		for (Tunnel tunnel : Tunnel.values()) {
			if (tunnel.getExpCode() == expCode) {
				return tunnel.getZoneID();
			}
		}
		return null;
	}

	/**
	 * Get the expressway Code based on the tunnel ID
	 * 
	 * @param tunnelID
	 * @return expCode : 10 for FCT or 11 for WVT or 13 for SGT
	 */
	public static Long getExpCode(String tunnelID) throws InvalidAttributeValueException {
		Tunnel tun = getTunnel(tunnelID);
		if (tun != null) {
			return tun.getExpCode();
		}
		return null;
	}

	public static String getVMSPreffix(ST_VMS_Type vmsType) {
		if (ST_VMS_Type.ST_AVMS.equals(vmsType)) {
			return PREFIX_AVMS;
		} else if (ST_VMS_Type.ST_EVMS.equals(vmsType)) {
			return PREFIX_EVMS;
		} else if (ST_VMS_Type.ST_TMD.equals(vmsType)) {
			return PREFIX_TMD;
		}
		return null;
	}
}