package itpt.stm.constants.basecode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import itpt.stm.constants.BaseCode;


public class DBObjectTypeCode extends BaseCode
{
	public static DBObjectTypeCode TABLE = new DBObjectTypeCode("T", "Table");
	public static DBObjectTypeCode PROCEDURE = new DBObjectTypeCode("P", "Procedure");
	public static DBObjectTypeCode FUNCTION = new DBObjectTypeCode("F", "Function");
	public static DBObjectTypeCode PACKAGE = new DBObjectTypeCode("K", "Package");
	public static DBObjectTypeCode SEQUENCE = new DBObjectTypeCode("Q", "Sequence");
	public static DBObjectTypeCode VIEW = new DBObjectTypeCode("V", "View");

	public DBObjectTypeCode()
	{
		super();
	}

	public DBObjectTypeCode(String key, String description)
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
		list.add(TABLE);
		list.add(PROCEDURE);
		list.add(FUNCTION);
		list.add(PACKAGE);
		list.add(SEQUENCE);
		list.add(VIEW);

		Collections.sort(list);

		return list;
	}

	protected String toCompare() 
	{
		return getKey();
	}

	public BaseCode findByKey(String key)
	{
		return (DBObjectTypeCode) super.findByKey(key);
	}
}
