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
 * HLT           20/05/2014      ID#0001: Updated the THREAD_RUN_EA to remove 
 *                                CorbaClient null and add sleep time
 *
 ***************************************************************************/

package com.simulator.connections.ea;

import com.simulator.api.EquipStatus;
import itransportEA.InvalidSessionIdException;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import org.apache.log4j.Logger;
import system.properties.GlobalVariable;

/**
 *
 * @author qtp_alm
 */
public class CorbaSendingEa {
    
    private static final Logger log = 
        Logger.getLogger(EquipStatus.class.getName());
    
    public CorbaSendingEa(){
        log.info("Initializing the Corba Sending structure...");
    }
    
    /**
     * Starts 1 minute thread sending
     */
    public void THREAD_1_MIN(){
        new Thread(new Runnable() {
            @Override
            public void run() {
                while(GlobalVariable.APP_SESSION.isTHREAD_1_MIN()){
                    try{
                        TimeUnit.MINUTES.sleep(1);

                        CorbaClient client = new CorbaClient();

                        client.EA_ITPT_Traffic_Measure("1");

                        client.EA_ITPT_TravelTime_Update("1");

                    }catch(InterruptedException e){
                        log.error("InterruptedException: "+e.getStackTrace());
                    } catch (InvalidSessionIdException e) {
                        log.error("InvalidSessionIdException: "+e.getStackTrace());
                        GlobalVariable.APP_SESSION.setTHREAD_1_MIN(false);
                        break;
                    }
                }
            }
        }).start();
    }
    
    /**
     * Starts 5 minutes thread sending
     */
    public void THREAD_5_MIN(){
        new Thread(new Runnable() {
            @Override
            public void run() {
                while(GlobalVariable.APP_SESSION.isTHREAD_5_MIN()){
                    try{
                        TimeUnit.MINUTES.sleep(5);

                        CorbaClient client = new CorbaClient();

                        client.EA_ITPT_Traffic_Measure("5");

                        client.EA_ITPT_TravelTime_Update("5");

                    }catch(InterruptedException e){
                        log.error("InterruptedException: "+e.getStackTrace());
                    } catch (InvalidSessionIdException e) {
                        log.error("InvalidSessionIdException: "+e.getStackTrace());
                        GlobalVariable.APP_SESSION.setTHREAD_5_MIN(false);
                        break;
                    }
                }
            }
        }).start();
    }
    
    /**
     * Starts 10 seconds thread sending
     */
    public void THREAD_10_SEC(){
        new Thread(new Runnable() {
            @Override
            public void run() {
                while(GlobalVariable.APP_SESSION.isTHREAD_10_SEC()){
                    try{
                        TimeUnit.SECONDS.sleep(10);

                        CorbaClient client = new CorbaClient();

                        client.EA_ITPT_PGSCarparkData_Set();

                    }catch(InterruptedException e){
                        log.error("InterruptedException: "+e.getStackTrace());
                    } catch (InvalidSessionIdException e) {
                        log.error("InvalidSessionIdException: "+e.getStackTrace());
                        GlobalVariable.APP_SESSION.setTHREAD_10_SEC(false);
                        break;
                    }
                }
            }
        }).start();
    }
    
    /**
     * Thread to start EA
     */
    public void THREAD_RUN_EA(){
        new Thread(new Runnable() {
            @Override
            public void run() {
                while(true){
                    try{
                        if(!GlobalVariable.APP_SESSION.isEA_SESSION()){
                            GlobalVariable.APP_SESSION.setEA_SESSION(true);
                            if(CorbaClient._INTF == null){
                                Corba.startEngine();
                            }
                        }
                        TimeUnit.MINUTES.sleep(1);
                    }catch(InterruptedException e){
                        GlobalVariable.APP_SESSION.setEA_SESSION(false);
                        log.error("InterruptedException: "+e.getStackTrace());
                    } catch (Exception e) {
                        GlobalVariable.APP_SESSION.setEA_SESSION(false);
                        log.error("Exception: "+e.getStackTrace());
                    } 
                    // ID#0001
                    try {
                        TimeUnit.MINUTES.sleep(1);
                    } catch (InterruptedException ex) {
                        java.util.logging.Logger.getLogger(
                                CorbaSendingEa.class.getName()).
                                log(Level.SEVERE, null, ex);
                    }
                }
            }
        }).start();
    }
    
}
