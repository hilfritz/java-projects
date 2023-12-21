/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: VMS message structure
 * DEVELOPER:   Harvy Torres
 * CREATED:	14 April 2014
 * 
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           4/14/2014       Initialization to synchronize the structure
 *                                  message
 *
 ***************************************************************************/

package com.simulator.api;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import org.apache.log4j.Logger;
import org.omg.CORBA.Any;
import org.omg.CORBA.ORB;
import org.omg.CORBA.portable.IDLEntity;
import system.properties.GlobalVariable;
import system.properties.StaticVariables;

/**
 *
 * @author htorres
 */
public class VmsMessage {
        
    private static final Logger log = 
        Logger.getLogger(VmsMessage.class.getName());
    
    public VmsMessage(){
        log.info("Initializing the vms message structure...");
    }
    
    /**
     * Get VMS Message
     * @return VMS Message
     * @throws java.sql.SQLException
     */
    public itransportEA.VMSMsgData[] EA_VMS_MSG() 
            throws SQLException{
            
        List<IDLEntity> EA_CORBA_LIST = new LinkedList<IDLEntity>();
        
        PreparedStatement pStmt = StaticVariables.DB_CONN.prepareStatement(
                                                StaticVariables.VMS_MESSAGE);

        try{
            pStmt.setString(1, "EA");
            pStmt.setString(2, "EA");

            // execute select SQL stetement 
            ResultSet getResult = pStmt.executeQuery();

            while (getResult.next()) {

                List<IDLEntity> EA_PAGE_LIST = new ArrayList<IDLEntity>(); 

                List<IDLEntity> EA_LINE_LIST = new ArrayList<IDLEntity>();

                itransportEA.VMSMsgData arg0 = new itransportEA.VMSMsgData();

                arg0 = EA_VMS_MSG(getResult.getString("EQUIP_TYPE"),
                        getResult.getString("EQUIP_ID"),
                        getResult.getString("CATEGORY_LABEL"),
                        getResult.getString("CORRIDOR_ID"),
                        getResult.getString("INHIBITION"));


                itransportEA.EAMsgPageData arg1 = 
                        new itransportEA.EAMsgPageData();

                arg1 = EA_MSG_PG(getResult.getString("DISPLAY_MODE"),
                        getResult.getString("TOGGLE_MODE"));


                itransportEA.EAPageData arg2 = new itransportEA.EAPageData();

                arg2 = EA_PG_DATA(getResult.getString("GRAPHIC_CONTENT"),
                        getResult.getString("PIC_CODE_1"),
                        getResult.getString("PIC_CODE_2"),
                        getResult.getString("PIC_CODE_3"),
                        getResult.getString("PIC_CODE_4"),
                        getResult.getString("PIC_CODE_5"),
                        getResult.getString("TEMPLATE_ID"));


                for(int x=0; x<6; x++){

                    EA_LINE_LIST.add(
                        EA_LINE_TEXT((
                            getResult.getString("LINE_COLOR_"+(x+1)) == null ? 
                                "" : getResult.getString("LINE_COLOR_"+(x+1))),
                            getResult.getString("LINE_"+(x+1)) == null ?
                                "" : getResult.getString("LINE_"+(x+1))));

                }

                arg2.lineSeq = EA_ALL_LINE_TEXT(EA_LINE_LIST);

                EA_PAGE_LIST.add(arg2);

                arg1.eaPageDatSeq = EA_ALL_PG_DATA(EA_PAGE_LIST);

                Any anyMsgPage = ORB.init().create_any();

                itransportEA.EAMsgPageDataHelper.insert(anyMsgPage, arg1);

                arg0.page = anyMsgPage;

                EA_CORBA_LIST.add(arg0);

            }
            pStmt.close();
            return EA_ALL_VMS_MSG(EA_CORBA_LIST);
        }catch(SQLException e){
            pStmt.close();
            log.error("SQLException on EA_VMS_MSG! "+e.getStackTrace());
            return null;
        }
    }
    /**
     * Get VMS Message
     * @param args
     * @param equipType
     * @param corridorId
     * @return VMS Message
     * @throws java.sql.SQLException
     */
    public itransportEA.VMSMsgData[] EA_VMS_MSG(String args, 
            String equipType, String corridorId) throws SQLException{
            
        List<IDLEntity> EA_CORBA_LIST = new LinkedList<IDLEntity>();
        
        PreparedStatement pStmt = null;
        
        if (corridorId.equals("")){
            pStmt = StaticVariables.DB_CONN.prepareStatement(
                                        StaticVariables.VMS_MSG_GET_LIBRARY);
            
            pStmt.setString(1, "EA");
            pStmt.setString(2, "EA");
            pStmt.setString(3, args);
            pStmt.setString(4, equipType);
            pStmt.setString(5, corridorId);
            
        }else{
            pStmt = StaticVariables.DB_CONN.prepareStatement(
                                        StaticVariables.VMS_MESSAGE_GET);            
            
            pStmt.setString(1, "EA");
            pStmt.setString(2, "EA");
            pStmt.setString(3, args);
            pStmt.setString(4, equipType);
        }

        try{

            ResultSet getResult = pStmt.executeQuery();

            while (getResult.next()) {

                List<IDLEntity> EA_PAGE_LIST = new ArrayList<IDLEntity>(); 

                List<IDLEntity> EA_LINE_LIST = new ArrayList<IDLEntity>();

                itransportEA.VMSMsgData arg0 = new itransportEA.VMSMsgData();

                arg0 = EA_VMS_MSG(getResult.getString("EQUIP_TYPE"),
                        getResult.getString("EQUIP_ID"),
                        getResult.getString("CATEGORY_LABEL"),
                        getResult.getString("CORRIDOR_ID"),
                        getResult.getString("INHIBITION"));


                itransportEA.EAMsgPageData arg1 = 
                        new itransportEA.EAMsgPageData();

                arg1 = EA_MSG_PG(getResult.getString("DISPLAY_MODE"),
                        getResult.getString("TOGGLE_MODE"));


                itransportEA.EAPageData arg2 = new itransportEA.EAPageData();

                arg2 = EA_PG_DATA(getResult.getString("GRAPHIC_CONTENT"),
                        getResult.getString("PIC_CODE_1"),
                        getResult.getString("PIC_CODE_2"),
                        getResult.getString("PIC_CODE_3"),
                        getResult.getString("PIC_CODE_4"),
                        getResult.getString("PIC_CODE_5"),
                        getResult.getString("TEMPLATE_ID"));

                for(int x=0; x<6; x++){

                    EA_LINE_LIST.add(
                        EA_LINE_TEXT((
                            getResult.getString("LINE_COLOR_"+(x+1)) == null ? 
                                "" : getResult.getString("LINE_COLOR_"+(x+1))),
                            getResult.getString("LINE_"+(x+1)) == null ?
                                "" : getResult.getString("LINE_"+(x+1))));

                }

                arg2.lineSeq = EA_ALL_LINE_TEXT(EA_LINE_LIST);

                EA_PAGE_LIST.add(arg2);

                arg1.eaPageDatSeq = EA_ALL_PG_DATA(EA_PAGE_LIST);

                Any anyMsgPage = ORB.init().create_any();

                itransportEA.EAMsgPageDataHelper.insert(anyMsgPage, arg1);

                arg0.page = anyMsgPage;

                EA_CORBA_LIST.add(arg0);

            }
            pStmt.close();
            return EA_ALL_VMS_MSG(EA_CORBA_LIST);
        }catch(SQLException e){
            pStmt.close();
            log.error("SQLException on EA_VMS_MSG! "+e.getStackTrace());
            return null;
        }
        
    }
    
    /**
     * Get EA VMS message for particular equipment
     * @param equipId
     * @return
     * @throws SQLException
     */
    public itransportEA.VMSMsgData EA_VMS_MSG(String equipId) 
            throws SQLException{
            
        itransportEA.VMSMsgData arg0 = new itransportEA.VMSMsgData();
        
        PreparedStatement pStmt = StaticVariables.DB_CONN.prepareStatement(
                                            StaticVariables.EQUIP_VMS_MESSAGE);

        try{
            pStmt.setString(1, "EA");
            pStmt.setString(2, "EA");
            pStmt.setString(3, equipId);

            // execute select SQL stetement 
            ResultSet getResult = pStmt.executeQuery();

            while (getResult.next()) {

                List<IDLEntity> EA_PAGE_LIST = new ArrayList<IDLEntity>(); 

                List<IDLEntity> EA_LINE_LIST = new ArrayList<IDLEntity>();

                arg0 = EA_VMS_MSG(getResult.getString("EQUIP_TYPE"),
                        getResult.getString("EQUIP_ID"),
                        getResult.getString("CATEGORY_LABEL"),
                        getResult.getString("CORRIDOR_ID"),
                        getResult.getString("INHIBITION"));


                itransportEA.EAMsgPageData arg1 = 
                        new itransportEA.EAMsgPageData();

                arg1 = EA_MSG_PG(getResult.getString("DISPLAY_MODE"),
                        getResult.getString("TOGGLE_MODE"));


                itransportEA.EAPageData arg2 = new itransportEA.EAPageData();

                arg2 = EA_PG_DATA(getResult.getString("GRAPHIC_CONTENT"),
                        getResult.getString("PIC_CODE_1"),
                        getResult.getString("PIC_CODE_2"),
                        getResult.getString("PIC_CODE_3"),
                        getResult.getString("PIC_CODE_4"),
                        getResult.getString("PIC_CODE_5"),
                        getResult.getString("TEMPLATE_ID"));


                for(int x=0; x<6; x++){

                    EA_LINE_LIST.add(
                        EA_LINE_TEXT((
                            getResult.getString("LINE_COLOR_"+(x+1)) == null ? 
                                "" : getResult.getString("LINE_COLOR_"+(x+1))),
                            getResult.getString("LINE_"+(x+1)) == null ?
                                "" : getResult.getString("LINE_"+(x+1))));

                }

                arg2.lineSeq = EA_ALL_LINE_TEXT(EA_LINE_LIST);

                EA_PAGE_LIST.add(arg2);

                arg1.eaPageDatSeq = EA_ALL_PG_DATA(EA_PAGE_LIST);

                Any anyMsgPage = ORB.init().create_any();

                itransportEA.EAMsgPageDataHelper.insert(anyMsgPage, arg1);

                arg0.page = anyMsgPage;

            }
            pStmt.close();
            return arg0;
        }catch(SQLException e){
            pStmt.close();
            log.error("SQLException on EA_VMS_MSG! "+e.getStackTrace());
            return null;
        }
    }
    
    /**
     * Gets PGS VMS Message
     * @param args
     * @param equipType
     * @param corridorId
     * @return 
     * @throws java.sql.SQLException 
     */
    public itransportEA.VMSMsgData[] PGS_VMS_MSG(String args, 
            String equipType, String corridorId) throws SQLException{
 
        List<IDLEntity> PGS_CORBA_LIST = new LinkedList<IDLEntity>();
        
        PreparedStatement pStmt = null;
        
        if (corridorId.equals("")){
            pStmt = StaticVariables.DB_CONN.prepareStatement(
                                        StaticVariables.VMS_MSG_GET_LIBRARY);
            
            pStmt.setString(1, "EA");
            pStmt.setString(2, "PGS");
            pStmt.setString(3, args);
            pStmt.setString(4, equipType);
            pStmt.setString(5, corridorId);
        }else{
            pStmt = StaticVariables.DB_CONN.prepareStatement(
                                        StaticVariables.VMS_MESSAGE_GET);          
            
            pStmt.setString(1, "EA");
            pStmt.setString(2, "PGS");
            pStmt.setString(3, args);
            pStmt.setString(4, equipType);
        }

        try{
            ResultSet getResult = pStmt.executeQuery();

            while (getResult.next()) {

                List<IDLEntity> PGS_PAGE_LIST = new ArrayList<IDLEntity>(); 

                List<IDLEntity> PGS_LINE_LIST = new ArrayList<IDLEntity>();

                itransportEA.VMSMsgData arg0 = new itransportEA.VMSMsgData();

                arg0 = EA_VMS_MSG(getResult.getString("EQUIP_TYPE"),
                        getResult.getString("EQUIP_ID"),
                        getResult.getString("CATEGORY_LABEL"),
                        getResult.getString("CORRIDOR_ID"),
                        getResult.getString("INHIBITION"));

                itransportEA.PGSMsgPageData arg1 = 
                        new itransportEA.PGSMsgPageData();

                arg1 = PGS_MSG_PG(getResult.getString("DISPLAY_MODE"),
                        getResult.getString("MESSAGE_MODE"),
                        getResult.getString("SCHEDULE"),
                        getResult.getString("SCROLLING_TIME"),
                        getResult.getString("TOGGLE_TIME"));

                itransportEA.PGSPageData arg2 = new itransportEA.PGSPageData();

                for(int x=0; x<6; x++){
                    if (arg0.equipType.equals("VMS2") && x == 4) break;

                    PGS_LINE_LIST.add(
                        EA_LINE_TEXT((
                            getResult.getString("LINE_COLOR_"+(x+1)) == null ? 
                                "" : getResult.getString("LINE_COLOR_"+(x+1))),
                            getResult.getString("LINE_"+(x+1)) == null ?
                                "" : getResult.getString("LINE_"+(x+1))));

                }

                arg2.lineSeq = EA_ALL_LINE_TEXT(PGS_LINE_LIST);

                PGS_PAGE_LIST.add(arg2);

                arg1.pgsPageSeq = PGS_ALL_PG_DATA(PGS_PAGE_LIST);

                Any anyMsgPage = ORB.init().create_any();

                itransportEA.PGSMsgPageDataHelper.insert(anyMsgPage, arg1);

                arg0.page = anyMsgPage;

                PGS_CORBA_LIST.add(arg0); 

            }
            pStmt.close();
            return EA_ALL_VMS_MSG(PGS_CORBA_LIST);
        }catch(SQLException e){
            pStmt.close();
            log.error("SQLException on PGS_VMS_MSG! "+e.getStackTrace());
            return null;
        }
    } 
    
    /**
     * Gets PGS VMS Message
     * @return 
     * @throws java.sql.SQLException 
     */
    public itransportEA.VMSMsgData[] PGS_VMS_MSG() throws SQLException{
 
        List<IDLEntity> PGS_CORBA_LIST = new LinkedList<IDLEntity>();
        
        PreparedStatement pStmt = StaticVariables.DB_CONN.prepareStatement(
                                                StaticVariables.VMS_MESSAGE);

        try{
            pStmt.setString(1, "EA");
            pStmt.setString(2, "PGS");

            ResultSet getResult = pStmt.executeQuery();

            while (getResult.next()) {

                List<IDLEntity> PGS_PAGE_LIST = new ArrayList<IDLEntity>(); 

                List<IDLEntity> PGS_LINE_LIST = new ArrayList<IDLEntity>();

                itransportEA.VMSMsgData arg0 = new itransportEA.VMSMsgData();

                arg0 = EA_VMS_MSG(getResult.getString("EQUIP_TYPE"),
                        getResult.getString("EQUIP_ID"),
                        getResult.getString("CATEGORY_LABEL"),
                        getResult.getString("CORRIDOR_ID"),
                        getResult.getString("INHIBITION"));

                itransportEA.PGSMsgPageData arg1 = 
                        new itransportEA.PGSMsgPageData();

                arg1 = PGS_MSG_PG(getResult.getString("DISPLAY_MODE"),
                        getResult.getString("MESSAGE_MODE"),
                        getResult.getString("SCHEDULE"),
                        getResult.getString("SCROLLING_TIME"),
                        getResult.getString("TOGGLE_TIME"));

                itransportEA.PGSPageData arg2 = new itransportEA.PGSPageData();

                for(int x=0; x<6; x++){
                    if (arg0.equipType.equals("VMS2") && x == 4) break;

                    PGS_LINE_LIST.add(
                        EA_LINE_TEXT((
                            getResult.getString("LINE_COLOR_"+(x+1)) == null ? 
                                "" : getResult.getString("LINE_COLOR_"+(x+1))),
                            getResult.getString("LINE_"+(x+1)) == null ?
                                "" : getResult.getString("LINE_"+(x+1))));

                }

                arg2.lineSeq = EA_ALL_LINE_TEXT(PGS_LINE_LIST);

                PGS_PAGE_LIST.add(arg2);

                arg1.pgsPageSeq = PGS_ALL_PG_DATA(PGS_PAGE_LIST);

                Any anyMsgPage = ORB.init().create_any();

                itransportEA.PGSMsgPageDataHelper.insert(anyMsgPage, arg1);

                arg0.page = anyMsgPage;

                PGS_CORBA_LIST.add(arg0); 

            }
            pStmt.close();
            return EA_ALL_VMS_MSG(PGS_CORBA_LIST);
        }catch(SQLException e){
            pStmt.close();
            log.error("SQLException on PGS_VMS_MSG! "+e.getStackTrace());
            return null;
        }
    } 
    
    /**
     * Create vms msg
     * @param equipType
     * @param equipID
     * @param categoryID
     * @param corridorCode
     * @param inhibition
     * @return VMSMsgData
     */
    private itransportEA.VMSMsgData EA_VMS_MSG(String equipType, 
            String equipID, String categoryID, String corridorCode,
            String inhibition){ 
        itransportEA.VMSMsgData arg0 = new itransportEA.VMSMsgData();
        arg0.equipType = equipType;
        arg0.equipID = equipID;
        arg0.categoryID = Short.parseShort(categoryID);
        arg0.corridorCode = corridorCode;
        arg0.inhibition = Byte.parseByte(inhibition);
        arg0.lastUpdateTime = (new Date().getTime());
        return arg0;
    }
    
    /**
     * Create array vms msg
     * @param arg0
     * @return VMSMsgData[]
     */
    private itransportEA.VMSMsgData[] EA_ALL_VMS_MSG(
            List<IDLEntity> arg0){
        itransportEA.VMSMsgData[] arg =
                ((itransportEA.VMSMsgData[])arg0.toArray(
                                (new itransportEA.VMSMsgData[0])));
        return arg;
    }
    
    /**
     * Creates Message Page Data
     * @param displayMode
     * @param toggleMode
     * @return EAMsgPageData
     */
    private itransportEA.EAMsgPageData EA_MSG_PG(String displayMode, 
            String toggleMode){ 
        itransportEA.EAMsgPageData arg0 = new itransportEA.EAMsgPageData();
        arg0.displayMode = Byte.parseByte(displayMode);
        arg0.toggleMode = Byte.parseByte(toggleMode);
        return arg0;
    }
    
    /**
     * Create array vms msg
     * @param arg0
     * @return EAMsgPageData[]
     */
    private itransportEA.EAMsgPageData[] EA_ALL_MSG_PG(List<IDLEntity> arg0){
        itransportEA.EAMsgPageData[] arg =
                ((itransportEA.EAMsgPageData[])arg0.toArray(
                                (new itransportEA.EAMsgPageData[0])));
        return arg;
    }
    
    /**
     * Creates Message Page Data
     * @param displayMode
     * @param toggleMode
     * @return EAMsgPageData
     */
    private itransportEA.EAPageData EA_PG_DATA(String graphicContents, 
            String picCode1,String picCode2,String picCode3,String picCode4,
            String picCode5, String templateId){ 
        itransportEA.EAPageData arg0 = new itransportEA.EAPageData();
        arg0.graphicContents = getBytes(graphicContents);
        short[] getPictos = {Short.parseShort(picCode1),
                                Short.parseShort(picCode2),
                                Short.parseShort(picCode3),
                                Short.parseShort(picCode4),
                                Short.parseShort(picCode5)};
        arg0.pictoID = getPictos;
        arg0.templateID = Short.parseShort(templateId);
        return arg0;
    }
    
    /**
     * Create array page data
     * @param arg0
     * @return EAPageData[]
     */
    private itransportEA.EAPageData[] EA_ALL_PG_DATA(List<IDLEntity> arg0){
        itransportEA.EAPageData[] arg =
                ((itransportEA.EAPageData[])arg0.toArray(
                                (new itransportEA.EAPageData[0])));
        return arg;
    }
    
    

    /**
     * Creates Message Page Data
     * @param displayMode
     * @param toggleMode
     * @return PGSMsgPageData
     */
    private itransportEA.PGSMsgPageData PGS_MSG_PG(String displayMode, 
            String messageMode, String schedule, String scrollingTime,
            String toggleTime){ 
        itransportEA.PGSMsgPageData arg0 = new itransportEA.PGSMsgPageData();
        arg0.displayMode = Byte.parseByte(displayMode);        
        arg0.messageMode = Byte.parseByte(messageMode);
        arg0.schedule = Boolean.parseBoolean(schedule);
        arg0.scrollingTime = Short.parseShort(scrollingTime);
        arg0.startDateTime = Calendar.getInstance().getTimeInMillis();
        arg0.endDateTime = Calendar.getInstance().getTimeInMillis()+ 600000L;
        arg0.toggleTime = Short.parseShort(toggleTime);
        return arg0;
    }
    
    /**
     * Create array vms msg
     * @param arg0
     * @return PGSMsgPageData[]
     */
    private itransportEA.PGSMsgPageData[] PGS_ALL_MSG_PG(List<IDLEntity> arg0){
        return ((itransportEA.PGSMsgPageData[])arg0.toArray(
                                (new itransportEA.PGSMsgPageData[0])));
    }

    /**
     * Create array page data
     * @param arg0
     * @return PGSPageData[]
     */
    private itransportEA.PGSPageData[] PGS_ALL_PG_DATA(List<IDLEntity> arg0){
        return ((itransportEA.PGSPageData[])arg0.toArray(
                                (new itransportEA.PGSPageData[0])));
    }
    
    /**
     * Creates Message Page Data
     * @param displayMode
     * @param toggleMode
     * @return LineTextData
     */
    private itransportEA.LineTextData EA_LINE_TEXT(String colorMsg, 
            String textMsg){ 
        itransportEA.LineTextData arg0 = new itransportEA.LineTextData();
        arg0.colorMsg = colorMsg;
        arg0.textMsg = textMsg;
        return arg0;
    }
    
    /**
     * Create array vms msg
     * @param arg0
     * @return LineTextData[]
     */
    private itransportEA.LineTextData[] EA_ALL_LINE_TEXT(List<IDLEntity> arg0){
        return ((itransportEA.LineTextData[])arg0.toArray(
                                (new itransportEA.LineTextData[0])));
    }
    
    /**
     * Get Graphic Content
     * @param arg0
     * @return
     */
    public static byte[] getBytes(String arg0){
        String[] arrStr = arg0.split(",");
        byte[] arrByte = new byte[arrStr.length];
        for(int a=0; a<arrStr.length; a++){
            arrByte[a] = Byte.parseByte(arrStr[a]);
        }
        return arrByte;
    }
    
    
    public void UPDATE_VMS_MSG(String sys, String equipId, String equipType, 
            short categoryId, Any vmsMsg) throws SQLException{
        
        int numLeft = 0;
        short[] setPictoId = new short[5];
        String[] setColor = new String[6];
        String[] setLine = new String[6];
        
        if(sys.equals("EA")){
            PreparedStatement updateStatement = 
                StaticVariables.DB_CONN.prepareStatement(
                        GlobalVariable.APP_PROPS.getValue(
                                "UPDATE_EA_VMS_MESSAGE"));

            itransportEA.EAMsgPageData arg0 = 
                    itransportEA.EAMsgPageDataHelper.extract(vmsMsg);
            
            for(int x=0; x<arg0.eaPageDatSeq[0].pictoID.length; x++){
                try{
                    setPictoId[x] = arg0.eaPageDatSeq[0].pictoID[x];
                    numLeft = x;
                }catch(Exception e){
                    break;
                }
            }

            numLeft++;
            
            if(numLeft < 4){
                for(int x=numLeft; x<5; x++){
                    try{
                        setPictoId[x] = 0; 
                    }catch(Exception e){
                        break;
                    }
                }
            }
            
            for(int x=0; x<arg0.eaPageDatSeq[0].lineSeq.length; x++){
                try{
                    setColor[x] = arg0.eaPageDatSeq[0].lineSeq[x].colorMsg;
                    setLine[x] = arg0.eaPageDatSeq[0].lineSeq[x].textMsg;
                    numLeft = x;
                }catch(Exception e){
                    break;
                }
            }

            numLeft++;
            
            if(numLeft < 6){
                for(int x=numLeft; x<7; x++){
                    try{
                        setColor[x] = ""; 
                        setLine[x] = ""; 
                    }catch(Exception e){
                        break;
                    }
                }
            }
            
            updateStatement.setShort(1,setPictoId[0]);
            updateStatement.setShort(2,setPictoId[1]);
            updateStatement.setShort(3,setPictoId[2]);
            updateStatement.setShort(4,setPictoId[3]);
            updateStatement.setShort(5,setPictoId[4]);
            updateStatement.setString(6,setColor[0]);
            updateStatement.setString(7,setColor[1]);
            updateStatement.setString(8,setColor[2]);
            updateStatement.setString(9,setColor[3]);
            updateStatement.setString(10,setColor[4]);
            updateStatement.setString(11,setColor[5]);
            updateStatement.setString(12,setLine[0]);
            updateStatement.setString(13,setLine[1]);
            updateStatement.setString(14,setLine[2]);
            updateStatement.setString(15,setLine[3]);
            updateStatement.setString(16,setLine[4]);
            updateStatement.setString(17,setLine[5]);
            updateStatement.setInt(18,arg0.eaPageDatSeq[0].templateID);
            updateStatement.setShort(19,categoryId);
            updateStatement.setString(20,equipId);
            updateStatement.setString(21,equipType);
            updateStatement.executeUpdate();
            updateStatement.close();
            
        }else if(sys.equals("PGS")){
            
            if(equipType.equals("VMS1"))
            {
                PreparedStatement updateStatement = 
                    StaticVariables.DB_CONN.prepareStatement(
                            GlobalVariable.APP_PROPS.getValue(
                                    "UPDATE_PGS_VMS1_MESSAGE"));

                itransportEA.PGSMsgPageData arg0 = itransportEA.
                        PGSMsgPageDataHelper.extract(vmsMsg);

                for(int x=0; x<arg0.pgsPageSeq[0].lineSeq.length; x++){
                    try{
                        setColor[x] = arg0.pgsPageSeq[0].lineSeq[x].colorMsg;
                        setLine[x] = arg0.pgsPageSeq[0].lineSeq[x].textMsg;
                        numLeft = x;
                    }catch(Exception e){
                        break;
                    }
                }

                numLeft++;
                
                if(numLeft < 6){
                    for(int x=numLeft; x<7; x++){
                        try{
                            setColor[x] = ""; 
                            setLine[x] = ""; 
                        }catch(Exception e){
                            break;
                        }
                    }
                }
                
                updateStatement.setString(1,setColor[0]);
                updateStatement.setString(2,setColor[1]);
                updateStatement.setString(3,setColor[2]);
                updateStatement.setString(4,setColor[3]);
                updateStatement.setString(5,setColor[4]);
                updateStatement.setString(6,setColor[5]);
                updateStatement.setString(7,setLine[0]);
                updateStatement.setString(8,setLine[1]);
                updateStatement.setString(9,setLine[2]);
                updateStatement.setString(10,setLine[3]);
                updateStatement.setString(11,setLine[4]);
                updateStatement.setString(12,setLine[5]);
                updateStatement.setShort(13,categoryId);
                updateStatement.setString(14,equipId);
                updateStatement.setString(15,equipType);
                updateStatement.executeUpdate();
                updateStatement.close();
            }else{
                PreparedStatement updateStatement = 
                    StaticVariables.DB_CONN.prepareStatement(
                            GlobalVariable.APP_PROPS.getValue(
                                    "UPDATE_PGS_VMS2_MESSAGE"));

                itransportEA.PGSMsgPageData arg0 = itransportEA.
                        PGSMsgPageDataHelper.extract(vmsMsg);
                
                for(int x=0; x<arg0.pgsPageSeq[0].lineSeq.length; x++){
                    try{
                        setColor[x] = arg0.pgsPageSeq[0].lineSeq[x].colorMsg;
                        setLine[x] = arg0.pgsPageSeq[0].lineSeq[x].textMsg;
                        numLeft = x;
                    }catch(Exception e){
                        break;
                    }
                }

                numLeft++;
                
                if(numLeft < 6){
                    for(int x=numLeft; x<7; x++){
                        try{
                            setColor[x] = ""; 
                            setLine[x] = ""; 
                        }catch(Exception e){
                            break;
                        }
                    }
                }
                
                updateStatement.setString(1,setColor[0]);
                updateStatement.setString(2,setColor[1]);
                updateStatement.setString(3,setColor[2]);
                updateStatement.setString(4,setLine[0]);
                updateStatement.setString(5,setLine[1]);
                updateStatement.setString(6,setLine[2]);
                updateStatement.setShort(7,categoryId);
                updateStatement.setString(8,equipId);
                updateStatement.setString(9,equipType);
                updateStatement.executeUpdate();
                updateStatement.close();
            }
            
        }

    }
    
}