package itransport.tpeg.dataobject;

public class TpegIrTypeMapping {
	private int		irType;
	private int		irSubType;
	private boolean	isAccidentTag;
	private boolean	isObstructionTag;
	private boolean	isVisibilityTag;
	private boolean	isRoadConditionTag;
	private boolean	isNetworkConditionTag;
	private boolean	isNetworkPerformanceTag;
	private boolean	isWeatherTag;

	public TpegIrTypeMapping() {
	}

	public int getIrType() {
		return irType;
	}

	public void setIrType(int irType) {
		this.irType = irType;
	}

	public int getIrSubType() {
		return irSubType;
	}

	public void setIrSubType(int irSubType) {
		this.irSubType = irSubType;
	}

	public boolean isAccidentTag() {
		return isAccidentTag;
	}

	public void setAccidentTag(boolean isAccidentTag) {
		this.isAccidentTag = isAccidentTag;
	}

	public boolean isObstructionTag() {
		return isObstructionTag;
	}

	public void setObstructionTag(boolean isObstructionTag) {
		this.isObstructionTag = isObstructionTag;
	}

	public boolean isVisibilityTag() {
		return isVisibilityTag;
	}

	public void setVisibilityTag(boolean isVisibilityTag) {
		this.isVisibilityTag = isVisibilityTag;
	}

	public boolean isRoadConditionTag() {
		return isRoadConditionTag;
	}

	public void setRoadConditionTag(boolean isRoadConditionTag) {
		this.isRoadConditionTag = isRoadConditionTag;
	}

	public boolean isNetworkConditionTag() {
		return isNetworkConditionTag;
	}

	public void setNetworkConditionTag(boolean isNetworkConditionTag) {
		this.isNetworkConditionTag = isNetworkConditionTag;
	}

	public boolean isNetworkPerformanceTag() {
		return isNetworkPerformanceTag;
	}

	public void setNetworkPerformanceTag(boolean isNetworkPerformanceTag) {
		this.isNetworkPerformanceTag = isNetworkPerformanceTag;
	}

	public void setWeatherTag(boolean isWeatherTag) {
		this.isWeatherTag = isWeatherTag;
	}

	public boolean isWeatherTag() {
		return isWeatherTag;
	}
}
