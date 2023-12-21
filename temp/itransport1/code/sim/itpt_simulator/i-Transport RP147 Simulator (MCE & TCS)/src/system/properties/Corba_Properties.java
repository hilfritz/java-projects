/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * PACKAGE:    	SYSTEM.PROPERTIES
 * CLASS:		CORBA_PROPERTIES
 * VERSION:     2.1
 * DESCRIPTION: Configurations for the CORBA Properties
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:		24 August 2012

 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization for the RP147 simulator
 *
 ***************************************************************************/

package system.properties;



import java.io.IOException;
import java.util.Properties;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPathExpressionException;
import org.apache.log4j.Logger;
import org.omg.CORBA.OBJECT_NOT_EXIST;
import org.omg.CORBA.OBJ_ADAPTER;
import org.omg.CORBA.ORB;
import org.omg.CORBA.Policy;
import org.omg.CORBA.UserException;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContext;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.CosNaming.NamingContextHelper;
import org.omg.CosNaming.NamingContextPackage.AlreadyBound;
import org.omg.CosNaming.NamingContextPackage.CannotProceed;
import org.omg.CosNaming.NamingContextPackage.NotFound;
import org.omg.PortableServer.IdAssignmentPolicyValue;
import org.omg.PortableServer.LifespanPolicyValue;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;
import org.omg.PortableServer.POAPackage.AdapterAlreadyExists;
import org.omg.PortableServer.POAPackage.InvalidPolicy;
import org.xml.sax.SAXException;

public class Corba_Properties {

    public static ORB _orb = null;
    public static ORB _orbEA = null;
    public static ORB _orbST = null;
    public static ORB _orbServerKPE_MCE = null;
    public static ORB _orbClientKPE_MCE = null;

    public static POA _myEAPOA = null;
    public static POA _mySTPOA = null;
    public static POA _myKPE_MCEPOA = null;

    public static POA _rootEAPOA = null;
    public static POA _rootSTPOA = null;
    public static POA _rootKPE_MCEPOA = null;

    /* Log Constant for System Application */
    public final static Logger writeLog = Logger.getLogger("SystemApplicationLog");

    public static void clearPOA(String arg0){

      if (arg0.contains("EA")){
          _myEAPOA = null;
          _rootEAPOA = null;
          _orbEA = null;
      }else if (arg0.contains("ST")){
          _mySTPOA = null;
          _rootSTPOA= null;
          _orbST = null;
      }else if (arg0.contains("KPE_MCE")){
          _myKPE_MCEPOA = null;
          _rootKPE_MCEPOA = null;
          _orbServerKPE_MCE = null;
      }

    }

    /**
     * Initialize the ORB Structure
     */
    public static void initOrbStruct(String arg1)throws Exception{
      
        try
        {               
            if (arg1.contains("EA")){
                /* Clears the ORB before initializing the ORB */
//                clearORB(_orbEA);
                getNewOrb(App_Properties.getProjectIndex(arg1));
                
            }else if (arg1.contains("ST")){
                /* Clears the ORB before initializing the ORB */
                clearORB(_orbST);
                getNewOrb(App_Properties.getProjectIndex(arg1));
                
            }else if (arg1.contains("KPE_MCE")){
                /* Clears the ORB before initializing the ORB */
                clearORB(_orbServerKPE_MCE);
                getNewOrb(App_Properties.getProjectIndex(arg1));
                
            }

        } catch (Exception ex) {
            
            writeLog.info(ex.getMessage());
            
        }
    }

    /**
     * Clears the selected ORB
     */
    public static void clearORB(ORB arg0){
      if (arg0 != null){
          arg0.shutdown(false);
          arg0.destroy();
          arg0 = null;
      }
    }
    
    public static void destroyORB(String arg0){
      if (arg0.contains("EA")){
        _orbEA.shutdown(false);
        _orbEA.destroy();
        _orbEA = null;
      }else if (arg0.contains("ST")){
        _orbST.shutdown(false);
        _orbST.destroy();
        _orbST = null;
      }else if (arg0.contains("KPE_MCE")){
        _orbServerKPE_MCE.shutdown(false);
        _orbServerKPE_MCE.destroy();
        _orbServerKPE_MCE = null;
        
        _orbClientKPE_MCE.shutdown(false);
        _orbClientKPE_MCE.destroy();
        _orbClientKPE_MCE = null;
      }
    }

    /**
     * Initialize the ORB Structure
     */
    public synchronized static ORB initOrb(String indexNum, boolean fixedPort) throws XPathExpressionException, 
                          ParserConfigurationException, SAXException, IOException, Exception
    {

      Properties props = System.getProperties();

      props.put("org.omg.CORBA.ORBClass", "com.inprise.vbroker.orb.ORB");
      props.put("org.omg.CORBA.ORBSingletonClass", "com.inprise.vbroker.orb.ORBSingleton");
      props.put("ORBInitRef", App_Properties.getORBInitRef(indexNum));
      
      if (fixedPort == true){
         props.put("vbroker.se.iiop_tp.host", App_Properties.getPropertyValue("Host_Address"));
         props.put("vbroker.se.iiop_tp.scm.iiop_tp.listener.port", App_Properties.getPropertyValue("Listener_Port"));
      }else{
         props.put("ORBDefaultInitRef", App_Properties.getDBValue("ORBDefaultInitRef".toUpperCase(),indexNum));
      }
      
      props.put("vbroker.agent.enableLocator", App_Properties.getAgentEnableLocator());
      props.put("borland.enterprise.licenseDir", App_Properties.getDBValue("LicenseDir".toUpperCase(),indexNum));
      props.put("vbroker.orb.supplier.eventBatch", "false");

      System.setProperties(props);

      ORB orbInit = ORB.init( (String[])null, props);

      return orbInit;
    }
    
    
    /**
     * To temporary set the ORB for the Naming Context and etc...
     */
    public static synchronized void setORBParam(String arg0){
      if (arg0.contains("EA")){
          _orb = _orbEA;
      }else if (arg0.contains("ST")){
          _orb = _orbST;
      }else if (arg0.contains("KPE_MCE")){
          _orb = _orbServerKPE_MCE;
      }
    }

    /**
     * Set the original ORB
     */
    public static synchronized void getORBParam(String arg0){
      if (arg0.contains("EA")){
          _orbEA = _orb;
      }else if (arg0.contains("ST")){
          _orbST = _orb;
      }else if (arg0.contains("KPE_MCE")){
          _orbServerKPE_MCE = _orb;
      }
    }

    
    public static synchronized void getNewOrb(String indexNum) throws XPathExpressionException, ParserConfigurationException, SAXException, IOException {
      try{
          if ("EA".equals(App_Properties.getProjectName(indexNum).trim())){
            _orbEA = initOrb(indexNum, Boolean.parseBoolean(App_Properties.getPropertyValue("EASearchHost")));
          }else if ("ST".equals(App_Properties.getProjectName(indexNum).trim())){
            _orbST = initOrb(indexNum, Boolean.parseBoolean(App_Properties.getPropertyValue("STSearchHost")));
          }else if ("KPE_MCE".equals(App_Properties.getProjectName(indexNum).trim())){
            _orbServerKPE_MCE = initOrb(indexNum, Boolean.parseBoolean(App_Properties.getPropertyValue("KPE_MCESearchHost")));
          }
      }catch(Exception ex){
      }
    }
          

    /**
     * Initialize the Naming Context
     */
    public static synchronized NamingContextExt getNamingContext()
    {
      NamingContextExt context = null;

      while (context == null) {
        try
        {
          if (_orb != null)
          {
            org.omg.CORBA.Object obj = _orb.resolve_initial_references("NameService");
            context = NamingContextExtHelper.narrow(obj);
            return context;
          } else {
              return null;
          }
        }
        catch (org.omg.CORBA.ORBPackage.InvalidName e) {
          try {
            Thread.sleep(2000L);
          }
          catch (InterruptedException localInterruptedException) {
          }
        }
        catch (OBJECT_NOT_EXIST e) {
        }
        catch (OBJ_ADAPTER e) {
        }
        catch (Exception e) {
        }
      }

      return context;
    }

    public static synchronized NamingContextExt getNamingKPE_MCEContext()
    {
      NamingContextExt context = null;

      while (context == null) {
        try
        {
          if (_orbServerKPE_MCE != null)
          {
            org.omg.CORBA.Object obj = _orbServerKPE_MCE.resolve_initial_references("NameService");
            context = NamingContextExtHelper.narrow(obj);
            return context;
          } else {
              return null;
          }
        }
        catch (org.omg.CORBA.ORBPackage.InvalidName e) {
          try {
            Thread.sleep(2000L);
          }
          catch (InterruptedException localInterruptedException) {
          }
        }
        catch (OBJECT_NOT_EXIST e) {
        }
        catch (OBJ_ADAPTER e) {
        }
        catch (Exception e) {
        }
      }

      return context;
    }

    
    /**
     * Starts the ORB
     */
    public static void orbRun(String arg0) {
        if (arg0.contains("EA")){
            _orbEA.run();
        }else if (arg0.contains("ST")){
            _orbST.run();
        }else if (arg0.contains("KPE_MCE")){
            _orbServerKPE_MCE.run();
        }
    }

    /**
     * Stops the ORB
     */
    public static void shutdownOrb(boolean arg0, String arg1) {
      if (arg1.contains("EA")){
          _orbEA.shutdown(arg0);
      }else if (arg1.contains("ST")){
          _orbST.shutdown(arg0);
      }else if (arg1.contains("KPE_MCE")){
          _orbClientKPE_MCE.shutdown(arg0);
          _orbServerKPE_MCE.shutdown(arg0);
      }
    }


    public static NamingContext bindContext(NamingContext parentContext, String contextName)
    {
      NameComponent[] ns_name = { 
        new NameComponent(contextName, "") };
      int count = 3;
      while (count-- >= 0) {
        try {
          org.omg.CORBA.Object obj = parentContext.resolve(ns_name);
          return NamingContextHelper.narrow(obj);
        }
        catch (Exception e) {
//				if (Globals.EXCEPTION_LOGS){
//			    	Sequencer.seq_catch_exception_string(e);
//				}else{
//					Sequencer.seq_append_log("FAILED: Class=App_Corba_Module Method=bindContext");
//				}

          NamingContext newContext = null;
          try {
            newContext = parentContext.bind_new_context(ns_name);
            return newContext;
          }
          catch (Exception ex) {
          }
        }
      }
      System.exit(0);
      return null;
    }

    public static NamingContext resolveContext(NamingContext parentContext, String contextName)
      throws Exception
    {
      NameComponent[] ns_name = { 
        new NameComponent(contextName, "") };

      org.omg.CORBA.Object obj = parentContext.resolve(ns_name);
      return NamingContextHelper.narrow(obj);
    }


    public static POA getRootPOA(ORB orb, POA rootPOA)
    {
      if (rootPOA == null) {
        try {
          rootPOA = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
        }
        catch (org.omg.CORBA.ORBPackage.InvalidName ex) {
            writeLog.info("org.omg.CORBA.ORBPackage.InvalidName "+ex.getMessage());
            System.exit(0);
        }
        catch (Exception ex) {
            writeLog.info("Exception "+ex.getMessage());
            System.exit(0);
        }
      }
      return rootPOA;
    }

    public static POA getMyPOA(String poa_name, ORB orb, POA childPOA, POA rootPOA)
    {
      
      if (childPOA == null) {
          
        POA mainPOA = getRootPOA(orb, rootPOA);

        Policy[] policies = { 
          mainPOA.create_lifespan_policy(LifespanPolicyValue.PERSISTENT), 
          mainPOA.create_id_assignment_policy(IdAssignmentPolicyValue.SYSTEM_ID) };

        try
        {
          childPOA = mainPOA.create_POA(poa_name, 
            mainPOA.the_POAManager(), 
            policies);
        }
        catch (AdapterAlreadyExists e) {
          System.out.println("Fatal error, program exit:" + e.getMessage());
          System.exit(0);
        }
        catch (InvalidPolicy e) {
          System.out.println("Fatal error, program exit:" + e.getMessage());
          System.exit(0);
        }
      }
      return childPOA;
    }
    
    
    public static void createContextPath(NamingContext nc, NameComponent[] name)
      throws UserException
    {
      NamingContext tmpCxt = nc;
      NameComponent[] tmpName = new NameComponent[1];
      for (int i = 0; i < name.length; i++)
        try {
          tmpName[0] = name[i];
          tmpCxt = tmpCxt.bind_new_context(tmpName);
        }
        catch (NotFound ex)
        {
        }
        catch (AlreadyBound ex) {
          tmpCxt = NamingContextExtHelper.narrow(tmpCxt.resolve(
            tmpName));
        }
        catch (org.omg.CosNaming.NamingContextPackage.InvalidName e)
        {
          throw e;
        }
        catch (CannotProceed e) {
          throw e;
        }
    }

    public static void bindObject(NamingContext nc, NameComponent[] name, org.omg.CORBA.Object obj)
      throws UserException
    {
      try
      {
        nc.rebind(name, obj);
      }
      catch (NotFound nf) {
        NameComponent[] tmpName = new NameComponent[name.length - 1];
        for (int i = 0; i < name.length - 1; i++) {
          tmpName[i] = name[i];
        }
        createContextPath(nc, tmpName);
        nc.rebind(name, obj);
      }
    }
}
