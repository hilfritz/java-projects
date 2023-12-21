package itpt.stm.dao.vo;

import java.util.Date;

public class StatErrorLogVO extends BaseVO implements InterfaceVO 
{
	private Long errNum;
	private String errMsg;
	private Date errDate;
	
	public Long getErrNum() {
		return errNum;
	}
	public void setErrNum(Long errNum) {
		this.errNum = errNum;
	}
	public String getErrMsg() {
		return errMsg;
	}
	public void setErrMsg(String errMsg) {
		this.errMsg = errMsg;
	}
	public Date getErrDate() {
		return errDate;
	}
	public void setErrDate(Date errDate) {
		this.errDate = errDate;
	}
	
}
