package umh.pda.message;

import java.util.List;
import java.util.Vector;

import umh.dao.vo.InterfaceVO;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

public interface Message 
{
	public InterfaceVO getMessageVO();

	public int getMessageType();

	public Vector getMessages();

	public void add(String key, Object value);

	public void addAll(Message message);

	public String toJSONString();
	
	public String toFinalJSONString(Object obj);

	public String toFinalJSONString(JSONArray jsonArray);
	
	public JSONArray filterFields(JSONArray jsonArray, final List excludeFields);

	public JSONObject filterFields(Object jsonObject, final List excludeFields);
}
