package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to store road link attributes.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang DongYun
 * @version 1.0
 */

import itransport.tim.datafusion.TiHubWtAverage;

public class TiHubRoadLink {
	private final int _link_id;
	private final TiHubWtAverage _speed, _vol, _occ;
	private char _los;
	private int _no_lane;
	private int _type;

	/** expressway los thresholds */
	final private float EWAYLOSA = (float) 0.1; // 75/750
	final private float EWAYLOSB = (float) 0.0588; // 72/1225
	final private float EWAYLOSC = (float) 0.0388; // 67/1725
	final private float EWAYLOSD = (float) 0.03; // 63/2100
	final private float EWAYLOSE = (float) 0.0172; // 43/2500

	/** arterial road los thresholds */
	final private float ARTLOSA = (float) 0.1194; // 37/310
	final private float ARTLOSB = (float) 0.0745; // 35/470
	final private float ARTLOSC = (float) 0.0525; // 32/610
	final private float ARTLOSD = (float) 0.036; // 27/750
	final private float ARTLOSE = (float) 0.0181; // 17/940

	/** Capped value of fused speed */
	final private int SPEED_CAP = 95;

	/**
	 * constructor store road link information
	 */
	public TiHubRoadLink(final int id, final int no_lane, final int type) {
		this._link_id = id;
		this._no_lane = no_lane;
		this._type = type;
		// true: have estimated value; false: don't have estimated value
		this._speed = new TiHubWtAverage(true);
		this._vol = new TiHubWtAverage(true);
		this._occ = new TiHubWtAverage(false);
		this._los = ' ';
	}

	/** fuse speed -- float */
	public void fuseSpeed(final long tm, final float wt, final float val) {
		this._speed.fuseCurrentData(tm, wt, val);
	}

	/** fuse speed -- integer */
	public void fuseSpeed(final long tm, final float wt, final int val) {
		this._speed.fuseCurrentData(tm, wt, val);
	}

	/** fuse volume */
	public void fuseVol(final long tm, final float wt, final int val) {
		this._vol.fuseCurrentData(tm, wt, val);

	}

	/** fuse occupancy */
	public void fuseOcc(final long tm, final float wt, final float val) {
		this._occ.fuseCurrentData(tm, wt, val);

	}

	// public void fuseDS(long tm, float wt, int val)
	// {
	// _ds.fuseCurrentData(tm, wt, (float)val);
	// }

	/** set the road link category */
	public void setType(final String cat) {
		if (cat.equalsIgnoreCase("CATA")) {
			this._type = 0;
		} else {
			this._type = 1;
		}
	}

	/** get the road link category */
	public int getType() {
		return this._type;
	}

	/** set the number of lanes for the road link */
	public void setNoLane(final int no) {
		this._no_lane = no;
	}

	/** get the number of lanes for the road link */
	public int getNoLane() {
		return this._no_lane;
	}

	/** get the link ID for the road link */
	public int getLinkID() {
		return this._link_id;
	}

	/** 16/02/2011: Added upon LTA's request to cap the fused speed to 90 km/h */
	private int capSpeed(int originalSpeed) {
		if (originalSpeed > SPEED_CAP) {
			return SPEED_CAP;
		} else {
			return originalSpeed;
		}

	}

	/** get the speed in integer */
	public int getIntSpeed() {
		return capSpeed(this._speed.getIntValue());
	}

	/** get the speed in float */
	public float getFloatSpeed() {
		float fSpeed = this._speed.getValue();
		if (fSpeed > SPEED_CAP) {
			return (float) SPEED_CAP;
		} else {
			return fSpeed;
		}

	}

	/** get the lifespan of the road link */
	public int getSpeedLifeSpan() {
		return (int) (this._speed.getValueLifeSpan() + 0.5);
	}

	/** get speed or estimate speed for the road link */
	public int getSpeedAndEsti() {
		final int temp_val = this._speed.getValueAndEsti();
		if (temp_val == 99999) {
			return 999;
		} else {
			return capSpeed(temp_val);
		}
	}

	/** get speed or estimate speed which will be stored in the i-transport operationa database */
	public int getSpeedCurrDBAndEsti() {
		final int temp_val = this._speed.getValueCurrDBAndEsti();
		if (temp_val == 99999) {
			return 999;
		} else {
			return capSpeed(temp_val);
		}
	}

	/** get speed or estimate speed for the valid period of lifespan */
	public int getSpeedAndEstiLifeSpan() {
		final int temp_val = this._speed.getValueAndEstiLifeSpan();
		if (temp_val == 99999) {
			return 999;
		} else {
			return capSpeed(temp_val);
		}
	}

	// public int getEstimateSpeed()
	// {
	// return (int)(_speed.getEstimateValue()+0.5);
	// }
	//
	/** get volume */
	public int getVol() {
		return this._vol.getIntValue();
	}

	/** get volume for the valid period of lifespan */
	public int getVolLifeSpan() {
		return this._vol.getValueLifeSpan();
	}

	/** get volume or estimate volume */
	public int getVolAndEsti() {
		return this._vol.getValueAndEsti();
	}

	/** get volume or estimate volume which will be stored in the i-tarnsport operational databae */
	public int getVolCurrDBAndEsti() {
		return this._vol.getValueCurrDBAndEsti();
	}

	/** get volume or estimate volume for the valide period of lifespan */
	public int getVolAndEstiLifeSpan() {
		return this._vol.getValueAndEstiLifeSpan();
	}

	// public int getEstimateVol()
	// {
	// return (int)(_vol.getEstimateValue()+0.5);
	// }

	/** get occupancy in integer */
	public int getIntOcc() {
		return this._occ.getIntValue();
	}

	/** get occupancy in float */
	public float getFloatOcc() {
		return this._occ.getValue();
	}

	/** get level of service */
	public char getLos() {
		float m_speed, m_vol;
		m_speed = getFloatSpeed();
		m_vol = getVol();
		if ((m_speed >= 0.0) && (m_vol > 0.0)) // speed and volume is valid
		{
			final float m_los = (m_speed * this._no_lane) / m_vol;
			if (this._type == 0) // expressway
			{
				if (m_los > this.EWAYLOSA) {
					this._los = 'A';
				} else if (m_los > this.EWAYLOSB) {
					this._los = 'B';
				} else if (m_los > this.EWAYLOSC) {
					this._los = 'C';
				} else if (m_los > this.EWAYLOSD) {
					this._los = 'D';
				} else if (m_los > this.EWAYLOSE) {
					this._los = 'E';
				} else {
					this._los = 'F';
				}
			} else // arterial road
			{
				if (m_los > this.ARTLOSA) {
					this._los = 'A';
				} else if (m_los > this.ARTLOSB) {
					this._los = 'B';
				} else if (m_los > this.ARTLOSC) {
					this._los = 'C';
				} else if (m_los > this.ARTLOSD) {
					this._los = 'D';
				} else if (m_los > this.ARTLOSE) {
					this._los = 'E';
				} else {
					this._los = 'F';
				}
			}
		} else {
			this._los = ' ';
		}
		return this._los;
	}

	/** sets the estimated traffic data: speed and volume */
	public void setEstimateTrafficData(final int sp, final int vol) {
		this._speed.setEstimateValue(sp);
		this._vol.setEstimateValue(vol);
	}
}