package itransport.oim.intf.kpe.util;

import itransport.IR;
import itransport.IR_Accident;
import itransport.IR_AccidentHelper;
import itransport.IR_DiversionHelper;
import itransport.IR_Main;
import itransport.IR_Miscellaneous;
import itransport.IR_MiscellaneousHelper;
import itransport.IR_Obstacle;
import itransport.IR_ObstacleHelper;
import itransport.IR_Partner;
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
import itransport.oim.intf.kpe.GeoInfo.GeoInfo;
import itransport.oim.intf.kpe.exception.IRHelperException;
import itransport.oim.intf.kpe.formular.TemplateManager;
import itransport.oim.intf.kpe.persistent.operation.vo.KPEITMapping;

import java.util.Map;

import org.apache.log4j.Logger;

import ITransportKPE.IncidentData;
import ITransportKPE.PartnerData;
import ITransportKPE.TowingData;

/**
 * <p>
 * Title: KPE Interface
 * </p>
 * <p>
 * Description: Handing of data transmission
 * </p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Tao Xuesong
 * 
 *         Modified by Yangxiaobo
 * @version 1.0
 */

public final class IRHelper {
    private static TemplateManager manager = TemplateManager.getInstance();
    private final static Logger log = Logger.getLogger(IRHelper.class);
    
    private IRHelper() {
    }
    
    public static IR getITransportIR(IncidentData inc) {
        try {
            IR ir = new IR();
            IR_Main irMain = new IR_Main();
            irMain.ELS_ID1 = inc.incidentID;
            irMain.ELS_ID2 = 0;
            irMain.TEM_AP_STATUS = 0;
            
            irMain.TYPE = inc.incidentType;
            irMain.START_TIME = inc.startDateTime;
            irMain.END_TIME = inc.endDateTime;
            
            irMain.VERI_STATE = inc.status;
            irMain.LANE_BLOCKAGE = getITLaneBlockage(inc.laneBlockage);
            irMain.CAM_ID = inc.cameraID;
            irMain.SOURCE = inc.source;
            irMain.SOURCE_OTH = inc.sourceOther;
            irMain.COMMENTS = inc.comments;
            
            irMain.LOC_TYPE = inc.locationType;
            irMain.CONGT_START_TIME = inc.congStartDateTime;
            irMain.CONGT_END_TIME = inc.congEndDateTime;
            
            // **************Convert from KPE data to ITPT data
            irMain.CAUSE = getITCause(inc.causeSource, inc.cause);
            
            irMain.DIR = getITDir(inc);
            irMain.LOC_CODE = getITLoc_Code(inc);
            irMain.LOC_DETAIL = getITLocDetail(inc);
            irMain.UP_POINT = get_Up_Point(inc);
            irMain.DN_POINT = get_Dn_Point(inc);
            irMain.Q_END_POINT = getQ_End_Point(inc);
            
			if (isCongestionSpreadAcrossExpressway(inc.roadName, inc.congEndLocation)) {
				irMain.congEndLocation = inc.congEndLocation;
			}
            
            irMain.CONGT_STATUS = getITCongtStatus(inc.congStatus);
            irMain.ROAD_NAME = getITRoadName(inc);
            // ******************************************************
            
            // *****************************************************
            irMain.UP_NODE_ID = 0;
            irMain.DN_NODE_ID = 0;
            // irMain.UP_NODE_DESC = ""; reserve for KPE .
            irMain.DN_NODE_DESC = "";
            irMain.DIST_TO_UPNODE = 0;
            irMain.UP_NODE_SITE_ID = 0;
            irMain.DN_NODE_SITE_ID = 0;
            // *****************************************
            
            // *****Shall be calculated by GIS Geoinfo function
            irMain.UP_LINK_ID = 0;
            irMain.DN_LINK_ID = 0;
            irMain.DIST_TO_LINK_UPNODE = 0;
            irMain.START_X_COOR = 0;
            irMain.START_Y_COOR = 0;
            irMain.END_X_COOR = 0;
            irMain.END_Y_COOR = 0;
            irMain.Q_END_X_COOR = 0;
            irMain.Q_END_Y_COOR = 0;
            // irMain.ZONE_ID
            // **********************************************************
            
            irMain.simulated = false;
            irMain.Partner = getITPartner(inc.partner);
            // set IR attribute value
            
            // Call GIS Geoinfo funcation to calculate Link, Start and End point
            // *******************************************************
            log.info("[IRHelper]get IR GeoInfo started");
            log.info(KPEProperties.getGEOINFOIP() + "-" + KPEProperties.getGEOINFOPort() + "-"
                    + KPEProperties.getGEOINFOUserName() + "-" + KPEProperties.getGEOINFOPasswordWord());
            
            GeoInfo geoinfo = new GeoInfo(KPEProperties.getGEOINFOIP(), KPEProperties.getGEOINFOPort(),
                    KPEProperties.getGEOINFOUserName(), KPEProperties.getGEOINFOPasswordWord());
            
            geoinfo.calculateGeoInfo(irMain);
            
            log.info("[IRHelper]get IR GeoInfo end");
            // ********************************************************
            
            // *****************Mapping KPE Road name/MCE Road name to ITPT Road Name to indicator this is KPE/MCE IR
            irMain.ROAD_NAME = inc.roadName;
            
            irMain.UP_NODE_DESC = getITRoadName(inc);
            
            if (irMain.UP_NODE_DESC.equals("KPE") || irMain.UP_NODE_DESC.equals("MCE"))
                irMain.UP_NODE_DESC = "";
            
            // ******************************************
            if(irMain.ROAD_NAME.equalsIgnoreCase("KPE")) {
            	irMain.ZONE_ID = (byte) (10 + irMain.ZONE_ID);
            } else {
            	irMain.ZONE_ID = (byte) (20 + irMain.ZONE_ID);
            }
            
            ir.irmain = irMain;
            setITIRType(ir, inc);
            
            // fix KPE/MCE canning message problem - 20181025-start
            // refer to email: RE: Canning Message (Vehicle breakdown on MCE (towards ECP) at ECP (Changi) Exit with congestion till Dairy Farm Rd Exit)
            // note: change KPE/MCE congEndLocation back to normal after it has been used during above conversion 
            if ("KPE_EXI".equalsIgnoreCase(irMain.congEndLocation) || "KPE_ENT".equalsIgnoreCase(irMain.congEndLocation) || "KPE_MAIN".equalsIgnoreCase(irMain.congEndLocation)) {
            	irMain.congEndLocation = "KPE";
			} else if ("MCE_EXI".equalsIgnoreCase(irMain.congEndLocation) || "MCE_ENT".equalsIgnoreCase(irMain.congEndLocation) || "MCE_MAIN".equalsIgnoreCase(irMain.congEndLocation)) {
				irMain.congEndLocation = "MCE";
			}
            // fix KPE/MCE canning message problem - 20181025-end
            
            log.info("getITransportIR()" + " LOC_DETAIL:" + irMain.LOC_DETAIL + " DIR:" + irMain.DIR + " DN_POINT:"
                    + irMain.DN_POINT + " UP_POINT:" + irMain.UP_POINT + " UP_LINK_ID:" + irMain.UP_LINK_ID
                    + " DN_LINK_ID:" + irMain.DN_LINK_ID + " DIST_TO_LINK_UPNODE:" + irMain.DIST_TO_LINK_UPNODE
                    + " START_X_COOR:" + irMain.START_X_COOR + " START_Y_COOR:" + irMain.START_Y_COOR + " END_X_COOR:"
                    + irMain.END_X_COOR + " END_Y_COOR:" + irMain.END_Y_COOR + " Q_END_X_COOR:" + irMain.Q_END_X_COOR
                    + " Q_END_Y_COOR:" + irMain.Q_END_Y_COOR + " Q_END_POINT:" + irMain.Q_END_POINT
                    + " congEndLocation:" + irMain.congEndLocation + " ZONE:" + irMain.ZONE_ID);
            
            return ir;
        } catch (Throwable ex) {
            log.error("getITransportIR() Exception Caught", ex);
            throw new IRHelperException(ex);
        }
    }
    
    /*
     * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++ Starting of All helper method for
     * convert KPE IR to Itransport IR +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
     */

    /**
     * get itransport loc_code based on the inc passed in
     * 
     * @param inc
     *            IncidentData
     * @return byte
     * */
    private static byte getITLoc_Code(IncidentData inc) {
        byte locationCode = inc.locationCode;
        if (locationCode == Constant.MAIN_CARRIAGEWAY)
            return locationCode;
        
        int result = manager.getTemplate(inc.locationDetail).getKPEITMapping().getItptLocCode();
        return (new Integer(result)).byteValue();
    }
    
    /**
     * get itrasport Road Name on the inc passed in
     * 
     * @param inc
     *            IncidentData
     * @return String
     * */
    private static String getITRoadName(IncidentData inc) {
        if (inc.locationCode == Constant.MAIN_CARRIAGEWAY)
            return inc.roadName;
        return manager.getTemplate(inc.locationDetail).getKPEITMapping().getItptRoadName();
        
    }
    
    /**
     * get itrasport dir based on the inc passed in
     * 
     * @param inc
     *            IncidentData
     * @return byte
     * */
    private static byte getITDir(IncidentData inc) {
        if (inc.locationCode == Constant.MAIN_CARRIAGEWAY)
            return inc.direction;
        
        if (manager.getTemplate(inc.locationDetail) == null) {
        	log.info("Cannot find template for loc detail: " + inc.locationDetail + ";");
        } else if (manager.getTemplate(inc.locationDetail).getKPEITMapping() == null) {
        	log.info("Cannot find mapping for loc detail:  " + inc.locationDetail + ";");
        }
        
        int result = manager.getTemplate(inc.locationDetail).getKPEITMapping().getItptDir();
        return new Integer(result).byteValue();
    }
    
    /**
     * get itransport cause based on the kepCause passed in
     * 
     * @param kpeCause
     *            byte
     * @return int
     * */
    private static int getITCause(byte kpeCause, int Id) {
        switch (kpeCause) {
            case 0:
                // No source
                return -1;
            case 1:
            case 3:
                // KPE/MCE IR , select from table IR based on the els_id1
                return BeanFactory.getOpeSearchDAO().getCauseIRID(Id);
            case 2:
                // It is a Itransport IR id
                return Id;
            default:
                return kpeCause;
        }
    }
    
    /**
     * get itransport loc_detail based on inc passed in
     * 
     * @param inc
     *            IncidentData
     * @return String
     * */
    private static String getITLocDetail(IncidentData inc) {
        
        if (inc.locationCode == Constant.MAIN_CARRIAGEWAY)
            return "";
        // return inc.locationDetail;
        return manager.getTemplate(inc.locationDetail).getKPEITMapping().getItptLocDetail();
    }
    
    /**
     * get itransport lane_blockage based on inc passed in
     * 
     * * replace the Shoulder normal state 0 -> 1
     * 
     * @param string
     *            lane_blockage
     * @return String
     * */
    private static String getITLaneBlockage(String lane_blockage) {
        
        if (lane_blockage.charAt(0) == '0')
            lane_blockage = "1" + lane_blockage.substring(1, lane_blockage.length());
        
        return lane_blockage;
    }
    
    /**
     * get itransport congtstatus
     * 
     * @param kpeCStatus
     *            boolean
     * @return byte
     * */
    private static byte getITCongtStatus(boolean kpeCStatus) {
        if (kpeCStatus)
            return 1;
        else
            return 0;
    }
    
    /**
     * get Q_End_Point
     * 
     * @param inc
     *            IncidentData
     * @return float
     * */
    private static float getQ_End_Point(IncidentData inc) {
		// fix KPE/MCE canning message problem - 20181025-start
		// refer to email: RE: Canning Message (Vehicle breakdown on MCE (towards ECP) at ECP (Changi) Exit with congestion till Dairy Farm Rd Exit)
		if ("KPE_MAIN".equalsIgnoreCase(inc.congEndLocation) || "MCE_MAIN".equalsIgnoreCase(inc.congEndLocation) || 
				(inc.locationDetail == null || inc.locationDetail.length() == 0)) { // if no congestion, and it is on main road, the locationDetail will be empty > don't need to calculate congEndPointKm
			return inc.congEndPointKm;
		}
        //if (inc.locationCode == Constant.MAIN_CARRIAGEWAY)
        //    return inc.congEndPointKm;
        // fix KPE/MCE canning message problem - 20181025-end
        return BeanFactory.getIFormular().getValue(inc.locationDetail, inc.congEndPointKm);
    }
    
    // *******************************************************
    /**
     * get Up Point
     * 
     * @param inc
     *            IncidentData
     * @return float
     * */
    private static float get_Up_Point(IncidentData inc) {
        
        if (inc.locationCode == Constant.MAIN_CARRIAGEWAY)
            return inc.upPoint;
        
        return BeanFactory.getIFormular().getValue(inc.locationDetail, inc.upPoint);
    }
    
    // ********************************************************
    
    // *******************************************************
    /**
     * get Down Point
     * 
     * @param inc
     *            IncidentData
     * @return float
     * */
    private static float get_Dn_Point(IncidentData inc) {
        
        if (inc.locationCode == Constant.MAIN_CARRIAGEWAY)
            return inc.dnPoint;
        
        return BeanFactory.getIFormular().getValue(inc.locationDetail, inc.dnPoint);
    }
    
    // ********************************************************
    
    /**
     * get itransport.IR_Partner[] based on the ITransportKPE.PartnerData[] passed in
     * 
     * @param kpePartner
     *            PartnerData[]
     * @return IR_Partner[]
     * */
    private static IR_Partner[] getITPartner(PartnerData[] kpePartner) {
        int index = kpePartner.length;
        IR_Partner[] irPartner = new IR_Partner[index];
        IR_Partner partner = null;
        for (int i = 0; i < index; i++) {
            partner = new IR_Partner();
            partner.ARRI_DATE = kpePartner[i].arrivalDateTime;
            partner.DEPART_DATE = kpePartner[i].departDateTime;
            partner.IR_ID = -1;
            partner.NOTIFY_DATE = kpePartner[i].notifyDateTime;
            partner.OFFICER_NAME = kpePartner[i].officerName;
            partner.TYPE = kpePartner[i].partnerType;
            partner.VEH_NUM = kpePartner[i].vehicleNo;
            irPartner[i] = partner;
        }
        return irPartner;
    }
    
    /**
     * set itransport.IR_Accident
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setITIRAccident(org.omg.CORBA.Any any, IncidentData inc) {
        itransport.IR_Accident acc = new itransport.IR_Accident();
        acc.ACC_TYPE = inc.accidentType;
        acc.ACC_TYPE_OTH = inc.accidentTypeOther;
        acc.DAMAGE = inc.damage;
        acc.DANGER_TYPE = inc.dangerType;
        acc.DANGER_TYPE_OTH = inc.dangerTypeOther;
        acc.FATAL_NO = inc.fatalNo;
        acc.irtow = getITIRTows(inc.towing);
        acc.IR_ID = -1;
        acc.ROAD_STATE = inc.roadState;
        acc.SERIOUS_NO = inc.seriousNo;
        acc.SLIGHT_NO = inc.slightNo;
        acc.START_TIME = inc.startDateTime;
        // acc.TIME_OF_REMOVAL = inc.timeOfRemoval;
        acc.TIME_OF_REMOVAL = inc.timeToShoulder;
        itransport.IR_AccidentHelper.insert(any, acc);
    }
    
    /**
     * get itransport.IR_Tow[] based on the ITransportKPE.TowingData[] passed in
     * 
     * @param kpeTowing
     *            TowingData[]
     * @return IR_Tow[]
     * */
    private static IR_Tow[] getITIRTows(TowingData[] kpeTowing) {
        int index = kpeTowing.length;
        itransport.IR_Tow[] irTow = new itransport.IR_Tow[index];
        IR_Tow tow = null;
        for (int i = 0; i < index; i++) {
            tow = new IR_Tow();
            tow.ARRI_DATE = kpeTowing[i].arrivalDateTime;
            tow.CAR_PARK_NO = kpeTowing[i].carParkNo;
            tow.DEPART_DATE = kpeTowing[i].departDateTime;
            tow.IR_ID = -1;
            tow.NOTIFY_DATE = kpeTowing[i].notifyDateTime;
            tow.OFFICER_NAME = kpeTowing[i].officerName;
            tow.TC_REPORT_NO = kpeTowing[i].reportNo;
            tow.TOWED_VEH_CAT = kpeTowing[i].towedVehicleCat;
            tow.TOWED_VEH_NO = kpeTowing[i].towedVehicleNo;
            tow.TOWING_COMPANY = kpeTowing[i].towingCompany;
            tow.TOWING_TYPE = kpeTowing[i].towingType;
            tow.TOWING_VEH_CAT = kpeTowing[i].towingVehicleCat;
            tow.TOWING_VEH_NO = kpeTowing[i].towingVehicleNo;
            irTow[i] = tow;
        }
        return irTow;
    }
    
    /**
     * set itransport.IR_Obstacle
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setITIRObstacle(org.omg.CORBA.Any any, IncidentData inc) {
        itransport.IR_Obstacle obs = new itransport.IR_Obstacle();
        obs.irtow = getITIRTows(inc.towing);
        obs.IR_ID = -1;
        obs.OBSTACLE_TYPE = inc.obstacleType;
        obs.OBSTACLE_TYPE_OTH = inc.obstacleTypeOther;
        obs.START_TIME = inc.startDateTime;
        // obs.TIME_OF_REMOVAL = inc.timeOfRemoval;
        obs.TIME_OF_REMOVAL = inc.timeToShoulder;
        itransport.IR_ObstacleHelper.insert(any, obs);
    }
    
    /**
     * set itransport.IR_RoadBlock
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setITIRRoadBlock(org.omg.CORBA.Any any, IncidentData inc) {
        itransport.IR_RoadBlock rb = new itransport.IR_RoadBlock();
        itransport.IR_RoadBlockHelper.insert(any, rb);
    }
    
    /**
     * set itransport.IR_Miscellanous
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setITIRMiscellance(org.omg.CORBA.Any any, IncidentData inc) {
        itransport.IR_Miscellaneous mc = new itransport.IR_Miscellaneous();
        mc.irtow = getITIRTows(inc.towing);
        mc.SITUATION_TYPE = inc.miscSituationType;
        itransport.IR_MiscellaneousHelper.insert(any, mc);
    }
    
    /**
     * set itransport.IR_Diversion
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setITIRDiversion(org.omg.CORBA.Any any, IncidentData inc) {
        itransport.IR_Diversion dv = new itransport.IR_Diversion();
        itransport.IR_DiversionHelper.insert(any, dv);
    }
    
    /**
     * set itransport.IR_Plant_failure
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setITIRPlantFailure(org.omg.CORBA.Any any, IncidentData inc) {
        itransport.IR_PlantFailure pf = new itransport.IR_PlantFailure();
        
        pf.IR_ID = -1;
        pf.failure_type = inc.plantFailureType; // 0--power outage, 1--CO buildup
        pf.START_TIME = inc.startDateTime;
        itransport.IR_PlantFailureHelper.insert(any, pf);
    }
    
    /**
     * set itransport.IR_ReverseFlow
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setITIRReverseFlow(org.omg.CORBA.Any any, IncidentData inc) {
        itransport.IR_ReverseFlow rf = new itransport.IR_ReverseFlow();
        itransport.IR_ReverseFlowHelper.insert(any, rf);
    }
    
    /**
     * set itransport.IR_Fire
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setITIRFire(org.omg.CORBA.Any any, IncidentData inc) {
        itransport.IR_Fire fr = new itransport.IR_Fire();
        itransport.IR_FireHelper.insert(any, fr);
    }
    
    /**
     * set itransport.IR_RoadWork
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setITIRRoadWork(org.omg.CORBA.Any any, IncidentData inc) {
        itransport.IR_RoadWork rd = new itransport.IR_RoadWork();
        rd.CONTRACT_COMPANY = inc.contractCompany;
        rd.irtow = getITIRTows(inc.towing);
        rd.IR_ID = -1;
        rd.RD_WK_TYPE = inc.roadWorkType;
        rd.RD_WK_TYPE_DESC = inc.roadWorkTypeOther;
        rd.SITE_SUPER_NAME = inc.supervisorName;
        rd.SITE_SUPER_NO = inc.supervisorContactNo;
        rd.START_TIME = inc.startDateTime;
        rd.WK_PERMIT_NO = inc.workPermitNo;
        itransport.IR_RoadWorkHelper.insert(any, rd);
    }
    
    /**
     * set itransport.IR_SlowTraffic
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setITIRSlowTraffic(org.omg.CORBA.Any any, IncidentData inc) {
        itransport.IR_SlowTraffic slowTraffic = new itransport.IR_SlowTraffic();
        slowTraffic.CUMU_CONGT = 0;
        slowTraffic.IR_ID = -1;
        slowTraffic.START_TIME = inc.startDateTime;
        slowTraffic.TRAFFIC_STATE = inc.trafficState;
        log.debug("================setITIRSlowTraffic=============" + inc.trafficState + ","
                + slowTraffic.TRAFFIC_STATE);
        itransport.IR_SlowTrafficHelper.insert(any, slowTraffic);
    }
    
    /**
     * set itransport.IR_UnattendedVehicle
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setITIRUnattendedVeh(org.omg.CORBA.Any any, IncidentData inc) {
        itransport.IR_UnattendedVehicle unattendedVeh = new itransport.IR_UnattendedVehicle();
        
        // version 6.1
        // /////////////////////
        if (inc.clearByTP)
            unattendedVeh.CL_BY_TP = 0;
        else
            unattendedVeh.CL_BY_TP = 1;
        // /////////////////////////////////
        
        unattendedVeh.CL_TP_OFFICER = inc.clearTPOfficer;
        unattendedVeh.DAMAGE = inc.damage;
        unattendedVeh.DANGER_TYPE = inc.dangerType;
        unattendedVeh.DANGER_TYPE_OTH = inc.dangerTypeOther;
        unattendedVeh.irtow = getITIRTows(inc.towing);
        unattendedVeh.IR_ID = -1;
        unattendedVeh.OTH = inc.unattendedVehicleOther;
        unattendedVeh.START_TIME = inc.startDateTime;
        // unattendedVeh.TIME_OF_REMOVAL = inc.timeOfRemoval;
        unattendedVeh.TIME_OF_REMOVAL = inc.timeToShoulder;
        unattendedVeh.VALUABLE = inc.valuable;
        itransport.IR_UnattendedVehicleHelper.insert(any, unattendedVeh);
    }
    
    /**
     * set itransport.IR_VehicleBreakdown
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setITIRVehBreakDown(org.omg.CORBA.Any any, IncidentData inc) {
        itransport.IR_VehicleBreakdown vehBreakDown = new itransport.IR_VehicleBreakdown();
        vehBreakDown.BREAKDOWN_TYPE = inc.breakDownType;
        vehBreakDown.BREAKDOWN_TYPE_OTH = inc.breakDownTypeOther;
        vehBreakDown.DAMAGE = inc.damage;
        vehBreakDown.DANGER_TYPE = inc.dangerType;
        vehBreakDown.DANGER_TYPE_OTH = inc.dangerTypeOther;
        vehBreakDown.irtow = getITIRTows(inc.towing);
        vehBreakDown.IR_ID = -1;
        vehBreakDown.START_TIME = inc.startDateTime;
        // vehBreakDown.TIME_OF_REMOVAL = inc.timeOfRemoval;
        vehBreakDown.TIME_OF_REMOVAL = inc.timeToShoulder;
        itransport.IR_VehicleBreakdownHelper.insert(any, vehBreakDown);
    }
    
    /**
     * set itransport.IR_Weather
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setITIRWeather(org.omg.CORBA.Any any, IncidentData inc) {
        itransport.IR_Weather weather = new itransport.IR_Weather();
        weather.IR_ID = -1;
        weather.OPINION = inc.opinion;
        weather.START_TIME = inc.startDateTime;
        weather.VISIBILITY = inc.visibility;
        weather.WEATHER_EVENT = inc.weatherEvent;
        // change 2008-04-20 by H.B.
        // weather.WEATHER_DETAIL = inc.weatherDetail;
        weather.WEATHER_DETAIL = (byte) (inc.weatherDetail % 10);
        
        itransport.IR_WeatherHelper.insert(any, weather);
    }
    
    /**
     * set IR irtype
     * 
     * @param _ir
     *            IR
     * @param inc
     *            IncidentData
     * */
    private static void setITIRType(IR _ir, IncidentData inc) {
        byte type = _ir.irmain.TYPE;
        org.omg.CORBA.Any any = KPECorbaUtil.getITORB().create_any();
        switch (type) {
            case Constant.ACCIDENT:
                setITIRAccident(any, inc);
                break;
            case Constant.ROAD_WORK:
                setITIRRoadWork(any, inc);
                break;
            case Constant.VEH_BREAKDOWN:
                setITIRVehBreakDown(any, inc);
                break;
            case Constant.WEATHER:
                setITIRWeather(any, inc);
                break;
            case Constant.OBSTACLE:
                setITIRObstacle(any, inc);
                break;
            case Constant.ROAD_BLOCK:
                setITIRRoadBlock(any, inc);
                break;
            case Constant.SLOW_TRAFFIC:
                setITIRSlowTraffic(any, inc);
                break;
            case Constant.MISCELLANEOUS:
                setITIRMiscellance(any, inc);
                break;
            case Constant.DIVERSION:
                setITIRDiversion(any, inc);
                break;
            case Constant.UNATTENDED_VEH:
                setITIRUnattendedVeh(any, inc);
                break;
            // ***********************
            case Constant.FIRE:
                setITIRFire(any, inc);
                break;
            case Constant.PLANT_FAILURE:
                setITIRPlantFailure(any, inc);
                break;
            case Constant.REVERSE_FLOW:
                setITIRReverseFlow(any, inc);
                break;
            // **********************
            
        }
        _ir.irtype = any;
    }
    
    /*
     * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++ End of All helper method for convert
     * KPE IR to Itransport IR +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
     */

    /*
     * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++ Starting of All helper method for
     * convert Itransport IR to KPE IR +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
     */

    public static IncidentData getKPEIR(IR ir) {
        try {
            IncidentData inc = new IncidentData();
            IR_Main irMain = ir.irmain;
            inc.incidentID = irMain.IR_ID;
            inc.incidentType = irMain.TYPE;
            inc.startDateTime = irMain.START_TIME;
            inc.endDateTime = irMain.END_TIME;
            inc.congStatus = getKPECongtStatus(irMain.CONGT_STATUS);
            inc.roadName = irMain.ROAD_NAME;
            inc.direction = irMain.DIR;
            inc.upPoint = irMain.UP_POINT;
            inc.dnPoint = irMain.DN_POINT;
            inc.upLinkID = irMain.UP_LINK_ID;
            inc.dnLinkID = irMain.DN_LINK_ID;
            inc.upNodeID = irMain.UP_NODE_ID;
            inc.dnNodeID = irMain.DN_NODE_ID;
            inc.upNodeDesc = irMain.UP_NODE_DESC;
            inc.dnNodeDesc = irMain.DN_NODE_DESC;
            inc.distToUpNode = (int) irMain.DIST_TO_LINK_UPNODE;
            inc.laneBlockage = getKPELaneBlockage(irMain.LANE_BLOCKAGE);
            inc.cameraID = irMain.CAM_ID;
            inc.comments = irMain.COMMENTS;
            
            inc.cause = getKPECause(irMain);
            inc.causeSource = getKPECauseSource(irMain);
            
            inc.source = irMain.SOURCE;
            inc.sourceOther = irMain.SOURCE_OTH;
            inc.locationType = irMain.LOC_TYPE;
            inc.locationCode = irMain.LOC_CODE;
            inc.locationDetail = irMain.LOC_DETAIL;
            inc.status = irMain.VERI_STATE;
            inc.partner = getKPEPartner(irMain.Partner);
            inc.congStartDateTime = irMain.CONGT_START_TIME;
            inc.congEndDateTime = irMain.CONGT_END_TIME;
            inc.congEndPointKm = irMain.Q_END_POINT;
            // ********************** Initial IR Tow Data **************
            TowingData[] kpeInitTow = new TowingData[0];
            inc.towing = kpeInitTow;
            // *********************************************************
            setKPEType(inc, ir);
            return inc;
        } catch (Exception ex) {
            log.error("getKPEIR() Exception Caught", ex);
            throw new IRHelperException(ex);
        }
    }
    
    private static PartnerData[] getKPEPartner(IR_Partner[] irPartner) {
        int index = irPartner.length;
        PartnerData[] kpePartner = new PartnerData[index];
        PartnerData data = null;
        for (int i = 0; i < index; i++) {
            data = new PartnerData();
            data.arrivalDateTime = irPartner[i].ARRI_DATE;
            data.departDateTime = irPartner[i].DEPART_DATE;
            data.notifyDateTime = irPartner[i].NOTIFY_DATE;
            data.officerName = irPartner[i].OFFICER_NAME;
            data.partnerType = irPartner[i].TYPE;
            data.vehicleNo = irPartner[i].VEH_NUM;
            kpePartner[i] = data;
        }
        return kpePartner;
    }
    
    private static TowingData[] getKPEIRTows(IR_Tow[] irTow) {
        int index = irTow.length;
        TowingData[] kpeTow = new TowingData[index];
        TowingData data = null;
        for (int i = 0; i < index; i++) {
            data = new TowingData();
            data.arrivalDateTime = irTow[i].ARRI_DATE;
            data.carParkNo = irTow[i].CAR_PARK_NO;
            data.departDateTime = irTow[i].DEPART_DATE;
            data.notifyDateTime = irTow[i].NOTIFY_DATE;
            data.officerName = irTow[i].OFFICER_NAME;
            data.reportNo = irTow[i].TC_REPORT_NO;
            data.towedVehicleCat = irTow[i].TOWED_VEH_CAT;
            data.towedVehicleNo = irTow[i].TOWED_VEH_NO;
            data.towingCompany = irTow[i].TOWING_COMPANY;
            data.towingType = irTow[i].TOWING_TYPE;
            data.towingVehicleCat = irTow[i].TOWING_VEH_CAT;
            data.towingVehicleNo = irTow[i].TOWING_VEH_NO;
            kpeTow[i] = data;
        }
        return kpeTow;
    }
    
    private static boolean getKPECongtStatus(byte itCStatus) {
        switch (itCStatus) {
            case 1:
                return true;
            case 0:
                return false;
            default:
                return false;
        }
    }
    
    private static int getKPECause(IR_Main _irMain) {
        int cause = _irMain.CAUSE;
        if (cause == -1)
            return 0;
        
        Map<String, String> map = BeanFactory.getOpeSearchDAO().getCauseELSID(cause);
        
        if (map.isEmpty())
            return 0;
        
        String temp = map.get("ROAD_NAME").toString();
        int tempInt = Integer.parseInt(map.get("ELS_ID1").toString());
        if (temp.equals(Constant.KPE_ROAD_NAME))
            return tempInt;
        
        return cause;
    }
    
    private static byte getKPECauseSource(IR_Main _irMain) {
        int cause = _irMain.CAUSE;
        if (cause == -1)
            return 0;
        
        Map<String, String> map = BeanFactory.getOpeSearchDAO().getCauseELSID(cause);
        
        if (map.isEmpty())
            return 0;
        
        String temp = map.get("ROAD_NAME").toString();
        if (temp.equals(Constant.KPE_ROAD_NAME))
            return 1;
        
        return 2;
    }
    
    /**
     * get itransport lane_blockage based on inc passed in
     * 
     * * replace the Shoulder normal state: 1 -> 0
     * 
     * @param string
     *            lane_blockage
     * @return String
     * */
    private static String getKPELaneBlockage(String lane_blockage) {
        
        if (lane_blockage.charAt(0) == '1')
            lane_blockage = "0" + lane_blockage.substring(1, lane_blockage.length());
        
        return lane_blockage;
    }
    
    /**
     * set value for kep IncidentData
     * 
     * @param inc
     *            IncidentData
     * @param _ir
     *            IR
     * */
    private static void setKPEType(IncidentData inc, IR _ir) {
        byte type = _ir.irmain.TYPE;
        
        switch (type) {
            case Constant.ACCIDENT:
                setKPEAccident(_ir.irtype, inc);
                break;
            case Constant.OBSTACLE:
                setKPEObstacle(_ir.irtype, inc);
                break;
            case Constant.ROAD_WORK:
                setKPERoadWork(_ir.irtype, inc);
                break;
            case Constant.SLOW_TRAFFIC:
                setKPESlowTraffic(_ir.irtype, inc);
                break;
            
            case Constant.UNATTENDED_VEH:
                setKPEUnattendedVeh(_ir.irtype, inc);
                break;
            case Constant.VEH_BREAKDOWN:
                setKPEVehBreakDown(_ir.irtype, inc);
                break;
            case Constant.WEATHER:
                setKPEWeather(_ir.irtype, inc);
                break;
            
            case Constant.ROAD_BLOCK:
                setKPERoadBlock(_ir.irtype, inc);
                break;
            case Constant.MISCELLANEOUS:
                setKPEMiscellaneous(_ir.irtype, inc);
                break;
            case Constant.DIVERSION:
                setKPEDiversion(_ir.irtype, inc);
                break;
            
        }
    }
    
    /**
     * set accident data for kpe IncidentData
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setKPEAccident(org.omg.CORBA.Any any, IncidentData inc) {
        IR_Accident acc = IR_AccidentHelper.extract(any);
        inc.accidentType = acc.ACC_TYPE;
        inc.accidentTypeOther = acc.ACC_TYPE_OTH;
        inc.damage = acc.DAMAGE;
        inc.dangerType = acc.DANGER_TYPE;
        inc.dangerTypeOther = acc.DANGER_TYPE_OTH;
        inc.fatalNo = acc.FATAL_NO;
        inc.towing = getKPEIRTows(acc.irtow);
        inc.roadState = acc.ROAD_STATE;
        inc.seriousNo = acc.SERIOUS_NO;
        inc.slightNo = acc.SLIGHT_NO;
        inc.startDateTime = acc.START_TIME;
        // inc.timeOfRemoval = acc.TIME_OF_REMOVAL;
        inc.timeToShoulder = acc.TIME_OF_REMOVAL;
    }
    
    /**
     * set Obstacle data for kpe IncidentData
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setKPEObstacle(org.omg.CORBA.Any any, IncidentData inc) {
        IR_Obstacle obs = IR_ObstacleHelper.extract(any);
        inc.towing = getKPEIRTows(obs.irtow);
        inc.obstacleType = obs.OBSTACLE_TYPE;
        inc.obstacleTypeOther = obs.OBSTACLE_TYPE_OTH;
        inc.startDateTime = obs.START_TIME;
        // inc.timeOfRemoval = obs.TIME_OF_REMOVAL;
        inc.timeToShoulder = obs.TIME_OF_REMOVAL;
    }
    
    /**
     * set RoadWork data for kpe IncidentData
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setKPERoadWork(org.omg.CORBA.Any any, IncidentData inc) {
        IR_RoadWork rd = IR_RoadWorkHelper.extract(any);
        inc.contractCompany = rd.CONTRACT_COMPANY;
        inc.towing = getKPEIRTows(rd.irtow);
        inc.roadWorkType = rd.RD_WK_TYPE;
        inc.roadWorkTypeOther = rd.RD_WK_TYPE_DESC;
        inc.supervisorName = rd.SITE_SUPER_NAME;
        inc.supervisorContactNo = rd.SITE_SUPER_NO;
        inc.startDateTime = rd.START_TIME;
        inc.workPermitNo = rd.WK_PERMIT_NO;
    }
    
    /**
     * set RoadBlock data for kpe IncidentData
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setKPERoadBlock(org.omg.CORBA.Any any, IncidentData inc) {
        IR_RoadBlockHelper.extract(any);
        
    }
    
    /**
     * set Miscellaneous data for kpe IncidentData
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setKPEMiscellaneous(org.omg.CORBA.Any any, IncidentData inc) {
        IR_Miscellaneous mc = IR_MiscellaneousHelper.extract(any);
        inc.miscSituationType = mc.SITUATION_TYPE;
        inc.towing = getKPEIRTows(mc.irtow);
    }
    
    /**
     * set Diversion data for kpe IncidentData
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setKPEDiversion(org.omg.CORBA.Any any, IncidentData inc) {
        IR_DiversionHelper.extract(any);
        
    }
    
    /**
     * set SlowTraffic data for kpe IncidentData
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setKPESlowTraffic(org.omg.CORBA.Any any, IncidentData inc) {
        IR_SlowTraffic slowTraffic = IR_SlowTrafficHelper.extract(any);
        inc.startDateTime = slowTraffic.START_TIME;
        inc.trafficState = slowTraffic.TRAFFIC_STATE;
    }
    
    /**
     * set UnattendedVeh data for kpe IncidentData
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setKPEUnattendedVeh(org.omg.CORBA.Any any, IncidentData inc) {
        IR_UnattendedVehicle unattendedVeh = IR_UnattendedVehicleHelper.extract(any);
        
        // version 6.1
        if (unattendedVeh.CL_BY_TP == 0)
            inc.clearByTP = true;
        else
            inc.clearByTP = false;
        // /////////////////////////
        
        inc.clearTPOfficer = unattendedVeh.CL_TP_OFFICER;
        inc.damage = unattendedVeh.DAMAGE;
        inc.dangerType = unattendedVeh.DANGER_TYPE;
        inc.dangerTypeOther = unattendedVeh.DANGER_TYPE_OTH;
        inc.towing = getKPEIRTows(unattendedVeh.irtow);
        inc.unattendedVehicleOther = unattendedVeh.OTH;
        inc.startDateTime = unattendedVeh.START_TIME;
        // inc.timeOfRemoval = unattendedVeh.TIME_OF_REMOVAL;
        inc.timeToShoulder = unattendedVeh.TIME_OF_REMOVAL;
        
        inc.valuable = unattendedVeh.VALUABLE;
    }
    
    /**
     * set VehBreakDown data for kpe IncidentData
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setKPEVehBreakDown(org.omg.CORBA.Any any, IncidentData inc) {
        IR_VehicleBreakdown vehBreakDown = IR_VehicleBreakdownHelper.extract(any);
        inc.breakDownType = vehBreakDown.BREAKDOWN_TYPE;
        inc.breakDownTypeOther = vehBreakDown.BREAKDOWN_TYPE_OTH;
        inc.damage = vehBreakDown.DAMAGE;
        inc.dangerType = vehBreakDown.DANGER_TYPE;
        inc.dangerTypeOther = vehBreakDown.DANGER_TYPE_OTH;
        inc.towing = getKPEIRTows(vehBreakDown.irtow);
        inc.startDateTime = vehBreakDown.START_TIME;
        // inc.timeOfRemoval = vehBreakDown.TIME_OF_REMOVAL;
        inc.timeToShoulder = vehBreakDown.TIME_OF_REMOVAL;
        
    }
    
    /**
     * set Weather data for kpe IncidentData
     * 
     * @param any
     *            org.omg.CORBA.Any
     * @param inc
     *            IncidentData
     * */
    private static void setKPEWeather(org.omg.CORBA.Any any, IncidentData inc) {
        IR_Weather weather = IR_WeatherHelper.extract(any);
        inc.opinion = weather.OPINION;
        inc.startDateTime = weather.START_TIME;
        inc.visibility = weather.VISIBILITY;
        inc.weatherEvent = weather.WEATHER_EVENT;
        // change 2008-04-20 by H.B.
        // inc.weatherDetail = weather.WEATHER_DETAIL;
        inc.weatherDetail = (byte) (weather.WEATHER_EVENT * 10 + weather.WEATHER_DETAIL);
        
    }
    
	/**
	 * If the congestion road name is not the same as the current road name, the
	 * congestion is spread across MCE/KPE.
	 * 
	 * @param currentRoadName
	 * @param congestionRoadName
	 * @return
	 */
	private static boolean isCongestionSpreadAcrossExpressway(
			String currentRoadName, String congestionRoadName) {
		return !currentRoadName.equalsIgnoreCase(congestionRoadName)
				&& congestionRoadName.length() > 0;
	}
    
    public static void testGISEntExtData(KPEITMapping mapping) {
        
        try {
            
            IncidentData inc = new IncidentData();
            
            inc.direction = (byte) mapping.getKpeDir();
            inc.locationType = 1;
            inc.locationCode = (byte) mapping.getKpeLocCode();
            inc.locationDetail = mapping.getKpeLocDetail();
            inc.roadName = mapping.getKpeRoadName();
            
            inc.laneBlockage = "0011";
            
            PartnerData[] kpePartner = new PartnerData[0];
            inc.partner = kpePartner;
            
            TowingData[] kpeTow = new TowingData[0];
            inc.towing = kpeTow;
            // //////////////////////////////////////////////////////////////////
            
            for (float testPoint = 0; testPoint < mapping.getSlipLen(); testPoint = testPoint += 0.05) {
                
                inc.upPoint = testPoint;
                inc.dnPoint = testPoint;
                
                log.info("\n testGISEntExtData, KPE IR:" + " SYMBOL:" + mapping.getSymbol() + " KPE_LOC_DETAIL:"
                        + inc.locationDetail + " DIRECTION:" + inc.direction + " KM:" + testPoint);
                IR ir = getITransportIR(inc);
                log.info(ir);
            }
            // //////////////////////////////////////////////////////
            
        } catch (Exception ex) {
            log.error("testGISEntExtData() Exception Caught", ex);
        }
        
    }
    
    public static void testGISCarriagewayData() {
        
        try {
            
            IncidentData inc = new IncidentData();
            
            // //////////////// // 0,0 Main Carriageway 1,0 Tunnel main carriageway
            inc.locationType = 1;
            inc.locationCode = 0;
            // /////////////////////
            inc.locationDetail = "";
            inc.roadName = "KPE";
            
            inc.laneBlockage = "0011";
            
            PartnerData[] kpePartner = new PartnerData[0];
            inc.partner = kpePartner;
            
            TowingData[] kpeTow = new TowingData[0];
            inc.towing = kpeTow;
            // //////////////////////////////////////////////////////////////////
            
            for (float testPoint = 0; testPoint < 11.59; testPoint = testPoint += 0.1) {
                inc.direction = 1;
                inc.upPoint = testPoint;
                inc.dnPoint = testPoint;
                
                log.info("\n testGISCarriagewayData, KPE IR Data: Main Carriageway Direction 1" + " Test Point KM:"
                        + testPoint);
                IR ir = getITransportIR(inc);
                log.info(ir);
            }
            
            for (float testPoint = 0; testPoint < 11.59; testPoint += 0.1) {
                inc.direction = 2;
                inc.upPoint = testPoint;
                inc.dnPoint = testPoint;
                
                log.info("\n testGISCarriagewayData, KPE IR Data: Main Carriageway Direction 2" + " Test Point KM:"
                        + testPoint);
                IR ir = getITransportIR(inc);
                log.info(ir);
            }
            
        } catch (Exception ex) {
            log.error("testGISCarriagewayData() Exception Caught", ex);
        }
        
    }
}