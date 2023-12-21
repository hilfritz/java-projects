package itransport.tim.misc;

public class TiHubEaVMSMsg {
	private final long detTime;
	private final String vmsId;

	private final String msg;

	/** constructor */
	public TiHubEaVMSMsg(final long time, final String id, final String msg) {
		this.detTime = time;
		this.vmsId = id;
		this.msg = msg;
	}

	/** get the VMS time */
	public long getTime() {
		return this.detTime;
	}

	/** get the VMS equipment ID */
	public String getId() {
		return this.vmsId;
	}

	/** get the VMS msessage */
	public String getMsg() {
		return this.msg;
	}
}