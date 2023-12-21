package umh.parser;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.WordUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import umh.dao.entity.Locations;
import umh.dao.entity.LocationsPK;

import umh.common.exception.DateFormatException;
import umh.common.util.DateUtil;
import umh.common.util.UMHUtil;
import umh.dao.entity.Equipment;

import net.sf.json.JSONObject;

public class JSONParserInputStream implements JSONParser 
{
	private static Log logger = LogFactory.getLog(JSONParserInputStream.class);

	/**
	 * Parse JSON message with the key
	 * @return list of array
	 */
	public JSONObject parse(final String message, final String key)
	{
		if (message == null)
			return null;

		try
		{
			JSONObject jsonObject = JSONObject.fromObject( message );
			logger.debug("jsonObject = "+ jsonObject);

			if (!StringUtils.isEmpty(key))
			{
				JSONObject jsonContent = JSONObject.fromObject(jsonObject.get(key));
				logger.debug("jsonContent = "+ jsonContent);
				
				return jsonContent;
			}

			return jsonObject;
		}
		catch(Exception e)
		{
			logger.error("Encountered exception on parse = " + e.getMessage());
			e.printStackTrace();
		}

		return null;
	}

	/**
	 * Parse JSON message with the key and stored into an object created using className
	 * 
	 * @param className - the object that need to be created
	 * @return list of array
	 */
	public Object parse(final String message, final String key, final Class className, final Map aliases)
	{
		if (message == null)
			return null;

		Object instance = null;

		try
		{
			JSONObject jsonObject = parse(message, key);
			if (jsonObject != null)
			{
				String name = className.getName();
				if (name.indexOf("umh.dao.vo.") == -1)
				{
					name = "umh.dao.vo." + name;
				}

				instance = Class.forName(name).newInstance();
				Method[] method = instance.getClass().getMethods();
				for(int i = 0; i < method.length; i++)
				{
					if(method[i].getName().startsWith("set") && !method[i].getName().equalsIgnoreCase("setClass")) 
					{
						Field privateStringField = null;
						Class[] params = method[i].getParameterTypes();
						Class classParamType = ((params!=null && params.length > 0) ? params[0] : null); //method[i].getReturnType();

						try
						{
							//logger.debug("FieldName = "+method[i].getName().substring(3));
							String methodName = WordUtils.uncapitalize(method[i].getName().substring(3));
							if (name.equalsIgnoreCase(method[i].getDeclaringClass().getName()))
							{
								privateStringField = instance.getClass().getDeclaredField(methodName);
							}
							else
							{
								privateStringField = findSuperclass(instance.getClass(), methodName).getDeclaredField(methodName);
							}
						}
						catch(java.lang.NoSuchFieldException ne)
						{
							//ne.printStackTrace();

							//skip
							continue;
						}

						String jsonName = "";
						if (aliases != null && aliases.containsKey(privateStringField.getName()))
						{
							jsonName = (String) aliases.get(privateStringField.getName());
						}
						else
						{
							jsonName = privateStringField.getName();
						}
						//logger.debug("jsonName = "+ jsonName);

						String jsonObj = this.get(jsonObject, jsonName);
						Object result = null;
						//logger.debug("jsonObj = "+jsonObj);
						if (!StringUtils.isEmpty(jsonObj))
						{
							if ("java.util.Date".equalsIgnoreCase(classParamType.getName()))
							{
								try
								{
									result = DateUtil.toDate(jsonObj, DateUtil.DATETIME_FORMAT);
								}
								catch(DateFormatException de)
								{
									logger.info("Encountered DateFormatException.." + de.getMessage());
									//try for another possibility
									result = DateUtil.toDate(jsonObj, DateUtil.ORACLE_FORMAT);
								}
							}
							else if ("java.lang.Double".equalsIgnoreCase(classParamType.getName()) ||
									 "double".equalsIgnoreCase(classParamType.getName()))
							{
								result = new Double(jsonObj);
							}
							else if ("java.lang.Integer".equalsIgnoreCase(classParamType.getName()) ||
									 "int".equalsIgnoreCase(classParamType.getName()))
							{
								result = new Integer(jsonObj);
							}
							else if ("java.lang.Long".equalsIgnoreCase(classParamType.getName()) || 
									 "long".equalsIgnoreCase(classParamType.getName()))
							{
								result = new Long(jsonObj);
							}
							else if ("java.lang.Boolean".equalsIgnoreCase(classParamType.getName()) ||
									 "boolean".equalsIgnoreCase(classParamType.getName()))
							{
								result = new Boolean(jsonObj);
							}
							else if ("java.lang.Float".equalsIgnoreCase(classParamType.getName()) ||
									"float".equalsIgnoreCase(classParamType.getName()))
							{
								result = new Float(jsonObj);
							}
							else if ("umh.dao.entity.Equipment".equalsIgnoreCase(classParamType.getName()))
							{
								Equipment equipment = new Equipment();
								equipment.setEqnum(jsonObj);

								result = equipment;
							}
							else if ("umh.dao.entity.Location".equalsIgnoreCase(classParamType.getName()))
							{
								LocationsPK locationsPK = new LocationsPK();
								locationsPK.setLocation(jsonObj);

								Locations locations = new Locations();
								locations.setLocationsPK(locationsPK);

								result = locations;
							}
							else
							{
								result = jsonObj;
							}
							
							//logger.debug("result = "+ result);

							method[i].invoke(instance, new Object[] { result });
						}
					}
				}
			}
		}
		catch(Exception e)
		{
			logger.error("Encountered exception on parse with object = " + e.getMessage());
			e.printStackTrace();
		}

		return instance;
	}

	private Class findSuperclass(Class currentClass, String methodName)
	{
		if (!"java.lang.Object".equalsIgnoreCase(currentClass.getSuperclass().getName()))
		{
			try
			{
				Field field = currentClass.getDeclaredField(methodName);
				if (field != null)
				{
					//anything todo
				}
			}
			catch(java.lang.NoSuchFieldException ne)
			{
				return findSuperclass(currentClass.getSuperclass(), methodName);
			}
		}

		return currentClass;
	}

	/**
	 * Gets the specified value from JSON object
	 * @return the value
	 */
	public String get(final JSONObject jsonObject, final String value)
	{
		for(Iterator itr = jsonObject.keys(); itr.hasNext(); )
		{
			String key = (String) itr.next();
			if (key.equalsIgnoreCase(value))
			{
				return UMHUtil.objToString(jsonObject.get(value));
			}
		}
		
		return "";
	}
}
