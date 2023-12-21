package itransport.oim.intf.simints.corba.util;

import itransport.utils.exception.NamingServiceException;
import itransport.utils.run.Sched.SchedJob;

import org.apache.log4j.Logger;
import org.omg.CosNotifyChannelAdmin.EventChannel;
import org.omg.CosNotifyChannelAdmin.EventChannelFactory;
import org.omg.CosNotifyChannelAdmin.EventChannelFactoryHelper;

public class SimCorbaChannel extends SchedJob {
    
    private final int channelID;
    private final String channelName;
    
    private final Logger log = Logger.getLogger(this.getClass());
    
    private org.omg.CosNotifyChannelAdmin.ProxyPushConsumer _pushConsumer = null;
    EventChannel _channel = null;
    
    public SimCorbaChannel(int channelID, String channelName, String taskClassName) throws NamingServiceException,
            ClassNotFoundException {
        this.channelID = channelID;
        this.channelName = channelName;
    }
    
    public void register() throws Exception {
        try {
            // get service reference
            org.omg.CORBA.Object notification_service = CorbaUtil.getOrbNaming().resolve_initial_references(
                    "NotificationService");
            EventChannelFactory channelFactory = EventChannelFactoryHelper.narrow(notification_service);
            
            _channel = channelFactory.get_event_channel(channelID);
            
            // get name service
            org.omg.CORBA.Object name_service = CorbaUtil.getOrbNaming().resolve_initial_references("NameService");
            org.omg.CosNaming.NamingContextExt root_context = org.omg.CosNaming.NamingContextExtHelper
                    .narrow(name_service);
            
            // bind channel, so consumer can get it by resolving name context
            org.omg.CosNaming.NameComponent[] name = root_context.to_name(channelName);
            CorbaUtil.bindObject(root_context, name, _channel);
            
            // get its default supplier admin
            org.omg.CosNotifyChannelAdmin.SupplierAdmin admin = _channel.default_supplier_admin();
            org.omg.CORBA.IntHolder proxy_id = new org.omg.CORBA.IntHolder();
            
            // create a proxy
            org.omg.CosNotifyChannelAdmin.ProxyConsumer proxy = admin.obtain_notification_push_consumer(
                    org.omg.CosNotifyChannelAdmin.ClientType.ANY_EVENT, proxy_id);
            log.info("ProxyConsumer obtained with id = " + proxy_id.value);
            
            _pushConsumer = org.omg.CosNotifyChannelAdmin.ProxyPushConsumerHelper.narrow(proxy);
            _pushConsumer.connect_any_push_supplier(null);
        } catch (Exception e) {
            log.error("Error:", e);
            throw e;
        }
    }
    
    @Override
    public void exec() {
        // TODO Auto-generated method stub
        
    }
}
