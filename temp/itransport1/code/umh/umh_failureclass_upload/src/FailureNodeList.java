public class FailureNodeList extends Node {
	private String key;
	private String description;
	private String toITPT;
	private String disabled;

	public FailureNodeList(String key) {
		setKey(key);
	}

	public void setKey(String key) {
		this.key = key.toUpperCase();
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

	public String getToITPT() {
		return toITPT;
	}

	public void setToITPT(String toITPT) {
		this.toITPT = toITPT;
	}

	public String getDisabled() {
		return disabled;
	}

	public void setDisabled(String disabled) {
		this.disabled = disabled;
	}

}
