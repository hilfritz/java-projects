package itransport.diss.data;

public class ERPRate {
	private String			vccType;
	private String			dayType;
	private String			effectiveDate;
	private ERPTimeRange[]	erpTimeRanges;

	public ERPRate() {
	}

	public ERPRate(String vccType, String dayType, String effectiveDate) {
		this.vccType = vccType;
		this.dayType = dayType;
		this.effectiveDate = effectiveDate.toString();
	}

	public String getVccType() {
		return vccType;
	}

	public void setVccType(String vccType) {
		this.vccType = vccType;
	}

	public String getDayType() {
		return dayType;
	}

	public void setDayType(String dayType) {
		this.dayType = dayType;
	}

	public String getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public ERPTimeRange[] getErpTimeRanges() {
		return erpTimeRanges;
	}

	public void setErpTimeRanges(ERPTimeRange[] erpTimeRanges) {
		this.erpTimeRanges = erpTimeRanges;
	}

}
