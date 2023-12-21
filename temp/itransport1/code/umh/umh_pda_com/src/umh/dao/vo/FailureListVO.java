package umh.dao.vo;

import umh.dao.entity.FailureList;

public class FailureListVO extends FailureList implements InterfaceVO 
{
	private Integer requestedClass;
	private String failureClass;
	private String problemCode;
	private String causeCode;

	public Integer getRequestedClass() {
		return requestedClass;
	}

	public void setRequestedClass(Integer requestedClass) {
		this.requestedClass = requestedClass;
	}

	public String getFailureClass() {
		return failureClass;
	}

	public void setFailureClass(String failureClass) {
		this.failureClass = failureClass;
	}

	public String getProblemCode() {
		return problemCode;
	}

	public void setProblemCode(String problemCode) {
		this.problemCode = problemCode;
	}

	public String getCauseCode() {
		return causeCode;
	}

	public void setCauseCode(String causeCode) {
		this.causeCode = causeCode;
	}

}
