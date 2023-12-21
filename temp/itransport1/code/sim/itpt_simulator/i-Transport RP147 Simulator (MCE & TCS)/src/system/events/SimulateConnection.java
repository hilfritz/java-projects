
package system.events;

import ITransportKPE.*;
import itransport.utils.exception.IORServiceException;
import itransportEA.*;
import itransportITPMS.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import org.apache.log4j.Logger;
import org.omg.CORBA.Any;
import org.omg.CORBA.Policy;
import org.omg.CORBA.PolicyManager;
import org.omg.CORBA.PolicyManagerHelper;
import org.omg.CORBA.SetOverrideType;
import org.omg.CORBA.UserException;
import org.omg.CosNaming.*;
import org.omg.Messaging.RELATIVE_RT_TIMEOUT_POLICY_TYPE;
import org.omg.PortableServer.POA;
import system.properties.App_Properties;
import system.properties.Corba_Properties;
import system.properties.Global_Vars;


public class SimulateConnection {
    
    /* Log Constant for System Application */
    public final static Logger writeLog = Logger.getLogger("SystemApplicationLog");

    /***
     *	Initialize the EA CORBA Client Objects 
     */
    public static synchronized void seq_system_ea_corba_client_connection() throws Exception{

        Corba_Properties.setORBParam("EA");
        
        NamingContextExt contextName = Corba_Properties.getNamingContext();

        Corba_Properties.getORBParam("EA");
        
        NameComponent[] nameComp = contextName.to_name(
                App_Properties.getDBValue("ITPTCONTEXTNAME",
                App_Properties.getProjectIndex("EA")).trim());

        org.omg.CORBA.Object obj = contextName.resolve(nameComp);

        Global_Vars.OBJ_EA_INTERFACE = EA_itransport_InterfaceHelper.narrow(obj);

    }


    /***
     * Initialize the EA CORBA Server Connection
     */
    public static void seq_system_ea_corba_server_connection() throws UserException, Exception{

        Corba_Properties.setORBParam("EA");
        
        writeLog.info("Setting the ORB Parameter, Success!");
        
        writeLog.info("Setting the POA, "+App_Properties.getDBValue("EXTCONTEXTNAME",
                App_Properties.getProjectIndex("EA")).trim());
        
        /* Sets for the created POA */
        POA my_poa = Corba_Properties.getMyPOA(
                App_Properties.getDBValue("EXTCONTEXTNAME",
                App_Properties.getProjectIndex("EA")).trim(),
                Corba_Properties._orbEA, 
                Corba_Properties._myEAPOA, 
                Corba_Properties._rootEAPOA);
        
        writeLog.info("Setting the POA, Success!"+App_Properties.getDBValue("EXTCONTEXTNAME",
                App_Properties.getProjectIndex("EA")).trim());
        
        EAServerAPI servant = new EAServerAPI();

        byte[] ap_id = my_poa.activate_object(servant);

        itransport_EA_Interface ap = itransport_EA_InterfaceHelper.narrow(my_poa.id_to_reference(ap_id));

        NamingContextExt rootContext = Corba_Properties.getNamingContext();

        NameComponent[] ns_name = rootContext.to_name(App_Properties.getDBValue("EXTCONTEXTNAME",
                App_Properties.getProjectIndex("EA")).trim());

        Corba_Properties.bindObject(rootContext, ns_name, ap);

        writeLog.info("EA Server Activated...");
                
        my_poa.the_POAManager().activate();

        Corba_Properties.orbRun("EA");

        Corba_Properties.clearPOA("EA");
        
        writeLog.info("EA Server Deactivated...");
    }
    
    /***
     *	Initialize the ST CORBA Client Objects 
     */
    public static synchronized void seq_system_st_corba_client_connection() throws Exception{

        Corba_Properties.setORBParam("ST");
        
        NamingContextExt contextName = Corba_Properties.getNamingContext();

        Corba_Properties.getORBParam("ST");
        
        NameComponent[] nameComp = contextName.to_name(
                App_Properties.getDBValue("ITPTCONTEXTNAME",
                App_Properties.getProjectIndex("ST")).trim());

        org.omg.CORBA.Object obj = contextName.resolve(nameComp);

        Global_Vars.OBJ_ST_INTERFACE = ITPMS_itransport_InterfaceHelper.narrow(obj);

    }


    /***
     * Initialize the ST CORBA Server Connection
     */
    public static void seq_system_st_corba_server_connection() throws UserException, Exception{
        
        Corba_Properties.setORBParam("ST");
        
        /* Sets for the created POA */
        POA my_poa = Corba_Properties.getMyPOA(
                App_Properties.getDBValue("EXTCONTEXTNAME",
                App_Properties.getProjectIndex("ST")).trim(),
                Corba_Properties._orbST, 
                Corba_Properties._mySTPOA, 
                Corba_Properties._rootSTPOA);

        STServerAPI servant = new STServerAPI();

        byte[] ap_id = my_poa.activate_object(servant);

        itransport_ITPMS_Interface ap = itransport_ITPMS_InterfaceHelper.narrow(my_poa.id_to_reference(ap_id));
        
        NamingContextExt rootContext = Corba_Properties.getNamingContext();

        NameComponent[] ns_name = rootContext.to_name(App_Properties.getDBValue("EXTCONTEXTNAME",
                App_Properties.getProjectIndex("ST")).trim());

        Corba_Properties.bindObject(rootContext, ns_name, ap);

        writeLog.info("ITPMS Server Activated...");
                
        my_poa.the_POAManager().activate();

        Corba_Properties.orbRun("ST");

        Corba_Properties.clearPOA("ST");
        
        writeLog.info("ITPMS Server Deactivated...");
    }
    
    /***
     *	Initialize the KPE_MCE CORBA Client Objects 
     */
    public static synchronized void seq_system_KPE_MCE_corba_client_connection() throws Exception{
       
        try{
            
            BufferedReader input = new BufferedReader(new FileReader(App_Properties.getPropertyValue("KPE_MCEInterfaceIor")));
            
            Corba_Properties._orbClientKPE_MCE =  Corba_Properties.initOrb(App_Properties.getProjectIndex("KPE_MCE").trim(), false);
            
            Any policyValue = Corba_Properties._orbClientKPE_MCE.create_any();
      
            policyValue.insert_long((30*10000000));

            org.omg.CORBA.Policy rttPolicy = Corba_Properties._orbClientKPE_MCE.create_policy(RELATIVE_RT_TIMEOUT_POLICY_TYPE.value, policyValue);
            
            PolicyManager orbManager = PolicyManagerHelper.narrow(Corba_Properties._orbClientKPE_MCE.resolve_initial_references("ORBPolicyManager"));
            
            orbManager.set_policy_overrides(new Policy[] {rttPolicy}, SetOverrideType.SET_OVERRIDE);
            
            org.omg.CORBA.Object obj = Corba_Properties._orbClientKPE_MCE.string_to_object(input.readLine());
            
            writeLog.info("Getting KPE_MCE CORBA Object Success!");
            
            Global_Vars.OBJ_KPE_MCE_INTERFACE = ITransport_KPE_InterfaceHelper.narrow(obj);
            
            writeLog.info("KPE_MCE Client Object ready for use...");
            
        }catch (Exception e){
            writeLog.info("Error setting up the object from IOR");
            throw new IORServiceException(e);
        }
        
    }


    /***
     * Initialize the KPE_MCE CORBA Server Connection
     */
    public static void seq_system_KPE_MCE_corba_server_connection() throws UserException, Exception{
        
        /* Sets for the created POA */
        Corba_Properties._orbServerKPE_MCE = Corba_Properties.initOrb(
                App_Properties.getProjectIndex("KPE_MCE").trim(), Boolean.parseBoolean(App_Properties.getPropertyValue("KPE_MCESearchHost")));
        
        Corba_Properties.setORBParam("KPE_MCE");
        
        POA my_poa = Corba_Properties.getMyPOA(
                App_Properties.getDBValue("EXTCONTEXTNAME",
                App_Properties.getProjectIndex("KPE_MCE")).trim(), 
                Corba_Properties._orbServerKPE_MCE, 
                Corba_Properties._myKPE_MCEPOA, 
                Corba_Properties._rootKPE_MCEPOA);

        KPEServerAPI servant = new KPEServerAPI();
        
        byte[] ap_id = my_poa.activate_object(servant);
        
        ITransport_KPE_Interface ap = ITransport_KPE_InterfaceHelper.narrow(my_poa.id_to_reference(ap_id));
                        
        my_poa.the_POAManager().activate();

//        NamingContextExt rootContext = Corba_Properties.getNamingKPE_MCEContext();
//
//        NameComponent[] ns_name = rootContext.to_name(App_Properties.getDBValue("EXTCONTEXTNAME",
//                App_Properties.getProjectIndex("KPE_MCE")).trim());
//
//        Corba_Properties.bindObject(rootContext, ns_name, ap);

        /**
         *  Disabled as this will be only used to generate a IOR
         */
        if(Boolean.parseBoolean(App_Properties.getPropertyValue("KPE_MCESearchHost")) == true){
            String ior = Corba_Properties._orbServerKPE_MCE.object_to_string(ap);
            FileWriter output = new FileWriter(App_Properties.getPropertyValue("KPE_MCEItpmsIor"));
            output.write(ior);
            output.flush();
            output.close(); 
        }
        
        writeLog.info("KPE_MCE Server Activated...");

        Corba_Properties.orbRun("KPE_MCE");

        Corba_Properties.clearPOA("KPE_MCE");
                
        writeLog.info("KPE_MCE Server Deactivated...");
    }
    
}
