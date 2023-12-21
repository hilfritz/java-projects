package umh.dao.vo;

import umh.dao.entity.FailureCode;

public class FailureCodeVO extends FailureCode implements InterfaceVO 
{
	private String failureClass;

	public String getFailureClass() {
		return failureClass;
	}

	public void setFailureClass(String failureClass) {
		this.failureClass = failureClass;
	}
	
	
}
