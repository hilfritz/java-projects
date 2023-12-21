package umh.pda.message;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import net.sf.json.JsonConfig;
import net.sf.json.util.PropertyFilter;
import umh.common.util.UMHUtil;
import umh.constants.MessageType;
import umh.dao.vo.InterfaceVO;
import umh.parser.JSONMessage;

public abstract class MessageFormat implements Message
{
	private final int messageType;
	private final InterfaceVO messageVO;
	private Vector messages = null;
	private final Map aliases;

	public MessageFormat()
	{
		this(MessageType.GENERIC, null, null);
	}

	public MessageFormat(int messageType)
	{
		this(messageType, null, null);
	}

	public MessageFormat(int messageType, InterfaceVO messageVO, Map aliases)
	{
		this.messageType = messageType;
		this.messageVO = messageVO;
		this.aliases = aliases;

		this.messages = new Vector();
	}

	public int getMessageType()
	{
		return this.messageType;
	}

	public InterfaceVO getMessageVO() 
	{
		return this.messageVO;
	}

	public Vector getMessages()
	{
		return this.messages;
	}

	public Map getAliases() 
	{
		return aliases;
	}

	public void setMessages(Vector messages) 
	{
		this.messages = messages;
	}

	/**
	 * Construct a JSON message based on key and value 
	 */
	public void add(final String key, final Object value)
	{
		messages.add(new MessageVO(key, value));
	}

	/**
	 * To add all messages from another object
	 */
	public void addAll(final Message message)
	{
		if (message != null && !message.getMessages().isEmpty())
		{
			this.messages.addAll( message.getMessages() );
		}
	}
	
	private JSONObject convertAliasesToObject(JSONObject jsonObj)
	{
		if (getAliases() == null)
			return jsonObj;

		JSONObject newJsonObj = new JSONObject();
		for(Iterator itr = jsonObj.keys(); itr.hasNext(); )
		{
			String key = (String) itr.next();
			Object obj = jsonObj.get(key);

			if (key.equalsIgnoreCase("sessionId"))
			{
				newJsonObj.put("V0", obj);
			}
			else if (key.equalsIgnoreCase("checksum"))
			{
				newJsonObj.put("CS", obj);
			}
			else if (key.equalsIgnoreCase("list"))
			{
				newJsonObj.put("LS", obj);
			}
			else 
			{
				String newKey = (getAliases().containsKey(key)) ? (String) getAliases().get(key) : key;
				newJsonObj.put(newKey, obj);
			}
		}
		return newJsonObj;
	}

	private JSONArray convertJSONArray(JSONArray jsonArray)
	{
		JSONArray newJsonArray = new JSONArray();
		for(Iterator itr = jsonArray.iterator(); itr.hasNext(); )
		{
			Object obj = (Object) itr.next();

			if (obj == null)
				continue;

			JSONObject jsonFinalObj = null;
			//check if it's an array
			if ("java.lang.String".equalsIgnoreCase(obj.getClass().getName()) ||
				"java.lang.Integer".equalsIgnoreCase(obj.getClass().getName()) ||
				"java.lang.Long".equalsIgnoreCase(obj.getClass().getName()) ||
				"java.lang.Double".equalsIgnoreCase(obj.getClass().getName()) ||
				"java.lang.Float".equalsIgnoreCase(obj.getClass().getName()) ||
				"java.lang.Boolean".equalsIgnoreCase(obj.getClass().getName()) ||
				obj.getClass().isPrimitive())
			{
				newJsonArray.add( obj );
			}
			else
			{
				jsonFinalObj = JSONObject.fromObject( obj ); 
				newJsonArray.add(convertAliasesToObject(jsonFinalObj));
			}
		}

		return newJsonArray;
	}

	/**
	 * To construct final JSON string from list of MessageVO with header
	 * 
	 * @param jsonMessage - JSON message
	 * @return final JSON String
	 */
	protected String toFinalJSONString(final JSONMessage jsonMessage)
	{
		JSONObject jsonFinalObj = new JSONObject();
		for (Iterator itr = jsonMessage.getMap().keySet().iterator(); itr.hasNext(); )
		{
			String key = (String) itr.next();
			Object obj = jsonMessage.getMap().get(key);

			//UMHUtil.println("key = "+key + ", obj = "+ obj);
			if (obj instanceof JSONArray)
			{
				jsonFinalObj.put(key, convertJSONArray((JSONArray) obj));
			}
			else
			{
				jsonFinalObj.put(key, obj);
			}
		}

		String jsonString = new Integer(getMessageType()) + String.valueOf(((char)0x1f)) + convertAliasesToObject(jsonFinalObj).toString();
		String checksum = UMHUtil.generateChecksum(jsonString);	

		return checksum + String.valueOf(((char)0x1f)) + jsonString;
	}

	/**
	 * To construct final JSON string from Object with header
	 * 
	 * @param obj  - the object need to be convert
	 */
	public String toFinalJSONString(final Object obj)
	{
		JSONObject jsonFinalObj = JSONObject.fromObject( obj ); 

		String jsonString = new Integer(getMessageType()) + String.valueOf(((char)0x1f)) + convertAliasesToObject(jsonFinalObj).toString();
		String checksum = UMHUtil.generateChecksum(jsonString);	

		return checksum + String.valueOf(((char)0x1f)) + jsonString;
	}

	/**
	 * To construct final JSON string from JSONArray with header
	 * 
	 * @param jsonArray  - the array
	 */
	public String toFinalJSONString(final JSONArray jsonArray)
	{
		JSONArray newJsonArray = convertJSONArray(jsonArray);

		String jsonString = new Integer(getMessageType()) + String.valueOf(((char)0x1f)) + newJsonArray.toString();
		String checksum = UMHUtil.generateChecksum(jsonString);	

		return checksum + String.valueOf(((char)0x1f)) + jsonString;
	}
	
	/**
	 * To exclude field names from JSONArray
	 * 
	 * @param jsonArray     - the array
	 * @param excludeFields  - the field names to be exclude
	 * @return JSONArray with exclude field names
	 */
	public JSONArray filterFields(final JSONArray jsonArray, final List excludeFields)
	{
		if (excludeFields == null)
			return jsonArray;

        JsonConfig jsonConfig = new JsonConfig(); 
        jsonConfig.setJsonPropertyFilter( new PropertyFilter() 
        { 
           public boolean apply( Object source, String name, Object value ) 
           { 
               if( excludeFields.contains( name ) ){ 
                  return true; 
               } 
               return false; 
            } 
         }); 

         return (JSONArray) JSONSerializer.toJSON( jsonArray, jsonConfig );
	}

	/**
	 * To exclude field names from JSONObject
	 * 
	 * @param jsonObject     - the object
	 * @param excludeFields  - the field names to be exclude
	 * @return JSONObject with exclude field names
	 */
	public JSONObject filterFields(final Object jsonObject, final List excludeFields)
	{
		if (excludeFields == null)
			return (JSONObject) jsonObject;

        JsonConfig jsonConfig = new JsonConfig(); 
        jsonConfig.setJsonPropertyFilter( new PropertyFilter() 
        { 
           public boolean apply( Object source, String name, Object value ) 
           { 
               if( excludeFields.contains( name ) ){ 
                  return true; 
               } 
               return false; 
            } 
         }); 

         return (JSONObject) JSONSerializer.toJSON( jsonObject, jsonConfig );
	}
}
