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

import ITransportKPE.*;
import com.simulator.base.CorbaStruct;
import com.simulator.base.OrbStruct;
import itransport.utils.exception.IORServiceException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import org.apache.log4j.Logger;
import org.omg.CORBA.Any;
import org.omg.CORBA.InvalidPolicies;
import org.omg.CORBA.ORB;
import org.omg.CORBA.ORBPackage.InvalidName;
import org.omg.CORBA.Policy;
import org.omg.CORBA.PolicyError;
import org.omg.CORBA.PolicyManager;
import org.omg.CORBA.PolicyManagerHelper;
import org.omg.CORBA.SetOverrideType;
import org.omg.CORBA.UserException;
import org.omg.Messaging.RELATIVE_RT_TIMEOUT_POLICY_TYPE;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAManagerPackage.AdapterInactive;
import org.omg.PortableServer.POAPackage.ObjectNotActive;
import org.omg.PortableServer.POAPackage.ServantAlreadyActive;
import org.omg.PortableServer.POAPackage.WrongPolicy;

import system.properties.GlobalVariable;

/**
 * @author Harvy Torres
 *
 */
public class Corba {

    private static final CorbaClient CLIENT = new CorbaClient();
    
    private static ORB KPE_SERVER_ORB  = null;

    public static ORB KPE_CLIENT_ORB  = null;

    public static CorbaStruct KPE_PROPS = null;

    public static OrbStruct KPE_SERVER_ORB_STRUCT = null;

    public static OrbStruct KPE_CLIENT_ORB_STRUCT = null;

    private static final Logger log = Logger.getLogger("CorbaKme");

    public Corba(){
            log.info("KPE/MCE Initializing System!");
    }

    public static void startEngine() throws Exception{
        initKmeConfig();
        log.info("KPE/MCE Configuration Loaded!");

        initKmeClient();
        log.info("KPE/MCE Client Started!");

        initKmeOrb();
        log.info("KPE/MCE ORB Created!");

        initKmeServer();
        log.info("KPE/MCE Server Started!");

    }
    
    /**
     * Terminates engine
     */
    public static void terminateEngine(){
        try{
            KPE_SERVER_ORB_STRUCT.shutdownOrb(KPE_SERVER_ORB);
            KPE_CLIENT_ORB_STRUCT.shutdownOrb(KPE_CLIENT_ORB);    
            CorbaClient._INTF = null;
        }catch(Exception e){
            log.debug("No engine to terminate."+e.getStackTrace());
        }
    }
    
    /**
     * Initialize the ORB structure for KPE
     * @throws Exception
     */
    public static void initKmeOrb() throws Exception{

        KPE_SERVER_ORB_STRUCT = new OrbStruct(KPE_PROPS.getSystemAddress(),
                        KPE_PROPS.getSystemPort(),
                        KPE_PROPS.getSystemOrbDefault(),
                        KPE_PROPS.getSystemLicensePath(),
                        Boolean.parseBoolean(
                                GlobalVariable.APP_PROPS.getValue(
                                        "KMESearchHost")),
                        KPE_PROPS.getSystemExtAddress(),
                        KPE_PROPS.getSystemExtPort());

        Properties props = new Properties();
        props.put("org.omg.CORBA.ORBClass", "com.inprise.vbroker.orb.ORB");
        props.put("org.omg.CORBA.ORBSingletonClass",
                "com.inprise.vbroker.orb.ORBSingleton");
        props.put("ORBInitRef", GlobalVariable.APP_PROPS.getORBInitRef(
                GlobalVariable.APP_PROPS.getValue("KPE_NAMESERVERADDRESS"), 
                GlobalVariable.APP_PROPS.getValue("KPE_NAMESERVERPORT")));
        props.put("vbroker.se.iiop_tp.host", 
                GlobalVariable.APP_PROPS.getValue("KPE_EXTADDRESS"));
        props.put("vbroker.se.iiop_tp.scm.iiop_tp.listener.port", 
                GlobalVariable.APP_PROPS.getValue("Listener_Port"));
        
        KPE_SERVER_ORB = ORB.init((String[]) null, props);

    }

    /**
     * Load KPE/MCE Configuration
     *
     * @throws Exception
     */
    public static void initKmeConfig() throws Exception{

        KPE_PROPS = new CorbaStruct();

        log.debug(GlobalVariable.APP_PROPS.getValue("KPE_NAMESERVERADDRESS"));
        KPE_PROPS.setSystemAddress(
                GlobalVariable.APP_PROPS.getValue("KPE_NAMESERVERADDRESS"));

        log.debug(GlobalVariable.APP_PROPS.getValue("KPE_NAMESERVERPORT"));
        KPE_PROPS.setSystemPort(
                GlobalVariable.APP_PROPS.getValue("KPE_NAMESERVERPORT"));

        log.debug(GlobalVariable.APP_PROPS.getValue("KPE_EXTCONTEXTNAME"));
        KPE_PROPS.setSystemExtContextName(
                GlobalVariable.APP_PROPS.getValue("KPE_EXTCONTEXTNAME"));

        log.debug(GlobalVariable.APP_PROPS.getValue("KPE_INTTCONTEXTNAME"));
        KPE_PROPS.setSystemIntContextName(
                 GlobalVariable.APP_PROPS.getValue("KPE_INTTCONTEXTNAME"));

        log.debug(GlobalVariable.APP_PROPS.getValue("KPE_NAMESERVERPORT"));
        KPE_PROPS.setSystemOrbDefault(
                 GlobalVariable.APP_PROPS.getORBInitRef(
                         "KPE_NAMESERVERADDRESS", "KPE_NAMESERVERPORT"));

        log.debug(GlobalVariable.APP_PROPS.getValue("KPE_LICENSEDIR"));
        KPE_PROPS.setSystemLicensePath(
                GlobalVariable.APP_PROPS.getValue("KPE_LICENSEDIR"));

        log.debug(GlobalVariable.APP_PROPS.getValue("KPE_EXTADDRESS"));
        KPE_PROPS.setExtSystemAddress(
                GlobalVariable.APP_PROPS.getValue("KPE_EXTADDRESS"));
        
        log.debug(GlobalVariable.APP_PROPS.getValue("KPE_EXTPORT"));
        KPE_PROPS.setExtSystemPort(
                GlobalVariable.APP_PROPS.getValue("KPE_EXTPORT"));
        
        log.debug(GlobalVariable.APP_PROPS.getValue("KPE_EXTFIXPORT"));
        KPE_PROPS.setExtSystemFixPort(
                Boolean.parseBoolean(
                        GlobalVariable.APP_PROPS.getValue("KPE_EXTFIXPORT")));
        
    }

    /**
     * Initialize the CORBA Server Connection
     *
     * @param sysName
     * @throws UserException
     * @throws Exception
     */
    private static void initServerConn() throws UserException, Exception{

        try{
            POA child = null;
            POA root = null;

            /* Sets for the created POA */
            POA newChildPoa = KPE_SERVER_ORB_STRUCT.getMyPOA(
                            KPE_PROPS.getSystemExtContextName(), 
                    KPE_SERVER_ORB, child, root);

            CorbaServer servant = new CorbaServer();

            byte[] ap_id = newChildPoa.activate_object(servant);

            ITransport_KPE_Interface ap = 
                    ITransport_KPE_InterfaceHelper.narrow(
                            newChildPoa.id_to_reference(ap_id));

            newChildPoa.the_POAManager().activate();

            if(KPE_PROPS.getSystemExtFixPort()){
                FileWriter output = new FileWriter(
                            GlobalVariable.APP_PROPS.getValue("KMEItpmsIor"));
                output.write(KPE_SERVER_ORB.object_to_string(ap));
                output.flush();
                output.close();
                log.debug("IOR writing completed!");
            }

            log.info("KPE/MCE Corba Server Connection => Success!");

            KPE_SERVER_ORB_STRUCT.orbRun(KPE_SERVER_ORB);

            log.info("KPE/MCE Server Connection Shutdown!");
            
        }catch(IOException e){
            log.error("IOException "+e.getStackTrace());
        } catch (AdapterInactive e) {
            log.error("AdapterInactive "+e.getStackTrace());
        } catch (ObjectNotActive e) {
            log.error("ObjectNotActive "+e.getStackTrace());
        } catch (ServantAlreadyActive e) {
            log.error("ServantAlreadyActive "+e.getStackTrace());
        } catch (WrongPolicy e) {
            log.error("WrongPolicy "+e.getStackTrace());
        }

    }


	/**
	 * Initialize the CORBA Client Connection
	 *
	 * @param sysName
	 * @throws IORServiceException
	 * @throws UserException
	 * @throws Exception
	 */
	private static void initClientConn() throws IORServiceException {

        try{

            @SuppressWarnings("resource")
			BufferedReader input = new BufferedReader(
                                new FileReader(
                                        GlobalVariable.APP_PROPS.getValue(
                                                "KMEInterfaceIor")));

            log.info(GlobalVariable.APP_PROPS.getValue("KMEInterfaceIor"));

            KPE_CLIENT_ORB_STRUCT = new OrbStruct(KPE_PROPS.getSystemAddress(),
                            KPE_PROPS.getSystemPort(),
                            KPE_PROPS.getSystemOrbDefault(),
                            KPE_PROPS.getSystemLicensePath(), false,
                            KPE_PROPS.getSystemExtAddress(),
                            KPE_PROPS.getSystemPort());

            KPE_CLIENT_ORB =  KPE_CLIENT_ORB_STRUCT.createOrb();

            Any policyValue = KPE_CLIENT_ORB.create_any();

            policyValue.insert_long((30*10000000));

            org.omg.CORBA.Policy rttPolicy = KPE_CLIENT_ORB.create_policy(
                    RELATIVE_RT_TIMEOUT_POLICY_TYPE.value, policyValue);

            PolicyManager orbManager = PolicyManagerHelper.narrow(
                    KPE_CLIENT_ORB.resolve_initial_references(
                            "ORBPolicyManager"));

            orbManager.set_policy_overrides(new Policy[] {rttPolicy}, 
                    SetOverrideType.SET_OVERRIDE);

            org.omg.CORBA.Object obj = KPE_CLIENT_ORB.string_to_object(
                    input.readLine());

            log.info(obj.toString());

            CLIENT._INTF = ITransport_KPE_InterfaceHelper.narrow(obj);

            log.info("KPE/MCE Object Interface "+ CLIENT._INTF.toString());

            log.info("KPE/MCE Corba Client Connection => Success!");

        }catch (IOException e){
            CLIENT._INTF = null;
            log.error("IOException "+e.getStackTrace());
        } catch (InvalidPolicies e) {
            CLIENT._INTF = null;
            log.error("InvalidPolicies "+e.getStackTrace());
        } catch (InvalidName e) {
            CLIENT._INTF = null;
            log.error("InvalidName "+e.getStackTrace());
        } catch (PolicyError e) {
            CLIENT._INTF = null;
            log.error("PolicyError "+e.getStackTrace());
        }
    }

    /**
     * Initialize KPE/MCE Corba Client
     */
    public static void initKmeClient(){
        new Thread(new Runnable() {
        @Override
        public void run() {
          boolean initInterface = true;

            int delay = 
                    Integer.parseInt(
                            GlobalVariable.APP_PROPS.getValue("KPE_DELAY"));

            int ping_delay = 
                    Integer.parseInt(
                        GlobalVariable.APP_PROPS.getValue("KPE_DELAY_PING"));
          
            CorbaSendingKpe initSending = new CorbaSendingKpe();
          
          while(true){
              try {
                    /* Initializes the Client Threading */
                    if (CLIENT._INTF == null){
                            initClientConn();
                    }else {

                        if (GlobalVariable.APP_SESSION.getKPE_CLIENT_ID() <= 4){

                            CLIENT.login();

                            TimeUnit.SECONDS.sleep(delay*2);

                        }else if (
                            GlobalVariable.APP_SESSION.getKPE_CLIENT_ID() > 4){

                            if (initInterface){

                                initInterface = false;

                                CLIENT.sendBarriersStatus();

                                TimeUnit.SECONDS.sleep(delay);

                                CLIENT.sendCameraStatus();

                                TimeUnit.SECONDS.sleep(delay);

                                CLIENT.sendSignBoardStatus();

                                TimeUnit.SECONDS.sleep(delay);

                                CLIENT.sendSignBoardDisplay();

                                TimeUnit.SECONDS.sleep(delay);

                                CLIENT.sendSignBoardDisplayImage();

                                TimeUnit.SECONDS.sleep(delay);

                                CLIENT.sendTravelTimeData();

                                TimeUnit.SECONDS.sleep(delay);

                            }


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

                } catch (AuthenticationFailedException e) {
                    log.info("KPE/MCE Client Corba Connection Thread => "
                            +e.getStackTrace());
                } catch (IORServiceException e) {
                    log.info("KPE/MCE Client Corba Connection Thread => "
                            +e.getStackTrace());
              } catch (InterruptedException e) {
                  log.info("KPE/MCE Client Corba Connection Thread => "
                          +e.getStackTrace());
              } catch (IOException ex) {
                  java.util.logging.Logger.getLogger(Corba.class.getName()).log(Level.SEVERE, null, ex);
              }

          }
          }
        }).start();
    }

    /**
     * Initialize KPE/MCE Corba Server
     */
    public static synchronized void initKmeServer(){
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                  /* Initializes the Server Threading */
                  initServerConn();
                } catch (Exception e) {
                  log.error("KPE/MCE Server Corba Connection Thread => "
                          +e.getStackTrace());
                }
            }
        }).start();
    }

}
