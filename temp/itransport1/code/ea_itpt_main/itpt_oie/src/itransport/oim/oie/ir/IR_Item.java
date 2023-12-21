package itransport.oim.oie.ir;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.IR;
import itransport.IRELSIDStruct;
import itransport.IRKeyStruct;
import itransport.IR_Accident;
import itransport.IR_AccidentHelper;
import itransport.IR_Diversion;
import itransport.IR_DiversionHelper;
import itransport.IR_Fire;
import itransport.IR_FireHelper;
import itransport.IR_Main;
import itransport.IR_Miscellaneous;
import itransport.IR_MiscellaneousHelper;
import itransport.IR_Obstacle;
import itransport.IR_ObstacleHelper;
import itransport.IR_Partner;
import itransport.IR_PlantFailure;
import itransport.IR_PlantFailureHelper;
import itransport.IR_ReverseFlow;
import itransport.IR_ReverseFlowHelper;
import itransport.IR_RoadBlock;
import itransport.IR_RoadBlockHelper;
import itransport.IR_RoadWork;
import itransport.IR_RoadWorkHelper;
import itransport.IR_SlowTraffic;
import itransport.IR_SlowTrafficHelper;
import itransport.IR_Tow;
import itransport.IR_UnattendedVehicle;
import itransport.IR_UnattendedVehicleHelper;
import itransport.IR_VehicleBreakdown;
import itransport.IR_VehicleBreakdownHelper;
import itransport.IR_Weather;
import itransport.IR_WeatherHelper;
import itransport.Itpt_IR;
import itransport.T_ELS;
import itransport.T_ELS_Accident;
import itransport.T_ELS_AccidentHelper;
import itransport.T_ELS_Diversion;
import itransport.T_ELS_DiversionHelper;
import itransport.T_ELS_Misc;
import itransport.T_ELS_MiscHelper;
import itransport.T_ELS_Obstacle;
import itransport.T_ELS_ObstacleHelper;
import itransport.T_ELS_Partner;
import itransport.T_ELS_Roadblock;
import itransport.T_ELS_RoadblockHelper;
import itransport.T_ELS_Roadwork;
import itransport.T_ELS_RoadworkHelper;
import itransport.T_ELS_SlowTraffic;
import itransport.T_ELS_SlowTrafficHelper;
import itransport.T_ELS_UnattendedVehicle;
import itransport.T_ELS_UnattendedVehicleHelper;
import itransport.T_ELS_VehInfo;
import itransport.T_ELS_VehicleBreakdown;
import itransport.T_ELS_VehicleBreakdownHelper;
import itransport.T_ELS_Weather;
import itransport.T_ELS_WeatherHelper;
import itransport.structPartialIR;
import itransport.oim.oie.ap.APHandling;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.his.DB_His_IR;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.ope.DB_Eway_Layout;
import itransport.oim.oie.db.ope.DB_ExpWay_Code;
import itransport.oim.oie.db.ope.DB_IR;
import itransport.oim.oie.db.ope.DB_IR_Entrance;
import itransport.oim.oie.ip.IPHandling;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;
import itransportEA.IncidentData;
import itransportEA.PartnerData;
import itransportEA.TowingData;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Draft of OIEngine Framework, implementation of OIEngine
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

public class IR_Item {
	private static Logger log = Logger.getLogger(IR_Item.class);
	public static int INVALIDE_IR_ID = -1;
	public static int INVALID_ELS_ID = -1;
	public static float INVALIDE_KM_MARK = -1.0F;

	public static final String LOG_CMD_NEW = "Create"; // "IR_A";
	public static final String LOG_CMD_NEW_SIMULATED = "Create"; // "IR_A";
	public static final String LOG_CMD_NEW_ANTICIPATED = "Create"; // "IR_A";

	public static final String LOG_CMD_UPDATE = "Update"; // "IR_U";
	public static final String LOG_CMD_UPDATE_SIMULATED = "Update"; // "IR_U";
	public static final String LOG_CMD_UPDATE_ANTICIPATED = "Update"; // "IR_U";

	public static final String LOG_CMD_CLOSURE = "Close"; // "IR_C";
	public static final String LOG_CMD_CLOSURE_SIMULATED = "Close"; // "IR_C";
	public static final String LOG_CMD_CLOSURE_ANTICIPATED = "Close"; // "IR_C";

	public static final String LOG_CMD_VALIDATE = "Validate"; // added for KPE

	public static final String LOG_CMD_DELETE = "Delete"; // "IR_D";
	public static final String LOG_CMD_IP_EXECUTE = "Execute"; // IP_E"; //IP
																// EXECUTE

	public static final int VERI_STATUS_NOTIFIED = 0;
	public static final int VERI_STATUS_CONFIRMED = 1;
	public static final int VERI_STATUS_ANTICIPATED = 2;
	public static final int VERI_STATUS_INPROGRESS = 3;
	public static final int VERI_STATUS_OVER = 4;

	public static final byte LOC_TYPE_TUNNEL = 1; // tunnel-->1, emas->0,
													// arterail 2
	public static final byte LOC_TYPE_EXP = 0;
	public static final byte LOC_TYPE_ART = 2;
	public static final byte LOC_TYPE_EA = 3;

	public static final byte LOC_CODE_MAIN = 0;
	public static final byte LOC_CODE_EXIT = 1;
	public static final byte LOC_CODE_ENTRANCE = 2;
	public static final byte LOC_CODE_JUNCTION = 3;
	// for arterial road, LOC_CODE=0-->route lane, 1-->intersection yellow box

	// added for KPE, a KPE IR comes with ELS ID2=KPE_IR_BRAND_NEW means that
	// the
	// IR is not opened (viewed) by any IW operator; it should be set as ELS
	// ID2=INVALIDE_ELS_ID
	// when it is opened (viewed ) by an IW operator.
	public static int KPE_IR_BRAND_NEW = -10;

	private UserProfile _user_profile;
	private final IR_Main _irmain;
	private IR_Ex _irex = new IR_Ex();
	private final IR_Type_Base _irtype_item;

	public boolean _hasNotifiedIW;

	public String getUserID() {
		return _user_profile.getUserID();
	}

	public UserProfile getUserProfile() {
		return _user_profile;
	}

	public void setUserProfile(UserProfile user_profile) {
		_user_profile = user_profile;
	}

	public int getIRType() {
		return _irmain.TYPE; // ir type
	}

	public String getIW_ID() {
		if (_user_profile != null) {
			return _user_profile.getIwID();
		} else {
			return "Unknown";
		}
	}

	public itransport.IR getIR() {
		org.omg.CORBA.Any any = _irtype_item.toCorbaAny();
		return new IR(_irmain, any);
	}

	public itransport.Itpt_IR getItptIR() {
		org.omg.CORBA.Any any = _irtype_item.toCorbaAny();
		return new Itpt_IR(_irmain, any, _irex.link_ir_id, _irex.important, _irex.nbOfVehicle, _irex.maxqEndPoint);
	}

	public byte getZone_ID() {
		if (_irmain.ZONE_ID >= GlobalVars.ZONE_FCT) {
			return _irmain.ZONE_ID;
		} else if (_irmain.ZONE_ID < GlobalVars.NO_OF_ZONE) {
			return _irmain.ZONE_ID;
		} else if (_irmain.ZONE_ID >= GlobalVars.ZONE_MCE
				&& _irmain.ZONE_ID < GlobalVars.ZONE_MCE + GlobalVars.NO_OF_ZONE) {
			return (byte) (_irmain.ZONE_ID - GlobalVars.ZONE_MCE);
		} else {
			return (byte) (_irmain.ZONE_ID - GlobalVars.ZONE_KPE);
		}
	}

	// when els ids returned from EMAS (success or failed), inform IW the els
	// ids
	public void informIWsELSIDs() {
		// update els id to the IR Item now in buffer
		IRHandling.setELSIDs(_irmain.IR_ID, _irmain.ELS_ID1, _irmain.ELS_ID2);
		_irmain.waiting_els = false;
		IRELSIDStruct data = new IRELSIDStruct(_irmain.IR_ID, _irmain.ELS_ID1, _irmain.ELS_ID2);
		CorbaEventChannel.sendIRELSIDs(data);
	}

	private static T_ELS_Partner[] getELS1Partners(IR_Main irmain, int els_id) {
		if (irmain.Partner == null) {
			return new T_ELS_Partner[0];
		}

		T_ELS_Partner[] partners = new T_ELS_Partner[irmain.Partner.length];
		for (int i = 0; i < irmain.Partner.length; i++) {
			partners[i] = new T_ELS_Partner();
			partners[i].ArriveDT = irmain.Partner[i].ARRI_DATE;
			partners[i].DepartDT = irmain.Partner[i].DEPART_DATE;
			partners[i].ELSID = els_id;
			partners[i].Name = irmain.Partner[i].OFFICER_NAME;
			partners[i].NotifyDT = irmain.Partner[i].NOTIFY_DATE;
			partners[i].Type = irmain.Partner[i].TYPE;
			partners[i].Vehicle = irmain.Partner[i].VEH_NUM;
		}
		return partners;
	}

	private static T_ELS_Partner[] getELS2Partners(IR_Main irmain, int els_id, byte type) {
		if (irmain.Partner == null) {
			return new T_ELS_Partner[0];
		}

		T_ELS_Partner[] partners = new T_ELS_Partner[irmain.Partner.length];
		for (int i = 0; i < irmain.Partner.length; i++) {
			partners[i] = new T_ELS_Partner();
			partners[i].ArriveDT = irmain.Partner[i].ARRI_DATE;
			partners[i].DepartDT = irmain.Partner[i].DEPART_DATE;
			partners[i].ELSID = els_id;
			partners[i].Name = irmain.Partner[i].OFFICER_NAME;
			partners[i].NotifyDT = irmain.Partner[i].NOTIFY_DATE;
			partners[i].Type = irmain.Partner[i].TYPE; // type;
			partners[i].Vehicle = irmain.Partner[i].VEH_NUM;
		}
		return partners;
	}

	private static IR_Partner[] getIRPartners(T_ELS els, int ir_id) {
		if (els.Partners == null || els.Partners.length == 0) {
			return new IR_Partner[0];
		}

		IR_Partner[] partners = new IR_Partner[els.Partners.length];
		for (int i = 0; i < els.Partners.length; i++) {
			partners[i] = new IR_Partner();
			partners[i].ARRI_DATE = els.Partners[i].ArriveDT;
			partners[i].DEPART_DATE = els.Partners[i].DepartDT;
			partners[i].IR_ID = els.Partners[i].ELSID;
			partners[i].OFFICER_NAME = els.Partners[i].Name;
			partners[i].NOTIFY_DATE = els.Partners[i].NotifyDT;
			partners[i].TYPE = (byte) els.Partners[i].Type;
			partners[i].VEH_NUM = els.Partners[i].Vehicle;
		}
		return partners;
	}

	protected T_ELS_VehInfo[] getELSVehicles(int els_id) {
		return _irtype_item.getELSVehicles(els_id);
	}

	public boolean causesCongestion() {
		return _irmain.CONGT_STATUS == 1; // congestion
	}

	public T_ELS[] splitIR() {
		if (causesCongestion()) { // split IR into 2 els
			T_ELS[] els = new T_ELS[2];
			els[0] = new T_ELS();
			els[1] = new T_ELS();
			fillELS1(els[0]);
			// we should set els[1].CauseELS=els[0].ELSID after get els id of
			// els[0]
			fillELS2(els[1]);
			return els;
		} else { // no split for this IR
			T_ELS[] els = new T_ELS[1];
			els[0] = new T_ELS();
			fillELS1(els[0]);
			return els;
		}
	}

	private int parseInt(char c) throws NumberFormatException {
		return Integer.parseInt(c + "");
	}

	private int getChar11(char[] blockage) {
		try {
			int temp = parseInt(blockage[0]);
			return temp == 9 ? -1 : temp;
		} catch (Exception e) {
			return 0;
		}
	}

	private int getChar1(char[] blockage) {
		try {
			int temp = parseInt(blockage[10]);
			return temp == 9 ? -1 : temp;
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return -1;
		}
	}

	private int getChar2(char[] blockage) {
		try {
			int temp = parseInt(blockage[9]);
			return temp == 9 ? -1 : temp;
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return -1;
		}
	}

	private int getChar3(char[] blockage) {
		try {
			int temp = parseInt(blockage[8]);
			return temp == 9 ? -1 : temp;
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return -1;
		}
	}

	private int getChar4(char[] blockage) {
		try {
			int temp = parseInt(blockage[7]);
			return temp == 9 ? -1 : temp;
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return -1;
		}
	}

	private int getChar5(char[] blockage) {
		try {
			int temp = parseInt(blockage[6]);
			return temp == 9 ? -1 : temp;
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return -1;
		}
	}

	private int getChar6(char[] blockage) {
		try {
			int temp = parseInt(blockage[5]);
			return temp == 9 ? -1 : temp;
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return -1;
		}
	}

	private int getChar7(char[] blockage) {
		try {
			int temp = parseInt(blockage[4]);
			return temp == 9 ? -1 : temp;
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return -1;
		}
	}

	private long getELSCauseID(int ir_id) {
		// from ir's cause (the id of cause ir) to find els cause
		long ret = IR_Item.INVALID_ELS_ID;

		if (ir_id == IR_Item.INVALIDE_IR_ID) {
			return ret;
		}

		// read first from current ir table (IR)
		try {
			ret = DB_IR.getELSID1byIRID(ir_id);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
		if (ret != IR_Item.INVALID_ELS_ID) {
			return ret;
		}

		// if not found, read from table Hist_IR
		try {
			ret = DB_His_IR.getELSID1byIRID(ir_id);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
		return ret;
	}

	public long getELSCauseID_ST(int ir_id) {
		// from ir's cause (the id of cause ir) to find els cause
		long ret = IR_Item.INVALID_ELS_ID;

		if (ir_id == IR_Item.INVALIDE_IR_ID) {
			return ret;
		}

		// read first from current ir table (IR)
		try {
			ret = DB_IR.getELSID1byIRID_ST(ir_id);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
		if (ret != IR_Item.INVALID_ELS_ID) {
			return ret;
		}

		// if not found, read from table Hist_IR
		try {
			ret = DB_His_IR.getELSID1byIRID_ST(ir_id);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
		return ret;
	}

	private void fillELS1(T_ELS els) {
		// ELS ID1 is actually empty because while splitting we have not yet got
		// ELS IDs from EMAS
		// so it need to be set after get return value from EMAS
		els.ELSID = _irmain.ELS_ID1;
		els.Detector = _irmain.SOURCE;
		els.OtherDetector = _irmain.SOURCE_OTH;
		els.Direction = _irmain.DIR;
		els.StartDT = _irmain.START_TIME;
		els.EndDT = _irmain.END_TIME;
		els.UpstreamRP = _irmain.UP_POINT;
		els.DownstreamRP = _irmain.DN_POINT;
		els.Comment = _irmain.COMMENTS;

		char[] blockage = _irmain.LANE_BLOCKAGE.toCharArray();
		if (_irmain.DIR == 1) {
			els.SHDir1 = (getChar11(blockage) == 1 ? 0 : getChar11(blockage)); // (told
																				// by
																				// vera
																				// Sep.
																				// 5,
																				// 2003)
			els.Lane1Dir1 = getChar1(blockage);
			els.Lane2Dir1 = getChar2(blockage);
			els.Lane3Dir1 = getChar3(blockage);
			els.Lane4Dir1 = getChar4(blockage);
			els.Lane5Dir1 = getChar5(blockage);
			els.Lane6Dir1 = getChar6(blockage);
			els.Lane7Dir1 = getChar7(blockage);

			// next 6 fields should be constants (told by vera Jul. 10, 2003)
			els.SHDir2 = -1;
			els.Lane1Dir2 = -1;
			els.Lane2Dir2 = -1;
			els.Lane3Dir2 = -1;
			els.Lane4Dir2 = -1;
			els.Lane5Dir2 = -1;
			els.Lane6Dir2 = -1;
			els.Lane7Dir2 = -1;
		} else { // ==2
			els.SHDir2 = (getChar11(blockage) == 1 ? 0 : getChar11(blockage)); // (told
																				// by
																				// vera
																				// Sep.
																				// 5,
																				// 2003)
			els.Lane1Dir2 = getChar1(blockage);
			els.Lane2Dir2 = getChar2(blockage);
			els.Lane3Dir2 = getChar3(blockage);
			els.Lane4Dir2 = getChar4(blockage);
			els.Lane5Dir2 = getChar5(blockage);
			els.Lane6Dir2 = getChar6(blockage);
			els.Lane7Dir2 = getChar7(blockage);

			// next 6 fields should be constants (told by vera Jul. 10, 2003)
			els.SHDir1 = -1;
			els.Lane1Dir1 = -1;
			els.Lane2Dir1 = -1;
			els.Lane3Dir1 = -1;
			els.Lane4Dir1 = -1;
			els.Lane5Dir1 = -1;
			els.Lane6Dir1 = -1;
			els.Lane7Dir1 = -1;
		}

		els.EventType = _irmain.TYPE;

		// modified--if end time filled, els status set as over. Sep. 27,
		// 2004--Chen Gang
		if (els.EndDT == 0) {
			els.EventQualif = _irmain.VERI_STATE;
		} else {
			els.EventQualif = VERI_STATUS_OVER;
			// modified Sep. 27, 2004--end

			// find express way code (ExCode) from road name
		}
		els.ExCode = DB_ExpWay_Code.getCode(_irmain.ROAD_NAME);

		// els.causeELS should be the ELS ID of the cause IR ID.
		// eg: use IR cause to find the cause IR, then the ELS ID1 of the cause
		// IR is the cause ELS ID

		if (_irmain.CAUSE != IR_Item.INVALIDE_IR_ID) {
			els.CauseELS = getELSCauseID(_irmain.CAUSE);
		} else {
			els.CauseELS = IR_Item.INVALID_ELS_ID;
		}

		els.LocType = _irmain.LOC_CODE;
		if (_irmain.LOC_CODE == 1) { // exit
			els.LocEquip = DB_IR_Entrance.getExitName(_irmain.LOC_DETAIL);
		} else if (_irmain.LOC_CODE == 2) { // entrance
			els.LocEquip = DB_IR_Entrance.getEntranceName(_irmain.LOC_DETAIL);
		} else { // loc_code==0, main carrige
			els.LocEquip = ""; // Main Carrige";
		}

		els.CaptureImage = _irmain.CAM_ID;
		els.PTZ = "";

		if (_irmain.LOC_DETAIL != null && _irmain.LOC_DETAIL.length() > 6) {
			els.LocCode = _irmain.LOC_DETAIL.substring(6);
		} else {
			els.LocCode = "";

		}
		els.Simulated = (_irmain.simulated == true ? 1 : 0); // 0-not simulate,
																// 1-simulated

		els.Partners = getELS1Partners(_irmain, _irmain.ELS_ID1);
		els.Vehicles = getELSVehicles(_irmain.ELS_ID1);
		// ir type item first need to be changed to corresponding ELS type and
		// then to Corba any
		els.els_type = _irtype_item.toELSCorbaAny(_irmain.ELS_ID1);

		// Update Sep. 23, 2004, 2 new fields added for ELS KB--Chen Gang
		double els_kb_uprp = Math.round(100 * getUpRP(els, _irmain.LOC_DETAIL));
		double els_kb_dwrp = Math.round(100 * getDownRP(els, _irmain.LOC_DETAIL));
		els_kb_uprp /= 100;
		els_kb_dwrp /= 100;

		log.debug("IR_Item.fillELS1(), IR ID=" + _irmain.IR_ID + ", ELS ID=" + els.ELSID + ", UPRP=" + els_kb_uprp
				+ ", DWRP=" + els_kb_dwrp);
		// Update Sep. 23, 2004--end

		// modified, Pass KB info to EMAS, Nov. 26, 2004--Chen Gang
		els.KBUpstreamRP = (float) els_kb_uprp;
		els.KBDownstreamRP = (float) els_kb_dwrp;
		// modified, Save GIS info to EMAS db, Nov. 26, 2004--Chen Gang
		els.Zone_ID = _irmain.ZONE_ID;
		els.IR_ID = _irmain.IR_ID;
		els.St_Pt_X = (float) _irmain.START_X_COOR;
		els.St_Pt_Y = (float) _irmain.START_Y_COOR;
		els.End_Pt_X = (float) _irmain.END_X_COOR;
		els.End_Pt_Y = (float) _irmain.END_Y_COOR;
		// modified, Nov. 26, 2004-end
	}

	private void fillELS2(T_ELS els) {
		// ELS ID2 is actually empty because while splitting we have not yet got
		// ELS IDs from EMAS
		// so it need to be set after get return value from EMAS
		els.ELSID = _irmain.ELS_ID2;
		els.Detector = _irmain.SOURCE;
		els.OtherDetector = _irmain.SOURCE_OTH;

		els.Direction = _irmain.DIR;
		els.StartDT = _irmain.CONGT_START_TIME;
		els.EndDT = _irmain.CONGT_END_TIME;

		els.UpstreamRP = _irmain.Q_END_POINT; // congestion end point
		els.DownstreamRP = _irmain.UP_POINT;
		els.Comment = _irmain.COMMENTS;

		// char[] blockage = _irmain.LANE_BLOCKAGE.toCharArray();
		// blockage
		if (_irmain.DIR == 1) {
			els.SHDir1 = 1; // (getChar11(blockage) == 1 ? 0 :
							// getChar11(blockage)); //(told by vera Sep. 5,
							// 2003)
			els.Lane1Dir1 = 1; // getChar1(blockage);
			els.Lane2Dir1 = 1; // getChar2(blockage);
			els.Lane3Dir1 = 1; // getChar3(blockage);
			els.Lane4Dir1 = 1; // getChar4(blockage);
			els.Lane5Dir1 = 1; // getChar5(blockage);
			els.Lane6Dir1 = 1; // getChar6(blockage);
			els.Lane7Dir1 = 1; // getChar7(blockage);

			// next 6 fields will be constants (told by vera Jul. 10, 2003)
			els.SHDir2 = -1; // 0;
			els.Lane1Dir2 = -1;
			els.Lane2Dir2 = -1;
			els.Lane3Dir2 = -1;
			els.Lane4Dir2 = -1;
			els.Lane5Dir2 = -1;
			els.Lane6Dir2 = -1;
			els.Lane7Dir2 = -1;
		} else { // ==2
			els.SHDir2 = 1; // (getChar11(blockage) == 1 ? 0 :
							// getChar11(blockage)); //(told by vera Sep. 5,
							// 2003)
			els.Lane1Dir2 = 1; // getChar1(blockage);
			els.Lane2Dir2 = 1; // getChar2(blockage);
			els.Lane3Dir2 = 1; // getChar3(blockage);
			els.Lane4Dir2 = 1; // getChar4(blockage);
			els.Lane5Dir2 = 1; // getChar5(blockage);
			els.Lane6Dir2 = 1; // getChar6(blockage);
			els.Lane7Dir2 = 1; // getChar7(blockage);

			// next 6 fields will be constants (told by vera Jul. 10, 2003)
			els.SHDir1 = -1; // 0;
			els.Lane1Dir1 = -1;
			els.Lane2Dir1 = -1;
			els.Lane3Dir1 = -1;
			els.Lane4Dir1 = -1;
			els.Lane5Dir1 = -1;
			els.Lane6Dir1 = -1;
			els.Lane7Dir1 = -1;
		}

		// for ELS2, type always be SlowTraffic
		els.EventType = IR_Type_Base.TYPE_SlowTraffic;
		els.ExCode = DB_ExpWay_Code.getCode(_irmain.ROAD_NAME); // Get express
																// way code from
																// road name
		// for ELS2, its cause ELS will be ELS ID1, but the value of ELS ID1 has
		// not yet got from EMAS
		// so we should assign it after we get ELS IDs from EMAS
		els.CauseELS = _irmain.ELS_ID1;

		els.LocType = _irmain.LOC_CODE;
		if (_irmain.LOC_DETAIL != null && _irmain.LOC_DETAIL.length() > 6) {
			els.LocCode = _irmain.LOC_DETAIL.substring(6);
		} else {
			els.LocCode = "";

		}
		if (_irmain.LOC_CODE == 1) { // exit
			els.LocEquip = DB_IR_Entrance.getExitName(_irmain.LOC_DETAIL);
		} else if (_irmain.LOC_CODE == 2) { // entrance
			els.LocEquip = DB_IR_Entrance.getEntranceName(_irmain.LOC_DETAIL);
		} else { // loc_code==0, main carriage
			els.LocEquip = ""; // Main Carriage, Unknown
		}

		els.CaptureImage = _irmain.CAM_ID;
		els.Simulated = (_irmain.simulated == true ? 1 : 0); // 0-not simulate,
																// 1-simulated

		els.Partners = getELS2Partners(_irmain, _irmain.ELS_ID2, (byte) els.EventType);

		// Vehicles would be null, but for using in Corba, we init an empty
		// structure
		els.Vehicles = new T_ELS_VehInfo[0];

		// figure congestion length
		float len = els.UpstreamRP - els.DownstreamRP; // normal
		if (_irmain.TYPE == IR_Type_Base.TYPE_SlowTraffic) {
			len = _irmain.UP_POINT - _irmain.DN_POINT; // if ir is slow traffic
			// --Note: actully there is no els2 for slow traffic (no cause
			// congestion), so the 2 lines above is no use at all. Chen Gang,
			// Feb. 04,2004

		}
		T_ELS_SlowTraffic slow_traffic = new T_ELS_SlowTraffic(els.ELSID, 2, Math.round(Math.abs(len) * 1000)); // congetion
																												// length

		els.els_type = GlobalVars.createCorbaAny();
		T_ELS_SlowTrafficHelper.insert(els.els_type, slow_traffic);

		// Update Sep. 23, 2004, 2 new fields added for ELS KB--Chen Gang
		double els_kb_uprp = Math.round(100 * getUpRP(els, _irmain.LOC_DETAIL));
		double els_kb_dwrp = Math.round(100 * getDownRP(els, _irmain.LOC_DETAIL));
		els_kb_uprp /= 100;
		els_kb_dwrp /= 100;

		log.debug("IR_Item.fillELS2(), IR ID=" + _irmain.IR_ID + ", ELS ID=" + els.ELSID + ", UPRP=" + els_kb_uprp
				+ ", DWRP=" + els_kb_dwrp);
		// Update Sep. 23, 2004--end

		// modified--if end time filled, els status set as over. Sep. 27,
		// 2004--Chen Gang
		if (els.EndDT == 0) {
			els.EventQualif = _irmain.VERI_STATE;
		} else {
			els.EventQualif = VERI_STATUS_OVER;
			// modified Sep. 27, 2004--end

			// modified, Pass KB info to EMAS, Nov. 26, 2004--Chen Gang
		}
		els.KBUpstreamRP = (float) els_kb_uprp;
		els.KBDownstreamRP = (float) els_kb_dwrp;
		// modified, Save GIS info to EMAS db, Nov. 26, 2004--Chen Gang
		els.Zone_ID = _irmain.ZONE_ID;
		els.IR_ID = _irmain.IR_ID;
		els.St_Pt_X = (float) _irmain.START_X_COOR;
		els.St_Pt_Y = (float) _irmain.START_Y_COOR;
		els.End_Pt_X = (float) _irmain.Q_END_X_COOR;
		els.End_Pt_Y = (float) _irmain.Q_END_Y_COOR;
		// modified, Nov. 26, 2004-end
	}

	public void setELSID1(int elsID) {
		_irmain.ELS_ID1 = elsID;
	}

	public void setELSID2(int elsID) {
		_irmain.ELS_ID2 = elsID;
	}

	public int getELSID1() {
		return _irmain.ELS_ID1;
	}

	public int getELSID2() {
		return _irmain.ELS_ID2;
	}

	public int getCauseIRID() {
		return _irmain.CAUSE;
	}

	public void setCauseIRID(int causeIRID) {
		_irmain.CAUSE = causeIRID;
	}

	public int getDisplayIRID() {
		return _irex.link_ir_id;
	}

	public void setDisplayIRID(int displayIRID) {
		_irex.link_ir_id = displayIRID;
	}

	public float getMaxQEndPoint() {
		return _irex.maxqEndPoint;
	}

	public byte getDir() {
		return _irmain.DIR;
	}

	public float getQEndPoint() {
		return _irmain.Q_END_POINT;
	}

	public float getUpPoint() {
		return _irmain.UP_POINT;
	}

	public void setMaxQEndPoint(float maxqEndPoint) {
		_irex.maxqEndPoint = maxqEndPoint;
	}

	public void updateCauseIRID() {
		DB_IR.updateCauseIRD(_irmain.IR_ID, _irmain.CAUSE);
	}

	public static int getCauseIRID(long els_id1) {
		// from cause ir id to get its els id1
		try {
			return DB_IR.getIRIDbyELSID1(els_id1);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			try {
				// try to find in table Hist_IR
				return DB_His_IR.getIRIDbyELSID1(els_id1);
			} catch (SQLException ex) {
				ErrorHandling.DBError(ex);
				return IR_Item.INVALIDE_IR_ID;
			}
		}
	}

	private static String getLaneBlockage(T_ELS els) {
		// change els lan dir to ir blockage string
		StringBuffer sb = new StringBuffer();

		if (els.Direction == 1) {
			sb.append(els.SHDir1 == 0 ? 1 : els.SHDir1 == -1 ? 9 : els.SHDir1); // Char 11 of
																				// blockage;//(told
																				// by vera Sep. 5,
																				// 2003)

			// next 5 fields will be discarded (told by vera Sep. 5, 2003), so
			// we fill 9 (not in use)
			sb.append(9); // elsMain.Lane4Dir2); //char 10
			sb.append(9); // elsMain.Lane3Dir2); //char 9
			sb.append(9); // elsMain.Lane2Dir2); ///char 8

			sb.append(els.Lane7Dir1 == -1 ? 9 : els.Lane7Dir1); // Char 7
			sb.append(els.Lane6Dir1 == -1 ? 9 : els.Lane6Dir1); // Char 6
			sb.append(els.Lane5Dir1 == -1 ? 9 : els.Lane5Dir1); // Char 5
			sb.append(els.Lane4Dir1 == -1 ? 9 : els.Lane4Dir1); // Char 4
			sb.append(els.Lane3Dir1 == -1 ? 9 : els.Lane3Dir1); // Char 3
			sb.append(els.Lane2Dir1 == -1 ? 9 : els.Lane2Dir1); // Char 2
			sb.append(els.Lane1Dir1 == -1 ? 9 : els.Lane1Dir1); // Char 1 of
																// blockage;
		} else { // ==2
			sb.append(els.SHDir2 == 0 ? 1 : els.SHDir2 == -1 ? 9 : els.SHDir2); // Char 11 of
																				// blockage;//(told
																				// by vera Sep. 5,
																				// 2003)

			// next 5 fields will be discarded (told by vera Sep. 5, 2003), so
			// we fill 9 (not in use)
			sb.append(9); // elsMain.Lane4Dir2); //char 10
			sb.append(9); // elsMain.Lane3Dir2); //char 9
			sb.append(9); // elsMain.Lane2Dir2); ///char 8

			sb.append(els.Lane7Dir2 == -1 ? 9 : els.Lane7Dir2); // Char 7
			sb.append(els.Lane6Dir2 == -1 ? 9 : els.Lane6Dir2); // Char 6
			sb.append(els.Lane5Dir2 == -1 ? 9 : els.Lane5Dir2); // Char 5
			sb.append(els.Lane4Dir2 == -1 ? 9 : els.Lane4Dir2); // Char 4
			sb.append(els.Lane3Dir2 == -1 ? 9 : els.Lane3Dir2); // Char 3
			sb.append(els.Lane2Dir2 == -1 ? 9 : els.Lane2Dir2); // Char 2
			sb.append(els.Lane1Dir2 == -1 ? 9 : els.Lane1Dir2); // Char 1 of
																// blockage;
		}
		return sb.toString();
	}

	public static IR_Item mergeELSIntoOneIR(T_ELS elsMain, T_ELS elsDepend) { // ,
																				// GeoInfo
																				// geoinfo)
																				// {
		log.debug("IR_Item.mergeELSIntoOneIR() Start, ELS ID1=" + elsMain.ELSID + ", ELS ID2=" + elsDepend.ELSID);

		IR_Main irmain = new IR_Main();
		irmain.ELS_ID1 = elsMain.ELSID;
		irmain.ELS_ID2 = elsDepend.ELSID;

		// most import thing is to find ir id from els id
		// irmain.IR_ID=findIRIDFromELSID(elsMain.ELSID);
		// if(irmain.IR_ID==IR_Item.INVALIDE_IR_ID)
		// needSave=true;
		//
		// //this mean that the ir id can not be found in either IR or His_IR
		// table
		// try {
		// irmain.IR_ID = DB_IR.generateNewIRNumber();
		// needSave=true;
		// }
		// catch (SQLException e) {
		// ErrorHandling.DBError(e);
		// }
		// }

		irmain.tunnel_x = 0;
		irmain.tunnel_y = 0;

		irmain.TEM_AP_STATUS = 0;
		irmain.ZONE_ID = 0;
		irmain.TYPE = (byte) elsMain.EventType;
		irmain.START_TIME = elsMain.StartDT;

		irmain.ROAD_NAME = DB_ExpWay_Code.getRoadName((int) elsMain.ExCode); // get
																				// road
																				// name
																				// from
																				// Express
																				// way
																				// code
		irmain.UP_POINT = elsMain.UpstreamRP;
		irmain.DN_POINT = elsMain.DownstreamRP;

		irmain.UP_LINK_ID = 0;
		irmain.DN_LINK_ID = 0;
		irmain.DIST_TO_LINK_UPNODE = 0;

		// irmain.START_X_COOR = 0;
		// irmain.START_Y_COOR = 0;
		// irmain.END_X_COOR = 0;
		// irmain.END_Y_COOR = 0;

		irmain.LOC_TYPE = (byte) (elsMain.ExCode == 0 ? 1 : 0);
		irmain.LOC_CODE = (byte) elsMain.LocType;

		// modified--if both els are over, then IR set as over Sep. 27,
		// 2004--Chen Gang
		// irmain.VERI_STATE = (byte) elsMain.EventQualif;
		if (elsMain.EventQualif == VERI_STATUS_OVER && elsDepend.EventQualif == VERI_STATUS_OVER) {
			irmain.VERI_STATE = VERI_STATUS_OVER;
		} else {
			irmain.VERI_STATE = (byte) elsMain.EventQualif;
			// modified Sep. 27, 2004--end

			// change els lan dir to ir blockage string
		}
		irmain.LANE_BLOCKAGE = getLaneBlockage(elsMain);

		irmain.CAM_ID = elsMain.CaptureImage;
		irmain.SOURCE = (byte) elsMain.Detector;
		irmain.SOURCE_OTH = elsMain.OtherDetector;
		irmain.COMMENTS = elsMain.Comment;
		irmain.END_TIME = elsMain.EndDT;

		irmain.DIR = (byte) elsMain.Direction;
		irmain.END_TIME = elsMain.EndDT;

		// set cause ir same as cause els for easy to change to corresponding ir
		// id
		irmain.CAUSE = (int) elsMain.CauseELS;

		if (elsMain.LocType == 1) { // exit
			irmain.LOC_DETAIL = "ccexi_" + elsMain.LocCode;
		} else if (elsMain.LocType == 2) { // entrance
			irmain.LOC_DETAIL = "ccent_" + elsMain.LocCode;

			// leave next 8 lines blank
		}
		irmain.UP_NODE_ID = 0;
		irmain.DN_NODE_ID = 0;
		irmain.UP_NODE_DESC = "";
		irmain.DN_NODE_DESC = "";
		irmain.UP_NODE_SITE_ID = 0;
		irmain.DN_NODE_SITE_ID = 0;
		irmain.DIST_TO_LINK_UPNODE = 0;
		irmain.DIST_TO_UPNODE = 0;

		irmain.CONGT_STATUS = 1; // because we have 2 els, which means it must
									// cause congestion
		irmain.CONGT_END_TIME = elsDepend.EndDT;
		irmain.CONGT_START_TIME = elsDepend.StartDT;

		irmain.Q_END_POINT = elsDepend.UpstreamRP;
		// irmain.Q_END_X_COOR = 0.0;
		// irmain.Q_END_Y_COOR = 0.0;

		irmain.simulated = (elsMain.Simulated == 1 ? true : false); // 0-not
																	// simulate,
																	// 1-simulated
		irmain.Partner = getIRPartners(elsMain, irmain.IR_ID);

		org.omg.CORBA.Any irtype = ELSTypeToIRType(elsMain, elsMain.els_type, irmain.IR_ID);

		// modified, Get GIS info directly from EMAS, Nov. 26, 2004--Chen Gang
		irmain.ZONE_ID = (byte) elsMain.Zone_ID;
		// irmain.IR_ID=elsMain.IR_ID;//IR ID should re-generate?
		irmain.START_X_COOR = elsMain.St_Pt_X;
		irmain.START_Y_COOR = elsMain.St_Pt_Y;
		irmain.END_X_COOR = elsMain.End_Pt_X;
		irmain.END_Y_COOR = elsMain.End_Pt_Y;

		irmain.Q_END_X_COOR = elsDepend.End_Pt_X;
		irmain.Q_END_Y_COOR = elsDepend.End_Pt_Y;

		// log.debug("IR_Item.mergeELSIntoOneIR(), To Call GeoInfo With IR ID="
		// + irmain.IR_ID);
		// //GeoInfo geoinfo=new GeoInfo(ipAddr, serviceNo, geoUserID,
		// geoPasswd);
		//
		// geoinfo.connect();
		// geoinfo.setIRMain(irmain);
		// geoinfo.disconnect();
		// log.debug("IR_Item.mergeELSIntoOneIR(), Call GeoInfo Done");
		// modified, end
		try {
			IR_Item item = IR_Item.create(UserProfile.getNullUserProfile(), irmain, irtype);
			// save to current db and get the ir id
			item.saveToDB();
			log.debug("IR_Item.mergeELSIntoOneIR() End, Aftr Call item.saveToDB(), IR ID=" + irmain.IR_ID + ", ELS ID1="
					+ irmain.ELS_ID1 + " ELS ID2=" + irmain.ELS_ID2);
			return item;
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return null;
		}
	}

	public static IR_Item ELSToIR(T_ELS elsMain) { // , GeoInfo geoinfo) {
		log.debug("IR_Item.ELSToIR() Start, ELS ID=" + elsMain.ELSID);

		IR_Main irmain = new IR_Main();

		irmain.ELS_ID1 = elsMain.ELSID;
		irmain.ELS_ID2 = IR_Item.INVALID_ELS_ID; // no els 2

		irmain.tunnel_x = 0;
		irmain.tunnel_y = 0;

		irmain.TEM_AP_STATUS = 0;
		irmain.ZONE_ID = 0;
		irmain.TYPE = (byte) elsMain.EventType;
		irmain.START_TIME = elsMain.StartDT;

		irmain.ROAD_NAME = DB_ExpWay_Code.getRoadName((int) elsMain.ExCode); // get
																				// road
																				// name
																				// from
																				// Express
																				// way
																				// code
		irmain.UP_POINT = elsMain.UpstreamRP;
		irmain.DN_POINT = elsMain.DownstreamRP;

		irmain.UP_LINK_ID = 0;
		irmain.DN_LINK_ID = 0;
		irmain.DIST_TO_LINK_UPNODE = 0;

		// irmain.START_X_COOR = 0;
		// irmain.START_Y_COOR = 0;
		// irmain.END_X_COOR = 0;
		// irmain.END_Y_COOR = 0;

		irmain.LOC_TYPE = (byte) (elsMain.ExCode == 0 ? 1 : 0);
		irmain.LOC_CODE = (byte) elsMain.LocType;
		irmain.VERI_STATE = (byte) elsMain.EventQualif;

		// change els lan dir to ir blockage string
		irmain.LANE_BLOCKAGE = getLaneBlockage(elsMain);

		irmain.CAM_ID = elsMain.CaptureImage;
		irmain.SOURCE = (byte) elsMain.Detector;
		irmain.SOURCE_OTH = elsMain.OtherDetector;
		irmain.COMMENTS = elsMain.Comment;
		irmain.END_TIME = elsMain.EndDT;

		irmain.DIR = (byte) elsMain.Direction;
		irmain.END_TIME = elsMain.EndDT;

		// set cause ir id as cause els id temporaily
		irmain.CAUSE = (int) elsMain.CauseELS;

		if (elsMain.LocType == 1) { // exit
			irmain.LOC_DETAIL = "ccexi_" + elsMain.LocCode;
		} else if (elsMain.LocType == 2) { // entrance
			irmain.LOC_DETAIL = "ccent_" + elsMain.LocCode;

			// leave next 8 lines blank
		}
		irmain.UP_NODE_ID = 0;
		irmain.DN_NODE_ID = 0;
		irmain.UP_NODE_DESC = "";
		irmain.DN_NODE_DESC = "";
		irmain.UP_NODE_SITE_ID = 0;
		irmain.DN_NODE_SITE_ID = 0;
		irmain.DIST_TO_LINK_UPNODE = 0;
		irmain.DIST_TO_UPNODE = 0;

		irmain.CONGT_STATUS = 0; // because we have only 1 els, which means it
									// must NOT cause congestion
		irmain.CONGT_END_TIME = 0; // elsDepend.EndDT;
		irmain.CONGT_START_TIME = 0; // elsDepend.StartDT;

		irmain.Q_END_POINT = 0; // elsDepend.UpstreamRP;
		irmain.Q_END_X_COOR = 0.0;
		irmain.Q_END_Y_COOR = 0.0;

		irmain.simulated = (elsMain.Simulated == 1 ? true : false); // 0-not
																	// simulate,
																	// 1-simulated
		irmain.Partner = getIRPartners(elsMain, irmain.IR_ID);

		org.omg.CORBA.Any irtype = ELSTypeToIRType(elsMain, elsMain.els_type, irmain.IR_ID);

		// modified, Get GIS info directly from EMAS, Nov. 26, 2004--Chen Gang
		irmain.ZONE_ID = (byte) elsMain.Zone_ID;
		// irmain.IR_ID=elsMain.IR_ID;//IR ID should re-generate?
		irmain.START_X_COOR = elsMain.St_Pt_X;
		irmain.START_Y_COOR = elsMain.St_Pt_Y;
		irmain.END_X_COOR = elsMain.End_Pt_X;
		irmain.END_Y_COOR = elsMain.End_Pt_Y;

		// log.debug("IR_Item.ELSToIR(), To Call GeoInfo With ELS ID=" +
		// elsMain.ELSID);
		// //GeoInfo geoinfo=new GeoInfo(ipAddr, serviceNo, geoUserID,
		// geoPasswd);
		// geoinfo.connect();
		// geoinfo.setIRMain(irmain);
		// geoinfo.disconnect();
		// log.debug("IR_Item.ELSToIR(), Call GeoInfo Done");
		// modified, Nov. 26, 2004-end

		try {
			IR_Item item = IR_Item.create(UserProfile.getNullUserProfile(), irmain, irtype);
			item.saveToDB();
			log.debug("IR_Item.ELSToIR() End, Aftr Call item.saveToDB(), IR ID=" + irmain.IR_ID + ", ELS ID1="
					+ irmain.ELS_ID1);
			return item;
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return null;
		}
	}

	public static boolean canBeMerged(T_ELS elsMain, T_ELS elsDepend) {
		// if elsDepend.CauseELS==elsMain.ELSID, then merge them together
		// get msg of elsMain
		if (elsDepend == null) { // no depend els
			return false;
		}

		if ((elsMain.ELSID == elsDepend.CauseELS) && (elsMain.ExCode == elsDepend.ExCode)
				&& (elsMain.UpstreamRP == elsDepend.DownstreamRP)) {
			return true;
		}
		return false;
	}

	// public static IR[] mergeELS(T_ELS elsMain, T_ELS elsDepend,GeoInfo
	// geoinfo) {
	// //if elsDepend.CauseELS==elsMain.ELSID, then merge them together
	// //get msg of elsMain
	// IR[] ret;
	// if(elsDepend==null){//no depend els
	// ret=new IR[1];
	// ret[0]=ELSToIR(elsMain,geoinfo);
	// }
	// else if (canBeMerged(elsMain,elsDepend)) {
	// ret = new IR[1];
	// ret[0] = mergeELSIntoOneIR(elsMain, elsDepend,geoinfo);
	// }
	// else {
	// ret = new IR[2];
	// ret[0] = ELSToIR(elsMain,geoinfo);
	// ret[1] = ELSToIR(elsDepend,geoinfo);
	// }
	// return ret;
	// }

	// private static T_ELS_VehInfo getEmptyVehInfo(){
	// T_ELS_VehInfo v=new T_ELS_VehInfo();
	// v.ELSID = 0;
	// v.VehArriveDT = 0;
	// v.VehCatTowed = 0;
	// v.VehCatTowing = 0;
	// v.VehCPBLLOT = 0;
	// v.VehDepartureDT =0;
	// v.VehEMASTCReport = 0;
	// v.VehIDTowed = 0;
	// v.VehIDTowing = 0;
	// v.VehNotifyDT = 0;
	// v.VehOfficerName = 0;
	// v.VehTowingCom = irtow[i].TOWING_COMPANY;
	// v.VehTowingType = irtow[i].TOWING_TYPE;
	// }

	public static T_ELS_VehInfo[] to_ELS_VehInfo(IR_Tow[] irtow, int els_id) {
		if (irtow == null || irtow.length == 0) {
			return new T_ELS_VehInfo[0];
		}
		T_ELS_VehInfo[] v = new T_ELS_VehInfo[irtow.length];
		for (int i = 0; i < irtow.length; i++) {
			v[i] = new T_ELS_VehInfo();
			v[i].ELSID = els_id;
			v[i].VehArriveDT = irtow[i].ARRI_DATE;
			v[i].VehCatTowed = irtow[i].TOWED_VEH_CAT;
			v[i].VehCatTowing = irtow[i].TOWING_VEH_CAT;
			v[i].VehCPBLLOT = irtow[i].CAR_PARK_NO;
			v[i].VehDepartureDT = irtow[i].DEPART_DATE;
			v[i].VehEMASTCReport = irtow[i].TC_REPORT_NO;
			v[i].VehIDTowed = irtow[i].TOWED_VEH_NO;
			v[i].VehIDTowing = irtow[i].TOWING_VEH_NO;
			v[i].VehNotifyDT = irtow[i].NOTIFY_DATE;
			v[i].VehOfficerName = irtow[i].OFFICER_NAME;
			v[i].VehTowingCom = irtow[i].TOWING_COMPANY;
			v[i].VehTowingType = irtow[i].TOWING_TYPE;
		}
		return v;
	}

	public static IR_Tow[] to_IR_Tow(T_ELS_VehInfo[] v) {
		if (v == null || v.length == 0) {
			return new IR_Tow[0];
		}
		IR_Tow[] irtow = new IR_Tow[v.length];
		for (int i = 0; i < v.length; i++) {
			irtow[i] = new IR_Tow();
			irtow[i].IR_ID = v[i].ELSID;
			irtow[i].ARRI_DATE = v[i].VehArriveDT;
			irtow[i].TOWED_VEH_CAT = (byte) v[i].VehCatTowed;
			irtow[i].TOWING_VEH_CAT = (byte) v[i].VehCatTowing;
			irtow[i].CAR_PARK_NO = v[i].VehCPBLLOT;
			irtow[i].DEPART_DATE = v[i].VehDepartureDT;
			irtow[i].TC_REPORT_NO = v[i].VehEMASTCReport;
			irtow[i].TOWED_VEH_NO = v[i].VehIDTowed;
			irtow[i].TOWING_VEH_NO = v[i].VehIDTowing;
			irtow[i].NOTIFY_DATE = v[i].VehNotifyDT;
			irtow[i].OFFICER_NAME = v[i].VehOfficerName;
			irtow[i].TOWING_COMPANY = v[i].VehTowingCom;
			irtow[i].TOWING_TYPE = (byte) v[i].VehTowingType;
		}
		return irtow;
	}

	// convert an any which contains els type into other any which contains ir
	// type
	public static org.omg.CORBA.Any ELSTypeToIRType(T_ELS els_main, org.omg.CORBA.Any els_type, int ir_id) {
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		switch (els_main.EventType) {
		case IR_Type_Base.TYPE_Accident:
			T_ELS_Accident t_acc = T_ELS_AccidentHelper.extract(els_type);
			IR_Accident ir_ac = IR_Type_Accident_Item.to_IR_Accident(els_main, t_acc, ir_id);
			IR_AccidentHelper.insert(any, ir_ac);
			return any;

		case IR_Type_Base.TYPE_RoadWork:
			T_ELS_Roadwork t_rd = T_ELS_RoadworkHelper.extract(els_type);
			IR_RoadWork ir_rd = IR_Type_RoadWork_Item.to_IR_Roadwork(els_main, t_rd, ir_id);
			IR_RoadWorkHelper.insert(any, ir_rd);
			return any;

		case IR_Type_Base.TYPE_VehicleBreakdown:
			T_ELS_VehicleBreakdown t_vb = T_ELS_VehicleBreakdownHelper.extract(els_type);
			IR_VehicleBreakdown ir_vb = IR_Type_VehicleBreakdown_Item.to_IR_VehicleBreakdown(els_main, t_vb, ir_id);
			IR_VehicleBreakdownHelper.insert(any, ir_vb);
			return any;

		case IR_Type_Base.TYPE_Weather:
			T_ELS_Weather t_we = T_ELS_WeatherHelper.extract(els_type);
			IR_Weather ir_we = IR_Type_Weather_Item.to_IR_Weather(els_main, t_we, ir_id);
			IR_WeatherHelper.insert(any, ir_we);
			return any;

		case IR_Type_Base.TYPE_Obstacle:
			T_ELS_Obstacle t_ob = T_ELS_ObstacleHelper.extract(els_type);
			IR_Obstacle ir_ob = IR_Type_Obstacle_Item.to_IR_Obstacle(els_main, t_ob, ir_id);
			IR_ObstacleHelper.insert(any, ir_ob);
			return any;

		case IR_Type_Base.TYPE_RoadBlock: // no special data for it
			T_ELS_Roadblock t_rb = T_ELS_RoadblockHelper.extract(els_type);
			IR_RoadBlock ir_rb = IR_Type_RoadBlock_Item.to_IR_Roadblock(els_main, t_rb, ir_id);
			IR_RoadBlockHelper.insert(any, ir_rb);
			return any;

		case IR_Type_Base.TYPE_SlowTraffic:
			T_ELS_SlowTraffic t_st = T_ELS_SlowTrafficHelper.extract(els_type);
			IR_SlowTraffic ir_sl = IR_Type_SlowTraffic_Item.to_IR_SlowTraffic(els_main, t_st, ir_id);
			IR_SlowTrafficHelper.insert(any, ir_sl);
			return any;

		case IR_Type_Base.TYPE_Miscellaneous: // no special data for it
			T_ELS_Misc t_mi = T_ELS_MiscHelper.extract(els_type);
			IR_Miscellaneous ir_mi = IR_Type_Miscellaneous_Item.to_IR_Misc(els_main, t_mi, ir_id);
			IR_MiscellaneousHelper.insert(any, ir_mi);
			return any;

		case IR_Type_Base.TYPE_Diversion: // no special data for it
			T_ELS_Diversion t_di = T_ELS_DiversionHelper.extract(els_type);
			IR_Diversion ir_di = IR_Type_Diversion_Item.to_IR_Diversion(els_main, t_di, ir_id);
			IR_DiversionHelper.insert(any, ir_di);
			return any;

		case IR_Type_Base.TYPE_UnattendedVehicle:
			T_ELS_UnattendedVehicle t_un = T_ELS_UnattendedVehicleHelper.extract(els_type);
			IR_UnattendedVehicle ir_un = IR_Type_UnattendedVehicle_Item.to_IR_UnattendedVehicle(els_main, t_un, ir_id);
			IR_UnattendedVehicleHelper.insert(any, ir_un);
			return any;
		// case IR_Item.Demonstration: //removed
		// case IR_Item.StrayAnimal: //removed
		// case IR_Item.Undefined: //remove
		// case IR_Item.Deviation: //removed
		// case IR_Item.Convoy: //removed
		default:
			Exception e = new Exception("Warning: wrong els type:" + els_main.EventType);
			ErrorHandling.MiscError(e);
			return null;
		}

	}

	public boolean onExpway() {
		return _irmain.LOC_TYPE == 0 || _irmain.LOC_TYPE == 1; // aterial=2;tunnel=1
	}

	public static boolean onExpway(IR ir) {
		return ir.irmain.LOC_TYPE == 0 || ir.irmain.LOC_TYPE == 1;
	}

	public static boolean onExpway(int hist_ir_id) {
		try {
			byte loc_type = DB_His_IR.getLocType(hist_ir_id);
			return loc_type == 0 || loc_type == 1;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	public Integer getIR_IDAsInteger() {
		return Integer.valueOf(_irmain.IR_ID);
	}

	public int getIR_ID() {
		return _irmain.IR_ID;
	}

	// set ir id of irmain, ir partner and ir type
	public void setIR_ID(int ir_id) {
		_irmain.IR_ID = ir_id;
		if (_irmain.Partner != null) {
			for (int i = 0; i < _irmain.Partner.length; i++) {
				_irmain.Partner[i].IR_ID = _irmain.IR_ID;
			}
		}
		// we get the ir id and set the id of its ir type
		_irtype_item.setIRID(_irmain.IR_ID);
	}

	public boolean sendIRKeyToAllCCMs() {
		IRKeyStruct data = IR_Item.getIRKeyStruct(_irmain, _irex);
		CorbaEventChannel.sendIRKeyToAllCCM(data);
		return true;
	}

	synchronized public static int generateSimulateIRID(IR_Item item) {
		int ir_id = -1;
		try {
			ir_id = DB_IR.generateSimulateIRNumber();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
		// set ir id of all sub-fields
		item.setIR_ID(ir_id);
		return ir_id;
	}

	public int getIFM_AP_Status() {
		return _irmain.TEM_AP_STATUS;
	}

	public int requestAP_ELS1(int els_id1) {
		log.debug("IR_Item().requestAP_ELS1, ELS ID1=" + els_id1 + ", IR ID=" + _irmain.IR_ID);
		return APHandling.RequestAP_ELS1(els_id1, _irmain.IR_ID);
	}

	public int requestAP_ELS2(int els_id2) {
		log.debug("IR_Item().requestAP_ELS2, ELS ID2=" + els_id2 + ", IR ID=" + _irmain.IR_ID);
		return APHandling.RequestAP_ELS2(els_id2, _irmain.IR_ID);
	}

	public int requestAP_ELS_ST(int els_id) {
		log.debug("IR_Item().requestAP_ELS_ST, ELS ID=" + els_id + ", IR ID=" + _irmain.IR_ID);
		return APHandling.handleAP_ST(_irmain.IR_ID);

	}

	public int getVeriState() {
		return _irmain.VERI_STATE;
	}

	public boolean isSimulated() {
		return _irmain.simulated;
	}

	public boolean isDispatchVRS() {
		return _irmain.DISPATCHED_VRS;
	}

	public long getDispatchVRS_TIME() {
		return _irmain.DISPATCH_VRS_TIME;
	}

	public void setDispatchVRS_TIME(long tTime) {
		_irmain.DISPATCH_VRS_TIME = tTime;
	}

	public boolean isDispatchLTM() {
		return _irmain.DISPATCHED_LTM;
	}

	public long getDispatchLTM_TIME() {
		return _irmain.DISPATCH_LTM_TIME;
	}

	public void setDispatchLTM_TIME(long tTime) {
		_irmain.DISPATCH_LTM_TIME = tTime;
	}

	public void dispatchChecking() {
		if (isDispatchVRS()) {
			if (_irmain.DISPATCH_VRS_TIME == 0 || !isValidTime(_irmain.DISPATCH_VRS_TIME))
				_irmain.DISPATCH_VRS_TIME = System.currentTimeMillis();
		} else {
			_irmain.DISPATCH_VRS_TIME = 0;
		}

		if (isDispatchLTM()) {
			if (_irmain.DISPATCH_LTM_TIME == 0 || !isValidTime(_irmain.DISPATCH_LTM_TIME))
				_irmain.DISPATCH_LTM_TIME = System.currentTimeMillis();
		} else {
			_irmain.DISPATCH_LTM_TIME = 0;
		}
	}

	public boolean isValidTime(long t) {

		long tMax = System.currentTimeMillis() + 7L * 24L * 60L * 60L * 1000L;
		long tMin = System.currentTimeMillis() - 7L * 24L * 60L * 60L * 1000L;

		if (t > tMin && t < tMax)
			return true;
		else
			return false;
	}

	public boolean tunnelTotalClosure() {
		return _irmain.LOC_TYPE == LOC_TYPE_TUNNEL && _irmain.LOC_CODE == LOC_CODE_MAIN
				&& _irmain.LANE_BLOCKAGE.indexOf('1') == -1 && _irmain.LANE_BLOCKAGE.indexOf('4') == -1 && !isSTIR();
	}

	public boolean isOver() {
		return _irmain.VERI_STATE == IR_Item.VERI_STATUS_OVER;
	}

	public boolean isAnticipated() {
		return _irmain.VERI_STATE == IR_Item.VERI_STATUS_ANTICIPATED;
	}

	public boolean isNotify() {
		return _irmain.VERI_STATE == IR_Item.VERI_STATUS_NOTIFIED;
	}

	public boolean needSendNewToDEM() {
		// for a new IR, if IR status==over, notified or anticipated, do NOT
		// send to DEM
		if (GlobalVars.isPlatformMode()) {
			if (isEAJunctionIR() || isEASubJunctionIR())
				return false;
			if (isDispatchVRS() || isDispatchLTM())
				return !isOver();
			else
				return !isAnticipated() && !isNotify() && !isOver();
		} else {
			return false;
		}
	}

	public boolean needSendNewJunctionToDEM() {
		// for a new IR, if IR status==over, notified or anticipated, do NOT
		// send to DEM
		if (GlobalVars.isPlatformMode()) {
			if (isEAJunctionIR() || isEASubJunctionIR()) {
				if (isDispatchVRS() || isDispatchLTM())
					return !isOver();
				else
					return !isAnticipated() && !isNotify() && !isOver();
			} else
				return false;
		} else {
			return false;
		}
	}

	public boolean needSendUpdateToDEM() {
		// for a updated IR, if IR status=notified or anticipated, do NOT send
		// to DEM
		// unless with dispatch
		if (GlobalVars.isPlatformMode()) {
			if (isEAJunctionIR() || isEASubJunctionIR())
				return false;
			if (isDispatchVRS() || isDispatchLTM())
				return true;
			else
				return !isAnticipated() && !isNotify();
		} else {
			return false;
		}
	}

	public boolean needSendUpdateJunctionToDEM() {
		// for a updated IR, if IR status=notified or anticipated, do NOT send
		// to DEM
		// unless with dispatch
		if (GlobalVars.isPlatformMode()) {
			if (isEAJunctionIR() || isEASubJunctionIR()) {
				if (isDispatchVRS() || isDispatchLTM())
					return true;
				else
					return !isAnticipated() && !isNotify();
			} else
				return false;
		} else {
			return false;
		}
	}

	public long getStartTime() {
		return _irmain.START_TIME;
	}

	public IRKeyStruct getIRKeyStruct() {
		IRKeyStruct data = IR_Item.getIRKeyStruct(_irmain, _irex);
		return data;
	}

	public static IRKeyStruct getIRKeyStruct(IR_Main irmain, IR_Ex irex) {
		IRKeyStruct data = new IRKeyStruct();
		data.DP_KM_MARK = irmain.DN_POINT; // start point

		// start point x,y are down point x,y
		data.DP_X = irmain.START_X_COOR;
		data.DP_Y = irmain.START_Y_COOR;

		data.IP_STATUS = irmain.TEM_AP_STATUS;
		data.IR_ID = irmain.IR_ID;
		data.ROAD_NAME = irmain.ROAD_NAME;
		data.DIR = irmain.DIR;
		data.SIMULATED = irmain.simulated;
		data.IMPORTANT = irex.important;
		data.START_TIME = irmain.START_TIME;
		data.STATE = irmain.VERI_STATE;
		data.TYPE = irmain.TYPE;
		data.ZONE_ID = irmain.ZONE_ID;

		// newly added
		data.LOC_CODE = irmain.LOC_CODE;
		data.LOC_TYPE = irmain.LOC_TYPE;
		data.LANE_BLOCKAGE = irmain.LANE_BLOCKAGE;

		data.els_id1 = irmain.ELS_ID1;
		data.els_id2 = irmain.ELS_ID2; // added for KPE

		data.tunnel_x = irmain.tunnel_x;
		data.tunnel_y = irmain.tunnel_y;
		data.displayIrId = irex.link_ir_id;
		data.max_q_end_point = irex.maxqEndPoint;
		data.congEndLocation = irmain.congEndLocation;

		return data;
	}

	public boolean sendIRClosureMsgToAllCCMs() {
		// OI engine sends an IR closure message (with IR number)
		// to all other CCMs for them to remove it from GUI IR list;
		IRKeyStruct data = IR_Item.getIRKeyStruct(_irmain, _irex);
		log.info("IR_Item.sendIRClosureMsgToAllCCMs(), IR_ID=" + data.IR_ID + ", els_id=" + data.els_id1 + ", state="
				+ data.STATE);
		CorbaEventChannel.sendIRClosureMsgToAllCCM(data);
		return true;
	}

	public boolean sendIRUpdateMsgToAllCCMs() {
		// OI engine sends an IR closure message (with IR number)
		// to all other CCMs for them to remove it from GUI IR list;
		log.info("IR_Item.sendIRUpdateMsgToAllCCMs(), IR_ID=" + _irmain.IR_ID);
		IRKeyStruct data = IR_Item.getIRKeyStruct(_irmain, _irex);
		CorbaEventChannel.sendIRUpdateMsgToAllCCM(data);
		return true;
	}

	public boolean sendIPReadyMsgToAllCCMs() {
		// OI engine sends an IP from DEM to tell all CCMs
		IRKeyStruct data = IR_Item.getIRKeyStruct(_irmain, _irex);
		data.IP_STATUS = IPHandling.IP_READY;
		CorbaEventChannel.sendIRUpdateMsgToAllCCM(data);
		return true;
	}

	public boolean sendIPExecuteMsgToAllCCMs() {
		// OI engine sends an IP from DEM to tell all CCMs
		IRKeyStruct data = IR_Item.getIRKeyStruct(_irmain, _irex);
		data.IP_STATUS = IPHandling.IP_EXECUTED;
		CorbaEventChannel.sendIRUpdateMsgToAllCCM(data);
		return true;
	}

	public boolean sendIPExceptionMsgToAllCCMs(short errCode) {
		// OI engine sends an IP from DEM to tell all CCMs
		IRKeyStruct data = IR_Item.getIRKeyStruct(_irmain, _irex);
		data.IP_STATUS = errCode;
		CorbaEventChannel.sendIRUpdateMsgToAllCCM(data);
		return true;
	}

	public boolean sendPartialIRUpdateToDEM() {
		structPartialIR partial = getPartialIR();
		if (partial.req_ip) {
			IPHandling.addWaitingIRID(partial.id);
		}
		return IR_Partial_Item.sendUpdateToDEM(partial);
	}

	public boolean sendPartialIRFinishToDEM() {
		structPartialIR partial = getPartialIR();
		return IR_Partial_Item.sendFinishToDEM(partial);
	}

	public boolean sendPartialIRNewToDEM() {
		structPartialIR partial = getPartialIR();
		if (partial.req_ip) {
			IPHandling.addWaitingIRID(partial.id);
		}
		return IR_Partial_Item.sendNewToDEM(partial);
	}

	public boolean sendPartialIRCloseToDEM() {
		structPartialIR partial = getPartialIR();
		if (partial.req_ip) {
			IPHandling.addWaitingIRID(partial.id);
		}
		return IR_Partial_Item.sendClosureToDEM(partial);
	}

	public boolean sendIRFinishMsgToAllCCMs() {
		// OI engine sends an IR finish message (with IR number)
		IRKeyStruct data = IR_Item.getIRKeyStruct(_irmain, _irex);
		CorbaEventChannel.sendIRFinishMsgToAllCCM(data);
		return true;
	}

	public void saveToDB() {
		log.debug("IR_Item.saveToDB() Start, IR Item=" + this.toString());
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection(false);
			int temp = DB_IR.save(conn, _irmain, _irex);
			// set ir id of irmain, partner and irtype
			setIR_ID(temp);
			log.debug("IR_Item.saveToDB(), Saving " + _irtype_item.getClass().getName());
			_irtype_item.saveToDB(conn);
			conn.commit();
			log.debug("IR_Item.saveToDB() End, IR ID=" + this.getIR_ID());
		} catch (Exception e) {
			DB_Connection.rollback(conn);
			ErrorHandling.DBError(e);
			log.debug("IR_Item.saveToDB() Failed, IR ID=" + this.getIR_ID());
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
	}

	// ver 6.25 void --> int, to have a return value
	public int saveToHisDB() {
		log.debug("IR_Item.saveToHisDB() Start, IR Item=" + this.toString());
		Connection conn = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			conn.setAutoCommit(false);
			DB_His_IR.save(conn, _irmain, _irex);
			_irtype_item.saveToHisDB(conn);
			conn.commit();
			log.debug("IR_Item.saveToHisDB() End, IR ID=" + this.getIR_ID());
			return GlobalVars.RETURN_SUCCESS; // ver 6.25 return 0 when update
												// database success
		} catch (Exception e) {
			DB_Connection.rollback(conn);
			ErrorHandling.DBError(e);
			log.debug("IR_Item.saveToHisDB() Failed, IR ID=" + this.getIR_ID());
			return GlobalVars.RETURN_FAILED; // ver 6.25 return -1 when update
												// database failure
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
	}

	public void deleteFromDB() {
		try {
			DB_IR.delete(_irmain.IR_ID);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
	}

	public void updateDB() {
		try {
			if (!DB_IR.exists(_irmain.IR_ID)) { // this is a new IR, need save
				saveToDB();
			} else { // this ir already in table IR, so we update it
				updateVariedFields();
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
	}

	private void updateVariedFields() {
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			conn.setAutoCommit(false);

			// only update IR main for the fields that possibly changed
			DB_IR.updateIRMain(conn, _irmain);
			DB_IR.updateIREx(conn, _irmain.IR_ID, _irex);
			// chen save ir type, delete it and its tow (if any)
			_irtype_item.deleteFromDB(conn);
			// then save it
			_irtype_item.saveToDB(conn);
			conn.commit();
		} catch (Exception e) {
			DB_Connection.rollback(conn);
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
	}

	public void updateHisDB() {
		Connection conn = null;
		try {
			conn = DB_Connection.getHistoryConnection(false);
			DB_His_IR.delete(conn, _irmain.IR_ID);
			DB_His_IR.save(conn, _irmain, _irex);
			_irtype_item.saveToHisDB(conn);
			DB_Connection.commit(conn);
		} catch (Exception e) {
			DB_Connection.rollback(conn);
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
	}

	public boolean updateELSIDsToDB() {
		try {
			DB_IR.updateELSIDs(_irmain.IR_ID, _irmain.ELS_ID1, _irmain.ELS_ID2);
			return true;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	public boolean updateELSIDsToHisDB() {
		try {
			DB_His_IR.updateELSIDs(_irmain.IR_ID, _irmain.ELS_ID1, _irmain.ELS_ID2);
			return true;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	public void setIFM_Status(byte ifm_status) {
		_irmain.TEM_AP_STATUS = ifm_status;
		updateIFM_StatusToDB();
	}

	private boolean updateIFM_StatusToDB() {
		try {
			DB_IR.updateIFM_Status(_irmain.IR_ID, _irmain.TEM_AP_STATUS);
			return true;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	public static IR_Item retrieveFromHisDB(UserProfile user_profile, int ir_id) {
		Connection conn = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			IR_Main irmain = DB_His_IR.getIRMain(conn, ir_id);
			switch (irmain.TYPE) {
			case IR_Type_Base.TYPE_Accident:
				IR_Accident ir_ac = DB_His_IR.getIR_Accident(conn, ir_id);
				return new IR_Item(user_profile, irmain, ir_ac);

			case IR_Type_Base.TYPE_RoadWork:
				IR_RoadWork ir_rd = DB_His_IR.getIR_RoadWork(conn, ir_id);
				return new IR_Item(user_profile, irmain, ir_rd);

			case IR_Type_Base.TYPE_VehicleBreakdown:
				IR_VehicleBreakdown ir_vb = DB_His_IR.getIR_VehicleBreakdown(conn, ir_id);
				return new IR_Item(user_profile, irmain, ir_vb);

			case IR_Type_Base.TYPE_Weather:
				IR_Weather ir_we = DB_His_IR.getIR_Weather(conn, ir_id);
				return new IR_Item(user_profile, irmain, ir_we);

			case IR_Type_Base.TYPE_Obstacle:
				IR_Obstacle ir_ob = DB_His_IR.getIR_Obstacle(conn, ir_id);
				return new IR_Item(user_profile, irmain, ir_ob);

			case IR_Type_Base.TYPE_RoadBlock: // no special data for it
				IR_RoadBlock ir_rb = new IR_RoadBlock();
				return new IR_Item(user_profile, irmain, ir_rb);

			case IR_Type_Base.TYPE_SlowTraffic:
				IR_SlowTraffic ir_sl = DB_His_IR.getIR_SlowTraffic(conn, ir_id);
				return new IR_Item(user_profile, irmain, ir_sl);

			case IR_Type_Base.TYPE_Miscellaneous: // no special data for it
				IR_Miscellaneous ir_mi = DB_His_IR.getIR_Miscellaneous(conn, ir_id); // )new IR_Miscellaneous();
				return new IR_Item(user_profile, irmain, ir_mi);

			case IR_Type_Base.TYPE_Diversion: // no special data for it
				IR_Diversion ir_di = new IR_Diversion();
				return new IR_Item(user_profile, irmain, ir_di);

			case IR_Type_Base.TYPE_UnattendedVehicle:
				IR_UnattendedVehicle ir_un = DB_His_IR.getIR_UnattendedVehicle(conn, ir_id);
				return new IR_Item(user_profile, irmain, ir_un);

			// added form KPE, Sep.05, 2005, Chen Gang
			case IR_Type_Base.TYPE_Fire: // no special data for it
				IR_Fire ir_fire = new IR_Fire();
				return new IR_Item(user_profile, irmain, ir_fire);

			case IR_Type_Base.TYPE_PlantFailure:
				IR_PlantFailure ir_pfailure = DB_His_IR.getIR_PlantFailure(conn, ir_id);
				return new IR_Item(user_profile, irmain, ir_pfailure);

			case IR_Type_Base.TYPE_ReverseFlow: // no special data for it
				IR_ReverseFlow ir_rflow = new IR_ReverseFlow();
				return new IR_Item(user_profile, irmain, ir_rflow);
			// added form KPE, Sep.05, 2005, End

			default:
				Exception e = new Exception("Wrong IR Type Found for IR ID=" + ir_id + ",IR Type=" + irmain.TYPE);
				ErrorHandling.MiscError(e);
				return null;
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return null;
		} finally {
			DB_Connection.close(conn);
		}
	}

	public structPartialIR getPartialIR() {
		structPartialIR pir = new structPartialIR();
		pir.id = _irmain.IR_ID;
		pir.zone_id = _irmain.ZONE_ID;
		pir.type = _irmain.TYPE;
		pir.sdt_date = _irmain.START_TIME;
		pir.edt_date = _irmain.END_TIME;
		pir.dir = _irmain.DIR;

		pir.road_name = _irmain.ROAD_NAME;
		pir.up_point = _irmain.UP_POINT;
		pir.dn_point = _irmain.DN_POINT;
		pir.up_link_id = _irmain.UP_LINK_ID;
		pir.dn_link_id = _irmain.DN_LINK_ID;

		pir.start_x_coor = _irmain.START_X_COOR;
		pir.start_y_coor = _irmain.START_Y_COOR;

		pir.up_node_id = _irmain.UP_NODE_ID;
		pir.dn_node_id = _irmain.DN_NODE_ID;
		pir.up_node_desc = _irmain.UP_NODE_DESC;
		pir.dn_node_desc = _irmain.DN_NODE_DESC;

		pir.up_site_id = _irmain.UP_NODE_SITE_ID;
		pir.dn_site_id = _irmain.DN_NODE_SITE_ID;
		pir.dist_to_upnode = _irmain.DIST_TO_UPNODE;

		pir.loc_type = _irmain.LOC_TYPE;
		pir.loc_code = _irmain.LOC_CODE;
		pir.loc_detail = _irmain.LOC_DETAIL;
		pir.veri_state = _irmain.VERI_STATE;
		pir.lane_blockage = _irmain.LANE_BLOCKAGE;

		pir.source = _irmain.SOURCE;
		pir.cause = _irmain.CAUSE; // .SOURCE;
		pir.dist_to_link_upnode = _irmain.DIST_TO_LINK_UPNODE;

		pir.congt_status = _irmain.CONGT_STATUS == 1 ? true : false;

		pir.congt_sdt_date = _irmain.CONGT_START_TIME;
		pir.congt_end_date = _irmain.CONGT_END_TIME;

		pir.q_end_point = _irmain.Q_END_POINT;
		pir.q_end_x_coor = _irmain.Q_END_X_COOR; // Missing population of
													// Q_END_X_COOR
		pir.q_end_y_coor = _irmain.Q_END_Y_COOR;

		pir.req_ip = (_irmain.TEM_AP_STATUS == IPHandling.IP_REQUEST_IN_PROGRESS ? true : false);

		pir.simulate_flag = _irmain.simulated;

		pir.time_of_removal = _irtype_item.getTIME_OF_REMOVAL();
		pir.type_detail = _irtype_item.getTypeDetail();
		pir.fatal_no = _irtype_item.getFATAL_NO();
		pir.serious_no = _irtype_item.getSERIOUS_NO();
		pir.slight_no = _irtype_item.getSLIGHT_NO();
		pir.visibility = _irtype_item.getVISIBILITY();

		// version 6.30
		// change while doing LTOC C3 CR
		// pir.comments = _irmain.FAX_COMMENTS;
		pir.comments = _irmain.COMMENTS;

		pir.dispatch_vrs_time = _irmain.DISPATCH_VRS_TIME;
		pir.dispatch_ltm_time = _irmain.DISPATCH_LTM_TIME;

		// version EA Updates
		pir.important = _irex.important == true ? 0 : 1;
		pir.nb_of_veh = _irex.nbOfVehicle;
		pir.display_link_id = _irex.link_ir_id;

		pir.congEndLocation = _irmain.congEndLocation;

		// for LTOC C3
		pir.end_x_coor = _irmain.END_X_COOR;
		pir.end_y_coor = _irmain.END_Y_COOR;
		pir.other_source = _irmain.SOURCE_OTH;
		pir.cam_id = _irmain.CAM_ID;
		pir.max_q_length = _irex.maxqEndPoint;
		pir.tunnel_x = _irmain.tunnel_x;
		pir.tunnel_y = _irmain.tunnel_y;
		pir.fax_comments = _irmain.FAX_COMMENTS;

		return pir;
	}

	public void logCMD(String cmd_type) {
		DB_His_Log.logIRCmd(_user_profile, this.getIR(), cmd_type);
	}

	@Override
	public String toString() {
		StringBuffer sb = new StringBuffer();
		sb.append("IR Main=");
		sb.append(_irmain.toString());
		sb.append("IR Type=");
		sb.append(_irtype_item.toString());
		if (_irex != null) {
			sb.append(", IR Display Link ID=");
			sb.append(_irex.link_ir_id);
			sb.append(", important=");
			sb.append(_irex.important);
			sb.append(", nb_of_veh=");
			sb.append(_irex.nbOfVehicle);
			sb.append(", MaxQEndPoint=");
			sb.append(_irex.maxqEndPoint);
		}
		if (_user_profile != null) {
			sb.append("UserProfile=");
			sb.append(_user_profile.toString());
		} else {
			sb.append("User Profile=null");
		}
		return sb.toString();
	}

	public static IR_Main cloneIRMain(IR_Main irmain) {
		IR_Main temp = new IR_Main();
		temp.CAM_ID = irmain.CAM_ID;
		temp.CAUSE = irmain.CAUSE;
		temp.COMMENTS = irmain.COMMENTS;
		temp.CONGT_END_TIME = irmain.CONGT_END_TIME;
		temp.CONGT_START_TIME = irmain.CONGT_START_TIME;
		temp.CONGT_STATUS = irmain.CONGT_STATUS;

		temp.DIR = irmain.DIR;
		temp.DIST_TO_LINK_UPNODE = irmain.DIST_TO_LINK_UPNODE;
		temp.DIST_TO_UPNODE = irmain.DIST_TO_UPNODE;
		temp.DN_LINK_ID = irmain.DN_LINK_ID;
		temp.DN_NODE_DESC = irmain.DN_NODE_DESC;
		temp.DN_NODE_ID = irmain.DN_NODE_ID;
		temp.DN_POINT = irmain.DN_POINT;

		temp.ELS_ID1 = irmain.ELS_ID1;
		temp.ELS_ID2 = irmain.ELS_ID2;

		temp.tunnel_x = irmain.tunnel_x;
		temp.tunnel_y = irmain.tunnel_y;

		temp.END_TIME = irmain.END_TIME;
		temp.END_X_COOR = irmain.END_X_COOR;
		temp.END_Y_COOR = irmain.END_Y_COOR;

		temp.TEM_AP_STATUS = irmain.TEM_AP_STATUS;
		temp.IR_ID = irmain.IR_ID;

		temp.LANE_BLOCKAGE = irmain.LANE_BLOCKAGE;
		temp.LOC_CODE = irmain.LOC_CODE;
		temp.LOC_DETAIL = irmain.LOC_DETAIL;
		temp.LOC_TYPE = irmain.LOC_TYPE;

		temp.Partner = clonePartners(irmain.Partner);

		temp.Q_END_POINT = irmain.Q_END_POINT;
		temp.Q_END_X_COOR = irmain.Q_END_X_COOR;
		temp.Q_END_Y_COOR = irmain.Q_END_Y_COOR;

		temp.ROAD_NAME = irmain.ROAD_NAME;

		temp.simulated = irmain.simulated;
		temp.SOURCE = irmain.SOURCE;
		temp.SOURCE_OTH = irmain.SOURCE_OTH;
		temp.START_TIME = irmain.START_TIME;
		temp.START_X_COOR = irmain.START_X_COOR;
		temp.START_Y_COOR = irmain.START_Y_COOR;

		temp.TYPE = irmain.TYPE;

		temp.UP_LINK_ID = irmain.UP_LINK_ID;
		temp.UP_NODE_DESC = irmain.UP_NODE_DESC;
		temp.UP_NODE_ID = irmain.UP_NODE_ID;
		temp.UP_NODE_SITE_ID = irmain.UP_NODE_SITE_ID;
		temp.UP_POINT = irmain.UP_POINT;

		temp.VERI_STATE = irmain.VERI_STATE;
		temp.ZONE_ID = irmain.ZONE_ID;
		return temp;
	}

	private static IR_Partner[] clonePartners(IR_Partner[] partners) {
		IR_Partner temp[] = new IR_Partner[partners.length];
		for (int i = 0; i < temp.length; i++) {
			temp[i] = clonePartner(partners[i]);
		}
		return temp;
	}

	private static IR_Partner clonePartner(IR_Partner p) {
		IR_Partner temp = new IR_Partner();
		temp.ARRI_DATE = p.ARRI_DATE;
		temp.DEPART_DATE = p.DEPART_DATE;
		temp.IR_ID = p.IR_ID;
		temp.NOTIFY_DATE = p.NOTIFY_DATE;
		temp.OFFICER_NAME = p.OFFICER_NAME;
		temp.TYPE = p.TYPE;
		temp.VEH_NUM = p.VEH_NUM;
		return temp;
	}

	private IR_Item(UserProfile user_profile, IR_Main irmain, IR_Accident ir_ac) {
		_user_profile = user_profile;
		_irmain = irmain;
		_irtype_item = new IR_Type_Accident_Item(ir_ac);
	}

	private IR_Item(UserProfile user_profile, IR_Main irmain, IR_Diversion ir_di) {
		_user_profile = user_profile;

		_irmain = irmain;
		_irtype_item = new IR_Type_Diversion_Item(ir_di);
	}

	private IR_Item(UserProfile user_profile, IR_Main irmain, IR_Miscellaneous ir_mi) {
		_user_profile = user_profile;

		_irmain = irmain;
		_irtype_item = new IR_Type_Miscellaneous_Item(ir_mi);
	}

	private IR_Item(UserProfile user_profile, IR_Main irmain, IR_Obstacle ir_ob) {
		_user_profile = user_profile;

		_irmain = irmain;
		_irtype_item = new IR_Type_Obstacle_Item(ir_ob);
	}

	private IR_Item(UserProfile user_profile, IR_Main irmain, IR_RoadBlock ir_rb) {
		_user_profile = user_profile;

		_irmain = irmain;
		_irtype_item = new IR_Type_RoadBlock_Item(ir_rb);
	}

	private IR_Item(UserProfile user_profile, IR_Main irmain, IR_RoadWork ir_rw) {
		_user_profile = user_profile;

		_irmain = irmain;
		_irtype_item = new IR_Type_RoadWork_Item(ir_rw);
	}

	private IR_Item(UserProfile user_profile, IR_Main irmain, IR_SlowTraffic ir_sl) {
		_user_profile = user_profile;

		_irmain = irmain;
		_irtype_item = new IR_Type_SlowTraffic_Item(ir_sl);
	}

	private IR_Item(UserProfile user_profile, IR_Main irmain, IR_UnattendedVehicle ir_un) {
		_user_profile = user_profile;

		_irmain = irmain;
		_irtype_item = new IR_Type_UnattendedVehicle_Item(ir_un);
	}

	private IR_Item(UserProfile user_profile, IR_Main irmain, IR_VehicleBreakdown ir_ve) {
		_user_profile = user_profile;

		_irmain = irmain;
		_irtype_item = new IR_Type_VehicleBreakdown_Item(ir_ve);
	}

	private IR_Item(UserProfile user_profile, IR_Main irmain, IR_Weather ir_we) {
		_user_profile = user_profile;

		_irmain = irmain;
		_irtype_item = new IR_Type_Weather_Item(ir_we);
	}

	// added form KPE
	private IR_Item(UserProfile user_profile, IR_Main irmain, IR_Fire ir_fire) {
		_user_profile = user_profile;

		_irmain = irmain;
		_irtype_item = new IR_Type_Fire_Item(ir_fire);
	}

	// added form KPE
	private IR_Item(UserProfile user_profile, IR_Main irmain, IR_ReverseFlow ir_rflow) {
		_user_profile = user_profile;

		_irmain = irmain;
		_irtype_item = new IR_Type_ReverseFlow_Item(ir_rflow);
	}

	// added for KPE
	private IR_Item(UserProfile user_profile, IR_Main irmain, IR_PlantFailure ir_pfailure) {
		_user_profile = user_profile;

		_irmain = irmain;
		_irtype_item = new IR_Type_PlantFailure_Item(ir_pfailure);
	}

	private static IR_Item create(UserProfile user_profile, IR_Main ir_main, org.omg.CORBA.Any ir_type, IR_Ex ir_ex)
			throws Exception {

		IR_Item ir_item = create(user_profile, ir_main, ir_type);

		ir_item._irex = ir_ex;
		if (ir_main.TYPE == IR_Type_Base.TYPE_Accident)
			((IR_Type_Accident_Item) ir_item._irtype_item).setNbOfVeh(ir_ex.nbOfVehicle);

		return ir_item;
	}

	private static IR_Item create(UserProfile user_profile, IR_Main ir_main, org.omg.CORBA.Any ir_type)
			throws Exception {
		switch (ir_main.TYPE) {
		case IR_Type_Base.TYPE_Accident:
			IR_Accident ir_ac = IR_AccidentHelper.extract(ir_type);
			ir_ac.START_TIME = ir_main.START_TIME;
			return new IR_Item(user_profile, ir_main, ir_ac);

		case IR_Type_Base.TYPE_RoadWork:
			IR_RoadWork ir_rd = IR_RoadWorkHelper.extract(ir_type);
			ir_rd.START_TIME = ir_main.START_TIME;
			return new IR_Item(user_profile, ir_main, ir_rd);

		case IR_Type_Base.TYPE_VehicleBreakdown:
			IR_VehicleBreakdown ir_vb = IR_VehicleBreakdownHelper.extract(ir_type);
			ir_vb.START_TIME = ir_main.START_TIME;
			return new IR_Item(user_profile, ir_main, ir_vb);

		case IR_Type_Base.TYPE_Weather:
			IR_Weather ir_we = IR_WeatherHelper.extract(ir_type);
			ir_we.START_TIME = ir_main.START_TIME;
			return new IR_Item(user_profile, ir_main, ir_we);

		case IR_Type_Base.TYPE_Obstacle:
			IR_Obstacle ir_ob = IR_ObstacleHelper.extract(ir_type);
			ir_ob.START_TIME = ir_main.START_TIME;
			return new IR_Item(user_profile, ir_main, ir_ob);

		case IR_Type_Base.TYPE_RoadBlock: // no special data for it
			IR_RoadBlock ir_rb = IR_RoadBlockHelper.extract(ir_type);
			return new IR_Item(user_profile, ir_main, ir_rb);

		case IR_Type_Base.TYPE_SlowTraffic:
			IR_SlowTraffic ir_sl = IR_SlowTrafficHelper.extract(ir_type);
			ir_sl.START_TIME = ir_main.START_TIME;
			return new IR_Item(user_profile, ir_main, ir_sl);

		case IR_Type_Base.TYPE_Miscellaneous: // no special data for it
			IR_Miscellaneous ir_mi = IR_MiscellaneousHelper.extract(ir_type);
			return new IR_Item(user_profile, ir_main, ir_mi);

		case IR_Type_Base.TYPE_Diversion: // no special data for it
			IR_Diversion ir_di = IR_DiversionHelper.extract(ir_type);
			return new IR_Item(user_profile, ir_main, ir_di);

		case IR_Type_Base.TYPE_UnattendedVehicle:
			IR_UnattendedVehicle ir_un = IR_UnattendedVehicleHelper.extract(ir_type);
			ir_un.START_TIME = ir_main.START_TIME;
			return new IR_Item(user_profile, ir_main, ir_un);
		// case IR_Item.Demonstration: //removed
		// case IR_Item.StrayAnimal: //removed
		// case IR_Item.Undefined: //remove
		// case IR_Item.Deviation: //removed
		// case IR_Item.Convoy: //removed

		// added form KPE
		case IR_Type_Base.TYPE_Fire:
			IR_Fire ir_fire = IR_FireHelper.extract(ir_type);
			return new IR_Item(user_profile, ir_main, ir_fire);

		case IR_Type_Base.TYPE_PlantFailure:
			IR_PlantFailure ir_pfailure = IR_PlantFailureHelper.extract(ir_type);
			ir_pfailure.START_TIME = ir_main.START_TIME;
			return new IR_Item(user_profile, ir_main, ir_pfailure);

		case IR_Type_Base.TYPE_ReverseFlow:
			IR_ReverseFlow ir_rflow = IR_ReverseFlowHelper.extract(ir_type);
			return new IR_Item(user_profile, ir_main, ir_rflow);

		default:
			Exception e = new Exception("Warning: Wrong IR Type:" + ir_main.TYPE);
			throw e;
		}
	}

	public static IR_Item create(UserProfile user_profile, IR data) throws Exception {
		IR_Item item = create(user_profile, data.irmain, data.irtype);
		if (item != null) {
			item.setIR_ID(data.irmain.IR_ID);
			item._hasNotifiedIW = false;
			item.setWaitingELS(false);
			return item;
		} else {
			Exception e = new Exception("IR Create Failed For Data=" + data.toString());
			throw e;
		}
	}

	public static IR_Item create(UserProfile user_profile, Itpt_IR data) throws Exception {

		IR_Ex irex = new IR_Ex();
		irex.important = data.important;
		irex.link_ir_id = data.displayIrId;
		irex.nbOfVehicle = data.nbOfVeh;
		irex.maxqEndPoint = data.max_q_end_point;

		IR_Item item = create(user_profile, data.irmain, data.irtype, irex);

		if (item != null) {
			item.setIR_ID(data.irmain.IR_ID);
			item._hasNotifiedIW = false;
			item.setWaitingELS(false);
			return item;
		} else {
			Exception e = new Exception("IR Create Failed For Data=" + data.toString());
			throw e;
		}
	}

	public void setManul(boolean manual) {
		_irmain.manual = manual;
	}

	public void setWaitingELS(boolean value) {
		_irmain.waiting_els = value;
	}

	// Update Sep. 23, 2004, 2 new fields added for ELS KB--Chen Gang
	private static double getUpRP(T_ELS els, String locDetail) {
		try {
			log.debug("IR_Item.getUpRP() Details =" + els);

			if (els.LocType == 0) {
				log.debug("IR_Item.getUpRP(),3.6.1");
				return els.UpstreamRP; // 3.6.1
			} else if (els.ExCode != 0 && els.LocType == 2) { // 3.6.2
				log.debug("IR_Item.getUpRP(),3.6.2");
				return DB_Eway_Layout.getKM_Mark(locDetail);
			} else if (els.ExCode != 0 && els.LocType == 1) { // 3.6.3
				log.debug("IR_Item.getUpRP(),3.6.3");
				return DB_Eway_Layout.getKM_Mark(locDetail);
			} else if (els.ExCode == 0 && els.LocType == 2) { // 3.6.4 entrance
				log.debug("IR_Item.getUpRP(),3.6.4");
				return getUpRP364(els, locDetail);
			} else if (els.ExCode == 0 && els.LocType == 1) { // 3.6.5 exit
				log.debug("IR_Item.getUpRP(),3.6.5");
				return getUpRP365(els, locDetail);
			} else {
				log.debug("IR_Item.getUpRP(), ELS ID=" + els.ELSID + ", Invalid Eway Code=" + els.ExCode
						+ ", And Loc Type=" + els.LocType);
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		return INVALIDE_KM_MARK;
	}

	private static double getUpRP364(T_ELS els, String locDetail) throws SQLException {
		double km_mark = els.UpstreamRP; // DB_Eway_Layout.getKM_Mark(locDetail);
		double ted;
		try {
			ted = DB_Eway_Layout.getTED(locDetail);
		} catch (Exception e) {
			log.warn(e);
			// return km_mark;
			return DB_Eway_Layout.getKM_Mark(locDetail);
		}

		if (els.Direction == 1) {
			if (largerThan(ted, km_mark)) { // if ted>km_mark
				return INVALIDE_KM_MARK;
			} else {
				double lus;
				try {
					lus = DB_Eway_Layout.getMaxInLessLUS(locDetail, els.UpstreamRP);
				} catch (SQLException e) { // lus not found
					return km_mark - ted;
				}
				return lus - ted;
			}
		} else if (els.Direction == 2) {
			if (lessThan(ted, km_mark)) { // if ted < km_mark
				return INVALIDE_KM_MARK;
			} else {
				double lus;
				try {
					lus = DB_Eway_Layout.getMinInLargerLUS(locDetail, els.UpstreamRP);
				} catch (SQLException e) { // lus not found
					return ted - km_mark;
				}
				return ted - lus;
			}
		} else {
			log.debug("IR_Item.getUpRP364(), ELS ID=" + els.ELSID + ", Invalid Direction=" + els.Direction);
			return INVALIDE_KM_MARK;
		}
	}

	private static double getUpRP365(T_ELS els, String locDetail) throws SQLException {
		double lus = 0;
		if (els.Direction == 1) {
			try {
				lus = DB_Eway_Layout.getMaxInLessLUS(locDetail, els.UpstreamRP);
			} catch (SQLException e) {
				// lus=DB_Eway_Layout.getMinLUS(locDetail);
				return 0; // INVALIDE_KM_MARK;
			}
			double km_mark = DB_Eway_Layout.getKM_Mark(locDetail);
			double ret = lus - km_mark;
			return largerThan(ret, 0) ? ret : 0;
		} else if (els.Direction == 2) {
			try {
				lus = DB_Eway_Layout.getMinInLargerLUS(locDetail, els.UpstreamRP);
			} catch (SQLException e) {
				// lus = DB_Eway_Layout.getMaxLUS(locDetail);
				return 0; // INVALIDE_KM_MARK;
			}
			double km_mark = DB_Eway_Layout.getKM_Mark(locDetail);
			double ret = km_mark - lus;
			return largerThan(ret, 0) ? ret : 0;
		} else {
			log.debug("IR_Item.getUpRP365(), ELS ID=" + els.ELSID + ", Invalid Direction=" + els.Direction);
			return INVALIDE_KM_MARK;
		}
	}

	private static double getDownRP(T_ELS els, String locDetail) {
		try {
			if (els.LocType == 0) { // 3.6.1
				log.debug("IR_Item.getDownRP(),3.6.1");
				return els.DownstreamRP;
			} else if (els.ExCode != 0 && els.LocType == 2) { // 3.6.2
				log.debug("IR_Item.getDownRP(),3.6.2");
				return DB_Eway_Layout.getKM_Mark(locDetail);
			} else if (els.ExCode != 0 && els.LocType == 1) { // 3.6.3
				log.debug("IR_Item.getDownRP(),3.6.3");
				return DB_Eway_Layout.getKM_Mark(locDetail);
			} else if (els.ExCode == 0 && els.LocType == 2) { // 3.6.4 entrance
				log.debug("IR_Item.getDownRP(),3.6.4");
				return getDownRP364(els, locDetail);
			} else if (els.ExCode == 0 && els.LocType == 1) { // 3.6.5 exit
				log.debug("IR_Item.getDownRP(),3.6.5");
				return getDownRP365(els, locDetail);
			} else {
				log.debug("IR_Item.getDownRP(), ELS ID=" + els.ELSID + ", Invlid Eway Code=" + els.ExCode
						+ ", And Loc Type=" + els.LocType);
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		return INVALIDE_KM_MARK;
	}

	private static double getDownRP364(T_ELS els, String locDetail) throws SQLException {
		double km_mark = els.DownstreamRP; // DB_Eway_Layout.getKM_Mark(locDetail);
		double ted;
		try {
			ted = DB_Eway_Layout.getTED(locDetail);
		} catch (Exception e) {
			log.warn(e);
			// return km_mark;
			return DB_Eway_Layout.getKM_Mark(locDetail);
		}

		if (els.Direction == 1) {
			if (largerThan(ted, km_mark)) {
				return INVALIDE_KM_MARK;
			} else {
				double lus;
				try {
					lus = DB_Eway_Layout.getMaxInLessLUS(locDetail, els.DownstreamRP);
				} catch (SQLException e) { // lus not found
					return km_mark - ted;
				}
				return lus - ted;
			}
		} else if (els.Direction == 2) {
			if (lessThan(ted, km_mark)) {
				return INVALIDE_KM_MARK;
			} else {
				double lus;
				try {
					lus = DB_Eway_Layout.getMinInLargerLUS(locDetail, els.DownstreamRP);
				} catch (SQLException e) { // lus not found
					return ted - km_mark;
				}
				return ted - lus;
			}
		} else {
			log.debug("IR_Item.getDownRP364(), ELS ID=" + els.ELSID + ", Invalid Direction=" + els.Direction);
			return INVALIDE_KM_MARK;
		}
	}

	private static double getDownRP365(T_ELS els, String locDetail) throws SQLException {
		double lus = 0;
		if (els.Direction == 1) {
			try {
				lus = DB_Eway_Layout.getMaxInLessLUS(locDetail, els.DownstreamRP);
			} catch (SQLException e) {
				// lus=DB_Eway_Layout.getMinLUS(locDetail);
				return 0; // INVALIDE_KM_MARK;
			}
			double km_mark = DB_Eway_Layout.getKM_Mark(locDetail);
			double ret = lus - km_mark;
			return largerThan(ret, 0) ? ret : 0;
		} else if (els.Direction == 2) {
			try {
				lus = DB_Eway_Layout.getMinInLargerLUS(locDetail, els.DownstreamRP);
			} catch (SQLException e) {
				// lus = DB_Eway_Layout.getMaxLUS(locDetail);
				return 0; // INVALIDE_KM_MARK;
			}
			double km_mark = DB_Eway_Layout.getKM_Mark(locDetail);
			double ret = km_mark - lus;
			return largerThan(ret, 0) ? ret : 0;
		} else {
			log.debug("IR_Item.getDownRP365(), ELS ID=" + els.ELSID + ", Invalid Direction=" + els.Direction);
			return INVALIDE_KM_MARK;
		}
	}

	// compare 2 double numbers, only 2 effective decimal digits
	private static boolean largerThan(double one, double two) {
		long n1 = Math.round(100 * one);
		long n2 = Math.round(100 * two);
		log.debug("largerThan(), one=" + one + ", two=" + two + ", n1=" + n1 + ", n2=" + n2);
		boolean ret = (n1 > n2);
		log.debug("largerThan(), ret=" + ret);
		return ret;
	}

	private static boolean lessThan(double one, double two) {
		long n1 = Math.round(100 * one);
		long n2 = Math.round(100 * two);
		log.debug("lessThan(), one=" + one + ", two=" + two + ", n1=" + n1 + ", n2=" + n2);
		boolean ret = (n1 < n2);
		log.debug("lessThan(), ret=" + ret);
		return ret;
	}

	// Update Sep. 23, 2004--end

	// added for KPE--Sep. 14, 2005, Chen Gang
	/**
	 * KPE IR will include keyword "KPE"
	 * 
	 * @return boolean
	 */
	public boolean isKPEIR() {
		return _irmain.ROAD_NAME.indexOf("KPE") != -1;
	}

	/**
	 * MCE IR will include keyword "MCE"
	 * 
	 * @return boolean
	 */
	public boolean isMCEIR() {
		return _irmain.ROAD_NAME.indexOf("MCE") != -1;
	}

	/**
	 * ST IR will be in FCT or WVT zone
	 * 
	 * @return boolean
	 */
	public boolean isSTIR() {
		return (_irmain.ZONE_ID == (byte) GlobalVars.ZONE_FCT || _irmain.ZONE_ID == (byte) GlobalVars.ZONE_WVT
				|| _irmain.ZONE_ID == (byte) GlobalVars.ZONE_SGT);
	}

	/**
	 * EA IR will have LOC_TYPE = 3
	 * 
	 * @return boolean
	 */
	public boolean isEAIR() {
		return _irmain.LOC_TYPE == LOC_TYPE_EA;
	}

	public boolean isEAJunctionIR() {
		return (_irmain.LOC_TYPE == LOC_TYPE_EA) && (_irmain.LOC_CODE == LOC_CODE_JUNCTION);
	}

	public boolean isEASubJunctionIR() {
		return (_irmain.LOC_TYPE == LOC_TYPE_EA) && (_irex.link_ir_id != -1);
	}

	/**
	 * for an ITransport IR, if the zone id >=10, then it is in KPE data transfer
	 * boundary the real zone id==zone_id/10. Note: now we could only less than 10
	 * zones
	 * 
	 * @return boolean
	 */
	public boolean isInKPEBoundary() {
		return (_irmain.ZONE_ID >= GlobalVars.ZONE_KPE && _irmain.ZONE_ID < GlobalVars.ZONE_KPE + GlobalVars.NO_OF_ZONE)
				|| (_irmain.ZONE_ID >= GlobalVars.ZONE_MCE
						&& _irmain.ZONE_ID < GlobalVars.ZONE_MCE + GlobalVars.NO_OF_ZONE);
	}

	public void setVeriStateOver() {
		_irmain.VERI_STATE = IR_Item.VERI_STATUS_OVER;
	}

	// added for KPE , End

//	public static void main(String[] args) {
//		TimeZone def = TimeZone.getDefault();
//		System.out.println(def.toString());
//		TimeZone.setDefault(null); // tz);
//
//		long d1 = 1078389330000L;
//		long d2 = 1077182430000L;
//		System.out.println(new java.util.Date(d1).toString());
//		System.out.println(new java.util.Date(d2).toString());
//
//		System.out.println(new java.sql.Timestamp(d1).toString());
//		System.out.println(new java.sql.Timestamp(d2).toString());
//	}

	public IncidentData getEAIr() {
		IncidentData ir = new IncidentData();
		ir.incidentID = _irmain.IR_ID;
		ir.eaIncidentID = _irmain.ELS_ID1;
		ir.incidentType = _irmain.TYPE;
		ir.state = _irmain.VERI_STATE;
		ir.startDateTime = _irmain.START_TIME;
		ir.endDateTime = _irmain.END_TIME;
		ir.congStatus = _irmain.CONGT_STATUS == 1;
		ir.roadName = _irmain.ROAD_NAME;
		ir.direction = _irmain.DIR;
		ir.upPoint = _irmain.UP_POINT;
		ir.dnPoint = _irmain.DN_POINT;
		ir.upNode = _irmain.UP_NODE_SITE_ID;
		ir.dnNode = _irmain.DN_NODE_SITE_ID;
		ir.laneBlockage = _irmain.LANE_BLOCKAGE;
		ir.cameraID = _irmain.CAM_ID;
		ir.cause = _irmain.CAUSE;
		ir.source = _irmain.SOURCE;
		ir.sourceOther = _irmain.SOURCE_OTH;
		ir.locationType = _irmain.LOC_TYPE;
		ir.locationCode = _irmain.LOC_CODE;
		ir.locationDetail = _irmain.LOC_DETAIL;
		ir.partner = convertPartnerArray(_irmain.Partner);
		ir.congStartDateTime = _irmain.CONGT_START_TIME;
		ir.congEndDateTime = _irmain.CONGT_END_TIME;
		ir.congEndPointKm = _irmain.Q_END_POINT;

		if (_irtype_item.getIRType() == IR_Type_Base.TYPE_Accident) {
			ir.accidentType = ((IR_Type_Accident_Item) _irtype_item).getACC_TYPE();
			ir.accidentTypeOther = ((IR_Type_Accident_Item) _irtype_item).getACC_TYPE_OTHER();
			ir.roadState = ((IR_Type_Accident_Item) _irtype_item).getROAD_STATE();
			ir.fatalNo = (short) ((IR_Type_Accident_Item) _irtype_item).getFATAL_NO();
			ir.seriousNo = (short) ((IR_Type_Accident_Item) _irtype_item).getSERIOUS_NO();
			ir.slightNo = (short) ((IR_Type_Accident_Item) _irtype_item).getSERIOUS_NO();
			ir.timeOfRemoval = ((IR_Type_Accident_Item) _irtype_item).getTIME_OF_REMOVAL();
			ir.damage = ((IR_Type_Accident_Item) _irtype_item).getDAMAGE();
			ir.dangerType = ((IR_Type_Accident_Item) _irtype_item).getDANGER_TYPE();
			ir.dangerTypeOther = ((IR_Type_Accident_Item) _irtype_item).getDANGER_TYPE_OTH();
			ir.towing = convertTowingArray(((IR_Type_Accident_Item) _irtype_item).getIrTow());
		}

		if (_irtype_item.getIRType() == IR_Type_Base.TYPE_RoadWork) {
			ir.workPermitNo = ((IR_Type_RoadWork_Item) _irtype_item).getPermitNo();
			ir.contractCompany = ((IR_Type_RoadWork_Item) _irtype_item).getContractor();
			ir.supervisorName = ((IR_Type_RoadWork_Item) _irtype_item).getSupervisorName();
			ir.supervisorContactNo = ((IR_Type_RoadWork_Item) _irtype_item).getSupervisorNo();
			ir.roadWorkType = ((IR_Type_RoadWork_Item) _irtype_item).getRoadWorkType();
			ir.roadWorkTypeOther = ((IR_Type_RoadWork_Item) _irtype_item).getRoadWorkTypeDesc();
			ir.towing = convertTowingArray(((IR_Type_RoadWork_Item) _irtype_item).getIrTow());
		}

		if (_irtype_item.getIRType() == IR_Type_Base.TYPE_UnattendedVehicle) {
			ir.valuable = ((IR_Type_UnattendedVehicle_Item) _irtype_item).getValuable();
			ir.clearByTP = ((IR_Type_UnattendedVehicle_Item) _irtype_item).getClearByTP();
			ir.clearTPOfficer = ((IR_Type_UnattendedVehicle_Item) _irtype_item).getClearTPOfficer();
			ir.unattendedVehicleOther = ((IR_Type_UnattendedVehicle_Item) _irtype_item).getDangerTypeOther();
			ir.towing = convertTowingArray(((IR_Type_UnattendedVehicle_Item) _irtype_item).getIrTow());
		}

		if (_irtype_item.getIRType() == IR_Type_Base.TYPE_VehicleBreakdown) {
			ir.breakDownType = ((IR_Type_VehicleBreakdown_Item) _irtype_item).getBreakDownType();
			ir.breakDownTypeOther = ((IR_Type_VehicleBreakdown_Item) _irtype_item).getBreakDownTypeOther();
			ir.towing = convertTowingArray(((IR_Type_VehicleBreakdown_Item) _irtype_item).getIrTow());
		}

		if (_irtype_item.getIRType() == IR_Type_Base.TYPE_Obstacle) {
			ir.obstacleType = ((IR_Type_Obstacle_Item) _irtype_item).getObstacleType();
			ir.obstacleTypeOther = ((IR_Type_Obstacle_Item) _irtype_item).getObstacleTypeOther();
			ir.towing = convertTowingArray(((IR_Type_Obstacle_Item) _irtype_item).getIrTow());
		}

		if (_irtype_item.getIRType() == IR_Type_Base.TYPE_SlowTraffic) {
			ir.trafficState = ((IR_Type_SlowTraffic_Item) _irtype_item).getTrafficState();
		}

		if (_irtype_item.getIRType() == IR_Type_Base.TYPE_Weather) {
			ir.weatherEvent = ((IR_Type_Weather_Item) _irtype_item).getTypeDetail();
			ir.weatherDetail = ((IR_Type_Weather_Item) _irtype_item).getWeatherDetail();
			ir.opinion = ((IR_Type_Weather_Item) _irtype_item).getOpinion();
			ir.visibility = ((IR_Type_Weather_Item) _irtype_item).getVISIBILITY();
		}

		if (_irtype_item.getIRType() == IR_Type_Base.TYPE_Miscellaneous) {
			ir.towing = convertTowingArray(((IR_Type_Miscellaneous_Item) _irtype_item).getIrTow());
		}

		ir.comments = _irmain.COMMENTS;

		if (ir.towing == null) {
			ir.towing = new TowingData[0];
		}
		return ir;
	}

	private TowingData[] convertTowingArray(IR_Tow[] irTow) {
		TowingData[] data = new TowingData[irTow.length];
		for (int i = 0; i < irTow.length; ++i) {
			data[i] = new TowingData();
			data[i].arrivalDateTime = irTow[i].ARRI_DATE;
			data[i].carParkNo = irTow[i].CAR_PARK_NO;
			data[i].departDateTime = irTow[i].DEPART_DATE;
			data[i].notifyDateTime = irTow[i].NOTIFY_DATE;
			data[i].officerName = irTow[i].OFFICER_NAME;
			data[i].reportNo = irTow[i].TC_REPORT_NO;
			data[i].towedVehicleCat = irTow[i].TOWED_VEH_CAT;
			data[i].towedVehicleNo = irTow[i].TOWED_VEH_NO;
			data[i].towingVehicleCat = irTow[i].TOWING_VEH_CAT;
			data[i].towingVehicleNo = irTow[i].TOWING_VEH_NO;
			data[i].towingCompany = irTow[i].TOWING_COMPANY;
			data[i].towingType = irTow[i].TOWING_TYPE;
		}
		return data;
	}

	private PartnerData[] convertPartnerArray(IR_Partner[] partner) {
		PartnerData[] data = new PartnerData[partner.length];
		for (int i = 0; i < partner.length; ++i) {
			data[i] = new PartnerData();
			data[i].arrivalDateTime = partner[i].ARRI_DATE;
			data[i].departDateTime = partner[i].DEPART_DATE;
			data[i].notifyDateTime = partner[i].NOTIFY_DATE;
			data[i].officerName = partner[i].OFFICER_NAME;
			data[i].partnerType = partner[i].TYPE;
			data[i].vehicleNo = partner[i].VEH_NUM;
		}
		return data;
	}

	private static IR_Partner[] convertEAPartnerArray(PartnerData[] partner) {
		IR_Partner[] data = new IR_Partner[partner.length];
		for (int i = 0; i < partner.length; ++i) {
			data[i] = new IR_Partner();
			data[i].ARRI_DATE = partner[i].arrivalDateTime;
			data[i].DEPART_DATE = partner[i].departDateTime;
			data[i].NOTIFY_DATE = partner[i].notifyDateTime;
			data[i].OFFICER_NAME = partner[i].officerName;
			data[i].TYPE = partner[i].partnerType;
			data[i].VEH_NUM = partner[i].vehicleNo;
		}
		return data;
	}

	private static itransport.IR_Tow[] convertTow(itransportEA.TowingData[] towList, int irID) {
		IR_Tow[] data = new IR_Tow[towList.length];

		for (int i = 0; i < towList.length; i++) {
			data[i] = new IR_Tow();
			data[i].IR_ID = irID;
			data[i].ARRI_DATE = towList[i].arrivalDateTime;
			data[i].CAR_PARK_NO = towList[i].carParkNo;
			data[i].DEPART_DATE = towList[i].departDateTime;
			data[i].NOTIFY_DATE = towList[i].notifyDateTime;
			data[i].OFFICER_NAME = towList[i].officerName;
			data[i].TC_REPORT_NO = towList[i].reportNo;
			data[i].TOWED_VEH_CAT = towList[i].towedVehicleCat;
			data[i].TOWED_VEH_NO = towList[i].towedVehicleNo;
			data[i].TOWING_COMPANY = towList[i].towingCompany;
			data[i].TOWING_TYPE = towList[i].towingType;
			data[i].TOWING_VEH_CAT = towList[i].towingVehicleCat;
			data[i].TOWING_VEH_NO = towList[i].towingVehicleNo;

		}

		return data;
	}

	public static IR_Item[] createEAIRMain(IncidentData[] irList) {

		IR_Item[] dataList;

		Vector<IR_Item> vtr = new Vector<IR_Item>();

		for (int i = 0; i < irList.length; i++) {

			IncidentData ir = irList[i];

			IR_Main _irmain = new IR_Main();
			_irmain.IR_ID = ir.incidentID;
			_irmain.ELS_ID1 = ir.eaIncidentID;
			_irmain.TYPE = ir.incidentType;
			_irmain.VERI_STATE = ir.state;
			_irmain.START_TIME = ir.startDateTime;
			_irmain.END_TIME = ir.endDateTime;
			_irmain.CONGT_STATUS = (byte) (ir.congStatus == true ? 1 : 0);
			_irmain.ROAD_NAME = ir.roadName;
			_irmain.DIR = ir.direction;
			_irmain.UP_POINT = ir.upPoint;
			_irmain.DN_POINT = ir.dnPoint;
			_irmain.UP_NODE_ID = ir.upNode;
			_irmain.DN_NODE_ID = ir.dnNode;
			_irmain.LANE_BLOCKAGE = ir.laneBlockage;
			_irmain.CAM_ID = ir.cameraID;
			_irmain.CAUSE = ir.cause;
			_irmain.SOURCE = ir.source;
			_irmain.SOURCE_OTH = ir.sourceOther;
			_irmain.LOC_TYPE = ir.locationType;
			_irmain.LOC_CODE = ir.locationCode;
			_irmain.LOC_DETAIL = ir.locationDetail;
			_irmain.Partner = convertEAPartnerArray(ir.partner);
			_irmain.CONGT_START_TIME = ir.congStartDateTime;
			_irmain.CONGT_END_TIME = ir.congEndDateTime;
			_irmain.Q_END_POINT = ir.congEndPointKm;
			_irmain.COMMENTS = ir.comments;

			if (ir.incidentType == IR_Type_Base.TYPE_Accident) {

				IR_Accident ir_acc = new IR_Accident();
				ir_acc.ACC_TYPE = ir.accidentType;
				ir_acc.ACC_TYPE_OTH = ir.accidentTypeOther;
				ir_acc.ROAD_STATE = ir.roadState;
				ir_acc.FATAL_NO = ir.fatalNo;
				ir_acc.SERIOUS_NO = ir.seriousNo;
				ir_acc.SLIGHT_NO = ir.slightNo;
				ir_acc.TIME_OF_REMOVAL = ir.timeOfRemoval;
				ir_acc.DAMAGE = ir.damage;
				ir_acc.DANGER_TYPE = ir.dangerType;
				ir_acc.DANGER_TYPE_OTH = ir.dangerTypeOther;
				ir_acc.IR_ID = ir.incidentID;
				ir_acc.START_TIME = ir.startDateTime;
				ir_acc.irtow = convertTow(ir.towing, ir.incidentID);

				vtr.add(new IR_Item(UserProfile.getNullUserProfile(), _irmain, ir_acc));
			}

			if (ir.incidentType == IR_Type_Base.TYPE_RoadWork) {

				IR_RoadWork ir_rw = new IR_RoadWork();
				ir_rw.IR_ID = ir.incidentID;
				ir_rw.CONTRACT_COMPANY = ir.contractCompany;
				ir_rw.irtow = convertTow(ir.towing, ir.incidentID);
				ir_rw.RD_WK_TYPE = ir.roadWorkType;
				ir_rw.RD_WK_TYPE_DESC = ir.roadWorkTypeOther;
				ir_rw.SITE_SUPER_NAME = ir.supervisorName;
				ir_rw.SITE_SUPER_NO = ir.supervisorContactNo;
				ir_rw.START_TIME = ir.startDateTime;
				ir_rw.WK_PERMIT_NO = ir.workPermitNo;

				vtr.add(new IR_Item(UserProfile.getNullUserProfile(), _irmain, ir_rw));
			}

			if (ir.incidentType == IR_Type_Base.TYPE_UnattendedVehicle) {

				IR_UnattendedVehicle ir_uv = new IR_UnattendedVehicle();

				ir_uv.CL_BY_TP = (byte) (ir.clearByTP == true ? 1 : 0);
				ir_uv.CL_TP_OFFICER = ir.clearTPOfficer;
				ir_uv.DAMAGE = ir.damage;
				ir_uv.DANGER_TYPE = ir.dangerType;
				ir_uv.DANGER_TYPE_OTH = ir.dangerTypeOther;
				ir_uv.IR_ID = ir.incidentID;
				ir_uv.irtow = convertTow(ir.towing, ir.incidentID);
				ir_uv.OTH = ir.unattendedVehicleOther;
				ir_uv.START_TIME = ir.startDateTime;
				ir_uv.TIME_OF_REMOVAL = ir.timeOfRemoval;
				ir_uv.VALUABLE = ir.valuable;

				vtr.add(new IR_Item(UserProfile.getNullUserProfile(), _irmain, ir_uv));
			}

			if (ir.incidentType == IR_Type_Base.TYPE_VehicleBreakdown) {

				IR_VehicleBreakdown _data = new IR_VehicleBreakdown();
				_data.BREAKDOWN_TYPE = ir.breakDownType;
				_data.BREAKDOWN_TYPE_OTH = ir.breakDownTypeOther;
				_data.DAMAGE = ir.damage;
				_data.DANGER_TYPE = ir.dangerType;
				_data.DANGER_TYPE_OTH = ir.dangerTypeOther;
				_data.IR_ID = ir.incidentID;
				_data.irtow = convertTow(ir.towing, ir.incidentID);
				_data.START_TIME = ir.startDateTime;
				_data.TIME_OF_REMOVAL = ir.timeOfRemoval;

				vtr.add(new IR_Item(UserProfile.getNullUserProfile(), _irmain, _data));
			}

			if (ir.incidentType == IR_Type_Base.TYPE_Obstacle) {

				IR_Obstacle _data = new IR_Obstacle();
				_data.IR_ID = ir.incidentID;
				_data.irtow = convertTow(ir.towing, ir.incidentID);
				_data.OBSTACLE_TYPE = ir.obstacleType;
				_data.OBSTACLE_TYPE_OTH = ir.obstacleTypeOther;
				_data.START_TIME = ir.startDateTime;
				_data.TIME_OF_REMOVAL = ir.timeOfRemoval;

				vtr.add(new IR_Item(UserProfile.getNullUserProfile(), _irmain, _data));

			}

			if (ir.incidentType == IR_Type_Base.TYPE_SlowTraffic) {

				IR_SlowTraffic _data = new IR_SlowTraffic();
				_data.IR_ID = ir.incidentID;
				_data.START_TIME = ir.startDateTime;
				_data.TRAFFIC_STATE = ir.trafficState;

				vtr.add(new IR_Item(UserProfile.getNullUserProfile(), _irmain, _data));
			}

			if (ir.incidentType == IR_Type_Base.TYPE_Weather) {
				IR_Weather _data = new IR_Weather();
				_data.IR_ID = ir.incidentID;
				_data.OPINION = ir.opinion;
				_data.START_TIME = ir.startDateTime;
				_data.VISIBILITY = ir.visibility;
				_data.WEATHER_DETAIL = ir.weatherDetail;
				_data.WEATHER_EVENT = ir.weatherEvent;

				vtr.add(new IR_Item(UserProfile.getNullUserProfile(), _irmain, _data));
			}

			if (ir.incidentType == IR_Type_Base.TYPE_Miscellaneous) {
				IR_Miscellaneous _data = new IR_Miscellaneous();
				_data.irtow = convertTow(ir.towing, ir.incidentID);

				vtr.add(new IR_Item(UserProfile.getNullUserProfile(), _irmain, _data));
			}

		}

		if (vtr.size() > 0) {
			dataList = vtr.toArray(new IR_Item[0]);
		} else {
			dataList = new IR_Item[0];
		}

		return dataList;
	}

	public double getStartXCoor() {
		return _irmain.START_X_COOR;
	}

	public double getStartYCoor() {
		return _irmain.START_Y_COOR;
	}
}
