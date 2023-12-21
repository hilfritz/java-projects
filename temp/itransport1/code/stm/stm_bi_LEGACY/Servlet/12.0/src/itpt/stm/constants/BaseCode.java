package itpt.stm.constants;

import java.util.Iterator;
import java.util.List;

public abstract class BaseCode implements Comparable
{
	private String key;
	private String description;

	public BaseCode()
	{
		this(null, null);
	}

	public BaseCode(String key, String description)
	{
		setKey(key);
		setDescription(description);
	}

	public String getKey() 
	{
		return key;
	}

	public void setKey(String key) 
	{
		this.key = key;
	}

	public String getDescription() 
	{
		return description;
	}

	public void setDescription(String description) 
	{
		this.description = description;
	}

	public int toIntKey()
	{
		return new Integer(key).intValue();
	}

	protected abstract String toCompare();

	public final int compareTo( Object obj )
    {
        return toCompare().compareTo( ((BaseCode)obj).toCompare() );
    }

	protected abstract List listValues();

	protected BaseCode findByKey(String key)
	{
		List list = listValues();
		for (Iterator itr = list.iterator(); itr.hasNext(); )
		{
			BaseCode code = (BaseCode) itr.next();
			if (code.getKey() != null && code.getKey().equalsIgnoreCase(key))
			{
				return code;
			}
		}

		return null;
	}
	
	protected BaseCode findByValue(String value)
	{
		List list = listValues();
		for (Iterator itr = list.iterator(); itr.hasNext(); )
		{
			BaseCode code = (BaseCode) itr.next();
			if (code.getDescription() != null && code.getDescription().equalsIgnoreCase(value))
			{
				return code;
			}
		}

		return null;
	}
}
