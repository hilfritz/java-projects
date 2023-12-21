
package system.events;

import ITransportKPE.*;
import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import system.database.dbInstance;
import system.database.getKPEDBInfo;
import system.properties.*;
import system.ui.App_Main_Frame;

public class KPEServerAPI extends ITransport_KPE_InterfacePOA {
    
    /* Log Constant for System Application */
    public final static Logger writeLog = Logger.getLogger("SystemApplicationLog");

    @Override
    public short updateLabels(int i, short s, LabelData[] lds) throws InvalidSessionIdException {
        try{
            short getStatus = getKPEDBInfo.updateLabels(lds, s);
            
            Console.writeLogInfo("KPE/MCE SRV: PROC => (updateLabels) PARAM: ("+ getStatus +")");
           
            if (App_Main_Frame.simulatorUI.getMechanismStatus("Update")){
                TimeUnit.MINUTES.sleep(3);
                return (short) Global_Vars.FAILURE;
            }

            Console.writeLogInfo("KPE/MCE SRV: RCV => (updateLabels) SUCCESS!");
            
            return getStatus;
           
        }catch(Exception ex){
            isError(ex, "KPE/MCE SRV: RCV => (updateLabels) FAIL!");
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
    }

    @Override
    public short ackRecommendedAction(int i, int i1, int i2, boolean bln) throws InvalidSessionIdException {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public short sendRecommendedAction(int i, int i1, int i2, String string) throws InvalidSessionIdException {
        try{
            Console.writeLogInfo("KPE/MCE SRV: PROC => (sendRecommendedAction) PARAM: (" + i1 + ") - (" + i2 +") - ("+ string +")");
            
            if (App_Main_Frame.simulatorUI.getMechanismStatus("Recommend")){
                TimeUnit.MINUTES.sleep(3);
                return (short) Global_Vars.FAILURE;
            }
            
            App_Main_Frame.simulatorUI.loadInfoToInferenceMsg(String.valueOf(i1), string);
            Global_Vars.getIncidentRecordID = String.valueOf(i1);
            Global_Vars.getIncidentRecordIPID = String.valueOf(i2);

            
            Console.writeLogInfo("KPE/MCE SRV: RCV => (sendRecommendedAction) SUCCESS!");
            
            return (short) Global_Vars.SUCCESS;
           
        }catch(Exception ex){
            isError(ex, "KPE/MCE SRV: RCV => (sendRecommendedAction) FAIL!");
            throw new UnsupportedOperationException("Not supported yet.");
        }
    }

    @Override
    public short sendPastTrafficData(int i, long l, TrafficData[] tds) throws InvalidSessionIdException {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public short sendCameraStatus(int i, String string, boolean bln) throws InvalidSessionIdException {
        try{
            Console.writeLogInfo("KPE/MCE SRV: PROC => (sendCameraStatus) PARAM: ("+string+"), SUCCESS!");
                                   
            if (App_Main_Frame.simulatorUI.getMechanismStatus("Camera")){
                TimeUnit.MINUTES.sleep(3);
                return (short) Global_Vars.FAILURE;
            }
            
            short getStatus = getKPEDBInfo.insertCameraStatusData(string, Integer.parseInt(String.valueOf(bln)));

            Console.writeLogInfo("KPE/MCE SRV: RCV => (sendCameraStatus) SUCCESS!");
            
            return getStatus;
           
        }catch(Exception ex){
            isError(ex, "KPE/MCE SRV: (sendCameraStatus) FAIL!");
            throw new UnsupportedOperationException("Not supported yet.");
        }
    }

    @Override
    public short sendBarriersStatus(int i, String string, int i1) throws InvalidSessionIdException {
        try{
               
            Console.writeLogInfo("KPE/MCE SRV: PROC => (sendBarriersStatus) PARAM: ("+string+")");
           
            if (App_Main_Frame.simulatorUI.getMechanismStatus("Barrier")){
                TimeUnit.MINUTES.sleep(3);
                return (short) Global_Vars.FAILURE;
            }
            
            short getStatus = getKPEDBInfo.insertBarrierStatusData(string, i1);
         
            Console.writeLogInfo("KPE/MCE SRV: RCV => (sendBarriersStatus) SUCCESS!");
            
            return getStatus;
           
        }catch(Exception ex){
            isError(ex, "KPE/MCE SRV: RCV => (sendBarriersStatus) FAIL!");
            throw new UnsupportedOperationException("Not supported yet.");
        }
    }

    @Override
    public short sendSignBoardStatus(int i, String string, boolean bln) throws InvalidSessionIdException {
        try{
            
            Console.writeLogInfo("KPE/MCE SRV: PROC => (sendSignBoardStatus) PARAM: ("+string+")");
            
            if (App_Main_Frame.simulatorUI.getMechanismStatus("SgnStatus")){
                TimeUnit.MINUTES.sleep(3);
                return (short) Global_Vars.FAILURE;
            }
            
            short getStatus = getKPEDBInfo.insertSignBoardStatusData(string, bln);

            
            Console.writeLogInfo("KPE/MCE SRV: RCV => (sendSignBoardStatus) SUCCESS!");
            
            return getStatus;
           
        }catch(Exception ex){
            isError(ex, "KPE/MCE SRV: RCV => (sendSignBoardStatus) FAIL!");
            throw new UnsupportedOperationException("Not supported yet.");
        }
    }

    @Override
    public short sendSignBoardDisplay(int i, String string, String string1, String string2) throws InvalidSessionIdException {
        try{
                        
            Console.writeLogInfo("KPE/MCE SRV: PROC => (sendSignBoardDisplay) PARAM: ("+string+")");
           
            if (App_Main_Frame.simulatorUI.getMechanismStatus("SgnDisplay")){
                TimeUnit.MINUTES.sleep(3);
                return (short) Global_Vars.FAILURE;
            }
            
            short getStatus = getKPEDBInfo.insertSignBoardDisplayData(string, string1, string2);

            
            Console.writeLogInfo("KPE/MCE SRV: RCV => (sendSignBoardDisplay) SUCCESS!");
            
            return getStatus;
           
        }catch(Exception ex){
            isError(ex, "KPE/MCE SRV: RCV => (sendSignBoardDisplay) FAIL!");
            throw new UnsupportedOperationException("Not supported yet.");
        }
    }

    @Override
    public short sendTravelTimeData(int i, long l, TravelTimeData[] ttds) throws InvalidSessionIdException {
        try{
            short getStatus = getKPEDBInfo.insertTravelTimeData(ttds);
            
            Console.writeLogInfo("KPE/MCE SRV: RCV => (sendTravelTimeData) SUCCESS!");
           
            return getStatus;
           
        }catch(Exception ex){
            isError(ex, "KPE/MCE SRV: RCV => (sendTravelTimeData) FAIL!");
            throw new UnsupportedOperationException("Not supported yet.");
        }
    }

    @Override
    public short sendTrafficData(int i, long l, TrafficData[] tds) throws InvalidSessionIdException {
        try{
            short getStatus = getKPEDBInfo.insertTrafficData(tds);
            
            Console.writeLogInfo("KPE/MCE SRV: RCV => (sendTrafficData) SUCCESS!");
           
            return getStatus;
           
        }catch(Exception ex){
            isError(ex, "KPE/MCE SRV: RCV => (sendTrafficData) FAIL!");
            throw new UnsupportedOperationException("Not supported yet.");
        }
    }

    @Override
    public short sendIncidentData(int i, IncidentData id) throws InvalidSessionIdException {
        try{
                        
            Console.writeLogInfo("KPE/MCE SRV: PROC => (sendIncidentData) PARAM: ("+ id.incidentID+")");
           
            if (App_Main_Frame.simulatorUI.getMechanismStatus("Incident")){
                TimeUnit.MINUTES.sleep(3);
            }
            
            String getIRStatement = getKPEDBInfo.insertIR(id, false);
            
            Console.writeLogInfo(getIRStatement);
            
            dbInstance.InsertOracleData(getIRStatement);
            
            Console.writeLogInfo("KPE/MCE SRV: RCV => (sendIncidentData) SUCCESS!");
            
            return (short) Global_Vars.SUCCESS;
           
        }catch(Exception ex){
            isError(ex, "KPE/MCE SRV: RCV => (sendIncidentData) FAIL!");
            throw new UnsupportedOperationException("Not supported yet.");
        }
    }

    /**
     * Logout API
     * @param i Session ID
     * @throws InvalidSessionIdException 
     */
    @Override
    public void logout(int i) throws InvalidSessionIdException {
        Console.writeLogInfo("KPE/MCE SRV: RCV => (logout) SUCCESS!");
    }

    /**
     * Login API
     * @param string    Username
     * @param string1   Password
     * @return integer  Session ID
     * @throws AuthenticationFAILedException 
     */
    @Override
    public int login(String string, String string1) throws AuthenticationFailedException {
        
        try{           
            Console.writeLogInfo("KPE/MCE SRV: PROC => (login) PARAM: ("+ string+","+string1+")");
            
            Global_Vars.IT_KPE_MCE_CLIENT_SESSION_ID = App_Properties.generateSessionID();
            
            String getUsername = (App_Properties.getDBValue("ExtUserID".toUpperCase(),
                    App_Properties.getProjectIndex("KPE_MCE")).trim());

            String getPassword = (App_Properties.getDBValue("ExtPassword".toUpperCase(),
                    App_Properties.getProjectIndex("KPE_MCE")).trim());

            if (!((getUsername.equals(string)) && (getPassword.equals(string1)))){
                Console.writeLogInfo("KPE/MCE SRV: RCV => (login) FAIL!");
                throw new UnsupportedOperationException("Not supported yet.");
            }else{
                Integer getServerSessionID = Integer.parseInt(String.valueOf(Global_Vars.IT_KPE_MCE_CLIENT_SESSION_ID));
                Console.writeLogInfo("KPE/MCE SRV: RCV => (login) SUCCESS! Session ID = "+getServerSessionID);
                return getServerSessionID;
            }         
            
        }catch(Exception ex){
            isError(ex, "KPE/MCE SRV: RCV => (login) FAIL!");
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
    }

    @Override
    public short sendSignBoardDisplayImage(int i, String string, byte[] bytes) throws InvalidSessionIdException {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public static void isError(Exception ex, String errMsg)
    {
        ex.printStackTrace();
        writeLog.error(errMsg + " " + ex.getMessage());
    }
    
}
