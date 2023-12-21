
package system.events;

import ITransportKPE.InvalidSessionIdException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.LinkedList;
import java.util.List;
import org.apache.log4j.Logger;
import org.omg.CORBA.portable.IDLEntity;
import system.database.dbInstance;
import system.database.getKPEDBInfo;
import system.properties.App_Properties;
import system.properties.Global_Vars;
import system.ui.App_Main_Frame;


public class KPEClientAPI {
        
    /* Log Constant for System Application */
    public final static Logger writeLog = Logger.getLogger("SystemApplicationLog");

    
    public static void isError(Exception ex, String errMsg)
    {
      ex.printStackTrace();
      writeLog.error(errMsg + " " + ex.getMessage());
    }


    public static void InitClientORB(){
        Global_Vars.OBJ_KPE_MCE_INTERFACE = null;
    }

    public static void InitClientSession(){
        Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID = 0;
    }
    
    /**
     * Login Authentication Module to ITPMS Interfaces
     */
    public static boolean AuthenticateKPE_MCE() throws Exception {
        try
        {
          long time = Calendar.getInstance().getTimeInMillis();

          Console.writeLogInfo("KPE/MCE CLNT: PROC => (login) PARAM: ("+ (App_Properties.getDBValue("ITPTUserID".toUpperCase(),
                  App_Properties.getProjectIndex("KPE_MCE")).trim())+","+(App_Properties.getDBValue("ITPTPassword".toUpperCase(),
                  App_Properties.getProjectIndex("KPE_MCE")).trim())+")");
          
          Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID = Global_Vars.OBJ_KPE_MCE_INTERFACE.login(
                  (App_Properties.getDBValue("ITPTUserID".toUpperCase(),
                  App_Properties.getProjectIndex("KPE_MCE")).trim()),
                  (App_Properties.getDBValue("ITPTPassword".toUpperCase(),
                  App_Properties.getProjectIndex("KPE_MCE")).trim()));

          Console.writeLogInfo("KPE/MCE CLNT: SND => (login) SUCCESS! Session ID = "+Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID);

          return true;
          
        } catch (Exception ex) {
          isError(ex, "KPE/MCE CLNT: SND => (login) FAIL!");
          return false;
        }
    }

    public static void ackRecommendedAction(boolean arg0) throws InvalidSessionIdException {
        try{
            short getStatus = 0;
                
            Console.writeLogInfo("KPE/MCE CLNT: PROC => (ackRecommendedAction) PARAM: ("+arg0+")");
            
            Global_Vars.KPE_MCE_INCIDENT_ID = Global_Vars.KPE_MCE_ITPT_INCIDENT_ID + 10;

            getStatus = Global_Vars.OBJ_KPE_MCE_INTERFACE.ackRecommendedAction(
                    Integer.parseInt(String.valueOf(Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID)),
                    Integer.parseInt(Global_Vars.getIncidentRecordID), 
                    Integer.parseInt(Global_Vars.getIncidentRecordIPID), arg0);
                        
            Console.writeLogInfo("KPE/MCE CLNT: SND => (ackRecommendedAction) SUCCESS!");
            
        }catch(Exception ex){
            isError(ex, "KPE/MCE CLNT: SND => (ackRecommendedAction) FAIL!");
        }
    }


    public short sendRecommendedAction(int i, int i1, int i2, String string) throws InvalidSessionIdException {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public static void sendPastTrafficData() throws InvalidSessionIdException, SQLException {
                
        short getStatus = 0;
        
        GregorianCalendar getCal = new GregorianCalendar();
        getCal.setTime(new java.util.Date());
        getCal.add(Calendar.DATE, -1);

        Console.writeLogInfo("KPE/MCE CLNT: PROC => (sendPastTrafficData) PARAM:("+getCal.getTime()+")");
        
        try{
            List<IDLEntity> getListData = new LinkedList<IDLEntity>();

            dbInstance.objInitOracleConn_.setAutoCommit(false);

            Statement stmt = dbInstance.objInitOracleConn_.createStatement();
            ResultSet result = 
            stmt.executeQuery("SELECT * FROM KPE_MCE_TRAFFIC_DATA");

            while (result.next()){
                  ITransportKPE.TrafficData struct = new ITransportKPE.TrafficData();
                  struct.averageSpeed = Short.parseShort(result.getString(1));
                  struct.averageOccupancy = Short.parseShort(result.getString(2));
                  struct.averageHeadway = Short.parseShort(result.getString(3));
                  struct.totalVolume = Short.parseShort(result.getString(4));
                  struct.class1Volume = Short.parseShort(result.getString(5));
                  struct.class2Volume = Short.parseShort(result.getString(6));
                  struct.class3Volume = Short.parseShort(result.getString(7));
                  struct.class4Volume = Short.parseShort(result.getString(8));
                  struct.class5Volume = Short.parseShort(result.getString(9));
                  struct.equipmentID = result.getString(10);
                  getListData.add(struct);
            }

            stmt.close();

            ITransportKPE.TrafficData[] arrayTrafficData = 
                    ((ITransportKPE.TrafficData[])getListData.toArray(
                                    (new ITransportKPE.TrafficData[0])));

            Global_Vars.OBJ_KPE_MCE_INTERFACE.sendPastTrafficData(Integer.parseInt(String.valueOf(Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID)),
                    getCal.getTimeInMillis(), arrayTrafficData);
            
            Console.writeLogInfo("KPE/MCE CLNT: SND => (sendPastTrafficData) SUCCESS!");
            
        }catch(Exception ex){
            isError(ex, "KPE/MCE CLNT: SND => (sendPastTrafficData) FAIL!");
        }
    }

    public static void sendAllCameraStatus() throws InvalidSessionIdException {
  
        short getStatus = 0;
        
        Console.writeLogInfo("KPE/MCE CLNT: PROC => (sendAllCameraStatus)");
        
        try{
            for(String getEquip:getKPEDBInfo.getCameraEquipment()){
                getStatus = Global_Vars.OBJ_KPE_MCE_INTERFACE.sendCameraStatus(
                        Integer.parseInt(String.valueOf(Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID)), 
                        getEquip, false);
           }
            
            Console.writeLogInfo("KPE/MCE CLNT: SND => (sendAllCameraStatus) SUCCESS!");          
            
        }catch(Exception ex){
            isError(ex, "KPE/MCE CLNT: SND => (sendAllCameraStatus) FAIL!");
        }
        
    }
    
    public static void sendCameraStatus(String arg0, String arg1) throws InvalidSessionIdException {
        
        short getStatus = 0;
        
        Console.writeLogInfo("KPE/MCE CLNT: PROC => (sendCameraStatus) PARAM: ("+arg0+","+arg1+")");
        
        try{
            getStatus = Global_Vars.OBJ_KPE_MCE_INTERFACE.sendCameraStatus(
                    Integer.parseInt(String.valueOf(Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID)), 
                    arg0, Boolean.parseBoolean(arg1));
            
            Console.writeLogInfo("KPE/MCE CLNT: SND => (sendCameraStatus) SUCCESS!"); 

        }catch(Exception ex){
            isError(ex, "KPE/MCE CLNT: SND => (sendCameraStatus) FAIL!");
        }
        
    }


    public static void sendAllBarriersStatus() throws InvalidSessionIdException {
  
        short getStatus = 0;
        
        Console.writeLogInfo("KPE/MCE CLNT: PROC => (sendAllBarriersStatus)");
        
        try{
            for(String getEquip:getKPEDBInfo.getBarrierEquipment()){
                getStatus = Global_Vars.OBJ_KPE_MCE_INTERFACE.sendBarriersStatus(
                        Integer.parseInt(String.valueOf(Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID)), 
                        getEquip, 2);
                
            }
            
            Console.writeLogInfo("KPE/MCE CLNT: SND => (sendAllBarriersStatus) SUCCESS!");

        }catch(Exception ex){
            isError(ex, "KPE/MCE CLNT: SND => (sendAllBarriersStatus) FAIL!");
        }
        
    }
    
    public static void sendBarriersStatus(String arg0, String arg1) throws InvalidSessionIdException {
  
        short getStatus = 0;
        
        Console.writeLogInfo("KPE/MCE CLNT: PROC => (sendBarriersStatus) PARAM: ("+arg0+","+arg1+")");
        
        try{
            getStatus = Global_Vars.OBJ_KPE_MCE_INTERFACE.sendBarriersStatus(
                    Integer.parseInt(String.valueOf(Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID)), 
                    arg0, Integer.parseInt(arg1));
            
            Console.writeLogInfo("KPE/MCE CLNT: SND => (sendBarriersStatus) SUCCESS!"); 

        }catch(Exception ex){
            isError(ex, "KPE/MCE CLNT: SND => (sendBarriersStatus) FAIL!");
        }
        
    }

    public static void sendAllSignBoardStatus() throws InvalidSessionIdException {
  
        short getStatus = 0;
        
        Console.writeLogInfo("KPE/MCE CLNT: PROC => (sendAllSignBoardStatus)");
        
        try{
            for(String getEquip:getKPEDBInfo.getSignBoardEquipment()){
                getStatus = Global_Vars.OBJ_KPE_MCE_INTERFACE.sendSignBoardStatus(
                        Integer.parseInt(String.valueOf(Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID)), 
                        getEquip, false);
            }
            
            Console.writeLogInfo("KPE/MCE CLNT: SND => (sendAllSignBoardStatus) SUCCESS!"); 
            
        }catch(Exception ex){
            isError(ex, "KPE/MCE CLNT: SND => (sendAllSignBoardStatus) FAIL!");
            throw new UnsupportedOperationException("Not supported yet.");
        }
    }
        
    
    public static void sendSignBoardStatus(String arg0, String arg1) throws InvalidSessionIdException {

        short getStatus = 0;
        
        Console.writeLogInfo("KPE/MCE CLNT: PROC => (sendSignBoardStatus) PARAM: ("+arg0+","+arg1+")");
        
        try{
                getStatus = Global_Vars.OBJ_KPE_MCE_INTERFACE.sendSignBoardStatus(
                        Integer.parseInt(String.valueOf(Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID)), 
                        arg0, Boolean.parseBoolean(arg1));
                
                Console.writeLogInfo("KPE/MCE CLNT: SND => (sendSignBoardStatus) SUCCESS!"); 

        }catch(Exception ex){
            isError(ex, "KPE/MCE CLNT: SND => (sendSignBoardStatus) FAIL!");
        }
    }

    public static void sendAllSignBoardDisplay() throws InvalidSessionIdException {
  
        short getStatus = 0;
        
        Console.writeLogInfo("KPE/MCE CLNT: PROC => (sendAllSignBoardDisplay)");
        
        try{
            for(String getEquip:getKPEDBInfo.getAllEquipmentsDisp()){
                if(getEquip.contains("VMS") || getEquip.contains("TID")){
                    getStatus = Global_Vars.OBJ_KPE_MCE_INTERFACE.sendSignBoardDisplay(
                        Integer.parseInt(String.valueOf(Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID)), 
                        getEquip, "","OFFLINE");
                }else{
                    getStatus = Global_Vars.OBJ_KPE_MCE_INTERFACE.sendSignBoardDisplay(
                        Integer.parseInt(String.valueOf(Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID)), 
                        getEquip, "1","");
                }
                
                
            }
                
            Console.writeLogInfo("KPE/MCE CLNT: SND => (sendAllSignBoardDisplay) SUCCESS!"); 
            
        }catch(Exception ex){
            isError(ex, "KPE/MCE CLNT: SND => (sendAllSignBoardDisplay) FAIL!");
        }
    }
    
    public static void sendSignBoardDisplay(String arg0, String arg1, String arg2) throws InvalidSessionIdException {

        short getStatus = 0;
        
        Console.writeLogInfo("KPE/MCE CLNT: PROC => (sendSignBoardDisplay) PARAM: ("+arg0+","+arg1+","+arg2+")");
        
        try{
            getStatus = Global_Vars.OBJ_KPE_MCE_INTERFACE.sendSignBoardDisplay(
                    Integer.parseInt(String.valueOf(Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID)), 
                    arg0,arg1, arg2);
            
            Console.writeLogInfo("KPE/MCE CLNT: SND => (sendSignBoardDisplay) SUCCESS!"); 

        }catch(Exception ex){
            isError(ex, "KPE/MCE CLNT: SND => (sendSignBoardDisplay) FAIL!");
        }
    }


    public static void sendTravelTimeData() throws InvalidSessionIdException {

        short getStatus = 0;
        
        GregorianCalendar getCal = new GregorianCalendar();
        getCal.setTime(new java.util.Date());
        getCal.add(Calendar.DATE, 0);

        Console.writeLogInfo("KPE/MCE CLNT: PROC => (sendTravelTimeData) PARAM:("+getCal.getTime()+")");
        
        try{
            List<IDLEntity> getListData = new LinkedList<IDLEntity>();

            dbInstance.objInitOracleConn_.setAutoCommit(false);

            Statement stmt = dbInstance.objInitOracleConn_.createStatement();
            ResultSet result = 
            stmt.executeQuery("SELECT * FROM KPE_MCE_TRAVEL_TIME");

            while (result.next()){
                  ITransportKPE.TravelTimeData struct = new ITransportKPE.TravelTimeData();
                  struct.origin = result.getString(1);
                  struct.destination = result.getString(2);
                  struct.travelTime = Short.parseShort(result.getString(3));
                  getListData.add(struct);
            }

            stmt.close();

            ITransportKPE.TravelTimeData[] arrayTravelTime = 
                    ((ITransportKPE.TravelTimeData[])getListData.toArray(
                                    (new ITransportKPE.TravelTimeData[0])));

            getStatus = Global_Vars.OBJ_KPE_MCE_INTERFACE.sendTravelTimeData(Integer.parseInt(String.valueOf(Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID)),
                    getCal.getTimeInMillis(), arrayTravelTime);
            
            Console.writeLogInfo("KPE/MCE CLNT: SND => (sendTravelTimeData) SUCCESS!");
            
        }catch(Exception ex){
            isError(ex, "KPE/MCE CLNT: SND => (sendTravelTimeData) FAIL!");
        }
    }


    public static void sendTrafficData() throws InvalidSessionIdException {

        short getStatus = 0;
        
        GregorianCalendar getCal = new GregorianCalendar();
        getCal.setTime(new java.util.Date());
        getCal.add(Calendar.DATE, 0);

        Console.writeLogInfo("KPE/MCE CLNT: PROC => (sendTrafficData) PARAM:("+getCal.getTime()+")");
        
        try{
            List<IDLEntity> getListData = new LinkedList<IDLEntity>();

            dbInstance.objInitOracleConn_.setAutoCommit(false);

            Statement stmt = dbInstance.objInitOracleConn_.createStatement();
            ResultSet result = 
            stmt.executeQuery("SELECT * FROM KPE_MCE_TRAFFIC_DATA");

            while (result.next()){
                  ITransportKPE.TrafficData struct = new ITransportKPE.TrafficData();
                  struct.averageSpeed = Short.parseShort(result.getString(1));
                  struct.averageOccupancy = Short.parseShort(result.getString(2));
                  struct.averageHeadway = Short.parseShort(result.getString(3));
                  struct.totalVolume = Short.parseShort(result.getString(4));
                  struct.class1Volume = Short.parseShort(result.getString(5));
                  struct.class2Volume = Short.parseShort(result.getString(6));
                  struct.class3Volume = Short.parseShort(result.getString(7));
                  struct.class4Volume = Short.parseShort(result.getString(8));
                  struct.class5Volume = Short.parseShort(result.getString(9));
                  struct.equipmentID = result.getString(10);
                  getListData.add(struct);
            }

            stmt.close();

            ITransportKPE.TrafficData[] arrayTrafficData = 
                    ((ITransportKPE.TrafficData[])getListData.toArray(
                                    (new ITransportKPE.TrafficData[0])));

            getStatus = Global_Vars.OBJ_KPE_MCE_INTERFACE.sendTrafficData(Integer.parseInt(String.valueOf(Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID)),
                    getCal.getTimeInMillis(), arrayTrafficData);
            
            Console.writeLogInfo("KPE/MCE CLNT: SND => (sendTrafficData) SUCCESS!");
            
        }catch(Exception ex){
            isError(ex, "KPE/MCE CLNT: SND => (sendTrafficData) FAIL!");
        }
    }

    public static void sendAllIncidentData() throws InvalidSessionIdException{
        String[] allIncidentTypes = {"0","1","3","4","5","7","8","9","11","14","15","16","17","18"};
        
        for(String eachRec:allIncidentTypes){
            String getFloatNum = String.valueOf((float)(Math.random()*5+1));
            sendIncidentData(eachRec, getFloatNum.substring(0,4), getFloatNum.substring(0,4),
                    false, "NULL","4","1",false,"","29999999911", false, "0.0", false, "MCE");
        }
    }
    
    /**
     * @title Sending of the Incident Information to i-transport
     * @param arg0 - Incident Type
     * @param arg1 - Up Point
     * @param arg2 - Down Point
     * @param arg3 - Check is if KPE check box is enabled
     * @param arg4 - Location Type Details
     * @param arg5 - Incident State
     * @param arg6 - Incident Direction
     * @param arg7 - Check is if Incident ID check box is enabled
     * @param arg8 - Utilizing the Incident ID 
     * @param arg9 - Lane
     * @param arg10 - With Congestion
     * @param arg11 - Congestion End Point
     * @param arg12 - Is End Time
     * @param arg13 - Congestion End Location
     * @throws InvalidSessionIdException 
     */
    public static void sendIncidentData(String arg0, String arg1, String arg2, boolean arg3, 
            String arg4, String arg5, String arg6, boolean arg7, String arg8,
            String arg9, boolean arg10, String arg11, boolean arg12, String arg13) 
            throws InvalidSessionIdException {

        try{
                       
            String[] getIncidentType = arg0.split(" - ");
            String[] getState = arg5.split(" - ");
            String getLocDetail = "", getLocDir = "", getLocCode = "", 
                                    setIRQuery = "", setRoadName = "MCE";
            
            if(arg3 == true){
                setRoadName = "KPE";
            }

            if (!arg4.contains("NULL")){
                String[] getData = arg4.split(" - ");
                getLocCode = getData[1];
                getLocDetail = getData[0];
                getLocDir = getData[2];
            }
                        
            String defaultQuery = "SELECT A.*, c.arrivaldatetime, c.departDateTime, c.notifyDateTime, "
                                + "c.officerName, c.partnerType, c.vehicleNo,"+
                                "b.arrivalDateTime, b.carParkNo, b.departDateTime, "
                                + "b.notifyDateTime, b.officerName, b.reportNo, b.towedVehicleCat, "+
                                "b.towedVehicleNo, b.towingCompany, b.towingType, "
                                + "b.towingVehicleCat, b.towingVehicleNo, IR_ID_SEQ.NEXTVAL, "
                                + "to_char(sysdate,'dd/MM/yyyy HH24:mi:ss')"+
                                " FROM KPE_MCE_IR_DATA A, KPE_MCE_TOW_DATA B, "
                                + "KPE_MCE_PARTNER_DATA C"+
                                " WHERE a.incidentid = b.incidentid(+)"+
                                " AND a.incidentid = c.incidentid(+)";
            
            if (getIncidentType[0].contains("18")){
                setIRQuery =  " AND a.roadname = '"+setRoadName+"'";
            }else{
                setIRQuery = " AND a.incidentType = '"+getIncidentType[0]+"'"
                                     + " AND a.roadname = 'MCE'";
            }
               
            defaultQuery = defaultQuery + setIRQuery;
                    
            dbInstance.objInitOracleConn_.setAutoCommit(false);

            Statement stmt = dbInstance.objInitOracleConn_.createStatement();
            ResultSet result = stmt.executeQuery(defaultQuery);

            while (result.next()){
    
                if (arg7 == false){
                    App_Main_Frame.simulatorUI.setIncidentText(result.getString(83));
                }
                
                try{
                   ITransportKPE.IncidentData struct = new ITransportKPE.IncidentData();
                   struct.incidentID = arg7 == true ? Integer.parseInt(arg8.trim()) : Integer.parseInt(result.getString(83));
                   struct.incidentType = Byte.parseByte(result.getString(2));
                   struct.startDateTime = converStrToLong(result.getString(84));
                   //struct.endDateTime = getState[0].trim().contains("4") ? converStrToLong(result.getString(84)) : converStrToLong(result.getString(4));
                   struct.endDateTime = getState[0].trim().contains("4") ? converStrToLong(result.getString(84)) : 0;
                   struct.congStatus = arg10;
                   struct.roadName = setRoadName;
                   struct.direction = arg4.contains("NULL") ? Byte.parseByte(arg6.toString().trim()) : Byte.parseByte(getLocDir);
                   struct.upPoint = Float.parseFloat(arg1);
                   struct.dnPoint = Float.parseFloat(arg2);
                   struct.upNodeID = Integer.parseInt(result.getString(10));
                   struct.dnNodeID = Integer.parseInt(result.getString(11));
                   struct.laneBlockage = arg9;
                   struct.cameraID = result.getString(13)== null ? "" : result.getString(13);
                   struct.cause = Integer.parseInt(result.getString(14));
                   struct.source = Byte.parseByte(result.getString(15));
                   struct.sourceOther = result.getString(16)== null ? "" : result.getString(16);
                   struct.locationType = Byte.parseByte(result.getString(17));
                   struct.locationCode = arg4.contains("NULL") ? Byte.parseByte("0") : Byte.parseByte(getLocCode.trim());
                   struct.locationDetail = arg4.contains("NULL") ? "" : getLocDetail;
//                   struct.congStartDateTime = arg10 == true ? converStrToLong(result.getString(84)) : converStrToLong(result.getString(20));
//                   struct.congEndDateTime = arg12 == true ? converStrToLong(result.getString(84)) : converStrToLong(result.getString(21));
                   struct.congStartDateTime = arg10 == true ? converStrToLong(result.getString(84)) : 0;
                   struct.congEndDateTime = arg12 == true ? converStrToLong(result.getString(84)) : 0;
                   struct.congEndPointKm = arg10 == true ? Float.parseFloat(arg11) : Float.parseFloat(result.getString(22));
                   struct.accidentType = Byte.parseByte(result.getString(23));
                   struct.accidentTypeOther = result.getString(24)== null ? "" : result.getString(24);
                   struct.roadState = Byte.parseByte(result.getString(25));
                   struct.fatalNo = Short.parseShort(result.getString(26));
                   struct.seriousNo = Short.parseShort(result.getString(27));
                   struct.slightNo = Short.parseShort(result.getString(28));
//                   struct.timeOfRemoval = converStrToLong(result.getString(29));
                   struct.timeOfRemoval = 0;
                   struct.damage = result.getString(30)== null ? "" : result.getString(30);
                   struct.dangerType = Byte.parseByte(result.getString(31));
                   struct.dangerTypeOther = result.getString(32)==null ? "" : result.getString(32);
                   struct.workPermitNo = result.getString(33)== null ? "" : result.getString(33);
                   struct.contractCompany = result.getString(34)== null ? "" : result.getString(34);
                   struct.supervisorName = result.getString(35)== null ? "" : result.getString(35);
                   struct.supervisorContactNo = result.getString(36)== null ? "" : result.getString(36);
                   struct.roadWorkType = Byte.parseByte(result.getString(37));
                   struct.roadWorkTypeOther = result.getString(38)== null ? "" : result.getString(38);
                   struct.valuable = result.getString(39)== null ? "" : result.getString(39);
                   struct.clearByTP = Boolean.parseBoolean(result.getString(40));
                   struct.clearTPOfficer = result.getString(41)== null ? "" : result.getString(41);
                   struct.unattendedVehicleOther = result.getString(42)== null ? "" : result.getString(42);
                   struct.breakDownType = Byte.parseByte(result.getString(43));
                   struct.breakDownTypeOther = result.getString(44)== null ? "" : result.getString(44);
                   struct.obstacleType = Short.parseShort(result.getString(45));
                   struct.obstacleTypeOther = result.getString(46)== null ? "" : result.getString(46);
                   struct.trafficState = Byte.parseByte(result.getString(47));
                   struct.weatherEvent = Byte.parseByte(result.getString(48));
                   struct.weatherDetail = Byte.parseByte(result.getString(49));
                   struct.opinion = Byte.parseByte(result.getString(50));
                   struct.visibility = Byte.parseByte(result.getString(51));
                   struct.comments = result.getString(52)== null ? "TEST IN PROGRESS" : result.getString(52);
                   struct.upLinkID = Integer.parseInt(result.getString(53));
                   struct.dnLinkID = Integer.parseInt(result.getString(54));
                   struct.upNodeDesc = result.getString(55)== null ? "" : result.getString(55);
                   struct.dnNodeDesc = result.getString(56)== null ? "" : result.getString(56);
                   struct.distToUpNode = Integer.parseInt(result.getString(57));
                   struct.causeSource = Byte.parseByte(result.getString(58));
                   struct.status = Byte.parseByte(getState[0].trim());
                   struct.timeToShoulder = converStrToLong(result.getString(60));
                   struct.plantFailureType = Byte.parseByte(result.getString(61));
                   struct.miscSituationType = Byte.parseByte(result.getString(63));
                   struct.congEndLocation = arg13 == null ? "MCE" : arg13;
                                      
                   ITransportKPE.PartnerData[] getArrPartner = new ITransportKPE.PartnerData[1];
                   ITransportKPE.PartnerData getPartner = new ITransportKPE.PartnerData();
                   getPartner.arrivalDateTime = result.getString(65)== null ? converStrToLong("01/01/1970 00:00:00") : converStrToLong(result.getString(65));
                   getPartner.departDateTime = result.getString(66)== null ? converStrToLong("01/01/1970 00:00:00") : converStrToLong(result.getString(66));
                   getPartner.notifyDateTime  = result.getString(67)== null ? converStrToLong("01/01/1970 00:00:00") : converStrToLong(result.getString(67));
                   getPartner.officerName = result.getString(68)== null ? "Tester" : result.getString(68);
                   getPartner.partnerType = result.getString(69)== null ? Byte.parseByte("1") : Byte.parseByte(result.getString(69));
                   getPartner.vehicleNo = result.getString(70)== null ? "123" : result.getString(70);
                   getArrPartner[0] = getPartner;
                   
                   ITransportKPE.TowingData[] getArrTow = new ITransportKPE.TowingData[1];
                   ITransportKPE.TowingData getTow = new ITransportKPE.TowingData();
                   
                   getTow.arrivalDateTime = result.getString(71)== null ? converStrToLong("01/01/1970 00:00:00") : converStrToLong(result.getString(71));
                   getTow.carParkNo = result.getString(72)== null ? "456" : result.getString(72);
                   getTow.departDateTime = result.getString(73)== null ? converStrToLong("01/01/1970 00:00:00") : converStrToLong(result.getString(73));
                   getTow.notifyDateTime  = result.getString(74)== null ? converStrToLong("01/01/1970 00:00:00") : converStrToLong(result.getString(74));
                   getTow.officerName = result.getString(75)== null ? "Officer" : result.getString(75);
                   getTow.reportNo = result.getString(76)== null ? "5478" : result.getString(76);
                   getTow.towedVehicleCat = result.getString(77)== null ? Byte.parseByte("1") : Byte.parseByte(result.getString(77));
                   getTow.towedVehicleNo = result.getString(78)== null ? "789" : result.getString(78);
                   getTow.towingCompany = result.getString(79)== null ? "Test-Company" : result.getString(79);
                   getTow.towingType = result.getString(80)== null ? Byte.parseByte("1") : Byte.parseByte(result.getString(80));
                   getTow.towingVehicleCat = result.getString(81)== null ? Byte.parseByte("1") : Byte.parseByte(result.getString(81));
                   getTow.towingVehicleNo = result.getString(82)== null ? "11111" : result.getString(82);
                   getArrTow[0] = getTow;
                   
                   struct.partner = getArrPartner;
                   struct.towing = getArrTow;
                   
                   Console.writeLogInfo("KPE/MCE CLNT: SND => (sendIncidentData) SUCCESS! IR "+struct.incidentID);
                   
                   Global_Vars.OBJ_KPE_MCE_INTERFACE.sendIncidentData(Integer.parseInt(String.valueOf(Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID)), struct);                    
                   
                   String getSentIR = getKPEDBInfo.insertIR(struct, true);
                   
                   Console.writeLogInfo("KPE/MCE CLNT: PROC => SAVING IR "+struct.incidentID);
                   
                   dbInstance.InsertOracleData(getSentIR);
                   
                   Thread.sleep(10000);
                   
                   dbInstance.InsertOracleData("INSERT INTO DISSEM_IR(IR_ID,SYSID,ELS_ID1,UP_POINT, DN_POINT, DIR, LOC_DETAIL) SELECT IR_ID, ROAD_NAME, ELS_ID1, UP_POINT, DN_POINT, DIR, LOC_DETAIL FROM (SELECT IR_ID, ROAD_NAME, ELS_ID1, UP_POINT, DN_POINT, DIR, LOC_DETAIL FROM IR WHERE ELS_ID1 ='"+struct.incidentID+"')");
                   
                }catch(Exception ex){
                    ex.printStackTrace();
                }
                
            }

            stmt.close();
            
        }catch(Exception ex){
            isError(ex, "KPE/MCE CLNT: SND => (sendIncidentData) FAIL!");
        }
    }


    public static void initlogout() throws InvalidSessionIdException {
        try{
            Console.writeLogInfo("KPE/MCE CLNT: PROC => (logout) SESSION ID: ("+Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID+")");
            
            Global_Vars.OBJ_KPE_MCE_INTERFACE.logout(Integer.parseInt(String.valueOf(Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID)));
            Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID = 0;
            
            Console.writeLogInfo("KPE/MCE CLNT: SND => (logout) SUCCESS!");
        }catch(Exception ex){
            isError(ex, "KPE/MCE CLNT: SND => (logout) FAIL!");
        }
    }
    
    
    public static void sendAllSignBoardDisplayImage(){

        short getStatus = 0;
        
        try{
            Console.writeLogInfo("KPE/MCE CLNT: PROC => (sendAllSignBoardDisplayImage)");
            
            for(String getEquip:getKPEDBInfo.getAllEquipmentsDispImg()){
                if(getEquip.contains("MVMS")){
                    File newFile = new File("/usr/local/itransport/OIM/data/eaclient/MVMS_Multipage.bmp");
                    getStatus = Global_Vars.OBJ_KPE_MCE_INTERFACE.sendSignBoardDisplayImage(
                        Integer.parseInt(String.valueOf(Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID)), 
                        getEquip, getBytesFromFile(newFile));
                }else if(getEquip.contains("AVMM") || getEquip.contains("EVMM") || getEquip.contains("TIDM")){
                    File newFile = null;
                    if (getEquip.contains("AVMM")){
                        newFile = new File("/usr/local/itransport/OIM/data/eaclient/AVMM_Singlepage.bmp");
                    }else if (getEquip.contains("EVMM")){
                        newFile = new File("/usr/local/itransport/OIM/data/eaclient/EVMM_Singlepage.bmp");
                    }else if (getEquip.contains("TIDM")){
                        newFile = new File("/usr/local/itransport/OIM/data/eaclient/TIDM_Multipage.bmp");
                    }
                    
                    getStatus = Global_Vars.OBJ_KPE_MCE_INTERFACE.sendSignBoardDisplayImage(
                        Integer.parseInt(String.valueOf(Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID)), 
                        getEquip, getBytesFromFile(newFile));
                }
//                }else if(getEquip.contains("VSLM")){
//                    File newFile = new File("/usr/local/itransport/OIM/data/eaclient/EMASicons30x30/VMS/02 Recommended Speed 60kmh.bmp");
//                    getStatus = Global_Vars.OBJ_KPE_MCE_INTERFACE.sendSignBoardDisplayImage(
//                        Integer.parseInt(String.valueOf(Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID)), 
//                        getEquip, getBytesFromFile(newFile));
//                }
                
            }
            
            Console.writeLogInfo("KPE/MCE CLNT: SND => (sendAllSignBoardDisplayImage) SUCCESS!");    

        }catch(Exception ex){
            isError(ex, "KPE/MCE CLNT: SND => (sendAllSignBoardDisplayImage) FAIL!");
        }
    }
    
    public static void sendSignBoardDisplayImage(String arg0, File arg1){

        try{
            Console.writeLogInfo("KPE/MCE CLNT: PROC => (sendSignBoardDisplayImage) PARAM: ("+arg0+","+arg1.getName()+")");
            
            int getStatus = Global_Vars.OBJ_KPE_MCE_INTERFACE.sendSignBoardDisplayImage(
                    Integer.parseInt(String.valueOf(Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID)), 
                    arg0, getBytesFromFile(arg1));
            
            Console.writeLogInfo("KPE/MCE CLNT: SND => (sendSignBoardDisplayImage) SUCCESS!");

        }catch(Exception ex){
            isError(ex, "KPE/MCE CLNT: SND => (sendSignBoardDisplayImage) FAIL!");
        }
    }
    
    public static byte[] getBytesFromFile(File file)throws IOException {
        InputStream is = new FileInputStream(file);

        long length = file.length();

        byte[] bytes = new byte[(int)length];

        int offset = 0;

        int numRead = offset;
        
        Console.writeLogInfo("Reading File " + file.getPath());
        
        while ((offset < bytes.length) && 
          ((numRead = is.read(bytes, offset, bytes.length - offset)) >= 0)) {
          offset += numRead;
        }

        if (offset < bytes.length) {
          throw new IOException("Could not completely read file " + file.getName());
        }

        is.close();
        return bytes;
    }
    
    private static long converStrToLong(String arg0) throws ParseException{
        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        Calendar getCal = Calendar.getInstance();
        getCal.setTime(dateFormat.parse(arg0));
        return getCal.getTimeInMillis();
    }

        
}
