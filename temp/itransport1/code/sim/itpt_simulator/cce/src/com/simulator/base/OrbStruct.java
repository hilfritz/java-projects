/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: Orb Structure
 * DEVELOPER:   Harvy Torres
 * CREATED:	24 August 2012
 * 
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization for the RP147 simulator
 * HLT           9/4/2013        Enhanced structure
 *
 ***************************************************************************/

package com.simulator.base;

import java.util.Properties;
import org.apache.log4j.Logger;
import org.omg.CORBA.OBJECT_NOT_EXIST;
import org.omg.CORBA.OBJ_ADAPTER;
import org.omg.CORBA.ORB;
import org.omg.CORBA.Object;
import org.omg.CORBA.Policy;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContext;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.CosNaming.NamingContextHelper;
import org.omg.CosNaming.NamingContextPackage.AlreadyBound;
import org.omg.CosNaming.NamingContextPackage.CannotProceed;
import org.omg.CosNaming.NamingContextPackage.InvalidName;
import org.omg.CosNaming.NamingContextPackage.NotFound;
import org.omg.PortableServer.IdAssignmentPolicyValue;
import org.omg.PortableServer.LifespanPolicyValue;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;
import org.omg.PortableServer.POAPackage.AdapterAlreadyExists;
import org.omg.PortableServer.POAPackage.InvalidPolicy;

public class OrbStruct {

    private final String sysAddress;
    private final String sysPort;
    private final String sysReference;
    private final String sysLicense;
    private final String sysExtAddress;
    private final String sysExtPort;
    private final boolean sysPortFixed;

    private final Logger logger_ = Logger.getLogger(getClass());

    /**
     * Creates Orb Structure
     * @param address
     * @param port
     * @param reference
     * @param license
     * @param portFixed
     * @param extAddress
     * @param extPort
     */
    public OrbStruct(String address, String port, String reference,
                                            String license, boolean portFixed,
                                            String extAddress, String extPort){
        this.sysAddress = address;
        this.sysPort = port;
        this.sysReference = reference;
        this.sysLicense = license;
        this.sysPortFixed = portFixed;
        this.sysExtAddress = extAddress;
        this.sysExtPort = extPort;
    }

    /**
     * Creates new ORB object
     * @return ORB object
     */
    public ORB createOrb() {
        Properties props = System.getProperties();

        String orbInitRef = "NameService=corbaloc:iiop:" +
                    sysAddress + ":" + sysPort + "/NameService";

        props.put("org.omg.CORBA.ORBClass", "com.inprise.vbroker.orb.ORB");
        props.put("org.omg.CORBA.ORBSingletonClass",
                "com.inprise.vbroker.orb.ORBSingleton");
        props.put("ORBInitRef", orbInitRef.trim());

        if (sysPortFixed == true){
           props.put("vbroker.se.iiop_tp.host", sysExtAddress);
           props.put("vbroker.se.iiop_tp.scm.iiop_tp.listener.port",sysExtPort);
        }else{
           props.put("ORBDefaultInitRef", sysReference);
        }

        props.put("vbroker.agent.enableLocator", "false");
        props.put("borland.enterprise.licenseDir", sysLicense);
        props.put("vbroker.orb.supplier.eventBatch", "false");

        System.setProperties(props);

        ORB orbInit = ORB.init((String[])null, props);

        return orbInit;
    }

    /**
     * Run orb object
     * @param orb 
     */
    public void orbRun(ORB orb) {
        orb.run();
    }

    /**
     * Shutdown orb
     * @param orb 
     */
    public void shutdownOrb(ORB orb) {
        orb.shutdown(false);
        orb.destroy();
    }

    /**
     * Get root POA
     * @param orb
     * @param root
     * @return Root POA
     */
    public POA getRootPOA(ORB orb, POA root) {
        if (root == null) {
          try {
            root = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            return root;
          }
          catch (org.omg.CORBA.ORBPackage.InvalidName ex) {
            ex.printStackTrace();
            System.exit(0);
          }
          catch (Exception ex) {
            ex.printStackTrace();
            System.exit(0);
          }
        }
        return null;
    }

    /**
     * Gets Naming Context
     * @param orb
     * @return Naming Context
     */
    public NamingContextExt getNamingContext(ORB orb) {
            NamingContextExt context = null;

        while (context == null) {
          try
          {
            if (orb != null)
            {
              org.omg.CORBA.Object obj = orb.resolve_initial_references("NameService");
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
            catch (InterruptedException localInterruptedException) {}
          }
          catch (OBJECT_NOT_EXIST e) {
            e.printStackTrace();
          }
          catch (OBJ_ADAPTER e) {
            e.printStackTrace();
          }
          catch (Exception e) {
            e.printStackTrace();
          }
        }
        return context;
    }

    /**
     * Gets child POA
     * @param poa_name
     * @param orb
     * @param child
     * @param root
     * @return Child POA
     */
    public POA getMyPOA(String poa_name, ORB orb, POA child, POA root) {

        if (child == null) {

            POA mainPOA = getRootPOA(orb,root);

            Policy[] policies = {
              mainPOA.create_lifespan_policy(LifespanPolicyValue.PERSISTENT),
              mainPOA.create_id_assignment_policy(IdAssignmentPolicyValue.SYSTEM_ID) };

            try
            {
                child = mainPOA.create_POA(poa_name,
                            mainPOA.the_POAManager(),
                            policies);
            }
            catch (AdapterAlreadyExists e) {
              e.printStackTrace();
              System.exit(0);
            }
            catch (InvalidPolicy e) {
              e.printStackTrace();
              System.exit(0);
            }
        }
        return child;
    }

    /**
     * Creates context path
     * @param nc
     * @param name
     * @throws NotFound
     * @throws CannotProceed
     * @throws InvalidName 
     */
    public void createContextPath(NamingContext nc, NameComponent[] name)
			throws NotFound, CannotProceed, InvalidName {
        NamingContext tmpCxt = nc;
        NameComponent[] tmpName = new NameComponent[1];
        for (int i = 0; i < name.length; i++)
            try {
              tmpName[0] = name[i];
              tmpCxt = tmpCxt.bind_new_context(tmpName);
            }
            catch (NotFound ex){}
            catch (AlreadyBound ex) {
              tmpCxt = NamingContextExtHelper.narrow(tmpCxt.resolve(
                tmpName));
            }catch (org.omg.CosNaming.NamingContextPackage.InvalidName e){
              throw e;
            }catch (CannotProceed e) {
              throw e;
            }
    }

    /**
     * Bind Context Name
     * @param parentContext
     * @param contextName
     * @return Naming Context
     */
    public NamingContext bindContext(NamingContext parentContext,
			String contextName) {
      NameComponent[] ns_name = { new NameComponent(contextName, "") };
      int count = 3;
      while (count-- >= 0) {
        try {
          org.omg.CORBA.Object obj = parentContext.resolve(ns_name);
          return NamingContextHelper.narrow(obj);
        }
        catch (Exception e) {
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

    /**
     * Resolves naming context
     * @param parentContext
     * @param contextName
     * @return
     * @throws NotFound
     * @throws CannotProceed
     * @throws InvalidName 
     */
    public NamingContext resolveContext(NamingContext parentContext, String contextName) 
            throws NotFound, CannotProceed, InvalidName {
        NameComponent[] ns_name = { new NameComponent(contextName, "") };
        org.omg.CORBA.Object obj = parentContext.resolve(ns_name);
        return NamingContextHelper.narrow(obj);
    }

    /**
     * Binds the object
     * @param nc
     * @param name
     * @param obj
     * @throws Exception 
     */
    public void bindObject(NamingContext nc, 
            NameComponent[] name, Object obj) throws Exception {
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

    /**
     * Creates OIE ORB
     * @return 
     */
    public ORB createSpecificOrb() {
        Properties props = System.getProperties();

        String orbInitRef = "NameService=iioploc://" +
                    sysAddress + ":" + sysPort + "/NameService";

        System.setProperties(props);

        String[] argv = {"nouse", "-ORBInitRef", orbInitRef};

            ORB orbInit = ORB.init(argv, null);

            return orbInit;
    }
    
}
