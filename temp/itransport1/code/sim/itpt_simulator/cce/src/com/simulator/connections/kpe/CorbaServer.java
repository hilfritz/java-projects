/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011
 *
 * DESCRIPTION: This class contains the threading for EA
 * DEVELOPER:   Harvy Torres
 * CREATED:     24 August 2012
 *
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization for the RP147 simulator
 * HLT           20/09/2013      Code refactoring for all modules
 *
 ***************************************************************************/

package com.simulator.connections.kpe;

import ITransportKPE.AuthenticationFailedException;
import ITransportKPE.ITransport_KPE_InterfacePOA;
import ITransportKPE.IncidentData;
import ITransportKPE.InvalidSessionIdException;
import ITransportKPE.LabelData;
import ITransportKPE.TrafficData;
import ITransportKPE.TravelTimeData;
import org.apache.log4j.Logger;
import system.properties.GlobalVariable;

/**
 *
 * @author htorres
 */
public class CorbaServer extends ITransport_KPE_InterfacePOA {

    private final Logger log = 
            Logger.getLogger(CorbaClient.class.getName());
    
    @Override
    public short sendSignBoardDisplayImage(int i, String string, byte[] bytes) 
            throws InvalidSessionIdException {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public short updateLabels(int i, short s, LabelData[] lds) 
            throws InvalidSessionIdException {

        log.info("ITPT_KPE_Labels Completed!");
        
        log.debug("Label Category: "+s);
        for(LabelData label:lds){
            log.debug(label);
        }
        
        return 0;
    }

    /**
     * Acknowledge Recommend Action and not used
     * @param i
     * @param i1
     * @param i2
     * @param bln
     * @return
     * @throws InvalidSessionIdException 
     */
    @Override
    public short ackRecommendedAction(int i, int i1, int i2, boolean bln) 
            throws InvalidSessionIdException {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    /**
     * Send Recommend Action
     * @param i
     * @param i1
     * @param i2
     * @param string
     * @return
     * @throws InvalidSessionIdException 
     */
    @Override
    public short sendRecommendedAction(int i, int i1, int i2, String string) 
            throws InvalidSessionIdException {

        log.info("ITPT_KPE_Send_Recommend_Action Completed!");
        
        CorbaClient sendCmd = new CorbaClient();
        sendCmd._INTF.ackRecommendedAction(
                (int)GlobalVariable.APP_SESSION.getKPE_CLIENT_ID(),
                i1, i2, true);
        
        log.info("KPE_ITPT_Ack_Recommend_Action Completed!");
        return 0;
    }

    /**
     * Past Traffic Data and not used
     * @param i
     * @param l
     * @param tds
     * @return
     * @throws InvalidSessionIdException 
     */
    @Override
    public short sendPastTrafficData(int i, long l, TrafficData[] tds) 
            throws InvalidSessionIdException {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    /**
     * Camera status from i-transport
     * @param i
     * @param string
     * @param bln
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public short sendCameraStatus(int i, String string, boolean bln) 
            throws InvalidSessionIdException {

        log.info("ITPT_KPE_Camera_Status Completed!");
        log.debug("Equipment ID: "+string+", Status: "+bln);
        return 0;
    }

    /**
     * Barrier Status
     * @param i
     * @param string
     * @param i1
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public short sendBarriersStatus(int i, String string, int i1) 
            throws InvalidSessionIdException {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    /**
     * Sign board status
     * @param i
     * @param string
     * @param bln
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public short sendSignBoardStatus(int i, String string, boolean bln) 
            throws InvalidSessionIdException {

        log.info("ITPT_KPE_Sign_Board_Status Completed!");
        log.debug("Equipment ID: "+string+", Status: "+bln);
        return 0;
    }

    /**
     * Sign board display 
     * @param i
     * @param string
     * @param string1
     * @param string2
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public short sendSignBoardDisplay(int i, String string, String string1, 
            String string2) throws InvalidSessionIdException {

        log.info("ITPT_KPE_Sign_Board_Display Completed!");
        log.debug("Equipment ID: "+string+", BitmapDisplay: "+string1
                +", TextDisplay: "+string2);
        return 0;
    }

    /**
     * Travel time 
     * @param i
     * @param l
     * @param ttds
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public short sendTravelTimeData(int i, long l, TravelTimeData[] ttds) 
            throws InvalidSessionIdException {

        log.info("ITPT_KPE_Travel_Time Completed!");
        log.debug(ttds);
        return 0;
    }

    /**
     * Traffic data
     * @param i
     * @param l
     * @param tds
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public short sendTrafficData(int i, long l, TrafficData[] tds) 
            throws InvalidSessionIdException {

        log.info("ITPT_KPE_Traffic_Data Completed!");
        log.debug(tds);
        return 0;
    }

    /**
     * Incident data
     * @param i
     * @param id
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public short sendIncidentData(int i, IncidentData id) 
            throws InvalidSessionIdException {
        
        log.info("ITPT_KPE_IR Completed!");
        log.debug(id);
        return 0;
    }

    /**
     * Logout
     * @param i
     * @throws InvalidSessionIdException 
     */
    @Override
    public void logout(int i) throws InvalidSessionIdException {
        
        GlobalVariable.APP_SESSION.setKPE_SERVER_ID(0);
        
        log.info("ITPT_KPE_Logout Completed!");
    }

    /**
     * Login
     * @param string
     * @param string1
     * @return
     * @throws AuthenticationFailedException 
     */
    @Override
    public int login(String string, String string1) 
            throws AuthenticationFailedException {
        
        if(!((GlobalVariable.APP_PROPS.
                getValue("KPE_INTUSERID").equals(string)) &&
                (GlobalVariable.APP_PROPS.
                        getValue("KPE_INTPASSWORD").equals(string1)))){
            throw new AuthenticationFailedException();
        }
        
        GlobalVariable.APP_SESSION.setKPE_SERVER_ID(
                GlobalVariable.APP_PROPS.createSessionId());
        
        log.info("ITPT_KPE_Login Completed! Session ID="+
                GlobalVariable.APP_SESSION.getKPE_SERVER_ID());
        
        return (int)GlobalVariable.APP_SESSION.getEA_SERVER_ID();
    }
    
    /**
     * Checks server session id
     * @param i
     * @return checking
     */
    private boolean ITPT_KPE_Check_Session(int i){
        return ((int) GlobalVariable.APP_SESSION.getKPE_SERVER_ID() == i);
    }

}
