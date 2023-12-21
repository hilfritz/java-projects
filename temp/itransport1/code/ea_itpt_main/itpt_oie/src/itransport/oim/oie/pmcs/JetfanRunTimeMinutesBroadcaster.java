package itransport.oim.oie.pmcs;

import java.util.Timer;
import java.util.TimerTask;

import org.apache.log4j.Logger;

import itransport.EMJetFanList;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.his.DB_His_Emas_Pmcs_Rt_Attr;

public class JetfanRunTimeMinutesBroadcaster {
	private static JetfanRunTimeMinutesBroadcaster instance = null;
	private static final long CONST_BROADCAST_INTERVAL = 60 * 1000; // 1*1000
																	// msec = 1
																	// sec
	private static final long CONST_BROADCAST_INITIAL_DELAY = 0; // 1*1000
																	// msec
																	// = 1
																	// sec
	private static final Timer masterTimer = new Timer();

	private JetfanRunTimeMinutesBroadcaster() {
		init();
	}

	public static void ensureAlive() {
		if (instance == null) {
			instance = new JetfanRunTimeMinutesBroadcaster();
		}
	}

	private void init() {
		masterTimer.scheduleAtFixedRate(new JetfanRunTimeMinutesBroadcasterTimerTask(), CONST_BROADCAST_INITIAL_DELAY,
				CONST_BROADCAST_INTERVAL);
	}

	private class JetfanRunTimeMinutesBroadcasterTimerTask extends TimerTask {
		private final Logger log = Logger.getLogger(JetfanRunTimeMinutesBroadcasterTimerTask.class);

		@Override
		public void run() {
			if (DB_His_Emas_Pmcs_Rt_Attr.hasJetFanToBroadCast()) {
				log.info("Broadcasting " + DB_His_Emas_Pmcs_Rt_Attr.getNumberOfJetFanToBroadCase()
						+ " Jetfan Run Time (Min) information to IWs.");
				String equipmentId = DB_His_Emas_Pmcs_Rt_Attr.getFirstJetfanID();
				EMJetFanList Event = new EMJetFanList();
				Event.equipId = equipmentId;
				Event.thresholdMax = DB_His_Emas_Pmcs_Rt_Attr.getJetFanThreshold(equipmentId);
				CorbaEventChannel.sendToAllCCM(Event);
			} else {
				log.info("No Jetfan Run Time (Min) information is needed to inform IWs.");
			}
		}
	}
}
