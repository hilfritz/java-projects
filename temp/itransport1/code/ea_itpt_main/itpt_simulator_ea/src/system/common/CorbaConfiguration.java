package system.common;

import java.io.IOException;
import java.util.Properties;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPathExpressionException;

import org.apache.log4j.Logger;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import org.omg.CosNaming.NamingContextPackage.*;
import org.omg.PortableServer.*;
import org.omg.PortableServer.POAPackage.*;
import org.xml.sax.SAXException;

import system.properties.Configuration;
import system.sequencers.XMLImplementation;

public class CorbaConfiguration
{
  private static ORB _orb = null;

  private static POA _myPOA = null;
  
  private static POA _rootPOA = null;

  /* Initialize log for this package */
  static Logger logger = Logger.getLogger(CorbaConfiguration.class);
  
  /**
   * 
   * @return
   * @throws Exception
   */
  public static boolean initOrbStruct()throws Exception{
    try
    {
    	/* Clears the ORB before initializing the ORB */
		clearORB();
		return getOrb();

    } catch (Exception ex) {
    	logger.debug("ORB Initialization Failed!", ex);
    	return false;
    }
  }

  /**
   * @title		clearORB
   * @desc		Clears the ORB data if the ORB is already set
   * @history	
   * 
   * 03/01/2011	HT	Initialize the clearing of the ORB
   */
  private static void clearORB(){
	if (_orb != null) {
      _orb.shutdown(false);
      _orb.destroy();
      _orb = null;
      logger.info("Destroying ORB Instance, Success!");
	}
  }
  
  /**
   * @title   initOrb
   * @desc    Initialize the ORB
   * @return
 * @throws IOException 
 * @throws SAXException 
 * @throws ParserConfigurationException 
 * @throws XPathExpressionException 
   */
  private synchronized static ORB initOrb() throws XPathExpressionException, 
  			ParserConfigurationException, SAXException, IOException
  {
    Properties props = System.getProperties();
    
    props.put("org.omg.CORBA.ORBClass", "com.inprise.vbroker.orb.ORB");

    props.put("org.omg.CORBA.ORBSingletonClass", "com.inprise.vbroker.orb.ORBSingleton");
    
    props.put("ORBInitRef", Configuration.getORBInitRef());
    
    props.put("ORBDefaultInitRef", Configuration.getValue("ORBDefaultInitRef"));
    
    props.put("vbroker.agent.enableLocator", Configuration.getAgentEnableLocator());

    System.out.println(XMLImplementation.QueryConfiguration("EnableNetworkProperties"));
    
    if (XMLImplementation.QueryConfiguration("EnableNetworkProperties").trim().contains("true")){
	    props.put("vbroker.se.iiop_tp.host", Configuration.getValue("ORBHostIP"));
    	props.put("vbroker.se.iiop_tp.scm.iiop_tp.listener.port", Configuration.getValue("ORBListernerPort"));
    }
    
    if (XMLImplementation.QueryConfiguration("EnableLicenseDirectory").trim().contains("true")){
    	props.put("borland.enterprise.licenseDir", Configuration.getValue("borland.enterprise.licenseDir"));
    }
    
    if (XMLImplementation.QueryConfiguration("EnableEventBatch").trim().contains("true")){
    	props.put("vbroker.orb.supplier.eventBatch", Configuration.getValue("vbroker.orb.supplier.eventBatch"));
    }
        
    if (XMLImplementation.QueryConfiguration("DisplayCorbaProperties").trim().contains("true")){
		try {
			props.store(System.out, "");
		} catch (Exception e){}
    }
	
    System.setProperties(props);

    ORB orbInit = ORB.init( (String[])null, props);
    
    return orbInit;
  }

  public static synchronized boolean getOrb() throws XPathExpressionException, ParserConfigurationException, SAXException, IOException {
	 try{
		  _orb = initOrb();
		  logger.info("Initializing ORB... Completed! ");
		  return true;
	 }catch(Exception ex){
		 logger.info("Initializing ORB... Failed! ");
		 return false;
	 }
  }
  
  /**
   * 
   * @param typeService
   * @return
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
            logger.info("ORB is null");
            return null;
        }
      }
      catch (org.omg.CORBA.ORBPackage.InvalidName e) {
        logger.debug("Invalid Name. Resolve Name Service Failed, Retry. " + e.getMessage());
        try {
          Thread.sleep(2000L);
        }
        catch (InterruptedException localInterruptedException) {
        }
      }
      catch (OBJECT_NOT_EXIST e) {
        logger.debug("Object Not Exist. Resolve Name Service Failed, Retry. " + e.getMessage());
      }
      catch (OBJ_ADAPTER e) {
        logger.debug("Object Adapter. Resolve Name Service Failed, Retry. " + e.getMessage());
      }
      catch (Exception e) {
        logger.debug("Exception. Resolve Name Service Failed, Retry. " + e.getMessage());
      }
    }

    return context;
  }

  public static void orbRun() {
    _orb.run();
  }

  public static void shutdownOrb(boolean waitForComplete) {
    _orb.shutdown(waitForComplete);
  }

  public static NamingContext bindContext(NamingContext parentContext, String contextName)
  {
    NameComponent[] ns_name = { 
      new NameComponent(contextName, "") };
    int count = 3;
    while (count-- >= 0) {
      try {
        org.omg.CORBA.Object obj = parentContext.resolve(ns_name);
        logger.info("Context resolved:" + contextName);
        return NamingContextHelper.narrow(obj);
      }
      catch (Exception e) {
        //logger.exception(e);

        logger.info("Context not found, to bind a new one:" + contextName);
        NamingContext newContext = null;
        try {
          newContext = parentContext.bind_new_context(ns_name);
          logger.info("Context bound success:" + contextName);
          return newContext;
        }
        catch (Exception ex) {
          logger.info("Bind context error, try again:" + ex.getMessage());
        }
      }
    }
    logger.info(
      "GlobalVars.bindContext() failed, Program Exit. parentContext=" + 
      parentContext + ",contextName=" + contextName);
    System.exit(0);
    return null;
  }

  public static NamingContext resolveContext(NamingContext parentContext, String contextName)
    throws Exception
  {
    NameComponent[] ns_name = { 
      new NameComponent(contextName, "") };

    org.omg.CORBA.Object obj = parentContext.resolve(ns_name);
    logger.info("Context resolved:" + contextName);
    return NamingContextHelper.narrow(obj);
  }

  public static POA getRootPOA(ORB orb)
  {
    if (_rootPOA == null) {
      try {
        _rootPOA = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
      }
      catch (org.omg.CORBA.ORBPackage.InvalidName ex) {
        //logger.exception("CORBA ORB Invalid Name, Fatal Error!", ex);
        System.exit(0);
      }
      catch (Exception ex) {
        //logger.exception("Exception Raised, Fatal Error!", ex);
        System.exit(0);
      }
    }
    return _rootPOA;
  }

  public static POA getMyPOA(String poa_name)
  {
    if (_myPOA == null) {
      _rootPOA = getRootPOA(_orb);

      Policy[] policies = { 
        _rootPOA.create_lifespan_policy(LifespanPolicyValue.PERSISTENT), 
        _rootPOA.create_id_assignment_policy(IdAssignmentPolicyValue.SYSTEM_ID) };
      try
      {
        _myPOA = _rootPOA.create_POA(poa_name, 
          _rootPOA.the_POAManager(), 
          policies);
        System.out.println("myPOA: " + _myPOA);
      }
      catch (AdapterAlreadyExists e) {
        System.out.println("Fatal error, program exit:" + e.getMessage());
        e.printStackTrace();
        System.exit(0);
      }
      catch (InvalidPolicy e) {
        System.out.println("Fatal error, program exit:" + e.getMessage());
        e.printStackTrace();
        System.exit(0);
      }
    }
    return _myPOA;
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