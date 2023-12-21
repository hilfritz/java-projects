package itransport.oim.glideintf;

import java.util.Properties;

import org.omg.CORBA.IntHolder;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.CosNotification.StructuredEvent;
import org.omg.CosNotifyChannelAdmin.ClientType;
import org.omg.CosNotifyChannelAdmin.ConsumerAdmin;
import org.omg.CosNotifyChannelAdmin.EventChannel;
import org.omg.CosNotifyChannelAdmin.ProxySupplier;
import org.omg.CosNotifyChannelAdmin.StructuredProxyPullSupplier;
import org.omg.CosNotifyChannelAdmin.StructuredProxyPullSupplierHelper;

import SCATS.AlarmMgrAlarmStructHelper;
import SCATS.SMStructHelper;
import SCATS.SiteDetectorCountStructHelper;
import SCATS.SitePlanStatusStructHelper;
import SCATS.UCDStructHelper;

public class GlideEventChannelTester {

	public static void main(String[] args) {

		if (args.length != 3) {
			System.out.println("Usage: [NameService IP] [NameService Port] [Event Channel Name]");
		} else {

			StructuredProxyPullSupplier supplier = null;
			final String eventChannelName = args[2];

			try {
				// Access Naming Service
				NamingContextExt ctx = NamingContextExtHelper.narrow(getOrb(args[0], args[1]).resolve_initial_references("NameService"));

				// Initialise the Event Channel
				EventChannel channel = org.omg.CosNotifyChannelAdmin.EventChannelHelper.narrow(ctx.resolve_str(eventChannelName));
				System.out.println("Found Event Channel [" + eventChannelName + "]");

				// Get default consumer admin
				ConsumerAdmin admin = channel.default_consumer_admin();

				// Create a proxy
				ProxySupplier proxy = admin.obtain_notification_pull_supplier(ClientType.STRUCTURED_EVENT,
						new IntHolder());

				supplier = StructuredProxyPullSupplierHelper.narrow(proxy);

				// Connect consumer to the supplier
				supplier.connect_structured_pull_consumer(null);

				while (true) {
					System.out.println("Try to pull from Event Channel");
					StructuredEvent event = supplier.pull_structured_event();
					System.out.println("Print details of data pull from Event Channel");
					if (event.remainder_of_body.type().equal(AlarmMgrAlarmStructHelper.type())) {
						System.out.println("remainder_of_body="
											+ AlarmMgrAlarmStructHelper.extract(event.remainder_of_body));
					} else if (event.remainder_of_body.type().equal(SMStructHelper.type())) {
						System.out.println("remainder_of_body=" + SMStructHelper.extract(event.remainder_of_body));
					} else if (event.remainder_of_body.type().equal(UCDStructHelper.type())) {
						System.out.println("remainder_of_body=" + UCDStructHelper.extract(event.remainder_of_body));
					} else if (event.remainder_of_body.type().equal(SitePlanStatusStructHelper.type())) {
						System.out.println("remainder_of_body="
											+ SitePlanStatusStructHelper.extract(event.remainder_of_body));
					} else if (event.remainder_of_body.type().equal(SiteDetectorCountStructHelper.type())) {
						System.out.println("remainder_of_body="
											+ SiteDetectorCountStructHelper.extract(event.remainder_of_body));
					} else {
						System.out.println("remainder_of_body=" + event.remainder_of_body);
					}
				}
			} catch (Exception ex) {
				System.out.println("Error!");
				ex.printStackTrace();
			} finally {
				if (supplier != null) {
					supplier.disconnect_structured_pull_supplier();
				}
			}
		}
	}

	private static ORB getOrb(String ipAddress, String portNo) {
		Properties temp = new Properties();
		temp.put("org.omg.CORBA.ORBClass", "com.inprise.vbroker.orb.ORB");
		temp.put("org.omg.CORBA.ORBSingletonClass", "com.inprise.vbroker.orb.ORB");
		temp.put("ORBInitRef", "NameService=corbaloc:iiop:" + ipAddress + ":" + portNo + "/NameService");
		return ORB.init((String[]) null, temp);
	}
}
