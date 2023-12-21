package itransport.tim;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: This class is used to define constant variables.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author Wang DongYun
 * @version 1.0
 */

public class TiHubVars {
	protected static final int ERRCODE1 = 25402;
	protected static final int ERRCODE2 = 25405;
	protected static final int ERRCODE3 = 25408;

	public static final int ACCIDENT = 0;
	public static final int ROADWORKS = 1;
	public static final int VEHICLEBREAKDOWN = 3;
	public static final int WEATHER = 4;
	public static final int OBSTACLE = 5;
	public static final int ROADCLOSURE = 7;
	public static final int SLOWTRAFFIC = 8;
	public static final int MISCELLANEOUS = 9;
	public static final int DIVERSION = 11;
	public static final int UNATTENDEDVEHICLE = 14;
	public static final int OPENEXPRESSWAY = 0;
	public static final int TUNNEL = 1;
	public static final int ARTERIALROAD = 2;
	public static final int CARRIAGEWAY = 0;
	public static final int EXIT = 1;
	public static final int ENTRANCE = 2;
	public static final int ROADLINK = 0;
	public static final int YELLOWBOX = 1;
	public static final int BLACKOUT = 2;
	public static final int FLASHINGYELLOW = 13;

	// ST 16/08/2010: added for RP147
	public static final int EMASARTERIAL = 3;
	public static final int EAMAINCORR = 0;
	public static final int EACONNROAD = 1;
	public static final int EALEADROAD = 2;
	public static final int EAJUNCTION = 3;
	public static final int SLIPROADENT = 4;
	public static final int SLIPROADEXI = 5;
	public static final int FLYOVER = 6;
	public static final int UNDERPASS = 7;

	/** default constructor */
	public TiHubVars() {
	}
}