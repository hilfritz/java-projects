package itransport.oim.intf.st.util.helper;

import itransport.T_ELS;
import itransport.T_ELS_Accident;
import itransport.T_ELS_AccidentHelper;
import itransport.T_ELS_Obstacle;
import itransport.T_ELS_ObstacleHelper;
import itransport.T_ELS_Partner;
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
import itransport.oim.intf.st.util.BeanFactory;
import itransport.oim.intf.st.util.Constant;
import itransport.oim.intf.st.util.Constant.Tunnel;
import itransport.oim.intf.st.util.CorbaUtil;
import itransportITPMS.IncidentData;
import itransportITPMS.PartnerData;
import itransportITPMS.TowingData;

import java.sql.SQLException;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: IRHelper
 * </p>
 * <p>
 * Description: This class is the tool to convert and merge two different types IR between OIE and Stub. the IR
 * comunicate between OIE and Interface is ELS_T, but Interface and Stub are using IR type with IncidentData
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

/*------------------------
 1. convert2T(): LocationType and LocationCode matching problem
 2. iData.ByTP = uv.Clearance;
 */

public class IRHelper {
	private static Logger log = Logger.getLogger(IRHelper.class);

	/**
	 * This method converts IR(T_ELS) received from OIE to Type IR(IncidentData). Invoke this method when transmit IR
	 * between OIE and Interface
	 * <p>
	 * OIE--IR(T_ELS)-->Interface--IR(IncidentData)-->Stub
	 * 
	 * @param ir
	 *            T_ELS IR will be convert to IncidentData
	 * @return the IR with data type "IncidentData"
	 */
	public static IncidentData convert2I(final T_ELS ir) {
		final IncidentData iData = new IncidentData();

		iData.incidentID = ir.IR_ID;
		iData.stIncidentID = ir.ELSID;
		iData.incidentType = (byte) ir.EventType;
		iData.state = (byte) ir.EventQualif;
		iData.startDateTime = ir.StartDT;
		iData.endDateTime = ir.EndDT;
		iData.congStatus = false;
		iData.direction = (byte) ir.Direction;
		iData.upPoint = ir.UpstreamRP;
		iData.dnPoint = ir.DownstreamRP;
		iData.cameraID = ir.CaptureImage;
		iData.cause = (int) ir.CauseELS;
		iData.source = (byte) ir.Detector;
		iData.sourceOther = ir.OtherDetector;

		//Modified by Zhenbiao for SGT
		if ((ir.ExCode == 0) || (ir.ExCode == Tunnel.FCT.getExpCode()) || (ir.ExCode == Tunnel.WVT.getExpCode()) || (ir.ExCode == Tunnel.SGT.getExpCode())) {
			iData.locationType = Constant.TUNNEL;
		} else {
			iData.locationType = Constant.EXPRESSWAY;
		}

		iData.locationCode = (byte) ir.LocType;

		if ((ir.ExCode == Tunnel.WVT.getExpCode()) || (ir.ExCode == Tunnel.SGT.getExpCode())) { //Modified by Zhenbiao for SGT
			iData.locationDetail = ir.LocCode;

		} else {
			if (iData.locationType == Constant.EXPRESSWAY) { // expressway
				if (ir.LocType == Constant.MAIN_CARRIAGEWAY) {
					iData.locationDetail = "";
				}
				if (ir.LocType == Constant.EXIT) {
					iData.locationDetail = "ccexi_" + ir.LocCode;
				} else {
					iData.locationDetail = "ccent_" + ir.LocCode;
				}
			} else if (iData.locationType == Constant.TUNNEL) { // tunnel
				if (ir.LocType == Constant.MAIN_CARRIAGEWAY) {
					iData.locationDetail = "";
				}
				if (ir.LocType == Constant.EXIT) {
					iData.locationDetail = "ccexi_" + ir.LocCode;
				} else {
					iData.locationDetail = "ccent_" + ir.LocCode;
				}
			}
		}

		iData.laneBlockage = getLaneBlockage(ir);
		iData.partner = getPartnerDataSeq(ir.Partners);
		iData.towing = getTowingDataSeq(ir.Vehicles);
		iData.congStartDateTime = 0L;
		iData.congEndDateTime = 0L;
		iData.comments = ir.Comment;

		// get data value from database
		iData.roadName = BeanFactory.getDBProcesser().getRoadName(ir.ExCode);

		setParameters(ir, iData); // any type struc data
		return iData;
	}

	/**
	 * This method convert T_ELS IR laneBlockage to IncidentData laneBlockage.
	 * <p>
	 * It is part of IR converting between OIE and Interface. T_ELS IR uses seperate strings to present lanes. one lane
	 * usage status is one string value. IncidentData uses a whole string to present lanes, one single character shows
	 * one lane usage status
	 * 
	 * @param els
	 *            T_ELS IR which is needed to be converted to IncidentData IR
	 * @return a new String, each character indicates one lane usage.
	 */

	private static String getLaneBlockage(final T_ELS els) {
		final StringBuffer sb = new StringBuffer();
		if (els.Direction == 1) {
			final int temp = els.SHDir1;
			// SH if equals -1 we send 9, if equals 0 we send 1 else we send the OIE value
			sb.append(temp == -1 ? 9 : (temp == 0 ? 1 : temp)); // SH
			sb.append(9); // LS1
			sb.append(9); // LS2
			sb.append(9); // RS2
			sb.append(9); // RS1
			sb.append(9); // L6
			// sb.append(els.Lane5Dir1);
			sb.append(9);
			// sb.append(els.Lane4Dir1);
			sb.append(9);
			sb.append(els.Lane3Dir1 == -1 ? 9 : els.Lane3Dir1);
			sb.append(els.Lane2Dir1 == -1 ? 9 : els.Lane2Dir1);
			sb.append(els.Lane1Dir1 == -1 ? 9 : els.Lane1Dir1);
		} else { // ==2
			final int temp = els.SHDir2;
			sb.append(temp == -1 ? 9 : temp); // SH
			sb.append(9); // LS1
			sb.append(9); // LS2
			sb.append(9); // RS2
			sb.append(9); // RS1
			sb.append(9); // L6
			// sb.append(els.Lane5Dir2);
			sb.append(9);
			// sb.append(els.Lane4Dir2);
			sb.append(9);
			sb.append(els.Lane3Dir2 == -1 ? 9 : els.Lane3Dir2);
			sb.append(els.Lane2Dir2 == -1 ? 9 : els.Lane2Dir2);
			sb.append(els.Lane1Dir2 == -1 ? 9 : els.Lane1Dir2);
		}
		return sb.toString();
	}

	/*
	 * private static String getLaneBlockage(T_ELS els) { StringBuffer sb = new StringBuffer(); if (els.Direction == 1)
	 * { sb.append(els.SHDir1 == 0 ? 1 : els.SHDir1); //Char 11 of blockage;//(told by vera Sep. 5, 2003)
	 * 
	 * //next 5 fields will be discarded (told by vera Sep. 5, 2003), so we fill 9 (not in use) sb.append(9);
	 * //elsMain.Lane4Dir2); //char 10 sb.append(9); //elsMain.Lane3Dir2); //char 9 sb.append(9); //elsMain.Lane2Dir2);
	 * ///char 8 sb.append(9); //elsMain.Lane1Dir2); //char 7 sb.append(9); //elsMain.SHDir2); //char 6,
	 * 
	 * sb.append(els.Lane5Dir1 == -1 ? 9 : els.Lane5Dir1); //Char 5 sb.append(els.Lane4Dir1 == -1 ? 9 : els.Lane4Dir1);
	 * //Char 4 sb.append(els.Lane3Dir1 == -1 ? 9 : els.Lane3Dir1); //Char 3 sb.append(els.Lane2Dir1 == -1 ? 9 :
	 * els.Lane2Dir1); //Char 2 sb.append(els.Lane1Dir1 == -1 ? 9 : els.Lane1Dir1); //Char 1 of blockage; } else { //==2
	 * sb.append(els.SHDir1 == 0 ? 1 : els.SHDir2); //Char 11 of blockage;//(told by vera Sep. 5, 2003)
	 * 
	 * //next 5 fields will be discarded (told by vera Sep. 5, 2003), so we fill 9 (not in use) sb.append(9);
	 * //elsMain.Lane4Dir2); //char 10 sb.append(9); //elsMain.Lane3Dir2); //char 9 sb.append(9); //elsMain.Lane2Dir2);
	 * ///char 8 sb.append(9); //elsMain.Lane1Dir2); //char 7 sb.append(9); //elsMain.SHDir2); //char 6,
	 * 
	 * sb.append(els.Lane5Dir2 == -1 ? 9 : els.Lane5Dir2); //Char 5 sb.append(els.Lane4Dir2 == -1 ? 9 : els.Lane4Dir2);
	 * //Char 4 sb.append(els.Lane3Dir2 == -1 ? 9 : els.Lane3Dir2); //Char 3 sb.append(els.Lane2Dir2 == -1 ? 9 :
	 * els.Lane2Dir2); //Char 2 sb.append(els.Lane1Dir2 == -1 ? 9 : els.Lane1Dir2); //Char 1 of blockage; } return
	 * sb.toString(); }
	 */
	/**
	 * Convert T_ELS IR's PartnerData to IncidentData one.
	 * <p>
	 * T_ELS_Partner[] --> PartnerData[]
	 * 
	 * @param tDataArray
	 *            a T_ELS_Partner[] array object
	 * @return new converted data with type PartnerData[]
	 */
	private static PartnerData[] getPartnerDataSeq(final T_ELS_Partner[] tDataArray) {
		if (tDataArray == null) {
			return new PartnerData[0];
		}
		final PartnerData[] partners = new PartnerData[tDataArray.length];
		for (int i = 0; i < tDataArray.length; i++) {
			partners[i] = new PartnerData();
			partners[i].notifyDateTime = tDataArray[i].NotifyDT;
			partners[i].arrivalDateTime = tDataArray[i].ArriveDT;
			partners[i].departDateTime = tDataArray[i].DepartDT;
			partners[i].officerName = tDataArray[i].Name;
			partners[i].vehicleNo = tDataArray[i].Vehicle;
			partners[i].partnerType = (byte) tDataArray[i].Type;
		}
		return partners;
	}

	/**
	 * Convert T_ELS IR's T_ELS_VehInfo[] to IncidentData's TowingData[] one.
	 * <p>
	 * T_ELS_VehInfo[] -- > TowingData[]
	 * 
	 * @param veh
	 *            T_ELS_VehInfo[] type data
	 * @return new converted data with type TowingData[]
	 */
	private static TowingData[] getTowingDataSeq(final T_ELS_VehInfo[] veh) {
		if (veh == null) {
			return new TowingData[0];
		}
		final TowingData[] towing = new TowingData[veh.length];
		for (int i = 0; i < veh.length; i++) {
			towing[i] = new TowingData();
			towing[i].notifyDateTime = veh[i].VehNotifyDT;
			towing[i].arrivalDateTime = veh[i].VehArriveDT;
			towing[i].departDateTime = veh[i].VehDepartureDT;
			towing[i].officerName = veh[i].VehOfficerName;
			towing[i].towedVehicleNo = veh[i].VehIDTowed;
			towing[i].towingVehicleNo = veh[i].VehIDTowing;
			towing[i].towedVehicleCat = (byte) veh[i].VehCatTowed;
			towing[i].towingVehicleCat = (byte) veh[i].VehCatTowing;
			towing[i].towingCompany = veh[i].VehTowingCom;
			towing[i].reportNo = veh[i].VehEMASTCReport;
			towing[i].carParkNo = veh[i].VehCPBLLOT;
			towing[i].towingType = (byte) veh[i].VehTowingType;
		}
		return towing;
	}

	/**
	 * Fullfill the IncidentData's data with T_ELS's data.
	 * 
	 * @param ir
	 *            T_ELS IR data
	 * @param iData
	 *            IncidentData IR data
	 */
	private static void setParameters(final T_ELS ir, final IncidentData iData) {
		final org.omg.CORBA.Any any = ir.els_type;

		switch (ir.EventType) {
		case Constant.TYPE_ACCIDENT:
			final T_ELS_Accident accident = T_ELS_AccidentHelper.extract(any);
			iData.accidentType = (byte) accident.AccType;
			iData.accidentTypeOther = accident.AccTypeOther;
			iData.roadState = (byte) accident.RoadState;
			iData.fatalNo = (byte) accident.NumKilled;
			iData.seriousNo = (byte) accident.NumSeriousInjury;
			iData.slightNo = (byte) accident.NumSlightInjury;
			iData.timeOfRemoval = accident.DTRemShd;
			iData.damage = accident.DamageGov;
			iData.dangerType = (byte) accident.AccDangerType;
			iData.dangerTypeOther = accident.AccDangerOTher;
			break;
		case Constant.TYPE_ROAD_WORK:
			final T_ELS_Roadwork rw = T_ELS_RoadworkHelper.extract(any);
			iData.workPermitNo = rw.Permit;
			iData.contractCompany = rw.Contractor;
			iData.supervisorName = rw.Supervisor;
			iData.supervisorContactNo = rw.Handphone;
			iData.roadWorkType = (byte) rw.RoadworkType;
			iData.roadWorkTypeOther = rw.TypeOther;
			iData.comments = ir.Comment;
			// iData.comments = rw.MaintComment +" "+ rw.RepairComment;
			// rw.RepairComment
			break;
		case Constant.TYPE_VEH_BREAKDOWN:
			final T_ELS_VehicleBreakdown vb = T_ELS_VehicleBreakdownHelper.extract(any);
			iData.breakDownType = (byte) vb.BreakType;
			iData.breakDownTypeOther = vb.BreakTypeOther;
			iData.dangerType = (byte) vb.DangerType;
			iData.dangerTypeOther = vb.DangerTypeOther;
			iData.timeOfRemoval = vb.DTRemShd;
			iData.damage = vb.DamageVeh;
			break;
		case Constant.TYPE_WEATHER:
			final T_ELS_Weather weather = T_ELS_WeatherHelper.extract(any);
			iData.weatherEvent = (byte) weather.Event;
			iData.weatherDetail = (byte) weather.Condition;
			iData.opinion = (byte) weather.Opinion;
			iData.visibility = (byte) weather.Visibility;
			break;
		case Constant.TYPE_OBSTACLE:
			final T_ELS_Obstacle ob = T_ELS_ObstacleHelper.extract(any);
			iData.obstacleType = (byte) ob.ObjectType;
			iData.obstacleTypeOther = ob.Other;
			iData.timeOfRemoval = ob.RemovalDT;
			break;
		case Constant.TYPE_ROAD_BLOCK:
			// final T_ELS_Roadblock rb = T_ELS_RoadblockHelper.extract(any);
			break;
		case Constant.TYPE_SLOW_TRAFFIC:
			final T_ELS_SlowTraffic st = T_ELS_SlowTrafficHelper.extract(any);
			iData.congEndPointKm = st.CongestionLength;
			iData.trafficState = (byte) st.TrafficState;
			break;
		case Constant.TYPE_MISCELLANEOUS:
			// final T_ELS_Misc mi = T_ELS_MiscHelper.extract(any);
			break;
		case Constant.TYPE_DIVERSION:
			// final T_ELS_Diversion div = T_ELS_DiversionHelper.extract(any);
			break;
		case Constant.TYPE_UNATTENDED_VEH:
			final T_ELS_UnattendedVehicle uv = T_ELS_UnattendedVehicleHelper.extract(any);
			iData.valuable = uv.Valuables;
			iData.clearTPOfficer = uv.TPID;
			iData.unattendedVehicleOther = uv.Others;
			iData.dangerType = (byte) uv.DangerType;
			iData.dangerTypeOther = uv.DangerTypeOther;
			iData.damage = uv.DamGov;
			iData.timeOfRemoval = uv.DTRemShd;
			if (uv.Clearance == 1) {
				iData.clearByTP = true;
			} else {
				iData.clearByTP = false;
			}

		default:
			break;
		}
	}

	/**
	 * This method converts IncidentData IR to T_ELS IR Convert IR(IncidentData) received from Stub to Type IR(T_ELS).
	 * <p>
	 * Stub--IR(IncidentData)-->Interface--IR(T_ELS)-->OIE
	 * 
	 * @param ir
	 *            IncidentData type IR
	 * @return T_ELS type IR
	 */
	public static T_ELS convert2T(final IncidentData ir) {
		final T_ELS iData = new T_ELS();
		try {
			iData.ELSID = ir.stIncidentID;
			iData.IR_ID = ir.incidentID;
			iData.Detector = ir.source;
			iData.OtherDetector = ir.sourceOther;
			iData.Direction = ir.direction;
			iData.StartDT = ir.startDateTime;
			iData.EndDT = ir.endDateTime;
			iData.UpstreamRP = ir.upPoint;
			iData.DownstreamRP = ir.dnPoint;
			iData.Comment = ir.comments;
			iData.EventType = ir.incidentType;
			iData.EventQualif = ir.state;
			iData.CauseELS = ir.cause;
			iData.LocType = ir.locationCode;
			if ((ir.locationDetail != null) && (ir.locationDetail.length() > 6)) {
				iData.LocCode = ir.locationDetail.substring(6);
			} else {
				iData.LocCode = "";
			}

			iData.CaptureImage = ir.cameraID;
			iData.Partners = getT_ELS_Partner_Seq(ir.partner, ir.stIncidentID);
			iData.Vehicles = getVehInfo_Seq(ir.towing, ir.stIncidentID);
			setBlockage(iData, ir.laneBlockage, ir.direction);

			// get from database
			iData.ExCode = BeanFactory.getDBProcesser().getExpressWayCode(ir.roadName);
			iData.Zone_ID = Constant.getZoneID(iData.ExCode);

			iData.LocEquip = "";

			// Any struc type data
			iData.els_type = getELS_Type(ir, ir.incidentType);
			// not included in the IncidentData;
			iData.KBDownstreamRP = 0F;
			iData.KBUpstreamRP = 0F;
			iData.PTZ = "";

			iData.St_Pt_X = 0L;
			iData.St_Pt_Y = 0L;
			iData.End_Pt_X = 0L;
			iData.End_Pt_Y = 0L;
			iData.Simulated = 0; // 0:not simulated 1: simulated

		} catch (final SQLException e) {
			log.error("[IRHelper] convert(IncidentData ir) DB error!", e);
		} catch (final Exception e) {
			log.debug("[IRHelper] convert(IncidentData ir) error!", e);
		}
		return iData;

	}

	/**
	 * Convert and merge PartnerData to T_ELS_Partner
	 * 
	 * @param pd
	 *            PartnerData data
	 * @param ELSID
	 *            IR ID
	 * @return T_ELS_Partner data
	 */
	private static T_ELS_Partner[] getT_ELS_Partner_Seq(final PartnerData[] pd, final int ELSID) {
		if (pd == null) {
			return new T_ELS_Partner[0];
		}
		final T_ELS_Partner[] partners = new T_ELS_Partner[pd.length];
		for (int i = 0; i < pd.length; i++) {
			partners[i] = new T_ELS_Partner();
			partners[i].ELSID = ELSID;
			partners[i].Type = pd[i].partnerType;
			partners[i].Vehicle = pd[i].vehicleNo;
			partners[i].Name = pd[i].officerName;
			partners[i].NotifyDT = pd[i].notifyDateTime;
			partners[i].ArriveDT = pd[i].arrivalDateTime;
			partners[i].DepartDT = pd[i].departDateTime;
		}
		return partners;
	}

	/**
	 * Convert and merge TowingData[] to T_ELS_VehInfo[]
	 * 
	 * @param td
	 *            a list of TowingData
	 * @param elsid
	 *            IR ID
	 * @return list of T_ELS_VehInfo data
	 */
	private static T_ELS_VehInfo[] getVehInfo_Seq(final TowingData[] td, final int elsid) {
		if (td == null) {
			return new T_ELS_VehInfo[0];
		}
		final T_ELS_VehInfo[] veh = new T_ELS_VehInfo[td.length];
		for (int i = 0; i < td.length; i++) {
			veh[i] = new T_ELS_VehInfo();
			veh[i].ELSID = elsid;
			veh[i].VehNotifyDT = td[i].notifyDateTime;
			veh[i].VehArriveDT = td[i].arrivalDateTime;
			veh[i].VehDepartureDT = td[i].departDateTime;
			veh[i].VehOfficerName = td[i].officerName;
			veh[i].VehIDTowed = td[i].towedVehicleNo;
			veh[i].VehIDTowing = td[i].towingVehicleNo;
			veh[i].VehCatTowed = td[i].towedVehicleCat;
			veh[i].VehCatTowing = td[i].towingVehicleCat;
			veh[i].VehTowingCom = td[i].towingCompany;
			veh[i].VehEMASTCReport = td[i].reportNo;
			veh[i].VehCPBLLOT = td[i].carParkNo;
			veh[i].VehTowingType = td[i].towingType;
		}
		return veh;
	}

	/**
	 * Convert IncidentData IR's incident to prefer type incident of T_ELS IR's incident
	 * 
	 * @param ir
	 *            IncidentData IR
	 * @param flag
	 *            Constants of different incident
	 *            <p>
	 *            0 : ACCIDENT
	 *            <p>
	 *            1 : ROAD WORK
	 *            <p>
	 *            3 : VEH BREAKDOWN
	 *            <p>
	 *            4 : WEATHER
	 *            <p>
	 *            5 : OBSTACLE
	 *            <p>
	 *            7 : ROAD BLOCK
	 *            <p>
	 *            8 : SLOW TRAFFIC
	 *            <p>
	 *            9 : MISCELLANEOUS
	 *            <p>
	 *            11 : DIVERSION
	 *            <p>
	 *            14 : UNATTENDED_VEH
	 * @return org.omg.CORBA.Any type of incident
	 */
	private static org.omg.CORBA.Any getELS_Type(final IncidentData ir, final int flag) {
		final org.omg.CORBA.Any any = CorbaUtil.create_any();

		try {
			switch (flag) {
			case Constant.TYPE_ACCIDENT:
				final T_ELS_Accident _vis_value = new T_ELS_Accident();
				_vis_value.ELSID = ir.stIncidentID;
				_vis_value.RoadState = ir.roadState;
				_vis_value.AccType = ir.accidentType;
				_vis_value.AccTypeOther = ir.accidentTypeOther;
				_vis_value.NumKilled = ir.fatalNo;
				_vis_value.NumSeriousInjury = ir.seriousNo;
				_vis_value.NumSlightInjury = ir.slightNo;
				_vis_value.DamageGov = ir.damage;
				_vis_value.AccDangerType = ir.dangerType;
				_vis_value.AccDangerOTher = ir.accidentTypeOther;
				_vis_value.DTRemShd = ir.timeOfRemoval;

				T_ELS_AccidentHelper.insert(any, _vis_value);
				break;
			case Constant.TYPE_ROAD_WORK:
				final T_ELS_Roadwork _rw_value = new T_ELS_Roadwork();
				_rw_value.ELSID = ir.stIncidentID;
				_rw_value.Permit = ir.workPermitNo;
				_rw_value.Contractor = ir.contractCompany;
				_rw_value.Supervisor = ir.supervisorName;
				_rw_value.Handphone = ir.supervisorContactNo;
				_rw_value.RoadworkType = ir.roadWorkType;
				_rw_value.MaintComment = "";
				_rw_value.RepairComment = "";
				_rw_value.TypeOther = ir.roadWorkTypeOther;

				T_ELS_RoadworkHelper.insert(any, _rw_value);
				break;
			case Constant.TYPE_VEH_BREAKDOWN:
				final T_ELS_VehicleBreakdown _vb_value = new T_ELS_VehicleBreakdown();
				_vb_value.ELSID = ir.stIncidentID;
				_vb_value.BreakType = ir.breakDownType;
				_vb_value.BreakTypeOther = ir.breakDownTypeOther;
				_vb_value.DamageVeh = ir.damage;
				_vb_value.DangerType = ir.dangerType;
				_vb_value.DangerTypeOther = ir.accidentTypeOther;
				_vb_value.DTRemShd = ir.timeOfRemoval;

				T_ELS_VehicleBreakdownHelper.insert(any, _vb_value);
				break;
			case Constant.TYPE_WEATHER:
				final T_ELS_Weather weather = new T_ELS_Weather();
				weather.ELSID = ir.stIncidentID;
				weather.Condition = ir.weatherDetail;
				weather.Event = ir.weatherEvent;
				weather.Opinion = ir.opinion;
				weather.Visibility = ir.visibility;

				T_ELS_WeatherHelper.insert(any, weather);
				break;
			case Constant.TYPE_OBSTACLE:
				final T_ELS_Obstacle obs = new T_ELS_Obstacle();
				obs.ELSID = ir.stIncidentID;
				obs.ObjectType = ir.obstacleType;
				obs.RemovalDT = ir.timeOfRemoval;
				obs.Other = ir.obstacleTypeOther;

				T_ELS_ObstacleHelper.insert(any, obs);
				break;
			case Constant.TYPE_ROAD_BLOCK:
				log.info("[IRHelper] getELS_Type() no such type - TYPE_ROAD_BLOCK");
				break;
			case Constant.TYPE_SLOW_TRAFFIC:
				final T_ELS_SlowTraffic slowTraffic = new T_ELS_SlowTraffic();
				slowTraffic.ELSID = ir.stIncidentID;
				slowTraffic.TrafficState = ir.trafficState;
				slowTraffic.CongestionLength = 0; // = ir.congEndPointKm;

				T_ELS_SlowTrafficHelper.insert(any, slowTraffic);
				break;
			case Constant.TYPE_MISCELLANEOUS:
				log.info("[IRHelper] getELS_Type() no such type - TYPE_MISCELLANEOUS");
				break;
			case Constant.TYPE_DIVERSION:
				log.info("[IRHelper] getELS_Type() no such type - TYPE_DIVERSION");
				break;
			case Constant.TYPE_UNATTENDED_VEH:
				final T_ELS_UnattendedVehicle UnattendedVehicle = new T_ELS_UnattendedVehicle();
				UnattendedVehicle.ELSID = ir.stIncidentID;
				UnattendedVehicle.Valuables = ir.valuable;
				if (ir.clearByTP) {
					UnattendedVehicle.Clearance = 1;
				} else {
					UnattendedVehicle.Clearance = 0;
				}
				UnattendedVehicle.TPID = ir.clearTPOfficer;
				UnattendedVehicle.DangerType = ir.dangerType;
				UnattendedVehicle.DangerTypeOther = ir.dangerTypeOther;
				UnattendedVehicle.Others = ir.unattendedVehicleOther;
				UnattendedVehicle.DamGov = ir.damage;
				UnattendedVehicle.DTRemShd = ir.timeOfRemoval;

				T_ELS_UnattendedVehicleHelper.insert(any, UnattendedVehicle);
				break;
			default:
				break;
			}
			return any;
		} catch (final Exception e) {
			log.info("[IRHelper] getELS_Type() error!", e);
			return any;
		}
	}

	/**
	 * Convert and merge T_ELS's lane blockage to IncidentData IR's lane blockage
	 * 
	 * @param els
	 *            T_ELS IR
	 * @param lane_blockage
	 *            lane blockage
	 * @param dir
	 *            direction 1 and 2
	 */

	public static void setBlockage(final T_ELS els, final String lane_blockage, final byte dir) {
		final char[] blockage = lane_blockage.toCharArray();
		if (dir == 1) {
			els.SHDir1 = (getChar11(blockage));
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
			els.SHDir2 = (getChar11(blockage));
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

	}

	/**
	 * Convert a char to integer
	 * 
	 * @param c
	 *            a character
	 * @return an Integer
	 */
	private static int parseInt(final char c) throws NumberFormatException {
		return c;
	}

	/**
	 * return a character in the blockage String
	 * 
	 * @param blockage
	 *            a String indicate all lanes's blockage
	 * @return an Integer, 9 or -1
	 */
	private static int getChar11(final char[] blockage) {
		try {
			final int temp = parseInt(blockage[0]);

			return temp == 9 ? -1 : (temp == 1 ? 0 : temp);
		} catch (final Exception e) {
			return 0;
		}
	}

	/**
	 * return a character in the blockage String
	 * 
	 * @param blockage
	 *            a String indicate all lanes's blockage
	 * @return an Integer, 9 or -1
	 */
	private static int getChar1(final char[] blockage) {
		try {
			final int temp = parseInt(blockage[10]);
			return temp == 9 ? -1 : temp;
		} catch (final Exception e) {
			log.info("[IRHepler] getChar1() error!", e);
			return -1;
		}
	}

	/**
	 * return a character in the blockage String
	 * 
	 * @param blockage
	 *            a String indicate all lanes's blockage
	 * @return an Integer, 9 or -1
	 */
	private static int getChar2(final char[] blockage) {
		try {
			final int temp = parseInt(blockage[9]);
			return temp == 9 ? -1 : temp;
		} catch (final Exception e) {
			log.info("[IRHepler] getChar2() error!", e);
			return -1;
		}
	}

	/**
	 * return a character in the blockage String
	 * 
	 * @param blockage
	 *            a String indicate all lanes's blockage
	 * @return an Integer, 9 or -1
	 */
	private static int getChar3(final char[] blockage) {
		try {
			final int temp = parseInt(blockage[8]);
			return temp == 9 ? -1 : temp;
		} catch (final Exception e) {
			log.info("[IRHepler] getChar3() error!", e);
			return -1;
		}
	}

	/**
	 * return a character in the blockage String
	 * 
	 * @param blockage
	 *            a String indicate all lanes's blockage
	 * @return an Integer, 9 or -1
	 */
	private static int getChar4(final char[] blockage) {
		try {
			final int temp = parseInt(blockage[7]);
			return temp == 9 ? -1 : temp;
		} catch (final Exception e) {
			log.info("[IRHepler] getChar4() error!", e);
			return -1;
		}
	}

	/**
	 * return a character in the blockage String
	 * 
	 * @param blockage
	 *            a String indicate all lanes's blockage
	 * @return an Integer, 9 or -1
	 */
	private static int getChar5(final char[] blockage) {
		try {
			final int temp = parseInt(blockage[6]);
			return temp == 9 ? -1 : temp;
		} catch (final Exception e) {
			log.info("[IRHepler] getChar5() error!", e);
			return -1;
		}
	}
	
	/**
	 * return a character in the blockage String
	 * 
	 * @param blockage
	 *            a String indicate all lanes's blockage
	 * @return an Integer, 9 or -1
	 */
	private static int getChar6(final char[] blockage) {
		try {
			final int temp = parseInt(blockage[5]);
			return temp == 9 ? -1 : temp;
		} catch (final Exception e) {
			log.info("[IRHepler] getChar6() error!", e);
			return -1;
		}
	}
	
	/**
	 * return a character in the blockage String
	 * 
	 * @param blockage
	 *            a String indicate all lanes's blockage
	 * @return an Integer, 9 or -1
	 */
	private static int getChar7(final char[] blockage) {
		try {
			final int temp = parseInt(blockage[4]);
			return temp == 9 ? -1 : temp;
		} catch (final Exception e) {
			log.info("[IRHepler] getChar7() error!", e);
			return -1;
		}
	}
}
