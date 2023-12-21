package itransport.oim.intf.simints.corba.util;

import itransport.oim.intf.simints.corba.notify.CorbaPushSupplier_VN;
import itransport.utils.PropertiesUtil;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;
import org.omg.CORBA.ORBPackage.InvalidName;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContext;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.CosNaming.NamingContextPackage.AlreadyBound;
import org.omg.CosNaming.NamingContextPackage.CannotProceed;
import org.omg.CosNaming.NamingContextPackage.NotFound;
import org.omg.CosNotification.Property;
import org.omg.CosNotifyChannelAdmin.EventChannelFactory;
import org.omg.CosNotifyChannelAdmin.EventChannelFactoryHelper;

public class CorbaUtil {
    
    private static Logger log = Logger.getLogger(CorbaPushSupplier_VN.class);
    
    private static ORB orbNaming = null;
    private static ORB orbNotification = null;
    private static Map<String, CorbaPushSupplier_VN> pushSuppliers = Collections
            .synchronizedMap(new HashMap<String, CorbaPushSupplier_VN>());
    
    public synchronized static ORB getOrbNaming() {
        
        if (orbNaming == null) {
            
            Properties p = new Properties();
            p.put("ORBInitRef", "NameService=corbaloc:iiop:" + PropertiesUtil.getApplicationProperty("nameserver.host")
                    + ":" + PropertiesUtil.getApplicationProperty("nameserver.port") + "/NameService");
            p.put("ORBDefaultInitRef", "corbaloc::" + PropertiesUtil.getApplicationProperty("notify.host") + ":"
                    + PropertiesUtil.getApplicationProperty("notify.port"));
            
            p.put("vbroker.se.iiop_tp.host", PropertiesUtil.getApplicationProperty("orb.host"));
            p.put("vbroker.se.iiop_tp.scm.iiop_tp.listener.port", PropertiesUtil.getApplicationProperty("orb.port"));
            
            p.putAll(PropertiesUtil.getVbrokerProperties());
            log.info("Init orb with : " + p);
            orbNaming = ORB.init((String[]) null, p);
        }
        return orbNaming;
    }
    
    public synchronized static ORB getOrbNotification() {
        
        if (orbNotification == null) {
            Properties p = new Properties();
            p.put("ORBInitRef",
                    "NotificationService=corbaloc:iiop:" + PropertiesUtil.getApplicationProperty("notify.host") + ":"
                            + PropertiesUtil.getApplicationProperty("notify.port") + "/NotificationService");
            p.putAll(PropertiesUtil.getVbrokerProperties());
            log.info("Init orb with : " + p);
            orbNotification = ORB.init((String[]) null, p);
        }
        return orbNotification;
    }
    
    public static org.omg.CosNaming.NamingContext bindContext(org.omg.CosNaming.NamingContext parentContext,
            String contextName) {
        
        NameComponent[] ns_name = { new NameComponent(contextName, "") };
        int count = 3; // we will try 3 time to bind or resolve a context
        while (count-- >= 0) {
            try {
                org.omg.CORBA.Object obj = parentContext.resolve(ns_name);
                log.info("Context resolved:" + contextName);
                return org.omg.CosNaming.NamingContextHelper.narrow(obj);
            } catch (Exception e) { // don't care
                log.error(e);
            }
            
            // the context not exists, so we need to bind a new one
            log.info("Context not found, to bind a new one:" + contextName);
            NamingContext newContext = null;
            try {
                newContext = parentContext.bind_new_context(ns_name);
                log.info("Context bound success:" + contextName);
                return newContext;
            } catch (Exception e) {
                log.info("Bind context error, try again:" + e.getMessage());
                
            }
        } // while
        log.info("GlobalVars.bindContext() failed, Program Exit. parentContext=" + parentContext + ",contextName="
                + contextName);
        System.exit(0);
        return null;
    }
    
    public static void bindObject(NamingContext nc, NameComponent[] name, org.omg.CORBA.Object obj)
            throws org.omg.CORBA.UserException {
        try {
            nc.rebind(name, obj);
        } catch (NotFound nf) {
            NameComponent[] tmpName = new NameComponent[name.length - 1];
            for (int i = 0; i < name.length - 1; i++) {
                tmpName[i] = name[i];
            }
            createContextPath(nc, tmpName);
            nc.rebind(name, obj);
        }
    }
    
    public static void createContextPath(NamingContext nc, NameComponent[] name) throws org.omg.CORBA.UserException {
        NamingContext tmpCxt = nc;
        NameComponent[] tmpName = new NameComponent[1];
        for (int i = 0; i < name.length; i++) {
            try {
                tmpName[0] = name[i];
                tmpCxt = tmpCxt.bind_new_context(tmpName);
            } catch (NotFound ex) {
                continue;
            } catch (AlreadyBound ex) {
                tmpCxt = org.omg.CosNaming.NamingContextExtHelper.narrow(tmpCxt.resolve(tmpName));
                continue;
            } catch (CannotProceed e) {
                throw e;
            }
        }
    }
    
    public synchronized static org.omg.CORBA.Object getCorbaObject(String contextName) throws InvalidName,
            org.omg.CosNaming.NamingContextPackage.InvalidName, NotFound, CannotProceed {
        
        org.omg.CORBA.Object obj = CorbaUtil.getOrbNaming().resolve_initial_references("NameService");
        NamingContextExt namingContextExt = NamingContextExtHelper.narrow(obj);
        
        NameComponent[] nameComp = namingContextExt.to_name(contextName);
        return namingContextExt.resolve(nameComp);
        
    }
    
    public static void createPushSuppliers(String[] channels) throws Exception {
        
        // Create 30 unused channels so that we don't use the OIE channels
        Iterator<Integer> channelsId = CorbaUtil.createChannels(30 + channels.length).iterator();
        for (String event_channel_name : channels) {
            log.info("Creating push supplier for channel : " + event_channel_name);
            CorbaPushSupplier_VN push = new CorbaPushSupplier_VN(event_channel_name, channelsId.next());
            push.init();
            pushSuppliers.put(event_channel_name, push);
        }
    }
    
    private static List<Integer> createChannels(int number) throws Exception {
        
        log.info("Resolving NotificationService...");
        org.omg.CORBA.Object notification_service = getOrbNotification().resolve_initial_references(
                "NotificationService");
        log.info("Narrowing EventChannelFactory...");
        EventChannelFactory channelFactory = EventChannelFactoryHelper.narrow(notification_service);
        
        log.info("Getting all Channels...");
        int[] ids = channelFactory.get_all_channels();// get ID of every event
                                                      // channel
        log.info(ids.length + " Channels found...");
        
        List<Integer> result = new LinkedList<Integer>();
        for (int i = 0; i < number; i++) {
            if (i < ids.length) {
                result.add(ids[i]);
                log.info("Using channel with id " + ids[i]);
            } else {
                // to create a new one
                Property[] QoS = new Property[0];
                Property[] Admin = new Property[0];
                org.omg.CORBA.IntHolder id = new org.omg.CORBA.IntHolder();
                channelFactory.create_channel(QoS, Admin, id);
                result.add(id.value);
                log.info("Using new channel with id " + id.value);
            }
        }
        Collections.sort(result);
        Collections.reverse(result);
        return result;
    }
    
    public static CorbaPushSupplier_VN getPushSupplier(String channel) {
        return pushSuppliers.get(channel);
    }
}
