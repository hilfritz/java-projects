/**
 *
 */
package com.simulator.connections.oie;


import itransport.oim.iw.corba.OIE_IW_Interface;
import itransport.oim.iw.corba.OIE_IW_InterfaceHelper;
import itransport.oim.oie.corba.IW_OIE_InterfaceHelper;
import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;
import org.omg.CORBA.UserException;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.PortableServer.POA;
import com.simulator.base.CorbaStruct;
import com.simulator.base.OrbStruct;
import java.util.Properties;
import org.omg.CORBA.IntHolder;
import org.omg.CosEventChannelAdmin.AlreadyConnected;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.CosNaming.NamingContextPackage.CannotProceed;
import org.omg.CosNaming.NamingContextPackage.InvalidName;
import org.omg.CosNaming.NamingContextPackage.NotFound;
import org.omg.CosNotifyChannelAdmin.AdminLimitExceeded;
import org.omg.CosNotifyChannelAdmin.ClientType;
import org.omg.CosNotifyChannelAdmin.ConsumerAdmin;
import org.omg.CosNotifyChannelAdmin.EventChannel;
import org.omg.CosNotifyChannelAdmin.EventChannelHelper;
import org.omg.CosNotifyChannelAdmin.ProxySupplier;
import org.omg.CosNotifyChannelAdmin.StructuredProxyPullSupplier;
import org.omg.CosNotifyChannelAdmin.StructuredProxyPullSupplierHelper;
import org.omg.CosNotifyComm.StructuredPullSupplier;
import system.properties.GlobalVariable;


/**
 * @author Harvy Torres
 *
 */
public class Corba {

    private static ORB oieOrb  = null;

    private static ORB oieEventOrb  = null;

    public static CorbaStruct oieCorbaProperties = null;

    public static OrbStruct oieOrbstructure = null;

    private static final Logger log =
                    Logger.getLogger(Corba.class.getName());

    public Corba(){
            log.info("OIE Initializing System!");
    }

    /**
     * Starts engine
     * @throws Exception 
     */
    public void startEngine() throws Exception{
        initOieConfig();
        log.info("OIE Configuration Loaded!");

        initOIEOrb();
        log.info("OIE ORB Created!");

        initEventOrb();
        log.info("OIE Event ORB Created!");

        initOieClient();
        log.info("OIE Client Started!");

        initOieServer("iwa");
        log.info("OIE Server Started!");

        IPChannel.init();

    }

    /**
     * Initialize the ORB structure for OIE
     * @throws Exception
     */
    public static void initOIEOrb() throws Exception{
            oieOrbstructure = new OrbStruct(
                    oieCorbaProperties.getSystemAddress(),
                    oieCorbaProperties.getSystemPort(),
                    oieCorbaProperties.getSystemOrbDefault(),
                    oieCorbaProperties.getSystemLicensePath(), 
                    false, null, null);

            oieOrb =  oieOrbstructure.createSpecificOrb();


    }

    /**
     * Initialize the Event ORB structure for OIE
     * @throws Exception
     */
    public static void initEventOrb() throws Exception{
        try{
            Properties temp = new Properties();
            temp.put("org.omg.CORBA.ORBClass", 
                    "com.inprise.vbroker.orb.ORB");
            temp.put("org.omg.CORBA.ORBSingletonClass", 
                    "com.inprise.vbroker.orb.ORB");
            temp.put("ORBInitRef", 
                    "NameService=corbaloc:iiop:10.66.1.190:"
                            + "20002/NameService");

            oieEventOrb = ORB.init((String[])null, temp);

        }catch(Exception e){
            log.error("InvalidName ", e);
        }
    }

    /**
     * Load OIE Configuration
     *
     * @throws Exception
     */
    public static void initOieConfig() throws Exception{

            oieCorbaProperties = new CorbaStruct();


            oieCorbaProperties.setSystemAddress(
                    GlobalVariable.APP_PROPS.getValue("OI_NAMESERVERADDRESS"));

            oieCorbaProperties.setSystemPort(
                    GlobalVariable.APP_PROPS.getValue("OI_NAMESERVERPORT"));

            oieCorbaProperties.setSystemExtContextName(
                    GlobalVariable.APP_PROPS.getValue("OI_EXTCONTEXTNAME"));

            oieCorbaProperties.setSystemIntContextName(
                    GlobalVariable.APP_PROPS.getValue("OI_INTTCONTEXTNAME"));

            oieCorbaProperties.setSystemOrbDefault(
                    GlobalVariable.APP_PROPS.getValue("OI_ORBDEFAULTINITREF"));

            oieCorbaProperties.setSystemLicensePath(
                    GlobalVariable.APP_PROPS.getValue("OI_LICENSEDIR"));
    }

    /**
     * Initialize the CORBA Server Connection
     *
     * @param sysName
     * @throws UserException
     * @throws Exception
     */
    private static void initServerConn(String iwId) 
            throws UserException, Exception{

        POA child = null;
        POA root = null;

        POA newChildPoa = oieOrbstructure.getMyPOA(
            "ITRANSPORT/IW/oi_"+iwId, oieOrb, child, root);

        CorbaOieServerApi servant = new CorbaOieServerApi();

        byte[] ap_id = newChildPoa.activate_object(servant);

        OIE_IW_Interface ap = OIE_IW_InterfaceHelper.narrow(
                newChildPoa.id_to_reference(ap_id));

        NamingContextExt rootContext = oieOrbstructure.
                getNamingContext(oieOrb);

        NameComponent[] ns_name = rootContext.to_name(
                "ITRANSPORT/IW/oi_"+iwId);

        oieOrbstructure.bindObject(rootContext, ns_name, (
                org.omg.CORBA.Object) ap);

        newChildPoa.the_POAManager().activate();

        log.info("OIE Corba Server Connection => Success!");

        oieOrbstructure.orbRun(oieOrb);

        log.info("OIE Server Connection Shutdown!");
    }

    /**
     * Initialize the CORBA Event Channel
    * @return 
     */
    public static StructuredProxyPullSupplier createStructuredProxyPullSupplier()
    {
      StructuredProxyPullSupplier structuredProxyPullSupplier = null;
      
      try
      {
        NamingContextExt ctx = NamingContextExtHelper.narrow(oieEventOrb
          .resolve_initial_references("NameService"));

        EventChannel channel = EventChannelHelper.narrow(ctx.resolve_str("ITRANSPORT/EVENT_CHANNEL/oi_iw"));
        log.info("Found Event Channel [ITRANSPORT/EVENT_CHANNEL/oi_iw]");

        ConsumerAdmin admin = channel.default_consumer_admin();

        ProxySupplier proxy = admin.obtain_notification_pull_supplier(ClientType.STRUCTURED_EVENT, new IntHolder());
        structuredProxyPullSupplier = StructuredProxyPullSupplierHelper.narrow(proxy);

        structuredProxyPullSupplier.connect_structured_pull_consumer(null);

        return structuredProxyPullSupplier;
      } catch (org.omg.CORBA.ORBPackage.InvalidName ex) {
        log.error("org.omg.CORBA.ORBPackage.InvalidName ", ex);
      } catch (NotFound ex) {
          log.error("NotFound ", ex);
        } catch (CannotProceed ex) {
            log.error("CannotProceed ", ex);
        } catch (InvalidName ex) {
            log.error("InvalidName ", ex);
        } catch (AdminLimitExceeded ex) {
            log.error("AdminLimitExceeded ", ex);
        } catch (AlreadyConnected ex) {
            log.error("AlreadyConnected ", ex);
        }return null;
    }

    public static void cleanup(StructuredPullSupplier structuredPullSupplier)
    {
      if (structuredPullSupplier != null)
        try {
          structuredPullSupplier.disconnect_structured_pull_supplier();
        } catch (Exception ex) {
          log.warn("Error in disconnect_structured_pull_supplier", ex);
        }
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
            NamingContextExt contextName = oieOrbstructure.getNamingContext(oieOrb);

            log.info(oieCorbaProperties.getSystemIntContextName());

            NameComponent[] nameComp = contextName.to_name(
                                                            oieCorbaProperties.getSystemIntContextName());

            org.omg.CORBA.Object obj = contextName.resolve(nameComp);

            GlobalVariable.OBJ_OIE_INTERFACE = IW_OIE_InterfaceHelper.narrow(obj);

            log.info("OIE Corba Client Connection => Success!");
        }catch(InvalidName ex){
            GlobalVariable.OBJ_OIE_INTERFACE = null;
            TimeUnit.SECONDS.sleep(30);
            log.error("InvalidName "+ex.getStackTrace());
        } catch (NotFound ex) {
            GlobalVariable.OBJ_OIE_INTERFACE = null;
            TimeUnit.SECONDS.sleep(30);
            log.error("NotFound "+ex.getStackTrace());
        } catch (CannotProceed ex) {
            GlobalVariable.OBJ_OIE_INTERFACE = null;
            TimeUnit.SECONDS.sleep(30);
            log.error("CannotProceed "+ex.getStackTrace());
        }

}

    /**
     * Initialize OIE Corba Client
     */
    public static void initOieClient(){
            new Thread(new Runnable() {
      @Override
      public void run() {
              try {
                while(true){
                    if(GlobalVariable.OBJ_OIE_INTERFACE == null){
                        /* Initializes the Client Threading */
                        initClientConn();
                    }else{
                        Thread.sleep(30000);
                    }
                }
              } catch (InterruptedException e) {
                    GlobalVariable.OBJ_OIE_INTERFACE = null;
                    log.info("OIE Client Corba Connection Thread => "
                            +e.getStackTrace());
              }
      }}).start();
    }

    /**
     * Initialize OIE Corba Server
     * @param iwId
     */
    public static synchronized void initOieServer(final String iwId){
            new Thread(new Runnable() {
       @Override
       public void run() {
          try {
            /* Initializes the Server Throieding */
            initServerConn(iwId);
          } catch (Exception e) {
            log.error("OIE Server Corba Connection Thread => "+e.getStackTrace());
          }
        }}).start();
    }

}
