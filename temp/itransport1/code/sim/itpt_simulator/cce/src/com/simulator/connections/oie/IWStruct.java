/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.simulator.connections.oie;

import com.simulator.base.DatabaseImplement;
import itransport.IR_Accident;
import itransport.IR_AccidentHelper;
import itransport.IR_Diversion;
import itransport.IR_DiversionHelper;
import itransport.IR_Miscellaneous;
import itransport.IR_MiscellaneousHelper;
import itransport.IR_Obstacle;
import itransport.IR_ObstacleHelper;
import itransport.IR_Partner;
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
import java.util.HashMap;
import java.util.LinkedList;
import org.apache.log4j.Logger;
import org.omg.CORBA.Any;
import org.omg.CORBA.ORB;

/**
 *
 * @author harvy
 */
public class IWStruct {

    private static final Logger log =
                Logger.getLogger(Corba.class.getName());

    public Any getAnyIncidentIr(String ir_type_id, int ir_id, 
            long start_time) throws Exception{

        Any anyPage = ORB.init().create_any();
        
        DatabaseImplement db = new DatabaseImplement();

        String irTypeQuery = "SELECT * FROM KPE_MCE_IR_DATA "
                + "WHERE INCIDENTTYPE = '"+ir_type_id+"'";

        java.util.List<HashMap<String, java.lang.Object>> getIrType =
                    db.getList(irTypeQuery, DatabaseImplement.DBType.ORACLE);

        if(ir_type_id.equals("0")){

            IR_Accident struct = new IR_Accident();

            for (HashMap<?, ?> getTypeData : getIrType) {
                try{
                    struct.ACC_TYPE = Byte.parseByte(
                            String.valueOf(getTypeData.get("23")));
                    struct.ACC_TYPE_OTH = getTypeData.get("24") == null ? "" : 
                            String.valueOf(getTypeData.get("24"));
                    struct.DAMAGE = getTypeData.get("30")== null ? "" : 
                            String.valueOf(getTypeData.get("30"));
                    struct.DANGER_TYPE = Byte.parseByte(String.valueOf(
                            getTypeData.get("31")));
                    struct.DANGER_TYPE_OTH = getTypeData.get("32") == null ? 
                            "" : String.valueOf(getTypeData.get("32"));
                    struct.FATAL_NO = Short.parseShort(String.valueOf(
                            getTypeData.get("26")));
                    struct.IR_ID = ir_id;
                    struct.irtow = getArrIrTow(getIrTow(ir_id));
                    struct.ROAD_STATE = Byte.parseByte(String.valueOf(
                            getTypeData.get("25")));
                    struct.SERIOUS_NO = Short.parseShort(String.valueOf(
                            getTypeData.get("27")));
                    struct.SLIGHT_NO = Short.parseShort(String.valueOf(
                            getTypeData.get("28")));
                    struct.START_TIME = start_time;
                    struct.TIME_OF_REMOVAL = (long) 0;
                }catch(NumberFormatException e){
                    log.error("NumberFormatException "+e.getStackTrace());
                }
            }

            IR_AccidentHelper.insert(anyPage, struct);

        }else if(ir_type_id.equals("1")){

            IR_RoadWork struct = new IR_RoadWork();

            for (HashMap<?, ?> getTypeData : getIrType) {
                struct.CONTRACT_COMPANY = String.valueOf(getTypeData.get("34"));
                struct.IR_ID = ir_id;
                struct.RD_WK_TYPE = Byte.parseByte(String.valueOf(
                        getTypeData.get("37")));
                struct.RD_WK_TYPE_DESC = getTypeData.get("38") == null ? "" : 
                        String.valueOf(getTypeData.get("38"));
                struct.SITE_SUPER_NAME = getTypeData.get("35") == null ? "" : 
                        String.valueOf(getTypeData.get("35"));
                struct.SITE_SUPER_NO = getTypeData.get("36") == null ? "" : 
                        String.valueOf(getTypeData.get("36"));
                struct.START_TIME = start_time;
                struct.WK_PERMIT_NO = getTypeData.get("33") == null ? "" : 
                        String.valueOf(getTypeData.get("33"));
                struct.irtow = getArrIrTow(getIrTow(ir_id));
            }

            IR_RoadWorkHelper.insert(anyPage, struct);

        }else if(ir_type_id.equals("3")){

            IR_VehicleBreakdown struct = new IR_VehicleBreakdown();

            for (HashMap<?, ?> getTypeData : getIrType) {
                struct.BREAKDOWN_TYPE = Byte.parseByte(String.valueOf(
                        getTypeData.get("43")));
                struct.BREAKDOWN_TYPE_OTH = getTypeData.get("44") == null ? "" : 
                        String.valueOf(getTypeData.get("44"));
                struct.DAMAGE = getTypeData.get("30") == null ? "" : 
                        String.valueOf(getTypeData.get("30"));
                struct.DANGER_TYPE = Byte.parseByte(String.valueOf(
                        getTypeData.get("31")));
                struct.DANGER_TYPE_OTH = getTypeData.get("32") == null ? "" : 
                        String.valueOf(getTypeData.get("32"));
                struct.IR_ID = ir_id;
                struct.irtow = getArrIrTow(getIrTow(ir_id));
                struct.START_TIME = start_time;
                struct.TIME_OF_REMOVAL = (long) 0;
            }

            IR_VehicleBreakdownHelper.insert(anyPage, struct);

        }else if(ir_type_id.equals("4")){

            IR_Weather struct = new IR_Weather();

            for (HashMap<?, ?> getTypeData : getIrType) {
                struct.IR_ID = ir_id;
                struct.OPINION = Byte.parseByte(String.valueOf(
                        getTypeData.get("50")));
                struct.START_TIME = start_time;
                struct.VISIBILITY = Byte.parseByte(String.valueOf(
                        getTypeData.get("51")));
                struct.WEATHER_DETAIL = Byte.parseByte(String.valueOf(
                        getTypeData.get("49")));
                struct.WEATHER_EVENT = Byte.parseByte(String.valueOf(
                        getTypeData.get("48")));
            }

            IR_WeatherHelper.insert(anyPage, struct);

        }else if(ir_type_id.equals("5")){

            IR_Obstacle struct = new IR_Obstacle();

            for (HashMap<?, ?> getTypeData : getIrType) {
                struct.IR_ID = ir_id;
                struct.OBSTACLE_TYPE = Byte.parseByte(String.valueOf(
                        getTypeData.get("45")));
                struct.OBSTACLE_TYPE_OTH = getTypeData.get("46") == null ? "" : 
                        String.valueOf(getTypeData.get("46"));
                struct.irtow = getArrIrTow(getIrTow(ir_id));
                struct.START_TIME = start_time;
                struct.TIME_OF_REMOVAL = (long) 0;
            }

            IR_ObstacleHelper.insert(anyPage, struct);

        }else if(ir_type_id.equals("7")){

            IR_RoadBlock struct = new IR_RoadBlock();

            for (HashMap<?, ?> getTypeData : getIrType) {
                struct.nouse = 1;
            }

            IR_RoadBlockHelper.insert(anyPage, struct);

        }else if(ir_type_id.equals("8")){

            IR_SlowTraffic struct = new IR_SlowTraffic();

            for (HashMap<?, ?> getTypeData : getIrType) {
                struct.START_TIME = start_time;
                struct.IR_ID = ir_id;
                struct.TRAFFIC_STATE = Byte.parseByte(
                        String.valueOf(getTypeData.get("47")));
                struct.CUMU_CONGT = 0;
            }

            IR_SlowTrafficHelper.insert(anyPage, struct);

        }else if(ir_type_id.equals("9")){

            IR_Miscellaneous struct = new IR_Miscellaneous();

            for (HashMap<?, ?> getTypeData : getIrType) {
                struct.IR_ID = ir_id;
                struct.irtow = getArrIrTow(getIrTow(ir_id));
                struct.SITUATION_TYPE = Byte.parseByte(
                        String.valueOf(getTypeData.get("63")));
            }

            IR_MiscellaneousHelper.insert(anyPage, struct);

        }else if(ir_type_id.equals("11")){

            IR_Diversion struct = new IR_Diversion();

            for (HashMap<?, ?> getTypeData : getIrType) {
                struct.nouse = 1;
            }

            IR_DiversionHelper.insert(anyPage, struct);

        }else if(ir_type_id.equals("14")){

            IR_UnattendedVehicle struct = new IR_UnattendedVehicle();

            for (HashMap<?, ?> getTypeData : getIrType) {
                struct.CL_BY_TP = Byte.parseByte(
                        String.valueOf(getTypeData.get("40")));
                struct.CL_TP_OFFICER = getTypeData.get("41") == null ? "" : 
                        String.valueOf(getTypeData.get("41"));
                struct.DAMAGE = getTypeData.get("30")== null ? "" : 
                        String.valueOf(getTypeData.get("30"));
                struct.DANGER_TYPE = Byte.parseByte(String.valueOf(
                        getTypeData.get("31")));
                struct.DANGER_TYPE_OTH = getTypeData.get("32") == null ? "" : 
                        String.valueOf(getTypeData.get("32"));
                struct.OTH = getTypeData.get("16") == null ? "" : 
                        String.valueOf(getTypeData.get("16"));
                struct.VALUABLE = getTypeData.get("39") == null ? "" : 
                        String.valueOf(getTypeData.get("39"));
                struct.IR_ID = ir_id;
                struct.irtow = getArrIrTow(getIrTow(ir_id));
                struct.START_TIME = start_time;
                struct.TIME_OF_REMOVAL = (long) 0;
            }

            IR_UnattendedVehicleHelper.insert(anyPage, struct);

        }

        return anyPage;

    }

    public IR_Tow getIrTow(int ir_id){
            IR_Tow struct = new IR_Tow();
            struct.ARRI_DATE = 0;
            struct.CAR_PARK_NO = "";
            struct.DEPART_DATE = 0;
            struct.IR_ID = ir_id;
            struct.OFFICER_NAME = "";
            struct.TC_REPORT_NO = "";
            struct.TOWED_VEH_CAT = 1;
            struct.TOWED_VEH_NO = "test";
            struct.TOWING_COMPANY = "test";
            struct.TOWING_TYPE = 0;
            struct.TOWING_VEH_CAT = 1;
            struct.TOWING_VEH_NO = "test";
            return struct;
    }



    public IR_Partner[] getArrIrPartner(IR_Partner arg0){
            java.util.List<IR_Partner> arrayData = new LinkedList<IR_Partner>();
            arrayData.add(arg0);

            IR_Partner[] struct =
            ((IR_Partner[])arrayData.toArray(
                            (new IR_Partner[0])));
            return struct;
    }

    public IR_Partner getIrPartner(int ir_id){
            IR_Partner struct = new IR_Partner();
            struct.ARRI_DATE = (long) 0;
            struct.DEPART_DATE = (long) 0;
            struct.IR_ID = ir_id;
            struct.NOTIFY_DATE = (long) 0;
            struct.OFFICER_NAME = "Test";
            struct.TYPE = 1;
            struct.VEH_NUM = "1234";
            return struct;
    }

    public IR_Tow[] getArrIrTow(IR_Tow arg0){
            java.util.List<IR_Tow> arrayData = new LinkedList<IR_Tow>();
            arrayData.add(arg0);

            IR_Tow[] struct =((IR_Tow[])arrayData.toArray((new IR_Tow[0])));
            return struct;
    }

}