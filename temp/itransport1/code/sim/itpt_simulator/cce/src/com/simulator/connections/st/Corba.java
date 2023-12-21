/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011
 *
 * DESCRIPTION: This contains the code for the ST Phase 2
 * DEVELOPER:   Harvy Torres
 * CRSTTED:     24 August 2012
 *
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization for the RP147 simulator
 * HLT           20/09/2013      Code refactoring for all modules
 *
 ***************************************************************************/
package com.simulator.connections.st;


import com.simulator.base.CorbaStruct;
import com.simulator.base.OrbStruct;
import itransportITPMS.ITPMS_itransport_InterfaceHelper;
import itransportITPMS.InvalidSessionIdException;
import itransportITPMS.itransport_ITPMS_Interface;
import itransportITPMS.itransport_ITPMS_InterfaceHelper;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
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

    private static ORB ST_ORB  = null;

    public static CorbaStruct ST_PROPS = null;

    public static OrbStruct ST_ORB_STRUCT = null;

    private static final Logger log = 
            Logger.getLogger(Corba.class.getName());

    public Corba(){
        log.info("ST Initializing System!");
    }

    /**
     * Starts engine
     * @throws Exception 
     */
    public static void startEngine() throws Exception{
        initStConfig();
        log.info("ST Configuration Loaded!");

        initSTOrb();
        log.info("ST ORB Created!");

        initStServer();
        log.info("ST Server Started!");

        initStClient();
        log.info("ST Client Started!");

    }
    
    /**
     * Terminates engine
     */
    public static void terminateEngine(){
        log.info("Restarting ST Client!");
        GlobalVariable.APP_SESSION.setTHREAD_1_MIN(false);
        GlobalVariable.APP_SESSION.setTHREAD_5_MIN(false);
        ST_ORB_STRUCT.shutdownOrb(ST_ORB);
        CorbaClient._INTF = null;
        try {
            startEngine();
        } catch (Exception ex) {
            ex.printStackTrace();
            java.util.logging.Logger.getLogger(Corba.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Initialize the ORB structure for ST
     * @throws Exception
     */
    public static void initSTOrb() throws Exception{
        ST_ORB_STRUCT = new OrbStruct(ST_PROPS.getSystemAddress(),
                        ST_PROPS.getSystemPort(),
                        ST_PROPS.getSystemOrbDefault(),
                        ST_PROPS.getSystemLicensePath(), false, null, null);

        ST_ORB =  ST_ORB_STRUCT.createOrb();
    }

    /**
     * Load ST Configuration
     *
     * @throws Exception
     */
    public static void initStConfig() throws Exception{

        ST_PROPS = new CorbaStruct();

        ST_PROPS.setSystemAddress(
                GlobalVariable.APP_PROPS.getValue("ST_NAMESERVERADDRESS"));

        ST_PROPS.setSystemPort(
                GlobalVariable.APP_PROPS.getValue("ST_NAMESERVERPORT"));

        ST_PROPS.setSystemExtContextName(
                GlobalVariable.APP_PROPS.getValue("ST_EXTCONTEXTNAME"));

        ST_PROPS.setSystemIntContextName(
                 GlobalVariable.APP_PROPS.getValue("ST_INTTCONTEXTNAME"));

        ST_PROPS.setSystemOrbDefault(
                 GlobalVariable.APP_PROPS.getORBInitRef(
                         "ST_NAMESERVERADDRESS", "ST_NAMESERVERPORT"));

        ST_PROPS.setSystemLicensePath(
                GlobalVariable.APP_PROPS.getValue("ST_LICENSEDIR"));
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
        POA newChildPoa = ST_ORB_STRUCT.getMyPOA(
                        ST_PROPS.getSystemExtContextName(), ST_ORB, 
                child, root);

        CorbaServer servant = new CorbaServer();

        byte[] ap_id = newChildPoa.activate_object(servant);

        itransport_ITPMS_Interface ap = itransport_ITPMS_InterfaceHelper.
                narrow(newChildPoa.id_to_reference(ap_id));

        NamingContextExt rootContext = ST_ORB_STRUCT.getNamingContext(ST_ORB);

        NameComponent[] ns_name = rootContext.to_name(ST_PROPS.
                getSystemExtContextName());

        ST_ORB_STRUCT.bindObject(rootContext, ns_name, 
                (org.omg.CORBA.Object) ap);

        newChildPoa.the_POAManager().activate();

        log.info("ST Corba Server Connection => Success!");

        ST_ORB_STRUCT.orbRun(ST_ORB);

        log.info("ST Server Connection Shutdown!");
    }


    /**
     * Initialize the CORBA Client Connection
     * @param sysName
     * @throws InterruptedException
     * @throws UserException
     * @throws Exception
     */
    private static void initClientConn() throws InterruptedException {

        try{
            NamingContextExt contextName = 
                    ST_ORB_STRUCT.getNamingContext(ST_ORB);

            NameComponent[] nameComp = contextName.to_name(
                                            ST_PROPS.getSystemIntContextName());

            org.omg.CORBA.Object obj = contextName.resolve(nameComp);

            CorbaClient._INTF = ITPMS_itransport_InterfaceHelper.narrow(obj);

            log.info("ST Corba Client Connection => Success!");

        }catch(CannotProceed e){
            CorbaClient._INTF = null;
            log.error("CannotProceed... "+e.getStackTrace());
            TimeUnit.SECONDS.sleep(30);
        } catch (InvalidName e) {
            CorbaClient._INTF = null;
            log.error("InvalidName...  "+e.getStackTrace());
            TimeUnit.SECONDS.sleep(30);
        } catch (NotFound e) {
            CorbaClient._INTF = null;
            log.error("NotFound...  "+e.getStackTrace());
            TimeUnit.SECONDS.sleep(30);
        }

    }

    /**
     * Initialize ST Corba Client
     */
    public static void initStClient(){
            new Thread(new Runnable() {
        @Override
        public void run() {
            
            int delay = 
                    Integer.parseInt(
                            GlobalVariable.APP_PROPS.getValue("ST_DELAY"));
            
            int ping_delay = 
                    Integer.parseInt(
                            GlobalVariable.APP_PROPS.getValue("ST_DELAY_PING"));
            
            CorbaSendingSt initSending = new CorbaSendingSt();
            
            try {

                boolean initInterface = true;

                while(true){

                    if(CorbaClient._INTF == null){
                            /* Initializes the Client Threading */
                        initClientConn();
                    }else{
                        if(GlobalVariable.APP_SESSION.getST_CLIENT_ID() < 4){
                            GlobalVariable.APP_SESSION.
                                    setST_CLIENT_ID(CLIENT.ST_ITPT_Login());

                            TimeUnit.SECONDS.sleep(delay);

                        }else if(GlobalVariable.APP_SESSION.
                                                       getST_CLIENT_ID() > 4){
                            
                            if (initInterface){

                                initInterface = false;

                                TimeUnit.SECONDS.sleep(delay);
                                /* Initialization functionalities */

                                CLIENT.ST_ITPT_TechAlarm_Pending();
                                TimeUnit.SECONDS.sleep(delay);

                                log.info("Technical Alarm Initialized!");

                                CLIENT.ST_ITPT_TrafficAlert_Pending();
                                TimeUnit.SECONDS.sleep(delay);

                                log.info("Traffic Alert Initialized!");

                                CLIENT.ST_ITPT_Equip_Status_InitialAll();
                                TimeUnit.SECONDS.sleep(delay);

                                log.info("Equipment Status Initialized!");
                                
                                CLIENT.ST_ITPT_Plant_Reading();
                                TimeUnit.SECONDS.sleep(delay);

                                log.info("Plant Reading Initialized!");
                                
                                CLIENT.ST_ITPT_End_Of_InitialSending();

                                log.info("End of Initialization!");

                                GlobalVariable.APP_SESSION.
                                        setTHREAD_1_MIN(true);

                                initSending.THREAD_1_MIN();

                                GlobalVariable.APP_SESSION.
                                        setTHREAD_5_MIN(true);

                                initSending.THREAD_5_MIN();

                            }

                            CLIENT.ST_ITPT_Ping();

                            if(!GlobalVariable.APP_SESSION.isTHREAD_1_MIN()){
                                GlobalVariable.APP_SESSION.
                                        setTHREAD_1_MIN(true);
                                initSending.THREAD_1_MIN();
                            }

                            if(!GlobalVariable.APP_SESSION.isTHREAD_5_MIN()){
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
            } catch (InvalidSessionIdException ex) {
                java.util.logging.Logger.getLogger(Corba.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
      }).start();
    }

    /**
     * Initialize ST Corba Server
     */
    public static synchronized void initStServer(){
        new Thread(new Runnable() {
            @Override
            public void run() {
              try {
                /* Initializes the Server Threading */
                initServerConn();
              } catch (Exception e) {
                log.info("ST Server Corba Connection Thread => "
                        +e.getStackTrace());
              }
            }
        }).start();
    }

}
