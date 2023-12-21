import java.util.Properties;

import org.omg.CORBA.IntHolder;
import org.omg.CORBA.ORBPackage.InvalidName;
import org.omg.CosNotification.Property;
import org.omg.CosNotification.UnsupportedAdmin;
import org.omg.CosNotification.UnsupportedQoS;
import org.omg.CosNotifyChannelAdmin.EventChannel;
import org.omg.CosNotifyChannelAdmin.EventChannelFactory;
import org.omg.CosNotifyChannelAdmin.EventChannelFactoryHelper;

public class TestNotify {

	public EventChannel getEventChannel(org.omg.CORBA.ORB orb, IntHolder id) throws InvalidName, UnsupportedQoS,
			UnsupportedAdmin {

		// get service reference
		org.omg.CORBA.Object service = orb.resolve_initial_references("NotificationService");

		// Search for the channel
		EventChannelFactory channelFactory = EventChannelFactoryHelper.narrow(service);
		try {
			return channelFactory.get_event_channel(id.value);
		} catch (org.omg.CosNotifyChannelAdmin.ChannelNotFound cnf) {

			// Channel not found, create one
			Property[] QoS = new Property[0];
			Property[] Admin = new Property[0];
			return channelFactory.create_channel(QoS, Admin, id);
		}
	}

	public static void main(String[] args) {
		try {
			Properties p = System.getProperties();

			p.put("org.omg.CORBA.ORBClass", "com.inprise.vbroker.orb.ORB");
			p.put("org.omg.CORBA.ORBSingletonClass", "com.inprise.vbroker.orb.ORBSingleton");
			p.put("ORBInitRef", "NameService=corbaloc:iiop:10.180.8.48:20002/NameService");
			p.put("ORBDefaultInitRef", "corbaloc::10.180.8.48:14100");

			org.omg.CORBA.ORB orb = org.omg.CORBA.ORB.init(args, null);

			// get service reference
			org.omg.CORBA.Object service = orb.resolve_initial_references("NotificationService");

			// get the first channel
			// to create a new channel
			EventChannelFactory channelFactory = EventChannelFactoryHelper.narrow(service);
			Property[] QoS = new Property[0];
			Property[] Admin = new Property[0];
			IntHolder id = new IntHolder();
			EventChannel channel = channelFactory.create_channel(QoS, Admin, id);

			if (channel == null) {
				// no channel exists.
				System.out.println("pls create a channel");
				System.exit(1);
			}

			// get its default supplier admin
			org.omg.CosNotifyChannelAdmin.SupplierAdmin admin = channel.default_supplier_admin();
			System.out.println(channelFactory.get_event_channel(97490742));
			org.omg.CORBA.IntHolder proxy_id = new org.omg.CORBA.IntHolder();
			// create a proxy
			org.omg.CosNotifyChannelAdmin.ProxyConsumer proxy = admin.obtain_notification_push_consumer(
					org.omg.CosNotifyChannelAdmin.ClientType.ANY_EVENT, proxy_id);

			org.omg.CosNotifyChannelAdmin.ProxyPushConsumer consumer = org.omg.CosNotifyChannelAdmin.ProxyPushConsumerHelper
					.narrow(proxy);
			consumer.connect_any_push_supplier(null);

			// connect to it
			int i = 0;
			try {
				for (int count = 1; count <= 10000; count++) {
					System.out.println("Sending " + i);
					org.omg.CORBA.Any untyped = orb.create_any();
					untyped.insert_string("chanel data chanel data chanel data chanel data chanel data " + i++);

					consumer.push(untyped);

					Thread.sleep(1000);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}

			//
			// clean up gracefully
			// flush buffered events if any, then disconnect
			consumer.disconnect_push_consumer();
		} catch (Exception e) {
			e.printStackTrace();
		}

		System.out.println("untyped event test complete");
	}

}
