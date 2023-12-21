/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package system.events;

import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import system.properties.App_Properties;
import system.properties.Corba_Properties;
import system.properties.Global_Vars;
import system.ui.App_Main_Frame;


public class ApplicationThreads {

    /* Log Constant for System Application */
    public final static Logger writeLog = Logger.getLogger("SystemApplicationLog");
          
    public static void init_ea_orb_thread()
    {
      new Thread(new Runnable() {
          @Override
        public void run() {
            try {
                
                Corba_Properties.initOrbStruct("EA");
                
                /* Starts the Sequencer for the CORBA ORB Connection*/
                init_ea_client_thread();

                /* Initializes the Server Threading */
                init_ea_server_thread();

            } catch (Exception e) {

                writeLog.error("ERROR init_ea_orb_thread: "+e.getMessage());

            }
        }
      }).start();
    }
    
    public static void init_st_orb_thread()
    {
      new Thread(new Runnable() {
          @Override
        public void run() {
            try {

                Corba_Properties.initOrbStruct("ST");
                
                /* Starts the Sequencer for the CORBA ORB Connection*/
                init_st_client_thread();

                /* Initializes the Server Threading */
                init_st_server_thread();

            } catch (Exception e) {

                writeLog.error("ERROR init_st_orb_thread: "+e.getMessage());

            }
        }
      }).start();
    }
        
    public static void init_kpe_mce_orb_thread()
    {
      new Thread(new Runnable() {
          @Override
        public void run() {
            try {
                
                /* Starts the Sequencer for the CORBA ORB Connection*/
                init_kpe_mce_client_thread();
                
                Corba_Properties.initOrbStruct("KPE_MCE");
                
                /* Initializes the Server Threading */
                init_kpe_mce_server_thread();

            } catch (Exception e) {

                writeLog.error("ERROR init_KPE_MCE_orb_thread: "+e.getMessage());

            }
        }
      }).start();
    }
        

    /***
     * EA: Initialize how the client will do the connection and do authentication. 
     * Once connection has been established, the tread still continues to run waiting for 
     * users input upon selecting the CORBA clients functions
     */
     public static void init_ea_client_thread()
     {
       new Thread(new Runnable() {
           @Override
         public void run() {

                while(true){

                    try {

                        if (Global_Vars.OBJ_EA_INTERFACE == null){
                            
                            Console.writeLogInfo("Starting EA Client Thread...");
                            
                            SimulateConnection.seq_system_ea_corba_client_connection();

                        } else {

                                try{

                                    /* Checks the Session ID if it is valid then ping once confirmed */
                                    if (Global_Vars.EA_IT_CLIENT_SESSION_ID <= 4){

                                        EAClientAPI.AuthenticateEA();
                                        
                                        set_sleep_mode(2000);
                                        
                                        if (Global_Vars.EA_IT_CLIENT_SESSION_ID > 4){
                                            EAClientAPI.send_TrafficAlert_Pending();

                                            EAClientAPI.send_Tech_Alarm_Pending();

                                            EAClientAPI.send_Equip_Status_InitialAll();

                                            EAClientAPI.send_VMSMessage_InitialAll();

                                            EAClientAPI.send_End_Of_InitialSending();
                                            
                                            App_Main_Frame.simulatorUI.setInternalFrame(true, 1);
                                        }

                                    }else if (Global_Vars.EA_IT_CLIENT_SESSION_ID > 4){
                                        App_Main_Frame.simulatorUI.enableMenuItem("jMenuItem2", true);
                                        
                                        EAClientAPI.instancePing();
                                        
                                        set_sleep_mode(30000);
                                    }

                                }catch (Exception ex){
        
                                     writeLog.error("EA Authenticating Failed. Retrying... ");
                                     
                                     App_Main_Frame.simulatorUI.setInternalFrame(false, 1);
                                     
                                     EAClientAPI.InitClientSession();
                                     
                                     set_sleep_mode(1000);
                                }
                        }

                } catch (Exception e) {

                    EAClientAPI.InitClientORB();
                    EAClientAPI.InitClientSession();
                    App_Main_Frame.simulatorUI.setInternalFrame(false, 1);
                    writeLog.error("EA Authenticating Failed. Retrying... ");
                    set_sleep_mode(1000);
                }

                if (Global_Vars.EA_ITPT_CLIENT_TERMINATED == true){
                    EAClientAPI.InitClientORB();
                    EAClientAPI.InitClientSession();
                    App_Main_Frame.simulatorUI.setInternalFrame(false, 1);
                    Console.writeLogInfo("EA Client Deactivated");
                    break;
                }
            }
         }
       }).start();
     }
    
    /***
     * ST: Initialize how the client will do the connection and do authentication. 
     * Once connection has been established, the tread still continues to run waiting for 
     * users input upon selecting the CORBA clients functions
     */
     public static void init_st_client_thread()
     {
       new Thread(new Runnable() {
           @Override
         public void run() {

                while(true){

                    try {

                        if (Global_Vars.OBJ_ST_INTERFACE == null){
                            
                            Console.writeLogInfo("Starting ITPMS Client Thread...");
                            
                            SimulateConnection.seq_system_st_corba_client_connection();

                        } else {

                                try{

                                    /* Checks the Session ID if it is valid then ping once confirmed */
                                    if (Global_Vars.ST_IT_CLIENT_SESSION_ID <= 4){

                                        STClientAPI.AuthenticateST();
                                        
                                        set_sleep_mode(2000);
                                        
                                        App_Main_Frame.simulatorUI.setInternalFrame(true, 2);

                                    }else if (Global_Vars.ST_IT_CLIENT_SESSION_ID > 4){
                                        App_Main_Frame.simulatorUI.enableMenuItem("jMenuItem4", true);
                                        
                                        STClientAPI.instancePing();
                                        
                                        set_sleep_mode(30000);
                                    }

                                }catch (Exception ex){
        
                                     writeLog.error("ITPMS Authenticating Failed. Retrying... ");
                                     App_Main_Frame.simulatorUI.setInternalFrame(false, 2);
                                     STClientAPI.InitClientSession();
                                     set_sleep_mode(1000);
                                }
                        }

                } catch (Exception e) {

                    STClientAPI.InitClientORB();
                    STClientAPI.InitClientSession();
                    App_Main_Frame.simulatorUI.setInternalFrame(false, 2);
                    writeLog.error("ITPMS Authenticating Failed. Retrying... ");
                    set_sleep_mode(1000);
                }

                if (Global_Vars.ST_ITPT_CLIENT_TERMINATED == true){
                    STClientAPI.InitClientORB();
                    STClientAPI.InitClientSession();
                    App_Main_Frame.simulatorUI.setInternalFrame(false, 2);
                    break;
                }
            }
         }
       }).start();
     }

     
    /***
     * KPE_MCE: Initialize how the client will do the connection and do authentication. 
     * Once connection has been established, the tread still continues to run waiting for 
     * users input upon selecting the CORBA clients functions
     */
     public static void init_kpe_mce_client_thread()
     {
       new Thread(new Runnable() {
           @Override
         public void run() {

                while(true){

                    try {

                        if (Global_Vars.OBJ_KPE_MCE_INTERFACE == null){
                            
                            Console.writeLogInfo("Starting KPE_MCE Client Thread...");
                            
                            SimulateConnection.seq_system_KPE_MCE_corba_client_connection();

                        } else {

                                try{

                                    /* Checks the Session ID if it is valid then ping once confirmed */
                                    if (Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID <= 4){

                                        boolean getAuthentication = KPEClientAPI.AuthenticateKPE_MCE();
                                        
                                        set_sleep_mode(10000);
                                        
                                        if(getAuthentication){
                                            //seq_system_initial_data_sending();
                                            App_Main_Frame.simulatorUI.setInternalFrame(true, 3);
                                            App_Main_Frame.simulatorUI.enableMenuItem("jMenuItem5", true);

                                            Console.writeLogInfo("KPE/MCE CLNT: Authenticating KPE_MCE to ITransport Success!");
                                            
                                            if (App_Properties.getDBValue("AUTOSENDDATA".toUpperCase(),App_Properties.getProjectIndex("KPE_MCE")).trim().contains("1")){
                                                KPEClientAPI.sendAllBarriersStatus();
                                                set_sleep_mode(500);
                                                KPEClientAPI.sendAllCameraStatus();
                                                set_sleep_mode(500);
                                                KPEClientAPI.sendAllSignBoardStatus();
                                                set_sleep_mode(500);
                                                KPEClientAPI.sendAllSignBoardDisplay();
//                                                set_sleep_mode(500);
//                                                KPEClientAPI.sendAllIncidentData();
                                                set_sleep_mode(500);
                                                KPEClientAPI.sendAllSignBoardDisplayImage();
                                                set_sleep_mode(500);
                                                KPEClientAPI.sendPastTrafficData();
                                                set_sleep_mode(500);
                                                KPEClientAPI.sendTrafficData();
                                                set_sleep_mode(500);
                                                KPEClientAPI.sendTravelTimeData(); 
                                            }
                                           
                                        }else{
                                            Console.writeLogInfo("KPE/MCE CLNT: Authenticating KPE_MCE to ITransport Failed!");
                                        }

                                    }else if (Global_Vars.KPE_MCE_IT_CLIENT_SESSION_ID > 4){
                                        //App_Main_Frame.simulatorUI.enableMenuItem("jMenuItem5", true);
                                        //set_sleep_mode(30000);
                                        if (App_Properties.getDBValue("AUTOSENDDATA".toUpperCase(),App_Properties.getProjectIndex("KPE_MCE")).trim().contains("1")){
                                            TimeUnit.MINUTES.sleep(1);
                                            KPEClientAPI.sendTrafficData();
                                            KPEClientAPI.sendTravelTimeData();
                                        }else{
                                            set_sleep_mode(30000);
                                        }
                                         
                                    }

                                }catch (Exception ex){
                                     writeLog.error("KPE/MCE CLNT: Authenticating Failed. Retrying... ");
                                     KPEClientAPI.InitClientSession();
                                     App_Main_Frame.simulatorUI.setInternalFrame(false, 3);
                                     set_sleep_mode(1000);
                                }
                        }

                } catch (Exception e) {

                    KPEClientAPI.InitClientORB();
                    KPEClientAPI.InitClientSession();
                    App_Main_Frame.simulatorUI.setInternalFrame(false, 3);
                    writeLog.error("KPE/MCE CLNT: Authenticating Failed. Retrying... ");
                    set_sleep_mode(1000);
                }

                if (Global_Vars.KPE_MCE_ITPT_CLIENT_TERMINATED == true){
                    KPEClientAPI.InitClientORB();
                    KPEClientAPI.InitClientSession();
                    App_Main_Frame.simulatorUI.setInternalFrame(false, 3);
                    break;
                }
            }
         }
       }).start();
     }
          
    /**
     * Initialize the server for request from the EA Interface and respond to the request. 
     * System will be initialize prior waiting for the request
     */
    public static void init_ea_server_thread()
    {
      new Thread(new Runnable() {
          @Override
        public void run() {
            try {
                Console.writeLogInfo("Starting EA Server Thread...");
                SimulateConnection.seq_system_ea_corba_server_connection();
            } catch (Exception e) {
                writeLog.error("EA Server Error: "+e.getMessage());
            }
        }
      }).start();
    }
     
    /**
     * Initialize the server for request from the ITPMS Interface and respond to the request. 
     * System will be initialize prior waiting for the request
     */
    public static void init_st_server_thread()
    {
      new Thread(new Runnable() {
          @Override
        public void run() {
            try {
                
                Console.writeLogInfo("Starting ITPMS Server Thread...");
                SimulateConnection.seq_system_st_corba_server_connection();

            } catch (Exception e) {
                writeLog.error("ITPMS Server Error: "+e.getMessage());
            }
        }
      }).start();
    }
    
    /**
     * Initialize the server for request from the KPE_MCE Interface and respond to the request. 
     * System will be initialize prior waiting for the request
     */
    public static void init_kpe_mce_server_thread()
    {
      new Thread(new Runnable() {
          @Override
        public void run() {
            try {
                Console.writeLogInfo("Starting KPE_MCE Server Thread...");
                SimulateConnection.seq_system_KPE_MCE_corba_server_connection();
            } catch (Exception e) {
                writeLog.error("KPE_MCE Server Error: "+e.getLocalizedMessage());
            }
        }
      }).start();
    }
    
    /**
     * Sets the sleep mode
     */
    public static void set_sleep_mode(long sleepTime){
      try {
        Thread.sleep(sleepTime);
      } catch (InterruptedException e) {
      }
    }
 
}
