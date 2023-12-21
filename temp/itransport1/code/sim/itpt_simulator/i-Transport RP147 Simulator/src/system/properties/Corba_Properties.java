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

	  private static POA _myPOA = null;
	  
	  private static POA _rootPOA = null;
	  
	  public static void clearPOA(){
		  _myPOA = null;
		  _rootPOA = null;
		  _orb = null;
	  }
	  
	  /**
	   * Initialize the ORB Structure
	   */
	  public static boolean initOrbStruct()throws Exception{
	    try
	    {
	    	/* Clears the ORB before initializing the ORB */
			clearORB();
			return getOrb();

	    } catch (Exception ex) {
//			if (Globals.EXCEPTION_LOGS){
//		    	Sequencer.seq_catch_exception_string(ex);
//			}else{
//				Sequencer.seq_append_log("FAILED: Class=App_Corba_Module Method=initOrbStruct");
//			}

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
	  public static void clearORB(){
		  if (_orb != null){
		      _orb.shutdown(false);
		      _orb.destroy();
		      _orb = null;
		  }
	  }
	  
	  /**
	   * Initialize the ORB Structure
	   */
	  public synchronized static ORB initOrb() throws XPathExpressionException, 
	  			ParserConfigurationException, SAXException, IOException
	  {
	    Properties props = System.getProperties();
	    
	    props.put("org.omg.CORBA.ORBClass", "com.inprise.vbroker.orb.ORB");
	    props.put("org.omg.CORBA.ORBSingletonClass", "com.inprise.vbroker.orb.ORBSingleton");
	    props.put("ORBInitRef", App_Properties.getORBInitRef());
	    props.put("ORBDefaultInitRef", App_Properties.getPropertyValue("ORBDefaultInitRef"));
	    props.put("vbroker.agent.enableLocator", App_Properties.getAgentEnableLocator());
	    props.put("borland.enterprise.licenseDir", App_Properties.getPropertyValue("borland.enterprise.licenseDir"));
	    props.put("vbroker.orb.supplier.eventBatch", App_Properties.getPropertyValue("vbroker.orb.supplier.eventBatch"));
		
	    System.setProperties(props);

	    ORB orbInit = ORB.init( (String[])null, props);
	    
	    return orbInit;
	  }

	  /**
	   * Get the ORB initialization status
	   */
	  public static synchronized boolean getOrb() throws XPathExpressionException, ParserConfigurationException, SAXException, IOException {
		 try{
			  _orb = initOrb();
			  return true;
		 }catch(Exception ex){
			 return false;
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

	  public static POA getRootPOA(ORB orb)
	  {
	    if (_rootPOA == null) {
	      try {
	        _rootPOA = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
	      }
	      catch (org.omg.CORBA.ORBPackage.InvalidName ex) {
//				if (Globals.EXCEPTION_LOGS){
//			    	Sequencer.seq_catch_exception_string(ex);
//				}else{
//					Sequencer.seq_append_log("FAILED: Class=App_Corba_Module Method=getRootPOA");
//				}
	        System.exit(0);
	      }
	      catch (Exception ex) {
//				if (Globals.EXCEPTION_LOGS){
//			    	Sequencer.seq_catch_exception_string(ex);
//				}else{
//					Sequencer.seq_append_log("FAILED: Class=App_Corba_Module Method=getRootPOA");
//				}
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
