package umh.parser;

/**
 * 
 * @author suharman.djaja
 * @version 1.1 07/06/2011 - implemented lazy singleton with thread safe
 */
public class JSONParserFactory 
{
	public static final String INPUTSTREAM_PARSER = "INPUT";

	/*private static JSONParserFactory jsonParserFactory = null;

	public static JSONParserFactory getInstance()
	{
		if (jsonParserFactory == null)
		{
			jsonParserFactory = new JSONParserFactory();
		}

		return jsonParserFactory;
	}*/

	public static JSONParserFactory getInstance()
	{
		return JSONParserSingletonHolder.getInstance();
	}

	/**
	 * Using holder pattern to implement lazy initialization and thread safe
	 */
	private static class JSONParserSingletonHolder 
	{
		private static final JSONParserFactory instance = new JSONParserFactory();

		static JSONParserFactory getInstance() 
		{
			  return JSONParserSingletonHolder.instance;
		}
	}

	/**
	 * Creates the parser object
	 * 
	 * @param parserType  - the parser type creation
	 * @return parser object
	 */
	public JSONParser create(String parserType)
	{
		if (INPUTSTREAM_PARSER.equalsIgnoreCase(parserType))
		{
			return new JSONParserInputStream();
		}
		
		return null;
	}
}
