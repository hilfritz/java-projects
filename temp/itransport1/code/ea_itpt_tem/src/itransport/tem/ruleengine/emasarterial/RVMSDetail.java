package itransport.tem.ruleengine.emasarterial;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class RVMSDetail extends AVMSSign {

	private static final Log LOG = LogFactory.getLog(RVMSDetail.class);

	public RVMSDetail() {
		super();
		this.eqtCtrlType = "RVMS";
	}

	public RVMSDetail(final String objId) {
		super(objId);
		this.eqtCtrlType = "RVMS";
	}

	// public RVMSDetail(String objId, int locCode, float kmMark, String zoneType, int zoneTypeCode) {
	// super(objId, locCode, kmMark, zoneType, zoneTypeCode);
	// this.eqtCtrlType = "RVMS";
	// }

	public RVMSDetail(String objId, int locCode, float kmMark, String zoneType, int zoneTypeCode, int dir) {
		super(objId, locCode, kmMark, zoneType, zoneTypeCode, dir);
		this.eqtCtrlType = "RVMS";
	}
}
