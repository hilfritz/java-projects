package itransport.oim.intf.emas;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * Title: EMAS Interface
 * </p>
 * <p>
 * Description: Interface between EMAS and OI engine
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
class PMCSValue {
	float measure;
	long datetime;

	PMCSValue(long datetime, float measure) {
		this.datetime = datetime;
		this.measure = measure;
	}
}

public class PMCSThreshold {
	private static Map<String, PMCSValue> _pmcs = new HashMap<String, PMCSValue>();
	private static double _pmcsValueThreshold = 0.01 * Configs.getPMCS_Value_Threshold();
	private static long _pmcsTimeThreshold = 1000 * Configs.getPMCS_Time_Threshold();

	// return: 0--within threshold, no update need
	// 1--over threshold but within 1min, need update to current db but not for
	// history db
	// 2--over threshold and over 1min, update to both current db and history db
	public static int passThreshold(String equipID, long typeCode, float measure) {
		int ret;
		String key = equipID + typeCode;
		long current_time = System.currentTimeMillis();

		PMCSValue oldMeasure = _pmcs.get(key);
		if (oldMeasure == null) {
			oldMeasure = new PMCSValue(current_time, measure);
			_pmcs.put(key, oldMeasure);
			ret = 2;
		} else {
			if (current_time / (60 * 1000) - oldMeasure.datetime / (60 * 1000) >= 1) {// 1 minute
				ret = 2;
				oldMeasure.datetime = current_time;
				oldMeasure.measure = measure;
			} else if (Math.abs(measure - oldMeasure.measure) > oldMeasure.measure * _pmcsValueThreshold// value
																										// thresold
					|| (current_time - oldMeasure.datetime) > _pmcsTimeThreshold) {// time threshold
				ret = 1;
				oldMeasure.datetime = current_time;
				oldMeasure.measure = measure;
			} else {
				ret = 0; // within threshold
			}
		}
		return ret;
	}

}
