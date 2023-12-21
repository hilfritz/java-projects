package itpt.stm.constants.basecode;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import itpt.stm.constants.BaseCode;

public class AccessLevelCode extends BaseCode
{
	public static AccessLevelCode ADMINISTRATOR = new AccessLevelCode("1", "Administrator");
	//public static AccessLevelCode GENERAL_USER = new AccessLevelCode("2", "General User");
	public static AccessLevelCode NORMAL_USER = new AccessLevelCode("2", "Normal User");

	public AccessLevelCode()
	{
		super();
	}

	public AccessLevelCode(String key, String description)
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
		list.add(ADMINISTRATOR);
		//list.add(GENERAL_USER);
		list.add(NORMAL_USER);

		Collections.sort(list);

		return list;
	}

	protected String toCompare() 
	{
		return getKey();
	}
	
	public BaseCode findByKey(String key)
	{
		return (AccessLevelCode) super.findByKey(key);
	}
}
