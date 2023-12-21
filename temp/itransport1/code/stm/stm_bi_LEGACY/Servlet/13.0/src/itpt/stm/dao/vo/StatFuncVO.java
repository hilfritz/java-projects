package itpt.stm.dao.vo;


import java.util.List;

import itpt.stm.dao.entity.StatReportType;

public class StatFuncVO extends BaseVO implements InterfaceVO 
{
	private Long funcId;
	private String funcName;
	private String funcDetail;
	private String funcPath;
	private Integer funcType;
	private Integer funcSubType;
	//private String dbObject;
	private String isMenuDisplayable;

	private int counter;

	private StatReportType statReportType;

	private List funcSubTypeHTML;

	public Long getFuncId() {
		return funcId;
	}
	public void setFuncId(Long funcId) {
		this.funcId = funcId;
	}
	public String getFuncName() {
		return funcName;
	}
	public void setFuncName(String funcName) {
		this.funcName = funcName;
	}
	public String getFuncDetail() {
		return funcDetail;
	}
	public void setFuncDetail(String funcDetail) {
		this.funcDetail = funcDetail;
	}
	public String getFuncPath() {
		return funcPath;
	}
	public void setFuncPath(String funcPath) {
		this.funcPath = funcPath;
	}
	public Integer getFuncType() {
		return funcType;
	}
	public void setFuncType(Integer funcType) {
		this.funcType = funcType;
	}
	public Integer getFuncSubType() {
		return funcSubType;
	}
	public void setFuncSubType(Integer funcSubType) {
		this.funcSubType = funcSubType;
	}
	/*public String getDbObject() {
		return dbObject;
	}
	public void setDbObject(String dbObject) {
		this.dbObject = dbObject;
	}*/
	public String getIsMenuDisplayable() {
		return isMenuDisplayable;
	}
	public void setIsMenuDisplayable(String isMenuDisplayable) {
		this.isMenuDisplayable = isMenuDisplayable;
	}

	public StatReportType getStatReportType() {
		return statReportType;
	}
	public void setStatReportType(StatReportType statReportType) {
		this.statReportType = statReportType;
	}

	public List getFuncSubTypeHTML() {
		return funcSubTypeHTML;
	}
	public void setFuncSubTypeHTML(List funcSubTypeHTML) {
		this.funcSubTypeHTML = funcSubTypeHTML;
	}
	
	public int getCounter() {
		return counter;
	}
	public void setCounter(int counter) {
		this.counter = counter;
	}
}
