/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011
 *
 * DESCRIPTION: This contains the code for the EA Phase 2
 * DEVELOPER:   Harvy Torres
 * CREATED:     24 August 2012
 *
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization for the RP147 simulator
 * HLT           20/09/2013      Code refactoring for all modules
 *
 ***************************************************************************/
package com.simulator.connections.ea;


import com.simulator.base.CorbaStruct;
import com.simulator.base.OrbStruct;
import itransportEA.AuthenticationFailedException;
import itransportEA.EA_itransport_InterfaceHelper;
import itransportEA.InvalidSessionIdException;
import itransportEA.itransport_EA_Interface;
import itransportEA.itransport_EA_InterfaceHelper;
import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;
import org.omg.CORBA.UserException;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextPackage.CannotProceed;
import org.omg.CosNaming.NamingContextPackage.InvalidName;
import org.omg.CosNaming.NamingContextPackage.NotFound;
import org.omg.PortableServer.POA;

import system.properties.GlobalVariable;


/**
 * @author Harvy Torres
 *
 */
public class Corba {

    private static final CorbaClient CLIENT = new CorbaClient();

    private static ORB EA_ORB  = null;

    public static CorbaStruct EA_PROPS = null;

    public static OrbStruct EA_ORB_STRUCT = null;

    private static final Logger log = 
            Logger.getLogger(Corba.class.getName());

    public Corba(){
        log.info("EA Initializing System!");
    }

    /**
     * Starts engine
     * @throws Exception 
     */
    public static void startEngine() throws Exception{
        initEaConfig();
        log.info("EA Configuration Loaded!");

        initEAOrb();
        log.info("EA ORB Created!");

        initEaServer();
        log.info("EA Server Started!");

        initEaClient();
        log.info("EA Client Started!");

    }
    
    /**
     * Terminates engine
     */
    public static void terminateEngine(){
        EA_ORB_STRUCT.shutdownOrb(EA_ORB);
        CorbaClient._INTF = null;
    }

    /**
     * Initialize the ORB structure for EA
     * @throws Exception
     */
    public static void initEAOrb() throws Exception{
        EA_ORB_STRUCT = new OrbStruct(EA_PROPS.getSystemAddress(),
                        EA_PROPS.getSystemPort(),
                        EA_PROPS.getSystemOrbDefault(),
                        EA_PROPS.getSystemLicensePath(), false, null, null);

        EA_ORB =  EA_ORB_STRUCT.createOrb();
    }

    /**
     * Load EA Configuration
     *
     * @throws Exception
     */
    public static void initEaConfig() throws Exception{

        EA_PROPS = new CorbaStruct();

        EA_PROPS.setSystemAddress(
                GlobalVariable.APP_PROPS.getValue("EA_NAMESERVERADDRESS"));

        EA_PROPS.setSystemPort(
                GlobalVariable.APP_PROPS.getValue("EA_NAMESERVERPORT"));

        EA_PROPS.setSystemExtContextName(
                GlobalVariable.APP_PROPS.getValue("EA_EXTCONTEXTNAME"));

        EA_PROPS.setSystemIntContextName(
                 GlobalVariable.APP_PROPS.getValue("EA_INTTCONTEXTNAME"));

        EA_PROPS.setSystemOrbDefault(
                 GlobalVariable.APP_PROPS.getORBInitRef(
                         "EA_NAMESERVERADDRESS", "EA_NAMESERVERPORT"));

        EA_PROPS.setSystemLicensePath(
                GlobalVariable.APP_PROPS.getValue("EA_LICENSEDIR"));
    }

    /**
     * Initialize the CORBA Server Connection
     *
     * @param sysName
     * @throws UserException
     * @throws Exception
     */
    private static void initServerConn() throws UserException, Exception{

        POA child = null;
        POA root = null;

        /* Sets for the created POA */
        POA newChildPoa = EA_ORB_STRUCT.getMyPOA(
                        EA_PROPS.getSystemExtContextName(), EA_ORB, 
                                                                child, root);

        CorbaServer servant = new CorbaServer();

        byte[] ap_id = newChildPoa.activate_object(servant);

        itransport_EA_Interface ap = itransport_EA_InterfaceHelper.narrow(
                newChildPoa.id_to_reference(ap_id));

        NamingContextExt rootContext = EA_ORB_STRUCT.getNamingContext(EA_ORB);

        NameComponent[] ns_name = rootContext.to_name(
                EA_PROPS.getSystemExtContextName());

        EA_ORB_STRUCT.bindObject(rootContext, ns_name, 
                (org.omg.CORBA.Object) ap);

        newChildPoa.the_POAManager().activate();

        log.info("EA Corba Server Connection => Success!");

        EA_ORB_STRUCT.orbRun(EA_ORB);

        log.info("EA Server Connection Shutdown!");
    }


    /**
     * Initialize the CORBA Client Connection
     *
     * @param sysName
     * @throws InterruptedException
     * @throws UserException
     * @throws Exception
     */
    private static void initClientConn() throws InterruptedException {

        try{
            NamingContextExt contextName = EA_ORB_STRUCT.getNamingContext(EA_ORB);

            NameComponent[] nameComp = contextName.to_name(
                                                EA_PROPS.getSystemIntContextName());

            org.omg.CORBA.Object obj = contextName.resolve(nameComp);

            CorbaClient._INTF = EA_itransport_InterfaceHelper.narrow(obj);

            log.info("EA Corba Client Connection => Success!");

        }catch(CannotProceed ex){
            CorbaClient._INTF = null;
            log.error("CannotProceed "+ex.getStackTrace());
            TimeUnit.SECONDS.sleep(30);
        } catch (InvalidName ex) {
            CorbaClient._INTF = null;
            log.error("InvalidName "+ex.getStackTrace());
            TimeUnit.SECONDS.sleep(30);
        } catch (NotFound ex) {
            CorbaClient._INTF = null;
            log.error("NotFound "+ex.getStackTrace());
            TimeUnit.SECONDS.sleep(30);
        }

    }

    /**
     * Initialize EA Corba Client
     */
    public static void initEaClient(){
            new Thread(new Runnable() {
        @Override
        public void run() {
            
            int delay = 
                    Integer.parseInt(
                            GlobalVariable.APP_PROPS.getValue("EA_DELAY"));
            
            int ping_delay = 
                    Integer.parseInt(
                            GlobalVariable.APP_PROPS.getValue("EA_DELAY_PING"));
            
            CorbaSendingEa initSending = new CorbaSendingEa();
            
            try {

                boolean initInterface = true;

                while(true){

                        if(CorbaClient._INTF == null){
                                /* Initializes the Client Threading */
                            initClientConn();
                        }else{
                            if(GlobalVariable.APP_SESSION.
                                    getEA_CLIENT_ID() < 4){
                                GlobalVariable.APP_SESSION.
                                        setEA_CLIENT_ID(CLIENT.EA_ITPT_Login());

                                TimeUnit.SECONDS.sleep(delay);

                            }else if(
                                GlobalVariable.APP_SESSION.
                                        getEA_CLIENT_ID() > 4){
                                if (initInterface){

                                    initInterface = false;

                                    TimeUnit.SECONDS.sleep(delay);
                                    /* Initialization functionalities */

                                    CLIENT.EA_ITPT_TechAlarm_Pending();
                                    TimeUnit.SECONDS.sleep(delay);
                                    
                                    log.info("Technical Alarm Initialized!");

                                    CLIENT.EA_ITPT_TrafficAlert_Pending();
                                    TimeUnit.SECONDS.sleep(delay);

                                    log.info("Traffic Alert Initialized!");
                                    
                                    CLIENT.EA_ITPT_Equip_Status_InitialAll();
                                    TimeUnit.SECONDS.sleep(delay);

                                    log.info("Equipment Status Initialized!");
                                    
                                    CLIENT.EA_ITPT_VMSMessage_InitialAll();
                                    TimeUnit.SECONDS.sleep(delay);

                                    log.info("VMS Message Initialized!");
                                    
                                    CLIENT.EA_ITPT_End_Of_InitialSending();

                                    log.info("End of Initialization!");
                                    
                                    GlobalVariable.APP_SESSION.
                                            setTHREAD_1_MIN(true);
                                    
                                    initSending.THREAD_1_MIN();
                                    
                                    GlobalVariable.APP_SESSION.
                                            setTHREAD_5_MIN(true);
                                    
                                    initSending.THREAD_5_MIN();
                                    
                                    GlobalVariable.APP_SESSION.
                                            setTHREAD_10_SEC(true);

                                    initSending.THREAD_10_SEC();
                                }

                                CLIENT.EA_ITPT_Ping();

                                if(!GlobalVariable.APP_SESSION.
                                        isTHREAD_10_SEC()){
                                    GlobalVariable.APP_SESSION.
                                            setTHREAD_10_SEC(true);
                                    initSending.THREAD_10_SEC();
                                }
                                
                                if(!GlobalVariable.APP_SESSION.
                                        isTHREAD_1_MIN()){
                                    GlobalVariable.APP_SESSION.
                                            setTHREAD_1_MIN(true);
                                    initSending.THREAD_1_MIN();
                                }
                                
                                if(!GlobalVariable.APP_SESSION.
                                        isTHREAD_5_MIN()){
                                    GlobalVariable.APP_SESSION.
                                            setTHREAD_5_MIN(true);
                                    initSending.THREAD_5_MIN();
                                }
                                
                                TimeUnit.SECONDS.sleep(ping_delay);
                            }
                        }
                }

            } catch (InterruptedException e) {
                CorbaClient._INTF = null;
                log.info("InterruptedException: "+e.getStackTrace());
            } catch (AuthenticationFailedException e) {
                CorbaClient._INTF = null;
                log.info("AuthenticationFailedException: "+e.getStackTrace());
            } catch (InvalidSessionIdException e) {
                CorbaClient._INTF = null;
                log.info("InvalidSessionIdException: "+e.getStackTrace());
            }
        }
      }).start();
    }

    /**
     * Initialize EA Corba Server
     */
    public static synchronized void initEaServer(){
        new Thread(new Runnable() {
            @Override
            public void run() {
              try {
                /* Initializes the Server Threading */
                initServerConn();
              } catch (Exception e) {
                log.info("EA Server Corba Connection Thread => "
                        +e.getStackTrace());
              }
            }
        }).start();
    }

}
