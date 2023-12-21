/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011
 * 
 * PACKAGE:    	SYSTEM.DATABASE
 * CLASS:	GETEADBINFO
 * DESCRIPTION: Database Instances
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:	24 August 2012

 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization for the RP147 simulator.
 *
 ***************************************************************************/

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package system.database;

import itransportEA.*;
import java.sql.*;
import java.util.*;
import org.apache.log4j.Logger;
import org.omg.CORBA.Any;
import org.omg.CORBA.ORB;
import org.omg.CORBA.portable.IDLEntity;
import system.events.Console;
import system.properties.App_Properties;
import system.properties.Global_Vars;

/**
 *
 * @author harvy
 */
public class getEADBInfo {
    
    public final static Logger writeLog = Logger.getLogger("SystemApplicationLog");

    public static String insertIR(itransportEA.IncidentData irData){

        Long getDate = new java.util.Date().getTime();

        String dbStatment = "INSERT INTO EA_IR_DATA (TIME,INCIDENTID,EAINCIDENTID,INCIDENTTYPE," +
                            "STATE,STARTDATETIME,ENDDATETIME,CONGSTATUS,ROADNAME,DIRECTION,UPPOINT,DNPOINT,UPNODE," +
                            "DNNODE,LANEBLOCKAGE,CAMERAID,CAUSE,SOURCE,SOURCEOTHER,LOCATIONTYPE,LOCATIONCODE,LOCATIONDETAIL," +
                            "CONGSTARTDATETIME,CONGENDDATETIME,CONGENDPOINTKM,ACCIDENTTYPE,ACCIDENTTYPEOTHER,ROADSTATE,FATALNO," +
                            "SERIOUSNO,SLIGHTNO,TIMEOFREMOVAL,DAMAGE,DANGERTYPE,DANGERTYPEOTHER,WORKPE_MCERMITNO,CONTRACTCOMPANY," +
                            "SUPERVISORNAME,SUPERVISORCONTACTNO,ROADWORKTYPE,ROADWORKTYPEOTHER,VALUABLE,CLEARBYTP,CLEARTPOFFICER," +
                            "UNATTENDEDVEHICLEOTHER,BREAKDOWNTYPE,BREAKDOWNTYPEOTHER,OBSTACLETYPE,OBSTACLETYPEOTHER,TRAFFICSTATE," +
                            "WEATHEREVENT,WEATHERDETAIL,OPINION,VISIBILITY,COMMENTS) VALUES ('"+ App_Properties.convertMilliseconds(getDate) +
                            "','"+irData.incidentID+"','"+irData.eaIncidentID+
                            "','"+irData.incidentType+"','"+irData.state+"','"+irData.startDateTime+"','"+irData.endDateTime+
                            "','"+irData.congStatus+"','"+irData.roadName+"','"+irData.direction+"','"+irData.upPoint+"','"+irData.dnPoint+
                            "','"+irData.upNode+"','"+irData.dnNode+"','"+irData.laneBlockage+"','"+irData.cameraID+"','"+irData.cause+
                            "','"+irData.source+"','"+irData.sourceOther+"','"+irData.locationType+"','"+irData.locationCode+
                            "','"+irData.locationDetail+"','"+irData.congStartDateTime+"','"+irData.congEndDateTime+"','"+irData.congEndPointKm+
                            "','"+irData.accidentType+"','"+irData.accidentTypeOther+"','"+irData.roadState+"','"+irData.fatalNo+"','"+irData.seriousNo+
                            "','"+irData.slightNo+"','"+irData.timeOfRemoval+"','"+irData.damage+"','"+irData.dangerType+"','"+irData.dangerTypeOther+
                            "','"+irData.workPermitNo+"','"+irData.contractCompany+"','"+irData.supervisorName+"','"+irData.supervisorContactNo+
                            "','"+irData.roadWorkType+"','"+irData.roadWorkTypeOther+"','"+irData.valuable+"','"+irData.clearByTP+"','"+irData.clearTPOfficer+
                            "','"+irData.unattendedVehicleOther+"','"+irData.breakDownType+"','"+irData.breakDownTypeOther+"','"+irData.obstacleType+
                            "','"+irData.obstacleTypeOther+"','"+irData.trafficState+"','"+irData.weatherEvent+"','"+irData.weatherDetail+"','"+irData.opinion+
                            "','"+irData.visibility+"','"+irData.comments+"')";
        return dbStatment;
    }


    public static IncidentData[] queryAllIncidentData() throws SQLException{

        List<IDLEntity> getListData = new LinkedList<IDLEntity>();

        dbInstance.objInitOracleConn_.setAutoCommit(false);

        Statement stmt = dbInstance.objInitOracleConn_.createStatement();

        ResultSet result = 
        stmt.executeQuery("SELECT INCIDENTID,EAINCIDENTID,INCIDENTTYPE," +
                            "STATE,STARTDATETIME,ENDDATETIME,CONGSTATUS,ROADNAME,DIRECTION,UPPOINT,DNPOINT,UPNODE," +
                            "DNNODE,LANEBLOCKAGE,CAMERAID,CAUSE,SOURCE,SOURCEOTHER,LOCATIONTYPE,LOCATIONCODE,LOCATIONDETAIL," +
                            "CONGSTARTDATETIME,CONGENDDATETIME,CONGENDPOINTKM,ACCIDENTTYPE,ACCIDENTTYPEOTHER,ROADSTATE,FATALNO," +
                            "SERIOUSNO,SLIGHTNO,TIMEOFREMOVAL,DAMAGE,DANGERTYPE,DANGERTYPEOTHER,WORKPE_MCERMITNO,CONTRACTCOMPANY," +
                            "SUPERVISORNAME,SUPERVISORCONTACTNO,ROADWORKTYPE,ROADWORKTYPEOTHER,VALUABLE,CLEARBYTP,CLEARTPOFFICER," +
                            "UNATTENDEDVEHICLEOTHER,BREAKDOWNTYPE,BREAKDOWNTYPEOTHER,OBSTACLETYPE,OBSTACLETYPEOTHER,TRAFFICSTATE," +
                            "WEATHEREVENT,WEATHERDETAIL,OPINION,VISIBILITY,COMMENTS FROM EA_IR_DATA");

        while (result.next()){

              /* Construct the EA Message Page */
            itransportEA.IncidentData struct = new itransportEA.IncidentData();
            struct.incidentID = Integer.parseInt(result.getString(1));
            struct.eaIncidentID = Byte.parseByte(result.getString(2));
            struct.incidentType = Byte.parseByte(result.getString(3));
            struct.startDateTime = Long.parseLong(result.getString(4));
            struct.endDateTime = Long.parseLong(result.getString(5));
            struct.congStatus = Boolean.parseBoolean(result.getString(6));
            struct.roadName = result.getString(7);
            struct.direction = Byte.parseByte(result.getString(8));
            struct.upPoint = Float.parseFloat(result.getString(9));
            struct.dnPoint = Float.parseFloat(result.getString(10));
            struct.upNode = Integer.parseInt(result.getString(11));
            struct.dnNode = Integer.parseInt(result.getString(12));
            struct.laneBlockage = result.getString(13);
            struct.cameraID = result.getString(14);
            struct.cause = Integer.parseInt(result.getString(15));
            struct.source = Byte.parseByte(result.getString(16));
            struct.sourceOther = result.getString(17);
            struct.locationType = Byte.parseByte(result.getString(18));
            struct.locationCode = Byte.parseByte(result.getString(19));
            struct.locationDetail = result.getString(20);
            struct.congStartDateTime = Long.parseLong(result.getString(21));
            struct.congEndDateTime = Long.parseLong(result.getString(22));
            struct.congEndPointKm = Float.parseFloat(result.getString(23));
            struct.accidentType = Byte.parseByte(result.getString(24));
            struct.accidentTypeOther = result.getString(25);
            struct.roadState = Byte.parseByte(result.getString(26));
            struct.fatalNo = Short.parseShort(result.getString(27));
            struct.seriousNo = Short.parseShort(result.getString(28));
            struct.slightNo = Short.parseShort(result.getString(29));
            struct.timeOfRemoval = Long.parseLong(result.getString(30));
            struct.damage = result.getString(31);
            struct.dangerType = Byte.parseByte(result.getString(32));
            struct.dangerTypeOther = result.getString(33);
            struct.workPermitNo = result.getString(34);
            struct.contractCompany = result.getString(35);
            struct.supervisorName = result.getString(36);
            struct.supervisorContactNo = result.getString(37);
            struct.roadWorkType = Byte.parseByte(result.getString(38));
            struct.roadWorkTypeOther = result.getString(39);
            struct.valuable = result.getString(40);
            struct.clearByTP = Boolean.parseBoolean(result.getString(41));
            struct.clearTPOfficer = result.getString(42);
            struct.unattendedVehicleOther = result.getString(43);
            struct.breakDownType = Byte.parseByte(result.getString(44));
            struct.breakDownTypeOther = result.getString(45);
            struct.obstacleType = Short.parseShort(result.getString(46));
            struct.obstacleTypeOther = result.getString(47);
            struct.trafficState = Byte.parseByte(result.getString(48));
            struct.weatherEvent = Byte.parseByte(result.getString(49));
            struct.weatherDetail = Byte.parseByte(result.getString(50));
            struct.opinion = Byte.parseByte(result.getString(51));
            struct.visibility = Byte.parseByte(result.getString(52));
            struct.comments = result.getString(53);

            getListData.add(struct);
        }

        stmt.close();

        itransportEA.IncidentData[] arrayIncidentData = 
                ((itransportEA.IncidentData[])getListData.toArray(
                                (new itransportEA.IncidentData[0])));

        return arrayIncidentData;
    }


    public static String insertIRPartner(itransportEA.IncidentData irData, itransportEA.PartnerData irPartnerData){            

        Long getDate = new java.util.Date().getTime();

        String dbStatement = "INSERT INTO EA_PARTNER_DATA (TIME,INCIDENTID,NOTIFYDATETIME," +
                        "ARRIVALDATETIME,DEPARTDATETIME,OFFICERNAME,VEHICLENO,PARTNERDATA) VALUES ('"+ App_Properties.convertMilliseconds(getDate) +
                        "','"+irData.incidentID+"','"+irPartnerData.notifyDateTime+"','"+
                        irPartnerData.arrivalDateTime+"','"+irPartnerData.departDateTime+"','"+irPartnerData.officerName+"','"+
                        irPartnerData.vehicleNo+"','"+irPartnerData.partnerType+"')";	
        return dbStatement;  
    }

    public static String insertIRTowing(itransportEA.IncidentData irData, itransportEA.TowingData irTowingData){

        Long getDate = new java.util.Date().getTime();

        String dbStatement = "INSERT INTO EA_TOW_DATA (TIME,INCIDENTID,NOTIFYDATETIME,ARRIVALDATETIME,DEPARTDATETIME,OFFICERNAME," +
                        "TOWEDVEHICLENO,TOWEDVEHICLECAT,TOWINGVEHICLECAT,TOWINGCOMPANY,REPORTNO,CARPARKNO,TOWINGTYPE) VALUES ('"+ App_Properties.convertMilliseconds(getDate) +
                        "','"+irData.incidentID+"','"+
                        irTowingData.notifyDateTime+"','"+irTowingData.arrivalDateTime+"','"+irTowingData.departDateTime+"','"+
                        irTowingData.officerName+"','"+irTowingData.towedVehicleNo+"','"+irTowingData.towingVehicleNo+"','"+
                        irTowingData.towedVehicleCat+"','"+irTowingData.towingVehicleCat+"','"+irTowingData.towingCompany+"','"+
                        irTowingData.reportNo+"','"+irTowingData.carParkNo+"')";			
        return dbStatement;
    }


    public static String insertPredefinedPlan(itransportEA.PredefPlanData ppData, String externalID){

        String dbStatement = "INSERT INTO EA_PP_DATA (PPID, PPDESC, PPTYPE, EXTERNALID, INHIBITION, FIREMODE, DEACTIVATION) VALUES ('"
                + ppData.ppID +"','"+ ppData.ppDesc +"','"+ ppData.ppType +"','"+ externalID +"','"+ ppData.inhibition
                +"','"+ ppData.fireMode +"','"+ ppData.deactivation +"')";	

        return dbStatement;
    }

    public static String insertPredefCmdPlan(itransportEA.PredefPlanData ppData){

        String dbStatement = Global_Vars.MULTIPLE_START_INSERT;

        for(itransportEA.PPCmdData eachCmd:ppData.cmdList){
            dbStatement = dbStatement.concat("INTO EA_PP_CMD_DATA (PPID, CMDID, SYSID, EQUIPTYPE, EQUIPID, CMDCODE) VALUES ('"
                + ppData.ppID +"','"+ eachCmd.cmdID +"','"+ eachCmd.sysID +"','"+ eachCmd.ctrl.equipType +"','"+ eachCmd.ctrl.equipID
                +"','"+ eachCmd.ctrl.cmdCode +"')");
        }

        dbStatement = dbStatement.concat(Global_Vars.SELECT_FROM_DUAL);

        return dbStatement;
    }

    public static String insertPredefRemote(itransportEA.PredefPlanData ppData){

        String graphicContents = null, pageMode = null, pictoID = null, 
                templateID = null, linecolor = null, linetxt = null;

        String dbStatement = Global_Vars.MULTIPLE_START_INSERT;

        for(itransportEA.PPCmdData eachCmd:ppData.cmdList){

            if(eachCmd.ctrl.equipType.contains("RVMS")||eachCmd.ctrl.equipType.contains("CVMS")){

                itransportEA.EAMsgPageData getEAMsgPageData = itransportEA.EAMsgPageDataHelper.extract(eachCmd.ctrl.cmdvalue);

                for(itransportEA.EAPageData eachPage: getEAMsgPageData.eaPageDatSeq){

                    for(byte eachByte:eachPage.graphicContents){
                        graphicContents = graphicContents.concat(String.valueOf(eachByte)+"`");
                    }

                    graphicContents = graphicContents.substring(0, graphicContents.length()-1);
                    graphicContents = graphicContents.concat("~");

                    for(short eachByte:eachPage.pictoID){
                        pictoID = pictoID.concat(String.valueOf(eachByte)+"`");
                    }
                    pictoID = pictoID.substring(0, pictoID.length()-1);
                    pictoID = pictoID.concat("~");

                    for(itransportEA.LineTextData eachLine:eachPage.lineSeq){
                        linecolor = linecolor.concat(eachLine.colorMsg+"`");
                        linetxt = linetxt.concat(eachLine.textMsg+"`");
                    }

                    linetxt = linetxt.substring(0, linetxt.length()-1);
                    linecolor = linecolor.substring(0, linecolor.length()-1);

                    linetxt = linetxt.concat("~");
                    linecolor = linecolor.concat("~");

                    pageMode = pageMode.concat(String.valueOf(eachPage.pageMode));
                    pageMode = pageMode.concat("~");

                    templateID = templateID.concat(String.valueOf(eachPage.templateID));
                    templateID = templateID.concat("~");
                }

                graphicContents = graphicContents.substring(0, graphicContents.length()-1);
                pictoID = pictoID.substring(0, pictoID.length()-1);
                linetxt = linetxt.substring(0, linetxt.length()-1);
                linecolor = linecolor.substring(0, linecolor.length()-1);
                pageMode = pageMode.substring(0, pageMode.length()-1);
                templateID = templateID.substring(0, templateID.length()-1);

                dbStatement = dbStatement.concat("INTO EA_MSG_PAGE_DATA (DISPLAYMODE, TOGGLEMODE, PAGEMODE, TEMPLATEID, GRAPHICCONTENTS,"
                    + "PICTOID, COLORMSG, TEXTMSG, EQUIPID, VMSTYPE, PPID) VALUES ('"
                + getEAMsgPageData.displayMode +"','"+ getEAMsgPageData.toggleMode +"','"+ pageMode +"','"+ templateID +"','"+ graphicContents
                +"','"+ pictoID +"','"+ linecolor +"','"+ linetxt.replace("'", "''") +"','"+ eachCmd.ctrl.equipID +"','PP','"+ppData.ppID+"')");

            }else{

                itransportEA.PGSMsgPageData getPGSMsgPageData = itransportEA.PGSMsgPageDataHelper.extract(eachCmd.ctrl.cmdvalue);

                for(itransportEA.PGSPageData eachPage: getPGSMsgPageData.pgsPageSeq){

                    for(itransportEA.LineTextData eachLine:eachPage.lineSeq){
                        linecolor = linecolor.concat(eachLine.colorMsg+"`");
                        linetxt = linetxt.concat(eachLine.textMsg+"`");
                    }

                    linetxt = linetxt.substring(0, linetxt.length()-1);
                    linecolor = linecolor.substring(0, linecolor.length()-1);

                    linetxt = linetxt.concat("~");
                    linecolor = linecolor.concat("~");
                }

                linetxt = linetxt.substring(0, linetxt.length()-1);
                linecolor = linecolor.substring(0, linecolor.length()-1);

                dbStatement = dbStatement.concat("INTO EA_MSG_PAGE_DATA (DISPLAYMODE, TOGGLEMODE, MESSAGEMODE, SCHEDULE, SCROLLINGTIME,"
                    + "STARTDATETIME, ENDDATETIME, COLORMSG, TEXTMSG, EQUIPID, VMSTYPE, PPID) VALUES ('"
                + getPGSMsgPageData.displayMode +"','"+ getPGSMsgPageData.toggleTime +"','"+ getPGSMsgPageData.messageMode
                        +"','"+ getPGSMsgPageData.schedule +"','"+ getPGSMsgPageData.scrollingTime 
                        +"','"+ getPGSMsgPageData.startDateTime +"','"+ getPGSMsgPageData.endDateTime 
                        +"','"+ linecolor +"','"+ linetxt.replace("'", "''") +"','"+ eachCmd.ctrl.equipID +"','PP','"+ppData.ppID+"')");

            }
        }
        
        return dbStatement;
    }

    public static String insertEAMsgPage(itransportEA.VMSMsgData vmsData){

        String graphicContents = "", pageMode = "", pictoID = "", 
                templateID = "", linecolor = "", linetxt = "", dbStatement = "";

        try{
            dbInstance.InsertOracleData("DELETE FROM EA_MSG_PAGE_DATA WHERE EQUIPID LIKE '"+vmsData.equipID+"'");
        }catch(Exception ex){
            ex.printStackTrace();
        }
                    
        try{
            itransportEA.EAMsgPageData getEAMsgPageData = itransportEA.EAMsgPageDataHelper.extract(vmsData.page);

            for(itransportEA.EAPageData eachPage: getEAMsgPageData.eaPageDatSeq){

                if (eachPage.graphicContents.length > 0){
                    for(byte eachByte:eachPage.graphicContents){
                        graphicContents = graphicContents.concat(String.valueOf(eachByte)+"`");
                    }

                    graphicContents = graphicContents.substring(0, graphicContents.length()-1);
                    graphicContents = graphicContents.concat("~");
                }else{
                    graphicContents = "~";
                }

                if (eachPage.pictoID.length > 0){
                    for(short eachByte:eachPage.pictoID){
                        pictoID = pictoID.concat(String.valueOf(eachByte)+"`");
                    }
                    pictoID = pictoID.substring(0, pictoID.length()-1);
                    pictoID = pictoID.concat("~");
                }else{
                    pictoID = "~";
                }

                if(eachPage.lineSeq.length > 0){
                    for(itransportEA.LineTextData eachLine:eachPage.lineSeq){
                        linecolor = linecolor.concat(eachLine.colorMsg+"`");
                        linetxt = linetxt.concat(eachLine.textMsg+"`");
                    }

                    linetxt = linetxt.substring(0, linetxt.length()-1);
                    linecolor = linecolor.substring(0, linecolor.length()-1);
                    
                    linetxt = linetxt.concat("~");
                    linecolor = linecolor.concat("~");  
                }else{
                    linetxt = "~";
                    linecolor = "~";  
                }

                pageMode = pageMode.concat(String.valueOf(eachPage.pageMode));
                pageMode = pageMode.concat("~");

                templateID = templateID.concat(String.valueOf(eachPage.templateID));
                templateID = templateID.concat("~");
            }

            Console.writeLogInfo(graphicContents);
            Console.writeLogInfo(pictoID);
            Console.writeLogInfo(linetxt);
            Console.writeLogInfo(linecolor);
            Console.writeLogInfo(templateID);
            Console.writeLogInfo(pageMode);
            
            graphicContents = graphicContents.equals("~") ? graphicContents : graphicContents.substring(0, graphicContents.length()-1);
            pictoID = pictoID.equals("~") ? pictoID : pictoID.substring(0, pictoID.length()-1);
            linetxt = linetxt.equals("~") ?  linetxt : linetxt.substring(0, linetxt.length()-1);
            linecolor = linecolor.equals("~") ?   linecolor : linecolor.substring(0, linecolor.length()-1);
            pageMode = pageMode.equals("~") ? pageMode : pageMode.substring(0, pageMode.length()-1);
            templateID = templateID.equals("~") ? templateID : templateID.substring(0, templateID.length()-1);
                        
            dbStatement = dbStatement.concat("INSERT INTO EA_MSG_PAGE_DATA (DISPLAYMODE, TOGGLEMODE, PAGEMODE, TEMPLATEID, GRAPHICCONTENTS,"
                + "PICTOID, COLORMSG, TEXTMSG, EQUIPID, VMSTYPE, PPID) VALUES ('"
            + getEAMsgPageData.displayMode +"','"+ getEAMsgPageData.toggleMode +"','"+ pageMode +"','"+ templateID +"','"+ graphicContents
            +"','"+ pictoID +"','"+ linecolor +"','"+ linetxt.replace("'", "''") +"','"+ vmsData.equipID +"','VMS', NULL)");
        }catch(Exception ex){
            ex.printStackTrace();
        }

        return dbStatement;
    }
    
    public static String insertPGSMsgPage(itransportEA.VMSMsgData vmsData){

        String linecolor = "", linetxt = "", dbStatement = "";

        try{
            dbInstance.InsertOracleData("DELETE FROM EA_MSG_PAGE_DATA WHERE EQUIPID LIKE '"+vmsData.equipID+"'");
        }catch(Exception ex){
            ex.printStackTrace();
        }
        try{
            itransportEA.PGSMsgPageData getPGSMsgPageData = itransportEA.PGSMsgPageDataHelper.extract(vmsData.page);

            for(itransportEA.PGSPageData eachPage: getPGSMsgPageData.pgsPageSeq){

                if(eachPage.lineSeq.length > 0){
                    for(itransportEA.LineTextData eachLine:eachPage.lineSeq){
                        linecolor = linecolor.concat(eachLine.colorMsg+"`");
                        linetxt = linetxt.concat(eachLine.textMsg+"`");
                    }

                    linetxt = linetxt.substring(0, linetxt.length()-1);
                    linecolor = linecolor.substring(0, linecolor.length()-1);

                    linetxt = linetxt.concat("~");
                    linecolor = linecolor.concat("~");
                }else{
                    linetxt = "~";
                    linecolor = "~";  
                }

            }

            linetxt = linetxt.equals("~") ?  linetxt : linetxt.substring(0, linetxt.length()-1);
            linecolor = linecolor.equals("~") ?   linecolor : linecolor.substring(0, linecolor.length()-1);
                    
            dbStatement = dbStatement.concat("INSERT INTO EA_MSG_PAGE_DATA (DISPLAYMODE, TOGGLEMODE, MESSAGEMODE, SCHEDULE, SCROLLINGTIME,"
                + "STARTDATETIME, ENDDATETIME, COLORMSG, TEXTMSG, EQUIPID, VMSTYPE, PPID) VALUES ('"
            + getPGSMsgPageData.displayMode +"','"+ getPGSMsgPageData.toggleTime +"','"+ getPGSMsgPageData.messageMode
                    +"','"+ getPGSMsgPageData.schedule +"','"+ getPGSMsgPageData.scrollingTime 
                    +"','"+ getPGSMsgPageData.startDateTime +"','"+ getPGSMsgPageData.endDateTime 
                    +"','"+ linecolor +"','"+ linetxt.replace("'", "''") +"','"+ vmsData.equipID +"','VMS',NULL)");
        }catch(Exception ex){
            ex.printStackTrace();
        }

        return dbStatement;
    }

    public static String insertVMSMessage(itransportEA.VMSMsgData vmsData){

        String getMsgPageType = vmsData.equipID.contains("RVMS") || vmsData.equipID.contains("CVMS") ? "EA" : "PGS";

        try{
            dbInstance.InsertOracleData("DELETE FROM EA_VMS_MSG_DATA WHERE EQUIPID LIKE '"+vmsData.equipID+"'");
        }catch(Exception ex){
            ex.printStackTrace();
        }
        
        String dbStatement = "INSERT INTO EA_VMS_MSG_DATA (CATEGORYID, EQUIPTYPE, CORRIDORCODE, INHIBITION, EQUIPID, MSGPAGE) VALUES ('"
            + vmsData.categoryID +"','"+ vmsData.equipType +"','"+ vmsData.corridorCode +"','"+ vmsData.inhibition +"','"+ vmsData.equipID
            +"','"+ getMsgPageType.trim() +"')";

        return dbStatement;
    }

    public static String insertVMSMessage(itransportEA.VMSMsgData[] vmsData){

        String dbStatement = Global_Vars.MULTIPLE_START_INSERT;

        for(itransportEA.VMSMsgData eachCmd:vmsData){
            String getMsgPageType = eachCmd.equipID.contains("EA") ? "EA" : "PGS";

            dbStatement = dbStatement.concat("INTO EA_VMS_MSG_DATA (CATEGORYID, EQUIPTYPE, CORRIDORCODE, INHIBITION, EQUIPID, MSGPAGE) VALUES ('"
                + eachCmd.categoryID +"','"+ eachCmd.equipType +"','"+ eachCmd.corridorCode +"','"+ eachCmd.inhibition +"','"+ eachCmd.equipID
                +"','"+ getMsgPageType.trim() +"')");
        }

        dbStatement = dbStatement.concat(Global_Vars.SELECT_FROM_DUAL);

        return dbStatement;
    }

    public static String insertEAMsgMessage(itransportEA.VMSMsgData[] vmsData){

        String graphicContents = null, pageMode = null, pictoID = null, 
                templateID = null, linecolor = null, linetxt = null;

        String dbStatement = Global_Vars.MULTIPLE_START_INSERT;

        for(itransportEA.VMSMsgData eachCmd:vmsData){

            itransportEA.EAMsgPageData getEAMsgPageData = itransportEA.EAMsgPageDataHelper.extract(eachCmd.page);

            for(itransportEA.EAPageData eachPage: getEAMsgPageData.eaPageDatSeq){

                for(byte eachByte:eachPage.graphicContents){
                    graphicContents = graphicContents.concat(String.valueOf(eachByte)+"`");
                }

                graphicContents = graphicContents.substring(0, graphicContents.length()-1);
                graphicContents = graphicContents.concat("~");

                for(short eachByte:eachPage.pictoID){
                    pictoID = pictoID.concat(String.valueOf(eachByte)+"`");
                }
                pictoID = pictoID.substring(0, pictoID.length()-1);
                pictoID = pictoID.concat("~");

                for(itransportEA.LineTextData eachLine:eachPage.lineSeq){
                    linecolor = linecolor.concat(eachLine.colorMsg+"`");
                    linetxt = linetxt.concat(eachLine.textMsg+"`");
                }

                linetxt = linetxt.substring(0, linetxt.length()-1);
                linecolor = linecolor.substring(0, linecolor.length()-1);

                linetxt = linetxt.concat("~");
                linecolor = linecolor.concat("~");

                pageMode = pageMode.concat(String.valueOf(eachPage.pageMode));
                pageMode = pageMode.concat("~");

                templateID = templateID.concat(String.valueOf(eachPage.templateID));
                templateID = templateID.concat("~");
            }

            graphicContents = graphicContents.substring(0, graphicContents.length()-1);
            pictoID = pictoID.substring(0, pictoID.length()-1);
            linetxt = linetxt.substring(0, linetxt.length()-1);
            linecolor = linecolor.substring(0, linecolor.length()-1);
            pageMode = pageMode.substring(0, pageMode.length()-1);
            templateID = templateID.substring(0, templateID.length()-1);

            dbStatement = dbStatement.concat("INTO EA_MSG_PAGE_DATA (DISPLAYMODE, TOGGLEMODE, PAGEMODE, TEMPLATEID, GRAPHICCONTENTS,"
                    + "PICTOID, COLORMSG, TEXTMSG, EQUIPID, VMSTYPE, PPID) VALUES ('"
                + getEAMsgPageData.displayMode +"','"+ getEAMsgPageData.toggleMode +"','"+ pageMode +"','"+ templateID +"','"+ graphicContents
                +"','"+ pictoID +"','"+ linecolor +"','"+ linetxt.replace("'", "''") +"','"+ eachCmd.equipID +"','VMS',NULL)");
        }

        dbStatement = dbStatement.concat(Global_Vars.SELECT_FROM_DUAL);

        return dbStatement;
    }

    public static TechAlarmData[] queryTechAlarm(boolean isPast, String equipCategory) throws SQLException{

        GregorianCalendar getCal = new GregorianCalendar();
        getCal.setTime(new java.util.Date());
        getCal.add(Calendar.DATE, -1);

        List<IDLEntity> getListData = new LinkedList<IDLEntity>();

        dbInstance.objInitOracleConn_.setAutoCommit(false);

        Statement stmt = dbInstance.objInitOracleConn_.createStatement();
        ResultSet result = 
        stmt.executeQuery("SELECT * FROM EA_TECH_ALARM WHERE EQUIPCATEGORY='"+equipCategory+"'");

        while (result.next()){
              itransportEA.TechAlarmData struct = new itransportEA.TechAlarmData();
              struct.alarmID = result.getString(1);
              struct.equipID = result.getString(2);
              struct.failureClass = result.getString(3);
              struct.alarmCode = Integer.parseInt(result.getString(4));
              struct.status = Short.parseShort(result.getString(5));
              if (isPast == true){
                  struct.detTime = getCal.getTimeInMillis();
              }else{
                struct.detTime = (new java.util.Date().getTime());
              }
              getListData.add(struct);
        }

        stmt.close();

        itransportEA.TechAlarmData[] arrayTechAlarmData = 
                ((itransportEA.TechAlarmData[])getListData.toArray(
                                (new itransportEA.TechAlarmData[0])));

        return arrayTechAlarmData;
    }


    public static TrafficMeasureData[] queryTrafficMeasureData(boolean isPast) throws SQLException{

        GregorianCalendar getCal = new GregorianCalendar();
        getCal.setTime(new java.util.Date());
        getCal.add(Calendar.DATE, -1);

        List<IDLEntity> getListData = new LinkedList<IDLEntity>();

        dbInstance.objInitOracleConn_.setAutoCommit(false);

        Statement stmt = dbInstance.objInitOracleConn_.createStatement();
        ResultSet result = 
        stmt.executeQuery("SELECT * FROM EA_TRAFFIC_MEASURE");

        while (result.next()){
              itransportEA.TrafficMeasureData struct = new itransportEA.TrafficMeasureData();
              struct.averageSpeed = Short.parseShort(result.getString(1));
              struct.averageOccupancy = Short.parseShort(result.getString(2));
              struct.averageHeadway = Short.parseShort(result.getString(3));
              struct.volume = Short.parseShort(result.getString(4));
              struct.classCount1 = Short.parseShort(result.getString(5));
              struct.classCount2 = Short.parseShort(result.getString(6));
              struct.classCount3 = Short.parseShort(result.getString(7));
              struct.classCount4 = Short.parseShort(result.getString(8));
              struct.classCount5 = Short.parseShort(result.getString(9));
              struct.equipID = result.getString(10);
              struct.laneID = Short.parseShort(result.getString(11));
              struct.laneType = Short.parseShort(result.getString(12));
              struct.measureType = Short.parseShort(result.getString(13));
              if (isPast == true){
                  struct.detTime = getCal.getTimeInMillis();
              }else{
                struct.detTime = (new java.util.Date().getTime());
              }
              getListData.add(struct);
        }

        stmt.close();

        itransportEA.TrafficMeasureData[] arrayTrafficMeasureData = 
                ((itransportEA.TrafficMeasureData[])getListData.toArray(
                                (new itransportEA.TrafficMeasureData[0])));

        return arrayTrafficMeasureData;
    }

    public static CMSInfoData[] queryCMSInfoData(boolean isPast, String cmsId) throws SQLException{

        GregorianCalendar getCal = new GregorianCalendar();
        getCal.setTime(new java.util.Date());
        getCal.add(Calendar.DATE, -1);

        List<IDLEntity> getListData = new LinkedList<IDLEntity>();

        dbInstance.objInitOracleConn_.setAutoCommit(false);

        Statement stmt = dbInstance.objInitOracleConn_.createStatement();
        ResultSet result = 
        stmt.executeQuery("SELECT * FROM PGS_CMS_INFO WHERE CMSID LIKE '%"+cmsId+"%'");

        while (result.next()){
              itransportEA.CMSInfoData struct = new itransportEA.CMSInfoData();
              struct.cmsID = result.getString(1);
              struct.capacity = Integer.parseInt(result.getString(2));
              struct.avaiLots = Integer.parseInt(result.getString(3));
              if (isPast == true){
                  struct.detTime = getCal.getTimeInMillis();
              }else{
                struct.detTime = (new java.util.Date().getTime());
              }
              getListData.add(struct);
        }

        stmt.close();

        itransportEA.CMSInfoData[] arrayCMSInfoData = 
                ((itransportEA.CMSInfoData[])getListData.toArray(
                                (new itransportEA.CMSInfoData[0])));

        return arrayCMSInfoData;
    }


    public static TravelTimeData[] queryTravelTimeData(boolean isPast) throws SQLException{

        GregorianCalendar getCal = new GregorianCalendar();
        getCal.setTime(new java.util.Date());
        getCal.add(Calendar.DATE, -1);

        List<IDLEntity> getListData = new LinkedList<IDLEntity>();

        dbInstance.objInitOracleConn_.setAutoCommit(false);

        Statement stmt = dbInstance.objInitOracleConn_.createStatement();
        ResultSet result = 
        stmt.executeQuery("SELECT * FROM EA_TRAVEL_TIME");

        while (result.next()){
              itransportEA.TravelTimeData struct = new itransportEA.TravelTimeData();
              struct.ODID = Integer.parseInt(result.getString(1));
              struct.confidenceLevel = Byte.parseByte(result.getString(2));
              struct.travelTime = Byte.parseByte(result.getString(3));
              struct.measureType = Short.parseShort(result.getString(4));
              if (isPast == true){
                  struct.timeStamp = getCal.getTimeInMillis();
              }else{
                struct.timeStamp = (new java.util.Date().getTime());
              }
              getListData.add(struct);
        }

        stmt.close();

        itransportEA.TravelTimeData[] arrayTravelTimeData = 
                ((itransportEA.TravelTimeData[])getListData.toArray(
                                (new itransportEA.TravelTimeData[0])));

        return arrayTravelTimeData;
    }

    public static PredefPlanData[] queryPredefPlanData() throws SQLException{

        GregorianCalendar getCal = new GregorianCalendar();
        getCal.setTime(new java.util.Date());
        getCal.add(Calendar.DATE, -1);

        List<IDLEntity> getListData = new LinkedList<IDLEntity>();

        dbInstance.objInitOracleConn_.setAutoCommit(false);

        Statement stmt = dbInstance.objInitOracleConn_.createStatement();
        ResultSet result = 
        stmt.executeQuery("SELECT DISTINCT * FROM EA_PP_DATA");

        while (result.next()){
            itransportEA.PredefPlanData struct = new itransportEA.PredefPlanData();
            struct.ppID = Integer.parseInt(result.getString(1));
            struct.ppDesc = result.getString(2);
            struct.ppType = Short.parseShort(result.getString(3));
            struct.externalID = Integer.parseInt(result.getString(4));
            struct.inhibition = Short.parseShort(result.getString(5));
            struct.fireMode = Short.parseShort(result.getString(6));
            struct.deactivation = Short.parseShort(result.getString(7));
            struct.cmdList = null;

            getListData.add(struct);
        }

        stmt.close();

        itransportEA.PredefPlanData[] arrayPredefPlanData = 
                ((itransportEA.PredefPlanData[])getListData.toArray(
                                (new itransportEA.PredefPlanData[0])));

        for(itransportEA.PredefPlanData eachPlan:arrayPredefPlanData){
            eachPlan.cmdList = queryPPCmdData(String.valueOf(eachPlan.ppID));
        }

        return arrayPredefPlanData;
    }


    public static PPCmdData[] queryPPCmdData(String ppID) throws SQLException{

        GregorianCalendar getCal = new GregorianCalendar();
        getCal.setTime(new java.util.Date());
        getCal.add(Calendar.DATE, -1);

        List<IDLEntity> getListData = new LinkedList<IDLEntity>();

        dbInstance.objInitOracleConn_.setAutoCommit(false);

        Statement stmt = dbInstance.objInitOracleConn_.createStatement();
        ResultSet result = 
        stmt.executeQuery("SELECT DISTINCT * FROM EA_PP_CMD_DATA WHERE PPID='"+ppID+"'");

        while (result.next()){

            itransportEA.PPCmdData node1 = new itransportEA.PPCmdData();
            node1.cmdID = Integer.parseInt(result.getString(8));
            node1.sysID = result.getString(9);

            Any anyEARemotePage = ORB.init().create_any();
            Any anyRemoteDim = ORB.init().create_any();

            Any anyPGSRemotePage = ORB.init().create_any();

            String checkCmdCode = result.getString(12);

            if(checkCmdCode.contains("DISP_TXT_MSG") && node1.sysID.contains("EA")){
                itransportEA.RemoteCtrlData node2 = new itransportEA.RemoteCtrlData();
                node2.equipType = result.getString(10);
                node2.equipID = result.getString(11);
                node2.cmdCode = checkCmdCode;

                itransportEA.EAMsgPageDataHelper.insert(anyEARemotePage, 
                        getEADBInfo.queryEAMsgPageData(node2.equipID, "PP", ppID)[0]);

                node2.cmdvalue = anyEARemotePage;
                node1.ctrl = node2;
            }else if(checkCmdCode.contains("SET_DIM_LVL")){
                RemoteCtrlData node2 = new RemoteCtrlData (); 
                node2.equipType = result.getString(10);
                node2.equipID = result.getString(11);
                node2.cmdCode = checkCmdCode;

                itransportEA.DimLvlHelper.insert(anyRemoteDim,
                        getEADBInfo.queryDimLvl(node2.equipID, "PP", ppID));

                node2.cmdvalue = anyEARemotePage;
                node1.ctrl = node2;
            }else if(checkCmdCode.contains("DISP_TXT_MSG") && node1.sysID.contains("PGS")){
                itransportEA.RemoteCtrlData node2 = new itransportEA.RemoteCtrlData();
                node2.equipType = result.getString(10);
                node2.equipID = result.getString(11);
                node2.cmdCode = checkCmdCode;

                itransportEA.PGSMsgPageDataHelper.insert(anyPGSRemotePage, 
                        getEADBInfo.queryPGSMsgPageData(node2.equipID, "PP", ppID)[0]);

                node2.cmdvalue = anyPGSRemotePage;
                node1.ctrl = node2;
            }

            getListData.add(node1);
        }

        stmt.close();

        itransportEA.PPCmdData[] arrayPPCmdData = 
                ((itransportEA.PPCmdData[])getListData.toArray(
                                (new itransportEA.PPCmdData[0])));

        return arrayPPCmdData;
    }


    public static AdjustedSpeedData[] queryAdjustedSpeedData(boolean isPast) throws SQLException{

        GregorianCalendar getCal = new GregorianCalendar();
        getCal.setTime(new java.util.Date());
        getCal.add(Calendar.DATE, -1);

        List<IDLEntity> getListData = new LinkedList<IDLEntity>();

        dbInstance.objInitOracleConn_.setAutoCommit(false);

        Statement stmt = dbInstance.objInitOracleConn_.createStatement();
        ResultSet result = 
        stmt.executeQuery("SELECT * FROM EA_ADJUSTED_SPEED");

        while (result.next()){
              itransportEA.AdjustedSpeedData struct = new itransportEA.AdjustedSpeedData();
              struct.equipID = result.getString(1);
              struct.adjustedSpeed = Float.parseFloat(result.getString(2));
              struct.measureType = Short.parseShort(result.getString(3));
              if (isPast == true){
                  struct.timestamp = getCal.getTimeInMillis();
              }else{
                struct.timestamp = (new java.util.Date().getTime());
              }
              getListData.add(struct);
        }

        stmt.close();

        itransportEA.AdjustedSpeedData[] arrayAdjustedSpeedData = 
                ((itransportEA.AdjustedSpeedData[])getListData.toArray(
                                (new itransportEA.AdjustedSpeedData[0])));

        return arrayAdjustedSpeedData;
    }

    public static LOSData[] queryLOSData(boolean isPast) throws SQLException{

        GregorianCalendar getCal = new GregorianCalendar();
        getCal.setTime(new java.util.Date());
        getCal.add(Calendar.DATE, -1);

        List<IDLEntity> getListData = new LinkedList<IDLEntity>();

        dbInstance.objInitOracleConn_.setAutoCommit(false);

        Statement stmt = dbInstance.objInitOracleConn_.createStatement();
        ResultSet result = 
        stmt.executeQuery("SELECT * FROM EA_LOS_SET");

        while (result.next()){
              itransportEA.LOSData struct = new itransportEA.LOSData();
              struct.equipID = result.getString(1);
              struct.laneID = Byte.parseByte(result.getString(2));
              struct.laneType = Byte.parseByte(result.getString(3));
              struct.levelCode = Byte.parseByte(result.getString(4));
              if (isPast == true){
                  struct.detTime = getCal.getTimeInMillis();
              }else{
                struct.detTime = (new java.util.Date().getTime());
              }
              getListData.add(struct);
        }

        stmt.close();

        itransportEA.LOSData[] arrayLOSData = 
                ((itransportEA.LOSData[])getListData.toArray(
                                (new itransportEA.LOSData[0])));

        return arrayLOSData;
    }


    public static EquipStatusData[] queryEquipStatusData(String equipCategory, String equipID) throws SQLException{

        List<IDLEntity> getListData = new LinkedList<IDLEntity>();

        dbInstance.objInitOracleConn_.setAutoCommit(false);

        Statement stmt = dbInstance.objInitOracleConn_.createStatement();
        ResultSet result = 
        stmt.executeQuery("SELECT * FROM EA_EQUIP_STATUS WHERE EQUIPCATEGORY='"+equipCategory+"' AND EQUIPID LIKE '%"+equipID+"%'");

        while (result.next()){
              itransportEA.EquipStatusData struct = new itransportEA.EquipStatusData();
              struct.equipType = result.getString(1);
              struct.equipID = result.getString(2);
              struct.statusCode = result.getString(3);
              struct.statusValue = Integer.parseInt(result.getString(4));
              struct.detTime = (new java.util.Date().getTime());
              getListData.add(struct);
        }

        stmt.close();

        itransportEA.EquipStatusData[] arrayEquipStatusData = 
                ((itransportEA.EquipStatusData[])getListData.toArray(
                                (new itransportEA.EquipStatusData[0])));

        return arrayEquipStatusData;
    }

    public static TrafficAlertData querySingleTrafficAlertData(boolean isPast) throws SQLException{

        GregorianCalendar getCal = new GregorianCalendar();
        getCal.setTime(new java.util.Date());
        getCal.add(Calendar.DATE, -1);

        List<IDLEntity> getListData = new LinkedList<IDLEntity>();

        dbInstance.objInitOracleConn_.setAutoCommit(false);

        Statement stmt = dbInstance.objInitOracleConn_.createStatement();
        ResultSet result = 
        stmt.executeQuery("SELECT * FROM EA_TRAFFIC_ALERT_DATA WHERE ENABLE=1");

        while (result.next()){
              itransportEA.TrafficAlertData struct = new itransportEA.TrafficAlertData();
              struct.alertID = result.getString(1);
              struct.equipID = result.getString(2);
              struct.laneAffected = Short.parseShort(result.getString(3));
              struct.incidentType = result.getString(4);
              if (isPast == true){
                  struct.detTime = getCal.getTimeInMillis();
              }else{
                struct.detTime = (new java.util.Date().getTime());
              }
              getListData.add(struct);
        }

        stmt.close();

        itransportEA.TrafficAlertData[] arrayTrafficAlertData = 
                ((itransportEA.TrafficAlertData[])getListData.toArray(
                                (new itransportEA.TrafficAlertData[0])));

        int getRandom = Global_Vars.RANDOM.nextInt(0 + arrayTrafficAlertData.length);

        Global_Vars.ALERT_ID = "EA_"+arrayTrafficAlertData[getRandom];

        return arrayTrafficAlertData[getRandom];
    }

    public static TrafficAlertData[] queryTrafficAlertData(boolean isPast) throws SQLException{

        GregorianCalendar getCal = new GregorianCalendar();
        getCal.setTime(new java.util.Date());
        getCal.add(Calendar.DATE, -1);

        List<IDLEntity> getListData = new LinkedList<IDLEntity>();

        dbInstance.objInitOracleConn_.setAutoCommit(false);

        Statement stmt = dbInstance.objInitOracleConn_.createStatement();
        ResultSet result = 
        stmt.executeQuery("SELECT * FROM EA_TRAFFIC_ALERT_DATA WHERE ENABLE=1");

        while (result.next()){
              itransportEA.TrafficAlertData struct = new itransportEA.TrafficAlertData();
              struct.alertID = result.getString(1);
              struct.equipID = result.getString(2);
              struct.laneAffected = Short.parseShort(result.getString(3));
              struct.incidentType = result.getString(4);
              if (isPast == true){
                  struct.detTime = getCal.getTimeInMillis();
              }else{
                struct.detTime = (new java.util.Date().getTime());
              }
              getListData.add(struct);
        }

        stmt.close();

        itransportEA.TrafficAlertData[] arrayTrafficAlertData = 
                ((itransportEA.TrafficAlertData[])getListData.toArray(
                                (new itransportEA.TrafficAlertData[0])));

        return arrayTrafficAlertData;
    }

    public static String[] queryTrafficAlertEquipments() throws SQLException{

        List<String> getListData = new LinkedList<String>();

        dbInstance.objInitOracleConn_.setAutoCommit(false);

        Statement stmt = dbInstance.objInitOracleConn_.createStatement();
        ResultSet result = 
        stmt.executeQuery("SELECT EQUIPID FROM EA_TRAFFIC_ALERT_DATA WHERE ENABLE=1");

        while (result.next()){
              getListData.add(result.getString(1));
        }

        stmt.close();

        String[] arrayTrafficAlertEqpt = ((String[])getListData.toArray(
                                                        (new String[0])));

        return arrayTrafficAlertEqpt;
    }


    public static VMSMsgData[] queryVMSMsg(String msgPage) throws SQLException{

        List<IDLEntity> getListData = new LinkedList<IDLEntity>();

        dbInstance.objInitOracleConn_.setAutoCommit(false);

        Statement stmt = dbInstance.objInitOracleConn_.createStatement();
        ResultSet result = 
        stmt.executeQuery("SELECT * FROM EA_VMS_MSG_DATA WHERE MSGPAGE='"+msgPage+"'");

        while (result.next()){
              itransportEA.VMSMsgData struct = new itransportEA.VMSMsgData();
              struct.categoryID = Short.parseShort(result.getString(1));
              struct.equipType = result.getString(2);
              struct.corridorCode = result.getString(3);
              struct.inhibition = Byte.parseByte(result.getString(4));
              struct.equipID = result.getString(5);
              struct.lastUpdateTime = (new java.util.Date().getTime());

              Any anyPage = ORB.init().create_any();

              if (msgPage.contains("EA")){
                itransportEA.EAMsgPageDataHelper.insert(anyPage, queryEAMsgPageData(struct.equipID,"VMS",null)[0]);
                struct.page = anyPage;
              }else{
                itransportEA.PGSMsgPageDataHelper.insert(anyPage, queryPGSMsgPageData(struct.equipID,"VMS",null)[0]);
                struct.page = anyPage;
              }

              getListData.add(struct);
        }

        stmt.close();

        itransportEA.VMSMsgData[] arrayVMSMsgData = 
                ((itransportEA.VMSMsgData[])getListData.toArray(
                                (new itransportEA.VMSMsgData[0])));

        return arrayVMSMsgData;
    }

    public static VMSMsgData[] queryVMSMsgEquipType(String equipType) throws SQLException{

        List<IDLEntity> getListData = new LinkedList<IDLEntity>();
        
        dbInstance.objInitOracleConn_.setAutoCommit(false);

        Statement stmt = dbInstance.objInitOracleConn_.createStatement();
        
        try{
            ResultSet result = 
            stmt.executeQuery("SELECT * FROM EA_VMS_MSG_DATA WHERE EQUIPTYPE='"+equipType+"'");

            while (result.next()){
                  itransportEA.VMSMsgData struct = new itransportEA.VMSMsgData();
                  struct.categoryID = Short.parseShort(result.getString(1));
                  struct.equipType = result.getString(2);
                  struct.corridorCode = result.getString(3);
                  struct.inhibition = Byte.parseByte(result.getString(4));
                  struct.equipID = result.getString(5);
                  struct.lastUpdateTime = (new java.util.Date().getTime());

                  Any anyPage = ORB.init().create_any();

                  if (struct.equipType.contains("RVMS") || struct.equipType.contains("CVMS")){
                    itransportEA.EAMsgPageDataHelper.insert(anyPage, queryEAMsgPageData(struct.equipID,"VMS",null)[0]);
                    struct.page = anyPage;
                  }else{
                    itransportEA.PGSMsgPageDataHelper.insert(anyPage, queryPGSMsgPageData(struct.equipID,"VMS",null)[0]);
                    struct.page = anyPage;
                  }

                  getListData.add(struct);
            }
        }catch(Exception ex){
            ex.printStackTrace();
        }
        
        stmt.close();
        
        itransportEA.VMSMsgData[] arrayVMSMsgData = 
                ((itransportEA.VMSMsgData[])getListData.toArray(
                                (new itransportEA.VMSMsgData[0])));

        return arrayVMSMsgData;
    }

    public static VMSMsgData[] queryVMSMsg(String categoryID, String equipType) throws SQLException{

        List<IDLEntity> getListData = new LinkedList<IDLEntity>();

        dbInstance.objInitOracleConn_.setAutoCommit(false);

        Statement stmt = dbInstance.objInitOracleConn_.createStatement();
        ResultSet result = 
        stmt.executeQuery("SELECT * FROM EA_VMS_MSG_DATA WHERE CATEGORYID='"+categoryID+"' AND EQUIPTYPE='"+equipType+"'");

        while (result.next()){
              itransportEA.VMSMsgData struct = new itransportEA.VMSMsgData();
              struct.categoryID = Short.parseShort(result.getString(1));
              struct.equipType = result.getString(2);
              struct.corridorCode = result.getString(3);
              struct.inhibition = Byte.parseByte(result.getString(4));
              struct.equipID = result.getString(5);
              struct.lastUpdateTime = (new java.util.Date().getTime());

              Any anyPage = ORB.init().create_any();

              if (struct.equipType.contains("RVMS") || struct.equipType.contains("CVMS")){
                itransportEA.EAMsgPageDataHelper.insert(anyPage, queryEAMsgPageData(struct.equipID,"VMS",null)[0]);
                struct.page = anyPage;
              }else{
                itransportEA.PGSMsgPageDataHelper.insert(anyPage, queryPGSMsgPageData(struct.equipID,"VMS",null)[0]);
                struct.page = anyPage;
              }

              getListData.add(struct);
        }

        stmt.close();

        itransportEA.VMSMsgData[] arrayVMSMsgData = 
                ((itransportEA.VMSMsgData[])getListData.toArray(
                                (new itransportEA.VMSMsgData[0])));

        return arrayVMSMsgData;
    }

    public static DimLvl queryDimLvl(String equipID, String vmsType, String ppID) throws SQLException{

        List<IDLEntity> getListData = new LinkedList<IDLEntity>();

        dbInstance.objInitOracleConn_.setAutoCommit(false);

        Statement stmt = dbInstance.objInitOracleConn_.createStatement();

        ResultSet result;

        if(ppID.contains(null)){
            result = stmt.executeQuery("SELECT DIMLEVEL, DIMMODE FROM EA_DIM_LVL_DATA WHERE EQUIPID='"+equipID+"' AND VMSTYPE='"+vmsType+"' AND PPID IS NULL");
        }else{
            result = stmt.executeQuery("SELECT DIMLEVEL, DIMMODE FROM EA_DIM_LVL_DATA WHERE EQUIPID='"+equipID+"' AND VMSTYPE='"+vmsType+"' AND PPID='"+ppID+"'");
        }


        while (result.next()){

              /* Construct the EA Message Page */
              itransportEA.DimLvl struct = new itransportEA.DimLvl();
              struct.dimLevel = Short.parseShort(result.getString(1));
              struct.dimMode = Byte.parseByte(result.getString(2));

              getListData.add(struct);
        }

        stmt.close();

        itransportEA.DimLvl[] arrayDimLvl = 
                ((itransportEA.DimLvl[])getListData.toArray(
                                (new itransportEA.DimLvl[0])));

        return arrayDimLvl[0];
    }

    public static EAMsgPageData[] queryEAMsgPageData(String equipID, String vmsType, String ppID) throws SQLException{

        List<IDLEntity> getListData = new LinkedList<IDLEntity>();

        dbInstance.objInitOracleConn_.setAutoCommit(false);

        Statement stmt = dbInstance.objInitOracleConn_.createStatement();

        ResultSet result;

        if(ppID == null){
            result = stmt.executeQuery("SELECT * FROM EA_MSG_PAGE_DATA WHERE EQUIPID='"+equipID+"' AND VMSTYPE='"+vmsType+"' AND PPID IS NULL");
        }else{
            result = stmt.executeQuery("SELECT * FROM EA_MSG_PAGE_DATA WHERE EQUIPID='"+equipID+"' AND VMSTYPE='"+vmsType+"' AND PPID='"+ppID+"'");
        }

        while (result.next()){

              /* Construct the EA Message Page */
              itransportEA.EAMsgPageData struct = new itransportEA.EAMsgPageData();
              struct.displayMode = Byte.parseByte(result.getString(1));
              struct.toggleMode = Byte.parseByte(result.getString(2));

              struct.eaPageDatSeq = processIntfData.processEAPageData(
                      result.getString(3),result.getString(4),
                      result.getString(5),result.getString(6),
                      result.getString(7),result.getString(8));

              getListData.add(struct);
        }

        stmt.close();

        itransportEA.EAMsgPageData[] arrayEAMsgPageData = 
                ((itransportEA.EAMsgPageData[])getListData.toArray(
                                (new itransportEA.EAMsgPageData[0])));

        return arrayEAMsgPageData;
    }

    public static PGSMsgPageData[] queryPGSMsgPageData(String equipID, String vmsType, String ppID) throws SQLException{

        List<IDLEntity> getListData = new LinkedList<IDLEntity>();

        dbInstance.objInitOracleConn_.setAutoCommit(false);

        Statement stmt = dbInstance.objInitOracleConn_.createStatement();

        ResultSet result; 

        if(ppID.contains(null)){
            result = stmt.executeQuery("SELECT * FROM EA_MSG_PAGE_DATA WHERE EQUIPID='"+equipID+"' AND VMSTYPE='"+vmsType+"' AND PPID IS NULL");
        }else{
            result = stmt.executeQuery("SELECT * FROM EA_MSG_PAGE_DATA WHERE EQUIPID='"+equipID+"' AND VMSTYPE='"+vmsType+"' AND PPID='"+ppID+"'");
        }

        while (result.next()){

              /* Construct the EA Message Page */
              itransportEA.PGSMsgPageData struct = new itransportEA.PGSMsgPageData();
              struct.displayMode = Byte.parseByte(result.getString(1));
              struct.messageMode = Byte.parseByte(result.getString(2));

              struct.pgsPageSeq = processIntfData.processPGSPageData(
                      result.getString(7),result.getString(8));

              getListData.add(struct);
        }

        stmt.close();

        itransportEA.PGSMsgPageData[] arrayPGSMsgPageData = 
                ((itransportEA.PGSMsgPageData[])getListData.toArray(
                                (new itransportEA.PGSMsgPageData[0])));

        return arrayPGSMsgPageData;
    }


    public static short updateLabels(itransportEA.LabelData[] labelData, short categoryID) throws SQLException{

        try{
            String composeQuery = Global_Vars.MULTIPLE_START_INSERT;

            //Delete the information first for the category before updating.
            dbInstance.InsertOracleData("DELETE FROM EA_LABEL_DATA WHERE LABELCATEGORY="+String.valueOf(categoryID));

            for(itransportEA.LabelData eachLabel:labelData){

                composeQuery = composeQuery.concat("INTO EA_LABEL_DATA(LABELTYPEID, LABELTYPE, DISPLAYSEQ, LABELCATEGORY) VALUES ('"
                    + String.valueOf(eachLabel.labeID) + String.valueOf(eachLabel.labelDesc) 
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
    
}
