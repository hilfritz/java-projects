package umh.parser;

public class JSONMessageFactory 
{
	/*private static JSONMessageFactory jsonMessageFactory = null;

	public static synchronized JSONMessageFactory getInstance()
	{
		if (jsonMessageFactory == null)
		{
			jsonMessageFactory = new JSONMessageFactory();
		}

		return jsonMessageFactory;
	}*/

	public static JSONMessageFactory getInstance()
	{
		return JSONMessageSingletonHolder.getInstance();
	}

	/**
	 * Using holder pattern to implement lazy initialization and thread safe
	 */
	private static class JSONMessageSingletonHolder 
	{
		private static final JSONMessageFactory instance = new JSONMessageFactory();

		static JSONMessageFactory getInstance() 
		{
			  return JSONMessageSingletonHolder.instance;
		}
	}

	public JSONMessage create()
	{
		return new JSONMessageOutput();
	}
}
