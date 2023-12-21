package itpt.stm.dao.vo;

import java.util.List;

public class StatGroupVO extends BaseVO implements InterfaceVO 
{
	private Long groupId;
	private String groupName;
	//private String groupRoleName;

	//temporary
	private String funcType;
	private List functionsHTML;
	
	private int counter;

	public Long getGroupId() {
		return groupId;
	}
	public void setGroupId(Long groupId) {
		this.groupId = groupId;
	}
	public String getGroupName() {
		return groupName;
	}
	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}
	/*public String getGroupRoleName() {
		return groupRoleName;
	}
	public void setGroupRoleName(String groupRoleName) {
		this.groupRoleName = groupRoleName;
	}*/

	
	public String getFuncType() {
		return funcType;
	}
	public void setFuncType(String funcType) {
		this.funcType = funcType;
	}
	public List getFunctionsHTML() {
		return functionsHTML;
	}
	public void setFunctionsHTML(List functionsHTML) {
		this.functionsHTML = functionsHTML;
	}
	public int getCounter() {
		return counter;
	}
	public void setCounter(int counter) {
		this.counter = counter;
	}
}
