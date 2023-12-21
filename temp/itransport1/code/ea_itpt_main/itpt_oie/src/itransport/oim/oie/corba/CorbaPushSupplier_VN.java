package itransport.oim.oie.corba;

import java.util.HashSet;
import java.util.Set;

import org.apache.log4j.Logger;
import org.omg.CosNotification.Property;
import org.omg.CosNotifyChannelAdmin.EventChannel;
import org.omg.CosNotifyChannelAdmin.EventChannelFactory;
import org.omg.CosNotifyChannelAdmin.EventChannelFactoryHelper;

import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class uses visinotify serice to broadcast events, modified
 * from old version CorbaPushSupplier, which uses event channel. This class is
 * more stable than older version
 * </p>
 * <p>
 * Copyright: Copyright (c) 2004-2005
 * </p>
 * <p>
 * Company:
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class CorbaPushSupplier_VN {

	private static Logger log = Logger.getLogger(CorbaPushSupplier_VN.class);

	private String _event_channel_name = null;
	private org.omg.CosNotifyChannelAdmin.ProxyPushConsumer _pushConsumer = null;
	EventChannel _channel = null;

	private boolean _ready = false;
	private final int _id;

	public CorbaPushSupplier_VN(String event_channel_name, int id) throws Exception {
		_event_channel_name = event_channel_name;
		_id = id;
	}

	/**
	 * if the qantity of current channels is less than number, then create some
	 * 
	 * @param orb    ORB
	 * @param number int
	 * @throws Exception
	 * @return int[] all IDs of current channels
	 */
	public static Set<Integer> createChannels(int number) throws Exception {
		org.omg.CORBA.Object notification_service = GlobalVars.getOrb()
				.resolve_initial_references("NotificationService");
		EventChannelFactory channelFactory = EventChannelFactoryHelper.narrow(notification_service);

		int[] ids = channelFactory.get_all_channels();// get ID of every event
														// channel

		Set<Integer> result = new HashSet<Integer>();
		for (int i = 0; i < number; i++) {
			if (i < ids.length) {
				result.add(ids[i]);
			} else {
				// to create a new one
				Property[] QoS = new Property[0];
				Property[] Admin = new Property[0];
				org.omg.CORBA.IntHolder id = new org.omg.CORBA.IntHolder();
				channelFactory.create_channel(QoS, Admin, id);
				result.add(id.value);
			}
		}
		return result;
	}

	public void init() throws Exception {
		try {
			// get service reference
			org.omg.CORBA.Object notification_service = GlobalVars.getOrb()
					.resolve_initial_references("NotificationService");
			EventChannelFactory channelFactory = EventChannelFactoryHelper.narrow(notification_service);

			_channel = channelFactory.get_event_channel(_id);

			// get name service
			org.omg.CORBA.Object name_service = GlobalVars.getOrb().resolve_initial_references("NameService");
			org.omg.CosNaming.NamingContextExt root_context = org.omg.CosNaming.NamingContextExtHelper
					.narrow(name_service);

			// bind channel, so consumer can get it by resolving name context
			org.omg.CosNaming.NameComponent[] name = root_context.to_name(_event_channel_name);
			GlobalVars.bindObject(root_context, name, _channel);

			// get its default supplier admin
			org.omg.CosNotifyChannelAdmin.SupplierAdmin admin = _channel.default_supplier_admin();
			org.omg.CORBA.IntHolder proxy_id = new org.omg.CORBA.IntHolder();

			// create a proxy
			org.omg.CosNotifyChannelAdmin.ProxyConsumer proxy = admin
					.obtain_notification_push_consumer(org.omg.CosNotifyChannelAdmin.ClientType.ANY_EVENT, proxy_id);
			log.info("ProxyConsumer obtained with id=" + proxy_id.value);

			_pushConsumer = org.omg.CosNotifyChannelAdmin.ProxyPushConsumerHelper.narrow(proxy);
			_pushConsumer.connect_any_push_supplier(null);
			_ready = true;
		} catch (Exception e) {
			log.error("Error:", e);
			_ready = false;
			throw e;
		}
	}

	public void push(org.omg.CORBA.Any any) throws Exception {
		try {
			_pushConsumer.push(any);
		} catch (Exception e) {
			_ready = false;
			throw e;
		}
	}

	public boolean isReady() {
		return _ready;
	}

	public void disconnect() {
		_ready = false;
		try {
			_pushConsumer.disconnect_push_consumer();
		} catch (Exception e) {
			log.error("Error:", e);
		}
	}
}
