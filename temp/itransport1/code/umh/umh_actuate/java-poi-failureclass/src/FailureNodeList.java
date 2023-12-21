
public class FailureNodeList extends Node 
{
	private String key;
	private String description;

	public FailureNodeList(String key)
	{
		setKey(key);
	}

	public void setKey(String key) {
		this.key = key;
	}
	public String getKey() {
		return key;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getDescription() {
		return description;
	}
	
	
}
