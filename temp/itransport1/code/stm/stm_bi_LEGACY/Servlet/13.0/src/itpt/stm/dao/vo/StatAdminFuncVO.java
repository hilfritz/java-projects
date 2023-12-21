package itpt.stm.dao.vo;

public class StatAdminFuncVO extends BaseVO implements InterfaceVO 
{
	private Long funcId;
	private String funcName;
	private String funcDetail;
	private String funcPath;
	//private String dbObject;
	private String isMenuDisplayable;

	private int counter;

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

	public int getCounter() {
		return counter;
	}
	public void setCounter(int counter) {
		this.counter = counter;
	}
}
