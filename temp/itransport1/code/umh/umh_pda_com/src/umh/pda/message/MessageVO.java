package umh.pda.message;

import java.io.Serializable;

public class MessageVO implements Serializable
{
	private static final long serialVersionUID = -5258314899753257825L;

	private String key;
	private Object value;

	public MessageVO(String key, Object value)
	{
		setKey(key);
		setValue(value);
	}

	public String getKey() {
		return key;
	}
	public void setKey(String key) {
		this.key = key;
	}
	public Object getValue() {
		return value;
	}
	public void setValue(Object value) {
		this.value = value;
	}
	
	
}
