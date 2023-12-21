package umh.parser;

import java.util.HashMap;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

public class JSONMessageOutput implements JSONMessage 
{
	private JSONArray jsonArr = null;
	private Map hashMap = null;

	public JSONMessageOutput()
	{
		jsonArr = new JSONArray();
		hashMap = new HashMap();
	}

	public JSONMessageOutput createMapObject(String key, Object value)
	{
		hashMap.put(key, value);

		return this;
	}

	public JSONObject createObject(String key, Object value)
	{
		JSONObject obj = new JSONObject();
		obj.put(key, value);

		return obj;
	}

	public JSONMessageOutput addArray(JSONObject obj)
	{
		jsonArr.add(obj);
		
		return this;
	}
	
	public Map getMap()
	{
		return this.hashMap;
	}

	public JSONArray getArray()
	{
		return jsonArr;
	}

	public void clearArray()
	{
		jsonArr.clear();
	}
}
