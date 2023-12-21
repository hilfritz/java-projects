// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:26 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   DuplicationSvc.java

package itransport.tim.diss;

import itransport.tim.diss.corba.DEM_DISS;
import itransport.tim.diss.sysaw.DissemFiles;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Properties;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

import org.omg.CORBA.ORB;
import org.omg.CORBA.Policy;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.CosNaming.NamingContextPackage.AlreadyBound;
import org.omg.PortableServer.IdAssignmentPolicyValue;
import org.omg.PortableServer.LifespanPolicyValue;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;


// Referenced classes of package itransport.tim.diss:
//            DissemGUI, DEM_DISSImpl, StoredInDB, CleanUp

class DuplicationSvc
{

    static ORB orb = null;
    static POA rootPOA = null;

    public DuplicationSvc(String propFile)
    {
    	DissemFiles.setPropertiesFileLocation(propFile);
    	if(!DissemFiles.reloadProperties()) {
    		System.out.println("DuplicationSvc: exception for properties file");
            System.exit(1);
    	}
    }

    public static void main(String args[])
    {
        String corbaRegType = "";
        Properties CorbaProp = new Properties();
        SimpleTimeZone stz = new SimpleTimeZone(0x1b77400, "SGT");
        TimeZone.setDefault(stz);
        DuplicationSvc dupSvc = new DuplicationSvc(args[0]);
        DissemGUI dissemGUI = new DissemGUI();
        if(DissemFiles.getProperties().getProperty("REGISTER_SERVICE") != null)
            corbaRegType = DissemFiles.getProperties().getProperty("REGISTER_SERVICE");
        try
        {
            if(corbaRegType.equals("NameService"))
            {
                orb = ORB.init(((String []) (null)), ((Properties) (null)));
                System.out.println("DuplicationSvc: Using CORBA Naming Service method");
            } else
            {
                CorbaProp.put("vbroker.se.iiop_tp.scm.iiop_tp.listener.port", DissemFiles.getProperties().getProperty("DISSEMSVR_LISTEN_PORT"));
                orb = ORB.init(((String []) (null)), CorbaProp);
                System.out.println("DuplicationSvc: Using CORBA IOR string method");
            }
            rootPOA = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            Policy dupSvcPolicies[] = {
                rootPOA.create_lifespan_policy(LifespanPolicyValue.TRANSIENT), rootPOA.create_id_assignment_policy(IdAssignmentPolicyValue.USER_ID)
            };
            POA DupSvcPOA = rootPOA.create_POA("dupSvcPOA", rootPOA.the_POAManager(), dupSvcPolicies);
            byte dupSvcID[] = "dupSvc".getBytes();
            System.out.println("Create Duplication Service Object");
            DEM_DISSImpl DEM_DISSServant = new DEM_DISSImpl();
            DupSvcPOA.activate_object_with_id(dupSvcID, DEM_DISSServant);
            if(corbaRegType.equals("NameService"))
            {
                DEM_DISS dissemImpl = DEM_DISSServant._this(orb);
                System.out.println("Obtain NameService Object");
                org.omg.CORBA.Object Obj = orb.resolve_initial_references("NameService");
                NamingContextExt context = NamingContextExtHelper.narrow(Obj);
                String name = DissemFiles.getProperties().getProperty("ITRANSPORT_BNAME");
                org.omg.CosNaming.NameComponent nameComp[] = context.to_name(name);
                try
                {
                    context.bind_new_context(nameComp);
                }
                catch(AlreadyBound e)
                {
                    System.out.println(String.valueOf(String.valueOf((new StringBuffer("The context with name <")).append(name).append("> already exists, continuing ..."))));
                }
                System.out.println("Bind defined name to duplication Service Object");
                System.out.println(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(name)))).append("/").append(DissemFiles.getProperties().getProperty("DISSEMSVR_NAME")))));
                nameComp = context.to_name(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(name)))).append("/").append(DissemFiles.getProperties().getProperty("DISSEMSVR_NAME")))));
                context.rebind(nameComp, dissemImpl);
            } else
            {
                System.out.println("Create IOR file for Duplication Service object");
                PrintWriter out = new PrintWriter(new FileWriter(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(DissemFiles.getProperties().getProperty("DATA_DIR"))))).append("/").append(DissemFiles.getProperties().getProperty("DISSEMSVR_IOR_FILE"))))));
                org.omg.CORBA.Object objectIOR = DupSvcPOA.servant_to_reference(DEM_DISSServant);
                out.println(orb.object_to_string(objectIOR));
                out.close();
            }
            rootPOA.the_POAManager().activate();
            
            StoredInDB StoredDBSvc = new StoredInDB(DEM_DISSServant);
            Thread storedInDbThread = (new Thread(StoredDBSvc));
            storedInDbThread.setDaemon(true);
            storedInDbThread.start();
            
            CleanUp clnUpSvc = new CleanUp();
            Thread cleanUpThread = (new Thread(clnUpSvc));
            cleanUpThread.setDaemon(true);
            cleanUpThread.start();
            
            Calendar currentTime = Calendar.getInstance();
            Timestamp tStamp = new Timestamp(currentTime.getTime().getTime());
            System.out.println("Duplication Service Server ready at time ".concat(String.valueOf(String.valueOf(tStamp.toString().substring(0, 19)))));
            
           // new Thread(new TestClient(DEM_DISSServant)).start();
            
            orb.run();
        }
        catch(Exception e)
        {
            e.printStackTrace();
            System.exit(1);
        }
    }

}