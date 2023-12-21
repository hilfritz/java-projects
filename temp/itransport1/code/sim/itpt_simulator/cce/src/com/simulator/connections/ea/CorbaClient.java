/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011
 *
 * DESCRIPTION: This contains the code for the client side
 * DEVELOPER:   Harvy Torres
 * CREATED:     24 August 2012
 *
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization for the RP147 simulator
 * HLT           20/09/2013      Code refactoring for all modules
 * HLT           29/4/2014       Removed AlertSnapshot as it was not used in 
 *                                 this module.
 *
 ***************************************************************************/

package com.simulator.connections.ea;

import com.simulator.api.AdjustedSpeed;
import com.simulator.api.CMSInfo;
import com.simulator.api.EquipStatus;
import com.simulator.api.LOS;
import com.simulator.api.TechAlarm;
import com.simulator.api.TrafficAlert;
import com.simulator.api.TrafficMeasure;
import com.simulator.api.TravelTime;
import com.simulator.api.VmsMessage;
import itransportEA.AdjustedSpeedData;
import itransportEA.AuthenticationFailedException;
import itransportEA.CMSInfoData;
import itransportEA.DimLvl;
import itransportEA.DimLvlHelper;
import itransportEA.EA_itransport_Interface;
import itransportEA.EquipStatusData;
import itransportEA.InvalidSessionIdException;
import itransportEA.LOSData;
import itransportEA.RemoteCtrlData;
import itransportEA.TrafficAlertData;
import itransportEA.TrafficMeasureData;
import itransportEA.TravelTimeData;
import itransportEA.VMSMsgData;
import java.sql.SQLException;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.logging.Level;
import org.apache.log4j.Logger;
import org.omg.CORBA.Any;
import org.omg.CORBA.ORB;
import system.properties.GlobalVariable;


public class CorbaClient {

    public static EA_itransport_Interface _INTF = null;

    private static final Logger log = 
            Logger.getLogger(CorbaClient.class.getName());
    
    /**
     * Sends initial VMS Message
     * @return Status
     */
    public int EA_ITPT_VMSMessage_InitialAll() {
        
        int flagEA = 1, flagPGS = 1;
        
        VmsMessage vms = new VmsMessage();
        
        try{
            flagEA = _INTF.EA_ITPT_VMSMessage_InitialAll(
                    (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                    "EA", vms.EA_VMS_MSG());
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }

        try{
            flagPGS = _INTF.EA_ITPT_VMSMessage_InitialAll(
                (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                "PGS", vms.PGS_VMS_MSG());
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        
        log.info("EA_ITPT_VMSMessage_InitialAll Completed!");
        
        return (flagEA | flagPGS);
    }
    
    /**
     * Sends Adjusted speed
     * @return Status
     * @throws InvalidSessionIdException 
     */
    public int EA_ITPT_AdjustedSpeed_Set() throws InvalidSessionIdException {
        AdjustedSpeed speed = new AdjustedSpeed();
        try{
            log.info("EA_ITPT_AdjustedSpeed_Set Completed!");
            return _INTF.EA_ITPT_AdjustedSpeed_Set(
                    (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                    (AdjustedSpeedData[]) speed.ADJUSTEDSPEED_INFO());
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * Sends LOS Set
     * @return Status
     * @throws InvalidSessionIdException 
     */
    public int EA_ITPT_LOS_Set() throws InvalidSessionIdException {
        LOS los = new LOS();
        try{
            log.info("EA_ITPT_LOS_Set Completed!");
            return _INTF.EA_ITPT_LOS_Set(
                    (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                    (LOSData[]) los.LOS_INFO());
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * Sends PGS car park data set
     * @return Status
     * @throws InvalidSessionIdException 
     */
    public int EA_ITPT_PGSCarparkData_Set() throws InvalidSessionIdException {
        CMSInfo cms = new CMSInfo();
        try{
            log.info("EA_ITPT_PGSCarparkData_Set Completed!");
            return _INTF.EA_ITPT_PGSCarparkData_Set(
                    (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                    (CMSInfoData[]) cms.CMS_INFO(false,0));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * Sends VMS message update
     * @return Status
     * @throws InvalidSessionIdException 
     */
    public int EA_ITPT_VMSMessage_Update() throws InvalidSessionIdException {
        
        VmsMessage vms = new VmsMessage();
        
        try{
            for(VMSMsgData arg0:vms.EA_VMS_MSG()){
                _INTF.EA_ITPT_VMSMessage_Update(
                    (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(),
                        arg0.equipType, arg0.equipID,arg0);
            }
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }

        try{
            for(VMSMsgData arg0:vms.PGS_VMS_MSG()){
                _INTF.EA_ITPT_VMSMessage_Update(
                    (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(),
                        arg0.equipType, arg0.equipID,arg0);
            }
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        
        log.info("EA_ITPT_VMSMessage_Update Completed!");
        
        return 0;
    }

    /**
     * Sends travel time update
     * @param measureType
     * @return Status
     * @throws InvalidSessionIdException 
     */
    public int EA_ITPT_TravelTime_Update(String measureType) throws InvalidSessionIdException {
        TravelTime travelTime = new TravelTime();
        try{
            log.info("EA_ITPT_TravelTime_Update Completed!");
            return _INTF.EA_ITPT_TravelTime_Update(
                    (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                    (TravelTimeData[]) travelTime.TRAVELTIME_INFO(false,0,
                            measureType));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * End of Initial Sending
     * @return Status
     * @throws InvalidSessionIdException 
     */
    public int EA_ITPT_End_Of_InitialSending() throws InvalidSessionIdException {
        log.info("EA_ITPT_Equip_Status_InitialAll Completed!");
        return _INTF.EA_ITPT_End_Of_InitialSending(
                (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID());
    }

    /**
     * Equipment Status Initial All
     * @return Status
     */
    public int EA_ITPT_Equip_Status_InitialAll() {
        int flagEA = 1, flagPGS = 1, flagRCS = 1;
        EquipStatus status = new EquipStatus();
        
        try{
            flagEA = _INTF.EA_ITPT_Equip_Status_InitialAll(
                (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                "EA", (EquipStatusData[]) status.EQUIP_STATUS("EA","EA",false));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        
        try{
            flagPGS = _INTF.EA_ITPT_Equip_Status_InitialAll(
                    (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                    "PGS", (EquipStatusData[]) status.EQUIP_STATUS("EA","PGS",false));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        
        try{
            flagRCS = _INTF.EA_ITPT_Equip_Status_InitialAll(
                    (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                    "RCS", (EquipStatusData[]) status.EQUIP_STATUS("EA","RCS",false));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        
        log.info("EA_ITPT_Equip_Status_InitialAll Completed!");
        
        return (flagEA | flagPGS | flagRCS);
    }

    /**
     * Traffic Alert Pending
     * @return Status 
     */
    public int EA_ITPT_TrafficAlert_Pending() {
        TrafficAlert alert = new TrafficAlert();
        try{
            log.info("EA_ITPT_TrafficAlert_Pending Completed!");
            return _INTF.EA_ITPT_TrafficAlert_Pending(
                    (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                    (TrafficAlertData[]) alert.TRAFFIC_ALERT("EA",false,0));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * Technical Alarm Pending
     * @return Status
     */
    public int EA_ITPT_TechAlarm_Pending(){
        
        int flagEA = 1, flagPGS = 1, flagRCS = 1;
        
        TechAlarm alarm = new TechAlarm();

        try{
            flagEA = _INTF.EA_ITPT_TechAlarm_Pending(
                    (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), "EA", 
                    (itransportEA.TechAlarmData[]) alarm.TECH_ALARM("EA",(short)1, "EA",
                            0));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        
        try{
            flagPGS = _INTF.EA_ITPT_TechAlarm_Pending(
                    (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), "PGS", 
                    (itransportEA.TechAlarmData[]) alarm.TECH_ALARM("EA",(short)1, "PGS", 
                            0));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
                
        try{
            flagRCS = _INTF.EA_ITPT_TechAlarm_Pending(
                    (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), "RCS", 
                    (itransportEA.TechAlarmData[]) alarm.TECH_ALARM("EA",(short)1, "RCS",
                            0));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
               
        log.info("EA_ITPT_TechAlarm_Pending Completed!");
        
        return (flagEA | flagPGS | flagRCS);

    }

    /**
     * Technical Alarm
     * @return Status
     */
    public int EA_ITPT_Tech_Alarm() {
        
        int flagEA = 1, flagPGS = 1, flagRCS = 1;
                
        TechAlarm alarm = new TechAlarm();
        
        try{
            flagEA = _INTF.EA_ITPT_Tech_Alarm(
                (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                (itransportEA.TechAlarmData[]) alarm.TECH_ALARM("EA",(short)1, 
                        "EA", 0));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        
        try{
            flagPGS = _INTF.EA_ITPT_Tech_Alarm(
                (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(),
                (itransportEA.TechAlarmData[]) alarm.TECH_ALARM("EA",(short)1, 
                        "PGS", 0));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        
        try{
            flagRCS = _INTF.EA_ITPT_Tech_Alarm(
                (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                (itransportEA.TechAlarmData[]) alarm.TECH_ALARM("EA",(short)1, 
                        "RCS", 0));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        log.info("EA_ITPT_Tech_Alarm Completed!");
        return (flagEA | flagPGS | flagRCS);
    }

    /**
     * Equipment Status
     * @param subSystem
     * @return Status
     */
    public int EA_ITPT_Equip_Status(String subSystem) {
        EquipStatus status = new EquipStatus();
        try{
            log.info("EA_ITPT_Equip_Status Completed!");
            return _INTF.EA_ITPT_Equip_Status(
                    (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                    (EquipStatusData[]) status.EQUIP_STATUS("EA",subSystem,false));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * Traffic Alert
     * @return Status
     */
    public int EA_ITPT_Traffic_Alert() {
        TrafficAlert alert = new TrafficAlert();
        try{
            log.info("EA_ITPT_Traffic_Alert Completed!");
            return _INTF.EA_ITPT_Traffic_Alert(
                    (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                    (TrafficAlertData) alert.TRAFFIC_ALERT("EA",false,0)[0]);
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * Traffic Measure
     * @param measureType
     * @return Status
     */
    public int EA_ITPT_Traffic_Measure(String measureType) {
        TrafficMeasure measure = new TrafficMeasure();
        try{
            log.info("EA_ITPT_Traffic_Measure Completed!");
            return _INTF.EA_ITPT_Traffic_Measure(
                    (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                    (TrafficMeasureData[]) measure.TRAFFIC_MEASURE("EA", 0, 
                            false,measureType));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * Ping
     * @return Status
     */
    public int EA_ITPT_Ping() {
        try{
            log.info("EA_ITPT_Ping Completed!");
            return _INTF.EA_ITPT_Ping(
                    (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID());
        }catch(InvalidSessionIdException e){
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * Logout
     * @return Status
     */
    public int EA_ITPT_Logout() {
        try{
            return _INTF.EA_ITPT_Logout(
                    (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID());
        }catch(InvalidSessionIdException e){
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        
        log.info("EA_ITPT_Logout Completed!");
        
        return 1;
    }
    
    /**
     * Login
     * @return Status
     * @throws AuthenticationFailedException 
     */
    public int EA_ITPT_Login() throws AuthenticationFailedException {
        try{
            log.info("EA_ITPT_Login Completed!");
            return _INTF.EA_ITPT_Login(
                        GlobalVariable.APP_PROPS.getValue("EA_EXTUSERID"), 
                        GlobalVariable.APP_PROPS.getValue("EA_EXTPASSWORD"), 
                        Calendar.getInstance().getTimeInMillis(), 
                        Calendar.getInstance().getTimeInMillis() + 600000L);
        }catch(AuthenticationFailedException e){
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("AuthenticationFailedException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * Remote Dim Level
     * @param execId
     * @param commId
     * @param remoteData 
     */
    public void EA_ITPT_REMOTE_DIM_LVL(final String execId, final String commId,
                    final RemoteCtrlData remoteData){
        new Thread(new Runnable() {
        @Override
        public void run() {
            List<EquipStatusData> idlLst = new LinkedList<EquipStatusData>();

            try {

                _INTF.EA_ITPT_RemoteCtrl_Resp(
                        (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                        execId, commId, 0);

                DimLvl dimStruct = DimLvlHelper.extract(remoteData.cmdvalue);

                EquipStatusData equipDimLevel = new EquipStatusData();
                equipDimLevel.detTime = new Date().getTime();
                equipDimLevel.equipID = remoteData.equipID;
                equipDimLevel.equipType = remoteData.equipType;
                equipDimLevel.statusValue = dimStruct.dimLevel;
                if(remoteData.equipType.contains("RVMS") ||
                                    remoteData.equipType.contains("CVMS")){
                    equipDimLevel.statusCode = "dimLevel";
                }else{
                    equipDimLevel.statusCode = "brightLevel";
                }

                idlLst.add(equipDimLevel);

                EquipStatusData equipDimMode = new EquipStatusData();
                equipDimMode.detTime = new Date().getTime();
                equipDimMode.equipID = remoteData.equipID;
                equipDimMode.equipType = remoteData.equipType;
                equipDimMode.statusCode = "dimMode";
                equipDimMode.statusValue = dimStruct.dimMode;

                idlLst.add(equipDimMode);

                itransportEA.EquipStatusData[] allArrayData =
                    ((itransportEA.EquipStatusData[])idlLst.toArray(
                                    (new itransportEA.EquipStatusData[0])));

                _INTF.EA_ITPT_Equip_Status(
                        (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(),
                        allArrayData);

            } catch (InvalidSessionIdException e) {
                log.error("InvalidSessionIdException: "+e.getStackTrace());
            }
        }
    }).start();
    }

    /**
     * Remote VMS Message
     * @param execId
     * @param commId
     * @param remoteData 
     */
    public void EA_ITPT_REMOTE_VMS_MSG(final String execId, final String commId,
                    final RemoteCtrlData remoteData){
        new Thread(new Runnable() {
        @Override
        public void run() {
            try {


                _INTF.EA_ITPT_RemoteCtrl_Resp(
                        (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                        execId, commId, 0);

                Any anyRemotePage = ORB.init().create_any();
                Random random = new Random();
                anyRemotePage = remoteData.cmdvalue;
                VMSMsgData vmsMsgData = new VMSMsgData();

                VmsMessage vms = new VmsMessage();
                
                if ((remoteData.equipID.trim().contains("RVMS")) ||
                                (remoteData.equipID.trim().contains("CVMS")))
                {
                    vmsMsgData.categoryID = 
                            Short.parseShort(String.valueOf(random.nextInt(11)));
                    vmsMsgData.corridorCode = remoteData.equipID.substring(5, 7);
                    vmsMsgData.equipType = remoteData.equipType;
                    vmsMsgData.inhibition = 
                            Byte.parseByte(String.valueOf(random.nextInt(1)));
                    vmsMsgData.equipID = remoteData.equipID;
                    vmsMsgData.lastUpdateTime = new Date().getTime();
                    vmsMsgData.page = anyRemotePage;
                    
                    vms.UPDATE_VMS_MSG("EA",vmsMsgData.equipID,vmsMsgData.equipType,
                            vmsMsgData.categoryID, vmsMsgData.page);
                }
                else if ((remoteData.equipID.trim().contains("VMS1")) ||
                                (remoteData.equipID.trim().contains("VMS2")))
                {
                  vmsMsgData.categoryID = 
                          Short.parseShort(String.valueOf(random.nextInt(11)));
                  vmsMsgData.corridorCode = remoteData.equipID.substring(3, 4);
                  vmsMsgData.equipType = remoteData.equipType;
                  vmsMsgData.inhibition = 
                          Byte.parseByte(String.valueOf(random.nextInt(1)));
                  vmsMsgData.equipID = remoteData.equipID;
                  vmsMsgData.lastUpdateTime = new Date().getTime();
                  vmsMsgData.page = anyRemotePage;
                  
                    vms.UPDATE_VMS_MSG("PGS",vmsMsgData.equipID,vmsMsgData.equipType,
                            vmsMsgData.categoryID, vmsMsgData.page);
                }

                
                
                _INTF.EA_ITPT_VMSMessage_Update(
                           (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(),
                            remoteData.equipType,remoteData.equipID,vmsMsgData);

        } catch (InvalidSessionIdException e) {
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }   catch (SQLException ex) {
                java.util.logging.Logger.getLogger(CorbaClient.class.getName()).log(Level.SEVERE, null, ex);
            }
    }
    }).start();
    }

}
