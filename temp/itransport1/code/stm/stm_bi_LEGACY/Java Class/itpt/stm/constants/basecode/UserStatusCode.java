package itpt.stm.constants.basecode;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import itpt.stm.constants.BaseCode;

public class UserStatusCode extends BaseCode
{
	public static UserStatusCode RELEASED = new UserStatusCode("0", "Released");
	public static UserStatusCode LOCKED = new UserStatusCode("1", "Locked");

	public UserStatusCode()
	{
		super();
	}

	public UserStatusCode(String key, String description)
	{
		super(key, description);
	}

	protected List listValues()
	{
		return sortedList();
	}

	public static List sortedList()
	{
		List list = new ArrayList();
		list.add(RELEASED);
		list.add(LOCKED);

		Collections.sort(list);

		return list;
	}

	protected String toCompare() 
	{
		return getKey();
	}
	
	public BaseCode findByKey(String key)
	{
		return (UserStatusCode) super.findByKey(key);
	}
}
