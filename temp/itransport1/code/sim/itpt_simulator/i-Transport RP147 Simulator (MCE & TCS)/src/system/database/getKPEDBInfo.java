/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package system.database;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import system.events.Console;
import system.properties.App_Properties;
import system.properties.Global_Vars;


public class getKPEDBInfo {

        //TODO:
        public static void updateDissemIrData(String arg0){           
            
            try{
                dbInstance.InsertOracleData("INSERT INTO DISSEM_IR(IR_ID,SYSID,ELS_ID1,UP_POINT, DN_POINT, DIR, LOC_DETAIL) SELECT IR_ID, '"+arg0+"', ELS_ID1, UP_POINT, DN_POINT, DIR, LOC_DETAIL FROM (SELECT IR_ID, ELS_ID1, UP_POINT, DN_POINT, DIR, LOC_DETAIL FROM IR WHERE ELS_ID1 IN (SELECT INCIDENTID FROM KPE_MCE_IR_DATA_SNT))WHERE IR_ID NOT IN (SELECT IR_ID FROM DISSEM_IR)");
                Console.writeLogInfo("KPE/MCE UPDATED DISSEM");
            }catch(Exception ex){
                ex.printStackTrace();
            }
            
        }
    
        public static String[] getAllItptIr(String arg0) throws SQLException{
            List<String> getListData = new LinkedList<String>();

            Statement stmt = null;
            
            try{
                
                dbInstance.objInitOracleConn_.setAutoCommit(false);

                stmt = dbInstance.objInitOracleConn_.createStatement();
                
                ResultSet result = stmt.executeQuery("SELECT IR_ID FROM DISSEM_IR WHERE SYSID LIKE '"+arg0+"' AND MSG IS NULL");

                while (result.next()){
                      getListData.add(result.getString(1));
                }

                stmt.close();

                String[] allEqt = ((String[])getListData.toArray((new String[0])));

                return allEqt;

            }catch(Exception ex){
                stmt.close();
                ex.printStackTrace();
                return null;
            }
        
        }

        //TODO:
        public static void updateIrData(String arg0, String arg1){

            try{
                dbInstance.InsertOracleData("UPDATE DISSEM_IR SET MSG='"+arg0+"' WHERE IR_ID='"+arg1+"'");
            }catch(Exception ex){
                ex.printStackTrace();
            }
            
        }
    
        public static String[] getAllEquipmentsDispImg(){
            List<String> getListData = new LinkedList<String>();
            
            try{
                dbInstance.objInitOracleConn_.setAutoCommit(false);

                Statement stmt = dbInstance.objInitOracleConn_.createStatement();
                ResultSet result = 
                stmt.executeQuery("SELECT DISTINCT EQUIPID FROM KPE_MCE_EQUIP_STATUS "
                        + "WHERE SUBSTR(EQUIPID,1,4) IN "
                        + "('AVMM','EVMM','TIDM','MVMS','VSLM') "
                        + "ORDER BY EQUIPID ASC");

                while (result.next()){
                      getListData.add(result.getString(1));
                }

                stmt.close();

                String[] allEqt = ((String[])getListData.toArray((new String[0])));
                
                return allEqt;
                
            }catch(Exception ex){
                throw new UnsupportedOperationException("Not supported yet.");
            }
        }
        
        public static String[] getAllEquipmentsDisp(){
            List<String> getListData = new LinkedList<String>();
            
            try{
                dbInstance.objInitOracleConn_.setAutoCommit(false);

                Statement stmt = dbInstance.objInitOracleConn_.createStatement();
                ResultSet result = 
                stmt.executeQuery("SELECT DISTINCT EQUIPID FROM KPE_MCE_EQUIP_STATUS "
                        + "WHERE SUBSTR(EQUIPID,1,4) IN "
                        + "('AVMS','EVMS','TID_','VMS_','VSL_') "
                        + "ORDER BY EQUIPID ASC");

                while (result.next()){
                      getListData.add(result.getString(1));
                }

                stmt.close();

                String[] allEqt = ((String[])getListData.toArray((new String[0])));
                
                return allEqt;
                
            }catch(Exception ex){
                throw new UnsupportedOperationException("Not supported yet.");
            }
        }
        
        public static String[] getBarrierEquipment(){
            List<String> getListData = new LinkedList<String>();
            
            try{
                dbInstance.objInitOracleConn_.setAutoCommit(false);

                Statement stmt = dbInstance.objInitOracleConn_.createStatement();
                ResultSet result = 
                stmt.executeQuery("SELECT DISTINCT EQUIPID FROM KPE_MCE_EQUIP_STATUS "
                        + "WHERE SUBSTR(EQUIPID,1,3) IN "
                        + "('BAR') ORDER BY EQUIPID ASC");

                while (result.next()){
                      getListData.add(result.getString(1));
                }

                stmt.close();

                String[] allEqt = ((String[])getListData.toArray((new String[0])));
                
                return allEqt;
                
            }catch(Exception ex){
                throw new UnsupportedOperationException("Not supported yet.");
            }
        }
        
        public static String[] getCameraEquipment(){
            List<String> getListData = new LinkedList<String>();
            
            try{
                dbInstance.objInitOracleConn_.setAutoCommit(false);

                Statement stmt = dbInstance.objInitOracleConn_.createStatement();
                ResultSet result = 
                stmt.executeQuery("SELECT DISTINCT EQUIPID FROM KPE_MCE_EQUIP_STATUS "
                        + "WHERE SUBSTR(EQUIPID,1,3) IN "
                        + "('MID','AID','CCT') ORDER BY EQUIPID ASC");

                while (result.next()){
                      getListData.add(result.getString(1));
                }

                stmt.close();

                String[] allEqt = ((String[])getListData.toArray((new String[0])));
                
                return allEqt;
                
            }catch(Exception ex){
                throw new UnsupportedOperationException("Not supported yet.");
            }
        }
        
        public static String[] getSignBoardEquipment(){
            List<String> getListData = new LinkedList<String>();
            
            try{
                dbInstance.objInitOracleConn_.setAutoCommit(false);

                Statement stmt = dbInstance.objInitOracleConn_.createStatement();
                ResultSet result = 
                stmt.executeQuery("SELECT DISTINCT EQUIPID FROM KPE_MCE_EQUIP_STATUS "
                        + "WHERE SUBSTR(EQUIPID,1,3) IN "
                        + "('LBS','TLE','AVM','EVM','TID','VMS','VSL','MVM','VSL','LUS','TFS','TCL')"
                        + " ORDER BY EQUIPID ASC");

                while (result.next()){
                      getListData.add(result.getString(1));
                }

                stmt.close();

                String[] allEqt = ((String[])getListData.toArray((new String[0])));
                
                return allEqt;
                
            }catch(Exception ex){
                throw new UnsupportedOperationException("Not supported yet.");
            }
        }
    
    	public static short updateLabels(ITransportKPE.LabelData[] labelData, short categoryID) throws SQLException{
                     
            try{
                String composeQuery = Global_Vars.MULTIPLE_START_INSERT;

                //Delete the information first for the category before updating.
                dbInstance.InsertOracleData("DELETE FROM KPE_MCE_LABEL_DATA WHERE LABELCATEGORY="+String.valueOf(categoryID));

                for(ITransportKPE.LabelData eachLabel:labelData){

                    composeQuery = composeQuery.concat("INTO KPE_MCE_LABEL_DATA(LABELTYPEID, LABELTYPE, DISPLAYSEQ, LABELCATEGORY) VALUES ('"
                        + String.valueOf(eachLabel.labelTypeID) + String.valueOf(eachLabel.labelType) 
                            + String.valueOf(eachLabel.displaySeq) + String.valueOf(categoryID) + ") ");

                }

                composeQuery = composeQuery.concat(Global_Vars.SELECT_FROM_DUAL);

                dbInstance.InsertOracleData(composeQuery);
                
                return 0;
            }catch(Exception ex){
                ex.printStackTrace();
                return 1;
            }
            
	}
    
        public static String insertIR(ITransportKPE.IncidentData irData, boolean isSnt){
            
            Long getDate = new java.util.Date().getTime();
            
            String strSnt = "KPE_MCE_IR_DATA_RCV";
            
            if(isSnt){
                strSnt = "KPE_MCE_IR_DATA_SNT";
            }
            
            String dbStatment = "INSERT INTO "+strSnt+" (TIME,INCIDENTID,INCIDENTTYPE," +
				"STARTDATETIME,ENDDATETIME,CONGSTATUS,ROADNAME,DIRECTION,UPPOINT,DNPOINT,UPNODEID," +
				"DNNODEID,LANEBLOCKAGE,CAMERAID,CAUSE,SOURCE,SOURCEOTHER,LOCATIONTYPE,LOCATIONCODE,LOCATIONDETAIL," +
				"CONGSTARTDATETIME,CONGENDDATETIME,CONGENDPOINTKM,ACCIDENTTYPE,ACCIDENTTYPEOTHER,ROADSTATE,FATALNO," +
				"SERIOUSNO,SLIGHTNO,TIMEOFREMOVAL,DAMAGE,DANGERTYPE,DANGERTYPEOTHER,WORKPERMITNO,CONTRACTCOMPANY," +
				"SUPERVISORNAME,SUPERVISORCONTACTNO,ROADWORKTYPE,ROADWORKTYPEOTHER,VALUABLE,CLEARBYTP,CLEARTPOFFICER," +
				"UNATTENDEDVEHICLEOTHER,BREAKDOWNTYPE,BREAKDOWNTYPEOTHER,OBSTACLETYPE,OBSTACLETYPEOTHER,TRAFFICSTATE," +
				"WEATHEREVENT,WEATHERDETAIL,OPINION,VISIBILITY,COMMENTS,UPLINKID,DNLINKID,UPNODEDESC,DNNODEDESC,DISTTOUPNODE,"+
                                "CAUSESOURCE,STATUS,TIMETOSHOULDER,PLANTFAILURETYPE,MISCSITUATIONTYPE,CONGENDLOCATION) VALUES ('"+ App_Properties.convertMilliseconds(getDate) +
				"','"+String.valueOf(irData.incidentID)+"','"+String.valueOf(irData.incidentType)+"','"+String.valueOf(irData.startDateTime)+
                                "','"+String.valueOf(irData.endDateTime)+"','"+String.valueOf(irData.congStatus)+"','"+String.valueOf(irData.roadName)+
                                "','"+String.valueOf(irData.direction)+"','"+String.valueOf(irData.upPoint)+"','"+String.valueOf(irData.dnPoint)+
                                "','"+String.valueOf(irData.upNodeID)+"','"+String.valueOf(irData.dnNodeID)+"','"+String.valueOf(irData.laneBlockage)+
                                "','"+String.valueOf(irData.cameraID)+"','"+String.valueOf(irData.cause)+"','"+String.valueOf(irData.source)+
                                "','"+String.valueOf(irData.sourceOther)+"','"+String.valueOf(irData.locationType)+"','"+String.valueOf(irData.locationCode)+
                                "','"+String.valueOf(irData.locationDetail)+"','"+String.valueOf(irData.congStartDateTime)+"','"+String.valueOf(irData.congEndDateTime)+
                                "','"+String.valueOf(irData.congEndPointKm)+"','"+String.valueOf(irData.accidentType)+"','"+String.valueOf(irData.accidentTypeOther)+
                                "','"+String.valueOf(irData.roadState)+"','"+String.valueOf(irData.fatalNo)+"','"+String.valueOf(irData.seriousNo)+
                                "','"+String.valueOf(irData.slightNo)+"','"+String.valueOf(irData.timeOfRemoval)+"','"+String.valueOf(irData.damage)+
                                "','"+String.valueOf(irData.dangerType)+"','"+String.valueOf(irData.dangerTypeOther)+"','"+String.valueOf(irData.workPermitNo)+
                                "','"+String.valueOf(irData.contractCompany)+"','"+String.valueOf(irData.supervisorName)+"','"+String.valueOf(irData.supervisorContactNo)+
                                "','"+String.valueOf(irData.roadWorkType)+"','"+String.valueOf(irData.roadWorkTypeOther)+"','"+String.valueOf(irData.valuable)+
                                "','"+String.valueOf(irData.clearByTP)+"','"+String.valueOf(irData.clearTPOfficer)+"','"+String.valueOf(irData.unattendedVehicleOther)+
                                "','"+String.valueOf(irData.breakDownType)+"','"+String.valueOf(irData.breakDownTypeOther)+"','"+String.valueOf(irData.obstacleType)+
                                "','"+String.valueOf(irData.obstacleTypeOther)+"','"+String.valueOf(irData.trafficState)+"','"+String.valueOf(irData.weatherEvent)+
                                "','"+String.valueOf(irData.weatherDetail)+"','"+String.valueOf(irData.opinion)+"','"+String.valueOf(irData.visibility)+
                                "','"+String.valueOf(irData.comments)+"','"+String.valueOf(irData.upLinkID)+"','"+String.valueOf(irData.dnLinkID)+
                                "','"+String.valueOf(irData.upNodeDesc)+"','"+String.valueOf(irData.dnNodeDesc)+"','"+String.valueOf(irData.distToUpNode)+
                                "','"+String.valueOf(irData.causeSource)+"','"+String.valueOf(irData.status)+"','"+String.valueOf(irData.timeToShoulder)+
                                "','"+String.valueOf(irData.plantFailureType)+"','"+String.valueOf(irData.miscSituationType)+"','"+String.valueOf(irData.congEndLocation)+"')";
            return dbStatment;
        }
        
        //TODO:
        public static short insertTrafficData(ITransportKPE.TrafficData[] allTrafficData){

            try{
                String composeQuery = Global_Vars.MULTIPLE_START_INSERT;

                dbInstance.InsertOracleData("DELETE FROM KPE_MCE_TRAFFIC_DATA_RCV");
                
                for(ITransportKPE.TrafficData trafficData:allTrafficData){
                            
                    composeQuery = composeQuery.concat("INTO KPE_MCE_TRAFFIC_DATA_RCV (AVERAGESPEED,AVERAGEOCCUPANCY,AVERAGEHEADWAY," +
				"TOTALVOLUME,CLASS1VOLUME,CLASS2VOLUME,CLASS3VOLUME,CLASS4VOLUME,CLASS5VOLUME,DATE_TIME) VALUES ('"
                                + trafficData.averageSpeed+
				"','"+trafficData.averageOccupancy+"','"+trafficData.averageHeadway+"','"+trafficData.totalVolume+
				"','"+trafficData.class1Volume+"','"+trafficData.class2Volume+"','"+trafficData.class3Volume+
                                "','"+trafficData.class4Volume+"','"+trafficData.class5Volume+"',to_char(sysdate,'dd-MON-rr hh:mi:ss'))");

                }

                composeQuery = composeQuery.concat(Global_Vars.SELECT_FROM_DUAL);

                dbInstance.InsertOracleData(composeQuery);
                
                return 0;
            }catch(Exception ex){
                ex.printStackTrace();
                return 1;
            }
            
        }
        
        public static short insertTravelTimeData(ITransportKPE.TravelTimeData[] allTrafficData){
            
            DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            Date getDate = new Date();
            
            try{
                String composeQuery = Global_Vars.MULTIPLE_START_INSERT;

                dbInstance.InsertOracleData("DELETE FROM KPE_MCE_TRAVEL_TIME_RCV");
                
                for(ITransportKPE.TravelTimeData trafficData:allTrafficData){
                    
                    composeQuery = composeQuery.concat("INTO KPE_MCE_TRAVEL_TIME_RCV (ORIGIN,DESTINATION,TRAVELTIME,DATE_RECEIVED) VALUES ('"
                                + trafficData.origin+
				"','"+trafficData.destination+"','"+trafficData.travelTime+"','"+dateFormat.format(getDate)+"')");

                }

                composeQuery = composeQuery.concat(Global_Vars.SELECT_FROM_DUAL);

                dbInstance.InsertOracleData(composeQuery);
                
                return 0;
            }catch(Exception ex){
                ex.printStackTrace();
                return 1;
            }
            
        }
        
        
        public static short insertSignBoardDisplayData(String equipID, String bitmapDisplay, String textDisplay){
            
            DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            Date getDate = new Date();
                      
            try{
                String composeQuery = "INSERT INTO KPE_MCE_SIGNBOARD_DISPLAY_RCV (EQUIPID,BITMAPDISPLAY,TEXTDISPLAY,DATE_RECEIVED) VALUES ('"
                                + equipID+"','"+bitmapDisplay+"','"+textDisplay+"','"+dateFormat.format(getDate)+"')";

                dbInstance.InsertOracleData(composeQuery);
                
                return 0;
            }catch(Exception ex){
                ex.printStackTrace();
                return 1;
            }
            
        }
      
        public static short insertSignBoardStatusData(String equipID, boolean equipStatus){
            
            DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            Date getDate = new Date();
                      
            try{
                String composeQuery = "INSERT INTO KPE_MCE_EQUIP_STATUS_RCV(EQUIPID,EQUIPSTATUS,DATE_RECEIVED) VALUES ('"+equipID+"','"+String.valueOf(equipStatus) +"','"+dateFormat.format(getDate)+"')";

                dbInstance.InsertOracleData(composeQuery);
                
                return 0;
            }catch(Exception ex){
                ex.printStackTrace();
                return 1;
            }
            
        }
        
        public static short insertCameraStatusData(String equipID, int equipStatus){
            
            DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            Date getDate = new Date();
                      
            try{
                String composeQuery = "INSERT INTO KPE_MCE_EQUIP_STATUS_RCV(EQUIPID,EQUIPSTATUS,DATE_RECEIVED) VALUES ('"+equipID+"','"+String.valueOf(equipStatus) +"','"+dateFormat.format(getDate)+"')";

                dbInstance.InsertOracleData(composeQuery);
                
                return 0;
            }catch(Exception ex){
                ex.printStackTrace();
                return 1;
            }
            
        }
        
        public static short insertBarrierStatusData(String equipID, int equipStatus){
            
            DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            Date getDate = new Date();
                      
            try{
                String composeQuery = "INSERT INTO KPE_MCE_EQUIP_STATUS_RCV(EQUIPID,EQUIPSTATUS,DATE_RECEIVED) VALUES ('"+equipID+"','"+String.valueOf(equipStatus) +"','"+dateFormat.format(getDate)+"')";

                dbInstance.InsertOracleData(composeQuery);
                
                return 0;
            }catch(Exception ex){
                ex.printStackTrace();
                return 1;
            }
            
        }
}
