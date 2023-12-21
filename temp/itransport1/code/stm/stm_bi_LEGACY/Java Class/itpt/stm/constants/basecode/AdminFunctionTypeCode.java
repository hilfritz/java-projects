package itpt.stm.constants.basecode;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import itpt.stm.constants.BaseCode;

public class AdminFunctionTypeCode extends BaseCode
{
	public static AdminFunctionTypeCode USER_MANAGEMENT = new AdminFunctionTypeCode("0", "User Management");
	public static AdminFunctionTypeCode GROUP_MANAGEMENT = new AdminFunctionTypeCode("1", "Group Management");
	public static AdminFunctionTypeCode REPORT_MANAGEMENT = new AdminFunctionTypeCode("2", "Report Management");

	public AdminFunctionTypeCode()
	{
		super();
	}

	public AdminFunctionTypeCode(String key, String description)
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
		list.add(USER_MANAGEMENT);
		list.add(GROUP_MANAGEMENT);
		list.add(REPORT_MANAGEMENT);

		Collections.sort(list);

		return list;
	}

	protected String toCompare() 
	{
		return getKey();
	}

	public BaseCode findByKey(String key)
	{
		return (AdminFunctionTypeCode) super.findByKey(key);
	}

	public BaseCode findByValue(String value)
	{
		return (AdminFunctionTypeCode) super.findByValue(value);
	}
}
