package umh.parser;

import java.util.Map;

import net.sf.json.JSONObject;

public interface JSONParser 
{
	public static final String DEFAULT_KEY = "content";

	public JSONObject parse(final String message, final String key);

	public Object parse(final String message, final String key, final Class className, final Map aliases);

	public String get(final JSONObject jsonObject, final String value);
}
