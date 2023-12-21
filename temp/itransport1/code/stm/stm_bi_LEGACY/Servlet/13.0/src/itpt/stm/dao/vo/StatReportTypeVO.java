package itpt.stm.dao.vo;

public class StatReportTypeVO extends BaseVO implements InterfaceVO 
{
	private Long reportTypeId;
	private String reportTypeDesc;
	
	private int counter;

	public Long getReportTypeId() {
		return this.reportTypeId;
	}
	public void setReportTypeId(Long reportTypeId) {
		this.reportTypeId = reportTypeId;
	}
	public String getReportTypeDesc() {
		return this.reportTypeDesc;
	}
	public void setReportTypeDesc(String reportTypeDesc) {
		this.reportTypeDesc = reportTypeDesc;
	}
	public int getCounter() {
		return counter;
	}
	public void setCounter(int counter) {
		this.counter = counter;
	}
}	
