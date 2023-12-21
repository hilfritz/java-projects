package itransport.tem.temintf;

import java.util.Hashtable;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class SIMHandler {
	private static final Log LOG = LogFactory.getLog(SIMHandler.class);

	// TODO These Hashtable _imp_buffer and _moe_buffer were initially public.
	// But they are not called in TEM.
	// Check where they are called
	private static Hashtable impactBuffer;
	private static Hashtable moeBuffer;

	public static synchronized void updateEventImpactBuffer(int simId, SIMEventImpact imp) {
		synchronized (impactBuffer) {
			if (imp != null) {
				impactBuffer.put(Integer.toString(simId), imp);
				impactBuffer.notifyAll();
				LOG.debug(new StringBuffer("updateEventImpactBuffer(): Event impact for ReqID=").append(simId).append(
						" added to impact buffer & notify waiting buffer"));
			}
		}
	}

	public static void updateIPMOEBuffer(int simId, SIMIPMOE moe) {
		synchronized (moeBuffer) {
			if (moe != null) {
				moeBuffer.put(Integer.toString(simId), moe);
				moeBuffer.notifyAll();
				LOG.debug(new StringBuffer("updateIPMOEBuffer(): IP MOE for ReqID=").append(simId).append(
						" added to MOE buffer & notify waiting buffer"));
			}
		}

	}
}
