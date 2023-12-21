package itransport.tem.ruleengine;

public class Site {
	protected int seqID;
	protected String regionName;
	protected int ssID;
	protected int siteID;
	protected int ciFlag;
	protected int saID;
	protected char phaseID;
	private int ds;

	public Site() {
	}

	public Site(final int _SeqID, final String _RegionName, final int _SSID, final int _SiteID, final int _CIflag,
			final int _SAID, final char _PhaseID) {
		setSeqID(_SeqID);
		setRegionName(_RegionName);
		setSSID(_SSID);
		setSiteID(_SiteID);
		setCIflag(_CIflag);
		setSAID(_SAID);
		setPhaseID(_PhaseID);
	}

	public final int getSeqID() {
		return this.seqID;
	}

	public final String getRegionName() {
		return this.regionName;
	}

	public final int getSSID() {
		return this.ssID;
	}

	public final int getSiteID() {
		return this.siteID;
	}

	public final int getCIflag() {
		return this.ciFlag;
	}

	public final int getSAID() {
		return this.saID;
	}

	public final char getPhaseID() {
		return this.phaseID;
	}

	public final void setSeqID(final int _SeqID) {
		this.seqID = _SeqID;
	}

	public final void setRegionName(final String _RegionName) {
		this.regionName = _RegionName;
	}

	public final void setSSID(final int _SSID) {
		this.ssID = _SSID;
	}

	public final void setSiteID(final int _SiteID) {
		this.siteID = _SiteID;
	}

	public final void setCIflag(final int _CIflag) {
		this.ciFlag = _CIflag;
	}

	public final void setSAID(final int _SAID) {
		this.saID = _SAID;
	}

	public final void setPhaseID(final char _PhaseID) {
		this.phaseID = _PhaseID;
	}

	public int getDS() {
		return this.ds;
	}

	public void setDS(final int _DS) {
		this.ds = _DS;
	}
}