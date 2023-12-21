package itransport.tim;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang DongYun
 * @version 1.0
 */

import itransport.DetectorCountStruct;

public class TiHubGLIDEDetectorDataObject {
	protected long _time;
	protected int _siteID;
	protected DetectorCountStruct[] _detInfo;

	public TiHubGLIDEDetectorDataObject(final long time, final int siteID, final DetectorCountStruct[] defInfo) {
		this._time = time;
		this._siteID = siteID;
		this._detInfo = defInfo;
	}
}