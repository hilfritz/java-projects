package itransport.tem.ruleengine.emasarterial;

public class CVMSDetail extends AVMSSign {

	public CVMSDetail() {
		super();
		this.eqtCtrlType = "CVMS";

	}

	public CVMSDetail(final String objId) {
		super(objId);
		this.eqtCtrlType = "CVMS";

	}

	// public CVMSDetail(String objId, int locCode, float kmMark, String zoneType, int zoneTypeCode) {
	// super(objId, locCode, kmMark, zoneType, zoneTypeCode);
	// this.eqtCtrlType = "CVMS";
	//
	// }

	public CVMSDetail(String objId, int locCode, float kmMark, String zoneType, int zoneTypeCode, int dir) {
		super(objId, locCode, kmMark, zoneType, zoneTypeCode, dir);
		this.eqtCtrlType = "CVMS";

	}

}
