package itpt.stm.constants.basecode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import itpt.stm.constants.BaseCode;


public class AccessControlListCode extends BaseCode
{
	public static AccessControlListCode SELECT = new AccessControlListCode("S", "Select");
	public static AccessControlListCode INSERT = new AccessControlListCode("I", "Insert");
	public static AccessControlListCode UPDATE = new AccessControlListCode("U", "Update");
	public static AccessControlListCode DELETE = new AccessControlListCode("D", "Delete");
	public static AccessControlListCode EXECUTE = new AccessControlListCode("E", "Execute");

	public AccessControlListCode()
	{
		super();
	}

	public AccessControlListCode(String key, String description)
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
		list.add(SELECT);
		list.add(INSERT);
		list.add(UPDATE);
		list.add(DELETE);
		list.add(EXECUTE);

		Collections.sort(list);

		return list;
	}

	protected String toCompare() 
	{
		return getKey();
	}
	
	public BaseCode findByKey(String key)
	{
		return (AccessControlListCode) super.findByKey(key);
	}
	
	public boolean isSelect()
	{
		return SELECT.getKey().equalsIgnoreCase(getKey());
	}
	
	public boolean isInsert()
	{
		return INSERT.getKey().equalsIgnoreCase(getKey());
	}
	
	public boolean isUpdate()
	{
		return UPDATE.getKey().equalsIgnoreCase(getKey());
	}
	
	public boolean isDelete()
	{
		return DELETE.getKey().equalsIgnoreCase(getKey());
	}
	
	public boolean isExecute()
	{
		return EXECUTE.getKey().equalsIgnoreCase(getKey());
	}
}
