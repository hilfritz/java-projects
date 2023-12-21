package itransport.oim.oie.pmcs;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: A timer to monitor EMAS PMCS&Traffic Measure. If there is no
 * such data comes from EMAS for a specific time period, a timeout should be set
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class PMCS_TrafficMeasure_Timer {
	private static Logger log = Logger.getLogger(PMCS_TrafficMeasure_Timer.class);
	private static long _lastTime = System.currentTimeMillis();

	public static void reset() {
		// if PMCS or TrafficMeasure Msg coms, reset this timer
		log.debug("PMCS_TrafficMeasure_Timer.reset()");
		_lastTime = System.currentTimeMillis();
		SystemStatusHandling.EMAS_PMCS_TrafficMeasure_Reset();
	}

	public static void checkTimeout() {
		long current = System.currentTimeMillis();
		long term = (current - _lastTime);
		if (term > 1000 * Configs.getPMCS_TrafficMeasure_Timeout()) { // if we have not got msg for a long time
			SystemStatusHandling.EMAS_PMCS_TrafficMeasure_Timeout();
			_lastTime = current;
		}
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			checkTimeout();
		}
	}
}
