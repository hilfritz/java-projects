package itransport.oim.intf.st.util.helper;

import itransport.oim.intf.st.util.STProperties;
import itransportITPMS.PlantReadingData;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * Title: PlantReadingFilter
 * </p>
 * <p>
 * Description: This class will filter a plant reading to indicate a suitable operation before forwarding to OIE
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Huang Bo
 * @version 1.0
 */

public class PlantReadingFilter {
	private static Map<String, PlantReadingValue> _prHolder = new HashMap<String, PlantReadingValue>();

	public static final int NOACTION = 0;
	public static final int UPDATE_GIS = 1;
	public static final int UPDATE_ALL = 2;

	/**
	 * Core method of filtering a plant reading. If plant reading value is within threshold, no update any Database need
	 * if over threshold but within 1 minute, need update to GIS database but not for history database. if over
	 * threshold and over 1min, update to both GIS database and history database
	 * 
	 * @param equipID
	 *            plant reading equipment ID
	 * @param readingCode
	 *            plant reading code
	 * @param measure
	 *            plant reading measure
	 * @return NOACTION(0) - within threshold, no update need
	 *         <p>
	 *         UPDATE_GIS(1) - over threshold but within 1min, need update to GIS database but not for history database
	 *         <p>
	 *         UPDATE_ALL(2) - over threshold and over 1min, update to both GIS database and history database
	 */

	public static int passThreshold(PlantReadingData read) {
		final String key = read.equipID + read.readingCode;
		final long current_time = read.detTime;

		final float measure = read.readingValue.extract_float();

		// Get the previous measure
		PlantReadingValue oldMeasure = _prHolder.get(key);

		// No previous measure, update all
		if (oldMeasure == null) {
			oldMeasure = new PlantReadingValue(current_time, measure);
			_prHolder.put(key, oldMeasure);
			return UPDATE_ALL;
		}

		// filter interval is over, update all
		if (current_time / (60 * 1000) - oldMeasure.datetime / (60 * 1000) >= STProperties.getFilterInterval()) {
			oldMeasure.datetime = current_time;
			oldMeasure.value = measure;
			return UPDATE_ALL;
		}

		// check if THREASHOLD applies
		Integer valueThreshold = STProperties.getValueThreshold(read.equipType, read.readingCode);
		if (valueThreshold != null) {

			if (Math.abs(measure - oldMeasure.value) > oldMeasure.value * (valueThreshold / 100)) {
				oldMeasure.datetime = current_time;
				oldMeasure.value = measure;
				return UPDATE_GIS;
			}
		}

		return NOACTION; // within threshold
	}
}

/**
 * 
 * <p>
 * Title: PlantReadingValue
 * </p>
 * <p>
 * Description: a inner class of PlantReadingFilter, a value object
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Huang Bo
 * @version 1.0
 */
class PlantReadingValue {
	float value;
	long datetime;

	PlantReadingValue(final long datetime, final float value) {
		this.datetime = datetime;
		this.value = value;
	}

	@Override
	public String toString() {
		return "(" + this.datetime + ")(" + this.value + ")";
	}
}
