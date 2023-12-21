package itransport.oim.oie.alert;

import org.apache.log4j.Logger;

import itransport.oim.oie.iw.UserProfile;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The base class of every kind of traffic alert, it defines the
 * common features of traffic alert
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */

public abstract class Traffic_Alert_Base {
	protected Logger log = Logger.getLogger(this.getClass());
	protected String _source;
	protected String _origin;

	public static final int ALERT_TYPE_EMAS = 1;
	public static final int ALERT_TYPE_GLIDE = 2;
	public static final int ALERT_TYPE_Inference = 3;
	public static final int ALERT_TYPE_ST = 4; // Short Tunnel
	public static final int ALERT_TYPE_EA = 5; // EMAS Arterial

	public static final String ORIGIN_EMAS_SOS = "SOS";
	public static final String ORIGIN_EMAS_DET = "DET";
	public static final String ORIGIN_EMAS_CLAID = "CLA";

	public static final String ORIGIN_ST_SOS = "SOS";
	public static final String ORIGIN_ST_DET = "ST";

	/*
	 * RP147 EA Only 1 type - Detector
	 */
	public static final String ORIGIN_EA_DET = "EA";

	public static final String ORIGIN_GLIDE = "UCD";
	public static final String ORIGIN_INFERENCE = "AID";
	public static final String ORIGIN_MHA = "MHA";
	public static final String ORIGIN_FAX = "FAX";

	public static final char QALIF_TRUE = 'T';
	public static final char QALIF_FALSE = 'F';
	public static final char QALIF_UNVERIFIED = 'U';
	public static final char QALIF_DUPLICATED = 'D';

	protected boolean _saved = false;

	public abstract int getAlertType();

	public abstract String getAlertOrigin();

	protected abstract String createID();

	public abstract void appendZoneID();

	public abstract void appendRoadName();

	public abstract long getDetectTime();

	public abstract boolean saveToDB();

	public abstract boolean deleteFromDB();

	public abstract boolean saveToHisDB();

	public abstract boolean sendAckToOrg();

	public abstract boolean sendToAllCCMs();

	public abstract boolean sendToAllCCMsAck();

	// public abstract boolean sendToAllCCMsClear();
	// public abstract boolean sendToAllCCMsReplace();

	public abstract boolean passFilter();

	public abstract void setUser(UserProfile user_profile);

	public abstract String getUser();

	public abstract void insertDataIntoAny(org.omg.CORBA.Any any);

	// protected abstract String locationString();

	public abstract String getID();

	@Override
	public abstract String toString();

	protected boolean _acknowledged;

	public abstract void setAcknowledged();

	public abstract long getAckTime();

	public abstract void setQualif(char qualif);

	public boolean isAcknowledged() {
		return _acknowledged;
	}

	// added by Siew Keong
	public abstract String getAlertLocationID();

}
