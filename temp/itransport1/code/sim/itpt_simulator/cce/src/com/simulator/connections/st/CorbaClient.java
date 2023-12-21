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
 *
 ***************************************************************************/

package com.simulator.connections.st;

import com.simulator.api.EquipStatus;
import com.simulator.api.PlantReading;
import com.simulator.api.ReadingAlarm;
import com.simulator.api.TechAlarm;
import com.simulator.api.TrafficAlert;
import com.simulator.api.TrafficMeasure;
import itransportITPMS.EquipStatusData;
import itransportITPMS.ITPMS_itransport_Interface;
import itransportITPMS.InvalidSessionIdException;
import itransportITPMS.PlantReadingData;
import itransportITPMS.ReadingAlarmData;
import itransportITPMS.RemoteCtrlDataSeqHolder;
import itransportITPMS.TrafficAlertData;
import itransportITPMS.TrafficMeasureData;
import java.sql.SQLException;
import java.util.Calendar;
import java.util.LinkedList;
import java.util.List;
import org.apache.log4j.Logger;
import org.omg.CORBA.portable.IDLEntity;
import system.properties.GlobalVariable;

/**
 *
 * @author htorres
 */
public class CorbaClient{

    public static ITPMS_itransport_Interface _INTF = null;
    
    private static final Logger log = 
            Logger.getLogger(CorbaClient.class.getName());
    
    /**
     * Sends tunnel status update 
     * @return Status
     */
    public int ST_ITPT_TunnelStatus_Update(){
        try{
            _INTF.ST_ITPT_TunnelStatus_Update(
            (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(),"0",0);
            log.info("ST_ITPT_TunnelStatus_Update Completed!");
            return _INTF.ST_ITPT_TunnelStatus_Update(
            (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(),"1",0);
        }catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setST_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * System settings update
     * @return 
     */
    public int ST_ITPT_SystemSettings_Update() {
        try{
            log.info("ST_ITPT_SystemSettings_Update Completed!");
            return _INTF.ST_ITPT_SystemSettings_Update(
            (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(),"DOOR","500");
        }catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setST_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * Remote control resp. Used in response from server
     * @return 
     */
    public int ST_ITPT_RemoteCtrl_Resp(){
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    /**
     * End of initial sending
     * @return Status
     */
    public int ST_ITPT_End_Of_InitialSending() {
        try{
            log.info("ST_ITPT_End_Of_InitialSending Completed!");
            return _INTF.ST_ITPT_End_Of_InitialSending(
            (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID());
        }catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setST_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * Equipment initial all
     * @return Status
     */
    public int ST_ITPT_Equip_Status_InitialAll() throws InvalidSessionIdException {
        EquipStatus status = new EquipStatus();
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
        
        try{
            for(EquipStatusData equip:(EquipStatusData[]) 
                    status.EQUIP_STATUS("ST","FCT",false)){
                CORBA_LIST.add(equip);
            }
            for(EquipStatusData equip:(EquipStatusData[]) 
                    status.EQUIP_STATUS("ST","WVT",false)){
                CORBA_LIST.add(equip);
            }
            for(EquipStatusData equip:(EquipStatusData[]) 
                    status.EQUIP_STATUS("ST","SGT",false)){
                CORBA_LIST.add(equip);
            }
            
            log.info("ST_ITPT_Equip_Status_InitialAll Completed!");
            return  _INTF.ST_ITPT_Equip_Status_InitialAll(
                    (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), "0", 
                    status.ST_EQUIP_STATUS(CORBA_LIST));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setST_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * Traffic alert pending
     * @return Status
     */
    public int ST_ITPT_TrafficAlert_Pending() {
        TrafficAlert alert = new TrafficAlert();
        try{
            log.info("ST_ITPT_Traffic_Alert Completed!");
            return _INTF.ST_ITPT_TrafficAlert_Pending(
                    (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), 
                    (TrafficAlertData[]) alert.TRAFFIC_ALERT("ST",false,0));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setST_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        log.info("ST_ITPT_Traffic_Alert Completed!");
        return 1;
    }

    /**
     * Reading alarm pending
     * @return Status
     */
    public int ST_ITPT_ReadingAlarm_Pending() {
        ReadingAlarm alarm = new ReadingAlarm();
        try{
            log.info("ST_ITPT_Reading_Alarm Completed!");
            return _INTF.ST_ITPT_ReadingAlarm_Pending(
                (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), 
                (ReadingAlarmData[]) alarm.READ_ALARM("ST", (short)1));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setST_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * Technical alarm pending
     * @return Status
     */
    public int ST_ITPT_TechAlarm_Pending() {
        TechAlarm alarm = new TechAlarm();
        try{
            log.info("ST_ITPT_TechAlarm_Pending Completed!");
            return _INTF.ST_ITPT_TechAlarm_Pending(
                (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), 
                (itransportITPMS.TechAlarmData[]) 
                        alarm.TECH_ALARM("ST",(short)1, "ST", 0));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setST_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * Plant reading
     * @return Status
     */
    public int ST_ITPT_Plant_Reading() {
        int flagFCT = 1, flagWVT = 1;
        PlantReading reading = new PlantReading();
        try{
            flagFCT = _INTF.ST_ITPT_Plant_Reading(
                (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), 
                (PlantReadingData) reading.PLANT_READING_INFO("FCT")[0]);
            
            flagWVT = _INTF.ST_ITPT_Plant_Reading(
                (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), 
                (PlantReadingData) reading.PLANT_READING_INFO("WVT")[0]);
            log.info("ST_ITPT_Plant_Reading Completed!");
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setST_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return (flagFCT | flagWVT);
    }

    /**
     * Reading alarm
     * @return Status
     */
    public int ST_ITPT_Reading_Alarm() {
        
        try{
            int getStatus = 0;
            
            log.info("ST_ITPT_Reading_Alarm Completed!");
            
            ReadingAlarm alarm = new ReadingAlarm();
            IDLEntity[] getAllReadAlarm = alarm.READ_ALARM("ST", (short)1);
            
            for (IDLEntity getData:getAllReadAlarm){
                ReadingAlarmData getAlarmData = (ReadingAlarmData) getData;
                getStatus = _INTF.ST_ITPT_Reading_Alarm(
                (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), 
                        getAlarmData);
                log.debug("Sending Reading Alarm "+getAlarmData.equipID);
            }
            
            return getStatus;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setST_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * Technical alarm
     * @return Status
     */
    public int ST_ITPT_Tech_Alarm() {
        
        try{
            log.info("ST_ITPT_Tech_Alarm Completed!");
            int getStatus = 0;
            TechAlarm alarm = new TechAlarm();
            IDLEntity[] getAllTechAlarm = alarm.TECH_ALARM("ST",(short)1, "ST", 0);
            
            for (IDLEntity getData:getAllTechAlarm){
                itransportITPMS.TechAlarmData getAlarmData = (itransportITPMS.TechAlarmData)getData;
                getStatus = _INTF.ST_ITPT_Tech_Alarm(
                (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(),getAlarmData);
                log.debug("Sending Technical Alarm "+getAlarmData.equipID);
            }
            
            return getStatus;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setST_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * Send equipment status
     * @param string
     * @param strings
     * @param rcdsh
     * @return Status
     */
    public int ST_ITPT_Equip_Status(String string, String[] strings, 
            RemoteCtrlDataSeqHolder rcdsh){
        EquipStatus status = new EquipStatus();
        try{
            _INTF.ST_ITPT_RemoteCtrl_Resp(
                    (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), string, 
                    0, 0);
            log.info("Server request for ST_ITPT_RemoteCtrl_Resp Completed!");
            
            for(int x=0; x<rcdsh.value.length;x++){
                _INTF.ST_ITPT_Equip_Status(
                        (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(),
                        strings[x], 
                        (EquipStatusData) status.ST_EQUIP_STATUS(
                            rcdsh.value[x].equipType, rcdsh.value[x].equipID, 
                            rcdsh.value[x].cmdCode, rcdsh.value[x].cmdValue));
                log.info("Server request for ST_ITPT_Equip_Status Completed!");
            }
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setST_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return 0;
    }
    

    /**
     * Sends traffic alert
     * @return Status
     */
    public int ST_ITPT_Traffic_Alert() {
        TrafficAlert alert = new TrafficAlert();
        try{
            log.info("ST_ITPT_Traffic_Alert Completed!");
            
            for(TrafficAlertData eachAlert:(TrafficAlertData[])alert.TRAFFIC_ALERT("ST",false,0)){
                return _INTF.ST_ITPT_Traffic_Alert(
                    (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(),eachAlert);
            }
            
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setST_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        log.info("ST_ITPT_Traffic_Alert Completed!");
        return 1;
    }

    /**
     * 5 minute traffic measure
     * @return Status
     */
    public int ST_ITPT_Traffic_Measure_5min() {
        TrafficMeasure measure = new TrafficMeasure();
        try{
            log.info("ST_ITPT_Traffic_Measure_5min Completed!");
            return _INTF.ST_ITPT_Traffic_Measure(
                    (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), 
                    (TrafficMeasureData[]) measure.TRAFFIC_MEASURE("ST", 0, 
                            false,"5"));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setST_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * Traffic measure
     * @param measureType
     * @return Status
     */
    public int ST_ITPT_Traffic_Measure(String measureType) {
        TrafficMeasure measure = new TrafficMeasure();
        try{
            log.info("ST_ITPT_Traffic_Measure Completed!");
            return _INTF.ST_ITPT_Traffic_Measure(
                    (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), 
                    (TrafficMeasureData[]) measure.TRAFFIC_MEASURE("ST", 0, 
                            false,measureType));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setST_SESSION(false);
            
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * Ping i-transport
     * @return Status
     */
    public int ST_ITPT_Ping() {
        try{
            log.info("ST_ITPT_Ping Completed!");
            return _INTF.ST_ITPT_Ping(
                    (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID());
        }catch(InvalidSessionIdException e){
            GlobalVariable.APP_SESSION.setST_SESSION(false);
            
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        
        log.info("ST_ITPT_Ping Completed!");
        
        return 1;
    }

    /**
     * Logout from i-transport
     * @return
     */
    public int ST_ITPT_Logout() {
        try{
            log.info("ST_ITPT_Logout Completed!");
            return _INTF.ST_ITPT_Logout(
                    (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID());
        }catch(InvalidSessionIdException e){
            GlobalVariable.APP_SESSION.setST_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        
        log.info("ST_ITPT_Logout Completed!");
        
        return 1;
    }

    /**
     * Login
     * @return Status
     */
    public int ST_ITPT_Login() {
        
        try{
            log.info("ST_ITPT_Login Completed!");
            return _INTF.ST_ITPT_Login(
                        GlobalVariable.APP_PROPS.getValue("ST_EXTUSERID"), 
                        GlobalVariable.APP_PROPS.getValue("ST_EXTPASSWORD"), 
                        Calendar.getInstance().getTimeInMillis(), 
                        Calendar.getInstance().getTimeInMillis() + 600000L);
        }catch(itransportITPMS.AuthenticationFailedException e){
            GlobalVariable.APP_SESSION.setST_SESSION(false);
            log.error("AuthenticationFailedException: "+e.getStackTrace());
        }
        
        return 1;
    }

}
