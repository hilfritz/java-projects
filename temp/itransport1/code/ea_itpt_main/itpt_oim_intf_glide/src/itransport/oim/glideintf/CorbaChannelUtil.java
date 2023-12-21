package itransport.oim.glideintf;

import org.apache.log4j.Logger;
import org.omg.CORBA.IntHolder;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.CosNotifyChannelAdmin.ClientType;
import org.omg.CosNotifyChannelAdmin.ConsumerAdmin;
import org.omg.CosNotifyChannelAdmin.EventChannel;
import org.omg.CosNotifyChannelAdmin.ProxySupplier;
import org.omg.CosNotifyChannelAdmin.StructuredProxyPullSupplier;
import org.omg.CosNotifyChannelAdmin.StructuredProxyPullSupplierHelper;
import org.omg.CosNotifyComm.StructuredPullSupplier;

public abstract class CorbaChannelUtil {

	private static Logger log = Logger.getLogger(CorbaChannelUtil.class);

	public static StructuredProxyPullSupplier createStructuredProxyPullSupplier(String eventChannelName) {

		StructuredProxyPullSupplier structuredProxyPullSupplier = null;
		try {
			// Access Naming Service
			NamingContextExt ctx = NamingContextExtHelper
					.narrow(GlobalVars.getORBForSCATSNotify().resolve_initial_references("NameService"));

			// Initialise the Event Channel
			EventChannel channel = org.omg.CosNotifyChannelAdmin.EventChannelHelper
					.narrow(ctx.resolve_str(eventChannelName));
			log.info("Found Event Channel [" + eventChannelName + "]");

			// Get default consumer admin
			ConsumerAdmin admin = channel.default_consumer_admin();

			// Create a proxy
			ProxySupplier proxy = admin.obtain_notification_pull_supplier(ClientType.STRUCTURED_EVENT, new IntHolder());
			structuredProxyPullSupplier = StructuredProxyPullSupplierHelper.narrow(proxy);

			// Connect consumer to the supplier
			structuredProxyPullSupplier.connect_structured_pull_consumer(null);

			return structuredProxyPullSupplier;
		} catch (Exception ex) {
			log.error("Unable to create Structured Pull Supplier!", ex);
			return null;
		}
	}

	public static void cleanup(StructuredPullSupplier structuredPullSupplier) {
		if (structuredPullSupplier != null) {
			try {
				structuredPullSupplier.disconnect_structured_pull_supplier();
			} catch (Exception ex) {
				log.warn("Error in disconnect_structured_pull_supplier", ex);
			}
		}
	}
}
