package itpt.stm.constants.basecode;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import itpt.stm.constants.BaseCode;

public class UserDisabledCode extends BaseCode
{
	public static UserDisabledCode YES = new UserDisabledCode("Y", "Yes");
	public static UserDisabledCode NO = new UserDisabledCode("N", "No");

	public UserDisabledCode()
	{
		super();
	}

	public UserDisabledCode(String key, String description)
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
		list.add(YES);
		list.add(NO);

		Collections.sort(list);

		return list;
	}

	protected String toCompare() 
	{
		return getKey();
	}
	
	public BaseCode findByKey(String key)
	{
		return (UserDisabledCode) super.findByKey(key);
	}
}