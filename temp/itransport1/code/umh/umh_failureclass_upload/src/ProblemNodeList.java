public class ProblemNodeList extends Node {
	private String key;
	private String description;

	public ProblemNodeList(String key) {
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

}
