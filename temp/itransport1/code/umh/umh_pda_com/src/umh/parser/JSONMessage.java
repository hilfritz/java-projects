package umh.parser;

import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

public interface JSONMessage 
{
	public JSONMessageOutput createMapObject(String key, Object value);

	public JSONObject createObject(String key, Object value);

	public JSONMessageOutput addArray(JSONObject obj);

	public Map getMap();

	public JSONArray getArray();

	public void clearArray();
}
