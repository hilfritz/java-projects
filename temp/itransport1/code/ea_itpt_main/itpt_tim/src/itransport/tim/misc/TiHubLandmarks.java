package itransport.tim.misc;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company:
 * </p>
 * 
 * @author: Wang Dongyun
 * @version 1.0
 */

public class TiHubLandmarks {
	protected String _expName;
	protected int _dir;
	protected float _lowerBoundKM;
	protected float _upperBoundKM;
	protected String _dirDesc;
	protected String _towardsDesc;
	protected String _landmarks;

	/** constructor */
	public TiHubLandmarks(final String expName, final int dir, final float lowerBoundKM, final float upperBoundKM,
			final String dirDesc, final String towardsDesc, final String landmarks) {
		this._expName = expName;
		this._dir = dir;
		this._lowerBoundKM = lowerBoundKM;
		this._upperBoundKM = upperBoundKM;
		this._dirDesc = dirDesc;
		this._towardsDesc = towardsDesc;
		this._landmarks = landmarks;
	}
}