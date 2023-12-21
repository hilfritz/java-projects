package itransport.tim.datafusion;

import org.apache.log4j.Logger;

import itransport.tim.common.TiHubCommon;
import itransport.tim.utils.TiHubConstant;

/**
 * <p>
 * Title: TI-Hub Application
 * </p>
 * <p>
 * Description: This class is used to fuse the traffic data and the algorithm is based on floating window and parameter
 * weightage.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author: Wang Dong Yun
 * @version 1.0
 */

public class TiHubWtAverage {
	private static final Logger log = Logger.getLogger(TiHubWtAverage.class);
	
	/** hold data fuson period in millisecnods */
	// private int _DataFusionPeriod = TiHubConstant.getDataFusionPeriod()*60000;
	// private int _DataLifeSpan = TiHubConstant.getTrafficDataLifeSpan()*60000;
	private long _time;
	private float[] _value;
	private float _weight;

	/** constructor */
	public TiHubWtAverage(final boolean flag) {
		this._time = 0;
		this._weight = 0;
		if (flag) // only for speed or volume that has a estimated value
		{
			this._value = new float[2];
			this._value[0] = -1;
			this._value[1] = -1;
		} else {
			this._value = new float[1];
			this._value[0] = -1;
		}
	}

	/** fuse traffic data based on the time and weight */
	public synchronized void fuseCurrentData(long tm, float wt, float val) {
		log.debug("\n********* Fusing data=" +val + "; time=" + tm + "; weight=" + wt);
		log.debug("\n********* Last Fused data=" +this._value[0] + "; time=" + this._time + "; weight=" + this._weight);
		if (tm >= this._time) {
			final long temp_time = this._time;
			final float temp_value = this._value[0];
			final float temp_weight = this._weight;

			this._time = tm;
			this._value[0] = val;
			this._weight = wt;

			tm = temp_time;
			val = temp_value;
			wt = temp_weight;
		}
		fuseCurrentDataAux(tm, wt, val);
	}

	/** fuse data based on the overlap and weight */
	public void fuseCurrentDataAux(final long tm, final float wt, final float val) {
		String logMsg = "";
		final float overlap = getOverlap(tm);
		if ((this._weight + wt * overlap) == 0.0f) {
			this._value[0] = 0.0f;
		} else {
			logMsg = "********* Fused value=" + "((" + this._value[0] + " * " + this._weight + ") + (" + val + " * "
					+ wt + " * " + overlap + ")) / (" + this._weight + " + " + wt + " * " + overlap + ")" + " = ";

			this._value[0] = ((this._value[0] * this._weight) + (val * wt * overlap)) / (this._weight + wt * overlap);
			log.debug("\n" + logMsg + this._value[0] + "\n");
		}

	}

	/** get overlap based on the time */
	private float getOverlap(final long tm) {
		float result = 0;

		if ((tm + TiHubConstant.getDataFusionPeriod()) > this._time) {
			// log.info("tm is "+tm+" dfp is "+_DataFusionPeriod+" _time is "+_time);
			result = (tm + TiHubConstant.getDataFusionPeriod() - this._time)
					/ (float) TiHubConstant.getDataFusionPeriod();
			// log.info("result is "+result);
		}
		return result;
	}

	/** set the estimate value */
	public void setEstimateValue(final float val) {
		this._value[1] = val;
	}

	/** get the estimate value */
	public float getEstimateValue() {
		return this._value[1];
	}

	/** get current value or estimate value, lifespan is the valid period */
	public int getValueAndEstiLifeSpan() {

		if (this._time > (System.currentTimeMillis() - TiHubCommon.getDataLifeSpan())) {
			return (int) (this._value[0] + 0.5);
		} else {
			if (this._value.length > 1) {
				if (this._value[1] > 0.0) {
					return (int) -this._value[1];
				} else {
					return 99999;
				}
			} else {
				return 99999;
			}
		}
	}

	/** get integer value */
	public int getIntValue() {

		if (this._time > (System.currentTimeMillis() - TiHubConstant.getDataFusionPeriod())) {
			return (int) (this._value[0] + 0.5);
		} else {
			return -10;
		}
	}

	/** get float value */
	public float getValue() {
		if (this._time > (System.currentTimeMillis() - TiHubConstant.getDataFusionPeriod())) {
			// log.info("in getValue():"+new Date(_time).toString()+" speed:"+_value[0]);
			return this._value[0];
		} else {
			return (float) -10.0;
		}
	}

	/** get current value or estimate value, lifespan is fusion period */
	public int getValueAndEsti() {
		if (this._time > (System.currentTimeMillis() - TiHubConstant.getDataFusionPeriod())) {
			return (int) (this._value[0] + 0.5);
		} else {
			if (this._value.length > 1) {
				if (this._value[1] > 0.0) {
					return (int) -this._value[1];
				} else {
					return 99999;
				}
			} else {
				return 99999;
			}
		}
	}

	/** get current value or estimate value for i-transport operational database */
	public int getValueCurrDBAndEsti() {
		if (this._time > (System.currentTimeMillis() - TiHubCommon.getDBDataLifeSpan())) {
			return (int) (this._value[0] + 0.5);
		} else {
			if (this._value.length > 1) {
				if (this._value[1] > 0.0) {
					return (int) -this._value[1];
				} else {
					return 99999;
				}
			} else {
				return 99999;
			}
		}
	}

	/** get current value, lifespan is the vaid period */
	public int getValueLifeSpan() {
		if (this._time > (System.currentTimeMillis() - TiHubCommon.getDataLifeSpan())) {
			return (int) (this._value[0] + 0.5);
		} else {
			return -10;
		}
	}

	/** get the fusion time */
	public long getTime() {
		return this._time;
	}
}